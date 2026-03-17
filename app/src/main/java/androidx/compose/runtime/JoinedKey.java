package androidx.compose.runtime;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0080\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0007\u001a\u00020\u00062\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\f\u001a\u00020\t2\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u00018\u0006¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0013\u0010\f\u001a\u0004\u0018\u00010\u00018\u0006¢\u0006\u0006\n\u0004\b\f\u0010\u0012"}, d2 = {"Landroidx/compose/runtime/JoinedKey;", "", "p0", "p1", "<init>", "(Ljava/lang/Object;Ljava/lang/Object;)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "ColorUtils", "(Ljava/lang/Object;)I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "Ljava/lang/Object;", "FlutterError"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class JoinedKey {
    private final Object ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Object FlutterError;

    public JoinedKey(Object obj, Object obj2) {
        this.FlutterError = obj;
        this.ColorUtils = obj2;
    }

    public final int hashCode() {
        return (ColorUtils(this.FlutterError) * 31) + ColorUtils(this.ColorUtils);
    }

    private static int ColorUtils(Object p0) {
        if (p0 instanceof Enum) {
            return ((Enum) p0).ordinal();
        }
        if (p0 != null) {
            return p0.hashCode();
        }
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("JoinedKey(FlutterError=");
        sb.append(this.FlutterError);
        sb.append(", ColorUtils=");
        sb.append(this.ColorUtils);
        sb.append(')');
        return sb.toString();
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof JoinedKey)) {
            return false;
        }
        JoinedKey joinedKey = (JoinedKey) p0;
        return Intrinsics.areEqual(this.FlutterError, joinedKey.FlutterError) && Intrinsics.areEqual(this.ColorUtils, joinedKey.ColorUtils);
    }
}
