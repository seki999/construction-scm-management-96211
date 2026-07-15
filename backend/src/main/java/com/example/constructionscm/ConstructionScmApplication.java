package com.example.constructionscm;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 建設業向け SCM 管理ポータルの API 起動点。
 * 実在企業の情報を扱わず、中立的な検証データだけで業務フローを再現する。
 */
@SpringBootApplication
public class ConstructionScmApplication {
    public static void main(String[] args) {
        SpringApplication.run(ConstructionScmApplication.class, args);
    }
}

