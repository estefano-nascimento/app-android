package androidx.compose.ui.input.nestedscroll;

import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0087@\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004\u0088\u0001\u0007\u0092\u0001\u00020\u0002"}, d2 = {"Landroidx/compose/ui/input/nestedscroll/NestedScrollSource;", "", "", "FlutterError", "I", "IsEnabledMessage", "Companion", "value"}, k = 1, mv = {1, 8, 0}, xi = 48)
@JvmInline
public final class NestedScrollSource {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final int IsEnabledMessage;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int ColorUtils = 1;
    private static final int IsEnabledMessageCompanion = 2;
    private static final int ColorUtilsCompanion = 3;
    private static final int IsEnabledMessage = 4;

    public static final boolean FlutterError(int i, int i2) {
        return i == i2;
    }

    /* JADX INFO: renamed from: hashCode, reason: from getter */
    public final int getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    public final String toString() {
        int i = this.IsEnabledMessage;
        if (i == ColorUtils) {
            return "Drag";
        }
        if (i == IsEnabledMessageCompanion) {
            return "Fling";
        }
        if (i == ColorUtilsCompanion) {
            return "Relocate";
        }
        return i == IsEnabledMessage ? "Wheel" : "Invalid";
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0007\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\u000b\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\t\u001a\u00020\u00048GX\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u001d\u0010\n\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\t\u0010\b\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/input/nestedscroll/NestedScrollSource$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/input/nestedscroll/NestedScrollSource;", "ColorUtils", "I", "ColorUtilsCompanion", "()I", "IsEnabledMessageCompanion", "FlutterError", "IsEnabledMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static int ColorUtilsCompanion() {
            return NestedScrollSource.ColorUtils;
        }

        public static int FlutterError() {
            return NestedScrollSource.IsEnabledMessageCompanion;
        }

        public static int IsEnabledMessageCompanion() {
            return NestedScrollSource.IsEnabledMessage;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof NestedScrollSource) && this.IsEnabledMessage == ((NestedScrollSource) obj).IsEnabledMessage;
    }
}
