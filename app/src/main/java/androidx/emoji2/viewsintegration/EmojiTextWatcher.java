package androidx.emoji2.viewsintegration;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextWatcher;
import android.widget.EditText;
import androidx.emoji2.text.EmojiCompat;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
final class EmojiTextWatcher implements TextWatcher {
    EmojiCompat.InitCallback ColorUtils;
    final EditText ColorUtilsCompanion;
    private final boolean ToggleMessageCompanion;
    int FlutterError = Integer.MAX_VALUE;
    int IsEnabledMessageCompanion = 0;
    boolean IsEnabledMessage = true;

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    EmojiTextWatcher(EditText editText, boolean z) {
        this.ColorUtilsCompanion = editText;
        this.ToggleMessageCompanion = z;
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        if (this.ColorUtilsCompanion.isInEditMode() || !this.IsEnabledMessage) {
            return;
        }
        if ((this.ToggleMessageCompanion || EmojiCompat.IsEnabledMessage()) && i2 <= i3 && (charSequence instanceof Spannable)) {
            int iColorUtils = EmojiCompat.IsEnabledMessageCompanion().ColorUtils();
            if (iColorUtils != 0) {
                if (iColorUtils == 1) {
                    EmojiCompat.IsEnabledMessageCompanion().IsEnabledMessageCompanion((Spannable) charSequence, i, i + i3, this.FlutterError, this.IsEnabledMessageCompanion);
                    return;
                } else if (iColorUtils != 3) {
                    return;
                }
            }
            EmojiCompat emojiCompatIsEnabledMessageCompanion = EmojiCompat.IsEnabledMessageCompanion();
            if (this.ColorUtils == null) {
                this.ColorUtils = new InitCallbackImpl(this.ColorUtilsCompanion);
            }
            emojiCompatIsEnabledMessageCompanion.ColorUtils(this.ColorUtils);
        }
    }

    static class InitCallbackImpl extends EmojiCompat.InitCallback {
        private final Reference<EditText> IsEnabledMessageCompanion;

        InitCallbackImpl(EditText editText) {
            this.IsEnabledMessageCompanion = new WeakReference(editText);
        }

        @Override // androidx.emoji2.text.EmojiCompat.InitCallback
        public void onInitialized() {
            super.onInitialized();
            EmojiTextWatcher.ColorUtilsCompanion(this.IsEnabledMessageCompanion.get(), 1);
        }
    }

    static void ColorUtilsCompanion(EditText editText, int i) {
        if (i == 1 && editText != null && editText.isAttachedToWindow()) {
            Editable editableText = editText.getEditableText();
            int selectionStart = Selection.getSelectionStart(editableText);
            int selectionEnd = Selection.getSelectionEnd(editableText);
            EmojiCompat.IsEnabledMessageCompanion().ColorUtilsCompanion(editableText);
            EmojiInputFilter.FlutterError(editableText, selectionStart, selectionEnd);
        }
    }
}
