package br.com.xpinc.stock.home.investment.domain;

import br.com.xpinc.stock.home.investment.domain.model.InvestmentLists;
import io.reactivex.Single;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/stock/home/investment/domain/InvestmentInteractor;", "", "", "p0", "Lio/reactivex/Single;", "Lbr/com/xpinc/stock/home/investment/domain/model/InvestmentLists;", "FlutterError", "(Ljava/lang/String;)Lio/reactivex/Single;", "", "IsEnabledMessage", "()Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface InvestmentInteractor {

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    Single<InvestmentLists> FlutterError(String p0);

    boolean IsEnabledMessage();
}
