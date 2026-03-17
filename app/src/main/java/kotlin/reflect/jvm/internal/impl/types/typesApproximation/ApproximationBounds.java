package kotlin.reflect.jvm.internal.impl.types.typesApproximation;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class ApproximationBounds<T> {
    private final T lower;
    private final T upper;

    public ApproximationBounds(T t, T t2) {
        this.lower = t;
        this.upper = t2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ApproximationBounds(lower=");
        sb.append(this.lower);
        sb.append(", upper=");
        sb.append(this.upper);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        T t = this.lower;
        int iHashCode = t == null ? 0 : t.hashCode();
        T t2 = this.upper;
        return (iHashCode * 31) + (t2 != null ? t2.hashCode() : 0);
    }

    public final T getUpper() {
        return this.upper;
    }

    public final T getLower() {
        return this.lower;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ApproximationBounds)) {
            return false;
        }
        ApproximationBounds approximationBounds = (ApproximationBounds) obj;
        return Intrinsics.areEqual(this.lower, approximationBounds.lower) && Intrinsics.areEqual(this.upper, approximationBounds.upper);
    }

    public final T component2() {
        return this.upper;
    }

    public final T component1() {
        return this.lower;
    }
}
