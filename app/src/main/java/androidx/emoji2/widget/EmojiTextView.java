package androidx.emoji2.widget;

import android.content.Context;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.widget.TextView;
import androidx.core.widget.TextViewCompat;
import androidx.emoji2.viewsintegration.EmojiTextViewHelper;

/* JADX INFO: loaded from: classes2.dex */
public class EmojiTextView extends TextView {
    private EmojiTextViewHelper ColorUtilsCompanion;
    private boolean IsEnabledMessageCompanion;

    public EmojiTextView(Context context) {
        super(context);
        if (this.IsEnabledMessageCompanion) {
            return;
        }
        this.IsEnabledMessageCompanion = true;
        if (this.ColorUtilsCompanion == null) {
            this.ColorUtilsCompanion = new EmojiTextViewHelper(this);
        }
        this.ColorUtilsCompanion.ColorUtils.IsEnabledMessageCompanion();
    }

    public EmojiTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        if (this.IsEnabledMessageCompanion) {
            return;
        }
        this.IsEnabledMessageCompanion = true;
        if (this.ColorUtilsCompanion == null) {
            this.ColorUtilsCompanion = new EmojiTextViewHelper(this);
        }
        this.ColorUtilsCompanion.ColorUtils.IsEnabledMessageCompanion();
    }

    public EmojiTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        if (this.IsEnabledMessageCompanion) {
            return;
        }
        this.IsEnabledMessageCompanion = true;
        if (this.ColorUtilsCompanion == null) {
            this.ColorUtilsCompanion = new EmojiTextViewHelper(this);
        }
        this.ColorUtilsCompanion.ColorUtils.IsEnabledMessageCompanion();
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        if (this.ColorUtilsCompanion == null) {
            this.ColorUtilsCompanion = new EmojiTextViewHelper(this);
        }
        super.setFilters(this.ColorUtilsCompanion.ColorUtils.ColorUtilsCompanion(inputFilterArr));
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        if (this.ColorUtilsCompanion == null) {
            this.ColorUtilsCompanion = new EmojiTextViewHelper(this);
        }
        this.ColorUtilsCompanion.ColorUtils.ColorUtilsCompanion(z);
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(TextViewCompat.ColorUtils(this, callback));
    }
}
