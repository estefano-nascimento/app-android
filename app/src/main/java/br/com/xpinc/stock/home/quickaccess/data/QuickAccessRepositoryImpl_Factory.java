package br.com.xpinc.stock.home.quickaccess.data;

import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class QuickAccessRepositoryImpl_Factory implements Factory<QuickAccessRepositoryImpl> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final Provider<QuickAccessService> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 13;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return FlutterError();
        }
        FlutterError();
        throw null;
    }

    private QuickAccessRepositoryImpl_Factory(Provider<QuickAccessService> provider) {
        this.IsEnabledMessageCompanion = provider;
    }

    private QuickAccessRepositoryImpl FlutterError() {
        int i = 2 % 2;
        QuickAccessRepositoryImpl quickAccessRepositoryImpl = new QuickAccessRepositoryImpl(this.IsEnabledMessageCompanion.get());
        int i2 = ColorUtils + 29;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return quickAccessRepositoryImpl;
        }
        throw null;
    }

    public static QuickAccessRepositoryImpl_Factory FlutterError(Provider<QuickAccessService> provider) {
        int i = 2 % 2;
        QuickAccessRepositoryImpl_Factory quickAccessRepositoryImpl_Factory = new QuickAccessRepositoryImpl_Factory(provider);
        int i2 = ColorUtils + 7;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return quickAccessRepositoryImpl_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
