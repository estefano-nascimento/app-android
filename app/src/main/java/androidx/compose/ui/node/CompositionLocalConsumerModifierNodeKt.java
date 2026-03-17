package androidx.compose.ui.node;

import androidx.compose.runtime.CompositionLocal;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a%\u0010\u0004\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Landroidx/compose/ui/node/CompositionLocalConsumerModifierNode;", "Landroidx/compose/runtime/CompositionLocal;", "p0", "ColorUtils", "(Landroidx/compose/ui/node/CompositionLocalConsumerModifierNode;Landroidx/compose/runtime/CompositionLocal;)Ljava/lang/Object;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class CompositionLocalConsumerModifierNodeKt {
    public static final <T> T ColorUtils(CompositionLocalConsumerModifierNode compositionLocalConsumerModifierNode, CompositionLocal<T> compositionLocal) {
        if (!compositionLocalConsumerModifierNode.getWakelockPlusApiCompanion().getToggleMessage()) {
            throw new IllegalStateException("Cannot read CompositionLocal because the Modifier node is not currently attached.".toString());
        }
        return (T) DelegatableNodeKt.IsEnabledMessage(compositionLocalConsumerModifierNode).ToggleMessage.FlutterError(compositionLocal);
    }
}
