package androidx.media3.exoplayer.offline;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public interface Downloader {

    public interface ProgressListener {
        void IsEnabledMessageCompanion(long j, long j2, float f);
    }

    void ColorUtilsCompanion();

    void ColorUtilsCompanion(ProgressListener progressListener) throws InterruptedException, IOException;

    void IsEnabledMessage();
}
