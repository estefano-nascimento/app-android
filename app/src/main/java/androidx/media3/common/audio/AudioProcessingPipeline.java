package androidx.media3.common.audio;

import androidx.media3.common.audio.AudioProcessor;
import com.google.common.collect.ImmutableList;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class AudioProcessingPipeline {
    public final ImmutableList<AudioProcessor> ColorUtilsCompanion;
    public final List<AudioProcessor> FlutterError = new ArrayList();
    public ByteBuffer[] ColorUtils = new ByteBuffer[0];
    public AudioProcessor.AudioFormat IsEnabledMessage = AudioProcessor.AudioFormat.IsEnabledMessage;
    public AudioProcessor.AudioFormat Messages_gKt = AudioProcessor.AudioFormat.IsEnabledMessage;
    public boolean IsEnabledMessageCompanion = false;

    public AudioProcessingPipeline(ImmutableList<AudioProcessor> immutableList) {
        this.ColorUtilsCompanion = immutableList;
    }

    public final void FlutterError() {
        this.FlutterError.clear();
        this.IsEnabledMessage = this.Messages_gKt;
        int i = 0;
        this.IsEnabledMessageCompanion = false;
        for (int i2 = 0; i2 < this.ColorUtilsCompanion.size(); i2++) {
            AudioProcessor audioProcessor = this.ColorUtilsCompanion.get(i2);
            audioProcessor.ColorUtilsCompanion();
            if (audioProcessor.ColorUtils()) {
                this.FlutterError.add(audioProcessor);
            }
        }
        this.ColorUtils = new ByteBuffer[this.FlutterError.size()];
        while (true) {
            ByteBuffer[] byteBufferArr = this.ColorUtils;
            if (i > byteBufferArr.length - 1) {
                return;
            }
            byteBufferArr[i] = this.FlutterError.get(i).IsEnabledMessage();
            i++;
        }
    }

    public final ByteBuffer IsEnabledMessage() {
        if (!(!this.FlutterError.isEmpty())) {
            return AudioProcessor.IsEnabledMessageCompanion;
        }
        ByteBuffer byteBuffer = this.ColorUtils[r0.length - 1];
        if (byteBuffer.hasRemaining()) {
            return byteBuffer;
        }
        IsEnabledMessageCompanion(AudioProcessor.IsEnabledMessageCompanion);
        return this.ColorUtils[r0.length - 1];
    }

    public final boolean ColorUtilsCompanion() {
        if (this.IsEnabledMessageCompanion && this.FlutterError.get(this.ColorUtils.length - 1).FlutterError()) {
            ByteBuffer[] byteBufferArr = this.ColorUtils;
            if (!byteBufferArr[byteBufferArr.length - 1].hasRemaining()) {
                return true;
            }
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AudioProcessingPipeline)) {
            return false;
        }
        AudioProcessingPipeline audioProcessingPipeline = (AudioProcessingPipeline) obj;
        if (this.ColorUtilsCompanion.size() != audioProcessingPipeline.ColorUtilsCompanion.size()) {
            return false;
        }
        for (int i = 0; i < this.ColorUtilsCompanion.size(); i++) {
            if (this.ColorUtilsCompanion.get(i) != audioProcessingPipeline.ColorUtilsCompanion.get(i)) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        return this.ColorUtilsCompanion.hashCode();
    }

    public void IsEnabledMessageCompanion(ByteBuffer byteBuffer) {
        boolean z;
        ByteBuffer byteBuffer2;
        do {
            int i = 0;
            z = false;
            while (true) {
                ByteBuffer[] byteBufferArr = this.ColorUtils;
                boolean z2 = true;
                if (i > byteBufferArr.length - 1) {
                    break;
                }
                if (!byteBufferArr[i].hasRemaining()) {
                    AudioProcessor audioProcessor = this.FlutterError.get(i);
                    if (audioProcessor.FlutterError()) {
                        if (!this.ColorUtils[i].hasRemaining() && i < this.ColorUtils.length - 1) {
                            this.FlutterError.get(i + 1).IsEnabledMessageCompanion();
                        }
                    } else {
                        if (i > 0) {
                            byteBuffer2 = this.ColorUtils[i - 1];
                        } else {
                            byteBuffer2 = byteBuffer.hasRemaining() ? byteBuffer : AudioProcessor.IsEnabledMessageCompanion;
                        }
                        long jRemaining = byteBuffer2.remaining();
                        audioProcessor.IsEnabledMessage(byteBuffer2);
                        this.ColorUtils[i] = audioProcessor.IsEnabledMessage();
                        if (jRemaining - ((long) byteBuffer2.remaining()) <= 0 && !this.ColorUtils[i].hasRemaining()) {
                            z2 = false;
                        }
                        z |= z2;
                    }
                }
                i++;
            }
        } while (z);
    }
}
