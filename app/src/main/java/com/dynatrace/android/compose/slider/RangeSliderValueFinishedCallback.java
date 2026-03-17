package com.dynatrace.android.compose.slider;

import androidx.compose.ui.Modifier;
import com.dynatrace.android.agent.Global;
import com.dynatrace.android.agent.TimeLineProvider;
import com.dynatrace.android.agent.measurement.MeasurementProviderImpl;
import com.dynatrace.android.agent.util.Utility;
import com.dynatrace.android.compose.SemanticsManager;
import com.dynatrace.android.useraction.UserActionFactoryImpl;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BE\u0012\u0018\u0010\u0006\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0016\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0010R&\u0010\u0006\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0011R\u001c\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0012R(\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001c"}, d2 = {"Lcom/dynatrace/android/compose/slider/RangeSliderValueFinishedCallback;", "Lkotlin/Function0;", "", "Lkotlin/Function1;", "Lkotlin/ranges/ClosedFloatingPointRange;", "", "onValueChange", "Landroidx/compose/ui/Modifier;", "modifier", "onValueChangeFinished", "", "useSemantics", "<init>", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Z)V", "invoke", "()V", "Landroidx/compose/ui/Modifier;", "Lkotlin/jvm/functions/Function1;", "Lkotlin/jvm/functions/Function0;", "puckPositions", "Lkotlin/ranges/ClosedFloatingPointRange;", "getPuckPositions", "()Lkotlin/ranges/ClosedFloatingPointRange;", "setPuckPositions", "(Lkotlin/ranges/ClosedFloatingPointRange;)V", "", "tag", "Ljava/lang/String;", "Z"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class RangeSliderValueFinishedCallback implements Function0<Unit> {
    private final Modifier modifier;
    private final Function1<ClosedFloatingPointRange<Float>, Unit> onValueChange;
    private final Function0<Unit> onValueChangeFinished;
    private ClosedFloatingPointRange<Float> puckPositions;
    private final String tag;
    private final boolean useSemantics;

    public final ClosedFloatingPointRange<Float> getPuckPositions() {
        return this.puckPositions;
    }

    public final void setPuckPositions(ClosedFloatingPointRange<Float> closedFloatingPointRange) {
        Intrinsics.checkNotNullParameter(closedFloatingPointRange, "<set-?>");
        this.puckPositions = closedFloatingPointRange;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RangeSliderValueFinishedCallback(Function1<? super ClosedFloatingPointRange<Float>, Unit> onValueChange, Modifier modifier, Function0<Unit> function0, boolean z) {
        Intrinsics.checkNotNullParameter(onValueChange, "onValueChange");
        this.onValueChange = onValueChange;
        this.modifier = modifier;
        this.onValueChangeFinished = function0;
        this.useSemantics = z;
        this.tag = Global.LOG_PREFIX + "RangeSliderValueFinishedCallback";
        this.puckPositions = RangesKt.rangeTo(0.0f, 1.0f);
    }

    public /* synthetic */ RangeSliderValueFinishedCallback(Function1 function1, Modifier modifier, Function0 function0, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(function1, modifier, (i & 4) != 0 ? null : function0, z);
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        if (!Global.isAlive.get()) {
            Function0<Unit> function0 = this.onValueChangeFinished;
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        MeasurementProviderImpl measurementProviderImpl = new MeasurementProviderImpl(TimeLineProvider.GLOBAL_TIME_LINE_PROVIDER);
        UserActionFactoryImpl userActionFactoryImpl = new UserActionFactoryImpl();
        RangeSliderInfo rangeSliderInfo = new RangeSliderInfo(this.puckPositions.getStart().floatValue(), this.puckPositions.getEndInclusive().floatValue(), this.onValueChange);
        if (Global.DEBUG) {
            Utility.zlogD(this.tag, "onUA: " + rangeSliderInfo);
        }
        new RangeSliderActionRecorder(measurementProviderImpl, userActionFactoryImpl, rangeSliderInfo, SemanticsManager.INSTANCE.fetchSemanticsNameFromModifier(this.modifier), this.useSemantics).recordAction(this.onValueChangeFinished);
    }
}
