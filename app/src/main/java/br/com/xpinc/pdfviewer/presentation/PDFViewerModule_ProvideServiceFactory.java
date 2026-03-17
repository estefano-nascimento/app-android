package br.com.xpinc.pdfviewer.presentation;

import br.com.xpinc.pdfviewer.data.service.PDFViewerService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes3.dex */
public final class PDFViewerModule_ProvideServiceFactory implements Factory<PDFViewerService> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<Retrofit> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 35;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        PDFViewerService pDFViewerServiceFlutterError = FlutterError();
        int i3 = FlutterError + 19;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return pDFViewerServiceFlutterError;
    }

    private PDFViewerService FlutterError() {
        int i = 2 % 2;
        int i2 = FlutterError + 5;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        PDFViewerService pDFViewerServiceIsEnabledMessage = IsEnabledMessage(this.IsEnabledMessage.get());
        int i4 = FlutterError + 93;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 12 / 0;
        }
        return pDFViewerServiceIsEnabledMessage;
    }

    public static PDFViewerService IsEnabledMessage(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = FlutterError + 99;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        PDFViewerService pDFViewerService = (PDFViewerService) Preconditions.IsEnabledMessage(PDFViewerModule.IsEnabledMessageCompanion(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessageCompanion + 1;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 37 / 0;
        }
        return pDFViewerService;
    }
}
