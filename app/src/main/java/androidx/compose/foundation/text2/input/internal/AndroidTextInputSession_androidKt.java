package androidx.compose.foundation.text2.input.internal;

import android.view.inputmethod.EditorInfo;
import androidx.compose.foundation.text2.input.TextFieldCharSequence;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.input.ImeAction;
import androidx.compose.ui.text.input.ImeOptions;
import androidx.compose.ui.text.input.KeyboardCapitalization;
import androidx.compose.ui.text.input.KeyboardType;
import androidx.core.view.inputmethod.EditorInfoCompat;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.TsExtractor;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a:\u0010\n\u001a\u00020\t*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005H\u0080@¢\u0006\u0004\b\n\u0010\u000b\u001a#\u0010\u000e\u001a\u00020\u0007*\u00020\f2\u0006\u0010\u0002\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u000e\u0010\u000f"}, d2 = {"Landroidx/compose/ui/platform/PlatformTextInputSession;", "Landroidx/compose/foundation/text2/input/internal/TransformedTextFieldState;", "p0", "Landroidx/compose/ui/text/input/ImeOptions;", "p1", "Lkotlin/Function1;", "Landroidx/compose/ui/text/input/ImeAction;", "", "p2", "", "ColorUtils", "(Landroidx/compose/ui/platform/PlatformTextInputSession;Landroidx/compose/foundation/text2/input/internal/TransformedTextFieldState;Landroidx/compose/ui/text/input/ImeOptions;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/view/inputmethod/EditorInfo;", "Landroidx/compose/foundation/text2/input/TextFieldCharSequence;", "ColorUtilsCompanion", "(Landroid/view/inputmethod/EditorInfo;Landroidx/compose/foundation/text2/input/TextFieldCharSequence;Landroidx/compose/ui/text/input/ImeOptions;)V"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AndroidTextInputSession_androidKt {
    static /* synthetic */ void IsEnabledMessage() {
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object ColorUtils(androidx.compose.ui.platform.PlatformTextInputSession r11, androidx.compose.foundation.text2.input.internal.TransformedTextFieldState r12, androidx.compose.ui.text.input.ImeOptions r13, kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.input.ImeAction, kotlin.Unit> r14, kotlin.coroutines.Continuation<?> r15) {
        /*
            boolean r0 = r15 instanceof androidx.compose.foundation.text2.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$1
            if (r0 == 0) goto L14
            r0 = r15
            androidx.compose.foundation.text2.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$1 r0 = (androidx.compose.foundation.text2.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$1) r0
            int r1 = r0.FlutterError
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r15 = r0.FlutterError
            int r15 = r15 + r2
            r0.FlutterError = r15
            goto L19
        L14:
            androidx.compose.foundation.text2.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$1 r0 = new androidx.compose.foundation.text2.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$1
            r0.<init>(r15)
        L19:
            java.lang.Object r15 = r0.ColorUtils
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.FlutterError
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 == r3) goto L2e
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L2e:
            kotlin.ResultKt.throwOnFailure(r15)
            goto L53
        L32:
            kotlin.ResultKt.throwOnFailure(r15)
            android.view.View r15 = r11.getColorUtils()
            androidx.compose.foundation.text2.input.internal.ComposeInputMethodManager r7 = androidx.compose.foundation.text2.input.internal.ComposeInputMethodManager_androidKt.ColorUtils(r15)
            androidx.compose.foundation.text2.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$2 r15 = new androidx.compose.foundation.text2.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$2
            r10 = 0
            r4 = r15
            r5 = r11
            r6 = r12
            r8 = r13
            r9 = r14
            r4.<init>(r5, r6, r7, r8, r9, r10)
            kotlin.jvm.functions.Function2 r15 = (kotlin.jvm.functions.Function2) r15
            r0.FlutterError = r3
            java.lang.Object r11 = kotlinx.coroutines.CoroutineScopeKt.IsEnabledMessageCompanion(r15, r0)
            if (r11 != r1) goto L53
            return r1
        L53:
            kotlin.KotlinNothingValueException r11 = new kotlin.KotlinNothingValueException
            r11.<init>()
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text2.input.internal.AndroidTextInputSession_androidKt.ColorUtils(androidx.compose.ui.platform.PlatformTextInputSession, androidx.compose.foundation.text2.input.internal.TransformedTextFieldState, androidx.compose.ui.text.input.ImeOptions, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final void ColorUtilsCompanion(EditorInfo editorInfo, TextFieldCharSequence textFieldCharSequence, ImeOptions imeOptions) {
        int i;
        int isEnabledMessage = imeOptions.getIsEnabledMessage();
        ImeAction.Companion companion = ImeAction.INSTANCE;
        int i2 = 3;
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
        int colorUtils = imeOptions.getColorUtils();
        KeyboardType.Companion companion9 = KeyboardType.INSTANCE;
        if (KeyboardType.FlutterError(colorUtils, KeyboardType.Companion.ToggleMessageCompanion())) {
            i2 = 1;
        } else {
            KeyboardType.Companion companion10 = KeyboardType.INSTANCE;
            if (KeyboardType.FlutterError(colorUtils, KeyboardType.Companion.ColorUtilsCompanion())) {
                editorInfo.imeOptions |= Integer.MIN_VALUE;
                i2 = 1;
            } else {
                KeyboardType.Companion companion11 = KeyboardType.INSTANCE;
                if (KeyboardType.FlutterError(colorUtils, KeyboardType.Companion.ColorUtils())) {
                    i2 = 2;
                } else {
                    KeyboardType.Companion companion12 = KeyboardType.INSTANCE;
                    if (!KeyboardType.FlutterError(colorUtils, KeyboardType.Companion.WakelockPlusApiCompanion())) {
                        KeyboardType.Companion companion13 = KeyboardType.INSTANCE;
                        if (KeyboardType.FlutterError(colorUtils, KeyboardType.Companion.ToggleMessage())) {
                            i2 = 17;
                        } else {
                            KeyboardType.Companion companion14 = KeyboardType.INSTANCE;
                            if (KeyboardType.FlutterError(colorUtils, KeyboardType.Companion.IsEnabledMessageCompanion())) {
                                i2 = 33;
                            } else {
                                KeyboardType.Companion companion15 = KeyboardType.INSTANCE;
                                if (KeyboardType.FlutterError(colorUtils, KeyboardType.Companion.Messages_gKt())) {
                                    i2 = TsExtractor.TS_STREAM_TYPE_AC3;
                                } else {
                                    KeyboardType.Companion companion16 = KeyboardType.INSTANCE;
                                    if (KeyboardType.FlutterError(colorUtils, KeyboardType.Companion.FlutterError())) {
                                        i2 = 18;
                                    } else {
                                        KeyboardType.Companion companion17 = KeyboardType.INSTANCE;
                                        if (!KeyboardType.FlutterError(colorUtils, KeyboardType.Companion.IsEnabledMessage())) {
                                            throw new IllegalStateException("Invalid Keyboard Type".toString());
                                        }
                                        i2 = 8194;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        editorInfo.inputType = i2;
        if (!imeOptions.getMessages_gKt() && (editorInfo.inputType & 1) == 1) {
            editorInfo.inputType |= 131072;
            int isEnabledMessage2 = imeOptions.getIsEnabledMessage();
            ImeAction.Companion companion18 = ImeAction.INSTANCE;
            if (ImeAction.FlutterError(isEnabledMessage2, ImeAction.Companion.FlutterError())) {
                editorInfo.imeOptions |= 1073741824;
            }
        }
        if ((editorInfo.inputType & 1) == 1) {
            int isEnabledMessageCompanion = imeOptions.getIsEnabledMessageCompanion();
            KeyboardCapitalization.Companion companion19 = KeyboardCapitalization.INSTANCE;
            if (KeyboardCapitalization.ColorUtilsCompanion(isEnabledMessageCompanion, KeyboardCapitalization.Companion.FlutterError())) {
                editorInfo.inputType |= 4096;
            } else {
                KeyboardCapitalization.Companion companion20 = KeyboardCapitalization.INSTANCE;
                if (KeyboardCapitalization.ColorUtilsCompanion(isEnabledMessageCompanion, KeyboardCapitalization.Companion.ColorUtils())) {
                    editorInfo.inputType |= 8192;
                } else {
                    KeyboardCapitalization.Companion companion21 = KeyboardCapitalization.INSTANCE;
                    if (KeyboardCapitalization.ColorUtilsCompanion(isEnabledMessageCompanion, KeyboardCapitalization.Companion.ColorUtilsCompanion())) {
                        editorInfo.inputType |= 16384;
                    }
                }
            }
            if (imeOptions.getFlutterError()) {
                editorInfo.inputType |= 32768;
            }
        }
        editorInfo.initialSelStart = TextRange.Messages_gKt(textFieldCharSequence.getColorUtilsCompanion());
        editorInfo.initialSelEnd = TextRange.IsEnabledMessage(textFieldCharSequence.getColorUtilsCompanion());
        EditorInfoCompat.ColorUtils(editorInfo, textFieldCharSequence);
        editorInfo.imeOptions |= 33554432;
    }
}
