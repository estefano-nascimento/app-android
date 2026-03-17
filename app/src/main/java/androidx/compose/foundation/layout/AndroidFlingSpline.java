package androidx.compose.foundation.layout;

import io.flutter.embedding.android.KeyboardMap;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.FloatCompanionObject;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u00020\u0001:\u0001\u0010B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u000eR\u0014\u0010\b\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u000e\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/foundation/layout/AndroidFlingSpline;", "", "<init>", "()V", "", "p0", "p1", "", "ColorUtilsCompanion", "(FF)D", "Landroidx/compose/foundation/layout/AndroidFlingSpline$FlingResult;", "FlutterError", "(F)J", "", "[F", "IsEnabledMessage", "FlingResult"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class AndroidFlingSpline {
    public static final AndroidFlingSpline INSTANCE = new AndroidFlingSpline();

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private static final float[] IsEnabledMessage = new float[101];

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private static final float[] ColorUtilsCompanion = new float[101];

    private AndroidFlingSpline() {
    }

    static {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9 = 0.0f;
        int i = 0;
        float f10 = 0.0f;
        while (true) {
            float f11 = 1.0f;
            if (i < 100) {
                float f12 = i / 100.0f;
                float f13 = 1.0f;
                while (true) {
                    f = ((f13 - f9) / 2.0f) + f9;
                    f2 = 1.0f - f;
                    f3 = f * 3.0f * f2;
                    f4 = f * f * f;
                    float f14 = (((f2 * 0.175f) + (f * 0.35000002f)) * f3) + f4;
                    if (Math.abs(f14 - f12) < 1.0E-5d) {
                        break;
                    } else if (f14 > f12) {
                        f13 = f;
                    } else {
                        f9 = f;
                    }
                }
                IsEnabledMessage[i] = (f3 * ((f2 * 0.5f) + f)) + f4;
                float f15 = 1.0f;
                while (true) {
                    f5 = ((f15 - f10) / 2.0f) + f10;
                    f6 = f11 - f5;
                    f7 = f5 * 3.0f * f6;
                    f8 = f5 * f5 * f5;
                    float f16 = (((f6 * 0.5f) + f5) * f7) + f8;
                    float f17 = f15;
                    if (Math.abs(f16 - f12) >= 1.0E-5d) {
                        if (f16 > f12) {
                            f15 = f5;
                        } else {
                            f10 = f5;
                            f15 = f17;
                        }
                        f11 = 1.0f;
                    }
                }
                ColorUtilsCompanion[i] = (f7 * ((f6 * 0.175f) + (f5 * 0.35000002f))) + f8;
                i++;
            } else {
                ColorUtilsCompanion[100] = 1.0f;
                IsEnabledMessage[100] = 1.0f;
                return;
            }
        }
    }

    public static long FlutterError(float p0) {
        float f;
        float f2;
        int i = (int) (p0 * 100.0f);
        if (i < 100) {
            float f3 = i / 100.0f;
            int i2 = i + 1;
            float[] fArr = IsEnabledMessage;
            float f4 = fArr[i];
            f2 = (fArr[i2] - f4) / ((i2 / 100.0f) - f3);
            f = f4 + ((p0 - f3) * f2);
        } else {
            f = 1.0f;
            f2 = 0.0f;
        }
        return FlingResult.ColorUtilsCompanion((Float.floatToRawIntBits(f) << 32) | (((long) Float.floatToRawIntBits(f2)) & KeyboardMap.kValueMask));
    }

    public static double ColorUtilsCompanion(float p0, float p1) {
        return Math.log(((double) (Math.abs(p0) * 0.35f)) / ((double) p1));
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0007\b\u0087@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0004\u001a\u00020\u00068G¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0011\u0010\u0007\u001a\u00020\u00068G¢\u0006\u0006\u001a\u0004\b\f\u0010\b\u0088\u0001\r\u0092\u0001\u00020\u0002"}, d2 = {"Landroidx/compose/foundation/layout/AndroidFlingSpline$FlingResult;", "", "", "p0", "ColorUtilsCompanion", "(J)J", "", "IsEnabledMessageCompanion", "(J)F", "IsEnabledMessage", "J", "ColorUtils", "FlutterError", "packedValue"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @JvmInline
    public static final class FlingResult {

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final long ColorUtils;

        public static long ColorUtilsCompanion(long j) {
            return j;
        }

        public static final float IsEnabledMessageCompanion(long j) {
            FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
            return Float.intBitsToFloat((int) (j >> 32));
        }

        public static final float FlutterError(long j) {
            FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
            return Float.intBitsToFloat((int) (j & KeyboardMap.kValueMask));
        }

        public final boolean equals(Object obj) {
            return (obj instanceof FlingResult) && this.ColorUtils == ((FlingResult) obj).ColorUtils;
        }

        public final int hashCode() {
            return UByte$$ExternalSyntheticBackport0.m(this.ColorUtils);
        }

        public final String toString() {
            long j = this.ColorUtils;
            StringBuilder sb = new StringBuilder("FlingResult(packedValue=");
            sb.append(j);
            sb.append(')');
            return sb.toString();
        }
    }
}
