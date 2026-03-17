package androidx.compose.ui.graphics;

import android.graphics.ColorSpace;
import androidx.compose.ui.graphics.colorspace.DoubleFunction;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class ColorSpaceVerificationHelper$$ExternalSyntheticLambda47 implements DoubleFunction {
    public final /* synthetic */ ColorSpace ColorUtilsCompanion;

    @Override // androidx.compose.ui.graphics.colorspace.DoubleFunction
    public final double ColorUtils(double d) {
        return Api26Bitmap$$ExternalSyntheticApiModelOutline0.ds_(this.ColorUtilsCompanion).getOetf().applyAsDouble(d);
    }
}
