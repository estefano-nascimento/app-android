package br.com.xpinc.mobile.commons.dynamiclink.data;

import br.com.xpinc.mobile.commons.dynamiclink.domain.SelectedDynamicLinkEnvironment;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class DynamicLinkRepositoryImpl_Factory implements Factory<DynamicLinkRepositoryImpl> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final Provider<SelectedDynamicLinkEnvironment> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 19;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            FlutterError();
            throw null;
        }
        DynamicLinkRepositoryImpl dynamicLinkRepositoryImplFlutterError = FlutterError();
        int i3 = ColorUtilsCompanion + 113;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            return dynamicLinkRepositoryImplFlutterError;
        }
        obj.hashCode();
        throw null;
    }

    private DynamicLinkRepositoryImpl_Factory(Provider<SelectedDynamicLinkEnvironment> provider) {
        this.FlutterError = provider;
    }

    private DynamicLinkRepositoryImpl FlutterError() {
        int i = 2 % 2;
        DynamicLinkRepositoryImpl dynamicLinkRepositoryImpl = new DynamicLinkRepositoryImpl(this.FlutterError.get());
        int i2 = ColorUtils + 101;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return dynamicLinkRepositoryImpl;
        }
        throw null;
    }

    public static DynamicLinkRepositoryImpl_Factory ColorUtilsCompanion(Provider<SelectedDynamicLinkEnvironment> provider) {
        int i = 2 % 2;
        DynamicLinkRepositoryImpl_Factory dynamicLinkRepositoryImpl_Factory = new DynamicLinkRepositoryImpl_Factory(provider);
        int i2 = ColorUtils + 97;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return dynamicLinkRepositoryImpl_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
