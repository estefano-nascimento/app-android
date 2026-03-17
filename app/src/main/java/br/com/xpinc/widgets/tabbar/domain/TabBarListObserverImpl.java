package br.com.xpinc.widgets.tabbar.domain;

import br.com.xpinc.widgets.tabbar.data.model.TabBarList;
import io.reactivex.Observable;
import io.reactivex.subjects.BehaviorSubject;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u001e\u0010\n\u001a\f\u0012\b\u0012\u0006*\u00020\u00050\u00050\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e"}, d2 = {"Lbr/com/xpinc/widgets/tabbar/domain/TabBarListObserverImpl;", "Lbr/com/xpinc/widgets/tabbar/domain/TabBarListObserver;", "<init>", "()V", "Lio/reactivex/Observable;", "Lbr/com/xpinc/widgets/tabbar/data/model/TabBarList;", "FlutterError", "()Lio/reactivex/Observable;", "p0", "", "ColorUtilsCompanion", "(Lbr/com/xpinc/widgets/tabbar/data/model/TabBarList;)V", "Lio/reactivex/subjects/BehaviorSubject;", "IsEnabledMessage", "Lio/reactivex/subjects/BehaviorSubject;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TabBarListObserverImpl implements TabBarListObserver {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final BehaviorSubject<TabBarList> ColorUtilsCompanion;

    @Inject
    public TabBarListObserverImpl() {
        BehaviorSubject<TabBarList> behaviorSubjectFlutterError = BehaviorSubject.FlutterError();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectFlutterError, "");
        this.ColorUtilsCompanion = behaviorSubjectFlutterError;
    }

    @Override // br.com.xpinc.widgets.tabbar.domain.TabBarListObserver
    public final Observable<TabBarList> FlutterError() {
        BehaviorSubject<TabBarList> behaviorSubject;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 35;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            behaviorSubject = this.ColorUtilsCompanion;
            int i4 = 79 / 0;
        } else {
            behaviorSubject = this.ColorUtilsCompanion;
        }
        int i5 = i2 + 95;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return behaviorSubject;
    }

    @Override // br.com.xpinc.widgets.tabbar.domain.TabBarListObserver
    public final void ColorUtilsCompanion(TabBarList p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 3;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtilsCompanion.onNext(p0);
        int i4 = ColorUtilsCompanion + 117;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }
}
