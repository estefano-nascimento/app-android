package androidx.compose.ui.text.style;

import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0087@\u0018\u0000 \u00102\u00020\u0001:\u0004\u0010\u0011\u0012\u0013J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8Gø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\b\u0010\u0004R\u0014\u0010\r\u001a\u00020\f8Gø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\r\u0010\u0004R\u0014\u0010\u0003\u001a\u00020\u000e8Gø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0004\u0088\u0001\u0014\u0092\u0001\u00020\u0002\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/text/style/LineBreak;", "", "", "FlutterError", "(I)I", "", "ToggleMessageCompanion", "(I)Ljava/lang/String;", "IsEnabledMessageCompanion", "I", "Landroidx/compose/ui/text/style/LineBreak$Strategy;", "ColorUtils", "Landroidx/compose/ui/text/style/LineBreak$Strictness;", "ColorUtilsCompanion", "Landroidx/compose/ui/text/style/LineBreak$WordBreak;", "IsEnabledMessage", "Companion", "Strategy", "Strictness", "WordBreak", "mask"}, k = 1, mv = {1, 8, 0}, xi = 48)
@JvmInline
public final class LineBreak {
    private static final int ColorUtils;
    private static final int ColorUtilsCompanion;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int FlutterError;
    private static final int IsEnabledMessage;
    public final int IsEnabledMessageCompanion;

    public static int FlutterError(int i) {
        return i;
    }

    public static final boolean FlutterError(int i, int i2) {
        return i == i2;
    }

    /* JADX INFO: renamed from: hashCode, reason: from getter */
    public final int getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    private /* synthetic */ LineBreak(int i) {
        this.IsEnabledMessageCompanion = i;
    }

    public static final int IsEnabledMessageCompanion(int i) {
        return Strategy.ColorUtils(LineBreak_androidKt.ColorUtils(i));
    }

    public static final int ColorUtilsCompanion(int i) {
        return Strictness.FlutterError(LineBreak_androidKt.FlutterError(i));
    }

    public static final int IsEnabledMessage(int i) {
        return WordBreak.FlutterError(LineBreak_androidKt.IsEnabledMessageCompanion(i));
    }

    public final String toString() {
        return ToggleMessageCompanion(this.IsEnabledMessageCompanion);
    }

    public static String ToggleMessageCompanion(int i) {
        StringBuilder sb = new StringBuilder("LineBreak(strategy=");
        sb.append((Object) Strategy.FlutterError(Strategy.ColorUtils(LineBreak_androidKt.ColorUtils(i))));
        sb.append(", strictness=");
        sb.append((Object) Strictness.IsEnabledMessageCompanion(Strictness.FlutterError(LineBreak_androidKt.FlutterError(i))));
        sb.append(", wordBreak=");
        sb.append((Object) WordBreak.IsEnabledMessageCompanion(WordBreak.FlutterError(LineBreak_androidKt.IsEnabledMessageCompanion(i))));
        sb.append(')');
        return sb.toString();
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0007\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0017\u0010\b\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u001d\u0010\n\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\b\u0010\u0006\u001a\u0004\b\u0005\u0010\tR\u001d\u0010\u000b\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\n\u0010\t\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/text/style/LineBreak$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/text/style/LineBreak;", "IsEnabledMessage", "I", "ColorUtils", "ColorUtilsCompanion", "()I", "IsEnabledMessageCompanion", "FlutterError"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static int IsEnabledMessage() {
            return LineBreak.ColorUtilsCompanion;
        }

        public static int IsEnabledMessageCompanion() {
            return LineBreak.FlutterError;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        Strategy.Companion companion = Strategy.INSTANCE;
        int iColorUtils = Strategy.Companion.ColorUtils();
        Strictness.Companion companion2 = Strictness.INSTANCE;
        int iIsEnabledMessageCompanion = Strictness.Companion.IsEnabledMessageCompanion();
        WordBreak.Companion companion3 = WordBreak.INSTANCE;
        ColorUtilsCompanion = LineBreak_androidKt.IsEnabledMessage(iColorUtils, iIsEnabledMessageCompanion, WordBreak.Companion.IsEnabledMessageCompanion());
        Strategy.Companion companion4 = Strategy.INSTANCE;
        int iFlutterError = Strategy.Companion.FlutterError();
        Strictness.Companion companion5 = Strictness.INSTANCE;
        int iColorUtils2 = Strictness.Companion.ColorUtils();
        WordBreak.Companion companion6 = WordBreak.INSTANCE;
        IsEnabledMessage = LineBreak_androidKt.IsEnabledMessage(iFlutterError, iColorUtils2, WordBreak.Companion.IsEnabledMessage());
        Strategy.Companion companion7 = Strategy.INSTANCE;
        int iIsEnabledMessageCompanion2 = Strategy.Companion.IsEnabledMessageCompanion();
        Strictness.Companion companion8 = Strictness.INSTANCE;
        int iColorUtilsCompanion = Strictness.Companion.ColorUtilsCompanion();
        WordBreak.Companion companion9 = WordBreak.INSTANCE;
        ColorUtils = LineBreak_androidKt.IsEnabledMessage(iIsEnabledMessageCompanion2, iColorUtilsCompanion, WordBreak.Companion.IsEnabledMessageCompanion());
        FlutterError = 0;
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0087@\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\t\u0088\u0001\f\u0092\u0001\u00020\u0002"}, d2 = {"Landroidx/compose/ui/text/style/LineBreak$Strategy;", "", "", "p0", "ColorUtils", "(I)I", "", "FlutterError", "(I)Ljava/lang/String;", "I", "IsEnabledMessage", "Companion", "value"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @JvmInline
    public static final class Strategy {

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final int IsEnabledMessage;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final int IsEnabledMessageCompanion = 1;
        private static final int ColorUtils = 2;
        private static final int IsEnabledMessage = 3;
        private static final int ColorUtilsCompanion = 0;

        public static int ColorUtils(int i) {
            return i;
        }

        public static final boolean IsEnabledMessageCompanion(int i, int i2) {
            return i == i2;
        }

        /* JADX INFO: renamed from: hashCode, reason: from getter */
        public final int getIsEnabledMessage() {
            return this.IsEnabledMessage;
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0007\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\t\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001d\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\t\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/text/style/LineBreak$Strategy$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/text/style/LineBreak$Strategy;", "IsEnabledMessage", "I", "FlutterError", "()I", "ColorUtils", "IsEnabledMessageCompanion", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public static int ColorUtils() {
                return Strategy.IsEnabledMessageCompanion;
            }

            public static int IsEnabledMessageCompanion() {
                return Strategy.ColorUtils;
            }

            public static int FlutterError() {
                return Strategy.IsEnabledMessage;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        public final String toString() {
            return FlutterError(this.IsEnabledMessage);
        }

        public static String FlutterError(int i) {
            if (i == IsEnabledMessageCompanion) {
                return "Strategy.Simple";
            }
            if (i == ColorUtils) {
                return "Strategy.HighQuality";
            }
            if (i == IsEnabledMessage) {
                return "Strategy.Balanced";
            }
            return i == ColorUtilsCompanion ? "Strategy.Unspecified" : "Invalid";
        }

        public final boolean equals(Object obj) {
            return (obj instanceof Strategy) && this.IsEnabledMessage == ((Strategy) obj).IsEnabledMessage;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0087@\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n\u0088\u0001\f\u0092\u0001\u00020\u0002"}, d2 = {"Landroidx/compose/ui/text/style/LineBreak$Strictness;", "", "", "p0", "FlutterError", "(I)I", "", "IsEnabledMessageCompanion", "(I)Ljava/lang/String;", "WakelockPlusApi", "I", "Companion", "value"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @JvmInline
    public static final class Strictness {

        /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
        private final int FlutterError;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final int FlutterError = 1;
        private static final int ColorUtils = 2;
        private static final int IsEnabledMessageCompanion = 3;
        private static final int IsEnabledMessage = 4;
        private static final int ColorUtilsCompanion = 0;

        public static int FlutterError(int i) {
            return i;
        }

        public static final boolean IsEnabledMessage(int i, int i2) {
            return i == i2;
        }

        /* JADX INFO: renamed from: hashCode, reason: from getter */
        public final int getFlutterError() {
            return this.FlutterError;
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\u0007\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\t\u0010\bR\u001d\u0010\t\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001d\u0010\n\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0007\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/text/style/LineBreak$Strictness$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/text/style/LineBreak$Strictness;", "FlutterError", "I", "IsEnabledMessage", "()I", "ColorUtils", "IsEnabledMessageCompanion", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public static int IsEnabledMessage() {
                return Strictness.FlutterError;
            }

            public static int ColorUtils() {
                return Strictness.ColorUtils;
            }

            public static int IsEnabledMessageCompanion() {
                return Strictness.IsEnabledMessageCompanion;
            }

            public static int ColorUtilsCompanion() {
                return Strictness.IsEnabledMessage;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        public final String toString() {
            return IsEnabledMessageCompanion(this.FlutterError);
        }

        public static String IsEnabledMessageCompanion(int i) {
            if (i == FlutterError) {
                return "Strictness.None";
            }
            if (i == ColorUtils) {
                return "Strictness.Loose";
            }
            if (i == IsEnabledMessageCompanion) {
                return "Strictness.Normal";
            }
            if (i == IsEnabledMessage) {
                return "Strictness.Strict";
            }
            return i == ColorUtilsCompanion ? "Strictness.Unspecified" : "Invalid";
        }

        public final boolean equals(Object obj) {
            return (obj instanceof Strictness) && this.FlutterError == ((Strictness) obj).FlutterError;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0087@\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\t\u0088\u0001\f\u0092\u0001\u00020\u0002"}, d2 = {"Landroidx/compose/ui/text/style/LineBreak$WordBreak;", "", "", "p0", "FlutterError", "(I)I", "", "IsEnabledMessageCompanion", "(I)Ljava/lang/String;", "I", "ColorUtils", "Companion", "value"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @JvmInline
    public static final class WordBreak {

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final int ColorUtils;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final int ColorUtils = 1;
        private static final int IsEnabledMessage = 2;
        private static final int IsEnabledMessageCompanion = 0;

        public static int FlutterError(int i) {
            return i;
        }

        public static final boolean IsEnabledMessageCompanion(int i, int i2) {
            return i == i2;
        }

        /* JADX INFO: renamed from: hashCode, reason: from getter */
        public final int getColorUtils() {
            return this.ColorUtils;
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\t\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u000b\u0010\u0006\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/text/style/LineBreak$WordBreak$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/text/style/LineBreak$WordBreak;", "ColorUtils", "I", "IsEnabledMessageCompanion", "()I", "ColorUtilsCompanion", "IsEnabledMessage", "FlutterError"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public static int IsEnabledMessageCompanion() {
                return WordBreak.ColorUtils;
            }

            public static int IsEnabledMessage() {
                return WordBreak.IsEnabledMessage;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        public final String toString() {
            return IsEnabledMessageCompanion(this.ColorUtils);
        }

        public static String IsEnabledMessageCompanion(int i) {
            if (i == ColorUtils) {
                return "WordBreak.None";
            }
            if (i == IsEnabledMessage) {
                return "WordBreak.Phrase";
            }
            return i == IsEnabledMessageCompanion ? "WordBreak.Unspecified" : "Invalid";
        }

        public final boolean equals(Object obj) {
            return (obj instanceof WordBreak) && this.ColorUtils == ((WordBreak) obj).ColorUtils;
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof LineBreak) && this.IsEnabledMessageCompanion == ((LineBreak) obj).IsEnabledMessageCompanion;
    }

    public static final /* synthetic */ LineBreak ColorUtils(int i) {
        return new LineBreak(i);
    }
}
