package com.ruoyi.teach.domain.dto.vo;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.io.Serializable;

/**
 * 科研业绩点排行项：按科研人员（论文作者 / 项目负责人）聚合出的一行统计数据。
 * 字段用大驼峰对齐前端取值习惯。
 */
@Data
public class ResearchCreditVo implements Serializable {

    /** 名次（1 开始，按总业绩点降序） */
    @JsonProperty("Rank")
    private Integer rank;

    /** 科研人员姓名 */
    @JsonProperty("Person")
    private String person;

    /** 论文篇数 */
    @JsonProperty("PaperCount")
    private Integer paperCount = 0;

    /** 论文业绩点 */
    @JsonProperty("PaperPoints")
    private Integer paperPoints = 0;

    /** 项目个数 */
    @JsonProperty("ProjectCount")
    private Integer projectCount = 0;

    /** 项目业绩点 */
    @JsonProperty("ProjectPoints")
    private Integer projectPoints = 0;

    /** 总业绩点 = 论文业绩点 + 项目业绩点 */
    @JsonProperty("TotalPoints")
    private Integer totalPoints = 0;

}
