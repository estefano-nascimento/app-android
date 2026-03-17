package androidx.media3.exoplayer.source.chunk;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes6.dex */
public interface MediaChunkIterator {
    public static final MediaChunkIterator FlutterError = new MediaChunkIterator() { // from class: androidx.media3.exoplayer.source.chunk.MediaChunkIterator.1
        @Override // androidx.media3.exoplayer.source.chunk.MediaChunkIterator
        public final boolean IsEnabledMessageCompanion() {
            return false;
        }

        @Override // androidx.media3.exoplayer.source.chunk.MediaChunkIterator
        public final long ColorUtilsCompanion() {
            throw new NoSuchElementException();
        }

        @Override // androidx.media3.exoplayer.source.chunk.MediaChunkIterator
        public final long IsEnabledMessage() {
            throw new NoSuchElementException();
        }
    };

    long ColorUtilsCompanion();

    long IsEnabledMessage();

    boolean IsEnabledMessageCompanion();
}
