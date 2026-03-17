package rico.com.br.library.bull.socketsdk.domain;

import io.reactivex.Completable;
import io.reactivex.Observable;
import io.reactivex.Single;
import kotlin.Metadata;
import rico.com.br.library.bull.socketsdk.data.model.ConnectionResult;
import rico.com.br.library.bull.socketsdk.data.model.ConnectionState;
import rico.com.br.library.bull.socketsdk.data.model.TypeChannel;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH&¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H&¢\u0006\u0004\b\u0011\u0010\u0012"}, d2 = {"Lrico/com/br/library/bull/socketsdk/domain/IControlConnectionHandler;", "", "Lio/reactivex/Single;", "Lrico/com/br/library/bull/socketsdk/data/model/ConnectionResult;", "IsEnabledMessageCompanion", "()Lio/reactivex/Single;", "Lio/reactivex/Completable;", "IsEnabledMessage", "()Lio/reactivex/Completable;", "Lio/reactivex/Observable;", "Lrico/com/br/library/bull/socketsdk/data/model/ConnectionState;", "ColorUtilsCompanion", "()Lio/reactivex/Observable;", "", "FlutterError", "()Z", "Lrico/com/br/library/bull/socketsdk/data/model/TypeChannel;", "ColorUtils", "()Lrico/com/br/library/bull/socketsdk/data/model/TypeChannel;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface IControlConnectionHandler {
    /* JADX INFO: renamed from: ColorUtils */
    TypeChannel getIsEnabledMessage();

    Observable<ConnectionState> ColorUtilsCompanion();

    boolean FlutterError();

    Completable IsEnabledMessage();

    Single<ConnectionResult> IsEnabledMessageCompanion();
}
