package androidx.compose.ui.text.style;

import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u0000 \u00182\u00020\u0001:\u0003\u0019\u0018\u001aB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0015\u001a\u00020\u00028\u0007ø\u0001\u0000¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0011\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0015\u0010\r\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/text/style/LineHeightStyle;", "", "Landroidx/compose/ui/text/style/LineHeightStyle$Alignment;", "p0", "Landroidx/compose/ui/text/style/LineHeightStyle$Trim;", "p1", "<init>", "(FILkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessage", CoreConstants.Wrapper.Type.FLUTTER, "FlutterError", "()F", "IsEnabledMessageCompanion", "ColorUtils", "I", "Companion", "Alignment", "Trim"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class LineHeightStyle {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static final LineHeightStyle FlutterError;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final int IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final float IsEnabledMessageCompanion;

    private LineHeightStyle(float f, int i) {
        this.IsEnabledMessageCompanion = f;
        this.IsEnabledMessage = i;
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\b\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007"}, d2 = {"Landroidx/compose/ui/text/style/LineHeightStyle$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/text/style/LineHeightStyle;", "FlutterError", "Landroidx/compose/ui/text/style/LineHeightStyle;", "()Landroidx/compose/ui/text/style/LineHeightStyle;", "IsEnabledMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static LineHeightStyle FlutterError() {
            return LineHeightStyle.FlutterError;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        Alignment.Companion companion = Alignment.INSTANCE;
        float fFlutterError = Alignment.Companion.FlutterError();
        Trim.Companion companion2 = Trim.INSTANCE;
        FlutterError = new LineHeightStyle(fFlutterError, Trim.Companion.ColorUtils(), defaultConstructorMarker);
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof LineHeightStyle)) {
            return false;
        }
        LineHeightStyle lineHeightStyle = (LineHeightStyle) p0;
        return Alignment.ColorUtilsCompanion(this.IsEnabledMessageCompanion, lineHeightStyle.IsEnabledMessageCompanion) && Trim.IsEnabledMessageCompanion(this.IsEnabledMessage, lineHeightStyle.IsEnabledMessage);
    }

    public final int hashCode() {
        return (Alignment.FlutterError(this.IsEnabledMessageCompanion) * 31) + Trim.IsEnabledMessage(this.IsEnabledMessage);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LineHeightStyle(alignment=");
        sb.append((Object) Alignment.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion));
        sb.append(", trim=");
        sb.append((Object) Trim.IsEnabledMessageCompanion(this.IsEnabledMessage));
        sb.append(')');
        return sb.toString();
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0087@\u0018\u0000 \r2\u00020\u0001:\u0001\rJ\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\b\u0010\u0007J\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\f\u0088\u0001\u000e\u0092\u0001\u00020\u0002"}, d2 = {"Landroidx/compose/ui/text/style/LineHeightStyle$Trim;", "", "", "IsEnabledMessage", "(I)I", "", "ColorUtils", "(I)Z", "FlutterError", "", "IsEnabledMessageCompanion", "(I)Ljava/lang/String;", "I", "Companion", "value"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @JvmInline
    public static final class Trim {

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final int IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final int IsEnabledMessageCompanion = 1;
        private static final int ColorUtilsCompanion = 16;
        private static final int FlutterError = 17;
        private static final int IsEnabledMessage = 0;

        public static final boolean ColorUtils(int i) {
            return (i & 1) > 0;
        }

        public static final boolean FlutterError(int i) {
            return (i & 16) > 0;
        }

        public static int IsEnabledMessage(int i) {
            return i;
        }

        public static final boolean IsEnabledMessageCompanion(int i, int i2) {
            return i == i2;
        }

        /* JADX INFO: renamed from: hashCode, reason: from getter */
        public final int getIsEnabledMessageCompanion() {
            return this.IsEnabledMessageCompanion;
        }

        public final String toString() {
            return IsEnabledMessageCompanion(this.IsEnabledMessageCompanion);
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\t\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0017\u0010\u000b\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u000b\u0010\u0006R\u001d\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\t\u0010\b\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/text/style/LineHeightStyle$Trim$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/text/style/LineHeightStyle$Trim;", "FlutterError", "I", "ColorUtils", "()I", "IsEnabledMessage", "IsEnabledMessageCompanion", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public static int ColorUtils() {
                return Trim.FlutterError;
            }

            public static int IsEnabledMessage() {
                return Trim.IsEnabledMessage;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        public final boolean equals(Object obj) {
            return (obj instanceof Trim) && this.IsEnabledMessageCompanion == ((Trim) obj).IsEnabledMessageCompanion;
        }

        public static String IsEnabledMessageCompanion(int i) {
            return i == IsEnabledMessageCompanion ? "LineHeightStyle.Trim.FirstLineTop" : i == ColorUtilsCompanion ? "LineHeightStyle.Trim.LastLineBottom" : i == FlutterError ? "LineHeightStyle.Trim.Both" : i == IsEnabledMessage ? "LineHeightStyle.Trim.None" : "Invalid";
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0087@\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\n\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r\u0088\u0001\u000f\u0092\u0001\u00020\u0002"}, d2 = {"Landroidx/compose/ui/text/style/LineHeightStyle$Alignment;", "", "", "p0", "ColorUtils", "(F)F", "", "FlutterError", "(F)I", "", "IsEnabledMessageCompanion", "(F)Ljava/lang/String;", "IsEnabledMessage", CoreConstants.Wrapper.Type.FLUTTER, "Companion", "topRatio"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @JvmInline
    public static final class Alignment {

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final float IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final float ColorUtilsCompanion = ColorUtils(0.0f);
        private static final float IsEnabledMessageCompanion = ColorUtils(0.5f);
        private static final float ColorUtils = ColorUtils(-1.0f);
        private static final float FlutterError = ColorUtils(1.0f);

        private static float ColorUtils(float f) {
            if ((0.0f > f || f > 1.0f) && f != -1.0f) {
                throw new IllegalStateException("topRatio should be in [0..1] range or -1".toString());
            }
            return f;
        }

        public final String toString() {
            return IsEnabledMessageCompanion(this.IsEnabledMessageCompanion);
        }

        public static String IsEnabledMessageCompanion(float f) {
            if (f == ColorUtilsCompanion) {
                return "LineHeightStyle.Alignment.Top";
            }
            if (f == IsEnabledMessageCompanion) {
                return "LineHeightStyle.Alignment.Center";
            }
            if (f == ColorUtils) {
                return "LineHeightStyle.Alignment.Proportional";
            }
            if (f == FlutterError) {
                return "LineHeightStyle.Alignment.Bottom";
            }
            StringBuilder sb = new StringBuilder("LineHeightStyle.Alignment(topPercentage = ");
            sb.append(f);
            sb.append(')');
            return sb.toString();
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0007\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u001d\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0007\u0010\u0006\u001a\u0004\b\b\u0010\tR\u001d\u0010\b\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u0005\u0010\tR\u0017\u0010\u000b\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\b\u0010\u0006\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/text/style/LineHeightStyle$Alignment$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/text/style/LineHeightStyle$Alignment;", "FlutterError", CoreConstants.Wrapper.Type.FLUTTER, "IsEnabledMessageCompanion", "ColorUtilsCompanion", "()F", "ColorUtils", "IsEnabledMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public static float ColorUtilsCompanion() {
                return Alignment.IsEnabledMessageCompanion;
            }

            public static float FlutterError() {
                return Alignment.ColorUtils;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        public final boolean equals(Object obj) {
            return (obj instanceof Alignment) && Float.compare(this.IsEnabledMessageCompanion, ((Alignment) obj).IsEnabledMessageCompanion) == 0;
        }

        public final int hashCode() {
            return Float.floatToIntBits(this.IsEnabledMessageCompanion);
        }

        public static int FlutterError(float f) {
            return Float.floatToIntBits(f);
        }

        public static final boolean ColorUtilsCompanion(float f, float f2) {
            return Float.compare(f, f2) == 0;
        }
    }

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final int getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final float getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    public /* synthetic */ LineHeightStyle(float f, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(f, i);
    }
}
