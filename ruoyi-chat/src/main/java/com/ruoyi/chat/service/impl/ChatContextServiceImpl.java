package com.ruoyi.chat.service.impl;

import java.io.File;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.chat.entity.ChatConversation;
import com.ruoyi.chat.entity.ChatMessage;
import com.ruoyi.chat.service.IChatContextService;
import com.ruoyi.chat.service.IChatConversationService;
import com.ruoyi.chat.service.IChatMessageService;
import com.ruoyi.chat.service.IMultiModalService;

/**
 * 聊天上下文管理Service业务层处理
 * 
 * @author ruoyi
 */
@Service
public class ChatContextServiceImpl implements IChatContextService {
    
    @Autowired
    private IChatMessageService chatMessageService;
    
    @Autowired
    private IChatConversationService chatConversationService;
    
    @Autowired
    private IMultiModalService multiModalService;
    
    @Override
    public String getContext(Long conversationId) {
        List<ChatMessage> historyMessages = chatMessageService.selectChatMessageByConversationId(conversationId);
        StringBuilder context = new StringBuilder();
        
        // 获取当前会话的对话风格
        ChatConversation conversation = chatConversationService.selectChatConversationById(conversationId);
        if (conversation != null) {
            context.append("当前对话风格：").append(getStyleDescription(conversation.getConversationStyle())).append("\n\n");
        }
        
        // 只取最近10条消息作为上下文
        int startIndex = Math.max(0, historyMessages.size() - 10);
        for (int i = startIndex; i < historyMessages.size(); i++) {
            ChatMessage message = historyMessages.get(i);
            context.append(formatMessageForContext(message)).append("\n");
        }
        
        return context.toString().trim();
    }
    
    @Override
    public String updateContext(Long conversationId, ChatMessage message) {
        // 分析消息中的关键信息
        String analysisResult = analyzeMessage(message);
        
        // 获取当前上下文
        String currentContext = getContext(conversationId);
        
        // 更新上下文
        String newContext = currentContext + "\n" + analysisResult;
        
        // 只保留最近10条消息的上下文
        String[] contextLines = newContext.split("\n");
        if (contextLines.length > 10) {
            StringBuilder trimmedContext = new StringBuilder();
            for (int i = contextLines.length - 10; i < contextLines.length; i++) {
                trimmedContext.append(contextLines[i]).append("\n");
            }
            newContext = trimmedContext.toString().trim();
        }
        
        return newContext;
    }
    
    @Override
    public void resetContext(Long conversationId) {
        // 在实际应用中，可能需要删除会话的历史消息或标记上下文已重置
        // 这里只是一个空实现
    }
    
    @Override
    public List<ChatMessage> getHistoryMessages(Long conversationId) {
        return chatMessageService.selectChatMessageByConversationId(conversationId);
    }
    
    @Override
    public String analyzeMessage(ChatMessage message) {
        StringBuilder analysis = new StringBuilder();
        
        // 根据消息类型进行不同的处理
        switch (message.getMessageType()) {
            case "0": // 文本消息
                analysis.append("用户发送了文本消息：").append(message.getContent());
                
                // 分析情绪
                String emotion = multiModalService.analyzeEmotion(message.getContent());
                analysis.append("，情绪分析结果：").append(emotion);
                message.setEmotion(emotion);
                
                // 识别实体
                String entities = multiModalService.recognizeEntities(message.getContent());
                analysis.append("，识别到的实体：").append(entities);
                message.setEntities(entities);
                
                // 提取关键词
                String keywords = multiModalService.extractKeywords(message.getContent());
                analysis.append("，提取的关键词：").append(keywords);
                message.setKeywords(keywords);
                
                break;
                
            case "1": // 图像描述
                analysis.append("用户发送了图片，图片描述：").append(message.getContent());
                
                // 如果有图片文件路径，进行图片识别
                if (message.getFilePath() != null && !message.getFilePath().isEmpty()) {
                    File imageFile = new File(message.getFilePath());
                    if (imageFile.exists()) {
                        String imageDescription = multiModalService.recognizeImage(imageFile);
                        analysis.append("，图片识别结果：").append(imageDescription);
                        message.setImageDescription(imageDescription);
                        
                        // 从图片识别结果中提取文本内容进行情绪分析
                        String imageText = extractTextFromImageDescription(imageDescription);
                        if (imageText != null && !imageText.isEmpty()) {
                            String imageEmotion = multiModalService.analyzeEmotion(imageText);
                            analysis.append("，图片内容情绪分析结果：").append(imageEmotion);
                            message.setEmotion(imageEmotion);
                            
                            // 从图片识别结果中提取关键词
                            String imageKeywords = multiModalService.extractKeywords(imageText);
                            if (imageKeywords != null && !imageKeywords.isEmpty()) {
                                analysis.append("，图片内容提取的关键词：").append(imageKeywords);
                                message.setKeywords(imageKeywords);
                            }
                        }
                    }
                }
                break;
                
            case "2": // 文件内容
                analysis.append("用户发送了文件，文件内容：").append(message.getContent());
                
                // 分析文件内容的情绪
                String fileEmotion = multiModalService.analyzeEmotion(message.getContent());
                analysis.append("，文件内容情绪分析结果：").append(fileEmotion);
                message.setEmotion(fileEmotion);
                
                // 识别文件内容中的实体
                String fileEntities = multiModalService.recognizeEntities(message.getContent());
                analysis.append("，文件内容识别到的实体：").append(fileEntities);
                message.setEntities(fileEntities);
                
                // 提取文件内容中的关键词
                String fileKeywords = multiModalService.extractKeywords(message.getContent());
                analysis.append("，文件内容提取的关键词：").append(fileKeywords);
                message.setKeywords(fileKeywords);
                
                break;
                
            case "3": // 语音转文本
                // 调用语音转文本服务
                if (message.getFilePath() != null && !message.getFilePath().isEmpty()) {
                    File voiceFile = new File(message.getFilePath());
                    if (voiceFile.exists()) {
                        String voiceText = multiModalService.voiceToText(voiceFile);
                        analysis.append("用户发送了语音消息，语音转文本内容：").append(voiceText);
                        message.setVoiceText(voiceText);
                        
                        // 分析情绪
                        if (voiceText != null && !voiceText.isEmpty()) {
                            String voiceEmotion = multiModalService.analyzeEmotion(voiceText);
                            analysis.append("，情绪分析结果：").append(voiceEmotion);
                            message.setEmotion(voiceEmotion);
                            
                            // 识别实体
                            String voiceEntities = multiModalService.recognizeEntities(voiceText);
                            analysis.append("，识别到的实体：").append(voiceEntities);
                            message.setEntities(voiceEntities);
                            
                            // 提取关键词
                            String voiceKeywords = multiModalService.extractKeywords(voiceText);
                            analysis.append("，提取的关键词：").append(voiceKeywords);
                            message.setKeywords(voiceKeywords);
                        }
                    }
                } else {
                    analysis.append("用户发送了语音消息，但文件路径为空");
                }
                break;
                
            default:
                analysis.append("用户发送了未知类型的消息");
        }
        
        return analysis.toString();
    }
    
    /**
     * 从图片识别结果中提取文本内容
     */
    private String extractTextFromImageDescription(String imageDescription) {
        if (imageDescription == null || imageDescription.isEmpty()) {
            return null;
        }
        
        // 从图片识别结果中提取文字内容部分
        String[] lines = imageDescription.split("\n");
        StringBuilder text = new StringBuilder();
        
        boolean inTextSection = false;
        for (String line : lines) {
            if (line.contains("文字内容：")) {
                inTextSection = true;
                // 提取冒号后面的内容
                int colonIndex = line.indexOf(":");
                if (colonIndex != -1) {
                    text.append(line.substring(colonIndex + 1)).append(" ");
                }
            } else if (inTextSection && line.contains("物体/场景识别：")) {
                break;
            } else if (inTextSection) {
                text.append(line).append(" ");
            }
        }
        
        return text.toString().trim();
    }
    
    /**
     * 将消息格式化为上下文字符串
     */
    private String formatMessageForContext(ChatMessage message) {
        String sender = message.getSenderType().equals("0") ? "用户" : "系统";
        
        switch (message.getMessageType()) {
            case "0": // 文本消息
                return sender + "说：" + message.getContent();
                
            case "1": // 图像描述
                String imageMessage = sender + "发送了一张图片，描述：" + message.getContent();
                if (message.getImageDescription() != null && !message.getImageDescription().isEmpty()) {
                    imageMessage += "\n图片识别结果：" + message.getImageDescription();
                }
                return imageMessage;
                
            case "2": // 文件内容
                return sender + "发送了一个文件，内容：" + message.getContent();
                
            case "3": // 语音转文本
                String voiceMessage = sender + "发送了一条语音，内容：" + message.getVoiceText();
                if (message.getEmotion() != null && !message.getEmotion().isEmpty()) {
                    voiceMessage += "\n情绪分析结果：" + message.getEmotion();
                }
                return voiceMessage;
                
            default:
                return sender + "发送了一条未知类型的消息";
        }
    }
    
    /**
     * 获取对话风格的描述
     */
    private String getStyleDescription(String styleCode) {
        switch (styleCode) {
            case "0":
                return "学术严谨";
            case "1":
                return "方言口语";
            case "2":
                return "幽默风趣";
            case "3":
                return "正式商务";
            default:
                return "未知风格";
        }
    }
}