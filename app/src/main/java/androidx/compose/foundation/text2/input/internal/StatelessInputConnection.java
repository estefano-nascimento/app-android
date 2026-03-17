package androidx.compose.foundation.text2.input.internal;

import android.R;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.inputmethod.CompletionInfo;
import android.view.inputmethod.CorrectionInfo;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.ExtractedTextRequest;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputContentInfo;
import androidx.compose.foundation.text2.input.TextFieldCharSequence;
import androidx.compose.foundation.text2.input.TextFieldCharSequenceKt;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.input.ImeAction;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J(\u0010\n\u001a\u00020\b2\u0017\u0010\u0003\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0015\u001a\u00020\f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J)\u0010\u001b\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u000f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001e\u001a\u00020\f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ!\u0010!\u001a\u00020\f2\b\u0010\u0003\u001a\u0004\u0018\u00010 2\u0006\u0010\u0018\u001a\u00020\u000fH\u0016¢\u0006\u0004\b!\u0010\"J\u001f\u0010#\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u000fH\u0016¢\u0006\u0004\b#\u0010$J\u001f\u0010%\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u000fH\u0016¢\u0006\u0004\b%\u0010$J\u000f\u0010&\u001a\u00020\fH\u0016¢\u0006\u0004\b&\u0010\u000eJ\u000f\u0010'\u001a\u00020\fH\u0002¢\u0006\u0004\b'\u0010\u000eJ\u000f\u0010(\u001a\u00020\fH\u0016¢\u0006\u0004\b(\u0010\u000eJ\u0017\u0010)\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u000fH\u0016¢\u0006\u0004\b)\u0010*J!\u0010-\u001a\u00020,2\b\u0010\u0003\u001a\u0004\u0018\u00010+2\u0006\u0010\u0018\u001a\u00020\u000fH\u0016¢\u0006\u0004\b-\u0010.J\u0011\u00100\u001a\u0004\u0018\u00010/H\u0016¢\u0006\u0004\b0\u00101J\u0019\u00102\u001a\u0004\u0018\u00010 2\u0006\u0010\u0003\u001a\u00020\u000fH\u0016¢\u0006\u0004\b2\u00103J\u001f\u00104\u001a\u00020 2\u0006\u0010\u0003\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u000fH\u0016¢\u0006\u0004\b4\u00105J\u001f\u00106\u001a\u00020 2\u0006\u0010\u0003\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u000fH\u0016¢\u0006\u0004\b6\u00105J\u0017\u00107\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u000fH\u0016¢\u0006\u0004\b7\u0010\u0011J\u0017\u00108\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u000fH\u0016¢\u0006\u0004\b8\u0010\u0011J#\u0010:\u001a\u00020\f2\b\u0010\u0003\u001a\u0004\u0018\u0001092\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b:\u0010;J\u0017\u0010<\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\fH\u0016¢\u0006\u0004\b<\u0010=J\u0017\u0010>\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u000fH\u0016¢\u0006\u0004\b>\u0010\u0011J\u0017\u0010@\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020?H\u0016¢\u0006\u0004\b@\u0010AJ\u001f\u0010B\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u000fH\u0016¢\u0006\u0004\bB\u0010$J!\u0010C\u001a\u00020\f2\b\u0010\u0003\u001a\u0004\u0018\u00010 2\u0006\u0010\u0018\u001a\u00020\u000fH\u0016¢\u0006\u0004\bC\u0010\"J\u001f\u0010D\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u000fH\u0016¢\u0006\u0004\bD\u0010$R\u0016\u0010G\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR+\u0010I\u001a\u0019\u0012\u0015\u0012\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\t0H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u0014\u0010'\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010K"}, d2 = {"Landroidx/compose/foundation/text2/input/internal/StatelessInputConnection;", "Landroid/view/inputmethod/InputConnection;", "Landroidx/compose/foundation/text2/input/internal/TextInputSession;", "p0", "<init>", "(Landroidx/compose/foundation/text2/input/internal/TextInputSession;)V", "Lkotlin/Function1;", "Landroidx/compose/foundation/text2/input/internal/EditingBuffer;", "", "Lkotlin/ExtensionFunctionType;", "ColorUtilsCompanion", "(Lkotlin/jvm/functions/Function1;)V", "", "beginBatchEdit", "()Z", "", "clearMetaKeyStates", "(I)Z", "closeConnection", "()V", "Landroid/view/inputmethod/CompletionInfo;", "commitCompletion", "(Landroid/view/inputmethod/CompletionInfo;)Z", "Landroid/view/inputmethod/InputContentInfo;", "p1", "Landroid/os/Bundle;", "p2", "commitContent", "(Landroid/view/inputmethod/InputContentInfo;ILandroid/os/Bundle;)Z", "Landroid/view/inputmethod/CorrectionInfo;", "commitCorrection", "(Landroid/view/inputmethod/CorrectionInfo;)Z", "", "commitText", "(Ljava/lang/CharSequence;I)Z", "deleteSurroundingText", "(II)Z", "deleteSurroundingTextInCodePoints", "endBatchEdit", "IsEnabledMessageCompanion", "finishComposingText", "getCursorCapsMode", "(I)I", "Landroid/view/inputmethod/ExtractedTextRequest;", "Landroid/view/inputmethod/ExtractedText;", "getExtractedText", "(Landroid/view/inputmethod/ExtractedTextRequest;I)Landroid/view/inputmethod/ExtractedText;", "Landroid/os/Handler;", "getHandler", "()Landroid/os/Handler;", "getSelectedText", "(I)Ljava/lang/CharSequence;", "getTextAfterCursor", "(II)Ljava/lang/CharSequence;", "getTextBeforeCursor", "performContextMenuAction", "performEditorAction", "", "performPrivateCommand", "(Ljava/lang/String;Landroid/os/Bundle;)Z", "reportFullscreenMode", "(Z)Z", "requestCursorUpdates", "Landroid/view/KeyEvent;", "sendKeyEvent", "(Landroid/view/KeyEvent;)Z", "setComposingRegion", "setComposingText", "setSelection", "ColorUtils", "I", "IsEnabledMessage", "Landroidx/compose/runtime/collection/MutableVector;", "FlutterError", "Landroidx/compose/runtime/collection/MutableVector;", "Landroidx/compose/foundation/text2/input/internal/TextInputSession;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class StatelessInputConnection implements InputConnection {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private int IsEnabledMessage;
    private final MutableVector<Function1<EditingBuffer, Unit>> FlutterError = new MutableVector<>(new Function1[16]);
    private final TextInputSession IsEnabledMessageCompanion;

    @Override // android.view.inputmethod.InputConnection
    public final boolean clearMetaKeyStates(int p0) {
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo p0, int p1, Bundle p2) {
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCorrection(CorrectionInfo p0) {
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final Handler getHandler() {
        return null;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performPrivateCommand(String p0, Bundle p1) {
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean reportFullscreenMode(boolean p0) {
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean requestCursorUpdates(int p0) {
        return false;
    }

    public StatelessInputConnection(TextInputSession textInputSession) {
        this.IsEnabledMessageCompanion = textInputSession;
    }

    public static final /* synthetic */ TextFieldCharSequence FlutterError(StatelessInputConnection statelessInputConnection) {
        return statelessInputConnection.IsEnabledMessageCompanion.IsEnabledMessage();
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean endBatchEdit() {
        return IsEnabledMessageCompanion();
    }

    @Override // android.view.inputmethod.InputConnection
    public final void closeConnection() {
        this.FlutterError.FlutterError();
        this.IsEnabledMessage = 0;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitText(final CharSequence p0, final int p1) {
        ColorUtilsCompanion(new Function1<EditingBuffer, Unit>() { // from class: androidx.compose.foundation.text2.input.internal.StatelessInputConnection.commitText.1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(EditingBuffer editingBuffer) {
                FlutterError(editingBuffer);
                return Unit.INSTANCE;
            }

            public final void FlutterError(EditingBuffer editingBuffer) {
                EditCommandKt.IsEnabledMessage(editingBuffer, String.valueOf(p0), p1);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        });
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingRegion(final int p0, final int p1) {
        ColorUtilsCompanion(new Function1<EditingBuffer, Unit>() { // from class: androidx.compose.foundation.text2.input.internal.StatelessInputConnection.setComposingRegion.1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(EditingBuffer editingBuffer) {
                ColorUtilsCompanion(editingBuffer);
                return Unit.INSTANCE;
            }

            public final void ColorUtilsCompanion(EditingBuffer editingBuffer) {
                EditCommandKt.IsEnabledMessageCompanion(editingBuffer, p0, p1);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        });
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingText(final CharSequence p0, final int p1) {
        ColorUtilsCompanion(new Function1<EditingBuffer, Unit>() { // from class: androidx.compose.foundation.text2.input.internal.StatelessInputConnection.setComposingText.1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(EditingBuffer editingBuffer) {
                ColorUtils(editingBuffer);
                return Unit.INSTANCE;
            }

            public final void ColorUtils(EditingBuffer editingBuffer) {
                EditCommandKt.ColorUtils(editingBuffer, String.valueOf(p0), p1);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        });
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(final int p0, final int p1) {
        ColorUtilsCompanion(new Function1<EditingBuffer, Unit>() { // from class: androidx.compose.foundation.text2.input.internal.StatelessInputConnection.deleteSurroundingTextInCodePoints.1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(EditingBuffer editingBuffer) {
                ColorUtils(editingBuffer);
                return Unit.INSTANCE;
            }

            public final void ColorUtils(EditingBuffer editingBuffer) {
                EditCommandKt.ColorUtilsCompanion(editingBuffer, p0, p1);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        });
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(final int p0, final int p1) {
        ColorUtilsCompanion(new Function1<EditingBuffer, Unit>() { // from class: androidx.compose.foundation.text2.input.internal.StatelessInputConnection.deleteSurroundingText.1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(EditingBuffer editingBuffer) {
                IsEnabledMessageCompanion(editingBuffer);
                return Unit.INSTANCE;
            }

            public final void IsEnabledMessageCompanion(EditingBuffer editingBuffer) {
                EditCommandKt.IsEnabledMessage(editingBuffer, p0, p1);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        });
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setSelection(final int p0, final int p1) {
        ColorUtilsCompanion(new Function1<EditingBuffer, Unit>() { // from class: androidx.compose.foundation.text2.input.internal.StatelessInputConnection.setSelection.1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(EditingBuffer editingBuffer) {
                IsEnabledMessageCompanion(editingBuffer);
                return Unit.INSTANCE;
            }

            public final void IsEnabledMessageCompanion(EditingBuffer editingBuffer) {
                editingBuffer.ColorUtilsCompanion(p0, p1);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        });
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean finishComposingText() {
        ColorUtilsCompanion(new Function1<EditingBuffer, Unit>() { // from class: androidx.compose.foundation.text2.input.internal.StatelessInputConnection.finishComposingText.1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(EditingBuffer editingBuffer) {
                ColorUtils(editingBuffer);
                return Unit.INSTANCE;
            }

            public final void ColorUtils(EditingBuffer editingBuffer) {
                EditCommandKt.IsEnabledMessage(editingBuffer);
            }
        });
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean sendKeyEvent(KeyEvent p0) {
        this.IsEnabledMessageCompanion.IsEnabledMessage(p0);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextBeforeCursor(int p0, int p1) {
        return TextFieldCharSequenceKt.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion.IsEnabledMessage(), p0).toString();
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextAfterCursor(int p0, int p1) {
        return TextFieldCharSequenceKt.FlutterError(this.IsEnabledMessageCompanion.IsEnabledMessage(), p0).toString();
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getSelectedText(int p0) {
        if (TextRange.ColorUtils(this.IsEnabledMessageCompanion.IsEnabledMessage().getColorUtilsCompanion())) {
            return null;
        }
        return TextFieldCharSequenceKt.ColorUtilsCompanion(this.IsEnabledMessageCompanion.IsEnabledMessage()).toString();
    }

    @Override // android.view.inputmethod.InputConnection
    public final ExtractedText getExtractedText(ExtractedTextRequest p0, int p1) {
        return StatelessInputConnection_androidKt.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion.IsEnabledMessage());
    }

    @Override // android.view.inputmethod.InputConnection
    public final int getCursorCapsMode(int p0) {
        return TextUtils.getCapsMode(this.IsEnabledMessageCompanion.IsEnabledMessage(), TextRange.ToggleMessageCompanion(this.IsEnabledMessageCompanion.IsEnabledMessage().getColorUtilsCompanion()), p0);
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performEditorAction(int p0) {
        int iFlutterError;
        if (p0 == 0) {
            ImeAction.Companion companion = ImeAction.INSTANCE;
            iFlutterError = ImeAction.Companion.FlutterError();
        } else {
            switch (p0) {
                case 2:
                    ImeAction.Companion companion2 = ImeAction.INSTANCE;
                    iFlutterError = ImeAction.Companion.IsEnabledMessageCompanion();
                    break;
                case 3:
                    ImeAction.Companion companion3 = ImeAction.INSTANCE;
                    iFlutterError = ImeAction.Companion.Messages_gKt();
                    break;
                case 4:
                    ImeAction.Companion companion4 = ImeAction.INSTANCE;
                    iFlutterError = ImeAction.Companion.ToggleMessage();
                    break;
                case 5:
                    ImeAction.Companion companion5 = ImeAction.INSTANCE;
                    iFlutterError = ImeAction.Companion.IsEnabledMessage();
                    break;
                case 6:
                    ImeAction.Companion companion6 = ImeAction.INSTANCE;
                    iFlutterError = ImeAction.Companion.ColorUtilsCompanion();
                    break;
                case 7:
                    ImeAction.Companion companion7 = ImeAction.INSTANCE;
                    iFlutterError = ImeAction.Companion.WakelockPlusApiCompanion();
                    break;
                default:
                    ImeAction.Companion companion8 = ImeAction.INSTANCE;
                    iFlutterError = ImeAction.Companion.FlutterError();
                    break;
            }
        }
        this.IsEnabledMessageCompanion.ColorUtilsCompanion(iFlutterError);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCompletion(CompletionInfo p0) {
        if (p0 == null) {
            return false;
        }
        p0.getText();
        return false;
    }

    private final void ColorUtilsCompanion(Function1<? super EditingBuffer, Unit> p0) {
        this.IsEnabledMessage++;
        try {
            this.FlutterError.FlutterError(p0);
        } finally {
            IsEnabledMessageCompanion();
        }
    }

    private final boolean IsEnabledMessageCompanion() {
        int i = this.IsEnabledMessage - 1;
        this.IsEnabledMessage = i;
        if (i == 0 && this.FlutterError.ColorUtils != 0) {
            this.IsEnabledMessageCompanion.FlutterError(new Function1<EditingBuffer, Unit>() { // from class: androidx.compose.foundation.text2.input.internal.StatelessInputConnection$endBatchEditInternal$1
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Unit invoke(EditingBuffer editingBuffer) {
                    IsEnabledMessageCompanion(editingBuffer);
                    return Unit.INSTANCE;
                }

                public final void IsEnabledMessageCompanion(EditingBuffer editingBuffer) {
                    MutableVector mutableVector = this.IsEnabledMessageCompanion.FlutterError;
                    int i2 = mutableVector.ColorUtils;
                    if (i2 > 0) {
                        Object[] objArr = mutableVector.IsEnabledMessage;
                        int i3 = 0;
                        do {
                            ((Function1) objArr[i3]).invoke(editingBuffer);
                            i3++;
                        } while (i3 < i2);
                    }
                }

                {
                    super(1);
                }
            });
            this.FlutterError.FlutterError();
        }
        return this.IsEnabledMessage > 0;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean beginBatchEdit() {
        this.IsEnabledMessage++;
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.view.inputmethod.InputConnection
    public final boolean performContextMenuAction(int p0) {
        switch (p0) {
            case R.id.selectAll:
                ColorUtilsCompanion(new Function1<EditingBuffer, Unit>() { // from class: androidx.compose.foundation.text2.input.internal.StatelessInputConnection.performContextMenuAction.1
                    @Override // kotlin.jvm.functions.Function1
                    public final /* synthetic */ Unit invoke(EditingBuffer editingBuffer) {
                        ColorUtils(editingBuffer);
                        return Unit.INSTANCE;
                    }

                    public final void ColorUtils(EditingBuffer editingBuffer) {
                        editingBuffer.ColorUtilsCompanion(0, StatelessInputConnection.FlutterError(StatelessInputConnection.this).length());
                    }

                    {
                        super(1);
                    }
                });
                return false;
            case R.id.cut:
                sendKeyEvent(new KeyEvent(0, 277));
                sendKeyEvent(new KeyEvent(1, 277));
                return false;
            case R.id.copy:
                sendKeyEvent(new KeyEvent(0, 278));
                sendKeyEvent(new KeyEvent(1, 278));
                return false;
            case R.id.paste:
                sendKeyEvent(new KeyEvent(0, 279));
                sendKeyEvent(new KeyEvent(1, 279));
                return false;
            default:
                return false;
        }
    }
}
