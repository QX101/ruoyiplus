package com.ruoyi.chat.entity;

import com.ruoyi.common.base.BaseEntity;

/**
 * 行业敏感词库实体类
 * 
 * @author ruoyi
 */
public class ChatIndustrySensitive extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 行业敏感词ID */
    private Long industryWordId;

    /** 行业类型（如医疗、金融、教育等） */
    private String industryType;

    /** 敏感词内容 */
    private String wordContent;

    /** 敏感级别（1:低风险, 2:中风险, 3:高风险） */
    private Integer level;

    /** 状态（0正常 1禁用） */
    private String status;

    public Long getIndustryWordId()
    {
        return industryWordId;
    }

    public void setIndustryWordId(Long industryWordId)
    {
        this.industryWordId = industryWordId;
    }

    public String getIndustryType()
    {
        return industryType;
    }

    public void setIndustryType(String industryType)
    {
        this.industryType = industryType;
    }

    public String getWordContent()
    {
        return wordContent;
    }

    public void setWordContent(String wordContent)
    {
        this.wordContent = wordContent;
    }

    public Integer getLevel()
    {
        return level;
    }

    public void setLevel(Integer level)
    {
        this.level = level;
    }

    public String getStatus()
    {
        return status;
    }

    public void setStatus(String status)
    {
        this.status = status;
    }
}