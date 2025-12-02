package com.lvdouwanzi.controller;

import com.lvdouwanzi.pojo.common.ResponseResult;
import com.lvdouwanzi.pojo.req.ShootingReq;
import com.lvdouwanzi.pojo.resp.ShootingResp;
import com.lvdouwanzi.service.biz.IShootingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/shooting")
public class ShootingController {

    @Autowired
    private IShootingService shootingService;

    /**
     * 上传拍摄内容
     */
    @RequestMapping("/upload")
    public ResponseResult<Void> upload(ShootingReq req) {
        shootingService.upload(req);
        return ResponseResult.successVoid("上传成功");
    }

    /**
     * 获取拍摄列表
     */
    @RequestMapping("/list")
    public ResponseResult<List<ShootingResp>> list(ShootingReq req) {
        List<ShootingResp> list = shootingService.list(req);
        return ResponseResult.success(list);
    }

    /**
     * 获取拍摄详情
     */
    @RequestMapping("/detail")
    public ResponseResult<ShootingResp> detail(ShootingReq req) {
        ShootingResp detail = shootingService.detail(req);
        return ResponseResult.success(detail);
    }

    /**
     * 获取我的拍摄
     */
    @RequestMapping("/my")
    public ResponseResult<List<ShootingResp>> myShooting(ShootingReq req) {
        List<ShootingResp> list = shootingService.myShooting(req);
        return ResponseResult.success(list);
    }

    /**
     * 删除拍摄
     */
    @RequestMapping("/delete")
    public ResponseResult<Void> delete(ShootingReq req) {
        shootingService.delete(req);
        return ResponseResult.successVoid("删除成功");
    }
}

