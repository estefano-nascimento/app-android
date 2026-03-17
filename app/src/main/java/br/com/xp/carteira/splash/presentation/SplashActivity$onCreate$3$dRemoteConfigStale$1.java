package br.com.xp.carteira.splash.presentation;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {2, 0, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "SplashActivity.kt", FlutterError = "br.com.xp.carteira.splash.presentation.SplashActivity$onCreate$3$dRemoteConfigStale$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {127}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class SplashActivity$onCreate$3$dRemoteConfigStale$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    int ColorUtilsCompanion;
    final /* synthetic */ SplashActivity IsEnabledMessage;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 15;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = this.ColorUtilsCompanion;
        if (i4 == 0) {
            ResultKt.throwOnFailure(obj);
            this.ColorUtilsCompanion = 1;
            if (this.IsEnabledMessage.getPresenter().validateRemoteConfig(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i5 = FlutterError + 79;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    private Object FlutterError(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        int i = 2 % 2;
        int i2 = FlutterError + 17;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object objInvokeSuspend = ((SplashActivity$onCreate$3$dRemoteConfigStale$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        int i4 = IsEnabledMessageCompanion + 1;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 91 / 0;
        }
        return objInvokeSuspend;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 117;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Object objFlutterError = FlutterError(coroutineScope, continuation);
        int i4 = FlutterError + 121;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return objFlutterError;
        }
        throw null;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        int i = 2 % 2;
        SplashActivity$onCreate$3$dRemoteConfigStale$1 splashActivity$onCreate$3$dRemoteConfigStale$1 = new SplashActivity$onCreate$3$dRemoteConfigStale$1(this.IsEnabledMessage, continuation);
        int i2 = IsEnabledMessageCompanion + 41;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 73 / 0;
        }
        return splashActivity$onCreate$3$dRemoteConfigStale$1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SplashActivity$onCreate$3$dRemoteConfigStale$1(SplashActivity splashActivity, Continuation<? super SplashActivity$onCreate$3$dRemoteConfigStale$1> continuation) {
        super(2, continuation);
        this.IsEnabledMessage = splashActivity;
    }
}
