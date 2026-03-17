package br.com.xp.push.pendingItem.fragments.pdf.presentation.normal;

import br.com.xpinc.mobile.commons.reporter.IReporter;
import dagger.MembersInjector;
import dagger.android.DispatchingAndroidInjector;
import dagger.android.support.DaggerFragment_MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class PdfViewFragment_MembersInjector implements MembersInjector<PdfViewFragment> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final Provider<DispatchingAndroidInjector<Object>> ColorUtilsCompanion;
    private final Provider<PdfViewPresenter> IsEnabledMessage;
    private final Provider<IReporter> IsEnabledMessageCompanion;

    public final /* synthetic */ void injectMembers(Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 3;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion((PdfViewFragment) obj);
        if (i3 != 0) {
            throw null;
        }
        int i4 = FlutterError + 77;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 17 / 0;
        }
    }

    private void ColorUtilsCompanion(PdfViewFragment pdfViewFragment) {
        int i = 2 % 2;
        int i2 = ColorUtils + 109;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        DaggerFragment_MembersInjector.FlutterError(pdfViewFragment, this.ColorUtilsCompanion.get());
        IsEnabledMessage(pdfViewFragment, this.IsEnabledMessage.get());
        ColorUtilsCompanion(pdfViewFragment, this.IsEnabledMessageCompanion.get());
        int i4 = FlutterError + 25;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static void IsEnabledMessage(PdfViewFragment pdfViewFragment, PdfViewPresenter pdfViewPresenter) {
        int i = 2 % 2;
        int i2 = ColorUtils + 59;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        pdfViewFragment.presenter = pdfViewPresenter;
        int i4 = FlutterError + 71;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 51 / 0;
        }
    }

    public static void ColorUtilsCompanion(PdfViewFragment pdfViewFragment, IReporter iReporter) {
        int i = 2 % 2;
        int i2 = FlutterError + 81;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        pdfViewFragment.reporter = iReporter;
        if (i3 != 0) {
            throw null;
        }
    }
}
