package br.com.xpinc.stock.services.list.domain;

import br.com.xpinc.stock.services.list.data.BannerRepository;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class BannerInteractorImpl_Factory implements Factory<BannerInteractorImpl> {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final Provider<BannerRepository> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 21;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        BannerInteractorImpl bannerInteractorImplColorUtils = ColorUtils();
        int i4 = FlutterError + 99;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return bannerInteractorImplColorUtils;
        }
        throw null;
    }

    private BannerInteractorImpl ColorUtils() {
        int i = 2 % 2;
        BannerInteractorImpl bannerInteractorImpl = new BannerInteractorImpl(this.ColorUtils.get());
        int i2 = FlutterError + 113;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return bannerInteractorImpl;
    }
}
