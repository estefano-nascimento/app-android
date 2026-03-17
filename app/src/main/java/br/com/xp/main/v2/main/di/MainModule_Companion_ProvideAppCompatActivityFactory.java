package br.com.xp.main.v2.main.di;

import androidx.appcompat.app.AppCompatActivity;
import br.com.xp.main.v2.main.di.MainModule;
import br.com.xp.main.v2.main.presentation.MainActivity;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class MainModule_Companion_ProvideAppCompatActivityFactory implements Factory<AppCompatActivity> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final MainModule.Companion FlutterError;
    private final Provider<MainActivity> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        AppCompatActivity appCompatActivityIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 93;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            appCompatActivityIsEnabledMessageCompanion = IsEnabledMessageCompanion();
            int i3 = 45 / 0;
        } else {
            appCompatActivityIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        }
        int i4 = ColorUtils + 59;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 90 / 0;
        }
        return appCompatActivityIsEnabledMessageCompanion;
    }

    private AppCompatActivity IsEnabledMessageCompanion() {
        AppCompatActivity appCompatActivityIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = ColorUtils + 97;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            appCompatActivityIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.FlutterError, this.IsEnabledMessageCompanion.get());
            int i3 = 39 / 0;
        } else {
            appCompatActivityIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.FlutterError, this.IsEnabledMessageCompanion.get());
        }
        int i4 = ColorUtils + 31;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 31 / 0;
        }
        return appCompatActivityIsEnabledMessageCompanion;
    }

    private static AppCompatActivity IsEnabledMessageCompanion(MainModule.Companion companion, MainActivity mainActivity) {
        int i = 2 % 2;
        int i2 = ColorUtils + 3;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(companion.IsEnabledMessageCompanion(mainActivity), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            return (AppCompatActivity) objIsEnabledMessage;
        }
        throw null;
    }
}
