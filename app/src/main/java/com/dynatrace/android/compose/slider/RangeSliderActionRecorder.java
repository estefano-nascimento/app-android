package com.dynatrace.android.compose.slider;

import com.dynatrace.android.agent.measurement.MeasurementProvider;
import com.dynatrace.android.compose.ClassBasedActionNameGeneratorKt;
import com.dynatrace.android.useraction.UserAction;
import com.dynatrace.android.useraction.UserActionFactory;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0011\u001a\u00020\u000f2\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0015R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0017"}, d2 = {"Lcom/dynatrace/android/compose/slider/RangeSliderActionRecorder;", "", "Lcom/dynatrace/android/agent/measurement/MeasurementProvider;", "measurementProvider", "Lcom/dynatrace/android/useraction/UserActionFactory;", "userActionFactory", "Lcom/dynatrace/android/compose/slider/RangeSliderInfo;", "sliderInfo", "", "semanticsName", "", "useSemantics", "<init>", "(Lcom/dynatrace/android/agent/measurement/MeasurementProvider;Lcom/dynatrace/android/useraction/UserActionFactory;Lcom/dynatrace/android/compose/slider/RangeSliderInfo;Ljava/lang/String;Z)V", "Lkotlin/Function0;", "", "onValueChangeFinished", "recordAction", "(Lkotlin/jvm/functions/Function0;)V", "Lcom/dynatrace/android/agent/measurement/MeasurementProvider;", "Ljava/lang/String;", "Lcom/dynatrace/android/compose/slider/RangeSliderInfo;", "Z", "Lcom/dynatrace/android/useraction/UserActionFactory;"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class RangeSliderActionRecorder {
    private final MeasurementProvider measurementProvider;
    private final String semanticsName;
    private final RangeSliderInfo sliderInfo;
    private final boolean useSemantics;
    private final UserActionFactory userActionFactory;

    public RangeSliderActionRecorder(MeasurementProvider measurementProvider, UserActionFactory userActionFactory, RangeSliderInfo sliderInfo, String str, boolean z) {
        Intrinsics.checkNotNullParameter(measurementProvider, "measurementProvider");
        Intrinsics.checkNotNullParameter(userActionFactory, "userActionFactory");
        Intrinsics.checkNotNullParameter(sliderInfo, "sliderInfo");
        this.measurementProvider = measurementProvider;
        this.userActionFactory = userActionFactory;
        this.sliderInfo = sliderInfo;
        this.semanticsName = str;
        this.useSemantics = z;
    }

    public final void recordAction(Function0<Unit> onValueChangeFinished) {
        UserAction userActionCreateUserAction = this.userActionFactory.createUserAction(ClassBasedActionNameGeneratorKt.generateActionName(this.sliderInfo, this.semanticsName, !this.useSemantics), this.measurementProvider.measure());
        userActionCreateUserAction.reportValue("function", this.sliderInfo.getSource().getClass().getName());
        userActionCreateUserAction.reportValue("toState", this.sliderInfo.getStartPuckPosition() + ".." + this.sliderInfo.getEndPuckPosition());
        userActionCreateUserAction.reportValue("type", "slide");
        if (onValueChangeFinished != null) {
            onValueChangeFinished.invoke();
        }
        userActionCreateUserAction.startTimer();
    }
}
