package br.com.xpinc.pix.pix_service.api;

import br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(ColorUtils = "decodeQrCode", ColorUtilsCompanion = "PixApiGeeRequestHandler.kt", FlutterError = "br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler", IsEnabledMessage = {}, IsEnabledMessageCompanion = {233}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class IPixApiGeeRequestHandler$PixApiGeeRequestHandler$decodeQrCode$1 extends ContinuationImpl {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    int ColorUtilsCompanion;
    /* synthetic */ Object FlutterError;
    final /* synthetic */ IPixApiGeeRequestHandler.PixApiGeeRequestHandler IsEnabledMessage;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        int i = 2 % 2;
        int i2 = ColorUtils + 77;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.FlutterError = obj;
        this.ColorUtilsCompanion |= Integer.MIN_VALUE;
        Object objWakelockPlusApi = this.IsEnabledMessage.WakelockPlusApi(this);
        int i4 = ColorUtils + 73;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return objWakelockPlusApi;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    IPixApiGeeRequestHandler$PixApiGeeRequestHandler$decodeQrCode$1(IPixApiGeeRequestHandler.PixApiGeeRequestHandler pixApiGeeRequestHandler, Continuation<? super IPixApiGeeRequestHandler$PixApiGeeRequestHandler$decodeQrCode$1> continuation) {
        super(continuation);
        this.IsEnabledMessage = pixApiGeeRequestHandler;
    }
}
