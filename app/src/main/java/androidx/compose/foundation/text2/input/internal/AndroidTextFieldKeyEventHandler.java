package androidx.compose.foundation.text2.input.internal;

import android.view.InputDevice;
import android.view.KeyEvent;
import androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState;
import androidx.compose.ui.focus.FocusDirection;
import androidx.compose.ui.focus.FocusManager;
import androidx.compose.ui.input.key.KeyEventType;
import androidx.compose.ui.input.key.KeyEvent_androidKt;
import androidx.compose.ui.platform.SoftwareKeyboardController;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J:\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/foundation/text2/input/internal/AndroidTextFieldKeyEventHandler;", "Landroidx/compose/foundation/text2/input/internal/TextFieldKeyEventHandler;", "<init>", "()V", "Landroidx/compose/ui/input/key/KeyEvent;", "p0", "Landroidx/compose/foundation/text2/input/internal/TransformedTextFieldState;", "p1", "Landroidx/compose/foundation/text2/input/internal/selection/TextFieldSelectionState;", "p2", "Landroidx/compose/ui/focus/FocusManager;", "p3", "Landroidx/compose/ui/platform/SoftwareKeyboardController;", "p4", "", "ColorUtilsCompanion", "(Landroid/view/KeyEvent;Landroidx/compose/foundation/text2/input/internal/TransformedTextFieldState;Landroidx/compose/foundation/text2/input/internal/selection/TextFieldSelectionState;Landroidx/compose/ui/focus/FocusManager;Landroidx/compose/ui/platform/SoftwareKeyboardController;)Z"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AndroidTextFieldKeyEventHandler extends TextFieldKeyEventHandler {
    @Override // androidx.compose.foundation.text2.input.internal.TextFieldKeyEventHandler
    public final boolean ColorUtilsCompanion(KeyEvent p0, TransformedTextFieldState p1, TextFieldSelectionState p2, FocusManager p3, SoftwareKeyboardController p4) {
        if (super.ColorUtilsCompanion(p0, p1, p2, p3, p4)) {
            return true;
        }
        InputDevice device = p0.getDevice();
        if (device != null && device.supportsSource(513) && !device.isVirtual()) {
            int iIsEnabledMessageCompanion = KeyEvent_androidKt.IsEnabledMessageCompanion(p0);
            KeyEventType.Companion companion = KeyEventType.INSTANCE;
            if (KeyEventType.IsEnabledMessage(iIsEnabledMessageCompanion, KeyEventType.Companion.ColorUtils())) {
                if (TextFieldKeyEventHandler_androidKt.FlutterError(p0, 19)) {
                    FocusDirection.Companion companion2 = FocusDirection.INSTANCE;
                    return p3.ColorUtilsCompanion(FocusDirection.Companion.Messages_gKt());
                }
                if (TextFieldKeyEventHandler_androidKt.FlutterError(p0, 20)) {
                    FocusDirection.Companion companion3 = FocusDirection.INSTANCE;
                    return p3.ColorUtilsCompanion(FocusDirection.Companion.IsEnabledMessageCompanion());
                }
                if (TextFieldKeyEventHandler_androidKt.FlutterError(p0, 21)) {
                    FocusDirection.Companion companion4 = FocusDirection.INSTANCE;
                    return p3.ColorUtilsCompanion(FocusDirection.Companion.FlutterError());
                }
                if (TextFieldKeyEventHandler_androidKt.FlutterError(p0, 22)) {
                    FocusDirection.Companion companion5 = FocusDirection.INSTANCE;
                    return p3.ColorUtilsCompanion(FocusDirection.Companion.WakelockPlusApiCompanion());
                }
                if (TextFieldKeyEventHandler_androidKt.FlutterError(p0, 23)) {
                    p4.IsEnabledMessage();
                    return true;
                }
            }
        }
        return false;
    }
}
