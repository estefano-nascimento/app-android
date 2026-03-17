package br.com.xpinc.mobile.commons.preference.di;

import android.content.Context;
import android.content.SharedPreferences;
import br.com.xpinc.mobile.commons.preference.SecureStorage;
import br.com.xpinc.mobile.commons.preference.SecureStorageImpl;
import dagger.Module;
import dagger.Provides;
import io.flutter.plugins.sharedpreferences.SharedPreferencesPluginKt;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/mobile/commons/preference/di/CommonsPreferenceModule;", "", "<init>", "()V", "Landroid/content/Context;", "p0", "Landroid/content/SharedPreferences;", "ColorUtils", "(Landroid/content/Context;)Landroid/content/SharedPreferences;", "FlutterError", "Lbr/com/xpinc/mobile/commons/preference/SecureStorage;", "ColorUtilsCompanion", "(Landroid/content/Context;)Lbr/com/xpinc/mobile/commons/preference/SecureStorage;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public final class CommonsPreferenceModule {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;

    @Provides
    public final SharedPreferences ColorUtils(Context p0) {
        int i;
        int i2 = 2 % 2;
        int i3 = ColorUtils + 29;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            i = 1;
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            i = 0;
        }
        SharedPreferences sharedPreferences = p0.getSharedPreferences("DEFAULT_SHARED_PREFS", i);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "");
        return sharedPreferences;
    }

    @Provides
    public final SharedPreferences FlutterError(Context p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 15;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        SharedPreferences sharedPreferences = p0.getSharedPreferences(SharedPreferencesPluginKt.SHARED_PREFERENCES_NAME, 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "");
        int i4 = ColorUtils + 61;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return sharedPreferences;
        }
        throw null;
    }

    @Provides
    public final SecureStorage ColorUtilsCompanion(Context p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        SecureStorageImpl secureStorageImpl = new SecureStorageImpl(p0, new HashMap(), null, 4, null);
        int i2 = ColorUtils + 119;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 8 / 0;
        }
        return secureStorageImpl;
    }
}
