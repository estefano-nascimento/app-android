package br.com.xp.xpcharts.chart.donut;

import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0005j\u0002\b\u0006"}, d2 = {"Lbr/com/xp/xpcharts/chart/donut/DonutLineCap;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "ColorUtils", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DonutLineCap extends Enum<DonutLineCap> {
    private static final /* synthetic */ DonutLineCap[] ColorUtilsCompanion;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int IsEnabledMessage = 0;
    private static final /* synthetic */ EnumEntries IsEnabledMessageCompanion;
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 1;
    public static final DonutLineCap ColorUtils = new DonutLineCap("NONE", 0);
    public static final DonutLineCap FlutterError = new DonutLineCap("ROUND", 1);

    private DonutLineCap(String str, int i) {
        super(str, i);
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xp/xpcharts/chart/donut/DonutLineCap$Companion;", "", "<init>", "()V", "", "p0", "Lbr/com/xp/xpcharts/chart/donut/DonutLineCap;", "ColorUtils", "(I)Lbr/com/xp/xpcharts/chart/donut/DonutLineCap;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int FlutterError;

        private Companion() {
        }

        public static DonutLineCap ColorUtils(int p0) {
            int i = 2 % 2;
            DonutLineCap donutLineCap = (DonutLineCap) ArraysKt.getOrNull(DonutLineCap.values(), p0);
            if (donutLineCap == null) {
                int i2 = FlutterError + 93;
                ColorUtils = i2 % 128;
                if (i2 % 2 == 0) {
                    DonutLineCap donutLineCap2 = DonutLineCap.FlutterError;
                    throw null;
                }
                donutLineCap = DonutLineCap.FlutterError;
            }
            int i3 = FlutterError + 1;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            return donutLineCap;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        DonutLineCap[] donutLineCapArrIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        ColorUtilsCompanion = donutLineCapArrIsEnabledMessageCompanion;
        IsEnabledMessageCompanion = EnumEntriesKt.enumEntries(donutLineCapArrIsEnabledMessageCompanion);
        INSTANCE = new Companion(null);
        int i = WakelockPlusApi + 1;
        ToggleMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    public static DonutLineCap valueOf(String str) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 29;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        DonutLineCap donutLineCap = (DonutLineCap) Enum.valueOf(DonutLineCap.class, str);
        int i3 = IsEnabledMessage + 29;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        return donutLineCap;
    }

    public static DonutLineCap[] values() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 13;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return (DonutLineCap[]) ColorUtilsCompanion.clone();
        }
        throw null;
    }

    private static final /* synthetic */ DonutLineCap[] IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 3;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        DonutLineCap[] donutLineCapArr = {ColorUtils, FlutterError};
        int i5 = i2 + 43;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
        return donutLineCapArr;
    }
}
