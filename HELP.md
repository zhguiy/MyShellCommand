# Getting Started

### Reference Documentation

For further reference, please consider the following sections:

* [Official Apache Maven documentation](https://maven.apache.org/guides/index.html)
* [Spring Boot Maven Plugin Reference Guide](https://docs.spring.io/spring-boot/3.4.8/maven-plugin)
* [Create an OCI image](https://docs.spring.io/spring-boot/3.4.8/maven-plugin/build-image.html)
* [Spring Shell](https://docs.spring.io/spring-shell/reference/index.html)

### Maven Parent overrides

Due to Maven's design, elements are inherited from the parent POM to the project POM.
While most of the inheritance is fine, it also inherits unwanted elements like `<license>` and `<developers>` from the
parent.
To prevent this, the project POM contains empty overrides for these elements.
If you manually switch to a different parent and actually want the inheritance, you need to remove those overrides.

### 测试命令
~~~ jshelllanguage
f2e cmd --InsertExcel 1 --DataFileName 2
~~~

~~~ jshelllanguage
f2e cmd --InsertExcel /Users/zhengguiyang/File/test.xlsx --CommitRow 100 --SheetName Sheet1 --DataFileName /Users/zhengguiyang/File/test.txt --DataFileFieldSeparator , --DataFileCharSet GBK --DataFileNumberTypeCols [2,3] --ExcelStartRowNum 1 --ExcelStartColNum 1
f2e c --InsertExcel /Users/zhengguiyang/File/test.xlsx --CommitRow 100 --SheetName Sheet1 --DataFileName /Users/zhengguiyang/File/test.txt --DataFileFieldSeparator , --DataFileCharSet GBK --DataFileNumberTypeCols [2,3] --ExcelStartRowNum 1 --ExcelStartColNum 1
~~~

~~~ jshelllanguage
f2e file --JsonPath /Users/zhengguiyang/file/test/jobs.json
f2e f --JsonPath /Users/zhengguiyang/file/test/jobs.json
~~~