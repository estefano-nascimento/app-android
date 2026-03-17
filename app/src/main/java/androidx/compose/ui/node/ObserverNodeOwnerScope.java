package androidx.compose.ui.node;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0000\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\t\u001a\u00020\u00068WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\f\u001a\u00020\u00028\u0001X\u0081\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r"}, d2 = {"Landroidx/compose/ui/node/ObserverNodeOwnerScope;", "Landroidx/compose/ui/node/OwnerScope;", "Landroidx/compose/ui/node/ObserverModifierNode;", "p0", "<init>", "(Landroidx/compose/ui/node/ObserverModifierNode;)V", "", "WakelockPlusApiCompanionExternalSyntheticLambda0", "()Z", "IsEnabledMessageCompanion", "IsEnabledMessage", "Landroidx/compose/ui/node/ObserverModifierNode;", "ColorUtils", "()Landroidx/compose/ui/node/ObserverModifierNode;", "Companion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ObserverNodeOwnerScope implements OwnerScope {

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final ObserverModifierNode ColorUtils;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int ColorUtilsCompanion = 8;
    private static final Function1<ObserverNodeOwnerScope, Unit> ColorUtils = new Function1<ObserverNodeOwnerScope, Unit>() { // from class: androidx.compose.ui.node.ObserverNodeOwnerScope$Companion$OnObserveReadsChanged$1
        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ Unit invoke(ObserverNodeOwnerScope observerNodeOwnerScope) {
            ColorUtilsCompanion(observerNodeOwnerScope);
            return Unit.INSTANCE;
        }

        public final void ColorUtilsCompanion(ObserverNodeOwnerScope observerNodeOwnerScope) {
            if (observerNodeOwnerScope.WakelockPlusApiCompanionExternalSyntheticLambda0()) {
                observerNodeOwnerScope.getColorUtils().j_();
            }
        }
    };

    public ObserverNodeOwnerScope(ObserverModifierNode observerModifierNode) {
        this.ColorUtils = observerModifierNode;
    }

    @Override // androidx.compose.ui.node.OwnerScope
    public final boolean WakelockPlusApiCompanionExternalSyntheticLambda0() {
        return this.ColorUtils.getWakelockPlusApiCompanion().getToggleMessage();
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R&\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n"}, d2 = {"Landroidx/compose/ui/node/ObserverNodeOwnerScope$Companion;", "", "<init>", "()V", "Lkotlin/Function1;", "Landroidx/compose/ui/node/ObserverNodeOwnerScope;", "", "ColorUtils", "Lkotlin/jvm/functions/Function1;", "IsEnabledMessage", "()Lkotlin/jvm/functions/Function1;"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static Function1<ObserverNodeOwnerScope, Unit> IsEnabledMessage() {
            return ObserverNodeOwnerScope.ColorUtils;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final ObserverModifierNode getColorUtils() {
        return this.ColorUtils;
    }
}
