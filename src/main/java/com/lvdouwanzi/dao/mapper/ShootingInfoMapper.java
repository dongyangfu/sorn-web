package com.lvdouwanzi.dao.mapper;

import com.lvdouwanzi.dao.entity.ShootingInfo;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface ShootingInfoMapper {
    /**
     * 根据主键删除
     */
    int deleteByPrimaryKey(Long id);

    /**
     * 插入记录
     */
    int insert(ShootingInfo record);

    /**
     * 根据主键查询
     */
    ShootingInfo selectByPrimaryKey(Long id);

    /**
     * 根据条件查询列表
     */
    List<ShootingInfo> selectByConditions(ShootingInfo record);

    /**
     * 根据用户ID查询拍摄列表
     */
    List<ShootingInfo> selectByUserId(@Param("userId") Long userId);

    /**
     * 根据项目ID查询拍摄列表
     */
    List<ShootingInfo> selectByProjectId(@Param("projectId") Long projectId);

    /**
     * 更新记录
     */
    int updateByPrimaryKey(ShootingInfo record);

    /**
     * 增加浏览次数
     */
    int incrementViewCount(@Param("id") Long id);
}

