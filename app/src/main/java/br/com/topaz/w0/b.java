package br.com.topaz.w0;

import android.telephony.CellInfo;
import android.telephony.CellInfoCdma;
import android.telephony.CellInfoGsm;
import android.telephony.CellInfoLte;
import android.telephony.CellInfoWcdma;

/* JADX INFO: loaded from: classes2.dex */
public class b {
    public static String a(CellInfo cellInfo) {
        int dbm;
        int asuLevel;
        if (cellInfo instanceof CellInfoGsm) {
            CellInfoGsm cellInfoGsm = (CellInfoGsm) cellInfo;
            dbm = cellInfoGsm.getCellSignalStrength().getDbm();
            asuLevel = cellInfoGsm.getCellSignalStrength().getAsuLevel();
        } else if (cellInfo instanceof CellInfoLte) {
            CellInfoLte cellInfoLte = (CellInfoLte) cellInfo;
            dbm = cellInfoLte.getCellSignalStrength().getDbm();
            asuLevel = cellInfoLte.getCellSignalStrength().getAsuLevel();
        } else {
            dbm = 0;
            asuLevel = 0;
        }
        if (cellInfo instanceof CellInfoWcdma) {
            CellInfoWcdma cellInfoWcdma = (CellInfoWcdma) cellInfo;
            dbm = cellInfoWcdma.getCellSignalStrength().getDbm();
            asuLevel = cellInfoWcdma.getCellSignalStrength().getAsuLevel();
        } else if (cellInfo instanceof CellInfoCdma) {
            CellInfoCdma cellInfoCdma = (CellInfoCdma) cellInfo;
            dbm = cellInfoCdma.getCellSignalStrength().getDbm();
            asuLevel = cellInfoCdma.getCellSignalStrength().getAsuLevel();
        }
        StringBuilder sb = new StringBuilder();
        sb.append(dbm);
        sb.append(" * ");
        sb.append(asuLevel);
        return sb.toString();
    }
}
