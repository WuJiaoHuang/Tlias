# MyBatis Mapper返回类型的规律
## 1. 返回单个对象，用实体类接收

适用于铲鲟单条记录（根据主键查询，查询单个详情）
```xml
<select id="getEmpById" resultType="com.example.Emp">
SELECT * FROM emp WHERE id = #{id}
</select>
```

```java
Emp emp = empMapper.getEmpById(1);
```


## 2.返回对象列表，用List<实体类>接收

```xml
<select id="getAllEmps" resultType="com.example.Emp">
    SELECT * FROM emp
</select>
```

```java

// 调用方式：返回对象列表
List<Emp> empList = empMapper.getAllEmps();
```


## 3.返回map,用Map<String,Object>接收

```xml
<!-- 查询单条记录，返回Map -->
<select id="getEmpMapById" resultType="java.util.Map">
    SELECT name, job, salary FROM emp WHERE id = #{id}
</select>
```


```java
// 调用方式：返回单个Map
Map<String, Object> empMap = empMapper.getEmpMapById(1);
// 内容示例：{"name":"张三","job":1,"salary":8000}
```

## 4.返回map列表，用List<Map<String,Object接收>>

```xml
<!-- 这就是你例子中的情况！ -->
<select id="countEmpJobData" resultType="java.util.Map">
    select job as position, count(*) as count from emp group by job
</select>

```

```java
// 调用方式：返回Map列表
List<Map<String, Object>> result = empMapper.countEmpJobData();
// 内容示例：[{"position":"讲师","count":8}, {"position":"班主任","count":5}]
```


## 5.返回单个值，用基本类型或包装类接收

```xml
<select id="countAllEmps" resultType="java.lang.Integer">
    SELECT COUNT(*) FROM emp
</select>
```


