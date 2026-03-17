package br.com.xpinc.mobile.commons.session.eventbus;

import br.com.xpinc.mobile.commons.session.eventbus.model.EventbusData;
import io.reactivex.Flowable;
import io.reactivex.Observable;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J/\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0016\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\rH&¢\u0006\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/mobile/commons/session/eventbus/Eventbus;", "", "", "p0", "", "p1", "", "ColorUtilsCompanion", "(Ljava/lang/String;Ljava/util/Map;)V", "Lio/reactivex/Observable;", "Lbr/com/xpinc/mobile/commons/session/eventbus/model/EventbusData;", "IsEnabledMessage", "(Ljava/lang/String;)Lio/reactivex/Observable;", "Lio/reactivex/Flowable;", "ColorUtils", "()Lio/reactivex/Flowable;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface Eventbus {
    Flowable<EventbusData> ColorUtils();

    void ColorUtilsCompanion(String p0, Map<String, ? extends Object> p1);

    Observable<EventbusData> IsEnabledMessage(String p0);
}
