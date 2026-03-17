package com.tencent.turingcam;

import android.os.Process;
import com.tencent.turingcam.hxUS9;

/* JADX INFO: loaded from: classes10.dex */
public class d3EI1 {
    public static String a() {
        StringBuilder sb = new StringBuilder();
        int iMyPid = Process.myPid();
        hxUS9.spXPg spxpgB = hxUS9.b(iMyPid);
        if (spxpgB == null) {
            return sb.toString();
        }
        int i = spxpgB.e;
        if (i == 0) {
            return sb.toString();
        }
        if (i == iMyPid) {
            return sb.toString();
        }
        sb.append(iMyPid);
        sb.append(",");
        sb.append(spxpgB.b);
        sb.append(",");
        sb.append(spxpgB.c);
        sb.append(",");
        sb.append(i);
        sb.append(",");
        hxUS9.spXPg spxpgB2 = hxUS9.b(i);
        if (spxpgB2 != null) {
            sb.append(spxpgB2.d);
            sb.append(",");
            sb.append(spxpgB2.c);
            sb.append(",");
            sb.append(spxpgB2.b);
        }
        return sb.toString();
    }
}
