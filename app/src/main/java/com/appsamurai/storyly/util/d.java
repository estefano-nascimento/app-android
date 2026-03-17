package com.appsamurai.storyly.util;

import android.widget.TextView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class d {
    public static final void a(TextView textView, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(textView, "");
        if (z && z2) {
            textView.setTypeface(textView.getTypeface(), 3);
            return;
        }
        if (z) {
            textView.setTypeface(textView.getTypeface(), 1);
        } else if (z2) {
            textView.setTypeface(textView.getTypeface(), 2);
        } else {
            textView.setTypeface(textView.getTypeface(), 0);
        }
    }
}
