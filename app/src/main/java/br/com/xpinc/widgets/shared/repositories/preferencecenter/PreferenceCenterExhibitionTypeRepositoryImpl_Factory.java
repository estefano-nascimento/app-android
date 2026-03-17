package br.com.xpinc.widgets.shared.repositories.preferencecenter;

import br.com.xpinc.brands.repository.XpIncBrandsRepository;
import br.com.xpinc.mobile.commons.flavor.SelectedFlavor;
import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class PreferenceCenterExhibitionTypeRepositoryImpl_Factory implements Factory<PreferenceCenterExhibitionTypeRepositoryImpl> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final Provider<RemoteConfig> ColorUtils;
    private final Provider<XpIncBrandsRepository> FlutterError;
    private final Provider<SelectedFlavor> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 41;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        PreferenceCenterExhibitionTypeRepositoryImpl preferenceCenterExhibitionTypeRepositoryImplIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = IsEnabledMessage + 97;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 19 / 0;
        }
        return preferenceCenterExhibitionTypeRepositoryImplIsEnabledMessageCompanion;
    }

    private PreferenceCenterExhibitionTypeRepositoryImpl IsEnabledMessageCompanion() {
        int i = 2 % 2;
        PreferenceCenterExhibitionTypeRepositoryImpl preferenceCenterExhibitionTypeRepositoryImpl = new PreferenceCenterExhibitionTypeRepositoryImpl(this.IsEnabledMessageCompanion.get(), this.FlutterError.get(), this.ColorUtils.get());
        int i2 = IsEnabledMessage + 101;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return preferenceCenterExhibitionTypeRepositoryImpl;
    }
}
