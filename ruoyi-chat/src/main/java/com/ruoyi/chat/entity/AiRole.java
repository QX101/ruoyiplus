package com.ruoyi.chat.entity;

import com.ruoyi.common.base.BaseEntity;

/**
 * AI角色实体类
 * 
 * @author ruoyi
 */
public class AiRole extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 角色ID */
    private Long roleId;

    /** 角色名称 */
    private String roleName;

    /** 角色描述 */
    private String roleDescription;

    /** 角色人设（如：职场导师、心理咨询师、创意伙伴） */
    private String rolePersona;

    /** 角色状态（0正常 1禁用） */
    private String status;

    /** 对话风格（0学术严谨 1方言口语 2幽默风趣 3正式商务） */
    private String conversationStyle;

    /** 角色优先级（用于多角色对话时的发言顺序） */
    private Integer priority;

    public Long getRoleId()
    {
        return roleId;
    }

    public void setRoleId(Long roleId)
    {
        this.roleId = roleId;
    }

    public String getRoleName()
    {
        return roleName;
    }

    public void setRoleName(String roleName)
    {
        this.roleName = roleName;
    }

    public String getRoleDescription()
    {
        return roleDescription;
    }

    public void setRoleDescription(String roleDescription)
    {
        this.roleDescription = roleDescription;
    }

    public String getRolePersona()
    {
        return rolePersona;
    }

    public void setRolePersona(String rolePersona)
    {
        this.rolePersona = rolePersona;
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

    public Integer getPriority()
    {
        return priority;
    }

    public void setPriority(Integer priority)
    {
        this.priority = priority;
    }
}