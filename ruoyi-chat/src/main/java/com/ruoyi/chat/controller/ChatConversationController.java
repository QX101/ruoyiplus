package com.ruoyi.chat.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.chat.entity.ChatConversation;
import com.ruoyi.chat.service.IChatConversationService;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 聊天会话Controller
 * 
 * @author ruoyi
 */
@RestController
@RequestMapping("/chat/conversation")
public class ChatConversationController extends com.ruoyi.framework.web.base.BaseController
{
    @Autowired
    private IChatConversationService chatConversationService;

    /**
     * 查询聊天会话列表
     */
    @GetMapping("/list")
    public TableDataInfo list(ChatConversation chatConversation)
    {
        startPage();
        List<ChatConversation> list = chatConversationService.selectChatConversationList(chatConversation);
        return getDataTable(list);
    }

    /**
     * 新增聊天会话
     */
    @PostMapping("/add")
    public AjaxResult add(@RequestBody ChatConversation chatConversation)
    {
        // 设置默认对话风格为学术严谨
        if (chatConversation.getConversationStyle() == null || chatConversation.getConversationStyle().isEmpty()) {
            chatConversation.setConversationStyle("0");
        }
        return toAjax(chatConversationService.insertChatConversation(chatConversation));
    }

    /**
     * 修改聊天会话
     */
    @PostMapping("/edit")
    public AjaxResult edit(@RequestBody ChatConversation chatConversation)
    {
        return toAjax(chatConversationService.updateChatConversation(chatConversation));
    }

    /**
     * 删除聊天会话
     */
    @PostMapping("/remove")
    public AjaxResult remove(@RequestParam("ids") String ids)
    {
        return toAjax(chatConversationService.deleteChatConversationByIds(ids));
    }

    /**
     * 查询用户的所有会话
     */
    @GetMapping("/byUser")
    public AjaxResult byUser(@RequestParam("userId") Long userId)
    {
        List<ChatConversation> list = chatConversationService.selectChatConversationByUserId(userId);
        return AjaxResult.success(list);
    }

    /**
     * 查询会话详情
     */
    @GetMapping("/detail")
    public AjaxResult detail(@RequestParam("conversationId") Long conversationId)
    {
        ChatConversation conversation = chatConversationService.selectChatConversationById(conversationId);
        if (conversation != null) {
            return AjaxResult.success(conversation);
        } else {
            return AjaxResult.error("未找到该会话");
        }
    }
}