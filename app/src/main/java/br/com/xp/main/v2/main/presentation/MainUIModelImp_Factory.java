package br.com.xp.main.v2.main.presentation;

import android.content.res.Resources;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes2.dex */
public final class MainUIModelImp_Factory implements Factory<MainUIModelImp> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final Provider<Resources> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 25;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        MainUIModelImp mainUIModelImpColorUtils = ColorUtils();
        int i4 = ColorUtilsCompanion + 11;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return mainUIModelImpColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private MainUIModelImp_Factory(Provider<Resources> provider) {
        this.IsEnabledMessageCompanion = provider;
    }

    private MainUIModelImp ColorUtils() {
        int i = 2 % 2;
        MainUIModelImp mainUIModelImp = new MainUIModelImp(this.IsEnabledMessageCompanion.get());
        int i2 = ColorUtilsCompanion + 83;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return mainUIModelImp;
    }

    public static MainUIModelImp_Factory ColorUtilsCompanion(Provider<Resources> provider) {
        int i = 2 % 2;
        MainUIModelImp_Factory mainUIModelImp_Factory = new MainUIModelImp_Factory(provider);
        int i2 = IsEnabledMessage + 25;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return mainUIModelImp_Factory;
        }
        throw null;
    }
}
