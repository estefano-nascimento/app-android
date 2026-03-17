package androidx.media3.datasource;

import android.net.Uri;
import androidx.media3.common.util.Assertions;
import com.appsamurai.storyly.exoplayer2.common.PlaybackException;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.SocketTimeoutException;

/* JADX INFO: loaded from: classes6.dex */
public final class UdpDataSource extends BaseDataSource {
    private MulticastSocket ColorUtils;
    private boolean ColorUtilsCompanion;
    public DatagramSocket FlutterError;
    private InetAddress IsEnabledMessage;
    public Uri IsEnabledMessageCompanion;
    private int Messages_gKt;
    private final DatagramPacket ToggleMessage;
    private final byte[] ToggleMessageCompanion;
    private final int WakelockPlusApiCompanion;

    public static final class UdpDataSourceException extends DataSourceException {
        public UdpDataSourceException(Throwable th, int i) {
            super(th, i);
        }
    }

    public UdpDataSource() {
        this((byte) 0);
    }

    private UdpDataSource(byte b) {
        this(2000, 8000);
    }

    public UdpDataSource(int i, int i2) {
        super(true);
        this.WakelockPlusApiCompanion = i2;
        byte[] bArr = new byte[2000];
        this.ToggleMessageCompanion = bArr;
        this.ToggleMessage = new DatagramPacket(bArr, 0, 2000);
    }

    @Override // androidx.media3.datasource.DataSource
    public final long ColorUtilsCompanion(DataSpec dataSpec) throws UdpDataSourceException {
        Uri uri = dataSpec.WakelockPlusApi;
        this.IsEnabledMessageCompanion = uri;
        String str = (String) Assertions.FlutterError(uri.getHost());
        int port = this.IsEnabledMessageCompanion.getPort();
        FlutterError(dataSpec);
        try {
            this.IsEnabledMessage = InetAddress.getByName(str);
            InetSocketAddress inetSocketAddress = new InetSocketAddress(this.IsEnabledMessage, port);
            if (this.IsEnabledMessage.isMulticastAddress()) {
                MulticastSocket multicastSocket = new MulticastSocket(inetSocketAddress);
                this.ColorUtils = multicastSocket;
                multicastSocket.joinGroup(this.IsEnabledMessage);
                this.FlutterError = this.ColorUtils;
            } else {
                this.FlutterError = new DatagramSocket(inetSocketAddress);
            }
            this.FlutterError.setSoTimeout(this.WakelockPlusApiCompanion);
            this.ColorUtilsCompanion = true;
            ColorUtils(dataSpec);
            return -1L;
        } catch (IOException e) {
            throw new UdpDataSourceException(e, PlaybackException.ERROR_CODE_IO_NETWORK_CONNECTION_FAILED);
        } catch (SecurityException e2) {
            throw new UdpDataSourceException(e2, PlaybackException.ERROR_CODE_IO_NO_PERMISSION);
        }
    }

    @Override // androidx.media3.common.DataReader
    public final int ColorUtilsCompanion(byte[] bArr, int i, int i2) throws UdpDataSourceException {
        if (i2 == 0) {
            return 0;
        }
        if (this.Messages_gKt == 0) {
            try {
                ((DatagramSocket) Assertions.FlutterError(this.FlutterError)).receive(this.ToggleMessage);
                int length = this.ToggleMessage.getLength();
                this.Messages_gKt = length;
                ColorUtilsCompanion(length);
            } catch (SocketTimeoutException e) {
                throw new UdpDataSourceException(e, PlaybackException.ERROR_CODE_IO_NETWORK_CONNECTION_TIMEOUT);
            } catch (IOException e2) {
                throw new UdpDataSourceException(e2, PlaybackException.ERROR_CODE_IO_NETWORK_CONNECTION_FAILED);
            }
        }
        int length2 = this.ToggleMessage.getLength();
        int i3 = this.Messages_gKt;
        int iMin = Math.min(i3, i2);
        System.arraycopy(this.ToggleMessageCompanion, length2 - i3, bArr, i, iMin);
        this.Messages_gKt -= iMin;
        return iMin;
    }

    @Override // androidx.media3.datasource.DataSource
    public final void ColorUtilsCompanion() {
        this.IsEnabledMessageCompanion = null;
        MulticastSocket multicastSocket = this.ColorUtils;
        if (multicastSocket != null) {
            try {
                multicastSocket.leaveGroup((InetAddress) Assertions.FlutterError(this.IsEnabledMessage));
            } catch (IOException unused) {
            }
            this.ColorUtils = null;
        }
        DatagramSocket datagramSocket = this.FlutterError;
        if (datagramSocket != null) {
            datagramSocket.close();
            this.FlutterError = null;
        }
        this.IsEnabledMessage = null;
        this.Messages_gKt = 0;
        if (this.ColorUtilsCompanion) {
            this.ColorUtilsCompanion = false;
            B_();
        }
    }

    @Override // androidx.media3.datasource.DataSource
    public final Uri IsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }
}
