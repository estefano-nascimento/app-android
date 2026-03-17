package androidx.compose.ui.node;

import kotlin.Metadata;
import kotlin.jvm.JvmInline;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0081@\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\u00038\u0006¢\u0006\u0006\n\u0004\b\u0007\u0010\b\u0088\u0001\t\u0092\u0001\u00020\u0003"}, d2 = {"Landroidx/compose/ui/node/NodeKind;", "T", "", "", "p0", "IsEnabledMessageCompanion", "(I)I", "ColorUtils", "I", "mask"}, k = 1, mv = {1, 8, 0}, xi = 48)
@JvmInline
public final class NodeKind<T> {
    private final int ColorUtils;

    public static <T> int IsEnabledMessageCompanion(int i) {
        return i;
    }

    /* JADX INFO: renamed from: hashCode, reason: from getter */
    public final int getColorUtils() {
        return this.ColorUtils;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof NodeKind) && this.ColorUtils == ((NodeKind) obj).ColorUtils;
    }

    public final String toString() {
        int i = this.ColorUtils;
        StringBuilder sb = new StringBuilder("NodeKind(mask=");
        sb.append(i);
        sb.append(')');
        return sb.toString();
    }
}
