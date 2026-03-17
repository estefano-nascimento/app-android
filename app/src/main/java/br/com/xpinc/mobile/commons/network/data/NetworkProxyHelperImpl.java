package br.com.xpinc.mobile.commons.network.data;

import br.com.xpinc.mobile.commons.network.di.qualifiers.CommonsRetrofitBrandApiGee;
import br.com.xpinc.mobile.commons.networkproxy.NetworkProxyHelper;
import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B#\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\nR\u0014\u0010\u000e\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/mobile/commons/network/data/NetworkProxyHelperImpl;", "Lbr/com/xpinc/mobile/commons/networkproxy/NetworkProxyHelper;", "Lretrofit2/Retrofit;", "p0", "p1", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "p2", "<init>", "(Lretrofit2/Retrofit;Lretrofit2/Retrofit;Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;)V", "ColorUtils", "Lretrofit2/Retrofit;", "IsEnabledMessageCompanion", "ColorUtilsCompanion", "FlutterError", "IsEnabledMessage", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NetworkProxyHelperImpl implements NetworkProxyHelper {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Retrofit IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Retrofit FlutterError;
    private final RemoteConfig IsEnabledMessage;

    @Inject
    public NetworkProxyHelperImpl(@CommonsRetrofitBrandApiGee Retrofit retrofit, Retrofit retrofit3, RemoteConfig remoteConfig) {
        Intrinsics.checkNotNullParameter(retrofit, "");
        Intrinsics.checkNotNullParameter(retrofit3, "");
        Intrinsics.checkNotNullParameter(remoteConfig, "");
        this.IsEnabledMessageCompanion = retrofit;
        this.FlutterError = retrofit3;
        this.IsEnabledMessage = remoteConfig;
    }
}
