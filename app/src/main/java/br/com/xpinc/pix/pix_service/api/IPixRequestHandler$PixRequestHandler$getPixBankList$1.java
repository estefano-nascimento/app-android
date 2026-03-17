package br.com.xpinc.pix.pix_service.api;

import br.com.xpinc.pix.pix_service.api.IPixRequestHandler;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(ColorUtils = "getPixBankList", ColorUtilsCompanion = "PixRequestHandler.kt", FlutterError = "br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler", IsEnabledMessage = {}, IsEnabledMessageCompanion = {236}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class IPixRequestHandler$PixRequestHandler$getPixBankList$1 extends ContinuationImpl {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    int ColorUtils;
    /* synthetic */ Object FlutterError;
    final /* synthetic */ IPixRequestHandler.PixRequestHandler IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 39;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.FlutterError = obj;
        this.ColorUtils |= Integer.MIN_VALUE;
        IPixRequestHandler.PixRequestHandler pixRequestHandler = this.IsEnabledMessageCompanion;
        IPixRequestHandler$PixRequestHandler$getPixBankList$1 iPixRequestHandler$PixRequestHandler$getPixBankList$1 = this;
        if (i3 != 0) {
            return pixRequestHandler._CREATION(iPixRequestHandler$PixRequestHandler$getPixBankList$1);
        }
        pixRequestHandler._CREATION(iPixRequestHandler$PixRequestHandler$getPixBankList$1);
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    IPixRequestHandler$PixRequestHandler$getPixBankList$1(IPixRequestHandler.PixRequestHandler pixRequestHandler, Continuation<? super IPixRequestHandler$PixRequestHandler$getPixBankList$1> continuation) {
        super(continuation);
        this.IsEnabledMessageCompanion = pixRequestHandler;
    }
}
