package androidx.compose.ui.text.input;

import android.R;
import android.os.Build;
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
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.input.ImeAction;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010!\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0016\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J)\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u00102\b\u0010\u0007\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001d\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010 \u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u001f2\u0006\u0010\u0005\u001a\u00020\u0010H\u0016¢\u0006\u0004\b \u0010!J\u001f\u0010\"\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\"\u0010#J\u001f\u0010$\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u0010H\u0016¢\u0006\u0004\b$\u0010#J\u000f\u0010%\u001a\u00020\u0006H\u0016¢\u0006\u0004\b%\u0010\u000fJ\u000f\u0010&\u001a\u00020\u0006H\u0002¢\u0006\u0004\b&\u0010\u000fJ\u000f\u0010'\u001a\u00020\u0006H\u0016¢\u0006\u0004\b'\u0010\u000fJ\u0017\u0010(\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u0010H\u0016¢\u0006\u0004\b(\u0010)J!\u0010,\u001a\u00020+2\b\u0010\u0003\u001a\u0004\u0018\u00010*2\u0006\u0010\u0005\u001a\u00020\u0010H\u0016¢\u0006\u0004\b,\u0010-J\u0011\u0010/\u001a\u0004\u0018\u00010.H\u0016¢\u0006\u0004\b/\u00100J\u0019\u00101\u001a\u0004\u0018\u00010\u001f2\u0006\u0010\u0003\u001a\u00020\u0010H\u0016¢\u0006\u0004\b1\u00102J\u001f\u00103\u001a\u00020\u001f2\u0006\u0010\u0003\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u0010H\u0016¢\u0006\u0004\b3\u00104J\u001f\u00105\u001a\u00020\u001f2\u0006\u0010\u0003\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u0010H\u0016¢\u0006\u0004\b5\u00104J\u0017\u00106\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0010H\u0016¢\u0006\u0004\b6\u0010\u0012J\u0017\u00107\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0010H\u0016¢\u0006\u0004\b7\u0010\u0012J#\u00109\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u0001082\b\u0010\u0005\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b9\u0010:J\u0017\u0010;\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b;\u0010<J\u0017\u0010=\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0010H\u0016¢\u0006\u0004\b=\u0010\u0012J\u0017\u0010?\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020>H\u0016¢\u0006\u0004\b?\u0010@J\u001f\u0010A\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u0010H\u0016¢\u0006\u0004\bA\u0010#J!\u0010B\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u001f2\u0006\u0010\u0005\u001a\u00020\u0010H\u0016¢\u0006\u0004\bB\u0010!J\u001f\u0010C\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u0010H\u0016¢\u0006\u0004\bC\u0010#R\u0011\u0010F\u001a\u00020\u00068\u0006¢\u0006\u0006\n\u0004\bD\u0010ER\u0016\u0010&\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0016\u0010\f\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010HR\u001a\u0010D\u001a\b\u0012\u0004\u0012\u00020\n0J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u0011\u0010I\u001a\u00020\u00048\u0006¢\u0006\u0006\n\u0004\bM\u0010NR\u0016\u0010M\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010ER\u0016\u0010O\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010ER\u0016\u0010Q\u001a\u00020\u00028\u0000@AX\u0080\f¢\u0006\u0006\n\u0004\b\f\u0010P"}, d2 = {"Landroidx/compose/ui/text/input/RecordingInputConnection;", "Landroid/view/inputmethod/InputConnection;", "Landroidx/compose/ui/text/input/TextFieldValue;", "p0", "Landroidx/compose/ui/text/input/InputEventCallback2;", "p1", "", "p2", "<init>", "(Landroidx/compose/ui/text/input/TextFieldValue;Landroidx/compose/ui/text/input/InputEventCallback2;Z)V", "Landroidx/compose/ui/text/input/EditCommand;", "", "FlutterError", "(Landroidx/compose/ui/text/input/EditCommand;)V", "beginBatchEdit", "()Z", "", "clearMetaKeyStates", "(I)Z", "closeConnection", "()V", "Landroid/view/inputmethod/CompletionInfo;", "commitCompletion", "(Landroid/view/inputmethod/CompletionInfo;)Z", "Landroid/view/inputmethod/InputContentInfo;", "Landroid/os/Bundle;", "commitContent", "(Landroid/view/inputmethod/InputContentInfo;ILandroid/os/Bundle;)Z", "Landroid/view/inputmethod/CorrectionInfo;", "commitCorrection", "(Landroid/view/inputmethod/CorrectionInfo;)Z", "", "commitText", "(Ljava/lang/CharSequence;I)Z", "deleteSurroundingText", "(II)Z", "deleteSurroundingTextInCodePoints", "endBatchEdit", "IsEnabledMessage", "finishComposingText", "getCursorCapsMode", "(I)I", "Landroid/view/inputmethod/ExtractedTextRequest;", "Landroid/view/inputmethod/ExtractedText;", "getExtractedText", "(Landroid/view/inputmethod/ExtractedTextRequest;I)Landroid/view/inputmethod/ExtractedText;", "Landroid/os/Handler;", "getHandler", "()Landroid/os/Handler;", "getSelectedText", "(I)Ljava/lang/CharSequence;", "getTextAfterCursor", "(II)Ljava/lang/CharSequence;", "getTextBeforeCursor", "performContextMenuAction", "performEditorAction", "", "performPrivateCommand", "(Ljava/lang/String;Landroid/os/Bundle;)Z", "reportFullscreenMode", "(Z)Z", "requestCursorUpdates", "Landroid/view/KeyEvent;", "sendKeyEvent", "(Landroid/view/KeyEvent;)Z", "setComposingRegion", "setComposingText", "setSelection", "ColorUtils", "Z", "ColorUtilsCompanion", "ToggleMessageCompanion", "I", "IsEnabledMessageCompanion", "", "Messages_gKt", "Ljava/util/List;", "ToggleMessage", "Landroidx/compose/ui/text/input/InputEventCallback2;", "WakelockPlusApi", "Landroidx/compose/ui/text/input/TextFieldValue;", "WakelockPlusApiCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class RecordingInputConnection implements InputConnection {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final boolean ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    TextFieldValue WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    boolean ToggleMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    int FlutterError;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final InputEventCallback2 IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private int IsEnabledMessage;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final List<EditCommand> ColorUtils = new ArrayList();

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    boolean WakelockPlusApi = true;

    @Override // android.view.inputmethod.InputConnection
    public final Handler getHandler() {
        return null;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean reportFullscreenMode(boolean p0) {
        return false;
    }

    public RecordingInputConnection(TextFieldValue textFieldValue, InputEventCallback2 inputEventCallback2, boolean z) {
        this.IsEnabledMessageCompanion = inputEventCallback2;
        this.ColorUtilsCompanion = z;
        this.WakelockPlusApiCompanion = textFieldValue;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean endBatchEdit() {
        return IsEnabledMessage();
    }

    private final boolean IsEnabledMessage() {
        int i = this.IsEnabledMessage - 1;
        this.IsEnabledMessage = i;
        if (i == 0 && (!this.ColorUtils.isEmpty())) {
            this.IsEnabledMessageCompanion.ColorUtils(CollectionsKt.toMutableList((Collection) this.ColorUtils));
            this.ColorUtils.clear();
        }
        return this.IsEnabledMessage > 0;
    }

    @Override // android.view.inputmethod.InputConnection
    public final void closeConnection() {
        this.ColorUtils.clear();
        this.IsEnabledMessage = 0;
        this.WakelockPlusApi = false;
        this.IsEnabledMessageCompanion.ColorUtilsCompanion(this);
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitText(CharSequence p0, int p1) {
        boolean z = this.WakelockPlusApi;
        if (z) {
            FlutterError(new CommitTextCommand(String.valueOf(p0), p1));
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingRegion(int p0, int p1) {
        boolean z = this.WakelockPlusApi;
        if (z) {
            FlutterError(new SetComposingRegionCommand(p0, p1));
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingText(CharSequence p0, int p1) {
        boolean z = this.WakelockPlusApi;
        if (z) {
            FlutterError(new SetComposingTextCommand(String.valueOf(p0), p1));
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(int p0, int p1) {
        boolean z = this.WakelockPlusApi;
        if (!z) {
            return z;
        }
        FlutterError(new DeleteSurroundingTextInCodePointsCommand(p0, p1));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int p0, int p1) {
        boolean z = this.WakelockPlusApi;
        if (!z) {
            return z;
        }
        FlutterError(new DeleteSurroundingTextCommand(p0, p1));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setSelection(int p0, int p1) {
        boolean z = this.WakelockPlusApi;
        if (!z) {
            return z;
        }
        FlutterError(new SetSelectionCommand(p0, p1));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean finishComposingText() {
        boolean z = this.WakelockPlusApi;
        if (!z) {
            return z;
        }
        FlutterError(new FinishComposingTextCommand());
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean sendKeyEvent(KeyEvent p0) {
        boolean z = this.WakelockPlusApi;
        if (!z) {
            return z;
        }
        this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(p0);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextBeforeCursor(int p0, int p1) {
        return TextFieldValueKt.IsEnabledMessageCompanion(this.WakelockPlusApiCompanion, p0).toString();
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextAfterCursor(int p0, int p1) {
        return TextFieldValueKt.ColorUtils(this.WakelockPlusApiCompanion, p0).toString();
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getSelectedText(int p0) {
        if (TextRange.ColorUtils(this.WakelockPlusApiCompanion.getIsEnabledMessage())) {
            return null;
        }
        return TextFieldValueKt.FlutterError(this.WakelockPlusApiCompanion).toString();
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean requestCursorUpdates(int p0) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5 = this.WakelockPlusApi;
        if (!z5) {
            return z5;
        }
        boolean z6 = false;
        boolean z7 = (p0 & 1) != 0;
        boolean z8 = (p0 & 2) != 0;
        if (Build.VERSION.SDK_INT >= 33) {
            boolean z9 = (p0 & 16) != 0;
            boolean z10 = (p0 & 8) != 0;
            boolean z11 = (p0 & 4) != 0;
            if (Build.VERSION.SDK_INT >= 34 && (p0 & 32) != 0) {
                z6 = true;
            }
            if (z9 || z10 || z11 || z6) {
                z2 = z6;
                z4 = z10;
                z = z11;
                z3 = z9;
            } else if (Build.VERSION.SDK_INT >= 34) {
                z3 = true;
                z4 = true;
                z = true;
                z2 = true;
            } else {
                z2 = z6;
                z3 = true;
                z4 = true;
                z = true;
            }
        } else {
            z = false;
            z2 = false;
            z3 = true;
            z4 = true;
        }
        this.IsEnabledMessageCompanion.IsEnabledMessage(z7, z8, z3, z4, z, z2);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final ExtractedText getExtractedText(ExtractedTextRequest p0, int p1) {
        boolean z = (p1 & 1) != 0;
        this.ToggleMessage = z;
        if (z) {
            this.FlutterError = p0 != null ? p0.token : 0;
        }
        return InputState_androidKt.ColorUtils(this.WakelockPlusApiCompanion);
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performEditorAction(int p0) {
        int iFlutterError;
        boolean z = this.WakelockPlusApi;
        if (!z) {
            return z;
        }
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
        this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(iFlutterError);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final int getCursorCapsMode(int p0) {
        return TextUtils.getCapsMode(this.WakelockPlusApiCompanion.ColorUtilsCompanion.getColorUtils(), TextRange.ToggleMessageCompanion(this.WakelockPlusApiCompanion.getIsEnabledMessage()), p0);
    }

    private final void FlutterError(EditCommand p0) {
        this.IsEnabledMessage++;
        try {
            this.ColorUtils.add(p0);
        } finally {
            IsEnabledMessage();
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean beginBatchEdit() {
        boolean z = this.WakelockPlusApi;
        if (!z) {
            return z;
        }
        this.IsEnabledMessage++;
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performContextMenuAction(int p0) {
        boolean z = this.WakelockPlusApi;
        if (!z) {
            return z;
        }
        switch (p0) {
            case R.id.selectAll:
                FlutterError(new SetSelectionCommand(0, this.WakelockPlusApiCompanion.ColorUtilsCompanion.getColorUtils().length()));
                break;
            case R.id.cut:
                sendKeyEvent(new KeyEvent(0, 277));
                sendKeyEvent(new KeyEvent(1, 277));
                break;
            case R.id.copy:
                sendKeyEvent(new KeyEvent(0, 278));
                sendKeyEvent(new KeyEvent(1, 278));
                break;
            case R.id.paste:
                sendKeyEvent(new KeyEvent(0, 279));
                sendKeyEvent(new KeyEvent(1, 279));
                break;
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performPrivateCommand(String p0, Bundle p1) {
        boolean z = this.WakelockPlusApi;
        if (z) {
            return true;
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCorrection(CorrectionInfo p0) {
        boolean z = this.WakelockPlusApi;
        return z ? this.ColorUtilsCompanion : z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo p0, int p1, Bundle p2) {
        boolean z = this.WakelockPlusApi;
        if (z) {
            return false;
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCompletion(CompletionInfo p0) {
        boolean z = this.WakelockPlusApi;
        if (z) {
            return false;
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean clearMetaKeyStates(int p0) {
        boolean z = this.WakelockPlusApi;
        if (z) {
            return false;
        }
        return z;
    }
}
