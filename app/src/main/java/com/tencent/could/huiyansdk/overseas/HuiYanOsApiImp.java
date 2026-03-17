package com.tencent.could.huiyansdk.overseas;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.graphics.drawable.AnimationDrawable;
import android.media.AudioTrack;
import android.os.Build;
import android.os.HandlerThread;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.dynatrace.android.agent.AdkSettings;
import com.google.common.base.Ascii;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.tencent.cloud.overseas.R;
import com.tencent.could.component.common.ai.eventreport.utils.DeviceInfoUtil;
import com.tencent.could.component.common.ai.log.AiLog;
import com.tencent.could.component.common.ai.log.AiLogConfig;
import com.tencent.could.component.common.ai.log.AiLogger;
import com.tencent.could.component.common.ai.utils.CloudCrashHandler;
import com.tencent.could.huiyansdk.activitys.LandMainAuthActivity;
import com.tencent.could.huiyansdk.activitys.MainAuthActivity;
import com.tencent.could.huiyansdk.api.HuiYanAuthEventCallBack;
import com.tencent.could.huiyansdk.api.HuiYanResultDataCallBack;
import com.tencent.could.huiyansdk.api.b;
import com.tencent.could.huiyansdk.api.c;
import com.tencent.could.huiyansdk.api.g;
import com.tencent.could.huiyansdk.api.h;
import com.tencent.could.huiyansdk.api.i;
import com.tencent.could.huiyansdk.api.j;
import com.tencent.could.huiyansdk.base.HuiYanBaseApi;
import com.tencent.could.huiyansdk.base.HuiYanBaseCallBack;
import com.tencent.could.huiyansdk.common.a;
import com.tencent.could.huiyansdk.entity.AuthUiConfig;
import com.tencent.could.huiyansdk.entity.CompareResult;
import com.tencent.could.huiyansdk.entity.HuiYanBaseConfig;
import com.tencent.could.huiyansdk.entity.HuiYanSdkConfig;
import com.tencent.could.huiyansdk.entity.LiveTypeResult;
import com.tencent.could.huiyansdk.entity.OverSeaLiveRequest;
import com.tencent.could.huiyansdk.entity.TuringResultCacheEntity;
import com.tencent.could.huiyansdk.enums.FaceAngleValidation;
import com.tencent.could.huiyansdk.enums.HuiYanAuthEvent;
import com.tencent.could.huiyansdk.enums.HuiYanAuthTipsEvent;
import com.tencent.could.huiyansdk.enums.VideoSize;
import com.tencent.could.huiyansdk.helper.b;
import com.tencent.could.huiyansdk.manager.a;
import com.tencent.could.huiyansdk.manager.e;
import com.tencent.could.huiyansdk.operate.HuiYanOperateBody;
import com.tencent.could.huiyansdk.operate.a;
import com.tencent.could.huiyansdk.turing.f;
import com.tencent.could.huiyansdk.utils.CommonUtils;
import com.tencent.could.huiyansdk.utils.d;
import com.tencent.could.huiyansdk.utils.e;
import com.tencent.could.huiyansdk.utils.n;
import com.tencent.youtu.sdkkitframework.framework.YtSDKKitFramework;
import java.io.File;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Map;
import o.ICustomTabsService;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class HuiYanOsApiImp {
    public static final String PRE_PAGE_ClASS_NAME = "com.tencent.could.huiyansdk.overseas.fragment.GuideFragment";
    public static final String TAG = "HuiYanOsApiImp";
    public HuiYanAuthEventCallBack huiYanAuthEventCallBack;
    public HuiYanOsConfig osConfig;
    private static final byte[] $$d = {46, 47, 92, Ascii.DC2, -37, 10, 4, 4, 36, -24, Ascii.DC2, 4, 0};
    private static final int $$e = 145;
    private static final byte[] $$a = {99, -27, 72, -83, 0, 3, -34, -18, Ascii.FF, -14, 4, -19, -5, 4, -26, 16, 46, -67, 6, -18, 2, 52, -41, -40, 2, -11, 6, -9, 3, 4, -26, 16, 46, -67, 6, -18, 2, 52, -26, -46, 6, -23, -5, 34, -40, 9, -8, -6, -18, 4, -26, 16, 46, -67, 6, -18, 2, 52, -42, -38, -3, 4, -10, 2, -3, -20, Ascii.GS, -40, 2, -11, 6, -9, 3, 4, -26, 16, 46, -67, 6, -18, 2, 52, -26, -46, 6, -23, -5, -3, -20, 44, -46, 6, -23, -5, 34, -40, 9, -8, -6, -18, -8, 9, -8, 19, -34, 2, -21, Ascii.FF, -22, -12, -8, 9, -8, 19, -34, 2, -21, Ascii.FF, -22, -12, 68};
    private static final int $$b = 38;
    public String currentToken = "";
    public boolean isNeedCleanListener = true;

    /* JADX INFO: renamed from: com.tencent.could.huiyansdk.overseas.HuiYanOsApiImp$6, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass6 {
        public static final /* synthetic */ int[] $SwitchMap$com$tencent$could$huiyansdk$enums$FaceAngleValidation;

        static {
            int[] iArr = new int[FaceAngleValidation.values().length];
            $SwitchMap$com$tencent$could$huiyansdk$enums$FaceAngleValidation = iArr;
            try {
                FaceAngleValidation faceAngleValidation = FaceAngleValidation.LevelLoose;
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                int[] iArr2 = $SwitchMap$com$tencent$could$huiyansdk$enums$FaceAngleValidation;
                FaceAngleValidation faceAngleValidation2 = FaceAngleValidation.LevelMedium;
                iArr2[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                int[] iArr3 = $SwitchMap$com$tencent$could$huiyansdk$enums$FaceAngleValidation;
                FaceAngleValidation faceAngleValidation3 = FaceAngleValidation.LevelStrict;
                iArr3[2] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0021 -> B:11:0x0027). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(short r7, short r8, short r9, java.lang.Object[] r10) {
        /*
            int r7 = 110 - r7
            int r8 = 21 - r8
            byte[] r0 = com.tencent.could.huiyansdk.overseas.HuiYanOsApiImp.$$a
            int r9 = r9 + 89
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L11
            r9 = r7
            r3 = r8
            r4 = r2
            goto L27
        L11:
            r3 = r2
        L12:
            int r4 = r3 + 1
            byte r5 = (byte) r9
            r1[r3] = r5
            if (r4 != r8) goto L21
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            r10[r2] = r7
            return
        L21:
            r3 = r0[r7]
            r6 = r9
            r9 = r7
            r7 = r3
            r3 = r6
        L27:
            int r7 = -r7
            int r3 = r3 + r7
            int r7 = r9 + 1
            int r9 = r3 + (-5)
            r3 = r4
            goto L12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.could.huiyansdk.overseas.HuiYanOsApiImp.a(short, short, short, java.lang.Object[]):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void b(short r5, byte r6, short r7, java.lang.Object[] r8) {
        /*
            int r5 = r5 * 2
            int r5 = r5 + 67
            int r6 = r6 * 2
            int r0 = r6 + 10
            int r7 = r7 * 2
            int r7 = r7 + 4
            byte[] r1 = com.tencent.could.huiyansdk.overseas.HuiYanOsApiImp.$$d
            byte[] r0 = new byte[r0]
            int r6 = r6 + 9
            r2 = 0
            if (r1 != 0) goto L18
            r4 = r6
            r3 = r2
            goto L2a
        L18:
            r3 = r2
        L19:
            byte r4 = (byte) r5
            r0[r3] = r4
            if (r3 != r6) goto L26
            java.lang.String r5 = new java.lang.String
            r5.<init>(r0, r2)
            r8[r2] = r5
            return
        L26:
            int r3 = r3 + 1
            r4 = r1[r7]
        L2a:
            int r4 = -r4
            int r5 = r5 + r4
            int r7 = r7 + 1
            int r5 = r5 + 7
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.could.huiyansdk.overseas.HuiYanOsApiImp.b(short, byte, short, java.lang.Object[]):void");
    }

    private HuiYanSdkConfig changeFaceAngleValidation(HuiYanSdkConfig huiYanSdkConfig, HuiYanOsConfig huiYanOsConfig) {
        int iOrdinal = huiYanOsConfig.getFaceAngleValidation().ordinal();
        if (iOrdinal == 0) {
            huiYanSdkConfig.setOpenAngleDetect(false);
            huiYanSdkConfig.setBestImageYaw(30.0f);
            huiYanSdkConfig.setBestImageRoll(30.0f);
            return huiYanSdkConfig;
        }
        if (iOrdinal == 1) {
            huiYanSdkConfig.setOpenAngleDetect(true);
            huiYanSdkConfig.setBestImageYaw(20.0f);
            huiYanSdkConfig.setBestImageRoll(20.0f);
            return huiYanSdkConfig;
        }
        if (iOrdinal != 2) {
            return huiYanSdkConfig;
        }
        huiYanSdkConfig.setOpenAngleDetect(true);
        huiYanSdkConfig.setBestImageYaw(10.0f);
        huiYanSdkConfig.setBestImageRoll(10.0f);
        return huiYanSdkConfig;
    }

    private LiveTypeResult checkLiveData(String str) {
        try {
            return (LiveTypeResult) new Gson().fromJson(str, LiveTypeResult.class);
        } catch (JsonSyntaxException unused) {
            e.a.a.a(2, TAG, "");
            return null;
        }
    }

    private HuiYanSdkConfig createHuiYanConfig(HuiYanOsConfig huiYanOsConfig) {
        e eVar = e.a.a;
        StringBuilder sb = new StringBuilder("create HuiYanSdkConfig by startConfig:");
        sb.append(huiYanOsConfig);
        eVar.a(1, TAG, sb.toString());
        HuiYanSdkConfig huiYanSdkConfig = new HuiYanSdkConfig();
        huiYanSdkConfig.setDeleteVideoCache(huiYanOsConfig.isDeleteVideoCache());
        huiYanSdkConfig.setAuthLicense(huiYanOsConfig.getAuthLicense());
        huiYanSdkConfig.setPageColorStyle(huiYanOsConfig.getPageColorStyle());
        huiYanSdkConfig.setPrepareFaceTimeOutMs(huiYanOsConfig.getAuthTimeOutMs());
        huiYanSdkConfig.setAuthTimeOutMs(huiYanOsConfig.getAuthTimeOutMs());
        huiYanSdkConfig.setLanguageStyle(huiYanOsConfig.getLanguageStyle());
        huiYanSdkConfig.setLanguageCode(huiYanOsConfig.getLanguageCode());
        huiYanSdkConfig.setCloseEncrypt(true);
        huiYanSdkConfig.setUseBackCamera(huiYanOsConfig.isUseBackCamera());
        huiYanSdkConfig.setStartActivityContext(huiYanOsConfig.getStartActivityContext());
        huiYanSdkConfig.setOpenLog(huiYanOsConfig.isOpenLog());
        huiYanSdkConfig.setOpenFullLog(huiYanOsConfig.isOpenFullLog());
        huiYanSdkConfig.setLongCheckTimeOutMs(huiYanOsConfig.getLongCheckTimeOutMs());
        huiYanSdkConfig.setOpenCheckRiskMode(huiYanOsConfig.isOpenCheckRiskMode());
        if (huiYanOsConfig.isOpenBOTCheck()) {
            huiYanSdkConfig.setOpenLongCheck(huiYanOsConfig.isOpenBOTCheck());
            huiYanSdkConfig.setNeedCropBestImageMode(huiYanOsConfig.isOpenBOTCheck());
        }
        huiYanSdkConfig.setPolicyDialogResId(R.string.write);
        huiYanSdkConfig.setShowPrivacyPolicyDialog(huiYanOsConfig.isShowPrivacyPolicyDialog());
        huiYanSdkConfig.setSmallFaceRatioThreshold(huiYanOsConfig.getSmallFaceRatioThreshold());
        huiYanSdkConfig.setBigFaceRatioThreshold(huiYanOsConfig.getBigFaceRatioThreshold());
        huiYanSdkConfig.setDisableSystemRecordScreen(huiYanOsConfig.isDisableSystemRecordScreen());
        huiYanSdkConfig.setZoomLevel(huiYanOsConfig.getZoomLevel());
        huiYanSdkConfig.setDelayTimeMsOfLoadFragment(huiYanOsConfig.getDelayTimeMsOfLoadFragment());
        huiYanSdkConfig.setRelaxed(true);
        huiYanSdkConfig.setFaceOcclusionLevel(huiYanOsConfig.getFaceOcclusionLevel());
        huiYanSdkConfig.setOtherActionCheckMouthOpen(huiYanOsConfig.isOtherActionCheckMouthOpen());
        if (huiYanOsConfig.isShowGuidePage()) {
            a.C0258a.a.a = PRE_PAGE_ClASS_NAME;
        } else {
            a.C0258a.a.a = "";
        }
        return changeFaceAngleValidation(huiYanSdkConfig, huiYanOsConfig);
    }

    private String createLiveResultString(LiveTypeResult liveTypeResult) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("errorcode", 0);
        jSONObject.put("type", 2);
        jSONObject.put("data", AdkSettings.PLATFORM_TYPE_MOBILE);
        jSONObject.put("errormsg", "OK");
        jSONObject.put("action_data", liveTypeResult.getActionData());
        jSONObject.put("color_data", liveTypeResult.getColorData());
        jSONObject.put("select_data", new JSONObject(liveTypeResult.getSelectData()));
        return jSONObject.toString();
    }

    public static HuiYanOsApiImp getInstance() {
        return HuiYanOsApiImpHolder.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getLiveTypeRequest(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("select_data")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("select_data");
                OverSeaLiveRequest overSeaLiveRequest = new OverSeaLiveRequest();
                overSeaLiveRequest.setSelectData(jSONObject2.toString());
                HuiYanResultSender.getInstance().sendConfigSuccess(new Gson().toJson(overSeaLiveRequest));
            }
        } catch (JSONException unused) {
            e.a.a.a(2, TAG, "do request content error!");
        }
    }

    private void realStartGetAuthConfigData(boolean z, HuiYanOsConfig huiYanOsConfig, HuiYanConfigCallback huiYanConfigCallback) {
        int iA;
        Context startActivityContext;
        HuiYanResultSender.getInstance().setConfigCallback(huiYanConfigCallback);
        com.tencent.could.huiyansdk.operate.a aVar = a.b.a;
        Map<String, Long> map = aVar.b;
        if (map != null) {
            map.clear();
        }
        HuiYanOperateBody huiYanOperateBody = aVar.a;
        if (huiYanOperateBody != null) {
            huiYanOperateBody.reset();
        }
        TuringResultCacheEntity turingResultCacheEntity = f.a.a.f;
        if (turingResultCacheEntity != null) {
            turingResultCacheEntity.reset();
        }
        this.isNeedCleanListener = true;
        if (huiYanOsConfig != null) {
            if (huiYanOsConfig.isOpenBOTCheck()) {
                AuthUiConfig authUiConfig = huiYanOsConfig.getAuthUiConfig();
                if (authUiConfig == null) {
                    authUiConfig = new AuthUiConfig();
                }
                authUiConfig.setVideoSize(VideoSize.SIZE_720P);
                huiYanOsConfig.setAuthUiConfig(authUiConfig);
            }
            j.a.a.c = huiYanOsConfig.getAuthUiConfig();
        }
        this.osConfig = huiYanOsConfig;
        HuiYanSdkConfig huiYanSdkConfigCreateHuiYanConfig = createHuiYanConfig(huiYanOsConfig);
        huiYanSdkConfigCreateHuiYanConfig.setWaitingUserCompare(z);
        com.tencent.could.huiyansdk.operate.a aVar2 = a.b.a;
        Context contextA = HuiYanBaseApi.a.a.a();
        HuiYanOperateBody huiYanOperateBody2 = aVar2.a;
        if (huiYanOperateBody2 != null) {
            huiYanOperateBody2.setNetWorkType(d.a(contextA));
        }
        com.tencent.could.huiyansdk.operate.a aVar3 = a.b.a;
        String str = this.currentToken;
        HuiYanOperateBody huiYanOperateBody3 = aVar3.a;
        if (huiYanOperateBody3 != null) {
            huiYanOperateBody3.setToken(str);
        }
        j.a.a.g = new b() { // from class: com.tencent.could.huiyansdk.overseas.HuiYanOsApiImp.1
            @Override // com.tencent.could.huiyansdk.api.b
            public void onBuriedPointCallBack(String str2, String str3, String str4) {
            }

            @Override // com.tencent.could.huiyansdk.api.b
            public void onOperateTimeEvent(String str2, int i, boolean z2, String str3) {
                a.b.a.a(str2, i, z2, str3);
            }

            @Override // com.tencent.could.huiyansdk.api.b
            public void onPrepare(com.tencent.could.huiyansdk.api.d dVar) {
                e.a.a.a(2, HuiYanOsApiImp.TAG, "onPrepare!");
                HuiYanResultSender.getInstance().sendOnPrepareOsGetConfig(dVar);
            }

            @Override // com.tencent.could.huiyansdk.api.b
            public void onStreamRiskDataSuccess(String str2) {
                e.a.a.a(2, HuiYanOsApiImp.TAG, "onStreamRiskDataSuccess!");
            }

            @Override // com.tencent.could.huiyansdk.api.b
            public void onTuringFaceDataSuccess(String str2) {
                e.a.a.a(2, HuiYanOsApiImp.TAG, "onTuringFaceDataSuccess!");
            }

            @Override // com.tencent.could.huiyansdk.api.b
            public void updateOperateInfo(String str2, int i, long j, String str3) {
                a.b.a.a(str2, i, j, str3);
            }
        };
        com.tencent.could.huiyansdk.api.f fVar = new com.tencent.could.huiyansdk.api.f() { // from class: com.tencent.could.huiyansdk.overseas.HuiYanOsApiImp.2
            @Override // com.tencent.could.huiyansdk.api.f
            public void onCompareSuccess(String str2, String str3) {
                HuiYanOperateBody huiYanOperateBody4 = a.b.a.a;
                if (huiYanOperateBody4 != null) {
                    huiYanOperateBody4.updateInfo("LocalCheck", 1, 1L, System.currentTimeMillis());
                }
                HuiYanResultSender.getInstance().sendResultSuccess(str2, str3);
            }

            @Override // com.tencent.could.huiyansdk.api.f
            public void onFail(int i, String str2) {
                com.tencent.could.huiyansdk.operate.a aVar4 = a.b.a;
                StringBuilder sb = new StringBuilder("code: ");
                sb.append(i);
                sb.append(" msg: ");
                sb.append(str2);
                aVar4.a("LocalCheck", 1, 0L, sb.toString());
                HuiYanResultSender.getInstance().sendFailBackCall(i, str2);
            }

            @Override // com.tencent.could.huiyansdk.api.f
            public void onSelectSuccess(String str2) {
                e.a.a.a(2, HuiYanOsApiImp.TAG, "on select success!");
                HuiYanOsApiImp.this.getLiveTypeRequest(str2);
            }
        };
        j jVar = j.a.a;
        jVar.b = huiYanSdkConfigCreateHuiYanConfig;
        e eVar = e.a.a;
        StringBuilder sb = new StringBuilder("sdkConfig getAuthTimeOutMs:");
        sb.append(jVar.b.getAuthTimeOutMs());
        sb.append(" longCheckTimeOutMs:");
        sb.append(jVar.b.getLongCheckTimeOutMs());
        sb.append(" prepareFaceTimeOutMs:");
        sb.append(jVar.b.getPrepareFaceTimeOutMs());
        eVar.a(1, "HuiYanSdkImp", sb.toString());
        boolean z2 = false;
        jVar.d = false;
        jVar.j = HuiYanAuthTipsEvent.NONE;
        jVar.f = fVar;
        jVar.e = false;
        if (HuiYanBaseApi.a.a.a() == null) {
            jVar.a(233, "context is illegal!");
            return;
        }
        HuiYanBaseApi.a.a.b = new i(jVar);
        e.a.a.a = jVar.b.isOpenLog();
        HuiYanBaseConfig huiYanBaseConfig = new HuiYanBaseConfig();
        huiYanBaseConfig.setLicense(jVar.b.getAuthLicense());
        huiYanBaseConfig.setLicenseStr(jVar.b.getAuthLicenseStr());
        huiYanBaseConfig.setModelPath(jVar.b.getUseCustomerModelPath());
        huiYanBaseConfig.setOpenCheckRiskMode(jVar.b.isOpenCheckRiskMode());
        huiYanBaseConfig.setHuiYanLiveMode(jVar.b.getHuiYanLiveMode());
        if (!jVar.b.isOpenCheckRiskMode()) {
            f.a.a.a(HuiYanBaseApi.a.a.a(), "openRiskFail");
        }
        b bVar = jVar.g;
        if (bVar != null) {
            bVar.onOperateTimeEvent("StartYTAuthUseTime", 1, false, "");
        }
        HuiYanBaseApi huiYanBaseApi = HuiYanBaseApi.a.a;
        huiYanBaseApi.c = huiYanBaseConfig;
        String license = huiYanBaseConfig.getLicense();
        String licenseStr = huiYanBaseConfig.getLicenseStr();
        try {
            iA = !TextUtils.isEmpty(license) ? b.a.a.a(license, false) : !TextUtils.isEmpty(licenseStr) ? b.a.a.a(licenseStr, true) : b.a.a.a("", false);
        } catch (com.tencent.could.huiyansdk.exception.a e) {
            com.tencent.could.huiyansdk.manager.e eVar2 = e.a.a;
            StringBuilder sb2 = new StringBuilder("init error:");
            sb2.append(e.b);
            eVar2.a(2, "HuiYanBaseApi", sb2.toString());
            HuiYanBaseCallBack huiYanBaseCallBack = huiYanBaseApi.b;
            if (huiYanBaseCallBack != null) {
                huiYanBaseCallBack.onFail(e.a, e.b);
            }
            iA = -1;
        }
        if (iA != 0) {
            StringBuilder sb3 = new StringBuilder("error code: ");
            sb3.append(iA);
            String string = sb3.toString();
            com.tencent.could.huiyansdk.api.b bVar2 = jVar.g;
            if (bVar2 != null) {
                bVar2.onBuriedPointCallBack("InitSDKStage", "YouTuInitError", string);
                return;
            }
            return;
        }
        com.tencent.could.huiyansdk.api.b bVar3 = jVar.g;
        if (bVar3 != null) {
            bVar3.onBuriedPointCallBack("InitSDKStage", "YouTuInitSuccess", "");
        }
        Context contextA2 = HuiYanBaseApi.a.a.a();
        if (contextA2 == null) {
            jVar.a(216, "please call init() function first!");
            return;
        }
        HuiYanSdkConfig huiYanSdkConfig = jVar.b;
        if (huiYanSdkConfig == null || (startActivityContext = huiYanSdkConfig.getStartActivityContext()) == null || !(startActivityContext instanceof Activity)) {
            z2 = true;
        } else {
            contextA2 = startActivityContext;
        }
        Intent intent = jVar.b.isLandMode() ? new Intent(contextA2, (Class<?>) LandMainAuthActivity.class) : new Intent(contextA2, (Class<?>) MainAuthActivity.class);
        com.tencent.could.huiyansdk.manager.e eVar3 = e.a.a;
        StringBuilder sb4 = new StringBuilder("useAppContext: ");
        sb4.append(z2);
        eVar3.a(1, "HuiYanSdkImp", sb4.toString());
        if (z2) {
            intent.addFlags(268435456);
        }
        contextA2.startActivity(intent);
        com.tencent.could.huiyansdk.api.b bVar4 = jVar.g;
        if (bVar4 != null) {
            bVar4.onBuriedPointCallBack("InitSDKStage", "HuiYanInitSuccess", "");
        }
    }

    private void sendLiveData(String str) {
        LiveTypeResult liveTypeResultCheckLiveData = checkLiveData(str);
        if (liveTypeResultCheckLiveData == null) {
            CompareResult compareResult = new CompareResult();
            compareResult.setErrorCode(220);
            compareResult.setErrorMsg("check liveData string error!");
            com.tencent.could.huiyansdk.api.e.a(compareResult);
            return;
        }
        try {
            com.tencent.could.huiyansdk.api.e.a(createLiveResultString(liveTypeResultCheckLiveData));
        } catch (JSONException unused) {
            e.a.a.a(2, TAG, "create lightData json error!");
            CompareResult compareResult2 = new CompareResult();
            compareResult2.setErrorCode(220);
            compareResult2.setErrorMsg("check liveData string error!");
            com.tencent.could.huiyansdk.api.e.a(compareResult2);
        }
    }

    public void init(Context context) throws Throwable {
        String string;
        j jVar = j.a.a;
        HuiYanBaseApi huiYanBaseApi = HuiYanBaseApi.a.a;
        if (context != null) {
            huiYanBaseApi.a = new WeakReference<>(context.getApplicationContext());
            Context contextA = HuiYanBaseApi.a.a.a();
            huiYanBaseApi.d = contextA == null ? false : com.tencent.could.huiyansdk.utils.f.a(contextA, com.tencent.could.huiyansdk.utils.f.b);
            com.tencent.could.huiyansdk.utils.e eVar = e.a.a;
            if (!eVar.b) {
                eVar.b = true;
                File externalFilesDir = context.getExternalFilesDir(null);
                if (externalFilesDir != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(externalFilesDir);
                    sb.append(File.separator);
                    sb.append("cloud-huiyan");
                    sb.append(File.separator);
                    sb.append("log");
                    string = sb.toString();
                } else {
                    string = "";
                }
                if (TextUtils.isEmpty(string)) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(context.getFilesDir());
                    sb2.append(File.separator);
                    sb2.append("cloud-huiyan");
                    sb2.append(File.separator);
                    sb2.append("log");
                    string = sb2.toString();
                }
                AiLog.init(new AiLogger(context, new AiLogConfig.AiLogConfigBuilder().setDirLog(string).setLogCat(true).setLogName("huiyan-log").setMinLevel(3).setDefaultTag("[hy-sdk-log]").setOpen(true).setFileOutTime(259200000L).create()));
            }
            e.a.a.a(1, "HuiYanBaseApi", "call huiyan init");
            a.C0257a.a.c = "v1.0.8.16";
            Object[] objArr = new Object[1];
            a((byte) 106, (byte) (-$$a[25]), r3[4], objArr);
            String str = (String) objArr[0];
            ClassLoader classLoader = HuiYanOsApiImp.class.getClassLoader();
            try {
                Object[] objArr2 = {-814379782};
                Object objColorUtils = ICustomTabsService.ColorUtils(1391704272);
                if (objColorUtils == null) {
                    objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), 1392 - Color.alpha(0), (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 33, -1455413996, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr3 = {str, classLoader, false, -1159048973, ((Constructor) objColorUtils).newInstance(objArr2), -1159048973};
                Object objColorUtils2 = ICustomTabsService.ColorUtils(145214446);
                if (objColorUtils2 == null) {
                    char trimmedLength = (char) (TextUtils.getTrimmedLength("") + 49854);
                    int i = 1252 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1));
                    int iIndexOf = TextUtils.indexOf("", "", 0) + 38;
                    byte b = $$d[12];
                    byte b2 = b;
                    Object[] objArr4 = new Object[1];
                    b(b, b2, b2, objArr4);
                    objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(trimmedLength, i, iIndexOf, -216771030, false, (String) objArr4[0], new Class[]{String.class, ClassLoader.class, Boolean.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) Gravity.getAbsoluteGravity(0, 0), (ViewConfiguration.getTapTimeout() >> 16) + 455, (ViewConfiguration.getWindowTouchSlop() >> 8) + 58), Integer.TYPE});
                }
                Object[] objArr5 = (Object[]) ((Method) objColorUtils2).invoke(null, objArr3);
                if (((int[]) objArr5[0])[0] != ((int[]) objArr5[1])[0]) {
                    ArrayList arrayList = new ArrayList();
                    String[] strArr = (String[]) objArr5[2];
                    if (strArr != null) {
                        for (String str2 : strArr) {
                            arrayList.add(str2);
                        }
                    }
                }
                byte b3 = (byte) 97;
                try {
                    byte[] bArr = $$a;
                    Object[] objArr6 = new Object[1];
                    a(b3, bArr[10], (byte) (bArr[15] + 1), objArr6);
                    Class<?> cls = Class.forName((String) objArr6[0]);
                    byte b4 = bArr[4];
                    Object[] objArr7 = new Object[1];
                    a((byte) 81, b4, (byte) (b4 | 17), objArr7);
                    Class<?> cls2 = Class.forName((String) objArr7[0]);
                    Object[] objArr8 = new Object[1];
                    a((byte) 61, (byte) (-bArr[12]), (byte) (bArr[15] + 1), objArr8);
                    Class<?> cls3 = Class.forName((String) objArr8[0]);
                    Object[] objArr9 = new Object[1];
                    a(bArr[16], (byte) (-bArr[25]), (byte) (-bArr[9]), objArr9);
                    Object objInvoke = cls.getMethod((String) objArr9[0], new Class[0]).invoke(null, new Object[0]);
                    Object[] objArr10 = new Object[1];
                    a((byte) ($$b - 1), bArr[18], (byte) (bArr[15] + 1), objArr10);
                    Class<?> cls4 = Class.forName((String) objArr10[0]);
                    byte b5 = (byte) (-bArr[41]);
                    Object[] objArr11 = new Object[1];
                    a(b5, (byte) (b5 & Ascii.SI), (byte) (-bArr[9]), objArr11);
                    Object objInvoke2 = cls4.getMethod((String) objArr11[0], new Class[0]).invoke(HuiYanOsApiImp.class, new Object[0]);
                    if (Build.VERSION.SDK_INT <= 24) {
                        byte b6 = (byte) (-bArr[62]);
                        Object[] objArr12 = new Object[1];
                        a(b6, b6, bArr[103], objArr12);
                        Method declaredMethod = cls.getDeclaredMethod((String) objArr12[0], cls3, cls2);
                        declaredMethod.setAccessible(true);
                        declaredMethod.invoke(objInvoke, str, objInvoke2);
                    } else {
                        Object[] objArr13 = new Object[1];
                        a(bArr[4], bArr[45], bArr[103], objArr13);
                        Method declaredMethod2 = cls.getDeclaredMethod((String) objArr13[0], cls2, cls3);
                        declaredMethod2.setAccessible(true);
                        declaredMethod2.invoke(objInvoke, objInvoke2, str);
                    }
                } catch (InvocationTargetException e) {
                    Throwable cause = e.getCause();
                    if (cause == null) {
                        throw e;
                    }
                    throw cause;
                }
            } catch (Throwable th) {
                Throwable cause2 = th.getCause();
                if (cause2 == null) {
                    throw th;
                }
                throw cause2;
            }
        }
        f fVar = f.a.a;
        try {
            fVar.f = new TuringResultCacheEntity();
            fVar.c();
            fVar.b = false;
            fVar.g.a(context);
            e.a.a.a(1, "TuringSdkHelper", "call turing interface init finish");
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException e2) {
            com.tencent.could.huiyansdk.manager.e eVar2 = e.a.a;
            StringBuilder sb3 = new StringBuilder("create and init turing help error ");
            sb3.append(e2.getLocalizedMessage());
            eVar2.a(2, "TuringSdkHelper", sb3.toString());
            fVar.g = null;
            fVar.k = false;
            fVar.c = false;
        }
        CloudCrashHandler.instance().init(context, "huiyan", true, "com.tencent.could", false);
        CloudCrashHandler.instance().addCrashListener(new h(jVar));
        a.C0257a.a.c = "v1.0.10.1";
        com.tencent.could.huiyansdk.operate.a aVar = a.b.a;
        HuiYanOperateBody huiYanOperateBody = new HuiYanOperateBody();
        aVar.a = huiYanOperateBody;
        huiYanOperateBody.setDeviceModel(DeviceInfoUtil.getDeviceModel());
        HuiYanOperateBody huiYanOperateBody2 = aVar.a;
        StringBuilder sb4 = new StringBuilder("android-");
        sb4.append(Build.VERSION.SDK_INT);
        huiYanOperateBody2.setOsVersion(sb4.toString());
        aVar.a.setSdkName("HuiYanSDK_Overseas");
        aVar.a.setSdkVersion("v1.0.10.1");
        HuiYanOperateBody huiYanOperateBody3 = aVar.a;
        HuiYanBaseApi huiYanBaseApi2 = HuiYanBaseApi.a.a;
        com.tencent.could.huiyansdk.helper.b bVar = b.a.a;
        huiYanOperateBody3.setYouTuVersion(YtSDKKitFramework.getInstance().version());
        aVar.a.setTuringVersion(f.a.a.a());
        aVar.a.setDeviceToken(DeviceInfoUtil.getDeviceUuid(context));
        aVar.a.setPackageName(context.getPackageName());
        String packageName = context.getPackageName();
        aVar.a.setPackageName(packageName);
        try {
            aVar.a.setPackageVersion(context.getPackageManager().getPackageInfo(packageName, 0).versionName);
        } catch (PackageManager.NameNotFoundException e3) {
            com.tencent.could.huiyansdk.manager.e eVar3 = e.a.a;
            StringBuilder sb5 = new StringBuilder("get package info error: ");
            sb5.append(e3.getLocalizedMessage());
            eVar3.a(2, "OperateInfoManager", sb5.toString());
        }
        aVar.a();
        a.C0257a.a.e = true;
    }

    public void release() {
        j jVar = j.a.a;
        HuiYanBaseApi huiYanBaseApi = HuiYanBaseApi.a.a;
        if (huiYanBaseApi.b != null) {
            huiYanBaseApi.b = null;
        }
        e.a.a.b = false;
        AiLog.release();
        com.tencent.could.huiyansdk.manager.e eVar = e.a.a;
        synchronized (eVar.b) {
            eVar.c = null;
            a.C0257a.a.f = false;
            if (eVar.a != null) {
                eVar.a.clear();
            }
            if (eVar.d != null) {
                eVar.d.removeCallbacksAndMessages(null);
                eVar.d = null;
            }
        }
        f fVar = f.a.a;
        e.a.a.a(1, "TuringSdkHelper", "call release.");
        fVar.k = false;
        if (fVar.g != null) {
            fVar.g.c();
            fVar.g = null;
        }
        if (jVar.f != null) {
            jVar.f = null;
        }
        if (jVar.a != null) {
            jVar.a = null;
        }
        jVar.e = false;
        n nVarA = n.a();
        if (nVarA.b != null) {
            nVarA.b.removeCallbacksAndMessages(null);
            nVarA.b = null;
            HandlerThread handlerThread = nVarA.a;
            if (handlerThread == null || !handlerThread.isAlive()) {
                return;
            }
            nVarA.a.quitSafely();
        }
    }

    public void setAuthEventCallBack(HuiYanAuthEventCallBack huiYanAuthEventCallBack) {
        if (huiYanAuthEventCallBack == null) {
            e.a.a.a(2, TAG, "error set HuiYanAuthEventCallBack is null!");
        } else {
            this.huiYanAuthEventCallBack = huiYanAuthEventCallBack;
            j.a.a.a = new g() { // from class: com.tencent.could.huiyansdk.overseas.HuiYanOsApiImp.5
                @Override // com.tencent.could.huiyansdk.api.g
                public void onAuthEvent(HuiYanAuthEvent huiYanAuthEvent) {
                    if (HuiYanOsApiImp.this.huiYanAuthEventCallBack != null) {
                        HuiYanOsApiImp.this.huiYanAuthEventCallBack.onAuthEvent(huiYanAuthEvent);
                    }
                }

                @Override // com.tencent.could.huiyansdk.api.g
                public void onAuthTipsEvent(HuiYanAuthTipsEvent huiYanAuthTipsEvent) {
                    if (HuiYanOsApiImp.this.huiYanAuthEventCallBack != null) {
                        HuiYanOsApiImp.this.huiYanAuthEventCallBack.onAuthTipsEvent(huiYanAuthTipsEvent);
                    }
                }

                @Override // com.tencent.could.huiyansdk.api.g
                public void onBeginTransition() {
                    if (HuiYanOsApiImp.this.huiYanAuthEventCallBack != null) {
                        HuiYanOsApiImp.this.huiYanAuthEventCallBack.onBeginTransition();
                    }
                }

                @Override // com.tencent.could.huiyansdk.api.g
                public void onEndTransition() {
                    if (HuiYanOsApiImp.this.huiYanAuthEventCallBack != null) {
                        HuiYanOsApiImp.this.huiYanAuthEventCallBack.onEndTransition();
                    }
                }

                @Override // com.tencent.could.huiyansdk.api.g
                public void onMainViewCreate(View view) {
                    if (HuiYanOsApiImp.this.huiYanAuthEventCallBack != null) {
                        HuiYanOsApiImp.this.huiYanAuthEventCallBack.onMainViewCreate(view);
                    }
                }

                @Override // com.tencent.could.huiyansdk.api.g
                public void onMainViewDestroy() {
                    if (HuiYanOsApiImp.this.huiYanAuthEventCallBack != null) {
                        HuiYanOsApiImp.this.huiYanAuthEventCallBack.onMainViewDestroy();
                    }
                }
            };
        }
    }

    public void setResultDataCallBack(HuiYanResultDataCallBack huiYanResultDataCallBack) {
        HuiYanResultSender.getInstance().setResultDataCallBack(huiYanResultDataCallBack);
    }

    public void startAuthByLightData(String str, HuiYanResultCallBack huiYanResultCallBack) {
        if (j.a.a.e) {
            e.a.a.a(2, TAG, "current process is stopped！");
            return;
        }
        HuiYanResultSender.getInstance().setResultCallBack(huiYanResultCallBack);
        if (str != null) {
            sendLiveData(CommonUtils.base64DecodeToString(str));
            return;
        }
        e.a.a.a(2, TAG, "lightData == null");
        CompareResult compareResult = new CompareResult();
        compareResult.setErrorCode(219);
        compareResult.setErrorMsg("app stop auth!");
        com.tencent.could.huiyansdk.api.e.a(compareResult);
    }

    public void startGetAuthConfigData(HuiYanOsConfig huiYanOsConfig, HuiYanConfigCallback huiYanConfigCallback) {
        realStartGetAuthConfigData(false, huiYanOsConfig, huiYanConfigCallback);
    }

    public void startHuiYanAuth(String str, HuiYanOsConfig huiYanOsConfig, HuiYanOsAuthCallBack huiYanOsAuthCallBack) {
        this.currentToken = str;
        com.tencent.could.huiyansdk.manager.e eVar = e.a.a;
        StringBuilder sb = new StringBuilder("startHuiYanAuth with: ");
        sb.append(this.currentToken);
        eVar.a(1, TAG, sb.toString());
        if (huiYanOsConfig != null) {
            if (huiYanOsConfig.isOpenCheckRiskMode()) {
                f.a.a.a(HuiYanBaseApi.a.a.a(), huiYanOsConfig.getRiskLicense());
            } else {
                f.a.a.a(HuiYanBaseApi.a.a.a(), "openRiskFail");
            }
        }
        HuiYanResultSender.getInstance().setAuthCallBack(huiYanOsAuthCallBack);
        j.a.a.h = new c() { // from class: com.tencent.could.huiyansdk.overseas.HuiYanOsApiImp.3
            @Override // com.tencent.could.huiyansdk.api.c
            public String getCurrentToken() {
                return HuiYanOsApiImp.this.currentToken;
            }

            @Override // com.tencent.could.huiyansdk.api.c
            public AnimationDrawable getWaitingAnimation() {
                return d.a(HuiYanBaseApi.a.a.a().getResources());
            }
        };
        realStartGetAuthConfigData(true, huiYanOsConfig, new HuiYanConfigCallback() { // from class: com.tencent.could.huiyansdk.overseas.HuiYanOsApiImp.4
            @Override // com.tencent.could.huiyansdk.overseas.HuiYanConfigCallback
            public void onFail(int i, String str2) {
                HuiYanResultSender.getInstance().sendAuthOnFail(i, str2);
            }

            @Override // com.tencent.could.huiyansdk.overseas.HuiYanConfigCallback
            public void onSuccess(String str2) {
                HuiYanResultSender.getInstance().sendAuthGetLive(str2);
            }
        });
        this.isNeedCleanListener = false;
    }

    public void updateRiskMode(boolean z) {
        HuiYanOsConfig huiYanOsConfig = this.osConfig;
        if (huiYanOsConfig != null) {
            huiYanOsConfig.setOpenCheckRiskMode(z);
        }
        HuiYanSdkConfig huiYanSdkConfig = j.a.a.b;
        if (huiYanSdkConfig != null) {
            huiYanSdkConfig.setOpenCheckRiskMode(z);
        }
        HuiYanBaseApi huiYanBaseApi = HuiYanBaseApi.a.a;
        synchronized (huiYanBaseApi) {
            HuiYanBaseConfig huiYanBaseConfig = huiYanBaseApi.c;
            if (huiYanBaseConfig != null) {
                huiYanBaseConfig.setOpenCheckRiskMode(z);
            }
        }
    }

    public boolean isOpenRiskMode() {
        HuiYanOsConfig huiYanOsConfig = this.osConfig;
        if (huiYanOsConfig == null) {
            return true;
        }
        return huiYanOsConfig.isOpenCheckRiskMode();
    }

    public void setCurrentToken(String str) {
        this.currentToken = str;
    }

    public boolean isNeedCleanListener() {
        return this.isNeedCleanListener;
    }

    public static final class HuiYanOsApiImpHolder {
        public static final HuiYanOsApiImp INSTANCE = new HuiYanOsApiImp();
    }

    public HuiYanOsConfig getOsConfig() {
        return this.osConfig;
    }

    public String getCurrentToken() {
        return this.currentToken;
    }
}
