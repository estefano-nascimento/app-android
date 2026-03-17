package androidx.compose.foundation.lazy.layout;

import androidx.compose.foundation.lazy.layout.IntervalList;
import androidx.compose.runtime.collection.MutableVector;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00028\u0000¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\fJ9\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0018\u0010\u000f\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e\u0012\u0004\u0012\u00020\b0\rH\u0016¢\u0006\u0004\b\u000b\u0010\u0010J\u001e\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0006\u001a\u00020\u0005H\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0013\u0010\u0012R \u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e0\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0015R\u001e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0017R$\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00058\u0017@RX\u0096\u000e¢\u0006\f\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b\u0013\u0010\u0019"}, d2 = {"Landroidx/compose/foundation/lazy/layout/MutableIntervalList;", "T", "Landroidx/compose/foundation/lazy/layout/IntervalList;", "<init>", "()V", "", "p0", "p1", "", "ColorUtilsCompanion", "(ILjava/lang/Object;)V", "ColorUtils", "(I)V", "Lkotlin/Function1;", "Landroidx/compose/foundation/lazy/layout/IntervalList$Interval;", "p2", "(IILkotlin/jvm/functions/Function1;)V", "IsEnabledMessageCompanion", "(I)Landroidx/compose/foundation/lazy/layout/IntervalList$Interval;", "IsEnabledMessage", "Landroidx/compose/runtime/collection/MutableVector;", "Landroidx/compose/runtime/collection/MutableVector;", "FlutterError", "Landroidx/compose/foundation/lazy/layout/IntervalList$Interval;", "I", "()I"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MutableIntervalList<T> implements IntervalList<T> {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final MutableVector<IntervalList.Interval<T>> FlutterError = new MutableVector<>(new IntervalList.Interval[16]);

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public int IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private IntervalList.Interval<? extends T> ColorUtils;

    @Override // androidx.compose.foundation.lazy.layout.IntervalList
    public final void ColorUtils(int p0, int p1, Function1<? super IntervalList.Interval<? extends T>, Unit> p2) {
        ColorUtils(p0);
        ColorUtils(p1);
        if (p1 < p0) {
            StringBuilder sb = new StringBuilder("toIndex (");
            sb.append(p1);
            sb.append(") should be not smaller than fromIndex (");
            sb.append(p0);
            sb.append(')');
            throw new IllegalArgumentException(sb.toString().toString());
        }
        int iIsEnabledMessage = IntervalListKt.IsEnabledMessage(this.FlutterError, p0);
        int colorUtils = this.FlutterError.IsEnabledMessage[iIsEnabledMessage].getColorUtils();
        while (colorUtils <= p1) {
            IntervalList.Interval<T> interval = this.FlutterError.IsEnabledMessage[iIsEnabledMessage];
            p2.invoke(interval);
            colorUtils += interval.getIsEnabledMessageCompanion();
            iIsEnabledMessage++;
        }
    }

    @Override // androidx.compose.foundation.lazy.layout.IntervalList
    public final IntervalList.Interval<T> IsEnabledMessageCompanion(int p0) {
        ColorUtils(p0);
        return IsEnabledMessage(p0);
    }

    public final void ColorUtils(int p0) {
        if (p0 < 0 || p0 >= this.IsEnabledMessage) {
            StringBuilder sb = new StringBuilder("Index ");
            sb.append(p0);
            sb.append(", size ");
            sb.append(this.IsEnabledMessage);
            throw new IndexOutOfBoundsException(sb.toString());
        }
    }

    public final IntervalList.Interval<T> IsEnabledMessage(int p0) {
        IntervalList.Interval<? extends T> interval = this.ColorUtils;
        if (interval != null) {
            int colorUtils = interval.getColorUtils();
            if (p0 < interval.getColorUtils() + interval.getIsEnabledMessageCompanion() && colorUtils <= p0) {
                return interval;
            }
        }
        MutableVector<IntervalList.Interval<T>> mutableVector = this.FlutterError;
        IntervalList.Interval interval2 = (IntervalList.Interval<? extends T>) mutableVector.IsEnabledMessage[IntervalListKt.IsEnabledMessage(mutableVector, p0)];
        this.ColorUtils = interval2;
        return interval2;
    }

    public final void ColorUtilsCompanion(int p0, T p1) {
        if (p0 < 0) {
            StringBuilder sb = new StringBuilder("size should be >=0, but was ");
            sb.append(p0);
            throw new IllegalArgumentException(sb.toString().toString());
        }
        if (p0 == 0) {
            return;
        }
        IntervalList.Interval<T> interval = new IntervalList.Interval<>(this.IsEnabledMessage, p0, p1);
        this.IsEnabledMessage += p0;
        this.FlutterError.FlutterError(interval);
    }

    @Override // androidx.compose.foundation.lazy.layout.IntervalList
    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final int getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }
}
