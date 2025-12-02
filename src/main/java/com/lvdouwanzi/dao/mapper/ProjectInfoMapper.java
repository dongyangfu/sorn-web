package com.lvdouwanzi.dao.mapper;

import com.lvdouwanzi.dao.entity.ProjectInfo;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface ProjectInfoMapper {
    /**
     * 根据主键删除
     */
    int deleteByPrimaryKey(Long id);

    /**
     * 插入记录
     */
    int insert(ProjectInfo record);

    /**
     * 根据主键查询
     */
    ProjectInfo selectByPrimaryKey(Long id);

    /**
     * 根据条件查询列表
     */
    List<ProjectInfo> selectByConditions(ProjectInfo record);

    /**
     * 根据用户ID查询项目列表
     */
    List<ProjectInfo> selectByUserId(@Param("userId") Long userId);

    /**
     * 根据省份和类型查询项目列表（用于地图标记点）
     */
    List<ProjectInfo> selectByProvinceAndType(@Param("province") String province, 
                                               @Param("city") String city,
                                               @Param("projectType") Byte projectType);

    /**
     * 根据省份查询弹幕列表（用于首页弹幕）
     */
    List<ProjectInfo> selectBulletsByProvince(@Param("province") String province, 
                                               @Param("limit") Integer limit);

    /**
     * 更新记录
     */
    int updateByPrimaryKey(ProjectInfo record);

    /**
     * 增加浏览次数
     */
    int incrementViewCount(@Param("id") Long id);
}

