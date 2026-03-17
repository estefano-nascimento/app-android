package com.appsamurai.storyly.exoplayer2.core.offline;

import java.io.IOException;

/* JADX INFO: loaded from: classes9.dex */
public interface DownloadIndex {
    Download getDownload(String str) throws IOException;

    DownloadCursor getDownloads(int... iArr) throws IOException;
}
