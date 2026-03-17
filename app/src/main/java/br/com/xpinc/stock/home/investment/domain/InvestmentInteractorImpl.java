package br.com.xpinc.stock.home.investment.domain;

import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import br.com.xpinc.stock.home.investment.data.InvestmentRepository;
import br.com.xpinc.stock.home.investment.domain.model.InvestmentLists;
import io.reactivex.Single;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xpinc/stock/home/investment/domain/InvestmentInteractorImpl;", "Lbr/com/xpinc/stock/home/investment/domain/InvestmentInteractor;", "Lbr/com/xpinc/stock/home/investment/data/InvestmentRepository;", "p0", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "p1", "<init>", "(Lbr/com/xpinc/stock/home/investment/data/InvestmentRepository;Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;)V", "", "Lio/reactivex/Single;", "Lbr/com/xpinc/stock/home/investment/domain/model/InvestmentLists;", "FlutterError", "(Ljava/lang/String;)Lio/reactivex/Single;", "", "IsEnabledMessage", "()Z", "ColorUtils", "Lbr/com/xpinc/stock/home/investment/data/InvestmentRepository;", "ColorUtilsCompanion", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InvestmentInteractorImpl implements InvestmentInteractor {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final InvestmentRepository ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final RemoteConfigRepository IsEnabledMessageCompanion;

    @Inject
    public InvestmentInteractorImpl(InvestmentRepository investmentRepository, RemoteConfigRepository remoteConfigRepository) {
        Intrinsics.checkNotNullParameter(investmentRepository, "");
        Intrinsics.checkNotNullParameter(remoteConfigRepository, "");
        this.ColorUtilsCompanion = investmentRepository;
        this.IsEnabledMessageCompanion = remoteConfigRepository;
    }

    @Override // br.com.xpinc.stock.home.investment.domain.InvestmentInteractor
    public final Single<InvestmentLists> FlutterError(String p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 27;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.ColorUtilsCompanion.ColorUtilsCompanion(p0);
        }
        this.ColorUtilsCompanion.ColorUtilsCompanion(p0);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.home.investment.domain.InvestmentInteractor
    public final boolean IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 53;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.IsEnabledMessageCompanion.IsEnabledMessage("stocks_search_asset_flutter");
        }
        this.IsEnabledMessageCompanion.IsEnabledMessage("stocks_search_asset_flutter");
        throw null;
    }
}
