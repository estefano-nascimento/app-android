package br.com.xpinc.pix.pix_service.api;

import br.com.xpinc.pdfviewer.data.PdfViewerRepositoryImpl;
import br.com.xpinc.pix.pix_service.api.IPixRequestHandler;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(ColorUtils = "transferKey", ColorUtilsCompanion = "PixRequestHandler.kt", FlutterError = "br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {315}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"this"})
final class IPixRequestHandler$PixRequestHandler$transferKey$1 extends ContinuationImpl {
    private static int ColorUtilsCompanion = 0;
    private static int Messages_gKt = 1;
    final /* synthetic */ IPixRequestHandler.PixRequestHandler ColorUtils;
    /* synthetic */ Object FlutterError;
    int IsEnabledMessage;
    Object IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        this.FlutterError = obj;
        this.IsEnabledMessage |= Integer.MIN_VALUE;
        Object objColorUtilsCompanion = IPixRequestHandler.PixRequestHandler.ColorUtilsCompanion(1013618508, PdfViewerRepositoryImpl.FlutterError(), new Object[]{this.ColorUtils, this}, -1013618508, PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError());
        int i4 = Messages_gKt + 87;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return objColorUtilsCompanion;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    IPixRequestHandler$PixRequestHandler$transferKey$1(IPixRequestHandler.PixRequestHandler pixRequestHandler, Continuation<? super IPixRequestHandler$PixRequestHandler$transferKey$1> continuation) {
        super(continuation);
        this.ColorUtils = pixRequestHandler;
    }
}
