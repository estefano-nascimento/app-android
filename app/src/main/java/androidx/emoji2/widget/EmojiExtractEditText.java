package androidx.emoji2.widget;

import android.content.Context;
import android.inputmethodservice.ExtractEditText;
import android.text.method.KeyListener;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.core.util.Preconditions;
import androidx.core.widget.TextViewCompat;
import androidx.emoji2.viewsintegration.EmojiEditTextHelper;

/* JADX INFO: loaded from: classes6.dex */
public class EmojiExtractEditText extends ExtractEditText {
    private boolean ColorUtilsCompanion;
    private EmojiEditTextHelper IsEnabledMessageCompanion;

    public EmojiExtractEditText(Context context) {
        super(context);
        IsEnabledMessageCompanion(null, 0);
    }

    public EmojiExtractEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        IsEnabledMessageCompanion(attributeSet, android.R.attr.editTextStyle);
    }

    public EmojiExtractEditText(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        IsEnabledMessageCompanion(attributeSet, i);
    }

    private void IsEnabledMessageCompanion(AttributeSet attributeSet, int i) {
        if (this.ColorUtilsCompanion) {
            return;
        }
        this.ColorUtilsCompanion = true;
        setMaxEmojiCount(new EditTextAttributeHelper(this, attributeSet, i, 0).ColorUtilsCompanion);
        setKeyListener(super.getKeyListener());
    }

    @Override // android.widget.TextView
    public void setKeyListener(KeyListener keyListener) {
        if (keyListener != null) {
            if (this.IsEnabledMessageCompanion == null) {
                this.IsEnabledMessageCompanion = new EmojiEditTextHelper(this);
            }
            keyListener = this.IsEnabledMessageCompanion.ColorUtils.IsEnabledMessageCompanion(keyListener);
        }
        super.setKeyListener(keyListener);
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        if (this.IsEnabledMessageCompanion == null) {
            this.IsEnabledMessageCompanion = new EmojiEditTextHelper(this);
        }
        EmojiEditTextHelper emojiEditTextHelper = this.IsEnabledMessageCompanion;
        if (inputConnectionOnCreateInputConnection == null) {
            return null;
        }
        return emojiEditTextHelper.ColorUtils.ColorUtilsCompanion(inputConnectionOnCreateInputConnection, editorInfo);
    }

    public void setMaxEmojiCount(int i) {
        if (this.IsEnabledMessageCompanion == null) {
            this.IsEnabledMessageCompanion = new EmojiEditTextHelper(this);
        }
        EmojiEditTextHelper emojiEditTextHelper = this.IsEnabledMessageCompanion;
        Preconditions.ColorUtilsCompanion(i, "maxEmojiCount should be greater than 0");
        emojiEditTextHelper.FlutterError = i;
        emojiEditTextHelper.ColorUtils.IsEnabledMessage(i);
    }

    public void setEmojiReplaceStrategy(int i) {
        if (this.IsEnabledMessageCompanion == null) {
            this.IsEnabledMessageCompanion = new EmojiEditTextHelper(this);
        }
        EmojiEditTextHelper emojiEditTextHelper = this.IsEnabledMessageCompanion;
        emojiEditTextHelper.IsEnabledMessageCompanion = i;
        emojiEditTextHelper.ColorUtils.FlutterError(i);
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(TextViewCompat.ColorUtils(this, callback));
    }
}
