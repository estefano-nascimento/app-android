package br.com.xpinc.mobile.commons.session.infoaccount.provider.domain;

import br.com.xpinc.mobile.commons.session.infoaccount.provider.domain.model.InfoDigitalAccountCache;
import io.reactivex.Completable;
import io.reactivex.Flowable;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/mobile/commons/session/infoaccount/provider/domain/InfoDigitalAccountProvider;", "", "Lio/reactivex/Flowable;", "Lbr/com/xpinc/mobile/commons/session/infoaccount/provider/domain/model/InfoDigitalAccountCache;", "IsEnabledMessageCompanion", "()Lio/reactivex/Flowable;", "", "p0", "Lio/reactivex/Completable;", "ColorUtils", "(Z)Lio/reactivex/Completable;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface InfoDigitalAccountProvider {
    Completable ColorUtils(boolean p0);

    Flowable<InfoDigitalAccountCache> IsEnabledMessageCompanion();
}
