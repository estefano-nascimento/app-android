package com.microsoft.appcenter.http;

import android.text.TextUtils;
import java.io.IOException;

/* JADX INFO: loaded from: classes10.dex */
public class HttpException extends IOException {
    final int ColorUtils;
    private final String IsEnabledMessageCompanion;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        HttpException httpException = (HttpException) obj;
        return this.ColorUtils == httpException.ColorUtils && this.IsEnabledMessageCompanion.equals(httpException.IsEnabledMessageCompanion);
    }

    public int hashCode() {
        return (this.ColorUtils * 31) + this.IsEnabledMessageCompanion.hashCode();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public HttpException(int i, String str) {
        String string;
        if (TextUtils.isEmpty(str)) {
            string = String.valueOf(i);
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append(i);
            sb.append(" - ");
            sb.append(str);
            string = sb.toString();
        }
        super(string);
        this.IsEnabledMessageCompanion = str;
        this.ColorUtils = i;
    }
}
