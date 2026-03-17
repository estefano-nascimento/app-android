package com.facetec.sdk;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.TextView;

/* JADX INFO: loaded from: classes4.dex */
class bb extends TextView {
    private boolean e;

    public bb(Context context) {
        super(context);
        this.e = false;
        c();
    }

    public bb(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.e = false;
        c();
    }

    public bb(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.e = false;
        c();
    }

    private void c() {
        if (this.e) {
            return;
        }
        this.e = true;
        setIncludeFontPadding(ay.e(as.d));
    }
}
