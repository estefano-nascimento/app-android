package androidx.compose.foundation.text;

import android.view.KeyEvent;
import androidx.compose.ui.input.key.KeyEventType;
import androidx.compose.ui.input.key.KeyEvent_androidKt;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0016\u0010\u0005\u001a\u00020\u0004*\u00020\u0003H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"", "IsEnabledMessageCompanion", "()V", "Landroidx/compose/ui/input/key/KeyEvent;", "", "ColorUtils", "(Landroid/view/KeyEvent;)Z"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class KeyEventHelpers_androidKt {
    public static final void IsEnabledMessageCompanion() {
    }

    public static final boolean ColorUtils(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 4) {
            int iIsEnabledMessageCompanion = KeyEvent_androidKt.IsEnabledMessageCompanion(keyEvent);
            KeyEventType.Companion companion = KeyEventType.INSTANCE;
            if (KeyEventType.IsEnabledMessage(iIsEnabledMessageCompanion, KeyEventType.Companion.IsEnabledMessage())) {
                return true;
            }
        }
        return false;
    }
}
