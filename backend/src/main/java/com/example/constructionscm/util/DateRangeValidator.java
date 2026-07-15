package com.example.constructionscm.util;

import java.time.LocalDate;

/** 複数サービスで共通となる開始日・終了日の前後関係を検証する。 */
public final class DateRangeValidator {
    private DateRangeValidator() {}

    public static void requireValid(LocalDate start, LocalDate end, String label) {
        if (end.isBefore(start)) {
            throw new IllegalArgumentException(label + "の終了日は開始日以降にしてください");
        }
    }
}

