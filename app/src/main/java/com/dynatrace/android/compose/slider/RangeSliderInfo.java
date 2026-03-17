package com.dynatrace.android.compose.slider;

import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedFloatingPointRange;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0018\u0010\b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R,\u0010\b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u000e\u001a\u0004\b\u0014\u0010\u0010"}, d2 = {"Lcom/dynatrace/android/compose/slider/RangeSliderInfo;", "", "", "startPuckPosition", "endPuckPosition", "Lkotlin/Function1;", "Lkotlin/ranges/ClosedFloatingPointRange;", "", "source", "<init>", "(FFLkotlin/jvm/functions/Function1;)V", "", "toString", "()Ljava/lang/String;", CoreConstants.Wrapper.Type.FLUTTER, "getEndPuckPosition", "()F", "Lkotlin/jvm/functions/Function1;", "getSource", "()Lkotlin/jvm/functions/Function1;", "getStartPuckPosition"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class RangeSliderInfo {
    private final float endPuckPosition;
    private final Function1<ClosedFloatingPointRange<Float>, Unit> source;
    private final float startPuckPosition;

    public final float getEndPuckPosition() {
        return this.endPuckPosition;
    }

    public final Function1<ClosedFloatingPointRange<Float>, Unit> getSource() {
        return this.source;
    }

    public final float getStartPuckPosition() {
        return this.startPuckPosition;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RangeSliderInfo(float f, float f2, Function1<? super ClosedFloatingPointRange<Float>, Unit> source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.startPuckPosition = f;
        this.endPuckPosition = f2;
        this.source = source;
    }

    public final String toString() {
        return "RangeSliderInfo{startPuckPosition=" + this.startPuckPosition + ", endPuckPosition=" + this.endPuckPosition + ", source=" + this.source.getClass().getName() + '}';
    }
}
