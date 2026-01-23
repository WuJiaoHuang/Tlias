1. 在maven中引入pageHelper的依赖
2. 定义Mapper接口的查询方法，无需考虑分页
3. 在Service方法中实现分页查询

使用pageHelper的sql语句不能用分号
PageHelper仅仅对紧跟在其后的第一个查询语句进行分页处理



pageInfo是PageHelper提供的一个分页信息包装类，它不仅仅包含查询到的数据列表，还包含了所有分页相关的元数据信息

```

//没有PageInfo时，只能返回数据列表
List<Emp> empList = empMapper.list(param);
return empList;  //前端只知道这页的数据，不知道总共有多少页

//使用PageInfo时，返回的是一个完整的分页数据包
PageInfo<Emp> pageInfo = PageInfo.of(empList);
return pageInfo;    //前端知道:当前页数据+总页数+总记录数+导航信息等
```

## PageHelper分页查询完整教程
前端请求(page=1&pageSize=10)
-> Controller(接收参数)
-> Service(设置分页参数)
-> Mapper(执行查询)
-> PageHelper(自动拦截sql)
-> 返回PageInfo给前端

