package com.lvdouwanzi.service.biz;

import com.lvdouwanzi.dao.entity.UserInfo;
import com.lvdouwanzi.pojo.req.UserReq;
import com.lvdouwanzi.pojo.resp.UserResp;

public interface IUserService {

    /**
     * 获取用户信息
     *
     * @param userReq 请求
     * @return 用户信息
     */
    UserResp getUser(UserReq userReq);
}
