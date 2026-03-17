package com.google.android.material.tabs;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.TintTypedArray;
import com.google.android.material.R;

/* JADX INFO: loaded from: classes5.dex */
public class TabItem extends View {
    public final int customLayout;
    public final Drawable icon;
    public final CharSequence text;

    public TabItem(Context context) {
        this(context, null);
    }

    public TabItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TintTypedArray tintTypedArrayIsEnabledMessage = TintTypedArray.IsEnabledMessage(context, attributeSet, R.styleable.TabItem);
        this.text = tintTypedArrayIsEnabledMessage.ColorUtilsCompanion.getText(R.styleable.TabItem_android_text);
        this.icon = tintTypedArrayIsEnabledMessage.ColorUtilsCompanion(R.styleable.TabItem_android_icon);
        this.customLayout = tintTypedArrayIsEnabledMessage.ColorUtilsCompanion.getResourceId(R.styleable.TabItem_android_layout, 0);
        tintTypedArrayIsEnabledMessage.ColorUtilsCompanion.recycle();
    }
}
