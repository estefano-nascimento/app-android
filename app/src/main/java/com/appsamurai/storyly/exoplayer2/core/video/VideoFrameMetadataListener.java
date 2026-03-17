package com.appsamurai.storyly.exoplayer2.core.video;

import android.media.MediaFormat;
import com.appsamurai.storyly.exoplayer2.common.Format;

/* JADX INFO: loaded from: classes4.dex */
public interface VideoFrameMetadataListener {
    void onVideoFrameAboutToBeRendered(long j, long j2, Format format, MediaFormat mediaFormat);
}
