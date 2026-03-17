package androidx.compose.ui.geometry;

import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import io.flutter.embedding.android.KeyboardMap;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FloatCompanionObject;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0087@\u0018\u0000 92\u00020\u0001:\u00019B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u000f\u001a\u00020\u0007H\u0087\u0002¢\u0006\u0004\b\u0010\u0010\u000bJ\u0010\u0010\u0011\u001a\u00020\u0007H\u0087\u0002¢\u0006\u0004\b\u0012\u0010\u000bJ'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001e\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0007H\u0087\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0007H\u0007¢\u0006\u0004\b \u0010\u000bJ\u000f\u0010!\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\"\u0010\u000bJ\u0010\u0010#\u001a\u00020$HÖ\u0001¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u001bH\u0007¢\u0006\u0004\b(\u0010)J\u001b\u0010*\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u0000H\u0087\u0002ø\u0001\u0001¢\u0006\u0004\b+\u0010,J\u001b\u0010-\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u0000H\u0087\u0002ø\u0001\u0001¢\u0006\u0004\b.\u0010,J\u001e\u0010/\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0007H\u0087\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b0\u0010\u0019J\u001e\u00101\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0007H\u0087\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b2\u0010\u0019J\u000f\u00103\u001a\u000204H\u0016¢\u0006\u0004\b5\u00106J\u0016\u00107\u001a\u00020\u0000H\u0087\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b8\u0010\u0005R\u000e\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u00020\u00078FX\u0087\u0004¢\u0006\f\u0012\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\u00078FX\u0087\u0004¢\u0006\f\u0012\u0004\b\r\u0010\t\u001a\u0004\b\u000e\u0010\u000b\u0088\u0001\u0002\u0092\u0001\u00020\u0003\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006:"}, d2 = {"Landroidx/compose/ui/geometry/Offset;", "", "packedValue", "", "constructor-impl", "(J)J", "x", "", "getX$annotations", "()V", "getX-impl", "(J)F", "y", "getY$annotations", "getY-impl", "component1", "component1-impl", "component2", "component2-impl", "copy", "copy-dBAh8RU", "(JFF)J", TtmlNode.TAG_DIV, "operand", "div-tuRUvjQ", "(JF)J", "equals", "", "other", "equals-impl", "(JLjava/lang/Object;)Z", "getDistance", "getDistance-impl", "getDistanceSquared", "getDistanceSquared-impl", "hashCode", "", "hashCode-impl", "(J)I", "isValid", "isValid-impl", "(J)Z", "minus", "minus-MK-Hz9U", "(JJ)J", "plus", "plus-MK-Hz9U", "rem", "rem-tuRUvjQ", "times", "times-tuRUvjQ", "toString", "", "toString-impl", "(J)Ljava/lang/String;", "unaryMinus", "unaryMinus-F1C5BW0", "Companion", "ui-geometry_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@JvmInline
public final class Offset {
    public final long ColorUtils;
    public static final Companion ColorUtilsCompanion = new Companion(null);
    private static final long IsEnabledMessageCompanion = OffsetKt.ColorUtils(0.0f, 0.0f);
    private static final long FlutterError = OffsetKt.ColorUtils(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);
    private static final long IsEnabledMessage = OffsetKt.ColorUtils(Float.NaN, Float.NaN);

    public static long ColorUtils(long j) {
        return j;
    }

    public static final boolean FlutterError(long j, long j2) {
        return j == j2;
    }

    private /* synthetic */ Offset(long j) {
        this.ColorUtils = j;
    }

    public static final float IsEnabledMessageCompanion(long j) {
        return ToggleMessage(j);
    }

    public static final float IsEnabledMessage(long j) {
        return Messages_gKt(j);
    }

    public static final long IsEnabledMessageCompanion(float f, float f2) {
        return OffsetKt.ColorUtils(f, f2);
    }

    public static /* synthetic */ long IsEnabledMessageCompanion(long j, float f, float f2, int i) {
        if ((i & 1) != 0) {
            f = ToggleMessage(j);
        }
        if ((i & 2) != 0) {
            f2 = Messages_gKt(j);
        }
        return OffsetKt.ColorUtils(f, f2);
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\t\u001a\u00020\u00048\u0007ø\u0001\u0000¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\u000b\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0007\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001d\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\t\u0010\b\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/geometry/Offset$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/geometry/Offset;", "FlutterError", "J", "IsEnabledMessage", "()J", "IsEnabledMessageCompanion", "ColorUtilsCompanion", "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static long IsEnabledMessageCompanion() {
            return Offset.IsEnabledMessageCompanion;
        }

        public static long IsEnabledMessage() {
            return Offset.FlutterError;
        }

        public static long ColorUtilsCompanion() {
            return Offset.IsEnabledMessage;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static final boolean WakelockPlusApiCompanion(long j) {
        if (Float.isNaN(ToggleMessage(j)) || Float.isNaN(Messages_gKt(j))) {
            throw new IllegalStateException("Offset argument contained a NaN value.".toString());
        }
        return true;
    }

    public static final float FlutterError(long j) {
        return (float) Math.sqrt((ToggleMessage(j) * ToggleMessage(j)) + (Messages_gKt(j) * Messages_gKt(j)));
    }

    public static final float ToggleMessageCompanion(long j) {
        return (ToggleMessage(j) * ToggleMessage(j)) + (Messages_gKt(j) * Messages_gKt(j));
    }

    public static final long WakelockPlusApiCompanioncodec2(long j) {
        return OffsetKt.ColorUtils(-ToggleMessage(j), -Messages_gKt(j));
    }

    public static final long ColorUtilsCompanion(long j, long j2) {
        return OffsetKt.ColorUtils(ToggleMessage(j) - ToggleMessage(j2), Messages_gKt(j) - Messages_gKt(j2));
    }

    public static final long ColorUtils(long j, long j2) {
        return OffsetKt.ColorUtils(ToggleMessage(j) + ToggleMessage(j2), Messages_gKt(j) + Messages_gKt(j2));
    }

    public static final long IsEnabledMessageCompanion(long j, float f) {
        return OffsetKt.ColorUtils(ToggleMessage(j) * f, Messages_gKt(j) * f);
    }

    public static final long FlutterError(long j, float f) {
        return OffsetKt.ColorUtils(ToggleMessage(j) / f, Messages_gKt(j) / f);
    }

    public static String ArtificialStackFrames(long j) {
        if (!OffsetKt.IsEnabledMessage(j)) {
            return "Offset.Unspecified";
        }
        StringBuilder sb = new StringBuilder("Offset(");
        sb.append(GeometryUtilsKt.IsEnabledMessageCompanion(ToggleMessage(j)));
        sb.append(", ");
        sb.append(GeometryUtilsKt.IsEnabledMessageCompanion(Messages_gKt(j)));
        sb.append(')');
        return sb.toString();
    }

    public final String toString() {
        return ArtificialStackFrames(this.ColorUtils);
    }

    public static final float ToggleMessage(long j) {
        if (j == IsEnabledMessage) {
            throw new IllegalStateException("Offset is unspecified".toString());
        }
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
        return Float.intBitsToFloat((int) (j >> 32));
    }

    public static final float Messages_gKt(long j) {
        if (j == IsEnabledMessage) {
            throw new IllegalStateException("Offset is unspecified".toString());
        }
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
        return Float.intBitsToFloat((int) (j & KeyboardMap.kValueMask));
    }

    public static boolean FlutterError(long j, Object obj) {
        return (obj instanceof Offset) && j == ((Offset) obj).ColorUtils;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof Offset) && this.ColorUtils == ((Offset) obj).ColorUtils;
    }

    public final int hashCode() {
        return UByte$$ExternalSyntheticBackport0.m(this.ColorUtils);
    }

    public static int WakelockPlusApi(long j) {
        return UByte$$ExternalSyntheticBackport0.m(j);
    }

    public static final /* synthetic */ Offset ColorUtilsCompanion(long j) {
        return new Offset(j);
    }
}
