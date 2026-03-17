package androidx.appcompat.widget;

import android.content.res.TypedArray;
import android.text.InputFilter;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.appcompat.R;
import androidx.emoji2.viewsintegration.EmojiTextViewHelper;

/* JADX INFO: loaded from: classes2.dex */
class AppCompatEmojiTextHelper {
    private final EmojiTextViewHelper ColorUtils;
    private final TextView ColorUtilsCompanion;

    AppCompatEmojiTextHelper(TextView textView) {
        this.ColorUtilsCompanion = textView;
        this.ColorUtils = new EmojiTextViewHelper(textView, false);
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

    void IsEnabledMessage(boolean z) {
        this.ColorUtils.ColorUtils.IsEnabledMessageCompanion(z);
    }

    public boolean FlutterError() {
        return this.ColorUtils.ColorUtils.IsEnabledMessage();
    }

    InputFilter[] ColorUtils(InputFilter[] inputFilterArr) {
        return this.ColorUtils.ColorUtils.ColorUtilsCompanion(inputFilterArr);
    }

    void IsEnabledMessageCompanion(boolean z) {
        this.ColorUtils.ColorUtils.ColorUtilsCompanion(z);
    }

    public TransformationMethod ColorUtilsCompanion(TransformationMethod transformationMethod) {
        return this.ColorUtils.ColorUtils.FlutterError(transformationMethod);
    }
}
