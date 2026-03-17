package androidx.compose.ui.node;

import androidx.compose.runtime.snapshots.SnapshotStateObserver;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001B.\u0012'\u0010\u0002\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\u0010\tJ\u0015\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0001H\u0000¢\u0006\u0002\b\u0016J\r\u0010\u0017\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\u0018J-\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\r2\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0000¢\u0006\u0002\b\u001eJ-\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\r2\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0000¢\u0006\u0002\b J-\u0010!\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\r2\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0000¢\u0006\u0002\b\"JC\u0010#\u001a\u00020\u0005\"\b\b\u0000\u0010$*\u00020%2\u0006\u0010\u0015\u001a\u0002H$2\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u0002H$\u0012\u0004\u0012\u00020\u00050\u00032\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0000¢\u0006\u0004\b'\u0010(J#\u0010)\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\r2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0000¢\u0006\u0002\b*J\r\u0010+\u001a\u00020\u0005H\u0000¢\u0006\u0002\b,J\r\u0010-\u001a\u00020\u0005H\u0000¢\u0006\u0002\b.R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006/"}, d2 = {"Landroidx/compose/ui/node/OwnerSnapshotObserver;", "", "onChangedExecutor", "Lkotlin/Function1;", "Lkotlin/Function0;", "", "Lkotlin/ParameterName;", "name", "callback", "(Lkotlin/jvm/functions/Function1;)V", "observer", "Landroidx/compose/runtime/snapshots/SnapshotStateObserver;", "onCommitAffectingLayout", "Landroidx/compose/ui/node/LayoutNode;", "onCommitAffectingLayoutModifier", "onCommitAffectingLayoutModifierInLookahead", "onCommitAffectingLookahead", "onCommitAffectingLookaheadMeasure", "onCommitAffectingMeasure", "onCommitAffectingSemantics", "clear", "target", "clear$ui_release", "clearInvalidObservations", "clearInvalidObservations$ui_release", "observeLayoutModifierSnapshotReads", "node", "affectsLookahead", "", "block", "observeLayoutModifierSnapshotReads$ui_release", "observeLayoutSnapshotReads", "observeLayoutSnapshotReads$ui_release", "observeMeasureSnapshotReads", "observeMeasureSnapshotReads$ui_release", "observeReads", "T", "Landroidx/compose/ui/node/OwnerScope;", "onChanged", "observeReads$ui_release", "(Landroidx/compose/ui/node/OwnerScope;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "observeSemanticsReads", "observeSemanticsReads$ui_release", "startObserving", "startObserving$ui_release", "stopObserving", "stopObserving$ui_release", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class OwnerSnapshotObserver {
    public static final int ColorUtils = SnapshotStateObserver.ColorUtils;
    public final SnapshotStateObserver ColorUtilsCompanion;
    private final Function1<LayoutNode, Unit> ToggleMessage = new Function1<LayoutNode, Unit>() { // from class: androidx.compose.ui.node.OwnerSnapshotObserver$onCommitAffectingLookaheadMeasure$1
        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ Unit invoke(LayoutNode layoutNode) {
            ColorUtilsCompanion(layoutNode);
            return Unit.INSTANCE;
        }

        public final void ColorUtilsCompanion(LayoutNode layoutNode) {
            if (layoutNode.WakelockPlusApiCompanionExternalSyntheticLambda0()) {
                LayoutNode.FlutterError(layoutNode, false, false, 3);
            }
        }
    };
    private final Function1<LayoutNode, Unit> WakelockPlusApiCompanion = new Function1<LayoutNode, Unit>() { // from class: androidx.compose.ui.node.OwnerSnapshotObserver$onCommitAffectingMeasure$1
        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ Unit invoke(LayoutNode layoutNode) {
            FlutterError(layoutNode);
            return Unit.INSTANCE;
        }

        public final void FlutterError(LayoutNode layoutNode) {
            if (layoutNode.WakelockPlusApiCompanionExternalSyntheticLambda0()) {
                LayoutNode.IsEnabledMessage(layoutNode, false, false, 3);
            }
        }
    };
    final Function1<LayoutNode, Unit> FlutterError = new Function1<LayoutNode, Unit>() { // from class: androidx.compose.ui.node.OwnerSnapshotObserver$onCommitAffectingSemantics$1
        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ Unit invoke(LayoutNode layoutNode) {
            FlutterError(layoutNode);
            return Unit.INSTANCE;
        }

        public final void FlutterError(LayoutNode layoutNode) {
            if (layoutNode.WakelockPlusApiCompanionExternalSyntheticLambda0()) {
                layoutNode.IsEnabledMessageCompanion = null;
                LayoutNodeKt.IsEnabledMessage(layoutNode).ICustomTabsServiceStub();
            }
        }
    };
    private final Function1<LayoutNode, Unit> IsEnabledMessageCompanion = new Function1<LayoutNode, Unit>() { // from class: androidx.compose.ui.node.OwnerSnapshotObserver$onCommitAffectingLayout$1
        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ Unit invoke(LayoutNode layoutNode) {
            FlutterError(layoutNode);
            return Unit.INSTANCE;
        }

        public final void FlutterError(LayoutNode layoutNode) {
            if (layoutNode.WakelockPlusApiCompanionExternalSyntheticLambda0()) {
                LayoutNode.ColorUtils(layoutNode);
            }
        }
    };
    private final Function1<LayoutNode, Unit> IsEnabledMessage = new Function1<LayoutNode, Unit>() { // from class: androidx.compose.ui.node.OwnerSnapshotObserver$onCommitAffectingLayoutModifier$1
        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ Unit invoke(LayoutNode layoutNode) {
            FlutterError(layoutNode);
            return Unit.INSTANCE;
        }

        public final void FlutterError(LayoutNode layoutNode) {
            if (layoutNode.WakelockPlusApiCompanionExternalSyntheticLambda0()) {
                LayoutNode.ColorUtils(layoutNode);
            }
        }
    };
    private final Function1<LayoutNode, Unit> WakelockPlusApi = new Function1<LayoutNode, Unit>() { // from class: androidx.compose.ui.node.OwnerSnapshotObserver$onCommitAffectingLayoutModifierInLookahead$1
        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ Unit invoke(LayoutNode layoutNode) {
            ColorUtils(layoutNode);
            return Unit.INSTANCE;
        }

        public final void ColorUtils(LayoutNode layoutNode) {
            if (layoutNode.WakelockPlusApiCompanionExternalSyntheticLambda0()) {
                LayoutNode.IsEnabledMessage(layoutNode);
            }
        }
    };
    private final Function1<LayoutNode, Unit> ToggleMessageCompanion = new Function1<LayoutNode, Unit>() { // from class: androidx.compose.ui.node.OwnerSnapshotObserver$onCommitAffectingLookahead$1
        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ Unit invoke(LayoutNode layoutNode) {
            ColorUtilsCompanion(layoutNode);
            return Unit.INSTANCE;
        }

        public final void ColorUtilsCompanion(LayoutNode layoutNode) {
            if (layoutNode.WakelockPlusApiCompanionExternalSyntheticLambda0()) {
                LayoutNode.IsEnabledMessage(layoutNode);
            }
        }
    };

    public OwnerSnapshotObserver(Function1<? super Function0<Unit>, Unit> function1) {
        this.ColorUtilsCompanion = new SnapshotStateObserver(function1);
    }

    public final void FlutterError(LayoutNode layoutNode, boolean z, Function0<Unit> function0) {
        if (z && layoutNode._CREATION != null) {
            Function1<LayoutNode, Unit> function1 = this.WakelockPlusApi;
            this.ColorUtilsCompanion.ColorUtilsCompanion(layoutNode, function1, function0);
        } else {
            Function1<LayoutNode, Unit> function12 = this.IsEnabledMessage;
            this.ColorUtilsCompanion.ColorUtilsCompanion(layoutNode, function12, function0);
        }
    }

    public final void ColorUtilsCompanion(LayoutNode layoutNode, boolean z, Function0<Unit> function0) {
        if (z && layoutNode._CREATION != null) {
            Function1<LayoutNode, Unit> function1 = this.ToggleMessageCompanion;
            this.ColorUtilsCompanion.ColorUtilsCompanion(layoutNode, function1, function0);
        } else {
            Function1<LayoutNode, Unit> function12 = this.IsEnabledMessageCompanion;
            this.ColorUtilsCompanion.ColorUtilsCompanion(layoutNode, function12, function0);
        }
    }

    public final void ColorUtils(LayoutNode layoutNode, boolean z, Function0<Unit> function0) {
        if (z && layoutNode._CREATION != null) {
            Function1<LayoutNode, Unit> function1 = this.ToggleMessage;
            this.ColorUtilsCompanion.ColorUtilsCompanion(layoutNode, function1, function0);
        } else {
            Function1<LayoutNode, Unit> function12 = this.WakelockPlusApiCompanion;
            this.ColorUtilsCompanion.ColorUtilsCompanion(layoutNode, function12, function0);
        }
    }
}
