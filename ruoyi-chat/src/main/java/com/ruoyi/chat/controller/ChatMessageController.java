package com.ruoyi.chat.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.chat.entity.ChatMessage;
import com.ruoyi.chat.service.IChatMessageService;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 聊天消息Controller
 * 
 * @author ruoyi
 */
@RestController
@RequestMapping("/chat/message")
public class ChatMessageController extends com.ruoyi.framework.web.base.BaseController
{
    @Autowired
    private IChatMessageService chatMessageService;

    /**
     * 查询聊天消息列表
     */
    @GetMapping("/list")
    public TableDataInfo list(ChatMessage chatMessage)
    {
        startPage();
        List<ChatMessage> list = chatMessageService.selectChatMessageList(chatMessage);
        return getDataTable(list);
    }

    /**
     * 新增聊天消息
     */
    @PostMapping("/add")
    public AjaxResult add(@RequestBody ChatMessage chatMessage)
    {
        return toAjax(chatMessageService.insertChatMessage(chatMessage));
    }

    /**
     * 修改聊天消息
     */
    @PostMapping("/edit")
    public AjaxResult edit(@RequestBody ChatMessage chatMessage)
    {
        return toAjax(chatMessageService.updateChatMessage(chatMessage));
    }

    /**
     * 删除聊天消息
     */
    @PostMapping("/remove")
    public AjaxResult remove(@RequestParam("ids") String ids)
    {
        return toAjax(chatMessageService.deleteChatMessageByIds(ids));
    }

    /**
     * 查询会话中的所有消息
     */
    @GetMapping("/byConversation")
    public AjaxResult byConversation(@RequestParam("conversationId") Long conversationId)
    {
        List<ChatMessage> list = chatMessageService.selectChatMessageByConversationId(conversationId);
        return AjaxResult.success(list);
    }

    /**
     * 查询用户的所有消息
     */
    @GetMapping("/byUser")
    public AjaxResult byUser(@RequestParam("userId") Long userId)
    {
        List<ChatMessage> list = chatMessageService.selectChatMessageByUserId(userId);
        return AjaxResult.success(list);
    }

    /**
     * 批量新增聊天消息
     */
    @PostMapping("/batchAdd")
    public AjaxResult batchAdd(@RequestBody List<ChatMessage> chatMessageList)
    {
        return toAjax(chatMessageService.batchInsertChatMessage(chatMessageList));
    }
}