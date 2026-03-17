package androidx.compose.ui.text.style;

import androidx.compose.ui.util.MathHelpersKt;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\u001a%\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Landroidx/compose/ui/text/style/TextGeometricTransform;", "p0", "p1", "", "p2", "FlutterError", "(Landroidx/compose/ui/text/style/TextGeometricTransform;Landroidx/compose/ui/text/style/TextGeometricTransform;F)Landroidx/compose/ui/text/style/TextGeometricTransform;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class TextGeometricTransformKt {
    public static final TextGeometricTransform FlutterError(TextGeometricTransform textGeometricTransform, TextGeometricTransform textGeometricTransform2, float f) {
        return new TextGeometricTransform(MathHelpersKt.FlutterError(textGeometricTransform.getFlutterError(), textGeometricTransform2.getFlutterError(), f), MathHelpersKt.FlutterError(textGeometricTransform.getColorUtilsCompanion(), textGeometricTransform2.getColorUtilsCompanion(), f));
    }
}
