package br.com.xpinc.commons.xpuzzle.components.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/components/model/SomaAvatarSquareItemImageTypeEnumVO;", "", "<init>", "(Ljava/lang/String;I)V", "FULL", "ICON"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaAvatarSquareItemImageTypeEnumVO {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SomaAvatarSquareItemImageTypeEnumVO[] $VALUES;
    private static int ColorUtils = 1;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @JsonProperty("FULL")
    public static final SomaAvatarSquareItemImageTypeEnumVO FULL = new SomaAvatarSquareItemImageTypeEnumVO("FULL", 0);

    @JsonProperty("ICON")
    public static final SomaAvatarSquareItemImageTypeEnumVO ICON = new SomaAvatarSquareItemImageTypeEnumVO("ICON", 1);

    private SomaAvatarSquareItemImageTypeEnumVO(String str, int i) {
    }

    static {
        SomaAvatarSquareItemImageTypeEnumVO[] somaAvatarSquareItemImageTypeEnumVOArr$values = $values();
        $VALUES = somaAvatarSquareItemImageTypeEnumVOArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(somaAvatarSquareItemImageTypeEnumVOArr$values);
        int i = ColorUtils + 47;
        FlutterError = i % 128;
        if (i % 2 != 0) {
            int i2 = 84 / 0;
        }
    }

    public static SomaAvatarSquareItemImageTypeEnumVO valueOf(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 41;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SomaAvatarSquareItemImageTypeEnumVO somaAvatarSquareItemImageTypeEnumVO = (SomaAvatarSquareItemImageTypeEnumVO) Enum.valueOf(SomaAvatarSquareItemImageTypeEnumVO.class, str);
        int i4 = IsEnabledMessage + 65;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return somaAvatarSquareItemImageTypeEnumVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static SomaAvatarSquareItemImageTypeEnumVO[] values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 67;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        SomaAvatarSquareItemImageTypeEnumVO[] somaAvatarSquareItemImageTypeEnumVOArr = (SomaAvatarSquareItemImageTypeEnumVO[]) $VALUES.clone();
        int i4 = IsEnabledMessageCompanion + 15;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return somaAvatarSquareItemImageTypeEnumVOArr;
    }

    public static EnumEntries<SomaAvatarSquareItemImageTypeEnumVO> getEntries() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 73;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return $ENTRIES;
        }
        throw null;
    }

    private static final /* synthetic */ SomaAvatarSquareItemImageTypeEnumVO[] $values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 107;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        SomaAvatarSquareItemImageTypeEnumVO[] somaAvatarSquareItemImageTypeEnumVOArr = {FULL, ICON};
        int i5 = i2 + 93;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return somaAvatarSquareItemImageTypeEnumVOArr;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
