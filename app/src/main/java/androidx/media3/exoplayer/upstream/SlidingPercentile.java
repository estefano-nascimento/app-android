package androidx.media3.exoplayer.upstream;

import androidx.media3.exoplayer.upstream.SlidingPercentile;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* JADX INFO: loaded from: classes6.dex */
public class SlidingPercentile {
    private static final Comparator<Sample> ColorUtils = new Comparator() { // from class: androidx.media3.exoplayer.upstream.SlidingPercentile$$ExternalSyntheticLambda0
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return SlidingPercentile.IsEnabledMessage((SlidingPercentile.Sample) obj, (SlidingPercentile.Sample) obj2);
        }
    };
    private static final Comparator<Sample> Messages_gKt = new Comparator() { // from class: androidx.media3.exoplayer.upstream.SlidingPercentile$$ExternalSyntheticLambda1
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return Float.compare(((SlidingPercentile.Sample) obj).IsEnabledMessage, ((SlidingPercentile.Sample) obj2).IsEnabledMessage);
        }
    };
    public int ColorUtilsCompanion;
    public int IsEnabledMessage;
    private int ToggleMessageCompanion;
    private final int WakelockPlusApiCompanion;
    private final Sample[] ToggleMessage = new Sample[5];
    public final ArrayList<Sample> IsEnabledMessageCompanion = new ArrayList<>();
    public int FlutterError = -1;

    static /* synthetic */ int IsEnabledMessage(Sample sample, Sample sample2) {
        return sample.FlutterError - sample2.FlutterError;
    }

    public SlidingPercentile(int i) {
        this.WakelockPlusApiCompanion = i;
    }

    public final void FlutterError(int i, float f) {
        Sample sample;
        if (this.FlutterError != 1) {
            Collections.sort(this.IsEnabledMessageCompanion, ColorUtils);
            this.FlutterError = 1;
        }
        int i2 = this.ToggleMessageCompanion;
        byte b = 0;
        if (i2 > 0) {
            Sample[] sampleArr = this.ToggleMessage;
            int i3 = i2 - 1;
            this.ToggleMessageCompanion = i3;
            sample = sampleArr[i3];
        } else {
            sample = new Sample(b);
        }
        int i4 = this.ColorUtilsCompanion;
        this.ColorUtilsCompanion = i4 + 1;
        sample.FlutterError = i4;
        sample.IsEnabledMessageCompanion = i;
        sample.IsEnabledMessage = f;
        this.IsEnabledMessageCompanion.add(sample);
        this.IsEnabledMessage += i;
        while (true) {
            int i5 = this.IsEnabledMessage;
            int i6 = this.WakelockPlusApiCompanion;
            if (i5 <= i6) {
                return;
            }
            int i7 = i5 - i6;
            Sample sample2 = this.IsEnabledMessageCompanion.get(0);
            if (sample2.IsEnabledMessageCompanion <= i7) {
                this.IsEnabledMessage -= sample2.IsEnabledMessageCompanion;
                this.IsEnabledMessageCompanion.remove(0);
                int i8 = this.ToggleMessageCompanion;
                if (i8 < 5) {
                    Sample[] sampleArr2 = this.ToggleMessage;
                    this.ToggleMessageCompanion = i8 + 1;
                    sampleArr2[i8] = sample2;
                }
            } else {
                sample2.IsEnabledMessageCompanion -= i7;
                this.IsEnabledMessage -= i7;
            }
        }
    }

    public final float IsEnabledMessage(float f) {
        if (this.FlutterError != 0) {
            Collections.sort(this.IsEnabledMessageCompanion, Messages_gKt);
            this.FlutterError = 0;
        }
        float f2 = this.IsEnabledMessage;
        int i = 0;
        for (int i2 = 0; i2 < this.IsEnabledMessageCompanion.size(); i2++) {
            Sample sample = this.IsEnabledMessageCompanion.get(i2);
            i += sample.IsEnabledMessageCompanion;
            if (i >= f * f2) {
                return sample.IsEnabledMessage;
            }
        }
        if (this.IsEnabledMessageCompanion.isEmpty()) {
            return Float.NaN;
        }
        return this.IsEnabledMessageCompanion.get(r7.size() - 1).IsEnabledMessage;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static class Sample {
        public int FlutterError;
        public float IsEnabledMessage;
        public int IsEnabledMessageCompanion;

        private Sample() {
        }

        /* synthetic */ Sample(byte b) {
            this();
        }
    }
}
