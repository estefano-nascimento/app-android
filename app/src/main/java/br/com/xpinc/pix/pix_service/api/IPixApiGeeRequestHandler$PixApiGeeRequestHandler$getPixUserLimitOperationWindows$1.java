package br.com.xpinc.pix.pix_service.api;

import br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler;
import com.dynatrace.android.agent.conf.ServerConfiguration;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(ColorUtils = "getPixUserLimitOperationWindows", ColorUtilsCompanion = "PixApiGeeRequestHandler.kt", FlutterError = "br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler", IsEnabledMessage = {}, IsEnabledMessageCompanion = {ServerConfiguration.DEFAULT_MAX_BEACON_SIZE_KB_SAAS}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class IPixApiGeeRequestHandler$PixApiGeeRequestHandler$getPixUserLimitOperationWindows$1 extends ContinuationImpl {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    final /* synthetic */ IPixApiGeeRequestHandler.PixApiGeeRequestHandler FlutterError;
    /* synthetic */ Object IsEnabledMessage;
    int IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 71;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessage = obj;
        this.IsEnabledMessageCompanion |= Integer.MIN_VALUE;
        IPixApiGeeRequestHandler.PixApiGeeRequestHandler pixApiGeeRequestHandler = this.FlutterError;
        IPixApiGeeRequestHandler$PixApiGeeRequestHandler$getPixUserLimitOperationWindows$1 iPixApiGeeRequestHandler$PixApiGeeRequestHandler$getPixUserLimitOperationWindows$1 = this;
        if (i3 != 0) {
            return pixApiGeeRequestHandler.WakelockPlusApiCompanioncodec2(iPixApiGeeRequestHandler$PixApiGeeRequestHandler$getPixUserLimitOperationWindows$1);
        }
        pixApiGeeRequestHandler.WakelockPlusApiCompanioncodec2(iPixApiGeeRequestHandler$PixApiGeeRequestHandler$getPixUserLimitOperationWindows$1);
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    IPixApiGeeRequestHandler$PixApiGeeRequestHandler$getPixUserLimitOperationWindows$1(IPixApiGeeRequestHandler.PixApiGeeRequestHandler pixApiGeeRequestHandler, Continuation<? super IPixApiGeeRequestHandler$PixApiGeeRequestHandler$getPixUserLimitOperationWindows$1> continuation) {
        super(continuation);
        this.FlutterError = pixApiGeeRequestHandler;
    }
}
