package com.ruoyi.chat.entity;

import com.ruoyi.common.base.BaseEntity;

/**
 * 对话会话实体类
 * 
 * @author ruoyi
 */
public class ChatConversation extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 会话ID */
    private Long conversationId;

    /** 用户ID */
    private Long userId;

    /** 会话名称 */
    private String conversationName;

    /** 会话状态（0正常 1关闭） */
    private String status;
    
    /** 对话风格（0学术严谨 1方言口语 2幽默风趣 3正式商务） */
    private String conversationStyle;

    public Long getConversationId()
    {
        return conversationId;
    }

    public void setConversationId(Long conversationId)
    {
        this.conversationId = conversationId;
    }

    public Long getUserId()
    {
        return userId;
    }

    public void setUserId(Long userId)
    {
        this.userId = userId;
    }

    public String getConversationName()
    {
        return conversationName;
    }

    public void setConversationName(String conversationName)
    {
        this.conversationName = conversationName;
    }

    public String getStatus()
    {
        return status;
    }

    public void setStatus(String status)
    {
        this.status = status;
    }
    
    public String getConversationStyle()
    {
        return conversationStyle;
    }
    
    public void setConversationStyle(String conversationStyle)
    {
        this.conversationStyle = conversationStyle;
    }
}
