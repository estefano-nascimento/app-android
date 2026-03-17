package androidx.media;

import androidx.media.AudioAttributesImpl;
import com.appsamurai.storyly.exoplayer2.core.analytics.AnalyticsListener;
import java.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
public class AudioAttributesImplBase implements AudioAttributesImpl {
    public int ColorUtils;
    public int ColorUtilsCompanion;
    public int IsEnabledMessage;
    public int IsEnabledMessageCompanion;

    static int IsEnabledMessage(int i) {
        switch (i) {
        }
        return 2;
    }

    @Override // androidx.media.AudioAttributesImpl
    public Object ColorUtils() {
        return null;
    }

    public AudioAttributesImplBase() {
        this.ColorUtils = 0;
        this.IsEnabledMessage = 0;
        this.IsEnabledMessageCompanion = 0;
        this.ColorUtilsCompanion = -1;
    }

    AudioAttributesImplBase(int i, int i2, int i3, int i4) {
        this.IsEnabledMessage = i;
        this.IsEnabledMessageCompanion = i2;
        this.ColorUtils = i3;
        this.ColorUtilsCompanion = i4;
    }

    @Override // androidx.media.AudioAttributesImpl
    public int ColorUtilsCompanion() {
        int i = this.ColorUtilsCompanion;
        return i != -1 ? i : AudioAttributesCompat.FlutterError(false, this.IsEnabledMessageCompanion, this.ColorUtils);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.IsEnabledMessage), Integer.valueOf(this.IsEnabledMessageCompanion), Integer.valueOf(this.ColorUtils), Integer.valueOf(this.ColorUtilsCompanion)});
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AudioAttributesImplBase)) {
            return false;
        }
        AudioAttributesImplBase audioAttributesImplBase = (AudioAttributesImplBase) obj;
        if (this.IsEnabledMessage != audioAttributesImplBase.IsEnabledMessage) {
            return false;
        }
        int i = this.IsEnabledMessageCompanion;
        int i2 = audioAttributesImplBase.IsEnabledMessageCompanion;
        int iColorUtilsCompanion = audioAttributesImplBase.ColorUtilsCompanion();
        if (iColorUtilsCompanion == 6) {
            i2 |= 4;
        } else if (iColorUtilsCompanion == 7) {
            i2 |= 1;
        }
        return i == (i2 & 273) && this.ColorUtils == audioAttributesImplBase.ColorUtils && this.ColorUtilsCompanion == audioAttributesImplBase.ColorUtilsCompanion;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("AudioAttributesCompat:");
        if (this.ColorUtilsCompanion != -1) {
            sb.append(" stream=");
            sb.append(this.ColorUtilsCompanion);
            sb.append(" derived");
        }
        sb.append(" usage=");
        sb.append(AudioAttributesCompat.FlutterError(this.ColorUtils));
        sb.append(" content=");
        sb.append(this.IsEnabledMessage);
        sb.append(" flags=0x");
        sb.append(Integer.toHexString(this.IsEnabledMessageCompanion).toUpperCase());
        return sb.toString();
    }

    static class Builder implements AudioAttributesImpl.Builder {
        private int FlutterError = 0;
        private int ColorUtils = 0;
        private int ColorUtilsCompanion = 0;
        private int IsEnabledMessageCompanion = -1;

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // androidx.media.AudioAttributesImpl.Builder
        public /* synthetic */ AudioAttributesImpl.Builder ColorUtils(int i) {
            if (i != 10) {
                this.IsEnabledMessageCompanion = i;
                int i2 = 1;
                switch (i) {
                    case 0:
                    case 10:
                        this.ColorUtils = i2;
                        break;
                    case 1:
                    case 2:
                    case 4:
                    case 5:
                    case 8:
                    case 9:
                        this.ColorUtils = 4;
                        break;
                    case 3:
                        i2 = 2;
                        this.ColorUtils = i2;
                        break;
                    case 6:
                        this.ColorUtils = 1;
                        this.ColorUtilsCompanion |= 4;
                        break;
                    case 7:
                        this.ColorUtilsCompanion = 1 | this.ColorUtilsCompanion;
                        this.ColorUtils = 4;
                        break;
                }
                this.FlutterError = AudioAttributesImplBase.IsEnabledMessage(i);
                return this;
            }
            throw new IllegalArgumentException("STREAM_ACCESSIBILITY is not a legacy stream type that was used for audio playback");
        }

        Builder() {
        }

        @Override // androidx.media.AudioAttributesImpl.Builder
        public AudioAttributesImpl IsEnabledMessageCompanion() {
            return new AudioAttributesImplBase(this.ColorUtils, this.ColorUtilsCompanion, this.FlutterError, this.IsEnabledMessageCompanion);
        }

        @Override // androidx.media.AudioAttributesImpl.Builder
        public /* bridge */ /* synthetic */ AudioAttributesImpl.Builder ColorUtilsCompanion(int i) {
            if (i != 0 && i != 1 && i != 2 && i != 3 && i != 4) {
                i = 0;
            }
            this.ColorUtils = i;
            return this;
        }

        @Override // androidx.media.AudioAttributesImpl.Builder
        public /* bridge */ /* synthetic */ AudioAttributesImpl.Builder IsEnabledMessageCompanion(int i) {
            this.ColorUtilsCompanion = (i & AnalyticsListener.EVENT_DRM_KEYS_LOADED) | this.ColorUtilsCompanion;
            return this;
        }

        @Override // androidx.media.AudioAttributesImpl.Builder
        public /* bridge */ /* synthetic */ AudioAttributesImpl.Builder FlutterError(int i) {
            switch (i) {
                case 0:
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                case 11:
                case 12:
                case 13:
                case 14:
                case 15:
                    break;
                case 16:
                    i = 12;
                    break;
                default:
                    i = 0;
                    break;
            }
            this.FlutterError = i;
            return this;
        }
    }
}
