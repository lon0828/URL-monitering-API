package com.lon0828.tester.dto;

import lombok.Getter;
import lombok.Setter;

//클라이언트가 전달하는 URL 요청 정보를 저장하는 DTO.
//@getter, @Setter 어노테이션으로 getter와 setter를 자동 생성
@Getter
@Setter
public class UrlRequest {

    private String url;
}