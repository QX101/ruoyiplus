package com.ruoyi.pdf.service;

import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.rendering.PDFRenderer;
import org.apache.poi.ss.usermodel.*;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.*;
import java.util.List;
import java.util.Map;

/**
 * PDF生成核心服务类
 * 负责处理多模态信息融合并生成自定义版式PDF
 */
@Service
public class PdfGenerateService {
    private static final Logger logger = LoggerFactory.getLogger(PdfGenerateService.class);
    
    // 中文字体路径
    private static final String CHINESE_FONT_PATH = "C:/Windows/Fonts/simsun.ttc";
    
    /**
     * 生成多模态PDF文档
     * @param request 请求参数，包含文字对话、表格、图片、语音转写等信息
     * @param outputPath 输出PDF路径
     * @return 生成的PDF文件
     */
    public File generateMultiModalPdf(JSONObject request, String outputPath) {
        logger.info("开始生成多模态PDF文档");
        
        Document document = null;
        PdfWriter writer = null;
        
        try {
            // 创建文档对象
            document = new Document();
            writer = PdfWriter.getInstance(document, new FileOutputStream(outputPath));
            
            // 打开文档
            document.open();
            
            // 设置中文字体
            BaseFont baseFont = BaseFont.createFont(CHINESE_FONT_PATH + ",1", BaseFont.IDENTITY_H, BaseFont.NOT_EMBEDDED);
            Font chineseFont = new Font(baseFont, 12, Font.NORMAL);
            
            // 处理文字对话内容
            handleTextContent(request, document, chineseFont);
            
            // 处理表格内容
            handleTableContent(request, document, chineseFont);
            
            // 处理图片内容
            handleImageContent(request, document);
            
            // 处理语音转写内容
            handleAudioContent(request, document, chineseFont);
            
            logger.info("多模态PDF文档生成完成: {}", outputPath);
            
            return new File(outputPath);
            
        } catch (Exception e) {
            logger.error("生成多模态PDF文档失败", e);
            throw new RuntimeException("生成PDF文档失败", e);
        } finally {
            // 关闭文档
            if (document != null) {
                document.close();
            }
            if (writer != null) {
                writer.close();
            }
        }
    }
    
    /**
     * 处理文字对话内容
     */
    private void handleTextContent(JSONObject request, Document document, Font font) throws DocumentException {
        if (request.has("textContent")) {
            String textContent = request.getString("textContent");
            Paragraph paragraph = new Paragraph(textContent, font);
            paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
            document.add(paragraph);
            document.add(Chunk.NEWLINE);
        }
    }
    
    /**
     * 处理表格内容
     */
    private void handleTableContent(JSONObject request, Document document, Font font) throws DocumentException, IOException {
        if (request.has("tableContent")) {
            JSONObject tableContent = request.getJSONObject("tableContent");
            String tablePath = tableContent.getString("path");
            
            // 读取表格文件
            Workbook workbook = WorkbookFactory.create(new FileInputStream(tablePath));
            Sheet sheet = workbook.getSheetAt(0);
            
            // 获取表格行数和列数
            int rows = sheet.getPhysicalNumberOfRows();
            int cols = sheet.getRow(0).getPhysicalNumberOfCells();
            
            // 创建PDF表格
            PdfPTable table = new PdfPTable(cols);
            table.setWidthPercentage(100);
            
            // 填充表格内容
            for (int i = 0; i < rows; i++) {
                Row row = sheet.getRow(i);
                for (int j = 0; j < cols; j++) {
                    Cell cell = row.getCell(j);
                    String cellValue = cell.getStringCellValue();
                    PdfPCell pdfCell = new PdfPCell(new Phrase(cellValue, font));
                    pdfCell.setPadding(5);
                    table.addCell(pdfCell);
                }
            }
            
            document.add(table);
            document.add(Chunk.NEWLINE);
            
            workbook.close();
        }
    }
    
    /**
     * 处理图片内容
     */
    private void handleImageContent(JSONObject request, Document document) throws DocumentException, IOException {
        if (request.has("imageContent")) {
            List<String> imagePaths = request.getJSONArray("imageContent").toList();
            
            for (String imagePath : imagePaths) {
                // 读取图片
                Image image = Image.getInstance(imagePath);
                
                // 调整图片大小以适应页面宽度
                float pageWidth = document.getPageSize().getWidth() - document.leftMargin() - document.rightMargin();
                float pageHeight = document.getPageSize().getHeight() - document.topMargin() - document.bottomMargin();
                
                if (image.getWidth() > pageWidth || image.getHeight() > pageHeight) {
                    image.scaleToFit(pageWidth, pageHeight);
                }
                
                // 设置图片居中
                image.setAlignment(Element.ALIGN_CENTER);
                
                document.add(image);
                document.add(Chunk.NEWLINE);
            }
        }
    }
    
    /**
     * 处理语音转写内容
     */
    private void handleAudioContent(JSONObject request, Document document, Font font) throws DocumentException {
        if (request.has("audioContent")) {
            JSONObject audioContent = request.getJSONObject("audioContent");
            String transcription = audioContent.getString("transcription");
            
            Paragraph paragraph = new Paragraph("语音转写内容:", font);
            paragraph.setAlignment(Element.ALIGN_LEFT);
            paragraph.setFont(font.deriveFont(Font.BOLD));
            document.add(paragraph);
            
            Paragraph contentParagraph = new Paragraph(transcription, font);
            contentParagraph.setAlignment(Element.ALIGN_JUSTIFIED);
            document.add(contentParagraph);
            document.add(Chunk.NEWLINE);
        }
    }
}