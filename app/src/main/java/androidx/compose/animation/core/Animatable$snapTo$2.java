package androidx.compose.animation.core;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0001H\u008a@"}, d2 = {"T", "Landroidx/compose/animation/core/AnimationVector;", "V", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "Animatable.kt", FlutterError = "androidx.compose.animation.core.Animatable$snapTo$2", IsEnabledMessage = {}, IsEnabledMessageCompanion = {}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class Animatable$snapTo$2 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    final /* synthetic */ Animatable<T, V> ColorUtilsCompanion;
    int FlutterError;
    final /* synthetic */ T IsEnabledMessage;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.FlutterError == 0) {
            ResultKt.throwOnFailure(obj);
            Animatable.FlutterError(this.ColorUtilsCompanion);
            Object objColorUtilsCompanion = this.ColorUtilsCompanion.ColorUtilsCompanion(this.IsEnabledMessage);
            this.ColorUtilsCompanion.ColorUtilsCompanion().FlutterError(objColorUtilsCompanion);
            this.ColorUtilsCompanion.IsEnabledMessageCompanion(objColorUtilsCompanion);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Continuation<? super Unit> continuation) {
        return ((Animatable$snapTo$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new Animatable$snapTo$2(this.ColorUtilsCompanion, this.IsEnabledMessage, continuation);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    Animatable$snapTo$2(Animatable<T, V> animatable, T t, Continuation<? super Animatable$snapTo$2> continuation) {
        super(1, continuation);
        this.ColorUtilsCompanion = animatable;
        this.IsEnabledMessage = t;
    }
}
