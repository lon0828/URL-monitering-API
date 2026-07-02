package com.lon0828.tester.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

//URL 응답 시간 측정 결과를 저장하는 엔티티
@Entity
@Table(name = "request_log")
@Getter
@Setter
@NoArgsConstructor
public class RequestLog {

    //primary 키
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    //기타 칼럼
    private String url;

    private int year;
    private int month;
    private int day;
    private int hour;
    private int min;
    private int sec;

    private LocalDateTime requestTime;

    private long responseTime;

    //생성자
    public RequestLog(
            String url,
            int year,
            int month,
            int day,
            int hour,
            int min,
            int sec,
            LocalDateTime requestTime,
            long responseTime
    ) {
        this.url = url;
        this.year = year;
        this.month = month;
        this.day = day;
        this.hour = hour;
        this.min = min;
        this.sec = sec;
        this.requestTime = requestTime;
        this.responseTime = responseTime;
    }
}