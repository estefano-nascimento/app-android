package com.tencent.could.huiyansdk.helper;

import com.tencent.could.huiyansdk.base.HuiYanBaseApi;
import com.tencent.could.huiyansdk.base.HuiYanBaseCallBack;
import com.tencent.could.huiyansdk.manager.e;
import com.tencent.youtu.sdkkitframework.framework.YtSDKKitFramework;
import java.util.HashMap;

/* JADX INFO: loaded from: classes10.dex */
public class a implements YtSDKKitFramework.IYtSDKKitFrameworkEventListener {
    public final /* synthetic */ b a;

    public a(b bVar) {
        this.a = bVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0193 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005e  */
    @Override // com.tencent.youtu.sdkkitframework.framework.YtSDKKitFramework.IYtSDKKitFrameworkEventListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onFrameworkEvent(java.util.HashMap<java.lang.String, java.lang.Object> r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 624
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.could.huiyansdk.helper.a.onFrameworkEvent(java.util.HashMap):void");
    }

    @Override // com.tencent.youtu.sdkkitframework.framework.YtSDKKitFramework.IYtSDKKitFrameworkEventListener
    public void onNetworkRequestEvent(String str, String str2, HashMap<String, String> map, YtSDKKitFramework.IYtSDKKitNetResponseParser iYtSDKKitNetResponseParser) {
        if (str.contains("getLiveType")) {
            HuiYanBaseCallBack huiYanBaseCallBack = HuiYanBaseApi.a.a.b;
            if (huiYanBaseCallBack != null) {
                huiYanBaseCallBack.onOperateTimeEvent("GetConfigUseTime", 2, false, "");
            }
            this.a.b = iYtSDKKitNetResponseParser;
            e.a.a.a(2, "YouTuSdkHelper", "send call back get live");
            HuiYanBaseCallBack huiYanBaseCallBack2 = HuiYanBaseApi.a.a.b;
            if (huiYanBaseCallBack2 == null) {
                e.a.a.a(2, "YouTuSdkHelper", "send get live error, base call back is null");
            } else {
                huiYanBaseCallBack2.a(str2);
            }
        }
        if (str.contains("compare")) {
            e.a.a.a(2, "YouTuSdkHelper", "send live compare result.");
            HuiYanBaseCallBack huiYanBaseCallBack3 = HuiYanBaseApi.a.a.b;
            if (huiYanBaseCallBack3 == null) {
                e.a.a.a(2, "YouTuSdkHelper", "send get live error, base call back is null.");
            } else {
                huiYanBaseCallBack3.b(str2);
            }
        }
    }
}
