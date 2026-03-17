package com.dynatrace.android.compose.slider;

import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\f\u001a\u0004\b\r\u0010\u000eR&\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011"}, d2 = {"Lcom/dynatrace/android/compose/slider/SliderInfo;", "", "", "puckPosition", "Lkotlin/Function1;", "", "source", "<init>", "(FLkotlin/jvm/functions/Function1;)V", "", "toString", "()Ljava/lang/String;", CoreConstants.Wrapper.Type.FLUTTER, "getPuckPosition", "()F", "Lkotlin/jvm/functions/Function1;", "getSource", "()Lkotlin/jvm/functions/Function1;"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class SliderInfo {
    private final float puckPosition;
    private final Function1<Float, Unit> source;

    public final float getPuckPosition() {
        return this.puckPosition;
    }

    public final Function1<Float, Unit> getSource() {
        return this.source;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SliderInfo(float f, Function1<? super Float, Unit> source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.puckPosition = f;
        this.source = source;
    }

    public final String toString() {
        return "SliderInfo{puckPosition=" + this.puckPosition + ", source=" + this.source.getClass().getName() + '}';
    }
}
