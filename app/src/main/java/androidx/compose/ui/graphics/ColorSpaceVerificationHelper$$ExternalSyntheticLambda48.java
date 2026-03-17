package androidx.compose.ui.graphics;

import android.graphics.ColorSpace;
import androidx.compose.ui.graphics.colorspace.DoubleFunction;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class ColorSpaceVerificationHelper$$ExternalSyntheticLambda48 implements DoubleFunction {
    public final /* synthetic */ ColorSpace IsEnabledMessage;

    @Override // androidx.compose.ui.graphics.colorspace.DoubleFunction
    public final double ColorUtils(double d) {
        return Api26Bitmap$$ExternalSyntheticApiModelOutline0.ds_(this.IsEnabledMessage).getEotf().applyAsDouble(d);
    }
}
