package br.com.xpinc.pix.pix_service.api;

import br.com.xpinc.pix.pix_service.api.IPixRequestHandler;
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

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0002\u0018\u0002\n\u0000\u0010\u0001\u001a\u00020\u0000H\n"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/KeyUserDataInfoResponse;", "<anonymous>"}, k = 3, mv = {2, 0, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "PixRequestHandler.kt", FlutterError = "br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$getKeyInfo$2", IsEnabledMessage = {}, IsEnabledMessageCompanion = {158}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class IPixRequestHandler$PixRequestHandler$getKeyInfo$2 extends SuspendLambda implements Function1<Continuation<? super KeyUserDataInfoResponse>, Object> {
    private static int ColorUtils = 1;
    private static int FlutterError;
    int ColorUtilsCompanion;
    final /* synthetic */ String IsEnabledMessage;
    final /* synthetic */ IPixRequestHandler.PixRequestHandler IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        int i = 2 % 2;
        int i2 = FlutterError + 1;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = this.ColorUtilsCompanion;
        if (i4 != 0) {
            int i5 = ColorUtils + 83;
            int i6 = i5 % 128;
            FlutterError = i6;
            int i7 = i5 % 2;
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i8 = i6 + 43;
            ColorUtils = i8 % 128;
            if (i8 % 2 == 0) {
                ResultKt.throwOnFailure(obj);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            this.ColorUtilsCompanion = 1;
            obj = IPixRequestHandler.PixRequestHandler.ColorUtils(this.IsEnabledMessageCompanion).IsEnabledMessage(this.IsEnabledMessage, this);
            if (obj == coroutine_suspended) {
                int i9 = ColorUtils + 39;
                FlutterError = i9 % 128;
                int i10 = i9 % 2;
                return coroutine_suspended;
            }
        }
        return PixResponseKt.ColorUtilsCompanion((PixResponse) obj);
    }

    private Object FlutterError(Continuation<? super KeyUserDataInfoResponse> continuation) throws Exception {
        int i = 2 % 2;
        int i2 = FlutterError + 59;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Object objInvokeSuspend = ((IPixRequestHandler$PixRequestHandler$getKeyInfo$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
        int i4 = FlutterError + 79;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return objInvokeSuspend;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Continuation<? super KeyUserDataInfoResponse> continuation) throws Exception {
        int i = 2 % 2;
        int i2 = FlutterError + 103;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Object objFlutterError = FlutterError(continuation);
        int i4 = FlutterError + 27;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return objFlutterError;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        int i = 2 % 2;
        IPixRequestHandler$PixRequestHandler$getKeyInfo$2 iPixRequestHandler$PixRequestHandler$getKeyInfo$2 = new IPixRequestHandler$PixRequestHandler$getKeyInfo$2(this.IsEnabledMessageCompanion, this.IsEnabledMessage, continuation);
        int i2 = FlutterError + 121;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return iPixRequestHandler$PixRequestHandler$getKeyInfo$2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private IPixRequestHandler$PixRequestHandler$getKeyInfo$2(IPixRequestHandler.PixRequestHandler pixRequestHandler, String str, Continuation<? super IPixRequestHandler$PixRequestHandler$getKeyInfo$2> continuation) {
        super(1, continuation);
        this.IsEnabledMessageCompanion = pixRequestHandler;
        this.IsEnabledMessage = str;
    }
}
