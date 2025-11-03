package com.ruoyi.chat.service;

import java.util.List;
import com.ruoyi.chat.entity.ChatMessage;
import com.ruoyi.chat.entity.AiRole;

/**
 * 多角色对话Service接口
 * 
 * @author ruoyi
 */
public interface IMultiRoleChatService
{
    /**
     * 根据会话ID获取所有活跃角色
     * 
     * @param conversationId 会话ID
     * @return 活跃角色列表
     */
    public List<AiRole> getActiveRolesByConversationId(Long conversationId);
    
    /**
     * 生成多角色回复
     * 
     * @param conversationId 会话ID
     * @param userMessage 用户输入消息
     * @param activeRoleIds 活跃角色ID列表
     * @return 各角色的回复消息列表
     */
    public List<ChatMessage> generateMultiRoleResponses(Long conversationId, ChatMessage userMessage, List<Long> activeRoleIds);
    
    /**
     * 根据角色ID生成单角色回复
     * 
     * @param conversationId 会话ID
     * @param userMessage 用户输入消息
     * @param roleId 角色ID
     * @return 角色的回复消息
     */
    public ChatMessage generateSingleRoleResponse(Long conversationId, ChatMessage userMessage, Long roleId);
    
    /**
     * 获取对话上下文
     * 
     * @param conversationId 会话ID
     * @param limit 上下文消息数量限制
     * @return 上下文消息列表
     */
    public List<ChatMessage> getConversationContext(Long conversationId, int limit);
    
    /**
     * 切换角色主导权
     * 
     * @param conversationId 会话ID
     * @param roleId 新的主导角色ID
     * @return 结果
     */
    public int switchPrimaryRole(Long conversationId, Long roleId);
    
    /**
     * 获取当前主导角色
     * 
     * @param conversationId 会话ID
     * @return 主导角色信息
     */
    public AiRole getPrimaryRole(Long conversationId);
}