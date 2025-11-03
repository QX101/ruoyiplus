package com.ruoyi.chat.controller;

import java.util.List;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import com.ruoyi.common.base.AjaxResult;
import com.ruoyi.chat.entity.ChatMessage;
import com.ruoyi.chat.entity.AiRole;
import com.ruoyi.chat.service.IMultiRoleChatService;
import com.ruoyi.chat.service.IAiRoleService;

/**
 * 多角色对话Controller
 * 
 * @author ruoyi
 */
@Controller
@RequestMapping("/chat/multiRole")
public class MultiRoleChatController
{
    @Autowired
    private IMultiRoleChatService multiRoleChatService;
    
    @Autowired
    private IAiRoleService aiRoleService;

    /**
     * 获取会话中的活跃角色
     */
    @GetMapping("/activeRoles")
    @ResponseBody
    public List<AiRole> getActiveRoles(Long conversationId)
    {
        return multiRoleChatService.getActiveRolesByConversationId(conversationId);
    }
    
    /**
     * 发送多角色对话消息
     */
    @PostMapping("/sendMessage")
    @ResponseBody
    public List<ChatMessage> sendMessage(ChatMessage userMessage, String activeRoleIds)
    {
        // 解析活跃角色ID列表
        List<Long> roleIds = activeRoleIds != null ? 
            java.util.Arrays.stream(activeRoleIds.split(","))
                .map(Long::parseLong)
                .collect(Collectors.toList()) : 
            null;
        
        // 生成多角色回复
        return multiRoleChatService.generateMultiRoleResponses(userMessage.getConversationId(), userMessage, roleIds);
    }
    
    /**
     * 发送单角色对话消息
     */
    @PostMapping("/sendSingleRoleMessage")
    @ResponseBody
    public ChatMessage sendSingleRoleMessage(ChatMessage userMessage, Long roleId)
    {
        // 生成单角色回复
        return multiRoleChatService.generateSingleRoleResponse(userMessage.getConversationId(), userMessage, roleId);
    }
    
    /**
     * 切换角色主导权
     */
    @PostMapping("/switchPrimaryRole")
    @ResponseBody
    public AjaxResult switchPrimaryRole(Long conversationId, Long roleId)
    {
        int result = multiRoleChatService.switchPrimaryRole(conversationId, roleId);
        return result > 0 ? AjaxResult.success() : AjaxResult.error("切换主导角色失败");
    }
    
    /**
     * 获取当前主导角色
     */
    @GetMapping("/getPrimaryRole")
    @ResponseBody
    public AiRole getPrimaryRole(Long conversationId)
    {
        return multiRoleChatService.getPrimaryRole(conversationId);
    }
    
    /**
     * 获取对话上下文
     */
    @GetMapping("/getContext")
    @ResponseBody
    public List<ChatMessage> getContext(Long conversationId, int limit)
    {
        return multiRoleChatService.getConversationContext(conversationId, limit);
    }
}