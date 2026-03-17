package androidx.compose.ui.text.style;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u0000 \u00182\u00020\u0001:\u0002\u0018\u0019B\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0013\u001a\u00020\u00028\u0001X\u0080\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\fR\u001a\u0010\u0014\u001a\u00020\u00048\u0001X\u0081\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/text/style/TextMotion;", "", "Landroidx/compose/ui/text/style/TextMotion$Linearity;", "p0", "", "p1", "<init>", "(IZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "I", "IsEnabledMessage", "ColorUtils", "ColorUtilsCompanion", "Z", "FlutterError", "()Z", "Companion", "Linearity"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TextMotion {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static final TextMotion FlutterError;
    private static final TextMotion IsEnabledMessage;
    private final boolean ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final int ColorUtils;

    private TextMotion(int i, boolean z) {
        this.ColorUtils = i;
        this.ColorUtilsCompanion = z;
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0007\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0007\u0010\u0006\u001a\u0004\b\b\u0010\t"}, d2 = {"Landroidx/compose/ui/text/style/TextMotion$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/text/style/TextMotion;", "FlutterError", "Landroidx/compose/ui/text/style/TextMotion;", "IsEnabledMessage", "IsEnabledMessageCompanion", "()Landroidx/compose/ui/text/style/TextMotion;"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static TextMotion IsEnabledMessageCompanion() {
            return TextMotion.IsEnabledMessage;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        Linearity.Companion companion = Linearity.INSTANCE;
        IsEnabledMessage = new TextMotion(Linearity.Companion.ColorUtilsCompanion(), false, defaultConstructorMarker);
        Linearity.Companion companion2 = Linearity.INSTANCE;
        FlutterError = new TextMotion(Linearity.Companion.IsEnabledMessage(), true, defaultConstructorMarker);
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof TextMotion)) {
            return false;
        }
        TextMotion textMotion = (TextMotion) p0;
        return Linearity.FlutterError(this.ColorUtils, textMotion.ColorUtils) && this.ColorUtilsCompanion == textMotion.ColorUtilsCompanion;
    }

    public final int hashCode() {
        return (Linearity.IsEnabledMessageCompanion(this.ColorUtils) * 31) + UByte$$ExternalSyntheticBackport0.m(this.ColorUtilsCompanion);
    }

    public final String toString() {
        return Intrinsics.areEqual(this, IsEnabledMessage) ? "TextMotion.Static" : Intrinsics.areEqual(this, FlutterError) ? "TextMotion.Animated" : "Invalid";
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0081@\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0005\u0088\u0001\b\u0092\u0001\u00020\u0002"}, d2 = {"Landroidx/compose/ui/text/style/TextMotion$Linearity;", "", "", "IsEnabledMessageCompanion", "(I)I", "I", "ColorUtilsCompanion", "Companion", "value"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @JvmInline
    public static final class Linearity {

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final int ColorUtilsCompanion;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final int ColorUtils = 1;
        private static final int ColorUtilsCompanion = 2;
        private static final int FlutterError = 3;

        public static final boolean FlutterError(int i, int i2) {
            return i == i2;
        }

        public static int IsEnabledMessageCompanion(int i) {
            return i;
        }

        /* JADX INFO: renamed from: hashCode, reason: from getter */
        public final int getColorUtilsCompanion() {
            return this.ColorUtilsCompanion;
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007R\u001d\u0010\n\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\b\u0010\u0006\u001a\u0004\b\t\u0010\u0007R\u001d\u0010\u000b\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\u000b\u0010\u0007\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/text/style/TextMotion$Linearity$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/text/style/TextMotion$Linearity;", "ColorUtilsCompanion", "I", "()I", "ColorUtils", "IsEnabledMessage", "IsEnabledMessageCompanion", "FlutterError"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public static int IsEnabledMessage() {
                return Linearity.ColorUtils;
            }

            public static int ColorUtilsCompanion() {
                return Linearity.ColorUtilsCompanion;
            }

            public static int FlutterError() {
                return Linearity.FlutterError;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        public final String toString() {
            int i = this.ColorUtilsCompanion;
            if (i == ColorUtils) {
                return "Linearity.Linear";
            }
            if (i == ColorUtilsCompanion) {
                return "Linearity.FontHinting";
            }
            return i == FlutterError ? "Linearity.None" : "Invalid";
        }

        public final boolean equals(Object obj) {
            return (obj instanceof Linearity) && this.ColorUtilsCompanion == ((Linearity) obj).ColorUtilsCompanion;
        }
    }

    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final boolean getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final int getColorUtils() {
        return this.ColorUtils;
    }

    public /* synthetic */ TextMotion(int i, boolean z, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, z);
    }
}
