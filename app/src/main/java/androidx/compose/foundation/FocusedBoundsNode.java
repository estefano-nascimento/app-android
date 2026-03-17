package androidx.compose.foundation;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.modifier.ModifierLocal;
import androidx.compose.ui.modifier.ModifierLocalMap;
import androidx.compose.ui.modifier.ModifierLocalModifierNode;
import androidx.compose.ui.node.GlobalPositionAwareModifierNode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0016\u0010\u000f\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011"}, d2 = {"Landroidx/compose/foundation/FocusedBoundsNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/modifier/ModifierLocalModifierNode;", "Landroidx/compose/ui/node/GlobalPositionAwareModifierNode;", "<init>", "()V", "", "IsEnabledMessageCompanion", "Landroidx/compose/ui/layout/LayoutCoordinates;", "p0", "IsEnabledMessage", "(Landroidx/compose/ui/layout/LayoutCoordinates;)V", "", "ColorUtilsCompanion", "Z", "FlutterError", "ColorUtils", "Landroidx/compose/ui/layout/LayoutCoordinates;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class FocusedBoundsNode extends Modifier.Node implements ModifierLocalModifierNode, GlobalPositionAwareModifierNode {
    private LayoutCoordinates ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    boolean FlutterError;

    @Override // androidx.compose.ui.node.GlobalPositionAwareModifierNode
    public final void IsEnabledMessage(LayoutCoordinates p0) {
        this.ColorUtils = p0;
        if (this.FlutterError) {
            if (p0.Messages_gKt()) {
                IsEnabledMessageCompanion();
                return;
            }
            Function1 function1 = getToggleMessage() ? (Function1) ColorUtilsCompanion(FocusedBoundsKt.ColorUtils()) : null;
            if (function1 != null) {
                function1.invoke(null);
            }
        }
    }

    final void IsEnabledMessageCompanion() {
        LayoutCoordinates layoutCoordinates = this.ColorUtils;
        if (layoutCoordinates != null) {
            Intrinsics.checkNotNull(layoutCoordinates);
            if (layoutCoordinates.Messages_gKt()) {
                Function1 function1 = getToggleMessage() ? (Function1) ColorUtilsCompanion(FocusedBoundsKt.ColorUtils()) : null;
                if (function1 != null) {
                    function1.invoke(this.ColorUtils);
                }
            }
        }
    }

    @Override // androidx.compose.ui.modifier.ModifierLocalModifierNode
    /* JADX INFO: renamed from: IsEnabledMessage */
    public final /* synthetic */ ModifierLocalMap getIsEnabledMessageCompanion() {
        return ModifierLocalModifierNode.CC.ColorUtils();
    }

    @Override // androidx.compose.ui.modifier.ModifierLocalModifierNode, androidx.compose.ui.modifier.ModifierLocalReadScope
    public final /* synthetic */ Object ColorUtilsCompanion(ModifierLocal modifierLocal) {
        return ModifierLocalModifierNode.CC.IsEnabledMessage(this, modifierLocal);
    }
}
