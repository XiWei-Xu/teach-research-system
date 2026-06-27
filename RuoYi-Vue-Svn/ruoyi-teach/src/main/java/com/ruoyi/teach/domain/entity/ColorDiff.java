package com.ruoyi.teach.domain.entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

/**
 * 原始数据（雷达色差数据）实体，对应表 color_diff
 * 字段大小写与数据库列名一致，用 @JsonProperty 做前端字段映射
 */
@Data
public class ColorDiff {
    @JsonProperty("Id")
    private Long id;

    @JsonProperty("Name")
    private String name;

    @JsonProperty("Brightness")
    private Double brightness;

    @JsonProperty("RedGreen")
    private Double redGreen;

    @JsonProperty("YellowBlue")
    private Double yellowBlue;

    /** 图片，base64 字符串（longtext） */
    @JsonProperty("Image")
    private String image;
}
