package com.lon0828.tester;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

//Main 클래스를 생성하며, Spring boot를 실행하고, 스케쥴러를 활성화 한다.(Service 레이어에서 사용)
@SpringBootApplication
@EnableScheduling
public class Main {

	//메인 메서드
	public static void main(String[] args) {
		//Spring boot application 실행
		SpringApplication.run(Main.class, args);
	}

}
