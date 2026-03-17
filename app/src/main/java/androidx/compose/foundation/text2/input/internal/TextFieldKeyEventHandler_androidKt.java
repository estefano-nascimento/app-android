package androidx.compose.foundation.text2.input.internal;

import android.view.KeyEvent;
import androidx.compose.ui.input.key.KeyEvent_androidKt;
import androidx.compose.ui.input.key.Key_androidKt;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/foundation/text2/input/internal/TextFieldKeyEventHandler;", "ColorUtils", "()Landroidx/compose/foundation/text2/input/internal/TextFieldKeyEventHandler;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class TextFieldKeyEventHandler_androidKt {
    public static final TextFieldKeyEventHandler ColorUtils() {
        return new AndroidTextFieldKeyEventHandler();
    }

    public static final /* synthetic */ boolean FlutterError(KeyEvent keyEvent, int i) {
        return Key_androidKt.ColorUtilsCompanion(KeyEvent_androidKt.ColorUtils(keyEvent)) == i;
    }
}
