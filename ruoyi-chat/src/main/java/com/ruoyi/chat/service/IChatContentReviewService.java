package com.ruoyi.chat.service;

import com.ruoyi.chat.entity.ChatMessage;
import com.ruoyi.chat.entity.ChatReviewResult;

/**
 * 内容审查服务接口
 * 
 * @author ruoyi
 */
public interface IChatContentReviewService {
    
    /**
     * 审查文本内容
     * 
     * @param message 要审查的消息
     * @param industryType 行业类型（可选，用于行业敏感词检测）
     * @return 审查结果
     */
    ChatReviewResult reviewContent(ChatMessage message, String industryType);
    
    /**
     * 检测政治敏感内容
     * 
     * @param text 要检测的文本
     * @return 检测结果，包含敏感词和风险级别
     */
    ChatReviewResult detectPoliticalSensitivity(String text);
    
    /**
     * 检测隐私泄露内容
     * 
     * @param text 要检测的文本
     * @return 检测结果，包含敏感词和风险级别
     */
    ChatReviewResult detectPrivacyLeakage(String text);
    
    /**
     * 检测极端情绪内容
     * 
     * @param text 要检测的文本
     * @return 检测结果，包含敏感词和风险级别
     */
    ChatReviewResult detectExtremeEmotion(String text);
    
    /**
     * 检测逻辑错误内容
     * 
     * @param text 要检测的文本
     * @return 检测结果，包含敏感词和风险级别
     */
    ChatReviewResult detectLogicError(String text);
    
    /**
     * 综合风险评估
     * 
     * @param results 各维度检测结果
     * @return 综合评估结果
     */
    ChatReviewResult comprehensiveRiskAssessment(ChatReviewResult... results);
    
    /**
     * 调整内容表述
     * 
     * @param text 原始文本
     * @param reviewResult 审查结果
     * @return 调整后的文本
     */
    String adjustContent(String text, ChatReviewResult reviewResult);
    
    /**
     * 处理审查结果
     * 
     * @param message 原始消息
     * @param reviewResult 审查结果
     * @return 处理后的消息（可能被阻断或调整）
     */
    ChatMessage processReviewResult(ChatMessage message, ChatReviewResult reviewResult);
}