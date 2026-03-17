package androidx.compose.ui;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001J\u001a\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\r\u001a\u00020\n8\u0006¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u001b\u0010\u0011\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00020\u000e8\u0006¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010"}, d2 = {"Landroidx/compose/ui/KeyedComposedModifierN;", "Landroidx/compose/ui/ComposedModifier;", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "FlutterError", "Ljava/lang/String;", "IsEnabledMessageCompanion", "", "ColorUtils", "[Ljava/lang/Object;", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class KeyedComposedModifierN extends ComposedModifier {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Object[] ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final String IsEnabledMessageCompanion;

    public final boolean equals(Object p0) {
        if (p0 instanceof KeyedComposedModifierN) {
            KeyedComposedModifierN keyedComposedModifierN = (KeyedComposedModifierN) p0;
            if (Intrinsics.areEqual(this.IsEnabledMessageCompanion, keyedComposedModifierN.IsEnabledMessageCompanion) && Arrays.equals(this.ColorUtilsCompanion, keyedComposedModifierN.ColorUtilsCompanion)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.IsEnabledMessageCompanion.hashCode() * 31) + Arrays.hashCode(this.ColorUtilsCompanion);
    }
}
