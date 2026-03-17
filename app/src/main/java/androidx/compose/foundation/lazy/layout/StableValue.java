package androidx.compose.foundation.lazy.layout;

import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0083@\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00028\u0000¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\b\u001a\u00028\u00008\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007\u0088\u0001\t\u0092\u0001\u00028\u0000"}, d2 = {"Landroidx/compose/foundation/lazy/layout/StableValue;", "T", "", "p0", "ColorUtilsCompanion", "(Ljava/lang/Object;)Ljava/lang/Object;", "ColorUtils", "Ljava/lang/Object;", "IsEnabledMessageCompanion", "value"}, k = 1, mv = {1, 8, 0}, xi = 48)
@JvmInline
final class StableValue<T> {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final T IsEnabledMessageCompanion;

    public static <T> Object ColorUtilsCompanion(T t) {
        return t;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof StableValue) && Intrinsics.areEqual(this.IsEnabledMessageCompanion, ((StableValue) obj).IsEnabledMessageCompanion);
    }

    public final int hashCode() {
        T t = this.IsEnabledMessageCompanion;
        if (t == null) {
            return 0;
        }
        return t.hashCode();
    }

    public final String toString() {
        T t = this.IsEnabledMessageCompanion;
        StringBuilder sb = new StringBuilder("StableValue(value=");
        sb.append(t);
        sb.append(')');
        return sb.toString();
    }
}
