package br.com.xp.carteira.messaging;

import android.content.SharedPreferences;
import br.com.xpinc.mobile.commons.adobe.IAdobe;
import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes2.dex */
public final class MyFirebaseMessagingService_MembersInjector implements MembersInjector<MyFirebaseMessagingService> {
    private static int Messages_gKt = 0;
    private static int WakelockPlusApi = 1;
    private final Provider<CustomerCache> ColorUtils;
    private final Provider<RemoteConfig> ColorUtilsCompanion;
    private final Provider<IAdobe> FlutterError;
    private final Provider<IReporter> IsEnabledMessage;
    private final Provider<SharedPreferences> IsEnabledMessageCompanion;

    public final /* synthetic */ void injectMembers(Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 61;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion((MyFirebaseMessagingService) obj);
        int i4 = WakelockPlusApi + 63;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    private void IsEnabledMessageCompanion(MyFirebaseMessagingService myFirebaseMessagingService) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 85;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(myFirebaseMessagingService, this.IsEnabledMessageCompanion.get());
        IsEnabledMessage(myFirebaseMessagingService, this.ColorUtils.get());
        IsEnabledMessageCompanion(myFirebaseMessagingService, this.IsEnabledMessage.get());
        ColorUtils(myFirebaseMessagingService, this.ColorUtilsCompanion.get());
        IsEnabledMessageCompanion(myFirebaseMessagingService, this.FlutterError.get());
        int i4 = Messages_gKt + 37;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public static void IsEnabledMessageCompanion(MyFirebaseMessagingService myFirebaseMessagingService, SharedPreferences sharedPreferences) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 1;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        myFirebaseMessagingService.sharedPreferences = sharedPreferences;
        if (i3 != 0) {
            int i4 = 70 / 0;
        }
        int i5 = WakelockPlusApi + 67;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
    }

    public static void IsEnabledMessage(MyFirebaseMessagingService myFirebaseMessagingService, CustomerCache customerCache) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 41;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        myFirebaseMessagingService.customerCache = customerCache;
        int i4 = Messages_gKt + 111;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public static void IsEnabledMessageCompanion(MyFirebaseMessagingService myFirebaseMessagingService, IReporter iReporter) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 79;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        myFirebaseMessagingService.reporter = iReporter;
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = WakelockPlusApi + 93;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    public static void ColorUtils(MyFirebaseMessagingService myFirebaseMessagingService, RemoteConfig remoteConfig) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 117;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        myFirebaseMessagingService.remoteConfig = remoteConfig;
        int i4 = WakelockPlusApi + 119;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 64 / 0;
        }
    }

    public static void IsEnabledMessageCompanion(MyFirebaseMessagingService myFirebaseMessagingService, IAdobe iAdobe) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 87;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        myFirebaseMessagingService.adobe = iAdobe;
        if (i3 == 0) {
            throw null;
        }
    }
}
