package br.com.xpinc.acquisition.widgets.pdf.presentation;

import br.com.xpinc.acquisition.analytics.model.IAcquisitionAnalytics;
import dagger.MembersInjector;

/* JADX INFO: loaded from: classes3.dex */
public final class PdfViewerWidgetFragment_MembersInjector implements MembersInjector<PdfViewerWidgetFragment> {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    public static void IsEnabledMessageCompanion(PdfViewerWidgetFragment pdfViewerWidgetFragment, IAcquisitionAnalytics iAcquisitionAnalytics) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 99;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        pdfViewerWidgetFragment.analytics = iAcquisitionAnalytics;
        if (i3 == 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = IsEnabledMessageCompanion + 1;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }
}
