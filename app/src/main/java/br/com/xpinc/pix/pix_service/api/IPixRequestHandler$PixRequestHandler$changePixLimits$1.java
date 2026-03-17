package br.com.xpinc.pix.pix_service.api;

import br.com.xpinc.pix.pix_service.api.IPixRequestHandler;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(ColorUtils = "changePixLimits", ColorUtilsCompanion = "PixRequestHandler.kt", FlutterError = "br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler", IsEnabledMessage = {}, IsEnabledMessageCompanion = {276}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class IPixRequestHandler$PixRequestHandler$changePixLimits$1 extends ContinuationImpl {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    final /* synthetic */ IPixRequestHandler.PixRequestHandler ColorUtils;
    int ColorUtilsCompanion;
    /* synthetic */ Object FlutterError;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 53;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        this.FlutterError = obj;
        this.ColorUtilsCompanion |= Integer.MIN_VALUE;
        IPixRequestHandler.PixRequestHandler pixRequestHandler = this.ColorUtils;
        IPixRequestHandler$PixRequestHandler$changePixLimits$1 iPixRequestHandler$PixRequestHandler$changePixLimits$1 = this;
        if (i3 != 0) {
            return pixRequestHandler.ToggleMessage(iPixRequestHandler$PixRequestHandler$changePixLimits$1);
        }
        pixRequestHandler.ToggleMessage(iPixRequestHandler$PixRequestHandler$changePixLimits$1);
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    IPixRequestHandler$PixRequestHandler$changePixLimits$1(IPixRequestHandler.PixRequestHandler pixRequestHandler, Continuation<? super IPixRequestHandler$PixRequestHandler$changePixLimits$1> continuation) {
        super(continuation);
        this.ColorUtils = pixRequestHandler;
    }
}
