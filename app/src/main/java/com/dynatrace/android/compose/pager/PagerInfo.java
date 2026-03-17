package com.dynatrace.android.compose.pager;

import androidx.compose.foundation.gestures.Orientation;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\u0012\u0010\u000e"}, d2 = {"Lcom/dynatrace/android/compose/pager/PagerInfo;", "", "", "currentPage", "previousPage", "Landroidx/compose/foundation/gestures/Orientation;", "orientation", "<init>", "(IILandroidx/compose/foundation/gestures/Orientation;)V", "", "toString", "()Ljava/lang/String;", "I", "getCurrentPage", "()I", "Landroidx/compose/foundation/gestures/Orientation;", "getOrientation", "()Landroidx/compose/foundation/gestures/Orientation;", "getPreviousPage"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class PagerInfo {
    private final int currentPage;
    private final Orientation orientation;
    private final int previousPage;

    public final int getCurrentPage() {
        return this.currentPage;
    }

    public final Orientation getOrientation() {
        return this.orientation;
    }

    public final int getPreviousPage() {
        return this.previousPage;
    }

    public PagerInfo(int i, int i2, Orientation orientation) {
        Intrinsics.checkNotNullParameter(orientation, "orientation");
        this.currentPage = i;
        this.previousPage = i2;
        this.orientation = orientation;
    }

    public final String toString() {
        return "PagerInfo{currentPage=" + this.currentPage + ", previousPage=" + this.previousPage + ", orientation=" + this.orientation + '}';
    }
}
