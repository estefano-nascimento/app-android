package br.com.xpinc.stock.exchange.domain.extension;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0010\b\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "", "ColorUtils", "(Ljava/lang/Integer;)Z"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class KotlinExtensionsKt {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;

    public static final boolean ColorUtils(Integer num) {
        int i = 2 % 2;
        if (num != null) {
            int i2 = IsEnabledMessage + 61;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                num.intValue();
                throw null;
            }
            if (num.intValue() != 0) {
                int i3 = ColorUtils + 75;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                return false;
            }
        }
        return true;
    }
}
