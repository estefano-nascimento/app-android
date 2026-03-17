package com.dynatrace.android.compose;

import com.dynatrace.android.agent.measurement.MeasurementProvider;
import com.dynatrace.android.useraction.UserAction;
import com.dynatrace.android.useraction.UserActionFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0013R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015"}, d2 = {"Lcom/dynatrace/android/compose/SwipeActionRecorder;", "", "Lcom/dynatrace/android/agent/measurement/MeasurementProvider;", "measurementProvider", "Lcom/dynatrace/android/useraction/UserActionFactory;", "userActionFactory", "Lcom/dynatrace/android/compose/SwipeableInfo;", "swipeableInfo", "", "semanticsName", "", "useSemantics", "<init>", "(Lcom/dynatrace/android/agent/measurement/MeasurementProvider;Lcom/dynatrace/android/useraction/UserActionFactory;Lcom/dynatrace/android/compose/SwipeableInfo;Ljava/lang/String;Z)V", "", "recordAction", "()V", "Lcom/dynatrace/android/agent/measurement/MeasurementProvider;", "Ljava/lang/String;", "Lcom/dynatrace/android/compose/SwipeableInfo;", "Z", "Lcom/dynatrace/android/useraction/UserActionFactory;"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class SwipeActionRecorder {
    private final MeasurementProvider measurementProvider;
    private final String semanticsName;
    private final SwipeableInfo swipeableInfo;
    private final boolean useSemantics;
    private final UserActionFactory userActionFactory;

    public SwipeActionRecorder(MeasurementProvider measurementProvider, UserActionFactory userActionFactory, SwipeableInfo swipeableInfo, String str, boolean z) {
        Intrinsics.checkNotNullParameter(measurementProvider, "measurementProvider");
        Intrinsics.checkNotNullParameter(userActionFactory, "userActionFactory");
        Intrinsics.checkNotNullParameter(swipeableInfo, "swipeableInfo");
        this.measurementProvider = measurementProvider;
        this.userActionFactory = userActionFactory;
        this.swipeableInfo = swipeableInfo;
        this.semanticsName = str;
        this.useSemantics = z;
    }

    public final void recordAction() {
        UserAction userActionCreateUserAction = this.userActionFactory.createUserAction(ClassBasedActionNameGeneratorKt.generateActionName(this.swipeableInfo, this.semanticsName, !this.useSemantics), this.measurementProvider.measure());
        userActionCreateUserAction.reportValue("state class", this.swipeableInfo.getSourceName());
        if (this.useSemantics) {
            userActionCreateUserAction.reportValue("fromState", this.swipeableInfo.getFromState());
            userActionCreateUserAction.reportValue("toState", this.swipeableInfo.getToState());
        }
        userActionCreateUserAction.reportValue("type", "swipe");
        userActionCreateUserAction.startTimer();
    }
}
