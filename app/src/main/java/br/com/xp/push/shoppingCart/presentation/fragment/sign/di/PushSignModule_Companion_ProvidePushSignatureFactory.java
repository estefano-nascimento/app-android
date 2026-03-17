package br.com.xp.push.shoppingCart.presentation.fragment.sign.di;

import br.com.xp.push.shoppingCart.data.model.XPPushSignContent;
import br.com.xp.push.shoppingCart.presentation.fragment.sign.di.PushSignModule;
import br.com.xp.push.shoppingCart.presentation.fragment.sign.presentation.PushSignFragment;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class PushSignModule_Companion_ProvidePushSignatureFactory implements Factory<XPPushSignContent> {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<PushSignFragment> ColorUtils;
    private final PushSignModule.Companion ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 25;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        XPPushSignContent xPPushSignContentColorUtils = ColorUtils();
        int i4 = IsEnabledMessage + 105;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return xPPushSignContentColorUtils;
    }

    private XPPushSignContent ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 7;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        XPPushSignContent xPPushSignContentColorUtilsCompanion = ColorUtilsCompanion(this.ColorUtilsCompanion, this.ColorUtils.get());
        int i4 = IsEnabledMessage + 69;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return xPPushSignContentColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static XPPushSignContent ColorUtilsCompanion(PushSignModule.Companion companion, PushSignFragment pushSignFragment) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 125;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        XPPushSignContent xPPushSignContent = (XPPushSignContent) Preconditions.IsEnabledMessage(companion.IsEnabledMessage(pushSignFragment), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessageCompanion + 13;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 49 / 0;
        }
        return xPPushSignContent;
    }
}
