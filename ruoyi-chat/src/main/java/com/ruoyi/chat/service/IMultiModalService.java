package com.ruoyi.chat.service;

import java.io.File;

/**
 * 多模态信息处理Service接口
 * 
 * @author ruoyi
 */
public interface IMultiModalService {
    
    /**
     * 识别图片中的文字、物体和场景
     * 
     * @param imageFile 图片文件
     * @return 图片描述
     */
    String recognizeImage(File imageFile);
    
    /**
     * 将语音文件转换为文本
     * 
     * @param voiceFile 语音文件
     * @return 语音转文本内容
     */
    String voiceToText(File voiceFile);
    
    /**
     * 分析文本中的情绪
     * 
     * @param text 文本内容
     * @return 情绪分析结果
     */
    String analyzeEmotion(String text);
    
    /**
     * 从文本中提取实体（如：人物、地点、物体等）
     * 
     * @param text 文本内容
     * @return 识别到的实体
     */
    String recognizeEntities(String text);
    
    /**
     * 从文本中提取关键词
     * 
     * @param text 文本内容
     * @return 提取的关键词
     */
    String extractKeywords(String text);
}