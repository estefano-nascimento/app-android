package br.com.xp.push.shoppingCart.presentation.fragment.html.di;

import br.com.xp.push.shoppingCart.data.model.XPDynamicPushPdf;
import br.com.xp.push.shoppingCart.presentation.fragment.html.di.PushHtmlModule;
import br.com.xp.push.shoppingCart.presentation.fragment.html.presentation.PushHtmlFragment;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class PushHtmlModule_Companion_ProvideHtmlParcelableFactory implements Factory<XPDynamicPushPdf> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<PushHtmlFragment> FlutterError;
    private final PushHtmlModule.Companion IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 49;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        XPDynamicPushPdf xPDynamicPushPdfColorUtils = ColorUtils();
        int i4 = IsEnabledMessageCompanion + 89;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return xPDynamicPushPdfColorUtils;
    }

    private XPDynamicPushPdf ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 29;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        XPDynamicPushPdf xPDynamicPushPdfColorUtils = ColorUtils(this.IsEnabledMessage, this.FlutterError.get());
        int i4 = ColorUtils + 115;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return xPDynamicPushPdfColorUtils;
    }

    private static XPDynamicPushPdf ColorUtils(PushHtmlModule.Companion companion, PushHtmlFragment pushHtmlFragment) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 89;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        XPDynamicPushPdf xPDynamicPushPdf = (XPDynamicPushPdf) Preconditions.IsEnabledMessage(companion.FlutterError(pushHtmlFragment), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            int i4 = 11 / 0;
        }
        int i5 = IsEnabledMessageCompanion + 99;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 87 / 0;
        }
        return xPDynamicPushPdf;
    }
}
