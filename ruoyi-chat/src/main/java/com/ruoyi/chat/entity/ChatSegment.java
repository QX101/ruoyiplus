package com.ruoyi.chat.entity;

import com.ruoyi.common.base.BaseEntity;

/**
 * 对话片段实体类
 * 
 * @author ruoyi
 */
public class ChatSegment extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 片段ID */
    private Long segmentId;

    /** 会话ID */
    private Long conversationId;

    /** 片段内容 */
    private String content;

    /** 片段类型 */
    private String segmentType;

    /** 重要性评分 */
    private Double importanceScore;

    public Long getSegmentId()
    {
        return segmentId;
    }

    public void setSegmentId(Long segmentId)
    {
        this.segmentId = segmentId;
    }

    public Long getConversationId()
    {
        return conversationId;
    }

    public void setConversationId(Long conversationId)
    {
        this.conversationId = conversationId;
    }

    public String getContent()
    {
        return content;
    }

    public void setContent(String content)
    {
        this.content = content;
    }

    public String getSegmentType()
    {
        return segmentType;
    }

    public void setSegmentType(String segmentType)
    {
        this.segmentType = segmentType;
    }

    public Double getImportanceScore()
    {
        return importanceScore;
    }

    public void setImportanceScore(Double importanceScore)
    {
        this.importanceScore = importanceScore;
    }
}
