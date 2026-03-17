package rico.com.br.library.bull.socketsdk.domain;

import io.reactivex.Flowable;
import io.reactivex.Maybe;
import java.util.List;
import kotlin.Metadata;
import rico.com.br.library.bull.socketsdk.data.model.Quote;
import rico.com.br.library.bull.socketsdk.data.model.SymbolSearch;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005J+\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\r\u0010\u000e"}, d2 = {"Lrico/com/br/library/bull/socketsdk/domain/IQuoteConnection;", "Lrico/com/br/library/bull/socketsdk/domain/IControlConnectionHandler;", "Lio/reactivex/Flowable;", "Lrico/com/br/library/bull/socketsdk/data/model/Quote;", "WakelockPlusApi", "()Lio/reactivex/Flowable;", "", "p0", "", "p1", "Lio/reactivex/Maybe;", "", "Lrico/com/br/library/bull/socketsdk/data/model/SymbolSearch;", "FlutterError", "(Ljava/lang/String;I)Lio/reactivex/Maybe;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface IQuoteConnection extends IControlConnectionHandler {

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    Maybe<List<SymbolSearch>> FlutterError(String p0, int p1);

    Flowable<Quote> WakelockPlusApi();
}
