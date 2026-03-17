package br.com.xp.carteira.splash.presentation;

import br.com.xpinc.mobile.commons.rasp.domain.model.RaspDetectionReport;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.rx2.RxConvertKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0000H\n"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lbr/com/xpinc/mobile/commons/rasp/domain/model/RaspDetectionReport;", "kotlin.jvm.PlatformType", "<anonymous>"}, k = 3, mv = {2, 0, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "SplashActivity.kt", FlutterError = "br.com.xp.carteira.splash.presentation.SplashActivity$startListeningRaspCallback$report$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {176}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class SplashActivity$startListeningRaspCallback$report$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super RaspDetectionReport>, Object> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    final /* synthetic */ SplashActivity ColorUtils;
    int FlutterError;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i = 2 % 2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.FlutterError;
        if (i2 != 0) {
            int i3 = IsEnabledMessageCompanion + 29;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 == 0 ? i2 != 1 : i2 != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            this.FlutterError = 1;
            obj = FlowKt.FlutterError(RxConvertKt.FlutterError(SplashActivity.access$getMustRedirectToCallback$p(this.ColorUtils)), (Continuation) this);
            if (obj == coroutine_suspended) {
                int i4 = ColorUtilsCompanion + 111;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    return coroutine_suspended;
                }
                throw null;
            }
        }
        return obj;
    }

    private Object IsEnabledMessageCompanion(CoroutineScope coroutineScope, Continuation<? super RaspDetectionReport> continuation) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 83;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object objInvokeSuspend = ((SplashActivity$startListeningRaspCallback$report$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        if (i3 != 0) {
            int i4 = 2 / 0;
        }
        int i5 = IsEnabledMessageCompanion + 15;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return objInvokeSuspend;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super RaspDetectionReport> continuation) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 79;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessageCompanion = IsEnabledMessageCompanion(coroutineScope, continuation);
        if (i3 == 0) {
            int i4 = 10 / 0;
        }
        return objIsEnabledMessageCompanion;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        int i = 2 % 2;
        SplashActivity$startListeningRaspCallback$report$1 splashActivity$startListeningRaspCallback$report$1 = new SplashActivity$startListeningRaspCallback$report$1(this.ColorUtils, continuation);
        int i2 = ColorUtilsCompanion + 7;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return splashActivity$startListeningRaspCallback$report$1;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SplashActivity$startListeningRaspCallback$report$1(SplashActivity splashActivity, Continuation<? super SplashActivity$startListeningRaspCallback$report$1> continuation) {
        super(2, continuation);
        this.ColorUtils = splashActivity;
    }
}
