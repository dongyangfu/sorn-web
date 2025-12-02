package com.lvdouwanzi.dao.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import lombok.Data;

@Data
public class ShootingInfo implements Serializable {
    /**
     * 主键ID
     */
    private Long id;

    /**
     * 上传用户ID，关联user_info.id
     */
    private Long userId;

    /**
     * 关联项目ID（可选），关联project_info.id
     */
    private Long projectId;

    /**
     * 标题
     */
    private String title;

    /**
     * 描述
     */
    private String description;

    /**
     * 图片URL列表（逗号分隔的云存储地址），最多9张
     */
    private String imageUrls;

    /**
     * 拍摄地点
     */
    private String location;

    /**
     * 纬度（GCJ-02坐标系）
     */
    private BigDecimal latitude;

    /**
     * 经度（GCJ-02坐标系）
     */
    private BigDecimal longitude;

    /**
     * 浏览次数
     */
    private Integer viewCount;

    /**
     * 是否带水印：0-无水印，1-有水印
     */
    private Byte isWatermark;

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
     * 更新时间
     */
    private Date updateTime;

    /**
     * 创建时间
     */
    private Date createTime;

    private static final long serialVersionUID = 1L;
}

