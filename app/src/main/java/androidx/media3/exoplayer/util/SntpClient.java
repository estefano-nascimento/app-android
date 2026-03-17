package androidx.media3.exoplayer.util;

import android.os.SystemClock;
import androidx.media3.exoplayer.upstream.Loader;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.google.common.base.Ascii;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Arrays;
import java.util.ConcurrentModificationException;

/* JADX INFO: loaded from: classes6.dex */
public final class SntpClient {
    private static boolean ColorUtilsCompanion = false;
    private static long FlutterError = 0;
    private static String IsEnabledMessage = "time.android.com";
    private static final Object ColorUtils = new Object();
    private static final Object IsEnabledMessageCompanion = new Object();

    public interface InitializationCallback {
        void ColorUtils();

        void FlutterError(IOException iOException);
    }

    private SntpClient() {
    }

    private static String WakelockPlusApiCompanion() {
        String str;
        synchronized (IsEnabledMessageCompanion) {
            str = IsEnabledMessage;
        }
        return str;
    }

    public static boolean WakelockPlusApi() {
        boolean z;
        synchronized (IsEnabledMessageCompanion) {
            z = ColorUtilsCompanion;
        }
        return z;
    }

    public static long ToggleMessage() {
        long j;
        synchronized (IsEnabledMessageCompanion) {
            j = ColorUtilsCompanion ? FlutterError : C.TIME_UNSET;
        }
        return j;
    }

    public static void IsEnabledMessage(Loader loader, InitializationCallback initializationCallback) {
        if (WakelockPlusApi()) {
            initializationCallback.ColorUtils();
            return;
        }
        if (loader == null) {
            loader = new Loader("SntpClient");
        }
        loader.IsEnabledMessage(new NtpTimeLoadable((byte) 0), new NtpTimeCallback(initializationCallback), 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long Messages_gKt() throws Throwable {
        DatagramSocket datagramSocket;
        long j;
        InetAddress byName = InetAddress.getByName(WakelockPlusApiCompanion());
        DatagramSocket datagramSocket2 = new DatagramSocket();
        try {
            datagramSocket2.setSoTimeout(10000);
            byte[] bArr = new byte[48];
            DatagramPacket datagramPacket = new DatagramPacket(bArr, 48, byName, 123);
            bArr[0] = Ascii.ESC;
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (jCurrentTimeMillis == 0) {
                Arrays.fill(bArr, 40, 48, (byte) 0);
                j = jCurrentTimeMillis;
                datagramSocket = datagramSocket2;
            } else {
                long j2 = jCurrentTimeMillis / 1000;
                long j3 = j2 + 2208988800L;
                j = jCurrentTimeMillis;
                bArr[40] = (byte) (j3 >> 24);
                bArr[41] = (byte) (j3 >> 16);
                datagramSocket = datagramSocket2;
                try {
                    bArr[42] = (byte) (j3 >> 8);
                    bArr[43] = (byte) j3;
                    Long.signum(j2);
                    long j4 = ((j - (j2 * 1000)) * 4294967296L) / 1000;
                    bArr[44] = (byte) (j4 >> 24);
                    bArr[45] = (byte) (j4 >> 16);
                    bArr[46] = (byte) (j4 >> 8);
                    bArr[47] = (byte) (Math.random() * 255.0d);
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    try {
                        datagramSocket.close();
                        throw th2;
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                        throw th2;
                    }
                }
            }
            datagramSocket.send(datagramPacket);
            datagramSocket.receive(new DatagramPacket(bArr, 48));
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            long j5 = j + (jElapsedRealtime2 - jElapsedRealtime);
            byte b = bArr[0];
            byte b2 = (byte) ((b >> 6) & 3);
            byte b3 = (byte) (b & 7);
            byte b4 = bArr[1];
            long jIsEnabledMessageCompanion = IsEnabledMessageCompanion(bArr, 24);
            long jIsEnabledMessageCompanion2 = IsEnabledMessageCompanion(bArr, 32);
            long jIsEnabledMessageCompanion3 = IsEnabledMessageCompanion(bArr, 40);
            int i = b4 & 255;
            if (b2 == 3) {
                throw new IOException("SNTP: Unsynchronized server");
            }
            if (b3 != 4 && b3 != 5) {
                StringBuilder sb = new StringBuilder("SNTP: Untrusted mode: ");
                sb.append((int) b3);
                throw new IOException(sb.toString());
            }
            if (i == 0 || i > 15) {
                StringBuilder sb2 = new StringBuilder("SNTP: Untrusted stratum: ");
                sb2.append(i);
                throw new IOException(sb2.toString());
            }
            if (jIsEnabledMessageCompanion3 != 0) {
                long j6 = ((jIsEnabledMessageCompanion2 - jIsEnabledMessageCompanion) + (jIsEnabledMessageCompanion3 - j5)) / 2;
                datagramSocket.close();
                return (j5 + j6) - jElapsedRealtime2;
            }
            throw new IOException("SNTP: Zero transmitTime");
        } catch (Throwable th4) {
            th = th4;
            datagramSocket = datagramSocket2;
        }
    }

    private static long IsEnabledMessageCompanion(byte[] bArr, int i) {
        long jColorUtils = ColorUtils(bArr, i);
        long jColorUtils2 = ColorUtils(bArr, i + 4);
        if (jColorUtils == 0 && jColorUtils2 == 0) {
            return 0L;
        }
        return ((jColorUtils - 2208988800L) * 1000) + ((jColorUtils2 * 1000) / 4294967296L);
    }

    private static long ColorUtils(byte[] bArr, int i) {
        int i2 = bArr[i];
        int i3 = bArr[i + 1];
        int i4 = bArr[i + 2];
        int i5 = bArr[i + 3];
        if ((i2 & 128) == 128) {
            i2 = (i2 & 127) + 128;
        }
        if ((i3 & 128) == 128) {
            i3 = (i3 & 127) + 128;
        }
        if ((i4 & 128) == 128) {
            i4 = (i4 & 127) + 128;
        }
        if ((i5 & 128) == 128) {
            i5 = (i5 & 127) + 128;
        }
        return (((long) i2) << 24) + (((long) i3) << 16) + (((long) i4) << 8) + ((long) i5);
    }

    static final class NtpTimeLoadable implements Loader.Loadable {
        @Override // androidx.media3.exoplayer.upstream.Loader.Loadable
        public final void FlutterError() {
        }

        private NtpTimeLoadable() {
        }

        /* synthetic */ NtpTimeLoadable(byte b) {
            this();
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.Loadable
        public final void IsEnabledMessage() throws IOException {
            synchronized (SntpClient.ColorUtils) {
                synchronized (SntpClient.IsEnabledMessageCompanion) {
                    if (SntpClient.ColorUtilsCompanion) {
                        return;
                    }
                    long jMessages_gKt = SntpClient.Messages_gKt();
                    synchronized (SntpClient.IsEnabledMessageCompanion) {
                        long unused = SntpClient.FlutterError = jMessages_gKt;
                        SntpClient.IsEnabledMessageCompanion();
                    }
                }
            }
        }
    }

    static final class NtpTimeCallback implements Loader.Callback<Loader.Loadable> {
        private final InitializationCallback IsEnabledMessageCompanion;

        @Override // androidx.media3.exoplayer.upstream.Loader.Callback
        public final void IsEnabledMessage(Loader.Loadable loadable, long j, long j2, boolean z) {
        }

        public NtpTimeCallback(InitializationCallback initializationCallback) {
            this.IsEnabledMessageCompanion = initializationCallback;
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.Callback
        public final void ColorUtils(Loader.Loadable loadable, long j, long j2) {
            if (this.IsEnabledMessageCompanion != null) {
                if (!SntpClient.WakelockPlusApi()) {
                    this.IsEnabledMessageCompanion.FlutterError(new IOException(new ConcurrentModificationException()));
                } else {
                    this.IsEnabledMessageCompanion.ColorUtils();
                }
            }
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.Callback
        public final Loader.LoadErrorAction IsEnabledMessageCompanion(Loader.Loadable loadable, long j, long j2, IOException iOException, int i) {
            InitializationCallback initializationCallback = this.IsEnabledMessageCompanion;
            if (initializationCallback != null) {
                initializationCallback.FlutterError(iOException);
            }
            return Loader.ColorUtilsCompanion;
        }
    }

    static /* synthetic */ boolean IsEnabledMessageCompanion() {
        ColorUtilsCompanion = true;
        return true;
    }
}
