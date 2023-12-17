package com.lvdouwanzi.controller;

import com.lvdouwanzi.pojo.req.UserReq;
import com.lvdouwanzi.pojo.resp.UserResp;
import com.lvdouwanzi.service.biz.IUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private IUserService userService;

    @RequestMapping("/info")
    public UserResp userInfo(UserReq req) {
        return userService.getUser(req);
    }
}
