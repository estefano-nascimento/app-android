package br.com.xpinc.acquisition.widgets.pdf.di;

import br.com.xpinc.acquisition.widgets.pdf.domain.mapper.PdfViewerDomainMapper;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes.dex */
public final class PdfViewerWidgetDependenciesModule_ProvideDomainMapperFactory implements Factory<PdfViewerDomainMapper> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private static final PdfViewerWidgetDependenciesModule_ProvideDomainMapperFactory IsEnabledMessageCompanion = new PdfViewerWidgetDependenciesModule_ProvideDomainMapperFactory();

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 75;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        PdfViewerDomainMapper pdfViewerDomainMapperColorUtils = ColorUtils();
        int i4 = ColorUtils + 7;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return pdfViewerDomainMapperColorUtils;
    }

    static {
        int i = ColorUtilsCompanion + 19;
        FlutterError = i % 128;
        int i2 = i % 2;
    }

    private static PdfViewerDomainMapper ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtils + 103;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        PdfViewerDomainMapper pdfViewerDomainMapperIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ColorUtils + 125;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return pdfViewerDomainMapperIsEnabledMessageCompanion;
    }

    private static PdfViewerDomainMapper IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 119;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return (PdfViewerDomainMapper) Preconditions.IsEnabledMessage(PdfViewerWidgetDependenciesModule.IsEnabledMessage(), "Cannot return null from a non-@Nullable @Provides method");
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static PdfViewerWidgetDependenciesModule_ProvideDomainMapperFactory IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 123;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        PdfViewerWidgetDependenciesModule_ProvideDomainMapperFactory pdfViewerWidgetDependenciesModule_ProvideDomainMapperFactory = IsEnabledMessageCompanion;
        int i5 = i2 + 85;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return pdfViewerWidgetDependenciesModule_ProvideDomainMapperFactory;
    }
}
