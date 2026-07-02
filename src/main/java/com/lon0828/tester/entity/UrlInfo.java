package com.lon0828.tester.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

//URL 정보를 저장하는 엔티티
@Entity
@Table(name = "registered_url")
@Getter
@Setter
@NoArgsConstructor
public class UrlInfo {

    //primary 키
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    //등록된 URL
    @Column(unique = true, nullable = false)
    private String url;

    //URL 초기화 생성자
    public UrlInfo(String url) {
        this.url = url;
    }
}
