package androidx.compose.ui.unit;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b!\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0087@\u0018\u0000 02\u00020\u0001:\u00010B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J;\u0010#\u001a\u00020\u00002\b\b\u0002\u0010 \u001a\u00020\u00072\b\b\u0002\u0010\u001c\u001a\u00020\u00072\b\b\u0002\u0010\u001e\u001a\u00020\u00072\b\b\u0002\u0010\u001a\u001a\u00020\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b$\u0010%J\u001a\u0010&\u001a\u00020\u000b2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b(\u0010)J\u0010\u0010*\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b+\u0010\tJ\u000f\u0010,\u001a\u00020-H\u0016¢\u0006\u0004\b.\u0010/R\u0014\u0010\u0006\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\rR\u001a\u0010\u0010\u001a\u00020\u000b8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\rR\u001a\u0010\u0014\u001a\u00020\u000b8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0015\u0010\u0012\u001a\u0004\b\u0016\u0010\rR\u001a\u0010\u0017\u001a\u00020\u000b8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0018\u0010\u0012\u001a\u0004\b\u0019\u0010\rR\u0011\u0010\u001a\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\tR\u0011\u0010\u001c\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\tR\u0011\u0010\u001e\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\tR\u0011\u0010 \u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b!\u0010\tR\u0016\u0010\u0002\u001a\u00020\u00038\u0000X\u0081\u0004¢\u0006\b\n\u0000\u0012\u0004\b\"\u0010\u0012\u0088\u0001\u0002\u0092\u0001\u00020\u0003\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u00061"}, d2 = {"Landroidx/compose/ui/unit/Constraints;", "", "value", "", "constructor-impl", "(J)J", "focusIndex", "", "getFocusIndex-impl", "(J)I", "hasBoundedHeight", "", "getHasBoundedHeight-impl", "(J)Z", "hasBoundedWidth", "getHasBoundedWidth-impl", "hasFixedHeight", "getHasFixedHeight$annotations", "()V", "getHasFixedHeight-impl", "hasFixedWidth", "getHasFixedWidth$annotations", "getHasFixedWidth-impl", "isZero", "isZero$annotations", "isZero-impl", "maxHeight", "getMaxHeight-impl", "maxWidth", "getMaxWidth-impl", "minHeight", "getMinHeight-impl", "minWidth", "getMinWidth-impl", "getValue$annotations", "copy", "copy-Zbe2FdA", "(JIIII)J", "equals", "other", "equals-impl", "(JLjava/lang/Object;)Z", "hashCode", "hashCode-impl", "toString", "", "toString-impl", "(J)Ljava/lang/String;", "Companion", "ui-unit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@JvmInline
public final class Constraints {
    public final long IsEnabledMessage;
    public static final Companion FlutterError = new Companion(null);
    private static final int[] IsEnabledMessageCompanion = {18, 20, 17, 15};
    private static final int[] ColorUtilsCompanion = {65535, 262143, 32767, 8191};
    private static final int[] ColorUtils = {32767, 8191, 65535, 262143};

    public static long ColorUtilsCompanion(long j) {
        return j;
    }

    public static final boolean IsEnabledMessage(long j, long j2) {
        return j == j2;
    }

    private /* synthetic */ Constraints(long j) {
        this.IsEnabledMessage = j;
    }

    public static final int WakelockPlusApi(long j) {
        return ((int) (j >> 2)) & ColorUtilsCompanion[(int) (3 & j)];
    }

    public static final int WakelockPlusApiCompanion(long j) {
        int i = ((int) (j >> 33)) & ColorUtilsCompanion[(int) (3 & j)];
        if (i == 0) {
            return Integer.MAX_VALUE;
        }
        return i - 1;
    }

    public static final int ToggleMessage(long j) {
        int i = (int) (3 & j);
        return ((int) (j >> IsEnabledMessageCompanion[i])) & ColorUtils[i];
    }

    public static final int Messages_gKt(long j) {
        int i = (int) (3 & j);
        int i2 = ((int) (j >> (IsEnabledMessageCompanion[i] + 31))) & ColorUtils[i];
        if (i2 == 0) {
            return Integer.MAX_VALUE;
        }
        return i2 - 1;
    }

    public static final boolean ColorUtils(long j) {
        return (((int) (j >> 33)) & ColorUtilsCompanion[(int) (3 & j)]) != 0;
    }

    public static final boolean FlutterError(long j) {
        int i = (int) (3 & j);
        return (((int) (j >> (IsEnabledMessageCompanion[i] + 31))) & ColorUtils[i]) != 0;
    }

    public static final boolean ToggleMessageCompanion(long j) {
        return WakelockPlusApiCompanion(j) == (((int) (j >> 2)) & ColorUtilsCompanion[(int) (3 & j)]);
    }

    public static final boolean IsEnabledMessage(long j) {
        int i = (int) (3 & j);
        return Messages_gKt(j) == (((int) (j >> IsEnabledMessageCompanion[i])) & ColorUtils[i]);
    }

    public static /* synthetic */ long IsEnabledMessageCompanion(long j, int i, int i2, int i3, int i4, int i5) {
        if ((i5 & 1) != 0) {
            i = ColorUtilsCompanion[(int) (j & 3)] & ((int) (j >> 2));
        }
        if ((i5 & 2) != 0) {
            i2 = WakelockPlusApiCompanion(j);
        }
        if ((i5 & 4) != 0) {
            int i6 = (int) (j & 3);
            i3 = ((int) (j >> IsEnabledMessageCompanion[i6])) & ColorUtils[i6];
        }
        if ((i5 & 8) != 0) {
            i4 = Messages_gKt(j);
        }
        return IsEnabledMessage(i, i2, i3, i4);
    }

    public static final long IsEnabledMessage(int i, int i2, int i3, int i4) {
        if (i3 < 0 || i < 0) {
            StringBuilder sb = new StringBuilder("minHeight(");
            sb.append(i3);
            sb.append(") and minWidth(");
            sb.append(i);
            sb.append(") must be >= 0");
            throw new IllegalArgumentException(sb.toString().toString());
        }
        if (i2 < i && i2 != Integer.MAX_VALUE) {
            StringBuilder sb2 = new StringBuilder("maxWidth(");
            sb2.append(i2);
            sb2.append(") must be >= minWidth(");
            sb2.append(i);
            sb2.append(')');
            throw new IllegalArgumentException(sb2.toString().toString());
        }
        if (i4 < i3 && i4 != Integer.MAX_VALUE) {
            StringBuilder sb3 = new StringBuilder("maxHeight(");
            sb3.append(i4);
            sb3.append(") must be >= minHeight(");
            sb3.append(i3);
            sb3.append(')');
            throw new IllegalArgumentException(sb3.toString().toString());
        }
        return Companion.ColorUtils(i, i2, i3, i4);
    }

    public final String toString() {
        return ArtificialStackFrames(this.IsEnabledMessage);
    }

    public static String ArtificialStackFrames(long j) {
        int iWakelockPlusApiCompanion = WakelockPlusApiCompanion(j);
        String strValueOf = iWakelockPlusApiCompanion == Integer.MAX_VALUE ? "Infinity" : String.valueOf(iWakelockPlusApiCompanion);
        int iMessages_gKt = Messages_gKt(j);
        String strValueOf2 = iMessages_gKt != Integer.MAX_VALUE ? String.valueOf(iMessages_gKt) : "Infinity";
        StringBuilder sb = new StringBuilder("Constraints(minWidth = ");
        int i = (int) (3 & j);
        sb.append(ColorUtilsCompanion[i] & ((int) (j >> 2)));
        sb.append(", maxWidth = ");
        sb.append(strValueOf);
        sb.append(", minHeight = ");
        sb.append(((int) (j >> IsEnabledMessageCompanion[i])) & ColorUtils[i]);
        sb.append(", maxHeight = ");
        sb.append(strValueOf2);
        sb.append(')');
        return sb.toString();
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0015\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J2\u0010\u0006\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\fJ \u0010\r\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0012R\u0014\u0010\u0006\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0012R\u0014\u0010\u000f\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/ui/unit/Constraints$Companion;", "", "<init>", "()V", "", "p0", "ColorUtils", "(I)I", "p1", "p2", "p3", "Landroidx/compose/ui/unit/Constraints;", "(IIII)J", "IsEnabledMessageCompanion", "(II)J", "IsEnabledMessage", "(I)J", "", "[I", "FlutterError", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final long IsEnabledMessageCompanion(int p0, int p1) {
            if (p0 < 0 || p1 < 0) {
                StringBuilder sb = new StringBuilder("width(");
                sb.append(p0);
                sb.append(") and height(");
                sb.append(p1);
                sb.append(") must be >= 0");
                throw new IllegalArgumentException(sb.toString().toString());
            }
            return ColorUtils(p0, p0, p1, p1);
        }

        public final long IsEnabledMessageCompanion(int p0) {
            if (p0 < 0) {
                StringBuilder sb = new StringBuilder("width(");
                sb.append(p0);
                sb.append(") must be >= 0");
                throw new IllegalArgumentException(sb.toString().toString());
            }
            return ColorUtils(p0, p0, 0, Integer.MAX_VALUE);
        }

        public final long IsEnabledMessage(int p0) {
            if (p0 < 0) {
                StringBuilder sb = new StringBuilder("height(");
                sb.append(p0);
                sb.append(") must be >= 0");
                throw new IllegalArgumentException(sb.toString().toString());
            }
            return ColorUtils(0, Integer.MAX_VALUE, p0, p0);
        }

        public static long ColorUtils(int p0, int p1, int p2, int p3) {
            long j;
            int i = p3 == Integer.MAX_VALUE ? p2 : p3;
            int iColorUtils = ColorUtils(i);
            int i2 = p1 == Integer.MAX_VALUE ? p0 : p1;
            int iColorUtils2 = ColorUtils(i2);
            if (iColorUtils + iColorUtils2 > 31) {
                StringBuilder sb = new StringBuilder("Can't represent a width of ");
                sb.append(i2);
                sb.append(" and height of ");
                sb.append(i);
                sb.append(" in Constraints");
                throw new IllegalArgumentException(sb.toString());
            }
            if (iColorUtils2 == 13) {
                j = 3;
            } else if (iColorUtils2 == 18) {
                j = 1;
            } else if (iColorUtils2 == 15) {
                j = 2;
            } else {
                if (iColorUtils2 != 16) {
                    throw new IllegalStateException("Should only have the provided constants.");
                }
                j = 0;
            }
            int i3 = p1 == Integer.MAX_VALUE ? 0 : p1 + 1;
            int i4 = p3 != Integer.MAX_VALUE ? p3 + 1 : 0;
            int i5 = Constraints.IsEnabledMessageCompanion[(int) j];
            return Constraints.ColorUtilsCompanion((((long) i3) << 33) | j | (((long) p0) << 2) | (((long) p2) << i5) | (((long) i4) << (i5 + 31)));
        }

        private static int ColorUtils(int p0) {
            if (p0 < 8191) {
                return 13;
            }
            if (p0 < 32767) {
                return 15;
            }
            if (p0 < 65535) {
                return 16;
            }
            if (p0 < 262143) {
                return 18;
            }
            StringBuilder sb = new StringBuilder("Can't represent a size of ");
            sb.append(p0);
            sb.append(" in Constraints");
            throw new IllegalArgumentException(sb.toString());
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof Constraints) && this.IsEnabledMessage == ((Constraints) obj).IsEnabledMessage;
    }

    public final int hashCode() {
        return UByte$$ExternalSyntheticBackport0.m(this.IsEnabledMessage);
    }

    public static int WakelockPlusApiCodec(long j) {
        return UByte$$ExternalSyntheticBackport0.m(j);
    }

    public static final /* synthetic */ Constraints IsEnabledMessageCompanion(long j) {
        return new Constraints(j);
    }
}
