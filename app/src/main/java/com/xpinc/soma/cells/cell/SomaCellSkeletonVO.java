package com.xpinc.soma.cells.cell;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0013\u001a\u00020\u00028\u0007¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012"}, d2 = {"Lcom/xpinc/soma/cells/cell/SomaCellSkeletonVO;", "", "Lcom/xpinc/soma/cells/cell/SomaCellSkeletonType;", "p0", "<init>", "(Lcom/xpinc/soma/cells/cell/SomaCellSkeletonType;)V", "IsEnabledMessage", "(Lcom/xpinc/soma/cells/cell/SomaCellSkeletonType;)Lcom/xpinc/soma/cells/cell/SomaCellSkeletonVO;", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "FlutterError", "Lcom/xpinc/soma/cells/cell/SomaCellSkeletonType;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SomaCellSkeletonVO {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    final SomaCellSkeletonType ColorUtils;

    public SomaCellSkeletonVO(SomaCellSkeletonType somaCellSkeletonType) {
        Intrinsics.checkNotNullParameter(somaCellSkeletonType, "");
        this.ColorUtils = somaCellSkeletonType;
    }

    public /* synthetic */ SomaCellSkeletonVO(SomaCellSkeletonType somaCellSkeletonType, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? SomaCellSkeletonType.FlutterError : somaCellSkeletonType);
    }

    public final String toString() {
        SomaCellSkeletonType somaCellSkeletonType = this.ColorUtils;
        StringBuilder sb = new StringBuilder("SomaCellSkeletonVO(ColorUtils=");
        sb.append(somaCellSkeletonType);
        sb.append(")");
        return sb.toString();
    }

    public final int hashCode() {
        return this.ColorUtils.hashCode();
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        return (p0 instanceof SomaCellSkeletonVO) && this.ColorUtils == ((SomaCellSkeletonVO) p0).ColorUtils;
    }

    public static SomaCellSkeletonVO IsEnabledMessage(SomaCellSkeletonType p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        return new SomaCellSkeletonVO(p0);
    }

    public SomaCellSkeletonVO() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
