package androidx.emoji2.widget;

import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;

/* JADX INFO: loaded from: classes6.dex */
public class EditTextAttributeHelper {
    int ColorUtilsCompanion;

    public EditTextAttributeHelper(View view, AttributeSet attributeSet, int i, int i2) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = view.getContext().obtainStyledAttributes(attributeSet, R.styleable.IsEnabledMessage, i, 0);
            this.ColorUtilsCompanion = typedArrayObtainStyledAttributes.getInteger(R.styleable.FlutterError, Integer.MAX_VALUE);
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}
