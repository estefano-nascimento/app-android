package androidx.compose.animation.core;

import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: Add missing generic type declarations: [T, V] */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0001H\u008a@"}, d2 = {"T", "Landroidx/compose/animation/core/AnimationVector;", "V", "Landroidx/compose/animation/core/AnimationResult;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "Animatable.kt", FlutterError = "androidx.compose.animation.core.Animatable$runAnimation$2", IsEnabledMessage = {0, 0}, IsEnabledMessageCompanion = {312}, ToggleMessage = {"L$0", "L$1"}, ToggleMessageCompanion = {"endState", "clampingNeeded"})
final class Animatable$runAnimation$2<T, V> extends SuspendLambda implements Function1<Continuation<? super AnimationResult<T, V>>, Object> {
    final /* synthetic */ Animation<T, V> ColorUtils;
    final /* synthetic */ Function1<Animatable<T, V>, Unit> ColorUtilsCompanion;
    final /* synthetic */ T FlutterError;
    Object IsEnabledMessage;
    final /* synthetic */ long IsEnabledMessageCompanion;
    final /* synthetic */ Animatable<T, V> ToggleMessage;
    Object WakelockPlusApi;
    int WakelockPlusApiCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        final AnimationState animationStateColorUtilsCompanion;
        Ref.BooleanRef booleanRef;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.WakelockPlusApiCompanion;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.ToggleMessage.ColorUtilsCompanion().ToggleMessage = (V) this.ToggleMessage.IsEnabledMessage().ColorUtilsCompanion().invoke(this.FlutterError);
                this.ToggleMessage.IsEnabledMessageCompanion(this.ColorUtils.FlutterError());
                this.ToggleMessage.ColorUtils(true);
                animationStateColorUtilsCompanion = AnimationStateKt.ColorUtilsCompanion(this.ToggleMessage.ColorUtilsCompanion());
                final Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
                Animation<T, V> animation = this.ColorUtils;
                long j = this.IsEnabledMessageCompanion;
                final Animatable<T, V> animatable = this.ToggleMessage;
                final Function1<Animatable<T, V>, Unit> function1 = this.ColorUtilsCompanion;
                this.IsEnabledMessage = animationStateColorUtilsCompanion;
                this.WakelockPlusApi = booleanRef2;
                this.WakelockPlusApiCompanion = 1;
                if (SuspendAnimationKt.IsEnabledMessage(animationStateColorUtilsCompanion, animation, j, new Function1<AnimationScope<T, V>, Unit>() { // from class: androidx.compose.animation.core.Animatable$runAnimation$2.1
                    @Override // kotlin.jvm.functions.Function1
                    public final /* synthetic */ Unit invoke(Object obj2) {
                        IsEnabledMessage((AnimationScope) obj2);
                        return Unit.INSTANCE;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    public final void IsEnabledMessage(AnimationScope<T, V> animationScope) {
                        SuspendAnimationKt.IsEnabledMessage(animationScope, animatable.ColorUtilsCompanion());
                        Object objColorUtilsCompanion = animatable.ColorUtilsCompanion(animationScope.FlutterError());
                        if (Intrinsics.areEqual(objColorUtilsCompanion, animationScope.FlutterError())) {
                            Function1<Animatable<T, V>, Unit> function12 = function1;
                            if (function12 != null) {
                                function12.invoke(animatable);
                                return;
                            }
                            return;
                        }
                        animatable.ColorUtilsCompanion().FlutterError(objColorUtilsCompanion);
                        animationStateColorUtilsCompanion.FlutterError((T) objColorUtilsCompanion);
                        Function1<Animatable<T, V>, Unit> function13 = function1;
                        if (function13 != null) {
                            function13.invoke(animatable);
                        }
                        animationScope.IsEnabledMessage(false);
                        animationScope.ColorUtils.invoke();
                        booleanRef2.element = true;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }
                }, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                booleanRef = booleanRef2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                booleanRef = (Ref.BooleanRef) this.WakelockPlusApi;
                animationStateColorUtilsCompanion = (AnimationState) this.IsEnabledMessage;
                ResultKt.throwOnFailure(obj);
            }
            AnimationEndReason animationEndReason = booleanRef.element ? AnimationEndReason.BoundReached : AnimationEndReason.Finished;
            Animatable.FlutterError(this.ToggleMessage);
            return new AnimationResult(animationStateColorUtilsCompanion, animationEndReason);
        } catch (CancellationException e) {
            Animatable.FlutterError(this.ToggleMessage);
            throw e;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Object obj) {
        return ((Animatable$runAnimation$2) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new Animatable$runAnimation$2(this.ToggleMessage, this.FlutterError, this.ColorUtils, this.IsEnabledMessageCompanion, this.ColorUtilsCompanion, continuation);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    Animatable$runAnimation$2(Animatable<T, V> animatable, T t, Animation<T, V> animation, long j, Function1<? super Animatable<T, V>, Unit> function1, Continuation<? super Animatable$runAnimation$2> continuation) {
        super(1, continuation);
        this.ToggleMessage = animatable;
        this.FlutterError = t;
        this.ColorUtils = animation;
        this.IsEnabledMessageCompanion = j;
        this.ColorUtilsCompanion = function1;
    }
}
