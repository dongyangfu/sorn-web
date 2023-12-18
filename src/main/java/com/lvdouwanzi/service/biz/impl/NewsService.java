package com.lvdouwanzi.service.biz.impl;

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
import java.util.List;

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
        newsInfo.setIsEnable((byte)0);

        newsInfoMapper.insert(newsInfo);
    }

    @Override
    public List<NewsResp> search(NewsReq req) {
        return null;
    }

    @Override
    public List<NewsResp> recommend(NewsReq req) {
        List<NewsInfo> newsInfoList = newsInfoMapper.selectAll();
        List<NewsResp> respList = new ArrayList<>(newsInfoList.size());
        for (NewsInfo newsInfo : newsInfoList) {
            NewsResp newsResp = new NewsResp();
            BeanUtils.copyProperties(newsInfo, newsResp);
            respList.add(newsResp);
        }
        return respList;
    }

    @Override
    public NewsResp detail(NewsReq req) {
        NewsInfo newsInfo = newsInfoMapper.selectByPrimaryKey(req.getId());
        NewsResp newsResp = new NewsResp();
        BeanUtils.copyProperties(newsInfo, newsResp);

        // 补充发布者头像信息 随机头像 或者微信头像
        return newsResp;
    }
}
