package androidx.compose.ui.platform;

import android.graphics.ColorSpace;
import android.view.autofill.AutofillId;
import android.view.translation.ViewTranslationCallback;
import android.view.translation.ViewTranslationRequest;
import android.view.translation.ViewTranslationResponse;
import java.util.function.DoubleUnaryOperator;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RenderNodeApi29$$ExternalSyntheticApiModelOutline0 {
    public static /* synthetic */ void ColorUtils() {
    }

    public static /* synthetic */ void IsEnabledMessageCompanion() {
    }

    public static /* bridge */ /* synthetic */ ViewTranslationResponse fx_(Object obj) {
        return (ViewTranslationResponse) obj;
    }

    public static /* synthetic */ ViewTranslationRequest.Builder fu_(AutofillId autofillId, long j) {
        return new ViewTranslationRequest.Builder(autofillId, j);
    }

    public static /* bridge */ /* synthetic */ ViewTranslationCallback ft_(Object obj) {
        return (ViewTranslationCallback) obj;
    }

    public static /* bridge */ /* synthetic */ ColorSpace fj_(Object obj) {
        return (ColorSpace) obj;
    }

    public static /* synthetic */ ColorSpace.Rgb fh_(String str, float[] fArr, float[] fArr2, DoubleUnaryOperator doubleUnaryOperator, DoubleUnaryOperator doubleUnaryOperator2, float f, float f2) {
        return new ColorSpace.Rgb(str, fArr, fArr2, doubleUnaryOperator, doubleUnaryOperator2, f, f2);
    }

    public static /* synthetic */ ColorSpace.Rgb fg_(String str, float[] fArr, float[] fArr2, ColorSpace.Rgb.TransferParameters transferParameters) {
        return new ColorSpace.Rgb(str, fArr, fArr2, transferParameters);
    }

    public static /* synthetic */ ColorSpace.Rgb.TransferParameters ff_(double d, double d2, double d3, double d4, double d5, double d6, double d7) {
        return new ColorSpace.Rgb.TransferParameters(d, d2, d3, d4, d5, d6, d7);
    }
}
