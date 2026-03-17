package com.dynatrace.android.compose.slider;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B#\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\n\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bR \u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\fR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\r"}, d2 = {"Lcom/dynatrace/android/compose/slider/SliderValueChangedCallback;", "Lkotlin/Function1;", "", "", "onValueChange", "Lcom/dynatrace/android/compose/slider/SliderValueFinishedCallback;", "onValueChangeFinished", "<init>", "(Lkotlin/jvm/functions/Function1;Lcom/dynatrace/android/compose/slider/SliderValueFinishedCallback;)V", "value", "invoke", "(F)V", "Lkotlin/jvm/functions/Function1;", "Lcom/dynatrace/android/compose/slider/SliderValueFinishedCallback;"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class SliderValueChangedCallback implements Function1<Float, Unit> {
    private final Function1<Float, Unit> onValueChange;
    private final SliderValueFinishedCallback onValueChangeFinished;

    /* JADX WARN: Multi-variable type inference failed */
    public SliderValueChangedCallback(Function1<? super Float, Unit> onValueChange, SliderValueFinishedCallback onValueChangeFinished) {
        Intrinsics.checkNotNullParameter(onValueChange, "onValueChange");
        Intrinsics.checkNotNullParameter(onValueChangeFinished, "onValueChangeFinished");
        this.onValueChange = onValueChange;
        this.onValueChangeFinished = onValueChangeFinished;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(Float f) {
        invoke(f.floatValue());
        return Unit.INSTANCE;
    }

    public final void invoke(float value) {
        this.onValueChangeFinished.setPuckPosition(value);
        this.onValueChange.invoke(Float.valueOf(value));
    }
}
