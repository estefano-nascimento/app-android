package com.tencent.could.huiyansdk.operate;

import android.content.Context;
import android.text.TextUtils;
import android.util.ArrayMap;
import com.google.gson.Gson;
import com.tencent.could.component.common.ai.eventreport.entry.NetWorkParam;
import com.tencent.could.component.common.ai.log.AiLog;
import com.tencent.could.component.common.ai.net.HttpMethod;
import com.tencent.could.component.common.ai.net.IJsonDataListener;
import com.tencent.could.component.common.ai.net.TXCHttp;
import com.tencent.could.component.common.ai.utils.TwoTuple;
import com.tencent.could.huiyansdk.base.HuiYanBaseApi;
import com.tencent.could.huiyansdk.manager.e;
import com.tencent.could.huiyansdk.utils.c;
import com.tencent.could.huiyansdk.utils.e;
import com.tencent.could.huiyansdk.utils.j;
import java.io.File;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public class a {
    public HuiYanOperateBody a;
    public Map<String, Long> b = new ArrayMap(10);

    /* JADX INFO: renamed from: com.tencent.could.huiyansdk.operate.a$a, reason: collision with other inner class name */
    public class C0260a implements IJsonDataListener {
        public final /* synthetic */ boolean a;
        public final /* synthetic */ File b;

        public C0260a(a aVar, boolean z, File file) {
            this.a = z;
            this.b = file;
        }

        @Override // com.tencent.could.component.common.ai.net.IJsonDataListener
        public void onFailed(String str) {
            e eVar = e.a.a;
            StringBuilder sb = new StringBuilder("007 onFailed s:");
            sb.append(str);
            eVar.a(2, "OperateInfoManager", sb.toString());
        }

        @Override // com.tencent.could.component.common.ai.net.IJsonDataListener
        public void onSuccess(String str) {
            File file;
            e eVar = e.a.a;
            StringBuilder sb = new StringBuilder("upload 007 info success! ");
            sb.append(str);
            eVar.a(1, "OperateInfoManager", sb.toString());
            if (!this.a || (file = this.b) == null || file.delete()) {
                return;
            }
            e eVar2 = e.a.a;
            StringBuilder sb2 = new StringBuilder("upload content success, but delete file error : path ");
            sb2.append(this.b.getAbsolutePath());
            eVar2.a(2, "OperateInfoManager", sb2.toString());
        }
    }

    public static final class b {
        public static final a a = new a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str, boolean z, File file) {
        TwoTuple<String, String> twoTupleA = c.a(false);
        if (twoTupleA == null) {
            e.a.a.a(2, "OperateInfoManager", "getRequestConnectIp is null!");
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(twoTupleA.first);
        sb.append("/api/sdk/monitor/reportV1");
        String string = sb.toString();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(twoTupleA.second);
        sb2.append("/api/sdk/monitor/reportV1");
        TXCHttp.sendRequest(NetWorkParam.NetWorkParamBuilder.newBuilder().setUrl(string).setDeputyUrl(sb2.toString()).setHttpMethod(HttpMethod.POST).setRequestHeaders(null).setGzip(true).setRequestData(str).createNetWorkParam(), new C0260a(this, z, file));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        String string;
        Context contextA = HuiYanBaseApi.a.a.a();
        if (contextA == null) {
            e.a.a.a(2, "OperateInfoManager", "current context is null!");
            string = "";
        } else {
            StringBuilder sb = new StringBuilder("cloud-huiyan");
            sb.append(File.separator);
            sb.append("operate");
            String string2 = sb.toString();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(contextA.getFilesDir());
            sb2.append(File.separator);
            sb2.append(string2);
            string = sb2.toString();
        }
        if (TextUtils.isEmpty(string)) {
            e.a.a.a(2, "OperateInfoManager", "dirPath is empty!");
            return;
        }
        File[] fileArrListFiles = new File(string).listFiles();
        if (fileArrListFiles == null || fileArrListFiles.length == 0) {
            return;
        }
        for (File file : fileArrListFiles) {
            if (!file.isDirectory()) {
                try {
                    if (file.lastModified() < System.currentTimeMillis() - 259200000 && !file.delete()) {
                        e eVar = e.a.a;
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append("delete file error : path ");
                        sb3.append(file.getCanonicalPath());
                        eVar.a(2, "OperateInfoManager", sb3.toString());
                    }
                } catch (IOException e) {
                    e eVar2 = e.a.a;
                    StringBuilder sb4 = new StringBuilder("readAnCheckLocalFile error : ");
                    sb4.append(e.getMessage());
                    eVar2.a(2, "OperateInfoManager", sb4.toString());
                }
            }
        }
    }

    public final void a() {
        j.a.a.a(new Runnable() { // from class: com.tencent.could.huiyansdk.operate.a$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.c();
            }
        });
    }

    public final void a(final String str, final boolean z, File file) {
        if (TextUtils.isEmpty(str)) {
            e.a.a.a(2, "OperateInfoManager", "doUploadInfo content is empty!");
            return;
        }
        e.a.a.a(2, "OperateInfoManager", "real upload info!");
        final File file2 = null;
        j.a.a.a(new Runnable() { // from class: com.tencent.could.huiyansdk.operate.a$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.b(str, z, file2);
            }
        });
    }

    public void a(int i, String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(i);
        String string = sb.toString();
        HuiYanOperateBody huiYanOperateBody = this.a;
        if (huiYanOperateBody != null) {
            huiYanOperateBody.setErrorCode(string);
            this.a.setErrorMessage(str);
        }
    }

    public void a(String str, int i, long j, String str2) {
        HuiYanOperateBody huiYanOperateBody = this.a;
        if (huiYanOperateBody != null) {
            huiYanOperateBody.updateInfo(str, i, j, System.currentTimeMillis(), str2);
        }
        if ("Crash".equals(str)) {
            com.tencent.could.huiyansdk.utils.e eVar = e.a.a;
            StringBuilder sb = new StringBuilder("get crash: ");
            sb.append(str2);
            String string = sb.toString();
            if (eVar.a) {
                AiLog.error("OperateInfoManager", string);
            }
        }
    }

    public void b() {
        String json;
        try {
            json = new Gson().toJson((HuiYanOperateBody) this.a.clone());
        } catch (Exception e) {
            e.a.a.a(2, "OperateInfoManager", e.getMessage());
            json = "";
        }
        a(json, false, null);
    }

    public void a(String str, int i, boolean z, String str2) {
        try {
            if (i == 1) {
                this.b.put(str, Long.valueOf(System.currentTimeMillis()));
                return;
            }
            if (i == 2) {
                if (!this.b.containsKey(str)) {
                    com.tencent.could.huiyansdk.manager.e eVar = e.a.a;
                    StringBuilder sb = new StringBuilder("not found event start:");
                    sb.append(str);
                    eVar.a(2, "OperateInfoManager", sb.toString());
                    return;
                }
                long jCurrentTimeMillis = System.currentTimeMillis() - this.b.get(str).longValue();
                if (jCurrentTimeMillis > 0) {
                    if (z) {
                        a(str, -1, jCurrentTimeMillis, str2);
                    } else {
                        a(str, 1, jCurrentTimeMillis, str2);
                    }
                    this.b.remove(str);
                }
            }
        } catch (Exception e) {
            com.tencent.could.huiyansdk.utils.e eVar2 = e.a.a;
            StringBuilder sb2 = new StringBuilder("opOperateTimeEvent error! action: ");
            sb2.append(str);
            sb2.append(" exc: ");
            sb2.append(e.getLocalizedMessage());
            String string = sb2.toString();
            if (eVar2.a) {
                AiLog.error("OperateInfoManager", string);
            }
        }
    }
}
