package br.com.xp.main.v2.main.presentation;

import br.com.xpinc.mobile.commons.adobe.IAdobe;
import br.com.xpinc.mobile.commons.base.BaseMvvmActivity_MembersInjector;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.cache.deeplink.IDeeplinkCache;
import br.com.xpinc.mobile.commons.preference.SecureStorage;
import br.com.xpinc.mobile.commons.security.screencaching.domain.SecurityScreenCachingConfig;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import dagger.MembersInjector;
import dagger.android.DispatchingAndroidInjector;
import dagger.android.support.DaggerAppCompatActivity_MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes2.dex */
public final class LinkupN1Activity_MembersInjector implements MembersInjector<LinkupN1Activity> {
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCompanion;
    private final Provider<DispatchingAndroidInjector<Object>> ColorUtils;
    private final Provider<SecureStorage> ColorUtilsCompanion;
    private final Provider<IAdobe> FlutterError;
    private final Provider<CustomerCache> IsEnabledMessage;
    private final Provider<IDeeplinkCache> IsEnabledMessageCompanion;
    private final Provider<SecurityScreenCachingConfig> Messages_gKt;
    private final Provider<DaggerViewModelFactory> ToggleMessage;

    public final /* synthetic */ void injectMembers(Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 71;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage((LinkupN1Activity) obj);
        if (i3 != 0) {
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        int i4 = WakelockPlusApiCompanion + 1;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    private void IsEnabledMessage(LinkupN1Activity linkupN1Activity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 121;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        DaggerAppCompatActivity_MembersInjector.FlutterError(linkupN1Activity, this.ColorUtils.get());
        BaseMvvmActivity_MembersInjector.FlutterError(linkupN1Activity, this.ToggleMessage.get());
        BaseMvvmActivity_MembersInjector.ColorUtilsCompanion(linkupN1Activity, this.Messages_gKt.get());
        BaseMvvmActivity_MembersInjector.IsEnabledMessageCompanion(linkupN1Activity, this.FlutterError.get());
        IsEnabledMessage(linkupN1Activity, this.ColorUtilsCompanion.get());
        IsEnabledMessage(linkupN1Activity, this.IsEnabledMessageCompanion.get());
        ColorUtilsCompanion(linkupN1Activity, this.IsEnabledMessage.get());
        int i4 = WakelockPlusApiCompanion + 17;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    public static void IsEnabledMessage(LinkupN1Activity linkupN1Activity, SecureStorage secureStorage) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 79;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        linkupN1Activity.secureStorage = secureStorage;
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = WakelockPlusApi + 47;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static void IsEnabledMessage(LinkupN1Activity linkupN1Activity, IDeeplinkCache iDeeplinkCache) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 67;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        linkupN1Activity.deeplinkCache = iDeeplinkCache;
        if (i3 == 0) {
            int i4 = 45 / 0;
        }
        int i5 = WakelockPlusApi + 119;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static void ColorUtilsCompanion(LinkupN1Activity linkupN1Activity, CustomerCache customerCache) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 25;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        linkupN1Activity.customerCache = customerCache;
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
