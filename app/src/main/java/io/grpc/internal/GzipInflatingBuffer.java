package io.grpc.internal;

import com.google.common.base.Preconditions;
import io.flutter.embedding.android.KeyboardMap;
import java.io.Closeable;
import java.util.zip.CRC32;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import java.util.zip.ZipException;

/* JADX INFO: loaded from: classes5.dex */
class GzipInflatingBuffer implements Closeable {
    int ColorUtils;
    Inflater WakelockPlusApi;
    private long WakelockPlusApiCodec;
    int WakelockPlusApiCompanion;
    int WakelockPlusApiCompanionExternalSyntheticLambda1;
    int WakelockPlusApiCompanioncodec2;
    final CompositeReadableBuffer ToggleMessageCompanion = new CompositeReadableBuffer();
    final CRC32 ColorUtilsCompanion = new CRC32();
    final GzipMetadataReader Messages_gKt = new GzipMetadataReader(this, 0);
    final byte[] ToggleMessage = new byte[512];
    State ArtificialStackFrames = State.HEADER;
    boolean IsEnabledMessage = false;
    int FlutterError = 0;
    int IsEnabledMessageCompanion = 0;
    boolean WakelockPlusApiCompanionExternalSyntheticLambda0 = true;

    enum State {
        HEADER,
        HEADER_EXTRA_LEN,
        HEADER_EXTRA,
        HEADER_NAME,
        HEADER_COMMENT,
        HEADER_CRC,
        INITIALIZE_INFLATER,
        INFLATING,
        INFLATER_NEEDS_INPUT,
        TRAILER
    }

    GzipInflatingBuffer() {
    }

    static /* synthetic */ int ColorUtilsCompanion(GzipInflatingBuffer gzipInflatingBuffer, int i) {
        int i2 = gzipInflatingBuffer.WakelockPlusApiCompanionExternalSyntheticLambda1 + i;
        gzipInflatingBuffer.WakelockPlusApiCompanionExternalSyntheticLambda1 = i2;
        return i2;
    }

    static /* synthetic */ int IsEnabledMessageCompanion(GzipInflatingBuffer gzipInflatingBuffer, int i) {
        int i2 = gzipInflatingBuffer.FlutterError + i;
        gzipInflatingBuffer.FlutterError = i2;
        return i2;
    }

    class GzipMetadataReader {
        private GzipMetadataReader() {
        }

        /* synthetic */ GzipMetadataReader(GzipInflatingBuffer gzipInflatingBuffer, byte b) {
            this();
        }

        static /* synthetic */ int ColorUtilsCompanion(GzipMetadataReader gzipMetadataReader) {
            return (GzipInflatingBuffer.this.WakelockPlusApiCompanioncodec2 - GzipInflatingBuffer.this.WakelockPlusApiCompanionExternalSyntheticLambda1) + GzipInflatingBuffer.this.ToggleMessageCompanion.IsEnabledMessage;
        }

        static /* synthetic */ void FlutterError(GzipMetadataReader gzipMetadataReader, int i) {
            int i2;
            int i3 = GzipInflatingBuffer.this.WakelockPlusApiCompanioncodec2 - GzipInflatingBuffer.this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            if (i3 > 0) {
                int iMin = Math.min(i3, i);
                GzipInflatingBuffer.this.ColorUtilsCompanion.update(GzipInflatingBuffer.this.ToggleMessage, GzipInflatingBuffer.this.WakelockPlusApiCompanionExternalSyntheticLambda1, iMin);
                GzipInflatingBuffer.ColorUtilsCompanion(GzipInflatingBuffer.this, iMin);
                i2 = i - iMin;
            } else {
                i2 = i;
            }
            if (i2 > 0) {
                byte[] bArr = new byte[512];
                int i4 = 0;
                while (i4 < i2) {
                    int iMin2 = Math.min(i2 - i4, 512);
                    GzipInflatingBuffer.this.ToggleMessageCompanion.ColorUtils(CompositeReadableBuffer.ColorUtilsCompanion, iMin2, bArr, 0);
                    GzipInflatingBuffer.this.ColorUtilsCompanion.update(bArr, 0, iMin2);
                    i4 += iMin2;
                }
            }
            GzipInflatingBuffer.IsEnabledMessageCompanion(GzipInflatingBuffer.this, i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int IsEnabledMessage() {
            int iIsEnabledMessageCompanion;
            if (GzipInflatingBuffer.this.WakelockPlusApiCompanioncodec2 - GzipInflatingBuffer.this.WakelockPlusApiCompanionExternalSyntheticLambda1 > 0) {
                iIsEnabledMessageCompanion = GzipInflatingBuffer.this.ToggleMessage[GzipInflatingBuffer.this.WakelockPlusApiCompanionExternalSyntheticLambda1] & 255;
                GzipInflatingBuffer.ColorUtilsCompanion(GzipInflatingBuffer.this, 1);
            } else {
                iIsEnabledMessageCompanion = GzipInflatingBuffer.this.ToggleMessageCompanion.IsEnabledMessageCompanion();
            }
            GzipInflatingBuffer.this.ColorUtilsCompanion.update(iIsEnabledMessageCompanion);
            GzipInflatingBuffer.IsEnabledMessageCompanion(GzipInflatingBuffer.this, 1);
            return iIsEnabledMessageCompanion;
        }

        static /* synthetic */ boolean ColorUtils(GzipMetadataReader gzipMetadataReader) {
            while ((GzipInflatingBuffer.this.WakelockPlusApiCompanioncodec2 - GzipInflatingBuffer.this.WakelockPlusApiCompanionExternalSyntheticLambda1) + GzipInflatingBuffer.this.ToggleMessageCompanion.IsEnabledMessage > 0) {
                if (gzipMetadataReader.IsEnabledMessage() == 0) {
                    return true;
                }
            }
            return false;
        }

        static /* synthetic */ long FlutterError(GzipMetadataReader gzipMetadataReader) {
            return ((long) (gzipMetadataReader.IsEnabledMessage() | (gzipMetadataReader.IsEnabledMessage() << 8))) | (((long) ((gzipMetadataReader.IsEnabledMessage() << 8) | gzipMetadataReader.IsEnabledMessage())) << 16);
        }

        static /* synthetic */ int IsEnabledMessageCompanion(GzipMetadataReader gzipMetadataReader) {
            return (gzipMetadataReader.IsEnabledMessage() << 8) | gzipMetadataReader.IsEnabledMessage();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.IsEnabledMessage) {
            return;
        }
        this.IsEnabledMessage = true;
        this.ToggleMessageCompanion.close();
        Inflater inflater = this.WakelockPlusApi;
        if (inflater != null) {
            inflater.end();
            this.WakelockPlusApi = null;
        }
    }

    /* JADX INFO: renamed from: io.grpc.internal.GzipInflatingBuffer$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] ColorUtils;

        static {
            int[] iArr = new int[State.values().length];
            ColorUtils = iArr;
            try {
                iArr[State.HEADER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                ColorUtils[State.HEADER_EXTRA_LEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                ColorUtils[State.HEADER_EXTRA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                ColorUtils[State.HEADER_NAME.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                ColorUtils[State.HEADER_COMMENT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                ColorUtils[State.HEADER_CRC.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                ColorUtils[State.INITIALIZE_INFLATER.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                ColorUtils[State.INFLATING.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                ColorUtils[State.INFLATER_NEEDS_INPUT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                ColorUtils[State.TRAILER.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    final int IsEnabledMessage(byte[] bArr, int i, int i2) throws ZipException, DataFormatException {
        Preconditions.checkState(this.WakelockPlusApi != null, "inflater is null");
        try {
            int totalIn = this.WakelockPlusApi.getTotalIn();
            int iInflate = this.WakelockPlusApi.inflate(bArr, i, i2);
            int totalIn2 = this.WakelockPlusApi.getTotalIn() - totalIn;
            this.FlutterError += totalIn2;
            this.IsEnabledMessageCompanion += totalIn2;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 += totalIn2;
            this.ColorUtilsCompanion.update(bArr, i, iInflate);
            if (this.WakelockPlusApi.finished()) {
                this.WakelockPlusApiCodec = this.WakelockPlusApi.getBytesWritten() & KeyboardMap.kValueMask;
                this.ArtificialStackFrames = State.TRAILER;
            } else if (this.WakelockPlusApi.needsInput()) {
                this.ArtificialStackFrames = State.INFLATER_NEEDS_INPUT;
            }
            return iInflate;
        } catch (DataFormatException e) {
            StringBuilder sb = new StringBuilder("Inflater data format exception: ");
            sb.append(e.getMessage());
            throw new DataFormatException(sb.toString());
        }
    }

    final boolean FlutterError() throws ZipException {
        if (this.WakelockPlusApi != null && GzipMetadataReader.ColorUtilsCompanion(this.Messages_gKt) <= 18) {
            this.WakelockPlusApi.end();
            this.WakelockPlusApi = null;
        }
        if (GzipMetadataReader.ColorUtilsCompanion(this.Messages_gKt) < 8) {
            return false;
        }
        if (this.ColorUtilsCompanion.getValue() != GzipMetadataReader.FlutterError(this.Messages_gKt) || this.WakelockPlusApiCodec != GzipMetadataReader.FlutterError(this.Messages_gKt)) {
            throw new ZipException("Corrupt GZIP trailer");
        }
        this.ColorUtilsCompanion.reset();
        this.ArtificialStackFrames = State.HEADER;
        return true;
    }
}
