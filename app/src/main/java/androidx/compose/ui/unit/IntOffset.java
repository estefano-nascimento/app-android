package androidx.compose.ui.unit;

import io.flutter.embedding.android.KeyboardMap;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\b\u0087@\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006H\u0086\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0006H\u0086\u0002¢\u0006\u0004\b\t\u0010\bJ\u0010\u0010\n\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\n\u0010\bJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000eR\u0011\u0010\u0010\u001a\u00020\u00068G¢\u0006\u0006\u001a\u0004\b\u000f\u0010\bR\u0011\u0010\u0004\u001a\u00020\u00068G¢\u0006\u0006\u001a\u0004\b\u0011\u0010\b\u0088\u0001\u0013\u0092\u0001\u00020\u0002"}, d2 = {"Landroidx/compose/ui/unit/IntOffset;", "", "", "p0", "FlutterError", "(J)J", "", "ColorUtils", "(J)I", "IsEnabledMessageCompanion", "Messages_gKt", "", "ToggleMessage", "(J)Ljava/lang/String;", "J", "ColorUtilsCompanion", "IsEnabledMessage", "ToggleMessageCompanion", "Companion", "packedValue"}, k = 1, mv = {1, 8, 0}, xi = 48)
@JvmInline
public final class IntOffset {

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public final long ColorUtilsCompanion;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final long ColorUtilsCompanion = IntOffsetKt.ColorUtilsCompanion(0, 0);

    public static final int ColorUtils(long j) {
        return (int) (j >> 32);
    }

    public static final int ColorUtilsCompanion(long j) {
        return (int) (j >> 32);
    }

    public static long FlutterError(long j) {
        return j;
    }

    public static final int IsEnabledMessageCompanion(long j) {
        return (int) (j & KeyboardMap.kValueMask);
    }

    public static final boolean IsEnabledMessageCompanion(long j, long j2) {
        return j == j2;
    }

    public static final int ToggleMessageCompanion(long j) {
        return (int) (j & KeyboardMap.kValueMask);
    }

    private /* synthetic */ IntOffset(long j) {
        this.ColorUtilsCompanion = j;
    }

    public static String ToggleMessage(long j) {
        StringBuilder sb = new StringBuilder("(");
        sb.append((int) (j >> 32));
        sb.append(", ");
        sb.append((int) (j & KeyboardMap.kValueMask));
        sb.append(')');
        return sb.toString();
    }

    public final String toString() {
        return ToggleMessage(this.ColorUtilsCompanion);
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\t\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/unit/IntOffset$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/unit/IntOffset;", "ColorUtilsCompanion", "J", "FlutterError", "()J", "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static long FlutterError() {
            return IntOffset.ColorUtilsCompanion;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static /* synthetic */ long IsEnabledMessage(long j, int i, int i2, int i3) {
        if ((i3 & 1) != 0) {
            i = (int) (j >> 32);
        }
        if ((i3 & 2) != 0) {
            i2 = (int) (j & KeyboardMap.kValueMask);
        }
        return IntOffsetKt.ColorUtilsCompanion(i, i2);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof IntOffset) && this.ColorUtilsCompanion == ((IntOffset) obj).ColorUtilsCompanion;
    }

    public final int hashCode() {
        return UByte$$ExternalSyntheticBackport0.m(this.ColorUtilsCompanion);
    }

    public static int Messages_gKt(long j) {
        return UByte$$ExternalSyntheticBackport0.m(j);
    }

    public static final /* synthetic */ IntOffset IsEnabledMessage(long j) {
        return new IntOffset(j);
    }
}
