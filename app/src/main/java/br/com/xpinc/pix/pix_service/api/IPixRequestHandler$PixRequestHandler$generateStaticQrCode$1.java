package br.com.xpinc.pix.pix_service.api;

import br.com.xpinc.pix.pix_service.api.IPixRequestHandler;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(ColorUtils = "generateStaticQrCode", ColorUtilsCompanion = "PixRequestHandler.kt", FlutterError = "br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler", IsEnabledMessage = {}, IsEnabledMessageCompanion = {256}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class IPixRequestHandler$PixRequestHandler$generateStaticQrCode$1 extends ContinuationImpl {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    int ColorUtils;
    final /* synthetic */ IPixRequestHandler.PixRequestHandler ColorUtilsCompanion;
    /* synthetic */ Object IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        Object objIsEnabledMessage;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 17;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessageCompanion = obj;
        this.ColorUtils |= Integer.MIN_VALUE;
        IPixRequestHandler.PixRequestHandler pixRequestHandler = this.ColorUtilsCompanion;
        if (i3 == 0) {
            objIsEnabledMessage = pixRequestHandler.IsEnabledMessage(null, null, null, this);
            int i4 = 81 / 0;
        } else {
            objIsEnabledMessage = pixRequestHandler.IsEnabledMessage(null, null, null, this);
        }
        int i5 = IsEnabledMessage + 77;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return objIsEnabledMessage;
        }
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    IPixRequestHandler$PixRequestHandler$generateStaticQrCode$1(IPixRequestHandler.PixRequestHandler pixRequestHandler, Continuation<? super IPixRequestHandler$PixRequestHandler$generateStaticQrCode$1> continuation) {
        super(continuation);
        this.ColorUtilsCompanion = pixRequestHandler;
    }
}
