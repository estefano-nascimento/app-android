package com.tencent.turingcam;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;

/* JADX INFO: loaded from: classes10.dex */
public final class YmjBd {
    public static Ykk0n a(Context context) {
        Ykk0n ykk0n = Ykk0n.b;
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            Object systemService = context.getSystemService("locale");
            return systemService != null ? new Ykk0n(new FjMaF(YmjBd$$ExternalSyntheticApiModelOutline0.m(systemService).getSystemLocales())) : ykk0n;
        }
        Configuration configuration = Resources.getSystem().getConfiguration();
        return i >= 24 ? Ykk0n.a(configuration.getLocales().toLanguageTags()) : Ykk0n.a(configuration.locale.toLanguageTag());
    }
}
