package com.example.aoptest;


import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)	// method level annotation
public @interface PerfLog {

    /**
     * 요청이 발생한 화면(페이지) 이름
     */
    String pageName();

    /**
     * 사용자가 실행한 동작 이름
     */
    String actionName();

    /**
     * CRUD 타입(SELECT/INSERT/UPDATE/DELETE)
     */
    String crudType();

}
