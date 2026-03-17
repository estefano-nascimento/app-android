package androidx.compose.foundation.text.modifiers;

import androidx.compose.ui.unit.Density;
import io.flutter.embedding.android.KeyboardMap;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FloatCompanionObject;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\b\u0081@\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0007\u0088\u0001\n\u0092\u0001\u00020\u0006"}, d2 = {"Landroidx/compose/foundation/text/modifiers/InlineDensity;", "", "Landroidx/compose/ui/unit/Density;", "p0", "IsEnabledMessage", "(Landroidx/compose/ui/unit/Density;)J", "", "J", "ColorUtils", "Companion", "packedValue"}, k = 1, mv = {1, 8, 0}, xi = 48)
@JvmInline
public final class InlineDensity {

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final long ColorUtils;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final long ColorUtils = (Float.floatToRawIntBits(Float.NaN) << 32) | (((long) Float.floatToRawIntBits(Float.NaN)) & KeyboardMap.kValueMask);

    public static final boolean ColorUtilsCompanion(long j, long j2) {
        return j == j2;
    }

    public static long IsEnabledMessage(Density density) {
        float colorUtils = density.getColorUtils();
        float fColorUtilsCompanion = density.getIsEnabledMessageCompanion();
        return (((long) Float.floatToRawIntBits(colorUtils)) << 32) | (((long) Float.floatToRawIntBits(fColorUtilsCompanion)) & KeyboardMap.kValueMask);
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0007\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/foundation/text/modifiers/InlineDensity$Companion;", "", "<init>", "()V", "Landroidx/compose/foundation/text/modifiers/InlineDensity;", "ColorUtils", "J", "ColorUtilsCompanion", "()J"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static long ColorUtilsCompanion() {
            return InlineDensity.ColorUtils;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof InlineDensity) && this.ColorUtils == ((InlineDensity) obj).ColorUtils;
    }

    public final int hashCode() {
        return UByte$$ExternalSyntheticBackport0.m(this.ColorUtils);
    }

    public final String toString() {
        long j = this.ColorUtils;
        StringBuilder sb = new StringBuilder("InlineDensity(density=");
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
        sb.append(Float.intBitsToFloat((int) (j >> 32)));
        sb.append(", fontScale=");
        FloatCompanionObject floatCompanionObject2 = FloatCompanionObject.INSTANCE;
        sb.append(Float.intBitsToFloat((int) (j & KeyboardMap.kValueMask)));
        sb.append(')');
        return sb.toString();
    }
}
