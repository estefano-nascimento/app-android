package androidx.compose.ui.text.input;

import androidx.compose.ui.geometry.Rect;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\u001ac\u0010\u0012\u001a\u00020\u0011*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\fH\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a#\u0010\u0012\u001a\u00020\f*\u00020\t2\u0006\u0010\u0002\u001a\u00020\u00142\u0006\u0010\u0004\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0012\u0010\u0015"}, d2 = {"Landroid/view/inputmethod/CursorAnchorInfo$Builder;", "Landroidx/compose/ui/text/input/TextFieldValue;", "p0", "Landroidx/compose/ui/text/input/OffsetMapping;", "p1", "Landroidx/compose/ui/text/TextLayoutResult;", "p2", "Landroid/graphics/Matrix;", "p3", "Landroidx/compose/ui/geometry/Rect;", "p4", "p5", "", "p6", "p7", "p8", "p9", "Landroid/view/inputmethod/CursorAnchorInfo;", "ColorUtilsCompanion", "(Landroid/view/inputmethod/CursorAnchorInfo$Builder;Landroidx/compose/ui/text/input/TextFieldValue;Landroidx/compose/ui/text/input/OffsetMapping;Landroidx/compose/ui/text/TextLayoutResult;Landroid/graphics/Matrix;Landroidx/compose/ui/geometry/Rect;Landroidx/compose/ui/geometry/Rect;ZZZZ)Landroid/view/inputmethod/CursorAnchorInfo;", "", "(Landroidx/compose/ui/geometry/Rect;FF)Z"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class CursorAnchorInfoBuilder_androidKt {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x013b  */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final android.view.inputmethod.CursorAnchorInfo ColorUtilsCompanion(android.view.inputmethod.CursorAnchorInfo.Builder r19, androidx.compose.ui.text.input.TextFieldValue r20, androidx.compose.ui.text.input.OffsetMapping r21, androidx.compose.ui.text.TextLayoutResult r22, android.graphics.Matrix r23, androidx.compose.ui.geometry.Rect r24, androidx.compose.ui.geometry.Rect r25, boolean r26, boolean r27, boolean r28, boolean r29) {
        /*
            Method dump skipped, instruction units count: 390
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.text.input.CursorAnchorInfoBuilder_androidKt.ColorUtilsCompanion(android.view.inputmethod.CursorAnchorInfo$Builder, androidx.compose.ui.text.input.TextFieldValue, androidx.compose.ui.text.input.OffsetMapping, androidx.compose.ui.text.TextLayoutResult, android.graphics.Matrix, androidx.compose.ui.geometry.Rect, androidx.compose.ui.geometry.Rect, boolean, boolean, boolean, boolean):android.view.inputmethod.CursorAnchorInfo");
    }

    private static final boolean ColorUtilsCompanion(Rect rect, float f, float f2) {
        float colorUtils = rect.getColorUtils();
        if (f <= rect.getIsEnabledMessageCompanion() && colorUtils <= f) {
            float flutterError = rect.getFlutterError();
            if (f2 <= rect.getIsEnabledMessage() && flutterError <= f2) {
                return true;
            }
        }
        return false;
    }
}
