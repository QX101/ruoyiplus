-- ----------------------------
-- 1、对话会话表
-- ----------------------------
drop table if exists chat_conversation;
create table chat_conversation (
  conversation_id bigint(20) not null auto_increment comment '会话ID',
  user_id int(11) not null comment '用户ID',
  conversation_name varchar(200) default '' comment '会话名称',
  status char(1) default '0' comment '会话状态（0正常 1关闭）',
  conversation_style char(1) default '0' comment '对话风格（0学术严谨 1方言口语 2幽默风趣 3正式商务）',
  create_time datetime comment '创建时间',
  update_time datetime comment '更新时间',
  primary key (conversation_id)
) engine=innodb auto_increment=1000 default charset=utf8 comment = '对话会话表';

-- ----------------------------
-- 2、对话消息表
-- ----------------------------
drop table if exists chat_message;
create table chat_message (
  message_id bigint(20) not null auto_increment comment '消息ID',
  conversation_id bigint(20) not null comment '会话ID',
  user_id int(11) not null comment '用户ID',
  message_type char(1) not null comment '消息类型（0文本 1图片 2文件 3语音）',
  content text comment '消息内容',
  file_path varchar(200) default '' comment '文件路径',
  file_name varchar(100) default '' comment '文件名',
  file_size bigint(20) default 0 comment '文件大小',
  image_width int(11) default 0 comment '图片宽度',
  image_height int(11) default 0 comment '图片高度',
  voice_duration int(11) default 0 comment '语音时长（秒）',
  sender_type char(1) not null comment '发送者类型（0用户 1系统）',
  status char(1) default '0' comment '消息状态（0正常 1删除）',
  conversation_style char(1) default '0' comment '对话风格（0学术严谨 1方言口语 2幽默风趣 3正式商务）',
  create_time datetime comment '创建时间',
  primary key (message_id),
  key idx_conversation_id (conversation_id),
  key idx_user_id (user_id),
  key idx_create_time (create_time)
) engine=innodb auto_increment=10000 default charset=utf8 comment = '对话消息表';

-- ----------------------------
-- 3、知识图谱实体表
-- ----------------------------
drop table if exists kg_entity;
create table kg_entity (
  entity_id bigint(20) not null auto_increment comment '实体ID',
  entity_name varchar(100) not null comment '实体名称',
  entity_type varchar(50) not null comment '实体类型（如人物、地点、概念等）',
  description text comment '实体描述',
  popularity int(11) default 0 comment '实体热度',
  create_time datetime comment '创建时间',
  update_time datetime comment '更新时间',
  primary key (entity_id),
  unique key uk_entity_name_type (entity_name, entity_type),
  key idx_entity_type (entity_type),
  key idx_popularity (popularity)
) engine=innodb auto_increment=20000 default charset=utf8 comment = '知识图谱实体表';

-- ----------------------------
-- 4、知识图谱关系表
-- ----------------------------
drop table if exists kg_relation;
create table kg_relation (
  relation_id bigint(20) not null auto_increment comment '关系ID',
  from_entity_id bigint(20) not null comment '起始实体ID',
  to_entity_id bigint(20) not null comment '目标实体ID',
  relation_type varchar(50) not null comment '关系类型（如属于、包含、相关等）',
  weight decimal(3,2) default 0.00 comment '关系权重',
  description text comment '关系描述',
  create_time datetime comment '创建时间',
  update_time datetime comment '更新时间',
  primary key (relation_id),
  key idx_from_entity_id (from_entity_id),
  key idx_to_entity_id (to_entity_id),
  key idx_relation_type (relation_type)
) engine=innodb auto_increment=30000 default charset=utf8 comment = '知识图谱关系表';

-- ----------------------------
-- 5、实体-消息关联表
-- ----------------------------
drop table if exists kg_entity_message;
create table kg_entity_message (
  association_id bigint(20) not null auto_increment comment '关联ID',
  entity_id bigint(20) not null comment '实体ID',
  message_id bigint(20) not null comment '消息ID',
  relevance decimal(3,2) default 0.00 comment '关联度',
  create_time datetime comment '创建时间',
  primary key (association_id),
  unique key uk_entity_message (entity_id, message_id),
  key idx_entity_id (entity_id),
  key idx_message_id (message_id)
) engine=innodb auto_increment=40000 default charset=utf8 comment = '实体-消息关联表';

-- ----------------------------
-- 6、对话片段表
-- ----------------------------
drop table if exists chat_segment;
create table chat_segment (
  segment_id bigint(20) not null auto_increment comment '片段ID',
  conversation_id bigint(20) not null comment '会话ID',
  start_message_id bigint(20) not null comment '起始消息ID',
  end_message_id bigint(20) not null comment '结束消息ID',
  segment_type varchar(50) not null comment '片段类型（如问题、回答、讨论等）',
  summary text comment '片段摘要',
  key_concepts varchar(500) default '' comment '关键概念',
  create_time datetime comment '创建时间',
  update_time datetime comment '更新时间',
  primary key (segment_id),
  key idx_conversation_id (conversation_id),
  key idx_segment_type (segment_type)
) engine=innodb auto_increment=50000 default charset=utf8 comment = '对话片段表';

-- ----------------------------
-- 7、AI角色表
-- ----------------------------
drop table if exists ai_role;
create table ai_role (
  role_id bigint(20) not null auto_increment comment '角色ID',
  role_name varchar(100) not null comment '角色名称',
  role_description varchar(500) default '' comment '角色描述',
  role_persona text comment '角色人设（如：职场导师、心理咨询师、创意伙伴）',
  status char(1) default '0' comment '角色状态（0正常 1禁用）',
  conversation_style char(1) default '0' comment '对话风格（0学术严谨 1方言口语 2幽默风趣 3正式商务）',
  priority int(11) default 0 comment '角色优先级（用于多角色对话时的发言顺序）',
  create_time datetime comment '创建时间',
  update_time datetime comment '更新时间',
  primary key (role_id),
  unique key uk_role_name (role_name),
  key idx_status (status),
  key idx_priority (priority)
) engine=innodb auto_increment=60000 default charset=utf8 comment = 'AI角色表';

-- ----------------------------
-- 8、会话角色关联表
-- ----------------------------
drop table if exists chat_conversation_role;
create table chat_conversation_role (
  association_id bigint(20) not null auto_increment comment '关联ID',
  conversation_id bigint(20) not null comment '会话ID',
  role_id bigint(20) not null comment '角色ID',
  is_active char(1) default '1' comment '是否活跃（0不活跃 1活跃）',
  create_time datetime comment '创建时间',
  primary key (association_id),
  unique key uk_conversation_role (conversation_id, role_id),
  key idx_conversation_id (conversation_id),
  key idx_role_id (role_id)
) engine=innodb auto_increment=70000 default charset=utf8 comment = '会话角色关联表';

-- ----------------------------
-- 修改对话消息表，添加角色ID字段
-- ----------------------------
alter table chat_message add column role_id bigint(20) default null comment '角色ID（AI角色发送的消息才会有值）';
alter table chat_message add key idx_role_id (role_id);