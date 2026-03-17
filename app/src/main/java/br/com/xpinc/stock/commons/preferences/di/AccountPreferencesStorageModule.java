package br.com.xpinc.stock.commons.preferences.di;

import android.content.SharedPreferences;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import br.com.xpinc.stock.commons.preferences.AccountPreferencesStorage;
import br.com.xpinc.stock.commons.preferences.AccountPreferencesStorageImpl;
import com.squareup.moshi.Moshi;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\r\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\r\u0010\f"}, d2 = {"Lbr/com/xpinc/stock/commons/preferences/di/AccountPreferencesStorageModule;", "", "<init>", "()V", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "p0", "Landroid/content/SharedPreferences;", "p1", "Lcom/squareup/moshi/Moshi;", "p2", "Lbr/com/xpinc/stock/commons/preferences/AccountPreferencesStorage;", "ColorUtilsCompanion", "(Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;Landroid/content/SharedPreferences;Lcom/squareup/moshi/Moshi;)Lbr/com/xpinc/stock/commons/preferences/AccountPreferencesStorage;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public final class AccountPreferencesStorageModule {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;

    @Provides
    public final AccountPreferencesStorage ColorUtilsCompanion(CustomerCache p0, SharedPreferences p1, Moshi p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        AccountPreferencesStorageImpl accountPreferencesStorageImpl = new AccountPreferencesStorageImpl(p0, p1, false, p2);
        int i2 = FlutterError + 101;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return accountPreferencesStorageImpl;
    }

    @Provides
    public final AccountPreferencesStorage IsEnabledMessageCompanion(CustomerCache p0, SharedPreferences p1, Moshi p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        AccountPreferencesStorageImpl accountPreferencesStorageImpl = new AccountPreferencesStorageImpl(p0, p1, true, p2);
        int i2 = FlutterError + 99;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return accountPreferencesStorageImpl;
    }
}
