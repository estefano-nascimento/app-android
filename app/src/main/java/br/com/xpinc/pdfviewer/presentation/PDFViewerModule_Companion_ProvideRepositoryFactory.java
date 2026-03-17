package br.com.xpinc.pdfviewer.presentation;

import android.content.Context;
import br.com.xpinc.pdfviewer.data.service.PDFViewerService;
import br.com.xpinc.pdfviewer.domain.PDFViewerContract;
import br.com.xpinc.pdfviewer.presentation.PDFViewerModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class PDFViewerModule_Companion_ProvideRepositoryFactory implements Factory<PDFViewerContract.IRepository> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<PDFViewerService> ColorUtilsCompanion;
    private final PDFViewerModule.Companion FlutterError;
    private final Provider<Context> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 23;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        PDFViewerContract.IRepository iRepositoryIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = IsEnabledMessage + 125;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return iRepositoryIsEnabledMessageCompanion;
    }

    private PDFViewerContract.IRepository IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 47;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return FlutterError(this.FlutterError, this.ColorUtilsCompanion.get(), this.IsEnabledMessageCompanion.get());
        }
        FlutterError(this.FlutterError, this.ColorUtilsCompanion.get(), this.IsEnabledMessageCompanion.get());
        throw null;
    }

    private static PDFViewerContract.IRepository FlutterError(PDFViewerModule.Companion companion, PDFViewerService pDFViewerService, Context context) {
        PDFViewerContract.IRepository iRepository;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 125;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(companion.ColorUtils(pDFViewerService, context), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            iRepository = (PDFViewerContract.IRepository) objIsEnabledMessage;
            int i4 = 79 / 0;
        } else {
            iRepository = (PDFViewerContract.IRepository) objIsEnabledMessage;
        }
        int i5 = IsEnabledMessage + 93;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 31 / 0;
        }
        return iRepository;
    }
}
