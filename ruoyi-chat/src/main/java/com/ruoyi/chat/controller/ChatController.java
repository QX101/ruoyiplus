package com.ruoyi.chat.controller;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import com.ruoyi.chat.entity.ChatMessage;
import com.ruoyi.chat.service.IChatContextService;
import com.ruoyi.chat.service.IChatMessageService;
import com.ruoyi.common.core.domain.AjaxResult;

/**
 * 聊天消息Controller
 * 
 * @author ruoyi
 */
@RestController
@RequestMapping("/chat")
public class ChatController {
    
    @Autowired
    private IChatMessageService chatMessageService;
    
    @Autowired
    private IChatContextService chatContextService;
    
    @Autowired
    private IChatConversationService chatConversationService;
    
    /**
     * 发送消息
     */
    @PostMapping("/sendMessage")
    public AjaxResult sendMessage(@RequestBody ChatMessage message) {
        try {
            // 分析消息，提取多模态信息
            chatContextService.analyzeMessage(message);
            
            // 保存消息
            chatMessageService.insertChatMessage(message);
            
            // 更新会话的对话风格（如果提供了）
            if (message.getConversationStyle() != null && !message.getConversationStyle().isEmpty()) {
                ChatConversation conversation = chatConversationService.selectChatConversationById(message.getConversationId());
                if (conversation != null) {
                    conversation.setConversationStyle(message.getConversationStyle());
                    chatConversationService.updateChatConversation(conversation);
                }
            }
            
            // 更新上下文
            String context = chatContextService.updateContext(message.getConversationId(), message);
            
            // 生成AI响应
            String aiResponse = generateAIResponse(message, context);
            
            // 创建AI响应消息
            ChatMessage aiMessage = new ChatMessage();
            aiMessage.setConversationId(message.getConversationId());
            aiMessage.setSenderType("1"); // 系统发送
            aiMessage.setMessageType("0"); // 文本消息
            aiMessage.setContent(aiResponse);
            
            // 保存AI响应消息
            chatMessageService.insertChatMessage(aiMessage);
            
            // 更新上下文
            chatContextService.updateContext(message.getConversationId(), aiMessage);
            
            return AjaxResult.success(aiMessage);
        } catch (Exception e) {
            return AjaxResult.error(e.getMessage());
        }
    }
    
    /**
     * 获取历史消息
     */
    @GetMapping("/getHistoryMessages")
    public AjaxResult getHistoryMessages(@RequestParam Long conversationId) {
        try {
            List<ChatMessage> messages = chatMessageService.selectChatMessageByConversationId(conversationId);
            return AjaxResult.success(messages);
        } catch (Exception e) {
            return AjaxResult.error(e.getMessage());
        }
    }
    
    /**
     * 获取上下文
     */
    @GetMapping("/getContext")
    public AjaxResult getContext(@RequestParam Long conversationId) {
        try {
            String context = chatContextService.getContext(conversationId);
            return AjaxResult.success(context);
        } catch (Exception e) {
            return AjaxResult.error(e.getMessage());
        }
    }
    
    /**
     * 重置上下文
     */
    @PostMapping("/resetContext")
    public AjaxResult resetContext(@RequestParam Long conversationId) {
        try {
            chatContextService.resetContext(conversationId);
            return AjaxResult.success();
        } catch (Exception e) {
            return AjaxResult.error(e.getMessage());
        }
    }
    
    /**
     * 上传图片
     */
    @PostMapping("/uploadImage")
    public AjaxResult uploadImage(@RequestParam Long conversationId, @RequestParam MultipartFile file) {
        try {
            // 保存文件到服务器
            String filePath = saveFile(file);
            
            // 创建图片消息
            ChatMessage message = new ChatMessage();
            message.setConversationId(conversationId);
            message.setSenderType("0"); // 用户发送
            message.setMessageType("1"); // 图像描述
            message.setContent("用户上传了一张图片");
            message.setFilePath(filePath);
            message.setSendTime(new Date());
            
            // 分析图片，提取多模态信息
            chatContextService.analyzeMessage(message);
            
            // 保存消息
            chatMessageService.insertChatMessage(message);
            
            // 更新上下文
            String context = chatContextService.updateContext(conversationId, message);
            
            // 生成AI响应
            String aiResponse = generateAIResponse(message, context);
            
            // 创建AI响应消息
            ChatMessage aiMessage = new ChatMessage();
            aiMessage.setConversationId(conversationId);
            aiMessage.setSenderType("1"); // 系统发送
            aiMessage.setMessageType("0"); // 文本消息
            aiMessage.setContent(aiResponse);
            aiMessage.setSendTime(new Date());
            
            // 保存AI响应消息
            chatMessageService.insertChatMessage(aiMessage);
            
            // 更新上下文
            chatContextService.updateContext(conversationId, aiMessage);
            
            return AjaxResult.success(aiMessage);
        } catch (Exception e) {
            logger.error("上传图片失败", e);
            return AjaxResult.error("上传图片失败");
        }
    }
    
    /**
     * 上传语音
     */
    @PostMapping("/uploadVoice")
    public AjaxResult uploadVoice(@RequestParam Long conversationId, @RequestParam MultipartFile file) {
        try {
            // 保存文件到服务器
            String filePath = saveFile(file);
            
            // 创建语音消息
            ChatMessage message = new ChatMessage();
            message.setConversationId(conversationId);
            message.setSenderType("0"); // 用户发送
            message.setMessageType("3"); // 语音转文本
            message.setContent("用户上传了一条语音");
            message.setFilePath(filePath);
            message.setSendTime(new Date());
            
            // 分析语音，提取多模态信息
            chatContextService.analyzeMessage(message);
            
            // 保存消息
            chatMessageService.insertChatMessage(message);
            
            // 更新上下文
            String context = chatContextService.updateContext(conversationId, message);
            
            // 生成AI响应
            String aiResponse = generateAIResponse(message, context);
            
            // 创建AI响应消息
            ChatMessage aiMessage = new ChatMessage();
            aiMessage.setConversationId(conversationId);
            aiMessage.setSenderType("1"); // 系统发送
            aiMessage.setMessageType("0"); // 文本消息
            aiMessage.setContent(aiResponse);
            aiMessage.setSendTime(new Date());
            
            // 保存AI响应消息
            chatMessageService.insertChatMessage(aiMessage);
            
            // 更新上下文
            chatContextService.updateContext(conversationId, aiMessage);
            
            return AjaxResult.success(aiMessage);
        } catch (Exception e) {
            logger.error("上传语音失败", e);
            return AjaxResult.error("上传语音失败");
        }
    }
    
    /**
     * 生成思维导图数据
     */
    @GetMapping("/generateMindMap")
    public AjaxResult generateMindMap(@RequestParam Long conversationId) {
        try {
            List<ChatMessage> messages = chatMessageService.selectChatMessageByConversationId(conversationId);
            
            // 生成思维导图数据结构
            MindMapNode root = new MindMapNode();
            root.setId("root");
            root.setText("聊天记录");
            root.setChildren(new ArrayList<>());
            
            for (ChatMessage message : messages) {
                MindMapNode node = new MindMapNode();
                node.setId(UUID.randomUUID().toString());
                node.setText(message.getContent());
                node.setType(message.getSenderType().equals("0") ? "user" : "system");
                root.getChildren().add(node);
            }
            
            return AjaxResult.success(root);
        } catch (Exception e) {
            return AjaxResult.error(e.getMessage());
        }
    }
    
    /**
     * 生成时间线数据
     */
    @GetMapping("/generateTimeline")
    public AjaxResult generateTimeline(@RequestParam Long conversationId) {
        try {
            List<ChatMessage> messages = chatMessageService.selectChatMessageByConversationId(conversationId);
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss");
            
            // 生成时间线数据结构
            List<TimelineItem> timeline = new ArrayList<>();
            
            for (ChatMessage message : messages) {
                TimelineItem item = new TimelineItem();
                item.setId(UUID.randomUUID().toString());
                item.setTime(sdf.format(message.getCreateTime()));
                item.setContent(message.getContent());
                item.setType(message.getSenderType().equals("0") ? "user" : "system");
                timeline.add(item);
            }
            
            return AjaxResult.success(timeline);
        } catch (Exception e) {
            return AjaxResult.error(e.getMessage());
        }
    }
    
    /**
     * 生成流程图数据
     */
    @GetMapping("/generateFlowchart")
    public AjaxResult generateFlowchart(@RequestParam Long conversationId) {
        try {
            List<ChatMessage> messages = chatMessageService.selectChatMessageByConversationId(conversationId);
            
            // 生成流程图数据结构
            FlowchartData flowchart = new FlowchartData();
            flowchart.setNodes(new ArrayList<>());
            flowchart.setEdges(new ArrayList<>());
            
            for (int i = 0; i < messages.size(); i++) {
                ChatMessage message = messages.get(i);
                String nodeId = "node" + i;
                
                FlowchartNode node = new FlowchartNode();
                node.setId(nodeId);
                node.setLabel(message.getContent());
                node.setType(message.getSenderType().equals("0") ? "user" : "system");
                node.setX(100);
                node.setY(100 + i * 80);
                flowchart.getNodes().add(node);
                
                if (i > 0) {
                    FlowchartEdge edge = new FlowchartEdge();
                    edge.setSource("node" + (i - 1));
                    edge.setTarget(nodeId);
                    flowchart.getEdges().add(edge);
                }
            }
            
            return AjaxResult.success(flowchart);
        } catch (Exception e) {
            return AjaxResult.error(e.getMessage());
        }
    }
    
    /**
     * 更新可视化图表
     */
    @PostMapping("/updateVisualization")
    public AjaxResult updateVisualization(@RequestBody VisualizationUpdateRequest request) {
        try {
            // 这里可以添加更新可视化图表的逻辑
            // 例如：保存更新后的节点数据到数据库
            
            return AjaxResult.success("可视化数据更新成功");
        } catch (Exception e) {
            return AjaxResult.error(e.getMessage());
        }
    }
    
    /**
     * 获取基于可视化编辑的AI响应
     */
    @PostMapping("/getAIResponseForVisualization")
    public AjaxResult getAIResponseForVisualization(@RequestBody AIResponseRequest request) {
        try {
            // 获取当前对话的上下文
            String context = chatContextService.getContext(request.getConversationId());
            
            // 构建AI请求，包含可视化类型和编辑内容
            String aiPrompt = String.format("基于以下可视化内容和对话上下文，继续延伸讨论：\n\n可视化类型：%s\n编辑内容：%s\n\n对话上下文：%s",
                request.getVisualizationType(), request.getEditedContent(), context);
            
            // 这里可以添加调用AI接口的逻辑
            // 例如：String aiResponse = aiService.generateResponse(aiPrompt);
            String aiResponse = "这是基于更新后的可视化图表生成的AI响应（实际应用中会有真实的AI响应）";
            
            // 创建AI响应消息
            ChatMessage aiMessage = new ChatMessage();
            aiMessage.setConversationId(request.getConversationId());
            aiMessage.setSenderType("1"); // 系统发送
            aiMessage.setMessageType("0"); // 文本消息
            aiMessage.setContent(aiResponse);
            aiMessage.setCreateTime(new Date());
            
            // 保存AI响应消息
            chatMessageService.insertChatMessage(aiMessage);
            
            // 更新上下文
            chatContextService.updateContext(request.getConversationId(), aiMessage);
            
            return AjaxResult.success(aiMessage);
        } catch (Exception e) {
            return AjaxResult.error(e.getMessage());
        }
    }
    
    /**
     * 生成AI响应
     */
    private String generateAIResponse(ChatMessage message, String context) {
        // 这里可以根据消息类型和上下文生成不同的AI响应
        // 目前只是一个简单的实现，实际应用中应该调用真实的AI接口
        
        String aiResponse = "";
        
        switch (message.getMessageType()) {
            case "0": // 文本消息
                aiResponse = "这是AI对文本消息的响应：" + message.getContent();
                break;
                
            case "1": // 图像描述
                aiResponse = "这是AI对图片的响应：" + message.getContent();
                if (message.getImageDescription() != null && !message.getImageDescription().isEmpty()) {
                    aiResponse += "\n图片识别结果：" + message.getImageDescription();
                }
                break;
                
            case "2": // 文件内容
                aiResponse = "这是AI对文件的响应：" + message.getContent();
                break;
                
            case "3": // 语音转文本
                aiResponse = "这是AI对语音消息的响应：" + message.getVoiceText();
                break;
                
            default:
                aiResponse = "这是AI对未知类型消息的响应";
        }
        
        // 添加上下文信息
        if (context != null && !context.isEmpty()) {
            aiResponse += "\n\n上下文信息：" + context;
        }
        
        // 根据对话风格调整响应
        String styleCode = extractStyleCodeFromContext(context);
        aiResponse = adjustResponseByStyle(aiResponse, styleCode);
        
        return aiResponse;
    }
    
    /**
     * 从上下文中提取对话风格代码
     */
    private String extractStyleCodeFromContext(String context) {
        if (context == null || context.isEmpty()) {
            return "0"; // 默认学术严谨风格
        }
        
        String[] lines = context.split("\n");
        for (String line : lines) {
            if (line.startsWith("当前对话风格：")) {
                String styleName = line.substring(7);
                switch (styleName) {
                    case "学术严谨":
                        return "0";
                    case "方言口语":
                        return "1";
                    case "幽默风趣":
                        return "2";
                    case "正式商务":
                        return "3";
                    default:
                        return "0";
                }
            }
        }
        
        return "0"; // 默认学术严谨风格
    }
    
    /**
     * 根据对话风格调整响应内容
     */
    private String adjustResponseByStyle(String response, String styleCode) {
        switch (styleCode) {
            case "1": // 方言口语
                return convertToDialect(response);
            case "2": // 幽默风趣
                return addHumor(response);
            case "3": // 正式商务
                return makeFormal(response);
            case "0": // 学术严谨
            default:
                return response;
        }
    }
    
    /**
     * 将响应转换为方言口语风格
     */
    private String convertToDialect(String response) {
        // 这里只是一个简单的示例，实际应用中可以使用更复杂的转换逻辑
        return response.replace("这是AI对", "俺觉得")
                       .replace("的响应：", "说的是")
                       .replace("图片识别结果：", "这张图里有")
                       .replace("上下文信息：", "之前聊的是");
    }
    
    /**
     * 为响应添加幽默风趣的元素
     */
    private String addHumor(String response) {
        // 这里只是一个简单的示例，实际应用中可以使用更复杂的逻辑
        String[] jokes = {
            "（悄悄告诉你，我其实是个隐藏的段子手）",
            "（别问我为什么这么聪明，因为我喝了代码泡的茶）",
            "（人工智能也需要幽默感，对吧？）",
            "（以上回答由AI小助手倾情提供，如有雷同，纯属巧合）"
        };
        
        int randomIndex = (int) (Math.random() * jokes.length);
        return response + "\n" + jokes[randomIndex];
    }
    
    /**
     * 将响应转换为正式商务风格
     */
    private String makeFormal(String response) {
        // 这里只是一个简单的示例，实际应用中可以使用更复杂的转换逻辑
        return response.replace("这是AI对", "本系统针对")
                       .replace("的响应：", "作出如下回应：")
                       .replace("图片识别结果：", "图像分析结果显示：")
                       .replace("上下文信息：", "根据上下文记录：")
                       .replace("\n", "\n\t");
    }
    
    /**
     * 思维导图节点类
     */
    private static class MindMapNode {
        private String id;
        private String text;
        private String type;
        private List<MindMapNode> children;
        
        // Getters and setters
        public String getId() { return id; }
        public void setId(String id) { this.id = id; }
        public String getText() { return text; }
        public void setText(String text) { this.text = text; }
        public String getType() { return type; }
        public void setType(String type) { this.type = type; }
        public List<MindMapNode> getChildren() { return children; }
        public void setChildren(List<MindMapNode> children) { this.children = children; }
    }
    
    /**
     * 时间线项类
     */
    private static class TimelineItem {
        private String time;
        private String content;
        private String type;
        private String id;
        
        // Getters and setters
        public String getTime() { return time; }
        public void setTime(String time) { this.time = time; }
        public String getContent() { return content; }
        public void setContent(String content) { this.content = content; }
        public String getType() { return type; }
        public void setType(String type) { this.type = type; }
        public String getId() { return id; }
        public void setId(String id) { this.id = id; }
    }
    
    /**
     * 流程图数据类
     */
    private static class FlowchartData {
        private List<FlowchartNode> nodes;
        private List<FlowchartEdge> edges;
        
        // Getters and setters
        public List<FlowchartNode> getNodes() { return nodes; }
        public void setNodes(List<FlowchartNode> nodes) { this.nodes = nodes; }
        public List<FlowchartEdge> getEdges() { return edges; }
        public void setEdges(List<FlowchartEdge> edges) { this.edges = edges; }
    }
    
    /**
     * 流程图节点类
     */
    private static class FlowchartNode {
        private String id;
        private String label;
        private String type;
        private int x;
        private int y;
        
        // Getters and setters
        public String getId() { return id; }
        public void setId(String id) { this.id = id; }
        public String getLabel() { return label; }
        public void setLabel(String label) { this.label = label; }
        public String getType() { return type; }
        public void setType(String type) { this.type = type; }
        public int getX() { return x; }
        public void setX(int x) { this.x = x; }
        public int getY() { return y; }
        public void setY(int y) { this.y = y; }
    }
    
    /**
     * 流程图边类
     */
    private static class FlowchartEdge {
        private String source;
        private String target;
        
        // Getters and setters
        public String getSource() { return source; }
        public void setSource(String source) { this.source = source; }
        public String getTarget() { return target; }
        public void setTarget(String target) { this.target = target; }
    }
    
    /**
      * 可视化更新请求类
      */
     private static class VisualizationUpdateRequest {
         private Long conversationId;
         private String type;
         private String nodeId;
         private String content;
         
         // Getters and setters
         public Long getConversationId() { return conversationId; }
         public void setConversationId(Long conversationId) { this.conversationId = conversationId; }
         public String getType() { return type; }
         public void setType(String type) { this.type = type; }
         public String getNodeId() { return nodeId; }
         public void setNodeId(String nodeId) { this.nodeId = nodeId; }
         public String getContent() { return content; }
         public void setContent(String content) { this.content = content; }
     }
    
    /**
     * AI响应请求类
     */
    private static class AIResponseRequest {
        private Long conversationId;
        private String visualizationType;
        private String editedContent;
        
        // Getters and setters
        public Long getConversationId() { return conversationId; }
        public void setConversationId(Long conversationId) { this.conversationId = conversationId; }
        public String getVisualizationType() { return visualizationType; }
        public void setVisualizationType(String visualizationType) { this.visualizationType = visualizationType; }
        public String getEditedContent() { return editedContent; }
        public void setEditedContent(String editedContent) { this.editedContent = editedContent; }
    }
    
    /**
     * 保存文件到服务器
     */
    private String saveFile(MultipartFile file) throws IOException {
        // 实际应用中需要配置文件保存路径
        String uploadDir = "D:\\upload\\chat\\"; 
        
        // 创建目录（如果不存在）
        File dir = new File(uploadDir);
        if (!dir.exists()) {
            dir.mkdirs();
        }
        
        // 生成唯一文件名
        String fileName = UUID.randomUUID().toString() + "_" + file.getOriginalFilename();
        
        // 保存文件
        File dest = new File(uploadDir + fileName);
        file.transferTo(dest);
        
        // 返回文件路径
        return dest.getAbsolutePath();
    }
}