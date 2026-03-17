package br.com.xpinc.pix.pix_service.api;

import br.com.xpinc.pix.pix_service.api.IPixRequestHandler;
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

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0002\u0018\u0002\n\u0000\u0010\u0001\u001a\u00020\u0000H\n"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/RegisterPixKeyResponse;", "<anonymous>"}, k = 3, mv = {2, 0, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "PixRequestHandler.kt", FlutterError = "br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$registerPixKey$2", IsEnabledMessage = {}, IsEnabledMessageCompanion = {131}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class IPixRequestHandler$PixRequestHandler$registerPixKey$2 extends SuspendLambda implements Function1<Continuation<? super RegisterPixKeyResponse>, Object> {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    final /* synthetic */ IPixRequestHandler.PixRequestHandler ColorUtils;
    int ColorUtilsCompanion;
    final /* synthetic */ RegisterPixKeyRequest FlutterError;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        int i = 2 % 2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.ColorUtilsCompanion;
        if (i2 != 0) {
            int i3 = IsEnabledMessage + 67;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 == 0 ? i2 != 1 : i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            this.ColorUtilsCompanion = 1;
            obj = IPixRequestHandler.PixRequestHandler.ColorUtils(this.ColorUtils).ColorUtils(this.FlutterError, this);
            if (obj == coroutine_suspended) {
                int i4 = IsEnabledMessage + 55;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    return coroutine_suspended;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }
        return PixResponseKt.ColorUtilsCompanion((PixResponse) obj);
    }

    private Object ColorUtils(Continuation<? super RegisterPixKeyResponse> continuation) throws Exception {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 9;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Object objInvokeSuspend = ((IPixRequestHandler$PixRequestHandler$registerPixKey$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
        int i4 = IsEnabledMessageCompanion + 29;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 26 / 0;
        }
        return objInvokeSuspend;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Continuation<? super RegisterPixKeyResponse> continuation) throws Exception {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 91;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Object objColorUtils = ColorUtils(continuation);
        int i4 = IsEnabledMessage + 95;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return objColorUtils;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        int i = 2 % 2;
        IPixRequestHandler$PixRequestHandler$registerPixKey$2 iPixRequestHandler$PixRequestHandler$registerPixKey$2 = new IPixRequestHandler$PixRequestHandler$registerPixKey$2(this.ColorUtils, this.FlutterError, continuation);
        int i2 = IsEnabledMessageCompanion + 3;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return iPixRequestHandler$PixRequestHandler$registerPixKey$2;
        }
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private IPixRequestHandler$PixRequestHandler$registerPixKey$2(IPixRequestHandler.PixRequestHandler pixRequestHandler, RegisterPixKeyRequest registerPixKeyRequest, Continuation<? super IPixRequestHandler$PixRequestHandler$registerPixKey$2> continuation) {
        super(1, continuation);
        this.ColorUtils = pixRequestHandler;
        this.FlutterError = registerPixKeyRequest;
    }
}
