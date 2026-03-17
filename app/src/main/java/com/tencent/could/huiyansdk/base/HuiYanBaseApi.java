package com.tencent.could.huiyansdk.base;

import android.content.Context;
import android.graphics.Rect;
import com.tencent.could.huiyansdk.entity.HuiYanBaseConfig;
import com.tencent.could.huiyansdk.enums.HuiYanLiveMode;
import com.tencent.could.huiyansdk.helper.b;
import com.tencent.could.huiyansdk.manager.e;
import com.tencent.youtu.sdkkitframework.framework.YtSDKKitFramework;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes10.dex */
public class HuiYanBaseApi {
    public WeakReference<Context> a;
    public HuiYanBaseCallBack b;
    public HuiYanBaseConfig c;
    public volatile boolean d = false;

    public static final class a {
        public static final HuiYanBaseApi a = new HuiYanBaseApi();
    }

    public void a(int i, int i2) {
        e eVar = e.a.a;
        StringBuilder sb = new StringBuilder("updatePreviewSize width:");
        sb.append(i);
        sb.append(" height:");
        sb.append(i2);
        eVar.a(1, "HuiYanBaseApi", sb.toString());
        b bVar = b.a.a;
        YtSDKKitFramework.getInstance().setPreviewRect(new Rect(0, 0, i, i2));
    }

    public HuiYanLiveMode b() {
        HuiYanBaseConfig huiYanBaseConfig = this.c;
        return huiYanBaseConfig == null ? HuiYanLiveMode.ACTION_REFLECT_MODE : huiYanBaseConfig.getHuiYanLiveMode();
    }

    public boolean c() {
        HuiYanBaseConfig huiYanBaseConfig = this.c;
        if (huiYanBaseConfig == null) {
            return true;
        }
        return huiYanBaseConfig.isOpenCheckRiskMode();
    }

    public Context a() {
        WeakReference<Context> weakReference = this.a;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public void a(String str, int i, long j, String str2) {
        HuiYanBaseCallBack huiYanBaseCallBack = this.b;
        if (huiYanBaseCallBack != null) {
            huiYanBaseCallBack.updateOperateInfo(str, i, j, str2);
        }
    }
}
