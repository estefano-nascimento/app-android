package br.com.xpinc.commons.xpuzzle.components.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/components/model/SomaCardRecommendationThemeEnumVO;", "", "<init>", "(Ljava/lang/String;I)V", "STANDARD"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaCardRecommendationThemeEnumVO {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SomaCardRecommendationThemeEnumVO[] $VALUES;
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    @JsonProperty("standard")
    public static final SomaCardRecommendationThemeEnumVO STANDARD = new SomaCardRecommendationThemeEnumVO("STANDARD", 0);

    private SomaCardRecommendationThemeEnumVO(String str, int i) {
    }

    static {
        SomaCardRecommendationThemeEnumVO[] somaCardRecommendationThemeEnumVOArr$values = $values();
        $VALUES = somaCardRecommendationThemeEnumVOArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(somaCardRecommendationThemeEnumVOArr$values);
        int i = IsEnabledMessageCompanion + 71;
        IsEnabledMessage = i % 128;
        if (i % 2 == 0) {
            int i2 = 66 / 0;
        }
    }

    public static SomaCardRecommendationThemeEnumVO valueOf(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 67;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        SomaCardRecommendationThemeEnumVO somaCardRecommendationThemeEnumVO = (SomaCardRecommendationThemeEnumVO) Enum.valueOf(SomaCardRecommendationThemeEnumVO.class, str);
        int i4 = ColorUtilsCompanion + 87;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return somaCardRecommendationThemeEnumVO;
    }

    public static SomaCardRecommendationThemeEnumVO[] values() {
        SomaCardRecommendationThemeEnumVO[] somaCardRecommendationThemeEnumVOArr;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 73;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            somaCardRecommendationThemeEnumVOArr = (SomaCardRecommendationThemeEnumVO[]) $VALUES.clone();
            int i3 = 60 / 0;
        } else {
            somaCardRecommendationThemeEnumVOArr = (SomaCardRecommendationThemeEnumVO[]) $VALUES.clone();
        }
        int i4 = ColorUtils + 25;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return somaCardRecommendationThemeEnumVOArr;
    }

    public static EnumEntries<SomaCardRecommendationThemeEnumVO> getEntries() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 15;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        EnumEntries<SomaCardRecommendationThemeEnumVO> enumEntries = $ENTRIES;
        int i5 = i2 + 39;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 41 / 0;
        }
        return enumEntries;
    }

    private static final /* synthetic */ SomaCardRecommendationThemeEnumVO[] $values() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 39;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        SomaCardRecommendationThemeEnumVO[] somaCardRecommendationThemeEnumVOArr = {STANDARD};
        int i5 = i2 + 23;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return somaCardRecommendationThemeEnumVOArr;
        }
        throw null;
    }
}
