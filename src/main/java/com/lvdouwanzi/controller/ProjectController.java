package com.lvdouwanzi.controller;

import com.lvdouwanzi.pojo.common.ResponseResult;
import com.lvdouwanzi.pojo.req.ProjectReq;
import com.lvdouwanzi.pojo.resp.ProjectResp;
import com.lvdouwanzi.service.biz.IProjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/project")
public class ProjectController {

    @Autowired
    private IProjectService projectService;

    /**
     * 发布项目
     */
    @RequestMapping("/publish")
    public ResponseResult<Void> publish(ProjectReq req) {
        projectService.publish(req);
        return ResponseResult.successVoid("发布成功");
    }

    /**
     * 获取项目列表
     */
    @RequestMapping("/list")
    public ResponseResult<List<ProjectResp>> list(ProjectReq req) {
        List<ProjectResp> list = projectService.list(req);
        return ResponseResult.success(list);
    }

    /**
     * 获取项目详情
     */
    @RequestMapping("/detail")
    public ResponseResult<ProjectResp> detail(ProjectReq req) {
        ProjectResp detail = projectService.detail(req);
        return ResponseResult.success(detail);
    }

    /**
     * 获取地图标记点数据
     */
    @RequestMapping("/map/markers")
    public ResponseResult<List<ProjectResp>> getMapMarkers(ProjectReq req) {
        List<ProjectResp> markers = projectService.getMapMarkers(req);
        return ResponseResult.success(markers);
    }

    /**
     * 获取弹幕列表
     */
    @RequestMapping("/map/bullets")
    public ResponseResult<List<ProjectResp>> getBullets(ProjectReq req) {
        List<ProjectResp> bullets = projectService.getBullets(req);
        return ResponseResult.success(bullets);
    }

    /**
     * 获取省份统计数据
     */
    @RequestMapping("/statistics")
    public ResponseResult<Map<String, Object>> getStatistics() {
        Map<String, Object> statistics = projectService.getStatistics();
        return ResponseResult.success(statistics);
    }

    /**
     * 更新项目
     */
    @RequestMapping("/update")
    public ResponseResult<Void> update(ProjectReq req) {
        projectService.update(req);
        return ResponseResult.successVoid("更新成功");
    }

    /**
     * 删除项目
     */
    @RequestMapping("/delete")
    public ResponseResult<Void> delete(ProjectReq req) {
        projectService.delete(req);
        return ResponseResult.successVoid("删除成功");
    }
}

