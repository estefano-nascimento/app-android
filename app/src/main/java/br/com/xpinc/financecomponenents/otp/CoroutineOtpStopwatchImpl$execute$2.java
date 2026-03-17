package br.com.xpinc.financecomponenents.otp;

import br.com.xpinc.financecomponenents.otp.OtpState;
import br.com.xpinc.login.tokenlegacy.visualization.domain.model.CustomerOtp;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lbr/com/xpinc/financecomponenents/otp/OtpState;", "<anonymous>"}, k = 3, mv = {2, 0, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "OtpStopwatch.kt", FlutterError = "br.com.xpinc.financecomponenents.otp.CoroutineOtpStopwatchImpl$execute$2", IsEnabledMessage = {}, IsEnabledMessageCompanion = {}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class CoroutineOtpStopwatchImpl$execute$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super OtpState>, Object> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    final /* synthetic */ CoroutineOtpStopwatchImpl FlutterError;
    int IsEnabledMessage;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        OtpState.StopwatchPlaceholder stopwatchPlaceholder;
        int i = 2 % 2;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.IsEnabledMessage != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        int i2 = ColorUtilsCompanion + 71;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ResultKt.throwOnFailure(obj);
        CustomerOtp customerOtpBlockingGet = CoroutineOtpStopwatchImpl.IsEnabledMessage(this.FlutterError).IsEnabledMessageCompanion().blockingGet();
        if (customerOtpBlockingGet.getExpirationTime() == 30) {
            int i4 = ColorUtilsCompanion + 3;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                stopwatchPlaceholder = OtpState.TakeAction.INSTANCE;
                int i5 = 36 / 0;
            } else {
                stopwatchPlaceholder = OtpState.TakeAction.INSTANCE;
            }
        } else {
            stopwatchPlaceholder = new OtpState.StopwatchPlaceholder(customerOtpBlockingGet.getExpirationTime());
        }
        int i6 = ColorUtils + 89;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            return stopwatchPlaceholder;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private Object IsEnabledMessage(CoroutineScope coroutineScope, Continuation<? super OtpState> continuation) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 47;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Object objInvokeSuspend = ((CoroutineOtpStopwatchImpl$execute$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        if (i3 != 0) {
            int i4 = 24 / 0;
        }
        return objInvokeSuspend;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super OtpState> continuation) {
        int i = 2 % 2;
        int i2 = ColorUtils + 67;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = IsEnabledMessage(coroutineScope, continuation);
        int i4 = ColorUtilsCompanion + 99;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return objIsEnabledMessage;
        }
        throw null;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        int i = 2 % 2;
        CoroutineOtpStopwatchImpl$execute$2 coroutineOtpStopwatchImpl$execute$2 = new CoroutineOtpStopwatchImpl$execute$2(this.FlutterError, continuation);
        int i2 = ColorUtilsCompanion + 39;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 66 / 0;
        }
        return coroutineOtpStopwatchImpl$execute$2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private CoroutineOtpStopwatchImpl$execute$2(CoroutineOtpStopwatchImpl coroutineOtpStopwatchImpl, Continuation<? super CoroutineOtpStopwatchImpl$execute$2> continuation) {
        super(2, continuation);
        this.FlutterError = coroutineOtpStopwatchImpl;
    }
}
