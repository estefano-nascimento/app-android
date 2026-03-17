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
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "SplashActivity.kt", FlutterError = "br.com.xp.carteira.splash.presentation.SplashActivity$onCreate$3$dSecurityCheck$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class SplashActivity$onCreate$3$dSecurityCheck$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    int ColorUtilsCompanion;
    final /* synthetic */ SplashActivity IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i = 2 % 2;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.ColorUtilsCompanion != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        int i2 = IsEnabledMessage + 7;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ResultKt.throwOnFailure(obj);
        SplashActivity.access$securityCheck(this.IsEnabledMessageCompanion);
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessage + 49;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private Object ColorUtilsCompanion(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) throws Throwable {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 107;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        SplashActivity$onCreate$3$dSecurityCheck$1 splashActivity$onCreate$3$dSecurityCheck$1 = (SplashActivity$onCreate$3$dSecurityCheck$1) create(coroutineScope, continuation);
        Unit unit = Unit.INSTANCE;
        if (i3 != 0) {
            splashActivity$onCreate$3$dSecurityCheck$1.invokeSuspend(unit);
            obj.hashCode();
            throw null;
        }
        Object objInvokeSuspend = splashActivity$onCreate$3$dSecurityCheck$1.invokeSuspend(unit);
        int i4 = FlutterError + 19;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return objInvokeSuspend;
        }
        throw null;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) throws Throwable {
        int i = 2 % 2;
        int i2 = FlutterError + 71;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Object objColorUtilsCompanion = ColorUtilsCompanion(coroutineScope, continuation);
        int i4 = FlutterError + 103;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return objColorUtilsCompanion;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        int i = 2 % 2;
        SplashActivity$onCreate$3$dSecurityCheck$1 splashActivity$onCreate$3$dSecurityCheck$1 = new SplashActivity$onCreate$3$dSecurityCheck$1(this.IsEnabledMessageCompanion, continuation);
        int i2 = IsEnabledMessage + 101;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 29 / 0;
        }
        return splashActivity$onCreate$3$dSecurityCheck$1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SplashActivity$onCreate$3$dSecurityCheck$1(SplashActivity splashActivity, Continuation<? super SplashActivity$onCreate$3$dSecurityCheck$1> continuation) {
        super(2, continuation);
        this.IsEnabledMessageCompanion = splashActivity;
    }
}
