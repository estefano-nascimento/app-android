package br.com.xpinc.mobile.commons.extensions;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0010\f\n\u0002\u0010\b\n\u0002\b\u0002\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "", "ColorUtilsCompanion", "(C)I"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class CharExtKt {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;

    public static final int ColorUtilsCompanion(char c) {
        int i = 2 % 2;
        int i2 = FlutterError + 93;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            if (!Character.isDigit(c)) {
                StringBuilder sb = new StringBuilder("Char ");
                sb.append(c);
                sb.append(" is not a decimal digit");
                throw new IllegalArgumentException(sb.toString());
            }
            int i3 = c - '0';
            int i4 = FlutterError + 65;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 27 / 0;
            }
            return i3;
        }
        Character.isDigit(c);
        throw null;
    }
}
