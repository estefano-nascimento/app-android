package br.com.xp.xpcharts.chart.donut;

import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0005j\u0002\b\u0006"}, d2 = {"Lbr/com/xp/xpcharts/chart/donut/DonutBaseLineStyle;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "IsEnabledMessage", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DonutBaseLineStyle extends Enum<DonutBaseLineStyle> {
    private static final /* synthetic */ DonutBaseLineStyle[] ColorUtils;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 0;
    private static final /* synthetic */ EnumEntries IsEnabledMessageCompanion;
    private static int Messages_gKt = 1;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi;
    public static final DonutBaseLineStyle IsEnabledMessage = new DonutBaseLineStyle("SOLID", 0);
    public static final DonutBaseLineStyle ColorUtilsCompanion = new DonutBaseLineStyle("DASHED", 1);

    private DonutBaseLineStyle(String str, int i) {
        super(str, i);
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xp/xpcharts/chart/donut/DonutBaseLineStyle$Companion;", "", "<init>", "()V", "", "p0", "Lbr/com/xp/xpcharts/chart/donut/DonutBaseLineStyle;", "IsEnabledMessageCompanion", "(I)Lbr/com/xp/xpcharts/chart/donut/DonutBaseLineStyle;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        public static DonutBaseLineStyle IsEnabledMessageCompanion(int p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 25;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                throw null;
            }
            DonutBaseLineStyle donutBaseLineStyle = (DonutBaseLineStyle) ArraysKt.getOrNull(DonutBaseLineStyle.values(), p0);
            if (donutBaseLineStyle != null) {
                return donutBaseLineStyle;
            }
            int i3 = ColorUtils + 57;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            DonutBaseLineStyle donutBaseLineStyle2 = DonutBaseLineStyle.IsEnabledMessage;
            int i5 = IsEnabledMessageCompanion + 25;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return donutBaseLineStyle2;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        DonutBaseLineStyle[] donutBaseLineStyleArrColorUtils = ColorUtils();
        ColorUtils = donutBaseLineStyleArrColorUtils;
        IsEnabledMessageCompanion = EnumEntriesKt.enumEntries(donutBaseLineStyleArrColorUtils);
        Object obj = null;
        INSTANCE = new Companion(null);
        int i = WakelockPlusApi + 29;
        Messages_gKt = i % 128;
        if (i % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public static DonutBaseLineStyle valueOf(String str) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 31;
        FlutterError = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            throw null;
        }
        DonutBaseLineStyle donutBaseLineStyle = (DonutBaseLineStyle) Enum.valueOf(DonutBaseLineStyle.class, str);
        int i3 = ToggleMessageCompanion + 73;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            return donutBaseLineStyle;
        }
        obj.hashCode();
        throw null;
    }

    public static DonutBaseLineStyle[] values() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 9;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        DonutBaseLineStyle[] donutBaseLineStyleArr = (DonutBaseLineStyle[]) ColorUtils.clone();
        int i3 = FlutterError + 29;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 86 / 0;
        }
        return donutBaseLineStyleArr;
    }

    private static final /* synthetic */ DonutBaseLineStyle[] ColorUtils() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 7;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        DonutBaseLineStyle[] donutBaseLineStyleArr = {IsEnabledMessage, ColorUtilsCompanion};
        int i5 = i2 + 5;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return donutBaseLineStyleArr;
        }
        throw null;
    }
}
