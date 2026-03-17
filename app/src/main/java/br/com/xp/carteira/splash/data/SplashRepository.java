package br.com.xp.carteira.splash.data;

import br.com.xp.carteira.domain.WaitingRoomRequest;
import br.com.xp.carteira.domain.WaitingRoomResponse;
import br.com.xp.carteira.splash.data.service.SplashService;
import br.com.xp.carteira.splash.domain.SplashContract;
import io.reactivex.Flowable;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.Enumeration;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ResponseBody;
import retrofit2.Response;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006H\u0016¢\u0006\u0004\b\f\u0010\nJ+\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u00070\u00062\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014"}, d2 = {"Lbr/com/xp/carteira/splash/data/SplashRepository;", "Lbr/com/xp/carteira/splash/domain/SplashContract$IRepository;", "Lbr/com/xp/carteira/splash/data/service/SplashService;", "service", "<init>", "(Lbr/com/xp/carteira/splash/data/service/SplashService;)V", "Lio/reactivex/Flowable;", "Lretrofit2/Response;", "Lokhttp3/ResponseBody;", "isUserAuthorized", "()Lio/reactivex/Flowable;", "", "getUserIp", "id", "privateKeyId", "Lbr/com/xp/carteira/domain/WaitingRoomResponse;", "isWaitingRoomEnabled", "(Ljava/lang/String;Ljava/lang/String;)Lio/reactivex/Flowable;", "getLocalIpAddress", "()Ljava/lang/String;", "Lbr/com/xp/carteira/splash/data/service/SplashService;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SplashRepository implements SplashContract.IRepository {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final SplashService service;

    @Inject
    public SplashRepository(SplashService splashService) {
        Intrinsics.checkNotNullParameter(splashService, "");
        this.service = splashService;
    }

    @Override // br.com.xp.carteira.splash.domain.SplashContract.IRepository
    public final Flowable<Response<ResponseBody>> isUserAuthorized() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 67;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Flowable<Response<ResponseBody>> flowableIsUserAuthorized = this.service.isUserAuthorized();
        int i4 = IsEnabledMessage + 123;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 96 / 0;
        }
        return flowableIsUserAuthorized;
    }

    @Override // br.com.xp.carteira.splash.domain.SplashContract.IRepository
    public final Flowable<String> getUserIp() {
        Flowable<String> flowableJust;
        int i = 2 % 2;
        int i2 = ColorUtils + 125;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            flowableJust = Flowable.just(getLocalIpAddress());
            Intrinsics.checkNotNullExpressionValue(flowableJust, "");
            int i3 = 18 / 0;
        } else {
            flowableJust = Flowable.just(getLocalIpAddress());
            Intrinsics.checkNotNullExpressionValue(flowableJust, "");
        }
        int i4 = ColorUtils + 77;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return flowableJust;
    }

    @Override // br.com.xp.carteira.splash.domain.SplashContract.IRepository
    public final Flowable<Response<WaitingRoomResponse>> isWaitingRoomEnabled(String id, String privateKeyId) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(id, "");
        Intrinsics.checkNotNullParameter(privateKeyId, "");
        Flowable<Response<WaitingRoomResponse>> flowableIsWaitingRoomEnabled = this.service.isWaitingRoomEnabled(new WaitingRoomRequest(id, privateKeyId));
        int i2 = ColorUtils + 87;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 48 / 0;
        }
        return flowableIsWaitingRoomEnabled;
    }

    private final String getLocalIpAddress() {
        int i = 2 % 2;
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces.hasMoreElements()) {
                int i2 = IsEnabledMessage + 63;
                ColorUtils = i2 % 128;
                Object obj = null;
                if (i2 % 2 != 0) {
                    Enumeration<InetAddress> inetAddresses = networkInterfaces.nextElement().getInetAddresses();
                    while (inetAddresses.hasMoreElements()) {
                        int i3 = IsEnabledMessage + 119;
                        ColorUtils = i3 % 128;
                        int i4 = i3 % 2;
                        InetAddress inetAddressNextElement = inetAddresses.nextElement();
                        if (!inetAddressNextElement.isLoopbackAddress()) {
                            int i5 = IsEnabledMessage + 83;
                            ColorUtils = i5 % 128;
                            if (i5 % 2 != 0) {
                                String hostAddress = inetAddressNextElement.getHostAddress();
                                Intrinsics.checkNotNullExpressionValue(hostAddress, "");
                                return hostAddress;
                            }
                            Intrinsics.checkNotNullExpressionValue(inetAddressNextElement.getHostAddress(), "");
                            obj.hashCode();
                            throw null;
                        }
                    }
                } else {
                    networkInterfaces.nextElement().getInetAddresses();
                    throw null;
                }
            }
        } catch (Exception e) {
        }
        int i6 = ColorUtils + 31;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 42 / 0;
        }
        return "";
    }
}
