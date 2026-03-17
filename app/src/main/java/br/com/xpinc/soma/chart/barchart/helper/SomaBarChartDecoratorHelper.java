package br.com.xpinc.soma.chart.barchart.helper;

import android.graphics.Path;
import android.graphics.RectF;
import br.com.xpinc.soma.chart.barchart.vo.SomaBarChartOrientation;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0000\u0018\u0000 \u00112\u00020\u0001:\u0002\u0012\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ'\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/soma/chart/barchart/helper/SomaBarChartDecoratorHelper;", "", "<init>", "()V", "Lbr/com/xpinc/soma/chart/barchart/vo/SomaBarChartOrientation;", "p0", "", "p1", "Landroid/graphics/RectF;", "p2", "p3", "Lbr/com/xpinc/soma/chart/barchart/helper/SomaBarChartDecoratorHelper$SomaBarChartDecoratorBounds;", "ColorUtils", "(Lbr/com/xpinc/soma/chart/barchart/vo/SomaBarChartOrientation;FLandroid/graphics/RectF;F)Lbr/com/xpinc/soma/chart/barchart/helper/SomaBarChartDecoratorHelper$SomaBarChartDecoratorBounds;", "", "IsEnabledMessageCompanion", "(FLandroid/graphics/RectF;Z)Lbr/com/xpinc/soma/chart/barchart/helper/SomaBarChartDecoratorHelper$SomaBarChartDecoratorBounds;", "Companion", "SomaBarChartDecoratorBounds"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaBarChartDecoratorHelper {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static final Companion Companion = new Companion(null);
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    public static SomaBarChartDecoratorBounds ColorUtils(SomaBarChartOrientation p0, float p1, RectF p2, float p3) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 63;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p2, "");
        boolean z = p3 < 0.0f;
        int i4 = WhenMappings.$EnumSwitchMapping$0[p0.ordinal()];
        if (i4 != 1) {
            if (i4 == 2) {
                return IsEnabledMessageCompanion(p1, p2, z);
            }
            throw new NoWhenBranchMatchedException();
        }
        SomaBarChartDecoratorBounds somaBarChartDecoratorBoundsColorUtils = ColorUtils(p1, p2, z);
        int i5 = ColorUtilsCompanion + 63;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return somaBarChartDecoratorBoundsColorUtils;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002e A[PHI: r10
      0x002e: PHI (r10v6 float) = (r10v1 float), (r10v7 float) binds: [B:8:0x0015, B:5:0x0011] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0017 A[PHI: r10
      0x0017: PHI (r10v2 float) = (r10v1 float), (r10v7 float) binds: [B:8:0x0015, B:5:0x0011] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xpinc.soma.chart.barchart.helper.SomaBarChartDecoratorHelper.SomaBarChartDecoratorBounds IsEnabledMessageCompanion(float r10, android.graphics.RectF r11, boolean r12) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.soma.chart.barchart.helper.SomaBarChartDecoratorHelper.ColorUtilsCompanion
            int r1 = r1 + 35
            int r2 = r1 % 128
            br.com.xpinc.soma.chart.barchart.helper.SomaBarChartDecoratorHelper.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            r3 = 1082130432(0x40800000, float:4.0)
            if (r1 == 0) goto L14
            float r10 = r10 + r3
            if (r12 == 0) goto L2e
            goto L17
        L14:
            float r10 = r10 / r3
            if (r12 == 0) goto L2e
        L17:
            int r2 = r2 + 9
            int r1 = r2 % 128
            br.com.xpinc.soma.chart.barchart.helper.SomaBarChartDecoratorHelper.ColorUtilsCompanion = r1
            int r2 = r2 % r0
            float r1 = r11.left
            int r2 = br.com.xpinc.soma.chart.barchart.helper.SomaBarChartDecoratorHelper.ColorUtilsCompanion
            int r2 = r2 + 117
            int r3 = r2 % 128
            br.com.xpinc.soma.chart.barchart.helper.SomaBarChartDecoratorHelper.IsEnabledMessageCompanion = r3
            int r2 = r2 % r0
            if (r2 == 0) goto L39
            int r0 = r0 / 5
            goto L39
        L2e:
            float r1 = r11.right
            int r2 = br.com.xpinc.soma.chart.barchart.helper.SomaBarChartDecoratorHelper.ColorUtilsCompanion
            int r2 = r2 + 27
            int r3 = r2 % 128
            br.com.xpinc.soma.chart.barchart.helper.SomaBarChartDecoratorHelper.IsEnabledMessageCompanion = r3
            int r2 = r2 % r0
        L39:
            r6 = r10
            r10 = 1073741824(0x40000000, float:2.0)
            float r10 = r10 * r6
            if (r12 == 0) goto L41
            r12 = r10
            goto L42
        L41:
            float r12 = -r10
        L42:
            float r11 = r11.top
            br.com.xpinc.soma.chart.barchart.helper.SomaBarChartDecoratorHelper$SomaBarChartDecoratorBounds r0 = new br.com.xpinc.soma.chart.barchart.helper.SomaBarChartDecoratorHelper$SomaBarChartDecoratorBounds
            float r4 = r1 + r12
            float r5 = r11 - r10
            r7 = 0
            r8 = 8
            r9 = 0
            r3 = r0
            r3.<init>(r4, r5, r6, r7, r8, r9)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.soma.chart.barchart.helper.SomaBarChartDecoratorHelper.IsEnabledMessageCompanion(float, android.graphics.RectF, boolean):br.com.xpinc.soma.chart.barchart.helper.SomaBarChartDecoratorHelper$SomaBarChartDecoratorBounds");
    }

    private static SomaBarChartDecoratorBounds ColorUtils(float p0, RectF p1, boolean p2) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 113;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        float f = p0 / 4.0f;
        float f2 = 2.0f * f;
        SomaBarChartDecoratorBounds somaBarChartDecoratorBounds = new SomaBarChartDecoratorBounds(p1.left + f2, p1.top + (!p2 ? f2 : -f2), f, null, 8, null);
        int i4 = IsEnabledMessageCompanion + 115;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return somaBarChartDecoratorBounds;
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0013\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0015\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0013\u0010\u0016R\u001a\u0010\u0018\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016R\u001a\u0010\u0017\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001b"}, d2 = {"Lbr/com/xpinc/soma/chart/barchart/helper/SomaBarChartDecoratorHelper$SomaBarChartDecoratorBounds;", "", "", "p0", "p1", "p2", "Landroid/graphics/Path$Direction;", "p3", "<init>", "(FFFLandroid/graphics/Path$Direction;)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", CoreConstants.Wrapper.Type.FLUTTER, "ColorUtils", "()F", "IsEnabledMessage", "IsEnabledMessageCompanion", "FlutterError", "Landroid/graphics/Path$Direction;", "()Landroid/graphics/Path$Direction;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class SomaBarChartDecoratorBounds {
        private static int ColorUtils = 0;
        private static int Messages_gKt = 1;
        private final float ColorUtilsCompanion;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final Path.Direction IsEnabledMessage;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final float ColorUtils;
        private final float IsEnabledMessageCompanion;

        private SomaBarChartDecoratorBounds(float f, float f2, float f3, Path.Direction direction) {
            Intrinsics.checkNotNullParameter(direction, "");
            this.ColorUtilsCompanion = f;
            this.ColorUtils = f2;
            this.IsEnabledMessageCompanion = f3;
            this.IsEnabledMessage = direction;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ SomaBarChartDecoratorBounds(float f, float f2, float f3, Path.Direction direction, int i, DefaultConstructorMarker defaultConstructorMarker) {
            if ((i & 8) != 0) {
                int i2 = Messages_gKt + 43;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                direction = Path.Direction.CW;
                int i4 = ColorUtils + 117;
                Messages_gKt = i4 % 128;
                int i5 = i4 % 2;
                int i6 = 2 % 2;
            }
            this(f, f2, f3, direction);
        }

        public final String toString() {
            int i = 2 % 2;
            float f = this.ColorUtilsCompanion;
            float f2 = this.ColorUtils;
            float f3 = this.IsEnabledMessageCompanion;
            Path.Direction direction = this.IsEnabledMessage;
            StringBuilder sb = new StringBuilder("SomaBarChartDecoratorBounds(ColorUtilsCompanion=");
            sb.append(f);
            sb.append(", ColorUtils=");
            sb.append(f2);
            sb.append(", IsEnabledMessageCompanion=");
            sb.append(f3);
            sb.append(", IsEnabledMessage=");
            sb.append(direction);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtils + 59;
            Messages_gKt = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtils + 51;
            Messages_gKt = i2 % 128;
            int i3 = i2 % 2;
            int iFloatToIntBits = (((((Float.floatToIntBits(this.ColorUtilsCompanion) * 31) + Float.floatToIntBits(this.ColorUtils)) * 31) + Float.floatToIntBits(this.IsEnabledMessageCompanion)) * 31) + this.IsEnabledMessage.hashCode();
            int i4 = Messages_gKt + 123;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return iFloatToIntBits;
        }

        public final float ColorUtilsCompanion() {
            int i = 2 % 2;
            int i2 = ColorUtils + 13;
            int i3 = i2 % 128;
            Messages_gKt = i3;
            int i4 = i2 % 2;
            float f = this.ColorUtils;
            int i5 = i3 + 19;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return f;
        }

        public final float ColorUtils() {
            float f;
            int i = 2 % 2;
            int i2 = Messages_gKt + 85;
            int i3 = i2 % 128;
            ColorUtils = i3;
            if (i2 % 2 != 0) {
                f = this.ColorUtilsCompanion;
                int i4 = 17 / 0;
            } else {
                f = this.ColorUtilsCompanion;
            }
            int i5 = i3 + 101;
            Messages_gKt = i5 % 128;
            if (i5 % 2 != 0) {
                return f;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final float IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = Messages_gKt + 5;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            float f = this.IsEnabledMessageCompanion;
            if (i3 != 0) {
                int i4 = 48 / 0;
            }
            return f;
        }

        public final Path.Direction FlutterError() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 17;
            Messages_gKt = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
            Path.Direction direction = this.IsEnabledMessage;
            int i4 = i2 + 79;
            Messages_gKt = i4 % 128;
            if (i4 % 2 != 0) {
                return direction;
            }
            throw null;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                int i2 = Messages_gKt + 67;
                ColorUtils = i2 % 128;
                return i2 % 2 == 0;
            }
            if (!(p0 instanceof SomaBarChartDecoratorBounds)) {
                int i3 = Messages_gKt + 89;
                ColorUtils = i3 % 128;
                return i3 % 2 != 0;
            }
            SomaBarChartDecoratorBounds somaBarChartDecoratorBounds = (SomaBarChartDecoratorBounds) p0;
            if (Float.compare(this.ColorUtilsCompanion, somaBarChartDecoratorBounds.ColorUtilsCompanion) != 0) {
                int i4 = ColorUtils + 21;
                Messages_gKt = i4 % 128;
                return i4 % 2 == 0;
            }
            if (Float.compare(this.ColorUtils, somaBarChartDecoratorBounds.ColorUtils) != 0) {
                return false;
            }
            if (Float.compare(this.IsEnabledMessageCompanion, somaBarChartDecoratorBounds.IsEnabledMessageCompanion) == 0) {
                return this.IsEnabledMessage == somaBarChartDecoratorBounds.IsEnabledMessage;
            }
            int i5 = ColorUtils + 67;
            Messages_gKt = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/soma/chart/barchart/helper/SomaBarChartDecoratorHelper$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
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
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;

        static {
            int[] iArr = new int[SomaBarChartOrientation.values().length];
            try {
                iArr[SomaBarChartOrientation.IsEnabledMessage.ordinal()] = 1;
            } catch (Exception e) {
                throw e;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SomaBarChartOrientation.IsEnabledMessageCompanion.ordinal()] = 2;
                int i = FlutterError + 97;
                IsEnabledMessage = i % 128;
                if (i % 2 != 0) {
                    int i2 = 2 % 2;
                }
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i3 = IsEnabledMessage + 9;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
        }
    }

    static {
        int i = IsEnabledMessage + 25;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }
}
