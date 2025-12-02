package com.lvdouwanzi.dao.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import lombok.Data;

@Data
public class ProjectInfo implements Serializable {
    /**
     * 主键ID
     */
    private Long id;

    /**
     * 发布用户ID，关联user_info.id
     */
    private Long userId;

    /**
     * 项目类型：1-发包，2-承接
     */
    private Byte projectType;

    /**
     * 省份
     */
    private String province;

    /**
     * 城市
     */
    private String city;

    /**
     * 区县
     */
    private String district;

    /**
     * 纬度（GCJ-02坐标系）
     */
    private BigDecimal latitude;

    /**
     * 经度（GCJ-02坐标系）
     */
    private BigDecimal longitude;

    /**
     * 职业类别（发包方和承接方都可选）
     */
    private String category;

    /**
     * 项目描述，约50字
     */
    private String content;

    /**
     * 补充信息
     */
    private String extra;

    /**
     * 联系电话（发包方和承接方都可选）
     */
    private String phone;

    /**
     * 图片URL列表（JSON格式），最多9张
     */
    private String imageUrls;

    /**
     * 状态：0-待审核，1-已发布，2-已下架
     */
    private Byte status;

    /**
     * 是否启用：0-禁用，1-启用
     */
    private Byte isEnable;

    /**
     * 是否删除：0-未删除，1-已删除
     */
    private Byte isDelete;

    /**
     * 浏览次数
     */
    private Integer viewCount;

    /**
     * 更新时间
     */
    private Date updateTime;

    /**
     * 创建时间
     */
    private Date createTime;

    private static final long serialVersionUID = 1L;
}

