package androidx.emoji2.widget;

import android.content.Context;
import android.text.method.KeyListener;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import androidx.core.util.Preconditions;
import androidx.core.widget.TextViewCompat;
import androidx.emoji2.viewsintegration.EmojiEditTextHelper;

/* JADX INFO: loaded from: classes6.dex */
public class EmojiEditText extends EditText {
    private EmojiEditTextHelper IsEnabledMessage;
    private boolean IsEnabledMessageCompanion;

    public EmojiEditText(Context context) {
        super(context);
        FlutterError(null, 0);
    }

    public EmojiEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        FlutterError(attributeSet, android.R.attr.editTextStyle);
    }

    public EmojiEditText(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        FlutterError(attributeSet, i);
    }

    private void FlutterError(AttributeSet attributeSet, int i) {
        if (this.IsEnabledMessageCompanion) {
            return;
        }
        this.IsEnabledMessageCompanion = true;
        setMaxEmojiCount(new EditTextAttributeHelper(this, attributeSet, i, 0).ColorUtilsCompanion);
        setKeyListener(super.getKeyListener());
    }

    @Override // android.widget.TextView
    public void setKeyListener(KeyListener keyListener) {
        if (keyListener != null) {
            if (this.IsEnabledMessage == null) {
                this.IsEnabledMessage = new EmojiEditTextHelper(this);
            }
            keyListener = this.IsEnabledMessage.ColorUtils.IsEnabledMessageCompanion(keyListener);
        }
        super.setKeyListener(keyListener);
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        if (this.IsEnabledMessage == null) {
            this.IsEnabledMessage = new EmojiEditTextHelper(this);
        }
        EmojiEditTextHelper emojiEditTextHelper = this.IsEnabledMessage;
        if (inputConnectionOnCreateInputConnection == null) {
            return null;
        }
        return emojiEditTextHelper.ColorUtils.ColorUtilsCompanion(inputConnectionOnCreateInputConnection, editorInfo);
    }

    public void setMaxEmojiCount(int i) {
        if (this.IsEnabledMessage == null) {
            this.IsEnabledMessage = new EmojiEditTextHelper(this);
        }
        EmojiEditTextHelper emojiEditTextHelper = this.IsEnabledMessage;
        Preconditions.ColorUtilsCompanion(i, "maxEmojiCount should be greater than 0");
        emojiEditTextHelper.FlutterError = i;
        emojiEditTextHelper.ColorUtils.IsEnabledMessage(i);
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(TextViewCompat.ColorUtils(this, callback));
    }
}
