package androidx.compose.ui;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001J\u001a\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0013\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u0006\n\u0004\b\u0010\u0010\u000e"}, d2 = {"Landroidx/compose/ui/KeyedComposedModifier2;", "Landroidx/compose/ui/ComposedModifier;", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "IsEnabledMessageCompanion", "Ljava/lang/String;", "IsEnabledMessage", "Ljava/lang/Object;", "FlutterError", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class KeyedComposedModifier2 extends ComposedModifier {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Object IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Object FlutterError;
    private final String IsEnabledMessageCompanion;

    public final boolean equals(Object p0) {
        if (p0 instanceof KeyedComposedModifier2) {
            KeyedComposedModifier2 keyedComposedModifier2 = (KeyedComposedModifier2) p0;
            if (Intrinsics.areEqual(this.IsEnabledMessageCompanion, keyedComposedModifier2.IsEnabledMessageCompanion) && Intrinsics.areEqual(this.FlutterError, keyedComposedModifier2.FlutterError) && Intrinsics.areEqual(this.IsEnabledMessage, keyedComposedModifier2.IsEnabledMessage)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.IsEnabledMessageCompanion.hashCode();
        Object obj = this.FlutterError;
        int iHashCode2 = obj != null ? obj.hashCode() : 0;
        Object obj2 = this.IsEnabledMessage;
        return (((iHashCode * 31) + iHashCode2) * 31) + (obj2 != null ? obj2.hashCode() : 0);
    }
}
