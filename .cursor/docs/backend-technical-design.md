# 地质互助平台后端技术设计方案

## 1. 项目概述

### 1.1 项目背景
地质互助平台是一个连接地质设备需求方（发包方）与具备设备或技能的供应方（承接方）的信息对接平台。后端系统基于 Spring Boot 框架开发，为微信小程序前端提供 RESTful API 服务。

### 1.2 技术栈
- **框架**: Spring Boot 2.7.16
- **ORM**: MyBatis 2.3.1 + MyBatis-Plus 3.4.2
- **数据库**: MySQL 8.0.22
- **连接池**: Druid 1.1.17
- **工具库**: Hutool 5.7.22, Guava 30.0-jre
- **JSON处理**: FastJSON 1.2.76, Gson 2.8.5
- **JWT认证**: jjwt 0.11.5
- **微信支付**: wechatpay-java 0.2.10
- **其他**: Lombok, PageHelper 1.4.1

### 1.3 项目结构
```
com.lvdouwanzi
├── common/          # 公共组件
│   ├── advice/      # 响应体增强
│   ├── configure/   # 配置类
│   ├── exception/   # 异常处理
│   ├── filter/      # 过滤器
│   ├── handler/     # 处理器
│   └── interceptor/ # 拦截器
├── controller/      # 控制器层
├── service/         # 服务层
│   ├── biz/         # 业务服务
│   ├── admin/       # 管理服务
│   └── rpc/         # RPC服务
├── dao/             # 数据访问层
│   ├── entity/      # 实体类
│   └── mapper/      # Mapper接口
├── pojo/            # 数据传输对象
│   ├── req/         # 请求对象
│   ├── resp/        # 响应对象
│   ├── common/      # 公共对象
│   └── enums/       # 枚举类
└── mybatisplus/     # MyBatis-Plus配置
```

## 2. 核心功能模块设计

### 2.1 用户模块 (User)

#### 2.1.1 功能说明
- 微信小程序登录/注册
- 用户信息管理
- 用户权限控制

#### 2.1.2 数据库设计
**表名**: `user_info`

| 字段名 | 类型 | 说明 |
|--------|------|------|
| id | BIGINT | 主键ID |
| wx_open_id | VARCHAR | 微信OpenID |
| wx_session_key | VARCHAR | 微信SessionKey |
| wx_nick_name | VARCHAR | 微信昵称 |
| wx_avatar_url | VARCHAR | 微信头像URL |
| wx_random_avatar_url | VARCHAR | 随机头像URL |
| area_code | VARCHAR | 地区编码 |
| mobile | VARCHAR | 手机号 |
| is_enable | TINYINT | 是否启用 |
| is_delete | TINYINT | 是否删除 |
| update_time | TIMESTAMP | 更新时间 |
| create_time | TIMESTAMP | 创建时间 |

#### 2.1.3 API设计
- `POST /user/login` - 微信登录
- `GET /user/info` - 获取用户信息
- `POST /user/update` - 更新用户信息

### 2.2 项目发布模块 (Project)

#### 2.2.1 功能说明
- 发包方发布项目需求
- 承接方发布服务能力
- 项目信息管理

#### 2.2.2 数据库设计
**表名**: `project_info` (需新建)

| 字段名 | 类型 | 说明 |
|--------|------|------|
| id | BIGINT | 主键ID |
| user_id | BIGINT | 发布用户ID |
| project_type | TINYINT | 项目类型：1-发包，2-承接 |
| province | VARCHAR | 省份 |
| city | VARCHAR | 城市 |
| district | VARCHAR | 区县 |
| latitude | DECIMAL(10,7) | 纬度 |
| longitude | DECIMAL(10,7) | 经度 |
| category | VARCHAR | 职业类别（发包方和承接方都可选） |
| content | VARCHAR(500) | 项目描述 |
| extra | VARCHAR(500) | 补充信息 |
| phone | VARCHAR(20) | 联系电话（发包方和承接方都可选） |
| image_urls | TEXT | 图片URL列表（JSON） |
| status | TINYINT | 状态：0-待审核，1-已发布，2-已下架 |
| is_enable | TINYINT | 是否启用 |
| is_delete | TINYINT | 是否删除 |
| view_count | INT | 浏览次数 |
| update_time | TIMESTAMP | 更新时间 |
| create_time | TIMESTAMP | 创建时间 |

#### 2.2.3 API设计
- `POST /project/publish` - 发布项目
- `GET /project/list` - 获取项目列表
- `GET /project/detail` - 获取项目详情
- `GET /project/map` - 获取地图标记点数据
- `POST /project/update` - 更新项目
- `POST /project/delete` - 删除项目

### 2.3 地图模块 (Map)

#### 2.3.1 功能说明
- 地图标记点数据提供
- 地理位置相关查询
- 弹幕信息流数据（直接从项目表查询，无需单独表）

#### 2.3.2 API设计
- `GET /map/markers` - 获取地图标记点
  - 参数: `province`(可选), `city`(可选), `type`(可选: package/service)
  - 返回: 标记点列表（包含坐标、类型、基本信息）
- `GET /map/bullets` - 获取弹幕列表（从项目表查询）
  - 参数: `province`(必填), `limit`(默认10)
  - 返回: 弹幕信息列表（格式化的项目信息）
- `GET /map/statistics` - 获取省份统计数据
  - 返回: 各省份项目数量统计

### 2.4 拍摄模块 (Shooting)

#### 2.4.1 功能说明
- 用户上传现场拍摄照片
- 拍摄内容管理
- 支持水印相机上传

#### 2.4.2 数据库设计
**表名**: `shooting_info` (需新建)

| 字段名 | 类型 | 说明 |
|--------|------|------|
| id | BIGINT | 主键ID |
| user_id | BIGINT | 上传用户ID |
| project_id | BIGINT | 关联项目ID（可选） |
| title | VARCHAR(100) | 标题 |
| description | VARCHAR(500) | 描述 |
| image_urls | TEXT | 图片URL列表（逗号分隔的云存储地址） |
| location | VARCHAR | 拍摄地点 |
| latitude | DECIMAL(10,7) | 纬度 |
| longitude | DECIMAL(10,7) | 经度 |
| view_count | INT | 浏览次数 |
| is_watermark | TINYINT | 是否带水印 |
| status | TINYINT | 状态：0-待审核，1-已发布，2-已下架 |
| is_enable | TINYINT | 是否启用 |
| is_delete | TINYINT | 是否删除 |
| update_time | TIMESTAMP | 更新时间 |
| create_time | TIMESTAMP | 创建时间 |

**说明**: 
- `image_urls` 字段存储多张图片的云存储地址，使用逗号分隔，例如：`https://cdn.example.com/img1.jpg,https://cdn.example.com/img2.jpg`
- 最多支持9张图片

#### 2.4.3 API设计
- `POST /shooting/upload` - 上传拍摄内容
- `GET /shooting/list` - 获取拍摄列表
- `GET /shooting/detail` - 获取拍摄详情
- `GET /shooting/my` - 获取我的拍摄
- `POST /shooting/delete` - 删除拍摄

### 2.5 搜索模块 (Search)

#### 2.5.1 功能说明
- 项目搜索（关键词、地区、类型）
- 搜索结果高亮
- 搜索历史记录

#### 2.5.2 API设计
- `GET /search/project` - 搜索项目
  - 参数: `keyword`, `province`, `city`, `type`, `page`, `limit`
  - 返回: 搜索结果列表
- `GET /search/suggest` - 搜索建议
  - 参数: `keyword`
  - 返回: 搜索建议列表

### 2.6 推荐模块 (Recommend)

#### 2.7.1 功能说明
- 项目推荐算法
- 个性化推荐
- 热门推荐

#### 2.7.2 数据库设计
**表名**: `recommend_info` (已存在，需扩展)

#### 2.7.3 API设计
- `GET /recommend/list` - 获取推荐列表
  - 参数: `user_id`(可选), `type`, `limit`
  - 返回: 推荐项目列表

### 2.7 敏感词过滤模块 (Sensitive)

#### 2.8.1 功能说明
- 内容敏感词检测
- 敏感词库管理
- 自动过滤违规内容

#### 2.7.2 数据库设计
**表名**: `sensitive_info` (已存在)

#### 2.7.3 实现方案
- 使用 Trie 树实现敏感词过滤
- 在发布、拍摄等接口中自动检测
- 支持配置敏感词库

## 3. 技术实现细节

### 3.1 认证与授权

#### 3.1.1 微信登录流程
1. 前端调用 `wx.login()` 获取 `code`
2. 后端调用微信接口 `code2Session` 获取 `openid` 和 `session_key`
3. 后端生成 JWT Token 返回给前端
4. 前端后续请求携带 Token

#### 3.1.2 JWT Token 设计
```java
{
  "userId": 123456,
  "openId": "wx_open_id",
  "exp": 1234567890
}
```

#### 3.1.3 拦截器配置
- 配置 JWT 拦截器，验证 Token
- 公开接口（登录、注册）不拦截
- 需要认证的接口验证 Token 有效性

### 3.2 文件上传

#### 3.2.1 图片上传
- 支持多图上传（最多9张）
- 图片格式验证（jpg, png, jpeg）
- 图片大小限制（单张不超过5MB）
- 上传到云存储（七牛云/OSS）
- 返回图片URL列表

#### 3.2.2 水印处理
- 支持添加水印（时间、地点、用户信息）
- 使用图片处理库添加水印

### 3.3 地理位置处理

#### 3.3.1 坐标存储
- 使用 `DECIMAL(10,7)` 存储经纬度
- 支持 GCJ-02 坐标系（微信小程序标准）

#### 3.3.2 距离计算
- 使用 Haversine 公式计算两点间距离
- 支持按距离排序查询

#### 3.3.3 地图聚合
- 地图缩放时聚合标记点
- 返回聚合后的标记点数据

### 3.4 分页查询

#### 3.4.1 PageHelper 配置
```java
PageHelper.startPage(pageNum, pageSize);
List<ProjectInfo> list = projectMapper.selectList();
PageInfo<ProjectInfo> pageInfo = new PageInfo<>(list);
```

#### 3.4.2 分页参数
- `page`: 页码（从1开始）
- `limit`: 每页数量（默认10，最大100）

### 3.5 缓存策略

#### 3.5.1 Redis 缓存（可选）
- 热门项目列表缓存（5分钟）
- 省份统计数据缓存（10分钟）
- 项目列表缓存（1分钟）
- 用户信息缓存（30分钟）

#### 3.5.2 缓存更新
- 项目发布/更新时清除相关缓存
- 定时任务刷新统计数据

### 3.6 数据校验

#### 3.6.1 参数校验
- 使用 `@Valid` 注解进行参数校验
- 自定义校验规则

#### 3.6.2 业务校验
- 用户状态校验
- 项目状态校验
- 权限校验

### 3.7 异常处理

#### 3.7.1 全局异常处理
```java
@ControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(BusinessException.class)
    public ResponseResult handleBusinessException(BusinessException e) {
        // 处理业务异常
    }
}
```

#### 3.7.2 异常码设计
- 使用枚举定义异常码
- 统一异常响应格式

### 3.8 日志记录

#### 3.8.1 日志级别
- ERROR: 系统错误、异常
- WARN: 警告信息
- INFO: 关键操作日志
- DEBUG: 调试信息

#### 3.8.2 日志内容
- 用户操作日志
- API 请求日志
- 异常日志
- 性能日志

## 4. 数据库设计

### 4.1 表关系图
```
user_info (用户表)
    ├── project_info (项目表) - 1:N
    └── shooting_info (拍摄表) - 1:N

project_info (项目表)
    └── shooting_info (拍摄表) - 1:N
```

### 4.2 索引设计
- `user_info`: `wx_open_id` (唯一索引)
- `project_info`: `user_id`, `province`, `city`, `project_type`, `status`, `create_time`
- `shooting_info`: `user_id`, `project_id`, `status`, `create_time`

### 4.3 数据字典

#### 项目类型 (project_type)
- 1: 发包
- 2: 承接

#### 项目状态 (status)
- 0: 待审核
- 1: 已发布
- 2: 已下架


## 5. API 接口规范

### 5.1 请求规范
- 统一使用 POST/GET 方法
- 请求头: `Content-Type: application/json`
- 认证: `Authorization: Bearer {token}`

### 5.2 响应规范
```json
{
  "code": 200,
  "message": "success",
  "data": {},
  "timestamp": 1234567890
}
```

### 5.3 错误码规范
- 200: 成功
- 400: 参数错误
- 401: 未授权
- 403: 无权限
- 404: 资源不存在
- 500: 服务器错误

## 6. 安全设计

### 6.1 数据安全
- 敏感信息加密存储（手机号、身份证等）
- SQL 注入防护（使用参数化查询）
- XSS 攻击防护（内容过滤）

### 6.2 接口安全
- Token 过期时间设置（7天）
- 接口限流（防止恶意请求）
- IP 白名单（管理接口）

### 6.3 内容安全
- 敏感词过滤
- 图片内容审核（接入第三方审核）
- 用户举报机制

## 7. 性能优化

### 7.1 数据库优化
- 合理使用索引
- 避免全表扫描
- 分页查询优化
- 读写分离（可选）

## 8. 部署方案

### 8.1 部署流程
1. 代码打包: `mvn clean package`
2. 上传 JAR 包到服务器
3. 启动服务: `java -jar sorn-web.jar --spring.profiles.active=online`
4. 健康检查

### 8.2 监控告警
- 应用监控（CPU、内存、线程）
- 接口监控（响应时间、错误率）
- 数据库监控（连接数、慢查询）

## 9. 开发规范

### 9.1 代码规范
- 遵循阿里巴巴 Java 开发手册
- 使用 Lombok 简化代码
- 统一异常处理
- 统一日志格式

### 9.2 命名规范
- 类名: 大驼峰 (UserController)
- 方法名: 小驼峰 (getUserInfo)
- 常量: 大写下划线 (MAX_SIZE)
- 数据库表: 小写下划线 (user_info)

### 9.3 注释规范
- 类和方法必须有 JavaDoc 注释
- 复杂逻辑添加行内注释
- 接口文档注释

## 10. 参考资料

- [产品需求文档](./geology-mutual-aid-prd.md)
- [前端设计指南](../rules/geology-mutual-aid-guideline.mdc)
- Spring Boot 官方文档
- MyBatis-Plus 官方文档
- 微信小程序开发文档

