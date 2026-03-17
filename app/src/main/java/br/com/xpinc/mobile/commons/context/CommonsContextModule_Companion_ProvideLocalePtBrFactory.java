package br.com.xpinc.mobile.commons.context;

import br.com.xpinc.mobile.commons.context.CommonsContextModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import java.util.Locale;

/* JADX INFO: loaded from: classes7.dex */
public final class CommonsContextModule_Companion_ProvideLocalePtBrFactory implements Factory<Locale> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final CommonsContextModule.Companion IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 97;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Locale localeColorUtilsCompanion = ColorUtilsCompanion();
        if (i3 != 0) {
            int i4 = 84 / 0;
        }
        return localeColorUtilsCompanion;
    }

    private Locale ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 91;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage(this.IsEnabledMessage);
        }
        IsEnabledMessage(this.IsEnabledMessage);
        throw null;
    }

    private static Locale IsEnabledMessage(CommonsContextModule.Companion companion) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 81;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(companion.IsEnabledMessage(), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            return (Locale) objIsEnabledMessage;
        }
        int i4 = 23 / 0;
        return (Locale) objIsEnabledMessage;
    }
}
