package br.com.xpinc.pix.pix_service.api;

import br.com.xpinc.pix.pix_service.api.IPixRequestHandler;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(ColorUtils = "getPixWithdrawCities", ColorUtilsCompanion = "PixRequestHandler.kt", FlutterError = "br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler", IsEnabledMessage = {}, IsEnabledMessageCompanion = {304}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class IPixRequestHandler$PixRequestHandler$getPixWithdrawCities$1 extends ContinuationImpl {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    final /* synthetic */ IPixRequestHandler.PixRequestHandler ColorUtilsCompanion;
    int FlutterError;
    /* synthetic */ Object IsEnabledMessage;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        int i = 2 % 2;
        int i2 = ColorUtils + 83;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessage = obj;
        this.FlutterError |= Integer.MIN_VALUE;
        IPixRequestHandler.PixRequestHandler pixRequestHandler = this.ColorUtilsCompanion;
        IPixRequestHandler$PixRequestHandler$getPixWithdrawCities$1 iPixRequestHandler$PixRequestHandler$getPixWithdrawCities$1 = this;
        if (i3 == 0) {
            return pixRequestHandler.IsEnabledMessage(null, iPixRequestHandler$PixRequestHandler$getPixWithdrawCities$1);
        }
        pixRequestHandler.IsEnabledMessage(null, iPixRequestHandler$PixRequestHandler$getPixWithdrawCities$1);
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    IPixRequestHandler$PixRequestHandler$getPixWithdrawCities$1(IPixRequestHandler.PixRequestHandler pixRequestHandler, Continuation<? super IPixRequestHandler$PixRequestHandler$getPixWithdrawCities$1> continuation) {
        super(continuation);
        this.ColorUtilsCompanion = pixRequestHandler;
    }
}
