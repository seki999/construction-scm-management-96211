package com.example.constructionscm.migration;

import com.example.constructionscm.dto.ScmDtos.LegacyRecordRequest;
import org.springframework.stereotype.Component;

/**
 * 旧形式データを新システム向けに正規化する mock 変換器。
 * 本番の項目マッピングは案件固有になるため、ここではマスキング済み payload の整形だけを示す。
 */
@Component
public class LegacyRecordTransformer {
    public String transform(LegacyRecordRequest source) {
        return source.payload().trim().replaceAll("\\s+", " ");
    }
}

