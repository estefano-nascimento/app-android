package androidx.media3.extractor.text.cea;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.decoder.DecoderOutputBuffer;
import androidx.media3.extractor.text.Subtitle;
import androidx.media3.extractor.text.SubtitleDecoder;
import androidx.media3.extractor.text.SubtitleDecoderException;
import androidx.media3.extractor.text.SubtitleInputBuffer;
import androidx.media3.extractor.text.SubtitleOutputBuffer;
import androidx.media3.extractor.text.cea.CeaDecoder;
import com.appsamurai.storyly.exoplayer2.common.C;
import java.util.ArrayDeque;
import java.util.PriorityQueue;

/* JADX INFO: loaded from: classes6.dex */
abstract class CeaDecoder implements SubtitleDecoder {
    private long ColorUtils;
    private CeaInputBuffer ColorUtilsCompanion;
    private long FlutterError;
    final ArrayDeque<SubtitleOutputBuffer> IsEnabledMessage;
    private final ArrayDeque<CeaInputBuffer> IsEnabledMessageCompanion = new ArrayDeque<>();
    private final PriorityQueue<CeaInputBuffer> Messages_gKt;
    private long ToggleMessage;

    @Override // androidx.media3.decoder.Decoder
    public void FlutterError() {
    }

    /* JADX WARN: Can't rename method to resolve collision */
    protected abstract void IsEnabledMessageCompanion(SubtitleInputBuffer subtitleInputBuffer);

    protected abstract Subtitle ToggleMessage();

    protected abstract boolean WakelockPlusApiCompanion();

    public CeaDecoder() {
        byte b = 0;
        for (int i = 0; i < 10; i++) {
            this.IsEnabledMessageCompanion.add(new CeaInputBuffer(b == true ? 1 : 0));
        }
        this.IsEnabledMessage = new ArrayDeque<>();
        for (int i2 = 0; i2 < 2; i2++) {
            this.IsEnabledMessage.add(new CeaOutputBuffer(new DecoderOutputBuffer.Owner() { // from class: androidx.media3.extractor.text.cea.CeaDecoder$$ExternalSyntheticLambda0
                @Override // androidx.media3.decoder.DecoderOutputBuffer.Owner
                public final void IsEnabledMessage(DecoderOutputBuffer decoderOutputBuffer) {
                    CeaDecoder ceaDecoder = this.FlutterError;
                    CeaDecoder.CeaOutputBuffer ceaOutputBuffer = (CeaDecoder.CeaOutputBuffer) decoderOutputBuffer;
                    ceaOutputBuffer.FlutterError();
                    ceaDecoder.IsEnabledMessage.add(ceaOutputBuffer);
                }
            }));
        }
        this.Messages_gKt = new PriorityQueue<>();
        this.FlutterError = C.TIME_UNSET;
    }

    @Override // androidx.media3.decoder.Decoder
    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: merged with bridge method [inline-methods] */
    public SubtitleInputBuffer IsEnabledMessageCompanion() throws SubtitleDecoderException {
        Assertions.FlutterError(this.ColorUtilsCompanion == null);
        if (this.IsEnabledMessageCompanion.isEmpty()) {
            return null;
        }
        CeaInputBuffer ceaInputBufferPollFirst = this.IsEnabledMessageCompanion.pollFirst();
        this.ColorUtilsCompanion = ceaInputBufferPollFirst;
        return ceaInputBufferPollFirst;
    }

    @Override // androidx.media3.decoder.Decoder
    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
    public void IsEnabledMessageCompanion(SubtitleInputBuffer subtitleInputBuffer) throws SubtitleDecoderException {
        Assertions.ColorUtilsCompanion(subtitleInputBuffer == this.ColorUtilsCompanion);
        CeaInputBuffer ceaInputBuffer = (CeaInputBuffer) subtitleInputBuffer;
        if (this.FlutterError == C.TIME_UNSET || ceaInputBuffer.ToggleMessage >= this.FlutterError) {
            long j = this.ToggleMessage;
            this.ToggleMessage = 1 + j;
            ceaInputBuffer.WakelockPlusApiCompanion = j;
            this.Messages_gKt.add(ceaInputBuffer);
        } else {
            ceaInputBuffer.FlutterError();
            this.IsEnabledMessageCompanion.add(ceaInputBuffer);
        }
        this.ColorUtilsCompanion = null;
    }

    @Override // androidx.media3.decoder.Decoder
    /* JADX INFO: renamed from: WakelockPlusApi, reason: merged with bridge method [inline-methods] */
    public SubtitleOutputBuffer ColorUtils() throws SubtitleDecoderException {
        if (this.IsEnabledMessage.isEmpty()) {
            return null;
        }
        while (!this.Messages_gKt.isEmpty() && ((CeaInputBuffer) Util.ColorUtilsCompanion(this.Messages_gKt.peek())).ToggleMessage <= this.ColorUtils) {
            CeaInputBuffer ceaInputBuffer = (CeaInputBuffer) Util.ColorUtilsCompanion(this.Messages_gKt.poll());
            if ((ceaInputBuffer.IsEnabledMessage & 4) == 4) {
                SubtitleOutputBuffer subtitleOutputBuffer = (SubtitleOutputBuffer) Util.ColorUtilsCompanion(this.IsEnabledMessage.pollFirst());
                subtitleOutputBuffer.IsEnabledMessage |= 4;
                ceaInputBuffer.FlutterError();
                this.IsEnabledMessageCompanion.add(ceaInputBuffer);
                return subtitleOutputBuffer;
            }
            IsEnabledMessageCompanion((SubtitleInputBuffer) ceaInputBuffer);
            if (WakelockPlusApiCompanion()) {
                Subtitle subtitleToggleMessage = ToggleMessage();
                SubtitleOutputBuffer subtitleOutputBuffer2 = (SubtitleOutputBuffer) Util.ColorUtilsCompanion(this.IsEnabledMessage.pollFirst());
                subtitleOutputBuffer2.ColorUtilsCompanion(ceaInputBuffer.ToggleMessage, subtitleToggleMessage, Long.MAX_VALUE);
                ceaInputBuffer.FlutterError();
                this.IsEnabledMessageCompanion.add(ceaInputBuffer);
                return subtitleOutputBuffer2;
            }
            ceaInputBuffer.FlutterError();
            this.IsEnabledMessageCompanion.add(ceaInputBuffer);
        }
        return null;
    }

    @Override // androidx.media3.decoder.Decoder
    public void IsEnabledMessage() {
        this.ToggleMessage = 0L;
        this.ColorUtils = 0L;
        while (!this.Messages_gKt.isEmpty()) {
            CeaInputBuffer ceaInputBuffer = (CeaInputBuffer) Util.ColorUtilsCompanion(this.Messages_gKt.poll());
            ceaInputBuffer.FlutterError();
            this.IsEnabledMessageCompanion.add(ceaInputBuffer);
        }
        CeaInputBuffer ceaInputBuffer2 = this.ColorUtilsCompanion;
        if (ceaInputBuffer2 != null) {
            ceaInputBuffer2.FlutterError();
            this.IsEnabledMessageCompanion.add(ceaInputBuffer2);
            this.ColorUtilsCompanion = null;
        }
    }

    static final class CeaInputBuffer extends SubtitleInputBuffer implements Comparable<CeaInputBuffer> {
        private long WakelockPlusApiCompanion;

        private CeaInputBuffer() {
        }

        /* synthetic */ CeaInputBuffer(byte b) {
            this();
        }

        @Override // java.lang.Comparable
        public final /* bridge */ /* synthetic */ int compareTo(CeaInputBuffer ceaInputBuffer) {
            CeaInputBuffer ceaInputBuffer2 = ceaInputBuffer;
            if (((this.IsEnabledMessage & 4) == 4) != ((ceaInputBuffer2.IsEnabledMessage & 4) == 4)) {
                return (this.IsEnabledMessage & 4) == 4 ? 1 : -1;
            }
            long j = this.ToggleMessage - ceaInputBuffer2.ToggleMessage;
            if (j == 0) {
                j = this.WakelockPlusApiCompanion - ceaInputBuffer2.WakelockPlusApiCompanion;
                if (j == 0) {
                    return 0;
                }
            }
            return j > 0 ? 1 : -1;
        }
    }

    static final class CeaOutputBuffer extends SubtitleOutputBuffer {
        private DecoderOutputBuffer.Owner<CeaOutputBuffer> ColorUtilsCompanion;

        public CeaOutputBuffer(DecoderOutputBuffer.Owner<CeaOutputBuffer> owner) {
            this.ColorUtilsCompanion = owner;
        }

        @Override // androidx.media3.decoder.DecoderOutputBuffer
        public final void ColorUtilsCompanion() {
            this.ColorUtilsCompanion.IsEnabledMessage(this);
        }
    }

    @Override // androidx.media3.extractor.text.SubtitleDecoder
    public void IsEnabledMessageCompanion(long j) {
        this.ColorUtils = j;
    }

    @Override // androidx.media3.decoder.Decoder
    public final void FlutterError(long j) {
        this.FlutterError = j;
    }

    protected final long Messages_gKt() {
        return this.ColorUtils;
    }
}
