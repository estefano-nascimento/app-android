package androidx.compose.foundation.gestures;

import android.view.KeyEvent;
import androidx.compose.animation.SplineBasedDecayKt;
import androidx.compose.foundation.FocusedBoundsObserverNode;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.relocation.BringIntoViewResponderNode;
import androidx.compose.ui.focus.FocusProperties;
import androidx.compose.ui.focus.FocusPropertiesModifierNode;
import androidx.compose.ui.focus.FocusTargetModifierNodeKt;
import androidx.compose.ui.input.key.KeyInputModifierNode;
import androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher;
import androidx.compose.ui.input.nestedscroll.NestedScrollNodeKt;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.ObserverModifierNode;
import androidx.compose.ui.node.ObserverModifierNodeKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Density;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005BM\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0007\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001e\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u001dH\u0016ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0018H\u0016¢\u0006\u0004\b \u0010\u001cJ\u001a\u0010!\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u001dH\u0016ø\u0001\u0000¢\u0006\u0004\b!\u0010\u001fJ\u000f\u0010\u001e\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001e\u0010\u001cR\u0017\u0010\u001e\u001a\u00020\"8\u0007¢\u0006\f\n\u0004\b\u0019\u0010#\u001a\u0004\b$\u0010%R\u0014\u0010$\u001a\u00020&8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010'\u001a\u00020\f8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010)R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b!\u0010*R\u0018\u0010!\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b$\u0010+R\u0014\u0010/\u001a\u00020,8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u00101\u001a\u0002008\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00105\u001a\u00020\b8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u0010-\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b/\u00106R\u0016\u00103\u001a\u00020\f8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b5\u0010)R\u0014\u0010:\u001a\u0002078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010>\u001a\u00020;8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010A\u001a\u00020?8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b:\u0010@R\u0016\u0010<\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b>\u0010B\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/foundation/gestures/ScrollableNode;", "Landroidx/compose/ui/node/DelegatingNode;", "Landroidx/compose/ui/node/ObserverModifierNode;", "Landroidx/compose/ui/node/CompositionLocalConsumerModifierNode;", "Landroidx/compose/ui/focus/FocusPropertiesModifierNode;", "Landroidx/compose/ui/input/key/KeyInputModifierNode;", "Landroidx/compose/foundation/gestures/ScrollableState;", "p0", "Landroidx/compose/foundation/gestures/Orientation;", "p1", "Landroidx/compose/foundation/OverscrollEffect;", "p2", "", "p3", "p4", "Landroidx/compose/foundation/gestures/FlingBehavior;", "p5", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "p6", "Landroidx/compose/foundation/gestures/BringIntoViewSpec;", "p7", "<init>", "(Landroidx/compose/foundation/gestures/ScrollableState;Landroidx/compose/foundation/gestures/Orientation;Landroidx/compose/foundation/OverscrollEffect;ZZLandroidx/compose/foundation/gestures/FlingBehavior;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/foundation/gestures/BringIntoViewSpec;)V", "Landroidx/compose/ui/focus/FocusProperties;", "", "IsEnabledMessage", "(Landroidx/compose/ui/focus/FocusProperties;)V", "n_", "()V", "Landroidx/compose/ui/input/key/KeyEvent;", "IsEnabledMessageCompanion", "(Landroid/view/KeyEvent;)Z", "j_", "FlutterError", "Landroidx/compose/foundation/gestures/ContentInViewNode;", "Landroidx/compose/foundation/gestures/ContentInViewNode;", "ColorUtils", "()Landroidx/compose/foundation/gestures/ContentInViewNode;", "Landroidx/compose/foundation/gestures/DefaultFlingBehavior;", "ColorUtilsCompanion", "Landroidx/compose/foundation/gestures/DefaultFlingBehavior;", "Z", "Landroidx/compose/foundation/gestures/FlingBehavior;", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "Landroidx/compose/foundation/gestures/ScrollableNestedScrollConnection;", "WakelockPlusApiCompanion", "Landroidx/compose/foundation/gestures/ScrollableNestedScrollConnection;", "ToggleMessageCompanion", "Landroidx/compose/ui/input/nestedscroll/NestedScrollDispatcher;", "Messages_gKt", "Landroidx/compose/ui/input/nestedscroll/NestedScrollDispatcher;", "WakelockPlusApi", "Landroidx/compose/foundation/gestures/Orientation;", "ToggleMessage", "Landroidx/compose/foundation/OverscrollEffect;", "Landroidx/compose/foundation/gestures/ModifierLocalScrollableContainerProvider;", "WakelockPlusApiCodec", "Landroidx/compose/foundation/gestures/ModifierLocalScrollableContainerProvider;", "WakelockPlusApiCompanioncodec2", "Landroidx/compose/foundation/gestures/ScrollableGesturesNode;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Landroidx/compose/foundation/gestures/ScrollableGesturesNode;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "Landroidx/compose/foundation/gestures/ScrollingLogic;", "Landroidx/compose/foundation/gestures/ScrollingLogic;", "ArtificialStackFrames", "Landroidx/compose/foundation/gestures/ScrollableState;"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class ScrollableNode extends DelegatingNode implements ObserverModifierNode, CompositionLocalConsumerModifierNode, FocusPropertiesModifierNode, KeyInputModifierNode {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    MutableInteractionSource FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    final DefaultFlingBehavior ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    FlingBehavior IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    final ContentInViewNode IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    boolean ColorUtilsCompanion;
    final NestedScrollDispatcher Messages_gKt;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    boolean WakelockPlusApi;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    OverscrollEffect WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    Orientation ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    final ModifierLocalScrollableContainerProvider WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    final ScrollableNestedScrollConnection ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    ScrollableState WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    final ScrollableGesturesNode WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    final ScrollingLogic ArtificialStackFrames;

    @Override // androidx.compose.ui.input.key.KeyInputModifierNode
    public final boolean FlutterError(KeyEvent p0) {
        return false;
    }

    public ScrollableNode(ScrollableState scrollableState, Orientation orientation, OverscrollEffect overscrollEffect, boolean z, boolean z2, FlingBehavior flingBehavior, MutableInteractionSource mutableInteractionSource, BringIntoViewSpec bringIntoViewSpec) {
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = scrollableState;
        this.ToggleMessage = orientation;
        this.WakelockPlusApiCompanion = overscrollEffect;
        this.ColorUtilsCompanion = z;
        this.WakelockPlusApi = z2;
        this.IsEnabledMessage = flingBehavior;
        this.FlutterError = mutableInteractionSource;
        NestedScrollDispatcher nestedScrollDispatcher = new NestedScrollDispatcher();
        this.Messages_gKt = nestedScrollDispatcher;
        DefaultFlingBehavior defaultFlingBehavior = new DefaultFlingBehavior(SplineBasedDecayKt.IsEnabledMessageCompanion(ScrollableKt.ToggleMessageCompanion), null, 2, null);
        this.ColorUtils = defaultFlingBehavior;
        ScrollableState scrollableState2 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        Orientation orientation2 = this.ToggleMessage;
        OverscrollEffect overscrollEffect2 = this.WakelockPlusApiCompanion;
        boolean z3 = this.WakelockPlusApi;
        FlingBehavior flingBehavior2 = this.IsEnabledMessage;
        ScrollingLogic scrollingLogic = new ScrollingLogic(scrollableState2, orientation2, overscrollEffect2, z3, flingBehavior2 == null ? defaultFlingBehavior : flingBehavior2, nestedScrollDispatcher);
        this.ArtificialStackFrames = scrollingLogic;
        ScrollableNestedScrollConnection scrollableNestedScrollConnection = new ScrollableNestedScrollConnection(scrollingLogic, this.ColorUtilsCompanion);
        this.ToggleMessageCompanion = scrollableNestedScrollConnection;
        ContentInViewNode contentInViewNode = (ContentInViewNode) ColorUtils(new ContentInViewNode(this.ToggleMessage, this.WakelockPlusApiCompanionExternalSyntheticLambda1, this.WakelockPlusApi, bringIntoViewSpec));
        this.IsEnabledMessageCompanion = contentInViewNode;
        this.WakelockPlusApiCompanioncodec2 = (ModifierLocalScrollableContainerProvider) ColorUtils(new ModifierLocalScrollableContainerProvider(this.ColorUtilsCompanion));
        ColorUtils(NestedScrollNodeKt.ColorUtilsCompanion(scrollableNestedScrollConnection, nestedScrollDispatcher));
        ColorUtils(FocusTargetModifierNodeKt.ColorUtilsCompanion());
        ColorUtils(new BringIntoViewResponderNode(contentInViewNode));
        ColorUtils(new FocusedBoundsObserverNode(new Function1<LayoutCoordinates, Unit>() { // from class: androidx.compose.foundation.gestures.ScrollableNode.1
            public final void ColorUtilsCompanion(LayoutCoordinates layoutCoordinates) {
                ScrollableNode.this.getIsEnabledMessageCompanion().ColorUtilsCompanion = layoutCoordinates;
            }

            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(LayoutCoordinates layoutCoordinates) {
                ColorUtilsCompanion(layoutCoordinates);
                return Unit.INSTANCE;
            }

            {
                super(1);
            }
        }));
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = (ScrollableGesturesNode) ColorUtils(new ScrollableGesturesNode(scrollingLogic, this.ToggleMessage, this.ColorUtilsCompanion, nestedScrollDispatcher, this.FlutterError));
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void n_() {
        IsEnabledMessageCompanion();
        ObserverModifierNodeKt.ColorUtils(this, new Function0<Unit>() { // from class: androidx.compose.foundation.gestures.ScrollableNode$onAttach$1
            public final void ColorUtils() {
                CompositionLocalConsumerModifierNodeKt.ColorUtils(this.IsEnabledMessageCompanion, CompositionLocalsKt.IsEnabledMessage());
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Unit invoke() {
                ColorUtils();
                return Unit.INSTANCE;
            }

            {
                super(0);
            }
        });
    }

    @Override // androidx.compose.ui.node.ObserverModifierNode
    public final void j_() {
        IsEnabledMessageCompanion();
    }

    private final void IsEnabledMessageCompanion() {
        Density density = (Density) CompositionLocalConsumerModifierNodeKt.ColorUtils(this, CompositionLocalsKt.IsEnabledMessage());
        this.ColorUtils.ColorUtils = SplineBasedDecayKt.IsEnabledMessageCompanion(density);
    }

    @Override // androidx.compose.ui.focus.FocusPropertiesModifierNode
    public final void IsEnabledMessage(FocusProperties p0) {
        p0.IsEnabledMessage(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // androidx.compose.ui.input.key.KeyInputModifierNode
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean IsEnabledMessageCompanion(android.view.KeyEvent r10) {
        /*
            r9 = this;
            boolean r0 = r9.ColorUtilsCompanion
            if (r0 == 0) goto L9a
            long r0 = androidx.compose.ui.input.key.KeyEvent_androidKt.ColorUtils(r10)
            androidx.compose.ui.input.key.Key$Companion r2 = androidx.compose.ui.input.key.Key.INSTANCE
            long r2 = androidx.compose.ui.input.key.Key.Companion.WakelockPlusApiCompanion()
            boolean r0 = androidx.compose.ui.input.key.Key.FlutterError(r0, r2)
            if (r0 != 0) goto L24
            long r0 = androidx.compose.ui.input.key.KeyEvent_androidKt.ColorUtils(r10)
            androidx.compose.ui.input.key.Key$Companion r2 = androidx.compose.ui.input.key.Key.INSTANCE
            long r2 = androidx.compose.ui.input.key.Key.Companion.WakelockPlusApiCompanioncodec2()
            boolean r0 = androidx.compose.ui.input.key.Key.FlutterError(r0, r2)
            if (r0 == 0) goto L9a
        L24:
            int r0 = androidx.compose.ui.input.key.KeyEvent_androidKt.IsEnabledMessageCompanion(r10)
            androidx.compose.ui.input.key.KeyEventType$Companion r1 = androidx.compose.ui.input.key.KeyEventType.INSTANCE
            int r1 = androidx.compose.ui.input.key.KeyEventType.Companion.ColorUtils()
            boolean r0 = androidx.compose.ui.input.key.KeyEventType.IsEnabledMessage(r0, r1)
            if (r0 == 0) goto L9a
            boolean r0 = androidx.compose.ui.input.key.KeyEvent_androidKt.IsEnabledMessage(r10)
            if (r0 != 0) goto L9a
            androidx.compose.foundation.gestures.ScrollingLogic r0 = r9.ArtificialStackFrames
            androidx.compose.foundation.gestures.Orientation r1 = r9.ToggleMessage
            androidx.compose.foundation.gestures.Orientation r2 = androidx.compose.foundation.gestures.Orientation.Vertical
            r3 = 0
            if (r1 != r2) goto L64
            androidx.compose.foundation.gestures.ContentInViewNode r1 = r9.IsEnabledMessageCompanion
            long r1 = r1.ToggleMessageCompanion
            int r1 = androidx.compose.ui.unit.IntSize.IsEnabledMessageCompanion(r1)
            long r4 = androidx.compose.ui.input.key.KeyEvent_androidKt.ColorUtils(r10)
            androidx.compose.ui.input.key.Key$Companion r10 = androidx.compose.ui.input.key.Key.INSTANCE
            long r6 = androidx.compose.ui.input.key.Key.Companion.WakelockPlusApiCompanioncodec2()
            boolean r10 = androidx.compose.ui.input.key.Key.FlutterError(r4, r6)
            if (r10 == 0) goto L5d
            float r10 = (float) r1
            goto L5f
        L5d:
            float r10 = (float) r1
            float r10 = -r10
        L5f:
            long r1 = androidx.compose.ui.geometry.OffsetKt.ColorUtils(r3, r10)
            goto L84
        L64:
            androidx.compose.foundation.gestures.ContentInViewNode r1 = r9.IsEnabledMessageCompanion
            long r1 = r1.ToggleMessageCompanion
            int r1 = androidx.compose.ui.unit.IntSize.ColorUtilsCompanion(r1)
            long r4 = androidx.compose.ui.input.key.KeyEvent_androidKt.ColorUtils(r10)
            androidx.compose.ui.input.key.Key$Companion r10 = androidx.compose.ui.input.key.Key.INSTANCE
            long r6 = androidx.compose.ui.input.key.Key.Companion.WakelockPlusApiCompanioncodec2()
            boolean r10 = androidx.compose.ui.input.key.Key.FlutterError(r4, r6)
            if (r10 == 0) goto L7e
            float r10 = (float) r1
            goto L80
        L7e:
            float r10 = (float) r1
            float r10 = -r10
        L80:
            long r1 = androidx.compose.ui.geometry.OffsetKt.ColorUtils(r10, r3)
        L84:
            kotlinx.coroutines.CoroutineScope r3 = r9.CoroutineDebuggingKt()
            r4 = 0
            r5 = 0
            androidx.compose.foundation.gestures.ScrollableNode$onKeyEvent$1$1 r10 = new androidx.compose.foundation.gestures.ScrollableNode$onKeyEvent$1$1
            r6 = 0
            r10.<init>(r0, r1, r6)
            r6 = r10
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
            r7 = 3
            r8 = 0
            kotlinx.coroutines.BuildersKt.ColorUtilsCompanion$default(r3, r4, r5, r6, r7, r8)
            r10 = 1
            goto L9b
        L9a:
            r10 = 0
        L9b:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.ScrollableNode.IsEnabledMessageCompanion(android.view.KeyEvent):boolean");
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final ContentInViewNode getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }
}
