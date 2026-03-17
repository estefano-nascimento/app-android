package br.com.xpinc.pix.pix_service.api;

import br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(ColorUtils = "claimPixKey", ColorUtilsCompanion = "PixApiGeeRequestHandler.kt", FlutterError = "br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler", IsEnabledMessage = {}, IsEnabledMessageCompanion = {118}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class IPixApiGeeRequestHandler$PixApiGeeRequestHandler$claimPixKey$1 extends ContinuationImpl {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    final /* synthetic */ IPixApiGeeRequestHandler.PixApiGeeRequestHandler ColorUtils;
    /* synthetic */ Object FlutterError;
    int IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        Object objIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 123;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.FlutterError = obj;
        this.IsEnabledMessageCompanion |= Integer.MIN_VALUE;
        IPixApiGeeRequestHandler.PixApiGeeRequestHandler pixApiGeeRequestHandler = this.ColorUtils;
        if (i3 != 0) {
            objIsEnabledMessageCompanion = pixApiGeeRequestHandler.IsEnabledMessageCompanion(this);
            int i4 = 15 / 0;
        } else {
            objIsEnabledMessageCompanion = pixApiGeeRequestHandler.IsEnabledMessageCompanion(this);
        }
        int i5 = IsEnabledMessage + 111;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return objIsEnabledMessageCompanion;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    IPixApiGeeRequestHandler$PixApiGeeRequestHandler$claimPixKey$1(IPixApiGeeRequestHandler.PixApiGeeRequestHandler pixApiGeeRequestHandler, Continuation<? super IPixApiGeeRequestHandler$PixApiGeeRequestHandler$claimPixKey$1> continuation) {
        super(continuation);
        this.ColorUtils = pixApiGeeRequestHandler;
    }
}
