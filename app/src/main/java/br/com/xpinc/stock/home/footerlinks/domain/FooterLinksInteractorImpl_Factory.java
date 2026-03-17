package br.com.xpinc.stock.home.footerlinks.domain;

import br.com.xpinc.stock.home.footerlinks.data.FooterLinksRepository;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class FooterLinksInteractorImpl_Factory implements Factory<FooterLinksInteractorImpl> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final Provider<FooterLinksRepository> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 35;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        FooterLinksInteractorImpl footerLinksInteractorImplColorUtils = ColorUtils();
        if (i3 == 0) {
            int i4 = 78 / 0;
        }
        return footerLinksInteractorImplColorUtils;
    }

    private FooterLinksInteractorImpl_Factory(Provider<FooterLinksRepository> provider) {
        this.ColorUtilsCompanion = provider;
    }

    private FooterLinksInteractorImpl ColorUtils() {
        int i = 2 % 2;
        FooterLinksInteractorImpl footerLinksInteractorImpl = new FooterLinksInteractorImpl(this.ColorUtilsCompanion.get());
        int i2 = FlutterError + 89;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return footerLinksInteractorImpl;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static FooterLinksInteractorImpl_Factory ColorUtils(Provider<FooterLinksRepository> provider) {
        int i = 2 % 2;
        FooterLinksInteractorImpl_Factory footerLinksInteractorImpl_Factory = new FooterLinksInteractorImpl_Factory(provider);
        int i2 = ColorUtils + 1;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return footerLinksInteractorImpl_Factory;
    }
}
