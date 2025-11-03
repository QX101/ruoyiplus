package com.ruoyi.chat.entity;

import com.ruoyi.common.base.BaseEntity;

/**
 * 对话消息实体类
 * 
 * @author ruoyi
 */
public class ChatMessage extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 消息ID */
    private Long messageId;

    /** 会话ID */
    private Long conversationId;

    /** 发送者类型（0用户 1系统） */
    private String senderType;

    /** 消息类型（0文本 1图像描述 2文件内容 3语音转文本） */
    private String messageType;

    /** 消息内容 */
    private String content;

    /** 相关文件路径 */
    private String filePath;
    
    /** 图片描述（用于存储图片识别结果） */
    private String imageDescription;
    
    /** 语音转文本内容 */
    private String voiceText;
    
    /** 情绪分析结果（如：高兴、悲伤、愤怒等） */
    private String emotion;
    
    /** 识别到的实体（如：人物、地点、物体等） */
    private String entities;
    
    /** 提取的关键词 */
    private String keywords;
    
    /** 对话风格（0学术严谨 1方言口语 2幽默风趣 3正式商务） */
    private String conversationStyle;
    
    /** 角色ID（AI角色发送的消息才会有值） */
    private Long roleId;

    public Long getMessageId()
    {
        return messageId;
    }

    public void setMessageId(Long messageId)
    {
        this.messageId = messageId;
    }

    public Long getConversationId()
    {
        return conversationId;
    }

    public void setConversationId(Long conversationId)
    {
        this.conversationId = conversationId;
    }

    public String getSenderType()
    {
        return senderType;
    }

    public void setSenderType(String senderType)
    {
        this.senderType = senderType;
    }

    public String getMessageType()
    {
        return messageType;
    }

    public void setMessageType(String messageType)
    {
        this.messageType = messageType;
    }

    public String getContent()
    {
        return content;
    }

    public void setContent(String content)
    {
        this.content = content;
    }

    public String getFilePath()
    {
        return filePath;
    }

    public void setFilePath(String filePath)
    {
        this.filePath = filePath;
    }

    public String getImageDescription() {
        return imageDescription;
    }

    public void setImageDescription(String imageDescription) {
        this.imageDescription = imageDescription;
    }

    public String getVoiceText() {
        return voiceText;
    }

    public void setVoiceText(String voiceText) {
        this.voiceText = voiceText;
    }

    public String getEmotion() {
        return emotion;
    }

    public void setEmotion(String emotion) {
        this.emotion = emotion;
    }

    public String getEntities() {
        return entities;
    }

    public void setEntities(String entities) {
        this.entities = entities;
    }

    public String getKeywords() {
        return keywords;
    }

    public void setKeywords(String keywords)
    {
        this.keywords = keywords;
    }
    
    public String getConversationStyle()
    {
        return conversationStyle;
    }
    
    public void setConversationStyle(String conversationStyle)
    {
        this.conversationStyle = conversationStyle;
    }

    public Long getRoleId()
    {
        return roleId;
    }

    public void setRoleId(Long roleId)
    {
        this.roleId = roleId;
    }
}
