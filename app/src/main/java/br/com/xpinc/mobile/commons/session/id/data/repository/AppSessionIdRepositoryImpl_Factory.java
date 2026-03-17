package br.com.xpinc.mobile.commons.session.id.data.repository;

import br.com.xpinc.mobile.commons.session.id.data.repository.model.AppSessionIdBuilder;
import br.com.xpinc.mobile.commons.session.id.data.repository.service.FirebaseInstallationService;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class AppSessionIdRepositoryImpl_Factory implements Factory<AppSessionIdRepositoryImpl> {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final Provider<FirebaseInstallationService> ColorUtils;
    private final Provider<AppSessionIdBuilder> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        AppSessionIdRepositoryImpl appSessionIdRepositoryImplColorUtils;
        int i = 2 % 2;
        int i2 = FlutterError + 43;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            appSessionIdRepositoryImplColorUtils = ColorUtils();
            int i3 = 62 / 0;
        } else {
            appSessionIdRepositoryImplColorUtils = ColorUtils();
        }
        int i4 = ColorUtilsCompanion + 57;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return appSessionIdRepositoryImplColorUtils;
    }

    private AppSessionIdRepositoryImpl_Factory(Provider<FirebaseInstallationService> provider, Provider<AppSessionIdBuilder> provider2) {
        this.ColorUtils = provider;
        this.IsEnabledMessage = provider2;
    }

    private AppSessionIdRepositoryImpl ColorUtils() {
        int i = 2 % 2;
        AppSessionIdRepositoryImpl appSessionIdRepositoryImpl = new AppSessionIdRepositoryImpl(this.ColorUtils.get(), this.IsEnabledMessage.get());
        int i2 = FlutterError + 53;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return appSessionIdRepositoryImpl;
    }

    public static AppSessionIdRepositoryImpl_Factory FlutterError(Provider<FirebaseInstallationService> provider, Provider<AppSessionIdBuilder> provider2) {
        int i = 2 % 2;
        AppSessionIdRepositoryImpl_Factory appSessionIdRepositoryImpl_Factory = new AppSessionIdRepositoryImpl_Factory(provider, provider2);
        int i2 = FlutterError + 19;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return appSessionIdRepositoryImpl_Factory;
    }
}
