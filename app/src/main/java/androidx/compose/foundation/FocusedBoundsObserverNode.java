package androidx.compose.foundation;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.modifier.ModifierLocal;
import androidx.compose.ui.modifier.ModifierLocalMap;
import androidx.compose.ui.modifier.ModifierLocalModifierNode;
import androidx.compose.ui.modifier.ModifierLocalModifierNodeKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u001d\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0007\u0010\bR\"\u0010\u000b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00050\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR$\u0010\f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00050\u00038\u0007@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\f\u0010\nR\u001a\u0010\u0011\u001a\u00020\r8\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010"}, d2 = {"Landroidx/compose/foundation/FocusedBoundsObserverNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/modifier/ModifierLocalModifierNode;", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/LayoutCoordinates;", "", "p0", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "ColorUtils", "Lkotlin/jvm/functions/Function1;", "IsEnabledMessageCompanion", "ColorUtilsCompanion", "Landroidx/compose/ui/modifier/ModifierLocalMap;", "IsEnabledMessage", "Landroidx/compose/ui/modifier/ModifierLocalMap;", "()Landroidx/compose/ui/modifier/ModifierLocalMap;", "FlutterError"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class FocusedBoundsObserverNode extends Modifier.Node implements ModifierLocalModifierNode {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Function1<LayoutCoordinates, Unit> IsEnabledMessageCompanion;
    Function1<? super LayoutCoordinates, Unit> ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final ModifierLocalMap FlutterError;

    public FocusedBoundsObserverNode(Function1<? super LayoutCoordinates, Unit> function1) {
        this.ColorUtilsCompanion = function1;
        Function1<LayoutCoordinates, Unit> function12 = new Function1<LayoutCoordinates, Unit>() { // from class: androidx.compose.foundation.FocusedBoundsObserverNode$focusBoundsObserver$1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(LayoutCoordinates layoutCoordinates) {
                IsEnabledMessage(layoutCoordinates);
                return Unit.INSTANCE;
            }

            public final void IsEnabledMessage(LayoutCoordinates layoutCoordinates) {
                if (this.IsEnabledMessageCompanion.getToggleMessage()) {
                    this.IsEnabledMessageCompanion.ColorUtilsCompanion.invoke(layoutCoordinates);
                    Function1 function1IsEnabledMessage = FocusedBoundsObserverNode.IsEnabledMessage(this.IsEnabledMessageCompanion);
                    if (function1IsEnabledMessage != null) {
                        function1IsEnabledMessage.invoke(layoutCoordinates);
                    }
                }
            }

            {
                super(1);
            }
        };
        this.IsEnabledMessageCompanion = function12;
        this.FlutterError = ModifierLocalModifierNodeKt.IsEnabledMessageCompanion(TuplesKt.to(FocusedBoundsKt.ColorUtils(), function12));
    }

    public static final /* synthetic */ Function1 IsEnabledMessage(FocusedBoundsObserverNode focusedBoundsObserverNode) {
        if (focusedBoundsObserverNode.getToggleMessage()) {
            return (Function1) focusedBoundsObserverNode.ColorUtilsCompanion(FocusedBoundsKt.ColorUtils());
        }
        return null;
    }

    @Override // androidx.compose.ui.modifier.ModifierLocalModifierNode
    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final ModifierLocalMap getFlutterError() {
        return this.FlutterError;
    }

    @Override // androidx.compose.ui.modifier.ModifierLocalModifierNode, androidx.compose.ui.modifier.ModifierLocalReadScope
    public final /* synthetic */ Object ColorUtilsCompanion(ModifierLocal modifierLocal) {
        return ModifierLocalModifierNode.CC.IsEnabledMessage(this, modifierLocal);
    }
}
