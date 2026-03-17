package br.com.xp.productoperations.pdfTerms.presentation;

import br.com.xp.productoperations.pdfTerms.domain.PdfTermsContract;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class PdfTermsPresenter_Factory implements Factory<PdfTermsPresenter> {
    private static int ColorUtilsCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;
    private final Provider<PdfTermsContract.IInteractor> ColorUtils;
    private final Provider<PdfTermsContract.IView> FlutterError;
    private final Provider<Scheduler> IsEnabledMessage;
    private final Provider<Scheduler> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        PdfTermsPresenter pdfTermsPresenterColorUtils = ColorUtils();
        int i4 = ColorUtilsCompanion + 83;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return pdfTermsPresenterColorUtils;
    }

    private PdfTermsPresenter ColorUtils() {
        int i = 2 % 2;
        PdfTermsPresenter pdfTermsPresenter = new PdfTermsPresenter(this.FlutterError.get(), this.ColorUtils.get(), this.IsEnabledMessage.get(), this.IsEnabledMessageCompanion.get());
        int i2 = WakelockPlusApiCompanion + 87;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return pdfTermsPresenter;
    }
}
