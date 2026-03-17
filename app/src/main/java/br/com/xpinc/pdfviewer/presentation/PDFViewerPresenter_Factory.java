package br.com.xpinc.pdfviewer.presentation;

import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.pdfviewer.domain.PDFViewerContract;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class PDFViewerPresenter_Factory implements Factory<PDFViewerPresenter> {
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion;
    private final Provider<PDFViewerContract.IInteractor> ColorUtils;
    private final Provider<PDFViewerContract.IView> ColorUtilsCompanion;
    private final Provider<Scheduler> FlutterError;
    private final Provider<Scheduler> IsEnabledMessage;
    private final Provider<IReporter> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 99;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        PDFViewerPresenter pDFViewerPresenterIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        if (i3 == 0) {
            int i4 = 24 / 0;
        }
        return pDFViewerPresenterIsEnabledMessageCompanion;
    }

    private PDFViewerPresenter IsEnabledMessageCompanion() {
        int i = 2 % 2;
        PDFViewerPresenter pDFViewerPresenter = new PDFViewerPresenter(this.ColorUtilsCompanion.get(), this.ColorUtils.get(), this.IsEnabledMessageCompanion.get(), this.FlutterError.get(), this.IsEnabledMessage.get());
        int i2 = ToggleMessageCompanion + 43;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return pDFViewerPresenter;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
