package br.com.xp.productfilterrepository.data;

import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class WealthProductFilterRepositoryImpl_Factory implements Factory<WealthProductFilterRepositoryImpl> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<Integer> ColorUtils;
    private final Provider<WealthProductFiltersService> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 27;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        WealthProductFilterRepositoryImpl wealthProductFilterRepositoryImplIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ColorUtilsCompanion + 27;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return wealthProductFilterRepositoryImplIsEnabledMessageCompanion;
    }

    private WealthProductFilterRepositoryImpl IsEnabledMessageCompanion() {
        int i = 2 % 2;
        WealthProductFilterRepositoryImpl wealthProductFilterRepositoryImpl = new WealthProductFilterRepositoryImpl(this.FlutterError.get(), this.ColorUtils.get().intValue());
        int i2 = IsEnabledMessage + 105;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 21 / 0;
        }
        return wealthProductFilterRepositoryImpl;
    }
}
