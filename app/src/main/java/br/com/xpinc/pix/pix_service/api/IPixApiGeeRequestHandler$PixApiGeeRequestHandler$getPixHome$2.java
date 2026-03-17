package br.com.xpinc.pix.pix_service.api;

import br.com.xpinc.finance.extensions.FinanceStringExtKt;
import br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler;
import br.com.xpinc.pix.pix_service.model.HomePixResponse;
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
@Metadata(d1 = {"\u0000\u0006\n\u0002\u0018\u0002\n\u0000\u0010\u0001\u001a\u00020\u0000H\n"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/HomePixResponse;", "<anonymous>"}, k = 3, mv = {2, 0, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "PixApiGeeRequestHandler.kt", FlutterError = "br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$getPixHome$2", IsEnabledMessage = {}, IsEnabledMessageCompanion = {106}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class IPixApiGeeRequestHandler$PixApiGeeRequestHandler$getPixHome$2 extends SuspendLambda implements Function1<Continuation<? super HomePixResponse>, Object> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    int ColorUtilsCompanion;
    final /* synthetic */ IPixApiGeeRequestHandler.PixApiGeeRequestHandler FlutterError;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        int i = 2 % 2;
        int i2 = ColorUtils + 35;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = this.ColorUtilsCompanion;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            Object[] objArr = {this.FlutterError};
            int iIsEnabledMessage = FinanceStringExtKt.IsEnabledMessage();
            int iIsEnabledMessage2 = FinanceStringExtKt.IsEnabledMessage();
            int iIsEnabledMessage3 = FinanceStringExtKt.IsEnabledMessage();
            this.ColorUtilsCompanion = 1;
            obj = ((IPixApiGeeService) IPixApiGeeRequestHandler.PixApiGeeRequestHandler.ColorUtils(235220709, iIsEnabledMessage, objArr, FinanceStringExtKt.IsEnabledMessage(), iIsEnabledMessage2, iIsEnabledMessage3, -235220708)).ColorUtils(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i4 = IsEnabledMessageCompanion + 15;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            ResultKt.throwOnFailure(obj);
        }
        return PixResponseKt.ColorUtilsCompanion((PixResponse) obj);
    }

    private Object IsEnabledMessageCompanion(Continuation<? super HomePixResponse> continuation) throws Exception {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 21;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        IPixApiGeeRequestHandler$PixApiGeeRequestHandler$getPixHome$2 iPixApiGeeRequestHandler$PixApiGeeRequestHandler$getPixHome$2 = (IPixApiGeeRequestHandler$PixApiGeeRequestHandler$getPixHome$2) create(continuation);
        if (i3 != 0) {
            iPixApiGeeRequestHandler$PixApiGeeRequestHandler$getPixHome$2.invokeSuspend(Unit.INSTANCE);
            obj.hashCode();
            throw null;
        }
        Object objInvokeSuspend = iPixApiGeeRequestHandler$PixApiGeeRequestHandler$getPixHome$2.invokeSuspend(Unit.INSTANCE);
        int i4 = ColorUtils + 103;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return objInvokeSuspend;
        }
        throw null;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Continuation<? super HomePixResponse> continuation) throws Exception {
        int i = 2 % 2;
        int i2 = ColorUtils + 103;
        IsEnabledMessageCompanion = i2 % 128;
        Continuation<? super HomePixResponse> continuation2 = continuation;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion(continuation2);
        }
        IsEnabledMessageCompanion(continuation2);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        int i = 2 % 2;
        IPixApiGeeRequestHandler$PixApiGeeRequestHandler$getPixHome$2 iPixApiGeeRequestHandler$PixApiGeeRequestHandler$getPixHome$2 = new IPixApiGeeRequestHandler$PixApiGeeRequestHandler$getPixHome$2(this.FlutterError, continuation);
        int i2 = IsEnabledMessageCompanion + 121;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return iPixApiGeeRequestHandler$PixApiGeeRequestHandler$getPixHome$2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private IPixApiGeeRequestHandler$PixApiGeeRequestHandler$getPixHome$2(IPixApiGeeRequestHandler.PixApiGeeRequestHandler pixApiGeeRequestHandler, Continuation<? super IPixApiGeeRequestHandler$PixApiGeeRequestHandler$getPixHome$2> continuation) {
        super(1, continuation);
        this.FlutterError = pixApiGeeRequestHandler;
    }
}
