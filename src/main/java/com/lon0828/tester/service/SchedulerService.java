package com.lon0828.tester.service;

import com.lon0828.tester.entity.UrlInfo;
import com.lon0828.tester.repository.UrlRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.net.HttpURLConnection;
import java.net.URL;
import java.time.LocalDateTime;

//등록된 URL에 주기적으로 HTTP request를 보내서 응답 시간 기록
@Service
@RequiredArgsConstructor
public class SchedulerService {

    private final UrlRepository repository;
    private final JdbcTemplate jdbcTemplate;

    //300000ms = 5m 마다 등록된 모든 URL의 응답 시간을 측정 및 DB에 저장
    @Scheduled(fixedRate = 300000)
    public void monitorAll() {

        //모든 URL에 대해 응답 시간을 측정
        for (UrlInfo info : repository.findAll()) {

            try {

                //응답 시간 계산
                long start = System.currentTimeMillis();

                HttpURLConnection conn =
                        (HttpURLConnection) new URL(info.getUrl()).openConnection();

                conn.setRequestMethod("GET");
                conn.setConnectTimeout(5000);
                conn.setReadTimeout(5000);

                conn.getResponseCode();

                long responseTime =
                        System.currentTimeMillis() - start;

                LocalDateTime now = LocalDateTime.now();

                //데이터 등록
                jdbcTemplate.update("""
                        INSERT INTO request_log
                        (
                            url,
                            year,
                            month,
                            day,
                            hour,
                            min,
                            sec,
                            request_time,
                            response_time
                        )
                        VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)
                        """,
                        info.getUrl(),
                        now.getYear(),
                        now.getMonthValue(),
                        now.getDayOfMonth(),
                        now.getHour(),
                        now.getMinute(),
                        now.getSecond(),
                        now,
                        responseTime
                );

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}