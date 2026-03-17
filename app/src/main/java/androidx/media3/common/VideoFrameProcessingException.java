package androidx.media3.common;

/* JADX INFO: loaded from: classes6.dex */
public final class VideoFrameProcessingException extends Exception {
    public final long FlutterError;

    private VideoFrameProcessingException(Throwable th, long j) {
        super(th);
        this.FlutterError = com.appsamurai.storyly.exoplayer2.common.C.TIME_UNSET;
    }

    public static VideoFrameProcessingException FlutterError(Exception exc) {
        if (exc instanceof VideoFrameProcessingException) {
            return (VideoFrameProcessingException) exc;
        }
        return new VideoFrameProcessingException(exc, com.appsamurai.storyly.exoplayer2.common.C.TIME_UNSET);
    }
}
