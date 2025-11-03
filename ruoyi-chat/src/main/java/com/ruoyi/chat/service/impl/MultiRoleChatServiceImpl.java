package com.ruoyi.chat.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.chat.entity.ChatMessage;
import com.ruoyi.chat.entity.AiRole;
import com.ruoyi.chat.service.IMultiRoleChatService;
import com.ruoyi.chat.service.IChatMessageService;
import com.ruoyi.chat.service.IAiRoleService;

/**
 * 多角色对话Service业务层处理
 * 
 * @author ruoyi
 */
@Service
public class MultiRoleChatServiceImpl implements IMultiRoleChatService
{
    @Autowired
    private IChatMessageService chatMessageService;
    
    @Autowired
    private IAiRoleService aiRoleService;

    /**
     * 根据会话ID获取所有活跃角色
     * 
     * @param conversationId 会话ID
     * @return 活跃角色列表
     */
    @Override
    public List<AiRole> getActiveRolesByConversationId(Long conversationId)
    {
        return aiRoleService.selectAiRolesByConversationId(conversationId);
    }
    
    /**
     * 生成多角色回复
     * 
     * @param conversationId 会话ID
     * @param userMessage 用户输入消息
     * @param activeRoleIds 活跃角色ID列表
     * @return 各角色的回复消息列表
     */
    @Override
    public List<ChatMessage> generateMultiRoleResponses(Long conversationId, ChatMessage userMessage, List<Long> activeRoleIds)
    {
        List<ChatMessage> responses = new ArrayList<>();
        
        // 保存用户消息
        chatMessageService.insertChatMessage(userMessage);
        
        // 获取所有活跃角色
        List<AiRole> activeRoles = aiRoleService.selectAiRolesByConversationId(conversationId)
            .stream()
            .filter(role -> activeRoleIds.contains(role.getRoleId()))
            .sorted((r1, r2) -> r1.getPriority().compareTo(r2.getPriority()))
            .collect(Collectors.toList());
        
        // 为每个活跃角色生成回复
        for (AiRole role : activeRoles)
        {
            ChatMessage response = generateSingleRoleResponse(conversationId, userMessage, role.getRoleId());
            responses.add(response);
        }
        
        return responses;
    }
    
    /**
     * 根据角色ID生成单角色回复
     * 
     * @param conversationId 会话ID
     * @param userMessage 用户输入消息
     * @param roleId 角色ID
     * @return 角色的回复消息
     */
    @Override
    public ChatMessage generateSingleRoleResponse(Long conversationId, ChatMessage userMessage, Long roleId)
    {
        // 获取角色信息
        AiRole role = aiRoleService.selectAiRoleById(roleId);
        
        // 获取对话上下文
        List<ChatMessage> context = getConversationContext(conversationId, 20);
        
        // 构建角色回复（这里需要根据实际的AI模型调用逻辑来实现）
        String responseContent = buildRoleResponse(context, userMessage, role);
        
        // 创建回复消息对象
        ChatMessage response = new ChatMessage();
        response.setConversationId(conversationId);
        response.setUserId(userMessage.getUserId());
        response.setSenderType("1"); // 系统消息
        response.setMessageType("0"); // 文本消息
        response.setContent(responseContent);
        response.setRoleId(roleId);
        response.setConversationStyle(role.getConversationStyle());
        
        // 保存回复消息
        chatMessageService.insertChatMessage(response);
        
        return response;
    }
    
    /**
     * 获取对话上下文
     * 
     * @param conversationId 会话ID
     * @param limit 上下文消息数量限制
     * @return 上下文消息列表
     */
    @Override
    public List<ChatMessage> getConversationContext(Long conversationId, int limit)
    {
        List<ChatMessage> allMessages = chatMessageService.selectChatMessageByConversationId(conversationId);
        
        // 返回最近的limit条消息
        int startIndex = Math.max(0, allMessages.size() - limit);
        return allMessages.subList(startIndex, allMessages.size());
    }
    
    /**
     * 切换角色主导权
     * 
     * @param conversationId 会话ID
     * @param roleId 新的主导角色ID
     * @return 结果
     */
    @Override
    public int switchPrimaryRole(Long conversationId, Long roleId)
    {
        // 这里需要实现切换主导角色的逻辑
        // 可以在会话表中添加一个primary_role_id字段来记录当前主导角色
        // 然后更新该字段的值
        return 1; // 暂时返回成功
    }
    
    /**
     * 获取当前主导角色
     * 
     * @param conversationId 会话ID
     * @return 主导角色信息
     */
    @Override
    public AiRole getPrimaryRole(Long conversationId)
    {
        // 这里需要实现获取当前主导角色的逻辑
        // 可以从会话表中获取primary_role_id字段，然后查询对应的角色信息
        return null; // 暂时返回null
    }
    
    /**
     * 构建角色回复
     * 
     * @param context 对话上下文
     * @param userMessage 用户消息
     * @param role 角色信息
     * @return 角色回复内容
     */
    private String buildRoleResponse(List<ChatMessage> context, ChatMessage userMessage, AiRole role)
    {
        // 这里需要根据实际的AI模型调用逻辑来实现
        // 目前只是一个简单的示例
        String persona = role.getRolePersona();
        String content = userMessage.getContent();
        
        // 简单的回复生成逻辑
        return String.format("[角色：%s] 收到您的消息：%s\n\n根据我的人设%s，我来为您提供帮助。", 
            role.getRoleName(), content, persona);
    }
}