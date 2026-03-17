package androidx.compose.ui;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001J\u001a\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\r\u001a\u00020\n8\u0006¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u0006\n\u0004\b\r\u0010\u000fR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u0006\n\u0004\b\u0010\u0010\u000f"}, d2 = {"Landroidx/compose/ui/KeyedComposedModifier3;", "Landroidx/compose/ui/ComposedModifier;", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "ColorUtilsCompanion", "Ljava/lang/String;", "IsEnabledMessageCompanion", "FlutterError", "Ljava/lang/Object;", "IsEnabledMessage", "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class KeyedComposedModifier3 extends ComposedModifier {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final String IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Object IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Object FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Object ColorUtils;

    public final boolean equals(Object p0) {
        if (p0 instanceof KeyedComposedModifier3) {
            KeyedComposedModifier3 keyedComposedModifier3 = (KeyedComposedModifier3) p0;
            if (Intrinsics.areEqual(this.IsEnabledMessageCompanion, keyedComposedModifier3.IsEnabledMessageCompanion) && Intrinsics.areEqual(this.IsEnabledMessage, keyedComposedModifier3.IsEnabledMessage) && Intrinsics.areEqual(this.ColorUtils, keyedComposedModifier3.ColorUtils) && Intrinsics.areEqual(this.FlutterError, keyedComposedModifier3.FlutterError)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.IsEnabledMessageCompanion.hashCode();
        Object obj = this.IsEnabledMessage;
        int iHashCode2 = obj != null ? obj.hashCode() : 0;
        Object obj2 = this.ColorUtils;
        int iHashCode3 = obj2 != null ? obj2.hashCode() : 0;
        Object obj3 = this.FlutterError;
        return (((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + (obj3 != null ? obj3.hashCode() : 0);
    }
}
