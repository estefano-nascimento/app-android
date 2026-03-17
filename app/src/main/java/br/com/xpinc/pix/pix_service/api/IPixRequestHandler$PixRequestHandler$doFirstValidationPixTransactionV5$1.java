package br.com.xpinc.pix.pix_service.api;

import br.com.xpinc.pdfviewer.data.PdfViewerRepositoryImpl;
import br.com.xpinc.pix.pix_service.api.IPixRequestHandler;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(ColorUtils = "doFirstValidationPixTransactionV5", ColorUtilsCompanion = "PixRequestHandler.kt", FlutterError = "br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {188}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"this"})
final class IPixRequestHandler$PixRequestHandler$doFirstValidationPixTransactionV5$1 extends ContinuationImpl {
    private static int IsEnabledMessage = 0;
    private static int Messages_gKt = 1;
    final /* synthetic */ IPixRequestHandler.PixRequestHandler ColorUtils;
    int ColorUtilsCompanion;
    Object FlutterError;
    /* synthetic */ Object IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 19;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessageCompanion = obj;
        this.ColorUtilsCompanion |= Integer.MIN_VALUE;
        IPixRequestHandler.PixRequestHandler pixRequestHandler = this.ColorUtils;
        if (i3 == 0) {
            IPixRequestHandler.PixRequestHandler.ColorUtilsCompanion(288294740, PdfViewerRepositoryImpl.FlutterError(), new Object[]{pixRequestHandler, this}, -288294736, PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError());
            throw null;
        }
        Object objColorUtilsCompanion = IPixRequestHandler.PixRequestHandler.ColorUtilsCompanion(288294740, PdfViewerRepositoryImpl.FlutterError(), new Object[]{pixRequestHandler, this}, -288294736, PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError());
        int i4 = Messages_gKt + 49;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return objColorUtilsCompanion;
        }
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    IPixRequestHandler$PixRequestHandler$doFirstValidationPixTransactionV5$1(IPixRequestHandler.PixRequestHandler pixRequestHandler, Continuation<? super IPixRequestHandler$PixRequestHandler$doFirstValidationPixTransactionV5$1> continuation) {
        super(continuation);
        this.ColorUtils = pixRequestHandler;
    }
}
