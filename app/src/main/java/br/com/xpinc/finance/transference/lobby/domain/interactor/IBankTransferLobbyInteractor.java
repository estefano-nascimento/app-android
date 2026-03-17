package br.com.xpinc.finance.transference.lobby.domain.interactor;

import br.com.xpinc.finance.transference.commons.model.NavigateUsing;
import io.reactivex.Single;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0006\u0010\u0005J\u0015\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0007\u0010\u0005J\u0015\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0002H&¢\u0006\u0004\b\t\u0010\u0005J\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u0002H&¢\u0006\u0004\b\n\u0010\u0005"}, d2 = {"Lbr/com/xpinc/finance/transference/lobby/domain/interactor/IBankTransferLobbyInteractor;", "", "Lio/reactivex/Single;", "Lbr/com/xpinc/finance/transference/commons/model/NavigateUsing;", "FlutterError", "()Lio/reactivex/Single;", "IsEnabledMessage", "ColorUtilsCompanion", "", "ColorUtils", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface IBankTransferLobbyInteractor {
    Single<Boolean> ColorUtils();

    Single<NavigateUsing> ColorUtilsCompanion();

    Single<NavigateUsing> FlutterError();

    Single<NavigateUsing> IsEnabledMessage();

    Single<Boolean> IsEnabledMessageCompanion();
}
