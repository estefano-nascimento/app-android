package br.com.xpinc.pix.pix_service.api;

import br.com.xpinc.finance.extensions.FinanceStringExtKt;
import br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler;
import br.com.xpinc.pix.pix_service.model.BankDataRequest;
import br.com.xpinc.pix.pix_service.model.CreateByBankAccountResponseV2;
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
@Metadata(d1 = {"\u0000\u0006\n\u0002\u0018\u0002\n\u0000\u0010\u0001\u001a\u00020\u0000H\n"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/CreateByBankAccountResponseV2;", "<anonymous>"}, k = 3, mv = {2, 0, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "PixApiGeeRequestHandler.kt", FlutterError = "br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$createPixByBankAccount$2", IsEnabledMessage = {}, IsEnabledMessageCompanion = {229}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class IPixApiGeeRequestHandler$PixApiGeeRequestHandler$createPixByBankAccount$2 extends SuspendLambda implements Function1<Continuation<? super CreateByBankAccountResponseV2>, Object> {
    private static int ColorUtils = 1;
    private static int FlutterError;
    final /* synthetic */ IPixApiGeeRequestHandler.PixApiGeeRequestHandler ColorUtilsCompanion;
    final /* synthetic */ BankDataRequest IsEnabledMessage;
    int IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        int i = 2 % 2;
        int i2 = FlutterError + 47;
        ColorUtils = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 == 0) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            obj2.hashCode();
            throw null;
        }
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = this.IsEnabledMessageCompanion;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            Object[] objArr = {this.ColorUtilsCompanion};
            int iIsEnabledMessage = FinanceStringExtKt.IsEnabledMessage();
            int iIsEnabledMessage2 = FinanceStringExtKt.IsEnabledMessage();
            int iIsEnabledMessage3 = FinanceStringExtKt.IsEnabledMessage();
            this.IsEnabledMessageCompanion = 1;
            obj = ((IPixApiGeeService) IPixApiGeeRequestHandler.PixApiGeeRequestHandler.ColorUtils(235220709, iIsEnabledMessage, objArr, FinanceStringExtKt.IsEnabledMessage(), iIsEnabledMessage2, iIsEnabledMessage3, -235220708)).FlutterError(this.IsEnabledMessage.clearNonDigits(), this);
            if (obj == coroutine_suspended) {
                int i4 = ColorUtils + 13;
                FlutterError = i4 % 128;
                if (i4 % 2 == 0) {
                    return coroutine_suspended;
                }
                obj2.hashCode();
                throw null;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return PixResponseKt.ColorUtilsCompanion((PixResponse) obj);
    }

    private Object FlutterError(Continuation<? super CreateByBankAccountResponseV2> continuation) throws Exception {
        int i = 2 % 2;
        int i2 = FlutterError + 21;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        IPixApiGeeRequestHandler$PixApiGeeRequestHandler$createPixByBankAccount$2 iPixApiGeeRequestHandler$PixApiGeeRequestHandler$createPixByBankAccount$2 = (IPixApiGeeRequestHandler$PixApiGeeRequestHandler$createPixByBankAccount$2) create(continuation);
        if (i3 != 0) {
            return iPixApiGeeRequestHandler$PixApiGeeRequestHandler$createPixByBankAccount$2.invokeSuspend(Unit.INSTANCE);
        }
        iPixApiGeeRequestHandler$PixApiGeeRequestHandler$createPixByBankAccount$2.invokeSuspend(Unit.INSTANCE);
        throw null;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Continuation<? super CreateByBankAccountResponseV2> continuation) throws Exception {
        int i = 2 % 2;
        int i2 = FlutterError + 51;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Object objFlutterError = FlutterError(continuation);
        int i4 = ColorUtils + 105;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return objFlutterError;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        int i = 2 % 2;
        IPixApiGeeRequestHandler$PixApiGeeRequestHandler$createPixByBankAccount$2 iPixApiGeeRequestHandler$PixApiGeeRequestHandler$createPixByBankAccount$2 = new IPixApiGeeRequestHandler$PixApiGeeRequestHandler$createPixByBankAccount$2(this.ColorUtilsCompanion, this.IsEnabledMessage, continuation);
        int i2 = FlutterError + 45;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return iPixApiGeeRequestHandler$PixApiGeeRequestHandler$createPixByBankAccount$2;
        }
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private IPixApiGeeRequestHandler$PixApiGeeRequestHandler$createPixByBankAccount$2(IPixApiGeeRequestHandler.PixApiGeeRequestHandler pixApiGeeRequestHandler, BankDataRequest bankDataRequest, Continuation<? super IPixApiGeeRequestHandler$PixApiGeeRequestHandler$createPixByBankAccount$2> continuation) {
        super(1, continuation);
        this.ColorUtilsCompanion = pixApiGeeRequestHandler;
        this.IsEnabledMessage = bankDataRequest;
    }
}
