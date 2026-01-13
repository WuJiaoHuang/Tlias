### 动态sql:随着用户的输入或外部条件的变化而变化的sql语句

<if>:判断条件是否成立，如果条件为true,则拼接sql
    
        <if test="gender!=null">
            and e.gender = #{gender}
        </if>


<foreach>属性：用于批量操作
```
<insert id="insertBatch">
    insert into emp_expr (emp_id,begin,end,company,job) values
    <foreach collection="exprList" item="expr" seperator=",">
    (#{expr.empId},#{expr.begin},#{expr.end},#{expr.conpany},#{expr.job})
    </foreach>
</insert>
```

- 这里的expr.不可以省略

collection:集合名称
item:集合遍历出来的元素/项
seperator:每一次遍历使用的分隔符
open:遍历开始前拼接的片段
close:遍历结束后拼接的片段

在这个例子中，如果没有seperator=",",就会变成
insert into emp_expr (emp_id,begin,end,company,job) values
(empId,begin,end,company,job)
(empId,begin,end,company,job)


加了seperator=","就变成了
在这个例子中，如果没有seperator=",",就会变成
insert into emp_expr (emp_id,begin,end,company,job) values
(empId,begin,end,company,job),
(empId,begin,end,company,job)


同理，在 
```insert into a(name) values
<foreach collection="nameList" item="name" begin="("  end=")">
    #{name}
</foreach>
```
就是insert into a(name) values(name1,name2)
如果不加begin,end就是insert into a(name) values name1,name2

