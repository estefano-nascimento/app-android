package androidx.compose.material3;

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
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0001\u0018\u0000 i*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001iB\u0081\u0001\b\u0017\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012!\u0010\u0006\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\r\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u000f\u0012#\b\u0002\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00120\u0007¢\u0006\u0002\u0010\u0013Bq\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012!\u0010\u0006\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\r\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u000f\u0012#\b\u0002\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00120\u0007¢\u0006\u0002\u0010\u0014Jy\u0010L\u001a\u00020M2\u0006\u0010G\u001a\u00028\u00002\b\b\u0002\u0010N\u001a\u00020O2W\u0010P\u001aS\b\u0001\u0012\u0004\u0012\u00020\u0016\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0004\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(G\u0012\n\u0012\b\u0012\u0004\u0012\u00020M0R\u0012\u0006\u0012\u0004\u0018\u00010\u00020Q¢\u0006\u0002\bSH\u0086@¢\u0006\u0002\u0010TJ\\\u0010L\u001a\u00020M2\b\b\u0002\u0010N\u001a\u00020O2B\u0010P\u001a>\b\u0001\u0012\u0004\u0012\u00020\u0016\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020M0R\u0012\u0006\u0012\u0004\u0018\u00010\u00020U¢\u0006\u0002\bSH\u0086@¢\u0006\u0002\u0010VJ%\u0010W\u001a\u00028\u00002\u0006\u0010?\u001a\u00020\b2\u0006\u0010'\u001a\u00028\u00002\u0006\u0010X\u001a\u00020\bH\u0002¢\u0006\u0002\u0010YJ\u001d\u0010Z\u001a\u00028\u00002\u0006\u0010?\u001a\u00020\b2\u0006\u0010'\u001a\u00028\u0000H\u0002¢\u0006\u0002\u0010[J\u000e\u0010\\\u001a\u00020\b2\u0006\u0010]\u001a\u00020\bJ\u0015\u0010^\u001a\u00020\b2\u0006\u0010]\u001a\u00020\bH\u0000¢\u0006\u0002\b_J\u0006\u0010`\u001a\u00020\bJ\u0016\u0010a\u001a\u00020M2\u0006\u0010X\u001a\u00020\bH\u0086@¢\u0006\u0002\u0010bJ\u0015\u0010c\u001a\u00020\u00122\u0006\u0010G\u001a\u00028\u0000H\u0002¢\u0006\u0002\u0010dJ#\u0010e\u001a\u00020M2\f\u0010f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\b\b\u0002\u0010g\u001a\u00028\u0000¢\u0006\u0002\u0010hR\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R7\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u001b\u0010 \u001a\u00028\u00008@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b!\u0010\"R/\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00120\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R+\u0010'\u001a\u00028\u00002\u0006\u0010\u0017\u001a\u00028\u00008F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b+\u0010\u001d\u001a\u0004\b(\u0010\"\"\u0004\b)\u0010*R\u000e\u0010,\u001a\u00020-X\u0082\u0004¢\u0006\u0002\n\u0000R/\u0010.\u001a\u0004\u0018\u00018\u00002\b\u0010\u0017\u001a\u0004\u0018\u00018\u00008B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b1\u0010\u001d\u001a\u0004\b/\u0010\"\"\u0004\b0\u0010*R\u0014\u00102\u001a\u000203X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0011\u00106\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b6\u00107R+\u00108\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\b8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R+\u0010?\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\b8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bB\u0010>\u001a\u0004\b@\u0010:\"\u0004\bA\u0010<R/\u0010\u0006\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\b0\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bC\u0010&R\u001b\u0010D\u001a\u00020\b8GX\u0086\u0084\u0002¢\u0006\f\n\u0004\bF\u0010$\u001a\u0004\bE\u0010:R\u001b\u0010G\u001a\u00028\u00008FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bI\u0010$\u001a\u0004\bH\u0010\"R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\rX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010K¨\u0006j"}, d2 = {"Landroidx/compose/material3/AnchoredDraggableState;", "T", "", "initialValue", "anchors", "Landroidx/compose/material3/DraggableAnchors;", "positionalThreshold", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "totalDistance", "velocityThreshold", "Lkotlin/Function0;", "animationSpec", "Landroidx/compose/animation/core/AnimationSpec;", "confirmValueChange", "newValue", "", "(Ljava/lang/Object;Landroidx/compose/material3/DraggableAnchors;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/animation/core/AnimationSpec;Lkotlin/jvm/functions/Function1;)V", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/animation/core/AnimationSpec;Lkotlin/jvm/functions/Function1;)V", "anchoredDragScope", "Landroidx/compose/material3/AnchoredDragScope;", "<set-?>", "getAnchors", "()Landroidx/compose/material3/DraggableAnchors;", "setAnchors", "(Landroidx/compose/material3/DraggableAnchors;)V", "anchors$delegate", "Landroidx/compose/runtime/MutableState;", "getAnimationSpec", "()Landroidx/compose/animation/core/AnimationSpec;", "closestValue", "getClosestValue$material3_release", "()Ljava/lang/Object;", "closestValue$delegate", "Landroidx/compose/runtime/State;", "getConfirmValueChange$material3_release", "()Lkotlin/jvm/functions/Function1;", "currentValue", "getCurrentValue", "setCurrentValue", "(Ljava/lang/Object;)V", "currentValue$delegate", "dragMutex", "Landroidx/compose/material3/InternalMutatorMutex;", "dragTarget", "getDragTarget", "setDragTarget", "dragTarget$delegate", "draggableState", "Landroidx/compose/foundation/gestures/DraggableState;", "getDraggableState$material3_release", "()Landroidx/compose/foundation/gestures/DraggableState;", "isAnimationRunning", "()Z", "lastVelocity", "getLastVelocity", "()F", "setLastVelocity", "(F)V", "lastVelocity$delegate", "Landroidx/compose/runtime/MutableFloatState;", "offset", "getOffset", "setOffset", "offset$delegate", "getPositionalThreshold$material3_release", "progress", "getProgress", "progress$delegate", "targetValue", "getTargetValue", "targetValue$delegate", "getVelocityThreshold$material3_release", "()Lkotlin/jvm/functions/Function0;", "anchoredDrag", "", "dragPriority", "Landroidx/compose/foundation/MutatePriority;", "block", "Lkotlin/Function4;", "Lkotlin/coroutines/Continuation;", "Lkotlin/ExtensionFunctionType;", "(Ljava/lang/Object;Landroidx/compose/foundation/MutatePriority;Lkotlin/jvm/functions/Function4;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function3;", "(Landroidx/compose/foundation/MutatePriority;Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "computeTarget", "velocity", "(FLjava/lang/Object;F)Ljava/lang/Object;", "computeTargetWithoutThresholds", "(FLjava/lang/Object;)Ljava/lang/Object;", "dispatchRawDelta", "delta", "newOffsetForDelta", "newOffsetForDelta$material3_release", "requireOffset", "settle", "(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "trySnapTo", "(Ljava/lang/Object;)Z", "updateAnchors", "newAnchors", "newTarget", "(Landroidx/compose/material3/DraggableAnchors;Ljava/lang/Object;)V", "Companion", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AnchoredDraggableState<T> {
    public static final Companion IsEnabledMessageCompanion = new Companion(null);
    private final AnimationSpec<Float> ColorUtils;
    private final Function0<Float> ICustomTabsCallbackDefault;
    private final MutableState ToggleMessageCompanion;
    private final Function1<T, Boolean> WakelockPlusApiCompanion;
    private final Function1<Float, Float> WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final InternalMutatorMutex Messages_gKt = new InternalMutatorMutex();
    private final DraggableState WakelockPlusApi = new AnchoredDraggableState$draggableState$1(this);
    private final State WakelockPlusApiCompanionExternalSyntheticLambda1 = SnapshotStateKt.IsEnabledMessageCompanion(new Function0<T>(this) { // from class: androidx.compose.material3.AnchoredDraggableState$targetValue$2
        final /* synthetic */ AnchoredDraggableState<T> FlutterError;

        @Override // kotlin.jvm.functions.Function0
        public final T invoke() {
            T t = (T) this.FlutterError.FlutterError();
            if (t != null) {
                return t;
            }
            AnchoredDraggableState<T> anchoredDraggableState = this.FlutterError;
            float fWakelockPlusApiCompanion = anchoredDraggableState.WakelockPlusApiCompanion();
            if (!Float.isNaN(fWakelockPlusApiCompanion)) {
                return (T) anchoredDraggableState.IsEnabledMessageCompanion(fWakelockPlusApiCompanion, anchoredDraggableState.ToggleMessageCompanion(), 0.0f);
            }
            return anchoredDraggableState.ToggleMessageCompanion();
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
            this.FlutterError = this;
        }
    });
    private final State ColorUtilsCompanion = SnapshotStateKt.IsEnabledMessageCompanion(new Function0<T>(this) { // from class: androidx.compose.material3.AnchoredDraggableState$closestValue$2
        final /* synthetic */ AnchoredDraggableState<T> IsEnabledMessage;

        @Override // kotlin.jvm.functions.Function0
        public final T invoke() {
            T t = (T) this.IsEnabledMessage.FlutterError();
            if (t != null) {
                return t;
            }
            AnchoredDraggableState<T> anchoredDraggableState = this.IsEnabledMessage;
            float fWakelockPlusApiCompanion = anchoredDraggableState.WakelockPlusApiCompanion();
            if (!Float.isNaN(fWakelockPlusApiCompanion)) {
                return (T) AnchoredDraggableState.FlutterError(anchoredDraggableState, fWakelockPlusApiCompanion, anchoredDraggableState.ToggleMessageCompanion());
            }
            return anchoredDraggableState.ToggleMessageCompanion();
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
            this.IsEnabledMessage = this;
        }
    });
    private final MutableFloatState WakelockPlusApiCodec = PrimitiveSnapshotStateKt.ColorUtils(Float.NaN);
    private final State ArtificialStackFrames = SnapshotStateKt.IsEnabledMessageCompanion(SnapshotStateKt.WakelockPlusApiCompanion(), new Function0<Float>(this) { // from class: androidx.compose.material3.AnchoredDraggableState$progress$2
        final /* synthetic */ AnchoredDraggableState<T> IsEnabledMessage;

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
        public final Float invoke() {
            float fColorUtilsCompanion = this.IsEnabledMessage.ColorUtilsCompanion().ColorUtilsCompanion(this.IsEnabledMessage.ToggleMessageCompanion());
            float fColorUtilsCompanion2 = this.IsEnabledMessage.ColorUtilsCompanion().ColorUtilsCompanion(this.IsEnabledMessage.IsEnabledMessage()) - fColorUtilsCompanion;
            float fAbs = Math.abs(fColorUtilsCompanion2);
            float f = 1.0f;
            if (!Float.isNaN(fAbs) && fAbs > 1.0E-6f) {
                AnchoredDraggableState<T> anchoredDraggableState = this.IsEnabledMessage;
                if (!(!Float.isNaN(anchoredDraggableState.WakelockPlusApiCompanion()))) {
                    throw new IllegalStateException("The offset was read before being initialized. Did you access the offset in a phase before layout, like effects or composition?".toString());
                }
                float fWakelockPlusApiCompanion = (anchoredDraggableState.WakelockPlusApiCompanion() - fColorUtilsCompanion) / fColorUtilsCompanion2;
                if (fWakelockPlusApiCompanion < 1.0E-6f) {
                    f = 0.0f;
                } else if (fWakelockPlusApiCompanion <= 0.999999f) {
                    f = fWakelockPlusApiCompanion;
                }
            }
            return Float.valueOf(f);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
            this.IsEnabledMessage = this;
        }
    });
    private final MutableFloatState WakelockPlusApiCompanioncodec2 = PrimitiveSnapshotStateKt.ColorUtils(0.0f);
    private final MutableState ToggleMessage = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(null, null, 2, null);
    private final MutableState IsEnabledMessage = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(AnchoredDraggableKt.IsEnabledMessage(), null, 2, null);
    private final AnchoredDragScope FlutterError = new AnchoredDragScope(this) { // from class: androidx.compose.material3.AnchoredDraggableState$anchoredDragScope$1
        final /* synthetic */ AnchoredDraggableState<T> IsEnabledMessageCompanion;

        {
            this.IsEnabledMessageCompanion = this;
        }

        @Override // androidx.compose.material3.AnchoredDragScope
        public final void IsEnabledMessage(float p0, float p1) {
            this.IsEnabledMessageCompanion.ColorUtils(p0);
            this.IsEnabledMessageCompanion.IsEnabledMessage(p1);
        }
    };

    /* JADX WARN: Multi-variable type inference failed */
    public AnchoredDraggableState(T t, Function1<? super Float, Float> function1, Function0<Float> function0, AnimationSpec<Float> animationSpec, Function1<? super T, Boolean> function12) {
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = function1;
        this.ICustomTabsCallbackDefault = function0;
        this.ColorUtils = animationSpec;
        this.WakelockPlusApiCompanion = function12;
        this.ToggleMessageCompanion = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(t, null, 2, null);
    }

    /* JADX INFO: renamed from: androidx.compose.material3.AnchoredDraggableState$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "p0", "", "FlutterError", "(Ljava/lang/Object;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    static final class AnonymousClass1 extends Lambda implements Function1<T, Boolean> {
        public static final AnonymousClass1 IsEnabledMessage = new AnonymousClass1();

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(T t) {
            return Boolean.TRUE;
        }

        AnonymousClass1() {
            super(1);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.material3.AnchoredDraggableState$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "p0", "", "FlutterError", "(Ljava/lang/Object;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    static final class AnonymousClass2 extends Lambda implements Function1<T, Boolean> {
        public static final AnonymousClass2 IsEnabledMessageCompanion = new AnonymousClass2();

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(T t) {
            return Boolean.TRUE;
        }

        AnonymousClass2() {
            super(1);
        }
    }

    public final T ToggleMessageCompanion() {
        return this.ToggleMessageCompanion.getIsEnabledMessage();
    }

    public final float WakelockPlusApiCompanion() {
        return this.WakelockPlusApiCodec.IsEnabledMessageCompanion();
    }

    public final float ToggleMessage() {
        return this.WakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final T FlutterError() {
        return this.ToggleMessage.getIsEnabledMessage();
    }

    public final DraggableAnchors<T> ColorUtilsCompanion() {
        return (DraggableAnchors) this.IsEnabledMessage.getIsEnabledMessage();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void ColorUtilsCompanion(AnchoredDraggableState anchoredDraggableState, DraggableAnchors draggableAnchors) {
        Object objWakelockPlusApi;
        if (Float.isNaN(anchoredDraggableState.WakelockPlusApiCompanion()) || (objWakelockPlusApi = draggableAnchors.FlutterError(anchoredDraggableState.WakelockPlusApiCompanion())) == null) {
            objWakelockPlusApi = anchoredDraggableState.WakelockPlusApi();
        }
        if (Intrinsics.areEqual(anchoredDraggableState.ColorUtilsCompanion(), draggableAnchors)) {
            return;
        }
        anchoredDraggableState.IsEnabledMessageCompanion(draggableAnchors);
        if (anchoredDraggableState.Messages_gKt.FlutterError(new AnchoredDraggableState$trySnapTo$1(anchoredDraggableState, objWakelockPlusApi))) {
            return;
        }
        anchoredDraggableState.IsEnabledMessageCompanion(objWakelockPlusApi);
    }

    public final void ColorUtils(DraggableAnchors<T> draggableAnchors, T t) {
        if (Intrinsics.areEqual(ColorUtilsCompanion(), draggableAnchors)) {
            return;
        }
        IsEnabledMessageCompanion((DraggableAnchors) draggableAnchors);
        if (this.Messages_gKt.FlutterError(new AnchoredDraggableState$trySnapTo$1(this, t))) {
            return;
        }
        IsEnabledMessageCompanion(t);
    }

    public final Object ColorUtilsCompanion(float f, Continuation<? super Unit> continuation) throws Throwable {
        T tToggleMessageCompanion = ToggleMessageCompanion();
        if (!Float.isNaN(WakelockPlusApiCompanion())) {
            T tIsEnabledMessageCompanion = IsEnabledMessageCompanion(WakelockPlusApiCompanion(), tToggleMessageCompanion, f);
            if (this.WakelockPlusApiCompanion.invoke(tIsEnabledMessageCompanion).booleanValue()) {
                Object objIsEnabledMessageCompanion = AnchoredDraggableKt.IsEnabledMessageCompanion(this, tIsEnabledMessageCompanion, f, continuation);
                return objIsEnabledMessageCompanion == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objIsEnabledMessageCompanion : Unit.INSTANCE;
            }
            Object objIsEnabledMessageCompanion2 = AnchoredDraggableKt.IsEnabledMessageCompanion(this, tToggleMessageCompanion, f, continuation);
            return objIsEnabledMessageCompanion2 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objIsEnabledMessageCompanion2 : Unit.INSTANCE;
        }
        throw new IllegalStateException("The offset was read before being initialized. Did you access the offset in a phase before layout, like effects or composition?".toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final T IsEnabledMessageCompanion(float f, T t, float f2) {
        T tColorUtilsCompanion;
        DraggableAnchors<T> draggableAnchorsColorUtilsCompanion = ColorUtilsCompanion();
        float fColorUtilsCompanion = draggableAnchorsColorUtilsCompanion.ColorUtilsCompanion(t);
        float fFloatValue = this.ICustomTabsCallbackDefault.invoke().floatValue();
        if (fColorUtilsCompanion == f || Float.isNaN(fColorUtilsCompanion)) {
            return t;
        }
        if (fColorUtilsCompanion < f) {
            if (f2 >= fFloatValue) {
                T tColorUtilsCompanion2 = draggableAnchorsColorUtilsCompanion.ColorUtilsCompanion(f, true);
                Intrinsics.checkNotNull(tColorUtilsCompanion2);
                return tColorUtilsCompanion2;
            }
            tColorUtilsCompanion = draggableAnchorsColorUtilsCompanion.ColorUtilsCompanion(f, true);
            Intrinsics.checkNotNull(tColorUtilsCompanion);
            if (f < Math.abs(fColorUtilsCompanion + Math.abs(this.WakelockPlusApiCompanionExternalSyntheticLambda0.invoke(Float.valueOf(Math.abs(draggableAnchorsColorUtilsCompanion.ColorUtilsCompanion(tColorUtilsCompanion) - fColorUtilsCompanion))).floatValue()))) {
                return t;
            }
        } else {
            if (f2 <= (-fFloatValue)) {
                T tColorUtilsCompanion3 = draggableAnchorsColorUtilsCompanion.ColorUtilsCompanion(f, false);
                Intrinsics.checkNotNull(tColorUtilsCompanion3);
                return tColorUtilsCompanion3;
            }
            tColorUtilsCompanion = draggableAnchorsColorUtilsCompanion.ColorUtilsCompanion(f, false);
            Intrinsics.checkNotNull(tColorUtilsCompanion);
            float fAbs = Math.abs(fColorUtilsCompanion - Math.abs(this.WakelockPlusApiCompanionExternalSyntheticLambda0.invoke(Float.valueOf(Math.abs(fColorUtilsCompanion - draggableAnchorsColorUtilsCompanion.ColorUtilsCompanion(tColorUtilsCompanion)))).floatValue()));
            if (f < 0.0f) {
                if (Math.abs(f) < fAbs) {
                    return t;
                }
            } else if (f > fAbs) {
                return t;
            }
        }
        return tColorUtilsCompanion;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object ColorUtils(androidx.compose.foundation.MutatePriority r7, kotlin.jvm.functions.Function3<? super androidx.compose.material3.AnchoredDragScope, ? super androidx.compose.material3.DraggableAnchors<T>, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 201
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.AnchoredDraggableState.ColorUtils(androidx.compose.foundation.MutatePriority, kotlin.jvm.functions.Function3, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object IsEnabledMessageCompanion(T r7, androidx.compose.foundation.MutatePriority r8, kotlin.jvm.functions.Function4<? super androidx.compose.material3.AnchoredDragScope, ? super androidx.compose.material3.DraggableAnchors<T>, ? super T, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 221
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.AnchoredDraggableState.IsEnabledMessageCompanion(java.lang.Object, androidx.compose.foundation.MutatePriority, kotlin.jvm.functions.Function4, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ Object IsEnabledMessageCompanion(AnchoredDraggableState anchoredDraggableState, Object obj, Function4 function4, Continuation continuation) throws Throwable {
        return anchoredDraggableState.IsEnabledMessageCompanion(obj, MutatePriority.Default, (Function4<? super AnchoredDragScope, ? super DraggableAnchors<Object>, ? super Object, ? super Continuation<? super Unit>, ? extends Object>) function4, (Continuation<? super Unit>) continuation);
    }

    public final float FlutterError(float f) {
        return RangesKt.coerceIn((Float.isNaN(WakelockPlusApiCompanion()) ? 0.0f : WakelockPlusApiCompanion()) + f, ColorUtilsCompanion().IsEnabledMessage(), ColorUtilsCompanion().ColorUtils());
    }

    public final float ColorUtilsCompanion(float f) {
        float fFlutterError = FlutterError(f);
        float fWakelockPlusApiCompanion = Float.isNaN(WakelockPlusApiCompanion()) ? 0.0f : WakelockPlusApiCompanion();
        ColorUtils(fFlutterError);
        return fFlutterError - fWakelockPlusApiCompanion;
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/material3/AnchoredDraggableState$Companion;", "", "<init>", "()V"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ColorUtils(T t) {
        this.ToggleMessageCompanion.IsEnabledMessage(t);
    }

    public final T WakelockPlusApi() {
        return (T) this.WakelockPlusApiCompanionExternalSyntheticLambda1.getIsEnabledMessage();
    }

    public final T IsEnabledMessage() {
        return (T) this.ColorUtilsCompanion.getIsEnabledMessage();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ColorUtils(float f) {
        this.WakelockPlusApiCodec.IsEnabledMessage(f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void IsEnabledMessage(float f) {
        this.WakelockPlusApiCompanioncodec2.IsEnabledMessage(f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void IsEnabledMessageCompanion(T t) {
        this.ToggleMessage.IsEnabledMessage(t);
    }

    private final void IsEnabledMessageCompanion(DraggableAnchors<T> draggableAnchors) {
        this.IsEnabledMessage.IsEnabledMessage(draggableAnchors);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ Object FlutterError(AnchoredDraggableState anchoredDraggableState, float f, Object obj) {
        T tColorUtilsCompanion;
        DraggableAnchors<T> draggableAnchorsColorUtilsCompanion = anchoredDraggableState.ColorUtilsCompanion();
        float fColorUtilsCompanion = draggableAnchorsColorUtilsCompanion.ColorUtilsCompanion(obj);
        if (fColorUtilsCompanion == f || Float.isNaN(fColorUtilsCompanion)) {
            return obj;
        }
        if (fColorUtilsCompanion < f) {
            tColorUtilsCompanion = draggableAnchorsColorUtilsCompanion.ColorUtilsCompanion(f, true);
            if (tColorUtilsCompanion == null) {
                return obj;
            }
        } else {
            tColorUtilsCompanion = draggableAnchorsColorUtilsCompanion.ColorUtilsCompanion(f, false);
            if (tColorUtilsCompanion == null) {
                return obj;
            }
        }
        return tColorUtilsCompanion;
    }

    /* JADX INFO: renamed from: Messages_gKt, reason: from getter */
    public final DraggableState getWakelockPlusApi() {
        return this.WakelockPlusApi;
    }

    public final Function1<T, Boolean> IsEnabledMessageCompanion() {
        return this.WakelockPlusApiCompanion;
    }

    public final AnimationSpec<Float> ColorUtils() {
        return this.ColorUtils;
    }
}
