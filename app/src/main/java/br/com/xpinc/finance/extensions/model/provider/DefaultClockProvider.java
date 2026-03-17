package br.com.xpinc.finance.extensions.model.provider;

import android.os.SystemClock;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/finance/extensions/model/provider/DefaultClockProvider;", "Lbr/com/xpinc/finance/extensions/model/provider/IClockProvider;", "<init>", "()V", "", "getElapsedRealtime", "()J"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DefaultClockProvider implements IClockProvider {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    public static final DefaultClockProvider INSTANCE = new DefaultClockProvider();
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    private DefaultClockProvider() {
    }

    public final long getElapsedRealtime() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 9;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            SystemClock.elapsedRealtime();
            throw null;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int i3 = ColorUtils + 29;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return jElapsedRealtime;
        }
        throw null;
    }

    static {
        int i = IsEnabledMessageCompanion + 33;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }
}
