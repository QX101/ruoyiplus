layui.use(['jquery', 'layer', 'element', 'util'], function() {
    var $ = layui.jquery;
    var layer = layui.layer;
    var element = layui.element;
    var util = layui.util;
    
    // 初始化聊天界面
    function initChat() {
        // 加载会话列表
        loadConversations();
        
        // 绑定发送消息按钮
        $('#sendMessageBtn').on('click', sendMessage);
        
        // 绑定消息输入框回车事件
        $('#messageInput').on('keydown', function(e) {
            if (e.keyCode === 13 && !e.shiftKey) {
                e.preventDefault();
                sendMessage();
            }
        });
        
        // 绑定可视化按钮
        $('#visualizeBtn').on('click', toggleVisualization);
    }
    
    // 加载会话列表
    function loadConversations() {
        $.ajax({
            url: '/chat/getConversations',
            type: 'GET',
            success: function(data) {
                if (data.code === 200) {
                    var conversations = data.data;
                    var conversationList = $('#conversationList');
                    conversationList.empty();
                    
                    conversations.forEach(function(conversation) {
                        conversationList.append('<li class="layui-nav-item" data-conversation-id="' + conversation.conversationId + '"><a href="javascript:;">' + conversation.conversationName + '</a></li>');
                    });
                    
                    // 绑定会话点击事件
                    conversationList.find('li').on('click', function() {
                        var conversationId = $(this).data('conversation-id');
                        loadMessages(conversationId);
                        $(this).addClass('layui-this').siblings().removeClass('layui-this');
                    });
                    
                    // 默认选择第一个会话
                    if (conversations.length > 0) {
                        conversationList.find('li:first').click();
                    }
                } else {
                    layer.error(data.msg);
                }
            },
            error: function() {
                layer.error('加载会话列表失败');
            }
        });
    }
    
    // 加载消息列表
    function loadMessages(conversationId) {
        $.ajax({
            url: '/chat/getHistoryMessages',
            type: 'GET',
            data: { conversationId: conversationId },
            success: function(data) {
                if (data.code === 200) {
                    var messages = data.data;
                    var messageList = $('#messageList');
                    messageList.empty();
                    
                    messages.forEach(function(message) {
                        var messageItem = $('<div class="message-item"></div>');
                        if (message.senderType === '0') {
                            messageItem.addClass('user-message');
                        } else {
                            messageItem.addClass('system-message');
                        }
                        
                        var content = $('<div class="message-content"></div>').text(message.content);
                        var timestamp = $('<div class="message-timestamp"></div>').text(util.toDateString(message.createTime, 'yyyy-MM-dd HH:mm:ss'));
                        
                        messageItem.append(content).append(timestamp);
                        messageList.append(messageItem);
                    });
                    
                    // 滚动到底部
                    messageList.scrollTop(messageList[0].scrollHeight);
                } else {
                    layer.error(data.msg);
                }
            },
            error: function() {
                layer.error('加载消息列表失败');
            }
        });
    }
    
    // 发送消息
    function sendMessage() {
        var messageInput = $('#messageInput');
        var content = messageInput.val().trim();
        var conversationId = $('#conversationList li.layui-this').data('conversation-id');
        
        if (!content) {
            layer.tips('请输入消息内容', messageInput, { tips: 1 });
            return;
        }
        
        if (!conversationId) {
            layer.error('请先选择一个会话');
            return;
        }
        
        // 添加临时消息
        var messageList = $('#messageList');
        var tempMessage = $('<div class="message-item user-message"><div class="message-content">' + content + '</div><div class="message-timestamp">发送中...</div></div>');
        messageList.append(tempMessage);
        messageList.scrollTop(messageList[0].scrollHeight);
        
        // 清空输入框
        messageInput.val('');
        
        // 获取用户选择的对话风格
        var styleSelect = $('#styleSelect');
        var conversationStyle = styleSelect.val();
        
        // 发送消息到后端
        $.ajax({
            url: '/chat/sendMessage',
            type: 'POST',
            contentType: 'application/json',
            data: JSON.stringify({
                conversationId: conversationId,
                content: content,
                messageType: '0',
                senderType: '0',
                conversationStyle: conversationStyle
            }),
            success: function(data) {
                if (data.code === 200) {
                    // 移除临时消息
                    tempMessage.remove();
                    
                    // 添加真实消息
                    var message = data.data;
                    var messageItem = $('<div class="message-item user-message"></div>');
                    var content = $('<div class="message-content"></div>').text(message.content);
                    var timestamp = $('<div class="message-timestamp"></div>').text(util.toDateString(message.createTime, 'yyyy-MM-dd HH:mm:ss'));
                    
                    messageItem.append(content).append(timestamp);
                    messageList.append(messageItem);
                    
                    // 添加AI响应
                    var aiMessageItem = $('<div class="message-item system-message"></div>');
                    var aiContent = $('<div class="message-content"></div>').text(message.content);
                    var aiTimestamp = $('<div class="message-timestamp"></div>').text(util.toDateString(message.createTime, 'yyyy-MM-dd HH:mm:ss'));
                    
                    aiMessageItem.append(aiContent).append(aiTimestamp);
                    messageList.append(aiMessageItem);
                    
                    // 滚动到底部
                    messageList.scrollTop(messageList[0].scrollHeight);
                } else {
                    layer.error(data.msg);
                    tempMessage.find('.message-timestamp').text('发送失败');
                }
            },
            error: function() {
                layer.error('发送消息失败');
                tempMessage.find('.message-timestamp').text('发送失败');
            }
        });
    }
    
    // 切换可视化界面
    function toggleVisualization() {
        var visualizationPanel = $('#visualizationPanel');
        var chatPanel = $('#chatPanel');
        
        if (visualizationPanel.is(':hidden')) {
            // 显示可视化面板
            visualizationPanel.show();
            chatPanel.hide();
            
            // 生成可视化内容
            generateVisualization();
        } else {
            // 隐藏可视化面板
            visualizationPanel.hide();
            chatPanel.show();
        }
    }
    
    // 生成可视化内容
    function generateVisualization() {
        var conversationId = $('#conversationList li.layui-this').data('conversation-id');
        if (!conversationId) {
            layer.error('请先选择一个会话');
            return;
        }
        
        // 生成思维导图
        generateMindMap(conversationId);
        
        // 生成时间线
        generateTimeline(conversationId);
        
        // 生成流程图
        generateFlowchart(conversationId);
    }
    
    // 生成思维导图
    function generateMindMap(conversationId) {
        $.ajax({
            url: '/chat/generateMindMap',
            type: 'GET',
            data: { conversationId: conversationId },
            success: function(data) {
                if (data.code === 200) {
                    var mindMapData = data.data;
                    renderMindMap(mindMapData);
                } else {
                    layer.error(data.msg);
                }
            },
            error: function() {
                layer.error('生成思维导图失败');
            }
        });
    }
    
    // 渲染思维导图
    function renderMindMap(data) {
        var mindMapContainer = document.getElementById('mindMap');
        
        // 使用D3.js或其他库来渲染思维导图
        // 这里提供一个简单的实现示例
        mindMapContainer.innerHTML = '';
        
        var svg = d3.select(mindMapContainer)
            .append('svg')
            .attr('width', '100%')
            .attr('height', '100%');
            
        var root = d3.hierarchy(data, function(d) { return d.children; });
        
        var treeLayout = d3.tree().size([800, 600]);
        treeLayout(root);
        
        // 绘制连线
        var links = svg.selectAll('.link')
            .data(root.descendants().slice(1))
            .enter()
            .append('path')
            .attr('class', 'link')
            .attr('fill', 'none')
            .attr('stroke', '#ccc')
            .attr('stroke-width', 2)
            .attr('d', function(d) {
                return 'M' + d.x + ',' + d.y + 'C' + d.x + ',' + (d.y + d.parent.y) / 2 + ' ' + d.parent.x + ',' + (d.y + d.parent.y) / 2 + ' ' + d.parent.x + ',' + d.parent.y;
            });
            
        // 绘制节点
        var nodes = svg.selectAll('.node')
            .data(root.descendants())
            .enter()
            .append('g')
            .attr('class', 'node')
            .attr('transform', function(d) { return 'translate(' + d.x + ',' + d.y + ')'; });
            
        nodes.append('circle')
            .attr('r', 10)
            .attr('fill', function(d) { return d.data.type === 'user' ? '#009688' : '#f0f0f0'; })
            .attr('stroke', '#333')
            .attr('stroke-width', 2);
            
        nodes.append('text')
            .attr('dx', function(d) { return d.children ? -12 : 12; })
            .attr('dy', 4)
            .text(function(d) { return d.data.content; })
            .style('font-size', '14px')
            .style('fill', '#333');
            
        // 添加交互
        nodes.on('click', function(d) {
            if (d3.event.detail === 2) {
                // 双击节点，编辑内容
                editNode(d);
            }
        });
    }
    
    // 编辑节点内容
    function editNode(node) {
        var textElement = d3.select(this).select('text');
        var currentText = textElement.text();
        
        // 创建输入框
        var input = document.createElement('input');
        input.type = 'text';
        input.value = currentText;
        input.style.fontSize = '14px';
        input.style.width = '200px';
        
        // 替换文本为输入框
        textElement.remove();
        d3.select(this).append('foreignObject')
            .attr('width', 200)
            .attr('height', 30)
            .append('xhtml:body')
            .html(input.outerHTML);
            
        // 聚焦输入框
        var inputElement = d3.select(this).select('input');
        inputElement.node().focus();
        inputElement.node().select();
        
        // 处理输入框事件
        inputElement.on('blur', function() {
            saveNodeEdit(node, this.value);
        });
        
        inputElement.on('keydown', function(e) {
            if (e.keyCode === 13) {
                saveNodeEdit(node, this.value);
            }
        });
    }
    
    // 保存节点编辑
    function saveNodeEdit(node, newText) {
        var foreignObject = d3.select(node).select('foreignObject');
        foreignObject.remove();
        
        // 更新节点文本
        d3.select(node).append('text')
            .attr('dx', node.children ? -12 : 12)
            .attr('dy', 4)
            .text(newText)
            .style('font-size', '14px')
            .style('fill', '#333');
            
        // 更新后端数据
        updateVisualizationData(node.data.id, 'mindmap', newText);
    }
    
    // 生成时间线
    function generateTimeline(conversationId) {
        $.ajax({
            url: '/chat/generateTimeline',
            type: 'GET',
            data: { conversationId: conversationId },
            success: function(data) {
                if (data.code === 200) {
                    var timelineData = data.data;
                    renderTimeline(timelineData);
                } else {
                    layer.error(data.msg);
                }
            },
            error: function() {
                layer.error('生成时间线失败');
            }
        });
    }
    
    // 渲染时间线
    function renderTimeline(data) {
        var timelineContainer = document.getElementById('timeline');
        timelineContainer.innerHTML = '';
        
        // 使用D3.js来渲染时间线
        var svg = d3.select(timelineContainer)
            .append('svg')
            .attr('width', '100%')
            .attr('height', '100%');
            
        // 设置边距
        var margin = { top: 50, right: 20, bottom: 30, left: 50 };
        var width = svg.node().getBoundingClientRect().width - margin.left - margin.right;
        var height = svg.node().getBoundingClientRect().height - margin.top - margin.bottom;
            
        // 创建容器
        var g = svg.append('g')
            .attr('transform', 'translate(' + margin.left + ',' + margin.top + ')');
            
        // 创建时间尺度 (支持ISO格式)
        var parseTime = d3.isoParse;
        var timeScale = d3.scaleTime()
            .domain(d3.extent(data, function(d) { return parseTime(d.time); }))
            .range([0, width]);
            
        // 创建垂直尺度
        var yScale = d3.scaleBand()
            .domain(d3.range(data.length))
            .range([0, height])
            .padding(0.5);
            
        // 绘制时间线
        g.append('line')
            .attr('class', 'timeline-line')
            .attr('x1', 0)
            .attr('y1', 0)
            .attr('x2', width)
            .attr('y2', 0)
            .style('stroke', '#ccc')
            .style('stroke-width', 2);
            
        // 绘制时间节点
        var nodes = g.selectAll('.timeline-node')
            .data(data)
            .enter()
            .append('g')
            .attr('class', 'timeline-node')
            .attr('transform', function(d, i) { return 'translate(' + timeScale(parseTime(d.time)) + ',' + yScale(i) + ')'; });
            
        // 绘制节点圆圈
        nodes.append('circle')
            .attr('r', 8)
            .attr('fill', function(d) { return d.type === 'user' ? '#009688' : '#f0f0f0'; })
            .attr('stroke', '#333')
            .attr('stroke-width', 2);
            
        // 绘制节点内容
        nodes.append('text')
            .attr('dx', 15)
            .attr('dy', 5)
            .text(function(d) { return d.content; })
            .style('font-size', '14px')
            .style('fill', '#333')
            .style('max-width', '200px')
            .style('word-wrap', 'break-word');
            
        // 添加时间标签
        nodes.append('text')
            .attr('dx', 15)
            .attr('dy', 25)
            .attr('class', 'timeline-time')
            .text(function(d) { return d3.timeFormat('%Y-%m-%d %H:%M')(parseTime(d.time)); })
            .style('font-size', '12px')
            .style('fill', '#999');
            
        // 添加交互
        nodes.on('click', function(d) {
            if (d3.event.detail === 2) {
                // 双击节点，编辑内容
                editTimelineNode(d, this);
            }
        });
    }
    
    // 编辑时间线节点
    function editTimelineNode(node, element) {
        var textElement = d3.select(element).select('text');
        var currentText = textElement.text();
        
        // 创建输入框
        var input = document.createElement('input');
        input.type = 'text';
        input.value = currentText;
        input.style.fontSize = '14px';
        input.style.width = '200px';
        
        // 替换文本为输入框
        textElement.remove();
        d3.select(element).append('foreignObject')
            .attr('width', 200)
            .attr('height', 30)
            .append('xhtml:body')
            .html(input.outerHTML);
            
        // 聚焦输入框
        var inputElement = d3.select(element).select('input');
        inputElement.node().focus();
        inputElement.node().select();
        
        // 处理输入框事件
        inputElement.on('blur', function() {
            saveTimelineNodeEdit(node, element, this.value);
        });
        
        inputElement.on('keydown', function(e) {
            if (e.keyCode === 13) {
                saveTimelineNodeEdit(node, element, this.value);
            }
        });
    }
    
    // 保存时间线节点编辑
    function saveTimelineNodeEdit(node, element, newText) {
        var foreignObject = d3.select(element).select('foreignObject');
        foreignObject.remove();
        
        // 更新节点文本
        d3.select(element).append('text')
            .attr('dx', 15)
            .attr('dy', 5)
            .text(newText)
            .style('font-size', '14px')
            .style('fill', '#333')
            .style('max-width', '200px')
            .style('word-wrap', 'break-word');
            
        // 更新后端数据
        updateVisualizationData(node.id, 'timeline', newText);
    }
    
    // 生成流程图
    function generateFlowchart(conversationId) {
        $.ajax({
            url: '/chat/generateFlowchart',
            type: 'GET',
            data: { conversationId: conversationId },
            success: function(data) {
                if (data.code === 200) {
                    var flowchartData = data.data;
                    renderFlowchart(flowchartData);
                } else {
                    layer.error(data.msg);
                }
            },
            error: function() {
                layer.error('生成流程图失败');
            }
        });
    }
    
    // 渲染流程图
    function renderFlowchart(data) {
        var flowchartContainer = document.getElementById('flowchart');
        flowchartContainer.innerHTML = '';
        
        // 使用D3.js来渲染流程图
        var svg = d3.select(flowchartContainer)
            .append('svg')
            .attr('width', '100%')
            .attr('height', '100%');
            
        // 创建力导向图
        var simulation = d3.forceSimulation(data.nodes)
            .force('link', d3.forceLink(data.edges).id(function(d) { return d.id; }))
            .force('charge', d3.forceManyBody().strength(-300))
            .force('center', d3.forceCenter(400, 300));
            
        // 绘制连线
        var links = svg.append('g')
            .attr('class', 'links')
            .selectAll('line')
            .data(data.edges)
            .enter()
            .append('line')
            .attr('stroke', '#ccc')
            .attr('stroke-width', 2);
            
        // 绘制节点
        var nodes = svg.append('g')
            .attr('class', 'nodes')
            .selectAll('g')
            .data(data.nodes)
            .enter()
            .append('g')
            .call(d3.drag()
                .on('start', dragstarted)
                .on('drag', dragged)
                .on('end', dragended));
            
        // 节点圆圈
        nodes.append('circle')
            .attr('r', 15)
            .attr('fill', function(d) { return d.type === 'user' ? '#009688' : '#f0f0f0'; })
            .attr('stroke', '#333')
            .attr('stroke-width', 2);
            
        // 节点标签
        nodes.append('text')
            .attr('dx', 20)
            .attr('dy', 5)
            .text(function(d) { return d.label; })
            .style('font-size', '14px')
            .style('fill', '#333');
            
        // 模拟更新
        simulation.on('tick', function() {
            links
                .attr('x1', function(d) { return d.source.x; })
                .attr('y1', function(d) { return d.source.y; })
                .attr('x2', function(d) { return d.target.x; })
                .attr('y2', function(d) { return d.target.y; });
                
            nodes
                .attr('transform', function(d) { return 'translate(' + d.x + ',' + d.y + ')'; });
        });
        
        // 拖拽事件处理
        function dragstarted(d) {
            if (!d3.event.active) simulation.alphaTarget(0.3).restart();
            d.fx = d.x;
            d.fy = d.y;
        }
        
        function dragged(d) {
            d.fx = d3.event.x;
            d.fy = d3.event.y;
        }
        
        function dragended(d) {
            if (!d3.event.active) simulation.alphaTarget(0);
            d.fx = null;
            d.fy = null;
            
            // 更新节点位置
            updateNodePosition(d.id, d.x, d.y);
        }
        
        // 添加双击编辑节点功能
        nodes.on('dblclick', function(d) {
            editFlowchartNode(d);
        });
    }
    
    // 编辑流程图节点
    function editFlowchartNode(node) {
        var textElement = d3.select(this).select('text');
        var currentText = textElement.text();
        
        // 创建输入框
        var input = document.createElement('input');
        input.type = 'text';
        input.value = currentText;
        input.style.fontSize = '14px';
        input.style.width = '200px';
        
        // 替换文本为输入框
        textElement.remove();
        d3.select(this).append('foreignObject')
            .attr('width', 200)
            .attr('height', 30)
            .append('xhtml:body')
            .html(input.outerHTML);
            
        // 聚焦输入框
        var inputElement = d3.select(this).select('input');
        inputElement.node().focus();
        inputElement.node().select();
        
        // 处理输入框事件
        inputElement.on('blur', function() {
            saveFlowchartNodeEdit(node, this.value);
        });
        
        inputElement.on('keydown', function(e) {
            if (e.keyCode === 13) {
                saveFlowchartNodeEdit(node, this.value);
            }
        });
    }
    
    // 保存流程图节点编辑
    function saveFlowchartNodeEdit(node, newText) {
        var foreignObject = d3.select(this).select('foreignObject');
        foreignObject.remove();
        
        // 更新节点文本
        d3.select(this).append('text')
            .attr('dx', 20)
            .attr('dy', 5)
            .text(newText)
            .style('font-size', '14px')
            .style('fill', '#333');
            
        // 更新后端数据
        updateVisualizationData(node.id, 'flowchart', newText);
    }
    
    // 更新节点位置
    function updateNodePosition(nodeId, x, y) {
        var conversationId = $('#conversationList li.layui-this').data('conversation-id');
        
        $.ajax({
            url: '/chat/updateVisualization',
            type: 'POST',
            contentType: 'application/json',
            data: JSON.stringify({
                conversationId: conversationId,
                type: 'flowchart',
                nodeId: nodeId,
                x: x,
                y: y
            }),
            success: function(data) {
                if (data.code !== 200) {
                    layer.error(data.msg);
                }
            },
            error: function() {
                layer.error('更新节点位置失败');
            }
        });
    }
    
    // 更新可视化数据并获取AI响应
    function updateVisualizationData(nodeId, type, content) {
        var conversationId = $('#conversationList li.layui-this').data('conversation-id');
        
        $.ajax({
            url: '/chat/updateVisualization',
            type: 'POST',
            contentType: 'application/json',
            data: JSON.stringify({
                conversationId: conversationId,
                type: type,
                nodeId: nodeId,
                content: content
            }),
            success: function(data) {
                if (data.code === 200) {
                    // 获取AI响应
                    getAIResponseForVisualization(conversationId, type, content);
                } else {
                    layer.error(data.msg);
                }
            },
            error: function() {
                layer.error('更新可视化数据失败');
            }
        });
    }
    
    // 获取基于可视化编辑的AI响应
    function getAIResponseForVisualization(conversationId, type, content) {
        $.ajax({
            url: '/chat/getAIResponseForVisualization',
            type: 'POST',
            contentType: 'application/json',
            data: JSON.stringify({
                conversationId: conversationId,
                visualizationType: type,
                editedContent: content
            }),
            success: function(data) {
                if (data.code === 200) {
                    // 添加AI响应到聊天记录
                    addAIResponseToChat(data.data);
                    
                    // 重新生成可视化内容
                    generateVisualization();
                } else {
                    layer.error(data.msg);
                }
            },
            error: function() {
                layer.error('获取AI响应失败');
            }
        });
    }
    
    // 添加AI响应到聊天记录
    function addAIResponseToChat(aiResponse) {
        var messageList = $('#messageList');
        var aiMessageItem = $('<div class="message-item system-message"></div>');
        var aiContent = $('<div class="message-content"></div>').text(aiResponse.content);
        var aiTimestamp = $('<div class="message-timestamp"></div>').text(util.toDateString(aiResponse.createTime, 'yyyy-MM-dd HH:mm:ss'));
        
        aiMessageItem.append(aiContent).append(aiTimestamp);
        messageList.append(aiMessageItem);
        
        // 滚动到底部
        messageList.scrollTop(messageList[0].scrollHeight);
    }
    
    // 初始化
    initChat();
});