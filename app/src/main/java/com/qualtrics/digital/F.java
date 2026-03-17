package com.qualtrics.digital;

import android.content.Context;
import android.content.res.Resources;
import androidx.core.content.ContextCompat;

/* JADX INFO: loaded from: classes10.dex */
class F implements ThemingUtils {
    Integer a = -16777216;
    private Context b;

    public F(Context context) {
        this.b = context;
    }

    @Override // com.qualtrics.digital.ThemingUtils
    public int getColorByResource(int i) {
        try {
            return ContextCompat.getColor(this.b, i);
        } catch (Resources.NotFoundException unused) {
            return this.a.intValue();
        }
    }

    @Override // com.qualtrics.digital.ThemingUtils
    public String getHexColor(int i) {
        return String.format("#%08X", Integer.valueOf(i));
    }
}
