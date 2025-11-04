package com.ruoyi.chat.entity;

import com.ruoyi.common.base.BaseEntity;

/**
 * 审查结果实体类
 * 
 * @author ruoyi
 */
public class ChatReviewResult extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 结果ID */
    private Long resultId;

    /** 消息ID */
    private Long messageId;

    /** 审查类型（political:政治敏感, privacy:隐私泄露, extreme_emotion:极端情绪, logic_error:逻辑错误, comprehensive:综合审查） */
    private String reviewType;

    /** 风险级别（0:无风险, 1:低风险, 2:中风险, 3:高风险） */
    private Integer riskLevel;

    /** 违反的规则 */
    private String violatedRules;

    /** 包含的敏感词 */
    private String sensitiveWords;

    /** 原始内容 */
    private String originalContent;

    /** 调整后的内容 */
    private String adjustedContent;

    /** 采取的行动（block:阻断, adjust:调整, warn:警告） */
    private String actionTaken;

    public Long getResultId()
    {
        return resultId;
    }

    public void setResultId(Long resultId)
    {
        this.resultId = resultId;
    }

    public Long getMessageId()
    {
        return messageId;
    }

    public void setMessageId(Long messageId)
    {
        this.messageId = messageId;
    }

    public String getReviewType()
    {
        return reviewType;
    }

    public void setReviewType(String reviewType)
    {
        this.reviewType = reviewType;
    }

    public Integer getRiskLevel()
    {
        return riskLevel;
    }

    public void setRiskLevel(Integer riskLevel)
    {
        this.riskLevel = riskLevel;
    }

    public String getViolatedRules()
    {
        return violatedRules;
    }

    public void setViolatedRules(String violatedRules)
    {
        this.violatedRules = violatedRules;
    }

    public String getSensitiveWords()
    {
        return sensitiveWords;
    }

    public void setSensitiveWords(String sensitiveWords)
    {
        this.sensitiveWords = sensitiveWords;
    }

    public String getOriginalContent()
    {
        return originalContent;
    }

    public void setOriginalContent(String originalContent)
    {
        this.originalContent = originalContent;
    }

    public String getAdjustedContent()
    {
        return adjustedContent;
    }

    public void setAdjustedContent(String adjustedContent)
    {
        this.adjustedContent = adjustedContent;
    }

    public String getActionTaken()
    {
        return actionTaken;
    }

    public void setActionTaken(String actionTaken)
    {
        this.actionTaken = actionTaken;
    }
}