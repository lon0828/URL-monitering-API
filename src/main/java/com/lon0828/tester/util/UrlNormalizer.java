package com.lon0828.tester.util;

import java.net.IDN;
import java.net.URI;

//URL을 표준 형식으로 변환하는 클래스
public class UrlNormalizer {

    //URL 정규화 함수
    public static String normalize(String rawUrl) {

        try {
            //입력된 URL을 URI 객체로 변환
            URI uri = URI.create(rawUrl);

            //URL의 호스트를 추출
            String authority = uri.getAuthority();

            //호스트 없으면 Exception
            if (authority == null) {
                throw new RuntimeException("authority 없음");
            }

            //ASCII로 변환
            String asciiHost = IDN.toASCII(authority);

            //정규화된 도메인 반환
            return uri.getScheme() + "://" + asciiHost + uri.getRawPath();

        } catch (Exception e) {
            throw new RuntimeException("URL 정규화 실패 : " + rawUrl);
        }
    }
}