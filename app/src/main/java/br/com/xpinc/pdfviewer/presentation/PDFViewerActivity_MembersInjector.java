package br.com.xpinc.pdfviewer.presentation;

import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.pdfviewer.domain.PDFViewerNavigation;
import dagger.MembersInjector;

/* JADX INFO: loaded from: classes3.dex */
public final class PDFViewerActivity_MembersInjector implements MembersInjector<PDFViewerActivity> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    public static void IsEnabledMessage(PDFViewerActivity pDFViewerActivity, PDFViewerPresenter pDFViewerPresenter) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 69;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        pDFViewerActivity.presenter = pDFViewerPresenter;
        if (i3 != 0) {
            int i4 = 40 / 0;
        }
        int i5 = FlutterError + 75;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
    }

    public static void ColorUtilsCompanion(PDFViewerActivity pDFViewerActivity, PDFViewerNavigation pDFViewerNavigation) {
        int i = 2 % 2;
        int i2 = FlutterError + 5;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        pDFViewerActivity.navigation = pDFViewerNavigation;
        if (i3 == 0) {
            throw null;
        }
    }

    public static void IsEnabledMessageCompanion(PDFViewerActivity pDFViewerActivity, IReporter iReporter) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 7;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        pDFViewerActivity.reporter = iReporter;
        if (i3 != 0) {
            throw null;
        }
    }
}
