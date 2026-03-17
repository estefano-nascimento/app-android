package com.qualtrics.digital;

import android.content.res.Resources;

/* JADX INFO: renamed from: com.qualtrics.digital.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes10.dex */
abstract class AbstractC0378g {
    static int a(float f, Resources resources) {
        return (int) (f * (resources.getDisplayMetrics().densityDpi / 160.0f));
    }
}
