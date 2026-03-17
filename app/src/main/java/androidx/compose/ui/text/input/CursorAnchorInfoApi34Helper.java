package androidx.compose.ui.text.input;

import android.view.inputmethod.CursorAnchorInfo;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.text.TextLayoutResult;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Landroidx/compose/ui/text/input/CursorAnchorInfoApi34Helper;", "", "<init>", "()V", "Landroid/view/inputmethod/CursorAnchorInfo$Builder;", "p0", "Landroidx/compose/ui/text/TextLayoutResult;", "p1", "Landroidx/compose/ui/geometry/Rect;", "p2", "FlutterError", "(Landroid/view/inputmethod/CursorAnchorInfo$Builder;Landroidx/compose/ui/text/TextLayoutResult;Landroidx/compose/ui/geometry/Rect;)Landroid/view/inputmethod/CursorAnchorInfo$Builder;"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class CursorAnchorInfoApi34Helper {
    public static final CursorAnchorInfoApi34Helper INSTANCE = new CursorAnchorInfoApi34Helper();

    private CursorAnchorInfoApi34Helper() {
    }

    @JvmStatic
    public static final CursorAnchorInfo.Builder FlutterError(CursorAnchorInfo.Builder p0, TextLayoutResult p1, Rect p2) {
        if (p2.ColorUtils < p2.IsEnabledMessageCompanion && p2.FlutterError < p2.IsEnabledMessage) {
            int iColorUtils = p1.FlutterError.ColorUtils(p2.getFlutterError());
            int iColorUtils2 = p1.FlutterError.ColorUtils(p2.getIsEnabledMessage());
            if (iColorUtils <= iColorUtils2) {
                while (true) {
                    p0.addVisibleLineBounds(p1.FlutterError.WakelockPlusApi(iColorUtils), p1.FlutterError.WakelockPlusApiCompanionExternalSyntheticLambda0(iColorUtils), p1.FlutterError.ToggleMessage(iColorUtils), p1.FlutterError.ToggleMessageCompanion(iColorUtils));
                    if (iColorUtils == iColorUtils2) {
                        break;
                    }
                    iColorUtils++;
                }
            }
        }
        return p0;
    }
}
