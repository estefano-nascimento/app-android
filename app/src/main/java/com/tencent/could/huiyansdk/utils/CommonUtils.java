package com.tencent.could.huiyansdk.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.graphics.YuvImage;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import com.adobe.marketing.mobile.internal.configuration.ConfigurationDownloader;
import com.dynatrace.android.agent.AdkSettings;
import com.tencent.could.component.common.ai.utils.TwoTuple;
import com.tencent.could.huiyansdk.api.j;
import com.tencent.could.huiyansdk.base.HuiYanBaseApi;
import com.tencent.could.huiyansdk.entity.LiveDataCheckResult;
import com.tencent.could.huiyansdk.enums.HuiYanAction;
import com.tencent.could.huiyansdk.fragments.BaseFragment;
import com.tencent.could.huiyansdk.manager.a;
import com.tencent.could.huiyansdk.manager.e;
import com.tencent.could.huiyansdk.utils.a;
import com.tencent.could.huiyansdk.utils.j;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class CommonUtils {

    public static final class a implements Runnable {
        public final /* synthetic */ String a;

        public a(String str) {
            this.a = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            File file = new File(this.a);
            if (file.exists() && !file.delete()) {
                com.tencent.could.huiyansdk.manager.e eVar = e.a.a;
                StringBuilder sb = new StringBuilder("delete file error， path:");
                sb.append(this.a);
                eVar.a(2, com.tencent.youtu.sdkkitframework.common.CommonUtils.TAG, sb.toString());
            }
        }
    }

    public static boolean a(boolean z, String[] strArr) {
        com.tencent.could.huiyansdk.manager.e eVar = e.a.a;
        StringBuilder sb = new StringBuilder("contain action or not: ");
        sb.append(z);
        eVar.a(1, com.tencent.youtu.sdkkitframework.common.CommonUtils.TAG, sb.toString());
        if (!z) {
            return true;
        }
        for (String str : strArr) {
            String[] strArrSplit = str.split("=");
            if (strArrSplit.length == 2 && "action_data".equals(strArrSplit[0])) {
                for (String str2 : strArrSplit[1].split(",")) {
                    if (!"5".equals(str2.trim())) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public static String base64DecodeToString(String str) {
        return new String(Base64.decode(str, 2));
    }

    public static String base64EncodeToString(String str) {
        return new String(Base64.encode(str.getBytes(), 2));
    }

    public static TwoTuple calculateTuringErrorCode(long j) {
        int i = (int) (j / (-100000));
        return new TwoTuple(Integer.valueOf(i), Integer.valueOf((int) (j % ((long) ((-100000) * i)))));
    }

    public static int[] changeActions(HuiYanAction[] huiYanActionArr) {
        if (huiYanActionArr == null || huiYanActionArr.length == 0) {
            return null;
        }
        int[] iArr = new int[huiYanActionArr.length];
        for (int i = 0; i < huiYanActionArr.length; i++) {
            int iOrdinal = huiYanActionArr[i].ordinal();
            int i2 = 2;
            if (iOrdinal != 1) {
                if (iOrdinal != 2) {
                    i2 = 4;
                    if (iOrdinal != 3) {
                        i2 = iOrdinal != 4 ? 1 : 5;
                    }
                } else {
                    i2 = 3;
                }
            }
            iArr[i] = i2;
        }
        return iArr;
    }

    public static LiveDataCheckResult checkHaveColorData(String str) {
        LiveDataCheckResult liveDataCheckResult = new LiveDataCheckResult();
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has("select_data")) {
                return liveDataCheckResult;
            }
            JSONObject jSONObject2 = jSONObject.getJSONObject("select_data");
            if (!jSONObject2.has(ConfigurationDownloader.CONFIG_CACHE_NAME)) {
                return liveDataCheckResult;
            }
            String[] strArrSplit = jSONObject2.getString(ConfigurationDownloader.CONFIG_CACHE_NAME).split("&");
            boolean z = false;
            for (String str2 : strArrSplit) {
                String[] strArrSplit2 = str2.split("=");
                if (strArrSplit2.length == 2 && "actref_ux_mode".equals(strArrSplit2[0])) {
                    if (AdkSettings.PLATFORM_TYPE_MOBILE.equals(strArrSplit2[1]) || "1".equals(strArrSplit2[1])) {
                        liveDataCheckResult.setHaveColorData(true);
                    } else {
                        liveDataCheckResult.setHaveColorData(false);
                    }
                    z = !"1".equals(strArrSplit2[1]);
                }
            }
            liveDataCheckResult.setNoAction(a(z, strArrSplit));
        } catch (NullPointerException | JSONException e) {
            com.tencent.could.huiyansdk.manager.e eVar = e.a.a;
            StringBuilder sb = new StringBuilder("check have color data json exception: ");
            sb.append(e.getLocalizedMessage());
            eVar.a(2, com.tencent.youtu.sdkkitframework.common.CommonUtils.TAG, sb.toString());
            e.printStackTrace();
        }
        return liveDataCheckResult;
    }

    public static byte[] clipNV21(byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6) {
        if (i3 % 2 == 1) {
            i3--;
        }
        if (i4 % 2 == 1) {
            i4--;
        }
        int i7 = i4 + i6;
        int i8 = ((i5 * i6) * 3) / 2;
        byte[] bArrA = a.C0261a.a.a();
        if (bArrA == null) {
            bArrA = new byte[i8];
        }
        for (int i9 = i4; i9 < i7; i9++) {
            System.arraycopy(bArr, (i9 * i) + i3, bArrA, (i9 - i4) * i5, i5);
        }
        int i10 = (i4 / 2) + i2;
        int i11 = i7 / 2;
        for (int i12 = i10; i12 < i2 + i11; i12++) {
            System.arraycopy(bArr, (i12 * i) + i3, bArrA, ((i12 - i10) + i6) * i5, i5);
        }
        return bArrA;
    }

    public static void closeCurrentFragment() {
        try {
            final BaseFragment baseFragmentA = a.C0258a.a.a();
            if (baseFragmentA != null) {
                baseFragmentA.runOnUiThread(new Runnable() { // from class: com.tencent.could.huiyansdk.utils.CommonUtils$$ExternalSyntheticLambda2
                    @Override // java.lang.Runnable
                    public final void run() {
                        baseFragmentA.exit();
                    }
                });
            }
        } catch (Exception e) {
            com.tencent.could.huiyansdk.manager.e eVar = e.a.a;
            StringBuilder sb = new StringBuilder("close current fragment error! e");
            sb.append(e.getLocalizedMessage());
            eVar.a(2, com.tencent.youtu.sdkkitframework.common.CommonUtils.TAG, sb.toString());
        }
    }

    public static boolean copyFile(String str, String str2) {
        FileOutputStream fileOutputStream;
        if (!new File(str).exists()) {
            return false;
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(str);
            try {
                fileOutputStream = new FileOutputStream(str2);
            } finally {
            }
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int i = fileInputStream.read(bArr);
                    if (i == -1) {
                        fileOutputStream.flush();
                        fileOutputStream.close();
                        fileInputStream.close();
                        return true;
                    }
                    fileOutputStream.write(bArr, 0, i);
                }
            } finally {
            }
        } catch (Exception unused) {
            e.a.a.a(2, com.tencent.youtu.sdkkitframework.common.CommonUtils.TAG, "copy video error.");
            return false;
        }
    }

    public static void deleteFileByPath(String str) {
        j.a.a.a(new a(str));
    }

    public static int dpToPx(View view, float f) {
        return Math.round(view.getResources().getDisplayMetrics().density * f);
    }

    public static Context getContext() {
        Context contextA = j.a.a.a();
        return contextA == null ? HuiYanBaseApi.a.a.a() : contextA;
    }

    public static String md5(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(null)) {
            return "";
        }
        throw null;
    }

    public static void saveDataToFile(final byte[] bArr, final int i, final int i2, final String str) {
        j.a.a.a(new Runnable() { // from class: com.tencent.could.huiyansdk.utils.CommonUtils$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                CommonUtils.a(bArr, i, i2, str);
            }
        });
    }

    public static void sendErrorAndExitAuth(int i, String str) {
        final BaseFragment baseFragmentA = a.C0258a.a.a();
        if (baseFragmentA != null) {
            baseFragmentA.runOnUiThread(new Runnable() { // from class: com.tencent.could.huiyansdk.utils.CommonUtils$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    baseFragmentA.exit();
                }
            });
        }
        j.a.a.a(i, str);
    }

    public static void a(byte[] bArr, int i, int i2, String str) {
        File file = new File("/mnt/sdcard/Camera");
        if (!file.exists()) {
            file.mkdir();
        }
        YuvImage yuvImage = new YuvImage(bArr, 17, i, i2, null);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        yuvImage.compressToJpeg(new Rect(0, 0, i, i2), 50, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        Bitmap bitmapDecodeByteArray = byteArray != null ? BitmapFactory.decodeByteArray(byteArrayOutputStream.toByteArray(), 0, byteArray.length) : null;
        try {
            if (bitmapDecodeByteArray == null) {
                e.a.a.a(2, com.tencent.youtu.sdkkitframework.common.CommonUtils.TAG, "bmp is null!");
                return;
            }
            FileOutputStream fileOutputStream = new FileOutputStream(String.format("/mnt/sdcard/Camera/%s_%d_%s_%s.jpg", str, Long.valueOf(System.currentTimeMillis()), String.valueOf(i), String.valueOf(i2)));
            bitmapDecodeByteArray.compress(Bitmap.CompressFormat.JPEG, 50, fileOutputStream);
            fileOutputStream.write(byteArrayOutputStream.toByteArray());
            fileOutputStream.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
