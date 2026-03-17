package br.com.topaz.o0;

import br.com.topaz.heartbeat.utils.OFDException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

/* JADX INFO: loaded from: classes2.dex */
public class i {
    private final OFDException a;

    public interface a {
        void a(long j);

        void onFailure(int i);
    }

    public void a(String str, int i, a aVar) throws Throwable {
        DatagramSocket datagramSocket;
        DatagramSocket datagramSocket2 = null;
        try {
            try {
                datagramSocket = new DatagramSocket();
                try {
                    datagramSocket.setSoTimeout(i);
                    InetAddress byName = InetAddress.getByName(str);
                    byte[] bArrB = new h().b();
                    datagramSocket.send(new DatagramPacket(bArrB, bArrB.length, byName, 123));
                    DatagramPacket datagramPacket = new DatagramPacket(bArrB, bArrB.length);
                    datagramSocket.receive(datagramPacket);
                    double dA = h.a();
                    h hVar = new h(datagramPacket.getData());
                    datagramSocket.close();
                    aVar.a(Math.round((((hVar.l - hVar.k) + (hVar.m - dA)) / 2.0d) * 1000.0d));
                    datagramSocket.close();
                } catch (Exception e) {
                    e = e;
                    datagramSocket2 = datagramSocket;
                    this.a.b(e, "224");
                    aVar.onFailure(Integer.parseInt("224"));
                    if (datagramSocket2 != null) {
                        datagramSocket2.close();
                    }
                } catch (Throwable th) {
                    th = th;
                    if (datagramSocket != null) {
                        datagramSocket.close();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                datagramSocket = datagramSocket2;
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    public i(OFDException oFDException) {
        this.a = oFDException;
    }
}
