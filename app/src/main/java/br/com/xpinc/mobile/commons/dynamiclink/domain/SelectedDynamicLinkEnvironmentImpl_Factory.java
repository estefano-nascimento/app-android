package br.com.xpinc.mobile.commons.dynamiclink.domain;

import android.os.Process;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class SelectedDynamicLinkEnvironmentImpl_Factory implements Factory<SelectedDynamicLinkEnvironmentImpl> {
    private static int ColorUtils = 1;
    public static int ColorUtilsCompanion;
    public static int FlutterError;
    private static int IsEnabledMessage;
    private final Provider<DynamicLinkEnvironment> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 3;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtils();
        }
        ColorUtils();
        throw null;
    }

    private SelectedDynamicLinkEnvironmentImpl_Factory(Provider<DynamicLinkEnvironment> provider) {
        this.IsEnabledMessageCompanion = provider;
    }

    private SelectedDynamicLinkEnvironmentImpl ColorUtils() {
        int i = 2 % 2;
        SelectedDynamicLinkEnvironmentImpl selectedDynamicLinkEnvironmentImpl = new SelectedDynamicLinkEnvironmentImpl(this.IsEnabledMessageCompanion.get());
        int i2 = IsEnabledMessage + 73;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return selectedDynamicLinkEnvironmentImpl;
        }
        throw null;
    }

    public static SelectedDynamicLinkEnvironmentImpl_Factory IsEnabledMessageCompanion(Provider<DynamicLinkEnvironment> provider) {
        int i = 2 % 2;
        SelectedDynamicLinkEnvironmentImpl_Factory selectedDynamicLinkEnvironmentImpl_Factory = new SelectedDynamicLinkEnvironmentImpl_Factory(provider);
        int i2 = ColorUtils + 107;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 96 / 0;
        }
        return selectedDynamicLinkEnvironmentImpl_Factory;
    }

    public static int IsEnabledMessage() {
        int i = FlutterError;
        int i2 = i % 5105550;
        FlutterError = i + 1;
        if (i2 != 0) {
            return ColorUtilsCompanion;
        }
        int iMyPid = Process.myPid();
        ColorUtilsCompanion = iMyPid;
        return iMyPid;
    }
}
