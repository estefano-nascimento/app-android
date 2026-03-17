package androidx.compose.ui.graphics;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/ui/graphics/ColorMatrixFilterHelper;", "", "<init>", "()V", "Landroid/graphics/ColorMatrixColorFilter;", "p0", "Landroidx/compose/ui/graphics/ColorMatrix;", "IsEnabledMessageCompanion", "(Landroid/graphics/ColorMatrixColorFilter;)[F"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class ColorMatrixFilterHelper {
    public static final ColorMatrixFilterHelper INSTANCE = new ColorMatrixFilterHelper();

    private ColorMatrixFilterHelper() {
    }

    public static float[] IsEnabledMessageCompanion(android.graphics.ColorMatrixColorFilter p0) {
        android.graphics.ColorMatrix colorMatrix = new android.graphics.ColorMatrix();
        p0.getColorMatrix(colorMatrix);
        return ColorMatrix.ColorUtilsCompanion(colorMatrix.getArray());
    }
}
