package br.com.xp.main.v2.main.domain;

import br.com.xp.notificationcenter.domain.model.XPNotification;
import io.reactivex.Completable;
import io.reactivex.Maybe;
import io.reactivex.Single;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH&¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\u0010H&¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\tH&¢\u0006\u0004\b\u0013\u0010\u000bJ\u000f\u0010\u0014\u001a\u00020\tH&¢\u0006\u0004\b\u0014\u0010\u000bJ\u000f\u0010\u0015\u001a\u00020\tH&¢\u0006\u0004\b\u0015\u0010\u000bJ\u000f\u0010\u0016\u001a\u00020\tH&¢\u0006\u0004\b\u0016\u0010\u000bJ\u000f\u0010\u0017\u001a\u00020\u0006H&¢\u0006\u0004\b\u0017\u0010\b"}, d2 = {"Lbr/com/xp/main/v2/main/domain/MainInteractor;", "", "Lio/reactivex/Maybe;", "Lbr/com/xp/notificationcenter/domain/model/XPNotification;", "ColorUtils", "()Lio/reactivex/Maybe;", "Lio/reactivex/Completable;", "WakelockPlusApiCompanion", "()Lio/reactivex/Completable;", "", "IsEnabledMessageCompanion", "()Z", "ColorUtilsCompanion", "", "FlutterError", "()V", "Lio/reactivex/Single;", "IsEnabledMessage", "()Lio/reactivex/Single;", "ArtificialStackFrames", "WakelockPlusApi", "ToggleMessageCompanion", "ToggleMessage", "Messages_gKt"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface MainInteractor {
    boolean ArtificialStackFrames();

    Maybe<XPNotification> ColorUtils();

    boolean ColorUtilsCompanion();

    void FlutterError();

    Single<Boolean> IsEnabledMessage();

    boolean IsEnabledMessageCompanion();

    Completable Messages_gKt();

    boolean ToggleMessage();

    boolean ToggleMessageCompanion();

    boolean WakelockPlusApi();

    Completable WakelockPlusApiCompanion();
}
