package br.com.xpinc.stock.home.footerlinks.data;

import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class FooterLinksRepositoryImpl_Factory implements Factory<FooterLinksRepositoryImpl> {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<FooterLinksService> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 7;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion();
        }
        ColorUtilsCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private FooterLinksRepositoryImpl_Factory(Provider<FooterLinksService> provider) {
        this.ColorUtilsCompanion = provider;
    }

    private FooterLinksRepositoryImpl ColorUtilsCompanion() {
        int i = 2 % 2;
        FooterLinksRepositoryImpl footerLinksRepositoryImpl = new FooterLinksRepositoryImpl(this.ColorUtilsCompanion.get());
        int i2 = IsEnabledMessage + 99;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 31 / 0;
        }
        return footerLinksRepositoryImpl;
    }

    public static FooterLinksRepositoryImpl_Factory ColorUtilsCompanion(Provider<FooterLinksService> provider) {
        int i = 2 % 2;
        FooterLinksRepositoryImpl_Factory footerLinksRepositoryImpl_Factory = new FooterLinksRepositoryImpl_Factory(provider);
        int i2 = IsEnabledMessageCompanion + 79;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return footerLinksRepositoryImpl_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
