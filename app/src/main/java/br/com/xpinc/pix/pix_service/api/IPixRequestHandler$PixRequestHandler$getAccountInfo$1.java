package br.com.xpinc.pix.pix_service.api;

import br.com.xpinc.pix.pix_service.api.IPixRequestHandler;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(ColorUtils = "getAccountInfo", ColorUtilsCompanion = "PixRequestHandler.kt", FlutterError = "br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler", IsEnabledMessage = {}, IsEnabledMessageCompanion = {165}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class IPixRequestHandler$PixRequestHandler$getAccountInfo$1 extends ContinuationImpl {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    final /* synthetic */ IPixRequestHandler.PixRequestHandler FlutterError;
    /* synthetic */ Object IsEnabledMessage;
    int IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        int i = 2 % 2;
        int i2 = ColorUtils + 113;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessage = obj;
        this.IsEnabledMessageCompanion |= Integer.MIN_VALUE;
        Object objArtificialStackFrames = this.FlutterError.ArtificialStackFrames(this);
        if (i3 != 0) {
            int i4 = 63 / 0;
        }
        return objArtificialStackFrames;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    IPixRequestHandler$PixRequestHandler$getAccountInfo$1(IPixRequestHandler.PixRequestHandler pixRequestHandler, Continuation<? super IPixRequestHandler$PixRequestHandler$getAccountInfo$1> continuation) {
        super(continuation);
        this.FlutterError = pixRequestHandler;
    }
}
