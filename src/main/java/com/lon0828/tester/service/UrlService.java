package com.lon0828.tester.service;

import com.lon0828.tester.entity.UrlInfo;
import com.lon0828.tester.repository.UrlRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.lon0828.tester.util.UrlNormalizer;

//URL 등록과 중복 확인하는 서비스 클래스
@Service
@RequiredArgsConstructor
public class UrlService {
    //DB 연결 위해 가져오기
    private final UrlRepository repository;

    //URL 정규화 후 DB에 등록
    public void register(String url) {

        url = UrlNormalizer.normalize(url);

        //이미 등록된 URL이라면 Exception
        if (repository.findByUrl(url).isPresent()) {
            throw new RuntimeException("이미 등록된 URL");
        }

        //DB 저장
        repository.save(new UrlInfo(url));
    }
}