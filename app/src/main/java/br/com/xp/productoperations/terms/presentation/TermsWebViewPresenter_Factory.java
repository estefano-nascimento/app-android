package br.com.xp.productoperations.terms.presentation;

import br.com.xp.productoperations.terms.domain.TermsWebViewContract;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class TermsWebViewPresenter_Factory implements Factory<TermsWebViewPresenter> {
    private static int IsEnabledMessageCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;
    private final Provider<TermsWebViewContract.IInteractor> ColorUtils;
    private final Provider<Scheduler> ColorUtilsCompanion;
    private final Provider<TermsWebViewContract.IView> FlutterError;
    private final Provider<Scheduler> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 85;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        TermsWebViewPresenter termsWebViewPresenterColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = IsEnabledMessageCompanion + 3;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return termsWebViewPresenterColorUtilsCompanion;
        }
        throw null;
    }

    private TermsWebViewPresenter ColorUtilsCompanion() {
        int i = 2 % 2;
        TermsWebViewPresenter termsWebViewPresenter = new TermsWebViewPresenter(this.FlutterError.get(), this.ColorUtils.get(), this.ColorUtilsCompanion.get(), this.IsEnabledMessage.get());
        int i2 = IsEnabledMessageCompanion + 25;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 15 / 0;
        }
        return termsWebViewPresenter;
    }
}
