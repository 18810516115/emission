-- jeecg3.act_z_business definition

CREATE TABLE `act_z_business` (
  `id` varchar(255) NOT NULL,
  `create_by` varchar(255) DEFAULT NULL,
  `create_time` datetime DEFAULT NULL,
  `del_flag` int(11) DEFAULT 0,
  `update_by` varchar(255) DEFAULT NULL,
  `update_time` datetime DEFAULT NULL,
  `proc_def_id` varchar(255) DEFAULT NULL COMMENT '流程定义id',
  `proc_inst_id` varchar(255) DEFAULT NULL COMMENT '流程实例id',
  `result` int(11) DEFAULT 0 COMMENT '结果状态 0未提交默认 1处理中 2通过 3驳回',
  `status` int(11) DEFAULT 0 COMMENT '状态 0草稿默认 1处理中 2结束',
  `table_id` varchar(255) DEFAULT NULL COMMENT '关联表id',
  `title` varchar(255) DEFAULT NULL COMMENT '申请标题',
  `user_id` varchar(255) DEFAULT NULL COMMENT '创建用户id',
  `apply_time` datetime DEFAULT NULL COMMENT '提交申请时间',
  `is_history` bit(1) DEFAULT NULL COMMENT '历史标记',
  `table_name` varchar(255) DEFAULT NULL COMMENT '数据表名',
  `type_id` varchar(50) DEFAULT NULL COMMENT '流程类型id',
  `tenant_id` varchar(45) DEFAULT NULL,
  `process_key` varchar(100) DEFAULT NULL COMMENT '流程定义key',
  PRIMARY KEY (`id`),
  KEY `act_z_business_proc_def_id_IDX` (`proc_def_id`,`proc_inst_id`,`result`,`status`) USING BTREE,
  KEY `act_z_business_process_key_IDX` (`process_key`,`tenant_id`,`table_name`,`user_id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='流程业务扩展表';


-- jeecg3.act_z_node definition

CREATE TABLE `act_z_node` (
  `id` varchar(255) NOT NULL,
  `create_by` varchar(255) DEFAULT NULL,
  `create_time` datetime DEFAULT NULL,
  `del_flag` int(11) DEFAULT NULL,
  `update_by` varchar(255) DEFAULT NULL,
  `update_time` datetime DEFAULT NULL,
  `node_id` varchar(255) DEFAULT NULL,
  `type` varchar(255) DEFAULT NULL,
  `relate_id` varchar(255) DEFAULT NULL,
  `proc_def_id` varchar(50) DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `act_z_node_proc_def_id_IDX` (`proc_def_id`,`relate_id`,`node_id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- jeecg3.act_z_process definition

CREATE TABLE `act_z_process` (
  `id` varchar(255) NOT NULL,
  `create_by` varchar(255) DEFAULT NULL,
  `create_time` datetime DEFAULT NULL,
  `del_flag` int(11) DEFAULT NULL,
  `update_by` varchar(255) DEFAULT NULL,
  `update_time` datetime DEFAULT NULL,
  `category_id` varchar(255) DEFAULT 'oa',
  `deployment_id` varchar(255) DEFAULT NULL,
  `description` varchar(255) DEFAULT NULL,
  `diagram_name` varchar(255) DEFAULT NULL,
  `latest` bit(1) DEFAULT NULL,
  `name` varchar(255) DEFAULT NULL,
  `process_key` varchar(255) DEFAULT NULL,
  `status` int(11) DEFAULT NULL,
  `version` int(11) DEFAULT NULL,
  `business_table` varchar(255) DEFAULT NULL,
  `route_name` varchar(255) DEFAULT NULL,
  `roles` varchar(225) DEFAULT NULL,
  `type_id` varchar(50) DEFAULT NULL,
  `sort` int(11) DEFAULT NULL,
  `report_model_id` varchar(50) DEFAULT NULL,
  `tenant_id` varchar(45) DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `act_z_process_category_id_IDX` (`category_id`,`deployment_id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- jeecg3.act_z_table definition

CREATE TABLE `act_z_table` (
  `id` varchar(45) NOT NULL,
  `create_by` varchar(45) DEFAULT NULL,
  `create_time` datetime DEFAULT NULL,
  `update_by` varchar(45) DEFAULT NULL,
  `update_time` datetime DEFAULT NULL,
  `sys_org_code` varchar(45) DEFAULT NULL,
  `table_name` varchar(45) DEFAULT NULL,
  `table_path` varchar(145) DEFAULT NULL,
  `remark` varchar(45) DEFAULT NULL,
  `route_type` int(11) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;