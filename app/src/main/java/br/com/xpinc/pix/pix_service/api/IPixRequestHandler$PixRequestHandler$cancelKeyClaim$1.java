package br.com.xpinc.pix.pix_service.api;

import br.com.xpinc.pix.pix_service.api.IPixRequestHandler;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(ColorUtils = "cancelKeyClaim", ColorUtilsCompanion = "PixRequestHandler.kt", FlutterError = "br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler", IsEnabledMessage = {}, IsEnabledMessageCompanion = {221}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class IPixRequestHandler$PixRequestHandler$cancelKeyClaim$1 extends ContinuationImpl {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    final /* synthetic */ IPixRequestHandler.PixRequestHandler ColorUtils;
    int ColorUtilsCompanion;
    /* synthetic */ Object FlutterError;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 95;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        this.FlutterError = obj;
        this.ColorUtilsCompanion |= Integer.MIN_VALUE;
        Object objIsEnabledMessage = this.ColorUtils.IsEnabledMessage(this);
        int i4 = IsEnabledMessage + 83;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return objIsEnabledMessage;
        }
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    IPixRequestHandler$PixRequestHandler$cancelKeyClaim$1(IPixRequestHandler.PixRequestHandler pixRequestHandler, Continuation<? super IPixRequestHandler$PixRequestHandler$cancelKeyClaim$1> continuation) {
        super(continuation);
        this.ColorUtils = pixRequestHandler;
    }
}
