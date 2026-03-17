package br.com.xpinc.soma.chart.barchart.vo;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0001\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\t\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\bj\u0002\b\u000bj\u0002\b\f"}, d2 = {"Lbr/com/xpinc/soma/chart/barchart/vo/SomaBarChartLabelStyle;", "", "", "p0", "<init>", "(Ljava/lang/String;II)V", "ColorUtils", "I", "()I", "FlutterError", "Companion", "IsEnabledMessageCompanion", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaBarChartLabelStyle {
    private static final /* synthetic */ EnumEntries ColorUtilsCompanion;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static final /* synthetic */ SomaBarChartLabelStyle[] FlutterError;
    private static int Messages_gKt = 1;
    private static int ToggleMessage = 1;
    private static int WakelockPlusApi;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final int FlutterError;
    public static final SomaBarChartLabelStyle IsEnabledMessageCompanion = new SomaBarChartLabelStyle("BOTTOM", 0, 0);
    public static final SomaBarChartLabelStyle IsEnabledMessage = new SomaBarChartLabelStyle("BASELINE", 1, 1);

    private SomaBarChartLabelStyle(String str, int i, int i2) {
        this.FlutterError = i2;
    }

    static {
        SomaBarChartLabelStyle[] somaBarChartLabelStyleArrFlutterError = FlutterError();
        FlutterError = somaBarChartLabelStyleArrFlutterError;
        ColorUtilsCompanion = EnumEntriesKt.enumEntries(somaBarChartLabelStyleArrFlutterError);
        INSTANCE = new Companion(null);
        int i = WakelockPlusApi + 29;
        ToggleMessage = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/soma/chart/barchart/vo/SomaBarChartLabelStyle$Companion;", "", "<init>", "()V", "", "p0", "Lbr/com/xpinc/soma/chart/barchart/vo/SomaBarChartLabelStyle;", "ColorUtils", "(I)Lbr/com/xpinc/soma/chart/barchart/vo/SomaBarChartLabelStyle;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;

        private Companion() {
        }

        public static SomaBarChartLabelStyle ColorUtils(int p0) {
            SomaBarChartLabelStyle somaBarChartLabelStyle;
            int i = 2 % 2;
            SomaBarChartLabelStyle[] somaBarChartLabelStyleArrValues = SomaBarChartLabelStyle.values();
            int length = somaBarChartLabelStyleArrValues.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    somaBarChartLabelStyle = null;
                    break;
                }
                somaBarChartLabelStyle = somaBarChartLabelStyleArrValues[i2];
                if (somaBarChartLabelStyle.ColorUtils() == p0) {
                    break;
                }
                int i3 = ColorUtilsCompanion + 107;
                FlutterError = i3 % 128;
                i2 = i3 % 2 != 0 ? i2 + 53 : i2 + 1;
            }
            if (somaBarChartLabelStyle == null) {
                somaBarChartLabelStyle = SomaBarChartLabelStyle.IsEnabledMessage;
            }
            int i4 = ColorUtilsCompanion + 3;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return somaBarChartLabelStyle;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static SomaBarChartLabelStyle valueOf(String str) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 109;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        SomaBarChartLabelStyle somaBarChartLabelStyle = (SomaBarChartLabelStyle) Enum.valueOf(SomaBarChartLabelStyle.class, str);
        int i4 = Messages_gKt + 69;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return somaBarChartLabelStyle;
        }
        throw null;
    }

    public static SomaBarChartLabelStyle[] values() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 71;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return (SomaBarChartLabelStyle[]) FlutterError.clone();
        }
        throw null;
    }

    public final int ColorUtils() {
        int i;
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanion + 45;
        int i4 = i3 % 128;
        Messages_gKt = i4;
        if (i3 % 2 == 0) {
            i = this.FlutterError;
            int i5 = 70 / 0;
        } else {
            i = this.FlutterError;
        }
        int i6 = i4 + 95;
        WakelockPlusApiCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 24 / 0;
        }
        return i;
    }

    private static final /* synthetic */ SomaBarChartLabelStyle[] FlutterError() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 65;
        WakelockPlusApiCompanion = i2 % 128;
        SomaBarChartLabelStyle[] somaBarChartLabelStyleArr = new SomaBarChartLabelStyle[2];
        if (i2 % 2 != 0) {
            somaBarChartLabelStyleArr[1] = IsEnabledMessageCompanion;
            somaBarChartLabelStyleArr[1] = IsEnabledMessage;
        } else {
            somaBarChartLabelStyleArr[0] = IsEnabledMessageCompanion;
            somaBarChartLabelStyleArr[1] = IsEnabledMessage;
        }
        return somaBarChartLabelStyleArr;
    }
}
