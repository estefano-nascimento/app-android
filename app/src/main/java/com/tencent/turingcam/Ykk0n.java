package com.tencent.turingcam;

import android.os.Build;
import androidx.core.app.NotificationCompat$$ExternalSyntheticApiModelOutline0;
import java.util.Locale;

/* JADX INFO: loaded from: classes10.dex */
public final class Ykk0n {
    public static final Ykk0n b = a(new Locale[0]);
    public final xBpx1 a;

    public Ykk0n(xBpx1 xbpx1) {
        this.a = xbpx1;
    }

    public static Ykk0n a(Locale... localeArr) {
        return Build.VERSION.SDK_INT >= 24 ? new Ykk0n(new FjMaF(NotificationCompat$$ExternalSyntheticApiModelOutline0.gV_(localeArr))) : new Ykk0n(new YQO0e(localeArr));
    }

    public static Ykk0n a(String str) {
        if (str == null || str.isEmpty()) {
            return b;
        }
        String[] strArrSplit = str.split(",", -1);
        int length = strArrSplit.length;
        Locale[] localeArr = new Locale[length];
        for (int i = 0; i < length; i++) {
            localeArr[i] = Locale.forLanguageTag(strArrSplit[i]);
        }
        return a(localeArr);
    }
}
