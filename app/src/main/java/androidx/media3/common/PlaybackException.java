package androidx.media3.common;

import android.os.Bundle;
import androidx.media3.common.util.Util;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes6.dex */
public class PlaybackException extends Exception {
    public final Bundle ColorUtils;
    public final long FlutterError;
    public final int IsEnabledMessageCompanion;
    private static final String IsEnabledMessage = Util.WakelockPlusApi(0);
    private static final String WakelockPlusApiCompanion = Util.WakelockPlusApi(1);
    private static final String WakelockPlusApi = Util.WakelockPlusApi(2);
    private static final String ToggleMessage = Util.WakelockPlusApi(3);
    private static final String Messages_gKt = Util.WakelockPlusApi(4);
    private static final String ColorUtilsCompanion = Util.WakelockPlusApi(5);

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface ErrorCode {
    }

    public PlaybackException(String str, Throwable th, int i, Bundle bundle, long j) {
        super(str, th);
        this.IsEnabledMessageCompanion = i;
        this.ColorUtils = bundle;
        this.FlutterError = j;
    }
}
