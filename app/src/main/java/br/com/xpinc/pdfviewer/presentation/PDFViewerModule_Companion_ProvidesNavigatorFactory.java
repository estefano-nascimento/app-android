package br.com.xpinc.pdfviewer.presentation;

import br.com.xpinc.pdfviewer.domain.PDFViewerNavigation;
import br.com.xpinc.pdfviewer.presentation.PDFViewerModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes8.dex */
public final class PDFViewerModule_Companion_ProvidesNavigatorFactory implements Factory<PDFViewerNavigation> {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final PDFViewerModule.Companion IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 31;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        PDFViewerNavigation pDFViewerNavigationColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = FlutterError + 69;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 27 / 0;
        }
        return pDFViewerNavigationColorUtilsCompanion;
    }

    private PDFViewerNavigation ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 23;
        ColorUtils = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            IsEnabledMessage(this.IsEnabledMessage);
            throw null;
        }
        PDFViewerNavigation pDFViewerNavigationIsEnabledMessage = IsEnabledMessage(this.IsEnabledMessage);
        int i3 = FlutterError + 25;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            return pDFViewerNavigationIsEnabledMessage;
        }
        obj.hashCode();
        throw null;
    }

    private static PDFViewerNavigation IsEnabledMessage(PDFViewerModule.Companion companion) {
        int i = 2 % 2;
        int i2 = ColorUtils + 45;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        PDFViewerNavigation pDFViewerNavigation = (PDFViewerNavigation) Preconditions.IsEnabledMessage(companion.ColorUtils(), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtils + 9;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return pDFViewerNavigation;
    }
}
