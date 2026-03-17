package br.com.xp.notificationcenter.observer;

import io.reactivex.Observable;
import io.reactivex.subjects.BehaviorSubject;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u001e\u0010\u000f\u001a\f\u0012\b\u0012\u0006*\u00020\u00050\u00050\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e"}, d2 = {"Lbr/com/xp/notificationcenter/observer/ApprovalsAnswerObserverImpl;", "Lbr/com/xp/notificationcenter/observer/ApprovalsAnswerObserver;", "<init>", "()V", "Lio/reactivex/Observable;", "Lbr/com/xp/notificationcenter/observer/ApprovalsAnswerResult;", "ColorUtilsCompanion", "()Lio/reactivex/Observable;", "p0", "", "FlutterError", "(Lbr/com/xp/notificationcenter/observer/ApprovalsAnswerResult;)V", "Lio/reactivex/subjects/BehaviorSubject;", "IsEnabledMessage", "Lio/reactivex/subjects/BehaviorSubject;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ApprovalsAnswerObserverImpl implements ApprovalsAnswerObserver {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final BehaviorSubject<ApprovalsAnswerResult> IsEnabledMessageCompanion;

    @Inject
    public ApprovalsAnswerObserverImpl() {
        BehaviorSubject<ApprovalsAnswerResult> behaviorSubjectFlutterError = BehaviorSubject.FlutterError();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectFlutterError, "");
        this.IsEnabledMessageCompanion = behaviorSubjectFlutterError;
    }

    @Override // br.com.xp.notificationcenter.observer.ApprovalsAnswerObserver
    public final Observable<ApprovalsAnswerResult> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 7;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.IsEnabledMessageCompanion;
        }
        BehaviorSubject<ApprovalsAnswerResult> behaviorSubject = this.IsEnabledMessageCompanion;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.notificationcenter.observer.ApprovalsAnswerObserver
    public final void FlutterError(ApprovalsAnswerResult p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.IsEnabledMessageCompanion.onNext(p0);
        int i4 = IsEnabledMessageCompanion + 81;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }
}
