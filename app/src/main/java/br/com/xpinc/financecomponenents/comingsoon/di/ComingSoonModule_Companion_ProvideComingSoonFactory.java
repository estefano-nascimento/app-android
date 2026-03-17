package br.com.xpinc.financecomponenents.comingsoon.di;

import br.com.xpinc.financecomponenents.comingsoon.ComingSoonActivity;
import br.com.xpinc.financecomponenents.comingsoon.di.ComingSoonModule;
import br.com.xpinc.financecomponenents.comingsoon.model.ComingSoon;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class ComingSoonModule_Companion_ProvideComingSoonFactory implements Factory<ComingSoon> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final ComingSoonModule.Companion ColorUtils;
    private final Provider<ComingSoonActivity> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 19;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ComingSoon comingSoonColorUtils = ColorUtils();
        int i4 = IsEnabledMessageCompanion + 65;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return comingSoonColorUtils;
    }

    private ComingSoon ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 21;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ComingSoon comingSoonIsEnabledMessage = IsEnabledMessage(this.ColorUtils, this.IsEnabledMessage.get());
        int i4 = ColorUtilsCompanion + 91;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return comingSoonIsEnabledMessage;
        }
        throw null;
    }

    private static ComingSoon IsEnabledMessage(ComingSoonModule.Companion companion, ComingSoonActivity comingSoonActivity) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 71;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ComingSoon comingSoon = (ComingSoon) Preconditions.IsEnabledMessage(companion.IsEnabledMessageCompanion(comingSoonActivity), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessageCompanion + 51;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return comingSoon;
    }
}
