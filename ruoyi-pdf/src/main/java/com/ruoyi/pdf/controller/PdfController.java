package com.ruoyi.pdf.controller;

import com.ruoyi.common.base.AjaxResult;
import com.ruoyi.pdf.service.PdfGenerateService;
import com.ruoyi.pdf.service.PdfValidationService;
import com.ruoyi.pdf.service.PdfTestService;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.List;

/**
 * PDF控制器
 * 对外暴露API接口，处理多模态PDF智能生成与动态校验系统的请求
 */
@RestController
@RequestMapping("/pdf")
public class PdfController {
    private static final Logger logger = LoggerFactory.getLogger(PdfController.class);
    
    @Autowired
    private PdfGenerateService pdfGenerateService;
    
    @Autowired
    private PdfValidationService pdfValidationService;
    
    @Autowired
    private PdfTestService pdfTestService;
    
    /**
     * 生成多模态PDF文档
     * @param request 请求参数，包含文字对话、表格、图片、语音转写等信息
     * @return 生成的PDF文件路径
     */
    @PostMapping("/generate")
    public AjaxResult generateMultiModalPdf(@RequestBody String request) {
        try {
            JSONObject requestJson = new JSONObject(request);
            
            // 生成唯一的输出文件名
            String outputPath = System.getProperty("java.io.tmpdir") + File.separator + 
                               "multi-modal-pdf-" + System.currentTimeMillis() + ".pdf";
            
            // 生成多模态PDF
            File pdfFile = pdfGenerateService.generateMultiModalPdf(requestJson, outputPath);
            
            return AjaxResult.success("PDF生成成功", pdfFile.getAbsolutePath());
            
        } catch (Exception e) {
            logger.error("生成多模态PDF失败", e);
            return AjaxResult.error("生成PDF失败: " + e.getMessage());
        }
    }
    
    /**
     * 校验PDF文档
     * @param pdfFile PDF文件
     * @param domain 领域类型，用于合规校验
     * @return 校验结果
     */
    @PostMapping("/validate")
    public AjaxResult validatePdf(@RequestParam("file") MultipartFile pdfFile, 
                                  @RequestParam(value = "domain", defaultValue = "general") String domain) {
        try {
            // 将MultipartFile转换为File
            File tempFile = File.createTempFile("validate-pdf-", ".pdf");
            pdfFile.transferTo(tempFile);
            
            // 校验PDF
            JSONObject validationResult = pdfValidationService.validatePdf(tempFile, domain);
            
            // 删除临时文件
            tempFile.delete();
            
            return AjaxResult.success("PDF校验完成", validationResult.toString());
            
        } catch (IOException e) {
            logger.error("校验PDF失败", e);
            return AjaxResult.error("校验PDF失败: " + e.getMessage());
        }
    }
    
    /**
     * 逆向迭代测试
     * @param templateFile 参照模板文件
     * @param testData 测试数据
     * @return 测试报告
     */
    @PostMapping("/reverseIterationTest")
    public AjaxResult reverseIterationTest(@RequestParam("templateFile") MultipartFile templateFile, 
                                           @RequestParam("testData") String testData) {
        try {
            // 将MultipartFile转换为File
            File tempTemplateFile = File.createTempFile("template-pdf-", ".pdf");
            templateFile.transferTo(tempTemplateFile);
            
            // 生成唯一的输出文件名
            String outputPath = System.getProperty("java.io.tmpdir") + File.separator + 
                               "reverse-test-pdf-" + System.currentTimeMillis() + ".pdf";
            
            // 执行逆向迭代测试
            JSONObject testDataJson = new JSONObject(testData);
            JSONObject testReport = pdfTestService.reverseIterationTest(tempTemplateFile.getAbsolutePath(), 
                                                                       testDataJson, 
                                                                       outputPath);
            
            // 删除临时文件
            tempTemplateFile.delete();
            
            return AjaxResult.success("逆向迭代测试完成", testReport.toString());
            
        } catch (IOException e) {
            logger.error("逆向迭代测试失败", e);
            return AjaxResult.error("逆向迭代测试失败: " + e.getMessage());
        }
    }
    
    /**
     * 压力测试
     * @param fragmentedData 超量碎片化信息
     * @return 压力测试报告
     */
    @PostMapping("/stressTest")
    public AjaxResult stressTest(@RequestBody List<String> fragmentedData) {
        try {
            // 生成唯一的输出文件名
            String outputPath = System.getProperty("java.io.tmpdir") + File.separator + 
                               "stress-test-pdf-" + System.currentTimeMillis() + ".pdf";
            
            // 执行压力测试
            JSONObject testReport = pdfTestService.stressTest(fragmentedData, outputPath);
            
            return AjaxResult.success("压力测试完成", testReport.toString());
            
        } catch (Exception e) {
            logger.error("压力测试失败", e);
            return AjaxResult.error("压力测试失败: " + e.getMessage());
        }
    }
}