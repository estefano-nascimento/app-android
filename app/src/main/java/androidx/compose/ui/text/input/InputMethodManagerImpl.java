package androidx.compose.ui.text.input;

import android.view.View;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.ExtractedText;
import androidx.core.view.SoftwareKeyboardControllerCompat;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\bJ\u000f\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\bJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u000f\u0010\u0014J/\u0010\r\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\r\u0010\u0017R\u001b\u0010\u000f\u001a\u00020\u00188CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\u0019\u001a\u0004\b\u000f\u0010\u001aR\u0014\u0010\f\u001a\u00020\u001b8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001cR\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001d"}, d2 = {"Landroidx/compose/ui/text/input/InputMethodManagerImpl;", "Landroidx/compose/ui/text/input/InputMethodManager;", "Landroid/view/View;", "p0", "<init>", "(Landroid/view/View;)V", "", "ColorUtils", "()V", "", "IsEnabledMessageCompanion", "()Z", "ColorUtilsCompanion", "FlutterError", "Landroid/view/inputmethod/CursorAnchorInfo;", "IsEnabledMessage", "(Landroid/view/inputmethod/CursorAnchorInfo;)V", "", "Landroid/view/inputmethod/ExtractedText;", "p1", "(ILandroid/view/inputmethod/ExtractedText;)V", "p2", "p3", "(IIII)V", "Landroid/view/inputmethod/InputMethodManager;", "Lkotlin/Lazy;", "()Landroid/view/inputmethod/InputMethodManager;", "Landroidx/core/view/SoftwareKeyboardControllerCompat;", "Landroidx/core/view/SoftwareKeyboardControllerCompat;", "Landroid/view/View;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class InputMethodManagerImpl implements InputMethodManager {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final SoftwareKeyboardControllerCompat ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Lazy IsEnabledMessage = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<android.view.inputmethod.InputMethodManager>() { // from class: androidx.compose.ui.text.input.InputMethodManagerImpl$imm$2
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
        public final android.view.inputmethod.InputMethodManager invoke() {
            Object systemService = this.FlutterError.FlutterError.getContext().getSystemService("input_method");
            Intrinsics.checkNotNull(systemService, "");
            return (android.view.inputmethod.InputMethodManager) systemService;
        }

        {
            super(0);
        }
    });

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final View FlutterError;

    public InputMethodManagerImpl(View view) {
        this.FlutterError = view;
        this.ColorUtilsCompanion = new SoftwareKeyboardControllerCompat(view);
    }

    private final android.view.inputmethod.InputMethodManager IsEnabledMessage() {
        return (android.view.inputmethod.InputMethodManager) this.IsEnabledMessage.getValue();
    }

    @Override // androidx.compose.ui.text.input.InputMethodManager
    public final boolean IsEnabledMessageCompanion() {
        return IsEnabledMessage().isActive(this.FlutterError);
    }

    @Override // androidx.compose.ui.text.input.InputMethodManager
    public final void ColorUtilsCompanion() {
        IsEnabledMessage().restartInput(this.FlutterError);
    }

    @Override // androidx.compose.ui.text.input.InputMethodManager
    public final void FlutterError() {
        this.ColorUtilsCompanion.FlutterError();
    }

    @Override // androidx.compose.ui.text.input.InputMethodManager
    public final void ColorUtils() {
        this.ColorUtilsCompanion.IsEnabledMessage();
    }

    @Override // androidx.compose.ui.text.input.InputMethodManager
    public final void IsEnabledMessage(int p0, ExtractedText p1) {
        IsEnabledMessage().updateExtractedText(this.FlutterError, p0, p1);
    }

    @Override // androidx.compose.ui.text.input.InputMethodManager
    public final void FlutterError(int p0, int p1, int p2, int p3) {
        IsEnabledMessage().updateSelection(this.FlutterError, p0, p1, p2, p3);
    }

    @Override // androidx.compose.ui.text.input.InputMethodManager
    public final void IsEnabledMessage(CursorAnchorInfo p0) {
        IsEnabledMessage().updateCursorAnchorInfo(this.FlutterError, p0);
    }
}
