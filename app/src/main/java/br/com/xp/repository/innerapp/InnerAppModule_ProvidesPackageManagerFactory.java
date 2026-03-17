package br.com.xp.repository.innerapp;

import android.app.Application;
import android.content.pm.PackageManager;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class InnerAppModule_ProvidesPackageManagerFactory implements Factory<PackageManager> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final InnerAppModule FlutterError;
    private final Provider<Application> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 65;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion();
        }
        IsEnabledMessageCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private PackageManager IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 61;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        PackageManager packageManagerIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.FlutterError, this.IsEnabledMessage.get());
        int i4 = ColorUtilsCompanion + 59;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return packageManagerIsEnabledMessageCompanion;
    }

    private static PackageManager IsEnabledMessageCompanion(InnerAppModule innerAppModule, Application application) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 55;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(innerAppModule.FlutterError(application), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            return (PackageManager) objIsEnabledMessage;
        }
        int i4 = 60 / 0;
        return (PackageManager) objIsEnabledMessage;
    }
}
