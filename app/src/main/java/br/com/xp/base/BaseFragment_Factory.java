package br.com.xp.base;

import dagger.android.DispatchingAndroidInjector;
import dagger.android.support.DaggerFragment_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class BaseFragment_Factory implements Factory<BaseFragment> {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final Provider<DispatchingAndroidInjector<Object>> androidInjectorProvider;

    @Override // javax.inject.Provider
    public final /* bridge */ /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 73;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        BaseFragment baseFragment = get();
        int i4 = ColorUtilsCompanion + 39;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return baseFragment;
        }
        throw null;
    }

    public BaseFragment_Factory(Provider<DispatchingAndroidInjector<Object>> provider) {
        this.androidInjectorProvider = provider;
    }

    @Override // javax.inject.Provider
    public final BaseFragment get() {
        int i = 2 % 2;
        BaseFragment baseFragment = new BaseFragment();
        DaggerFragment_MembersInjector.FlutterError(baseFragment, this.androidInjectorProvider.get());
        int i2 = ColorUtilsCompanion + 27;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return baseFragment;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static BaseFragment_Factory create(Provider<DispatchingAndroidInjector<Object>> provider) {
        int i = 2 % 2;
        BaseFragment_Factory baseFragment_Factory = new BaseFragment_Factory(provider);
        int i2 = FlutterError + 111;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return baseFragment_Factory;
    }

    public static BaseFragment newInstance() {
        int i = 2 % 2;
        BaseFragment baseFragment = new BaseFragment();
        int i2 = FlutterError + 111;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return baseFragment;
    }
}
