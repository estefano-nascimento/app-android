package br.com.xp.push.pendingItem.fragments.pdf.presentation.fullscreen;

import br.com.xp.base.BaseActivity_MembersInjector;
import br.com.xp.push.pendingItem.fragments.pdf.presentation.normal.PdfViewPresenter;
import br.com.xpinc.mobile.commons.adobe.IAdobe;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import dagger.MembersInjector;
import dagger.android.DispatchingAndroidInjector;
import dagger.android.support.DaggerAppCompatActivity_MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class FullScreenPdfActivity_MembersInjector implements MembersInjector<FullScreenPdfActivity> {
    private static int FlutterError = 0;
    private static int WakelockPlusApiCompanion = 1;
    private final Provider<IReporter> ColorUtils;
    private final Provider<DispatchingAndroidInjector<Object>> ColorUtilsCompanion;
    private final Provider<PdfViewPresenter> IsEnabledMessage;
    private final Provider<IAdobe> IsEnabledMessageCompanion;

    public final /* synthetic */ void injectMembers(Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 11;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        FlutterError((FullScreenPdfActivity) obj);
        int i4 = WakelockPlusApiCompanion + 25;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private void FlutterError(FullScreenPdfActivity fullScreenPdfActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 109;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        DaggerAppCompatActivity_MembersInjector.FlutterError(fullScreenPdfActivity, this.ColorUtilsCompanion.get());
        BaseActivity_MembersInjector.injectAdobe(fullScreenPdfActivity, this.IsEnabledMessageCompanion.get());
        ColorUtilsCompanion(fullScreenPdfActivity, this.IsEnabledMessage.get());
        ColorUtilsCompanion(fullScreenPdfActivity, this.ColorUtils.get());
        int i4 = FlutterError + 103;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static void ColorUtilsCompanion(FullScreenPdfActivity fullScreenPdfActivity, PdfViewPresenter pdfViewPresenter) {
        int i = 2 % 2;
        int i2 = FlutterError + 5;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        fullScreenPdfActivity.presenter = pdfViewPresenter;
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static void ColorUtilsCompanion(FullScreenPdfActivity fullScreenPdfActivity, IReporter iReporter) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 11;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        fullScreenPdfActivity.reporter = iReporter;
        if (i3 != 0) {
            int i4 = 71 / 0;
        }
    }
}
