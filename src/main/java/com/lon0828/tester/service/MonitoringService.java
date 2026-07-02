package com.lon0828.tester.service;

import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.net.HttpURLConnection;
import java.net.URL;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import com.lon0828.tester.util.UrlNormalizer;

//URL의 응답 시간을 측정하고 평균과 비교하는 서비스 클래스
@Service
@RequiredArgsConstructor
public class MonitoringService {

    private final JdbcTemplate jdbcTemplate;

    //URL에 HTTP request를 보내고 평균과 비교하여 반환
    public Map<String, Object> check(String url) throws Exception {

        url = UrlNormalizer.normalize(url);

        //현재 응답 시간 측정
        long start = System.currentTimeMillis();

        HttpURLConnection conn =
                (HttpURLConnection) new URL(url).openConnection();

        conn.setRequestMethod("GET");
        conn.getResponseCode();

        long currentResponseTime =
                System.currentTimeMillis() - start;

        LocalDateTime now = LocalDateTime.now();

        //동시간대 평균 응답 시간 조회
        Double avg =
                jdbcTemplate.queryForObject(
                        """
                        SELECT AVG(response_time)
                        FROM request_log
                        WHERE url = ?
                        AND hour = ?
                        """,
                        Double.class,
                        url,
                        now.getHour()
                );

        //평균 데이터가 없는 경우, 0으로 처리
        if (avg == null) {
            avg = 0.0;
        }

        //응답 결과를 생성 및 반환
        Map<String, Object> result = new HashMap<>();

        result.put("responseTime", currentResponseTime);
        result.put("averageResponseTime", avg);
        result.put("difference", currentResponseTime - avg);

        return result;
    }
}