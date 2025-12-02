package com.lvdouwanzi.service.biz.impl;

import com.alibaba.fastjson.JSON;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.lvdouwanzi.dao.entity.ProjectInfo;
import com.lvdouwanzi.dao.entity.UserInfo;
import com.lvdouwanzi.dao.mapper.ProjectInfoMapper;
import com.lvdouwanzi.dao.mapper.UserInfoMapper;
import com.lvdouwanzi.pojo.req.ProjectReq;
import com.lvdouwanzi.pojo.resp.ProjectResp;
import com.lvdouwanzi.service.biz.IProjectService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ProjectService implements IProjectService {
    private final static Logger log = LoggerFactory.getLogger(ProjectService.class);

    @Autowired
    private ProjectInfoMapper projectInfoMapper;

    @Autowired
    private UserInfoMapper userInfoMapper;

    @Override
    public void publish(ProjectReq req) {
        log.info("ProjectService#publish,入参：{}", JSON.toJSONString(req));

        ProjectInfo projectInfo = new ProjectInfo();
        BeanUtils.copyProperties(req, projectInfo);
        projectInfo.setStatus((byte) 0); // 待审核
        projectInfo.setIsEnable((byte) 1);
        projectInfo.setIsDelete((byte) 0);
        projectInfo.setViewCount(0);
        projectInfo.setCreateTime(new Date());
        projectInfo.setUpdateTime(new Date());

        projectInfoMapper.insert(projectInfo);
    }

    @Override
    public List<ProjectResp> list(ProjectReq req) {
        log.info("ProjectService#list,入参：{}", JSON.toJSONString(req));

        PageHelper.startPage(req.getPageNo(), req.getPageSize());

        ProjectInfo query = new ProjectInfo();
        BeanUtils.copyProperties(req, query);
        query.setIsDelete((byte) 0);
        query.setIsEnable((byte) 1);

        // 关键词搜索
        if (StringUtils.hasText(req.getKeyword())) {
            query.setContent(req.getKeyword());
        }

        List<ProjectInfo> projectList = projectInfoMapper.selectByConditions(query);
        return entityToResp(projectList);
    }

    @Override
    public ProjectResp detail(ProjectReq req) {
        log.info("ProjectService#detail,入参：{}", JSON.toJSONString(req));

        ProjectInfo projectInfo = projectInfoMapper.selectByPrimaryKey(req.getId());
        if (projectInfo == null) {
            return null;
        }

        // 增加浏览次数
        projectInfoMapper.incrementViewCount(req.getId());

        return entityToResp(projectInfo);
    }

    @Override
    public List<ProjectResp> getMapMarkers(ProjectReq req) {
        log.info("ProjectService#getMapMarkers,入参：{}", JSON.toJSONString(req));

        List<ProjectInfo> projectList = projectInfoMapper.selectByProvinceAndType(
                req.getProvince(), req.getCity(), req.getProjectType());
        return entityToResp(projectList);
    }

    @Override
    public List<ProjectResp> getBullets(ProjectReq req) {
        log.info("ProjectService#getBullets,入参：{}", JSON.toJSONString(req));

        Integer limit = req.getPageSize() > 0 ? req.getPageSize() : 10;
        List<ProjectInfo> projectList = projectInfoMapper.selectBulletsByProvince(req.getProvince(), limit);
        return entityToResp(projectList);
    }

    @Override
    public Map<String, Object> getStatistics() {
        log.info("ProjectService#getStatistics");

        // TODO: 实现省份统计数据查询
        Map<String, Object> result = new HashMap<>();
        result.put("data", new ArrayList<>());
        return result;
    }

    @Override
    public void update(ProjectReq req) {
        log.info("ProjectService#update,入参：{}", JSON.toJSONString(req));

        ProjectInfo projectInfo = projectInfoMapper.selectByPrimaryKey(req.getId());
        if (projectInfo == null) {
            throw new RuntimeException("项目不存在");
        }

        BeanUtils.copyProperties(req, projectInfo);
        projectInfo.setUpdateTime(new Date());

        projectInfoMapper.updateByPrimaryKey(projectInfo);
    }

    @Override
    public void delete(ProjectReq req) {
        log.info("ProjectService#delete,入参：{}", JSON.toJSONString(req));

        ProjectInfo projectInfo = projectInfoMapper.selectByPrimaryKey(req.getId());
        if (projectInfo == null) {
            throw new RuntimeException("项目不存在");
        }

        // 软删除
        projectInfo.setIsDelete((byte) 1);
        projectInfo.setUpdateTime(new Date());
        projectInfoMapper.updateByPrimaryKey(projectInfo);
    }

    private List<ProjectResp> entityToResp(List<ProjectInfo> projectList) {
        List<ProjectResp> respList = new ArrayList<>(projectList.size());
        for (ProjectInfo projectInfo : projectList) {
            respList.add(entityToResp(projectInfo));
        }
        return respList;
    }

    private ProjectResp entityToResp(ProjectInfo projectInfo) {
        if (projectInfo == null) {
            return null;
        }

        ProjectResp resp = new ProjectResp();
        BeanUtils.copyProperties(projectInfo, resp);

        // 补充用户信息
        if (projectInfo.getUserId() != null) {
            UserInfo userInfo = userInfoMapper.selectByPrimaryKey(projectInfo.getUserId());
            if (userInfo != null) {
                resp.setUserNickname(userInfo.getWxNickName());
                resp.setUserAvatar(userInfo.getWxAvatarUrl());
            }
        }

        return resp;
    }
}

