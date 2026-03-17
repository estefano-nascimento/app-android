package br.com.xpinc.mobile.commons.preference.di;

import android.content.Context;
import br.com.xpinc.mobile.commons.preference.SecureStorage;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class CommonsPreferenceModule_ProvideSecureStorageFactory implements Factory<SecureStorage> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final Provider<Context> IsEnabledMessage;
    private final CommonsPreferenceModule IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 43;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            FlutterError();
            throw null;
        }
        SecureStorage secureStorageFlutterError = FlutterError();
        int i3 = ColorUtils + 55;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return secureStorageFlutterError;
        }
        obj.hashCode();
        throw null;
    }

    private CommonsPreferenceModule_ProvideSecureStorageFactory(CommonsPreferenceModule commonsPreferenceModule, Provider<Context> provider) {
        this.IsEnabledMessageCompanion = commonsPreferenceModule;
        this.IsEnabledMessage = provider;
    }

    private SecureStorage FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtils + 113;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtils(this.IsEnabledMessageCompanion, this.IsEnabledMessage.get());
        }
        ColorUtils(this.IsEnabledMessageCompanion, this.IsEnabledMessage.get());
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static CommonsPreferenceModule_ProvideSecureStorageFactory ColorUtils(CommonsPreferenceModule commonsPreferenceModule, Provider<Context> provider) {
        int i = 2 % 2;
        CommonsPreferenceModule_ProvideSecureStorageFactory commonsPreferenceModule_ProvideSecureStorageFactory = new CommonsPreferenceModule_ProvideSecureStorageFactory(commonsPreferenceModule, provider);
        int i2 = ColorUtils + 17;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return commonsPreferenceModule_ProvideSecureStorageFactory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static SecureStorage ColorUtils(CommonsPreferenceModule commonsPreferenceModule, Context context) {
        int i = 2 % 2;
        int i2 = ColorUtils + 9;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        SecureStorage secureStorage = (SecureStorage) Preconditions.IsEnabledMessage(commonsPreferenceModule.ColorUtilsCompanion(context), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            return secureStorage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
