package androidx.appcompat.widget;

import android.content.res.TypedArray;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import androidx.appcompat.R;
import androidx.emoji2.viewsintegration.EmojiEditTextHelper;

/* JADX INFO: loaded from: classes2.dex */
class AppCompatEmojiEditTextHelper {
    private final EditText ColorUtilsCompanion;
    private final EmojiEditTextHelper IsEnabledMessage;

    AppCompatEmojiEditTextHelper(EditText editText) {
        this.ColorUtilsCompanion = editText;
        this.IsEnabledMessage = new EmojiEditTextHelper(editText, false);
    }

    void IsEnabledMessage(AttributeSet attributeSet, int i) {
        TypedArray typedArrayObtainStyledAttributes = this.ColorUtilsCompanion.getContext().obtainStyledAttributes(attributeSet, R.styleable.MediaBrowserCompatConnectionCallback, i, 0);
        try {
            boolean z = typedArrayObtainStyledAttributes.hasValue(R.styleable.MediaBrowserCompatMediaBrowserImplApi21) ? typedArrayObtainStyledAttributes.getBoolean(R.styleable.MediaBrowserCompatMediaBrowserImplApi21, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            IsEnabledMessage(z);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    boolean FlutterError(KeyListener keyListener) {
        return !(keyListener instanceof NumberKeyListener);
    }

    void IsEnabledMessage(boolean z) {
        this.IsEnabledMessage.ColorUtils.ColorUtilsCompanion(z);
    }

    boolean ColorUtils() {
        return this.IsEnabledMessage.ColorUtils.ColorUtils();
    }

    KeyListener ColorUtilsCompanion(KeyListener keyListener) {
        return FlutterError(keyListener) ? this.IsEnabledMessage.ColorUtils.IsEnabledMessageCompanion(keyListener) : keyListener;
    }

    InputConnection IsEnabledMessage(InputConnection inputConnection, EditorInfo editorInfo) {
        EmojiEditTextHelper emojiEditTextHelper = this.IsEnabledMessage;
        if (inputConnection == null) {
            return null;
        }
        return emojiEditTextHelper.ColorUtils.ColorUtilsCompanion(inputConnection, editorInfo);
    }
}
