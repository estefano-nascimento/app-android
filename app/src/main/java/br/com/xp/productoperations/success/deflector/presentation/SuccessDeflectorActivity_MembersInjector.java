package br.com.xp.productoperations.success.deflector.presentation;

import br.com.xpinc.mobile.commons.adobe.IAdobe;
import br.com.xpinc.mobile.commons.base.BaseMvvmActivity_MembersInjector;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.security.screencaching.domain.SecurityScreenCachingConfig;
import dagger.MembersInjector;
import dagger.android.DispatchingAndroidInjector;
import dagger.android.support.DaggerAppCompatActivity_MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class SuccessDeflectorActivity_MembersInjector implements MembersInjector<SuccessDeflectorActivity> {
    private static int ColorUtils = 0;
    private static int WakelockPlusApiCompanion = 1;
    private final Provider<IAdobe> ColorUtilsCompanion;
    private final Provider<DaggerViewModelFactory> FlutterError;
    private final Provider<SecurityScreenCachingConfig> IsEnabledMessage;
    private final Provider<DispatchingAndroidInjector<Object>> IsEnabledMessageCompanion;

    public final /* synthetic */ void injectMembers(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 17;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion((SuccessDeflectorActivity) obj);
        int i4 = WakelockPlusApiCompanion + 3;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 37 / 0;
        }
    }

    private void ColorUtilsCompanion(SuccessDeflectorActivity successDeflectorActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 59;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        DaggerAppCompatActivity_MembersInjector.FlutterError(successDeflectorActivity, this.IsEnabledMessageCompanion.get());
        BaseMvvmActivity_MembersInjector.FlutterError(successDeflectorActivity, this.FlutterError.get());
        BaseMvvmActivity_MembersInjector.ColorUtilsCompanion(successDeflectorActivity, this.IsEnabledMessage.get());
        BaseMvvmActivity_MembersInjector.IsEnabledMessageCompanion(successDeflectorActivity, this.ColorUtilsCompanion.get());
        int i4 = ColorUtils + 73;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }
}
