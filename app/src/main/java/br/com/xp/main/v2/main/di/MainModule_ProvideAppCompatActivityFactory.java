package br.com.xp.main.v2.main.di;

import androidx.appcompat.app.AppCompatActivity;
import br.com.xp.main.v2.main.presentation.MainActivity;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes2.dex */
public final class MainModule_ProvideAppCompatActivityFactory implements Factory<AppCompatActivity> {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<MainActivity> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 39;
        IsEnabledMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            ColorUtils();
            throw null;
        }
        AppCompatActivity appCompatActivityColorUtils = ColorUtils();
        int i3 = IsEnabledMessage + 35;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return appCompatActivityColorUtils;
        }
        obj.hashCode();
        throw null;
    }

    private MainModule_ProvideAppCompatActivityFactory(Provider<MainActivity> provider) {
        this.FlutterError = provider;
    }

    private AppCompatActivity ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 79;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessage(this.FlutterError.get());
        }
        int i3 = 69 / 0;
        return IsEnabledMessage(this.FlutterError.get());
    }

    public static MainModule_ProvideAppCompatActivityFactory IsEnabledMessageCompanion(Provider<MainActivity> provider) {
        int i = 2 % 2;
        MainModule_ProvideAppCompatActivityFactory mainModule_ProvideAppCompatActivityFactory = new MainModule_ProvideAppCompatActivityFactory(provider);
        int i2 = IsEnabledMessageCompanion + 87;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 17 / 0;
        }
        return mainModule_ProvideAppCompatActivityFactory;
    }

    private static AppCompatActivity IsEnabledMessage(MainActivity mainActivity) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 37;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        AppCompatActivity appCompatActivity = (AppCompatActivity) Preconditions.IsEnabledMessage(MainModule.ColorUtils(mainActivity), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessage + 19;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return appCompatActivity;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
