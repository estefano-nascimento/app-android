package br.com.xpinc.pix.pix_service.api;

import br.com.xpinc.pix.pix_service.api.IPixRequestHandler;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.TsExtractor;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(ColorUtils = "deletePixKey", ColorUtilsCompanion = "PixRequestHandler.kt", FlutterError = "br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler", IsEnabledMessage = {}, IsEnabledMessageCompanion = {TsExtractor.TS_STREAM_TYPE_E_AC3}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class IPixRequestHandler$PixRequestHandler$deletePixKey$1 extends ContinuationImpl {
    private static int ColorUtils = 1;
    private static int FlutterError;
    int ColorUtilsCompanion;
    /* synthetic */ Object IsEnabledMessage;
    final /* synthetic */ IPixRequestHandler.PixRequestHandler IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        int i = 2 % 2;
        int i2 = FlutterError + 73;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Object obj2 = null;
        this.IsEnabledMessage = obj;
        this.ColorUtilsCompanion |= Integer.MIN_VALUE;
        IPixRequestHandler.PixRequestHandler pixRequestHandler = this.IsEnabledMessageCompanion;
        if (i3 == 0) {
            pixRequestHandler.WakelockPlusApiCodec(this);
            obj2.hashCode();
            throw null;
        }
        Object objWakelockPlusApiCodec = pixRequestHandler.WakelockPlusApiCodec(this);
        int i4 = FlutterError + 37;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return objWakelockPlusApiCodec;
        }
        obj2.hashCode();
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    IPixRequestHandler$PixRequestHandler$deletePixKey$1(IPixRequestHandler.PixRequestHandler pixRequestHandler, Continuation<? super IPixRequestHandler$PixRequestHandler$deletePixKey$1> continuation) {
        super(continuation);
        this.IsEnabledMessageCompanion = pixRequestHandler;
    }
}
