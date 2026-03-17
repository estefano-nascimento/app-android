package androidx.compose.material;

import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\"\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\u0007¢\u0006\f\n\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/runtime/ProvidableCompositionLocal;", "", "IsEnabledMessageCompanion", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "FlutterError", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "ColorUtilsCompanion"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ContentAlphaKt {
    private static final ProvidableCompositionLocal<Float> IsEnabledMessageCompanion = CompositionLocalKt.ColorUtils(new Function0<Float>() { // from class: androidx.compose.material.ContentAlphaKt$LocalContentAlpha$1
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
        public final Float invoke() {
            return Float.valueOf(1.0f);
        }
    });

    public static final ProvidableCompositionLocal<Float> FlutterError() {
        return IsEnabledMessageCompanion;
    }
}
