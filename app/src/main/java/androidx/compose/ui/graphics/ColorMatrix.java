package androidx.compose.ui.graphics;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0087@\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\f\u0010\r\u0088\u0001\u000e\u0092\u0001\u00020\u0002"}, d2 = {"Landroidx/compose/ui/graphics/ColorMatrix;", "", "", "p0", "ColorUtilsCompanion", "([F)[F", "", "ColorUtils", "([F)I", "", "FlutterError", "([F)Ljava/lang/String;", "IsEnabledMessageCompanion", "[F", "values"}, k = 1, mv = {1, 8, 0}, xi = 48)
@JvmInline
public final class ColorMatrix {

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final float[] ColorUtils;

    public static float[] ColorUtilsCompanion(float[] fArr) {
        return fArr;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ColorMatrix) && Intrinsics.areEqual(this.ColorUtils, ((ColorMatrix) obj).ColorUtils);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.ColorUtils);
    }

    public final String toString() {
        float[] fArr = this.ColorUtils;
        StringBuilder sb = new StringBuilder("ColorMatrix(values=");
        sb.append(Arrays.toString(fArr));
        sb.append(')');
        return sb.toString();
    }

    public static String FlutterError(float[] fArr) {
        StringBuilder sb = new StringBuilder("ColorMatrix(values=");
        sb.append(Arrays.toString(fArr));
        sb.append(')');
        return sb.toString();
    }

    public static int ColorUtils(float[] fArr) {
        return Arrays.hashCode(fArr);
    }
}
