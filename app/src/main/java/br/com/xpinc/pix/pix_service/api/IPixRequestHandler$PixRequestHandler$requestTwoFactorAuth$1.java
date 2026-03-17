package br.com.xpinc.pix.pix_service.api;

import br.com.xpinc.pdfviewer.data.PdfViewerRepositoryImpl;
import br.com.xpinc.pix.pix_service.api.IPixRequestHandler;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(ColorUtils = "requestTwoFactorAuth", ColorUtilsCompanion = "PixRequestHandler.kt", FlutterError = "br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler", IsEnabledMessage = {}, IsEnabledMessageCompanion = {146}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class IPixRequestHandler$PixRequestHandler$requestTwoFactorAuth$1 extends ContinuationImpl {
    private static int ColorUtils = 1;
    private static int FlutterError;
    /* synthetic */ Object ColorUtilsCompanion;
    final /* synthetic */ IPixRequestHandler.PixRequestHandler IsEnabledMessage;
    int IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        int i = 2 % 2;
        int i2 = ColorUtils + 31;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Object obj2 = null;
        this.ColorUtilsCompanion = obj;
        this.IsEnabledMessageCompanion |= Integer.MIN_VALUE;
        IPixRequestHandler.PixRequestHandler pixRequestHandler = this.IsEnabledMessage;
        if (i3 != 0) {
            IPixRequestHandler.PixRequestHandler.ColorUtilsCompanion(-1001971450, PdfViewerRepositoryImpl.FlutterError(), new Object[]{pixRequestHandler, this}, 1001971452, PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError());
            obj2.hashCode();
            throw null;
        }
        Object objColorUtilsCompanion = IPixRequestHandler.PixRequestHandler.ColorUtilsCompanion(-1001971450, PdfViewerRepositoryImpl.FlutterError(), new Object[]{pixRequestHandler, this}, 1001971452, PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError());
        int i4 = ColorUtils + 55;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return objColorUtilsCompanion;
        }
        obj2.hashCode();
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    IPixRequestHandler$PixRequestHandler$requestTwoFactorAuth$1(IPixRequestHandler.PixRequestHandler pixRequestHandler, Continuation<? super IPixRequestHandler$PixRequestHandler$requestTwoFactorAuth$1> continuation) {
        super(continuation);
        this.IsEnabledMessage = pixRequestHandler;
    }
}
