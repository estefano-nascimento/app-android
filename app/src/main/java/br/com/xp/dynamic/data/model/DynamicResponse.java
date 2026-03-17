package br.com.xp.dynamic.data.model;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0016\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\t\b\u0016¢\u0006\u0004\b\u0004\u0010\u0006R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0007\u001a\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/xp/dynamic/data/model/DynamicResponse;", "", "", "theme", "<init>", "(Ljava/lang/String;)V", "()V", "Ljava/lang/String;", "getTheme", "()Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class DynamicResponse {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final String theme;

    public DynamicResponse(String str) {
        this.theme = str;
    }

    public DynamicResponse() {
        this(null);
    }

    public final String getTheme() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 77;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.theme;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
