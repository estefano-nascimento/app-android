package br.com.xpinc.pix.pix_service.api;

import br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(ColorUtils = "getPixStatus", ColorUtilsCompanion = "PixApiGeeRequestHandler.kt", FlutterError = "br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler", IsEnabledMessage = {}, IsEnabledMessageCompanion = {225}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class IPixApiGeeRequestHandler$PixApiGeeRequestHandler$getPixStatus$1 extends ContinuationImpl {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    /* synthetic */ Object ColorUtilsCompanion;
    int IsEnabledMessage;
    final /* synthetic */ IPixApiGeeRequestHandler.PixApiGeeRequestHandler IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        Object objWakelockPlusApiCompanionExternalSyntheticLambda1;
        int i = 2 % 2;
        int i2 = ColorUtils + 117;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtilsCompanion = obj;
        this.IsEnabledMessage |= Integer.MIN_VALUE;
        IPixApiGeeRequestHandler.PixApiGeeRequestHandler pixApiGeeRequestHandler = this.IsEnabledMessageCompanion;
        if (i3 == 0) {
            objWakelockPlusApiCompanionExternalSyntheticLambda1 = pixApiGeeRequestHandler.WakelockPlusApiCompanionExternalSyntheticLambda1(this);
            int i4 = 78 / 0;
        } else {
            objWakelockPlusApiCompanionExternalSyntheticLambda1 = pixApiGeeRequestHandler.WakelockPlusApiCompanionExternalSyntheticLambda1(this);
        }
        int i5 = ColorUtils + 115;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return objWakelockPlusApiCompanionExternalSyntheticLambda1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    IPixApiGeeRequestHandler$PixApiGeeRequestHandler$getPixStatus$1(IPixApiGeeRequestHandler.PixApiGeeRequestHandler pixApiGeeRequestHandler, Continuation<? super IPixApiGeeRequestHandler$PixApiGeeRequestHandler$getPixStatus$1> continuation) {
        super(continuation);
        this.IsEnabledMessageCompanion = pixApiGeeRequestHandler;
    }
}
