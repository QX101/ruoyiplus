package com.ruoyi.chat.entity;

import com.ruoyi.common.base.BaseEntity;

/**
 * 知识图谱实体类
 * 
 * @author ruoyi
 */
public class KgEntity extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 实体ID */
    private Long entityId;

    /** 实体名称 */
    private String entityName;

    /** 实体类型 */
    private String entityType;

    /** 实体描述 */
    private String description;

    /** 实体权重 */
    private Double weight;

    public Long getEntityId()
    {
        return entityId;
    }

    public void setEntityId(Long entityId)
    {
        this.entityId = entityId;
    }

    public String getEntityName()
    {
        return entityName;
    }

    public void setEntityName(String entityName)
    {
        this.entityName = entityName;
    }

    public String getEntityType()
    {
        return entityType;
    }

    public void setEntityType(String entityType)
    {
        this.entityType = entityType;
    }

    public String getDescription()
    {
        return description;
    }

    public void setDescription(String description)
    {
        this.description = description;
    }

    public Double getWeight()
    {
        return weight;
    }

    public void setWeight(Double weight)
    {
        this.weight = weight;
    }
}
