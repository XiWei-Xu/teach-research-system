package com.ruoyi.teach.domain.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 科研项目信息实体，对应数据库表 project_info。
 * 每个字段用 @JsonProperty 映射成大驼峰，保证和前端（PrjName/PrjCode...）的字段名一致。
 */
@Data
public class TeachProjectInfo implements Serializable {

    @JsonProperty("Id")
    private Integer id;

    @JsonProperty("PrjName")
    private String prjName;

    @JsonProperty("PrjCode")
    private String prjCode;

    @JsonProperty("PrjType")
    private Long prjType;

    @JsonProperty("PrjStatus")
    private String prjStatus;

    @JsonProperty("PrjDesc")
    private String prjDesc;

    @JsonProperty("StartDate")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date startDate;

    @JsonProperty("EndDate")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date endDate;

    @JsonProperty("Manager")
    private String manager;

    @JsonProperty("Money")
    private Integer money;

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
