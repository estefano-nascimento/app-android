package br.com.xpinc.mobile.commons.mvp;

import br.com.xpinc.mobile.commons.adobe.IAdobe;
import br.com.xpinc.mobile.commons.security.screencaching.domain.SecurityScreenCachingConfig;
import dagger.android.DispatchingAndroidInjector;
import dagger.android.support.DaggerAppCompatActivity_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class BaseActivity_Factory implements Factory<BaseActivity> {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final Provider<DispatchingAndroidInjector<Object>> ColorUtils;
    private final Provider<SecurityScreenCachingConfig> IsEnabledMessage;
    private final Provider<IAdobe> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 25;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        BaseActivity baseActivityFlutterError = FlutterError();
        int i4 = FlutterError + 11;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return baseActivityFlutterError;
    }

    private BaseActivity FlutterError() {
        int i = 2 % 2;
        BaseActivity baseActivity = new BaseActivity();
        DaggerAppCompatActivity_MembersInjector.FlutterError(baseActivity, this.ColorUtils.get());
        BaseActivity_MembersInjector.IsEnabledMessageCompanion(baseActivity, this.IsEnabledMessage.get());
        BaseActivity_MembersInjector.FlutterError(baseActivity, this.IsEnabledMessageCompanion.get());
        int i2 = ColorUtilsCompanion + 113;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return baseActivity;
    }
}
