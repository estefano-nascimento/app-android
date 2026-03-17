package br.com.xpinc.acquisition.base.presentation;

import br.com.xpinc.mobile.commons.adobe.IAdobe;
import br.com.xpinc.mobile.commons.base.BaseMvvmActivity_MembersInjector;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.security.screencaching.domain.SecurityScreenCachingConfig;
import dagger.android.DispatchingAndroidInjector;
import dagger.android.support.DaggerAppCompatActivity_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class AcquisitionBaseActivity_Factory implements Factory<AcquisitionBaseActivity> {
    private static int ColorUtilsCompanion = 0;
    private static int ToggleMessage = 1;
    private final Provider<DispatchingAndroidInjector<Object>> ColorUtils;
    private final Provider<SecurityScreenCachingConfig> FlutterError;
    private final Provider<IAdobe> IsEnabledMessage;
    private final Provider<DaggerViewModelFactory> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 123;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            FlutterError();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        AcquisitionBaseActivity acquisitionBaseActivityFlutterError = FlutterError();
        int i3 = ToggleMessage + 75;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 35 / 0;
        }
        return acquisitionBaseActivityFlutterError;
    }

    private AcquisitionBaseActivity FlutterError() {
        int i = 2 % 2;
        AcquisitionBaseActivity acquisitionBaseActivity = new AcquisitionBaseActivity();
        DaggerAppCompatActivity_MembersInjector.FlutterError(acquisitionBaseActivity, this.ColorUtils.get());
        BaseMvvmActivity_MembersInjector.FlutterError(acquisitionBaseActivity, this.IsEnabledMessageCompanion.get());
        BaseMvvmActivity_MembersInjector.ColorUtilsCompanion(acquisitionBaseActivity, this.FlutterError.get());
        BaseMvvmActivity_MembersInjector.IsEnabledMessageCompanion(acquisitionBaseActivity, this.IsEnabledMessage.get());
        int i2 = ColorUtilsCompanion + 79;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionBaseActivity;
    }
}
