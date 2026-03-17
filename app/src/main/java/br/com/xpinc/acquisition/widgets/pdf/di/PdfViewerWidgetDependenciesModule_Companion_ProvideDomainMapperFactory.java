package br.com.xpinc.acquisition.widgets.pdf.di;

import br.com.xpinc.acquisition.widgets.pdf.di.PdfViewerWidgetDependenciesModule;
import br.com.xpinc.acquisition.widgets.pdf.domain.mapper.PdfViewerDomainMapper;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes7.dex */
public final class PdfViewerWidgetDependenciesModule_Companion_ProvideDomainMapperFactory implements Factory<PdfViewerDomainMapper> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final PdfViewerWidgetDependenciesModule.Companion ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 51;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        PdfViewerDomainMapper pdfViewerDomainMapperIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        if (i3 != 0) {
            int i4 = 99 / 0;
        }
        return pdfViewerDomainMapperIsEnabledMessageCompanion;
    }

    private PdfViewerDomainMapper IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 77;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessage(this.ColorUtils);
        }
        IsEnabledMessage(this.ColorUtils);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static PdfViewerDomainMapper IsEnabledMessage(PdfViewerWidgetDependenciesModule.Companion companion) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 25;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        PdfViewerDomainMapper pdfViewerDomainMapper = (PdfViewerDomainMapper) Preconditions.IsEnabledMessage(companion.IsEnabledMessageCompanion(), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = FlutterError + 109;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return pdfViewerDomainMapper;
    }
}
