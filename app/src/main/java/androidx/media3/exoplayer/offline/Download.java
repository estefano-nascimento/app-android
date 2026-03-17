package androidx.media3.exoplayer.offline;

import androidx.media3.common.util.Assertions;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes6.dex */
public final class Download {
    final DownloadProgress ColorUtils;
    public final int ColorUtilsCompanion;
    public final DownloadRequest FlutterError;
    public final long IsEnabledMessage;
    public final long IsEnabledMessageCompanion;
    public final long Messages_gKt;
    public final int ToggleMessageCompanion;
    public final int WakelockPlusApiCompanion;

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface FailureReason {
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface State {
    }

    public Download(DownloadRequest downloadRequest, int i, long j, long j2, int i2) {
        this(downloadRequest, i, j, j2, -1L, i2, 0, new DownloadProgress());
    }

    public Download(DownloadRequest downloadRequest, int i, long j, long j2, long j3, int i2, int i3, DownloadProgress downloadProgress) {
        Assertions.FlutterError(downloadProgress);
        Assertions.ColorUtilsCompanion((i3 == 0) == (i != 4));
        if (i2 != 0) {
            Assertions.ColorUtilsCompanion((i == 2 || i == 0) ? false : true);
        }
        this.FlutterError = downloadRequest;
        this.ToggleMessageCompanion = i;
        this.IsEnabledMessage = j;
        this.Messages_gKt = j2;
        this.IsEnabledMessageCompanion = j3;
        this.WakelockPlusApiCompanion = i2;
        this.ColorUtilsCompanion = i3;
        this.ColorUtils = downloadProgress;
    }
}
