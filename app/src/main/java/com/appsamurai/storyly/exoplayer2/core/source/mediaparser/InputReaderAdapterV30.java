package com.appsamurai.storyly.exoplayer2.core.source.mediaparser;

import android.media.MediaParser$SeekableInputReader;
import com.appsamurai.storyly.exoplayer2.common.upstream.DataReader;
import com.appsamurai.storyly.exoplayer2.common.util.Util;
import java.io.IOException;

/* JADX INFO: loaded from: classes9.dex */
public final class InputReaderAdapterV30 implements MediaParser$SeekableInputReader {
    private long currentPosition;
    private DataReader dataReader;
    private long lastSeekPosition;
    private long resourceLength;

    public final int read(byte[] bArr, int i, int i2) throws IOException {
        int i3 = ((DataReader) Util.castNonNull(this.dataReader)).read(bArr, i, i2);
        this.currentPosition += (long) i3;
        return i3;
    }

    public final void setDataReader(DataReader dataReader, long j) {
        this.dataReader = dataReader;
        this.resourceLength = j;
        this.lastSeekPosition = -1L;
    }

    public final void setCurrentPosition(long j) {
        this.currentPosition = j;
    }

    public final void seekToPosition(long j) {
        this.lastSeekPosition = j;
    }

    public final long getPosition() {
        return this.currentPosition;
    }

    public final long getLength() {
        return this.resourceLength;
    }

    public final long getAndResetSeekPosition() {
        long j = this.lastSeekPosition;
        this.lastSeekPosition = -1L;
        return j;
    }
}
