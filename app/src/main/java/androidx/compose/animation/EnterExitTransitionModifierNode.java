package androidx.compose.animation;

import androidx.compose.animation.EnterExitTransitionModifierNode;
import androidx.compose.animation.core.AnimationVector2D;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.SpringSpec;
import androidx.compose.animation.core.Transition;
import androidx.compose.runtime.State;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntOffsetKt;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u008d\u0001\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u001e\u0010\b\u001a\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005R\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u001e\u0010\n\u001a\u001a\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005R\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u001e\u0010\u000b\u001a\u001a\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005R\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J&\u0010\u001b\u001a\u00020\u001a*\u00020\u00172\u0006\u0010\u0004\u001a\u00020\u00182\u0006\u0010\b\u001a\u00020\u0019H\u0016ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001cR\u0013\u0010 \u001a\u0004\u0018\u00010\u001d8G¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0018\u0010\"\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b\u001e\u0010!R\u0016\u0010\u001e\u001a\u00020\f8\u0007@\u0007X\u0087\f¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010%\u001a\u00020\u000e8\u0007@\u0007X\u0087\f¢\u0006\u0006\n\u0004\b\u001b\u0010$R\u0016\u0010\u001b\u001a\u00020\u00108\u0006@\u0007X\u0087\f¢\u0006\u0006\n\u0004\b%\u0010&R\u0019\u0010)\u001a\u00020\u00198\u0002@CX\u0083\fø\u0001\u0001¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010'\u001a\u00020*8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0019\u0010+\u001a\u00020\u00068\u0002@\u0002X\u0083\u000eø\u0001\u0001¢\u0006\u0006\n\u0004\b-\u0010(R.\u0010/\u001a\u001a\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005R\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0007X\u0087\f¢\u0006\u0006\n\u0004\b \u0010.R.\u00100\u001a\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005R\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0007X\u0087\f¢\u0006\u0006\n\u0004\b/\u0010.R1\u00107\u001a\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000302\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060301¢\u0006\u0002\b48\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b5\u00106R.\u0010-\u001a\u001a\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005R\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0007X\u0087\f¢\u0006\u0006\n\u0004\b)\u0010.R1\u00109\u001a\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000302\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0301¢\u0006\u0002\b48\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b8\u00106R\u001c\u00105\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0007X\u0087\f¢\u0006\u0006\n\u0004\b0\u0010:\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!"}, d2 = {"Landroidx/compose/animation/EnterExitTransitionModifierNode;", "Landroidx/compose/animation/LayoutModifierNodeWithPassThroughIntrinsics;", "Landroidx/compose/animation/core/Transition;", "Landroidx/compose/animation/EnterExitState;", "p0", "Landroidx/compose/animation/core/Transition$DeferredAnimation;", "Landroidx/compose/ui/unit/IntSize;", "Landroidx/compose/animation/core/AnimationVector2D;", "p1", "Landroidx/compose/ui/unit/IntOffset;", "p2", "p3", "Landroidx/compose/animation/EnterTransition;", "p4", "Landroidx/compose/animation/ExitTransition;", "p5", "Landroidx/compose/animation/GraphicsLayerBlockForEnterExit;", "p6", "<init>", "(Landroidx/compose/animation/core/Transition;Landroidx/compose/animation/core/Transition$DeferredAnimation;Landroidx/compose/animation/core/Transition$DeferredAnimation;Landroidx/compose/animation/core/Transition$DeferredAnimation;Landroidx/compose/animation/EnterTransition;Landroidx/compose/animation/ExitTransition;Landroidx/compose/animation/GraphicsLayerBlockForEnterExit;)V", "", "n_", "()V", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/Measurable;", "Landroidx/compose/ui/unit/Constraints;", "Landroidx/compose/ui/layout/MeasureResult;", "IsEnabledMessage", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/Alignment;", "IsEnabledMessageCompanion", "()Landroidx/compose/ui/Alignment;", "ColorUtilsCompanion", "Landroidx/compose/ui/Alignment;", "FlutterError", "Landroidx/compose/animation/EnterTransition;", "Landroidx/compose/animation/ExitTransition;", "ColorUtils", "Landroidx/compose/animation/GraphicsLayerBlockForEnterExit;", "WakelockPlusApiCompanion", "J", "ToggleMessageCompanion", "", "Messages_gKt", "Z", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Landroidx/compose/animation/core/Transition$DeferredAnimation;", "ToggleMessage", "WakelockPlusApi", "Lkotlin/Function1;", "Landroidx/compose/animation/core/Transition$Segment;", "Landroidx/compose/animation/core/FiniteAnimationSpec;", "Lkotlin/ExtensionFunctionType;", "WakelockPlusApiCodec", "Lkotlin/jvm/functions/Function1;", "WakelockPlusApiCompanioncodec2", "ArtificialStackFrames", "WakelockPlusApiCompanionExternalSyntheticLambda0", "Landroidx/compose/animation/core/Transition;"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class EnterExitTransitionModifierNode extends LayoutModifierNodeWithPassThroughIntrinsics {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    GraphicsLayerBlockForEnterExit IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    Transition<EnterExitState>.DeferredAnimation<IntOffset, AnimationVector2D> ToggleMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    EnterTransition IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    ExitTransition ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public Alignment FlutterError;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private boolean WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    Transition<EnterExitState>.DeferredAnimation<IntSize, AnimationVector2D> WakelockPlusApi;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    Transition<EnterExitState>.DeferredAnimation<IntOffset, AnimationVector2D> WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    Transition<EnterExitState> WakelockPlusApiCodec;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private long Messages_gKt = AnimationModifierKt.ColorUtilsCompanion();

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private long ToggleMessageCompanion = ConstraintsKt.IsEnabledMessage(0, 0, 15);

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private final Function1<Transition.Segment<EnterExitState>, FiniteAnimationSpec<IntSize>> WakelockPlusApiCompanioncodec2 = new Function1<Transition.Segment<EnterExitState>, FiniteAnimationSpec<IntSize>>() { // from class: androidx.compose.animation.EnterExitTransitionModifierNode$sizeTransitionSpec$1
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
        public final FiniteAnimationSpec<IntSize> invoke(Transition.Segment<EnterExitState> segment) {
            SpringSpec springSpecColorUtils = null;
            if (segment.IsEnabledMessage(EnterExitState.PreEnter, EnterExitState.Visible)) {
                ChangeSize isEnabledMessageCompanion = this.ColorUtils.IsEnabledMessageCompanion.getIsEnabledMessage().getIsEnabledMessageCompanion();
                if (isEnabledMessageCompanion != null) {
                    springSpecColorUtils = isEnabledMessageCompanion.ColorUtils();
                }
            } else if (segment.IsEnabledMessage(EnterExitState.Visible, EnterExitState.PostExit)) {
                ChangeSize isEnabledMessageCompanion2 = this.ColorUtils.ColorUtils.getIsEnabledMessage().getIsEnabledMessageCompanion();
                if (isEnabledMessageCompanion2 != null) {
                    springSpecColorUtils = isEnabledMessageCompanion2.ColorUtils();
                }
            } else {
                springSpecColorUtils = EnterExitTransitionKt.IsEnabledMessageCompanion;
            }
            return springSpecColorUtils == null ? EnterExitTransitionKt.IsEnabledMessageCompanion : springSpecColorUtils;
        }

        {
            super(1);
        }
    };

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private final Function1<Transition.Segment<EnterExitState>, FiniteAnimationSpec<IntOffset>> WakelockPlusApiCompanionExternalSyntheticLambda0 = new Function1<Transition.Segment<EnterExitState>, FiniteAnimationSpec<IntOffset>>() { // from class: androidx.compose.animation.EnterExitTransitionModifierNode$slideSpec$1
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
        public final FiniteAnimationSpec<IntOffset> invoke(Transition.Segment<EnterExitState> segment) {
            FiniteAnimationSpec<IntOffset> finiteAnimationSpecIsEnabledMessage;
            FiniteAnimationSpec<IntOffset> finiteAnimationSpecIsEnabledMessage2;
            if (segment.IsEnabledMessage(EnterExitState.PreEnter, EnterExitState.Visible)) {
                Slide messages_gKt = this.IsEnabledMessage.IsEnabledMessageCompanion.getIsEnabledMessage().getMessages_gKt();
                return (messages_gKt == null || (finiteAnimationSpecIsEnabledMessage2 = messages_gKt.IsEnabledMessage()) == null) ? EnterExitTransitionKt.IsEnabledMessage : finiteAnimationSpecIsEnabledMessage2;
            }
            if (segment.IsEnabledMessage(EnterExitState.Visible, EnterExitState.PostExit)) {
                Slide messages_gKt2 = this.IsEnabledMessage.ColorUtils.getIsEnabledMessage().getMessages_gKt();
                return (messages_gKt2 == null || (finiteAnimationSpecIsEnabledMessage = messages_gKt2.IsEnabledMessage()) == null) ? EnterExitTransitionKt.IsEnabledMessage : finiteAnimationSpecIsEnabledMessage;
            }
            return EnterExitTransitionKt.IsEnabledMessage;
        }

        {
            super(1);
        }
    };

    public EnterExitTransitionModifierNode(Transition<EnterExitState> transition, Transition<EnterExitState>.DeferredAnimation<IntSize, AnimationVector2D> deferredAnimation, Transition<EnterExitState>.DeferredAnimation<IntOffset, AnimationVector2D> deferredAnimation2, Transition<EnterExitState>.DeferredAnimation<IntOffset, AnimationVector2D> deferredAnimation3, EnterTransition enterTransition, ExitTransition exitTransition, GraphicsLayerBlockForEnterExit graphicsLayerBlockForEnterExit) {
        this.WakelockPlusApiCodec = transition;
        this.WakelockPlusApi = deferredAnimation;
        this.ToggleMessage = deferredAnimation2;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = deferredAnimation3;
        this.IsEnabledMessageCompanion = enterTransition;
        this.ColorUtils = exitTransition;
        this.IsEnabledMessage = graphicsLayerBlockForEnterExit;
    }

    public final Alignment IsEnabledMessageCompanion() {
        Alignment isEnabledMessageCompanion;
        if (this.WakelockPlusApiCodec.ColorUtils().IsEnabledMessage(EnterExitState.PreEnter, EnterExitState.Visible)) {
            ChangeSize isEnabledMessageCompanion2 = this.IsEnabledMessageCompanion.getIsEnabledMessage().getIsEnabledMessageCompanion();
            if (isEnabledMessageCompanion2 == null || (isEnabledMessageCompanion = isEnabledMessageCompanion2.getIsEnabledMessageCompanion()) == null) {
                ChangeSize isEnabledMessageCompanion3 = this.ColorUtils.getIsEnabledMessage().getIsEnabledMessageCompanion();
                if (isEnabledMessageCompanion3 != null) {
                    return isEnabledMessageCompanion3.getIsEnabledMessageCompanion();
                }
                return null;
            }
        } else {
            ChangeSize isEnabledMessageCompanion4 = this.ColorUtils.getIsEnabledMessage().getIsEnabledMessageCompanion();
            if (isEnabledMessageCompanion4 == null || (isEnabledMessageCompanion = isEnabledMessageCompanion4.getIsEnabledMessageCompanion()) == null) {
                ChangeSize isEnabledMessageCompanion5 = this.IsEnabledMessageCompanion.getIsEnabledMessage().getIsEnabledMessageCompanion();
                if (isEnabledMessageCompanion5 != null) {
                    return isEnabledMessageCompanion5.getIsEnabledMessageCompanion();
                }
                return null;
            }
        }
        return isEnabledMessageCompanion;
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void n_() {
        super.n_();
        this.WakelockPlusApiCompanion = false;
        this.Messages_gKt = AnimationModifierKt.ColorUtilsCompanion();
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final MeasureResult IsEnabledMessage(MeasureScope measureScope, Measurable measurable, long j) {
        long jFlutterError;
        long jFlutterError2;
        long jFlutterError3;
        State<IntOffset> stateColorUtilsCompanion;
        State<IntOffset> stateColorUtilsCompanion2;
        if (this.WakelockPlusApiCodec.ArtificialStackFrames.ColorUtilsCompanion() == this.WakelockPlusApiCodec.IsEnabledMessageCompanion()) {
            this.FlutterError = null;
        } else if (this.FlutterError == null) {
            Alignment alignmentIsEnabledMessageCompanion = IsEnabledMessageCompanion();
            if (alignmentIsEnabledMessageCompanion == null) {
                Alignment.Companion companion = Alignment.INSTANCE;
                alignmentIsEnabledMessageCompanion = Alignment.Companion.WakelockPlusApiCompanionExternalSyntheticLambda0();
            }
            this.FlutterError = alignmentIsEnabledMessageCompanion;
        }
        if (measureScope.q_()) {
            final Placeable placeableColorUtilsCompanion = measurable.ColorUtilsCompanion(j);
            long jFlutterError4 = IntSizeKt.FlutterError(placeableColorUtilsCompanion.Messages_gKt, placeableColorUtilsCompanion.IsEnabledMessage);
            this.Messages_gKt = jFlutterError4;
            this.WakelockPlusApiCompanion = true;
            this.ToggleMessageCompanion = j;
            return measureScope.IsEnabledMessage(IntSize.ColorUtilsCompanion(jFlutterError4), IntSize.IsEnabledMessageCompanion(jFlutterError4), MapsKt.emptyMap(), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.animation.EnterExitTransitionModifierNode$measure$1
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                    IsEnabledMessage(placementScope);
                    return Unit.INSTANCE;
                }

                public final void IsEnabledMessage(Placeable.PlacementScope placementScope) {
                    Placeable.PlacementScope.IsEnabledMessage(placeableColorUtilsCompanion, 0, 0, 0.0f);
                }

                {
                    super(1);
                }
            });
        }
        final Function1<GraphicsLayerScope, Unit> function1ColorUtils = this.IsEnabledMessage.ColorUtils();
        final Placeable placeableColorUtilsCompanion2 = measurable.ColorUtilsCompanion(j);
        long jFlutterError5 = IntSizeKt.FlutterError(placeableColorUtilsCompanion2.Messages_gKt, placeableColorUtilsCompanion2.IsEnabledMessage);
        final long j2 = AnimationModifierKt.FlutterError(this.Messages_gKt) ? this.Messages_gKt : jFlutterError5;
        Transition<EnterExitState>.DeferredAnimation<IntSize, AnimationVector2D> deferredAnimation = this.WakelockPlusApi;
        State<IntSize> stateColorUtilsCompanion3 = deferredAnimation != null ? deferredAnimation.ColorUtilsCompanion(this.WakelockPlusApiCompanioncodec2, new Function1<EnterExitState, IntSize>() { // from class: androidx.compose.animation.EnterExitTransitionModifierNode$measure$animSize$1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ IntSize invoke(EnterExitState enterExitState) {
                return IntSize.IsEnabledMessage(IsEnabledMessageCompanion(enterExitState));
            }

            public final long IsEnabledMessageCompanion(EnterExitState enterExitState) {
                Function1<IntSize, IntSize> function1ColorUtilsCompanion;
                Function1<IntSize, IntSize> function1ColorUtilsCompanion2;
                EnterExitTransitionModifierNode enterExitTransitionModifierNode = this.ColorUtils;
                long j3 = j2;
                int i = EnterExitTransitionModifierNode.WhenMappings.$EnumSwitchMapping$0[enterExitState.ordinal()];
                if (i == 1) {
                    return j3;
                }
                if (i == 2) {
                    ChangeSize isEnabledMessageCompanion = enterExitTransitionModifierNode.IsEnabledMessageCompanion.getIsEnabledMessage().getIsEnabledMessageCompanion();
                    return (isEnabledMessageCompanion == null || (function1ColorUtilsCompanion = isEnabledMessageCompanion.ColorUtilsCompanion()) == null) ? j3 : function1ColorUtilsCompanion.invoke(IntSize.IsEnabledMessage(j3)).ColorUtils;
                }
                if (i == 3) {
                    ChangeSize isEnabledMessageCompanion2 = enterExitTransitionModifierNode.ColorUtils.getIsEnabledMessage().getIsEnabledMessageCompanion();
                    return (isEnabledMessageCompanion2 == null || (function1ColorUtilsCompanion2 = isEnabledMessageCompanion2.ColorUtilsCompanion()) == null) ? j3 : function1ColorUtilsCompanion2.invoke(IntSize.IsEnabledMessage(j3)).ColorUtils;
                }
                throw new NoWhenBranchMatchedException();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        }) : null;
        if (stateColorUtilsCompanion3 != null) {
            jFlutterError5 = stateColorUtilsCompanion3.getIsEnabledMessage().ColorUtils;
        }
        long jFlutterError6 = ConstraintsKt.FlutterError(j, jFlutterError5);
        Transition<EnterExitState>.DeferredAnimation<IntOffset, AnimationVector2D> deferredAnimation2 = this.ToggleMessage;
        if (deferredAnimation2 == null || (stateColorUtilsCompanion2 = deferredAnimation2.ColorUtilsCompanion(new Function1<Transition.Segment<EnterExitState>, FiniteAnimationSpec<IntOffset>>() { // from class: androidx.compose.animation.EnterExitTransitionModifierNode$measure$offsetDelta$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
            public final FiniteAnimationSpec<IntOffset> invoke(Transition.Segment<EnterExitState> segment) {
                return EnterExitTransitionKt.IsEnabledMessage;
            }
        }, new Function1<EnterExitState, IntOffset>() { // from class: androidx.compose.animation.EnterExitTransitionModifierNode$measure$offsetDelta$2
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ IntOffset invoke(EnterExitState enterExitState) {
                return IntOffset.IsEnabledMessage(ColorUtils(enterExitState));
            }

            public final long ColorUtils(EnterExitState enterExitState) {
                EnterExitTransitionModifierNode enterExitTransitionModifierNode = this.IsEnabledMessage;
                long j3 = j2;
                if (enterExitTransitionModifierNode.FlutterError == null) {
                    IntOffset.Companion companion2 = IntOffset.INSTANCE;
                    return IntOffset.Companion.FlutterError();
                }
                if (enterExitTransitionModifierNode.IsEnabledMessageCompanion() == null) {
                    IntOffset.Companion companion3 = IntOffset.INSTANCE;
                    return IntOffset.Companion.FlutterError();
                }
                if (Intrinsics.areEqual(enterExitTransitionModifierNode.FlutterError, enterExitTransitionModifierNode.IsEnabledMessageCompanion())) {
                    IntOffset.Companion companion4 = IntOffset.INSTANCE;
                    return IntOffset.Companion.FlutterError();
                }
                int i = EnterExitTransitionModifierNode.WhenMappings.$EnumSwitchMapping$0[enterExitState.ordinal()];
                if (i == 1) {
                    IntOffset.Companion companion5 = IntOffset.INSTANCE;
                    return IntOffset.Companion.FlutterError();
                }
                if (i == 2) {
                    IntOffset.Companion companion6 = IntOffset.INSTANCE;
                    return IntOffset.Companion.FlutterError();
                }
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                ChangeSize isEnabledMessageCompanion = enterExitTransitionModifierNode.ColorUtils.getIsEnabledMessage().getIsEnabledMessageCompanion();
                if (isEnabledMessageCompanion != null) {
                    long j4 = isEnabledMessageCompanion.ColorUtilsCompanion().invoke(IntSize.IsEnabledMessage(j3)).ColorUtils;
                    Alignment alignmentIsEnabledMessageCompanion2 = enterExitTransitionModifierNode.IsEnabledMessageCompanion();
                    Intrinsics.checkNotNull(alignmentIsEnabledMessageCompanion2);
                    long jFlutterError7 = alignmentIsEnabledMessageCompanion2.FlutterError(j3, j4, LayoutDirection.Ltr);
                    Alignment alignment = enterExitTransitionModifierNode.FlutterError;
                    Intrinsics.checkNotNull(alignment);
                    long jFlutterError8 = alignment.FlutterError(j3, j4, LayoutDirection.Ltr);
                    return IntOffsetKt.ColorUtilsCompanion(IntOffset.ColorUtilsCompanion(jFlutterError7) - IntOffset.ColorUtilsCompanion(jFlutterError8), IntOffset.ToggleMessageCompanion(jFlutterError7) - IntOffset.ToggleMessageCompanion(jFlutterError8));
                }
                IntOffset.Companion companion7 = IntOffset.INSTANCE;
                return IntOffset.Companion.FlutterError();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        })) == null) {
            IntOffset.Companion companion2 = IntOffset.INSTANCE;
            jFlutterError = IntOffset.Companion.FlutterError();
        } else {
            jFlutterError = stateColorUtilsCompanion2.getIsEnabledMessage().ColorUtilsCompanion;
        }
        final long j3 = jFlutterError;
        Transition<EnterExitState>.DeferredAnimation<IntOffset, AnimationVector2D> deferredAnimation3 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        if (deferredAnimation3 == null || (stateColorUtilsCompanion = deferredAnimation3.ColorUtilsCompanion(this.WakelockPlusApiCompanionExternalSyntheticLambda0, new Function1<EnterExitState, IntOffset>() { // from class: androidx.compose.animation.EnterExitTransitionModifierNode$measure$slideOffset$1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ IntOffset invoke(EnterExitState enterExitState) {
                return IntOffset.IsEnabledMessage(IsEnabledMessageCompanion(enterExitState));
            }

            public final long IsEnabledMessageCompanion(EnterExitState enterExitState) {
                long jFlutterError7;
                long jFlutterError8;
                Function1<IntSize, IntOffset> function1FlutterError;
                Function1<IntSize, IntOffset> function1FlutterError2;
                EnterExitTransitionModifierNode enterExitTransitionModifierNode = this.ColorUtils;
                long j4 = j2;
                Slide messages_gKt = enterExitTransitionModifierNode.IsEnabledMessageCompanion.getIsEnabledMessage().getMessages_gKt();
                if (messages_gKt != null && (function1FlutterError2 = messages_gKt.FlutterError()) != null) {
                    jFlutterError7 = function1FlutterError2.invoke(IntSize.IsEnabledMessage(j4)).ColorUtilsCompanion;
                } else {
                    IntOffset.Companion companion3 = IntOffset.INSTANCE;
                    jFlutterError7 = IntOffset.Companion.FlutterError();
                }
                Slide messages_gKt2 = enterExitTransitionModifierNode.ColorUtils.getIsEnabledMessage().getMessages_gKt();
                if (messages_gKt2 == null || (function1FlutterError = messages_gKt2.FlutterError()) == null) {
                    IntOffset.Companion companion4 = IntOffset.INSTANCE;
                    jFlutterError8 = IntOffset.Companion.FlutterError();
                } else {
                    jFlutterError8 = function1FlutterError.invoke(IntSize.IsEnabledMessage(j4)).ColorUtilsCompanion;
                }
                int i = EnterExitTransitionModifierNode.WhenMappings.$EnumSwitchMapping$0[enterExitState.ordinal()];
                if (i == 1) {
                    IntOffset.Companion companion5 = IntOffset.INSTANCE;
                    return IntOffset.Companion.FlutterError();
                }
                if (i == 2) {
                    return jFlutterError7;
                }
                if (i == 3) {
                    return jFlutterError8;
                }
                throw new NoWhenBranchMatchedException();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        })) == null) {
            IntOffset.Companion companion3 = IntOffset.INSTANCE;
            jFlutterError2 = IntOffset.Companion.FlutterError();
        } else {
            jFlutterError2 = stateColorUtilsCompanion.getIsEnabledMessage().ColorUtilsCompanion;
        }
        Alignment alignment = this.FlutterError;
        if (alignment != null) {
            jFlutterError3 = alignment.FlutterError(j2, jFlutterError6, LayoutDirection.Ltr);
        } else {
            IntOffset.Companion companion4 = IntOffset.INSTANCE;
            jFlutterError3 = IntOffset.Companion.FlutterError();
        }
        final long jColorUtilsCompanion = IntOffsetKt.ColorUtilsCompanion(IntOffset.ColorUtilsCompanion(jFlutterError3) + IntOffset.ColorUtilsCompanion(jFlutterError2), IntOffset.ToggleMessageCompanion(jFlutterError3) + IntOffset.ToggleMessageCompanion(jFlutterError2));
        return measureScope.IsEnabledMessage(IntSize.ColorUtilsCompanion(jFlutterError6), IntSize.IsEnabledMessageCompanion(jFlutterError6), MapsKt.emptyMap(), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.animation.EnterExitTransitionModifierNode$measure$2
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                ColorUtils(placementScope);
                return Unit.INSTANCE;
            }

            public final void ColorUtils(Placeable.PlacementScope placementScope) {
                Placeable placeable = placeableColorUtilsCompanion2;
                int iColorUtilsCompanion = IntOffset.ColorUtilsCompanion(jColorUtilsCompanion);
                int iColorUtilsCompanion2 = IntOffset.ColorUtilsCompanion(j3);
                int iToggleMessageCompanion = IntOffset.ToggleMessageCompanion(jColorUtilsCompanion);
                Placeable.PlacementScope.ColorUtils(placeable, iColorUtilsCompanion2 + iColorUtilsCompanion, IntOffset.ToggleMessageCompanion(j3) + iToggleMessageCompanion, 0.0f, function1ColorUtils);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }
        });
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[EnterExitState.values().length];
            try {
                iArr[EnterExitState.Visible.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnterExitState.PreEnter.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnterExitState.PostExit.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }
}
