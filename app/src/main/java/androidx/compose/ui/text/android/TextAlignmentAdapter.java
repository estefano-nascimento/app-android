package androidx.compose.ui.text.android;

import android.text.Layout;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u000b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\r\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\n"}, d2 = {"Landroidx/compose/ui/text/android/TextAlignmentAdapter;", "", "<init>", "()V", "", "p0", "Landroid/text/Layout$Alignment;", "ColorUtils", "(I)Landroid/text/Layout$Alignment;", "IsEnabledMessage", "Landroid/text/Layout$Alignment;", "FlutterError", "IsEnabledMessageCompanion", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TextAlignmentAdapter {
    public static final TextAlignmentAdapter INSTANCE = new TextAlignmentAdapter();

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private static final Layout.Alignment FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private static final Layout.Alignment ColorUtilsCompanion;

    private TextAlignmentAdapter() {
    }

    static {
        Layout.Alignment[] alignmentArrValues = Layout.Alignment.values();
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        Layout.Alignment alignment2 = Layout.Alignment.ALIGN_NORMAL;
        for (Layout.Alignment alignment3 : alignmentArrValues) {
            if (Intrinsics.areEqual(alignment3.name(), "ALIGN_LEFT")) {
                alignment = alignment3;
            } else if (Intrinsics.areEqual(alignment3.name(), "ALIGN_RIGHT")) {
                alignment2 = alignment3;
            }
        }
        FlutterError = alignment;
        ColorUtilsCompanion = alignment2;
    }

    public static Layout.Alignment ColorUtils(int p0) {
        if (p0 != 0) {
            if (p0 == 1) {
                return Layout.Alignment.ALIGN_OPPOSITE;
            }
            if (p0 == 2) {
                return Layout.Alignment.ALIGN_CENTER;
            }
            if (p0 == 3) {
                return FlutterError;
            }
            if (p0 == 4) {
                return ColorUtilsCompanion;
            }
        }
        return Layout.Alignment.ALIGN_NORMAL;
    }
}
