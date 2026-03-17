package com.appsamurai.storyly.exoplayer2.extractor.text.cea;

import android.content.Context;
import android.media.AudioManager;
import com.appsamurai.storyly.exoplayer2.common.util.MimeTypes;
import com.appsamurai.storyly.exoplayer2.extractor.text.cea.Cea708Decoder;
import java.util.Comparator;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class Cea708Decoder$Cea708CueInfo$$ExternalSyntheticLambda0 implements Comparator {
    public static int ColorUtilsCompanion;
    public static int IsEnabledMessageCompanion;

    public static int ColorUtilsCompanion() {
        int i = ColorUtilsCompanion;
        int i2 = i % 9641353;
        ColorUtilsCompanion = i + 1;
        if (i2 != 0) {
            return IsEnabledMessageCompanion;
        }
        int ringerMode = ((AudioManager) ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getSystemService(MimeTypes.BASE_TYPE_AUDIO)).getRingerMode();
        IsEnabledMessageCompanion = ringerMode;
        return ringerMode;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return Integer.compare(((Cea708Decoder.Cea708CueInfo) obj2).priority, ((Cea708Decoder.Cea708CueInfo) obj).priority);
    }
}
