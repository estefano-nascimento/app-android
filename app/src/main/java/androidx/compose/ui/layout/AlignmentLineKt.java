package androidx.compose.ui.layout;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a#\u0010\u0004\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\"\u0017\u0010\u000b\u001a\u00020\u00068\u0007¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u001a\u0010\t\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\b\u001a\u0004\b\u000b\u0010\n"}, d2 = {"Landroidx/compose/ui/layout/AlignmentLine;", "", "p0", "p1", "FlutterError", "(Landroidx/compose/ui/layout/AlignmentLine;II)I", "Landroidx/compose/ui/layout/HorizontalAlignmentLine;", "ColorUtils", "Landroidx/compose/ui/layout/HorizontalAlignmentLine;", "IsEnabledMessage", "()Landroidx/compose/ui/layout/HorizontalAlignmentLine;", "ColorUtilsCompanion"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AlignmentLineKt {
    private static final HorizontalAlignmentLine ColorUtils = new HorizontalAlignmentLine(AlignmentLineKt$FirstBaseline$1.FlutterError);
    private static final HorizontalAlignmentLine FlutterError = new HorizontalAlignmentLine(AlignmentLineKt$LastBaseline$1.ColorUtils);

    public static final int FlutterError(AlignmentLine alignmentLine, int i, int i2) {
        return alignmentLine.IsEnabledMessageCompanion().invoke(Integer.valueOf(i), Integer.valueOf(i2)).intValue();
    }

    public static final HorizontalAlignmentLine ColorUtilsCompanion() {
        return FlutterError;
    }

    public static final HorizontalAlignmentLine IsEnabledMessage() {
        return ColorUtils;
    }
}
