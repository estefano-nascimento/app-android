package br.com.topaz.w0;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.ParcelUuid;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.CellIdentityCdma;
import android.telephony.CellIdentityGsm;
import android.telephony.CellIdentityLte;
import android.telephony.CellIdentityWcdma;
import android.telephony.CellInfo;
import android.telephony.CellInfoCdma;
import android.telephony.CellInfoGsm;
import android.telephony.CellInfoLte;
import android.telephony.CellInfoWcdma;
import android.telephony.CellSignalStrengthCdma;
import android.telephony.CellSignalStrengthGsm;
import android.telephony.CellSignalStrengthLte;
import android.telephony.CellSignalStrengthWcdma;
import android.telephony.TelephonyManager;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.o.f;
import br.com.topaz.o.j0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class e implements d {
    private Context a;
    private TelephonyManager b;
    private WifiManager c;
    private ConnectivityManager d;
    private OFDException e;

    @Override // br.com.topaz.w0.d
    public String q() {
        try {
            return String.valueOf(this.b.getDataState());
        } catch (Exception e) {
            this.e.b(e, "143");
            return "";
        }
    }

    @Override // br.com.topaz.w0.d
    public List<f> p() {
        try {
            if (this.a.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") == 0) {
                return a(this.b.getAllCellInfo());
            }
        } catch (Exception e) {
            this.e.b(e, "161");
        }
        return new LinkedList();
    }

    @Override // br.com.topaz.w0.d
    public boolean o() {
        return this.d.getNetworkInfo(0).isConnected();
    }

    @Override // br.com.topaz.w0.d
    public String n() {
        try {
            return this.a.checkSelfPermission("android.permission.ACCESS_FINE_LOCATION") == 0 ? String.valueOf(this.b.getCellLocation()) : "";
        } catch (Exception e) {
            this.e.b(e, "148");
            return "";
        }
    }

    @Override // br.com.topaz.w0.d
    public String m() {
        try {
            return this.b.getSimCountryIso();
        } catch (Exception e) {
            this.e.b(e, "150");
            return "";
        }
    }

    @Override // br.com.topaz.w0.d
    public String l() {
        try {
            return (Build.VERSION.SDK_INT < 29 && this.a.checkSelfPermission("android.permission.READ_PHONE_STATE") == 0) ? this.b.getDeviceId() : "";
        } catch (Exception e) {
            this.e.b(e, "147");
            return "";
        }
    }

    @Override // br.com.topaz.w0.d
    public String k() {
        try {
            WifiInfo connectionInfo = this.c.getConnectionInfo();
            return connectionInfo.getBSSID() == null ? "" : connectionInfo.getBSSID();
        } catch (Exception e) {
            this.e.b(e, "155");
            return "";
        }
    }

    @Override // br.com.topaz.w0.d
    public String j() {
        try {
            return String.valueOf(this.b.getNetworkType());
        } catch (Exception e) {
            this.e.b(e, "145");
            return "";
        }
    }

    @Override // br.com.topaz.w0.d
    public String i() {
        try {
            String ssid = this.c.getConnectionInfo().getSSID();
            return !ssid.equals("<unknown ssid>") ? ssid : "";
        } catch (Exception e) {
            this.e.b(e, "151");
            return "";
        }
    }

    @Override // br.com.topaz.w0.d
    public String h() {
        try {
            return this.b.getNetworkOperatorName();
        } catch (Exception e) {
            this.e.b(e, "142");
            return "";
        }
    }

    @Override // br.com.topaz.w0.d
    public boolean g() {
        return this.d.getNetworkInfo(1).isConnected();
    }

    public boolean f(CellInfo cellInfo) {
        return cellInfo.isRegistered();
    }

    public List<HashMap<String, String>> f(BluetoothDevice bluetoothDevice) {
        ArrayList arrayList = new ArrayList();
        if (bluetoothDevice != null) {
            for (ParcelUuid parcelUuid : bluetoothDevice.getUuids()) {
                HashMap map = new HashMap();
                map.put("mUuid", parcelUuid.toString());
                arrayList.add(map);
            }
        }
        return arrayList;
    }

    @Override // br.com.topaz.w0.d
    public String f() {
        try {
            if (this.a.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") == 0) {
                return d((CellInfo) null);
            }
            return null;
        } catch (Exception e) {
            this.e.b(e, "164");
            return "";
        }
    }

    public Integer f(CellIdentityWcdma cellIdentityWcdma) {
        if (Build.VERSION.SDK_INT >= 24) {
            return Integer.valueOf(cellIdentityWcdma.getUarfcn());
        }
        return null;
    }

    public Integer f(CellIdentityLte cellIdentityLte) {
        return Integer.valueOf(cellIdentityLte.getTac());
    }

    public Integer f(CellIdentityGsm cellIdentityGsm) {
        return Integer.valueOf(cellIdentityGsm.getMnc());
    }

    @Override // br.com.topaz.w0.d
    public String e() {
        try {
            return String.valueOf(this.b.getPhoneType());
        } catch (Exception e) {
            this.e.b(e, "146");
            return "";
        }
    }

    public Integer e(CellIdentityWcdma cellIdentityWcdma) {
        return Integer.valueOf(cellIdentityWcdma.getPsc());
    }

    public Integer e(CellIdentityLte cellIdentityLte) {
        return Integer.valueOf(cellIdentityLte.getPci());
    }

    public Integer e(CellIdentityGsm cellIdentityGsm) {
        return Integer.valueOf(cellIdentityGsm.getMcc());
    }

    public Integer e(CellIdentityCdma cellIdentityCdma) {
        return Integer.valueOf(cellIdentityCdma.getSystemId());
    }

    public int e(BluetoothDevice bluetoothDevice) {
        return bluetoothDevice.getType();
    }

    public String d(BluetoothDevice bluetoothDevice) {
        return bluetoothDevice.getName();
    }

    @Override // br.com.topaz.w0.d
    public String d() {
        try {
            return String.valueOf(this.b.getDataActivity());
        } catch (Exception e) {
            this.e.b(e, "144");
            return "";
        }
    }

    public Integer d(CellIdentityWcdma cellIdentityWcdma) {
        return Integer.valueOf(cellIdentityWcdma.getMnc());
    }

    public Integer d(CellIdentityLte cellIdentityLte) {
        return Integer.valueOf(cellIdentityLte.getMnc());
    }

    public Integer d(CellIdentityGsm cellIdentityGsm) {
        return Integer.valueOf(cellIdentityGsm.getLac());
    }

    public Integer d(CellIdentityCdma cellIdentityCdma) {
        return Integer.valueOf(cellIdentityCdma.getNetworkId());
    }

    @Override // br.com.topaz.w0.d
    public String c() {
        try {
            return this.b.getNetworkCountryIso();
        } catch (Exception e) {
            this.e.b(e, "149");
            return "";
        }
    }

    public Integer c(CellSignalStrengthWcdma cellSignalStrengthWcdma) {
        return Integer.valueOf(cellSignalStrengthWcdma.getLevel());
    }

    public Integer c(CellSignalStrengthLte cellSignalStrengthLte) {
        return Integer.valueOf(cellSignalStrengthLte.getLevel());
    }

    public Integer c(CellSignalStrengthGsm cellSignalStrengthGsm) {
        return Integer.valueOf(cellSignalStrengthGsm.getLevel());
    }

    public Integer c(CellSignalStrengthCdma cellSignalStrengthCdma) {
        return Integer.valueOf(cellSignalStrengthCdma.getLevel());
    }

    public Integer c(CellIdentityWcdma cellIdentityWcdma) {
        return Integer.valueOf(cellIdentityWcdma.getMcc());
    }

    public Integer c(CellIdentityLte cellIdentityLte) {
        return Integer.valueOf(cellIdentityLte.getMcc());
    }

    public Integer c(CellIdentityGsm cellIdentityGsm) {
        return Integer.valueOf(cellIdentityGsm.getCid());
    }

    public Integer c(CellIdentityCdma cellIdentityCdma) {
        return Integer.valueOf(cellIdentityCdma.getLongitude());
    }

    public int c(BluetoothDevice bluetoothDevice) {
        return bluetoothDevice.getBondState();
    }

    public String b(BluetoothDevice bluetoothDevice) {
        return bluetoothDevice.getBluetoothClass().toString();
    }

    public Integer b(CellSignalStrengthWcdma cellSignalStrengthWcdma) {
        return Integer.valueOf(cellSignalStrengthWcdma.getDbm());
    }

    public Integer b(CellSignalStrengthLte cellSignalStrengthLte) {
        return Integer.valueOf(cellSignalStrengthLte.getDbm());
    }

    public Integer b(CellSignalStrengthGsm cellSignalStrengthGsm) {
        return Integer.valueOf(cellSignalStrengthGsm.getDbm());
    }

    public Integer b(CellSignalStrengthCdma cellSignalStrengthCdma) {
        return Integer.valueOf(cellSignalStrengthCdma.getDbm());
    }

    public Integer b(CellIdentityWcdma cellIdentityWcdma) {
        return Integer.valueOf(cellIdentityWcdma.getLac());
    }

    public Integer b(CellIdentityLte cellIdentityLte) {
        if (Build.VERSION.SDK_INT >= 24) {
            return Integer.valueOf(cellIdentityLte.getEarfcn());
        }
        return null;
    }

    public Integer b(CellIdentityGsm cellIdentityGsm) {
        if (Build.VERSION.SDK_INT >= 24) {
            return Integer.valueOf(cellIdentityGsm.getBsic());
        }
        return null;
    }

    public Integer b(CellIdentityCdma cellIdentityCdma) {
        return Integer.valueOf(cellIdentityCdma.getLatitude());
    }

    @Override // br.com.topaz.w0.d
    public Integer b() {
        try {
            return Integer.valueOf(this.b.getPhoneCount());
        } catch (Exception e) {
            this.e.b(e, "160");
            return null;
        }
    }

    @Override // br.com.topaz.w0.d
    public List<br.com.topaz.o.b> a(br.com.topaz.o.a aVar) {
        ArrayList arrayList = new ArrayList();
        try {
            if (r() == 0) {
                BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
                if (defaultAdapter != null && defaultAdapter.isEnabled()) {
                    Set<BluetoothDevice> bondedDevices = defaultAdapter.getBondedDevices();
                    if (bondedDevices != null && !bondedDevices.isEmpty()) {
                        for (BluetoothDevice bluetoothDevice : bondedDevices) {
                            br.com.topaz.o.b bVar = new br.com.topaz.o.b();
                            bVar.a(a(bluetoothDevice));
                            bVar.b(b(bluetoothDevice));
                            bVar.a(c(bluetoothDevice));
                            bVar.c(d(bluetoothDevice));
                            bVar.b(e(bluetoothDevice));
                            bVar.a(f(bluetoothDevice));
                            arrayList.add(bVar);
                        }
                    }
                }
                return new ArrayList();
            }
        } catch (Exception e) {
            this.e.b(e, "162");
        }
        return arrayList;
    }

    @Override // br.com.topaz.w0.d
    public List<j0> a() {
        try {
            if (this.a.checkSelfPermission("android.permission.ACCESS_FINE_LOCATION") != 0) {
                return new ArrayList();
            }
            List<ScanResult> scanResults = this.c.getScanResults();
            ArrayList arrayList = new ArrayList();
            for (ScanResult scanResult : scanResults) {
                j0 j0Var = new j0();
                j0Var.c(scanResult.SSID);
                j0Var.a(scanResult.BSSID);
                j0Var.b(scanResult.capabilities);
                j0Var.e(Integer.valueOf(scanResult.level));
                j0Var.d(Integer.valueOf(scanResult.frequency));
                j0Var.a(Long.valueOf(scanResult.timestamp));
                j0Var.b(Boolean.valueOf(scanResult.isPasspointNetwork()));
                j0Var.c(Integer.valueOf(scanResult.channelWidth));
                j0Var.a(Integer.valueOf(scanResult.centerFreq0));
                j0Var.b(Integer.valueOf(scanResult.centerFreq1));
                j0Var.a(Boolean.valueOf(scanResult.is80211mcResponder()));
                arrayList.add(j0Var);
            }
            return arrayList;
        } catch (Exception e) {
            this.e.b(e, "163");
            return new ArrayList();
        }
    }

    public String a(BluetoothDevice bluetoothDevice) {
        return bluetoothDevice.getAddress();
    }

    public Integer a(CellSignalStrengthWcdma cellSignalStrengthWcdma) {
        return Integer.valueOf(cellSignalStrengthWcdma.getAsuLevel());
    }

    public Integer a(CellSignalStrengthLte cellSignalStrengthLte) {
        return Integer.valueOf(cellSignalStrengthLte.getAsuLevel());
    }

    public Integer a(CellSignalStrengthGsm cellSignalStrengthGsm) {
        return Integer.valueOf(cellSignalStrengthGsm.getAsuLevel());
    }

    public Integer a(CellSignalStrengthCdma cellSignalStrengthCdma) {
        return Integer.valueOf(cellSignalStrengthCdma.getAsuLevel());
    }

    public Integer a(CellIdentityWcdma cellIdentityWcdma) {
        return Integer.valueOf(cellIdentityWcdma.getCid());
    }

    public Integer a(CellIdentityLte cellIdentityLte) {
        return Integer.valueOf(cellIdentityLte.getCi());
    }

    public Integer a(CellIdentityGsm cellIdentityGsm) {
        if (Build.VERSION.SDK_INT >= 24) {
            return Integer.valueOf(cellIdentityGsm.getArfcn());
        }
        return null;
    }

    public Integer a(CellIdentityCdma cellIdentityCdma) {
        return Integer.valueOf(cellIdentityCdma.getBasestationId());
    }

    private int r() {
        if (Build.VERSION.SDK_INT >= 31) {
            return this.a.checkPermission("android.permission.BLUETOOTH_CONNECT", Process.myPid(), Process.myUid());
        }
        return 0;
    }

    private br.com.topaz.o.e e(CellInfo cellInfo) {
        CellInfoWcdma cellInfoWcdma = (CellInfoWcdma) cellInfo;
        CellIdentityWcdma cellIdentity = cellInfoWcdma.getCellIdentity();
        CellSignalStrengthWcdma cellSignalStrength = cellInfoWcdma.getCellSignalStrength();
        br.com.topaz.o.e eVar = new br.com.topaz.o.e();
        eVar.f(a(cellIdentity));
        eVar.i(b(cellIdentity));
        eVar.a(String.valueOf(c(cellIdentity)));
        eVar.b(String.valueOf(d(cellIdentity)));
        eVar.o(e(cellIdentity));
        eVar.r(f(cellIdentity));
        eVar.b(a(cellSignalStrength));
        eVar.g(b(cellSignalStrength));
        eVar.k(c(cellSignalStrength));
        eVar.a(f(cellInfo));
        return eVar;
    }

    private String d(CellInfo cellInfo) {
        if (this.a.checkSelfPermission("android.permission.ACCESS_FINE_LOCATION") != 0) {
            return "";
        }
        List<CellInfo> allCellInfo = this.b.getAllCellInfo();
        if (allCellInfo == null || allCellInfo.size() <= 0) {
            return null;
        }
        Iterator<CellInfo> it = allCellInfo.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            CellInfo next = it.next();
            if (next.isRegistered()) {
                cellInfo = next;
                break;
            }
        }
        if (cellInfo == null) {
            cellInfo = allCellInfo.get(0);
        }
        return b.a(cellInfo);
    }

    private br.com.topaz.o.e c(CellInfo cellInfo) {
        CellInfoLte cellInfoLte = (CellInfoLte) cellInfo;
        CellIdentityLte cellIdentity = cellInfoLte.getCellIdentity();
        CellSignalStrengthLte cellSignalStrength = cellInfoLte.getCellSignalStrength();
        br.com.topaz.o.e eVar = new br.com.topaz.o.e();
        eVar.e(a(cellIdentity));
        eVar.h(b(cellIdentity));
        eVar.b(String.valueOf(d(cellIdentity)));
        eVar.a(String.valueOf(c(cellIdentity)));
        eVar.n(e(cellIdentity));
        eVar.q(f(cellIdentity));
        eVar.b(a(cellSignalStrength));
        eVar.g(b(cellSignalStrength));
        eVar.k(c(cellSignalStrength));
        eVar.a(f(cellInfo));
        return eVar;
    }

    private br.com.topaz.o.e b(CellInfo cellInfo) {
        CellInfoGsm cellInfoGsm = (CellInfoGsm) cellInfo;
        CellIdentityGsm cellIdentity = cellInfoGsm.getCellIdentity();
        CellSignalStrengthGsm cellSignalStrength = cellInfoGsm.getCellSignalStrength();
        br.com.topaz.o.e eVar = new br.com.topaz.o.e();
        eVar.a(a(cellIdentity));
        eVar.d(b(cellIdentity));
        eVar.f(c(cellIdentity));
        eVar.i(d(cellIdentity));
        eVar.a(String.valueOf(e(cellIdentity)));
        eVar.b(String.valueOf(f(cellIdentity)));
        eVar.b(a(cellSignalStrength));
        eVar.g(b(cellSignalStrength));
        eVar.k(c(cellSignalStrength));
        eVar.a(f(cellInfo));
        return eVar;
    }

    private List<f> a(List<CellInfo> list) {
        f fVar;
        ArrayList arrayList = new ArrayList();
        for (CellInfo cellInfo : list) {
            long jA = a(cellInfo.getTimeStamp());
            if (cellInfo instanceof CellInfoCdma) {
                fVar = new f(com.appsamurai.storyly.util.ui.blur.c.c, jA, a(cellInfo));
            } else if (cellInfo instanceof CellInfoGsm) {
                fVar = new f("g", jA, b(cellInfo));
            } else if (cellInfo instanceof CellInfoLte) {
                fVar = new f("l", jA, c(cellInfo));
            } else if (cellInfo instanceof CellInfoWcdma) {
                fVar = new f("w", jA, e(cellInfo));
            }
            arrayList.add(fVar);
        }
        return arrayList;
    }

    private br.com.topaz.o.e a(CellInfo cellInfo) {
        CellInfoCdma cellInfoCdma = (CellInfoCdma) cellInfo;
        CellIdentityCdma cellIdentity = cellInfoCdma.getCellIdentity();
        CellSignalStrengthCdma cellSignalStrength = cellInfoCdma.getCellSignalStrength();
        br.com.topaz.o.e eVar = new br.com.topaz.o.e();
        eVar.c(a(cellIdentity));
        eVar.j(b(cellIdentity));
        eVar.l(c(cellIdentity));
        eVar.m(d(cellIdentity));
        eVar.p(e(cellIdentity));
        eVar.b(a(cellSignalStrength));
        eVar.g(b(cellSignalStrength));
        eVar.k(c(cellSignalStrength));
        eVar.a(f(cellInfo));
        return eVar;
    }

    private long a(long j) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        return (timeUnit.toSeconds(System.currentTimeMillis()) - timeUnit.toSeconds(SystemClock.elapsedRealtime())) + TimeUnit.NANOSECONDS.toSeconds(j);
    }

    public e(Context context, OFDException oFDException) {
        this.a = context;
        this.b = (TelephonyManager) context.getSystemService("phone");
        this.c = (WifiManager) context.getSystemService("wifi");
        this.d = (ConnectivityManager) context.getSystemService("connectivity");
        this.e = oFDException;
    }
}
