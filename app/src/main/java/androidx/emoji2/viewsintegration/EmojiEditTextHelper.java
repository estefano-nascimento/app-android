package androidx.emoji2.viewsintegration;

import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import androidx.core.util.Preconditions;
import androidx.emoji2.text.EmojiCompat;

/* JADX INFO: loaded from: classes2.dex */
public final class EmojiEditTextHelper {
    public final HelperInternal ColorUtils;
    public int FlutterError;
    public int IsEnabledMessageCompanion;

    public EmojiEditTextHelper(EditText editText) {
        this(editText, true);
    }

    public EmojiEditTextHelper(EditText editText, boolean z) {
        this.FlutterError = Integer.MAX_VALUE;
        this.IsEnabledMessageCompanion = 0;
        Preconditions.IsEnabledMessageCompanion(editText, "editText cannot be null");
        this.ColorUtils = new HelperInternal19(editText, z);
    }

    public static class HelperInternal {
        public boolean ColorUtils() {
            return false;
        }

        public InputConnection ColorUtilsCompanion(InputConnection inputConnection, EditorInfo editorInfo) {
            return inputConnection;
        }

        public void ColorUtilsCompanion(boolean z) {
        }

        public void FlutterError(int i) {
        }

        public void IsEnabledMessage(int i) {
        }

        public KeyListener IsEnabledMessageCompanion(KeyListener keyListener) {
            return keyListener;
        }

        HelperInternal() {
        }
    }

    static class HelperInternal19 extends HelperInternal {
        private final EditText ColorUtils;
        private final EmojiTextWatcher IsEnabledMessage;

        HelperInternal19(EditText editText, boolean z) {
            this.ColorUtils = editText;
            EmojiTextWatcher emojiTextWatcher = new EmojiTextWatcher(editText, z);
            this.IsEnabledMessage = emojiTextWatcher;
            editText.addTextChangedListener(emojiTextWatcher);
            editText.setEditableFactory(EmojiEditableFactory.ColorUtils());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.emoji2.viewsintegration.EmojiEditTextHelper.HelperInternal
        public KeyListener IsEnabledMessageCompanion(KeyListener keyListener) {
            if (keyListener instanceof EmojiKeyListener) {
                return keyListener;
            }
            if (keyListener == null) {
                return null;
            }
            return keyListener instanceof NumberKeyListener ? keyListener : new EmojiKeyListener(keyListener);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.emoji2.viewsintegration.EmojiEditTextHelper.HelperInternal
        public InputConnection ColorUtilsCompanion(InputConnection inputConnection, EditorInfo editorInfo) {
            return inputConnection instanceof EmojiInputConnection ? inputConnection : new EmojiInputConnection(this.ColorUtils, inputConnection, editorInfo);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.emoji2.viewsintegration.EmojiEditTextHelper.HelperInternal
        public void ColorUtilsCompanion(boolean z) {
            EmojiTextWatcher emojiTextWatcher = this.IsEnabledMessage;
            if (emojiTextWatcher.IsEnabledMessage != z) {
                if (emojiTextWatcher.ColorUtils != null) {
                    EmojiCompat.IsEnabledMessageCompanion().IsEnabledMessage(emojiTextWatcher.ColorUtils);
                }
                emojiTextWatcher.IsEnabledMessage = z;
                if (z) {
                    EmojiTextWatcher.ColorUtilsCompanion(emojiTextWatcher.ColorUtilsCompanion, EmojiCompat.IsEnabledMessageCompanion().ColorUtils());
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.emoji2.viewsintegration.EmojiEditTextHelper.HelperInternal
        public boolean ColorUtils() {
            return this.IsEnabledMessage.IsEnabledMessage;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.emoji2.viewsintegration.EmojiEditTextHelper.HelperInternal
        public void FlutterError(int i) {
            this.IsEnabledMessage.IsEnabledMessageCompanion = i;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.emoji2.viewsintegration.EmojiEditTextHelper.HelperInternal
        public void IsEnabledMessage(int i) {
            this.IsEnabledMessage.FlutterError = i;
        }
    }
}
