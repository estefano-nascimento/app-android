package kotlinx.coroutines;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\r\u001a\u00020\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u000e8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010"}, d2 = {"Lkotlinx/coroutines/Empty;", "Lkotlinx/coroutines/Incomplete;", "", "p0", "<init>", "(Z)V", "", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", "Z", "T_", "()Z", "ColorUtils", "Lkotlinx/coroutines/NodeList;", "IsEnabledMessageCompanion", "()Lkotlinx/coroutines/NodeList;"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class Empty implements Incomplete {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    final boolean ColorUtils;

    @Override // kotlinx.coroutines.Incomplete
    public final NodeList IsEnabledMessageCompanion() {
        return null;
    }

    public Empty(boolean z) {
        this.ColorUtils = z;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Empty{");
        sb.append(this.ColorUtils ? "Active" : "New");
        sb.append('}');
        return sb.toString();
    }

    @Override // kotlinx.coroutines.Incomplete
    /* JADX INFO: renamed from: T_, reason: from getter */
    public final boolean getColorUtils() {
        return this.ColorUtils;
    }
}
