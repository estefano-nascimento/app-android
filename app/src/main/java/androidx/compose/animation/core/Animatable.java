package androidx.compose.animation.core;

import androidx.compose.animation.core.AnimationVector;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0002*\u00020\u00032\u00020\u0004B/\b\u0017\u0012\u0006\u0010\u0005\u001a\u00028\u0000\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00018\u0000¢\u0006\u0002\u0010\tB7\u0012\u0006\u0010\u0005\u001a\u00028\u0000\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00018\u0000\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJY\u0010=\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010>2\u0006\u0010?\u001a\u00028\u00002\f\u0010@\u001a\b\u0012\u0004\u0012\u00028\u00000A2'\b\u0002\u0010B\u001a!\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0000\u0012\u0004\u0012\u00020D\u0018\u00010C¢\u0006\u0002\bEH\u0086@¢\u0006\u0002\u0010FJe\u0010G\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010>2\u0006\u0010,\u001a\u00028\u00002\u000e\b\u0002\u0010@\u001a\b\u0012\u0004\u0012\u00028\u00000H2\b\b\u0002\u0010?\u001a\u00028\u00002'\b\u0002\u0010B\u001a!\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0000\u0012\u0004\u0012\u00020D\u0018\u00010C¢\u0006\u0002\bEH\u0086@¢\u0006\u0002\u0010IJ\f\u0010J\u001a\b\u0012\u0004\u0012\u00028\u00000KJ\u0015\u0010L\u001a\u00028\u00002\u0006\u00106\u001a\u00028\u0000H\u0002¢\u0006\u0002\u0010MJ\b\u0010N\u001a\u00020DH\u0002J]\u0010O\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010>2\u0012\u0010P\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010Q2\u0006\u0010?\u001a\u00028\u00002%\u0010B\u001a!\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0000\u0012\u0004\u0012\u00020D\u0018\u00010C¢\u0006\u0002\bEH\u0082@¢\u0006\u0002\u0010RJ\u0016\u0010S\u001a\u00020D2\u0006\u0010,\u001a\u00028\u0000H\u0086@¢\u0006\u0002\u0010TJ\u000e\u0010U\u001a\u00020DH\u0086@¢\u0006\u0002\u0010VJ#\u0010W\u001a\u00020D2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00018\u00002\n\b\u0002\u00103\u001a\u0004\u0018\u00018\u0000¢\u0006\u0002\u0010XR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R \u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0012X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R+\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00168F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR$\u0010\u001f\u001a\u0004\u0018\u00018\u00002\b\u0010\u0015\u001a\u0004\u0018\u00018\u0000@BX\u0086\u000e¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b \u0010!R\u0010\u0010#\u001a\u00028\u0001X\u0082\u000e¢\u0006\u0004\n\u0002\u0010$R\u000e\u0010%\u001a\u00020&X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010'\u001a\u00028\u0001X\u0082\u0004¢\u0006\n\n\u0002\u0010$\u0012\u0004\b(\u0010)R\u0016\u0010*\u001a\u00028\u0001X\u0082\u0004¢\u0006\n\n\u0002\u0010$\u0012\u0004\b+\u0010)R+\u0010,\u001a\u00028\u00002\u0006\u0010\u0015\u001a\u00028\u00008F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b0\u0010\u001c\u001a\u0004\b-\u0010!\"\u0004\b.\u0010/R\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R$\u00103\u001a\u0004\u0018\u00018\u00002\b\u0010\u0015\u001a\u0004\u0018\u00018\u0000@BX\u0086\u000e¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b4\u0010!R\u0010\u00105\u001a\u00028\u0001X\u0082\u000e¢\u0006\u0004\n\u0002\u0010$R\u0011\u00106\u001a\u00028\u00008F¢\u0006\u0006\u001a\u0004\b7\u0010!R\u0011\u00108\u001a\u00028\u00008F¢\u0006\u0006\u001a\u0004\b9\u0010!R\u0011\u0010:\u001a\u00028\u00018F¢\u0006\u0006\u001a\u0004\b;\u0010<R\u0012\u0010\b\u001a\u0004\u0018\u00018\u0000X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\"¨\u0006Y"}, d2 = {"Landroidx/compose/animation/core/Animatable;", "T", "V", "Landroidx/compose/animation/core/AnimationVector;", "", "initialValue", "typeConverter", "Landroidx/compose/animation/core/TwoWayConverter;", "visibilityThreshold", "(Ljava/lang/Object;Landroidx/compose/animation/core/TwoWayConverter;Ljava/lang/Object;)V", "label", "", "(Ljava/lang/Object;Landroidx/compose/animation/core/TwoWayConverter;Ljava/lang/Object;Ljava/lang/String;)V", "defaultSpringSpec", "Landroidx/compose/animation/core/SpringSpec;", "getDefaultSpringSpec$animation_core_release", "()Landroidx/compose/animation/core/SpringSpec;", "internalState", "Landroidx/compose/animation/core/AnimationState;", "getInternalState$animation_core_release", "()Landroidx/compose/animation/core/AnimationState;", "<set-?>", "", "isRunning", "()Z", "setRunning", "(Z)V", "isRunning$delegate", "Landroidx/compose/runtime/MutableState;", "getLabel", "()Ljava/lang/String;", "lowerBound", "getLowerBound", "()Ljava/lang/Object;", "Ljava/lang/Object;", "lowerBoundVector", "Landroidx/compose/animation/core/AnimationVector;", "mutatorMutex", "Landroidx/compose/animation/core/MutatorMutex;", "negativeInfinityBounds", "getNegativeInfinityBounds$annotations", "()V", "positiveInfinityBounds", "getPositiveInfinityBounds$annotations", "targetValue", "getTargetValue", "setTargetValue", "(Ljava/lang/Object;)V", "targetValue$delegate", "getTypeConverter", "()Landroidx/compose/animation/core/TwoWayConverter;", "upperBound", "getUpperBound", "upperBoundVector", "value", "getValue", "velocity", "getVelocity", "velocityVector", "getVelocityVector", "()Landroidx/compose/animation/core/AnimationVector;", "animateDecay", "Landroidx/compose/animation/core/AnimationResult;", "initialVelocity", "animationSpec", "Landroidx/compose/animation/core/DecayAnimationSpec;", "block", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "(Ljava/lang/Object;Landroidx/compose/animation/core/DecayAnimationSpec;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "animateTo", "Landroidx/compose/animation/core/AnimationSpec;", "(Ljava/lang/Object;Landroidx/compose/animation/core/AnimationSpec;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "asState", "Landroidx/compose/runtime/State;", "clampToBounds", "(Ljava/lang/Object;)Ljava/lang/Object;", "endAnimation", "runAnimation", "animation", "Landroidx/compose/animation/core/Animation;", "(Landroidx/compose/animation/core/Animation;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "snapTo", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "stop", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateBounds", "(Ljava/lang/Object;Ljava/lang/Object;)V", "animation-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class Animatable<T, V extends AnimationVector> {
    private final MutableState ArtificialStackFrames;
    public final AnimationState<T, V> ColorUtils;
    public T ColorUtilsCompanion;
    private final MutableState FlutterError;
    public T IsEnabledMessage;
    private final SpringSpec<T> IsEnabledMessageCompanion;
    private final String Messages_gKt;
    private V ToggleMessage;
    private final V ToggleMessageCompanion;
    private final MutatorMutex WakelockPlusApi;
    private V WakelockPlusApiCodec;
    private final V WakelockPlusApiCompanion;
    private final TwoWayConverter<T, V> WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final T WakelockPlusApiCompanionExternalSyntheticLambda1;

    public Animatable(T t, TwoWayConverter<T, V> twoWayConverter, T t2, String str) {
        AnimationVector4D animationVector4D;
        AnimationVector4D animationVector4D2;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = twoWayConverter;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = t2;
        this.Messages_gKt = str;
        AnimationState<T, V> animationState = new AnimationState<>(twoWayConverter, t, null, 0L, 0L, false, 60, null);
        this.ColorUtils = animationState;
        this.FlutterError = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(Boolean.FALSE, null, 2, null);
        this.ArtificialStackFrames = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(t, null, 2, null);
        this.WakelockPlusApi = new MutatorMutex();
        this.IsEnabledMessageCompanion = new SpringSpec<>(0.0f, 0.0f, t2, 3, null);
        V v = animationState.ToggleMessage;
        if (!(v instanceof AnimationVector1D)) {
            if (!(v instanceof AnimationVector2D)) {
                if (!(v instanceof AnimationVector3D)) {
                    animationVector4D = AnimatableKt.ColorUtils;
                } else {
                    animationVector4D = AnimatableKt.ColorUtilsCompanion;
                }
            } else {
                animationVector4D = AnimatableKt.IsEnabledMessage;
            }
        } else {
            animationVector4D = AnimatableKt.IsEnabledMessageCompanion;
        }
        Intrinsics.checkNotNull(animationVector4D, "");
        this.ToggleMessageCompanion = animationVector4D;
        V v2 = animationState.ToggleMessage;
        if (!(v2 instanceof AnimationVector1D)) {
            if (!(v2 instanceof AnimationVector2D)) {
                if (!(v2 instanceof AnimationVector3D)) {
                    animationVector4D2 = AnimatableKt.Messages_gKt;
                } else {
                    animationVector4D2 = AnimatableKt.WakelockPlusApiCompanion;
                }
            } else {
                animationVector4D2 = AnimatableKt.ToggleMessageCompanion;
            }
        } else {
            animationVector4D2 = AnimatableKt.FlutterError;
        }
        Intrinsics.checkNotNull(animationVector4D2, "");
        this.WakelockPlusApiCompanion = animationVector4D2;
        this.ToggleMessage = animationVector4D;
        this.WakelockPlusApiCodec = animationVector4D2;
    }

    public static final /* synthetic */ void FlutterError(Animatable animatable) {
        AnimationState<T, V> animationState = animatable.ColorUtils;
        animationState.ToggleMessage.ColorUtils();
        animationState.ColorUtils = Long.MIN_VALUE;
        animatable.ColorUtils(false);
    }

    public /* synthetic */ Animatable(Object obj, TwoWayConverter twoWayConverter, Object obj2, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, twoWayConverter, (i & 4) != 0 ? null : obj2, (i & 8) != 0 ? "Animatable" : str);
    }

    public final boolean IsEnabledMessageCompanion() {
        return ((Boolean) this.FlutterError.getIsEnabledMessage()).booleanValue();
    }

    public final T ColorUtils() {
        return this.ArtificialStackFrames.getIsEnabledMessage();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void IsEnabledMessageCompanion(Animatable animatable, Object obj) {
        V vInvoke;
        V vInvoke2;
        T t = animatable.ColorUtilsCompanion;
        if (obj == 0 || (vInvoke = animatable.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtilsCompanion().invoke(obj)) == null) {
            vInvoke = animatable.ToggleMessageCompanion;
        }
        if (t == null || (vInvoke2 = animatable.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtilsCompanion().invoke(t)) == null) {
            vInvoke2 = animatable.WakelockPlusApiCompanion;
        }
        int flutterError = vInvoke.getFlutterError();
        for (int i = 0; i < flutterError; i++) {
            if (vInvoke.FlutterError(i) > vInvoke2.FlutterError(i)) {
                StringBuilder sb = new StringBuilder("Lower bound must be no greater than upper bound on *all* dimensions. The provided lower bound: ");
                sb.append(vInvoke);
                sb.append(" is greater than upper bound ");
                sb.append(vInvoke2);
                sb.append(" on index ");
                sb.append(i);
                throw new IllegalStateException(sb.toString().toString());
            }
        }
        animatable.ToggleMessage = vInvoke;
        animatable.WakelockPlusApiCodec = vInvoke2;
        animatable.ColorUtilsCompanion = t;
        animatable.IsEnabledMessage = obj;
        if (animatable.IsEnabledMessageCompanion()) {
            return;
        }
        Object objColorUtilsCompanion = animatable.ColorUtilsCompanion(animatable.ColorUtils.getIsEnabledMessage());
        if (Intrinsics.areEqual(objColorUtilsCompanion, animatable.ColorUtils.getIsEnabledMessage())) {
            return;
        }
        animatable.ColorUtils.FlutterError((T) objColorUtilsCompanion);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object FlutterError(Animatable animatable, Object obj, AnimationSpec animationSpec, Object obj2, Function1 function1, Continuation continuation, int i) {
        if ((i & 2) != 0) {
            animationSpec = animatable.IsEnabledMessageCompanion;
        }
        AnimationSpec animationSpec2 = animationSpec;
        if ((i & 4) != 0) {
            obj2 = animatable.WakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError().invoke(animatable.ColorUtils.ToggleMessage);
        }
        Object obj3 = obj2;
        if ((i & 8) != 0) {
            function1 = null;
        }
        return animatable.ColorUtils(obj, animationSpec2, obj3, function1, continuation);
    }

    public final Object ColorUtils(T t, AnimationSpec<T> animationSpec, T t2, Function1<? super Animatable<T, V>, Unit> function1, Continuation<? super AnimationResult<T, V>> continuation) {
        return FlutterError(AnimationKt.ColorUtilsCompanion(animationSpec, this.WakelockPlusApiCompanionExternalSyntheticLambda0, this.ColorUtils.getIsEnabledMessage(), t, t2), t2, function1, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final T ColorUtilsCompanion(T t) {
        if (Intrinsics.areEqual(this.ToggleMessage, this.ToggleMessageCompanion) && Intrinsics.areEqual(this.WakelockPlusApiCodec, this.WakelockPlusApiCompanion)) {
            return t;
        }
        V vInvoke = this.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtilsCompanion().invoke(t);
        int flutterError = vInvoke.getFlutterError();
        boolean z = false;
        for (int i = 0; i < flutterError; i++) {
            if (vInvoke.FlutterError(i) < this.ToggleMessage.FlutterError(i) || vInvoke.FlutterError(i) > this.WakelockPlusApiCodec.FlutterError(i)) {
                vInvoke.FlutterError(i, RangesKt.coerceIn(vInvoke.FlutterError(i), this.ToggleMessage.FlutterError(i), this.WakelockPlusApiCodec.FlutterError(i)));
                z = true;
            }
        }
        return z ? this.WakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError().invoke(vInvoke) : t;
    }

    public final Object ColorUtils(T t, Continuation<? super Unit> continuation) {
        Object objIsEnabledMessageCompanion = CoroutineScopeKt.IsEnabledMessageCompanion(new MutatorMutex$mutate$2(MutatePriority.Default, this.WakelockPlusApi, new Animatable$snapTo$2(this, t, null), null), continuation);
        return objIsEnabledMessageCompanion == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objIsEnabledMessageCompanion : Unit.INSTANCE;
    }

    public final Object ColorUtilsCompanion(Continuation<? super Unit> continuation) {
        Object objIsEnabledMessageCompanion = CoroutineScopeKt.IsEnabledMessageCompanion(new MutatorMutex$mutate$2(MutatePriority.Default, this.WakelockPlusApi, new Animatable$stop$2(this, null), null), continuation);
        return objIsEnabledMessageCompanion == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objIsEnabledMessageCompanion : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ColorUtils(boolean z) {
        this.FlutterError.IsEnabledMessage(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void IsEnabledMessageCompanion(T t) {
        this.ArtificialStackFrames.IsEnabledMessage(t);
    }

    private final Object FlutterError(Animation<T, V> animation, T t, Function1<? super Animatable<T, V>, Unit> function1, Continuation<? super AnimationResult<T, V>> continuation) {
        return CoroutineScopeKt.IsEnabledMessageCompanion(new MutatorMutex$mutate$2(MutatePriority.Default, this.WakelockPlusApi, new Animatable$runAnimation$2(this, t, animation, this.ColorUtils.ColorUtils, function1, null), null), continuation);
    }

    public final TwoWayConverter<T, V> IsEnabledMessage() {
        return this.WakelockPlusApiCompanionExternalSyntheticLambda0;
    }

    public final AnimationState<T, V> ColorUtilsCompanion() {
        return this.ColorUtils;
    }
}
