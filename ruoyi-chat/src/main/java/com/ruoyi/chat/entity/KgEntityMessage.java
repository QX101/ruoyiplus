package com.ruoyi.chat.entity;

import com.ruoyi.common.base.BaseEntity;

/**
 * 实体-消息关联实体类
 * 
 * @author ruoyi
 */
public class KgEntityMessage extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 关联ID */
    private Long associationId;

    /** 实体ID */
    private Long entityId;

    /** 消息ID */
    private Long messageId;

    /** 关联强度 */
    private Double relevance;

    public Long getAssociationId()
    {
        return associationId;
    }

    public void setAssociationId(Long associationId)
    {
        this.associationId = associationId;
    }

    public Long getEntityId()
    {
        return entityId;
    }

    public void setEntityId(Long entityId)
    {
        this.entityId = entityId;
    }

    public Long getMessageId()
    {
        return messageId;
    }

    public void setMessageId(Long messageId)
    {
        this.messageId = messageId;
    }

    public Double getRelevance()
    {
        return relevance;
    }

    public void setRelevance(Double relevance)
    {
        this.relevance = relevance;
    }
}
