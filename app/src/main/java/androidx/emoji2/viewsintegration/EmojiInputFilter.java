package androidx.emoji2.viewsintegration;

import android.text.InputFilter;
import android.text.Selection;
import android.text.Spannable;
import android.text.Spanned;
import android.widget.TextView;
import androidx.emoji2.text.EmojiCompat;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
final class EmojiInputFilter implements InputFilter {
    private final TextView ColorUtilsCompanion;
    private EmojiCompat.InitCallback IsEnabledMessage;

    EmojiInputFilter(TextView textView) {
        this.ColorUtilsCompanion = textView;
    }

    @Override // android.text.InputFilter
    public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        if (this.ColorUtilsCompanion.isInEditMode()) {
            return charSequence;
        }
        int iColorUtils = EmojiCompat.IsEnabledMessageCompanion().ColorUtils();
        if (iColorUtils != 0) {
            if (iColorUtils == 1) {
                if ((i4 == 0 && i3 == 0 && spanned.length() == 0 && charSequence == this.ColorUtilsCompanion.getText()) || charSequence == null) {
                    return charSequence;
                }
                if (i != 0 || i2 != charSequence.length()) {
                    charSequence = charSequence.subSequence(i, i2);
                }
                return EmojiCompat.IsEnabledMessageCompanion().IsEnabledMessage(charSequence, 0, charSequence.length());
            }
            if (iColorUtils != 3) {
                return charSequence;
            }
        }
        EmojiCompat emojiCompatIsEnabledMessageCompanion = EmojiCompat.IsEnabledMessageCompanion();
        if (this.IsEnabledMessage == null) {
            this.IsEnabledMessage = new InitCallbackImpl(this.ColorUtilsCompanion, this);
        }
        emojiCompatIsEnabledMessageCompanion.ColorUtils(this.IsEnabledMessage);
        return charSequence;
    }

    static class InitCallbackImpl extends EmojiCompat.InitCallback {
        private final Reference<EmojiInputFilter> ColorUtils;
        private final Reference<TextView> IsEnabledMessageCompanion;

        InitCallbackImpl(TextView textView, EmojiInputFilter emojiInputFilter) {
            this.IsEnabledMessageCompanion = new WeakReference(textView);
            this.ColorUtils = new WeakReference(emojiInputFilter);
        }

        @Override // androidx.emoji2.text.EmojiCompat.InitCallback
        public void onInitialized() {
            InputFilter[] filters;
            CharSequence text;
            CharSequence charSequenceColorUtilsCompanion;
            super.onInitialized();
            TextView textView = this.IsEnabledMessageCompanion.get();
            EmojiInputFilter emojiInputFilter = this.ColorUtils.get();
            if (emojiInputFilter == null || textView == null || (filters = textView.getFilters()) == null) {
                return;
            }
            for (InputFilter inputFilter : filters) {
                if (inputFilter == emojiInputFilter) {
                    if (!textView.isAttachedToWindow() || text == (charSequenceColorUtilsCompanion = EmojiCompat.IsEnabledMessageCompanion().ColorUtilsCompanion((text = textView.getText())))) {
                        return;
                    }
                    int selectionStart = Selection.getSelectionStart(charSequenceColorUtilsCompanion);
                    int selectionEnd = Selection.getSelectionEnd(charSequenceColorUtilsCompanion);
                    textView.setText(charSequenceColorUtilsCompanion);
                    if (charSequenceColorUtilsCompanion instanceof Spannable) {
                        EmojiInputFilter.FlutterError((Spannable) charSequenceColorUtilsCompanion, selectionStart, selectionEnd);
                        return;
                    }
                    return;
                }
            }
        }
    }

    static void FlutterError(Spannable spannable, int i, int i2) {
        if (i >= 0 && i2 >= 0) {
            Selection.setSelection(spannable, i, i2);
        } else if (i >= 0) {
            Selection.setSelection(spannable, i);
        } else if (i2 >= 0) {
            Selection.setSelection(spannable, i2);
        }
    }
}
