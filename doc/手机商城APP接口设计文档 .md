手机商城APP

baseUrl: [http://localhost:8080](http://localhost:8080)

### 1、手机信息列表

/phone/info

参数：

返回：

```json
{
    list:[
        {
            phoneImage:[String],
            phoneName:[String],
            price:[Float],
            phoneId:[Long]
        }
    ]
}
```

### 2、手机详情

/phone/detail

参数：

phoneId:[Long]

返回：

```json
{
    coverImages:[String[]],
    brand:[String]
    phoneName:[String],
    price:[Float],
    phoneDetail:[String]
}
```

# 手机商城CONSOLE

baseUrl: [http://localhost:8081](http://localhost:8081)

### 1、手机新增

/phone/create

参数:

coverImage:[String]
brand:[String]
phoneName:[String]
price:[Float]
phoneDetail:[String]

返回:

自增id是：自增id or 失败

### 2、手机修改

/phone/update

参数:

phoneId:[Long]
coverImage:[String]
brand:[String]
phoneName:[String]
price:[Float]
phoneDetail:[String]

返回:

成功or失败

### 3、手机删除

/phone/delete

参数:

phoneId:[Long]

返回:

成功or失败

# 数据库设计

```sql
create database if not exists mobile_marketplace;
use mobile_marketplace;
create table if not exists `phone_shoping_mall`(
    `id` bigint unsigned not null auto_increment,
    `cover_images` varchar(2000) character set utf8mb4 collate 
     utf8mb4_unicode_ci not null comment '轮播图首页$拼接',
    `brand` varchar(20) character set utf8mb4 collate utf8mb4_unicode_ci not null
    comment '手机品牌',
    `phone_name` varchar(50) character set utf8mb4 collate utf8mb4_unicode_ci
    not null comment '手机名称',
    `price` decimal(10,2) unsigned not null comment '手机价格',
    `phone_detail` varchar(1000) character set utf8mb4 collate utf8mb4_unicode_ci
    not null comment '手机详情',
    `create_time` int unsigned not null,
    `update_time` int unsigned not null,
    `is_deleted` tinyint unsigned not null default '0',
    primary key (`id`),
    unique key `idx_phone_name`(`phone_name`),
    key `idx_price`(`price`),
    key `idx_brand_price`(`brand`, `price`)
)engine = innodb default charset=utf8mb4 collate=utf8mb4_unicode_ci comment '手机表';
```
