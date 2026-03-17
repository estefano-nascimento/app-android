package androidx.compose.ui;

import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.DelegatableNodeKt;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0016\u0010\t\u001a\u00020\u00028\u0006@GX\u0086\f¢\u0006\u0006\n\u0004\b\t\u0010\n"}, d2 = {"Landroidx/compose/ui/CompositionLocalMapInjectionNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/runtime/CompositionLocalMap;", "p0", "<init>", "(Landroidx/compose/runtime/CompositionLocalMap;)V", "", "n_", "()V", "ColorUtilsCompanion", "Landroidx/compose/runtime/CompositionLocalMap;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class CompositionLocalMapInjectionNode extends Modifier.Node {
    CompositionLocalMap ColorUtilsCompanion;

    public CompositionLocalMapInjectionNode(CompositionLocalMap compositionLocalMap) {
        this.ColorUtilsCompanion = compositionLocalMap;
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void n_() {
        DelegatableNodeKt.IsEnabledMessage(this).ColorUtilsCompanion(this.ColorUtilsCompanion);
    }
}
