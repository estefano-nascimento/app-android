package br.com.xpinc.pdfviewer.presentation;

import br.com.xpinc.pdfviewer.presentation.PDFViewerModule;
import com.tbruyelle.rxpermissions2.RxPermissions;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class PDFViewerModule_Companion_ProvideRXFactory implements Factory<RxPermissions> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final PDFViewerModule.Companion ColorUtilsCompanion;
    private final Provider<PDFViewerActivity> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 53;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion();
        }
        IsEnabledMessageCompanion();
        throw null;
    }

    private RxPermissions IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 61;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        RxPermissions rxPermissionsFlutterError = FlutterError(this.ColorUtilsCompanion, this.FlutterError.get());
        int i4 = IsEnabledMessage + 57;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return rxPermissionsFlutterError;
    }

    private static RxPermissions FlutterError(PDFViewerModule.Companion companion, PDFViewerActivity pDFViewerActivity) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 91;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        RxPermissions rxPermissions = (RxPermissions) Preconditions.IsEnabledMessage(companion.IsEnabledMessageCompanion(pDFViewerActivity), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            return rxPermissions;
        }
        throw null;
    }
}
