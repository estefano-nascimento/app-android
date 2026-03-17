package androidx.media3.exoplayer.offline;

import androidx.media3.common.util.Util;
import java.util.Comparator;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class DownloadManager$InternalHandler$$ExternalSyntheticLambda0 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return Util.ColorUtils(((Download) obj).IsEnabledMessage, ((Download) obj2).IsEnabledMessage);
    }
}
