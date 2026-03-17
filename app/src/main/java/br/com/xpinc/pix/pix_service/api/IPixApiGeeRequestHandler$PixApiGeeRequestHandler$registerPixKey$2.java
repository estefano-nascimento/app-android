package br.com.xpinc.pix.pix_service.api;

import br.com.xpinc.finance.extensions.FinanceStringExtKt;
import br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler;
import br.com.xpinc.pix.pix_service.model.RegisterPixKeyRequest;
import br.com.xpinc.pix.pix_service.model.RegisterPixKeyResponse;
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
@Metadata(d1 = {"\u0000\u0006\n\u0002\u0018\u0002\n\u0000\u0010\u0001\u001a\u00020\u0000H\n"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/RegisterPixKeyResponse;", "<anonymous>"}, k = 3, mv = {2, 0, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "PixApiGeeRequestHandler.kt", FlutterError = "br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$registerPixKey$2", IsEnabledMessage = {}, IsEnabledMessageCompanion = {95}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class IPixApiGeeRequestHandler$PixApiGeeRequestHandler$registerPixKey$2 extends SuspendLambda implements Function1<Continuation<? super RegisterPixKeyResponse>, Object> {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    int ColorUtils;
    final /* synthetic */ RegisterPixKeyRequest ColorUtilsCompanion;
    final /* synthetic */ IPixApiGeeRequestHandler.PixApiGeeRequestHandler FlutterError;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        int i = 2 % 2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.ColorUtils;
        if (i2 != 0) {
            int i3 = IsEnabledMessage;
            int i4 = i3 + 31;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i6 = i3 + 53;
            IsEnabledMessageCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                ResultKt.throwOnFailure(obj);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            Object[] objArr = {this.FlutterError};
            int iIsEnabledMessage = FinanceStringExtKt.IsEnabledMessage();
            int iIsEnabledMessage2 = FinanceStringExtKt.IsEnabledMessage();
            int iIsEnabledMessage3 = FinanceStringExtKt.IsEnabledMessage();
            this.ColorUtils = 1;
            obj = ((IPixApiGeeService) IPixApiGeeRequestHandler.PixApiGeeRequestHandler.ColorUtils(235220709, iIsEnabledMessage, objArr, FinanceStringExtKt.IsEnabledMessage(), iIsEnabledMessage2, iIsEnabledMessage3, -235220708)).ColorUtilsCompanion(this.ColorUtilsCompanion, this);
            if (obj == coroutine_suspended) {
                int i7 = IsEnabledMessage + 11;
                IsEnabledMessageCompanion = i7 % 128;
                int i8 = i7 % 2;
                return coroutine_suspended;
            }
        }
        return PixResponseKt.ColorUtilsCompanion((PixResponse) obj);
    }

    private Object IsEnabledMessageCompanion(Continuation<? super RegisterPixKeyResponse> continuation) throws Exception {
        Object objInvokeSuspend;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 119;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        IPixApiGeeRequestHandler$PixApiGeeRequestHandler$registerPixKey$2 iPixApiGeeRequestHandler$PixApiGeeRequestHandler$registerPixKey$2 = (IPixApiGeeRequestHandler$PixApiGeeRequestHandler$registerPixKey$2) create(continuation);
        if (i3 != 0) {
            objInvokeSuspend = iPixApiGeeRequestHandler$PixApiGeeRequestHandler$registerPixKey$2.invokeSuspend(Unit.INSTANCE);
            int i4 = 16 / 0;
        } else {
            objInvokeSuspend = iPixApiGeeRequestHandler$PixApiGeeRequestHandler$registerPixKey$2.invokeSuspend(Unit.INSTANCE);
        }
        int i5 = IsEnabledMessageCompanion + 29;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return objInvokeSuspend;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Continuation<? super RegisterPixKeyResponse> continuation) throws Exception {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 13;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessageCompanion = IsEnabledMessageCompanion(continuation);
        int i4 = IsEnabledMessage + 13;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return objIsEnabledMessageCompanion;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        int i = 2 % 2;
        IPixApiGeeRequestHandler$PixApiGeeRequestHandler$registerPixKey$2 iPixApiGeeRequestHandler$PixApiGeeRequestHandler$registerPixKey$2 = new IPixApiGeeRequestHandler$PixApiGeeRequestHandler$registerPixKey$2(this.FlutterError, this.ColorUtilsCompanion, continuation);
        int i2 = IsEnabledMessage + 57;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return iPixApiGeeRequestHandler$PixApiGeeRequestHandler$registerPixKey$2;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private IPixApiGeeRequestHandler$PixApiGeeRequestHandler$registerPixKey$2(IPixApiGeeRequestHandler.PixApiGeeRequestHandler pixApiGeeRequestHandler, RegisterPixKeyRequest registerPixKeyRequest, Continuation<? super IPixApiGeeRequestHandler$PixApiGeeRequestHandler$registerPixKey$2> continuation) {
        super(1, continuation);
        this.FlutterError = pixApiGeeRequestHandler;
        this.ColorUtilsCompanion = registerPixKeyRequest;
    }
}
