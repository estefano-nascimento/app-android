package br.com.xpinc.acquisition.widgets.pdf.data;

import br.com.xpinc.acquisition.widgets.pdf.data.mapper.PdfViewerDataMapper;
import br.com.xpinc.acquisition.widgets.pdf.data.service.PdfViewerService;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class PdfViewerRepository_Factory implements Factory<PdfViewerRepository> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<PdfViewerService> ColorUtils;
    private final Provider<PdfViewerDataMapper> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 37;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        PdfViewerRepository pdfViewerRepositoryIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ColorUtilsCompanion + 15;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return pdfViewerRepositoryIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private PdfViewerRepository_Factory(Provider<PdfViewerService> provider, Provider<PdfViewerDataMapper> provider2) {
        this.ColorUtils = provider;
        this.IsEnabledMessage = provider2;
    }

    private PdfViewerRepository IsEnabledMessageCompanion() {
        int i = 2 % 2;
        PdfViewerRepository pdfViewerRepository = new PdfViewerRepository(this.ColorUtils.get(), this.IsEnabledMessage.get());
        int i2 = ColorUtilsCompanion + 13;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return pdfViewerRepository;
    }

    public static PdfViewerRepository_Factory ColorUtils(Provider<PdfViewerService> provider, Provider<PdfViewerDataMapper> provider2) {
        int i = 2 % 2;
        PdfViewerRepository_Factory pdfViewerRepository_Factory = new PdfViewerRepository_Factory(provider, provider2);
        int i2 = IsEnabledMessageCompanion + 93;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return pdfViewerRepository_Factory;
    }
}
