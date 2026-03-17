package br.com.xpinc.pix.pix_service.api;

import br.com.xpinc.finance.extensions.FinanceStringExtKt;
import br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler;
import br.com.xpinc.pix.pix_service.model.KeyUserDataInfoResponse;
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
@Metadata(d1 = {"\u0000\u0006\n\u0002\u0018\u0002\n\u0000\u0010\u0001\u001a\u00020\u0000H\n"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/KeyUserDataInfoResponse;", "<anonymous>"}, k = 3, mv = {2, 0, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "PixApiGeeRequestHandler.kt", FlutterError = "br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$getKeyInfo$2", IsEnabledMessage = {}, IsEnabledMessageCompanion = {176}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class IPixApiGeeRequestHandler$PixApiGeeRequestHandler$getKeyInfo$2 extends SuspendLambda implements Function1<Continuation<? super KeyUserDataInfoResponse>, Object> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    final /* synthetic */ String ColorUtils;
    final /* synthetic */ IPixApiGeeRequestHandler.PixApiGeeRequestHandler FlutterError;
    int IsEnabledMessage;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 59;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            throw null;
        }
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = this.IsEnabledMessage;
        if (i3 != 0) {
            int i4 = ColorUtilsCompanion + 13;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            int i6 = ColorUtilsCompanion + 39;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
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
        return PixResponseKt.ColorUtilsCompanion((PixResponse) obj);
    }

    private Object IsEnabledMessageCompanion(Continuation<? super KeyUserDataInfoResponse> continuation) throws Exception {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 15;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object objInvokeSuspend = ((IPixApiGeeRequestHandler$PixApiGeeRequestHandler$getKeyInfo$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
        int i4 = ColorUtilsCompanion + 107;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return objInvokeSuspend;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Continuation<? super KeyUserDataInfoResponse> continuation) throws Exception {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 75;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessageCompanion = IsEnabledMessageCompanion(continuation);
        if (i3 != 0) {
            int i4 = 37 / 0;
        }
        int i5 = IsEnabledMessageCompanion + 17;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return objIsEnabledMessageCompanion;
        }
        throw null;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        int i = 2 % 2;
        IPixApiGeeRequestHandler$PixApiGeeRequestHandler$getKeyInfo$2 iPixApiGeeRequestHandler$PixApiGeeRequestHandler$getKeyInfo$2 = new IPixApiGeeRequestHandler$PixApiGeeRequestHandler$getKeyInfo$2(this.FlutterError, this.ColorUtils, continuation);
        int i2 = IsEnabledMessageCompanion + 63;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return iPixApiGeeRequestHandler$PixApiGeeRequestHandler$getKeyInfo$2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private IPixApiGeeRequestHandler$PixApiGeeRequestHandler$getKeyInfo$2(IPixApiGeeRequestHandler.PixApiGeeRequestHandler pixApiGeeRequestHandler, String str, Continuation<? super IPixApiGeeRequestHandler$PixApiGeeRequestHandler$getKeyInfo$2> continuation) {
        super(1, continuation);
        this.FlutterError = pixApiGeeRequestHandler;
        this.ColorUtils = str;
    }
}
