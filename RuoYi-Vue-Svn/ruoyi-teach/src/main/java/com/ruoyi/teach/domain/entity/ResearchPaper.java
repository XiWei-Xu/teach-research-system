package com.ruoyi.teach.domain.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 科研论文实体，对应数据库表 research_paper。
 * 每个字段用 @JsonProperty 映射成大驼峰，保证和前端（Title/Author/Code...）的字段名一致。
 */
@Data
public class ResearchPaper implements Serializable {

    @JsonProperty("Id")
    private Integer id;

    /** 论文标题 */
    @JsonProperty("Title")
    private String title;

    /** 作者 */
    @JsonProperty("Author")
    private String author;

    /** 论文类型（期刊论文/会议论文/学位论文...） */
    @JsonProperty("Type")
    private String type;

    /** 论文编号 */
    @JsonProperty("Code")
    private String code;

    /** 发表日期 */
    @JsonProperty("PublishDate")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date publishDate;

    /** 期刊 / 会议名称 */
    @JsonProperty("Journal")
    private String journal;

    /** 主办单位 / 收录机构 */
    @JsonProperty("Orgnization")
    private String orgnization;

    /** 论文级别（SCI/EI/核心/普通...） */
    @JsonProperty("Level")
    private String level;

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
