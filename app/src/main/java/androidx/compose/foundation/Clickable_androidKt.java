package androidx.compose.foundation;

import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.compose.ui.input.key.KeyEventType;
import androidx.compose.ui.input.key.KeyEvent_androidKt;
import androidx.compose.ui.input.key.Key_androidKt;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\"\u001a\u0010\u0006\u001a\u00020\u00048\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\u0002\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0018\u0010\u0002\u001a\u00020\u0001*\u00020\b8AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\t\"\u0018\u0010\n\u001a\u00020\u0001*\u00020\b8CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\t\"\u0018\u0010\f\u001a\u00020\u0001*\u00020\b8AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\t"}, d2 = {"Landroidx/compose/ui/node/CompositionLocalConsumerModifierNode;", "", "ColorUtilsCompanion", "(Landroidx/compose/ui/node/CompositionLocalConsumerModifierNode;)Z", "", "J", "FlutterError", "()J", "Landroidx/compose/ui/input/key/KeyEvent;", "(Landroid/view/KeyEvent;)Z", "IsEnabledMessage", "IsEnabledMessageCompanion", "ColorUtils"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class Clickable_androidKt {
    private static final long ColorUtilsCompanion = ViewConfiguration.getTapTimeout();

    public static final boolean ColorUtilsCompanion(CompositionLocalConsumerModifierNode compositionLocalConsumerModifierNode) {
        ViewParent parent = ((View) CompositionLocalConsumerModifierNodeKt.ColorUtils(compositionLocalConsumerModifierNode, AndroidCompositionLocals_androidKt.ToggleMessage())).getParent();
        while (parent != null && (parent instanceof ViewGroup)) {
            ViewGroup viewGroup = (ViewGroup) parent;
            if (viewGroup.shouldDelayChildPressedState()) {
                return true;
            }
            parent = viewGroup.getParent();
        }
        return false;
    }

    public static final boolean IsEnabledMessageCompanion(KeyEvent keyEvent) {
        int iIsEnabledMessageCompanion = KeyEvent_androidKt.IsEnabledMessageCompanion(keyEvent);
        KeyEventType.Companion companion = KeyEventType.INSTANCE;
        return KeyEventType.IsEnabledMessage(iIsEnabledMessageCompanion, KeyEventType.Companion.ColorUtils()) && ColorUtilsCompanion(keyEvent);
    }

    public static final boolean FlutterError(KeyEvent keyEvent) {
        int iIsEnabledMessageCompanion = KeyEvent_androidKt.IsEnabledMessageCompanion(keyEvent);
        KeyEventType.Companion companion = KeyEventType.INSTANCE;
        return KeyEventType.IsEnabledMessage(iIsEnabledMessageCompanion, KeyEventType.Companion.IsEnabledMessage()) && ColorUtilsCompanion(keyEvent);
    }

    private static final boolean ColorUtilsCompanion(KeyEvent keyEvent) {
        int iColorUtilsCompanion = Key_androidKt.ColorUtilsCompanion(KeyEvent_androidKt.ColorUtils(keyEvent));
        return iColorUtilsCompanion == 23 || iColorUtilsCompanion == 66 || iColorUtilsCompanion == 160;
    }

    public static final long FlutterError() {
        return ColorUtilsCompanion;
    }
}
