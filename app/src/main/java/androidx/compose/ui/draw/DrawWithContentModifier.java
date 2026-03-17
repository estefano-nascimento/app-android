package androidx.compose.ui.draw;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.node.DrawModifierNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B \u0012\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\n\u001a\u00020\u0005*\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bR'\u0010\r\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u00068\u0006@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\n\u0010\f"}, d2 = {"Landroidx/compose/ui/draw/DrawWithContentModifier;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/node/DrawModifierNode;", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;", "", "Lkotlin/ExtensionFunctionType;", "p0", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;)V", "Lkotlin/jvm/functions/Function1;", "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class DrawWithContentModifier extends Modifier.Node implements DrawModifierNode {

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    Function1<? super ContentDrawScope, Unit> ColorUtils;

    public DrawWithContentModifier(Function1<? super ContentDrawScope, Unit> function1) {
        this.ColorUtils = function1;
    }

    @Override // androidx.compose.ui.node.DrawModifierNode
    public final void IsEnabledMessageCompanion(ContentDrawScope contentDrawScope) {
        this.ColorUtils.invoke(contentDrawScope);
    }

    @Override // androidx.compose.ui.node.DrawModifierNode
    public final /* synthetic */ void ColorUtilsCompanion() {
        DrawModifierNode.CC.IsEnabledMessageCompanion();
    }
}
