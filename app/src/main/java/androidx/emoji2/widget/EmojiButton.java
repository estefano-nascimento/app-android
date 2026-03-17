package androidx.emoji2.widget;

import android.content.Context;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.widget.Button;
import androidx.core.widget.TextViewCompat;
import androidx.emoji2.viewsintegration.EmojiTextViewHelper;

/* JADX INFO: loaded from: classes6.dex */
public class EmojiButton extends Button {
    private boolean ColorUtils;
    private EmojiTextViewHelper FlutterError;

    public EmojiButton(Context context) {
        super(context);
        if (this.ColorUtils) {
            return;
        }
        this.ColorUtils = true;
        if (this.FlutterError == null) {
            this.FlutterError = new EmojiTextViewHelper(this);
        }
        this.FlutterError.ColorUtils.IsEnabledMessageCompanion();
    }

    public EmojiButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        if (this.ColorUtils) {
            return;
        }
        this.ColorUtils = true;
        if (this.FlutterError == null) {
            this.FlutterError = new EmojiTextViewHelper(this);
        }
        this.FlutterError.ColorUtils.IsEnabledMessageCompanion();
    }

    public EmojiButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        if (this.ColorUtils) {
            return;
        }
        this.ColorUtils = true;
        if (this.FlutterError == null) {
            this.FlutterError = new EmojiTextViewHelper(this);
        }
        this.FlutterError.ColorUtils.IsEnabledMessageCompanion();
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        if (this.FlutterError == null) {
            this.FlutterError = new EmojiTextViewHelper(this);
        }
        super.setFilters(this.FlutterError.ColorUtils.ColorUtilsCompanion(inputFilterArr));
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        if (this.FlutterError == null) {
            this.FlutterError = new EmojiTextViewHelper(this);
        }
        this.FlutterError.ColorUtils.ColorUtilsCompanion(z);
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(TextViewCompat.ColorUtils(this, callback));
    }
}
