package androidx.compose.ui.geometry;

import io.flutter.embedding.android.KeyboardMap;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FloatCompanionObject;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\b\u0087@\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u00118G¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0012R\u0011\u0010\u0014\u001a\u00020\u00118G¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00028\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0015R\u0011\u0010\u0016\u001a\u00020\u00118G¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0012\u0088\u0001\u0018\u0092\u0001\u00020\u0002"}, d2 = {"Landroidx/compose/ui/geometry/Size;", "", "", "p0", "IsEnabledMessageCompanion", "(J)J", "", "FlutterError", "(JLjava/lang/Object;)Z", "", "ToggleMessageCompanion", "(J)I", "Messages_gKt", "(J)Z", "", "ToggleMessage", "(J)Ljava/lang/String;", "", "(J)F", "ColorUtilsCompanion", "IsEnabledMessage", "J", "ColorUtils", "Companion", "packedValue"}, k = 1, mv = {1, 8, 0}, xi = 48)
@JvmInline
public final class Size {

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public final long ColorUtilsCompanion;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final long ColorUtils = SizeKt.ColorUtils(0.0f, 0.0f);
    private static final long FlutterError = SizeKt.ColorUtils(Float.NaN, Float.NaN);

    public static long IsEnabledMessageCompanion(long j) {
        return j;
    }

    public static final boolean IsEnabledMessageCompanion(long j, long j2) {
        return j == j2;
    }

    private /* synthetic */ Size(long j) {
        this.ColorUtilsCompanion = j;
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\u0007\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\b\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/geometry/Size$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/geometry/Size;", "FlutterError", "J", "IsEnabledMessage", "()J", "ColorUtils", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static long IsEnabledMessageCompanion() {
            return Size.ColorUtils;
        }

        public static long IsEnabledMessage() {
            return Size.FlutterError;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static final boolean Messages_gKt(long j) {
        return IsEnabledMessage(j) <= 0.0f || FlutterError(j) <= 0.0f;
    }

    public static final float ColorUtilsCompanion(long j) {
        return Math.min(Math.abs(IsEnabledMessage(j)), Math.abs(FlutterError(j)));
    }

    public final String toString() {
        return ToggleMessage(this.ColorUtilsCompanion);
    }

    public static final float IsEnabledMessage(long j) {
        if (j == FlutterError) {
            throw new IllegalStateException("Size is unspecified".toString());
        }
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
        return Float.intBitsToFloat((int) (j >> 32));
    }

    public static final float FlutterError(long j) {
        if (j == FlutterError) {
            throw new IllegalStateException("Size is unspecified".toString());
        }
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
        return Float.intBitsToFloat((int) (j & KeyboardMap.kValueMask));
    }

    public static String ToggleMessage(long j) {
        if (j == Companion.IsEnabledMessage()) {
            return "Size.Unspecified";
        }
        StringBuilder sb = new StringBuilder("Size(");
        sb.append(GeometryUtilsKt.IsEnabledMessageCompanion(IsEnabledMessage(j)));
        sb.append(", ");
        sb.append(GeometryUtilsKt.IsEnabledMessageCompanion(FlutterError(j)));
        sb.append(')');
        return sb.toString();
    }

    public static boolean FlutterError(long j, Object obj) {
        return (obj instanceof Size) && j == ((Size) obj).ColorUtilsCompanion;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof Size) && this.ColorUtilsCompanion == ((Size) obj).ColorUtilsCompanion;
    }

    public final int hashCode() {
        return UByte$$ExternalSyntheticBackport0.m(this.ColorUtilsCompanion);
    }

    public static int ToggleMessageCompanion(long j) {
        return UByte$$ExternalSyntheticBackport0.m(j);
    }

    public static final /* synthetic */ Size ColorUtils(long j) {
        return new Size(j);
    }
}
