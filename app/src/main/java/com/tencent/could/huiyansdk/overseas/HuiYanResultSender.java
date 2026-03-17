package com.tencent.could.huiyansdk.overseas;

import android.text.TextUtils;
import android.util.Base64;
import com.dynatrace.android.agent.AdkSettings;
import com.google.gson.Gson;
import com.tencent.cloud.overseas.R;
import com.tencent.could.component.common.ai.eventreport.entry.NetWorkParam;
import com.tencent.could.component.common.ai.net.HttpMethod;
import com.tencent.could.component.common.ai.net.IJsonDataListener;
import com.tencent.could.component.common.ai.net.TXCHttp;
import com.tencent.could.component.common.ai.utils.GZipUtils;
import com.tencent.could.component.common.ai.utils.TwoTuple;
import com.tencent.could.huiyansdk.api.HuiYanResultDataCallBack;
import com.tencent.could.huiyansdk.api.b;
import com.tencent.could.huiyansdk.api.e;
import com.tencent.could.huiyansdk.api.j;
import com.tencent.could.huiyansdk.base.HuiYanBaseApi;
import com.tencent.could.huiyansdk.common.a;
import com.tencent.could.huiyansdk.entity.CompareResult;
import com.tencent.could.huiyansdk.entity.ConfigResult;
import com.tencent.could.huiyansdk.entity.HostEntity;
import com.tencent.could.huiyansdk.entity.HuiYanOsAuthLight;
import com.tencent.could.huiyansdk.entity.HuiYanOsAuthLiveness;
import com.tencent.could.huiyansdk.entity.HuiYanOsAuthResult;
import com.tencent.could.huiyansdk.entity.HuiYanSdkConfig;
import com.tencent.could.huiyansdk.entity.LightDataRequest;
import com.tencent.could.huiyansdk.entity.LivenessRequest;
import com.tencent.could.huiyansdk.entity.OverSeaResult;
import com.tencent.could.huiyansdk.entity.ResultData;
import com.tencent.could.huiyansdk.entity.TuringResultCacheEntity;
import com.tencent.could.huiyansdk.fragments.AuthingFragment;
import com.tencent.could.huiyansdk.fragments.e;
import com.tencent.could.huiyansdk.manager.e;
import com.tencent.could.huiyansdk.operate.HuiYanOperateBody;
import com.tencent.could.huiyansdk.operate.a;
import com.tencent.could.huiyansdk.turing.f;
import com.tencent.could.huiyansdk.utils.CommonUtils;
import com.tencent.could.huiyansdk.utils.c;
import com.tencent.could.huiyansdk.utils.d;

/* JADX INFO: loaded from: classes10.dex */
public class HuiYanResultSender {
    public static final String TAG = "HuiYanResultSender";
    public static final int TIMEOUT_MS = 60000;
    public HuiYanOsAuthCallBack authCallBack;
    public HuiYanConfigCallback configCallback;
    public HuiYanResultCallBack resultCallBack;
    public HuiYanResultDataCallBack resultDataCallBack;

    public static String[] getBackIpUrls(String str) {
        String[] backUpIPs = HuiYanOsApiImp.getInstance().getOsConfig().getBackUpIPs();
        if (backUpIPs == null) {
            return null;
        }
        for (int i = 0; i < backUpIPs.length; i++) {
            StringBuilder sb = new StringBuilder("https://");
            sb.append(backUpIPs[i]);
            sb.append(str);
            backUpIPs[i] = d.a(sb.toString());
        }
        return backUpIPs;
    }

    public static HuiYanResultSender getInstance() {
        return HuiYanResultSenderHolder.INSTANCE;
    }

    public static void getLiveTypeErrorEvent(String str) {
        a.b.a.a("GetLiveTypeDateUseTime", 2, true, str);
        HuiYanOperateBody huiYanOperateBody = a.b.a.a;
        if (huiYanOperateBody != null) {
            huiYanOperateBody.updateInfo("GetLiveTypeData", 1, 0L, System.currentTimeMillis());
        }
    }

    public static String getVerifyHost() {
        HostEntity hostEntityA = c.a();
        if (hostEntityA != null) {
            return hostEntityA.getMainHost();
        }
        getInstance().sendFailBackCall(288, d.a(R.string.IEngagementSignalsCallbackDefault));
        return "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendErrorResult(int i, String str) {
        CompareResult compareResult = new CompareResult();
        compareResult.setErrorCode(i);
        compareResult.setErrorMsg(str);
        e.a(compareResult);
    }

    public void sendAuthGetLive(String str) {
        TwoTuple<String, String> twoTupleA = c.a(false);
        if (twoTupleA == null) {
            sendAuthOnFail(288, d.a(R.string.IEngagementSignalsCallbackDefault));
            CommonUtils.closeCurrentFragment();
            return;
        }
        String turingResultDate = "";
        a.b.a.a("GetLiveTypeDateUseTime", 1, false, "");
        StringBuilder sb = new StringBuilder();
        sb.append(twoTupleA.first);
        sb.append("/api/v1/crypt/light");
        String strA = d.a(sb.toString());
        StringBuilder sb2 = new StringBuilder();
        sb2.append(twoTupleA.second);
        sb2.append("/api/v1/crypt/light");
        String strA2 = d.a(sb2.toString());
        StringBuilder sb3 = new StringBuilder();
        sb3.append(getBackIpUrl());
        sb3.append("/api/v1/crypt/light");
        d.a(sb3.toString());
        String[] backIpUrls = getBackIpUrls("/api/v1/crypt/light");
        int length = backIpUrls != null ? 3 + backIpUrls.length : 3;
        com.tencent.could.huiyansdk.manager.e eVar = e.a.a;
        StringBuilder sb4 = new StringBuilder("requestUrl: ");
        sb4.append(strA);
        eVar.a(1, TAG, sb4.toString());
        final Gson gson = new Gson();
        TuringResultCacheEntity turingResultCacheEntity = f.a.a.f;
        if (turingResultCacheEntity != null) {
            turingResultDate = turingResultCacheEntity.getTuringResultDate();
        } else {
            e.a.a.a(2, "HuiYanSdkImp", "turing result cache entity is null.");
        }
        c.a(NetWorkParam.NetWorkParamBuilder.newBuilder().setRequestData(gson.toJson(new LightDataRequest(str, turingResultDate))).setUrl(strA).setDeputyUrl(strA2).setRetryTimes(length).setHttpMethod(HttpMethod.POST).setTimeOutTimes(TIMEOUT_MS).setConnectTimeOut(TIMEOUT_MS).setGzip(false).createNetWorkParam(), new IJsonDataListener() { // from class: com.tencent.could.huiyansdk.overseas.HuiYanResultSender.1
            @Override // com.tencent.could.component.common.ai.net.IJsonDataListener
            public void onFailed(String str2) {
                com.tencent.could.huiyansdk.manager.e eVar2 = e.a.a;
                StringBuilder sb5 = new StringBuilder("GET_LIGHT_TYPE network error: ");
                sb5.append(str2);
                eVar2.a(2, HuiYanResultSender.TAG, sb5.toString());
                HuiYanResultSender.this.sendAuthOnFail(210, d.a(R.string.ICustomTabsService_Parcel));
                HuiYanResultSender.getLiveTypeErrorEvent(str2);
                CommonUtils.closeCurrentFragment();
            }

            @Override // com.tencent.could.component.common.ai.net.IJsonDataListener
            public void onSuccess(String str2) {
                HuiYanOsAuthLight huiYanOsAuthLight = (HuiYanOsAuthLight) gson.fromJson(str2, HuiYanOsAuthLight.class);
                if (huiYanOsAuthLight == null) {
                    e.a.a.a(2, HuiYanResultSender.TAG, "huiYanOsAuthLight is null");
                    HuiYanResultSender.this.sendAuthOnFail(210, d.a(R.string.ICustomTabsService_Parcel));
                    HuiYanResultSender.getLiveTypeErrorEvent("huiYanOsAuthLight is null");
                    CommonUtils.closeCurrentFragment();
                    return;
                }
                if (huiYanOsAuthLight.getCode() != 0) {
                    HuiYanResultSender.getLiveTypeErrorEvent(huiYanOsAuthLight.getMessage());
                    HuiYanResultSender.this.sendAuthOnFail(huiYanOsAuthLight.getCode(), huiYanOsAuthLight.getMessage());
                    CommonUtils.closeCurrentFragment();
                    return;
                }
                a.b.a.a("GetLiveTypeDateUseTime", 2, false, "");
                HuiYanOperateBody huiYanOperateBody = a.b.a.a;
                if (huiYanOperateBody != null) {
                    huiYanOperateBody.updateInfo("GetLiveTypeData", 1, 1L, System.currentTimeMillis());
                }
                a.b.a.a("LocalCheckUseTime", 1, false, "");
                String cameraFingerprintParam = huiYanOsAuthLight.getData().getCameraFingerprintParam();
                HuiYanSdkConfig huiYanSdkConfigB = j.a.a.b();
                if (huiYanSdkConfigB.isUseBackCamera() || huiYanSdkConfigB.isLandMode()) {
                    e.a.a.a(1, "HuiYanSdkImp", "isUseBackCamera set param with empty!");
                    cameraFingerprintParam = "";
                }
                if (HuiYanBaseApi.a.a.c()) {
                    boolean zIsEmpty = TextUtils.isEmpty(cameraFingerprintParam);
                    TuringResultCacheEntity turingResultCacheEntity2 = f.a.a.f;
                    if (turingResultCacheEntity2 != null) {
                        turingResultCacheEntity2.setNeedFrameCheck(!zIsEmpty);
                    }
                    f fVar = f.a.a;
                    TuringResultCacheEntity turingResultCacheEntity3 = fVar.f;
                    if (turingResultCacheEntity3 != null) {
                        turingResultCacheEntity3.setFrameParam(cameraFingerprintParam);
                    }
                    if (!fVar.k || fVar.g == null) {
                        e.a.a.a(2, "TuringSdkHelper", "need turing frame check, turing is not create!");
                    } else {
                        fVar.g.a(cameraFingerprintParam);
                        if (TextUtils.isEmpty(cameraFingerprintParam)) {
                            b bVar = j.a.a.g;
                            if (bVar != null) {
                                bVar.updateOperateInfo("StartTuringStreamCheck", 1, 0L, "");
                            }
                        } else {
                            b bVar2 = j.a.a.g;
                            if (bVar2 != null) {
                                bVar2.updateOperateInfo("StartTuringStreamCheck", 1, 1L, "");
                            }
                        }
                    }
                    TuringResultCacheEntity turingResultCacheEntity4 = f.a.a.f;
                    if (turingResultCacheEntity4 != null) {
                        turingResultCacheEntity4.setExtraInfo("");
                    }
                }
                HuiYanResultSender.this.startHuiYanNextStep(huiYanOsAuthLight.getData().getLightData());
            }
        });
    }

    public void sendAuthOnFail(int i, String str) {
        com.tencent.could.huiyansdk.manager.e eVar = e.a.a;
        StringBuilder sb = new StringBuilder("send auth fail, code: ");
        sb.append(i);
        sb.append(" msg: ");
        sb.append(str);
        eVar.a(2, TAG, sb.toString());
        HuiYanOsAuthCallBack huiYanOsAuthCallBack = this.authCallBack;
        if (huiYanOsAuthCallBack != null) {
            huiYanOsAuthCallBack.onFail(i, str, HuiYanOsApiImp.getInstance().getCurrentToken());
        }
        if (this.authCallBack != null) {
            this.authCallBack = null;
        }
        a.b.a.a(i, str);
        a.b.a.b();
    }

    public void sendOnPrepareOsGetConfig(final com.tencent.could.huiyansdk.api.d dVar) {
        TwoTuple<String, String> twoTupleA = c.a(false);
        StringBuilder sb = new StringBuilder();
        sb.append(twoTupleA.first);
        sb.append("/api/v1/liveness/config");
        String strA = d.a(sb.toString());
        StringBuilder sb2 = new StringBuilder();
        sb2.append(twoTupleA.second);
        sb2.append("/api/v1/liveness/config");
        String strA2 = d.a(sb2.toString());
        com.tencent.could.huiyansdk.manager.e eVar = e.a.a;
        StringBuilder sb3 = new StringBuilder("sendOnPrepareOsGetConfig requestUrl:");
        sb3.append(strA);
        eVar.a(1, TAG, sb3.toString());
        NetWorkParam netWorkParamCreateNetWorkParam = NetWorkParam.NetWorkParamBuilder.newBuilder().setRequestData("").setUrl(strA).setDeputyUrl(strA2).setRetryTimes(3).setHttpMethod(HttpMethod.POST).setTimeOutTimes(TIMEOUT_MS).setConnectTimeOut(TIMEOUT_MS).setGzip(false).createNetWorkParam();
        a.b.a.a("GetConfigDataUseTime", 1, false, "");
        TXCHttp.sendRequest(netWorkParamCreateNetWorkParam, new IJsonDataListener() { // from class: com.tencent.could.huiyansdk.overseas.HuiYanResultSender.3
            @Override // com.tencent.could.component.common.ai.net.IJsonDataListener
            public void onFailed(String str) {
                a.b.a.a("GetConfigDataUseTime", 2, true, str);
                a.b.a.a("GetConfigData", 1, -1L, str);
                com.tencent.could.huiyansdk.manager.e eVar2 = e.a.a;
                StringBuilder sb4 = new StringBuilder("sendOnPrepareOsGetConfig onFailed:");
                sb4.append(str);
                eVar2.a(1, HuiYanResultSender.TAG, sb4.toString());
                String strA3 = d.a(R.string.ICustomTabsService_Parcel);
                HuiYanResultSender.this.sendErrorResult(210, strA3);
                com.tencent.could.huiyansdk.api.d dVar2 = dVar;
                if (dVar2 != null) {
                    ((e.a) dVar2).a(strA3);
                }
            }

            @Override // com.tencent.could.component.common.ai.net.IJsonDataListener
            public void onSuccess(String str) {
                a.b.a.a("GetConfigDataUseTime", 2, false, "");
                com.tencent.could.huiyansdk.manager.e eVar2 = e.a.a;
                StringBuilder sb4 = new StringBuilder("sendOnPrepareOsGetConfig onSuccess:");
                sb4.append(str);
                eVar2.a(1, HuiYanResultSender.TAG, sb4.toString());
                ConfigResult configResult = (ConfigResult) new Gson().fromJson(str, ConfigResult.class);
                if (configResult == null || configResult.getCode() == 0) {
                    HuiYanOperateBody huiYanOperateBody = a.b.a.a;
                    if (huiYanOperateBody != null) {
                        huiYanOperateBody.updateInfo("GetConfigData", 1, 1L, System.currentTimeMillis());
                    }
                    HuiYanOsApiImp.getInstance().updateRiskMode(configResult.getData().isEnableRisk());
                    com.tencent.could.huiyansdk.api.d dVar2 = dVar;
                    if (dVar2 != null) {
                        AuthingFragment.a(com.tencent.could.huiyansdk.fragments.e.this.a);
                        return;
                    }
                    return;
                }
                a.b.a.a("GetConfigData", 1, -1L, configResult.getMessage());
                com.tencent.could.huiyansdk.manager.e eVar3 = e.a.a;
                StringBuilder sb5 = new StringBuilder("sendOnPrepareOsGetConfig error:");
                sb5.append(str);
                eVar3.a(1, HuiYanResultSender.TAG, sb5.toString());
                HuiYanResultSender.this.sendErrorResult(configResult.getCode(), configResult.getMessage());
                com.tencent.could.huiyansdk.api.d dVar3 = dVar;
                if (dVar3 != null) {
                    ((e.a) dVar3).a(configResult.getMessage());
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startHuiYanNextStep(String str) {
        HuiYanOsApi.startAuthByLightData(str, new HuiYanResultCallBack() { // from class: com.tencent.could.huiyansdk.overseas.HuiYanResultSender.2
            @Override // com.tencent.could.huiyansdk.overseas.HuiYanResultCallBack
            public void onFail(int i, String str2) {
                HuiYanResultSender.this.sendAuthOnFail(i, str2);
            }

            @Override // com.tencent.could.huiyansdk.overseas.HuiYanResultCallBack
            public void onSuccess(byte[] bArr, String str2) {
                if (bArr != null) {
                    a aVar = a.b.a;
                    long length = bArr.length / 1024;
                    HuiYanOperateBody huiYanOperateBody = aVar.a;
                    if (huiYanOperateBody != null) {
                        huiYanOperateBody.updateInfo("LivenessPackSize", 1, length, System.currentTimeMillis());
                    }
                }
                a.b.a.a("LocalCheckUseTime", 2, false, "");
                String strB = d.b(str2);
                CommonUtils.deleteFileByPath(str2);
                if (TextUtils.isEmpty(strB)) {
                    e.a.a.a(2, HuiYanResultSender.TAG, "videoData is empty");
                    HuiYanOperateBody huiYanOperateBody2 = a.b.a.a;
                    if (huiYanOperateBody2 != null) {
                        huiYanOperateBody2.updateInfo("LocalVideo", 1, 0L, System.currentTimeMillis());
                    }
                } else {
                    HuiYanOperateBody huiYanOperateBody3 = a.b.a.a;
                    if (huiYanOperateBody3 != null) {
                        huiYanOperateBody3.updateInfo("LocalVideo", 1, 1L, System.currentTimeMillis());
                    }
                }
                if (strB != null) {
                    a aVar2 = a.b.a;
                    long length2 = strB.getBytes().length / 1024;
                    HuiYanOperateBody huiYanOperateBody4 = aVar2.a;
                    if (huiYanOperateBody4 != null) {
                        huiYanOperateBody4.updateInfo("LocalVideoSize", 1, length2, System.currentTimeMillis());
                    }
                }
                String strEncodeToString = Base64.encodeToString(bArr, 2);
                LivenessRequest livenessRequest = new LivenessRequest();
                if (HuiYanOsApiImp.getInstance().getOsConfig().isOpenBOTCheck()) {
                    String str3 = a.C0257a.a.a;
                    if (!TextUtils.isEmpty(str3)) {
                        livenessRequest.setBestFrameImageFromTerminal(str3);
                        com.tencent.could.huiyansdk.manager.e eVar = e.a.a;
                        StringBuilder sb = new StringBuilder("get bot image: ");
                        sb.append(str3.length());
                        sb.append(" bytes");
                        eVar.a(1, HuiYanResultSender.TAG, sb.toString());
                    }
                }
                TuringResultCacheEntity turingResultCacheEntity = f.a.a.f;
                livenessRequest.setCameraFingerprintPackage(turingResultCacheEntity != null ? turingResultCacheEntity.getTuringFrameResult() : "");
                livenessRequest.setLiveData(strEncodeToString);
                livenessRequest.setVideo(strB);
                livenessRequest.setNeedBestFrame(false);
                final Gson gson = new Gson();
                String json = gson.toJson(livenessRequest);
                TwoTuple<String, String> twoTupleA = c.a(false);
                if (twoTupleA == null) {
                    HuiYanResultSender.this.sendAuthOnFail(288, d.a(R.string.IEngagementSignalsCallbackDefault));
                    HuiYanResultSender.this.cleanAllCallBack();
                    return;
                }
                if (json != null) {
                    com.tencent.could.huiyansdk.operate.a aVar3 = a.b.a;
                    long length3 = json.getBytes().length / 1024;
                    HuiYanOperateBody huiYanOperateBody5 = aVar3.a;
                    if (huiYanOperateBody5 != null) {
                        huiYanOperateBody5.updateInfo("SendPackSize", 1, length3, System.currentTimeMillis());
                    }
                }
                a.b.a.a("GetCompareResultUseTime", 1, false, "");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(twoTupleA.first);
                sb2.append("/api/v1/crypt/liveness");
                String strA = d.a(sb2.toString());
                StringBuilder sb3 = new StringBuilder();
                sb3.append(twoTupleA.second);
                sb3.append("/api/v1/crypt/liveness");
                String strA2 = d.a(sb3.toString());
                StringBuilder sb4 = new StringBuilder();
                sb4.append(HuiYanResultSender.getBackIpUrl());
                sb4.append("/api/v1/crypt/liveness");
                d.a(sb4.toString());
                String[] backIpUrls = HuiYanResultSender.getBackIpUrls("/api/v1/crypt/liveness");
                c.a(NetWorkParam.NetWorkParamBuilder.newBuilder().setRequestData(json).setUrl(strA).setDeputyUrl(strA2).setRetryTimes(backIpUrls != null ? 3 + backIpUrls.length : 3).setHttpMethod(HttpMethod.POST).setTimeOutTimes(HuiYanResultSender.TIMEOUT_MS).setConnectTimeOut(HuiYanResultSender.TIMEOUT_MS).setGzip(false).createNetWorkParam(), new IJsonDataListener() { // from class: com.tencent.could.huiyansdk.overseas.HuiYanResultSender.2.1
                    @Override // com.tencent.could.component.common.ai.net.IJsonDataListener
                    public void onFailed(String str4) {
                        a.b.a.a("GetCompareResultUseTime", 2, true, str4);
                        a.b.a.a("Compare", 1, -1L, str4);
                        com.tencent.could.huiyansdk.manager.e eVar2 = e.a.a;
                        StringBuilder sb5 = new StringBuilder("DO_COMPARE network error: ");
                        sb5.append(str4);
                        eVar2.a(2, HuiYanResultSender.TAG, sb5.toString());
                        HuiYanResultSender.this.sendErrorResult(210, d.a(R.string.ICustomTabsService_Parcel));
                        HuiYanResultSender.this.cleanAllCallBack();
                    }

                    @Override // com.tencent.could.component.common.ai.net.IJsonDataListener
                    public void onSuccess(String str4) {
                        e.a.a.a(1, HuiYanResultSender.TAG, "DO_COMPARE onSuccess");
                        a.b.a.a("GetCompareResultUseTime", 2, false, "");
                        HuiYanOsAuthLiveness huiYanOsAuthLiveness = (HuiYanOsAuthLiveness) gson.fromJson(str4, HuiYanOsAuthLiveness.class);
                        if (huiYanOsAuthLiveness == null) {
                            e.a.a.a(2, HuiYanResultSender.TAG, "osAuthLiveness is null");
                            com.tencent.could.huiyansdk.operate.a aVar4 = a.b.a;
                            StringBuilder sb5 = new StringBuilder("osAuthLiveness is null: ");
                            sb5.append(str4);
                            aVar4.a("Compare", 1, -1L, sb5.toString());
                            HuiYanResultSender.this.sendErrorResult(210, d.a(R.string.ICustomTabsService_Parcel));
                            HuiYanResultSender.this.cleanAllCallBack();
                            return;
                        }
                        if (huiYanOsAuthLiveness.getCode() != 0) {
                            com.tencent.could.huiyansdk.operate.a aVar5 = a.b.a;
                            StringBuilder sb6 = new StringBuilder("osAuthLiveness is code: ");
                            sb6.append(huiYanOsAuthLiveness.getCode());
                            aVar5.a("Compare", 1, -1L, sb6.toString());
                            HuiYanResultSender.this.sendErrorResult(huiYanOsAuthLiveness.getCode(), d.a(R.string.ICustomTabsServiceStub));
                            return;
                        }
                        if (HuiYanResultSender.this.resultDataCallBack != null) {
                            ResultData resultData = new ResultData();
                            resultData.setResponse(str4);
                            HuiYanResultSender.this.resultDataCallBack.onSuccessResultData(resultData);
                        }
                        String resultCode = huiYanOsAuthLiveness.getData().getResultCode();
                        if (AdkSettings.PLATFORM_TYPE_MOBILE.equals(resultCode)) {
                            HuiYanOsAuthResult huiYanOsAuthResult = new HuiYanOsAuthResult();
                            huiYanOsAuthResult.setToken(HuiYanOsApiImp.getInstance().getCurrentToken());
                            if (HuiYanResultSender.this.authCallBack != null) {
                                HuiYanResultSender.this.authCallBack.onSuccess(huiYanOsAuthResult);
                                HuiYanResultSender.this.authCallBack = null;
                            }
                            HuiYanOperateBody huiYanOperateBody6 = a.b.a.a;
                            if (huiYanOperateBody6 != null) {
                                huiYanOperateBody6.updateInfo("Compare", 1, 1L, System.currentTimeMillis());
                            }
                            a.b.a.a(0, "Success");
                            a.b.a.b();
                            CommonUtils.closeCurrentFragment();
                        } else {
                            if (!TextUtils.isEmpty(resultCode)) {
                                com.tencent.could.huiyansdk.manager.e eVar2 = e.a.a;
                                StringBuilder sb7 = new StringBuilder("DO_COMPARE network error resultCode:");
                                sb7.append(resultCode);
                                eVar2.a(1, HuiYanResultSender.TAG, sb7.toString());
                                com.tencent.could.huiyansdk.operate.a aVar6 = a.b.a;
                                StringBuilder sb8 = new StringBuilder("resultCode:");
                                sb8.append(resultCode);
                                aVar6.a("Compare", 1, -1L, sb8.toString());
                            }
                            if ("1001".equals(resultCode) || "1004".equals(resultCode)) {
                                HuiYanResultSender.this.sendErrorResult(Integer.valueOf(resultCode).intValue(), d.a(R.string.ICustomTabsServiceStubProxy));
                            } else {
                                HuiYanResultSender.this.sendErrorResult(Integer.valueOf(resultCode).intValue(), d.a(R.string.ICustomTabsServiceStub));
                            }
                        }
                        HuiYanResultSender.this.cleanAllCallBack();
                    }
                });
            }
        });
    }

    public void sendConfigSuccess(String str) {
        if (this.configCallback != null) {
            this.configCallback.onSuccess(CommonUtils.base64EncodeToString(str));
        }
        if (this.configCallback != null) {
            this.configCallback = null;
        }
    }

    public void sendFailBackCall(int i, String str) {
        HuiYanConfigCallback huiYanConfigCallback = this.configCallback;
        if (huiYanConfigCallback != null) {
            huiYanConfigCallback.onFail(i, str);
        }
        HuiYanResultCallBack huiYanResultCallBack = this.resultCallBack;
        if (huiYanResultCallBack != null) {
            huiYanResultCallBack.onFail(i, str);
        }
        if (this.configCallback == null && this.resultCallBack == null) {
            sendAuthOnFail(i, str);
        }
        cleanAllCallBack();
    }

    public void sendResultSuccess(String str, String str2) {
        if (this.resultCallBack != null) {
            OverSeaResult overSeaResult = new OverSeaResult();
            overSeaResult.setValidateData(str);
            this.resultCallBack.onSuccess(GZipUtils.compress(new Gson().toJson(overSeaResult)), str2);
        }
        if (HuiYanOsApiImp.getInstance().isNeedCleanListener()) {
            cleanAllCallBack();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cleanAllCallBack() {
        if (this.resultCallBack != null) {
            this.resultCallBack = null;
        }
        if (this.configCallback != null) {
            this.configCallback = null;
        }
        j.a.a.f();
    }

    public void setResultDataCallBack(HuiYanResultDataCallBack huiYanResultDataCallBack) {
        this.resultDataCallBack = huiYanResultDataCallBack;
    }

    public void setResultCallBack(HuiYanResultCallBack huiYanResultCallBack) {
        this.resultCallBack = huiYanResultCallBack;
        if (this.configCallback != null) {
            this.configCallback = null;
        }
    }

    public void setConfigCallback(HuiYanConfigCallback huiYanConfigCallback) {
        this.configCallback = huiYanConfigCallback;
    }

    public static final class HuiYanResultSenderHolder {
        public static final HuiYanResultSender INSTANCE = new HuiYanResultSender();
    }

    public void setAuthCallBack(HuiYanOsAuthCallBack huiYanOsAuthCallBack) {
        this.authCallBack = huiYanOsAuthCallBack;
    }

    public static String getBackIpUrl() {
        return "https://101.89.42.66";
    }
}
