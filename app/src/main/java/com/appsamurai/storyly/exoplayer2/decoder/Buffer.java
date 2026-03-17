package com.appsamurai.storyly.exoplayer2.decoder;

import com.appsamurai.storyly.exoplayer2.common.C;

/* JADX INFO: loaded from: classes4.dex */
public abstract class Buffer {
    private int flags;

    public final boolean isDecodeOnly() {
        return getFlag(Integer.MIN_VALUE);
    }

    public final boolean isFirstSample() {
        return getFlag(C.BUFFER_FLAG_FIRST_SAMPLE);
    }

    public final boolean isEndOfStream() {
        return getFlag(4);
    }

    public final boolean isKeyFrame() {
        return getFlag(1);
    }

    public final boolean hasSupplementalData() {
        return getFlag(268435456);
    }

    public final void setFlags(int i) {
        this.flags = i;
    }

    protected final boolean getFlag(int i) {
        return (this.flags & i) == i;
    }

    public final void clearFlag(int i) {
        this.flags = (~i) & this.flags;
    }

    public void clear() {
        this.flags = 0;
    }

    public final void addFlag(int i) {
        this.flags = i | this.flags;
    }
}
