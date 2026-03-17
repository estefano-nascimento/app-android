package br.com.xp.repository.network.environment.dynamiclink;

import br.com.xpinc.mobile.commons.dynamiclink.domain.DynamicLinkEnvironment;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes.dex */
public final class DynamicLinkEnvironmentModule_ProvideEnvironmentFactory implements Factory<DynamicLinkEnvironment> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final DynamicLinkEnvironmentModule IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 97;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        DynamicLinkEnvironment dynamicLinkEnvironmentColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = ColorUtils + 39;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return dynamicLinkEnvironmentColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private DynamicLinkEnvironmentModule_ProvideEnvironmentFactory(DynamicLinkEnvironmentModule dynamicLinkEnvironmentModule) {
        this.IsEnabledMessage = dynamicLinkEnvironmentModule;
    }

    private DynamicLinkEnvironment ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 29;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        DynamicLinkEnvironment dynamicLinkEnvironmentIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.IsEnabledMessage);
        int i4 = ColorUtilsCompanion + 11;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return dynamicLinkEnvironmentIsEnabledMessageCompanion;
    }

    public static DynamicLinkEnvironmentModule_ProvideEnvironmentFactory FlutterError(DynamicLinkEnvironmentModule dynamicLinkEnvironmentModule) {
        int i = 2 % 2;
        DynamicLinkEnvironmentModule_ProvideEnvironmentFactory dynamicLinkEnvironmentModule_ProvideEnvironmentFactory = new DynamicLinkEnvironmentModule_ProvideEnvironmentFactory(dynamicLinkEnvironmentModule);
        int i2 = ColorUtilsCompanion + 99;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return dynamicLinkEnvironmentModule_ProvideEnvironmentFactory;
        }
        throw null;
    }

    private static DynamicLinkEnvironment IsEnabledMessageCompanion(DynamicLinkEnvironmentModule dynamicLinkEnvironmentModule) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 39;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        DynamicLinkEnvironment dynamicLinkEnvironment = (DynamicLinkEnvironment) Preconditions.IsEnabledMessage(dynamicLinkEnvironmentModule.IsEnabledMessageCompanion(), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtils + 65;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 32 / 0;
        }
        return dynamicLinkEnvironment;
    }
}
