package br.com.xp.push.shoppingCart.presentation.fragment.html.di;

import br.com.xp.push.shoppingCart.data.model.XPDynamicPushPdf;
import br.com.xp.push.shoppingCart.presentation.fragment.html.presentation.PushHtmlFragment;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class PushHtmlModule_ProvideHtmlParcelableFactory implements Factory<XPDynamicPushPdf> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<PushHtmlFragment> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 111;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        XPDynamicPushPdf xPDynamicPushPdfColorUtils = ColorUtils();
        if (i3 != 0) {
            int i4 = 52 / 0;
        }
        return xPDynamicPushPdfColorUtils;
    }

    private PushHtmlModule_ProvideHtmlParcelableFactory(Provider<PushHtmlFragment> provider) {
        this.IsEnabledMessage = provider;
    }

    private XPDynamicPushPdf ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 119;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        XPDynamicPushPdf xPDynamicPushPdfIsEnabledMessage = IsEnabledMessage(this.IsEnabledMessage.get());
        int i4 = IsEnabledMessageCompanion + 107;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return xPDynamicPushPdfIsEnabledMessage;
        }
        throw null;
    }

    public static PushHtmlModule_ProvideHtmlParcelableFactory FlutterError(Provider<PushHtmlFragment> provider) {
        int i = 2 % 2;
        PushHtmlModule_ProvideHtmlParcelableFactory pushHtmlModule_ProvideHtmlParcelableFactory = new PushHtmlModule_ProvideHtmlParcelableFactory(provider);
        int i2 = IsEnabledMessageCompanion + 65;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return pushHtmlModule_ProvideHtmlParcelableFactory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static XPDynamicPushPdf IsEnabledMessage(PushHtmlFragment pushHtmlFragment) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 17;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        XPDynamicPushPdf xPDynamicPushPdf = (XPDynamicPushPdf) Preconditions.IsEnabledMessage(PushHtmlModule.ColorUtils(pushHtmlFragment), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = FlutterError + 101;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return xPDynamicPushPdf;
    }
}
