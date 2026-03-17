package br.com.xp.push.shoppingCart.presentation.fragment.pdf.di;

import br.com.xp.push.shoppingCart.data.model.XPDynamicPushPdf;
import br.com.xp.push.shoppingCart.presentation.fragment.pdf.di.PushPdfModule;
import br.com.xp.push.shoppingCart.presentation.fragment.pdf.presentation.PushPdfFragment;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class PushPdfModule_Companion_ProvidePdfObjectFactory implements Factory<XPDynamicPushPdf> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<PushPdfFragment> ColorUtils;
    private final PushPdfModule.Companion IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 95;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        XPDynamicPushPdf xPDynamicPushPdfColorUtils = ColorUtils();
        int i4 = IsEnabledMessageCompanion + 117;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return xPDynamicPushPdfColorUtils;
    }

    private XPDynamicPushPdf ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 15;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtils(this.IsEnabledMessage, this.ColorUtils.get());
        }
        ColorUtils(this.IsEnabledMessage, this.ColorUtils.get());
        throw null;
    }

    private static XPDynamicPushPdf ColorUtils(PushPdfModule.Companion companion, PushPdfFragment pushPdfFragment) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 73;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        XPDynamicPushPdf xPDynamicPushPdf = (XPDynamicPushPdf) Preconditions.IsEnabledMessage(companion.ColorUtilsCompanion(pushPdfFragment), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            int i4 = 26 / 0;
        }
        int i5 = IsEnabledMessageCompanion + 89;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return xPDynamicPushPdf;
        }
        throw null;
    }
}
