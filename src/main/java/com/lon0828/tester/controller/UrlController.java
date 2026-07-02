package com.lon0828.tester.controller;

import com.lon0828.tester.dto.UrlRequest;
import com.lon0828.tester.service.MonitoringService;
import com.lon0828.tester.service.UrlService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
//URL 등록 및 즉시 응답 시간 측정을 위한 API를 제공하는 컨트롤러.
//클라이언트 요청을 받아서 서비스 계층으로 전달.
@RestController
@RequiredArgsConstructor
public class UrlController {

    //URL 등록 관련 서비스와 URL 응답 시간 측정 서비스
    private final UrlService urlService;
    private final MonitoringService monitoringService;

    //URL 등록과 관련된 API. URL 등록 후 등록 결과를 반환.
    @PostMapping("/registration")
    public String register(@RequestBody UrlRequest request) {

        //url 등록 서비스 호출
        urlService.register(request.getUrl());

        return "등록 완료";
    }

    //지정한 URL에 즉시 HTTP request를 보낸 뒤 평균 시간과 함께 둘의 차를 반환
    @PostMapping("/check")
    public Map<String, Object> check(
            @RequestBody UrlRequest request)
            throws Exception {

        //응답 시간 측정 결과 반환
        return monitoringService.check(
                request.getUrl()
        );
    }
}