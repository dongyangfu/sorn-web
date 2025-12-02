package com.lvdouwanzi.service.biz;

import com.lvdouwanzi.pojo.req.ShootingReq;
import com.lvdouwanzi.pojo.resp.ShootingResp;

import java.util.List;

public interface IShootingService {
    /**
     * 上传拍摄内容
     *
     * @param req 请求参数
     */
    void upload(ShootingReq req);

    /**
     * 获取拍摄列表
     *
     * @param req 请求参数
     * @return 拍摄列表
     */
    List<ShootingResp> list(ShootingReq req);

    /**
     * 获取拍摄详情
     *
     * @param req 请求参数
     * @return 拍摄详情
     */
    ShootingResp detail(ShootingReq req);

    /**
     * 获取我的拍摄
     *
     * @param req 请求参数
     * @return 拍摄列表
     */
    List<ShootingResp> myShooting(ShootingReq req);

    /**
     * 删除拍摄
     *
     * @param req 请求参数
     */
    void delete(ShootingReq req);
}

