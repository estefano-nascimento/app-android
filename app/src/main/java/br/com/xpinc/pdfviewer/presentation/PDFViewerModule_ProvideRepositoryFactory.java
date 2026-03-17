package br.com.xpinc.pdfviewer.presentation;

import android.content.Context;
import br.com.xpinc.pdfviewer.data.service.PDFViewerService;
import br.com.xpinc.pdfviewer.domain.PDFViewerContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class PDFViewerModule_ProvideRepositoryFactory implements Factory<PDFViewerContract.IRepository> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<Context> ColorUtilsCompanion;
    private final Provider<PDFViewerService> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 33;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return FlutterError();
        }
        FlutterError();
        throw null;
    }

    private PDFViewerContract.IRepository FlutterError() {
        int i = 2 % 2;
        int i2 = FlutterError + 117;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils(this.IsEnabledMessage.get(), this.ColorUtilsCompanion.get());
        }
        ColorUtils(this.IsEnabledMessage.get(), this.ColorUtilsCompanion.get());
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static PDFViewerContract.IRepository ColorUtils(PDFViewerService pDFViewerService, Context context) {
        int i = 2 % 2;
        int i2 = FlutterError + 63;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        PDFViewerContract.IRepository iRepository = (PDFViewerContract.IRepository) Preconditions.IsEnabledMessage(PDFViewerModule.IsEnabledMessageCompanion(pDFViewerService, context), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessageCompanion + 19;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return iRepository;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
