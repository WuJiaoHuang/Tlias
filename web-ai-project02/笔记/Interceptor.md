# 拦截器(Interceptor)
- 概念:是一种动态拦截方法调用的机制，类似于过滤器。Spring框架中提供的，主要用于动态拦截控制器方法的执行
- 作用：拦截请求。在指定的方法调用后，根据用户需要执行预先设定的代码


1. 定义拦截器，实现HandlerInterceptor接口，并实现其所有方法
2. 注册拦截器

```java
@Component
public class DemoInterceptor implements HandlerInterceptor{
    @Override//目标资源执行方法前执行，返回true,放行，返回false,不放行
    public boolean preHandle(HttpServletRequest req,HttpSerevletResponse resp,Object handler)throws Exception{
        return true;
    }
    @Override//目标资源方法执行后执行
    public void postHandler(HttpServletRequest req,HttpServletResponse resp,Object handler,ModelANdView mv)throws Exception{
        System.out.println("preHandler...");
    }
    @Override//视图渲染完毕后执行，现在基本用不到
    public void afterCompletion(HttpServletRequest req,HttpServletResponse resp,Object handler,Exception ex)throws Exception{
        System.out.println("afterCompletion...");
    }
}

```

```java
@Configuration
public class WebConfig implements  WebMvcConfigurer{
    @Autowired
    private DemoInterceptor demoINterceptor;
    @Override
    public void addInterceptors(InterceptorRegistry regitry){
        //拦截器中用/**表示拦截所有的
        registry.addINterceptor(demoInterceptor).addPathPattterns("/**");
    }
}
```


/* 一级路径 能匹配/depts,/emps,/login,不能匹配/depts/1
/** 任意级路径 能匹配/depts,/depts/1,/depts/1/2
/depts/* /depts下的一级路径 能匹配/depts/1,不能匹配/depts/1/2,/depts
/depts/** /depts下的任意级路径 能匹配/depts,/depts/1,/depts/1/2,不能匹配/emps/1


过滤器和拦截器同时存在放行前先经过过滤器(filter)再经过拦截器

# filter和interceptor区别
1. 接口规范不同:过滤器需要实现filter接口,而拦截器需要实现HandlerInterceptor接口
2. 拦截范围不同,过滤器filter会拦截所有的资源,而interceptor只会拦截spring环境中的资源
 