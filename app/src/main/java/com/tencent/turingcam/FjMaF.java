package com.tencent.turingcam;

import android.os.LocaleList;
import androidx.core.util.HalfKt$$ExternalSyntheticApiModelOutline0;
import java.util.Locale;

/* JADX INFO: loaded from: classes10.dex */
public final class FjMaF implements xBpx1 {
    public final LocaleList a;

    public FjMaF(Object obj) {
        this.a = HalfKt$$ExternalSyntheticApiModelOutline0.iZ_(obj);
    }

    @Override // com.tencent.turingcam.xBpx1
    public final Locale a(int i) {
        return this.a.get(i);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // com.tencent.turingcam.xBpx1
    public final int a() {
        return this.a.size();
    }
}
