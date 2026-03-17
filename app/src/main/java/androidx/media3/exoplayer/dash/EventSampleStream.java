package androidx.media3.exoplayer.dash;

import androidx.media3.common.Format;
import androidx.media3.common.util.Util;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.FormatHolder;
import androidx.media3.exoplayer.dash.manifest.EventStream;
import androidx.media3.exoplayer.source.SampleStream;
import androidx.media3.extractor.metadata.emsg.EventMessageEncoder;
import com.appsamurai.storyly.exoplayer2.common.C;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
final class EventSampleStream implements SampleStream {
    private int ColorUtils;
    private boolean ColorUtilsCompanion;
    EventStream FlutterError;
    private long[] IsEnabledMessageCompanion;
    private boolean ToggleMessage;
    private final Format ToggleMessageCompanion;
    private final EventMessageEncoder IsEnabledMessage = new EventMessageEncoder();
    private long WakelockPlusApiCompanion = C.TIME_UNSET;

    @Override // androidx.media3.exoplayer.source.SampleStream
    public final boolean C_() {
        return true;
    }

    @Override // androidx.media3.exoplayer.source.SampleStream
    public final void D_() throws IOException {
    }

    public EventSampleStream(EventStream eventStream, Format format, boolean z) {
        this.ToggleMessageCompanion = format;
        this.FlutterError = eventStream;
        this.IsEnabledMessageCompanion = eventStream.ColorUtils;
        ColorUtilsCompanion(eventStream, z);
    }

    public final void ColorUtilsCompanion(EventStream eventStream, boolean z) {
        int i = this.ColorUtils;
        long j = i == 0 ? -9223372036854775807L : this.IsEnabledMessageCompanion[i - 1];
        this.ColorUtilsCompanion = z;
        this.FlutterError = eventStream;
        long[] jArr = eventStream.ColorUtils;
        this.IsEnabledMessageCompanion = jArr;
        long j2 = this.WakelockPlusApiCompanion;
        if (j2 != C.TIME_UNSET) {
            ColorUtilsCompanion(j2);
        } else if (j != C.TIME_UNSET) {
            this.ColorUtils = Util.ColorUtils(jArr, j, false);
        }
    }

    public final void ColorUtilsCompanion(long j) {
        int iColorUtils = Util.ColorUtils(this.IsEnabledMessageCompanion, j, true);
        this.ColorUtils = iColorUtils;
        if (!this.ColorUtilsCompanion || iColorUtils != this.IsEnabledMessageCompanion.length) {
            j = C.TIME_UNSET;
        }
        this.WakelockPlusApiCompanion = j;
    }

    @Override // androidx.media3.exoplayer.source.SampleStream
    public final int ColorUtilsCompanion(FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, int i) {
        int i2 = this.ColorUtils;
        boolean z = i2 == this.IsEnabledMessageCompanion.length;
        if (!z || this.ColorUtilsCompanion) {
            if ((i & 2) != 0 || !this.ToggleMessage) {
                formatHolder.IsEnabledMessageCompanion = this.ToggleMessageCompanion;
                this.ToggleMessage = true;
                return -5;
            }
            if (z) {
                return -3;
            }
            if ((i & 1) == 0) {
                this.ColorUtils = i2 + 1;
            }
            if ((i & 4) == 0) {
                byte[] bArrIsEnabledMessage = this.IsEnabledMessage.IsEnabledMessage(this.FlutterError.IsEnabledMessageCompanion[i2]);
                decoderInputBuffer.ColorUtilsCompanion(bArrIsEnabledMessage.length);
                decoderInputBuffer.IsEnabledMessageCompanion.put(bArrIsEnabledMessage);
            }
            decoderInputBuffer.ToggleMessage = this.IsEnabledMessageCompanion[i2];
            decoderInputBuffer.IsEnabledMessage = 1;
            return -4;
        }
        decoderInputBuffer.IsEnabledMessage = 4;
        return -4;
    }

    @Override // androidx.media3.exoplayer.source.SampleStream
    public final int FlutterError(long j) {
        int iMax = Math.max(this.ColorUtils, Util.ColorUtils(this.IsEnabledMessageCompanion, j, true));
        int i = this.ColorUtils;
        this.ColorUtils = iMax;
        return iMax - i;
    }
}
