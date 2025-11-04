package com.ruoyi.pdf.service;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDResources;
import org.apache.pdfbox.pdmodel.font.PDFont;
import org.apache.pdfbox.text.PDFTextStripper;
import org.apache.pdfbox.text.TextPosition;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

/**
 * PDF测试服务类
 * 负责处理逆向迭代测试和压力测试功能
 */
@Service
public class PdfTestService {
    private static final Logger logger = LoggerFactory.getLogger(PdfTestService.class);
    
    /**
     * 逆向迭代测试
     * 用户上传外部PDF作为参照模板，AI解析模板版式逻辑并复现生成同风格文档，然后对比输出量化报告
     * @param templatePath 参照模板路径
     * @param testData 测试数据
     * @param outputPath 生成的测试文档路径
     * @return 测试报告
     */
    public JSONObject reverseIterationTest(String templatePath, JSONObject testData, String outputPath) {
        logger.info("开始逆向迭代测试，模板路径: {}", templatePath);
        
        JSONObject report = new JSONObject();
        
        try {
            // 解析模板的版式逻辑
            JSONObject templateLayout = parseTemplateLayout(templatePath);
            
            // 根据模板版式生成同风格文档
            generateDocumentFromTemplate(templateLayout, testData, outputPath);
            
            // 对比模板和生成的文档
            JSONObject comparisonResult = compareDocuments(templatePath, outputPath);
            
            report.put("templatePath", templatePath);
            report.put("outputPath", outputPath);
            report.put("comparisonResult", comparisonResult);
            report.put("status", "success");
            
        } catch (Exception e) {
            logger.error("逆向迭代测试失败", e);
            report.put("status", "fail");
            report.put("error", "逆向迭代测试失败: " + e.getMessage());
        }
        
        logger.info("逆向迭代测试完成，报告: {}", report);
        return report;
    }
    
    /**
     * 解析模板的版式逻辑
     */
    private JSONObject parseTemplateLayout(String templatePath) throws IOException {
        JSONObject layout = new JSONObject();
        
        try (PDDocument document = PDDocument.load(new File(templatePath))) {
            // 提取页面大小
            PDPage page = document.getPage(0);
            layout.put("pageWidth", page.getMediaBox().getWidth());
            layout.put("pageHeight", page.getMediaBox().getHeight());
            
            // 提取字体信息
            PDFTextStripper stripper = new PDFTextStripper() {
                @Override
                protected void processTextPosition(TextPosition text) {
                    try {
                        if (text.getFont() != null) {
                            String fontName = text.getFont().getName();
                            float fontSize = text.getFontSize();
                            
                            if (!layout.has("fonts")) {
                                layout.put("fonts", new JSONObject());
                            }
                            
                            JSONObject fonts = layout.getJSONObject("fonts");
                            if (!fonts.has(fontName)) {
                                fonts.put(fontName, fontSize);
                            }
                        }
                    } catch (Exception e) {
                        logger.warn("处理文本位置失败", e);
                    }
                }
            };
            
            stripper.getText(document);
            
            // 提取章节层级缩进规则
            // 这里简化处理，实际项目中需要更复杂的逻辑来分析章节层级
            layout.put("chapterIndent", 20f);
            
            // 提取数据可视化风格
            layout.put("chartStyle", "default");
        }
        
        return layout;
    }
    
    /**
     * 根据模板版式生成同风格文档
     */
    private void generateDocumentFromTemplate(JSONObject templateLayout, JSONObject testData, String outputPath) {
        // 这里简化处理，实际项目中需要根据模板版式生成同风格文档
        // 可以复用之前实现的PdfGenerateService中的功能，并根据模板版式进行调整
        
        // TODO: 实现根据模板版式生成同风格文档的逻辑
    }
    
    /**
     * 对比模板和生成的文档
     */
    private JSONObject compareDocuments(String templatePath, String outputPath) throws IOException {
        JSONObject comparisonResult = new JSONObject();
        
        try (PDDocument templateDoc = PDDocument.load(new File(templatePath));
             PDDocument outputDoc = PDDocument.load(new File(outputPath))) {
            
            // 计算版式还原度
            float layoutSimilarity = calculateLayoutSimilarity(templateDoc, outputDoc);
            comparisonResult.put("layoutSimilarity", layoutSimilarity);
            
            // 计算信息匹配精度
            float infoMatchAccuracy = calculateInfoMatchAccuracy(templateDoc, outputDoc);
            comparisonResult.put("infoMatchAccuracy", infoMatchAccuracy);
        }
        
        return comparisonResult;
    }
    
    /**
     * 计算版式还原度
     */
    private float calculateLayoutSimilarity(PDDocument templateDoc, PDDocument outputDoc) throws IOException {
        // 这里简化处理，实际项目中需要更复杂的算法来计算版式还原度
        // 例如，比较页面大小、字体使用、段落布局等因素
        
        PDPage templatePage = templateDoc.getPage(0);
        PDPage outputPage = outputDoc.getPage(0);
        
        // 比较页面大小
        float pageSizeSimilarity = 1.0f;
        if (templatePage.getMediaBox().getWidth() != outputPage.getMediaBox().getWidth() ||
            templatePage.getMediaBox().getHeight() != outputPage.getMediaBox().getHeight()) {
            pageSizeSimilarity = 0.8f;
        }
        
        // 比较字体使用
        float fontSimilarity = 0.9f;
        // TODO: 实现字体使用比较逻辑
        
        // 综合计算版式还原度
        return (pageSizeSimilarity + fontSimilarity) / 2;
    }
    
    /**
     * 计算信息匹配精度
     */
    private float calculateInfoMatchAccuracy(PDDocument templateDoc, PDDocument outputDoc) throws IOException {
        // 这里简化处理，实际项目中需要更复杂的算法来计算信息匹配精度
        // 例如，比较文档中的关键信息点、数据等
        
        PDFTextStripper templateStripper = new PDFTextStripper();
        String templateText = templateStripper.getText(templateDoc);
        
        PDFTextStripper outputStripper = new PDFTextStripper();
        String outputText = outputStripper.getText(outputDoc);
        
        // 简单的文本相似度比较
        int commonWords = countCommonWords(templateText, outputText);
        int totalWords = countTotalWords(templateText);
        
        return totalWords > 0 ? (float) commonWords / totalWords : 0.0f;
    }
    
    /**
     * 计算两个文本中共同的单词数量
     */
    private int countCommonWords(String text1, String text2) {
        String[] words1 = text1.split("\\W+");
        String[] words2 = text2.split("\\W+");
        
        Map<String, Integer> wordMap = new HashMap<>();
        for (String word : words1) {
            if (!word.isEmpty()) {
                wordMap.put(word.toLowerCase(), 1);
            }
        }
        
        int commonCount = 0;
        for (String word : words2) {
            if (!word.isEmpty() && wordMap.containsKey(word.toLowerCase())) {
                commonCount++;
                wordMap.remove(word.toLowerCase()); // 避免重复计算
            }
        }
        
        return commonCount;
    }
    
    /**
     * 计算文本中单词的总数
     */
    private int countTotalWords(String text) {
        String[] words = text.split("\\W+");
        int count = 0;
        for (String word : words) {
            if (!word.isEmpty()) {
                count++;
            }
        }
        return count;
    }
    
    /**
     * 压力测试
     * 输入超量碎片化信息，AI在保持PDF可读性的前提下完成信息压缩与结构化重组
     * @param fragmentedData 超量碎片化信息
     * @param outputPath 生成的测试文档路径
     * @return 压力测试报告
     */
    public JSONObject stressTest(List<String> fragmentedData, String outputPath) {
        logger.info("开始压力测试，碎片化信息数量: {}", fragmentedData.size());
        
        JSONObject report = new JSONObject();
        
        try {
            // 处理超量碎片化信息
            JSONObject processedData = processFragmentedData(fragmentedData);
            
            // 生成PDF文档
            generateStressTestReport(processedData, outputPath);
            
            // 评估生成的文档
            JSONObject evaluation = evaluateStressTestReport(outputPath, fragmentedData);
            
            report.put("fragmentedDataCount", fragmentedData.size());
            report.put("outputPath", outputPath);
            report.put("evaluation", evaluation);
            report.put("status", "success");
            
        } catch (Exception e) {
            logger.error("压力测试失败", e);
            report.put("status", "fail");
            report.put("error", "压力测试失败: " + e.getMessage());
        }
        
        logger.info("压力测试完成，报告: {}", report);
        return report;
    }
    
    /**
     * 处理超量碎片化信息
     */
    private JSONObject processFragmentedData(List<String> fragmentedData) {
        JSONObject processedData = new JSONObject();
        
        // 这里简化处理，实际项目中需要更复杂的逻辑来处理超量碎片化信息
        // 例如，信息分类、去重、压缩、结构化重组等
        
        // 简单的分类处理
        List<String> facts = new ArrayList<>();
        List<String> opinions = new ArrayList<>();
        List<String> tasks = new ArrayList<>();
        
        for (String data : fragmentedData) {
            if (data.contains("是") || data.contains("为") || data.contains("有")) {
                facts.add(data);
            } else if (data.contains("认为") || data.contains("觉得") || data.contains("应该")) {
                opinions.add(data);
            } else if (data.contains("需要") || data.contains("必须") || data.contains("应该")) {
                tasks.add(data);
            } else {
                facts.add(data); // 默认归类为事实
            }
        }
        
        processedData.put("facts", facts);
        processedData.put("opinions", opinions);
        processedData.put("tasks", tasks);
        
        return processedData;
    }
    
    /**
     * 生成压力测试报告
     */
    private void generateStressTestReport(JSONObject processedData, String outputPath) {
        // 这里简化处理，实际项目中需要生成结构化的PDF报告
        // 可以复用之前实现的PdfGenerateService中的功能
        
        // TODO: 实现生成压力测试报告的逻辑
    }
    
    /**
     * 评估压力测试报告
     */
    private JSONObject evaluateStressTestReport(String outputPath, List<String> originalData) throws IOException {
        JSONObject evaluation = new JSONObject();
        
        try (PDDocument document = PDDocument.load(new File(outputPath))) {
            // 提取PDF文本内容
            PDFTextStripper stripper = new PDFTextStripper();
            String text = stripper.getText(document);
            
            // 计算信息覆盖率
            float informationCoverage = calculateInformationCoverage(text, originalData);
            evaluation.put("informationCoverage", informationCoverage);
            
            // 计算冗余度
            float redundancy = calculateRedundancy(text);
            evaluation.put("redundancy", redundancy);
            
            // 计算阅读流畅度
            float readability = calculateReadability(text);
            evaluation.put("readability", readability);
        }
        
        return evaluation;
    }
    
    /**
     * 计算信息覆盖率
     */
    private float calculateInformationCoverage(String text, List<String> originalData) {
        // 这里简化处理，实际项目中需要更复杂的算法来计算信息覆盖率
        
        int coveredCount = 0;
        for (String data : originalData) {
            if (text.contains(data)) {
                coveredCount++;
            }
        }
        
        return originalData.size() > 0 ? (float) coveredCount / originalData.size() : 0.0f;
    }
    
    /**
     * 计算冗余度
     */
    private float calculateRedundancy(String text) {
        // 这里简化处理，实际项目中需要更复杂的算法来计算冗余度
        
        String[] words = text.split("\\W+");
        Map<String, Integer> wordCountMap = new HashMap<>();
        
        for (String word : words) {
            if (!word.isEmpty()) {
                String lowerWord = word.toLowerCase();
                wordCountMap.put(lowerWord, wordCountMap.getOrDefault(lowerWord, 0) + 1);
            }
        }
        
        // 计算重复单词的比例
        int totalWords = words.length;
        int uniqueWords = wordCountMap.size();
        
        return totalWords > 0 ? 1.0f - (float) uniqueWords / totalWords : 0.0f;
    }
    
    /**
     * 计算阅读流畅度
     */
    private float calculateReadability(String text) {
        // 这里简化处理，实际项目中可以使用更复杂的算法，如Flesch-Kincaid指数
        
        String[] sentences = text.split("[.!?。！？]");
        String[] words = text.split("\\W+");
        
        if (sentences.length == 0 || words.length == 0) {
            return 0.0f;
        }
        
        // 平均句子长度
        float averageSentenceLength = (float) words.length / sentences.length;
        
        // 阅读流畅度大致与平均句子长度成反比
        return 100.0f / (averageSentenceLength + 1);
    }
}