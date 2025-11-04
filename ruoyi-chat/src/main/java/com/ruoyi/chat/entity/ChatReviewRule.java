package com.ruoyi.chat.entity;

import com.ruoyi.common.base.BaseEntity;

/**
 * 审查规则实体类
 * 
 * @author ruoyi
 */
public class ChatReviewRule extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 规则ID */
    private Long ruleId;

    /** 规则名称 */
    private String ruleName;

    /** 规则类型（political:政治敏感, privacy:隐私泄露, extreme_emotion:极端情绪, logic_error:逻辑错误, custom:自定义） */
    private String ruleType;

    /** 触发阈值 */
    private Integer threshold;

    /** 处理方式（block:阻断, adjust:调整, warn:警告） */
    private String action;

    /** 规则描述 */
    private String description;

    /** 状态（0正常 1禁用） */
    private String status;

    public Long getRuleId()
    {
        return ruleId;
    }

    public void setRuleId(Long ruleId)
    {
        this.ruleId = ruleId;
    }

    public String getRuleName()
    {
        return ruleName;
    }

    public void setRuleName(String ruleName)
    {
        this.ruleName = ruleName;
    }

    public String getRuleType()
    {
        return ruleType;
    }

    public void setRuleType(String ruleType)
    {
        this.ruleType = ruleType;
    }

    public Integer getThreshold()
    {
        return threshold;
    }

    public void setThreshold(Integer threshold)
    {
        this.threshold = threshold;
    }

    public String getAction()
    {
        return action;
    }

    public void setAction(String action)
    {
        this.action = action;
    }

    public String getDescription()
    {
        return description;
    }

    public void setDescription(String description)
    {
        this.description = description;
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