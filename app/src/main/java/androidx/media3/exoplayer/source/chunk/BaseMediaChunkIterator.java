package androidx.media3.exoplayer.source.chunk;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes6.dex */
public abstract class BaseMediaChunkIterator implements MediaChunkIterator {
    private long ColorUtils;
    private final long IsEnabledMessage;
    private final long IsEnabledMessageCompanion;

    public BaseMediaChunkIterator(long j, long j2) {
        this.IsEnabledMessageCompanion = j;
        this.IsEnabledMessage = j2;
        this.ColorUtils = j - 1;
    }

    protected final void FlutterError() {
        long j = this.ColorUtils;
        if (j < this.IsEnabledMessageCompanion || j > this.IsEnabledMessage) {
            throw new NoSuchElementException();
        }
    }

    @Override // androidx.media3.exoplayer.source.chunk.MediaChunkIterator
    public final boolean IsEnabledMessageCompanion() {
        long j = this.ColorUtils + 1;
        this.ColorUtils = j;
        return !(j > this.IsEnabledMessage);
    }

    protected final long ColorUtils() {
        return this.ColorUtils;
    }
}
