package br.com.xpinc.pdfviewer.presentation;

import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.pdfviewer.data.PdfViewerCache;
import br.com.xpinc.pdfviewer.domain.PdfViewerV2Interactor;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class PdfViewerViewModel_Factory implements Factory<PdfViewerViewModel> {
    private static int Messages_gKt = 1;
    private static int WakelockPlusApiCompanion;
    private final Provider<Scheduler> ColorUtils;
    private final Provider<PdfViewerCache> ColorUtilsCompanion;
    private final Provider<Scheduler> FlutterError;
    private final Provider<IReporter> IsEnabledMessage;
    private final Provider<PdfViewerV2Interactor> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 93;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion();
        }
        IsEnabledMessageCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private PdfViewerViewModel IsEnabledMessageCompanion() {
        int i = 2 % 2;
        PdfViewerViewModel pdfViewerViewModel = new PdfViewerViewModel(this.IsEnabledMessageCompanion.get(), this.IsEnabledMessage.get(), this.ColorUtilsCompanion.get(), this.ColorUtils.get(), this.FlutterError.get());
        int i2 = Messages_gKt + 31;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 34 / 0;
        }
        return pdfViewerViewModel;
    }
}
