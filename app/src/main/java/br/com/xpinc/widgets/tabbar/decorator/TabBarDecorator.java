package br.com.xpinc.widgets.tabbar.decorator;

import br.com.xpinc.widgets.tabbar.data.TabBarRepository;
import br.com.xpinc.widgets.tabbar.data.model.TabBarList;
import io.reactivex.Flowable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u000b\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/widgets/tabbar/decorator/TabBarDecorator;", "Lbr/com/xpinc/widgets/tabbar/data/TabBarRepository;", "p0", "<init>", "(Lbr/com/xpinc/widgets/tabbar/data/TabBarRepository;)V", "Lio/reactivex/Flowable;", "Lbr/com/xpinc/widgets/tabbar/data/model/TabBarList;", "FlutterError", "()Lio/reactivex/Flowable;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/widgets/tabbar/data/TabBarRepository;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class TabBarDecorator implements TabBarRepository {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final TabBarRepository IsEnabledMessage;

    public TabBarDecorator(TabBarRepository tabBarRepository) {
        Intrinsics.checkNotNullParameter(tabBarRepository, "");
        this.IsEnabledMessage = tabBarRepository;
    }

    @Override // br.com.xpinc.widgets.tabbar.data.TabBarRepository
    public Flowable<TabBarList> FlutterError() {
        int i = 2 % 2;
        int i2 = FlutterError + 19;
        IsEnabledMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            this.IsEnabledMessage.FlutterError();
            throw null;
        }
        Flowable<TabBarList> flowableFlutterError = this.IsEnabledMessage.FlutterError();
        int i3 = IsEnabledMessage + 103;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            return flowableFlutterError;
        }
        obj.hashCode();
        throw null;
    }
}
