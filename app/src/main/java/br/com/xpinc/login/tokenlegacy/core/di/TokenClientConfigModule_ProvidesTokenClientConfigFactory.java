package br.com.xpinc.login.tokenlegacy.core.di;

import br.com.xpinc.login.tokenlegacy.core.domain.XpTokenClientConfig;
import br.com.xpinc.mobile.commons.environment.Environments;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class TokenClientConfigModule_ProvidesTokenClientConfigFactory implements Factory<XpTokenClientConfig> {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final Provider<Environments> ColorUtils;
    private final TokenClientConfigModule IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 121;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion();
            obj.hashCode();
            throw null;
        }
        XpTokenClientConfig xpTokenClientConfigColorUtilsCompanion = ColorUtilsCompanion();
        int i3 = FlutterError + 43;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return xpTokenClientConfigColorUtilsCompanion;
        }
        throw null;
    }

    private XpTokenClientConfig ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 77;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils(this.IsEnabledMessageCompanion, this.ColorUtils.get());
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        XpTokenClientConfig xpTokenClientConfigColorUtils = ColorUtils(this.IsEnabledMessageCompanion, this.ColorUtils.get());
        int i3 = ColorUtilsCompanion + 53;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 36 / 0;
        }
        return xpTokenClientConfigColorUtils;
    }

    private static XpTokenClientConfig ColorUtils(TokenClientConfigModule tokenClientConfigModule, Environments environments) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 65;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        XpTokenClientConfig xpTokenClientConfig = (XpTokenClientConfig) Preconditions.IsEnabledMessage(tokenClientConfigModule.ColorUtils(environments), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = FlutterError + 87;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return xpTokenClientConfig;
        }
        throw null;
    }
}
