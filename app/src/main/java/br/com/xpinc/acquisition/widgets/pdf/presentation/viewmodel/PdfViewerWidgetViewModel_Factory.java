package br.com.xpinc.acquisition.widgets.pdf.presentation.viewmodel;

import br.com.xpinc.acquisition.widgets.pdf.domain.IPdfViewerInteractor;
import br.com.xpinc.acquisition.widgets.pdf.presentation.mapper.PdfViewerPresentationMapper;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class PdfViewerWidgetViewModel_Factory implements Factory<PdfViewerWidgetViewModel> {
    private static int IsEnabledMessage = 0;
    private static int WakelockPlusApi = 1;
    private final Provider<Scheduler> ColorUtils;
    private final Provider<PdfViewerPresentationMapper> ColorUtilsCompanion;
    private final Provider<Scheduler> FlutterError;
    private final Provider<IPdfViewerInteractor> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 31;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        PdfViewerWidgetViewModel pdfViewerWidgetViewModelFlutterError = FlutterError();
        int i4 = WakelockPlusApi + 5;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return pdfViewerWidgetViewModelFlutterError;
        }
        throw null;
    }

    private PdfViewerWidgetViewModel_Factory(Provider<IPdfViewerInteractor> provider, Provider<PdfViewerPresentationMapper> provider2, Provider<Scheduler> provider3, Provider<Scheduler> provider4) {
        this.IsEnabledMessageCompanion = provider;
        this.ColorUtilsCompanion = provider2;
        this.FlutterError = provider3;
        this.ColorUtils = provider4;
    }

    private PdfViewerWidgetViewModel FlutterError() {
        int i = 2 % 2;
        PdfViewerWidgetViewModel pdfViewerWidgetViewModel = new PdfViewerWidgetViewModel(this.IsEnabledMessageCompanion.get(), this.ColorUtilsCompanion.get(), this.FlutterError.get(), this.ColorUtils.get());
        int i2 = WakelockPlusApi + 71;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 13 / 0;
        }
        return pdfViewerWidgetViewModel;
    }

    public static PdfViewerWidgetViewModel_Factory ColorUtils(Provider<IPdfViewerInteractor> provider, Provider<PdfViewerPresentationMapper> provider2, Provider<Scheduler> provider3, Provider<Scheduler> provider4) {
        int i = 2 % 2;
        PdfViewerWidgetViewModel_Factory pdfViewerWidgetViewModel_Factory = new PdfViewerWidgetViewModel_Factory(provider, provider2, provider3, provider4);
        int i2 = WakelockPlusApi + 89;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return pdfViewerWidgetViewModel_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
