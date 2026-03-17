package com.tencent.could.huiyansdk.api;

import android.text.TextUtils;
import com.tencent.could.huiyansdk.R;
import com.tencent.could.huiyansdk.api.j;
import com.tencent.could.huiyansdk.base.HuiYanBaseApi;
import com.tencent.could.huiyansdk.base.HuiYanBaseCallBack;
import com.tencent.could.huiyansdk.entity.CompareResult;
import com.tencent.could.huiyansdk.entity.HuiYanSdkConfig;
import com.tencent.could.huiyansdk.entity.LiveDataCheckResult;
import com.tencent.could.huiyansdk.fragments.AuthingFragment;
import com.tencent.could.huiyansdk.fragments.BaseFragment;
import com.tencent.could.huiyansdk.helper.b;
import com.tencent.could.huiyansdk.manager.a;
import com.tencent.could.huiyansdk.manager.e;
import com.tencent.could.huiyansdk.utils.CommonUtils;
import com.tencent.youtu.sdkkitframework.framework.YtSDKKitConfigHelper;
import com.tencent.youtu.sdkkitframework.framework.YtSDKKitFramework;
import java.util.HashMap;
import org.json.JSONException;

/* JADX INFO: loaded from: classes10.dex */
public class e {
    public static String a(String[] strArr) {
        String string = "";
        for (int i = 0; i < strArr.length; i++) {
            int i2 = Integer.parseInt(strArr[i]);
            if (i2 == 0 || i2 == 1) {
                StringBuilder sb = new StringBuilder();
                sb.append(string);
                sb.append("blink");
                string = sb.toString();
            } else if (i2 == 2) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(string);
                sb2.append("mouth");
                string = sb2.toString();
            } else if (i2 == 3) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(string);
                sb3.append("node");
                string = sb3.toString();
            } else if (i2 == 4) {
                StringBuilder sb4 = new StringBuilder();
                sb4.append(string);
                sb4.append("shake");
                string = sb4.toString();
            } else if (i2 == 5) {
                StringBuilder sb5 = new StringBuilder();
                sb5.append(string);
                sb5.append("silence");
                string = sb5.toString();
            }
            if (i != strArr.length - 1) {
                StringBuilder sb6 = new StringBuilder();
                sb6.append(string);
                sb6.append(",");
                string = sb6.toString();
            }
        }
        return string;
    }

    public static void a(CompareResult compareResult) {
        BaseFragment baseFragmentA = a.C0258a.a.a();
        if (baseFragmentA instanceof AuthingFragment) {
            ((AuthingFragment) baseFragmentA).a((Object) compareResult);
        } else {
            e.a.a.a(2, "HuiYanSdkImp", "current fragment is null!");
            CommonUtils.sendErrorAndExitAuth(compareResult.getErrorCode(), compareResult.getErrorMsg());
        }
    }

    public static void a(String str) {
        j jVar = j.a.a;
        jVar.d = false;
        HuiYanSdkConfig huiYanSdkConfigB = jVar.b();
        LiveDataCheckResult liveDataCheckResultCheckHaveColorData = CommonUtils.checkHaveColorData(str);
        if (huiYanSdkConfigB.isUseBackCamera() && liveDataCheckResultCheckHaveColorData.isHaveColorData()) {
            e.a.a.a(2, "HuiYanSdkImp", "have color data!");
            b bVar = j.a.a.g;
            if (bVar != null) {
                bVar.onBuriedPointCallBack("AuthCheckStage", "AuthLocalFail", "back camera have color data!");
            }
            CompareResult compareResult = new CompareResult();
            compareResult.setErrorCode(227);
            compareResult.setErrorMsg(jVar.a().getResources().getString(R.string.txy_use_back_camera_with_reflective));
            a(compareResult);
            return;
        }
        try {
            b.a.a.b("check_eye_open", liveDataCheckResultCheckHaveColorData.isNoAction());
        } catch (JSONException e) {
            com.tencent.could.huiyansdk.manager.e eVar = e.a.a;
            StringBuilder sb = new StringBuilder("update sdk config error: ");
            sb.append(e.getLocalizedMessage());
            eVar.a(2, "HuiYanSdkImp", sb.toString());
        }
        com.tencent.could.huiyansdk.helper.b bVar2 = b.a.a;
        if (bVar2.a == null) {
            e.a.a.a(2, "YouTuSdkHelper", "sdk config json is null!");
        } else {
            YtSDKKitFramework.getInstance().updateSDKSetting(YtSDKKitConfigHelper.getSDKConfig(bVar2.b(), bVar2.a));
        }
        HuiYanBaseApi huiYanBaseApi = HuiYanBaseApi.a.a;
        com.tencent.could.huiyansdk.helper.b bVar3 = b.a.a;
        if (TextUtils.isEmpty(str)) {
            HuiYanBaseCallBack huiYanBaseCallBack = HuiYanBaseApi.a.a.b;
            if (huiYanBaseCallBack != null) {
                huiYanBaseCallBack.onFail(226, "");
            }
        } else if (bVar3.b == null) {
            HuiYanBaseCallBack huiYanBaseCallBack2 = HuiYanBaseApi.a.a.b;
            if (huiYanBaseCallBack2 != null) {
                huiYanBaseCallBack2.onFail(221, "");
            }
        } else {
            HashMap<String, String> map = new HashMap<>();
            map.put("response", str);
            bVar3.b.onNetworkResponseEvent(map, null);
        }
        jVar.e();
    }
}
