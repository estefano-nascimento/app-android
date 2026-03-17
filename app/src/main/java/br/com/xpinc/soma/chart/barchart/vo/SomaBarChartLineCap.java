package br.com.xpinc.soma.chart.barchart.vo;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0001\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0006\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\u000bj\u0002\b\f"}, d2 = {"Lbr/com/xpinc/soma/chart/barchart/vo/SomaBarChartLineCap;", "", "", "p0", "<init>", "(Ljava/lang/String;II)V", "IsEnabledMessageCompanion", "I", "ColorUtils", "()I", "Companion", "ColorUtilsCompanion", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaBarChartLineCap {
    private static final /* synthetic */ SomaBarChartLineCap[] ColorUtils;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static final /* synthetic */ EnumEntries FlutterError;
    private static int Messages_gKt = 0;
    private static int ToggleMessage = 1;
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCompanion;
    private final int IsEnabledMessageCompanion;
    public static final SomaBarChartLineCap ColorUtilsCompanion = new SomaBarChartLineCap("NONE", 0, 0);
    public static final SomaBarChartLineCap IsEnabledMessage = new SomaBarChartLineCap("ROUND", 1, 1);

    private SomaBarChartLineCap(String str, int i, int i2) {
        this.IsEnabledMessageCompanion = i2;
    }

    static {
        SomaBarChartLineCap[] somaBarChartLineCapArrFlutterError = FlutterError();
        ColorUtils = somaBarChartLineCapArrFlutterError;
        FlutterError = EnumEntriesKt.enumEntries(somaBarChartLineCapArrFlutterError);
        INSTANCE = new Companion(null);
        int i = ToggleMessage + 103;
        WakelockPlusApiCompanion = i % 128;
        int i2 = i % 2;
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/soma/chart/barchart/vo/SomaBarChartLineCap$Companion;", "", "<init>", "()V", "", "p0", "Lbr/com/xpinc/soma/chart/barchart/vo/SomaBarChartLineCap;", "IsEnabledMessage", "(I)Lbr/com/xpinc/soma/chart/barchart/vo/SomaBarChartLineCap;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;

        private Companion() {
        }

        public static SomaBarChartLineCap IsEnabledMessage(int p0) {
            SomaBarChartLineCap[] somaBarChartLineCapArrValues;
            int length;
            SomaBarChartLineCap somaBarChartLineCap;
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 115;
            ColorUtilsCompanion = i2 % 128;
            int i3 = 0;
            if (i2 % 2 == 0) {
                somaBarChartLineCapArrValues = SomaBarChartLineCap.values();
                length = somaBarChartLineCapArrValues.length;
            } else {
                somaBarChartLineCapArrValues = SomaBarChartLineCap.values();
                length = somaBarChartLineCapArrValues.length;
            }
            while (true) {
                if (i3 >= length) {
                    somaBarChartLineCap = null;
                    break;
                }
                somaBarChartLineCap = somaBarChartLineCapArrValues[i3];
                if (somaBarChartLineCap.ColorUtils() == p0) {
                    break;
                }
                i3++;
                int i4 = ColorUtilsCompanion + 125;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 5 / 5;
                }
            }
            return somaBarChartLineCap == null ? SomaBarChartLineCap.IsEnabledMessage : somaBarChartLineCap;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static SomaBarChartLineCap valueOf(String str) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 61;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        SomaBarChartLineCap somaBarChartLineCap = (SomaBarChartLineCap) Enum.valueOf(SomaBarChartLineCap.class, str);
        int i4 = Messages_gKt + 25;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 71 / 0;
        }
        return somaBarChartLineCap;
    }

    public static SomaBarChartLineCap[] values() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 7;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        SomaBarChartLineCap[] somaBarChartLineCapArr = (SomaBarChartLineCap[]) ColorUtils.clone();
        int i3 = Messages_gKt + 29;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        return somaBarChartLineCapArr;
    }

    public final int ColorUtils() {
        int i;
        int i2 = 2 % 2;
        int i3 = WakelockPlusApi + 83;
        int i4 = i3 % 128;
        Messages_gKt = i4;
        if (i3 % 2 != 0) {
            i = this.IsEnabledMessageCompanion;
            int i5 = 3 / 0;
        } else {
            i = this.IsEnabledMessageCompanion;
        }
        int i6 = i4 + 101;
        WakelockPlusApi = i6 % 128;
        int i7 = i6 % 2;
        return i;
    }

    private static final /* synthetic */ SomaBarChartLineCap[] FlutterError() {
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 27;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        SomaBarChartLineCap[] somaBarChartLineCapArr = {ColorUtilsCompanion, IsEnabledMessage};
        int i5 = i2 + 43;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 42 / 0;
        }
        return somaBarChartLineCapArr;
    }
}
