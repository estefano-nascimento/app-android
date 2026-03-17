package br.com.xpinc.pix.pix_service.api;

import br.com.xpinc.pix.pix_service.api.IPixRequestHandler;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(ColorUtils = "changePixLimitOperationWindow", ColorUtilsCompanion = "PixRequestHandler.kt", FlutterError = "br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler", IsEnabledMessage = {}, IsEnabledMessageCompanion = {312}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class IPixRequestHandler$PixRequestHandler$changePixLimitOperationWindow$1 extends ContinuationImpl {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    /* synthetic */ Object ColorUtilsCompanion;
    int FlutterError;
    final /* synthetic */ IPixRequestHandler.PixRequestHandler IsEnabledMessage;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        int i = 2 % 2;
        int i2 = ColorUtils + 9;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtilsCompanion = obj;
        this.FlutterError |= Integer.MIN_VALUE;
        IPixRequestHandler.PixRequestHandler pixRequestHandler = this.IsEnabledMessage;
        IPixRequestHandler$PixRequestHandler$changePixLimitOperationWindow$1 iPixRequestHandler$PixRequestHandler$changePixLimitOperationWindow$1 = this;
        if (i3 == 0) {
            return pixRequestHandler.IsEnabledMessageCompanion(iPixRequestHandler$PixRequestHandler$changePixLimitOperationWindow$1);
        }
        pixRequestHandler.IsEnabledMessageCompanion(iPixRequestHandler$PixRequestHandler$changePixLimitOperationWindow$1);
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    IPixRequestHandler$PixRequestHandler$changePixLimitOperationWindow$1(IPixRequestHandler.PixRequestHandler pixRequestHandler, Continuation<? super IPixRequestHandler$PixRequestHandler$changePixLimitOperationWindow$1> continuation) {
        super(continuation);
        this.IsEnabledMessage = pixRequestHandler;
    }
}
