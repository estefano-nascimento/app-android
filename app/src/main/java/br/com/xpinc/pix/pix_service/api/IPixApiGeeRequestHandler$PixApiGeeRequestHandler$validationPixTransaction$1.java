package br.com.xpinc.pix.pix_service.api;

import br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(ColorUtils = "validationPixTransaction", ColorUtilsCompanion = "PixApiGeeRequestHandler.kt", FlutterError = "br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {184}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"this"})
final class IPixApiGeeRequestHandler$PixApiGeeRequestHandler$validationPixTransaction$1 extends ContinuationImpl {
    private static int IsEnabledMessage = 0;
    private static int WakelockPlusApiCompanion = 1;
    Object ColorUtils;
    /* synthetic */ Object ColorUtilsCompanion;
    final /* synthetic */ IPixApiGeeRequestHandler.PixApiGeeRequestHandler FlutterError;
    int IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 57;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtilsCompanion = obj;
        this.IsEnabledMessageCompanion |= Integer.MIN_VALUE;
        Object objICustomTabsCallback = this.FlutterError.ICustomTabsCallback(this);
        int i4 = WakelockPlusApiCompanion + 67;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return objICustomTabsCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    IPixApiGeeRequestHandler$PixApiGeeRequestHandler$validationPixTransaction$1(IPixApiGeeRequestHandler.PixApiGeeRequestHandler pixApiGeeRequestHandler, Continuation<? super IPixApiGeeRequestHandler$PixApiGeeRequestHandler$validationPixTransaction$1> continuation) {
        super(continuation);
        this.FlutterError = pixApiGeeRequestHandler;
    }
}
