## Filter
1.定义Filter:定义一个类，实现Filter接口，并实现其所有方法

```java
public class DemoFilter implements Filter{
    //初始化方法，web服务器启动，创建Filter实例时调用，只调用一次
    public void init(FilterConfig filterCOnfig) throws ServletException{
        System.out.println("init");
    }
    //拦截到请求时，调用该方法，可以调用多次
    public void doFilter(ServletRequest servletRequest,ServletResponse servletResponse,FilterChain chain)throws Exception{
        System.out.println("拦截到了请求");
        chain.doFilter(servletRequest,servletResponse);
    }
    //销毁方法，web服务器关闭时调用，只调用一次
    public void destory(){
        System.out.println("destory");
    }
}
```
2.配置Filter:Filter类上加@WebFilter注解，配置拦截路径，引导类上加 @ServletComponentScan开启Servlet组件支持

- 获取请求url
- 判断请求url中是否包含login,如果包含,说明是登录操作，放行
- 获取请求头中的令牌(token)
- 获取令牌是否存在，如果不存在，响应401
- 解析token,如果解析失败，响应401
- 放行

# Filter拦截路径
- 拦截具体路径 /login 只有访问/login路径时，才会被拦截
- 目录拦截 /emps/* 访问/emps下的所有资源，才会被拦截
- 拦截所有 /* 访问所有资源，都会被拦截

# 过滤器链
一个web应用中，可以配置多个过滤器，这多个过滤器就形成了一个过滤器链
过滤器1->过滤器2->资源
过滤器的放行其实是放行到了下一个过滤器，最后一个过滤器放行后才会到资源

顺序: 注解配置的FIlter,优先级时按照过滤器类名(字符串)的自然排序