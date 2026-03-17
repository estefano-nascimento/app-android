package br.com.xpinc.pix.pix_service.api;

import br.com.xpinc.pix.pix_service.api.IPixRequestHandler;
import br.com.xpinc.pix.pix_service.model.QrCodeDecodeRequest;
import br.com.xpinc.pix.pix_service.model.QrCodeDecodedDataResponse;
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
@Metadata(d1 = {"\u0000\u0006\n\u0002\u0018\u0002\n\u0000\u0010\u0001\u001a\u00020\u0000H\n"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/QrCodeDecodedDataResponse;", "<anonymous>"}, k = 3, mv = {2, 0, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "PixRequestHandler.kt", FlutterError = "br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$decodeQrCode$2", IsEnabledMessage = {}, IsEnabledMessageCompanion = {248}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class IPixRequestHandler$PixRequestHandler$decodeQrCode$2 extends SuspendLambda implements Function1<Continuation<? super QrCodeDecodedDataResponse>, Object> {
    private static int ColorUtils = 1;
    private static int FlutterError;
    final /* synthetic */ String ColorUtilsCompanion;
    int IsEnabledMessage;
    final /* synthetic */ IPixRequestHandler.PixRequestHandler IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        int i = 2 % 2;
        int i2 = ColorUtils + 19;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = this.IsEnabledMessage;
        if (i4 != 0) {
            int i5 = ColorUtils + 93;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0 ? i4 != 1 : i4 != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            this.IsEnabledMessage = 1;
            obj = IPixRequestHandler.PixRequestHandler.ColorUtils(this.IsEnabledMessageCompanion).IsEnabledMessage(new QrCodeDecodeRequest(this.ColorUtilsCompanion), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Object objColorUtilsCompanion = PixResponseKt.ColorUtilsCompanion((PixResponse) obj);
        int i6 = ColorUtils + 105;
        FlutterError = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 83 / 0;
        }
        return objColorUtilsCompanion;
    }

    private Object ColorUtils(Continuation<? super QrCodeDecodedDataResponse> continuation) throws Exception {
        int i = 2 % 2;
        int i2 = ColorUtils + 101;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Object objInvokeSuspend = ((IPixRequestHandler$PixRequestHandler$decodeQrCode$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
        int i4 = ColorUtils + 53;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return objInvokeSuspend;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Continuation<? super QrCodeDecodedDataResponse> continuation) throws Exception {
        int i = 2 % 2;
        int i2 = ColorUtils + 107;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Object objColorUtils = ColorUtils(continuation);
        int i4 = ColorUtils + 71;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 68 / 0;
        }
        return objColorUtils;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        int i = 2 % 2;
        IPixRequestHandler$PixRequestHandler$decodeQrCode$2 iPixRequestHandler$PixRequestHandler$decodeQrCode$2 = new IPixRequestHandler$PixRequestHandler$decodeQrCode$2(this.IsEnabledMessageCompanion, this.ColorUtilsCompanion, continuation);
        int i2 = ColorUtils + 75;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return iPixRequestHandler$PixRequestHandler$decodeQrCode$2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private IPixRequestHandler$PixRequestHandler$decodeQrCode$2(IPixRequestHandler.PixRequestHandler pixRequestHandler, String str, Continuation<? super IPixRequestHandler$PixRequestHandler$decodeQrCode$2> continuation) {
        super(1, continuation);
        this.IsEnabledMessageCompanion = pixRequestHandler;
        this.ColorUtilsCompanion = str;
    }
}
