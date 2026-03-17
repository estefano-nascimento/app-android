package br.com.xpinc.finance.digitalaccount.service.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/service/model/DigitalAccountNavigation;", "", "<init>", "(Ljava/lang/String;I)V", "BiometricsIncentive", "BiometricsPending", "DigitalAccountHome", "InvestmentAccountHome", "BiometricsIneligible"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DigitalAccountNavigation {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ DigitalAccountNavigation[] $VALUES;
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    public static final DigitalAccountNavigation BiometricsIncentive = new DigitalAccountNavigation("BiometricsIncentive", 0);
    public static final DigitalAccountNavigation BiometricsPending = new DigitalAccountNavigation("BiometricsPending", 1);
    public static final DigitalAccountNavigation DigitalAccountHome = new DigitalAccountNavigation("DigitalAccountHome", 2);
    public static final DigitalAccountNavigation InvestmentAccountHome = new DigitalAccountNavigation("InvestmentAccountHome", 3);
    public static final DigitalAccountNavigation BiometricsIneligible = new DigitalAccountNavigation("BiometricsIneligible", 4);

    private DigitalAccountNavigation(String str, int i) {
    }

    static {
        DigitalAccountNavigation[] digitalAccountNavigationArr$values = $values();
        $VALUES = digitalAccountNavigationArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(digitalAccountNavigationArr$values);
        int i = IsEnabledMessageCompanion + 77;
        ColorUtils = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    public static DigitalAccountNavigation valueOf(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 63;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        DigitalAccountNavigation digitalAccountNavigation = (DigitalAccountNavigation) Enum.valueOf(DigitalAccountNavigation.class, str);
        int i3 = FlutterError + 21;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return digitalAccountNavigation;
    }

    public static DigitalAccountNavigation[] values() {
        int i = 2 % 2;
        int i2 = FlutterError + 105;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        DigitalAccountNavigation[] digitalAccountNavigationArr = (DigitalAccountNavigation[]) $VALUES.clone();
        int i4 = FlutterError + 57;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 24 / 0;
        }
        return digitalAccountNavigationArr;
    }

    public static EnumEntries<DigitalAccountNavigation> getEntries() {
        int i = 2 % 2;
        int i2 = FlutterError + 97;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return $ENTRIES;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final /* synthetic */ DigitalAccountNavigation[] $values() {
        DigitalAccountNavigation[] digitalAccountNavigationArr;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 77;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            digitalAccountNavigationArr = new DigitalAccountNavigation[4];
            digitalAccountNavigationArr[0] = BiometricsIncentive;
            digitalAccountNavigationArr[1] = BiometricsPending;
            digitalAccountNavigationArr[2] = DigitalAccountHome;
            digitalAccountNavigationArr[4] = InvestmentAccountHome;
            digitalAccountNavigationArr[3] = BiometricsIneligible;
        } else {
            digitalAccountNavigationArr = new DigitalAccountNavigation[]{BiometricsIncentive, BiometricsPending, DigitalAccountHome, InvestmentAccountHome, BiometricsIneligible};
        }
        int i4 = i2 + 119;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return digitalAccountNavigationArr;
    }
}
