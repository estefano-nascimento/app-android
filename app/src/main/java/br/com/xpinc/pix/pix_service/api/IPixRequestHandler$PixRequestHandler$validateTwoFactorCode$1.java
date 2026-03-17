package br.com.xpinc.pix.pix_service.api;

import br.com.xpinc.pdfviewer.data.PdfViewerRepositoryImpl;
import br.com.xpinc.pix.pix_service.api.IPixRequestHandler;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(ColorUtils = "validateTwoFactorCode", ColorUtilsCompanion = "PixRequestHandler.kt", FlutterError = "br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler", IsEnabledMessage = {}, IsEnabledMessageCompanion = {151}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class IPixRequestHandler$PixRequestHandler$validateTwoFactorCode$1 extends ContinuationImpl {
    private static int ColorUtils = 1;
    private static int FlutterError;
    int ColorUtilsCompanion;
    final /* synthetic */ IPixRequestHandler.PixRequestHandler IsEnabledMessage;
    /* synthetic */ Object IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        int i = 2 % 2;
        int i2 = FlutterError + 37;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessageCompanion = obj;
        this.ColorUtilsCompanion |= Integer.MIN_VALUE;
        Object objColorUtilsCompanion = IPixRequestHandler.PixRequestHandler.ColorUtilsCompanion(1832230314, PdfViewerRepositoryImpl.FlutterError(), new Object[]{this.IsEnabledMessage, this}, -1832230309, PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError());
        int i4 = FlutterError + 93;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return objColorUtilsCompanion;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    IPixRequestHandler$PixRequestHandler$validateTwoFactorCode$1(IPixRequestHandler.PixRequestHandler pixRequestHandler, Continuation<? super IPixRequestHandler$PixRequestHandler$validateTwoFactorCode$1> continuation) {
        super(continuation);
        this.IsEnabledMessage = pixRequestHandler;
    }
}
