package br.com.xp.push.pendingItem.fragments.pdf.presentation.fullscreen;

import br.com.xp.push.pendingItem.fragments.pdf.domain.PdfViewContract;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class FullScreenPdfPresenter_Factory implements Factory<FullScreenPdfPresenter> {
    private static int ColorUtils = 0;
    private static int Messages_gKt = 1;
    private final Provider<PdfViewContract.IView> ColorUtilsCompanion;
    private final Provider<Scheduler> FlutterError;
    private final Provider<PdfViewContract.IInteractor> IsEnabledMessage;
    private final Provider<Scheduler> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 19;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        FullScreenPdfPresenter fullScreenPdfPresenterIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        if (i3 != 0) {
            int i4 = 20 / 0;
        }
        return fullScreenPdfPresenterIsEnabledMessageCompanion;
    }

    private FullScreenPdfPresenter IsEnabledMessageCompanion() {
        int i = 2 % 2;
        FullScreenPdfPresenter fullScreenPdfPresenter = new FullScreenPdfPresenter(this.ColorUtilsCompanion.get(), this.IsEnabledMessage.get(), this.IsEnabledMessageCompanion.get(), this.FlutterError.get());
        int i2 = ColorUtils + 51;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return fullScreenPdfPresenter;
    }
}
