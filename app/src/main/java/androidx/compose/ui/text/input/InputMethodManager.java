package androidx.compose.ui.text.input;

import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.ExtractedText;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0005\b`\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0002H&¢\u0006\u0004\b\b\u0010\u0004J\u000f\u0010\t\u001a\u00020\u0002H&¢\u0006\u0004\b\t\u0010\u0004J\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000fH&¢\u0006\u0004\b\f\u0010\u0011J/\u0010\t\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u000eH&¢\u0006\u0004\b\t\u0010\u0014ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/text/input/InputMethodManager;", "", "", "ColorUtils", "()V", "", "IsEnabledMessageCompanion", "()Z", "ColorUtilsCompanion", "FlutterError", "Landroid/view/inputmethod/CursorAnchorInfo;", "p0", "IsEnabledMessage", "(Landroid/view/inputmethod/CursorAnchorInfo;)V", "", "Landroid/view/inputmethod/ExtractedText;", "p1", "(ILandroid/view/inputmethod/ExtractedText;)V", "p2", "p3", "(IIII)V"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface InputMethodManager {
    void ColorUtils();

    void ColorUtilsCompanion();

    void FlutterError();

    void FlutterError(int p0, int p1, int p2, int p3);

    void IsEnabledMessage(int p0, ExtractedText p1);

    void IsEnabledMessage(CursorAnchorInfo p0);

    boolean IsEnabledMessageCompanion();
}
