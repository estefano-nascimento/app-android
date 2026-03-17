package br.com.xpinc.pix.pix_service.api;

import br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(ColorUtils = "getPixV4Limits", ColorUtilsCompanion = "PixApiGeeRequestHandler.kt", FlutterError = "br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler", IsEnabledMessage = {}, IsEnabledMessageCompanion = {142}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class IPixApiGeeRequestHandler$PixApiGeeRequestHandler$getPixV4Limits$1 extends ContinuationImpl {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    int ColorUtils;
    final /* synthetic */ IPixApiGeeRequestHandler.PixApiGeeRequestHandler FlutterError;
    /* synthetic */ Object IsEnabledMessage;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 59;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessage = obj;
        this.ColorUtils |= Integer.MIN_VALUE;
        Object objArtificialStackFrames = this.FlutterError.ArtificialStackFrames(this);
        int i4 = ColorUtilsCompanion + 105;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return objArtificialStackFrames;
        }
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    IPixApiGeeRequestHandler$PixApiGeeRequestHandler$getPixV4Limits$1(IPixApiGeeRequestHandler.PixApiGeeRequestHandler pixApiGeeRequestHandler, Continuation<? super IPixApiGeeRequestHandler$PixApiGeeRequestHandler$getPixV4Limits$1> continuation) {
        super(continuation);
        this.FlutterError = pixApiGeeRequestHandler;
    }
}
