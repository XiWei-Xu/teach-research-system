package com.ruoyi.teach.domain.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 报警器定位实体，对应数据库表 falldown_location（地图标点 / 热力图用）。
 */
@Data
public class FalldownLocation implements Serializable {

    @JsonProperty("Id")
    private Long id;

    /** 设备编号 */
    @JsonProperty("DeviceCode")
    private String deviceCode;

    /** 状态 */
    @JsonProperty("Status")
    private String status;

    /** 经度 */
    @JsonProperty("Lon")
    private BigDecimal lon;

    /** 纬度 */
    @JsonProperty("Lat")
    private BigDecimal lat;

    @JsonProperty("Remark")
    private String remark;

    @JsonProperty("UpdateTime")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date updateTime;

}
