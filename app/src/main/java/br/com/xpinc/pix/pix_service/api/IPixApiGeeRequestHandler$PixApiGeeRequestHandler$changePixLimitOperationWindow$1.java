package br.com.xpinc.pix.pix_service.api;

import br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(ColorUtils = "changePixLimitOperationWindow", ColorUtilsCompanion = "PixApiGeeRequestHandler.kt", FlutterError = "br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler", IsEnabledMessage = {}, IsEnabledMessageCompanion = {155}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class IPixApiGeeRequestHandler$PixApiGeeRequestHandler$changePixLimitOperationWindow$1 extends ContinuationImpl {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    final /* synthetic */ IPixApiGeeRequestHandler.PixApiGeeRequestHandler ColorUtils;
    int ColorUtilsCompanion;
    /* synthetic */ Object IsEnabledMessage;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        int i = 2 % 2;
        int i2 = FlutterError + 95;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessage = obj;
        this.ColorUtilsCompanion |= Integer.MIN_VALUE;
        IPixApiGeeRequestHandler.PixApiGeeRequestHandler pixApiGeeRequestHandler = this.ColorUtils;
        if (i3 == 0) {
            pixApiGeeRequestHandler.ColorUtils(this);
            throw null;
        }
        Object objColorUtils = pixApiGeeRequestHandler.ColorUtils(this);
        int i4 = FlutterError + 91;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return objColorUtils;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    IPixApiGeeRequestHandler$PixApiGeeRequestHandler$changePixLimitOperationWindow$1(IPixApiGeeRequestHandler.PixApiGeeRequestHandler pixApiGeeRequestHandler, Continuation<? super IPixApiGeeRequestHandler$PixApiGeeRequestHandler$changePixLimitOperationWindow$1> continuation) {
        super(continuation);
        this.ColorUtils = pixApiGeeRequestHandler;
    }
}
