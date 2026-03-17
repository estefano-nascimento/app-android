package io.grpc.okhttp;

import com.google.common.base.Preconditions;
import io.grpc.okhttp.internal.framed.FrameWriter;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import javax.annotation.Nullable;
import okio.Buffer;

/* JADX INFO: loaded from: classes5.dex */
class OutboundFlowController {
    private final FrameWriter ColorUtilsCompanion;
    private final Transport FlutterError;
    int ColorUtils = 65535;
    private final StreamState IsEnabledMessage = new StreamState(0, 65535, null);

    public interface Stream {
        void ColorUtilsCompanion(int i);
    }

    public interface Transport {
        StreamState[] IsEnabledMessageCompanion();
    }

    public OutboundFlowController(Transport transport, FrameWriter frameWriter) {
        this.FlutterError = (Transport) Preconditions.checkNotNull(transport, "transport");
        this.ColorUtilsCompanion = (FrameWriter) Preconditions.checkNotNull(frameWriter, "frameWriter");
    }

    public final boolean ColorUtils(int i) {
        if (i < 0) {
            StringBuilder sb = new StringBuilder("Invalid initial window size: ");
            sb.append(i);
            throw new IllegalArgumentException(sb.toString());
        }
        int i2 = i - this.ColorUtils;
        this.ColorUtils = i;
        for (StreamState streamState : this.FlutterError.IsEnabledMessageCompanion()) {
            streamState.IsEnabledMessageCompanion(i2);
        }
        return i2 > 0;
    }

    public final int ColorUtilsCompanion(@Nullable StreamState streamState, int i) {
        if (streamState == null) {
            int iIsEnabledMessageCompanion = this.IsEnabledMessage.IsEnabledMessageCompanion(i);
            ColorUtilsCompanion();
            return iIsEnabledMessageCompanion;
        }
        int iIsEnabledMessageCompanion2 = streamState.IsEnabledMessageCompanion(i);
        WriteStatus writeStatus = new WriteStatus((byte) 0);
        streamState.IsEnabledMessage(Math.min(streamState.WakelockPlusApi, OutboundFlowController.this.IsEnabledMessage.WakelockPlusApi), writeStatus);
        if (writeStatus.IsEnabledMessageCompanion > 0) {
            try {
                this.ColorUtilsCompanion.ColorUtils();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        return iIsEnabledMessageCompanion2;
    }

    public final void IsEnabledMessage(boolean z, StreamState streamState, Buffer buffer, boolean z2) {
        Preconditions.checkNotNull(buffer, "source");
        int iMin = Math.min(streamState.WakelockPlusApi, OutboundFlowController.this.IsEnabledMessage.WakelockPlusApi);
        boolean z3 = streamState.ColorUtils.size > 0;
        int i = (int) buffer.size;
        if (!z3 && iMin >= i) {
            streamState.IsEnabledMessage(buffer, i, z);
        } else {
            if (!z3 && iMin > 0) {
                streamState.IsEnabledMessage(buffer, iMin, false);
            }
            streamState.ColorUtils.write(buffer, (int) buffer.size);
            streamState.ColorUtilsCompanion = z | streamState.ColorUtilsCompanion;
        }
        if (z2) {
            try {
                this.ColorUtilsCompanion.ColorUtils();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public static void IsEnabledMessageCompanion(StreamState streamState, Runnable runnable) {
        Preconditions.checkNotNull(runnable, "noPendingDataRunnable");
        if (streamState.ColorUtils.size <= 0) {
            runnable.run();
        } else {
            Preconditions.checkState(streamState.IsEnabledMessage == null, "pending data notification already requested");
            streamState.IsEnabledMessage = runnable;
        }
    }

    public final void ColorUtilsCompanion() {
        byte b;
        StreamState[] streamStateArrIsEnabledMessageCompanion = this.FlutterError.IsEnabledMessageCompanion();
        Collections.shuffle(Arrays.asList(streamStateArrIsEnabledMessageCompanion));
        int i = this.IsEnabledMessage.WakelockPlusApi;
        int length = streamStateArrIsEnabledMessageCompanion.length;
        while (true) {
            b = 0;
            if (length <= 0 || i <= 0) {
                break;
            }
            int iCeil = (int) Math.ceil(i / length);
            int i2 = 0;
            for (int i3 = 0; i3 < length && i > 0; i3++) {
                StreamState streamState = streamStateArrIsEnabledMessageCompanion[i3];
                int iMin = Math.min(i, Math.min(Math.max(0, Math.min(streamState.WakelockPlusApi, (int) streamState.ColorUtils.size)) - streamState.IsEnabledMessageCompanion, iCeil));
                if (iMin > 0) {
                    streamState.IsEnabledMessageCompanion += iMin;
                    i -= iMin;
                }
                if (Math.max(0, Math.min(streamState.WakelockPlusApi, (int) streamState.ColorUtils.size)) - streamState.IsEnabledMessageCompanion > 0) {
                    streamStateArrIsEnabledMessageCompanion[i2] = streamState;
                    i2++;
                }
            }
            length = i2;
        }
        WriteStatus writeStatus = new WriteStatus(b);
        for (StreamState streamState2 : this.FlutterError.IsEnabledMessageCompanion()) {
            streamState2.IsEnabledMessage(streamState2.IsEnabledMessageCompanion, writeStatus);
            streamState2.IsEnabledMessageCompanion = 0;
        }
        if (writeStatus.IsEnabledMessageCompanion > 0) {
            try {
                this.ColorUtilsCompanion.ColorUtils();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    static final class WriteStatus {
        int IsEnabledMessageCompanion;

        private WriteStatus() {
        }

        /* synthetic */ WriteStatus(byte b) {
            this();
        }
    }

    public final class StreamState {
        final Buffer ColorUtils = new Buffer();
        boolean ColorUtilsCompanion = false;
        Runnable IsEnabledMessage;
        int IsEnabledMessageCompanion;
        private final Stream Messages_gKt;
        private final int ToggleMessageCompanion;
        int WakelockPlusApi;

        StreamState(int i, int i2, Stream stream) {
            this.ToggleMessageCompanion = i;
            this.WakelockPlusApi = i2;
            this.Messages_gKt = stream;
        }

        final int IsEnabledMessageCompanion(int i) {
            if (i <= 0 || Integer.MAX_VALUE - i >= this.WakelockPlusApi) {
                int i2 = this.WakelockPlusApi + i;
                this.WakelockPlusApi = i2;
                return i2;
            }
            StringBuilder sb = new StringBuilder("Window size overflow for stream: ");
            sb.append(this.ToggleMessageCompanion);
            throw new IllegalArgumentException(sb.toString());
        }

        final int IsEnabledMessage(int i, WriteStatus writeStatus) {
            Runnable runnable;
            int iMin = Math.min(i, Math.min(this.WakelockPlusApi, OutboundFlowController.this.IsEnabledMessage.WakelockPlusApi));
            int i2 = 0;
            while (this.ColorUtils.size > 0 && iMin > 0) {
                if (iMin < this.ColorUtils.size) {
                    i2 += iMin;
                    IsEnabledMessage(this.ColorUtils, iMin, false);
                } else {
                    i2 += (int) this.ColorUtils.size;
                    Buffer buffer = this.ColorUtils;
                    IsEnabledMessage(buffer, (int) buffer.size, this.ColorUtilsCompanion);
                }
                writeStatus.IsEnabledMessageCompanion++;
                iMin = Math.min(i - i2, Math.min(this.WakelockPlusApi, OutboundFlowController.this.IsEnabledMessage.WakelockPlusApi));
            }
            if (this.ColorUtils.size <= 0 && (runnable = this.IsEnabledMessage) != null) {
                runnable.run();
                this.IsEnabledMessage = null;
            }
            return i2;
        }

        final void IsEnabledMessage(Buffer buffer, int i, boolean z) {
            do {
                int iMin = Math.min(i, OutboundFlowController.this.ColorUtilsCompanion.IsEnabledMessageCompanion());
                int i2 = -iMin;
                OutboundFlowController.this.IsEnabledMessage.IsEnabledMessageCompanion(i2);
                IsEnabledMessageCompanion(i2);
                try {
                    OutboundFlowController.this.ColorUtilsCompanion.IsEnabledMessage(buffer.size == ((long) iMin) && z, this.ToggleMessageCompanion, buffer, iMin);
                    this.Messages_gKt.ColorUtilsCompanion(iMin);
                    i -= iMin;
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            } while (i > 0);
        }
    }
}
