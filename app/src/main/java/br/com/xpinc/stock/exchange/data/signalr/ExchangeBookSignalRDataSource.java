package br.com.xpinc.stock.exchange.data.signalr;

import br.com.xpinc.stock.exchange.model.OfferBookEntity;
import io.reactivex.Completable;
import io.reactivex.Flowable;
import io.reactivex.Maybe;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J;\u0010\b\u001a \u0012\u001c\u0012\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00020\u00060\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\b\u0010\tJ-\u0010\u000b\u001a \u0012\u001c\u0012\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00020\u00060\nH&¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\r2\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H&¢\u0006\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/stock/exchange/data/signalr/ExchangeBookSignalRDataSource;", "", "", "", "p0", "Lio/reactivex/Maybe;", "Lkotlin/Pair;", "Lbr/com/xpinc/stock/exchange/model/OfferBookEntity;", "ColorUtilsCompanion", "(Ljava/util/List;)Lio/reactivex/Maybe;", "Lio/reactivex/Flowable;", "IsEnabledMessage", "()Lio/reactivex/Flowable;", "Lio/reactivex/Completable;", "ColorUtils", "(Ljava/util/List;)Lio/reactivex/Completable;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface ExchangeBookSignalRDataSource {

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    Completable ColorUtils(List<String> p0);

    Maybe<Pair<List<OfferBookEntity>, List<OfferBookEntity>>> ColorUtilsCompanion(List<String> p0);

    Flowable<Pair<List<OfferBookEntity>, List<OfferBookEntity>>> IsEnabledMessage();
}
