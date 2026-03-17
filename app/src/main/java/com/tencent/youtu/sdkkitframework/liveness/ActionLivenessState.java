package com.tencent.youtu.sdkkitframework.liveness;

import android.os.Environment;
import android.text.TextUtils;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.dynatrace.android.agent.AdkSettings;
import com.dynatrace.android.agent.Global;
import com.tencent.youtu.liveness.YTFaceTracker;
import com.tencent.youtu.sdkkitframework.common.CommonUtils;
import com.tencent.youtu.sdkkitframework.common.ErrorCode;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import com.tencent.youtu.sdkkitframework.common.StringCode;
import com.tencent.youtu.sdkkitframework.common.YTImageData;
import com.tencent.youtu.sdkkitframework.common.YtLogger;
import com.tencent.youtu.sdkkitframework.common.YtSDKStats;
import com.tencent.youtu.sdkkitframework.common.YtSdkConfig;
import com.tencent.youtu.sdkkitframework.common.YtVideoEncoder;
import com.tencent.youtu.sdkkitframework.framework.YtFSM;
import com.tencent.youtu.sdkkitframework.framework.YtFSMBaseState;
import com.tencent.youtu.sdkkitframework.framework.YtSDKKitCommon;
import com.tencent.youtu.sdkkitframework.framework.YtSDKKitFramework;
import com.tencent.youtu.ytposedetect.YTPoseDetectInterface;
import com.tencent.youtu.ytposedetect.data.YTActRefData;
import com.tencent.youtu.ytposedetect.jni.YTPoseDetectJNIInterface;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class ActionLivenessState extends YtFSMBaseState {
    public int A;
    public int B;
    public String C;
    public int D;
    public int E;
    public String F;
    public int G;
    public boolean H;
    public boolean I;
    public int J;
    public int K;
    public boolean L;
    public float M;
    public float N;
    public float O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public float T;
    public boolean U;
    public int V;
    public boolean W;
    public boolean X;
    public boolean Y;
    public YTFaceTracker.TrackedFace[] c;
    public YTPoseDetectInterface.b f;
    public String[] h;
    public int i;
    public YtSDKKitCommon.StateNameHelper.StateClassName k;
    public p m;
    public String n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f247o;
    public YTActRefData p;
    public boolean q;
    public int r;
    public int s;
    public int t;
    public String u;
    public String v;
    public String w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f248x;
    public YTFaceTracker.Param y;
    public YTFaceTracker z;
    public String a = "3.7.5";
    public int b = 0;
    public int d = -1;
    public int e = 0;
    public int g = 1;
    public int j = 0;
    public boolean l = false;

    public class a extends HashMap<String, Object> {
        public a() {
            put(StateEvent.Name.ACTION_DETECT_TYPE, Integer.valueOf(ActionLivenessState.this.g));
        }
    }

    public class b extends HashMap<String, Object> {
        public final /* synthetic */ String a;

        public b(String str) {
            this.a = str;
            put(StateEvent.Name.UI_EXTRA_TIPS, ActionLivenessState.this.u);
            put(StateEvent.Name.UI_TIPS, ActionLivenessState.this.v != null ? ActionLivenessState.this.v : str);
            put(StateEvent.Name.UI_ACTION, ActionLivenessState.this.w);
        }
    }

    public class c extends HashMap<String, Object> {
        public c(ActionLivenessState actionLivenessState) {
            put(StateEvent.Name.UI_ACTION, StateEvent.ActionValue.RESET_CUSTOM_TIMEOUT);
        }
    }

    public class d extends HashMap<String, Object> {
        public final /* synthetic */ String a;

        public d(String str) {
            this.a = str;
            StringBuilder sb = new StringBuilder("动作库版本异常！目标版本：");
            sb.append(ActionLivenessState.this.a);
            sb.append(" 当前版本：");
            sb.append(str);
            put(StateEvent.Name.WARNING_TIPS, sb.toString());
        }
    }

    public class e extends HashMap<String, Object> {
        public final /* synthetic */ String a;

        public e(String str) {
            this.a = str;
            StringBuilder sb = new StringBuilder("动作库版本异常！目标版本：");
            sb.append(ActionLivenessState.this.a);
            sb.append(" 当前版本：");
            sb.append(str);
            put(StateEvent.Name.WARNING_TIPS, sb.toString());
        }
    }

    public class f extends HashMap<String, Object> {
        public final /* synthetic */ String a;

        public f(String str) {
            this.a = str;
            StringBuilder sb = new StringBuilder("动作库版本过低！目标版本：");
            sb.append(ActionLivenessState.this.a);
            sb.append(" 当前版本：");
            sb.append(str);
            put(StateEvent.Name.WARNING_TIPS, sb.toString());
        }
    }

    public class g extends HashMap<String, Object> {
        public final /* synthetic */ int a;

        public g(ActionLivenessState actionLivenessState, int i) {
            this.a = i;
            put(StateEvent.Name.PROCESS_RESULT, StateEvent.ProcessResult.FAILED);
            put(StateEvent.Name.ERROR_CODE, Integer.valueOf(ErrorCode.YT_SDK_POSEDETECT_INIT_FAILED));
            StringBuilder sb = new StringBuilder("Init YtPose SDK failed with ");
            sb.append(i);
            put("message", CommonUtils.makeMessageJson(ErrorCode.YT_SDK_POSEDETECT_INIT_FAILED, StringCode.MSG_PARAM_ERROR, sb.toString()));
        }
    }

    public class h implements YTPoseDetectJNIInterface.IYtLoggerListener {
        public h(ActionLivenessState actionLivenessState) {
        }

        @Override // com.tencent.youtu.ytposedetect.jni.YTPoseDetectJNIInterface.IYtLoggerListener
        public void log(String str, String str2) {
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append("---");
            sb.append(str2);
            YtLogger.d("[SUNNY]", sb.toString());
        }
    }

    public class i extends HashMap<String, Object> {
        public i(ActionLivenessState actionLivenessState) {
            put(StateEvent.Name.PROCESS_RESULT, StateEvent.ProcessResult.FAILED);
            put(StateEvent.Name.ERROR_CODE, Integer.valueOf(ErrorCode.YT_SDK_FACETRACE_INIT_FAILED));
            put("message", CommonUtils.makeMessageJson(ErrorCode.YT_SDK_FACETRACE_INIT_FAILED, StringCode.MSG_PARAM_ERROR, "Init YTFaceTrack SDK failed with "));
        }
    }

    public class k implements YTPoseDetectInterface.c {
        public k(ActionLivenessState actionLivenessState) {
        }

        @Override // com.tencent.youtu.ytposedetect.YTPoseDetectInterface.c
        public void a() {
            YtLogger.d("ActionLivenessState", "start success");
        }

        @Override // com.tencent.youtu.ytposedetect.YTPoseDetectInterface.c
        public void onFailed(int i, String str, String str2) {
        }
    }

    public class l extends HashMap<String, Object> {
        public l(ActionLivenessState actionLivenessState) {
            put(StateEvent.Name.FSM_STATE_PAUSE, YtSDKKitCommon.StateNameHelper.StateClassName.ACTION_STATE);
            put(StateEvent.Name.UI_TIPS, StringCode.MSG_FSM_PAUSE);
        }
    }

    public ActionLivenessState() {
        StringBuilder sb = new StringBuilder();
        sb.append(Environment.getExternalStorageDirectory().getPath());
        sb.append("/temp.mp4");
        this.n = sb.toString();
        this.f247o = 1;
        this.q = false;
        this.r = 2097152;
        this.s = 30;
        this.t = 1;
        this.u = "";
        this.v = "";
        this.w = StateEvent.ActionValue.STAGE_PASS;
        this.f248x = false;
        this.A = 0;
        this.B = 5;
        this.C = "";
        this.D = 20;
        this.G = 0;
        this.H = false;
        this.I = false;
        this.M = 50.0f;
        this.N = 50.0f;
        this.O = 50.0f;
        this.P = -1;
        this.Q = -1;
        this.R = 0;
        this.T = 0.38f;
        this.U = false;
        this.V = 10;
        this.W = false;
    }

    @Override // com.tencent.youtu.sdkkitframework.framework.YtFSMBaseState
    public void enter() {
        super.enter();
        try {
            YtFSMBaseState stateByName = YtFSM.getInstance().getStateByName(YtSDKKitCommon.StateNameHelper.classNameOfState(YtSDKKitCommon.StateNameHelper.StateClassName.SILENT_STATE));
            this.b = ((Integer) stateByName.getStateDataBy("continuous_detect_count")).intValue();
            this.c = (YTFaceTracker.TrackedFace[]) stateByName.getStateDataBy("face_status");
            this.d = ((Integer) stateByName.getStateDataBy("pose_state")).intValue();
            this.e = ((Integer) stateByName.getStateDataBy("shelter_state")).intValue();
            YtFSMBaseState stateByName2 = YtFSM.getInstance().getStateByName(YtSDKKitCommon.StateNameHelper.classNameOfState(YtSDKKitCommon.StateNameHelper.StateClassName.NET_FETCH_STATE));
            if (stateByName2 != null && !this.q) {
                String str = (String) stateByName2.getStateDataBy("action_data");
                if (TextUtils.isEmpty(str)) {
                    throw new Exception("action_data is empty");
                }
                String[] strArrSplit = str.split(",");
                this.h = strArrSplit;
                int length = strArrSplit.length;
                int i2 = this.i;
                if (length > i2) {
                    int i3 = Integer.parseInt(strArrSplit[i2]);
                    switch (i3) {
                        case 0:
                        case 1:
                            this.g = 1;
                            break;
                        case 2:
                            this.g = 2;
                            break;
                        case 3:
                            this.g = 3;
                            break;
                        case 4:
                            this.g = 4;
                            break;
                        case 5:
                            this.g = 5;
                            break;
                        case 6:
                            this.g = 6;
                            break;
                        case 7:
                            this.g = 7;
                            break;
                        case 8:
                            this.g = 8;
                            break;
                        case 9:
                            this.g = 9;
                            break;
                    }
                    this.stateData.put("current_action_type", Integer.valueOf(i3));
                }
            }
            if (this.G == 1) {
                this.g = 5;
                this.h = new String[]{"5"};
            }
            this.stateData.put("action_seq", this.h);
            if (YtFSM.getInstance().getWorkMode() == YtSDKKitFramework.YtSDKKitFrameworkWorkMode.YT_FW_ACTREFLECT_TYPE) {
                String[] strArrSplit2 = YtSDKKitFramework.getInstance().version().split(Global.HYPHEN);
                String strA = com.tencent.could.huiyansdk.api.e.a(this.h);
                if (stateByName2 != null && !this.W) {
                    String str2 = (String) stateByName2.getStateDataBy("color_data");
                    if (TextUtils.isEmpty(str2)) {
                        throw new Exception("color_data is empty");
                    }
                    YTPoseDetectJNIInterface.setColorData(str2, strArrSplit2[0], strA, this.n, (String) stateByName2.getStateDataBy("sd_data"));
                    this.W = true;
                }
            } else {
                YTPoseDetectJNIInterface.setColorData("NULL", "NULL", "NULL", this.n, "NULL");
            }
        } catch (Exception e2) {
            YtLogger.e("ActionLivenessState", "action enter failed ", e2);
            CommonUtils.reportException("action enter failed ", e2);
        }
        YtFSM.getInstance().updateCacheStrategy(YtFSM.YtFSMUpdateStrategy.CacheStrategy);
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00dd A[PHI: r8
      0x00dd: PHI (r8v7 int) = (r8v6 int), (r8v10 int) binds: [B:40:0x00d7, B:42:0x00db] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.tencent.youtu.sdkkitframework.framework.YtFSMBaseState
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void enterFirst() {
        /*
            Method dump skipped, instruction units count: 352
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.youtu.sdkkitframework.liveness.ActionLivenessState.enterFirst():void");
    }

    @Override // com.tencent.youtu.sdkkitframework.framework.YtFSMBaseState
    public void exit() {
        super.exit();
    }

    @Override // com.tencent.youtu.sdkkitframework.framework.YtFSMBaseState
    public void handleEvent(YtSDKKitFramework.YtFrameworkFireEventType ytFrameworkFireEventType, Object obj) {
        super.handleEvent(ytFrameworkFireEventType, obj);
        if (this.f248x && ytFrameworkFireEventType == YtSDKKitFramework.YtFrameworkFireEventType.YT_EVENT_TRIGGER_CANCEL_LIVENESS) {
            a();
        }
    }

    @Override // com.tencent.youtu.sdkkitframework.framework.YtFSMBaseState
    public void loadStateWith(String str, JSONObject jSONObject, YtSdkConfig ytSdkConfig) {
        JSONArray jSONArray;
        super.loadStateWith(str, jSONObject, ytSdkConfig);
        String version = YTPoseDetectJNIInterface.getVersion();
        StringBuilder sb = new StringBuilder("YTPose Version: ");
        sb.append(version);
        YtLogger.i("ActionLivenessState", sb.toString());
        String[] strArrSplit = version.split("\\.");
        String str2 = this.a;
        StringBuilder sb2 = new StringBuilder("Wanted YTPose Version: ");
        sb2.append(str2);
        YtLogger.i("ActionLivenessState", sb2.toString());
        String[] strArrSplit2 = str2.split("\\.");
        if (Integer.parseInt(strArrSplit[0]) != Integer.parseInt(strArrSplit2[0])) {
            YtFSM.getInstance().sendFSMEvent(new d(version));
        } else if (Integer.parseInt(strArrSplit[1]) != Integer.parseInt(strArrSplit2[1])) {
            YtFSM.getInstance().sendFSMEvent(new e(version));
        } else if (Integer.parseInt(strArrSplit[2]) < Integer.parseInt(strArrSplit2[2])) {
            YtFSM.getInstance().sendFSMEvent(new f(version));
        }
        int iInitModel = YTPoseDetectInterface.initModel();
        if (iInitModel != 0) {
            StringBuilder sb3 = new StringBuilder("action load failed2: ");
            sb3.append(iInitModel);
            YtLogger.e("ActionLivenessState", sb3.toString(), null);
            YtFSM.getInstance().sendFSMEvent(new g(this, iInitModel));
            return;
        }
        this.b = 0;
        this.stateData.put("action_type", Integer.valueOf(this.g));
        try {
            if (jSONObject.has("action_security_level")) {
                this.f247o = jSONObject.getInt("action_security_level");
            }
            jSONArray = jSONObject.getJSONArray("action_default_seq");
        } catch (JSONException e2) {
            YtLogger.e("ActionLivenessState", "action load failed3: ", e2);
            this.h = AdkSettings.PLATFORM_TYPE_MOBILE.split(" ");
        }
        if (jSONArray == null) {
            YtSDKStats.getInstance().reportError(ErrorCode.YT_SDK_PARAM_ERROR, "yt_param_error");
            return;
        }
        this.h = new String[jSONArray.length()];
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            this.h[i2] = jSONArray.getString(i2);
        }
        StringBuilder sb4 = new StringBuilder();
        sb4.append("load action sequence from sdkconfig ");
        sb4.append(jSONObject.getString("action_default_seq"));
        sb4.append(" size :");
        sb4.append(this.h.length);
        YtLogger.d("ActionLivenessState", sb4.toString());
        try {
            if (jSONObject.has("action_inner_settings")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("action_inner_settings");
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    YTPoseDetectJNIInterface.updateParam(next, jSONObject2.getString(next));
                }
            }
        } catch (JSONException e3) {
            YtLogger.e("ActionLivenessState", "action load failed4: ", e3);
        }
        YTPoseDetectJNIInterface.setLoggerListener(new h(this));
        YTPoseDetectJNIInterface.configNativeLog(true);
        YTPoseDetectJNIInterface.updateParam("log_level", "3");
        StringBuilder sb5 = new StringBuilder("");
        sb5.append(this.D);
        YTPoseDetectJNIInterface.updateParam("frame_num", sb5.toString());
        StringBuilder sb6 = new StringBuilder("");
        sb6.append(this.E);
        YTPoseDetectJNIInterface.updateParam("last_frame_num", sb6.toString());
        YTPoseDetectJNIInterface.updateParam("anchor_widths", this.F);
        YTPoseDetectJNIInterface.updateParam("need_best_original_size", String.valueOf(this.S));
        YTPoseDetectJNIInterface.updateParam("action_close_mouth_threshold", String.valueOf(this.T));
        YTPoseDetectJNIInterface.updateParam("need_frame_quality", String.valueOf(this.U ? 1 : 0));
        YTPoseDetectJNIInterface.updateParam("continuous_quality_num_threshold", String.valueOf(this.V));
        YTPoseDetectJNIInterface.updateParam("secondary_yaw_threshold", String.valueOf(this.M));
        YTPoseDetectJNIInterface.updateParam("secondary_pitch_threshold", String.valueOf(this.N));
        YTPoseDetectJNIInterface.updateParam("secondary_roll_threshold", String.valueOf(this.O));
        int i3 = YtFSM.getInstance().getContext().currentRotateState;
        this.k = YtSDKKitCommon.StateNameHelper.StateClassName.SILENT_STATE;
        YTPoseDetectJNIInterface.setSafetyLevel(this.f247o);
        reset();
    }

    @Override // com.tencent.youtu.sdkkitframework.framework.YtFSMBaseState
    public void moveToNextState() {
        super.moveToNextState();
        if (this.k == YtSDKKitCommon.StateNameHelper.StateClassName.SILENT_STATE) {
            if (YtFSM.getInstance().transitNextRound(YtSDKKitCommon.StateNameHelper.classNameOfState(this.k)) == -1) {
                sendFSMTransitError(YtSDKKitCommon.StateNameHelper.classNameOfState(this.k));
            }
        } else {
            this.L = true;
            YTPoseDetectInterface.stop();
            YtFSM.getInstance().transitNow(YtSDKKitCommon.StateNameHelper.classNameOfState(this.k));
        }
    }

    @Override // com.tencent.youtu.sdkkitframework.framework.YtFSMBaseState
    public void reset() {
        a();
        super.reset();
    }

    @Override // com.tencent.youtu.sdkkitframework.framework.YtFSMBaseState
    public void unload() {
        YtVideoEncoder ytVideoEncoder;
        super.unload();
        if (YTPoseDetectInterface.isDetecting()) {
            YTPoseDetectInterface.stop();
        }
        YTPoseDetectInterface.releaseModel();
        p pVar = this.m;
        if (pVar == null || (ytVideoEncoder = pVar.a) == null) {
            return;
        }
        pVar.i = false;
        try {
            try {
                ytVideoEncoder.abortEncoding();
                pVar.a.stopEncoding();
            } catch (Exception e2) {
                YtLogger.e(TtmlNode.TAG_P, "video release error:", e2);
            }
        } finally {
            pVar.a = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x01b8  */
    @Override // com.tencent.youtu.sdkkitframework.framework.YtFSMBaseState
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void update(com.tencent.youtu.sdkkitframework.common.YTImageData r23, long r24) {
        /*
            Method dump skipped, instruction units count: 678
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.youtu.sdkkitframework.liveness.ActionLivenessState.update(com.tencent.youtu.sdkkitframework.common.YTImageData, long):void");
    }

    @Override // com.tencent.youtu.sdkkitframework.framework.YtFSMBaseState
    public void updateSDKSetting(JSONObject jSONObject) {
        String[] strArrSplit;
        try {
            if (jSONObject.has("quality_close_eye_left_threshold")) {
                jSONObject.getDouble("quality_close_eye_left_threshold");
            }
            if (jSONObject.has("quality_close_eye_right_threshold")) {
                jSONObject.getDouble("quality_close_eye_right_threshold");
            }
            if (jSONObject.has("quality_close_mouth_threshold")) {
                jSONObject.getDouble("quality_close_mouth_threshold");
            }
            if (jSONObject.has("need_face_quality")) {
                this.U = jSONObject.getBoolean("need_face_quality");
            }
            if (jSONObject.has("video_path")) {
                this.n = jSONObject.getString("video_path");
            } else {
                StringBuilder sb = new StringBuilder();
                sb.append(YtFSM.getInstance().getContext().currentAppContext.getFilesDir());
                sb.append("/temp.mp4");
                this.n = sb.toString();
            }
            if (jSONObject.has("local_config_flag")) {
                this.q = jSONObject.getBoolean("local_config_flag");
            }
            if (jSONObject.has("video_bitrate")) {
                this.r = jSONObject.getInt("video_bitrate");
            }
            if (jSONObject.has("video_framerate")) {
                this.s = jSONObject.getInt("video_framerate");
            }
            if (jSONObject.has("video_iframeinterval")) {
                this.t = jSONObject.getInt("video_iframeinterval");
            }
            if (jSONObject.has("manual_trigger")) {
                this.f248x = jSONObject.getBoolean("manual_trigger");
            }
            if (jSONObject.has("stable_frame_num")) {
                this.B = jSONObject.getInt("stable_frame_num");
            }
            if (jSONObject.has("control_config")) {
                this.C = jSONObject.getString("control_config");
            }
            if (jSONObject.has("need_close_timeout")) {
                this.I = jSONObject.getBoolean("need_close_timeout");
            }
            if (jSONObject.has("secondary_yaw_threshold")) {
                this.M = (float) jSONObject.getDouble("secondary_yaw_threshold");
            }
            if (jSONObject.has("secondary_pitch_threshold")) {
                this.N = (float) jSONObject.getDouble("secondary_pitch_threshold");
            }
            if (jSONObject.has("secondary_roll_threshold")) {
                this.O = (float) jSONObject.getDouble("secondary_roll_threshold");
            }
            if (jSONObject.has("continuous_quality_num_threshold")) {
                this.V = jSONObject.getInt("continuous_quality_num_threshold");
            }
            if (jSONObject.has("screen_orientation")) {
                this.R = jSONObject.getInt("screen_orientation");
            }
            if (jSONObject.has("need_best_original_size")) {
                this.S = jSONObject.getInt("need_best_original_size");
            }
            if (jSONObject.has("action_close_mouth_threshold")) {
                this.T = (float) jSONObject.getDouble("action_close_mouth_threshold");
            }
            if (jSONObject.has("need_local_face_best_image")) {
                this.X = jSONObject.getBoolean("need_local_face_best_image");
            }
            if (jSONObject.has("correction_angle_action_type") && (strArrSplit = jSONObject.getString("correction_angle_action_type").split(",")) != null && strArrSplit.length > 0) {
                for (int i2 = 0; i2 < strArrSplit.length; i2++) {
                    if (i2 == 0) {
                        this.P = Integer.parseInt(strArrSplit[i2]);
                    } else if (i2 == 1) {
                        this.Q = Integer.parseInt(strArrSplit[i2]);
                    }
                }
            }
            this.D = jSONObject.optInt("action_frame_num", 20);
            this.E = jSONObject.optInt("last_action_frame_num", 3);
            this.F = jSONObject.optString("anchor_widths", "480,240,240");
            this.H = jSONObject.optBoolean("need_check_multiface", false);
            this.Y = jSONObject.optBoolean("need_pose_check_mouth_open", false);
        } catch (JSONException e2) {
            e2.printStackTrace();
            YtLogger.e("ActionLivenessState", "action load failed1:", e2);
        }
    }

    public class j implements YTPoseDetectInterface.b {
        public j() {
        }

        public void a(int i, String str, String str2) {
            YtSDKStats ytSDKStats = YtSDKStats.getInstance();
            StringBuilder sb = new StringBuilder("pose state ");
            sb.append(i);
            ytSDKStats.reportInfo(sb.toString());
            StringBuilder sb2 = new StringBuilder("YTPoseDetectInterface.poseDetect.onFailed: ");
            sb2.append(i);
            sb2.append(" s: ");
            sb2.append(str);
            YtLogger.d("ActionLivenessState", sb2.toString());
            ActionLivenessState.this.j++;
        }

        public boolean a(byte[] bArr, int i, int i2, int i3) {
            StringBuilder sb = new StringBuilder("codec info: rotatedWith: ");
            sb.append(i);
            sb.append("rotatedHeight: ");
            sb.append(i2);
            sb.append(" bitrate: ");
            sb.append(ActionLivenessState.this.r);
            sb.append(" framerate");
            sb.append(ActionLivenessState.this.s);
            sb.append(" iframeinterval");
            sb.append(ActionLivenessState.this.t);
            YtLogger.i("ActionLivenessState", sb.toString());
            ActionLivenessState actionLivenessState = ActionLivenessState.this;
            p pVar = actionLivenessState.m;
            if (!pVar.i) {
                int i4 = actionLivenessState.R;
                pVar.i = true;
                if (pVar.j) {
                    if (!pVar.a.isEncodingStarted()) {
                        try {
                            pVar.a.startEncoding(i, i2, new File(pVar.b), pVar.c, pVar.d, pVar.e, i4);
                        } catch (Exception unused) {
                        }
                    }
                }
                YtLogger.e(TtmlNode.TAG_P, "sunny-start video encode error", null);
                return false;
            }
            p pVar2 = ActionLivenessState.this.m;
            try {
                pVar2.a.queueFrame(new YTImageData(bArr, i, i2));
                pVar2.a.encode(pVar2.d);
                return true;
            } catch (Exception e) {
                YtLogger.e(TtmlNode.TAG_P, "encode frame error:", e);
                return false;
            }
        }
    }

    public final void a() {
        this.j = 0;
        this.l = false;
        this.A = 0;
        this.d = -1;
        this.L = false;
        this.W = false;
        String[] strArr = this.h;
        this.i = 0;
        a(strArr, 0);
        this.k = YtSDKKitCommon.StateNameHelper.StateClassName.SILENT_STATE;
        try {
            p pVar = this.m;
            if (pVar != null) {
                pVar.a.abortEncoding();
            }
        } catch (Exception e2) {
            YtLogger.e("ActionLivenessState", "video error:", e2);
        }
        this.f = new j();
        YTPoseDetectInterface.start(YtFSM.getInstance().getContext().currentAppContext, YtFSM.getInstance().getContext().currentRotateState, new k(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0029 A[PHI: r0
      0x0029: PHI (r0v12 int) = (r0v11 int), (r0v13 int), (r0v14 int), (r0v15 int) binds: [B:12:0x001e, B:14:0x0021, B:16:0x0024, B:18:0x0027] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean a(java.lang.String[] r4, int r5) {
        /*
            r3 = this;
            int r0 = r4.length
            r1 = 0
            if (r0 != 0) goto L5
            return r1
        L5:
            r3.i = r5
            int r0 = r4.length
            if (r5 < r0) goto Lb
            return r1
        Lb:
            r4 = r4[r5]
            int r4 = java.lang.Integer.parseInt(r4)
            com.tencent.youtu.sdkkitframework.common.YtSDKStats r5 = com.tencent.youtu.sdkkitframework.common.YtSDKStats.getInstance()
            r5.reportEvent(r4)
            r5 = 1
            if (r4 == 0) goto L2c
            if (r4 == r5) goto L2c
            r0 = 2
            if (r4 == r0) goto L29
            r0 = 3
            if (r4 == r0) goto L29
            r0 = 4
            if (r4 == r0) goto L29
            r0 = 5
            if (r4 != r0) goto L2e
        L29:
            r3.g = r0
            goto L2e
        L2c:
            r3.g = r5
        L2e:
            java.util.HashMap<java.lang.String, java.lang.Object> r0 = r3.stateData
            java.lang.String r2 = "current_action_type"
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r0.put(r2, r4)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r0 = "action check rounds: "
            r4.<init>(r0)
            int r0 = r3.i
            r4.append(r0)
            java.lang.String r0 = "start check pose: "
            r4.append(r0)
            int r0 = r3.g
            r4.append(r0)
            java.lang.String r0 = "ActionLivenessState"
            java.lang.String r4 = r4.toString()
            com.tencent.youtu.sdkkitframework.common.YtLogger.o(r0, r4)
            boolean r4 = r3.I
            if (r4 != 0) goto L70
            com.tencent.youtu.sdkkitframework.framework.YtFSM r4 = com.tencent.youtu.sdkkitframework.framework.YtFSM.getInstance()
            com.tencent.youtu.sdkkitframework.framework.YtSDKKitCommon$StateNameHelper$StateClassName r0 = com.tencent.youtu.sdkkitframework.framework.YtSDKKitCommon.StateNameHelper.StateClassName.SILENT_STATE
            java.lang.String r0 = com.tencent.youtu.sdkkitframework.framework.YtSDKKitCommon.StateNameHelper.classNameOfState(r0)
            com.tencent.youtu.sdkkitframework.framework.YtFSMBaseState r4 = r4.getStateByName(r0)
            java.lang.String r0 = "reset_timeout"
            r2 = 0
            r4.handleStateAction(r0, r2)
        L70:
            r3.A = r1
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.youtu.sdkkitframework.liveness.ActionLivenessState.a(java.lang.String[], int):boolean");
    }
}
