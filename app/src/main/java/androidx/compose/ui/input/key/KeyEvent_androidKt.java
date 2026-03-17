package androidx.compose.ui.input.key;

import androidx.compose.ui.input.key.KeyEventType;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\"\u0015\u0010\u0004\u001a\u00020\u0001*\u00020\u00008G¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003\"\u0015\u0010\u0006\u001a\u00020\u0001*\u00020\u00008G¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0003\"\u0015\u0010\b\u001a\u00020\u0001*\u00020\u00008G¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0003\"\u0015\u0010\u0005\u001a\u00020\t*\u00020\u00008G¢\u0006\u0006\u001a\u0004\b\u0006\u0010\n\"\u0015\u0010\u0002\u001a\u00020\u000b*\u00020\u00008G¢\u0006\u0006\u001a\u0004\b\u0004\u0010\f\"\u0015\u0010\u000e\u001a\u00020\r*\u00020\u00008G¢\u0006\u0006\u001a\u0004\b\b\u0010\f*\n\u0010\b\"\u00020\u000f2\u00020\u000f"}, d2 = {"Landroidx/compose/ui/input/key/KeyEvent;", "", "ColorUtilsCompanion", "(Landroid/view/KeyEvent;)Z", "IsEnabledMessageCompanion", "IsEnabledMessage", "ColorUtils", "WakelockPlusApiCompanion", "FlutterError", "Landroidx/compose/ui/input/key/Key;", "(Landroid/view/KeyEvent;)J", "Landroidx/compose/ui/input/key/KeyEventType;", "(Landroid/view/KeyEvent;)I", "", "ToggleMessageCompanion", "Landroid/view/KeyEvent;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class KeyEvent_androidKt {
    public static final long ColorUtils(android.view.KeyEvent keyEvent) {
        return Key_androidKt.IsEnabledMessageCompanion(keyEvent.getKeyCode());
    }

    public static final int FlutterError(android.view.KeyEvent keyEvent) {
        return keyEvent.getUnicodeChar();
    }

    public static final int IsEnabledMessageCompanion(android.view.KeyEvent keyEvent) {
        int action = keyEvent.getAction();
        if (action == 0) {
            KeyEventType.Companion companion = KeyEventType.INSTANCE;
            return KeyEventType.Companion.ColorUtils();
        }
        if (action == 1) {
            KeyEventType.Companion companion2 = KeyEventType.INSTANCE;
            return KeyEventType.Companion.IsEnabledMessage();
        }
        KeyEventType.Companion companion3 = KeyEventType.INSTANCE;
        return KeyEventType.Companion.ColorUtilsCompanion();
    }

    public static final boolean ColorUtilsCompanion(android.view.KeyEvent keyEvent) {
        return keyEvent.isAltPressed();
    }

    public static final boolean IsEnabledMessage(android.view.KeyEvent keyEvent) {
        return keyEvent.isCtrlPressed();
    }

    public static final boolean WakelockPlusApiCompanion(android.view.KeyEvent keyEvent) {
        return keyEvent.isShiftPressed();
    }
}
