package androidx.compose.runtime.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0016\u0010\u000b\u001a\u00020\u00028\u0007@\u0007X\u0087\f¢\u0006\u0006\n\u0004\b\t\u0010\n"}, d2 = {"Landroidx/compose/runtime/internal/IntRef;", "", "", "p0", "<init>", "(I)V", "", "toString", "()Ljava/lang/String;", "FlutterError", "I", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class IntRef {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public int ColorUtilsCompanion;

    public IntRef(int i) {
        this.ColorUtilsCompanion = i;
    }

    public /* synthetic */ IntRef(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("IntRef(element = ");
        sb.append(this.ColorUtilsCompanion);
        sb.append(")@");
        String string = Integer.toString(hashCode(), CharsKt.checkRadix(16));
        Intrinsics.checkNotNullExpressionValue(string, "");
        sb.append(string);
        return sb.toString();
    }

    public IntRef() {
        this(0, 1, null);
    }
}
