package com.tencent.youtu.sdkkitframework.liveness;

import android.graphics.Rect;
import android.graphics.YuvImage;
import android.util.Base64;
import com.adobe.marketing.mobile.internal.configuration.ConfigurationDownloader;
import com.microsoft.appcenter.ingestion.models.CommonProperties;
import com.tencent.youtu.sdkkitframework.common.CommonUtils;
import com.tencent.youtu.sdkkitframework.common.EncryptUtil;
import com.tencent.youtu.sdkkitframework.common.ErrorCode;
import com.tencent.youtu.sdkkitframework.common.FileUtils;
import com.tencent.youtu.sdkkitframework.common.OperateInfoManager;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import com.tencent.youtu.sdkkitframework.common.StringCode;
import com.tencent.youtu.sdkkitframework.common.YTImageData;
import com.tencent.youtu.sdkkitframework.common.YtLogger;
import com.tencent.youtu.sdkkitframework.common.YtSDKStats;
import com.tencent.youtu.sdkkitframework.common.YtSdkConfig;
import com.tencent.youtu.sdkkitframework.framework.YtFSM;
import com.tencent.youtu.sdkkitframework.framework.YtFSMBaseState;
import com.tencent.youtu.sdkkitframework.framework.YtSDKKitCommon;
import com.tencent.youtu.sdkkitframework.liveness.YtLivenessNetProtoHelper;
import com.tencent.youtu.ytagreflectlivecheck.jni.model.ActionReflectReq;
import com.tencent.youtu.ytagreflectlivecheck.jni.model.ReflectLiveReq;
import com.tencent.youtu.ytposedetect.data.ActionData;
import com.tencent.youtu.ytposedetect.jni.YTPoseDetectJNIInterface;
import java.io.ByteArrayOutputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class NetLivenessReqResultState extends YtFSMBaseState {
    public String a;
    public String c;
    public int d;
    public YTImageData e;
    public String b = "";
    public boolean f = false;
    public int g = 70;
    public HashMap<String, String> h = new HashMap<>();
    public JSONObject i = null;
    public int j = 0;
    public boolean k = false;
    public String l = "";
    public String m = "";
    public int n = 2;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f250o = false;
    public int p = 0;

    public class a extends HashMap<String, Object> {
        public a(NetLivenessReqResultState netLivenessReqResultState) {
            put(StateEvent.Name.FSM_STATE_PAUSE, YtSDKKitCommon.StateNameHelper.StateClassName.ACTION_STATE);
            put(StateEvent.Name.UI_TIPS, StringCode.MSG_FSM_PAUSE);
        }
    }

    public class b extends HashMap<String, Object> {
        public b(NetLivenessReqResultState netLivenessReqResultState) {
            put(StateEvent.Name.UI_ACTION, StateEvent.ActionValue.NET_REQ);
        }
    }

    public static void a(NetLivenessReqResultState netLivenessReqResultState) {
        if (netLivenessReqResultState.f) {
            try {
                YtFSM.getInstance().getStateByName(YtSDKKitCommon.StateNameHelper.classNameOfState(YtSDKKitCommon.StateNameHelper.StateClassName.SILENT_STATE)).handleStateAction("reset_manual_trigger", null);
                if (YtFSM.getInstance().transitNextRound(YtSDKKitCommon.StateNameHelper.classNameOfState(YtSDKKitCommon.StateNameHelper.StateClassName.SILENT_STATE)) == -1) {
                    netLivenessReqResultState.sendFSMTransitError(YtSDKKitCommon.StateNameHelper.classNameOfState(YtSDKKitCommon.StateNameHelper.StateClassName.SILENT_STATE));
                }
            } catch (Exception e) {
                StringBuilder sb = new StringBuilder("on Check response manual failed ");
                sb.append(e.getLocalizedMessage());
                String string = sb.toString();
                YtLogger.e("NetLivenessReqResultState", "on Check response manual failed", e);
                YtSDKStats.getInstance().reportInfo(string);
            }
        }
    }

    @Override // com.tencent.youtu.sdkkitframework.framework.YtFSMBaseState
    public void enter() {
        String strMakeReflectLiveReq;
        String str;
        String str2;
        String str3;
        String strGenerateSMReq;
        super.enter();
        if (this.isPause.get()) {
            YtFSM.getInstance().sendFSMEvent(new a(this));
            try {
                Thread.sleep(30L);
            } catch (InterruptedException e) {
                YtLogger.e("NetLivenessReqResultState", "Thread sleep error", e);
            }
            YtFSM.getInstance().transitNow(YtSDKKitCommon.StateNameHelper.classNameOfState(YtSDKKitCommon.StateNameHelper.StateClassName.NET_LIVENESS_REQ_RESULT_STATE));
            return;
        }
        YtFSM.getInstance().sendFSMEvent(new b(this));
        int iOrdinal = YtFSM.getInstance().getWorkMode().ordinal();
        if (iOrdinal == 2 || iOrdinal == 3) {
            CommonUtils.benchMarkBegin("make_pack_use_time");
            YtFSMBaseState stateByName = YtFSM.getInstance().getStateByName(YtSDKKitCommon.StateNameHelper.classNameOfState(YtSDKKitCommon.StateNameHelper.StateClassName.ACTION_STATE));
            if (stateByName == null) {
                YtSDKStats.getInstance().reportInfo("action request action state is null");
                YtLogger.e("NetLivenessReqResultState", "action request action state is null", null);
                return;
            }
            try {
                this.e = (YTImageData) stateByName.getStateDataBy("best_frame");
                String str4 = stateByName.getStateDataBy(CommonProperties.FRAMES) instanceof String ? (String) stateByName.getStateDataBy(CommonProperties.FRAMES) : new String(Base64.encode(((ActionData) stateByName.getStateDataBy(CommonProperties.FRAMES)).video, 2));
                String strA = a((String[]) stateByName.getStateDataBy("action_seq"));
                a();
                YtLivenessNetProtoHelper.ActionLiveReqData actionLiveReqData = new YtLivenessNetProtoHelper.ActionLiveReqData();
                YtLivenessNetProtoHelper.NetBaseInfoData netBaseInfoData = new YtLivenessNetProtoHelper.NetBaseInfoData();
                actionLiveReqData.baseInfo = netBaseInfoData;
                netBaseInfoData.appId = this.a;
                netBaseInfoData.sessionId = UUID.randomUUID().toString();
                actionLiveReqData.bestImage = new String(Base64.encode(this.e.imgData, 2));
                actionLiveReqData.actionStr = strA;
                actionLiveReqData.actionVideo = str4;
                actionLiveReqData.needEyeDetect = true;
                actionLiveReqData.needMouthDetect = true;
                actionLiveReqData.reflectConfig = this.l;
                actionLiveReqData.controlConfig = this.m;
                actionLiveReqData.colorNum = this.n;
                String strMakeActionLiveReq = YtLivenessNetProtoHelper.makeActionLiveReq(actionLiveReqData);
                OperateInfoManager.getInstance().setPackUseTime(CommonUtils.benchMarkEnd("make_pack_use_time"));
                YtFSM.getInstance().sendNetworkRequest(StringCode.NET_REPORTING, this.c, strMakeActionLiveReq, null, new h(this));
                return;
            } catch (Exception e2) {
                YtLogger.e("NetLivenessReqResultState", "action request failed", e2);
                YtSDKStats ytSDKStats = YtSDKStats.getInstance();
                StringBuilder sb = new StringBuilder("action request failed: ");
                sb.append(e2.getLocalizedMessage());
                ytSDKStats.reportInfo(sb.toString());
                YtFSM.getInstance().sendFSMEvent(new i(this, e2));
                return;
            }
        }
        if (iOrdinal == 4) {
            CommonUtils.benchMarkBegin("make_pack_use_time");
            CommonUtils.benchMarkBegin("reflect_request_s1");
            YtFSMBaseState stateByName2 = YtFSM.getInstance().getStateByName(YtSDKKitCommon.StateNameHelper.classNameOfState(YtSDKKitCommon.StateNameHelper.StateClassName.SILENT_STATE));
            YTImageData yTImageData = (YTImageData) stateByName2.getStateDataBy("best_image");
            this.e = yTImageData;
            byte[] bArrEncode = Base64.encode(yTImageData.imgData, 2);
            this.stateData.put("best_frame", this.e);
            YtFSMBaseState stateByName3 = YtFSM.getInstance().getStateByName(YtSDKKitCommon.StateNameHelper.classNameOfState(YtSDKKitCommon.StateNameHelper.StateClassName.REFLECT_STATE));
            YtFSMBaseState stateByName4 = YtFSM.getInstance().getStateByName(YtSDKKitCommon.StateNameHelper.classNameOfState(YtSDKKitCommon.StateNameHelper.StateClassName.NET_FETCH_STATE));
            ReflectLiveReq reflectLiveReq = (ReflectLiveReq) stateByName3.getStateDataBy("reflect_request_object");
            String str5 = (String) stateByName4.getStateDataBy("extra_config");
            if (str5 != null) {
                this.l = str5;
            }
            String str6 = (String) stateByName3.getStateDataBy("refcontrol_begin");
            if (str6 != null) {
                StringBuilder sb2 = new StringBuilder();
                String str7 = this.l;
                sb2.append(str7 != null ? str7 : "");
                sb2.append(" refcontrol_begin ");
                sb2.append(str6);
                this.l = sb2.toString();
            }
            String str8 = (String) stateByName4.getStateDataBy("cp_num");
            if (str8 != null) {
                this.n = Integer.parseInt(str8);
            }
            reflectLiveReq.session_id = UUID.randomUUID().toString();
            YtLivenessNetProtoHelper.ReflectLiveReqData reflectLiveReqData = new YtLivenessNetProtoHelper.ReflectLiveReqData();
            YtLivenessNetProtoHelper.NetBaseInfoData netBaseInfoData2 = new YtLivenessNetProtoHelper.NetBaseInfoData();
            reflectLiveReqData.baseInfo = netBaseInfoData2;
            netBaseInfoData2.appId = this.a;
            netBaseInfoData2.sessionId = UUID.randomUUID().toString();
            reflectLiveReqData.baseInfo.businessId = this.h.containsKey("business_id") ? this.h.get("business_id") : null;
            reflectLiveReqData.baseInfo.personId = this.h.containsKey("person_id") ? this.h.get("person_id") : null;
            reflectLiveReqData.baseInfo.personType = this.h.containsKey("person_type") ? this.h.get("person_type") : null;
            reflectLiveReqData.baseInfo.reqType = this.h.containsKey("req_type") ? this.h.get("req_type") : null;
            reflectLiveReqData.baseInfo.liveType = this.h.containsKey("live_type") ? Integer.parseInt(this.h.get("live_type")) : 0;
            reflectLiveReqData.colorData = reflectLiveReq.color_data;
            reflectLiveReqData.liveImage = new String(bArrEncode);
            reflectLiveReqData.reflectData = reflectLiveReq.reflect_data;
            reflectLiveReqData.config = this.l;
            reflectLiveReqData.colorNum = this.n;
            if (this.j == 2) {
                YuvImage yuvImage = (YuvImage) stateByName2.getStateDataBy("best_image");
                float[] fArr = (float[]) stateByName2.getStateDataBy("best_shape");
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                yuvImage.compressToJpeg(new Rect(0, 0, this.e.getWidth(), this.e.getHeight()), 95, byteArrayOutputStream);
                reflectLiveReqData.bestImage = new YtLivenessNetProtoHelper.ImageInfo(byteArrayOutputStream.toByteArray(), fArr, (String) null);
                YuvImage yuvImage2 = (YuvImage) stateByName2.getStateDataBy("openmouth_image");
                float[] fArr2 = (float[]) stateByName2.getStateDataBy("openmouth_shape");
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                yuvImage2.compressToJpeg(new Rect(0, 0, yuvImage2.getWidth(), yuvImage2.getHeight()), 95, byteArrayOutputStream2);
                reflectLiveReqData.openMouthImage = new YtLivenessNetProtoHelper.ImageInfo(byteArrayOutputStream2.toByteArray(), fArr2, (String) null);
                YuvImage yuvImage3 = (YuvImage) stateByName2.getStateDataBy("closeeye_image");
                float[] fArr3 = (float[]) stateByName2.getStateDataBy("closeeye_shape");
                ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
                yuvImage3.compressToJpeg(new Rect(0, 0, yuvImage3.getWidth(), yuvImage3.getHeight()), 95, byteArrayOutputStream3);
                reflectLiveReqData.closeEyeImage = new YtLivenessNetProtoHelper.ImageInfo(byteArrayOutputStream3.toByteArray(), fArr3, (String) null);
                strMakeReflectLiveReq = YtLivenessNetProtoHelper.makePersonLiveReq(reflectLiveReqData);
            } else {
                strMakeReflectLiveReq = YtLivenessNetProtoHelper.makeReflectLiveReq(reflectLiveReqData);
            }
            String str9 = strMakeReflectLiveReq;
            StringBuilder sb3 = new StringBuilder("begin request...uploadsize ");
            sb3.append(str9.length());
            YtLogger.d("NetLivenessReqResultState", sb3.toString());
            CommonUtils.benchMarkEnd("reflect_request_s1");
            CommonUtils.benchMarkBegin("reflect_request_s2");
            OperateInfoManager.getInstance().setPackUseTime(CommonUtils.benchMarkEnd("make_pack_use_time"));
            YtFSM.getInstance().sendNetworkRequest(StringCode.NET_REPORTING, this.c, str9, null, new j(this));
            return;
        }
        if (iOrdinal == 5) {
            try {
                CommonUtils.benchMarkBegin("make_pack_use_time");
                YtFSMBaseState stateByName5 = YtFSM.getInstance().getStateByName(YtSDKKitCommon.StateNameHelper.classNameOfState(YtSDKKitCommon.StateNameHelper.StateClassName.NET_FETCH_STATE));
                YtFSMBaseState stateByName6 = YtFSM.getInstance().getStateByName(YtSDKKitCommon.StateNameHelper.classNameOfState(YtSDKKitCommon.StateNameHelper.StateClassName.ACTION_STATE));
                YTImageData yTImageData2 = (YTImageData) stateByName6.getStateDataBy("best_frame");
                this.e = yTImageData2;
                this.stateData.put("best_frame", yTImageData2);
                YtFSMBaseState stateByName7 = YtFSM.getInstance().getStateByName(YtSDKKitCommon.StateNameHelper.classNameOfState(YtSDKKitCommon.StateNameHelper.StateClassName.REFLECT_STATE));
                ActionReflectReq actionReflectReq = (ActionReflectReq) stateByName7.getStateDataBy("reflect_request_object");
                if (stateByName6.getStateDataBy(CommonProperties.FRAMES) instanceof String) {
                    str3 = stateByName6.getStateDataBy(CommonProperties.FRAMES).toString();
                    str = null;
                    str2 = null;
                } else {
                    ActionData actionData = (ActionData) stateByName6.getStateDataBy(CommonProperties.FRAMES);
                    str = actionData.videoMD;
                    str2 = actionData.sdMD;
                    if (actionData.video == null) {
                        YtLogger.w("NetLivenessReqResultState", "action data is null", null);
                        str3 = null;
                    } else {
                        str3 = new String(Base64.encode(actionData.video, 2));
                        str = str;
                    }
                }
                String str10 = (String) stateByName5.getStateDataBy("control_config");
                if (str10 != null) {
                    this.m = str10;
                }
                String str11 = (String) stateByName5.getStateDataBy("extra_config");
                if (str11 != null) {
                    this.l = str11;
                    StringBuilder sb4 = new StringBuilder("extraconfig:");
                    sb4.append(this.l);
                    YtLogger.d("NetLivenessReqResultState", sb4.toString());
                }
                String str12 = (String) stateByName7.getStateDataBy("refcontrol_begin");
                if (str12 != null) {
                    StringBuilder sb5 = new StringBuilder();
                    String str13 = this.l;
                    if (str13 == null) {
                        str13 = "";
                    }
                    sb5.append(str13);
                    sb5.append(" refcontrol_begin ");
                    sb5.append(str12);
                    this.l = sb5.toString();
                }
                String str14 = (String) stateByName5.getStateDataBy("cp_num");
                if (str14 != null) {
                    this.n = Integer.parseInt(str14);
                    StringBuilder sb6 = new StringBuilder("cpnum:");
                    sb6.append(this.n);
                    YtLogger.d("NetLivenessReqResultState", sb6.toString());
                }
                a();
                String strA2 = a((String[]) stateByName6.getStateDataBy("action_seq"));
                YtLivenessNetProtoHelper.ActionReflectLiveReqData actionReflectLiveReqData = new YtLivenessNetProtoHelper.ActionReflectLiveReqData();
                YtLivenessNetProtoHelper.NetBaseInfoData netBaseInfoData3 = new YtLivenessNetProtoHelper.NetBaseInfoData();
                actionReflectLiveReqData.baseInfo = netBaseInfoData3;
                netBaseInfoData3.sessionId = UUID.randomUUID().toString();
                actionReflectLiveReqData.baseInfo.appId = this.a;
                actionReflectLiveReqData.baseInfo.businessId = "";
                actionReflectLiveReqData.colorData = actionReflectReq.color_data;
                actionReflectLiveReqData.actionVideo = str3 != null ? str3 : "";
                actionReflectLiveReqData.actionStr = strA2;
                actionReflectLiveReqData.eyeImage = new YtLivenessNetProtoHelper.ImageInfo(actionReflectReq.eye_image.image, actionReflectReq.eye_image.five_points, actionReflectReq.eye_image.checksum);
                actionReflectLiveReqData.mouthImage = new YtLivenessNetProtoHelper.ImageInfo(actionReflectReq.mouth_image.image, actionReflectReq.mouth_image.five_points, actionReflectReq.mouth_image.checksum);
                actionReflectLiveReqData.liveImage = new YtLivenessNetProtoHelper.ImageInfo(actionReflectReq.live_image.image, actionReflectReq.live_image.five_points, actionReflectReq.live_image.checksum);
                actionReflectLiveReqData.reflectData = actionReflectReq.reflect_data;
                actionReflectLiveReqData.baseInfo.lux = actionReflectReq.select_data.android_data.lux;
                actionReflectLiveReqData.reflectConfig = this.l;
                actionReflectLiveReqData.controlConfig = this.m;
                actionReflectLiveReqData.colorNum = this.n;
                String version = YTPoseDetectJNIInterface.getVersion();
                if (str != null) {
                    StringBuilder sb7 = new StringBuilder("videochecksum=");
                    sb7.append(str);
                    sb7.append("&&client_version=");
                    sb7.append(version);
                    actionReflectLiveReqData.config = sb7.toString();
                } else {
                    StringBuilder sb8 = new StringBuilder("client_version=");
                    sb8.append(version);
                    actionReflectLiveReqData.config = sb8.toString();
                }
                String strMakeActionReflectLiveReq = YtLivenessNetProtoHelper.makeActionReflectLiveReq(actionReflectLiveReqData, str, str2);
                YtFSM.getInstance().sendFSMEvent(new k(this, str2, str));
                if (this.i != null) {
                    try {
                        JSONObject jSONObject = new JSONObject(strMakeActionReflectLiveReq);
                        Iterator<String> itKeys = this.i.keys();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            jSONObject.put(next, this.i.get(next));
                        }
                        strMakeActionReflectLiveReq = jSONObject.toString();
                    } catch (JSONException e3) {
                        YtLogger.e("NetLivenessReqResultState", "lipread net request parse json failed ", e3);
                    }
                }
                if (this.f250o) {
                    EncryptUtil encryptUtil = new EncryptUtil();
                    int i = this.p;
                    if (i == 0) {
                        strGenerateSMReq = encryptUtil.generateEncReq(strMakeActionReflectLiveReq, this.a, this.b, ConfigurationDownloader.CONFIG_CACHE_NAME);
                    } else if (i == 1) {
                        strGenerateSMReq = encryptUtil.generateSMReq(strMakeActionReflectLiveReq, this.a, this.b);
                    }
                    strMakeActionReflectLiveReq = strGenerateSMReq;
                }
                OperateInfoManager.getInstance().setPackUseTime(CommonUtils.benchMarkEnd("make_pack_use_time"));
                YtFSM.getInstance().sendNetworkRequest(StringCode.NET_REPORTING, this.c, strMakeActionReflectLiveReq, null, new l(this));
            } catch (Exception e4) {
                YtLogger.e("NetLivenessReqResultState", "actrefl request failed", e4);
                YtSDKStats ytSDKStats2 = YtSDKStats.getInstance();
                StringBuilder sb9 = new StringBuilder("actrefl request failed: ");
                sb9.append(e4.getLocalizedMessage());
                ytSDKStats2.reportInfo(sb9.toString());
                YtFSM.getInstance().sendFSMEvent(new f(this, e4));
            }
        }
    }

    @Override // com.tencent.youtu.sdkkitframework.framework.YtFSMBaseState
    public void enterFirst() {
    }

    @Override // com.tencent.youtu.sdkkitframework.framework.YtFSMBaseState
    public void loadStateWith(String str, JSONObject jSONObject, YtSdkConfig ytSdkConfig) throws Throwable {
        super.loadStateWith(str, jSONObject, ytSdkConfig);
        try {
            this.a = jSONObject.getString("app_id");
            String string = jSONObject.getString("result_api_url");
            this.c = string;
            if (string == null) {
                YtSDKStats.getInstance().reportError(ErrorCode.YT_SDK_PARAM_ERROR, "yt_param_error");
                YtLogger.e("NetLivenessReqResultState", "parse url failed", null);
                return;
            }
            if (jSONObject.has("secret_key")) {
                jSONObject.getString("secret_key");
            }
            if (jSONObject.has("secret_id")) {
                jSONObject.getString("secret_id");
            }
            if (jSONObject.has("user_id")) {
                jSONObject.getString("user_id");
            }
            if (jSONObject.has("similarity_threshold")) {
                this.g = jSONObject.getInt("similarity_threshold");
            }
            if (jSONObject.has("final_liveness_confidence_threshold")) {
                this.d = jSONObject.getInt("final_liveness_confidence_threshold");
            } else {
                this.d = 85;
            }
            this.l = jSONObject.has("extra_config") ? jSONObject.getString("extra_config") : " version 2";
            if (jSONObject.has("control_config")) {
                this.m = jSONObject.getString("control_config");
            }
            if (jSONObject.has("change_point_num")) {
                this.n = jSONObject.getInt("change_point_num");
            }
            if (jSONObject.has("manual_trigger")) {
                this.f = jSONObject.getBoolean("manual_trigger");
            }
            if (jSONObject.has("request_options")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("request_options");
                this.i = jSONObject2;
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    this.h.put(next, this.i.getString(next));
                }
            }
            if (jSONObject.has("backend_proto_type")) {
                this.j = jSONObject.getInt("backend_proto_type");
            }
            if (jSONObject.has("need_encrypt")) {
                this.f250o = jSONObject.getBoolean("need_encrypt");
            }
            if (jSONObject.has("session_id")) {
                this.b = jSONObject.getString("session_id");
            }
            if (jSONObject.has("enhance_encrypt_method")) {
                this.p = jSONObject.getInt("enhance_encrypt_method");
            }
            if (jSONObject.has("resource_online")) {
                this.k = jSONObject.getBoolean("resource_online");
            }
            if (!this.k && this.f250o && this.p == 1) {
                FileUtils.loadLibrary("TencentSM");
            }
        } catch (JSONException e) {
            YtLogger.e("NetLivenessReqResultState", "Failed to parse json:", e);
        }
    }

    @Override // com.tencent.youtu.sdkkitframework.framework.YtFSMBaseState
    public void unload() {
        super.unload();
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0112 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0165  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void a(com.tencent.youtu.sdkkitframework.liveness.NetLivenessReqResultState r18, java.util.HashMap r19, java.lang.Exception r20) {
        /*
            Method dump skipped, instruction units count: 430
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.youtu.sdkkitframework.liveness.NetLivenessReqResultState.a(com.tencent.youtu.sdkkitframework.liveness.NetLivenessReqResultState, java.util.HashMap, java.lang.Exception):void");
    }

    public final void a() {
        if (this.m.isEmpty()) {
            return;
        }
        String[] strArrSplit = this.m.split("&");
        if (strArrSplit.length > 0) {
            for (String str : strArrSplit) {
                String[] strArrSplit2 = str.split("=");
                if (strArrSplit2.length > 1 && strArrSplit2[0].equals("actref_ux_mode")) {
                    Integer.parseInt(strArrSplit2[1]);
                }
            }
        }
    }

    public final String a(String[] strArr) {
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
}
