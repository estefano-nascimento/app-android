package br.com.xp.productoperations.pdfTerms.presentation;

import br.com.xpinc.mobile.commons.reporter.IReporter;
import dagger.MembersInjector;
import dagger.android.DispatchingAndroidInjector;
import dagger.android.support.DaggerFragment_MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class PdfTermsFragment_MembersInjector implements MembersInjector<PdfTermsFragment> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<DispatchingAndroidInjector<Object>> ColorUtils;
    private final Provider<PdfTermsPresenter> FlutterError;
    private final Provider<IReporter> IsEnabledMessage;

    public final /* synthetic */ void injectMembers(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 55;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion((PdfTermsFragment) obj);
        if (i3 == 0) {
            throw null;
        }
        int i4 = IsEnabledMessageCompanion + 107;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private void ColorUtilsCompanion(PdfTermsFragment pdfTermsFragment) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 35;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        DaggerFragment_MembersInjector.FlutterError(pdfTermsFragment, this.ColorUtils.get());
        ColorUtils(pdfTermsFragment, this.IsEnabledMessage.get());
        ColorUtilsCompanion(pdfTermsFragment, this.FlutterError.get());
        int i4 = ColorUtilsCompanion + 95;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 64 / 0;
        }
    }

    public static void ColorUtils(PdfTermsFragment pdfTermsFragment, IReporter iReporter) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 117;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        pdfTermsFragment.reporter = iReporter;
        if (i3 == 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = ColorUtilsCompanion + 33;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public static void ColorUtilsCompanion(PdfTermsFragment pdfTermsFragment, PdfTermsPresenter pdfTermsPresenter) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 81;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        pdfTermsFragment.presenter = pdfTermsPresenter;
        if (i3 != 0) {
            int i4 = 7 / 0;
        }
    }
}
