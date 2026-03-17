package br.com.xpinc.pix.pix_service.api;

import br.com.xpinc.pix.pix_service.api.IPixRequestHandler;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(ColorUtils = "confirmKeyClaim", ColorUtilsCompanion = "PixRequestHandler.kt", FlutterError = "br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler", IsEnabledMessage = {}, IsEnabledMessageCompanion = {224}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class IPixRequestHandler$PixRequestHandler$confirmKeyClaim$1 extends ContinuationImpl {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    final /* synthetic */ IPixRequestHandler.PixRequestHandler ColorUtilsCompanion;
    int FlutterError;
    /* synthetic */ Object IsEnabledMessage;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 45;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Object obj2 = null;
        this.IsEnabledMessage = obj;
        this.FlutterError |= Integer.MIN_VALUE;
        IPixRequestHandler.PixRequestHandler pixRequestHandler = this.ColorUtilsCompanion;
        if (i3 != 0) {
            pixRequestHandler.WakelockPlusApi(this);
            throw null;
        }
        Object objWakelockPlusApi = pixRequestHandler.WakelockPlusApi(this);
        int i4 = ColorUtils + 85;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return objWakelockPlusApi;
        }
        obj2.hashCode();
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    IPixRequestHandler$PixRequestHandler$confirmKeyClaim$1(IPixRequestHandler.PixRequestHandler pixRequestHandler, Continuation<? super IPixRequestHandler$PixRequestHandler$confirmKeyClaim$1> continuation) {
        super(continuation);
        this.ColorUtilsCompanion = pixRequestHandler;
    }
}
