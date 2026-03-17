package br.com.xpinc.pdfviewer.presentation;

import br.com.xpinc.pdfviewer.domain.PDFViewerNavigation;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes3.dex */
public final class PDFViewerModule_ProvidesNavigatorFactory implements Factory<PDFViewerNavigation> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static final PDFViewerModule_ProvidesNavigatorFactory FlutterError = new PDFViewerModule_ProvidesNavigatorFactory();
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 101;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        PDFViewerNavigation pDFViewerNavigationColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = ColorUtilsCompanion + 95;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return pDFViewerNavigationColorUtilsCompanion;
    }

    static {
        int i = IsEnabledMessageCompanion + 13;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }

    private static PDFViewerNavigation ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 33;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        PDFViewerNavigation pDFViewerNavigationFlutterError = FlutterError();
        int i4 = ColorUtilsCompanion + 57;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return pDFViewerNavigationFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static PDFViewerNavigation FlutterError() {
        PDFViewerNavigation pDFViewerNavigation;
        int i = 2 % 2;
        int i2 = ColorUtils + 109;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            pDFViewerNavigation = (PDFViewerNavigation) Preconditions.IsEnabledMessage(PDFViewerModule.IsEnabledMessage(), "Cannot return null from a non-@Nullable @Provides method");
            int i3 = 74 / 0;
        } else {
            pDFViewerNavigation = (PDFViewerNavigation) Preconditions.IsEnabledMessage(PDFViewerModule.IsEnabledMessage(), "Cannot return null from a non-@Nullable @Provides method");
        }
        int i4 = ColorUtilsCompanion + 103;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return pDFViewerNavigation;
        }
        throw null;
    }
}
