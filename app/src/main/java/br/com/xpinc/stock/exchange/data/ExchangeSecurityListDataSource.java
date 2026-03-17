package br.com.xpinc.stock.exchange.data;

import br.com.xpinc.stock.exchange.data.model.SecurityListResponse;
import br.com.xpinc.stock.exchange.domain.model.SecurityList;
import io.reactivex.Single;
import java.util.List;
import kotlin.Metadata;
import retrofit2.Response;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J/\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\b0\t0\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\bH&¢\u0006\u0004\b\u0006\u0010\u000b"}, d2 = {"Lbr/com/xpinc/stock/exchange/data/ExchangeSecurityListDataSource;", "", "", "p0", "Lio/reactivex/Single;", "Lbr/com/xpinc/stock/exchange/domain/model/SecurityList;", "ColorUtilsCompanion", "(Ljava/lang/String;)Lio/reactivex/Single;", "", "Lretrofit2/Response;", "Lbr/com/xpinc/stock/exchange/data/model/SecurityListResponse;", "(Ljava/util/List;)Lio/reactivex/Single;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface ExchangeSecurityListDataSource {
    Single<SecurityList> ColorUtilsCompanion(String p0);

    Single<Response<List<SecurityListResponse>>> ColorUtilsCompanion(List<String> p0);
}
