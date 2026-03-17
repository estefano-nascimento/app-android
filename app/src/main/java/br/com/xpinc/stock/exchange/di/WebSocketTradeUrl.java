package br.com.xpinc.stock.exchange.di;

import br.com.xpinc.mobile.commons.environment.Environments;
import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import rico.com.br.library.bull.socketsdk.connection.socket.config.StringValueProvider;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0013\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0011\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\u0006\n\u0004\b\r\u0010\u000e"}, d2 = {"Lbr/com/xpinc/stock/exchange/di/WebSocketTradeUrl;", "Lrico/com/br/library/bull/socketsdk/connection/socket/config/StringValueProvider;", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "p0", "Lbr/com/xpinc/mobile/commons/environment/Environments;", "p1", "<init>", "(Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;Lbr/com/xpinc/mobile/commons/environment/Environments;)V", "", "IsEnabledMessage", "()Ljava/lang/String;", "FlutterError", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "ColorUtils", "Lbr/com/xpinc/mobile/commons/environment/Environments;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WebSocketTradeUrl implements StringValueProvider {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Environments IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final RemoteConfigRepository IsEnabledMessage;

    public WebSocketTradeUrl(RemoteConfigRepository remoteConfigRepository, Environments environments) {
        Intrinsics.checkNotNullParameter(environments, "");
        this.IsEnabledMessage = remoteConfigRepository;
        this.IsEnabledMessageCompanion = environments;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003a A[PHI: r1
      0x003a: PHI (r1v13 java.lang.String) = (r1v8 java.lang.String), (r1v18 java.lang.String) binds: [B:8:0x0033, B:5:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0035 A[PHI: r1 r2
      0x0035: PHI (r1v9 java.lang.String) = (r1v8 java.lang.String), (r1v18 java.lang.String) binds: [B:8:0x0033, B:5:0x0020] A[DONT_GENERATE, DONT_INLINE]
      0x0035: PHI (r2v2 br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository) = 
      (r2v1 br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository)
      (r2v9 br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository)
     binds: [B:8:0x0033, B:5:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // rico.com.br.library.bull.socketsdk.connection.socket.config.StringValueProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String IsEnabledMessage() {
        /*
            r6 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.exchange.di.WebSocketTradeUrl.IsEnabledMessageCompanion
            int r1 = r1 + 37
            int r2 = r1 % 128
            br.com.xpinc.stock.exchange.di.WebSocketTradeUrl.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L23
            br.com.xpinc.stock.commons.remoteConfig.RemoteConfigEnvironmentType$Companion r1 = br.com.xpinc.stock.commons.remoteConfig.RemoteConfigEnvironmentType.INSTANCE
            br.com.xpinc.stock.commons.enum.PlatformBrand$Companion r1 = br.com.xpinc.stock.commons.p000enum.PlatformBrand.INSTANCE
            br.com.xpinc.mobile.commons.environment.Environments r1 = r6.IsEnabledMessageCompanion
            br.com.xpinc.stock.commons.enum.PlatformBrand r1 = br.com.xpinc.stock.commons.p000enum.PlatformBrand.Companion.FlutterError(r1)
            java.lang.String r1 = br.com.xpinc.stock.commons.remoteConfig.RemoteConfigEnvironmentType.Companion.FlutterError(r1)
            br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository r2 = r6.IsEnabledMessage
            r3 = 0
            int r3 = r3 / r3
            if (r2 == 0) goto L3a
            goto L35
        L23:
            br.com.xpinc.stock.commons.remoteConfig.RemoteConfigEnvironmentType$Companion r1 = br.com.xpinc.stock.commons.remoteConfig.RemoteConfigEnvironmentType.INSTANCE
            br.com.xpinc.stock.commons.enum.PlatformBrand$Companion r1 = br.com.xpinc.stock.commons.p000enum.PlatformBrand.INSTANCE
            br.com.xpinc.mobile.commons.environment.Environments r1 = r6.IsEnabledMessageCompanion
            br.com.xpinc.stock.commons.enum.PlatformBrand r1 = br.com.xpinc.stock.commons.p000enum.PlatformBrand.Companion.FlutterError(r1)
            java.lang.String r1 = br.com.xpinc.stock.commons.remoteConfig.RemoteConfigEnvironmentType.Companion.FlutterError(r1)
            br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository r2 = r6.IsEnabledMessage
            if (r2 == 0) goto L3a
        L35:
            java.lang.String r2 = r2.ICustomTabsCallbackDefault()
            goto L3b
        L3a:
            r2 = 0
        L3b:
            r3 = 1
            if (r2 == 0) goto L52
            int r4 = br.com.xpinc.stock.exchange.di.WebSocketTradeUrl.IsEnabledMessageCompanion
            int r4 = r4 + 21
            int r5 = r4 % 128
            br.com.xpinc.stock.exchange.di.WebSocketTradeUrl.ColorUtilsCompanion = r5
            int r4 = r4 % r0
            r4 = r2
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            boolean r4 = kotlin.text.StringsKt.isBlank(r4)
            r4 = r4 ^ r3
            if (r4 != r3) goto L52
            r1 = r2
        L52:
            int r2 = br.com.xpinc.stock.exchange.di.WebSocketTradeUrl.IsEnabledMessageCompanion
            int r2 = r2 + r3
            int r3 = r2 % 128
            br.com.xpinc.stock.exchange.di.WebSocketTradeUrl.ColorUtilsCompanion = r3
            int r2 = r2 % r0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.exchange.di.WebSocketTradeUrl.IsEnabledMessage():java.lang.String");
    }
}
