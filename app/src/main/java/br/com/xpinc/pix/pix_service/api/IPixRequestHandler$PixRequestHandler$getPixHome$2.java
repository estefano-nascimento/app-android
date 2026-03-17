package br.com.xpinc.pix.pix_service.api;

import br.com.xpinc.pix.pix_service.api.IPixRequestHandler;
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

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0002\u0018\u0002\n\u0000\u0010\u0001\u001a\u00020\u0000H\n"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/HomePixResponse;", "<anonymous>"}, k = 3, mv = {2, 0, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "PixRequestHandler.kt", FlutterError = "br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$getPixHome$2", IsEnabledMessage = {}, IsEnabledMessageCompanion = {142}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class IPixRequestHandler$PixRequestHandler$getPixHome$2 extends SuspendLambda implements Function1<Continuation<? super HomePixResponse>, Object> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    int ColorUtils;
    final /* synthetic */ IPixRequestHandler.PixRequestHandler FlutterError;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        int i = 2 % 2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.ColorUtils;
        if (i2 != 0) {
            int i3 = ColorUtilsCompanion + 49;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 == 0 ? i2 != 1 : i2 != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            int i4 = ColorUtilsCompanion + 43;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        } else {
            ResultKt.throwOnFailure(obj);
            this.ColorUtils = 1;
            obj = IPixRequestHandler.PixRequestHandler.ColorUtils(this.FlutterError).ColorUtils(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return PixResponseKt.ColorUtilsCompanion((PixResponse) obj);
    }

    private Object FlutterError(Continuation<? super HomePixResponse> continuation) throws Exception {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 81;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object objInvokeSuspend = ((IPixRequestHandler$PixRequestHandler$getPixHome$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
        int i4 = ColorUtilsCompanion + 87;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return objInvokeSuspend;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Continuation<? super HomePixResponse> continuation) throws Exception {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 87;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object objFlutterError = FlutterError(continuation);
        int i4 = ColorUtilsCompanion + 13;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 7 / 0;
        }
        return objFlutterError;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        int i = 2 % 2;
        IPixRequestHandler$PixRequestHandler$getPixHome$2 iPixRequestHandler$PixRequestHandler$getPixHome$2 = new IPixRequestHandler$PixRequestHandler$getPixHome$2(this.FlutterError, continuation);
        int i2 = IsEnabledMessageCompanion + 91;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 23 / 0;
        }
        return iPixRequestHandler$PixRequestHandler$getPixHome$2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private IPixRequestHandler$PixRequestHandler$getPixHome$2(IPixRequestHandler.PixRequestHandler pixRequestHandler, Continuation<? super IPixRequestHandler$PixRequestHandler$getPixHome$2> continuation) {
        super(1, continuation);
        this.FlutterError = pixRequestHandler;
    }
}
