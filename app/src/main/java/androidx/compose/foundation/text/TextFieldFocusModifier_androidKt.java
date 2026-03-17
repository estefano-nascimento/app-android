package androidx.compose.foundation.text;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusManager;
import androidx.compose.ui.input.key.KeyEvent;
import androidx.compose.ui.input.key.KeyEvent_androidKt;
import androidx.compose.ui.input.key.KeyInputModifierKt;
import androidx.compose.ui.input.key.Key_androidKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a#\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Landroidx/compose/ui/Modifier;", "Landroidx/compose/foundation/text/TextFieldState;", "p0", "Landroidx/compose/ui/focus/FocusManager;", "p1", "IsEnabledMessage", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/text/TextFieldState;Landroidx/compose/ui/focus/FocusManager;)Landroidx/compose/ui/Modifier;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class TextFieldFocusModifier_androidKt {
    public static final Modifier IsEnabledMessage(Modifier modifier, final TextFieldState textFieldState, final FocusManager focusManager) {
        return KeyInputModifierKt.ColorUtilsCompanion(modifier, new Function1<KeyEvent, Boolean>() { // from class: androidx.compose.foundation.text.TextFieldFocusModifier_androidKt$interceptDPadAndMoveFocus$1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Boolean invoke(KeyEvent keyEvent) {
                return ColorUtils(keyEvent.ColorUtils);
            }

            /* JADX WARN: Removed duplicated region for block: B:28:0x008d  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Boolean ColorUtils(android.view.KeyEvent r3) {
                /*
                    r2 = this;
                    android.view.InputDevice r0 = r3.getDevice()
                    if (r0 == 0) goto L8d
                    r1 = 513(0x201, float:7.19E-43)
                    boolean r1 = r0.supportsSource(r1)
                    if (r1 == 0) goto L8d
                    boolean r0 = r0.isVirtual()
                    if (r0 != 0) goto L8d
                    int r0 = androidx.compose.ui.input.key.KeyEvent_androidKt.IsEnabledMessageCompanion(r3)
                    androidx.compose.ui.input.key.KeyEventType$Companion r1 = androidx.compose.ui.input.key.KeyEventType.INSTANCE
                    int r1 = androidx.compose.ui.input.key.KeyEventType.Companion.ColorUtils()
                    boolean r0 = androidx.compose.ui.input.key.KeyEventType.IsEnabledMessage(r0, r1)
                    if (r0 == 0) goto L8d
                    r0 = 19
                    boolean r0 = androidx.compose.foundation.text.TextFieldFocusModifier_androidKt.IsEnabledMessage(r3, r0)
                    if (r0 == 0) goto L39
                    androidx.compose.ui.focus.FocusManager r3 = r1
                    androidx.compose.ui.focus.FocusDirection$Companion r0 = androidx.compose.ui.focus.FocusDirection.INSTANCE
                    int r0 = androidx.compose.ui.focus.FocusDirection.Companion.Messages_gKt()
                    boolean r3 = r3.ColorUtilsCompanion(r0)
                    goto L8e
                L39:
                    r0 = 20
                    boolean r0 = androidx.compose.foundation.text.TextFieldFocusModifier_androidKt.IsEnabledMessage(r3, r0)
                    if (r0 == 0) goto L4e
                    androidx.compose.ui.focus.FocusManager r3 = r1
                    androidx.compose.ui.focus.FocusDirection$Companion r0 = androidx.compose.ui.focus.FocusDirection.INSTANCE
                    int r0 = androidx.compose.ui.focus.FocusDirection.Companion.IsEnabledMessageCompanion()
                    boolean r3 = r3.ColorUtilsCompanion(r0)
                    goto L8e
                L4e:
                    r0 = 21
                    boolean r0 = androidx.compose.foundation.text.TextFieldFocusModifier_androidKt.IsEnabledMessage(r3, r0)
                    if (r0 == 0) goto L63
                    androidx.compose.ui.focus.FocusManager r3 = r1
                    androidx.compose.ui.focus.FocusDirection$Companion r0 = androidx.compose.ui.focus.FocusDirection.INSTANCE
                    int r0 = androidx.compose.ui.focus.FocusDirection.Companion.FlutterError()
                    boolean r3 = r3.ColorUtilsCompanion(r0)
                    goto L8e
                L63:
                    r0 = 22
                    boolean r0 = androidx.compose.foundation.text.TextFieldFocusModifier_androidKt.IsEnabledMessage(r3, r0)
                    if (r0 == 0) goto L78
                    androidx.compose.ui.focus.FocusManager r3 = r1
                    androidx.compose.ui.focus.FocusDirection$Companion r0 = androidx.compose.ui.focus.FocusDirection.INSTANCE
                    int r0 = androidx.compose.ui.focus.FocusDirection.Companion.WakelockPlusApiCompanion()
                    boolean r3 = r3.ColorUtilsCompanion(r0)
                    goto L8e
                L78:
                    r0 = 23
                    boolean r3 = androidx.compose.foundation.text.TextFieldFocusModifier_androidKt.IsEnabledMessage(r3, r0)
                    if (r3 == 0) goto L8d
                    androidx.compose.foundation.text.TextFieldState r3 = r2
                    androidx.compose.ui.platform.SoftwareKeyboardController r3 = r3.getToggleMessageCompanion()
                    if (r3 == 0) goto L8b
                    r3.IsEnabledMessage()
                L8b:
                    r3 = 1
                    goto L8e
                L8d:
                    r3 = 0
                L8e:
                    java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
                    return r3
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.TextFieldFocusModifier_androidKt$interceptDPadAndMoveFocus$1.ColorUtils(android.view.KeyEvent):java.lang.Boolean");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        });
    }

    public static final /* synthetic */ boolean IsEnabledMessage(android.view.KeyEvent keyEvent, int i) {
        return Key_androidKt.ColorUtilsCompanion(KeyEvent_androidKt.ColorUtils(keyEvent)) == i;
    }
}
