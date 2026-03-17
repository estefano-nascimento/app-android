package br.com.xp.carteira.di;

import br.com.xp.shared.repositories.model.WhitelabelConfig;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes6.dex */
public final class BaseAppModule_ProvidesWhitelabelConfigFactory implements Factory<WhitelabelConfig> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final BaseAppModule ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 119;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        WhitelabelConfig whitelabelConfigColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = ColorUtilsCompanion + 15;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 16 / 0;
        }
        return whitelabelConfigColorUtilsCompanion;
    }

    private WhitelabelConfig ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 95;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion(this.ColorUtils);
        }
        ColorUtilsCompanion(this.ColorUtils);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static WhitelabelConfig ColorUtilsCompanion(BaseAppModule baseAppModule) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 23;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        WhitelabelConfig whitelabelConfig = (WhitelabelConfig) Preconditions.IsEnabledMessage(baseAppModule.ColorUtils(), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            return whitelabelConfig;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
