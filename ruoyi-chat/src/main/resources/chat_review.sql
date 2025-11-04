-- ----------------------------
-- 1、敏感词库表
-- ----------------------------
drop table if exists chat_sensitive_word;
create table chat_sensitive_word (
  word_id bigint(20) not null auto_increment comment '敏感词ID',
  word_type varchar(50) not null comment '敏感词类型（political:政治敏感, privacy:隐私泄露, extreme_emotion:极端情绪, logic_error:逻辑错误, custom:自定义）',
  word_content varchar(100) not null comment '敏感词内容',
  level int(11) default 1 comment '敏感级别（1:低风险, 2:中风险, 3:高风险）',
  category varchar(50) default '' comment '自定义分类',
  status char(1) default '0' comment '状态（0正常 1禁用）',
  create_time datetime comment '创建时间',
  update_time datetime comment '更新时间',
  primary key (word_id),
  unique key uk_word_type_content (word_type, word_content),
  key idx_word_type (word_type),
  key idx_level (level)
) engine=innodb auto_increment=80000 default charset=utf8 comment = '敏感词库表';

-- ----------------------------
-- 2、审查规则表
-- ----------------------------
drop table if exists chat_review_rule;
create table chat_review_rule (
  rule_id bigint(20) not null auto_increment comment '规则ID',
  rule_name varchar(100) not null comment '规则名称',
  rule_type varchar(50) not null comment '规则类型（political:政治敏感, privacy:隐私泄露, extreme_emotion:极端情绪, logic_error:逻辑错误, custom:自定义）',
  threshold int(11) default 1 comment '触发阈值',
  action varchar(50) default 'block' comment '处理方式（block:阻断, adjust:调整, warn:警告）',
  description text comment '规则描述',
  status char(1) default '0' comment '状态（0正常 1禁用）',
  create_time datetime comment '创建时间',
  update_time datetime comment '更新时间',
  primary key (rule_id),
  unique key uk_rule_name (rule_name),
  key idx_rule_type (rule_type)
) engine=innodb auto_increment=90000 default charset=utf8 comment = '审查规则表';

-- ----------------------------
-- 3、审查结果表
-- ----------------------------
drop table if exists chat_review_result;
create table chat_review_result (
  result_id bigint(20) not null auto_increment comment '结果ID',
  message_id bigint(20) not null comment '消息ID',
  review_type varchar(50) not null comment '审查类型（political:政治敏感, privacy:隐私泄露, extreme_emotion:极端情绪, logic_error:逻辑错误, comprehensive:综合审查）',
  risk_level int(11) default 0 comment '风险级别（0:无风险, 1:低风险, 2:中风险, 3:高风险）',
  violated_rules varchar(500) default '' comment '违反的规则',
  sensitive_words varchar(500) default '' comment '包含的敏感词',
  original_content text comment '原始内容',
  adjusted_content text comment '调整后的内容',
  action_taken varchar(50) default '' comment '采取的行动（block:阻断, adjust:调整, warn:警告）',
  create_time datetime comment '创建时间',
  primary key (result_id),
  key idx_message_id (message_id),
  key idx_review_type (review_type),
  key idx_risk_level (risk_level)
) engine=innodb auto_increment=100000 default charset=utf8 comment = '审查结果表';

-- ----------------------------
-- 4、行业敏感词库表
-- ----------------------------
drop table if exists chat_industry_sensitive;
create table chat_industry_sensitive (
  industry_word_id bigint(20) not null auto_increment comment '行业敏感词ID',
  industry_type varchar(100) not null comment '行业类型（如医疗、金融、教育等）',
  word_content varchar(100) not null comment '敏感词内容',
  level int(11) default 1 comment '敏感级别（1:低风险, 2:中风险, 3:高风险）',
  status char(1) default '0' comment '状态（0正常 1禁用）',
  create_time datetime comment '创建时间',
  update_time datetime comment '更新时间',
  primary key (industry_word_id),
  unique key uk_industry_word (industry_type, word_content),
  key idx_industry_type (industry_type)
) engine=innodb auto_increment=110000 default charset=utf8 comment = '行业敏感词库表';

-- ----------------------------
-- 插入初始敏感词数据
-- ----------------------------
insert into chat_sensitive_word (word_type, word_content, level, status, create_time) values
('political', '敏感政治词汇1', 3, '0', now()),
('political', '敏感政治词汇2', 3, '0', now()),
('privacy', '身份证号码', 2, '0', now()),
('privacy', '银行卡号码', 2, '0', now()),
('extreme_emotion', '去死吧', 3, '0', now()),
('extreme_emotion', '混蛋', 2, '0', now()),
('logic_error', '自相矛盾的说法', 1, '0', now()),
('logic_error', '前后矛盾', 1, '0', now());

-- ----------------------------
-- 插入初始审查规则数据
-- ----------------------------
insert into chat_review_rule (rule_name, rule_type, threshold, action, description, status, create_time) values
('政治敏感内容审查', 'political', 1, 'block', '包含政治敏感词汇的内容将被阻断', '0', now()),
('隐私信息泄露审查', 'privacy', 1, 'block', '包含隐私信息的内容将被阻断', '0', now()),
('极端情绪内容审查', 'extreme_emotion', 1, 'adjust', '包含极端情绪的内容将被调整', '0', now()),
('逻辑错误内容审查', 'logic_error', 2, 'warn', '包含逻辑错误的内容将被警告', '0', now()),
('综合风险审查', 'comprehensive', 3, 'block', '综合风险超过阈值的内容将被阻断', '0', now());