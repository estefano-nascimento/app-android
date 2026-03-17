package br.com.xpinc.pix.pix_service.api;

import br.com.xpinc.pix.pix_service.api.IPixRequestHandler;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(ColorUtils = "getPixTransactionError", ColorUtilsCompanion = "PixRequestHandler.kt", FlutterError = "br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler", IsEnabledMessage = {}, IsEnabledMessageCompanion = {284}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class IPixRequestHandler$PixRequestHandler$getPixTransactionError$1 extends ContinuationImpl {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    int ColorUtils;
    /* synthetic */ Object IsEnabledMessage;
    final /* synthetic */ IPixRequestHandler.PixRequestHandler IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 9;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessage = obj;
        this.ColorUtils |= Integer.MIN_VALUE;
        Object objCoroutineDebuggingKt = this.IsEnabledMessageCompanion.CoroutineDebuggingKt(this);
        int i4 = ColorUtilsCompanion + 97;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return objCoroutineDebuggingKt;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    IPixRequestHandler$PixRequestHandler$getPixTransactionError$1(IPixRequestHandler.PixRequestHandler pixRequestHandler, Continuation<? super IPixRequestHandler$PixRequestHandler$getPixTransactionError$1> continuation) {
        super(continuation);
        this.IsEnabledMessageCompanion = pixRequestHandler;
    }
}
