package androidx.compose.ui.graphics;

import com.google.maps.android.BuildConfig;
import java.util.Arrays;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001J\u001a\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u001b\u0010\u0010\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0083\u000eø\u0001\u0000¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/graphics/ColorMatrixColorFilter;", "Landroidx/compose/ui/graphics/ColorFilter;", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Landroidx/compose/ui/graphics/ColorMatrix;", "ColorUtils", "[F", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ColorMatrixColorFilter extends ColorFilter {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private float[] ColorUtilsCompanion;

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof ColorMatrixColorFilter)) {
            return false;
        }
        float[] fArrColorUtils = this.ColorUtilsCompanion;
        if (fArrColorUtils == null) {
            fArrColorUtils = AndroidColorFilter_androidKt.ColorUtils(getColorUtilsCompanion());
            this.ColorUtilsCompanion = fArrColorUtils;
        }
        ColorMatrixColorFilter colorMatrixColorFilter = (ColorMatrixColorFilter) p0;
        float[] fArrColorUtils2 = colorMatrixColorFilter.ColorUtilsCompanion;
        if (fArrColorUtils2 == null) {
            fArrColorUtils2 = AndroidColorFilter_androidKt.ColorUtils(colorMatrixColorFilter.getColorUtilsCompanion());
            colorMatrixColorFilter.ColorUtilsCompanion = fArrColorUtils2;
        }
        return Arrays.equals(fArrColorUtils, fArrColorUtils2);
    }

    public final int hashCode() {
        float[] fArr = this.ColorUtilsCompanion;
        if (fArr != null) {
            return ColorMatrix.ColorUtils(fArr);
        }
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ColorMatrixColorFilter(colorMatrix=");
        float[] fArr = this.ColorUtilsCompanion;
        sb.append((Object) (fArr == null ? BuildConfig.TRAVIS : ColorMatrix.FlutterError(fArr)));
        sb.append(')');
        return sb.toString();
    }
}
