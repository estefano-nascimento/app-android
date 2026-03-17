package br.com.xpinc.mobile.commons.linkhandler.domain;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes8.dex */
public final class AppLinkOptionsLinkDefault_Factory implements Factory<AppLinkOptionsLinkDefault> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 0;
    private static final AppLinkOptionsLinkDefault_Factory IsEnabledMessage = new AppLinkOptionsLinkDefault_Factory();
    private static int IsEnabledMessageCompanion = 1;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 91;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        AppLinkOptionsLinkDefault appLinkOptionsLinkDefaultIsEnabledMessage = IsEnabledMessage();
        if (i3 == 0) {
            int i4 = 0 / 0;
        }
        return appLinkOptionsLinkDefaultIsEnabledMessage;
    }

    static {
        int i = FlutterError + 83;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static AppLinkOptionsLinkDefault IsEnabledMessage() {
        int i = 2 % 2;
        AppLinkOptionsLinkDefault appLinkOptionsLinkDefault = new AppLinkOptionsLinkDefault();
        int i2 = ColorUtilsCompanion + 57;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return appLinkOptionsLinkDefault;
    }
}
