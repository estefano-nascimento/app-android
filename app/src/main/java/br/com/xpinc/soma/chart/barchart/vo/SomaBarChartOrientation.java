package br.com.xpinc.soma.chart.barchart.vo;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0001\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\n\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\b"}, d2 = {"Lbr/com/xpinc/soma/chart/barchart/vo/SomaBarChartOrientation;", "", "", "p0", "<init>", "(Ljava/lang/String;II)V", "ColorUtilsCompanion", "I", "IsEnabledMessageCompanion", "()I", "IsEnabledMessage", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaBarChartOrientation {
    private static final /* synthetic */ SomaBarChartOrientation[] ColorUtils;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static final /* synthetic */ EnumEntries FlutterError;
    public static final SomaBarChartOrientation IsEnabledMessage = new SomaBarChartOrientation("VERTICAL", 0, 0);
    public static final SomaBarChartOrientation IsEnabledMessageCompanion = new SomaBarChartOrientation("HORIZONTAL", 1, 1);
    private static int Messages_gKt = 0;
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final int IsEnabledMessage;

    private SomaBarChartOrientation(String str, int i, int i2) {
        this.IsEnabledMessage = i2;
    }

    static {
        SomaBarChartOrientation[] somaBarChartOrientationArrIsEnabledMessage = IsEnabledMessage();
        ColorUtils = somaBarChartOrientationArrIsEnabledMessage;
        FlutterError = EnumEntriesKt.enumEntries(somaBarChartOrientationArrIsEnabledMessage);
        INSTANCE = new Companion(null);
        int i = Messages_gKt + 27;
        ToggleMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/soma/chart/barchart/vo/SomaBarChartOrientation$Companion;", "", "<init>", "()V", "", "p0", "Lbr/com/xpinc/soma/chart/barchart/vo/SomaBarChartOrientation;", "FlutterError", "(I)Lbr/com/xpinc/soma/chart/barchart/vo/SomaBarChartOrientation;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        public static SomaBarChartOrientation FlutterError(int p0) {
            SomaBarChartOrientation somaBarChartOrientation;
            int i = 2 % 2;
            SomaBarChartOrientation[] somaBarChartOrientationArrValues = SomaBarChartOrientation.values();
            int length = somaBarChartOrientationArrValues.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    somaBarChartOrientation = null;
                    break;
                }
                int i3 = ColorUtilsCompanion + 7;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                somaBarChartOrientation = somaBarChartOrientationArrValues[i2];
                if (somaBarChartOrientation.IsEnabledMessageCompanion() == p0) {
                    break;
                }
                i2++;
            }
            if (somaBarChartOrientation != null) {
                return somaBarChartOrientation;
            }
            int i5 = IsEnabledMessageCompanion + 69;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            SomaBarChartOrientation somaBarChartOrientation2 = SomaBarChartOrientation.IsEnabledMessage;
            int i7 = IsEnabledMessageCompanion + 49;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            return somaBarChartOrientation2;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static SomaBarChartOrientation valueOf(String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 91;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        SomaBarChartOrientation somaBarChartOrientation = (SomaBarChartOrientation) Enum.valueOf(SomaBarChartOrientation.class, str);
        int i4 = WakelockPlusApiCompanion + 43;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return somaBarChartOrientation;
    }

    public static SomaBarChartOrientation[] values() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 13;
        ToggleMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            throw null;
        }
        SomaBarChartOrientation[] somaBarChartOrientationArr = (SomaBarChartOrientation[]) ColorUtils.clone();
        int i3 = ToggleMessage + 67;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return somaBarChartOrientationArr;
        }
        obj.hashCode();
        throw null;
    }

    public final int IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage;
        int i3 = i2 + 53;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.IsEnabledMessage;
        int i6 = i2 + 27;
        WakelockPlusApiCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 10 / 0;
        }
        return i5;
    }

    private static final /* synthetic */ SomaBarChartOrientation[] IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ToggleMessage;
        int i3 = i2 + 97;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        SomaBarChartOrientation[] somaBarChartOrientationArr = {IsEnabledMessage, IsEnabledMessageCompanion};
        int i5 = i2 + 35;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return somaBarChartOrientationArr;
        }
        throw null;
    }
}
