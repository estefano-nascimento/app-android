package androidx.media3.exoplayer.dash;

import android.os.Handler;
import android.os.Message;
import androidx.media3.common.DataReader;
import androidx.media3.common.Format;
import androidx.media3.common.Metadata;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.FormatHolder;
import androidx.media3.exoplayer.dash.manifest.DashManifest;
import androidx.media3.exoplayer.source.SampleQueue;
import androidx.media3.exoplayer.upstream.Allocator;
import androidx.media3.extractor.TrackOutput;
import androidx.media3.extractor.metadata.MetadataInputBuffer;
import androidx.media3.extractor.metadata.emsg.EventMessage;
import androidx.media3.extractor.metadata.emsg.EventMessageDecoder;
import com.appsamurai.storyly.exoplayer2.common.C;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes6.dex */
public final class PlayerEmsgHandler implements Handler.Callback {
    long ColorUtils;
    final Allocator FlutterError;
    boolean IsEnabledMessage;
    boolean IsEnabledMessageCompanion;
    final PlayerEmsgCallback ToggleMessage;
    DashManifest ToggleMessageCompanion;
    boolean WakelockPlusApiCompanion;
    final TreeMap<Long, Long> WakelockPlusApi = new TreeMap<>();
    final Handler ColorUtilsCompanion = Util.ColorUtils(this);
    private final EventMessageDecoder Messages_gKt = new EventMessageDecoder();

    public interface PlayerEmsgCallback {
        void ColorUtilsCompanion();

        void ColorUtilsCompanion(long j);
    }

    public PlayerEmsgHandler(DashManifest dashManifest, PlayerEmsgCallback playerEmsgCallback, Allocator allocator) {
        this.ToggleMessageCompanion = dashManifest;
        this.ToggleMessage = playerEmsgCallback;
        this.FlutterError = allocator;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (this.WakelockPlusApiCompanion) {
            return true;
        }
        if (message.what != 1) {
            return false;
        }
        ManifestExpiryEventInfo manifestExpiryEventInfo = (ManifestExpiryEventInfo) message.obj;
        long j = manifestExpiryEventInfo.ColorUtils;
        long j2 = manifestExpiryEventInfo.FlutterError;
        Long l = this.WakelockPlusApi.get(Long.valueOf(j2));
        if (l == null || l.longValue() > j) {
            this.WakelockPlusApi.put(Long.valueOf(j2), Long.valueOf(j));
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long FlutterError(EventMessage eventMessage) {
        try {
            return Util.WakelockPlusApiCompanion(Util.IsEnabledMessage(eventMessage.messageData));
        } catch (ParserException unused) {
            return C.TIME_UNSET;
        }
    }

    public final class PlayerTrackEmsgHandler implements TrackOutput {
        final SampleQueue ColorUtils;
        private final FormatHolder IsEnabledMessage = new FormatHolder();
        private final MetadataInputBuffer IsEnabledMessageCompanion = new MetadataInputBuffer();
        long FlutterError = C.TIME_UNSET;

        PlayerTrackEmsgHandler(Allocator allocator) {
            this.ColorUtils = SampleQueue.ColorUtils(allocator);
        }

        @Override // androidx.media3.extractor.TrackOutput
        public final void ColorUtilsCompanion(Format format) {
            this.ColorUtils.ColorUtilsCompanion(format);
        }

        @Override // androidx.media3.extractor.TrackOutput
        public final int FlutterError(DataReader dataReader, int i, boolean z, int i2) throws IOException {
            return this.ColorUtils.ColorUtils(dataReader, i, z);
        }

        @Override // androidx.media3.extractor.TrackOutput
        public final void IsEnabledMessage(ParsableByteArray parsableByteArray, int i, int i2) {
            this.ColorUtils.FlutterError(parsableByteArray, i);
        }

        @Override // androidx.media3.extractor.TrackOutput
        public final void ColorUtilsCompanion(long j, int i, int i2, int i3, TrackOutput.CryptoData cryptoData) {
            MetadataInputBuffer metadataInputBuffer;
            this.ColorUtils.ColorUtilsCompanion(j, i, i2, i3, cryptoData);
            while (this.ColorUtils.IsEnabledMessage(false)) {
                this.IsEnabledMessageCompanion.FlutterError();
                if (this.ColorUtils.FlutterError(this.IsEnabledMessage, (DecoderInputBuffer) this.IsEnabledMessageCompanion, 0, false) == -4) {
                    MetadataInputBuffer metadataInputBuffer2 = this.IsEnabledMessageCompanion;
                    ByteBuffer byteBuffer = metadataInputBuffer2.IsEnabledMessageCompanion;
                    if (byteBuffer != null) {
                        byteBuffer.flip();
                    }
                    ByteBuffer byteBuffer2 = metadataInputBuffer2.FlutterError;
                    if (byteBuffer2 != null) {
                        byteBuffer2.flip();
                    }
                    metadataInputBuffer = this.IsEnabledMessageCompanion;
                } else {
                    metadataInputBuffer = null;
                }
                if (metadataInputBuffer != null) {
                    long j2 = metadataInputBuffer.ToggleMessage;
                    Metadata metadataColorUtilsCompanion = PlayerEmsgHandler.this.Messages_gKt.ColorUtilsCompanion(metadataInputBuffer);
                    if (metadataColorUtilsCompanion != null) {
                        EventMessage eventMessage = (EventMessage) metadataColorUtilsCompanion.entries[0];
                        if (PlayerEmsgHandler.IsEnabledMessageCompanion(eventMessage.schemeIdUri, eventMessage.value)) {
                            long jFlutterError = PlayerEmsgHandler.FlutterError(eventMessage);
                            if (jFlutterError != C.TIME_UNSET) {
                                PlayerEmsgHandler.this.ColorUtilsCompanion.sendMessage(PlayerEmsgHandler.this.ColorUtilsCompanion.obtainMessage(1, new ManifestExpiryEventInfo(j2, jFlutterError)));
                            }
                        }
                    }
                }
            }
            this.ColorUtils.ColorUtilsCompanion();
        }

        @Override // androidx.media3.extractor.TrackOutput
        public final /* synthetic */ void FlutterError(ParsableByteArray parsableByteArray, int i) {
            TrackOutput.CC.ColorUtils(this, parsableByteArray, i);
        }

        @Override // androidx.media3.extractor.TrackOutput
        public final /* synthetic */ int ColorUtils(DataReader dataReader, int i, boolean z) {
            return TrackOutput.CC.IsEnabledMessage(this, dataReader, i, z);
        }
    }

    static final class ManifestExpiryEventInfo {
        public final long ColorUtils;
        public final long FlutterError;

        public ManifestExpiryEventInfo(long j, long j2) {
            this.ColorUtils = j;
            this.FlutterError = j2;
        }
    }

    static /* synthetic */ boolean IsEnabledMessageCompanion(String str, String str2) {
        return "urn:mpeg:dash:event:2012".equals(str) && ("1".equals(str2) || "2".equals(str2) || "3".equals(str2));
    }
}
