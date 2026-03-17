package br.com.xpinc.widgets.tabbar.domain;

import br.com.xpinc.widgets.tabbar.data.model.ModalPendency;
import br.com.xpinc.widgets.tabbar.data.model.TabBarList;
import io.reactivex.Flowable;
import io.reactivex.Single;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\r\u0010\u000e"}, d2 = {"Lbr/com/xpinc/widgets/tabbar/domain/TabBarInteractor;", "", "Lio/reactivex/Flowable;", "Lbr/com/xpinc/widgets/tabbar/data/model/TabBarList;", "IsEnabledMessage", "()Lio/reactivex/Flowable;", "", "p0", "Lio/reactivex/Single;", "", "FlutterError", "(I)Lio/reactivex/Single;", "Lbr/com/xpinc/widgets/tabbar/data/model/ModalPendency;", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/widgets/tabbar/data/model/ModalPendency;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface TabBarInteractor {
    Single<Boolean> FlutterError(int p0);

    Flowable<TabBarList> IsEnabledMessage();

    ModalPendency IsEnabledMessageCompanion();
}
