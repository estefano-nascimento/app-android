package br.com.xpinc.pix.pix_service.api;

import br.com.xpinc.pdfviewer.data.PdfViewerRepositoryImpl;
import br.com.xpinc.pix.pix_service.api.IPixRequestHandler;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(ColorUtils = "getUserBalance", ColorUtilsCompanion = "PixRequestHandler.kt", FlutterError = "br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler", IsEnabledMessage = {}, IsEnabledMessageCompanion = {210}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class IPixRequestHandler$PixRequestHandler$getUserBalance$1 extends ContinuationImpl {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    int ColorUtils;
    /* synthetic */ Object ColorUtilsCompanion;
    final /* synthetic */ IPixRequestHandler.PixRequestHandler FlutterError;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 43;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtilsCompanion = obj;
        this.ColorUtils |= Integer.MIN_VALUE;
        IPixRequestHandler.PixRequestHandler pixRequestHandler = this.FlutterError;
        if (i3 == 0) {
            return IPixRequestHandler.PixRequestHandler.ColorUtilsCompanion(1505652612, PdfViewerRepositoryImpl.FlutterError(), new Object[]{pixRequestHandler, this}, -1505652611, PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError());
        }
        IPixRequestHandler.PixRequestHandler.ColorUtilsCompanion(1505652612, PdfViewerRepositoryImpl.FlutterError(), new Object[]{pixRequestHandler, this}, -1505652611, PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError());
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    IPixRequestHandler$PixRequestHandler$getUserBalance$1(IPixRequestHandler.PixRequestHandler pixRequestHandler, Continuation<? super IPixRequestHandler$PixRequestHandler$getUserBalance$1> continuation) {
        super(continuation);
        this.FlutterError = pixRequestHandler;
    }
}
