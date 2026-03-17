package br.com.xp.base;

import br.com.xpinc.mobile.commons.adobe.IAdobe;
import dagger.MembersInjector;
import dagger.android.DispatchingAndroidInjector;
import dagger.android.support.DaggerAppCompatActivity_MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes2.dex */
public final class BaseActivity_MembersInjector implements MembersInjector<BaseActivity> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<IAdobe> adobeProvider;
    private final Provider<DispatchingAndroidInjector<Object>> androidInjectorProvider;

    public final /* bridge */ /* synthetic */ void injectMembers(Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 7;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        injectMembers((BaseActivity) obj);
        int i4 = FlutterError + 51;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public BaseActivity_MembersInjector(Provider<DispatchingAndroidInjector<Object>> provider, Provider<IAdobe> provider2) {
        this.androidInjectorProvider = provider;
        this.adobeProvider = provider2;
    }

    public static MembersInjector<BaseActivity> create(Provider<DispatchingAndroidInjector<Object>> provider, Provider<IAdobe> provider2) {
        int i = 2 % 2;
        BaseActivity_MembersInjector baseActivity_MembersInjector = new BaseActivity_MembersInjector(provider, provider2);
        int i2 = IsEnabledMessage + 27;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return baseActivity_MembersInjector;
    }

    public final void injectMembers(BaseActivity baseActivity) {
        int i = 2 % 2;
        int i2 = FlutterError + 31;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        DaggerAppCompatActivity_MembersInjector.FlutterError(baseActivity, this.androidInjectorProvider.get());
        injectAdobe(baseActivity, this.adobeProvider.get());
        int i4 = IsEnabledMessage + 79;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public static void injectAdobe(BaseActivity baseActivity, IAdobe iAdobe) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 57;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        baseActivity.adobe = iAdobe;
        int i4 = IsEnabledMessage + 57;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }
}
