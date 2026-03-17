package br.com.xpinc.acquisition.widgets.pdf.domain;

import br.com.xpinc.acquisition.widgets.pdf.data.IPdfViewerRepository;
import br.com.xpinc.acquisition.widgets.pdf.domain.mapper.PdfViewerDomainMapper;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class PdfViewerInteractor_Factory implements Factory<PdfViewerInteractor> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<PdfViewerDomainMapper> ColorUtils;
    private final Provider<IPdfViewerRepository> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 67;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        PdfViewerInteractor pdfViewerInteractorColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = ColorUtilsCompanion + 1;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return pdfViewerInteractorColorUtilsCompanion;
    }

    private PdfViewerInteractor_Factory(Provider<IPdfViewerRepository> provider, Provider<PdfViewerDomainMapper> provider2) {
        this.FlutterError = provider;
        this.ColorUtils = provider2;
    }

    private PdfViewerInteractor ColorUtilsCompanion() {
        int i = 2 % 2;
        PdfViewerInteractor pdfViewerInteractor = new PdfViewerInteractor(this.FlutterError.get(), this.ColorUtils.get());
        int i2 = ColorUtilsCompanion + 91;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 19 / 0;
        }
        return pdfViewerInteractor;
    }

    public static PdfViewerInteractor_Factory IsEnabledMessageCompanion(Provider<IPdfViewerRepository> provider, Provider<PdfViewerDomainMapper> provider2) {
        int i = 2 % 2;
        PdfViewerInteractor_Factory pdfViewerInteractor_Factory = new PdfViewerInteractor_Factory(provider, provider2);
        int i2 = ColorUtilsCompanion + 55;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return pdfViewerInteractor_Factory;
    }
}
