package androidx.compose.ui;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001J\u001a\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\r\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f"}, d2 = {"Landroidx/compose/ui/KeyedComposedModifier1;", "Landroidx/compose/ui/ComposedModifier;", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "FlutterError", "Ljava/lang/String;", "ColorUtilsCompanion", "IsEnabledMessage", "Ljava/lang/Object;", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class KeyedComposedModifier1 extends ComposedModifier {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final String ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Object IsEnabledMessageCompanion;

    public final boolean equals(Object p0) {
        if (p0 instanceof KeyedComposedModifier1) {
            KeyedComposedModifier1 keyedComposedModifier1 = (KeyedComposedModifier1) p0;
            if (Intrinsics.areEqual(this.ColorUtilsCompanion, keyedComposedModifier1.ColorUtilsCompanion) && Intrinsics.areEqual(this.IsEnabledMessageCompanion, keyedComposedModifier1.IsEnabledMessageCompanion)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.ColorUtilsCompanion.hashCode();
        Object obj = this.IsEnabledMessageCompanion;
        return (iHashCode * 31) + (obj != null ? obj.hashCode() : 0);
    }
}
