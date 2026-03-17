package br.com.xp.push.shoppingCart.presentation.fragment.sign.di;

import br.com.xp.push.shoppingCart.data.model.XPPushSignContent;
import br.com.xp.push.shoppingCart.presentation.fragment.sign.presentation.PushSignFragment;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class PushSignModule_ProvidePushSignatureFactory implements Factory<XPPushSignContent> {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<PushSignFragment> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 87;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        XPPushSignContent xPPushSignContentIsEnabledMessage = IsEnabledMessage();
        int i4 = IsEnabledMessage + 79;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return xPPushSignContentIsEnabledMessage;
    }

    private PushSignModule_ProvidePushSignatureFactory(Provider<PushSignFragment> provider) {
        this.ColorUtils = provider;
    }

    private XPPushSignContent IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 101;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        XPPushSignContent xPPushSignContentFlutterError = FlutterError(this.ColorUtils.get());
        int i4 = IsEnabledMessage + 29;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return xPPushSignContentFlutterError;
    }

    public static PushSignModule_ProvidePushSignatureFactory ColorUtils(Provider<PushSignFragment> provider) {
        int i = 2 % 2;
        PushSignModule_ProvidePushSignatureFactory pushSignModule_ProvidePushSignatureFactory = new PushSignModule_ProvidePushSignatureFactory(provider);
        int i2 = IsEnabledMessage + 91;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return pushSignModule_ProvidePushSignatureFactory;
    }

    private static XPPushSignContent FlutterError(PushSignFragment pushSignFragment) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 107;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        XPPushSignContent xPPushSignContent = (XPPushSignContent) Preconditions.IsEnabledMessage(PushSignModule.IsEnabledMessage(pushSignFragment), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessageCompanion + 103;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return xPPushSignContent;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
