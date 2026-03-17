package androidx.media;

import android.media.AudioAttributes;
import androidx.media.AudioAttributesImpl;

/* JADX INFO: loaded from: classes6.dex */
public class AudioAttributesImplApi21 implements AudioAttributesImpl {
    public AudioAttributes FlutterError;
    public int IsEnabledMessage;

    public AudioAttributesImplApi21() {
        this.IsEnabledMessage = -1;
    }

    AudioAttributesImplApi21(AudioAttributes audioAttributes) {
        this(audioAttributes, -1);
    }

    AudioAttributesImplApi21(AudioAttributes audioAttributes, int i) {
        this.FlutterError = audioAttributes;
        this.IsEnabledMessage = i;
    }

    @Override // androidx.media.AudioAttributesImpl
    public int ColorUtilsCompanion() {
        int i = this.IsEnabledMessage;
        return i != -1 ? i : AudioAttributesCompat.FlutterError(false, FlutterError(), IsEnabledMessage());
    }

    public int IsEnabledMessage() {
        return this.FlutterError.getUsage();
    }

    public int FlutterError() {
        return this.FlutterError.getFlags();
    }

    public int hashCode() {
        return this.FlutterError.hashCode();
    }

    public boolean equals(Object obj) {
        if (obj instanceof AudioAttributesImplApi21) {
            return this.FlutterError.equals(((AudioAttributesImplApi21) obj).FlutterError);
        }
        return false;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("AudioAttributesCompat: audioattributes=");
        sb.append(this.FlutterError);
        return sb.toString();
    }

    static class Builder implements AudioAttributesImpl.Builder {
        final AudioAttributes.Builder ColorUtils = new AudioAttributes.Builder();

        Builder() {
        }

        @Override // androidx.media.AudioAttributesImpl.Builder
        public AudioAttributesImpl IsEnabledMessageCompanion() {
            return new AudioAttributesImplApi21(this.ColorUtils.build());
        }

        @Override // androidx.media.AudioAttributesImpl.Builder
        /* JADX INFO: renamed from: ToggleMessage, reason: merged with bridge method [inline-methods] */
        public Builder FlutterError(int i) {
            if (i == 16) {
                i = 12;
            }
            this.ColorUtils.setUsage(i);
            return this;
        }

        @Override // androidx.media.AudioAttributesImpl.Builder
        /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
        public Builder ColorUtilsCompanion(int i) {
            this.ColorUtils.setContentType(i);
            return this;
        }

        @Override // androidx.media.AudioAttributesImpl.Builder
        /* JADX INFO: renamed from: ToggleMessageCompanion, reason: merged with bridge method [inline-methods] */
        public Builder IsEnabledMessageCompanion(int i) {
            this.ColorUtils.setFlags(i);
            return this;
        }

        @Override // androidx.media.AudioAttributesImpl.Builder
        /* JADX INFO: renamed from: WakelockPlusApi, reason: merged with bridge method [inline-methods] */
        public Builder ColorUtils(int i) {
            this.ColorUtils.setLegacyStreamType(i);
            return this;
        }
    }

    @Override // androidx.media.AudioAttributesImpl
    public Object ColorUtils() {
        return this.FlutterError;
    }
}
