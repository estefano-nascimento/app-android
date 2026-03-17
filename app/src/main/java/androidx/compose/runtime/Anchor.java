package androidx.compose.runtime;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0016\u0010\f\u001a\u00020\u00028\u0001@\u0001X\u0080\f¢\u0006\u0006\n\u0004\b\f\u0010\r"}, d2 = {"Landroidx/compose/runtime/Anchor;", "", "", "p0", "<init>", "(I)V", "Landroidx/compose/runtime/SlotWriter;", "IsEnabledMessageCompanion", "(Landroidx/compose/runtime/SlotWriter;)I", "", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", "I"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class Anchor {
    public int ColorUtilsCompanion;

    public Anchor(int i) {
        this.ColorUtilsCompanion = i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("{ location = ");
        sb.append(this.ColorUtilsCompanion);
        sb.append(" }");
        return sb.toString();
    }

    public final int IsEnabledMessageCompanion(SlotWriter p0) {
        int i = this.ColorUtilsCompanion;
        return i < 0 ? i + ((p0.ToggleMessageCompanion.length / 5) - p0.ToggleMessage) : i;
    }
}
