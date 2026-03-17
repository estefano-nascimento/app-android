package br.com.xpinc.stock.commons.preferences.di;

import android.content.SharedPreferences;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import br.com.xpinc.stock.commons.preferences.AccountPreferencesStorage;
import com.squareup.moshi.Moshi;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class AccountPreferencesStorageModule_BindAccountPreferencesStorageFactory implements Factory<AccountPreferencesStorage> {
    private static int ColorUtils = 0;
    private static int ToggleMessage = 1;
    private final Provider<CustomerCache> ColorUtilsCompanion;
    private final AccountPreferencesStorageModule FlutterError;
    private final Provider<Moshi> IsEnabledMessage;
    private final Provider<SharedPreferences> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 71;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion();
            throw null;
        }
        AccountPreferencesStorage accountPreferencesStorageIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i3 = ColorUtils + 45;
        ToggleMessage = i3 % 128;
        if (i3 % 2 != 0) {
            return accountPreferencesStorageIsEnabledMessageCompanion;
        }
        throw null;
    }

    private AccountPreferencesStorage IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 57;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion(this.FlutterError, this.ColorUtilsCompanion.get(), this.IsEnabledMessageCompanion.get(), this.IsEnabledMessage.get());
            throw null;
        }
        AccountPreferencesStorage accountPreferencesStorageColorUtilsCompanion = ColorUtilsCompanion(this.FlutterError, this.ColorUtilsCompanion.get(), this.IsEnabledMessageCompanion.get(), this.IsEnabledMessage.get());
        int i3 = ToggleMessage + 121;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 27 / 0;
        }
        return accountPreferencesStorageColorUtilsCompanion;
    }

    private static AccountPreferencesStorage ColorUtilsCompanion(AccountPreferencesStorageModule accountPreferencesStorageModule, CustomerCache customerCache, SharedPreferences sharedPreferences, Moshi moshi) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 59;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        AccountPreferencesStorage accountPreferencesStorage = (AccountPreferencesStorage) Preconditions.IsEnabledMessage(accountPreferencesStorageModule.ColorUtilsCompanion(customerCache, sharedPreferences, moshi), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtils + 73;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 69 / 0;
        }
        return accountPreferencesStorage;
    }
}
