package br.com.xpinc.stock.exchange.di;

import br.com.xpinc.mobile.commons.environment.Environments;
import br.com.xpinc.stock.commons.p000enum.PlatformBrand;
import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigEnvironmentType;
import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import rico.com.br.library.bull.socketsdk.connection.socket.config.StringValueProvider;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0016\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e"}, d2 = {"Lbr/com/xpinc/stock/exchange/di/WebSocketQuoteUrl;", "Lrico/com/br/library/bull/socketsdk/connection/socket/config/StringValueProvider;", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "p0", "Lbr/com/xpinc/mobile/commons/environment/Environments;", "p1", "<init>", "(Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;Lbr/com/xpinc/mobile/commons/environment/Environments;)V", "", "IsEnabledMessage", "()Ljava/lang/String;", "ColorUtils", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "FlutterError", "Lbr/com/xpinc/mobile/commons/environment/Environments;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WebSocketQuoteUrl implements StringValueProvider {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final RemoteConfigRepository ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Environments ColorUtilsCompanion;

    public WebSocketQuoteUrl(RemoteConfigRepository remoteConfigRepository, Environments environments) {
        Intrinsics.checkNotNullParameter(environments, "");
        this.ColorUtils = remoteConfigRepository;
        this.ColorUtilsCompanion = environments;
    }

    @Override // rico.com.br.library.bull.socketsdk.connection.socket.config.StringValueProvider
    public final String IsEnabledMessage() {
        String strCoroutineDebuggingKt;
        int i = 2 % 2;
        RemoteConfigEnvironmentType.Companion companion = RemoteConfigEnvironmentType.INSTANCE;
        PlatformBrand.Companion companion2 = PlatformBrand.INSTANCE;
        String strFlutterError = RemoteConfigEnvironmentType.Companion.FlutterError(PlatformBrand.Companion.FlutterError(this.ColorUtilsCompanion));
        RemoteConfigRepository remoteConfigRepository = this.ColorUtils;
        if (remoteConfigRepository != null) {
            strCoroutineDebuggingKt = remoteConfigRepository.CoroutineDebuggingKt();
            int i2 = ColorUtilsCompanion + 5;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
        } else {
            strCoroutineDebuggingKt = null;
        }
        if (strCoroutineDebuggingKt == null) {
            return strFlutterError;
        }
        int i4 = ColorUtilsCompanion + 49;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            if (!(!StringsKt.isBlank(strCoroutineDebuggingKt))) {
                return strFlutterError;
            }
        } else if (!(!StringsKt.isBlank(strCoroutineDebuggingKt))) {
            return strFlutterError;
        }
        return strCoroutineDebuggingKt;
    }
}
