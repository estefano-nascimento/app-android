package br.com.xpinc.soma.chart.barchart.vo;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0001\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\t\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\bj\u0002\b\u000bj\u0002\b\f"}, d2 = {"Lbr/com/xpinc/soma/chart/barchart/vo/SomaBarChartLineStyle;", "", "", "p0", "<init>", "(Ljava/lang/String;II)V", "ColorUtils", "I", "()I", "FlutterError", "Companion", "IsEnabledMessage", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaBarChartLineStyle {
    private static final /* synthetic */ EnumEntries ColorUtilsCompanion;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static final /* synthetic */ SomaBarChartLineStyle[] FlutterError;
    public static final SomaBarChartLineStyle IsEnabledMessage = new SomaBarChartLineStyle("FILL", 0, 0);
    public static final SomaBarChartLineStyle IsEnabledMessageCompanion = new SomaBarChartLineStyle("STROKE", 1, 1);
    private static int Messages_gKt = 1;
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final int FlutterError;

    private SomaBarChartLineStyle(String str, int i, int i2) {
        this.FlutterError = i2;
    }

    static {
        SomaBarChartLineStyle[] somaBarChartLineStyleArrIsEnabledMessage = IsEnabledMessage();
        FlutterError = somaBarChartLineStyleArrIsEnabledMessage;
        ColorUtilsCompanion = EnumEntriesKt.enumEntries(somaBarChartLineStyleArrIsEnabledMessage);
        INSTANCE = new Companion(null);
        int i = ToggleMessage + 35;
        WakelockPlusApiCompanion = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/soma/chart/barchart/vo/SomaBarChartLineStyle$Companion;", "", "<init>", "()V", "", "p0", "Lbr/com/xpinc/soma/chart/barchart/vo/SomaBarChartLineStyle;", "FlutterError", "(I)Lbr/com/xpinc/soma/chart/barchart/vo/SomaBarChartLineStyle;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;

        private Companion() {
        }

        public static SomaBarChartLineStyle FlutterError(int p0) {
            Object obj;
            SomaBarChartLineStyle somaBarChartLineStyle;
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 67;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            SomaBarChartLineStyle[] somaBarChartLineStyleArrValues = SomaBarChartLineStyle.values();
            int length = somaBarChartLineStyleArrValues.length;
            int i4 = 0;
            while (true) {
                obj = null;
                if (i4 >= length) {
                    somaBarChartLineStyle = null;
                    break;
                }
                int i5 = FlutterError + 7;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                somaBarChartLineStyle = somaBarChartLineStyleArrValues[i4];
                if (somaBarChartLineStyle.ColorUtils() == p0) {
                    break;
                }
                i4++;
            }
            if (somaBarChartLineStyle != null) {
                return somaBarChartLineStyle;
            }
            int i7 = ColorUtilsCompanion + 113;
            FlutterError = i7 % 128;
            if (i7 % 2 != 0) {
                return SomaBarChartLineStyle.IsEnabledMessage;
            }
            SomaBarChartLineStyle somaBarChartLineStyle2 = SomaBarChartLineStyle.IsEnabledMessage;
            obj.hashCode();
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static SomaBarChartLineStyle valueOf(String str) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 25;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SomaBarChartLineStyle somaBarChartLineStyle = (SomaBarChartLineStyle) Enum.valueOf(SomaBarChartLineStyle.class, str);
        int i4 = Messages_gKt + 37;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return somaBarChartLineStyle;
        }
        throw null;
    }

    public static SomaBarChartLineStyle[] values() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 43;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SomaBarChartLineStyle[] somaBarChartLineStyleArr = (SomaBarChartLineStyle[]) FlutterError.clone();
        int i4 = ToggleMessageCompanion + 123;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return somaBarChartLineStyleArr;
    }

    public final int ColorUtils() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 9;
        Messages_gKt = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        int i4 = this.FlutterError;
        int i5 = i2 + 21;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    private static final /* synthetic */ SomaBarChartLineStyle[] IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 65;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        SomaBarChartLineStyle[] somaBarChartLineStyleArr = {IsEnabledMessage, IsEnabledMessageCompanion};
        int i5 = i2 + 111;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return somaBarChartLineStyleArr;
        }
        throw null;
    }
}
