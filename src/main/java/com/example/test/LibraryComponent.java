package com.example.test;

import org.springframework.stereotype.Component;

@Component
public class LibraryComponent {

    private final LibraryService libraryService;

    // 🔥 생성자 주입: 스프링이 LibraryService 구현체(LibraryImplementation)를 넣어줌
    public LibraryComponent(LibraryService libraryService) {
        this.libraryService = libraryService;
    }

    // 애플리케이션에서 호출할 메서드
    public void runDemo() {

        System.out.println("=== 초기 책 목록 ===");
        libraryService.getBooks()
                .forEach(title -> System.out.println("- " + title));

        // 책 추가
        libraryService.addBook("이것이 자바다");

        System.out.println("\n=== 책 추가 후 목록 ===");
        libraryService.getBooks()
                .forEach(title -> System.out.println("- " + title));
    }
}
