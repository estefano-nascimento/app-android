package br.com.xpinc.pix.pix_service.api;

import br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(ColorUtils = "validateTwoFactorCode", ColorUtilsCompanion = "PixApiGeeRequestHandler.kt", FlutterError = "br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler", IsEnabledMessage = {}, IsEnabledMessageCompanion = {115}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class IPixApiGeeRequestHandler$PixApiGeeRequestHandler$validateTwoFactorCode$1 extends ContinuationImpl {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    int ColorUtils;
    final /* synthetic */ IPixApiGeeRequestHandler.PixApiGeeRequestHandler FlutterError;
    /* synthetic */ Object IsEnabledMessage;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 57;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessage = obj;
        this.ColorUtils |= Integer.MIN_VALUE;
        Object objCoroutineDebuggingKt = this.FlutterError.CoroutineDebuggingKt(this);
        int i4 = ColorUtilsCompanion + 121;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return objCoroutineDebuggingKt;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    IPixApiGeeRequestHandler$PixApiGeeRequestHandler$validateTwoFactorCode$1(IPixApiGeeRequestHandler.PixApiGeeRequestHandler pixApiGeeRequestHandler, Continuation<? super IPixApiGeeRequestHandler$PixApiGeeRequestHandler$validateTwoFactorCode$1> continuation) {
        super(continuation);
        this.FlutterError = pixApiGeeRequestHandler;
    }
}
