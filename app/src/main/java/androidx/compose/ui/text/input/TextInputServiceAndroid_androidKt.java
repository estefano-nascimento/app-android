package androidx.compose.ui.text.input;

import android.view.Choreographer;
import android.view.inputmethod.EditorInfo;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.input.ImeAction;
import androidx.compose.ui.text.input.KeyboardCapitalization;
import androidx.compose.ui.text.input.KeyboardType;
import androidx.core.view.inputmethod.EditorInfoCompat;
import androidx.emoji2.text.EmojiCompat;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.TsExtractor;
import java.util.concurrent.Executor;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a#\u0010\n\u001a\u00020\t*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Landroid/view/Choreographer;", "Ljava/util/concurrent/Executor;", "IsEnabledMessageCompanion", "(Landroid/view/Choreographer;)Ljava/util/concurrent/Executor;", "Landroid/view/inputmethod/EditorInfo;", "Landroidx/compose/ui/text/input/ImeOptions;", "p0", "Landroidx/compose/ui/text/input/TextFieldValue;", "p1", "", "ColorUtilsCompanion", "(Landroid/view/inputmethod/EditorInfo;Landroidx/compose/ui/text/input/ImeOptions;Landroidx/compose/ui/text/input/TextFieldValue;)V"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class TextInputServiceAndroid_androidKt {
    public static final void ColorUtilsCompanion(EditorInfo editorInfo, ImeOptions imeOptions, TextFieldValue textFieldValue) {
        int i;
        String isEnabledMessageCompanion;
        int isEnabledMessage = imeOptions.getIsEnabledMessage();
        ImeAction.Companion companion = ImeAction.INSTANCE;
        if (ImeAction.FlutterError(isEnabledMessage, ImeAction.Companion.FlutterError())) {
            i = !imeOptions.getMessages_gKt() ? 0 : 6;
        } else {
            ImeAction.Companion companion2 = ImeAction.INSTANCE;
            if (ImeAction.FlutterError(isEnabledMessage, ImeAction.Companion.ColorUtils())) {
                i = 1;
            } else {
                ImeAction.Companion companion3 = ImeAction.INSTANCE;
                if (ImeAction.FlutterError(isEnabledMessage, ImeAction.Companion.IsEnabledMessageCompanion())) {
                    i = 2;
                } else {
                    ImeAction.Companion companion4 = ImeAction.INSTANCE;
                    if (ImeAction.FlutterError(isEnabledMessage, ImeAction.Companion.IsEnabledMessage())) {
                        i = 5;
                    } else {
                        ImeAction.Companion companion5 = ImeAction.INSTANCE;
                        if (ImeAction.FlutterError(isEnabledMessage, ImeAction.Companion.WakelockPlusApiCompanion())) {
                            i = 7;
                        } else {
                            ImeAction.Companion companion6 = ImeAction.INSTANCE;
                            if (ImeAction.FlutterError(isEnabledMessage, ImeAction.Companion.Messages_gKt())) {
                                i = 3;
                            } else {
                                ImeAction.Companion companion7 = ImeAction.INSTANCE;
                                if (ImeAction.FlutterError(isEnabledMessage, ImeAction.Companion.ToggleMessage())) {
                                    i = 4;
                                } else {
                                    ImeAction.Companion companion8 = ImeAction.INSTANCE;
                                    if (!ImeAction.FlutterError(isEnabledMessage, ImeAction.Companion.ColorUtilsCompanion())) {
                                        throw new IllegalStateException("invalid ImeAction".toString());
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        editorInfo.imeOptions = i;
        PlatformImeOptions colorUtilsCompanion = imeOptions.getColorUtilsCompanion();
        if (colorUtilsCompanion != null && (isEnabledMessageCompanion = colorUtilsCompanion.getIsEnabledMessageCompanion()) != null) {
            editorInfo.privateImeOptions = isEnabledMessageCompanion;
        }
        int colorUtils = imeOptions.getColorUtils();
        KeyboardType.Companion companion9 = KeyboardType.INSTANCE;
        if (KeyboardType.FlutterError(colorUtils, KeyboardType.Companion.ToggleMessageCompanion())) {
            editorInfo.inputType = 1;
        } else {
            KeyboardType.Companion companion10 = KeyboardType.INSTANCE;
            if (KeyboardType.FlutterError(colorUtils, KeyboardType.Companion.ColorUtilsCompanion())) {
                editorInfo.inputType = 1;
                editorInfo.imeOptions |= Integer.MIN_VALUE;
            } else {
                KeyboardType.Companion companion11 = KeyboardType.INSTANCE;
                if (KeyboardType.FlutterError(colorUtils, KeyboardType.Companion.ColorUtils())) {
                    editorInfo.inputType = 2;
                } else {
                    KeyboardType.Companion companion12 = KeyboardType.INSTANCE;
                    if (KeyboardType.FlutterError(colorUtils, KeyboardType.Companion.WakelockPlusApiCompanion())) {
                        editorInfo.inputType = 3;
                    } else {
                        KeyboardType.Companion companion13 = KeyboardType.INSTANCE;
                        if (KeyboardType.FlutterError(colorUtils, KeyboardType.Companion.ToggleMessage())) {
                            editorInfo.inputType = 17;
                        } else {
                            KeyboardType.Companion companion14 = KeyboardType.INSTANCE;
                            if (KeyboardType.FlutterError(colorUtils, KeyboardType.Companion.IsEnabledMessageCompanion())) {
                                editorInfo.inputType = 33;
                            } else {
                                KeyboardType.Companion companion15 = KeyboardType.INSTANCE;
                                if (KeyboardType.FlutterError(colorUtils, KeyboardType.Companion.Messages_gKt())) {
                                    editorInfo.inputType = TsExtractor.TS_STREAM_TYPE_AC3;
                                } else {
                                    KeyboardType.Companion companion16 = KeyboardType.INSTANCE;
                                    if (KeyboardType.FlutterError(colorUtils, KeyboardType.Companion.FlutterError())) {
                                        editorInfo.inputType = 18;
                                    } else {
                                        KeyboardType.Companion companion17 = KeyboardType.INSTANCE;
                                        if (KeyboardType.FlutterError(colorUtils, KeyboardType.Companion.IsEnabledMessage())) {
                                            editorInfo.inputType = 8194;
                                        } else {
                                            throw new IllegalStateException("Invalid Keyboard Type".toString());
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        if (!imeOptions.getMessages_gKt() && (editorInfo.inputType & 1) == 1) {
            editorInfo.inputType |= 131072;
            int isEnabledMessage2 = imeOptions.getIsEnabledMessage();
            ImeAction.Companion companion18 = ImeAction.INSTANCE;
            if (ImeAction.FlutterError(isEnabledMessage2, ImeAction.Companion.FlutterError())) {
                editorInfo.imeOptions |= 1073741824;
            }
        }
        if ((editorInfo.inputType & 1) == 1) {
            int isEnabledMessageCompanion2 = imeOptions.getIsEnabledMessageCompanion();
            KeyboardCapitalization.Companion companion19 = KeyboardCapitalization.INSTANCE;
            if (KeyboardCapitalization.ColorUtilsCompanion(isEnabledMessageCompanion2, KeyboardCapitalization.Companion.FlutterError())) {
                editorInfo.inputType |= 4096;
            } else {
                KeyboardCapitalization.Companion companion20 = KeyboardCapitalization.INSTANCE;
                if (KeyboardCapitalization.ColorUtilsCompanion(isEnabledMessageCompanion2, KeyboardCapitalization.Companion.ColorUtils())) {
                    editorInfo.inputType |= 8192;
                } else {
                    KeyboardCapitalization.Companion companion21 = KeyboardCapitalization.INSTANCE;
                    if (KeyboardCapitalization.ColorUtilsCompanion(isEnabledMessageCompanion2, KeyboardCapitalization.Companion.ColorUtilsCompanion())) {
                        editorInfo.inputType |= 16384;
                    }
                }
            }
            if (imeOptions.getFlutterError()) {
                editorInfo.inputType |= 32768;
            }
        }
        editorInfo.initialSelStart = TextRange.Messages_gKt(textFieldValue.getIsEnabledMessage());
        editorInfo.initialSelEnd = TextRange.IsEnabledMessage(textFieldValue.getIsEnabledMessage());
        EditorInfoCompat.ColorUtils(editorInfo, textFieldValue.ColorUtilsCompanion.getColorUtils());
        editorInfo.imeOptions |= 33554432;
    }

    public static final Executor IsEnabledMessageCompanion(final Choreographer choreographer) {
        return new Executor() { // from class: androidx.compose.ui.text.input.TextInputServiceAndroid_androidKt$$ExternalSyntheticLambda1
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                choreographer.postFrameCallback(new Choreographer.FrameCallback() { // from class: androidx.compose.ui.text.input.TextInputServiceAndroid_androidKt$$ExternalSyntheticLambda0
                    @Override // android.view.Choreographer.FrameCallback
                    public final void doFrame(long j) {
                        runnable.run();
                    }
                });
            }
        };
    }

    public static final /* synthetic */ void IsEnabledMessageCompanion(EditorInfo editorInfo) {
        if (EmojiCompat.IsEnabledMessage()) {
            EmojiCompat.IsEnabledMessageCompanion().IsEnabledMessageCompanion(editorInfo);
        }
    }
}
