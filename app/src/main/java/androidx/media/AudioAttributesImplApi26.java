package androidx.media;

import android.media.AudioAttributes;
import androidx.media.AudioAttributesImplApi21;

/* JADX INFO: loaded from: classes6.dex */
public class AudioAttributesImplApi26 extends AudioAttributesImplApi21 {
    public AudioAttributesImplApi26() {
    }

    AudioAttributesImplApi26(AudioAttributes audioAttributes) {
        super(audioAttributes, -1);
    }

    static class Builder extends AudioAttributesImplApi21.Builder {
        Builder() {
        }

        @Override // androidx.media.AudioAttributesImplApi21.Builder, androidx.media.AudioAttributesImpl.Builder
        public AudioAttributesImpl IsEnabledMessageCompanion() {
            return new AudioAttributesImplApi26(this.ColorUtils.build());
        }

        @Override // androidx.media.AudioAttributesImplApi21.Builder
        /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: merged with bridge method [inline-methods] */
        public Builder FlutterError(int i) {
            this.ColorUtils.setUsage(i);
            return this;
        }
    }
}
