package com.lvdouwanzi.service.biz.impl;

import com.alibaba.fastjson.JSON;
import com.github.pagehelper.PageHelper;
import com.lvdouwanzi.dao.entity.ProjectInfo;
import com.lvdouwanzi.dao.entity.ShootingInfo;
import com.lvdouwanzi.dao.entity.UserInfo;
import com.lvdouwanzi.dao.mapper.ProjectInfoMapper;
import com.lvdouwanzi.dao.mapper.ShootingInfoMapper;
import com.lvdouwanzi.dao.mapper.UserInfoMapper;
import com.lvdouwanzi.pojo.req.ShootingReq;
import com.lvdouwanzi.pojo.resp.ShootingResp;
import com.lvdouwanzi.service.biz.IShootingService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Service
public class ShootingService implements IShootingService {
    private final static Logger log = LoggerFactory.getLogger(ShootingService.class);

    @Autowired
    private ShootingInfoMapper shootingInfoMapper;

    @Autowired
    private UserInfoMapper userInfoMapper;

    @Autowired
    private ProjectInfoMapper projectInfoMapper;

    @Override
    public void upload(ShootingReq req) {
        log.info("ShootingService#upload,入参：{}", JSON.toJSONString(req));

        ShootingInfo shootingInfo = new ShootingInfo();
        BeanUtils.copyProperties(req, shootingInfo);
        shootingInfo.setStatus((byte) 0); // 待审核
        shootingInfo.setIsEnable((byte) 1);
        shootingInfo.setIsDelete((byte) 0);
        shootingInfo.setViewCount(0);
        shootingInfo.setCreateTime(new Date());
        shootingInfo.setUpdateTime(new Date());

        shootingInfoMapper.insert(shootingInfo);
    }

    @Override
    public List<ShootingResp> list(ShootingReq req) {
        log.info("ShootingService#list,入参：{}", JSON.toJSONString(req));

        PageHelper.startPage(req.getPageNo(), req.getPageSize());

        ShootingInfo query = new ShootingInfo();
        BeanUtils.copyProperties(req, query);
        query.setIsDelete((byte) 0);
        query.setIsEnable((byte) 1);

        List<ShootingInfo> shootingList = shootingInfoMapper.selectByConditions(query);
        return entityToResp(shootingList);
    }

    @Override
    public ShootingResp detail(ShootingReq req) {
        log.info("ShootingService#detail,入参：{}", JSON.toJSONString(req));

        ShootingInfo shootingInfo = shootingInfoMapper.selectByPrimaryKey(req.getId());
        if (shootingInfo == null) {
            return null;
        }

        // 增加浏览次数
        shootingInfoMapper.incrementViewCount(req.getId());

        return entityToResp(shootingInfo);
    }

    @Override
    public List<ShootingResp> myShooting(ShootingReq req) {
        log.info("ShootingService#myShooting,入参：{}", JSON.toJSONString(req));

        PageHelper.startPage(req.getPageNo(), req.getPageSize());

        List<ShootingInfo> shootingList = shootingInfoMapper.selectByUserId(req.getUserId());
        return entityToResp(shootingList);
    }

    @Override
    public void delete(ShootingReq req) {
        log.info("ShootingService#delete,入参：{}", JSON.toJSONString(req));

        ShootingInfo shootingInfo = shootingInfoMapper.selectByPrimaryKey(req.getId());
        if (shootingInfo == null) {
            throw new RuntimeException("拍摄内容不存在");
        }

        // 软删除
        shootingInfo.setIsDelete((byte) 1);
        shootingInfo.setUpdateTime(new Date());
        shootingInfoMapper.updateByPrimaryKey(shootingInfo);
    }

    private List<ShootingResp> entityToResp(List<ShootingInfo> shootingList) {
        List<ShootingResp> respList = new ArrayList<>(shootingList.size());
        for (ShootingInfo shootingInfo : shootingList) {
            respList.add(entityToResp(shootingInfo));
        }
        return respList;
    }

    private ShootingResp entityToResp(ShootingInfo shootingInfo) {
        if (shootingInfo == null) {
            return null;
        }

        ShootingResp resp = new ShootingResp();
        BeanUtils.copyProperties(shootingInfo, resp);

        // 补充用户信息
        if (shootingInfo.getUserId() != null) {
            UserInfo userInfo = userInfoMapper.selectByPrimaryKey(shootingInfo.getUserId());
            if (userInfo != null) {
                resp.setUserNickname(userInfo.getWxNickName());
                resp.setUserAvatar(userInfo.getWxAvatarUrl());
            }
        }

        // 补充项目信息
        if (shootingInfo.getProjectId() != null) {
            ProjectInfo projectInfo = projectInfoMapper.selectByPrimaryKey(shootingInfo.getProjectId());
            if (projectInfo != null) {
                resp.setProjectContent(projectInfo.getContent());
            }
        }

        return resp;
    }
}

