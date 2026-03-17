package androidx.compose.foundation.text;

import android.view.KeyEvent;
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEvent_androidKt;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u001a\u0010\u0005\u001a\u00020\u00008\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/foundation/text/KeyMapping;", "FlutterError", "Landroidx/compose/foundation/text/KeyMapping;", "ColorUtilsCompanion", "()Landroidx/compose/foundation/text/KeyMapping;", "IsEnabledMessageCompanion"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class KeyMapping_androidKt {
    private static final KeyMapping FlutterError = new KeyMapping() { // from class: androidx.compose.foundation.text.KeyMapping_androidKt$platformDefaultKeyMapping$1
        @Override // androidx.compose.foundation.text.KeyMapping
        public final KeyCommand IsEnabledMessage(KeyEvent p0) {
            KeyCommand keyCommand = null;
            if (KeyEvent_androidKt.WakelockPlusApiCompanion(p0) && KeyEvent_androidKt.ColorUtilsCompanion(p0)) {
                long jColorUtils = KeyEvent_androidKt.ColorUtils(p0);
                MappedKeys mappedKeys = MappedKeys.INSTANCE;
                if (Key.FlutterError(jColorUtils, MappedKeys.WakelockPlusApiCompanion())) {
                    keyCommand = KeyCommand.SELECT_LINE_LEFT;
                } else {
                    MappedKeys mappedKeys2 = MappedKeys.INSTANCE;
                    if (Key.FlutterError(jColorUtils, MappedKeys.ToggleMessageCompanion())) {
                        keyCommand = KeyCommand.SELECT_LINE_RIGHT;
                    } else {
                        MappedKeys mappedKeys3 = MappedKeys.INSTANCE;
                        if (Key.FlutterError(jColorUtils, MappedKeys.WakelockPlusApiCompanioncodec2())) {
                            keyCommand = KeyCommand.SELECT_HOME;
                        } else {
                            MappedKeys mappedKeys4 = MappedKeys.INSTANCE;
                            if (Key.FlutterError(jColorUtils, MappedKeys.ToggleMessage())) {
                                keyCommand = KeyCommand.SELECT_END;
                            }
                        }
                    }
                }
            } else if (KeyEvent_androidKt.ColorUtilsCompanion(p0)) {
                long jColorUtils2 = KeyEvent_androidKt.ColorUtils(p0);
                MappedKeys mappedKeys5 = MappedKeys.INSTANCE;
                if (Key.FlutterError(jColorUtils2, MappedKeys.WakelockPlusApiCompanion())) {
                    keyCommand = KeyCommand.LINE_LEFT;
                } else {
                    MappedKeys mappedKeys6 = MappedKeys.INSTANCE;
                    if (Key.FlutterError(jColorUtils2, MappedKeys.ToggleMessageCompanion())) {
                        keyCommand = KeyCommand.LINE_RIGHT;
                    } else {
                        MappedKeys mappedKeys7 = MappedKeys.INSTANCE;
                        if (Key.FlutterError(jColorUtils2, MappedKeys.WakelockPlusApiCompanioncodec2())) {
                            keyCommand = KeyCommand.HOME;
                        } else {
                            MappedKeys mappedKeys8 = MappedKeys.INSTANCE;
                            if (Key.FlutterError(jColorUtils2, MappedKeys.ToggleMessage())) {
                                keyCommand = KeyCommand.END;
                            }
                        }
                    }
                }
            }
            return keyCommand == null ? KeyMappingKt.IsEnabledMessage().IsEnabledMessage(p0) : keyCommand;
        }
    };

    public static final KeyMapping ColorUtilsCompanion() {
        return FlutterError;
    }
}
