package androidx.media3.extractor.text.webvtt;

import androidx.media3.common.text.Cue;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.text.Subtitle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
final class WebvttSubtitle implements Subtitle {
    private final List<WebvttCueInfo> ColorUtils;
    private final long[] FlutterError;
    private final long[] IsEnabledMessageCompanion;

    public WebvttSubtitle(List<WebvttCueInfo> list) {
        this.ColorUtils = Collections.unmodifiableList(new ArrayList(list));
        this.IsEnabledMessageCompanion = new long[list.size() * 2];
        for (int i = 0; i < list.size(); i++) {
            WebvttCueInfo webvttCueInfo = list.get(i);
            int i2 = i * 2;
            this.IsEnabledMessageCompanion[i2] = webvttCueInfo.IsEnabledMessage;
            this.IsEnabledMessageCompanion[i2 + 1] = webvttCueInfo.IsEnabledMessageCompanion;
        }
        long[] jArr = this.IsEnabledMessageCompanion;
        long[] jArrCopyOf = Arrays.copyOf(jArr, jArr.length);
        this.FlutterError = jArrCopyOf;
        Arrays.sort(jArrCopyOf);
    }

    @Override // androidx.media3.extractor.text.Subtitle
    public final int IsEnabledMessageCompanion(long j) {
        int iColorUtils = Util.ColorUtils(this.FlutterError, j, false);
        if (iColorUtils >= this.FlutterError.length) {
            return -1;
        }
        return iColorUtils;
    }

    @Override // androidx.media3.extractor.text.Subtitle
    public final int IsEnabledMessage() {
        return this.FlutterError.length;
    }

    @Override // androidx.media3.extractor.text.Subtitle
    public final long IsEnabledMessage(int i) {
        Assertions.ColorUtilsCompanion(i >= 0);
        Assertions.ColorUtilsCompanion(i < this.FlutterError.length);
        return this.FlutterError[i];
    }

    @Override // androidx.media3.extractor.text.Subtitle
    public final List<Cue> FlutterError(long j) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < this.ColorUtils.size(); i++) {
            long[] jArr = this.IsEnabledMessageCompanion;
            int i2 = i * 2;
            if (jArr[i2] <= j && j < jArr[i2 + 1]) {
                WebvttCueInfo webvttCueInfo = this.ColorUtils.get(i);
                if (webvttCueInfo.ColorUtilsCompanion.Messages_gKt == -3.4028235E38f) {
                    arrayList2.add(webvttCueInfo);
                } else {
                    arrayList.add(webvttCueInfo.ColorUtilsCompanion);
                }
            }
        }
        Collections.sort(arrayList2, new Comparator() { // from class: androidx.media3.extractor.text.webvtt.WebvttSubtitle$$ExternalSyntheticLambda0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return Long.compare(((WebvttCueInfo) obj).IsEnabledMessage, ((WebvttCueInfo) obj2).IsEnabledMessage);
            }
        });
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            Cue.Builder builder = new Cue.Builder(((WebvttCueInfo) arrayList2.get(i3)).ColorUtilsCompanion, (byte) 0);
            builder.ColorUtilsCompanion = (-1) - i3;
            builder.IsEnabledMessage = 1;
            arrayList.add(builder.ColorUtilsCompanion());
        }
        return arrayList;
    }
}
