package androidx.emoji2.viewsintegration;

import android.text.Editable;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.widget.TextView;
import androidx.emoji2.text.EmojiCompat;

/* JADX INFO: loaded from: classes2.dex */
final class EmojiInputConnection extends InputConnectionWrapper {
    private final TextView ColorUtils;
    private final EmojiCompatDeleteHelper FlutterError;

    EmojiInputConnection(TextView textView, InputConnection inputConnection, EditorInfo editorInfo) {
        this(textView, inputConnection, editorInfo, new EmojiCompatDeleteHelper());
    }

    private EmojiInputConnection(TextView textView, InputConnection inputConnection, EditorInfo editorInfo, EmojiCompatDeleteHelper emojiCompatDeleteHelper) {
        super(inputConnection, false);
        this.ColorUtils = textView;
        this.FlutterError = emojiCompatDeleteHelper;
        emojiCompatDeleteHelper.ColorUtilsCompanion(editorInfo);
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int i, int i2) {
        return this.FlutterError.ColorUtils(this, this.ColorUtils.getEditableText(), i, i2, false) || super.deleteSurroundingText(i, i2);
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(int i, int i2) {
        return this.FlutterError.ColorUtils(this, this.ColorUtils.getEditableText(), i, i2, true) || super.deleteSurroundingTextInCodePoints(i, i2);
    }

    public static class EmojiCompatDeleteHelper {
        public boolean ColorUtils(InputConnection inputConnection, Editable editable, int i, int i2, boolean z) {
            return EmojiCompat.IsEnabledMessage(inputConnection, editable, i, i2, z);
        }

        public void ColorUtilsCompanion(EditorInfo editorInfo) {
            if (EmojiCompat.IsEnabledMessage()) {
                EmojiCompat.IsEnabledMessageCompanion().IsEnabledMessageCompanion(editorInfo);
            }
        }
    }
}
