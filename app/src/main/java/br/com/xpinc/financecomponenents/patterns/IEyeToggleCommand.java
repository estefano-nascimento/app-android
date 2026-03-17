package br.com.xpinc.financecomponenents.patterns;

import io.reactivex.Completable;
import io.reactivex.Observable;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0003H&¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/xpinc/financecomponenents/patterns/IEyeToggleCommand;", "", "Lio/reactivex/Observable;", "", "WakelockPlusApiCompanion", "()Lio/reactivex/Observable;", "p0", "Lio/reactivex/Completable;", "IsEnabledMessageCompanion", "(Z)Lio/reactivex/Completable;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface IEyeToggleCommand {
    Completable IsEnabledMessageCompanion(boolean p0);

    Observable<Boolean> WakelockPlusApiCompanion();
}
