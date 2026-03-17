package com.dynatrace.android.compose.slider;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedFloatingPointRange;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0004\u0012\u00020\u00040\u0001B)\u0012\u0018\u0010\u0005\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0004\u0012\u00020\u00040\u0001\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001e\u0010\u000b\u001a\u00020\u00042\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fR&\u0010\u0005\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0004\u0012\u00020\u00040\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\rR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000e"}, d2 = {"Lcom/dynatrace/android/compose/slider/RangeSliderValueChangedCallback;", "Lkotlin/Function1;", "Lkotlin/ranges/ClosedFloatingPointRange;", "", "", "onValueChange", "Lcom/dynatrace/android/compose/slider/RangeSliderValueFinishedCallback;", "onValueChangeFinished", "<init>", "(Lkotlin/jvm/functions/Function1;Lcom/dynatrace/android/compose/slider/RangeSliderValueFinishedCallback;)V", "value", "invoke", "(Lkotlin/ranges/ClosedFloatingPointRange;)V", "Lkotlin/jvm/functions/Function1;", "Lcom/dynatrace/android/compose/slider/RangeSliderValueFinishedCallback;"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class RangeSliderValueChangedCallback implements Function1<ClosedFloatingPointRange<Float>, Unit> {
    private final Function1<ClosedFloatingPointRange<Float>, Unit> onValueChange;
    private final RangeSliderValueFinishedCallback onValueChangeFinished;

    /* JADX WARN: Multi-variable type inference failed */
    public RangeSliderValueChangedCallback(Function1<? super ClosedFloatingPointRange<Float>, Unit> onValueChange, RangeSliderValueFinishedCallback onValueChangeFinished) {
        Intrinsics.checkNotNullParameter(onValueChange, "onValueChange");
        Intrinsics.checkNotNullParameter(onValueChangeFinished, "onValueChangeFinished");
        this.onValueChange = onValueChange;
        this.onValueChangeFinished = onValueChangeFinished;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Unit invoke(ClosedFloatingPointRange<Float> closedFloatingPointRange) {
        invoke2(closedFloatingPointRange);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(ClosedFloatingPointRange<Float> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.onValueChangeFinished.setPuckPositions(value);
        this.onValueChange.invoke(value);
    }
}
