package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0081@\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006R\u0011\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004\u0088\u0001\u0007\u0092\u0001\u00020\u0002"}, d2 = {"Landroidx/compose/material3/Selection;", "", "", "IsEnabledMessageCompanion", "I", "ColorUtilsCompanion", "Companion", "value"}, k = 1, mv = {1, 8, 0}, xi = 48)
@JvmInline
public final class Selection {

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    final int ColorUtilsCompanion;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int IsEnabledMessage = 0;
    private static final int ColorUtilsCompanion = 1;

    public static final boolean ColorUtils(int i, int i2) {
        return i == i2;
    }

    /* JADX INFO: renamed from: hashCode, reason: from getter */
    public final int getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\t\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\u0007\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0007\u0010\u0006\u001a\u0004\b\n\u0010\b\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/material3/Selection$Companion;", "", "<init>", "()V", "Landroidx/compose/material3/Selection;", "IsEnabledMessage", "I", "ColorUtilsCompanion", "()I", "FlutterError", "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static int ColorUtilsCompanion() {
            return Selection.IsEnabledMessage;
        }

        public static int ColorUtils() {
            return Selection.ColorUtilsCompanion;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private /* synthetic */ Selection(int i) {
        this.ColorUtilsCompanion = i;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof Selection) && this.ColorUtilsCompanion == ((Selection) obj).ColorUtilsCompanion;
    }

    public final String toString() {
        int i = this.ColorUtilsCompanion;
        StringBuilder sb = new StringBuilder("Selection(value=");
        sb.append(i);
        sb.append(')');
        return sb.toString();
    }

    public static final /* synthetic */ Selection ColorUtils(int i) {
        return new Selection(i);
    }
}
