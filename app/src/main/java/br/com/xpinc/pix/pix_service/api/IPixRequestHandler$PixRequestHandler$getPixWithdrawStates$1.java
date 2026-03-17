package br.com.xpinc.pix.pix_service.api;

import br.com.xpinc.pix.pix_service.api.IPixRequestHandler;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(ColorUtils = "getPixWithdrawStates", ColorUtilsCompanion = "PixRequestHandler.kt", FlutterError = "br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler", IsEnabledMessage = {}, IsEnabledMessageCompanion = {301}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class IPixRequestHandler$PixRequestHandler$getPixWithdrawStates$1 extends ContinuationImpl {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    final /* synthetic */ IPixRequestHandler.PixRequestHandler ColorUtils;
    int FlutterError;
    /* synthetic */ Object IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 109;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessageCompanion = obj;
        this.FlutterError |= Integer.MIN_VALUE;
        Object objColorUtilsCompanion = this.ColorUtils.ColorUtilsCompanion(this);
        int i4 = ColorUtilsCompanion + 91;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 96 / 0;
        }
        return objColorUtilsCompanion;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    IPixRequestHandler$PixRequestHandler$getPixWithdrawStates$1(IPixRequestHandler.PixRequestHandler pixRequestHandler, Continuation<? super IPixRequestHandler$PixRequestHandler$getPixWithdrawStates$1> continuation) {
        super(continuation);
        this.ColorUtils = pixRequestHandler;
    }
}
