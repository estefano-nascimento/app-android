package androidx.compose.animation;

import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.AnimationVector2D;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.Transition;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.ParentDataModifier;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010%\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002:\u0002UVB%\b\u0000\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\"\u00105\u001a\u0002062\u0006\u00107\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\fH\u0002ø\u0001\u0000¢\u0006\u0004\b8\u00109J\u0017\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020=H\u0001¢\u0006\u0004\b>\u0010?JK\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u0002002\f\u0010C\u001a\b\u0012\u0004\u0012\u0002060D2!\u0010E\u001a\u001d\u0012\u0013\u0012\u00110G¢\u0006\f\bH\u0012\b\bI\u0012\u0004\b\b(J\u0012\u0004\u0012\u00020G0FH\u0016ø\u0001\u0000¢\u0006\u0004\bK\u0010LJK\u0010M\u001a\u00020N2\u0006\u0010B\u001a\u0002002\f\u0010C\u001a\b\u0012\u0004\u0012\u0002060D2!\u0010O\u001a\u001d\u0012\u0013\u0012\u00110G¢\u0006\f\bH\u0012\b\bI\u0012\u0004\b\b(J\u0012\u0004\u0012\u00020G0FH\u0016ø\u0001\u0000¢\u0006\u0004\bP\u0010QJ\u0017\u0010R\u001a\u00020=*\u00020=2\b\u0010S\u001a\u0004\u0018\u00010TH\u0096\u0004R\"\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u0006X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\f8BX\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00028\u00008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0007\u001a\u00020\bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR1\u0010 \u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\f8@@@X\u0080\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b!\u0010\u0017\"\u0004\b\"\u0010#R&\u0010&\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0'X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0014\u0010*\u001a\u00028\u00008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b+\u0010\u001aR\u001a\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0018\u0010.\u001a\u00020/*\u0002008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b1\u00102R\u0018\u00103\u001a\u00020/*\u0002008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b4\u00102\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006W²\u0006\u0010\u0010X\u001a\u00020/\"\u0004\b\u0000\u0010\u0001X\u008a\u008e\u0002"}, d2 = {"Landroidx/compose/animation/AnimatedContentTransitionScopeImpl;", "S", "Landroidx/compose/animation/AnimatedContentTransitionScope;", "transition", "Landroidx/compose/animation/core/Transition;", "contentAlignment", "Landroidx/compose/ui/Alignment;", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "(Landroidx/compose/animation/core/Transition;Landroidx/compose/ui/Alignment;Landroidx/compose/ui/unit/LayoutDirection;)V", "animatedSize", "Landroidx/compose/runtime/State;", "Landroidx/compose/ui/unit/IntSize;", "getAnimatedSize$animation_release", "()Landroidx/compose/runtime/State;", "setAnimatedSize$animation_release", "(Landroidx/compose/runtime/State;)V", "getContentAlignment", "()Landroidx/compose/ui/Alignment;", "setContentAlignment", "(Landroidx/compose/ui/Alignment;)V", "currentSize", "getCurrentSize-YbymL2g", "()J", "initialState", "getInitialState", "()Ljava/lang/Object;", "getLayoutDirection$animation_release", "()Landroidx/compose/ui/unit/LayoutDirection;", "setLayoutDirection$animation_release", "(Landroidx/compose/ui/unit/LayoutDirection;)V", "<set-?>", "measuredSize", "getMeasuredSize-YbymL2g$animation_release", "setMeasuredSize-ozmzZPI$animation_release", "(J)V", "measuredSize$delegate", "Landroidx/compose/runtime/MutableState;", "targetSizeMap", "", "getTargetSizeMap$animation_release", "()Ljava/util/Map;", "targetState", "getTargetState", "getTransition$animation_release", "()Landroidx/compose/animation/core/Transition;", "isLeft", "", "Landroidx/compose/animation/AnimatedContentTransitionScope$SlideDirection;", "isLeft-gWo6LJ4", "(I)Z", "isRight", "isRight-gWo6LJ4", "calculateOffset", "Landroidx/compose/ui/unit/IntOffset;", "fullSize", "calculateOffset-emnUabE", "(JJ)J", "createSizeAnimationModifier", "Landroidx/compose/ui/Modifier;", "contentTransform", "Landroidx/compose/animation/ContentTransform;", "createSizeAnimationModifier$animation_release", "(Landroidx/compose/animation/ContentTransform;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/Modifier;", "slideIntoContainer", "Landroidx/compose/animation/EnterTransition;", "towards", "animationSpec", "Landroidx/compose/animation/core/FiniteAnimationSpec;", "initialOffset", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "offsetForFullSlide", "slideIntoContainer-mOhB8PU", "(ILandroidx/compose/animation/core/FiniteAnimationSpec;Lkotlin/jvm/functions/Function1;)Landroidx/compose/animation/EnterTransition;", "slideOutOfContainer", "Landroidx/compose/animation/ExitTransition;", "targetOffset", "slideOutOfContainer-mOhB8PU", "(ILandroidx/compose/animation/core/FiniteAnimationSpec;Lkotlin/jvm/functions/Function1;)Landroidx/compose/animation/ExitTransition;", "using", "sizeTransform", "Landroidx/compose/animation/SizeTransform;", "ChildData", "SizeModifier", "animation_release", "shouldAnimateSize"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AnimatedContentTransitionScopeImpl<S> implements AnimatedContentTransitionScope<S> {
    LayoutDirection ColorUtils;
    final MutableState ColorUtilsCompanion;
    Alignment FlutterError;
    State<IntSize> IsEnabledMessage;
    final Map<S, State<IntSize>> IsEnabledMessageCompanion;
    final Transition<S> WakelockPlusApi;

    public AnimatedContentTransitionScopeImpl(Transition<S> transition, Alignment alignment, LayoutDirection layoutDirection) {
        this.WakelockPlusApi = transition;
        this.FlutterError = alignment;
        this.ColorUtils = layoutDirection;
        IntSize.Companion companion = IntSize.INSTANCE;
        this.ColorUtilsCompanion = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(IntSize.IsEnabledMessage(IntSize.Companion.IsEnabledMessage()), null, 2, null);
        this.IsEnabledMessageCompanion = new LinkedHashMap();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ long ColorUtilsCompanion(AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl) {
        State<IntSize> state = animatedContentTransitionScopeImpl.IsEnabledMessage;
        if (state != null) {
            return state.getIsEnabledMessage().ColorUtils;
        }
        return ((IntSize) animatedContentTransitionScopeImpl.ColorUtilsCompanion.getIsEnabledMessage()).ColorUtils;
    }

    @Override // androidx.compose.animation.core.Transition.Segment
    public final S IsEnabledMessageCompanion() {
        return this.WakelockPlusApi.ColorUtils().IsEnabledMessageCompanion();
    }

    @Override // androidx.compose.animation.core.Transition.Segment
    public final S ColorUtils() {
        return this.WakelockPlusApi.ColorUtils().ColorUtils();
    }

    static final boolean FlutterError(MutableState<Boolean> mutableState) {
        return mutableState.getIsEnabledMessage().booleanValue();
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0080\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0007\u001a\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0010\u001a\u00020\u0006*\u00020\u000f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0010\u001a\u00020\u00028\u0007@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u0010\u0010\u0012"}, d2 = {"Landroidx/compose/animation/AnimatedContentTransitionScopeImpl$ChildData;", "Landroidx/compose/ui/layout/ParentDataModifier;", "", "p0", "<init>", "(Z)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Landroidx/compose/ui/unit/Density;", "IsEnabledMessage", "()Ljava/lang/Object;", "Z"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class ChildData implements ParentDataModifier {
        boolean IsEnabledMessage;

        @Override // androidx.compose.ui.layout.ParentDataModifier
        public final Object IsEnabledMessage() {
            return this;
        }

        public ChildData(boolean z) {
            this.IsEnabledMessage = z;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("ChildData(IsEnabledMessage=");
            sb.append(this.IsEnabledMessage);
            sb.append(')');
            return sb.toString();
        }

        @Override // androidx.compose.ui.Modifier
        public final /* synthetic */ Modifier FlutterError(Modifier modifier) {
            return Modifier.CC.FlutterError(this, modifier);
        }

        public final int hashCode() {
            return UByte$$ExternalSyntheticBackport0.m(this.IsEnabledMessage);
        }

        @Override // androidx.compose.ui.Modifier
        public final /* synthetic */ Object ColorUtils(Object obj, Function2 function2) {
            return Modifier.Element.CC.IsEnabledMessageCompanion(this, obj, function2);
        }

        public final boolean equals(Object p0) {
            if (this == p0) {
                return true;
            }
            return (p0 instanceof ChildData) && this.IsEnabledMessage == ((ChildData) p0).IsEnabledMessage;
        }

        @Override // androidx.compose.ui.Modifier
        public final /* synthetic */ boolean IsEnabledMessageCompanion(Function1 function1) {
            return Modifier.Element.CC.IsEnabledMessageCompanion(this, function1);
        }
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0082\u0004\u0018\u00002\u00020\u0001B5\u0012\u001c\u0010\u0006\u001a\u0018\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002R\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u000e\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\u0010\u001a\u00020\u000f*\u00020\f2\u0006\u0010\u0006\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u000eH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011R'\u0010\u0014\u001a\u0018\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002R\b\u0012\u0004\u0012\u00028\u00000\u00058\u0006¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001f\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00078\u0007¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/animation/AnimatedContentTransitionScopeImpl$SizeModifier;", "Landroidx/compose/animation/LayoutModifierWithPassThroughIntrinsics;", "Landroidx/compose/animation/core/Transition$DeferredAnimation;", "Landroidx/compose/ui/unit/IntSize;", "Landroidx/compose/animation/core/AnimationVector2D;", "Landroidx/compose/animation/core/Transition;", "p0", "Landroidx/compose/runtime/State;", "Landroidx/compose/animation/SizeTransform;", "p1", "<init>", "(Landroidx/compose/animation/AnimatedContentTransitionScopeImpl;Landroidx/compose/animation/core/Transition$DeferredAnimation;Landroidx/compose/runtime/State;)V", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/Measurable;", "Landroidx/compose/ui/unit/Constraints;", "Landroidx/compose/ui/layout/MeasureResult;", "ColorUtilsCompanion", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "IsEnabledMessageCompanion", "Landroidx/compose/animation/core/Transition$DeferredAnimation;", "FlutterError", "Landroidx/compose/runtime/State;", "IsEnabledMessage", "()Landroidx/compose/runtime/State;", "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
    final class SizeModifier extends LayoutModifierWithPassThroughIntrinsics {

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final State<SizeTransform> ColorUtils;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final Transition<S>.DeferredAnimation<IntSize, AnimationVector2D> FlutterError;

        /* JADX WARN: Multi-variable type inference failed */
        public SizeModifier(Transition<S>.DeferredAnimation<IntSize, AnimationVector2D> deferredAnimation, State<? extends SizeTransform> state) {
            this.FlutterError = deferredAnimation;
            this.ColorUtils = state;
        }

        @Override // androidx.compose.ui.layout.LayoutModifier
        public final MeasureResult ColorUtilsCompanion(MeasureScope measureScope, Measurable measurable, long j) {
            final Placeable placeableColorUtilsCompanion = measurable.ColorUtilsCompanion(j);
            Transition<S>.DeferredAnimation<IntSize, AnimationVector2D> deferredAnimation = this.FlutterError;
            final AnimatedContentTransitionScopeImpl<S> animatedContentTransitionScopeImpl = AnimatedContentTransitionScopeImpl.this;
            Function1<Transition.Segment<S>, FiniteAnimationSpec<IntSize>> function1 = new Function1<Transition.Segment<S>, FiniteAnimationSpec<IntSize>>() { // from class: androidx.compose.animation.AnimatedContentTransitionScopeImpl$SizeModifier$measure$size$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
                public final FiniteAnimationSpec<IntSize> invoke(Transition.Segment<S> segment) {
                    long jIsEnabledMessage;
                    long jIsEnabledMessage2;
                    FiniteAnimationSpec<IntSize> finiteAnimationSpecIsEnabledMessageCompanion;
                    State<IntSize> state = animatedContentTransitionScopeImpl.IsEnabledMessageCompanion.get(segment.IsEnabledMessageCompanion());
                    if (state == null) {
                        IntSize.Companion companion = IntSize.INSTANCE;
                        jIsEnabledMessage = IntSize.Companion.IsEnabledMessage();
                    } else {
                        jIsEnabledMessage = state.getIsEnabledMessage().ColorUtils;
                    }
                    State<IntSize> state2 = animatedContentTransitionScopeImpl.IsEnabledMessageCompanion.get(segment.ColorUtils());
                    if (state2 == null) {
                        IntSize.Companion companion2 = IntSize.INSTANCE;
                        jIsEnabledMessage2 = IntSize.Companion.IsEnabledMessage();
                    } else {
                        jIsEnabledMessage2 = state2.getIsEnabledMessage().ColorUtils;
                    }
                    SizeTransform isEnabledMessage = this.IsEnabledMessage().getIsEnabledMessage();
                    return (isEnabledMessage == null || (finiteAnimationSpecIsEnabledMessageCompanion = isEnabledMessage.IsEnabledMessageCompanion(jIsEnabledMessage, jIsEnabledMessage2)) == null) ? AnimationSpecKt.ColorUtils(0.0f, 0.0f, null, 7) : finiteAnimationSpecIsEnabledMessageCompanion;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }
            };
            final AnimatedContentTransitionScopeImpl<S> animatedContentTransitionScopeImpl2 = AnimatedContentTransitionScopeImpl.this;
            State<IntSize> stateColorUtilsCompanion = deferredAnimation.ColorUtilsCompanion(function1, new Function1<S, IntSize>() { // from class: androidx.compose.animation.AnimatedContentTransitionScopeImpl$SizeModifier$measure$size$2
                /* JADX WARN: Multi-variable type inference failed */
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ IntSize invoke(Object obj) {
                    return IntSize.IsEnabledMessage(IsEnabledMessageCompanion(obj));
                }

                public final long IsEnabledMessageCompanion(S s) {
                    State<IntSize> state = animatedContentTransitionScopeImpl2.IsEnabledMessageCompanion.get(s);
                    if (state == null) {
                        IntSize.Companion companion = IntSize.INSTANCE;
                        return IntSize.Companion.IsEnabledMessage();
                    }
                    return state.getIsEnabledMessage().ColorUtils;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }
            });
            AnimatedContentTransitionScopeImpl.this.IsEnabledMessage = stateColorUtilsCompanion;
            final long jFlutterError = AnimatedContentTransitionScopeImpl.this.FlutterError.FlutterError(IntSizeKt.FlutterError(placeableColorUtilsCompanion.Messages_gKt, placeableColorUtilsCompanion.IsEnabledMessage), stateColorUtilsCompanion.getIsEnabledMessage().ColorUtils, LayoutDirection.Ltr);
            return measureScope.IsEnabledMessage(IntSize.ColorUtilsCompanion(stateColorUtilsCompanion.getIsEnabledMessage().ColorUtils), IntSize.IsEnabledMessageCompanion(stateColorUtilsCompanion.getIsEnabledMessage().ColorUtils), MapsKt.emptyMap(), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.animation.AnimatedContentTransitionScopeImpl$SizeModifier$measure$1
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                    IsEnabledMessage(placementScope);
                    return Unit.INSTANCE;
                }

                public final void IsEnabledMessage(Placeable.PlacementScope placementScope) {
                    Placeable.PlacementScope.IsEnabledMessage(placeableColorUtilsCompanion, jFlutterError, 0.0f);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }
            });
        }

        public final State<SizeTransform> IsEnabledMessage() {
            return this.ColorUtils;
        }
    }

    static final void IsEnabledMessage(MutableState<Boolean> mutableState, boolean z) {
        mutableState.IsEnabledMessage(Boolean.valueOf(z));
    }

    @Override // androidx.compose.animation.AnimatedContentTransitionScope
    public final ContentTransform FlutterError(ContentTransform contentTransform, SizeTransform sizeTransform) {
        contentTransform.IsEnabledMessageCompanion = sizeTransform;
        return contentTransform;
    }

    @Override // androidx.compose.animation.core.Transition.Segment
    public final /* synthetic */ boolean IsEnabledMessage(Object obj, Object obj2) {
        return Transition.Segment.CC.IsEnabledMessageCompanion(this, obj, obj2);
    }
}
