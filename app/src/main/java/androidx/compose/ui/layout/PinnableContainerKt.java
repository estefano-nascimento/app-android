package androidx.compose.ui.layout;

import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00008\u0007¢\u0006\f\n\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/runtime/ProvidableCompositionLocal;", "Landroidx/compose/ui/layout/PinnableContainer;", "IsEnabledMessageCompanion", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "IsEnabledMessage", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "FlutterError"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class PinnableContainerKt {
    private static final ProvidableCompositionLocal<PinnableContainer> IsEnabledMessageCompanion = CompositionLocalKt.ColorUtils(new Function0<PinnableContainer>() { // from class: androidx.compose.ui.layout.PinnableContainerKt$LocalPinnableContainer$1
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
        public final PinnableContainer invoke() {
            return null;
        }
    });

    public static final ProvidableCompositionLocal<PinnableContainer> IsEnabledMessage() {
        return IsEnabledMessageCompanion;
    }
}
