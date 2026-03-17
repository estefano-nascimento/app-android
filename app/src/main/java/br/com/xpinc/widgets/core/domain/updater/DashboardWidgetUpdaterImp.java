package br.com.xpinc.widgets.core.domain.updater;

import io.reactivex.subjects.BehaviorSubject;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001e\u0010\b\u001a\f\u0012\b\u0012\u0006*\u00020\u00050\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007"}, d2 = {"Lbr/com/xpinc/widgets/core/domain/updater/DashboardWidgetUpdaterImp;", "Lbr/com/xpinc/widgets/core/domain/updater/DashboardWidgetUpdater;", "<init>", "()V", "Lio/reactivex/subjects/BehaviorSubject;", "", "ColorUtils", "Lio/reactivex/subjects/BehaviorSubject;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DashboardWidgetUpdaterImp implements DashboardWidgetUpdater {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final BehaviorSubject<Unit> FlutterError;

    @Inject
    public DashboardWidgetUpdaterImp() {
        BehaviorSubject<Unit> behaviorSubjectFlutterError = BehaviorSubject.FlutterError();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectFlutterError, "");
        this.FlutterError = behaviorSubjectFlutterError;
    }
}
