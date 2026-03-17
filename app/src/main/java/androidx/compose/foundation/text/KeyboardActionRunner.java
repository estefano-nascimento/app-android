package androidx.compose.foundation.text;

import androidx.compose.ui.focus.FocusDirection;
import androidx.compose.ui.focus.FocusManager;
import androidx.compose.ui.platform.SoftwareKeyboardController;
import androidx.compose.ui.text.input.ImeAction;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tR\u0016\u0010\r\u001a\u00020\n8\u0007@\u0007X\u0086,¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0016\u0010\b\u001a\u00020\u000e8\u0007@\u0007X\u0086,¢\u0006\u0006\n\u0004\b\b\u0010\u000fR\u0016\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/foundation/text/KeyboardActionRunner;", "Landroidx/compose/foundation/text/KeyboardActionScope;", "Landroidx/compose/ui/platform/SoftwareKeyboardController;", "p0", "<init>", "(Landroidx/compose/ui/platform/SoftwareKeyboardController;)V", "Landroidx/compose/ui/text/input/ImeAction;", "", "ColorUtilsCompanion", "(I)V", "Landroidx/compose/ui/focus/FocusManager;", "FlutterError", "Landroidx/compose/ui/focus/FocusManager;", "IsEnabledMessage", "Landroidx/compose/foundation/text/KeyboardActions;", "Landroidx/compose/foundation/text/KeyboardActions;", "IsEnabledMessageCompanion", "Landroidx/compose/ui/platform/SoftwareKeyboardController;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class KeyboardActionRunner implements KeyboardActionScope {
    public KeyboardActions ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public FocusManager IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final SoftwareKeyboardController FlutterError;

    public KeyboardActionRunner(SoftwareKeyboardController softwareKeyboardController) {
        this.FlutterError = softwareKeyboardController;
    }

    @Override // androidx.compose.foundation.text.KeyboardActionScope
    public final void ColorUtilsCompanion(int p0) {
        ImeAction.Companion companion = ImeAction.INSTANCE;
        FocusManager focusManager = null;
        if (ImeAction.FlutterError(p0, ImeAction.Companion.IsEnabledMessage())) {
            FocusManager focusManager2 = this.IsEnabledMessage;
            if (focusManager2 != null) {
                focusManager = focusManager2;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("");
            }
            FocusDirection.Companion companion2 = FocusDirection.INSTANCE;
            focusManager.ColorUtilsCompanion(FocusDirection.Companion.ColorUtilsCompanion());
            return;
        }
        ImeAction.Companion companion3 = ImeAction.INSTANCE;
        if (ImeAction.FlutterError(p0, ImeAction.Companion.WakelockPlusApiCompanion())) {
            FocusManager focusManager3 = this.IsEnabledMessage;
            if (focusManager3 != null) {
                focusManager = focusManager3;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("");
            }
            FocusDirection.Companion companion4 = FocusDirection.INSTANCE;
            focusManager.ColorUtilsCompanion(FocusDirection.Companion.WakelockPlusApi());
            return;
        }
        ImeAction.Companion companion5 = ImeAction.INSTANCE;
        if (ImeAction.FlutterError(p0, ImeAction.Companion.ColorUtilsCompanion())) {
            SoftwareKeyboardController softwareKeyboardController = this.FlutterError;
            if (softwareKeyboardController != null) {
                softwareKeyboardController.ColorUtils();
                return;
            }
            return;
        }
        ImeAction.Companion companion6 = ImeAction.INSTANCE;
        if (ImeAction.FlutterError(p0, ImeAction.Companion.IsEnabledMessageCompanion())) {
            return;
        }
        ImeAction.Companion companion7 = ImeAction.INSTANCE;
        if (ImeAction.FlutterError(p0, ImeAction.Companion.Messages_gKt())) {
            return;
        }
        ImeAction.Companion companion8 = ImeAction.INSTANCE;
        if (ImeAction.FlutterError(p0, ImeAction.Companion.ToggleMessage())) {
            return;
        }
        ImeAction.Companion companion9 = ImeAction.INSTANCE;
        if (ImeAction.FlutterError(p0, ImeAction.Companion.FlutterError())) {
            return;
        }
        ImeAction.Companion companion10 = ImeAction.INSTANCE;
        ImeAction.FlutterError(p0, ImeAction.Companion.ColorUtils());
    }
}
