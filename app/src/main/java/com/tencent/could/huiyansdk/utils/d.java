package com.tencent.could.huiyansdk.utils;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.AnimationDrawable;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Base64;
import androidx.vectordrawable.graphics.drawable.VectorDrawableCompat;
import com.tencent.cloud.overseas.R;
import com.tencent.could.huiyansdk.api.j;
import com.tencent.could.huiyansdk.base.HuiYanBaseApi;
import com.tencent.could.huiyansdk.entity.HostEntity;
import com.tencent.could.huiyansdk.manager.e;
import com.tencent.could.huiyansdk.overseas.HuiYanOsApiImp;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;

/* JADX INFO: loaded from: classes10.dex */
public class d {
    public static final HashMap<String, HostEntity> a = new a();

    public static final class a extends HashMap<String, HostEntity> {
        public a() {
            put("00", new HostEntity.Builder().mainHost("liveness-hk.faceid.qq.com").secondHost("liveness-hk.faceid.qq.com").backupIp("").build());
            put("01", new HostEntity.Builder().mainHost("liveness-sg.faceid.qq.com").secondHost("ekyc-sg.faceid.qcloud.com").backupIp("").build());
            put("02", new HostEntity.Builder().mainHost("liveness-id.faceid.qq.com").secondHost("liveness-id.faceid.qq.com").backupIp("").build());
            put("03", new HostEntity.Builder().mainHost("liveness-tha.faceid.qq.com").secondHost("liveness-tha.faceid.qq.com").backupIp("").build());
            put("04", new HostEntity.Builder().mainHost("liveness-bom.faceid.qq.com").secondHost("liveness-bom.faceid.qq.com").backupIp("").build());
            put("05", new HostEntity.Builder().mainHost("liveness-sel.faceid.qq.com").secondHost("liveness-sel.faceid.qq.com").backupIp("").build());
            put("06", new HostEntity.Builder().mainHost("liveness-tyo.faceid.qq.com").secondHost("liveness-tyo.faceid.qq.com").backupIp("").build());
            put("07", new HostEntity.Builder().mainHost("liveness-fra.faceid.qq.com").secondHost("liveness-fra.faceid.qq.com").backupIp("").build());
            put("08", new HostEntity.Builder().mainHost("liveness-mow.faceid.qq.com").secondHost("liveness-mow.faceid.qq.com").backupIp("").build());
            put("09", new HostEntity.Builder().mainHost("liveness-asb.faceid.qq.com").secondHost("liveness-asb.faceid.qq.com").backupIp("").build());
            put("10", new HostEntity.Builder().mainHost("liveness-sv.faceid.qq.com").secondHost("liveness-sv.faceid.qq.com").backupIp("").build());
            put("11", new HostEntity.Builder().mainHost("liveness-yyz.faceid.qq.com").secondHost("liveness-yyz.faceid.qq.com").backupIp("").build());
            put("12", new HostEntity.Builder().mainHost("liveness-br.faceid.qq.com").secondHost("liveness-br.faceid.qq.com").backupIp("").build());
            put("13", new HostEntity.Builder().mainHost("liveness-mys.faceid.qq.com").secondHost("liveness-mys.faceid.qq.com").backupIp("").build());
        }
    }

    public static String a(int i) {
        Context contextA = j.a.a.a();
        if (contextA == null) {
            contextA = HuiYanBaseApi.a.a.a();
        }
        return contextA.getResources().getString(i);
    }

    public static String b(String str) {
        ByteArrayOutputStream byteArrayOutputStream;
        byte[] bArr;
        if (TextUtils.isEmpty(str)) {
            e.a.a.a(2, "HYOConstUtils", "file path is empty!");
            return "";
        }
        File file = new File(str);
        if (!file.exists()) {
            e.a.a.a(2, "HYOConstUtils", "file is not exists!");
            return "";
        }
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
            try {
                byteArrayOutputStream = new ByteArrayOutputStream((int) file.length());
                try {
                    bArr = new byte[1024];
                } finally {
                }
            } finally {
            }
            while (true) {
                int i = bufferedInputStream.read(bArr, 0, 1024);
                if (-1 == i) {
                    String strEncodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
                    byteArrayOutputStream.close();
                    bufferedInputStream.close();
                    return strEncodeToString;
                }
                byteArrayOutputStream.write(bArr, 0, i);
            }
        } catch (IOException e) {
            com.tencent.could.huiyansdk.manager.e eVar = e.a.a;
            StringBuilder sb = new StringBuilder("create video base64 error: ");
            sb.append(e.getLocalizedMessage());
            eVar.a(2, "HYOConstUtils", sb.toString());
            return "";
        }
    }

    public static String a(String str) {
        String currentToken = HuiYanOsApiImp.getInstance().getCurrentToken();
        if (TextUtils.isEmpty(currentToken)) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("?token=");
        sb.append(currentToken);
        return sb.toString();
    }

    public static String a(Context context) {
        ConnectivityManager connectivityManager;
        NetworkInfo.State state;
        if (context == null || (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) == null || !f.a(context, new String[]{"android.permission.READ_PHONE_STATE"}) || !f.a(context, new String[]{"android.permission.ACCESS_NETWORK_STATE"})) {
            return "";
        }
        NetworkInfo networkInfo = connectivityManager.getNetworkInfo(1);
        if (networkInfo != null && (state = networkInfo.getState()) != null && (state == NetworkInfo.State.CONNECTING || state == NetworkInfo.State.CONNECTED)) {
            return "WI-FI";
        }
        try {
            int networkType = ((TelephonyManager) context.getSystemService("phone")).getNetworkType();
            if (networkType == 20) {
                return "5G";
            }
            switch (networkType) {
            }
            return "";
        } catch (Exception unused) {
            return "";
        }
    }

    public static AnimationDrawable a(Resources resources) {
        if (resources == null) {
            return null;
        }
        AnimationDrawable animationDrawable = new AnimationDrawable();
        animationDrawable.addFrame(VectorDrawableCompat.IsEnabledMessage(resources, R.drawable.CoroutineDebuggingKt, (Resources.Theme) null), 120);
        animationDrawable.addFrame(VectorDrawableCompat.IsEnabledMessage(resources, R.drawable._CREATION, (Resources.Theme) null), 120);
        animationDrawable.addFrame(VectorDrawableCompat.IsEnabledMessage(resources, R.drawable.ICustomTabsCallback, (Resources.Theme) null), 120);
        animationDrawable.addFrame(VectorDrawableCompat.IsEnabledMessage(resources, R.drawable._BOUNDARY, (Resources.Theme) null), 120);
        animationDrawable.addFrame(VectorDrawableCompat.IsEnabledMessage(resources, R.drawable.ICustomTabsService, (Resources.Theme) null), 120);
        animationDrawable.addFrame(VectorDrawableCompat.IsEnabledMessage(resources, R.drawable.ICustomTabsCallbackStubProxy, (Resources.Theme) null), 120);
        animationDrawable.addFrame(VectorDrawableCompat.IsEnabledMessage(resources, R.drawable.ICustomTabsCallbackStub, (Resources.Theme) null), 120);
        animationDrawable.addFrame(VectorDrawableCompat.IsEnabledMessage(resources, R.drawable.ICustomTabsServiceDefault, (Resources.Theme) null), 120);
        animationDrawable.addFrame(VectorDrawableCompat.IsEnabledMessage(resources, R.drawable.ICustomTabsCallback_Parcel, (Resources.Theme) null), 120);
        animationDrawable.addFrame(VectorDrawableCompat.IsEnabledMessage(resources, R.drawable.ICustomTabsServiceStub, (Resources.Theme) null), 120);
        animationDrawable.addFrame(VectorDrawableCompat.IsEnabledMessage(resources, R.drawable.IEngagementSignalsCallback, (Resources.Theme) null), 120);
        animationDrawable.addFrame(VectorDrawableCompat.IsEnabledMessage(resources, R.drawable.ICustomTabsServiceStubProxy, (Resources.Theme) null), 120);
        animationDrawable.addFrame(VectorDrawableCompat.IsEnabledMessage(resources, R.drawable.IEngagementSignalsCallbackDefault, (Resources.Theme) null), 120);
        animationDrawable.addFrame(VectorDrawableCompat.IsEnabledMessage(resources, R.drawable.ICustomTabsService_Parcel, (Resources.Theme) null), 120);
        animationDrawable.addFrame(VectorDrawableCompat.IsEnabledMessage(resources, R.drawable.IEngagementSignalsCallback_Parcel, (Resources.Theme) null), 120);
        animationDrawable.addFrame(VectorDrawableCompat.IsEnabledMessage(resources, R.drawable.IPostMessageService, (Resources.Theme) null), 120);
        animationDrawable.addFrame(VectorDrawableCompat.IsEnabledMessage(resources, R.drawable.IPostMessageServiceDefault, (Resources.Theme) null), 120);
        animationDrawable.addFrame(VectorDrawableCompat.IsEnabledMessage(resources, R.drawable.IEngagementSignalsCallbackStubProxy, (Resources.Theme) null), 120);
        animationDrawable.addFrame(VectorDrawableCompat.IsEnabledMessage(resources, R.drawable.IEngagementSignalsCallbackStub, (Resources.Theme) null), 120);
        animationDrawable.addFrame(VectorDrawableCompat.IsEnabledMessage(resources, R.drawable.IPostMessageServiceStub, (Resources.Theme) null), 120);
        animationDrawable.addFrame(VectorDrawableCompat.IsEnabledMessage(resources, R.drawable.ITrustedWebActivityCallback, (Resources.Theme) null), 120);
        animationDrawable.addFrame(VectorDrawableCompat.IsEnabledMessage(resources, R.drawable.ITrustedWebActivityCallbackDefault, (Resources.Theme) null), 120);
        animationDrawable.addFrame(VectorDrawableCompat.IsEnabledMessage(resources, R.drawable.IPostMessageServiceStubProxy, (Resources.Theme) null), 120);
        animationDrawable.addFrame(VectorDrawableCompat.IsEnabledMessage(resources, R.drawable.IPostMessageService_Parcel, (Resources.Theme) null), 120);
        animationDrawable.addFrame(VectorDrawableCompat.IsEnabledMessage(resources, R.drawable.ITrustedWebActivityCallback_Parcel, (Resources.Theme) null), 120);
        animationDrawable.addFrame(VectorDrawableCompat.IsEnabledMessage(resources, R.drawable.ITrustedWebActivityServiceDefault, (Resources.Theme) null), 120);
        return animationDrawable;
    }
}
