package br.com.xpinc.stock.commons.preferences.di;

import android.content.SharedPreferences;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import br.com.xpinc.stock.commons.preferences.AccountPreferencesStorage;
import com.squareup.moshi.Moshi;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class AccountPreferencesStorageModule_BindFlutterAccountPreferencesStorageFactory implements Factory<AccountPreferencesStorage> {
    private static int FlutterError = 0;
    private static int WakelockPlusApi = 1;
    private final AccountPreferencesStorageModule ColorUtils;
    private final Provider<CustomerCache> ColorUtilsCompanion;
    private final Provider<SharedPreferences> IsEnabledMessage;
    private final Provider<Moshi> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 19;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        AccountPreferencesStorage accountPreferencesStorageColorUtils = ColorUtils();
        int i4 = WakelockPlusApi + 119;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return accountPreferencesStorageColorUtils;
    }

    private AccountPreferencesStorageModule_BindFlutterAccountPreferencesStorageFactory(AccountPreferencesStorageModule accountPreferencesStorageModule, Provider<CustomerCache> provider, Provider<SharedPreferences> provider2, Provider<Moshi> provider3) {
        this.ColorUtils = accountPreferencesStorageModule;
        this.ColorUtilsCompanion = provider;
        this.IsEnabledMessage = provider2;
        this.IsEnabledMessageCompanion = provider3;
    }

    private AccountPreferencesStorage ColorUtils() {
        int i = 2 % 2;
        int i2 = FlutterError + 109;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        AccountPreferencesStorage accountPreferencesStorageColorUtilsCompanion = ColorUtilsCompanion(this.ColorUtils, this.ColorUtilsCompanion.get(), this.IsEnabledMessage.get(), this.IsEnabledMessageCompanion.get());
        int i4 = WakelockPlusApi + 3;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 96 / 0;
        }
        return accountPreferencesStorageColorUtilsCompanion;
    }

    public static AccountPreferencesStorageModule_BindFlutterAccountPreferencesStorageFactory ColorUtilsCompanion(AccountPreferencesStorageModule accountPreferencesStorageModule, Provider<CustomerCache> provider, Provider<SharedPreferences> provider2, Provider<Moshi> provider3) {
        int i = 2 % 2;
        AccountPreferencesStorageModule_BindFlutterAccountPreferencesStorageFactory accountPreferencesStorageModule_BindFlutterAccountPreferencesStorageFactory = new AccountPreferencesStorageModule_BindFlutterAccountPreferencesStorageFactory(accountPreferencesStorageModule, provider, provider2, provider3);
        int i2 = WakelockPlusApi + 15;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return accountPreferencesStorageModule_BindFlutterAccountPreferencesStorageFactory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static AccountPreferencesStorage ColorUtilsCompanion(AccountPreferencesStorageModule accountPreferencesStorageModule, CustomerCache customerCache, SharedPreferences sharedPreferences, Moshi moshi) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 55;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        AccountPreferencesStorage accountPreferencesStorage = (AccountPreferencesStorage) Preconditions.IsEnabledMessage(accountPreferencesStorageModule.IsEnabledMessageCompanion(customerCache, sharedPreferences, moshi), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = WakelockPlusApi + 63;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return accountPreferencesStorage;
        }
        obj.hashCode();
        throw null;
    }
}
