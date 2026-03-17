package com.facetec.sdk;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.RelativeLayout;

/* JADX INFO: loaded from: classes9.dex */
class dn extends RelativeLayout {
    private int a;

    public dn(Context context) {
        super(context);
        this.a = c();
    }

    public dn(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = c();
    }

    public void setXFraction(float f) {
        int i = this.a;
        setX(i > 0 ? f * i : -9999.0f);
    }

    private static int c() {
        return (int) (dp.b().width * dm.b());
    }
}
