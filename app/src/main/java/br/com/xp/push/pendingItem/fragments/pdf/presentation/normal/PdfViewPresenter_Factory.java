package br.com.xp.push.pendingItem.fragments.pdf.presentation.normal;

import android.content.res.Resources;
import br.com.xp.push.pendingItem.fragments.pdf.domain.PdfViewContract;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class PdfViewPresenter_Factory implements Factory<PdfViewPresenter> {
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 1;
    private final Provider<PdfViewContract.IView> ColorUtils;
    private final Provider<PdfViewContract.IInteractor> ColorUtilsCompanion;
    private final Provider<Scheduler> FlutterError;
    private final Provider<Scheduler> IsEnabledMessage;
    private final Provider<Resources> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 7;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            FlutterError();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        PdfViewPresenter pdfViewPresenterFlutterError = FlutterError();
        int i3 = ToggleMessageCompanion + 61;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        return pdfViewPresenterFlutterError;
    }

    private PdfViewPresenter FlutterError() {
        int i = 2 % 2;
        PdfViewPresenter pdfViewPresenter = new PdfViewPresenter(this.ColorUtils.get(), this.ColorUtilsCompanion.get(), this.IsEnabledMessageCompanion.get(), this.FlutterError.get(), this.IsEnabledMessage.get());
        int i2 = ToggleMessageCompanion + 49;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        return pdfViewPresenter;
    }
}
