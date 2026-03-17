package br.com.xpinc.pix.pix_service.api;

import br.com.xpinc.finance.extensions.FinanceStringExtKt;
import br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.TsExtractor;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(ColorUtils = "completeKeyClaim", ColorUtilsCompanion = "PixApiGeeRequestHandler.kt", FlutterError = "br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler", IsEnabledMessage = {}, IsEnabledMessageCompanion = {TsExtractor.TS_STREAM_TYPE_SPLICE_INFO}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class IPixApiGeeRequestHandler$PixApiGeeRequestHandler$completeKeyClaim$1 extends ContinuationImpl {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    int FlutterError;
    /* synthetic */ Object IsEnabledMessage;
    final /* synthetic */ IPixApiGeeRequestHandler.PixApiGeeRequestHandler IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 35;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessage = obj;
        this.FlutterError |= Integer.MIN_VALUE;
        Object objColorUtils = IPixApiGeeRequestHandler.PixApiGeeRequestHandler.ColorUtils(-1100741374, FinanceStringExtKt.IsEnabledMessage(), new Object[]{this.IsEnabledMessageCompanion, this}, FinanceStringExtKt.IsEnabledMessage(), FinanceStringExtKt.IsEnabledMessage(), FinanceStringExtKt.IsEnabledMessage(), 1100741374);
        int i4 = ColorUtilsCompanion + 53;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return objColorUtils;
        }
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    IPixApiGeeRequestHandler$PixApiGeeRequestHandler$completeKeyClaim$1(IPixApiGeeRequestHandler.PixApiGeeRequestHandler pixApiGeeRequestHandler, Continuation<? super IPixApiGeeRequestHandler$PixApiGeeRequestHandler$completeKeyClaim$1> continuation) {
        super(continuation);
        this.IsEnabledMessageCompanion = pixApiGeeRequestHandler;
    }
}
