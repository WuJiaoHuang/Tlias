stream可以看作一个高级的迭代器，用来对集合进行链式操作
集合数据->转换为Stream->各种中间操作->终端操作得到结果

```java

List<Object> jobList = list.stream()        // 1. 创建Stream
    .map(dataMap -> dataMap.get("pos"))     // 2. 转换操作：提取pos值
    .toList();                              // 3. 收集为List
```
### filter:筛选想要的
假设list = [1,2,3,4,5]
```java
Listt<Integer> result = list.stream()
        .filter(num->num%2==0)  //条件：偶数
        .toList();  //结果:[2,4,6]
```

### map:转换，一对一变形
```java
List<Object> jobList = list.stream()
        .map(dataMap->dataMap.get("pos"))   //每个map变成它的pos值
        .toList();

```

### toList():转进容器 
