package br.com.xpinc.soma.chart.barchart.helper;

import br.com.xpinc.soma.chart.barchart.vo.SomaBarChartOrientation;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 \u00122\u00020\u0001:\u0002\u0013\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u0011"}, d2 = {"Lbr/com/xpinc/soma/chart/barchart/helper/SomaBarChartBaseLineHelper;", "", "<init>", "()V", "Lbr/com/xpinc/soma/chart/barchart/vo/SomaBarChartOrientation;", "p0", "", "p1", "p2", "p3", "Lbr/com/xpinc/soma/chart/barchart/helper/SomaBarChartScaleHelper;", "p4", "Lbr/com/xpinc/soma/chart/barchart/helper/SomaBarChartBaseLineHelper$BarChartBaseLineBounds;", "IsEnabledMessage", "(Lbr/com/xpinc/soma/chart/barchart/vo/SomaBarChartOrientation;FFFLbr/com/xpinc/soma/chart/barchart/helper/SomaBarChartScaleHelper;)Lbr/com/xpinc/soma/chart/barchart/helper/SomaBarChartBaseLineHelper$BarChartBaseLineBounds;", "IsEnabledMessageCompanion", "(FFLbr/com/xpinc/soma/chart/barchart/helper/SomaBarChartScaleHelper;)Lbr/com/xpinc/soma/chart/barchart/helper/SomaBarChartBaseLineHelper$BarChartBaseLineBounds;", "(FLbr/com/xpinc/soma/chart/barchart/helper/SomaBarChartScaleHelper;)Lbr/com/xpinc/soma/chart/barchart/helper/SomaBarChartBaseLineHelper$BarChartBaseLineBounds;", "Companion", "BarChartBaseLineBounds"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaBarChartBaseLineHelper {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static final Companion Companion;
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    public static BarChartBaseLineBounds IsEnabledMessage(SomaBarChartOrientation p0, float p1, float p2, float p3, SomaBarChartScaleHelper p4) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 57;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p4, "");
        int i4 = WhenMappings.$EnumSwitchMapping$0[p0.ordinal()];
        if (i4 == 1) {
            BarChartBaseLineBounds barChartBaseLineBoundsIsEnabledMessageCompanion = IsEnabledMessageCompanion(p1, p3, p4);
            int i5 = IsEnabledMessageCompanion + 73;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return barChartBaseLineBoundsIsEnabledMessageCompanion;
        }
        int i7 = ColorUtilsCompanion + 11;
        IsEnabledMessageCompanion = i7 % 128;
        if (i7 % 2 != 0 ? i4 != 2 : i4 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        return IsEnabledMessageCompanion(p2, p4);
    }

    private static BarChartBaseLineBounds IsEnabledMessageCompanion(float p0, float p1, SomaBarChartScaleHelper p2) {
        int i = 2 % 2;
        float fIsEnabledMessageCompanion = p2.IsEnabledMessageCompanion(p1);
        BarChartBaseLineBounds barChartBaseLineBounds = new BarChartBaseLineBounds(0.0f, fIsEnabledMessageCompanion, p0, fIsEnabledMessageCompanion);
        int i2 = ColorUtilsCompanion + 57;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return barChartBaseLineBounds;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static BarChartBaseLineBounds IsEnabledMessageCompanion(float p0, SomaBarChartScaleHelper p1) {
        int i = 2 % 2;
        float fIsEnabledMessageCompanion = p1.IsEnabledMessageCompanion();
        BarChartBaseLineBounds barChartBaseLineBounds = new BarChartBaseLineBounds(fIsEnabledMessageCompanion, 0.0f, fIsEnabledMessageCompanion, p0);
        int i2 = IsEnabledMessageCompanion + 17;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return barChartBaseLineBounds;
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\n\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0016\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0012\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015R\u001a\u0010\u0018\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R\u001a\u0010\u0017\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0012\u0010\u0015"}, d2 = {"Lbr/com/xpinc/soma/chart/barchart/helper/SomaBarChartBaseLineHelper$BarChartBaseLineBounds;", "", "", "p0", "p1", "p2", "p3", "<init>", "(FFFF)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "FlutterError", CoreConstants.Wrapper.Type.FLUTTER, "IsEnabledMessageCompanion", "()F", "IsEnabledMessage", "ColorUtilsCompanion", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class BarChartBaseLineBounds {
        private static int ColorUtilsCompanion = 0;
        private static int ToggleMessageCompanion = 1;

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final float ColorUtilsCompanion;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final float IsEnabledMessage;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final float FlutterError;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final float ColorUtils;

        public BarChartBaseLineBounds(float f, float f2, float f3, float f4) {
            this.IsEnabledMessage = f;
            this.FlutterError = f2;
            this.ColorUtils = f3;
            this.ColorUtilsCompanion = f4;
        }

        public final String toString() {
            int i = 2 % 2;
            float f = this.IsEnabledMessage;
            float f2 = this.FlutterError;
            float f3 = this.ColorUtils;
            float f4 = this.ColorUtilsCompanion;
            StringBuilder sb = new StringBuilder("BarChartBaseLineBounds(IsEnabledMessage=");
            sb.append(f);
            sb.append(", FlutterError=");
            sb.append(f2);
            sb.append(", ColorUtils=");
            sb.append(f3);
            sb.append(", ColorUtilsCompanion=");
            sb.append(f4);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtilsCompanion + 9;
            ToggleMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 71 / 0;
            }
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 123;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iFloatToIntBits = Float.floatToIntBits(this.IsEnabledMessage);
            return i3 == 0 ? (((((iFloatToIntBits >> 46) % Float.floatToIntBits(this.FlutterError)) % 87) >> Float.floatToIntBits(this.ColorUtils)) % 73) - Float.floatToIntBits(this.ColorUtilsCompanion) : (((((iFloatToIntBits * 31) + Float.floatToIntBits(this.FlutterError)) * 31) + Float.floatToIntBits(this.ColorUtils)) * 31) + Float.floatToIntBits(this.ColorUtilsCompanion);
        }

        public final float ColorUtilsCompanion() {
            int i = 2 % 2;
            int i2 = ToggleMessageCompanion + 99;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return this.FlutterError;
            }
            throw null;
        }

        public final float IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 91;
            int i3 = i2 % 128;
            ToggleMessageCompanion = i3;
            int i4 = i2 % 2;
            float f = this.IsEnabledMessage;
            int i5 = i3 + 109;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return f;
        }

        public final float FlutterError() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 71;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            float f = this.ColorUtilsCompanion;
            if (i3 == 0) {
                int i4 = 28 / 0;
            }
            return f;
        }

        public final float IsEnabledMessage() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 27;
            ToggleMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            float f = this.ColorUtils;
            int i5 = i2 + 91;
            ToggleMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                return f;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            int i2 = ToggleMessageCompanion + 41;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                throw null;
            }
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof BarChartBaseLineBounds)) {
                return false;
            }
            BarChartBaseLineBounds barChartBaseLineBounds = (BarChartBaseLineBounds) p0;
            if (Float.compare(this.IsEnabledMessage, barChartBaseLineBounds.IsEnabledMessage) != 0) {
                int i3 = ColorUtilsCompanion + 63;
                ToggleMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    int i4 = 16 / 0;
                }
                return false;
            }
            if (Float.compare(this.FlutterError, barChartBaseLineBounds.FlutterError) != 0) {
                return false;
            }
            if (Float.compare(this.ColorUtils, barChartBaseLineBounds.ColorUtils) != 0) {
                int i5 = ToggleMessageCompanion + 55;
                ColorUtilsCompanion = i5 % 128;
                return i5 % 2 != 0;
            }
            if (Float.compare(this.ColorUtilsCompanion, barChartBaseLineBounds.ColorUtilsCompanion) == 0) {
                return true;
            }
            int i6 = ColorUtilsCompanion + 5;
            ToggleMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/soma/chart/barchart/helper/SomaBarChartBaseLineHelper$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int FlutterError = 1;
        private static int IsEnabledMessage;

        static {
            int[] iArr = new int[SomaBarChartOrientation.values().length];
            try {
                iArr[SomaBarChartOrientation.IsEnabledMessage.ordinal()] = 1;
                int i = IsEnabledMessage + 71;
                FlutterError = i % 128;
                if (i % 2 != 0) {
                    int i2 = 2 % 2;
                }
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SomaBarChartOrientation.IsEnabledMessageCompanion.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i3 = FlutterError + 105;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
        }
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        Companion = new Companion(defaultConstructorMarker);
        int i = FlutterError + 23;
        ColorUtils = i % 128;
        if (i % 2 != 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }
}
