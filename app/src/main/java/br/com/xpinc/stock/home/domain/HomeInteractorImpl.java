package br.com.xpinc.stock.home.domain;

import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import br.com.xpinc.stock.home.data.HomeRepository;
import br.com.xpinc.stock.home.data.model.Home;
import br.com.xpinc.stock.home.domain.model.SimpleBanner;
import io.reactivex.Single;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\bH\u0016¢\u0006\u0004\b\u0010\u0010\u000bR\u0014\u0010\u0013\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0011\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014"}, d2 = {"Lbr/com/xpinc/stock/home/domain/HomeInteractorImpl;", "Lbr/com/xpinc/stock/home/domain/HomeInteractor;", "Lbr/com/xpinc/stock/home/data/HomeRepository;", "p0", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "p1", "<init>", "(Lbr/com/xpinc/stock/home/data/HomeRepository;Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;)V", "Lio/reactivex/Single;", "Lbr/com/xpinc/stock/home/data/model/Home;", "IsEnabledMessage", "()Lio/reactivex/Single;", "", "ColorUtilsCompanion", "()Z", "Lbr/com/xpinc/stock/home/domain/model/SimpleBanner;", "FlutterError", "ColorUtils", "Lbr/com/xpinc/stock/home/data/HomeRepository;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class HomeInteractorImpl implements HomeInteractor {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final HomeRepository IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final RemoteConfigRepository ColorUtils;

    @Inject
    public HomeInteractorImpl(HomeRepository homeRepository, RemoteConfigRepository remoteConfigRepository) {
        Intrinsics.checkNotNullParameter(homeRepository, "");
        Intrinsics.checkNotNullParameter(remoteConfigRepository, "");
        this.IsEnabledMessageCompanion = homeRepository;
        this.ColorUtils = remoteConfigRepository;
    }

    @Override // br.com.xpinc.stock.home.domain.HomeInteractor
    public final Single<Home> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 13;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Single<Home> singleIsEnabledMessage = this.IsEnabledMessageCompanion.IsEnabledMessage();
        int i4 = ColorUtilsCompanion + 65;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return singleIsEnabledMessage;
        }
        throw null;
    }

    @Override // br.com.xpinc.stock.home.domain.HomeInteractor
    public final boolean ColorUtilsCompanion() {
        int i = 2 % 2;
        if (this.ColorUtils.IsEnabledMessage("stocks_show_home_onboarding")) {
            boolean zIsEnabledMessageCompanion = this.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
            if (zIsEnabledMessageCompanion) {
                int i2 = IsEnabledMessage + 81;
                ColorUtilsCompanion = i2 % 128;
                if (i2 % 2 != 0) {
                    this.IsEnabledMessageCompanion.FlutterError();
                    int i3 = 79 / 0;
                } else {
                    this.IsEnabledMessageCompanion.FlutterError();
                }
            }
            if (zIsEnabledMessageCompanion) {
                int i4 = IsEnabledMessage + 55;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return true;
            }
        }
        int i6 = IsEnabledMessage + 71;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    @Override // br.com.xpinc.stock.home.domain.HomeInteractor
    public final Single<SimpleBanner> FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 123;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            this.IsEnabledMessageCompanion.ColorUtils();
            throw null;
        }
        Single<SimpleBanner> singleColorUtils = this.IsEnabledMessageCompanion.ColorUtils();
        int i3 = ColorUtilsCompanion + 11;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return singleColorUtils;
    }
}
