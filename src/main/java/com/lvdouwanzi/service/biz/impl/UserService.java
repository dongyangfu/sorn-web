package com.lvdouwanzi.service.biz.impl;

import com.alibaba.fastjson.JSON;
import com.lvdouwanzi.dao.entity.UserInfo;
import com.lvdouwanzi.dao.mapper.UserInfoMapper;
import com.lvdouwanzi.pojo.req.UserReq;
import com.lvdouwanzi.pojo.resp.UserResp;
import com.lvdouwanzi.service.biz.IUserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService implements IUserService {

    private final static Logger log = LoggerFactory.getLogger(UserService.class);

    @Autowired
    private UserInfoMapper userInfoMapper;


    @Override
    public UserResp getUser(UserReq userReq) {
        log.info("UserService#getUser,入参：{}", JSON.toJSONString(userReq));
        UserInfo userInfo = userInfoMapper.selectByOpenId(userReq.getOpenId());

        UserResp resp = new UserResp();
        BeanUtils.copyProperties(userInfo, resp);

        return resp;
    }
}
