package com.tencent.youtu.sdkkitframework.liveness;

import android.graphics.Rect;
import com.tencent.youtu.liveness.YTFaceTracker;
import com.tencent.youtu.sdkkitframework.common.CommonUtils;
import com.tencent.youtu.sdkkitframework.common.ErrorCode;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import com.tencent.youtu.sdkkitframework.common.StringCode;
import com.tencent.youtu.sdkkitframework.common.TimeoutCounter;
import com.tencent.youtu.sdkkitframework.common.YtLogger;
import com.tencent.youtu.sdkkitframework.common.YtSDKStats;
import com.tencent.youtu.sdkkitframework.common.YtSdkConfig;
import com.tencent.youtu.sdkkitframework.framework.YtFSM;
import com.tencent.youtu.sdkkitframework.framework.YtFSMBaseState;
import com.tencent.youtu.sdkkitframework.framework.YtSDKKitCommon;
import com.tencent.youtu.sdkkitframework.framework.YtSDKKitFramework;
import com.tencent.youtu.sdkkitframework.liveness.o;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class SilentLivenessState extends YtFSMBaseState {
    public int Y;
    public int a;
    public int b;
    public float c;
    public float d;
    public int e = 0;
    public int f = -1;
    public int g = -1;
    public boolean h = false;
    public String i = "";
    public boolean j = false;
    public TimeoutCounter k = new TimeoutCounter("Liveness timeout counter");
    public TimeoutCounter l = new TimeoutCounter("Predetect timeout counter");
    public boolean m = false;
    public float n = 0.22f;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f253o = false;
    public int p = 30;
    public int q = 25;
    public int r = 25;
    public float s = 1.0f;
    public float t = 0.5f;
    public int u = 0;
    public int v = 0;
    public boolean w = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f254x = true;
    public int y = 5;
    public int z = 5;
    public float A = -1.0E10f;
    public float B = 1.0E10f;
    public float C = -1.0E10f;
    public float D = 1.0E10f;
    public float E = -1.0E10f;
    public boolean F = true;
    public float G = 0.7f;
    public float H = -1.0E10f;
    public float I = 0.05f;
    public float J = 0.05f;
    public float K = 0.05f;
    public float L = 0.9f;
    public int M = 0;
    public Rect N = null;
    public boolean O = true;
    public boolean P = false;
    public int Q = 0;
    public int R = 5;
    public float S = -1.0E10f;
    public YTFaceTracker T = null;
    public o.a U = null;
    public int V = -1;
    public int W = 0;
    public int X = 0;
    public int Z = 0;
    public String a0 = "";
    public int b0 = 0;
    public boolean c0 = false;
    public boolean d0 = false;
    public String e0 = "yt_model_config.ini";
    public float f0 = 50.0f;
    public float g0 = 50.0f;
    public float h0 = 50.0f;
    public boolean i0 = false;
    public int j0 = 1;
    public int k0 = 0;

    public class a extends HashMap<String, Object> {
        public a(SilentLivenessState silentLivenessState) {
            put(StateEvent.Name.FSM_STATE_PAUSE, YtSDKKitCommon.StateNameHelper.StateClassName.SILENT_STATE);
            put(StateEvent.Name.UI_TIPS, StringCode.MSG_FSM_PAUSE);
        }
    }

    public final void a(String str, int i, String str2) {
        HashMap<String, Object> map = new HashMap<>();
        map.put(StateEvent.Name.PROCESS_RESULT, str);
        map.put(StateEvent.Name.ERROR_CODE, Integer.valueOf(i));
        map.put("message", str2);
        YtFSM.getInstance().sendFSMEvent(map);
    }

    @Override // com.tencent.youtu.sdkkitframework.framework.YtFSMBaseState
    public void enter() {
        super.enter();
    }

    @Override // com.tencent.youtu.sdkkitframework.framework.YtFSMBaseState
    public void enterFirst() {
        YtLogger.o("SilentLivenessState", makeStateInfo("SilentLivenessState", 1));
        this.stateData.put("detect_instance", this.T);
        if (this.d0) {
            return;
        }
        if (this.m) {
            this.l.start();
        } else {
            this.k.start();
        }
    }

    @Override // com.tencent.youtu.sdkkitframework.framework.YtFSMBaseState
    public void exit() {
        super.exit();
    }

    @Override // com.tencent.youtu.sdkkitframework.framework.YtFSMBaseState
    public void handleEvent(YtSDKKitFramework.YtFrameworkFireEventType ytFrameworkFireEventType, Object obj) {
        super.handleEvent(ytFrameworkFireEventType, obj);
        if (this.m) {
            if (ytFrameworkFireEventType == YtSDKKitFramework.YtFrameworkFireEventType.YT_EVENT_TRIGGER_BEGIN_LIVENESS) {
                this.e = 0;
                this.w = true;
                if (this.d0) {
                    return;
                }
                this.k.reset();
                return;
            }
            if (ytFrameworkFireEventType == YtSDKKitFramework.YtFrameworkFireEventType.YT_EVENT_TRIGGER_CANCEL_LIVENESS) {
                this.e = 0;
                this.w = false;
                if (this.d0) {
                    return;
                }
                this.k.cancel();
                this.l.reset();
            }
        }
    }

    @Override // com.tencent.youtu.sdkkitframework.framework.YtFSMBaseState
    public void handleStateAction(String str, Object obj) {
        super.handleStateAction(str, null);
        if (this.d0) {
            return;
        }
        if (!str.equals("reset_timeout")) {
            if (str.equals("reset_manual_trigger")) {
                this.w = false;
                this.k.cancel();
                return;
            }
            return;
        }
        StringBuilder sb = new StringBuilder("predetect status:");
        sb.append(this.l.isRunning());
        YtLogger.d("SilentLivenessState", sb.toString());
        if (this.l.isRunning()) {
            return;
        }
        this.k.reset();
    }

    @Override // com.tencent.youtu.sdkkitframework.framework.YtFSMBaseState
    public void loadStateWith(String str, JSONObject jSONObject, YtSdkConfig ytSdkConfig) {
        super.loadStateWith(str, jSONObject, ytSdkConfig);
        this.b = YtSDKKitFramework.getInstance().getPreviewRect().width();
        int iHeight = YtSDKKitFramework.getInstance().getPreviewRect().height();
        this.a = iHeight;
        int i = this.b;
        if (i == 0 || iHeight == 0) {
            throw new IllegalArgumentException("Preview size is invalid!");
        }
        o.a = i;
        o.b = iHeight;
        this.d = 1.0f;
        this.c = 1.0f;
        StringBuilder sb = new StringBuilder("Camera size:");
        sb.append(this.b);
        sb.append("*");
        sb.append(this.a);
        sb.append("|mask size:");
        sb.append(this.d);
        sb.append("*");
        sb.append(this.c);
        YtLogger.o("SilentLivenessState", sb.toString());
        try {
            if (this.h) {
                StringBuilder sb2 = new StringBuilder("init from filesystem use local path : ");
                sb2.append(this.i);
                YtLogger.i("SilentLivenessState", sb2.toString());
                this.T = new YTFaceTracker(this.i, this.e0);
            } else {
                YtLogger.i("SilentLivenessState", "init from asset");
                this.T = new YTFaceTracker(YtFSM.getInstance().getContext().currentAppContext.getAssets(), "models/face-tracker-v003", this.e0);
            }
            YTFaceTracker.Param param = this.T.getParam();
            StringBuilder sb3 = new StringBuilder("big face mode");
            sb3.append(this.f254x);
            YtLogger.i("SilentLivenessState", sb3.toString());
            param.biggerFaceMode = this.f254x ? 1 : 0;
            param.minFaceSize = Math.max(Math.min(this.b, this.a) / 5, 40);
            param.detInterval = this.y;
            this.T.setParam(param);
            StringBuilder sb4 = new StringBuilder("Detect version:");
            sb4.append(YTFaceTracker.getVersion());
            YtLogger.o("SilentLivenessState", sb4.toString());
        } catch (Throwable th) {
            a(StateEvent.ProcessResult.FAILED, ErrorCode.YT_SDK_FACETRACE_INIT_FAILED, CommonUtils.makeMessageJson(ErrorCode.YT_SDK_FACETRACE_INIT_FAILED, StringCode.MSG_PARAM_ERROR, "Init YTFaceTrack SDK failed with "));
            th.printStackTrace();
        }
        reset();
    }

    @Override // com.tencent.youtu.sdkkitframework.framework.YtFSMBaseState
    public void moveToNextState() {
        int i;
        int i2;
        super.moveToNextState();
        boolean z = this.m;
        if (!z || ((!this.P || (i2 = this.f) == 0 || i2 == 9) && !((this.c0 && this.f == 7) || (i = this.f) == 8 || i == 1))) {
            this.Q = 0;
        } else {
            int i3 = this.Q + 1;
            this.Q = i3;
            if (i3 > this.R) {
                String strMakeMessageJson = CommonUtils.makeMessageJson(ErrorCode.YT_SDK_VERIFY_ERROR, o.a(this.f), "action check failed");
                HashMap<String, Object> map = new HashMap<>();
                map.put(StateEvent.Name.UI_TIPS, StringCode.RST_FAILED);
                map.put(StateEvent.Name.UI_ACTION, StateEvent.ActionValue.PROCESS_FIN);
                map.put(StateEvent.Name.PROCESS_RESULT, StateEvent.ProcessResult.FAILED);
                map.put(StateEvent.Name.ERROR_CODE, Integer.valueOf(ErrorCode.YT_SDK_VERIFY_ERROR));
                map.put(StateEvent.Name.ERROR_REASON_CODE, Integer.valueOf(ErrorCode.YT_SDK_VERIFY_ERROR));
                map.put("message", strMakeMessageJson);
                YtFSM.getInstance().sendFSMEvent(map);
                YtFSM.getInstance().transitNow(YtSDKKitCommon.StateNameHelper.classNameOfState(YtSDKKitCommon.StateNameHelper.StateClassName.IDLE_STATE));
                return;
            }
        }
        if (!this.d0 && z && this.l.checkTimeout()) {
            StringBuilder sb = new StringBuilder("predectcountdowner.checkTimeout(): ");
            sb.append(this.l.checkTimeout());
            YtLogger.d("SilentLivenessState", sb.toString());
            this.l.cancel();
            YtSDKStats.getInstance().reportError(ErrorCode.YT_SDK_VERIFY_TIMEOUT, "yt_verify_step_timeout");
            YtFSM.getInstance().transitNow(YtSDKKitCommon.StateNameHelper.classNameOfState(YtSDKKitCommon.StateNameHelper.StateClassName.TIMEOUT_STATE));
            return;
        }
        if (!this.d0 && this.k.checkTimeout()) {
            this.k.cancel();
            YtLogger.d("SilentLivenessState", "liveness timeout");
            YtSDKStats.getInstance().reportError(ErrorCode.YT_SDK_VERIFY_TIMEOUT, "yt_verify_step_timeout");
            YtFSM.getInstance().transitNow(YtSDKKitCommon.StateNameHelper.classNameOfState(YtSDKKitCommon.StateNameHelper.StateClassName.TIMEOUT_STATE));
            return;
        }
        if (this.m || this.j || this.e > this.z) {
            this.j = true;
            if (!this.d0) {
                this.l.cancel();
            }
            int iOrdinal = YtFSM.getInstance().getWorkMode().ordinal();
            if (iOrdinal == 2 || iOrdinal == 3 || iOrdinal == 4 || iOrdinal == 5) {
                YtFSM.getInstance().transitNow(YtSDKKitCommon.StateNameHelper.classNameOfState(YtSDKKitCommon.StateNameHelper.StateClassName.QUALITY_STATE));
            }
        }
    }

    @Override // com.tencent.youtu.sdkkitframework.framework.YtFSMBaseState
    public void unload() {
        super.unload();
        YTFaceTracker yTFaceTracker = this.T;
        if (yTFaceTracker != null) {
            yTFaceTracker.destroy();
        }
        this.T = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:158:0x0480  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0486  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0497  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x049c  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x04af  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x04d4  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x04d8 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:183:0x04ec  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x04f4  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x052f  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0532  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0538  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0586  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x05e0  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x05e4 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0604 A[LOOP:1: B:238:0x05ff->B:240:0x0604, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0610  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0626  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0711  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0730  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0781  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x060a A[EDGE_INSN: B:293:0x060a->B:241:0x060a BREAK  A[LOOP:1: B:238:0x05ff->B:240:0x0604], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:297:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0246  */
    @Override // com.tencent.youtu.sdkkitframework.framework.YtFSMBaseState
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void update(com.tencent.youtu.sdkkitframework.common.YTImageData r21, long r22) {
        /*
            Method dump skipped, instruction units count: 1978
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.youtu.sdkkitframework.liveness.SilentLivenessState.update(com.tencent.youtu.sdkkitframework.common.YTImageData, long):void");
    }

    @Override // com.tencent.youtu.sdkkitframework.framework.YtFSMBaseState
    public void updateSDKSetting(JSONObject jSONObject) {
        try {
            if (jSONObject.has("check_eye_open")) {
                this.f253o = jSONObject.getBoolean("check_eye_open");
            }
            if (jSONObject.has("open_eye_threshold")) {
                this.n = (float) jSONObject.getDouble("open_eye_threshold");
            }
            if (jSONObject.has("pitch_threshold")) {
                this.p = jSONObject.getInt("pitch_threshold");
            }
            if (jSONObject.has("yaw_threshold")) {
                this.q = jSONObject.getInt("yaw_threshold");
            }
            if (jSONObject.has("roll_threshold")) {
                this.r = jSONObject.getInt("roll_threshold");
            }
            if (jSONObject.has("smallface_ratio_threshold")) {
                this.t = (float) jSONObject.getDouble("smallface_ratio_threshold");
            }
            if (jSONObject.has("bigface_ratio_threshold")) {
                this.s = (float) jSONObject.getDouble("bigface_ratio_threshold");
            }
            if (jSONObject.has("blur_detect_threshold")) {
                jSONObject.getDouble("blur_detect_threshold");
            }
            if (jSONObject.has("need_big_face_mode")) {
                this.f254x = jSONObject.getBoolean("need_big_face_mode");
            }
            if (jSONObject.has("detect_interval")) {
                this.y = jSONObject.getInt("detect_interval");
            }
            if (jSONObject.has("stable_frame_num")) {
                this.z = jSONObject.getInt("stable_frame_num");
            }
            if (jSONObject.has("net_request_timeout_ms")) {
                YtSDKKitFramework.getInstance().setNetworkRequestTimeoutMS(jSONObject.getInt("net_request_timeout_ms"));
            }
            if (jSONObject.has("force_pose_check")) {
                this.P = jSONObject.getBoolean("force_pose_check");
            }
            if (jSONObject.has("novalid_face_count")) {
                this.R = jSONObject.getInt("novalid_face_count");
            }
            if (jSONObject.has("in_rect_ratio_threshold")) {
                this.G = (float) jSONObject.getDouble("in_rect_ratio_threshold");
            }
            if (jSONObject.has("need_check_shelter")) {
                this.O = jSONObject.getBoolean("need_check_shelter");
            }
            if (jSONObject.has("stable_roi_threshold")) {
                this.L = (float) jSONObject.getDouble("stable_roi_threshold");
            }
            if (jSONObject.has("need_close_timeout")) {
                this.d0 = jSONObject.getBoolean("need_close_timeout");
            }
            if (jSONObject.has("resource_online")) {
                this.h = jSONObject.getBoolean("resource_online");
            }
            if (jSONObject.has("resource_download_path")) {
                this.i = jSONObject.getString("resource_download_path");
            }
            if (jSONObject.has("timeout_countdown_ms")) {
                this.k.init(Math.max(0, Math.min(30000, jSONObject.getInt("timeout_countdown_ms"))), true);
            }
            if (jSONObject.has("predetect_countdown_ms")) {
                this.l.init(jSONObject.getInt("predetect_countdown_ms"), true);
            } else {
                this.l.init(25000L, true);
            }
            if (jSONObject.has("same_tips_filter")) {
                this.F = jSONObject.getBoolean("same_tips_filter");
            }
            if (jSONObject.has("manual_trigger")) {
                this.m = jSONObject.getBoolean("manual_trigger");
            }
            if (jSONObject.has("secondary_yaw_threshold")) {
                this.f0 = (float) jSONObject.getDouble("secondary_yaw_threshold");
            }
            if (jSONObject.has("secondary_pitch_threshold")) {
                this.g0 = (float) jSONObject.getDouble("secondary_pitch_threshold");
            }
            if (jSONObject.has("secondary_roll_threshold")) {
                this.h0 = (float) jSONObject.getDouble("secondary_roll_threshold");
            }
            if (jSONObject.has("continuous_angle_num_threshold")) {
                this.j0 = jSONObject.getInt("continuous_angle_num_threshold");
            }
            boolean zOptBoolean = jSONObject.optBoolean("need_local_face_best_image", false);
            boolean zOptBoolean2 = jSONObject.optBoolean("relaxed_shelter_threshold", false);
            int iOptInt = jSONObject.optInt("shelter_judge_level", 0);
            if ((zOptBoolean || zOptBoolean2) && iOptInt <= 1) {
                iOptInt = 10;
            }
            this.U = new o.a(iOptInt);
            this.e0 = jSONObject.optString("model_config_ini_name", "yt_model_config.ini");
            this.c0 = jSONObject.optBoolean("need_check_multiface", false);
            this.I = (float) jSONObject.optDouble("bigface_ratio_buffer", 0.05000000074505806d);
            this.J = (float) jSONObject.optDouble("smallface_ratio_buffer", 0.05000000074505806d);
            this.K = (float) jSONObject.optDouble("pose_ratio_buffer", 0.05000000074505806d);
            this.L = (float) jSONObject.optDouble("stable_roi_threshold", 0.8999999761581421d);
        } catch (JSONException e) {
            YtLogger.e("SilentLivenessState", "Failed to parse json:", e);
        }
    }

    @Override // com.tencent.youtu.sdkkitframework.framework.YtFSMBaseState
    public void reset() {
        this.f = -1;
        this.e = 0;
        this.u = 0;
        this.b0 = 0;
        this.w = false;
        this.v = 0;
        this.A = -1.0E10f;
        this.D = 1.0E10f;
        this.B = 1.0E10f;
        this.C = -1.0E10f;
        this.H = -1.0E10f;
        this.j = false;
        this.Q = 0;
        this.Y = 0;
        this.E = -1.0E10f;
        this.M = 0;
        this.V = -1;
        this.N = null;
        this.i0 = false;
        this.k0 = 0;
        if (!this.d0) {
            this.k.cancel();
            this.l.cancel();
            if (!this.m) {
                this.k.reset();
            } else {
                this.l.reset();
            }
        }
        super.reset();
        this.stateData.put("detect_instance", this.T);
    }
}
