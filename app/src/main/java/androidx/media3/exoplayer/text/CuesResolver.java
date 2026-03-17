package androidx.media3.exoplayer.text;

import androidx.media3.common.text.Cue;
import androidx.media3.extractor.text.CuesWithTiming;
import com.google.common.collect.ImmutableList;

/* JADX INFO: loaded from: classes6.dex */
interface CuesResolver {
    ImmutableList<Cue> ColorUtils(long j);

    void ColorUtilsCompanion();

    void ColorUtilsCompanion(long j);

    boolean ColorUtilsCompanion(CuesWithTiming cuesWithTiming, long j);

    long IsEnabledMessage(long j);

    long IsEnabledMessageCompanion(long j);
}
