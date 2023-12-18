package com.lvdouwanzi.service.biz;

import com.lvdouwanzi.pojo.req.NewsReq;
import com.lvdouwanzi.pojo.resp.NewsResp;

import java.util.List;

public interface INewsService {
    // 发布新闻
    void publish(NewsReq req);

    // 搜索新闻
    List<NewsResp> search(NewsReq req);

    // 推荐新闻
    List<NewsResp> recommend(NewsReq req);

    // 新闻详情
    NewsResp detail(NewsReq req);
}
