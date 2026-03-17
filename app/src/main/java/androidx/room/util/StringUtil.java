package androidx.room.util;

import com.dynatrace.android.agent.Global;

/* JADX INFO: loaded from: classes6.dex */
public class StringUtil {
    public static final String[] ColorUtilsCompanion = new String[0];

    public static StringBuilder ColorUtilsCompanion() {
        return new StringBuilder();
    }

    public static void ColorUtils(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            sb.append(Global.QUESTION);
            if (i2 < i - 1) {
                sb.append(",");
            }
        }
    }

    private StringUtil() {
    }
}
