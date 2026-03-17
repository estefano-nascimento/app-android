package com.dynatrace.android.compose;

import com.dynatrace.android.agent.measurement.MeasurementProvider;
import com.dynatrace.android.useraction.UserAction;
import com.dynatrace.android.useraction.UserActionFactory;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\u0004\u0018\u00010\u00012\u000e\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0011R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013"}, d2 = {"Lcom/dynatrace/android/compose/ToggleActionRecorder;", "", "Lcom/dynatrace/android/agent/measurement/MeasurementProvider;", "measurementProvider", "Lcom/dynatrace/android/useraction/UserActionFactory;", "userActionFactory", "Lcom/dynatrace/android/compose/ToggleableInfo;", "toggleableInfo", "", "semanticsName", "<init>", "(Lcom/dynatrace/android/agent/measurement/MeasurementProvider;Lcom/dynatrace/android/useraction/UserActionFactory;Lcom/dynatrace/android/compose/ToggleableInfo;Ljava/lang/String;)V", "Lkotlin/Function0;", "function", "recordAction", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "Lcom/dynatrace/android/agent/measurement/MeasurementProvider;", "Ljava/lang/String;", "Lcom/dynatrace/android/compose/ToggleableInfo;", "Lcom/dynatrace/android/useraction/UserActionFactory;"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ToggleActionRecorder {
    private final MeasurementProvider measurementProvider;
    private final String semanticsName;
    private final ToggleableInfo toggleableInfo;
    private final UserActionFactory userActionFactory;

    public ToggleActionRecorder(MeasurementProvider measurementProvider, UserActionFactory userActionFactory, ToggleableInfo toggleableInfo, String str) {
        Intrinsics.checkNotNullParameter(measurementProvider, "measurementProvider");
        Intrinsics.checkNotNullParameter(userActionFactory, "userActionFactory");
        Intrinsics.checkNotNullParameter(toggleableInfo, "toggleableInfo");
        this.measurementProvider = measurementProvider;
        this.userActionFactory = userActionFactory;
        this.toggleableInfo = toggleableInfo;
        this.semanticsName = str;
    }

    public final Object recordAction(Function0<? extends Object> function) {
        Intrinsics.checkNotNullParameter(function, "function");
        UserAction userActionCreateUserAction = this.userActionFactory.createUserAction(ClassBasedActionNameGeneratorKt.generateActionName(this.toggleableInfo, this.semanticsName), this.measurementProvider.measure());
        userActionCreateUserAction.reportValue("role", String.valueOf(this.toggleableInfo.getRole()));
        userActionCreateUserAction.reportValue("function", this.toggleableInfo.getSourceName());
        userActionCreateUserAction.reportValue("fromState", this.toggleableInfo.getState().name());
        userActionCreateUserAction.reportValue("type", "toggle");
        Object objInvoke = function.invoke();
        userActionCreateUserAction.startTimer();
        return objInvoke;
    }
}
