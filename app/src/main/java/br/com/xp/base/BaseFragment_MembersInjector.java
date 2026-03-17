package br.com.xp.base;

import dagger.MembersInjector;
import dagger.android.DispatchingAndroidInjector;
import dagger.android.support.DaggerFragment_MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class BaseFragment_MembersInjector implements MembersInjector<BaseFragment> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<DispatchingAndroidInjector<Object>> androidInjectorProvider;

    public final /* synthetic */ void injectMembers(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 75;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        injectMembers((BaseFragment) obj);
        int i4 = ColorUtils + 9;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public BaseFragment_MembersInjector(Provider<DispatchingAndroidInjector<Object>> provider) {
        this.androidInjectorProvider = provider;
    }

    public static MembersInjector<BaseFragment> create(Provider<DispatchingAndroidInjector<Object>> provider) {
        int i = 2 % 2;
        BaseFragment_MembersInjector baseFragment_MembersInjector = new BaseFragment_MembersInjector(provider);
        int i2 = IsEnabledMessageCompanion + 81;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return baseFragment_MembersInjector;
        }
        throw null;
    }

    public final void injectMembers(BaseFragment baseFragment) {
        int i = 2 % 2;
        int i2 = ColorUtils + 85;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        DaggerFragment_MembersInjector.FlutterError(baseFragment, this.androidInjectorProvider.get());
        int i4 = ColorUtils + 69;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
