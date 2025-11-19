package com.example.test;

import java.util.List;

// 도서관 서비스에 필요한 기능 정의
public interface LibraryService {

    // 책 제목 추가
    void addBook(String title);

    // 전체 책 목록 조회
    List<String> getBooks();
}
