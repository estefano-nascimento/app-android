package com.tencent.youtu.sdkkitframework.liveness;

import com.adobe.marketing.mobile.internal.configuration.ConfigurationDownloader;
import com.dynatrace.android.agent.AdkSettings;
import com.tencent.youtu.sdkkitframework.common.CommonUtils;
import com.tencent.youtu.sdkkitframework.common.ErrorCode;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import com.tencent.youtu.sdkkitframework.common.StringCode;
import com.tencent.youtu.sdkkitframework.common.YtLogger;
import com.tencent.youtu.sdkkitframework.common.YtSDKStats;
import com.tencent.youtu.sdkkitframework.common.YtSdkConfig;
import com.tencent.youtu.sdkkitframework.framework.YtFSM;
import com.tencent.youtu.sdkkitframework.framework.YtFSMBaseState;
import com.tencent.youtu.sdkkitframework.framework.YtSDKKitCommon;
import com.tencent.youtu.sdkkitframework.framework.YtSDKKitFramework;
import com.tencent.youtu.sdkkitframework.liveness.YtLivenessNetProtoHelper;
import com.tencent.youtu.ytagreflectlivecheck.YTAGReflectLiveCheckInterface;
import com.tencent.youtu.ytagreflectlivecheck.requester.LiveStyleRequester;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class NetFetchState extends YtFSMBaseState {
    public String a;
    public String b;
    public String c = "";
    public String d = "";
    public boolean e = false;
    public boolean f = false;
    public String g = "";
    public String h = "";
    public int i = 2;
    public JSONObject j = null;

    public class a extends HashMap<String, Object> {
        public a(NetFetchState netFetchState) {
            put(StateEvent.Name.UI_TIPS, StringCode.NET_FETCH_DATA);
        }
    }

    public class b extends HashMap<String, Object> {
        public final /* synthetic */ String a;

        public b(NetFetchState netFetchState, String str) {
            this.a = str;
            Integer numValueOf = Integer.valueOf(ErrorCode.YT_SDK_VERIFY_ERROR);
            put("ui_error", numValueOf);
            put(StateEvent.Name.UI_TIPS, StringCode.RST_FAILED);
            put(StateEvent.Name.PROCESS_RESULT, StateEvent.ProcessResult.FAILED);
            put(StateEvent.Name.ERROR_CODE, numValueOf);
            put("message", CommonUtils.makeMessageJson(ErrorCode.YT_SDK_VERIFY_ERROR, StringCode.MSG_PARAM_ERROR, str));
        }
    }

    public String a(String str) {
        StringBuilder sb = new StringBuilder();
        String[] strArrSplit = str.split("&");
        if (strArrSplit.length > 0) {
            boolean z = false;
            boolean z2 = true;
            for (String str2 : strArrSplit) {
                String[] strArrSplit2 = str2.split("=");
                if (strArrSplit2.length > 1) {
                    if (strArrSplit2[0].equals("need_action_video")) {
                        if (!strArrSplit2[1].equals("true")) {
                            YtLogger.w("NetFetchState", "Background configuration error！ 'need_action_video' is false,but must has video!!", null);
                        }
                        z = true;
                    } else if (z2) {
                        sb.append(strArrSplit2[0]);
                        sb.append("=");
                        sb.append(strArrSplit2[1]);
                        z2 = false;
                    } else {
                        sb.append("&");
                        sb.append(strArrSplit2[0]);
                        sb.append("=");
                        sb.append(strArrSplit2[1]);
                    }
                }
            }
            if (z) {
                sb.append("&need_action_video=true");
            }
        }
        return sb.toString();
    }

    @Override // com.tencent.youtu.sdkkitframework.framework.YtFSMBaseState
    public void enter() {
        super.enter();
        YtFSM.getInstance().sendFSMEvent(new a(this));
        int iOrdinal = YtFSM.getInstance().getWorkMode().ordinal();
        if (iOrdinal == 2 || iOrdinal == 3 || iOrdinal == 4 || iOrdinal == 5) {
            String str = YTAGReflectLiveCheckInterface.mAppId;
            LiveStyleRequester.SeleceData seleceData = new LiveStyleRequester.SeleceData(-10000.0f);
            this.stateData.put("select_data", seleceData);
            if ((this.c.isEmpty() || !this.e) && this.b != null) {
                YtLivenessNetProtoHelper.GetLiveTypeReqData getLiveTypeReqData = new YtLivenessNetProtoHelper.GetLiveTypeReqData();
                YtLivenessNetProtoHelper.NetBaseInfoData netBaseInfoData = new YtLivenessNetProtoHelper.NetBaseInfoData();
                getLiveTypeReqData.baseInfo = netBaseInfoData;
                netBaseInfoData.appId = this.a;
                netBaseInfoData.businessId = "wx_default";
                netBaseInfoData.lux = seleceData.android_data.lux;
                getLiveTypeReqData.reflectConfig = this.g;
                getLiveTypeReqData.controlConfig = this.h;
                getLiveTypeReqData.colorNum = this.i;
                String strMakeGetLiveTypeReq = YtLivenessNetProtoHelper.makeGetLiveTypeReq(getLiveTypeReqData);
                StringBuilder sb = new StringBuilder("Use online data ---> on get config info: ");
                sb.append(strMakeGetLiveTypeReq);
                YtLogger.i("NetFetchState", sb.toString());
                YtFSM.getInstance().sendNetworkRequest(StringCode.NET_FETCH_DATA, this.b, strMakeGetLiveTypeReq, null, new e(this, getLiveTypeReqData));
                return;
            }
            YtLogger.i("NetFetchState", "Use local data");
            this.stateData.put("color_data", this.c);
            this.stateData.put("action_data", this.d);
            StringBuilder sb2 = new StringBuilder("select data:");
            sb2.append(this.j);
            YtLogger.d("NetFetchState", sb2.toString());
            JSONObject jSONObject = this.j;
            if (jSONObject != null) {
                try {
                    if (jSONObject.has(ConfigurationDownloader.CONFIG_CACHE_NAME)) {
                        this.stateData.put("control_config", this.j.getString(ConfigurationDownloader.CONFIG_CACHE_NAME));
                    }
                    if (this.j.has("reflect_param")) {
                        this.stateData.put("extra_config", this.j.getString("reflect_param"));
                    }
                    if (this.j.has("change_point_num")) {
                        this.stateData.put("cp_num", this.j.getString("change_point_num"));
                    }
                } catch (JSONException e) {
                    StringBuilder sb3 = new StringBuilder("Select data parse failed ");
                    sb3.append(e.getLocalizedMessage());
                    String string = sb3.toString();
                    YtLogger.e("NetFetchState", string, e);
                    YtSDKStats.getInstance().reportInfo(string);
                }
            } else {
                YtLogger.e("NetFetchState", "select data is null", null);
                YtSDKStats.getInstance().reportInfo("select data is null");
            }
            moveToNextState();
        }
    }

    @Override // com.tencent.youtu.sdkkitframework.framework.YtFSMBaseState
    public void enterFirst() {
        YtLogger.o("NetFetchState", makeStateInfo("NetFetchState", 1));
    }

    @Override // com.tencent.youtu.sdkkitframework.framework.YtFSMBaseState
    public void exit() {
        super.exit();
    }

    @Override // com.tencent.youtu.sdkkitframework.framework.YtFSMBaseState
    public void loadStateWith(String str, JSONObject jSONObject, YtSdkConfig ytSdkConfig) {
        super.loadStateWith(str, jSONObject, ytSdkConfig);
        try {
            String string = jSONObject.getString("app_id");
            this.a = string;
            if (string == null) {
                YtSDKStats.getInstance().reportError(ErrorCode.YT_SDK_PARAM_ERROR, "yt_param_error");
            }
            if (jSONObject.has("config_api_url")) {
                this.b = jSONObject.getString("config_api_url");
            }
            if (jSONObject.has("color_data")) {
                this.c = jSONObject.getString("color_data");
            }
            if (jSONObject.has("local_config_flag")) {
                this.e = jSONObject.getBoolean("local_config_flag");
            }
            if (jSONObject.has("action_default_seq")) {
                JSONArray jSONArray = jSONObject.getJSONArray("action_default_seq");
                for (int i = 0; i < jSONArray.length(); i++) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(this.d);
                    sb.append(jSONArray.getString(i));
                    this.d = sb.toString();
                    if (i < jSONArray.length() - 1) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(this.d);
                        sb2.append(",");
                        this.d = sb2.toString();
                    }
                }
            } else {
                this.d = AdkSettings.PLATFORM_TYPE_MOBILE;
            }
            this.g = jSONObject.has("extra_config") ? jSONObject.getString("extra_config") : " version 2";
            if (jSONObject.has("control_config")) {
                this.h = jSONObject.getString("control_config");
            }
            if (jSONObject.has("change_point_num")) {
                this.i = jSONObject.getInt("change_point_num");
            }
            if (jSONObject.has("select_data")) {
                this.j = jSONObject.getJSONObject("select_data");
            }
            if (jSONObject.has("backend_proto_type")) {
                jSONObject.getInt("backend_proto_type");
            }
            if (jSONObject.has("net_request_timeout_ms")) {
                YtSDKKitFramework.getInstance().setNetworkRequestTimeoutMS(jSONObject.getInt("net_request_timeout_ms"));
            }
            this.f = jSONObject.optBoolean("action_local_config_flag", false);
        } catch (JSONException e) {
            e.printStackTrace();
            YtLogger.e("NetFetchState", "Failed to parse json:", e);
        }
    }

    @Override // com.tencent.youtu.sdkkitframework.framework.YtFSMBaseState
    public void moveToNextState() {
        super.moveToNextState();
        int iOrdinal = YtFSM.getInstance().getWorkMode().ordinal();
        if (iOrdinal == 2 || iOrdinal == 3 || iOrdinal == 4 || iOrdinal == 5) {
            if (YtFSM.getInstance().transitNextRound(YtSDKKitCommon.StateNameHelper.classNameOfState(YtSDKKitCommon.StateNameHelper.StateClassName.SILENT_STATE)) == -1) {
                sendFSMTransitError(YtSDKKitCommon.StateNameHelper.classNameOfState(YtSDKKitCommon.StateNameHelper.StateClassName.SILENT_STATE));
            }
        } else {
            StringBuilder sb = new StringBuilder("msg_param_error current unknown work mode:");
            sb.append(YtFSM.getInstance().getWorkMode());
            String string = sb.toString();
            YtSDKStats.getInstance().reportError(ErrorCode.YT_SDK_VERIFY_ERROR, string);
            YtFSM.getInstance().sendFSMEvent(new b(this, string));
        }
    }

    @Override // com.tencent.youtu.sdkkitframework.framework.YtFSMBaseState
    public void reset() {
        super.reset();
    }

    @Override // com.tencent.youtu.sdkkitframework.framework.YtFSMBaseState
    public void unload() {
        super.unload();
    }
}
