package com.lvdouwanzi.controller;

import com.lvdouwanzi.pojo.req.NewsReq;
import com.lvdouwanzi.pojo.resp.NewsResp;
import com.lvdouwanzi.service.biz.INewsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/news")
public class NewsController {

    @Autowired
    private INewsService newsService;


    @RequestMapping("/publish")
    private void publish(NewsReq req) {
        newsService.publish(req);
    }

    @RequestMapping("/search")
    private List<NewsResp> search(NewsReq req) {
        return newsService.search(req);
    }

    @RequestMapping("/recommend")
    private Map<String, Object> recommend(NewsReq req) {
        return newsService.recommend(req);
    }

    @RequestMapping("/detail")
    private NewsResp detail(NewsReq req) {
        return newsService.detail(req);
    }
}
