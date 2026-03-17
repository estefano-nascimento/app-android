package androidx.compose.animation;

import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u0012B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u000b\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u000f"}, d2 = {"Landroidx/compose/animation/AndroidFlingSpline;", "", "<init>", "()V", "", "p0", "p1", "", "IsEnabledMessageCompanion", "(FF)D", "Landroidx/compose/animation/AndroidFlingSpline$FlingResult;", "ColorUtilsCompanion", "(F)Landroidx/compose/animation/AndroidFlingSpline$FlingResult;", "", "FlutterError", "[F", "ColorUtils", "IsEnabledMessage", "FlingResult"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AndroidFlingSpline {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private static final float[] ColorUtils;
    public static final AndroidFlingSpline INSTANCE = new AndroidFlingSpline();

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private static final float[] ColorUtilsCompanion;
    public static final int IsEnabledMessageCompanion;

    private AndroidFlingSpline() {
    }

    static {
        float[] fArr = new float[101];
        ColorUtils = fArr;
        float[] fArr2 = new float[101];
        ColorUtilsCompanion = fArr2;
        SplineBasedDecayKt.IsEnabledMessageCompanion(fArr, fArr2);
        IsEnabledMessageCompanion = 8;
    }

    public static FlingResult ColorUtilsCompanion(float p0) {
        float f;
        float f2;
        int i = (int) (p0 * 100.0f);
        if (i < 100) {
            float f3 = i / 100.0f;
            int i2 = i + 1;
            float[] fArr = ColorUtils;
            float f4 = fArr[i];
            f2 = (fArr[i2] - f4) / ((i2 / 100.0f) - f3);
            f = f4 + ((p0 - f3) * f2);
        } else {
            f = 1.0f;
            f2 = 0.0f;
        }
        return new FlingResult(f, f2);
    }

    public static double IsEnabledMessageCompanion(float p0, float p1) {
        return Math.log(((double) (Math.abs(p0) * 0.35f)) / ((double) p1));
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0010\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0012\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013"}, d2 = {"Landroidx/compose/animation/AndroidFlingSpline$FlingResult;", "", "", "p0", "p1", "<init>", "(FF)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessage", CoreConstants.Wrapper.Type.FLUTTER, "FlutterError", "()F", "ColorUtils", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class FlingResult {

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final float FlutterError;
        private final float IsEnabledMessage;

        public FlingResult(float f, float f2) {
            this.IsEnabledMessage = f;
            this.FlutterError = f2;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("FlingResult(IsEnabledMessage=");
            sb.append(this.IsEnabledMessage);
            sb.append(", FlutterError=");
            sb.append(this.FlutterError);
            sb.append(')');
            return sb.toString();
        }

        public final int hashCode() {
            return (Float.floatToIntBits(this.IsEnabledMessage) * 31) + Float.floatToIntBits(this.FlutterError);
        }

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
        public final float getFlutterError() {
            return this.FlutterError;
        }

        /* JADX INFO: renamed from: FlutterError, reason: from getter */
        public final float getIsEnabledMessage() {
            return this.IsEnabledMessage;
        }

        public final boolean equals(Object p0) {
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof FlingResult)) {
                return false;
            }
            FlingResult flingResult = (FlingResult) p0;
            return Float.compare(this.IsEnabledMessage, flingResult.IsEnabledMessage) == 0 && Float.compare(this.FlutterError, flingResult.FlutterError) == 0;
        }
    }
}
