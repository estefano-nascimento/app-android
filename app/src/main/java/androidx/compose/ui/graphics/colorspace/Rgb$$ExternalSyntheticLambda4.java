package androidx.compose.ui.graphics.colorspace;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class Rgb$$ExternalSyntheticLambda4 implements DoubleFunction {
    public final /* synthetic */ Function1 ColorUtilsCompanion;

    @Override // androidx.compose.ui.graphics.colorspace.DoubleFunction
    public final double ColorUtils(double d) {
        return ((Number) this.ColorUtilsCompanion.invoke(Double.valueOf(d))).doubleValue();
    }
}
