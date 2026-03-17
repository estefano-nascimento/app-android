package androidx.compose.ui.node;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.modifier.ModifierLocal;
import androidx.compose.ui.modifier.ModifierLocalReadScope;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003\"\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006\" \u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n\" \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010\n"}, d2 = {"Landroidx/compose/ui/node/BackwardsCompatNode;", "", "ColorUtils", "(Landroidx/compose/ui/node/BackwardsCompatNode;)Z", "Landroidx/compose/ui/node/BackwardsCompatNodeKt$DetachedModifierLocalReadScope$1;", "FlutterError", "Landroidx/compose/ui/node/BackwardsCompatNodeKt$DetachedModifierLocalReadScope$1;", "Lkotlin/Function1;", "", "IsEnabledMessage", "Lkotlin/jvm/functions/Function1;", "IsEnabledMessageCompanion"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class BackwardsCompatNodeKt {
    private static final BackwardsCompatNodeKt$DetachedModifierLocalReadScope$1 FlutterError = new ModifierLocalReadScope() { // from class: androidx.compose.ui.node.BackwardsCompatNodeKt$DetachedModifierLocalReadScope$1
        @Override // androidx.compose.ui.modifier.ModifierLocalReadScope
        public final <T> T ColorUtilsCompanion(ModifierLocal<T> modifierLocal) {
            return modifierLocal.ColorUtilsCompanion().invoke();
        }
    };
    private static final Function1<BackwardsCompatNode, Unit> IsEnabledMessage = new Function1<BackwardsCompatNode, Unit>() { // from class: androidx.compose.ui.node.BackwardsCompatNodeKt$onDrawCacheReadsChanged$1
        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ Unit invoke(BackwardsCompatNode backwardsCompatNode) {
            FlutterError(backwardsCompatNode);
            return Unit.INSTANCE;
        }

        public final void FlutterError(BackwardsCompatNode backwardsCompatNode) {
            backwardsCompatNode.IEngagementSignalsCallback_Parcel();
        }
    };
    private static final Function1<BackwardsCompatNode, Unit> ColorUtils = new Function1<BackwardsCompatNode, Unit>() { // from class: androidx.compose.ui.node.BackwardsCompatNodeKt$updateModifierLocalConsumer$1
        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ Unit invoke(BackwardsCompatNode backwardsCompatNode) {
            ColorUtils(backwardsCompatNode);
            return Unit.INSTANCE;
        }

        public final void ColorUtils(BackwardsCompatNode backwardsCompatNode) {
            backwardsCompatNode.IEngagementSignalsCallbackStub();
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ColorUtils(BackwardsCompatNode backwardsCompatNode) {
        Modifier.Node toggleMessage = DelegatableNodeKt.IsEnabledMessage(backwardsCompatNode).getICustomTabsCallback_Parcel().getToggleMessage();
        Intrinsics.checkNotNull(toggleMessage, "");
        return ((TailModifierNode) toggleMessage).ColorUtilsCompanion;
    }
}
