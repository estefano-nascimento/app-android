package br.com.xpinc.pdfviewer.presentation;

import com.tbruyelle.rxpermissions2.RxPermissions;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class PDFViewerModule_ProvideRXFactory implements Factory<RxPermissions> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final Provider<PDFViewerActivity> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        RxPermissions rxPermissionsColorUtils;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 3;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            rxPermissionsColorUtils = ColorUtils();
            int i3 = 83 / 0;
        } else {
            rxPermissionsColorUtils = ColorUtils();
        }
        int i4 = ColorUtils + 123;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return rxPermissionsColorUtils;
    }

    private RxPermissions ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 87;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        RxPermissions rxPermissionsIsEnabledMessage = IsEnabledMessage(this.IsEnabledMessageCompanion.get());
        int i4 = IsEnabledMessage + 47;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return rxPermissionsIsEnabledMessage;
    }

    private static RxPermissions IsEnabledMessage(PDFViewerActivity pDFViewerActivity) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 21;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        RxPermissions rxPermissions = (RxPermissions) Preconditions.IsEnabledMessage(PDFViewerModule.IsEnabledMessageCompanion(pDFViewerActivity), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            int i4 = 22 / 0;
        }
        return rxPermissions;
    }
}
