package br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.pattern;

import android.content.res.Resources;
import br.com.xpinc.mobile.commons.flavor.SelectedFlavor;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class ShortcutFactory_Factory implements Factory<ShortcutFactory> {
    private static int IsEnabledMessageCompanion = 0;
    private static int Messages_gKt = 1;
    private final Provider<CustomerCache> ColorUtils;
    private final Provider<Resources> ColorUtilsCompanion;
    private final Provider<SelectedFlavor> FlutterError;
    private final Provider<String> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 17;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ShortcutFactory shortcutFactoryColorUtils = ColorUtils();
        int i4 = Messages_gKt + 61;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return shortcutFactoryColorUtils;
        }
        throw null;
    }

    private ShortcutFactory_Factory(Provider<Resources> provider, Provider<String> provider2, Provider<CustomerCache> provider3, Provider<SelectedFlavor> provider4) {
        this.ColorUtilsCompanion = provider;
        this.IsEnabledMessage = provider2;
        this.ColorUtils = provider3;
        this.FlutterError = provider4;
    }

    private ShortcutFactory ColorUtils() {
        int i = 2 % 2;
        ShortcutFactory shortcutFactory = new ShortcutFactory(this.ColorUtilsCompanion.get(), this.IsEnabledMessage.get(), this.ColorUtils.get(), this.FlutterError.get());
        int i2 = Messages_gKt + 9;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return shortcutFactory;
    }

    public static ShortcutFactory_Factory IsEnabledMessageCompanion(Provider<Resources> provider, Provider<String> provider2, Provider<CustomerCache> provider3, Provider<SelectedFlavor> provider4) {
        int i = 2 % 2;
        ShortcutFactory_Factory shortcutFactory_Factory = new ShortcutFactory_Factory(provider, provider2, provider3, provider4);
        int i2 = Messages_gKt + 125;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 14 / 0;
        }
        return shortcutFactory_Factory;
    }
}
