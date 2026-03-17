package com.appsamurai.storyly.util;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class m {
    public static final boolean a(View view) {
        Intrinsics.checkNotNullParameter(view, "");
        return view.getLayoutDirection() == 0;
    }
}
