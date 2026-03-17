package com.dynatrace.android.compose.pullrefresh;

import com.dynatrace.android.agent.measurement.MeasurementProvider;
import com.dynatrace.android.compose.ClassBasedActionNameGeneratorKt;
import com.dynatrace.android.useraction.UserAction;
import com.dynatrace.android.useraction.UserActionFactory;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\u000f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0012R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014"}, d2 = {"Lcom/dynatrace/android/compose/pullrefresh/PullRefreshActionRecorder;", "", "Lcom/dynatrace/android/agent/measurement/MeasurementProvider;", "measurementProvider", "Lcom/dynatrace/android/useraction/UserActionFactory;", "userActionFactory", "Lcom/dynatrace/android/compose/pullrefresh/PullRefreshInfo;", "pullRefreshInfo", "", "semanticsName", "<init>", "(Lcom/dynatrace/android/agent/measurement/MeasurementProvider;Lcom/dynatrace/android/useraction/UserActionFactory;Lcom/dynatrace/android/compose/pullrefresh/PullRefreshInfo;Ljava/lang/String;)V", "Lkotlin/Function0;", "", "onRefresh", "recordAction", "(Lkotlin/jvm/functions/Function0;)V", "Lcom/dynatrace/android/agent/measurement/MeasurementProvider;", "Lcom/dynatrace/android/compose/pullrefresh/PullRefreshInfo;", "Ljava/lang/String;", "Lcom/dynatrace/android/useraction/UserActionFactory;"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class PullRefreshActionRecorder {
    private final MeasurementProvider measurementProvider;
    private final PullRefreshInfo pullRefreshInfo;
    private final String semanticsName;
    private final UserActionFactory userActionFactory;

    public PullRefreshActionRecorder(MeasurementProvider measurementProvider, UserActionFactory userActionFactory, PullRefreshInfo pullRefreshInfo, String str) {
        Intrinsics.checkNotNullParameter(measurementProvider, "measurementProvider");
        Intrinsics.checkNotNullParameter(userActionFactory, "userActionFactory");
        Intrinsics.checkNotNullParameter(pullRefreshInfo, "pullRefreshInfo");
        this.measurementProvider = measurementProvider;
        this.userActionFactory = userActionFactory;
        this.pullRefreshInfo = pullRefreshInfo;
        this.semanticsName = str;
    }

    public final void recordAction(Function0<Unit> onRefresh) {
        Intrinsics.checkNotNullParameter(onRefresh, "onRefresh");
        UserAction userActionCreateUserAction = this.userActionFactory.createUserAction(ClassBasedActionNameGeneratorKt.generateActionName(this.pullRefreshInfo, this.semanticsName), this.measurementProvider.measure());
        userActionCreateUserAction.reportValue("function", this.pullRefreshInfo.getOnRefresh().getClass().getName());
        userActionCreateUserAction.reportValue("type", "pull refresh");
        onRefresh.invoke();
        userActionCreateUserAction.startTimer();
    }
}
