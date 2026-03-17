package com.tencent.could.component.common.ai.net;

import com.dynatrace.android.callback.Callback;
import com.tencent.could.component.common.ai.eventreport.entry.NetWorkParam;
import com.tencent.could.component.common.ai.utils.GZipUtils;
import java.io.BufferedOutputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;

/* JADX INFO: loaded from: classes10.dex */
public class JsonHttpRequest implements IHttpRequest {
    public volatile CallBackListener a;
    public NetWorkParam b;
    public boolean c = false;
    public boolean d = false;
    public boolean e = false;
    public int f = 0;

    /* JADX INFO: renamed from: com.tencent.could.component.common.ai.net.JsonHttpRequest$1 */
    public class AnonymousClass1 implements HostnameVerifier {
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;

        public AnonymousClass1(JsonHttpRequest jsonHttpRequest, String str, String str2) {
            str = str;
            str = str2;
        }

        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
            TxNetWorkHelper txNetWorkHelper = TxNetWorkHelper.getInstance();
            StringBuilder sb = new StringBuilder("verify input host: ");
            sb.append(str);
            sb.append(" session:");
            txNetWorkHelper.logError("JsonHttpRequest", sb.toString());
            String str2 = str;
            boolean zVerify = HttpsURLConnection.getDefaultHostnameVerifier().verify(str2, sSLSession);
            TxNetWorkHelper txNetWorkHelper2 = TxNetWorkHelper.getInstance();
            StringBuilder sb2 = new StringBuilder("verify: ");
            sb2.append(str2);
            sb2.append(" isSuccess: ");
            sb2.append(zVerify);
            sb2.append(" checkHost: ");
            sb2.append(str);
            txNetWorkHelper2.logError("JsonHttpRequest", sb2.toString());
            TxNetWorkHelper txNetWorkHelper3 = TxNetWorkHelper.getInstance();
            StringBuilder sb3 = new StringBuilder("current verify url: ");
            sb3.append(str);
            txNetWorkHelper3.logError("JsonHttpRequest", sb3.toString());
            return zVerify;
        }
    }

    public final void a(HttpURLConnection httpURLConnection, NetWorkParam netWorkParam) throws Exception {
        OutputStream outputStream = Callback.getOutputStream(httpURLConnection);
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(outputStream);
        String requestData = netWorkParam.getRequestData() == null ? null : netWorkParam.getRequestData();
        byte[] bArrCompress = netWorkParam.isGzip() ? GZipUtils.compress(requestData) : requestData.getBytes("UTF-8");
        if (bArrCompress != null) {
            TxNetWorkHelper txNetWorkHelper = TxNetWorkHelper.getInstance();
            StringBuilder sb = new StringBuilder("start write bytes size: ");
            sb.append(bArrCompress.length);
            txNetWorkHelper.logDebug("JsonHttpRequest", sb.toString());
        }
        bufferedOutputStream.write(bArrCompress);
        bufferedOutputStream.flush();
        bufferedOutputStream.close();
        outputStream.close();
        TxNetWorkHelper.getInstance().logDebug("JsonHttpRequest", "end write bytes!");
    }

    @Override // com.tencent.could.component.common.ai.net.IHttpRequest
    public void cleanExecute() {
        synchronized (JsonHttpRequest.class) {
            if (this.a != null) {
                this.a.cleanListener();
                this.a = null;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x00c5 A[Catch: all -> 0x0238, IOException -> 0x023a, TRY_LEAVE, TryCatch #1 {IOException -> 0x023a, blocks: (B:98:0x001a, B:100:0x0026, B:102:0x0032, B:104:0x0044, B:106:0x0048, B:108:0x0054, B:110:0x0066, B:112:0x006a, B:114:0x0072, B:116:0x007d, B:118:0x0085, B:120:0x00a3, B:122:0x00c5, B:140:0x0143, B:142:0x0170, B:143:0x0178, B:145:0x017e, B:146:0x0194, B:149:0x019e, B:150:0x01a8, B:152:0x01b2, B:153:0x01b7, B:155:0x01c1, B:156:0x01c6, B:158:0x01dc, B:159:0x01ea, B:161:0x01f2, B:163:0x020c, B:166:0x021d, B:167:0x0237, B:139:0x0139), top: B:177:0x001a }] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0139 A[Catch: all -> 0x0238, IOException -> 0x023a, TRY_ENTER, TryCatch #1 {IOException -> 0x023a, blocks: (B:98:0x001a, B:100:0x0026, B:102:0x0032, B:104:0x0044, B:106:0x0048, B:108:0x0054, B:110:0x0066, B:112:0x006a, B:114:0x0072, B:116:0x007d, B:118:0x0085, B:120:0x00a3, B:122:0x00c5, B:140:0x0143, B:142:0x0170, B:143:0x0178, B:145:0x017e, B:146:0x0194, B:149:0x019e, B:150:0x01a8, B:152:0x01b2, B:153:0x01b7, B:155:0x01c1, B:156:0x01c6, B:158:0x01dc, B:159:0x01ea, B:161:0x01f2, B:163:0x020c, B:166:0x021d, B:167:0x0237, B:139:0x0139), top: B:177:0x001a }] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0170 A[Catch: all -> 0x0238, IOException -> 0x023a, TryCatch #1 {IOException -> 0x023a, blocks: (B:98:0x001a, B:100:0x0026, B:102:0x0032, B:104:0x0044, B:106:0x0048, B:108:0x0054, B:110:0x0066, B:112:0x006a, B:114:0x0072, B:116:0x007d, B:118:0x0085, B:120:0x00a3, B:122:0x00c5, B:140:0x0143, B:142:0x0170, B:143:0x0178, B:145:0x017e, B:146:0x0194, B:149:0x019e, B:150:0x01a8, B:152:0x01b2, B:153:0x01b7, B:155:0x01c1, B:156:0x01c6, B:158:0x01dc, B:159:0x01ea, B:161:0x01f2, B:163:0x020c, B:166:0x021d, B:167:0x0237, B:139:0x0139), top: B:177:0x001a }] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x019e A[Catch: all -> 0x0238, IOException -> 0x023a, TRY_ENTER, TryCatch #1 {IOException -> 0x023a, blocks: (B:98:0x001a, B:100:0x0026, B:102:0x0032, B:104:0x0044, B:106:0x0048, B:108:0x0054, B:110:0x0066, B:112:0x006a, B:114:0x0072, B:116:0x007d, B:118:0x0085, B:120:0x00a3, B:122:0x00c5, B:140:0x0143, B:142:0x0170, B:143:0x0178, B:145:0x017e, B:146:0x0194, B:149:0x019e, B:150:0x01a8, B:152:0x01b2, B:153:0x01b7, B:155:0x01c1, B:156:0x01c6, B:158:0x01dc, B:159:0x01ea, B:161:0x01f2, B:163:0x020c, B:166:0x021d, B:167:0x0237, B:139:0x0139), top: B:177:0x001a }] */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01b2 A[Catch: all -> 0x0238, IOException -> 0x023a, TryCatch #1 {IOException -> 0x023a, blocks: (B:98:0x001a, B:100:0x0026, B:102:0x0032, B:104:0x0044, B:106:0x0048, B:108:0x0054, B:110:0x0066, B:112:0x006a, B:114:0x0072, B:116:0x007d, B:118:0x0085, B:120:0x00a3, B:122:0x00c5, B:140:0x0143, B:142:0x0170, B:143:0x0178, B:145:0x017e, B:146:0x0194, B:149:0x019e, B:150:0x01a8, B:152:0x01b2, B:153:0x01b7, B:155:0x01c1, B:156:0x01c6, B:158:0x01dc, B:159:0x01ea, B:161:0x01f2, B:163:0x020c, B:166:0x021d, B:167:0x0237, B:139:0x0139), top: B:177:0x001a }] */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01c1 A[Catch: all -> 0x0238, IOException -> 0x023a, TryCatch #1 {IOException -> 0x023a, blocks: (B:98:0x001a, B:100:0x0026, B:102:0x0032, B:104:0x0044, B:106:0x0048, B:108:0x0054, B:110:0x0066, B:112:0x006a, B:114:0x0072, B:116:0x007d, B:118:0x0085, B:120:0x00a3, B:122:0x00c5, B:140:0x0143, B:142:0x0170, B:143:0x0178, B:145:0x017e, B:146:0x0194, B:149:0x019e, B:150:0x01a8, B:152:0x01b2, B:153:0x01b7, B:155:0x01c1, B:156:0x01c6, B:158:0x01dc, B:159:0x01ea, B:161:0x01f2, B:163:0x020c, B:166:0x021d, B:167:0x0237, B:139:0x0139), top: B:177:0x001a }] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01dc A[Catch: all -> 0x0238, IOException -> 0x023a, TryCatch #1 {IOException -> 0x023a, blocks: (B:98:0x001a, B:100:0x0026, B:102:0x0032, B:104:0x0044, B:106:0x0048, B:108:0x0054, B:110:0x0066, B:112:0x006a, B:114:0x0072, B:116:0x007d, B:118:0x0085, B:120:0x00a3, B:122:0x00c5, B:140:0x0143, B:142:0x0170, B:143:0x0178, B:145:0x017e, B:146:0x0194, B:149:0x019e, B:150:0x01a8, B:152:0x01b2, B:153:0x01b7, B:155:0x01c1, B:156:0x01c6, B:158:0x01dc, B:159:0x01ea, B:161:0x01f2, B:163:0x020c, B:166:0x021d, B:167:0x0237, B:139:0x0139), top: B:177:0x001a }] */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01f2 A[Catch: all -> 0x0238, IOException -> 0x023a, TryCatch #1 {IOException -> 0x023a, blocks: (B:98:0x001a, B:100:0x0026, B:102:0x0032, B:104:0x0044, B:106:0x0048, B:108:0x0054, B:110:0x0066, B:112:0x006a, B:114:0x0072, B:116:0x007d, B:118:0x0085, B:120:0x00a3, B:122:0x00c5, B:140:0x0143, B:142:0x0170, B:143:0x0178, B:145:0x017e, B:146:0x0194, B:149:0x019e, B:150:0x01a8, B:152:0x01b2, B:153:0x01b7, B:155:0x01c1, B:156:0x01c6, B:158:0x01dc, B:159:0x01ea, B:161:0x01f2, B:163:0x020c, B:166:0x021d, B:167:0x0237, B:139:0x0139), top: B:177:0x001a }] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x021d A[Catch: all -> 0x0238, IOException -> 0x023a, TRY_ENTER, TryCatch #1 {IOException -> 0x023a, blocks: (B:98:0x001a, B:100:0x0026, B:102:0x0032, B:104:0x0044, B:106:0x0048, B:108:0x0054, B:110:0x0066, B:112:0x006a, B:114:0x0072, B:116:0x007d, B:118:0x0085, B:120:0x00a3, B:122:0x00c5, B:140:0x0143, B:142:0x0170, B:143:0x0178, B:145:0x017e, B:146:0x0194, B:149:0x019e, B:150:0x01a8, B:152:0x01b2, B:153:0x01b7, B:155:0x01c1, B:156:0x01c6, B:158:0x01dc, B:159:0x01ea, B:161:0x01f2, B:163:0x020c, B:166:0x021d, B:167:0x0237, B:139:0x0139), top: B:177:0x001a }] */
    @Override // com.tencent.could.component.common.ai.net.IHttpRequest
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void execute() throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 606
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.could.component.common.ai.net.JsonHttpRequest.execute():void");
    }

    @Override // com.tencent.could.component.common.ai.net.IHttpRequest
    public void setNetWorkParam(NetWorkParam netWorkParam) {
        this.b = netWorkParam;
    }

    @Override // com.tencent.could.component.common.ai.net.IHttpRequest
    public void setNeedUseDeputy(boolean z) {
        this.c = z;
    }

    @Override // com.tencent.could.component.common.ai.net.IHttpRequest
    public void setNeedIpBackUrls(boolean z, int i) {
        this.e = z;
        this.f = i;
    }

    @Override // com.tencent.could.component.common.ai.net.IHttpRequest
    public void setNeedIpBackUrl(boolean z) {
        this.d = z;
    }

    @Override // com.tencent.could.component.common.ai.net.IHttpRequest
    public void setListener(CallBackListener callBackListener) {
        this.a = callBackListener;
    }

    @Override // com.tencent.could.component.common.ai.net.IHttpRequest
    public NetWorkParam getNetWorkParam() {
        return this.b;
    }

    public CallBackListener getCallBackListener() {
        return this.a;
    }
}
