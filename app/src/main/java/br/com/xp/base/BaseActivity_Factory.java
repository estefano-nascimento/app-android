package br.com.xp.base;

import br.com.xpinc.mobile.commons.adobe.IAdobe;
import dagger.android.DispatchingAndroidInjector;
import dagger.android.support.DaggerAppCompatActivity_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class BaseActivity_Factory implements Factory<BaseActivity> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final Provider<IAdobe> adobeProvider;
    private final Provider<DispatchingAndroidInjector<Object>> androidInjectorProvider;

    @Override // javax.inject.Provider
    public final /* bridge */ /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 121;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        BaseActivity baseActivity = get();
        int i4 = IsEnabledMessage + 27;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return baseActivity;
    }

    public BaseActivity_Factory(Provider<DispatchingAndroidInjector<Object>> provider, Provider<IAdobe> provider2) {
        this.androidInjectorProvider = provider;
        this.adobeProvider = provider2;
    }

    @Override // javax.inject.Provider
    public final BaseActivity get() {
        int i = 2 % 2;
        BaseActivity baseActivity = new BaseActivity();
        DaggerAppCompatActivity_MembersInjector.FlutterError(baseActivity, this.androidInjectorProvider.get());
        BaseActivity_MembersInjector.injectAdobe(baseActivity, this.adobeProvider.get());
        int i2 = FlutterError + 1;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return baseActivity;
    }

    public static BaseActivity_Factory create(Provider<DispatchingAndroidInjector<Object>> provider, Provider<IAdobe> provider2) {
        int i = 2 % 2;
        BaseActivity_Factory baseActivity_Factory = new BaseActivity_Factory(provider, provider2);
        int i2 = FlutterError + 25;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return baseActivity_Factory;
    }

    public static BaseActivity newInstance() {
        int i = 2 % 2;
        BaseActivity baseActivity = new BaseActivity();
        int i2 = FlutterError + 43;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return baseActivity;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
