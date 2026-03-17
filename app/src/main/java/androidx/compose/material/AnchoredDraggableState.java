package androidx.compose.material;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.gestures.DraggableState;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0001\u0018\u0000 i*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001iB\u0081\u0001\b\u0017\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012!\u0010\u0006\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\r\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u000f\u0012#\b\u0002\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00120\u0007¢\u0006\u0002\u0010\u0013Bq\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012!\u0010\u0006\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\r\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u000f\u0012#\b\u0002\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00120\u0007¢\u0006\u0002\u0010\u0014Jy\u0010L\u001a\u00020M2\u0006\u0010G\u001a\u00028\u00002\b\b\u0002\u0010N\u001a\u00020O2W\u0010P\u001aS\b\u0001\u0012\u0004\u0012\u00020\u0016\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0004\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(G\u0012\n\u0012\b\u0012\u0004\u0012\u00020M0R\u0012\u0006\u0012\u0004\u0018\u00010\u00020Q¢\u0006\u0002\bSH\u0086@¢\u0006\u0002\u0010TJ\\\u0010L\u001a\u00020M2\b\b\u0002\u0010N\u001a\u00020O2B\u0010P\u001a>\b\u0001\u0012\u0004\u0012\u00020\u0016\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020M0R\u0012\u0006\u0012\u0004\u0018\u00010\u00020U¢\u0006\u0002\bSH\u0086@¢\u0006\u0002\u0010VJ%\u0010W\u001a\u00028\u00002\u0006\u0010?\u001a\u00020\b2\u0006\u0010'\u001a\u00028\u00002\u0006\u0010X\u001a\u00020\bH\u0002¢\u0006\u0002\u0010YJ\u001d\u0010Z\u001a\u00028\u00002\u0006\u0010?\u001a\u00020\b2\u0006\u0010'\u001a\u00028\u0000H\u0002¢\u0006\u0002\u0010[J\u000e\u0010\\\u001a\u00020\b2\u0006\u0010]\u001a\u00020\bJ\u0015\u0010^\u001a\u00020\b2\u0006\u0010]\u001a\u00020\bH\u0000¢\u0006\u0002\b_J\u0006\u0010`\u001a\u00020\bJ\u0016\u0010a\u001a\u00020M2\u0006\u0010X\u001a\u00020\bH\u0086@¢\u0006\u0002\u0010bJ\u0015\u0010c\u001a\u00020\u00122\u0006\u0010G\u001a\u00028\u0000H\u0002¢\u0006\u0002\u0010dJ#\u0010e\u001a\u00020M2\f\u0010f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\b\b\u0002\u0010g\u001a\u00028\u0000¢\u0006\u0002\u0010hR\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R7\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u001b\u0010 \u001a\u00028\u00008@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b!\u0010\"R/\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00120\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R+\u0010'\u001a\u00028\u00002\u0006\u0010\u0017\u001a\u00028\u00008F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b+\u0010\u001d\u001a\u0004\b(\u0010\"\"\u0004\b)\u0010*R\u000e\u0010,\u001a\u00020-X\u0082\u0004¢\u0006\u0002\n\u0000R/\u0010.\u001a\u0004\u0018\u00018\u00002\b\u0010\u0017\u001a\u0004\u0018\u00018\u00008B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b1\u0010\u001d\u001a\u0004\b/\u0010\"\"\u0004\b0\u0010*R\u0014\u00102\u001a\u000203X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0011\u00106\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b6\u00107R+\u00108\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\b8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R+\u0010?\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\b8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bB\u0010>\u001a\u0004\b@\u0010:\"\u0004\bA\u0010<R/\u0010\u0006\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\b0\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bC\u0010&R\u001b\u0010D\u001a\u00020\b8GX\u0086\u0084\u0002¢\u0006\f\n\u0004\bF\u0010$\u001a\u0004\bE\u0010:R\u001b\u0010G\u001a\u00028\u00008FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bI\u0010$\u001a\u0004\bH\u0010\"R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\rX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010K¨\u0006j"}, d2 = {"Landroidx/compose/material/AnchoredDraggableState;", "T", "", "initialValue", "anchors", "Landroidx/compose/material/DraggableAnchors;", "positionalThreshold", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "totalDistance", "velocityThreshold", "Lkotlin/Function0;", "animationSpec", "Landroidx/compose/animation/core/AnimationSpec;", "confirmValueChange", "newValue", "", "(Ljava/lang/Object;Landroidx/compose/material/DraggableAnchors;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/animation/core/AnimationSpec;Lkotlin/jvm/functions/Function1;)V", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/animation/core/AnimationSpec;Lkotlin/jvm/functions/Function1;)V", "anchoredDragScope", "Landroidx/compose/material/AnchoredDragScope;", "<set-?>", "getAnchors", "()Landroidx/compose/material/DraggableAnchors;", "setAnchors", "(Landroidx/compose/material/DraggableAnchors;)V", "anchors$delegate", "Landroidx/compose/runtime/MutableState;", "getAnimationSpec", "()Landroidx/compose/animation/core/AnimationSpec;", "closestValue", "getClosestValue$material_release", "()Ljava/lang/Object;", "closestValue$delegate", "Landroidx/compose/runtime/State;", "getConfirmValueChange$material_release", "()Lkotlin/jvm/functions/Function1;", "currentValue", "getCurrentValue", "setCurrentValue", "(Ljava/lang/Object;)V", "currentValue$delegate", "dragMutex", "Landroidx/compose/material/InternalMutatorMutex;", "dragTarget", "getDragTarget", "setDragTarget", "dragTarget$delegate", "draggableState", "Landroidx/compose/foundation/gestures/DraggableState;", "getDraggableState$material_release", "()Landroidx/compose/foundation/gestures/DraggableState;", "isAnimationRunning", "()Z", "lastVelocity", "getLastVelocity", "()F", "setLastVelocity", "(F)V", "lastVelocity$delegate", "Landroidx/compose/runtime/MutableFloatState;", "offset", "getOffset", "setOffset", "offset$delegate", "getPositionalThreshold$material_release", "progress", "getProgress", "progress$delegate", "targetValue", "getTargetValue", "targetValue$delegate", "getVelocityThreshold$material_release", "()Lkotlin/jvm/functions/Function0;", "anchoredDrag", "", "dragPriority", "Landroidx/compose/foundation/MutatePriority;", "block", "Lkotlin/Function4;", "Lkotlin/coroutines/Continuation;", "Lkotlin/ExtensionFunctionType;", "(Ljava/lang/Object;Landroidx/compose/foundation/MutatePriority;Lkotlin/jvm/functions/Function4;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function3;", "(Landroidx/compose/foundation/MutatePriority;Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "computeTarget", "velocity", "(FLjava/lang/Object;F)Ljava/lang/Object;", "computeTargetWithoutThresholds", "(FLjava/lang/Object;)Ljava/lang/Object;", "dispatchRawDelta", "delta", "newOffsetForDelta", "newOffsetForDelta$material_release", "requireOffset", "settle", "(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "trySnapTo", "(Ljava/lang/Object;)Z", "updateAnchors", "newAnchors", "newTarget", "(Landroidx/compose/material/DraggableAnchors;Ljava/lang/Object;)V", "Companion", "material_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AnchoredDraggableState<T> {
    public static final Companion FlutterError = new Companion(null);
    private final MutableFloatState ArtificialStackFrames;
    private final State ColorUtils;
    private final MutableState ColorUtilsCompanion;
    private final Function0<Float> ICustomTabsCallback;
    private final AnimationSpec<Float> IsEnabledMessage;
    private final AnchoredDragScope IsEnabledMessageCompanion;
    private final DraggableState Messages_gKt;
    private final MutableState ToggleMessage;
    private final MutableState ToggleMessageCompanion;
    private final InternalMutatorMutex WakelockPlusApi;
    private final MutableFloatState WakelockPlusApiCodec;
    private final Function1<T, Boolean> WakelockPlusApiCompanion;
    private final State WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final State WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final Function1<Float, Float> WakelockPlusApiCompanioncodec2;

    /* JADX WARN: Multi-variable type inference failed */
    public AnchoredDraggableState(T t, Function1<? super Float, Float> function1, Function0<Float> function0, AnimationSpec<Float> animationSpec, Function1<? super T, Boolean> function12) {
        this.WakelockPlusApiCompanioncodec2 = function1;
        this.ICustomTabsCallback = function0;
        this.IsEnabledMessage = animationSpec;
        this.WakelockPlusApiCompanion = function12;
        this.WakelockPlusApi = new InternalMutatorMutex();
        this.Messages_gKt = new AnchoredDraggableState$draggableState$1(this);
        this.ToggleMessage = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(t, null, 2, null);
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = SnapshotStateKt.IsEnabledMessageCompanion(new Function0<T>(this) { // from class: androidx.compose.material.AnchoredDraggableState$targetValue$2
            final /* synthetic */ AnchoredDraggableState<T> IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            public final T invoke() {
                T t2 = (T) this.IsEnabledMessage.IsEnabledMessage();
                if (t2 != null) {
                    return t2;
                }
                AnchoredDraggableState<T> anchoredDraggableState = this.IsEnabledMessage;
                float fMessages_gKt = anchoredDraggableState.Messages_gKt();
                if (!Float.isNaN(fMessages_gKt)) {
                    return (T) anchoredDraggableState.ColorUtilsCompanion(fMessages_gKt, anchoredDraggableState.WakelockPlusApiCompanion(), 0.0f);
                }
                return anchoredDraggableState.WakelockPlusApiCompanion();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
                this.IsEnabledMessage = this;
            }
        });
        this.ColorUtils = SnapshotStateKt.IsEnabledMessageCompanion(new Function0<T>(this) { // from class: androidx.compose.material.AnchoredDraggableState$closestValue$2
            final /* synthetic */ AnchoredDraggableState<T> ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final T invoke() {
                T t2 = (T) this.ColorUtilsCompanion.IsEnabledMessage();
                if (t2 != null) {
                    return t2;
                }
                AnchoredDraggableState<T> anchoredDraggableState = this.ColorUtilsCompanion;
                float fMessages_gKt = anchoredDraggableState.Messages_gKt();
                if (!Float.isNaN(fMessages_gKt)) {
                    return (T) AnchoredDraggableState.IsEnabledMessageCompanion(anchoredDraggableState, fMessages_gKt, anchoredDraggableState.WakelockPlusApiCompanion());
                }
                return anchoredDraggableState.WakelockPlusApiCompanion();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
                this.ColorUtilsCompanion = this;
            }
        });
        this.WakelockPlusApiCodec = PrimitiveSnapshotStateKt.ColorUtils(Float.NaN);
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = SnapshotStateKt.IsEnabledMessageCompanion(SnapshotStateKt.WakelockPlusApiCompanion(), new Function0<Float>(this) { // from class: androidx.compose.material.AnchoredDraggableState$progress$2
            final /* synthetic */ AnchoredDraggableState<T> ColorUtils;

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
            public final Float invoke() {
                float fIsEnabledMessage = this.ColorUtils.FlutterError().IsEnabledMessage(this.ColorUtils.WakelockPlusApiCompanion());
                float fIsEnabledMessage2 = this.ColorUtils.FlutterError().IsEnabledMessage(this.ColorUtils.ColorUtils()) - fIsEnabledMessage;
                float fAbs = Math.abs(fIsEnabledMessage2);
                float f = 1.0f;
                if (!Float.isNaN(fAbs) && fAbs > 1.0E-6f) {
                    AnchoredDraggableState<T> anchoredDraggableState = this.ColorUtils;
                    if (!(!Float.isNaN(anchoredDraggableState.Messages_gKt()))) {
                        throw new IllegalStateException("The offset was read before being initialized. Did you access the offset in a phase before layout, like effects or composition?".toString());
                    }
                    float fMessages_gKt = (anchoredDraggableState.Messages_gKt() - fIsEnabledMessage) / fIsEnabledMessage2;
                    if (fMessages_gKt < 1.0E-6f) {
                        f = 0.0f;
                    } else if (fMessages_gKt <= 0.999999f) {
                        f = fMessages_gKt;
                    }
                }
                return Float.valueOf(f);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
                this.ColorUtils = this;
            }
        });
        this.ArtificialStackFrames = PrimitiveSnapshotStateKt.ColorUtils(0.0f);
        this.ToggleMessageCompanion = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(null, null, 2, null);
        this.ColorUtilsCompanion = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(AnchoredDraggableKt.ColorUtils(), null, 2, null);
        this.IsEnabledMessageCompanion = new AnchoredDragScope(this) { // from class: androidx.compose.material.AnchoredDraggableState$anchoredDragScope$1
            final /* synthetic */ AnchoredDraggableState<T> ColorUtils;

            {
                this.ColorUtils = this;
            }

            @Override // androidx.compose.material.AnchoredDragScope
            public final void FlutterError(float p0, float p1) {
                this.ColorUtils.ColorUtilsCompanion(p0);
                this.ColorUtils.ColorUtils(p1);
            }
        };
    }

    /* JADX INFO: renamed from: androidx.compose.material.AnchoredDraggableState$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "p0", "", "ColorUtilsCompanion", "(Ljava/lang/Object;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    static final class AnonymousClass1 extends Lambda implements Function1<T, Boolean> {
        public static final AnonymousClass1 FlutterError = new AnonymousClass1();

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(T t) {
            return Boolean.TRUE;
        }

        AnonymousClass1() {
            super(1);
        }
    }

    public /* synthetic */ AnchoredDraggableState(Object obj, DraggableAnchors draggableAnchors, Function1 function1, Function0 function0, AnimationSpec animationSpec, AnonymousClass2 anonymousClass2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, draggableAnchors, function1, function0, animationSpec, (i & 32) != 0 ? new Function1<T, Boolean>() { // from class: androidx.compose.material.AnchoredDraggableState.2
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(T t) {
                return Boolean.TRUE;
            }
        } : anonymousClass2);
    }

    private AnchoredDraggableState(T t, DraggableAnchors<T> draggableAnchors, Function1<? super Float, Float> function1, Function0<Float> function0, AnimationSpec<Float> animationSpec, Function1<? super T, Boolean> function12) {
        this(t, function1, function0, animationSpec, function12);
        IsEnabledMessageCompanion(draggableAnchors);
        this.WakelockPlusApi.ColorUtilsCompanion(new AnchoredDraggableState$trySnapTo$1(this, t));
    }

    public final T WakelockPlusApiCompanion() {
        return this.ToggleMessage.getIsEnabledMessage();
    }

    public final float Messages_gKt() {
        return this.WakelockPlusApiCodec.IsEnabledMessageCompanion();
    }

    public final float ToggleMessageCompanion() {
        return this.ArtificialStackFrames.IsEnabledMessageCompanion();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final T IsEnabledMessage() {
        return this.ToggleMessageCompanion.getIsEnabledMessage();
    }

    public final DraggableAnchors<T> FlutterError() {
        return (DraggableAnchors) this.ColorUtilsCompanion.getIsEnabledMessage();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void ColorUtilsCompanion(AnchoredDraggableState anchoredDraggableState, DraggableAnchors draggableAnchors) {
        Object objToggleMessage;
        if (Float.isNaN(anchoredDraggableState.Messages_gKt()) || (objToggleMessage = draggableAnchors.ColorUtilsCompanion(anchoredDraggableState.Messages_gKt())) == null) {
            objToggleMessage = anchoredDraggableState.ToggleMessage();
        }
        if (Intrinsics.areEqual(anchoredDraggableState.FlutterError(), draggableAnchors)) {
            return;
        }
        anchoredDraggableState.IsEnabledMessageCompanion(draggableAnchors);
        if (anchoredDraggableState.WakelockPlusApi.ColorUtilsCompanion(new AnchoredDraggableState$trySnapTo$1(anchoredDraggableState, objToggleMessage))) {
            return;
        }
        anchoredDraggableState.FlutterError(objToggleMessage);
    }

    public final void IsEnabledMessage(DraggableAnchors<T> draggableAnchors, T t) {
        if (Intrinsics.areEqual(FlutterError(), draggableAnchors)) {
            return;
        }
        IsEnabledMessageCompanion(draggableAnchors);
        if (this.WakelockPlusApi.ColorUtilsCompanion(new AnchoredDraggableState$trySnapTo$1(this, t))) {
            return;
        }
        FlutterError(t);
    }

    public final Object FlutterError(float f, Continuation<? super Unit> continuation) throws Throwable {
        T tWakelockPlusApiCompanion = WakelockPlusApiCompanion();
        if (!Float.isNaN(Messages_gKt())) {
            T tColorUtilsCompanion = ColorUtilsCompanion(Messages_gKt(), tWakelockPlusApiCompanion, f);
            if (this.WakelockPlusApiCompanion.invoke(tColorUtilsCompanion).booleanValue()) {
                Object objFlutterError = AnchoredDraggableKt.FlutterError(this, tColorUtilsCompanion, f, continuation);
                return objFlutterError == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objFlutterError : Unit.INSTANCE;
            }
            Object objFlutterError2 = AnchoredDraggableKt.FlutterError(this, tWakelockPlusApiCompanion, f, continuation);
            return objFlutterError2 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objFlutterError2 : Unit.INSTANCE;
        }
        throw new IllegalStateException("The offset was read before being initialized. Did you access the offset in a phase before layout, like effects or composition?".toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final T ColorUtilsCompanion(float f, T t, float f2) {
        T tColorUtils;
        DraggableAnchors<T> draggableAnchorsFlutterError = FlutterError();
        float fIsEnabledMessage = draggableAnchorsFlutterError.IsEnabledMessage(t);
        float fFloatValue = this.ICustomTabsCallback.invoke().floatValue();
        if (fIsEnabledMessage == f || Float.isNaN(fIsEnabledMessage)) {
            return t;
        }
        if (fIsEnabledMessage < f) {
            if (f2 >= fFloatValue) {
                T tColorUtils2 = draggableAnchorsFlutterError.ColorUtils(f, true);
                Intrinsics.checkNotNull(tColorUtils2);
                return tColorUtils2;
            }
            tColorUtils = draggableAnchorsFlutterError.ColorUtils(f, true);
            Intrinsics.checkNotNull(tColorUtils);
            if (f < Math.abs(fIsEnabledMessage + Math.abs(this.WakelockPlusApiCompanioncodec2.invoke(Float.valueOf(Math.abs(draggableAnchorsFlutterError.IsEnabledMessage(tColorUtils) - fIsEnabledMessage))).floatValue()))) {
                return t;
            }
        } else {
            if (f2 <= (-fFloatValue)) {
                T tColorUtils3 = draggableAnchorsFlutterError.ColorUtils(f, false);
                Intrinsics.checkNotNull(tColorUtils3);
                return tColorUtils3;
            }
            tColorUtils = draggableAnchorsFlutterError.ColorUtils(f, false);
            Intrinsics.checkNotNull(tColorUtils);
            float fAbs = Math.abs(fIsEnabledMessage - Math.abs(this.WakelockPlusApiCompanioncodec2.invoke(Float.valueOf(Math.abs(fIsEnabledMessage - draggableAnchorsFlutterError.IsEnabledMessage(tColorUtils)))).floatValue()));
            if (f < 0.0f) {
                if (Math.abs(f) < fAbs) {
                    return t;
                }
            } else if (f > fAbs) {
                return t;
            }
        }
        return tColorUtils;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object IsEnabledMessage(androidx.compose.foundation.MutatePriority r7, kotlin.jvm.functions.Function3<? super androidx.compose.material.AnchoredDragScope, ? super androidx.compose.material.DraggableAnchors<T>, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 201
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.AnchoredDraggableState.IsEnabledMessage(androidx.compose.foundation.MutatePriority, kotlin.jvm.functions.Function3, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object ColorUtilsCompanion(T r7, androidx.compose.foundation.MutatePriority r8, kotlin.jvm.functions.Function4<? super androidx.compose.material.AnchoredDragScope, ? super androidx.compose.material.DraggableAnchors<T>, ? super T, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 221
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.AnchoredDraggableState.ColorUtilsCompanion(java.lang.Object, androidx.compose.foundation.MutatePriority, kotlin.jvm.functions.Function4, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ Object ColorUtilsCompanion(AnchoredDraggableState anchoredDraggableState, Object obj, Function4 function4, Continuation continuation) throws Throwable {
        return anchoredDraggableState.ColorUtilsCompanion(obj, MutatePriority.Default, (Function4<? super AnchoredDragScope, ? super DraggableAnchors<Object>, ? super Object, ? super Continuation<? super Unit>, ? extends Object>) function4, (Continuation<? super Unit>) continuation);
    }

    public final float IsEnabledMessage(float f) {
        return RangesKt.coerceIn((Float.isNaN(Messages_gKt()) ? 0.0f : Messages_gKt()) + f, FlutterError().IsEnabledMessageCompanion(), FlutterError().IsEnabledMessage());
    }

    public final float IsEnabledMessageCompanion(float f) {
        float fIsEnabledMessage = IsEnabledMessage(f);
        float fMessages_gKt = Float.isNaN(Messages_gKt()) ? 0.0f : Messages_gKt();
        ColorUtilsCompanion(fIsEnabledMessage);
        return fIsEnabledMessage - fMessages_gKt;
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/material/AnchoredDraggableState$Companion;", "", "<init>", "()V"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void IsEnabledMessage(T t) {
        this.ToggleMessage.IsEnabledMessage(t);
    }

    public final T ToggleMessage() {
        return (T) this.WakelockPlusApiCompanionExternalSyntheticLambda0.getIsEnabledMessage();
    }

    public final T ColorUtils() {
        return (T) this.ColorUtils.getIsEnabledMessage();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ColorUtilsCompanion(float f) {
        this.WakelockPlusApiCodec.IsEnabledMessage(f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ColorUtils(float f) {
        this.ArtificialStackFrames.IsEnabledMessage(f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void FlutterError(T t) {
        this.ToggleMessageCompanion.IsEnabledMessage(t);
    }

    private final void IsEnabledMessageCompanion(DraggableAnchors<T> draggableAnchors) {
        this.ColorUtilsCompanion.IsEnabledMessage(draggableAnchors);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ Object IsEnabledMessageCompanion(AnchoredDraggableState anchoredDraggableState, float f, Object obj) {
        T tColorUtils;
        DraggableAnchors<T> draggableAnchorsFlutterError = anchoredDraggableState.FlutterError();
        float fIsEnabledMessage = draggableAnchorsFlutterError.IsEnabledMessage(obj);
        if (fIsEnabledMessage == f || Float.isNaN(fIsEnabledMessage)) {
            return obj;
        }
        if (fIsEnabledMessage < f) {
            tColorUtils = draggableAnchorsFlutterError.ColorUtils(f, true);
            if (tColorUtils == null) {
                return obj;
            }
        } else {
            tColorUtils = draggableAnchorsFlutterError.ColorUtils(f, false);
            if (tColorUtils == null) {
                return obj;
            }
        }
        return tColorUtils;
    }

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from getter */
    public final DraggableState getMessages_gKt() {
        return this.Messages_gKt;
    }

    public final Function1<T, Boolean> IsEnabledMessageCompanion() {
        return this.WakelockPlusApiCompanion;
    }

    public final AnimationSpec<Float> ColorUtilsCompanion() {
        return this.IsEnabledMessage;
    }
}
