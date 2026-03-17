package rico.com.br.library.bull.socketsdk.domain;

import io.reactivex.Flowable;
import io.reactivex.Single;
import java.util.List;
import kotlin.Metadata;
import rico.com.br.library.bull.socketsdk.data.model.Custody;
import rico.com.br.library.bull.socketsdk.data.model.TradeModule;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005J5\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\r0\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH&¢\u0006\u0004\b\u000e\u0010\u000f"}, d2 = {"Lrico/com/br/library/bull/socketsdk/domain/IOrderConnection;", "Lrico/com/br/library/bull/socketsdk/domain/IControlConnectionHandler;", "Lio/reactivex/Flowable;", "Lrico/com/br/library/bull/socketsdk/data/model/Custody;", "ToggleMessage", "()Lio/reactivex/Flowable;", "", "p0", "", "p1", "Lrico/com/br/library/bull/socketsdk/data/model/TradeModule;", "p2", "Lio/reactivex/Single;", "", "IsEnabledMessageCompanion", "(JLjava/lang/String;Lrico/com/br/library/bull/socketsdk/data/model/TradeModule;)Lio/reactivex/Single;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface IOrderConnection extends IControlConnectionHandler {

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    Single<List<Custody>> IsEnabledMessageCompanion(long p0, String p1, TradeModule p2);

    Flowable<Custody> ToggleMessage();
}
