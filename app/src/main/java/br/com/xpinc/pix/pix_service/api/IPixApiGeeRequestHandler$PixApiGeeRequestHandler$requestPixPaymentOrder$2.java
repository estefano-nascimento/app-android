package br.com.xpinc.pix.pix_service.api;

import br.com.xpinc.finance.extensions.FinanceStringExtKt;
import br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler;
import br.com.xpinc.pix.pix_service.model.ConfirmationResponse;
import br.com.xpinc.pix.pix_service.model.PixPaymentOrderRequestV2;
import br.com.xpinc.pix.pix_service.model.base.PixResponse;
import br.com.xpinc.pix.pix_service.model.base.PixResponseKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0002\u0018\u0002\n\u0000\u0010\u0001\u001a\u00020\u0000H\n"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/ConfirmationResponse;", "<anonymous>"}, k = 3, mv = {2, 0, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "PixApiGeeRequestHandler.kt", FlutterError = "br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$requestPixPaymentOrder$2", IsEnabledMessage = {}, IsEnabledMessageCompanion = {221}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class IPixApiGeeRequestHandler$PixApiGeeRequestHandler$requestPixPaymentOrder$2 extends SuspendLambda implements Function1<Continuation<? super ConfirmationResponse>, Object> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    final /* synthetic */ PixPaymentOrderRequestV2 ColorUtils;
    final /* synthetic */ IPixApiGeeRequestHandler.PixApiGeeRequestHandler FlutterError;
    int IsEnabledMessage;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        int i = 2 % 2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.IsEnabledMessage;
        if (i2 != 0) {
            int i3 = IsEnabledMessageCompanion + 11;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            Object[] objArr = {this.FlutterError};
            int iIsEnabledMessage = FinanceStringExtKt.IsEnabledMessage();
            int iIsEnabledMessage2 = FinanceStringExtKt.IsEnabledMessage();
            int iIsEnabledMessage3 = FinanceStringExtKt.IsEnabledMessage();
            this.IsEnabledMessage = 1;
            obj = ((IPixApiGeeService) IPixApiGeeRequestHandler.PixApiGeeRequestHandler.ColorUtils(235220709, iIsEnabledMessage, objArr, FinanceStringExtKt.IsEnabledMessage(), iIsEnabledMessage2, iIsEnabledMessage3, -235220708)).ColorUtilsCompanion(this.ColorUtils, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Object objColorUtilsCompanion = PixResponseKt.ColorUtilsCompanion((PixResponse) obj);
        int i5 = ColorUtilsCompanion + 5;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return objColorUtilsCompanion;
        }
        throw null;
    }

    private Object IsEnabledMessage(Continuation<? super ConfirmationResponse> continuation) throws Exception {
        Object objInvokeSuspend;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 101;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        IPixApiGeeRequestHandler$PixApiGeeRequestHandler$requestPixPaymentOrder$2 iPixApiGeeRequestHandler$PixApiGeeRequestHandler$requestPixPaymentOrder$2 = (IPixApiGeeRequestHandler$PixApiGeeRequestHandler$requestPixPaymentOrder$2) create(continuation);
        if (i3 != 0) {
            objInvokeSuspend = iPixApiGeeRequestHandler$PixApiGeeRequestHandler$requestPixPaymentOrder$2.invokeSuspend(Unit.INSTANCE);
            int i4 = 79 / 0;
        } else {
            objInvokeSuspend = iPixApiGeeRequestHandler$PixApiGeeRequestHandler$requestPixPaymentOrder$2.invokeSuspend(Unit.INSTANCE);
        }
        int i5 = IsEnabledMessageCompanion + 51;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return objInvokeSuspend;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Continuation<? super ConfirmationResponse> continuation) throws Exception {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 3;
        ColorUtilsCompanion = i2 % 128;
        Continuation<? super ConfirmationResponse> continuation2 = continuation;
        if (i2 % 2 != 0) {
            IsEnabledMessage(continuation2);
            throw null;
        }
        Object objIsEnabledMessage = IsEnabledMessage(continuation2);
        int i3 = IsEnabledMessageCompanion + 109;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return objIsEnabledMessage;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        int i = 2 % 2;
        IPixApiGeeRequestHandler$PixApiGeeRequestHandler$requestPixPaymentOrder$2 iPixApiGeeRequestHandler$PixApiGeeRequestHandler$requestPixPaymentOrder$2 = new IPixApiGeeRequestHandler$PixApiGeeRequestHandler$requestPixPaymentOrder$2(this.FlutterError, this.ColorUtils, continuation);
        int i2 = ColorUtilsCompanion + 33;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return iPixApiGeeRequestHandler$PixApiGeeRequestHandler$requestPixPaymentOrder$2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private IPixApiGeeRequestHandler$PixApiGeeRequestHandler$requestPixPaymentOrder$2(IPixApiGeeRequestHandler.PixApiGeeRequestHandler pixApiGeeRequestHandler, PixPaymentOrderRequestV2 pixPaymentOrderRequestV2, Continuation<? super IPixApiGeeRequestHandler$PixApiGeeRequestHandler$requestPixPaymentOrder$2> continuation) {
        super(1, continuation);
        this.FlutterError = pixApiGeeRequestHandler;
        this.ColorUtils = pixPaymentOrderRequestV2;
    }
}
