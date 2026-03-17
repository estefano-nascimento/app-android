package androidx.media3.exoplayer.metadata;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.media3.common.Format;
import androidx.media3.common.Metadata;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.BaseRenderer;
import androidx.media3.exoplayer.FormatHolder;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.extractor.metadata.MetadataDecoder;
import androidx.media3.extractor.metadata.MetadataInputBuffer;
import com.appsamurai.storyly.exoplayer2.common.C;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import org.checkerframework.dataflow.qual.SideEffectFree;

/* JADX INFO: loaded from: classes6.dex */
public final class MetadataRenderer extends BaseRenderer implements Handler.Callback {
    private MetadataDecoder ColorUtils;
    private final MetadataInputBuffer FlutterError;
    private boolean IsEnabledMessage;
    private final MetadataDecoderFactory IsEnabledMessageCompanion;
    private boolean Messages_gKt;
    private final Handler ToggleMessage;
    private final boolean ToggleMessageCompanion;
    private long WakelockPlusApi;
    private final MetadataOutput WakelockPlusApiCompanion;
    private Metadata WakelockPlusApiCompanionExternalSyntheticLambda0;
    private long WakelockPlusApiCompanioncodec2;

    @Override // androidx.media3.exoplayer.Renderer
    public final boolean IEngagementSignalsCallback_Parcel() {
        return true;
    }

    public MetadataRenderer(MetadataOutput metadataOutput, Looper looper) {
        this(metadataOutput, looper, MetadataDecoderFactory.ColorUtilsCompanion);
    }

    private MetadataRenderer(MetadataOutput metadataOutput, Looper looper, MetadataDecoderFactory metadataDecoderFactory) {
        this(metadataOutput, looper, metadataDecoderFactory, (byte) 0);
    }

    private MetadataRenderer(MetadataOutput metadataOutput, Looper looper, MetadataDecoderFactory metadataDecoderFactory, byte b) {
        super(5);
        this.WakelockPlusApiCompanion = (MetadataOutput) Assertions.FlutterError(metadataOutput);
        this.ToggleMessage = looper == null ? null : Util.FlutterError(looper, this);
        this.IsEnabledMessageCompanion = (MetadataDecoderFactory) Assertions.FlutterError(metadataDecoderFactory);
        this.ToggleMessageCompanion = false;
        this.FlutterError = new MetadataInputBuffer();
        this.WakelockPlusApi = C.TIME_UNSET;
    }

    @Override // androidx.media3.exoplayer.RendererCapabilities
    public final int IsEnabledMessage(Format format) {
        if (this.IsEnabledMessageCompanion.IsEnabledMessage(format)) {
            return RendererCapabilities.CC.ColorUtilsCompanion(format.ITrustedWebActivityCallback == 0 ? 4 : 2);
        }
        return RendererCapabilities.CC.ColorUtilsCompanion(0);
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    public final void ColorUtilsCompanion(Format[] formatArr, long j, long j2, MediaSource.MediaPeriodId mediaPeriodId) {
        this.ColorUtils = this.IsEnabledMessageCompanion.ColorUtils(formatArr[0]);
        Metadata metadata = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        if (metadata != null) {
            long j3 = (metadata.presentationTimeUs + this.WakelockPlusApi) - j2;
            if (metadata.presentationTimeUs != j3) {
                metadata = new Metadata(j3, metadata.entries);
            }
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = metadata;
        }
        this.WakelockPlusApi = j2;
    }

    @Override // androidx.media3.exoplayer.Renderer
    public final void ColorUtilsCompanion(long j, long j2) {
        boolean z;
        do {
            z = false;
            if (!this.IsEnabledMessage && this.WakelockPlusApiCompanionExternalSyntheticLambda0 == null) {
                this.FlutterError.FlutterError();
                FormatHolder formatHolderToggleMessage = ToggleMessage();
                int iColorUtils = ColorUtils(formatHolderToggleMessage, this.FlutterError, 0);
                if (iColorUtils == -4) {
                    if ((this.FlutterError.IsEnabledMessage & 4) == 4) {
                        this.IsEnabledMessage = true;
                    } else if (this.FlutterError.ToggleMessage >= WakelockPlusApiCompanion()) {
                        this.FlutterError.WakelockPlusApi = this.WakelockPlusApiCompanioncodec2;
                        MetadataInputBuffer metadataInputBuffer = this.FlutterError;
                        ByteBuffer byteBuffer = metadataInputBuffer.IsEnabledMessageCompanion;
                        if (byteBuffer != null) {
                            byteBuffer.flip();
                        }
                        ByteBuffer byteBuffer2 = metadataInputBuffer.FlutterError;
                        if (byteBuffer2 != null) {
                            byteBuffer2.flip();
                        }
                        Metadata metadataColorUtilsCompanion = ((MetadataDecoder) Util.ColorUtilsCompanion(this.ColorUtils)).ColorUtilsCompanion(this.FlutterError);
                        if (metadataColorUtilsCompanion != null) {
                            ArrayList arrayList = new ArrayList(metadataColorUtilsCompanion.entries.length);
                            FlutterError(metadataColorUtilsCompanion, arrayList);
                            if (!arrayList.isEmpty()) {
                                this.WakelockPlusApiCompanionExternalSyntheticLambda0 = new Metadata(IsEnabledMessage(this.FlutterError.ToggleMessage), arrayList);
                            }
                        }
                    }
                } else if (iColorUtils == -5) {
                    this.WakelockPlusApiCompanioncodec2 = ((Format) Assertions.FlutterError(formatHolderToggleMessage.IsEnabledMessageCompanion)).MediaBrowserCompat;
                }
            }
            Metadata metadata = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
            if (metadata != null && (this.ToggleMessageCompanion || metadata.presentationTimeUs <= IsEnabledMessage(j))) {
                Metadata metadata2 = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
                Handler handler = this.ToggleMessage;
                if (handler != null) {
                    handler.obtainMessage(1, metadata2).sendToTarget();
                } else {
                    this.WakelockPlusApiCompanion.onMetadata(metadata2);
                }
                this.WakelockPlusApiCompanionExternalSyntheticLambda0 = null;
                z = true;
            }
            if (this.IsEnabledMessage && this.WakelockPlusApiCompanionExternalSyntheticLambda0 == null) {
                this.Messages_gKt = true;
            }
        } while (z);
    }

    private void FlutterError(Metadata metadata, List<Metadata.Entry> list) {
        for (int i = 0; i < metadata.entries.length; i++) {
            Format formatColorUtils = metadata.entries[i].ColorUtils();
            if (formatColorUtils != null && this.IsEnabledMessageCompanion.IsEnabledMessage(formatColorUtils)) {
                MetadataDecoder metadataDecoderColorUtils = this.IsEnabledMessageCompanion.ColorUtils(formatColorUtils);
                byte[] bArr = (byte[]) Assertions.FlutterError(metadata.entries[i].ColorUtilsCompanion());
                this.FlutterError.FlutterError();
                this.FlutterError.ColorUtilsCompanion(bArr.length);
                ((ByteBuffer) Util.ColorUtilsCompanion(this.FlutterError.IsEnabledMessageCompanion)).put(bArr);
                MetadataInputBuffer metadataInputBuffer = this.FlutterError;
                ByteBuffer byteBuffer = metadataInputBuffer.IsEnabledMessageCompanion;
                if (byteBuffer != null) {
                    byteBuffer.flip();
                }
                ByteBuffer byteBuffer2 = metadataInputBuffer.FlutterError;
                if (byteBuffer2 != null) {
                    byteBuffer2.flip();
                }
                Metadata metadataColorUtilsCompanion = metadataDecoderColorUtils.ColorUtilsCompanion(this.FlutterError);
                if (metadataColorUtilsCompanion != null) {
                    FlutterError(metadataColorUtilsCompanion, list);
                }
            } else {
                list.add(metadata.entries[i]);
            }
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            this.WakelockPlusApiCompanion.onMetadata((Metadata) message.obj);
            return true;
        }
        throw new IllegalStateException();
    }

    @SideEffectFree
    private long IsEnabledMessage(long j) {
        Assertions.FlutterError(j != C.TIME_UNSET);
        Assertions.FlutterError(this.WakelockPlusApi != C.TIME_UNSET);
        return j - this.WakelockPlusApi;
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    public final void ColorUtils(long j, boolean z) {
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = null;
        this.IsEnabledMessage = false;
        this.Messages_gKt = false;
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    public final void CoroutineDebuggingKt() {
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = null;
        this.ColorUtils = null;
        this.WakelockPlusApi = C.TIME_UNSET;
    }

    @Override // androidx.media3.exoplayer.Renderer
    public final boolean IPostMessageServiceDefault() {
        return this.Messages_gKt;
    }

    @Override // androidx.media3.exoplayer.Renderer, androidx.media3.exoplayer.RendererCapabilities
    public final String IPostMessageService() {
        return "MetadataRenderer";
    }
}
