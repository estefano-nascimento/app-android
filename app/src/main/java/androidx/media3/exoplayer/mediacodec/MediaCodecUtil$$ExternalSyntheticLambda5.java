package androidx.media3.exoplayer.mediacodec;

import androidx.media3.exoplayer.mediacodec.MediaCodecUtil;
import java.util.Comparator;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class MediaCodecUtil$$ExternalSyntheticLambda5 implements Comparator {
    public final /* synthetic */ MediaCodecUtil.ScoreProvider ColorUtilsCompanion;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return MediaCodecUtil.ColorUtils(this.ColorUtilsCompanion, obj, obj2);
    }

    public /* synthetic */ MediaCodecUtil$$ExternalSyntheticLambda5(MediaCodecUtil.ScoreProvider scoreProvider) {
        this.ColorUtilsCompanion = scoreProvider;
    }
}
