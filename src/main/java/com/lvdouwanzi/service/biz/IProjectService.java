package com.lvdouwanzi.service.biz;

import com.lvdouwanzi.pojo.req.ProjectReq;
import com.lvdouwanzi.pojo.resp.ProjectResp;

import java.util.List;
import java.util.Map;

public interface IProjectService {
    /**
     * 发布项目
     *
     * @param req 请求参数
     */
    void publish(ProjectReq req);

    /**
     * 获取项目列表
     *
     * @param req 请求参数
     * @return 项目列表
     */
    List<ProjectResp> list(ProjectReq req);

    /**
     * 获取项目详情
     *
     * @param req 请求参数
     * @return 项目详情
     */
    ProjectResp detail(ProjectReq req);

    /**
     * 获取地图标记点数据
     *
     * @param req 请求参数
     * @return 标记点列表
     */
    List<ProjectResp> getMapMarkers(ProjectReq req);

    /**
     * 获取弹幕列表（从项目表查询）
     *
     * @param req 请求参数
     * @return 弹幕列表
     */
    List<ProjectResp> getBullets(ProjectReq req);

    /**
     * 获取省份统计数据
     *
     * @return 统计数据
     */
    Map<String, Object> getStatistics();

    /**
     * 更新项目
     *
     * @param req 请求参数
     */
    void update(ProjectReq req);

    /**
     * 删除项目
     *
     * @param req 请求参数
     */
    void delete(ProjectReq req);
}

