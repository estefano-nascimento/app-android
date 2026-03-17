package br.com.xpinc.soma.chart.barchart.helper;

import br.com.xpinc.soma.chart.barchart.vo.SomaBarChartOrientation;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b \u0018\u0000 \u00072\u00020\u0001:\u0003\b\t\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/soma/chart/barchart/helper/SomaBarChartLabelHelper;", "", "<init>", "()V", "Lbr/com/xpinc/soma/chart/barchart/helper/SomaBarChartLabelHelper$BarChartBounds;", "FlutterError", "()Lbr/com/xpinc/soma/chart/barchart/helper/SomaBarChartLabelHelper$BarChartBounds;", "Companion", "SomaBarChartLabelHelperFactory", "BarChartBounds"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class SomaBarChartLabelHelper {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;

    public abstract BarChartBounds FlutterError();

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JU\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0016"}, d2 = {"Lbr/com/xpinc/soma/chart/barchart/helper/SomaBarChartLabelHelper$SomaBarChartLabelHelperFactory;", "", "<init>", "()V", "Lbr/com/xpinc/soma/chart/barchart/vo/SomaBarChartOrientation;", "p0", "Lbr/com/xpinc/soma/chart/barchart/vo/SomaBarChartLabelStyle;", "p1", "", "p2", "", "p3", "Landroid/graphics/Paint;", "p4", "", "p5", "p6", "p7", "Lbr/com/xpinc/soma/chart/barchart/helper/SomaBarChartScaleHelper;", "p8", "Lbr/com/xpinc/soma/chart/barchart/helper/SomaBarChartLabelHelper;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/soma/chart/barchart/vo/SomaBarChartOrientation;Lbr/com/xpinc/soma/chart/barchart/vo/SomaBarChartLabelStyle;IFLandroid/graphics/Paint;Ljava/lang/String;FFLbr/com/xpinc/soma/chart/barchart/helper/SomaBarChartScaleHelper;)Lbr/com/xpinc/soma/chart/barchart/helper/SomaBarChartLabelHelper;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class SomaBarChartLabelHelperFactory {
        private static int ColorUtils = 0;
        private static int IsEnabledMessage = 1;

        /* JADX WARN: Code restructure failed: missing block: B:12:0x0067, code lost:
        
            throw new kotlin.NoWhenBranchMatchedException();
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x0068, code lost:
        
            r0 = new br.com.xpinc.soma.chart.barchart.helper.label.SomaBarChartLabelVerticalHelper(r12, r13, r14, r15, r16, r17, r18, r19);
            r1 = br.com.xpinc.soma.chart.barchart.helper.SomaBarChartLabelHelper.SomaBarChartLabelHelperFactory.ColorUtils + 125;
            br.com.xpinc.soma.chart.barchart.helper.SomaBarChartLabelHelper.SomaBarChartLabelHelperFactory.IsEnabledMessage = r1 % 128;
            r1 = r1 % 2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x0087, code lost:
        
            return r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:?, code lost:
        
            return new br.com.xpinc.soma.chart.barchart.helper.label.SomaBarChartLabelHorizontalHelper(r12, r13, r14, r15, r16, r17, r18, r19);
         */
        /* JADX WARN: Code restructure failed: missing block: B:5:0x002f, code lost:
        
            if (r0 != 1) goto L9;
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x0049, code lost:
        
            if (r0 != 1) goto L9;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:0x004b, code lost:
        
            if (r0 != 2) goto L11;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static br.com.xpinc.soma.chart.barchart.helper.SomaBarChartLabelHelper IsEnabledMessageCompanion(br.com.xpinc.soma.chart.barchart.vo.SomaBarChartOrientation r11, br.com.xpinc.soma.chart.barchart.vo.SomaBarChartLabelStyle r12, int r13, float r14, android.graphics.Paint r15, java.lang.String r16, float r17, float r18, br.com.xpinc.soma.chart.barchart.helper.SomaBarChartScaleHelper r19) {
            /*
                r0 = r11
                r1 = r12
                r4 = r15
                r5 = r16
                r8 = r19
                r9 = 2
                int r2 = r9 % r9
                int r2 = br.com.xpinc.soma.chart.barchart.helper.SomaBarChartLabelHelper.SomaBarChartLabelHelperFactory.IsEnabledMessage
                int r2 = r2 + 35
                int r3 = r2 % 128
                br.com.xpinc.soma.chart.barchart.helper.SomaBarChartLabelHelper.SomaBarChartLabelHelperFactory.ColorUtils = r3
                int r2 = r2 % r9
                r3 = 1
                java.lang.String r6 = ""
                if (r2 == 0) goto L32
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r6)
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r6)
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r6)
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r6)
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r6)
                int[] r2 = br.com.xpinc.soma.chart.barchart.helper.SomaBarChartLabelHelper.SomaBarChartLabelHelperFactory.WhenMappings.$EnumSwitchMapping$0
                int r0 = r11.ordinal()
                r0 = r2[r0]
                if (r0 == r3) goto L68
                goto L4b
            L32:
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r6)
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r6)
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r6)
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r6)
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r6)
                int[] r2 = br.com.xpinc.soma.chart.barchart.helper.SomaBarChartLabelHelper.SomaBarChartLabelHelperFactory.WhenMappings.$EnumSwitchMapping$0
                int r0 = r11.ordinal()
                r0 = r2[r0]
                if (r0 == r3) goto L68
            L4b:
                if (r0 != r9) goto L62
                br.com.xpinc.soma.chart.barchart.helper.label.SomaBarChartLabelHorizontalHelper r9 = new br.com.xpinc.soma.chart.barchart.helper.label.SomaBarChartLabelHorizontalHelper
                r0 = r9
                r1 = r12
                r2 = r13
                r3 = r14
                r4 = r15
                r5 = r16
                r6 = r17
                r7 = r18
                r8 = r19
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
                br.com.xpinc.soma.chart.barchart.helper.SomaBarChartLabelHelper r9 = (br.com.xpinc.soma.chart.barchart.helper.SomaBarChartLabelHelper) r9
                goto L87
            L62:
                kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
                r0.<init>()
                throw r0
            L68:
                br.com.xpinc.soma.chart.barchart.helper.label.SomaBarChartLabelVerticalHelper r10 = new br.com.xpinc.soma.chart.barchart.helper.label.SomaBarChartLabelVerticalHelper
                r0 = r10
                r1 = r12
                r2 = r13
                r3 = r14
                r4 = r15
                r5 = r16
                r6 = r17
                r7 = r18
                r8 = r19
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
                r0 = r10
                br.com.xpinc.soma.chart.barchart.helper.SomaBarChartLabelHelper r0 = (br.com.xpinc.soma.chart.barchart.helper.SomaBarChartLabelHelper) r0
                int r1 = br.com.xpinc.soma.chart.barchart.helper.SomaBarChartLabelHelper.SomaBarChartLabelHelperFactory.ColorUtils
                int r1 = r1 + 125
                int r2 = r1 % 128
                br.com.xpinc.soma.chart.barchart.helper.SomaBarChartLabelHelper.SomaBarChartLabelHelperFactory.IsEnabledMessage = r2
                int r1 = r1 % r9
                r9 = r0
            L87:
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.soma.chart.barchart.helper.SomaBarChartLabelHelper.SomaBarChartLabelHelperFactory.IsEnabledMessageCompanion(br.com.xpinc.soma.chart.barchart.vo.SomaBarChartOrientation, br.com.xpinc.soma.chart.barchart.vo.SomaBarChartLabelStyle, int, float, android.graphics.Paint, java.lang.String, float, float, br.com.xpinc.soma.chart.barchart.helper.SomaBarChartScaleHelper):br.com.xpinc.soma.chart.barchart.helper.SomaBarChartLabelHelper");
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            static {
                int[] iArr = new int[SomaBarChartOrientation.values().length];
                try {
                    iArr[SomaBarChartOrientation.IsEnabledMessage.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[SomaBarChartOrientation.IsEnabledMessageCompanion.ordinal()] = 2;
                    int i = IsEnabledMessage + 89;
                    ColorUtils = i % 128;
                    if (i % 2 != 0) {
                        int i2 = 2 % 2;
                    }
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
                int i3 = IsEnabledMessage + 103;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    int i4 = 27 / 0;
                }
            }
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0012\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0010\u0010\u0013"}, d2 = {"Lbr/com/xpinc/soma/chart/barchart/helper/SomaBarChartLabelHelper$BarChartBounds;", "", "", "p0", "p1", "<init>", "(FF)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "FlutterError", CoreConstants.Wrapper.Type.FLUTTER, "ColorUtils", "()F", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class BarChartBounds {
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final float ColorUtils;
        private final float IsEnabledMessage;

        public BarChartBounds(float f, float f2) {
            this.ColorUtils = f;
            this.IsEnabledMessage = f2;
        }

        public final String toString() {
            int i = 2 % 2;
            float f = this.ColorUtils;
            float f2 = this.IsEnabledMessage;
            StringBuilder sb = new StringBuilder("BarChartBounds(ColorUtils=");
            sb.append(f);
            sb.append(", IsEnabledMessage=");
            sb.append(f2);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessageCompanion + 79;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 36 / 0;
            }
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 67;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            int iFloatToIntBits = (Float.floatToIntBits(this.ColorUtils) * 31) + Float.floatToIntBits(this.IsEnabledMessage);
            int i4 = IsEnabledMessageCompanion + 91;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                return iFloatToIntBits;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final float FlutterError() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 115;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                return this.IsEnabledMessage;
            }
            throw null;
        }

        public final float ColorUtils() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 31;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            float f = this.ColorUtils;
            int i5 = i2 + 33;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                return f;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                int i2 = ColorUtils + 37;
                IsEnabledMessageCompanion = i2 % 128;
                return i2 % 2 == 0;
            }
            if (!(p0 instanceof BarChartBounds)) {
                int i3 = ColorUtils + 11;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    int i4 = 13 / 0;
                }
                return false;
            }
            BarChartBounds barChartBounds = (BarChartBounds) p0;
            if (Float.compare(this.ColorUtils, barChartBounds.ColorUtils) != 0) {
                int i5 = ColorUtils + 77;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return false;
            }
            if (Float.compare(this.IsEnabledMessage, barChartBounds.IsEnabledMessage) == 0) {
                return true;
            }
            int i7 = IsEnabledMessageCompanion + 15;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/soma/chart/barchart/helper/SomaBarChartLabelHelper$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = FlutterError + 75;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }
}
