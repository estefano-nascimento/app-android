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
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "SplashActivity.kt", FlutterError = "br.com.xp.carteira.splash.presentation.SplashActivity$onCreate$3$dAppsFlyerSendPush$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class SplashActivity$onCreate$3$dAppsFlyerSendPush$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    int ColorUtils;
    final /* synthetic */ SplashActivity ColorUtilsCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 87;
        IsEnabledMessage = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 != 0) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            obj2.hashCode();
            throw null;
        }
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.ColorUtils != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        int i3 = IsEnabledMessage + 29;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        ResultKt.throwOnFailure(obj);
        this.ColorUtilsCompanion.getAppsFlyerLib().sendPushNotificationData(this.ColorUtilsCompanion);
        Unit unit = Unit.INSTANCE;
        if (i4 != 0) {
            return unit;
        }
        throw null;
    }

    private Object ColorUtils(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 109;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Object objInvokeSuspend = ((SplashActivity$onCreate$3$dAppsFlyerSendPush$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        int i4 = FlutterError + 11;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return objInvokeSuspend;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Object objColorUtils = ColorUtils(coroutineScope, continuation);
        if (i3 == 0) {
            int i4 = 90 / 0;
        }
        return objColorUtils;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        int i = 2 % 2;
        SplashActivity$onCreate$3$dAppsFlyerSendPush$1 splashActivity$onCreate$3$dAppsFlyerSendPush$1 = new SplashActivity$onCreate$3$dAppsFlyerSendPush$1(this.ColorUtilsCompanion, continuation);
        int i2 = IsEnabledMessage + 65;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return splashActivity$onCreate$3$dAppsFlyerSendPush$1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SplashActivity$onCreate$3$dAppsFlyerSendPush$1(SplashActivity splashActivity, Continuation<? super SplashActivity$onCreate$3$dAppsFlyerSendPush$1> continuation) {
        super(2, continuation);
        this.ColorUtilsCompanion = splashActivity;
    }
}
