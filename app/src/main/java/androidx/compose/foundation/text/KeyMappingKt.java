package androidx.compose.foundation.text;

import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEvent;
import androidx.compose.ui.input.key.KeyEvent_androidKt;
import kotlin.Metadata;
import kotlin.jvm.internal.PropertyReference1Impl;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\"\u001a\u0010\u0001\u001a\u00020\u00008\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/foundation/text/KeyMapping;", "ColorUtilsCompanion", "Landroidx/compose/foundation/text/KeyMapping;", "IsEnabledMessage", "()Landroidx/compose/foundation/text/KeyMapping;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class KeyMappingKt {
    private static final KeyMapping ColorUtilsCompanion;

    static {
        final KeyMappingKt$defaultKeyMapping$1 keyMappingKt$defaultKeyMapping$1 = new PropertyReference1Impl() { // from class: androidx.compose.foundation.text.KeyMappingKt$defaultKeyMapping$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public final Object get(Object obj) {
                return Boolean.valueOf(KeyEvent_androidKt.IsEnabledMessage(((KeyEvent) obj).ColorUtils));
            }
        };
        final KeyMapping keyMapping = new KeyMapping() { // from class: androidx.compose.foundation.text.KeyMappingKt$commonKeyMapping$1
            @Override // androidx.compose.foundation.text.KeyMapping
            public final KeyCommand IsEnabledMessage(android.view.KeyEvent p0) {
                if (keyMappingKt$defaultKeyMapping$1.invoke(KeyEvent.IsEnabledMessageCompanion(p0)).booleanValue() && KeyEvent_androidKt.WakelockPlusApiCompanion(p0)) {
                    long jColorUtils = KeyEvent_androidKt.ColorUtils(p0);
                    MappedKeys mappedKeys = MappedKeys.INSTANCE;
                    if (Key.FlutterError(jColorUtils, MappedKeys.ICustomTabsCallback_Parcel())) {
                        return KeyCommand.REDO;
                    }
                    return null;
                }
                if (keyMappingKt$defaultKeyMapping$1.invoke(KeyEvent.IsEnabledMessageCompanion(p0)).booleanValue()) {
                    long jColorUtils2 = KeyEvent_androidKt.ColorUtils(p0);
                    MappedKeys mappedKeys2 = MappedKeys.INSTANCE;
                    if (!Key.FlutterError(jColorUtils2, MappedKeys.ColorUtilsCompanion())) {
                        MappedKeys mappedKeys3 = MappedKeys.INSTANCE;
                        if (!Key.FlutterError(jColorUtils2, MappedKeys.WakelockPlusApiCompanionExternalSyntheticLambda1())) {
                            MappedKeys mappedKeys4 = MappedKeys.INSTANCE;
                            if (Key.FlutterError(jColorUtils2, MappedKeys.ICustomTabsCallbackStub())) {
                                return KeyCommand.PASTE;
                            }
                            MappedKeys mappedKeys5 = MappedKeys.INSTANCE;
                            if (Key.FlutterError(jColorUtils2, MappedKeys.ICustomTabsServiceDefault())) {
                                return KeyCommand.CUT;
                            }
                            MappedKeys mappedKeys6 = MappedKeys.INSTANCE;
                            if (Key.FlutterError(jColorUtils2, MappedKeys.IsEnabledMessageCompanion())) {
                                return KeyCommand.SELECT_ALL;
                            }
                            MappedKeys mappedKeys7 = MappedKeys.INSTANCE;
                            if (Key.FlutterError(jColorUtils2, MappedKeys.ICustomTabsService())) {
                                return KeyCommand.REDO;
                            }
                            MappedKeys mappedKeys8 = MappedKeys.INSTANCE;
                            if (Key.FlutterError(jColorUtils2, MappedKeys.ICustomTabsCallback_Parcel())) {
                                return KeyCommand.UNDO;
                            }
                            return null;
                        }
                    }
                    return KeyCommand.COPY;
                }
                if (KeyEvent_androidKt.IsEnabledMessage(p0)) {
                    return null;
                }
                if (KeyEvent_androidKt.WakelockPlusApiCompanion(p0)) {
                    long jColorUtils3 = KeyEvent_androidKt.ColorUtils(p0);
                    MappedKeys mappedKeys9 = MappedKeys.INSTANCE;
                    if (Key.FlutterError(jColorUtils3, MappedKeys.WakelockPlusApiCompanion())) {
                        return KeyCommand.SELECT_LEFT_CHAR;
                    }
                    MappedKeys mappedKeys10 = MappedKeys.INSTANCE;
                    if (Key.FlutterError(jColorUtils3, MappedKeys.ToggleMessageCompanion())) {
                        return KeyCommand.SELECT_RIGHT_CHAR;
                    }
                    MappedKeys mappedKeys11 = MappedKeys.INSTANCE;
                    if (Key.FlutterError(jColorUtils3, MappedKeys.WakelockPlusApiCompanioncodec2())) {
                        return KeyCommand.SELECT_UP;
                    }
                    MappedKeys mappedKeys12 = MappedKeys.INSTANCE;
                    if (Key.FlutterError(jColorUtils3, MappedKeys.ToggleMessage())) {
                        return KeyCommand.SELECT_DOWN;
                    }
                    MappedKeys mappedKeys13 = MappedKeys.INSTANCE;
                    if (Key.FlutterError(jColorUtils3, MappedKeys._CREATION())) {
                        return KeyCommand.SELECT_PAGE_UP;
                    }
                    MappedKeys mappedKeys14 = MappedKeys.INSTANCE;
                    if (Key.FlutterError(jColorUtils3, MappedKeys.ICustomTabsCallbackDefault())) {
                        return KeyCommand.SELECT_PAGE_DOWN;
                    }
                    MappedKeys mappedKeys15 = MappedKeys.INSTANCE;
                    if (Key.FlutterError(jColorUtils3, MappedKeys._BOUNDARY())) {
                        return KeyCommand.SELECT_LINE_START;
                    }
                    MappedKeys mappedKeys16 = MappedKeys.INSTANCE;
                    if (Key.FlutterError(jColorUtils3, MappedKeys.ArtificialStackFrames())) {
                        return KeyCommand.SELECT_LINE_END;
                    }
                    MappedKeys mappedKeys17 = MappedKeys.INSTANCE;
                    if (Key.FlutterError(jColorUtils3, MappedKeys.WakelockPlusApiCompanionExternalSyntheticLambda1())) {
                        return KeyCommand.PASTE;
                    }
                    return null;
                }
                long jColorUtils4 = KeyEvent_androidKt.ColorUtils(p0);
                MappedKeys mappedKeys18 = MappedKeys.INSTANCE;
                if (Key.FlutterError(jColorUtils4, MappedKeys.WakelockPlusApiCompanion())) {
                    return KeyCommand.LEFT_CHAR;
                }
                MappedKeys mappedKeys19 = MappedKeys.INSTANCE;
                if (Key.FlutterError(jColorUtils4, MappedKeys.ToggleMessageCompanion())) {
                    return KeyCommand.RIGHT_CHAR;
                }
                MappedKeys mappedKeys20 = MappedKeys.INSTANCE;
                if (Key.FlutterError(jColorUtils4, MappedKeys.WakelockPlusApiCompanioncodec2())) {
                    return KeyCommand.UP;
                }
                MappedKeys mappedKeys21 = MappedKeys.INSTANCE;
                if (Key.FlutterError(jColorUtils4, MappedKeys.ToggleMessage())) {
                    return KeyCommand.DOWN;
                }
                MappedKeys mappedKeys22 = MappedKeys.INSTANCE;
                if (Key.FlutterError(jColorUtils4, MappedKeys._CREATION())) {
                    return KeyCommand.PAGE_UP;
                }
                MappedKeys mappedKeys23 = MappedKeys.INSTANCE;
                if (Key.FlutterError(jColorUtils4, MappedKeys.ICustomTabsCallbackDefault())) {
                    return KeyCommand.PAGE_DOWN;
                }
                MappedKeys mappedKeys24 = MappedKeys.INSTANCE;
                if (Key.FlutterError(jColorUtils4, MappedKeys._BOUNDARY())) {
                    return KeyCommand.LINE_START;
                }
                MappedKeys mappedKeys25 = MappedKeys.INSTANCE;
                if (Key.FlutterError(jColorUtils4, MappedKeys.ArtificialStackFrames())) {
                    return KeyCommand.LINE_END;
                }
                MappedKeys mappedKeys26 = MappedKeys.INSTANCE;
                if (Key.FlutterError(jColorUtils4, MappedKeys.WakelockPlusApiCodec())) {
                    return KeyCommand.NEW_LINE;
                }
                MappedKeys mappedKeys27 = MappedKeys.INSTANCE;
                if (Key.FlutterError(jColorUtils4, MappedKeys.ColorUtils())) {
                    return KeyCommand.DELETE_PREV_CHAR;
                }
                MappedKeys mappedKeys28 = MappedKeys.INSTANCE;
                if (Key.FlutterError(jColorUtils4, MappedKeys.WakelockPlusApi())) {
                    return KeyCommand.DELETE_NEXT_CHAR;
                }
                MappedKeys mappedKeys29 = MappedKeys.INSTANCE;
                if (Key.FlutterError(jColorUtils4, MappedKeys.ICustomTabsCallback())) {
                    return KeyCommand.PASTE;
                }
                MappedKeys mappedKeys30 = MappedKeys.INSTANCE;
                if (Key.FlutterError(jColorUtils4, MappedKeys.Messages_gKt())) {
                    return KeyCommand.CUT;
                }
                MappedKeys mappedKeys31 = MappedKeys.INSTANCE;
                if (Key.FlutterError(jColorUtils4, MappedKeys.FlutterError())) {
                    return KeyCommand.COPY;
                }
                MappedKeys mappedKeys32 = MappedKeys.INSTANCE;
                if (Key.FlutterError(jColorUtils4, MappedKeys.CoroutineDebuggingKt())) {
                    return KeyCommand.TAB;
                }
                return null;
            }
        };
        ColorUtilsCompanion = new KeyMapping() { // from class: androidx.compose.foundation.text.KeyMappingKt$defaultKeyMapping$2$1
            @Override // androidx.compose.foundation.text.KeyMapping
            public final KeyCommand IsEnabledMessage(android.view.KeyEvent p0) {
                KeyCommand keyCommand = null;
                if (KeyEvent_androidKt.WakelockPlusApiCompanion(p0) && KeyEvent_androidKt.IsEnabledMessage(p0)) {
                    long jColorUtils = KeyEvent_androidKt.ColorUtils(p0);
                    MappedKeys mappedKeys = MappedKeys.INSTANCE;
                    if (Key.FlutterError(jColorUtils, MappedKeys.WakelockPlusApiCompanion())) {
                        keyCommand = KeyCommand.SELECT_LEFT_WORD;
                    } else {
                        MappedKeys mappedKeys2 = MappedKeys.INSTANCE;
                        if (Key.FlutterError(jColorUtils, MappedKeys.ToggleMessageCompanion())) {
                            keyCommand = KeyCommand.SELECT_RIGHT_WORD;
                        } else {
                            MappedKeys mappedKeys3 = MappedKeys.INSTANCE;
                            if (Key.FlutterError(jColorUtils, MappedKeys.WakelockPlusApiCompanioncodec2())) {
                                keyCommand = KeyCommand.SELECT_PREV_PARAGRAPH;
                            } else {
                                MappedKeys mappedKeys4 = MappedKeys.INSTANCE;
                                if (Key.FlutterError(jColorUtils, MappedKeys.ToggleMessage())) {
                                    keyCommand = KeyCommand.SELECT_NEXT_PARAGRAPH;
                                }
                            }
                        }
                    }
                } else if (KeyEvent_androidKt.IsEnabledMessage(p0)) {
                    long jColorUtils2 = KeyEvent_androidKt.ColorUtils(p0);
                    MappedKeys mappedKeys5 = MappedKeys.INSTANCE;
                    if (Key.FlutterError(jColorUtils2, MappedKeys.WakelockPlusApiCompanion())) {
                        keyCommand = KeyCommand.LEFT_WORD;
                    } else {
                        MappedKeys mappedKeys6 = MappedKeys.INSTANCE;
                        if (Key.FlutterError(jColorUtils2, MappedKeys.ToggleMessageCompanion())) {
                            keyCommand = KeyCommand.RIGHT_WORD;
                        } else {
                            MappedKeys mappedKeys7 = MappedKeys.INSTANCE;
                            if (Key.FlutterError(jColorUtils2, MappedKeys.WakelockPlusApiCompanioncodec2())) {
                                keyCommand = KeyCommand.PREV_PARAGRAPH;
                            } else {
                                MappedKeys mappedKeys8 = MappedKeys.INSTANCE;
                                if (Key.FlutterError(jColorUtils2, MappedKeys.ToggleMessage())) {
                                    keyCommand = KeyCommand.NEXT_PARAGRAPH;
                                } else {
                                    MappedKeys mappedKeys9 = MappedKeys.INSTANCE;
                                    if (Key.FlutterError(jColorUtils2, MappedKeys.WakelockPlusApiCompanionExternalSyntheticLambda0())) {
                                        keyCommand = KeyCommand.DELETE_PREV_CHAR;
                                    } else {
                                        MappedKeys mappedKeys10 = MappedKeys.INSTANCE;
                                        if (Key.FlutterError(jColorUtils2, MappedKeys.WakelockPlusApi())) {
                                            keyCommand = KeyCommand.DELETE_NEXT_WORD;
                                        } else {
                                            MappedKeys mappedKeys11 = MappedKeys.INSTANCE;
                                            if (Key.FlutterError(jColorUtils2, MappedKeys.ColorUtils())) {
                                                keyCommand = KeyCommand.DELETE_PREV_WORD;
                                            } else {
                                                MappedKeys mappedKeys12 = MappedKeys.INSTANCE;
                                                if (Key.FlutterError(jColorUtils2, MappedKeys.IsEnabledMessage())) {
                                                    keyCommand = KeyCommand.DESELECT;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else if (KeyEvent_androidKt.WakelockPlusApiCompanion(p0)) {
                    long jColorUtils3 = KeyEvent_androidKt.ColorUtils(p0);
                    MappedKeys mappedKeys13 = MappedKeys.INSTANCE;
                    if (Key.FlutterError(jColorUtils3, MappedKeys._BOUNDARY())) {
                        keyCommand = KeyCommand.SELECT_LINE_LEFT;
                    } else {
                        MappedKeys mappedKeys14 = MappedKeys.INSTANCE;
                        if (Key.FlutterError(jColorUtils3, MappedKeys.ArtificialStackFrames())) {
                            keyCommand = KeyCommand.SELECT_LINE_RIGHT;
                        }
                    }
                } else if (KeyEvent_androidKt.ColorUtilsCompanion(p0)) {
                    long jColorUtils4 = KeyEvent_androidKt.ColorUtils(p0);
                    MappedKeys mappedKeys15 = MappedKeys.INSTANCE;
                    if (Key.FlutterError(jColorUtils4, MappedKeys.ColorUtils())) {
                        keyCommand = KeyCommand.DELETE_FROM_LINE_START;
                    } else {
                        MappedKeys mappedKeys16 = MappedKeys.INSTANCE;
                        if (Key.FlutterError(jColorUtils4, MappedKeys.WakelockPlusApi())) {
                            keyCommand = KeyCommand.DELETE_TO_LINE_END;
                        }
                    }
                }
                return keyCommand == null ? keyMapping.IsEnabledMessage(p0) : keyCommand;
            }
        };
    }

    public static final KeyMapping IsEnabledMessage() {
        return ColorUtilsCompanion;
    }
}
