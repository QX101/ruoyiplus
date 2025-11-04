package com.ruoyi.chat.service.impl;

import java.io.File;
import java.io.IOException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import com.baidu.aip.contentcensor.AipContentCensor;
import com.baidu.aip.imageclassify.AipImageClassify;
import com.baidu.aip.nlp.AipNlp;
import com.baidu.aip.ocr.AipOcr;
import com.baidu.aip.speech.AipSpeech;
import com.ruoyi.chat.service.IMultiModalService;

/**
 * 多模态信息处理Service业务层处理
 * 
 * @author ruoyi
 */
@Service
public class MultiModalServiceImpl implements IMultiModalService {
    
    // 百度AI配置
    @Value("${baiDuAi.appId}")
    private String appId;
    
    @Value("${baiDuAi.apiKey}")
    private String apiKey;
    
    @Value("${baiDuAi.secretKey}")
    private String secretKey;
    
    // 百度AI客户端
    private AipOcr ocrClient;
    private AipImageClassify imageClassifyClient;
    private AipSpeech speechClient;
    private AipNlp nlpClient;
    
    // 初始化百度AI客户端
    private void initClients() {
        if (ocrClient == null) {
            ocrClient = new AipOcr(appId, apiKey, secretKey);
        }
        
        if (imageClassifyClient == null) {
            imageClassifyClient = new AipImageClassify(appId, apiKey, secretKey);
        }
        
        if (speechClient == null) {
            speechClient = new AipSpeech(appId, apiKey, secretKey);
        }
        
        if (nlpClient == null) {
            nlpClient = new AipNlp(appId, apiKey, secretKey);
        }
    }

    @Override
    public String recognizeImage(File imageFile) {
        initClients();
        
        try {
            // 调用百度AI OCR API识别图片中的文字
            org.json.JSONObject ocrResult = ocrClient.basicGeneral(imageFile.getAbsolutePath(), new java.util.HashMap<String, String>());
            
            // 调用百度AI图像分类API识别图片中的物体
            org.json.JSONObject classifyResult = imageClassifyClient.advancedGeneral(imageFile.getAbsolutePath(), new java.util.HashMap<String, String>());
            
            // 处理识别结果
            StringBuilder result = new StringBuilder();
            result.append("图片识别结果：\n");
            
            // 处理文字识别结果
            if (ocrResult.has("words_result")) {
                org.json.JSONArray wordsResult = ocrResult.getJSONArray("words_result");
                result.append("文字内容：\n");
                for (int i = 0; i < wordsResult.length(); i++) {
                    org.json.JSONObject word = wordsResult.getJSONObject(i);
                    result.append(word.getString("words")).append("\n");
                }
            }
            
            // 处理物体识别结果
            if (classifyResult.has("result")) {
                org.json.JSONArray classifyArray = classifyResult.getJSONArray("result");
                result.append("\n物体/场景识别：\n");
                for (int i = 0; i < classifyArray.length(); i++) {
                    org.json.JSONObject item = classifyArray.getJSONObject(i);
                    result.append(item.getString("keyword")).append(" (置信度：").append(item.getDouble("score")).append(")\n");
                }
            }
            
            return result.toString().trim();
        } catch (Exception e) {
            e.printStackTrace();
            return "图片识别失败：" + e.getMessage();
        }
    }

    @Override
    public String voiceToText(File voiceFile) {
        initClients();
        
        try {
            // 读取语音文件内容
            byte[] voiceData = java.nio.file.Files.readAllBytes(voiceFile.toPath());
            
            // 调用百度AI语音识别API
            org.json.JSONObject speechResult = speechClient.asr(voiceData, "pcm", 16000, new java.util.HashMap<String, Object>() {
                private static final long serialVersionUID = 1L;
                {
                    put("dev_pid", 1537); // 中文普通话
                }
            });
            
            // 处理识别结果
            if (speechResult.getInt("err_no") == 0) {
                org.json.JSONArray resultArray = speechResult.getJSONArray("result");
                return resultArray.getString(0);
            } else {
                return "语音识别失败：" + speechResult.getString("err_msg");
            }
        } catch (IOException e) {
            e.printStackTrace();
            return "语音识别失败：" + e.getMessage();
        }
    }

    @Override
    public String analyzeEmotion(String text) {
        initClients();
        
        try {
            // 调用百度AI情感分析API
            org.json.JSONObject emotionResult = nlpClient.sentimentClassify(text, new java.util.HashMap<String, String>());
            
            // 处理分析结果
            if (emotionResult.has("items")) {
                org.json.JSONArray items = emotionResult.getJSONArray("items");
                if (items.length() > 0) {
                    org.json.JSONObject item = items.getJSONObject(0);
                    String sentiment = item.getString("sentiment");
                    
                    // 将百度AI的情感分析结果转换为更友好的描述
                    switch (sentiment) {
                        case "positive":
                            return "高兴";
                        case "negative":
                            return "悲伤";
                        default:
                            return "中性";
                    }
                }
            }
            
            return "中性";
        } catch (Exception e) {
            e.printStackTrace();
            return "情绪分析失败：" + e.getMessage();
        }
    }

    @Override
    public String recognizeEntities(String text) {
        initClients();
        
        try {
            // 调用百度AI实体识别API
            org.json.JSONObject entityResult = nlpClient.lexer(text, new java.util.HashMap<String, String>());
            
            // 处理识别结果
            StringBuilder result = new StringBuilder();
            if (entityResult.has("items")) {
                org.json.JSONArray items = entityResult.getJSONArray("items");
                for (int i = 0; i < items.length(); i++) {
                    org.json.JSONObject item = items.getJSONObject(i);
                    String ne = item.getString("ne");
                    if (!ne.isEmpty()) { // 只保留命名实体
                        result.append(item.getString("item")).append(" (").append(ne).append(")、");
                    }
                }
            }
            
            if (result.length() > 0) {
                result.deleteCharAt(result.length() - 1); // 移除最后一个顿号
            }
            
            return result.toString();
        } catch (Exception e) {
            e.printStackTrace();
            return "实体识别失败：" + e.getMessage();
        }
    }

    @Override
    public String extractKeywords(String text) {
        initClients();
        
        try {
            // 调用百度AI关键词提取API
            org.json.JSONObject keywordResult = nlpClient.keyword(text, 10, new java.util.HashMap<String, String>());
            
            // 处理提取结果
            StringBuilder result = new StringBuilder();
            if (keywordResult.has("items")) {
                org.json.JSONArray items = keywordResult.getJSONArray("items");
                for (int i = 0; i < items.length(); i++) {
                    org.json.JSONObject item = items.getJSONObject(i);
                    result.append(item.getString("tag")).append("、");
                }
            }
            
            if (result.length() > 0) {
                result.deleteCharAt(result.length() - 1); // 移除最后一个顿号
            }
            
            return result.toString();
        } catch (Exception e) {
            e.printStackTrace();
            return "关键词提取失败：" + e.getMessage();
        }
    }
}
