package com.ruoyi.chat.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.chat.entity.ChatMessage;
import com.ruoyi.chat.entity.ChatReviewResult;
import com.ruoyi.chat.service.IChatContentReviewService;
import com.ruoyi.chat.service.IChatReviewResultService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;

/**
 * 内容审查控制器
 * 
 * @author ruoyi
 */
@RestController
@RequestMapping("/chat/contentReview")
public class ChatContentReviewController extends BaseController {
    
    @Autowired
    private IChatContentReviewService chatContentReviewService;
    
    @Autowired
    private IChatReviewResultService chatReviewResultService;
    
    /**
     * 实时审查消息内容
     * 
     * @param message 要审查的消息
     * @param industryType 行业类型（可选）
     * @return 审查结果和处理后的消息
     */
    @PostMapping("/review")
    public AjaxResult reviewContent(@RequestBody ChatMessage message, String industryType) {
        if (message == null) {
            return AjaxResult.error("消息不能为空");
        }
        
        try {
            // 进行内容审查
            ChatReviewResult reviewResult = chatContentReviewService.reviewContent(message, industryType);
            
            // 处理审查结果
            ChatMessage processedMessage = chatContentReviewService.processReviewResult(message, reviewResult);
            
            // 保存审查结果
            chatReviewResultService.insertReviewResult(reviewResult);
            
            return AjaxResult.success()
                .put("reviewResult", reviewResult)
                .put("processedMessage", processedMessage);
        } catch (Exception e) {
            logger.error("内容审查失败：", e);
            return AjaxResult.error("内容审查失败：" + e.getMessage());
        }
    }
    
    /**
     * 批量审查消息内容
     * 
     * @param messages 要审查的消息列表
     * @param industryType 行业类型（可选）
     * @return 审查结果列表
     */
    @PostMapping("/batchReview")
    public AjaxResult batchReviewContent(@RequestBody List<ChatMessage> messages, String industryType) {
        if (messages == null || messages.isEmpty()) {
            return AjaxResult.error("消息列表不能为空");
        }
        
        try {
            for (ChatMessage message : messages) {
                // 进行内容审查
                ChatReviewResult reviewResult = chatContentReviewService.reviewContent(message, industryType);
                
                // 处理审查结果
                chatContentReviewService.processReviewResult(message, reviewResult);
                
                // 保存审查结果
                chatReviewResultService.insertReviewResult(reviewResult);
            }
            
            return AjaxResult.success();
        } catch (Exception e) {
            logger.error("批量内容审查失败：", e);
            return AjaxResult.error("批量内容审查失败：" + e.getMessage());
        }
    }
    
    /**
     * 获取审查结果
     * 
     * @param resultId 审查结果ID
     * @return 审查结果
     */
    @PostMapping("/getReviewResult")
    public AjaxResult getReviewResult(Long resultId) {
        if (resultId == null) {
            return AjaxResult.error("审查结果ID不能为空");
        }
        
        try {
            ChatReviewResult reviewResult = chatReviewResultService.selectReviewResultById(resultId);
            return AjaxResult.success(reviewResult);
        } catch (Exception e) {
            logger.error("获取审查结果失败：", e);
            return AjaxResult.error("获取审查结果失败：" + e.getMessage());
        }
    }
    
    /**
     * 根据消息ID获取审查结果
     * 
     * @param messageId 消息ID
     * @return 审查结果列表
     */
    @PostMapping("/getReviewResultsByMessageId")
    public AjaxResult getReviewResultsByMessageId(Long messageId) {
        if (messageId == null) {
            return AjaxResult.error("消息ID不能为空");
        }
        
        try {
            List<ChatReviewResult> reviewResults = chatReviewResultService.selectReviewResultsByMessageId(messageId);
            return AjaxResult.success(reviewResults);
        } catch (Exception e) {
            logger.error("根据消息ID获取审查结果失败：", e);
            return AjaxResult.error("根据消息ID获取审查结果失败：" + e.getMessage());
        }
    }
}