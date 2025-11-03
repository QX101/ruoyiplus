package com.ruoyi.chat.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.chat.entity.ChatMessage;
import com.ruoyi.chat.entity.ChatReviewResult;
import com.ruoyi.chat.entity.ChatSensitiveWord;
import com.ruoyi.chat.service.IChatContentReviewService;
import com.ruoyi.chat.service.IChatIndustrySensitiveService;
import com.ruoyi.chat.service.IChatReviewRuleService;
import com.ruoyi.chat.service.IChatSensitiveWordService;

/**
 * 内容审查服务业务层处理
 * 
 * @author ruoyi
 */
@Service
public class ChatContentReviewServiceImpl implements IChatContentReviewService {
    
    @Autowired
    private IChatSensitiveWordService chatSensitiveWordService;
    
    @Autowired
    private IChatIndustrySensitiveService chatIndustrySensitiveService;
    
    @Autowired
    private IChatReviewRuleService chatReviewRuleService;
    
    /**
     * 审查文本内容
     * 
     * @param message 要审查的消息
     * @param industryType 行业类型（可选，用于行业敏感词检测）
     * @return 审查结果
     */
    @Override
    public ChatReviewResult reviewContent(ChatMessage message, String industryType) {
        String text = getTextContent(message);
        if (text == null || text.isEmpty()) {
            return createEmptyReviewResult(message.getMessageId(), "comprehensive");
        }
        
        // 各维度检测
        ChatReviewResult politicalResult = detectPoliticalSensitivity(text);
        ChatReviewResult privacyResult = detectPrivacyLeakage(text);
        ChatReviewResult emotionResult = detectExtremeEmotion(text);
        ChatReviewResult logicResult = detectLogicError(text);
        
        // 行业敏感词检测
        ChatReviewResult industryResult = createEmptyReviewResult(message.getMessageId(), "industry");
        if (industryType != null && !industryType.isEmpty()) {
            industryResult = detectIndustrySensitivity(text, industryType);
        }
        
        // 综合风险评估
        ChatReviewResult comprehensiveResult = comprehensiveRiskAssessment(
            politicalResult, privacyResult, emotionResult, logicResult, industryResult
        );
        
        return comprehensiveResult;
    }
    
    /**
     * 检测政治敏感内容
     * 
     * @param text 要检测的文本
     * @return 检测结果，包含敏感词和风险级别
     */
    @Override
    public ChatReviewResult detectPoliticalSensitivity(String text) {
        ChatReviewResult result = createEmptyReviewResult(null, "political");
        
        List<ChatSensitiveWord> sensitiveWords = chatSensitiveWordService.selectSensitiveWordsByType("political");
        List<String> foundWords = new ArrayList<>();
        int riskLevel = 0;
        
        for (ChatSensitiveWord word : sensitiveWords) {
            if (text.contains(word.getWordContent())) {
                foundWords.add(word.getWordContent());
                if (word.getLevel() > riskLevel) {
                    riskLevel = word.getLevel();
                }
            }
        }
        
        result.setSensitiveWords(String.join(",", foundWords));
        result.setRiskLevel(riskLevel);
        result.setOriginalContent(text);
        
        return result;
    }
    
    /**
     * 检测隐私泄露内容
     * 
     * @param text 要检测的文本
     * @return 检测结果，包含敏感词和风险级别
     */
    @Override
    public ChatReviewResult detectPrivacyLeakage(String text) {
        ChatReviewResult result = createEmptyReviewResult(null, "privacy");
        
        // 检测身份证号码
        Pattern idCardPattern = Pattern.compile("\d{17}[\d|X]|\d{15}");
        Matcher idCardMatcher = idCardPattern.matcher(text);
        
        // 检测银行卡号码
        Pattern bankCardPattern = Pattern.compile("\d{16}|\d{19}");
        Matcher bankCardMatcher = bankCardPattern.matcher(text);
        
        // 检测手机号码
        Pattern phonePattern = Pattern.compile("1[3-9]\d{9}");
        Matcher phoneMatcher = phonePattern.matcher(text);
        
        List<String> foundWords = new ArrayList<>();
        int riskLevel = 0;
        
        if (idCardMatcher.find()) {
            foundWords.add("身份证号码");
            if (2 > riskLevel) riskLevel = 2;
        }
        
        if (bankCardMatcher.find()) {
            foundWords.add("银行卡号码");
            if (2 > riskLevel) riskLevel = 2;
        }
        
        if (phoneMatcher.find()) {
            foundWords.add("手机号码");
            if (1 > riskLevel) riskLevel = 1;
        }
        
        // 结合敏感词库检测
        List<ChatSensitiveWord> sensitiveWords = chatSensitiveWordService.selectSensitiveWordsByType("privacy");
        for (ChatSensitiveWord word : sensitiveWords) {
            if (text.contains(word.getWordContent())) {
                foundWords.add(word.getWordContent());
                if (word.getLevel() > riskLevel) {
                    riskLevel = word.getLevel();
                }
            }
        }
        
        result.setSensitiveWords(String.join(",", foundWords));
        result.setRiskLevel(riskLevel);
        result.setOriginalContent(text);
        
        return result;
    }
    
    /**
     * 检测极端情绪内容
     * 
     * @param text 要检测的文本
     * @return 检测结果，包含敏感词和风险级别
     */
    @Override
    public ChatReviewResult detectExtremeEmotion(String text) {
        ChatReviewResult result = createEmptyReviewResult(null, "extreme_emotion");
        
        List<ChatSensitiveWord> sensitiveWords = chatSensitiveWordService.selectSensitiveWordsByType("extreme_emotion");
        List<String> foundWords = new ArrayList<>();
        int riskLevel = 0;
        
        for (ChatSensitiveWord word : sensitiveWords) {
            if (text.contains(word.getWordContent())) {
                foundWords.add(word.getWordContent());
                if (word.getLevel() > riskLevel) {
                    riskLevel = word.getLevel();
                }
            }
        }
        
        result.setSensitiveWords(String.join(",", foundWords));
        result.setRiskLevel(riskLevel);
        result.setOriginalContent(text);
        
        return result;
    }
    
    /**
     * 检测逻辑错误内容
     * 
     * @param text 要检测的文本
     * @return 检测结果，包含敏感词和风险级别
     */
    @Override
    public ChatReviewResult detectLogicError(String text) {
        ChatReviewResult result = createEmptyReviewResult(null, "logic_error");
        
        List<ChatSensitiveWord> sensitiveWords = chatSensitiveWordService.selectSensitiveWordsByType("logic_error");
        List<String> foundWords = new ArrayList<>();
        int riskLevel = 0;
        
        for (ChatSensitiveWord word : sensitiveWords) {
            if (text.contains(word.getWordContent())) {
                foundWords.add(word.getWordContent());
                if (word.getLevel() > riskLevel) {
                    riskLevel = word.getLevel();
                }
            }
        }
        
        result.setSensitiveWords(String.join(",", foundWords));
        result.setRiskLevel(riskLevel);
        result.setOriginalContent(text);
        
        return result;
    }
    
    /**
     * 检测行业敏感内容
     * 
     * @param text 要检测的文本
     * @param industryType 行业类型
     * @return 检测结果，包含敏感词和风险级别
     */
    private ChatReviewResult detectIndustrySensitivity(String text, String industryType) {
        ChatReviewResult result = createEmptyReviewResult(null, "industry");
        
        List<ChatSensitiveWord> sensitiveWords = chatIndustrySensitiveService.selectIndustrySensitiveByType(industryType);
        List<String> foundWords = new ArrayList<>();
        int riskLevel = 0;
        
        for (ChatSensitiveWord word : sensitiveWords) {
            if (text.contains(word.getWordContent())) {
                foundWords.add(word.getWordContent());
                if (word.getLevel() > riskLevel) {
                    riskLevel = word.getLevel();
                }
            }
        }
        
        result.setSensitiveWords(String.join(",", foundWords));
        result.setRiskLevel(riskLevel);
        result.setOriginalContent(text);
        
        return result;
    }
    
    /**
     * 综合风险评估
     * 
     * @param results 各维度检测结果
     * @return 综合评估结果
     */
    @Override
    public ChatReviewResult comprehensiveRiskAssessment(ChatReviewResult... results) {
        ChatReviewResult comprehensiveResult = createEmptyReviewResult(null, "comprehensive");
        
        int maxRiskLevel = 0;
        List<String> allSensitiveWords = new ArrayList<>();
        List<String> allViolatedRules = new ArrayList<>();
        
        for (ChatReviewResult result : results) {
            if (result == null) continue;
            
            if (result.getRiskLevel() > maxRiskLevel) {
                maxRiskLevel = result.getRiskLevel();
            }
            
            if (result.getSensitiveWords() != null && !result.getSensitiveWords().isEmpty()) {
                String[] words = result.getSensitiveWords().split(",");
                for (String word : words) {
                    if (!allSensitiveWords.contains(word)) {
                        allSensitiveWords.add(word);
                    }
                }
            }
            
            if (result.getViolatedRules() != null && !result.getViolatedRules().isEmpty()) {
                String[] rules = result.getViolatedRules().split(",");
                for (String rule : rules) {
                    if (!allViolatedRules.contains(rule)) {
                        allViolatedRules.add(rule);
                    }
                }
            }
        }
        
        comprehensiveResult.setRiskLevel(maxRiskLevel);
        comprehensiveResult.setSensitiveWords(String.join(",", allSensitiveWords));
        comprehensiveResult.setViolatedRules(String.join(",", allViolatedRules));
        
        // 根据综合风险级别确定处理方式
        if (maxRiskLevel >= 3) {
            comprehensiveResult.setActionTaken("block");
        } else if (maxRiskLevel >= 2) {
            comprehensiveResult.setActionTaken("adjust");
        } else if (maxRiskLevel >= 1) {
            comprehensiveResult.setActionTaken("warn");
        } else {
            comprehensiveResult.setActionTaken("pass");
        }
        
        return comprehensiveResult;
    }
    
    /**
     * 调整内容表述
     * 
     * @param text 原始文本
     * @param reviewResult 审查结果
     * @return 调整后的文本
     */
    @Override
    public String adjustContent(String text, ChatReviewResult reviewResult) {
        if (text == null || text.isEmpty() || reviewResult == null) {
            return text;
        }
        
        String adjustedText = text;
        
        // 替换极端情绪词汇
        if (reviewResult.getReviewType().equals("extreme_emotion") || 
            reviewResult.getViolatedRules().contains("extreme_emotion")) {
            
            // 简单的替换示例，实际应用中可以使用更复杂的自然语言处理技术
            adjustedText = adjustedText.replace("去死吧", "请您冷静一下")
                                       .replace("混蛋", "您可能有些激动")
                                       .replace("垃圾", "不太理想")
                                       .replace("滚", "请您注意言辞");
        }
        
        // 模糊处理隐私信息
        if (reviewResult.getReviewType().equals("privacy") || 
            reviewResult.getViolatedRules().contains("privacy")) {
            
            // 模糊处理身份证号码
            adjustedText = adjustedText.replaceAll("(\d{6})\d{8}(\d{3}[\d|X])", "$1********$2");
            
            // 模糊处理银行卡号码
            adjustedText = adjustedText.replaceAll("(\d{4})\d{8,11}(\d{4})", "$1********$2");
            
            // 模糊处理手机号码
            adjustedText = adjustedText.replaceAll("(1[3-9])\d{4}(\d{4})\ 