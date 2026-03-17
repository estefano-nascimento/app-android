package androidx.compose.ui.text.style;

import androidx.compose.ui.util.ListUtilsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0010\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\n"}, d2 = {"Landroidx/compose/ui/text/style/TextDecoration;", "", "", "p0", "<init>", "(I)V", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "FlutterError", "I", "IsEnabledMessageCompanion", "Companion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TextDecoration {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public final int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final TextDecoration ColorUtilsCompanion = new TextDecoration(0);
    private static final TextDecoration IsEnabledMessage = new TextDecoration(1);
    private static final TextDecoration ColorUtils = new TextDecoration(2);

    public TextDecoration(int i) {
        this.IsEnabledMessageCompanion = i;
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0007\u001a\u00020\u00058\u0007¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\u000bR\u001a\u0010\r\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\n\u001a\u0004\b\t\u0010\u000bR\u001a\u0010\t\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\n\u001a\u0004\b\u000e\u0010\u000b"}, d2 = {"Landroidx/compose/ui/text/style/TextDecoration$Companion;", "", "<init>", "()V", "", "Landroidx/compose/ui/text/style/TextDecoration;", "p0", "IsEnabledMessageCompanion", "(Ljava/util/List;)Landroidx/compose/ui/text/style/TextDecoration;", "ColorUtils", "Landroidx/compose/ui/text/style/TextDecoration;", "()Landroidx/compose/ui/text/style/TextDecoration;", "ColorUtilsCompanion", "IsEnabledMessage", "FlutterError"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static TextDecoration ColorUtils() {
            return TextDecoration.ColorUtilsCompanion;
        }

        public static TextDecoration FlutterError() {
            return TextDecoration.IsEnabledMessage;
        }

        public static TextDecoration IsEnabledMessageCompanion() {
            return TextDecoration.ColorUtils;
        }

        public static TextDecoration IsEnabledMessageCompanion(List<TextDecoration> p0) {
            int iValueOf = 0;
            int size = p0.size();
            for (int i = 0; i < size; i++) {
                iValueOf = Integer.valueOf(iValueOf.intValue() | p0.get(i).getIsEnabledMessageCompanion());
            }
            return new TextDecoration(iValueOf.intValue());
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final String toString() {
        if (this.IsEnabledMessageCompanion == 0) {
            return "TextDecoration.None";
        }
        ArrayList arrayList = new ArrayList();
        if ((this.IsEnabledMessageCompanion & IsEnabledMessage.IsEnabledMessageCompanion) != 0) {
            arrayList.add("Underline");
        }
        if ((this.IsEnabledMessageCompanion & ColorUtils.IsEnabledMessageCompanion) != 0) {
            arrayList.add("LineThrough");
        }
        if (arrayList.size() == 1) {
            StringBuilder sb = new StringBuilder("TextDecoration.");
            sb.append((String) arrayList.get(0));
            return sb.toString();
        }
        StringBuilder sb2 = new StringBuilder("TextDecoration[");
        sb2.append(ListUtilsKt.IsEnabledMessageCompanion(arrayList, ", ", null, null, 0, null, null, 62));
        sb2.append(']');
        return sb2.toString();
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        return (p0 instanceof TextDecoration) && this.IsEnabledMessageCompanion == ((TextDecoration) p0).IsEnabledMessageCompanion;
    }

    public final int hashCode() {
        return this.IsEnabledMessageCompanion;
    }

    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final int getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }
}
