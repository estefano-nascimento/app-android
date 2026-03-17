package br.com.xpinc.login.tokenlegacy.core.di;

import br.com.xpinc.login.tokenlegacy.core.domain.XpTokenClientConfig;
import br.com.xpinc.mobile.commons.environment.Environments;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/login/tokenlegacy/core/di/TokenClientConfigModule;", "", "<init>", "()V", "Lbr/com/xpinc/mobile/commons/environment/Environments;", "p0", "Lbr/com/xpinc/login/tokenlegacy/core/domain/XpTokenClientConfig;", "ColorUtils", "(Lbr/com/xpinc/mobile/commons/environment/Environments;)Lbr/com/xpinc/login/tokenlegacy/core/domain/XpTokenClientConfig;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public final class TokenClientConfigModule {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Provides
    public final XpTokenClientConfig ColorUtils(final Environments p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        XpTokenClientConfig.Companion companion = XpTokenClientConfig.INSTANCE;
        XpTokenClientConfig xpTokenClientConfigColorUtilsCompanion = XpTokenClientConfig.Companion.ColorUtilsCompanion(new Function1() { // from class: br.com.xpinc.login.tokenlegacy.core.di.TokenClientConfigModule$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 5;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    TokenClientConfigModule.ColorUtilsCompanion(p0, (XpTokenClientConfig) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unitColorUtilsCompanion = TokenClientConfigModule.ColorUtilsCompanion(p0, (XpTokenClientConfig) obj);
                int i4 = FlutterError + 23;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 9 / 0;
                }
                return unitColorUtilsCompanion;
            }
        });
        int i2 = ColorUtilsCompanion + 45;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 31 / 0;
        }
        return xpTokenClientConfigColorUtilsCompanion;
    }

    private static final Unit FlutterError(Environments environments, XpTokenClientConfig xpTokenClientConfig) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 89;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(environments, "");
            Intrinsics.checkNotNullParameter(xpTokenClientConfig, "");
            xpTokenClientConfig.ColorUtils(environments);
            xpTokenClientConfig.ColorUtilsCompanion(environments.Messages_gKt());
            xpTokenClientConfig.ColorUtils(environments.WakelockPlusApiCompanion());
            Unit unit = Unit.INSTANCE;
            throw null;
        }
        Intrinsics.checkNotNullParameter(environments, "");
        Intrinsics.checkNotNullParameter(xpTokenClientConfig, "");
        xpTokenClientConfig.ColorUtils(environments);
        xpTokenClientConfig.ColorUtilsCompanion(environments.Messages_gKt());
        xpTokenClientConfig.ColorUtils(environments.WakelockPlusApiCompanion());
        Unit unit2 = Unit.INSTANCE;
        int i3 = IsEnabledMessageCompanion + 23;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return unit2;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(Environments environments, XpTokenClientConfig xpTokenClientConfig) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 89;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(environments, xpTokenClientConfig);
        int i4 = IsEnabledMessageCompanion + 89;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 93 / 0;
        }
        return unitFlutterError;
    }
}
