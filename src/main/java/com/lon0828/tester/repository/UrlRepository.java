package com.lon0828.tester.repository;

import com.lon0828.tester.entity.UrlInfo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

//등록된 URL 정보를 관리하는 레포지토리, DB 조회 및 저장을 한다. Spring boot 기능으로 자동 구현
public interface UrlRepository extends JpaRepository<UrlInfo, Long> {

    //URL을 이용해서 등록 여부 조사
    Optional<UrlInfo> findByUrl(String url);

}