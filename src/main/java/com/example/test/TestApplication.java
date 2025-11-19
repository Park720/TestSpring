package com.example.test;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class TestApplication {

    public static void main(String[] args) {

        // 스프링 부트 + IoC 컨테이너 시작
        ApplicationContext context =
                SpringApplication.run(TestApplication.class, args);

        // LibraryComponent Bean 가져오기
        LibraryComponent libraryComponent = context.getBean(LibraryComponent.class);

        // 데모 실행 (내부에서 LibraryService 사용)
        libraryComponent.runDemo();
    }
}
