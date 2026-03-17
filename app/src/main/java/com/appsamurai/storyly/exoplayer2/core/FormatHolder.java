package com.appsamurai.storyly.exoplayer2.core;

import com.appsamurai.storyly.exoplayer2.common.Format;
import com.appsamurai.storyly.exoplayer2.core.drm.DrmSession;

/* JADX INFO: loaded from: classes4.dex */
public final class FormatHolder {
    public DrmSession drmSession;
    public Format format;

    public final void clear() {
        this.drmSession = null;
        this.format = null;
    }
}
