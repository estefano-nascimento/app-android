package br.com.xpinc.pix.pix_service.api;

import br.com.xpinc.finance.extensions.FinanceStringExtKt;
import br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(ColorUtils = "getPixV3Limits", ColorUtilsCompanion = "PixApiGeeRequestHandler.kt", FlutterError = "br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler", IsEnabledMessage = {}, IsEnabledMessageCompanion = {139}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class IPixApiGeeRequestHandler$PixApiGeeRequestHandler$getPixV3Limits$1 extends ContinuationImpl {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    int FlutterError;
    /* synthetic */ Object IsEnabledMessage;
    final /* synthetic */ IPixApiGeeRequestHandler.PixApiGeeRequestHandler IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 91;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessage = obj;
        this.FlutterError |= Integer.MIN_VALUE;
        IPixApiGeeRequestHandler.PixApiGeeRequestHandler pixApiGeeRequestHandler = this.IsEnabledMessageCompanion;
        if (i3 != 0) {
            return IPixApiGeeRequestHandler.PixApiGeeRequestHandler.ColorUtils(2032152544, FinanceStringExtKt.IsEnabledMessage(), new Object[]{pixApiGeeRequestHandler, this}, FinanceStringExtKt.IsEnabledMessage(), FinanceStringExtKt.IsEnabledMessage(), FinanceStringExtKt.IsEnabledMessage(), -2032152542);
        }
        int i4 = 42 / 0;
        return IPixApiGeeRequestHandler.PixApiGeeRequestHandler.ColorUtils(2032152544, FinanceStringExtKt.IsEnabledMessage(), new Object[]{pixApiGeeRequestHandler, this}, FinanceStringExtKt.IsEnabledMessage(), FinanceStringExtKt.IsEnabledMessage(), FinanceStringExtKt.IsEnabledMessage(), -2032152542);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    IPixApiGeeRequestHandler$PixApiGeeRequestHandler$getPixV3Limits$1(IPixApiGeeRequestHandler.PixApiGeeRequestHandler pixApiGeeRequestHandler, Continuation<? super IPixApiGeeRequestHandler$PixApiGeeRequestHandler$getPixV3Limits$1> continuation) {
        super(continuation);
        this.IsEnabledMessageCompanion = pixApiGeeRequestHandler;
    }
}
