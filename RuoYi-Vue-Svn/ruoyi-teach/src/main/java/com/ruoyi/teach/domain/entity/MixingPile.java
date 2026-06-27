package com.ruoyi.teach.domain.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 搅拌桩施工监测实体，对应数据库表 mixing_pile。
 * 字段用 @JsonProperty 映射成大驼峰，和前端字段名（PileNo/Location...）一致。
 */
@Data
public class MixingPile implements Serializable {

    @JsonProperty("Id")
    private Integer id;

    /** 桩号（唯一） */
    @JsonProperty("PileNo")
    private String pileNo;

    /** 施工位置 / 区域 */
    @JsonProperty("Location")
    private String location;

    /** 桩深（米） */
    @JsonProperty("Depth")
    private BigDecimal depth;

    /** 桩径（毫米） */
    @JsonProperty("Diameter")
    private Integer diameter;

    /** 水泥用量（千克） */
    @JsonProperty("CementUsage")
    private BigDecimal cementUsage;

    /** 状态：0待施工 / 1施工中 / 2已完成 */
    @JsonProperty("Status")
    private String status;

    /** 施工人员 */
    @JsonProperty("Constructor")
    private String constructor;

    /** 施工日期 */
    @JsonProperty("ConstructDate")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date constructDate;

    @JsonProperty("Remark")
    private String remark;

    @JsonProperty("CreateBy")
    private String createBy;

    @JsonProperty("UpdateBy")
    private String updateBy;

    @JsonProperty("CreateTime")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;

    @JsonProperty("UpdateTime")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date updateTime;

    @JsonProperty("DeleteTime")
    private Date deleteTime;

}
