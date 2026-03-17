package br.com.xpinc.stock.home.footerlinks.di;

import br.com.xpinc.stock.home.footerlinks.data.FooterLinksService;
import br.com.xpinc.stock.home.footerlinks.di.FooterLinksModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes8.dex */
public final class FooterLinksModule_Companion_ProvideServiceFactory implements Factory<FooterLinksService> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final FooterLinksModule.Companion ColorUtilsCompanion;
    private final Provider<Retrofit> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 37;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FooterLinksService footerLinksServiceIsEnabledMessage = IsEnabledMessage();
        int i4 = IsEnabledMessageCompanion + 37;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return footerLinksServiceIsEnabledMessage;
    }

    private FooterLinksService IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 107;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage(this.ColorUtilsCompanion, this.IsEnabledMessage.get());
        }
        IsEnabledMessage(this.ColorUtilsCompanion, this.IsEnabledMessage.get());
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static FooterLinksService IsEnabledMessage(FooterLinksModule.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtils + 1;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(companion.IsEnabledMessageCompanion(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            return (FooterLinksService) objIsEnabledMessage;
        }
        throw null;
    }
}
