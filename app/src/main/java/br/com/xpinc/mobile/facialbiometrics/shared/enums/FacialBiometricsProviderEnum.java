package br.com.xpinc.mobile.facialbiometrics.shared.enums;

import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/shared/enums/FacialBiometricsProviderEnum;", "", "", "provider", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getProvider", "()Ljava/lang/String;", "V2", "V3", "NENHUM"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FacialBiometricsProviderEnum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ FacialBiometricsProviderEnum[] $VALUES;
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;
    private final String provider;

    @Json(name = "V2")
    public static final FacialBiometricsProviderEnum V2 = new FacialBiometricsProviderEnum("V2", 0, "V2");

    @Json(name = "V3")
    public static final FacialBiometricsProviderEnum V3 = new FacialBiometricsProviderEnum("V3", 1, "V3");

    @Json(name = "NENHUM")
    public static final FacialBiometricsProviderEnum NENHUM = new FacialBiometricsProviderEnum("NENHUM", 2, "NENHUM");

    private FacialBiometricsProviderEnum(String str, int i, String str2) {
        this.provider = str2;
    }

    static {
        FacialBiometricsProviderEnum[] facialBiometricsProviderEnumArr$values = $values();
        $VALUES = facialBiometricsProviderEnumArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(facialBiometricsProviderEnumArr$values);
        int i = ColorUtilsCompanion + 119;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static FacialBiometricsProviderEnum valueOf(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 13;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        FacialBiometricsProviderEnum facialBiometricsProviderEnum = (FacialBiometricsProviderEnum) Enum.valueOf(FacialBiometricsProviderEnum.class, str);
        int i4 = ColorUtils + 41;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return facialBiometricsProviderEnum;
    }

    public static FacialBiometricsProviderEnum[] values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 91;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        FacialBiometricsProviderEnum[] facialBiometricsProviderEnumArr = (FacialBiometricsProviderEnum[]) $VALUES.clone();
        int i3 = IsEnabledMessage + 111;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            return facialBiometricsProviderEnumArr;
        }
        throw null;
    }

    public final String getProvider() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 63;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.provider;
        int i5 = i2 + 11;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public static EnumEntries<FacialBiometricsProviderEnum> getEntries() {
        int i = 2 % 2;
        int i2 = ColorUtils + 113;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return $ENTRIES;
        }
        throw null;
    }

    private static final /* synthetic */ FacialBiometricsProviderEnum[] $values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 73;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        FacialBiometricsProviderEnum[] facialBiometricsProviderEnumArr = {V2, V3, NENHUM};
        int i5 = i3 + 51;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return facialBiometricsProviderEnumArr;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
