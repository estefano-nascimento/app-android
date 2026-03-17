package br.com.xpinc.pix.pix_service.api;

import br.com.xpinc.pix.pix_service.api.IPixRequestHandler;
import br.com.xpinc.pix.pix_service.model.BankDataRequest;
import br.com.xpinc.pix.pix_service.model.CreateByBankAccountResponse;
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

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0002\u0018\u0002\n\u0000\u0010\u0001\u001a\u00020\u0000H\n"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/CreateByBankAccountResponse;", "<anonymous>"}, k = 3, mv = {2, 0, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "PixRequestHandler.kt", FlutterError = "br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$createByBankAccount$2", IsEnabledMessage = {}, IsEnabledMessageCompanion = {243}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class IPixRequestHandler$PixRequestHandler$createByBankAccount$2 extends SuspendLambda implements Function1<Continuation<? super CreateByBankAccountResponse>, Object> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    final /* synthetic */ IPixRequestHandler.PixRequestHandler FlutterError;
    final /* synthetic */ BankDataRequest IsEnabledMessage;
    int IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        int i = 2 % 2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.IsEnabledMessageCompanion;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            this.IsEnabledMessageCompanion = 1;
            obj = IPixRequestHandler.PixRequestHandler.ColorUtils(this.FlutterError).IsEnabledMessageCompanion(this.IsEnabledMessage.clearNonDigits(), this);
            if (obj == coroutine_suspended) {
                int i3 = ColorUtilsCompanion + 69;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i5 = ColorUtilsCompanion + 47;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                ResultKt.throwOnFailure(obj);
                int i6 = 10 / 0;
            } else {
                ResultKt.throwOnFailure(obj);
            }
        }
        return PixResponseKt.ColorUtilsCompanion((PixResponse) obj);
    }

    private Object FlutterError(Continuation<? super CreateByBankAccountResponse> continuation) throws Exception {
        int i = 2 % 2;
        int i2 = ColorUtils + 83;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        IPixRequestHandler$PixRequestHandler$createByBankAccount$2 iPixRequestHandler$PixRequestHandler$createByBankAccount$2 = (IPixRequestHandler$PixRequestHandler$createByBankAccount$2) create(continuation);
        if (i3 != 0) {
            return iPixRequestHandler$PixRequestHandler$createByBankAccount$2.invokeSuspend(Unit.INSTANCE);
        }
        iPixRequestHandler$PixRequestHandler$createByBankAccount$2.invokeSuspend(Unit.INSTANCE);
        throw null;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Continuation<? super CreateByBankAccountResponse> continuation) throws Exception {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 5;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Object objFlutterError = FlutterError(continuation);
        int i4 = ColorUtilsCompanion + 47;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return objFlutterError;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        int i = 2 % 2;
        IPixRequestHandler$PixRequestHandler$createByBankAccount$2 iPixRequestHandler$PixRequestHandler$createByBankAccount$2 = new IPixRequestHandler$PixRequestHandler$createByBankAccount$2(this.FlutterError, this.IsEnabledMessage, continuation);
        int i2 = ColorUtilsCompanion + 65;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 85 / 0;
        }
        return iPixRequestHandler$PixRequestHandler$createByBankAccount$2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private IPixRequestHandler$PixRequestHandler$createByBankAccount$2(IPixRequestHandler.PixRequestHandler pixRequestHandler, BankDataRequest bankDataRequest, Continuation<? super IPixRequestHandler$PixRequestHandler$createByBankAccount$2> continuation) {
        super(1, continuation);
        this.FlutterError = pixRequestHandler;
        this.IsEnabledMessage = bankDataRequest;
    }
}
