package br.com.xpinc.mobile.commons.session.id.data.repository.model;

import android.content.SharedPreferences;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class AppSessionIdBuilderImpl_Factory implements Factory<AppSessionIdBuilderImpl> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final Provider<SharedPreferences> preferencesProvider;

    @Override // javax.inject.Provider
    public final /* bridge */ /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 53;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        AppSessionIdBuilderImpl appSessionIdBuilderImpl = get();
        int i4 = FlutterError + 21;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return appSessionIdBuilderImpl;
    }

    public AppSessionIdBuilderImpl_Factory(Provider<SharedPreferences> provider) {
        this.preferencesProvider = provider;
    }

    @Override // javax.inject.Provider
    public final AppSessionIdBuilderImpl get() {
        int i = 2 % 2;
        AppSessionIdBuilderImpl appSessionIdBuilderImpl = new AppSessionIdBuilderImpl(this.preferencesProvider.get());
        int i2 = FlutterError + 93;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return appSessionIdBuilderImpl;
    }

    public static AppSessionIdBuilderImpl_Factory create(Provider<SharedPreferences> provider) {
        int i = 2 % 2;
        AppSessionIdBuilderImpl_Factory appSessionIdBuilderImpl_Factory = new AppSessionIdBuilderImpl_Factory(provider);
        int i2 = ColorUtils + 97;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return appSessionIdBuilderImpl_Factory;
    }

    public static AppSessionIdBuilderImpl newInstance(SharedPreferences sharedPreferences) {
        int i = 2 % 2;
        AppSessionIdBuilderImpl appSessionIdBuilderImpl = new AppSessionIdBuilderImpl(sharedPreferences);
        int i2 = ColorUtils + 63;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return appSessionIdBuilderImpl;
    }
}
