package androidx.compose.foundation.text2.input.internal;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.core.view.SoftwareKeyboardControllerCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\"\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0004¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ/\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0013R\u0014\u0010\u000b\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0015R\u001a\u0010\u0018\u001a\u00020\u00028\u0005X\u0084\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0016\u001a\u0004\b\u0011\u0010\u0017"}, d2 = {"Landroidx/compose/foundation/text2/input/internal/ComposeInputMethodManagerImpl;", "Landroidx/compose/foundation/text2/input/internal/ComposeInputMethodManager;", "Landroid/view/View;", "p0", "<init>", "(Landroid/view/View;)V", "Landroid/view/inputmethod/InputMethodManager;", "IsEnabledMessageCompanion", "()Landroid/view/inputmethod/InputMethodManager;", "IsEnabledMessage", "", "FlutterError", "()V", "", "p1", "p2", "p3", "ColorUtilsCompanion", "(IIII)V", "Landroid/view/inputmethod/InputMethodManager;", "Landroidx/core/view/SoftwareKeyboardControllerCompat;", "Landroidx/core/view/SoftwareKeyboardControllerCompat;", "Landroid/view/View;", "()Landroid/view/View;", "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
abstract class ComposeInputMethodManagerImpl implements ComposeInputMethodManager {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final View ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private InputMethodManager IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final SoftwareKeyboardControllerCompat FlutterError;

    public ComposeInputMethodManagerImpl(View view) {
        this.ColorUtils = view;
        this.FlutterError = new SoftwareKeyboardControllerCompat(view);
    }

    @Override // androidx.compose.foundation.text2.input.internal.ComposeInputMethodManager
    public void FlutterError() {
        IsEnabledMessage().restartInput(this.ColorUtils);
    }

    @Override // androidx.compose.foundation.text2.input.internal.ComposeInputMethodManager
    public void ColorUtilsCompanion(int p0, int p1, int p2, int p3) {
        IsEnabledMessage().updateSelection(this.ColorUtils, p0, p1, p2, p3);
    }

    protected final InputMethodManager IsEnabledMessage() {
        InputMethodManager inputMethodManager = this.IsEnabledMessageCompanion;
        if (inputMethodManager != null) {
            return inputMethodManager;
        }
        InputMethodManager inputMethodManagerIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        this.IsEnabledMessageCompanion = inputMethodManagerIsEnabledMessageCompanion;
        return inputMethodManagerIsEnabledMessageCompanion;
    }

    private final InputMethodManager IsEnabledMessageCompanion() {
        Object systemService = this.ColorUtils.getContext().getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "");
        return (InputMethodManager) systemService;
    }

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    protected final View getColorUtils() {
        return this.ColorUtils;
    }
}
