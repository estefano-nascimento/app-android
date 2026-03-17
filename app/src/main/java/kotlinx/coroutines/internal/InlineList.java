package kotlinx.coroutines.internal;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.DebugKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0081@\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J!\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0003\u001a\u00028\u0000H\u0086\u0002ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007\u0088\u0001\b\u0092\u0001\u0004\u0018\u00010\u0002ø\u0001\u0000\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Lkotlinx/coroutines/internal/InlineList;", "E", "", "p0", "ColorUtils", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "ColorUtilsCompanion", "Ljava/lang/Object;", "holder"}, k = 1, mv = {1, 8, 0}, xi = 48)
@JvmInline
public final class InlineList<E> {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Object ColorUtils;

    public static /* synthetic */ Object IsEnabledMessage() {
        return null;
    }

    public static final Object ColorUtils(Object obj, E e) {
        if (DebugKt.IsEnabledMessage() && !(!(e instanceof List))) {
            throw new AssertionError();
        }
        if (obj == null) {
            return e;
        }
        if (obj instanceof ArrayList) {
            Intrinsics.checkNotNull(obj, "");
            ((ArrayList) obj).add(e);
            return obj;
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(obj);
        arrayList.add(e);
        return arrayList;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof InlineList) && Intrinsics.areEqual(this.ColorUtils, ((InlineList) obj).ColorUtils);
    }

    public final int hashCode() {
        Object obj = this.ColorUtils;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        Object obj = this.ColorUtils;
        StringBuilder sb = new StringBuilder("InlineList(holder=");
        sb.append(obj);
        sb.append(')');
        return sb.toString();
    }
}
