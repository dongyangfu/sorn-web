package com.lvdouwanzi.service.biz.impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.lvdouwanzi.dao.entity.NewsInfo;
import com.lvdouwanzi.dao.mapper.NewsInfoMapper;
import com.lvdouwanzi.pojo.req.NewsReq;
import com.lvdouwanzi.pojo.resp.NewsResp;
import com.lvdouwanzi.service.biz.INewsService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class NewsService implements INewsService {
    private final static Logger log = LoggerFactory.getLogger(NewsService.class);

    @Autowired
    private NewsInfoMapper newsInfoMapper;

    @Override
    public void publish(NewsReq req) {
        // 敏感词校验

        // 用户校验

        // 发布内容手机号校验

        //
        NewsInfo newsInfo = new NewsInfo();
        BeanUtils.copyProperties(req, newsInfo);
        newsInfo.setIsEnable((byte) 0);

        newsInfoMapper.insert(newsInfo);
    }

    @Override
    public List<NewsResp> search(NewsReq req) {
        NewsInfo newsInfo = new NewsInfo();
        BeanUtils.copyProperties(req, newsInfo);

        // 不使用分頁，返回全部数据
        List<NewsInfo> searchNewsList = newsInfoMapper.selectByConditions(newsInfo);

        return this.entityToResp(searchNewsList);
    }

    @Override
    public Map<String, Object> recommend(NewsReq req) {
        // 使用分页
        PageHelper.startPage(req.getPageNum(), req.getPageSize());
        List<NewsInfo> newsInfoList = newsInfoMapper.selectAll();

        PageInfo<NewsInfo> pageInfo = new PageInfo<>(newsInfoList);
        List<NewsResp> ansList = this.entityToResp(newsInfoList);

        Map<String, Object> resultMap = new HashMap<>(4);
        resultMap.put("pageNum", pageInfo.getPageNum());
        resultMap.put("pageSize", pageInfo.getPageSize());
        resultMap.put("data", ansList);
        return resultMap;
    }

    @Override
    public NewsResp detail(NewsReq req) {
        NewsInfo newsInfo = newsInfoMapper.selectByPrimaryKey(req.getId());

        return this.entityToResp(newsInfo);
    }


    private List<NewsResp> entityToResp(List<NewsInfo> newsInfoList) {
        List<NewsResp> respList = new ArrayList<>(newsInfoList.size());
        for (NewsInfo newsInfo : newsInfoList) {
            respList.add(this.entityToResp(newsInfo));
        }

        return respList;
    }


    private NewsResp entityToResp(NewsInfo newsInfo) {
        NewsResp newsResp = new NewsResp();
        BeanUtils.copyProperties(newsInfo, newsResp);

        // 补充发布者头像信息 随机头像 或者微信头像
        return newsResp;
    }
}
