package androidx.compose.ui.unit;

import io.flutter.embedding.android.KeyboardMap;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0087@\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\t8G¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u000bR\u0014\u0010\n\u001a\u00020\u00028\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\t8G¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u000b\u0088\u0001\u0012\u0092\u0001\u00020\u0002"}, d2 = {"Landroidx/compose/ui/unit/IntSize;", "", "", "p0", "FlutterError", "(J)J", "", "ColorUtilsCompanion", "(JLjava/lang/Object;)Z", "", "ColorUtils", "(J)I", "", "ToggleMessageCompanion", "(J)Ljava/lang/String;", "IsEnabledMessageCompanion", "J", "Companion", "packedValue"}, k = 1, mv = {1, 8, 0}, xi = 48)
@JvmInline
public final class IntSize {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public final long ColorUtils;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final long ColorUtils = 0;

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

    private /* synthetic */ IntSize(long j) {
        this.ColorUtils = j;
    }

    public static String ToggleMessageCompanion(long j) {
        StringBuilder sb = new StringBuilder();
        sb.append((int) (j >> 32));
        sb.append(" x ");
        sb.append((int) (j & KeyboardMap.kValueMask));
        return sb.toString();
    }

    public final String toString() {
        return ToggleMessageCompanion(this.ColorUtils);
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\t\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/unit/IntSize$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/unit/IntSize;", "ColorUtils", "J", "IsEnabledMessage", "()J", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static long IsEnabledMessage() {
            return IntSize.ColorUtils;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static boolean ColorUtilsCompanion(long j, Object obj) {
        return (obj instanceof IntSize) && j == ((IntSize) obj).ColorUtils;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof IntSize) && this.ColorUtils == ((IntSize) obj).ColorUtils;
    }

    public final int hashCode() {
        return UByte$$ExternalSyntheticBackport0.m(this.ColorUtils);
    }

    public static int ColorUtils(long j) {
        return UByte$$ExternalSyntheticBackport0.m(j);
    }

    public static final /* synthetic */ IntSize IsEnabledMessage(long j) {
        return new IntSize(j);
    }
}
