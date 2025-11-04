package com.ruoyi.chat.entity;

import com.ruoyi.common.base.BaseEntity;

/**
 * 敏感词库实体类
 * 
 * @author ruoyi
 */
public class ChatSensitiveWord extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 敏感词ID */
    private Long wordId;

    /** 敏感词类型（political:政治敏感, privacy:隐私泄露, extreme_emotion:极端情绪, logic_error:逻辑错误, custom:自定义） */
    private String wordType;

    /** 敏感词内容 */
    private String wordContent;

    /** 敏感级别（1:低风险, 2:中风险, 3:高风险） */
    private Integer level;

    /** 自定义分类 */
    private String category;

    /** 状态（0正常 1禁用） */
    private String status;

    public Long getWordId()
    {
        return wordId;
    }

    public void setWordId(Long wordId)
    {
        this.wordId = wordId;
    }

    public String getWordType()
    {
        return wordType;
    }

    public void setWordType(String wordType)
    {
        this.wordType = wordType;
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

    public String getCategory()
    {
        return category;
    }

    public void setCategory(String category)
    {
        this.category = category;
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