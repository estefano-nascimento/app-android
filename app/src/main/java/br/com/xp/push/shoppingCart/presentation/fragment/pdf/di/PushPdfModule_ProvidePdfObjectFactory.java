package br.com.xp.push.shoppingCart.presentation.fragment.pdf.di;

import br.com.xp.push.shoppingCart.data.model.XPDynamicPushPdf;
import br.com.xp.push.shoppingCart.presentation.fragment.pdf.presentation.PushPdfFragment;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class PushPdfModule_ProvidePdfObjectFactory implements Factory<XPDynamicPushPdf> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final Provider<PushPdfFragment> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 85;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessage();
            throw null;
        }
        XPDynamicPushPdf xPDynamicPushPdfIsEnabledMessage = IsEnabledMessage();
        int i3 = ColorUtils + 39;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 70 / 0;
        }
        return xPDynamicPushPdfIsEnabledMessage;
    }

    private PushPdfModule_ProvidePdfObjectFactory(Provider<PushPdfFragment> provider) {
        this.FlutterError = provider;
    }

    private XPDynamicPushPdf IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils + 89;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        XPDynamicPushPdf xPDynamicPushPdfColorUtilsCompanion = ColorUtilsCompanion(this.FlutterError.get());
        int i4 = IsEnabledMessage + 19;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return xPDynamicPushPdfColorUtilsCompanion;
    }

    public static PushPdfModule_ProvidePdfObjectFactory IsEnabledMessage(Provider<PushPdfFragment> provider) {
        int i = 2 % 2;
        PushPdfModule_ProvidePdfObjectFactory pushPdfModule_ProvidePdfObjectFactory = new PushPdfModule_ProvidePdfObjectFactory(provider);
        int i2 = ColorUtils + 41;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return pushPdfModule_ProvidePdfObjectFactory;
    }

    private static XPDynamicPushPdf ColorUtilsCompanion(PushPdfFragment pushPdfFragment) {
        int i = 2 % 2;
        int i2 = ColorUtils + 39;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        XPDynamicPushPdf xPDynamicPushPdf = (XPDynamicPushPdf) Preconditions.IsEnabledMessage(PushPdfModule.FlutterError(pushPdfFragment), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessage + 121;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return xPDynamicPushPdf;
    }
}
