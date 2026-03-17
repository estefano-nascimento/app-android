package androidx.media3.exoplayer.rtsp;

import android.os.Handler;
import android.os.HandlerThread;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.exoplayer.upstream.Loader;
import com.google.common.base.Charsets;
import com.google.common.collect.ImmutableList;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
final class RtspMessageChannel implements Closeable {
    public static final Charset IsEnabledMessage = Charsets.UTF_8;
    private final MessageListener ColorUtilsCompanion;
    private volatile boolean FlutterError;
    Sender IsEnabledMessageCompanion;
    private Socket ToggleMessage;
    private final Loader ToggleMessageCompanion = new Loader("ExoPlayer:RtspMessageChannel:ReceiverLoader");
    final Map<Integer, InterleavedBinaryDataListener> ColorUtils = Collections.synchronizedMap(new HashMap());

    public interface InterleavedBinaryDataListener {
        void IsEnabledMessageCompanion(byte[] bArr);
    }

    public interface MessageListener {

        /* JADX INFO: renamed from: androidx.media3.exoplayer.rtsp.RtspMessageChannel$MessageListener$-CC, reason: invalid class name */
        public final /* synthetic */ class CC {
            public static void FlutterError() {
            }

            public static void IsEnabledMessage() {
            }
        }

        void ColorUtils();

        void IsEnabledMessageCompanion();

        void IsEnabledMessageCompanion(List<String> list);
    }

    public RtspMessageChannel(MessageListener messageListener) {
        this.ColorUtilsCompanion = messageListener;
    }

    public final void ColorUtils(Socket socket) throws IOException {
        this.ToggleMessage = socket;
        this.IsEnabledMessageCompanion = new Sender(socket.getOutputStream());
        this.ToggleMessageCompanion.IsEnabledMessage(new Receiver(socket.getInputStream()), new LoaderCallbackImpl(this, (byte) 0), 0);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.FlutterError) {
            return;
        }
        try {
            Sender sender = this.IsEnabledMessageCompanion;
            if (sender != null) {
                sender.close();
            }
            this.ToggleMessageCompanion.ColorUtils(null);
            Socket socket = this.ToggleMessage;
            if (socket != null) {
                socket.close();
            }
        } finally {
            this.FlutterError = true;
        }
    }

    final class Sender implements Closeable {
        final OutputStream ColorUtils;
        private final HandlerThread ColorUtilsCompanion;
        final Handler IsEnabledMessage;

        public Sender(OutputStream outputStream) {
            this.ColorUtils = outputStream;
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:RtspMessageChannel:Sender");
            this.ColorUtilsCompanion = handlerThread;
            handlerThread.start();
            this.IsEnabledMessage = new Handler(handlerThread.getLooper());
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            Handler handler = this.IsEnabledMessage;
            final HandlerThread handlerThread = this.ColorUtilsCompanion;
            Objects.requireNonNull(handlerThread);
            handler.post(new Runnable() { // from class: androidx.media3.exoplayer.rtsp.RtspMessageChannel$Sender$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    handlerThread.quit();
                }
            });
            try {
                this.ColorUtilsCompanion.join();
            } catch (InterruptedException unused) {
                this.ColorUtilsCompanion.interrupt();
            }
        }
    }

    final class Receiver implements Loader.Loadable {
        private final MessageParser FlutterError = new MessageParser();
        private final DataInputStream IsEnabledMessage;
        private volatile boolean IsEnabledMessageCompanion;

        public Receiver(InputStream inputStream) {
            this.IsEnabledMessage = new DataInputStream(inputStream);
        }

        /* JADX WARN: Removed duplicated region for block: B:35:0x00a2  */
        @Override // androidx.media3.exoplayer.upstream.Loader.Loadable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void IsEnabledMessage() throws java.io.IOException {
            /*
                Method dump skipped, instruction units count: 227
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.rtsp.RtspMessageChannel.Receiver.IsEnabledMessage():void");
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.Loadable
        public final void FlutterError() {
            this.IsEnabledMessageCompanion = true;
        }
    }

    final class LoaderCallbackImpl implements Loader.Callback<Receiver> {
        private LoaderCallbackImpl() {
        }

        /* synthetic */ LoaderCallbackImpl(RtspMessageChannel rtspMessageChannel, byte b) {
            this();
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.Callback
        public final /* bridge */ /* synthetic */ void ColorUtils(Loader.Loadable loadable, long j, long j2) {
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.Callback
        public final /* bridge */ /* synthetic */ void IsEnabledMessage(Loader.Loadable loadable, long j, long j2, boolean z) {
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.Callback
        public final /* synthetic */ Loader.LoadErrorAction IsEnabledMessageCompanion(Loader.Loadable loadable, long j, long j2, IOException iOException, int i) {
            if (!RtspMessageChannel.this.FlutterError) {
                RtspMessageChannel.this.ColorUtilsCompanion.ColorUtils();
            }
            return Loader.ColorUtilsCompanion;
        }
    }

    static final class MessageParser {
        long ColorUtilsCompanion;
        final List<String> IsEnabledMessageCompanion = new ArrayList();
        int IsEnabledMessage = 1;

        static byte[] IsEnabledMessageCompanion(byte b, DataInputStream dataInputStream) throws IOException {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = {b, dataInputStream.readByte()};
            byteArrayOutputStream.write(bArr);
            while (true) {
                if (bArr[0] != 13 || bArr[1] != 10) {
                    bArr[0] = bArr[1];
                    byte b2 = dataInputStream.readByte();
                    bArr[1] = b2;
                    byteArrayOutputStream.write(b2);
                } else {
                    return byteArrayOutputStream.toByteArray();
                }
            }
        }

        final ImmutableList<String> ColorUtilsCompanion(byte[] bArr) throws ParserException {
            Assertions.ColorUtilsCompanion(bArr.length >= 2 && bArr[bArr.length - 2] == 13 && bArr[bArr.length - 1] == 10);
            String str = new String(bArr, 0, bArr.length - 2, RtspMessageChannel.IsEnabledMessage);
            this.IsEnabledMessageCompanion.add(str);
            int i = this.IsEnabledMessage;
            if (i == 1) {
                if (!RtspMessageUtil.ColorUtils(str)) {
                    return null;
                }
                this.IsEnabledMessage = 2;
                return null;
            }
            if (i == 2) {
                long jColorUtilsCompanion = RtspMessageUtil.ColorUtilsCompanion(str);
                if (jColorUtilsCompanion != -1) {
                    this.ColorUtilsCompanion = jColorUtilsCompanion;
                }
                if (!str.isEmpty()) {
                    return null;
                }
                if (this.ColorUtilsCompanion > 0) {
                    this.IsEnabledMessage = 3;
                    return null;
                }
                ImmutableList<String> immutableListCopyOf = ImmutableList.copyOf((Collection) this.IsEnabledMessageCompanion);
                this.IsEnabledMessageCompanion.clear();
                this.IsEnabledMessage = 1;
                this.ColorUtilsCompanion = 0L;
                return immutableListCopyOf;
            }
            throw new IllegalStateException();
        }
    }
}
