package com.tencent.turingcam.view;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes10.dex */
public class TuringPreviewDisplay extends FrameLayout {
    public static final String TAG = "MFACameraDisplay";

    public TuringPreviewDisplay(Context context) {
        this(context, null);
    }

    public TuringPreviewDisplay(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TuringPreviewDisplay(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
