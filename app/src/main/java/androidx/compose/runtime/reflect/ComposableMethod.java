package androidx.compose.runtime.reflect;

import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001J\u001a\u0010\u0004\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Landroidx/compose/runtime/reflect/ComposableMethod;", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Ljava/lang/reflect/Method;", "ColorUtils", "Ljava/lang/reflect/Method;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ComposableMethod {
    private final Method ColorUtils;

    public final boolean equals(Object p0) {
        if (p0 instanceof ComposableMethod) {
            return Intrinsics.areEqual(this.ColorUtils, ((ComposableMethod) p0).ColorUtils);
        }
        return false;
    }

    public final int hashCode() {
        return this.ColorUtils.hashCode();
    }
}
