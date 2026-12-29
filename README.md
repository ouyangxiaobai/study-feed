# 学习交流平台 · Spring Boot 与 uni-app 的资源分页

[99源码网首页](https://ym.maptoface.com/) · [GitHub](https://github.com/ouyangxiaobai/study-feed) · [Gitee](https://gitee.com/asdfasdasdfe/study-feed)

库里有 12 条资源，首页却显示空列表。原小程序在获取学习资源时传了 page=10，服务端把它理解为**第十页**。这个仓库用一个能点击的本地实验，演示怎样复现、定位和修正它。

99源码网整理。仓库中的自有源码可免费获取，其他服务另列。

## 你可以运行什么

- 后端是 Spring Boot 2.2.4.RELEASE、MyBatis-Plus 和 MySQL。mini 目录是 Vue 2、uni-app 与 uView 的小程序源码，包含关注、最新、学习资源、发帖、留言和个人主页等页面。
- 本次验证了 Java 编译、导入 29 张空表、真实 GET 资源接口和浏览器交互。下面五张图来自随项目提供的**本地浏览器实验页**。它和小程序使用同一份分页函数，布局为实验单独编写。没有进行微信真机测试。
- demo.sql 只写入 12 条虚构的文件元数据。/demo/ 下的路径是占位符，不含视频。实验不需业务账号、微信凭证或云存储，也不播放视频。

![直接请求第十页，当前页空而总数为12](docs/tenth.png)

## Windows 本地安装

本次使用 JDK 21、Maven、MySQL 5.7.22。工程按 Java 8 源码级别编译。旧版依赖只适合隔离学习，请使用空库、本机回环地址和专用数据库用户，不要接入真实个人资料或开放公网。

### 1. 创建演示库

从项目根目录打开 MySQL 客户端，以 utf8mb4 连接。若已存在同名库请停止，在另一隔离实例操作。schema.sql 在当前连接临时关闭外键检查后建表并恢复。demo.sql 只运行一次。

~~~sql
CREATE DATABASE study_demo CHARACTER SET utf8mb4;
USE study_demo;
SOURCE schema.sql
SOURCE demo.sql
SELECT COUNT(*) AS total, MIN(id) AS first_id, MAX(id) AS last_id FROM sys_oss;
~~~

预期得到 12、1、12。应用账号需要访问 study_demo。实验只读资源列表，不使用原系统的管理员账号。

### 2. 在根目录的 PowerShell 窗口启动

Maven 首次运行需要下载依赖。下面为当前进程生成一次性本地签名配置，未预置口令。MySQL 非 3306 时请调整 DB_PORT。

~~~powershell
mvn compile org.apache.maven.plugins:maven-dependency-plugin:3.7.0:build-classpath "-Dmdep.outputFile=target/cp.txt"
$cp='target/classes;'+(Get-Content target/cp.txt -Raw).Trim()
$env:DB_PORT='3306'
$env:DB_USER=Read-Host '数据库用户'
$env:DB_PASSWORD=[Net.NetworkCredential]::new('',(Read-Host '数据库密码' -AsSecureString)).Password
$key=New-Object byte[] 40
[Security.Cryptography.RandomNumberGenerator]::Create().GetBytes($key)
$env:JWT_SECRET=[Convert]::ToBase64String($key)
java -cp $cp io.xxjlpt.Applications
~~~

看到 Started Applications 后打开 [本地分页实验](http://127.0.0.1:8082/index.html)。停止时按 Ctrl+C，关闭窗口清除环境变量。若端口被占用，在启动命令末尾加 --server.port=8090，并相应修改访问端口。

### 3. 按顺序对照页面和数据库

先点击「对照 · 第 10 页」。每页 5 条只有 3 页，因此这一页返回空数组。再点「从第 1 页开始」，应依次看到 12、11、10、09、08。

![首页返回5条](docs/first.png)

点一次「加载下一页」。检查 08 后面紧跟 07，末尾是 03。累计 10 条，第一批数据仍在。

![第二页追加5条](docs/second.png)

再点一次，末页只有 02、01，累计正好 12 条。按钮显示「没有下一页」并禁用。按编号比较比单独看数量更容易发现重复项。

![第三页只返回两条](docs/last.png)

点「刷新列表」，当前页回到 1，累计数回到 5。刷新不应该在原有 12 条后面再追加 5 条。

![刷新后重读首页](docs/refresh.png)

## 沿着请求读源码

| 位置 | 用途 |
| --- | --- |
| mini/pages/index/index.vue | 切换资源标签、触底加载、下拉重置 |
| mini/utils/paging.js | 保存页码和记录，请求进行中或到末页时跳过重复加载 |
| src/main/resources/static/index.html | 实验界面，Maven 将共用脚本复制到 static/js |
| AppPostController.java | GET /app/post/list 返回 page，POST 同路径用于帖子列表 |
| SysOssServiceImpl.java | 按 id 倒序分页，查询 sys_oss |
| common/utils/Query.java | page 表示页号，limit 表示每页上限，缺省为 10 |

可以在另一 PowerShell 窗口直接检查三个响应。GET 的数据位于 page.list，与最新动态接口的 result.data 不同。

~~~powershell
1..3 | ForEach-Object {
  $r=Invoke-RestMethod "http://127.0.0.1:8082/app/post/list?page=$_&limit=5"
  $r.page.list.id -join ','
}
~~~

原始请求只传 page=10，默认每页 10 条，12 条数据实际只有 2 页。为了便于观察追加过程，实验固定 limit=5。两种设置下第十页都返回空数组。实验在固定数据集上验证，多个用户同时增删内容时仍需另测跨页一致性。

## 小程序端与限制

1. 在 mini 目录执行 npm install 安装 uview-ui，用 HBuilderX 导入该目录为 Vue 2 的 uni-app 工程。
2. 在 manifest.json 配置自己的应用标识，检查 utils/config.js。默认地址仅供与服务同机的本地调试，手机上的回环地址指向手机自身。
3. 使用微信开发者工具时按自身项目配置合法服务域名、登录和文件存储。仓库移除了原标识、部署脚本、原业务数据与外部头像，关闭短信和原 IP 归属地查询。原站登录、发帖、关注、消息、上传与视频播放未联调。其他模块可能需要独立 Redis、云服务和初始配置。不要把旧版服务直接暴露给真机或公网。

**常见问题**　若首页空白，确认从 Maven 构建后访问 /index.html，不要直接双击文件。若资源总数为 0，确认脚本导入的实例与 DB_PORT 一致。若首屏只有 2 条，先检查请求页码和实际总数。重复导入导致主键冲突时，不要清理已有业务库，使用新的隔离实例。

## 许可与署名

自有代码使用 [MIT](LICENSE)。保留原作者署名及第三方声明。mini/package.json 保留原有 ISC 标记，第三方模块、图标及依赖按各自授权使用。
