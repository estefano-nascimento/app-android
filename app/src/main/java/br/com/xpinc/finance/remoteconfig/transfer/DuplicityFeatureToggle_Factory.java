package br.com.xpinc.finance.remoteconfig.transfer;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class DuplicityFeatureToggle_Factory implements Factory<DuplicityFeatureToggle> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final Provider<FirebaseRemoteConfig> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 85;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        DuplicityFeatureToggle duplicityFeatureToggleIsEnabledMessage = IsEnabledMessage();
        int i4 = ColorUtilsCompanion + 73;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return duplicityFeatureToggleIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private DuplicityFeatureToggle_Factory(Provider<FirebaseRemoteConfig> provider) {
        this.ColorUtils = provider;
    }

    private DuplicityFeatureToggle IsEnabledMessage() {
        int i = 2 % 2;
        DuplicityFeatureToggle duplicityFeatureToggle = new DuplicityFeatureToggle(this.ColorUtils.get());
        int i2 = ColorUtilsCompanion + 49;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return duplicityFeatureToggle;
    }

    public static DuplicityFeatureToggle_Factory IsEnabledMessageCompanion(Provider<FirebaseRemoteConfig> provider) {
        int i = 2 % 2;
        DuplicityFeatureToggle_Factory duplicityFeatureToggle_Factory = new DuplicityFeatureToggle_Factory(provider);
        int i2 = ColorUtilsCompanion + 25;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 9 / 0;
        }
        return duplicityFeatureToggle_Factory;
    }
}
