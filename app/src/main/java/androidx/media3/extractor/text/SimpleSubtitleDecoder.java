package androidx.media3.extractor.text;

import androidx.media3.common.util.Assertions;
import androidx.media3.decoder.DecoderException;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.decoder.DecoderOutputBuffer;
import androidx.media3.decoder.SimpleDecoder;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes6.dex */
public abstract class SimpleSubtitleDecoder extends SimpleDecoder<SubtitleInputBuffer, SubtitleOutputBuffer, SubtitleDecoderException> implements SubtitleDecoder {
    private final String IsEnabledMessageCompanion;

    protected abstract Subtitle IsEnabledMessage(byte[] bArr, int i, boolean z) throws SubtitleDecoderException;

    @Override // androidx.media3.extractor.text.SubtitleDecoder
    public final void IsEnabledMessageCompanion(long j) {
    }

    public SimpleSubtitleDecoder(String str) {
        super(new SubtitleInputBuffer[2], new SubtitleOutputBuffer[2]);
        this.IsEnabledMessageCompanion = str;
        WakelockPlusApiCompanion();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // androidx.media3.decoder.SimpleDecoder
    /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
    public SubtitleDecoderException IsEnabledMessageCompanion(SubtitleInputBuffer subtitleInputBuffer, SubtitleOutputBuffer subtitleOutputBuffer, boolean z) {
        try {
            ByteBuffer byteBuffer = (ByteBuffer) Assertions.FlutterError(subtitleInputBuffer.IsEnabledMessageCompanion);
            subtitleOutputBuffer.ColorUtilsCompanion(subtitleInputBuffer.ToggleMessage, IsEnabledMessage(byteBuffer.array(), byteBuffer.limit(), z), subtitleInputBuffer.WakelockPlusApi);
            subtitleOutputBuffer.IsEnabledMessageCompanion = false;
            return null;
        } catch (SubtitleDecoderException e) {
            return e;
        }
    }

    @Override // androidx.media3.decoder.SimpleDecoder
    public final /* synthetic */ DecoderInputBuffer ColorUtilsCompanion() {
        return new SubtitleInputBuffer();
    }

    @Override // androidx.media3.decoder.SimpleDecoder
    public final /* synthetic */ DecoderOutputBuffer WakelockPlusApi() {
        return new SubtitleOutputBuffer() { // from class: androidx.media3.extractor.text.SimpleSubtitleDecoder.1
            @Override // androidx.media3.decoder.DecoderOutputBuffer
            public final void ColorUtilsCompanion() {
                SimpleSubtitleDecoder.this.FlutterError(this);
            }
        };
    }

    @Override // androidx.media3.decoder.SimpleDecoder
    public final /* synthetic */ DecoderException IsEnabledMessage(Throwable th) {
        return new SubtitleDecoderException("Unexpected decode error", th);
    }
}
