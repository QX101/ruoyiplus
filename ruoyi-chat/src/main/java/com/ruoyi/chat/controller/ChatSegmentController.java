package com.ruoyi.chat.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.chat.entity.ChatSegment;
import com.ruoyi.chat.service.IChatSegmentService;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 对话片段Controller
 * 
 * @author ruoyi
 */
@RestController
@RequestMapping("/chat/segment")
public class ChatSegmentController extends com.ruoyi.framework.web.base.BaseController
{
    @Autowired
    private IChatSegmentService chatSegmentService;

    /**
     * 查询对话片段列表
     */
    @GetMapping("/list")
    public TableDataInfo list(ChatSegment chatSegment)
    {
        startPage();
        List<ChatSegment> list = chatSegmentService.selectChatSegmentList(chatSegment);
        return getDataTable(list);
    }

    /**
     * 新增对话片段
     */
    @PostMapping("/add")
    public AjaxResult add(@RequestBody ChatSegment chatSegment)
    {
        return toAjax(chatSegmentService.insertChatSegment(chatSegment));
    }

    /**
     * 修改对话片段
     */
    @PostMapping("/edit")
    public AjaxResult edit(@RequestBody ChatSegment chatSegment)
    {
        return toAjax(chatSegmentService.updateChatSegment(chatSegment));
    }

    /**
     * 删除对话片段
     */
    @PostMapping("/remove")
    public AjaxResult remove(@RequestParam("ids") String ids)
    {
        return toAjax(chatSegmentService.deleteChatSegmentByIds(ids));
    }

    /**
     * 查询会话中的所有对话片段
     */
    @GetMapping("/byConversation")
    public AjaxResult byConversation(@RequestParam("conversationId") Long conversationId)
    {
        List<ChatSegment> list = chatSegmentService.selectChatSegmentByConversationId(conversationId);
        return AjaxResult.success(list);
    }

    /**
     * 查询用户的所有对话片段
     */
    @GetMapping("/byUser")
    public AjaxResult byUser(@RequestParam("userId") Long userId)
    {
        List<ChatSegment> list = chatSegmentService.selectChatSegmentByUserId(userId);
        return AjaxResult.success(list);
    }
}