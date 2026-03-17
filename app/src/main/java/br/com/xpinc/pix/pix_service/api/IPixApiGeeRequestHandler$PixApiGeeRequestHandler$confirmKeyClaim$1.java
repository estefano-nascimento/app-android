package br.com.xpinc.pix.pix_service.api;

import br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(ColorUtils = "confirmKeyClaim", ColorUtilsCompanion = "PixApiGeeRequestHandler.kt", FlutterError = "br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler", IsEnabledMessage = {}, IsEnabledMessageCompanion = {127}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class IPixApiGeeRequestHandler$PixApiGeeRequestHandler$confirmKeyClaim$1 extends ContinuationImpl {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    int FlutterError;
    /* synthetic */ Object IsEnabledMessage;
    final /* synthetic */ IPixApiGeeRequestHandler.PixApiGeeRequestHandler IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 99;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessage = obj;
        this.FlutterError |= Integer.MIN_VALUE;
        IPixApiGeeRequestHandler.PixApiGeeRequestHandler pixApiGeeRequestHandler = this.IsEnabledMessageCompanion;
        IPixApiGeeRequestHandler$PixApiGeeRequestHandler$confirmKeyClaim$1 iPixApiGeeRequestHandler$PixApiGeeRequestHandler$confirmKeyClaim$1 = this;
        if (i3 != 0) {
            return pixApiGeeRequestHandler.WakelockPlusApiCompanion(iPixApiGeeRequestHandler$PixApiGeeRequestHandler$confirmKeyClaim$1);
        }
        pixApiGeeRequestHandler.WakelockPlusApiCompanion(iPixApiGeeRequestHandler$PixApiGeeRequestHandler$confirmKeyClaim$1);
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    IPixApiGeeRequestHandler$PixApiGeeRequestHandler$confirmKeyClaim$1(IPixApiGeeRequestHandler.PixApiGeeRequestHandler pixApiGeeRequestHandler, Continuation<? super IPixApiGeeRequestHandler$PixApiGeeRequestHandler$confirmKeyClaim$1> continuation) {
        super(continuation);
        this.IsEnabledMessageCompanion = pixApiGeeRequestHandler;
    }
}
