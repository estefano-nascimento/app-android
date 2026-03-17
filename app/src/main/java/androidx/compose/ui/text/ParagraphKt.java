package androidx.compose.ui.text;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\u001a0\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006ø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u0013\u0010\f\u001a\u00020\u0004*\u00020\u000bH\u0000¢\u0006\u0004\b\f\u0010\r\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/ui/text/ParagraphIntrinsics;", "p0", "Landroidx/compose/ui/unit/Constraints;", "p1", "", "p2", "", "p3", "Landroidx/compose/ui/text/Paragraph;", "ColorUtilsCompanion", "(Landroidx/compose/ui/text/ParagraphIntrinsics;JIZ)Landroidx/compose/ui/text/Paragraph;", "", "FlutterError", "(F)I"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ParagraphKt {
    public static final Paragraph ColorUtilsCompanion(ParagraphIntrinsics paragraphIntrinsics, long j, int i, boolean z) {
        return androidx.compose.ui.text.platform.AndroidParagraph_androidKt.IsEnabledMessage(paragraphIntrinsics, i, z, j);
    }

    public static final int FlutterError(float f) {
        return (int) Math.ceil(f);
    }
}
