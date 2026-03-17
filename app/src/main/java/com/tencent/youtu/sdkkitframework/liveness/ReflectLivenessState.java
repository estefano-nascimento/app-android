package com.tencent.youtu.sdkkitframework.liveness;

import android.graphics.Bitmap;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.util.Base64;
import com.dynatrace.android.agent.AdkSettings;
import com.dynatrace.android.agent.Global;
import com.tencent.youtu.liveness.YTFaceTracker;
import com.tencent.youtu.sdkkitframework.common.CommonUtils;
import com.tencent.youtu.sdkkitframework.common.ErrorCode;
import com.tencent.youtu.sdkkitframework.common.OperateInfoManager;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import com.tencent.youtu.sdkkitframework.common.StringCode;
import com.tencent.youtu.sdkkitframework.common.TimeoutCounter;
import com.tencent.youtu.sdkkitframework.common.YTImageData;
import com.tencent.youtu.sdkkitframework.common.YtLogger;
import com.tencent.youtu.sdkkitframework.common.YtSDKStats;
import com.tencent.youtu.sdkkitframework.common.YtSdkConfig;
import com.tencent.youtu.sdkkitframework.framework.YtFSM;
import com.tencent.youtu.sdkkitframework.framework.YtFSMBaseState;
import com.tencent.youtu.sdkkitframework.framework.YtSDKKitCommon;
import com.tencent.youtu.sdkkitframework.framework.YtSDKKitFramework;
import com.tencent.youtu.ytagreflectlivecheck.YTAGReflectLiveCheckInterface;
import com.tencent.youtu.ytagreflectlivecheck.YTAGReflectSettings;
import com.tencent.youtu.ytagreflectlivecheck.data.YTActReflectData;
import com.tencent.youtu.ytagreflectlivecheck.data.YTActReflectImage;
import com.tencent.youtu.ytagreflectlivecheck.jni.YTAGReflectLiveCheckJNIInterface;
import com.tencent.youtu.ytagreflectlivecheck.jni.cppDefine.RawImgData;
import com.tencent.youtu.ytagreflectlivecheck.jni.model.ActionReflectReq;
import com.tencent.youtu.ytagreflectlivecheck.jni.model.ColorImgData;
import com.tencent.youtu.ytagreflectlivecheck.jni.model.ReflectColorData;
import com.tencent.youtu.ytagreflectlivecheck.jni.model.ReflectLiveReq;
import com.tencent.youtu.ytagreflectlivecheck.jni.model.YTImageInfo;
import com.tencent.youtu.ytagreflectlivecheck.requester.LiveStyleRequester;
import com.tencent.youtu.ytposedetect.data.YTActRefData;
import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class ReflectLivenessState extends YtFSMBaseState {
    public int A;
    public String b;
    public String c;
    public YTActRefData d;
    public LiveStyleRequester.SeleceData e;
    public YTFaceTracker.TrackedFace[] i;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f251o;
    public YTFaceTracker.Param p;
    public String a = "3.6.2";
    public int f = -1;
    public l g = l.RPT_INIT;
    public int h = 0;
    public YtSDKKitCommon.StateNameHelper.StateClassName j = YtSDKKitCommon.StateNameHelper.StateClassName.SILENT_STATE;
    public boolean k = true;
    public int l = 2;
    public boolean m = false;
    public int n = 5;
    public boolean q = false;
    public String r = "";
    public int s = 2;
    public boolean t = false;
    public boolean u = false;
    public YTFaceTracker v = null;
    public String w = "";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f252x = 0;
    public TimeoutCounter y = new TimeoutCounter("reflect tips timeout counter");
    public boolean z = false;
    public boolean B = false;
    public float C = 50.0f;
    public float D = 50.0f;
    public float E = 50.0f;

    public class a extends HashMap<String, Object> {
        public a(ReflectLivenessState reflectLivenessState) {
            put(StateEvent.Name.PROCESS_RESULT, StateEvent.ProcessResult.FAILED);
            put(StateEvent.Name.ERROR_CODE, Integer.valueOf(ErrorCode.YT_SDK_REFLECTION_ANGLE_DETECT_FAIL));
            put("message", CommonUtils.makeMessageJson(ErrorCode.YT_SDK_REFLECTION_ANGLE_DETECT_FAIL, StringCode.YT_FACE_REF_ANGLE_DETECT_ERROR, "reflection angle detect fail"));
        }
    }

    public class b extends HashMap<String, Object> {
        public b(ReflectLivenessState reflectLivenessState) {
            put(StateEvent.Name.UI_TIPS, StringCode.FL_POSE_KEEP);
        }
    }

    public class c extends HashMap<String, Object> {
        public c() {
            StringBuilder sb = new StringBuilder("反光库版本异常！目标版本：");
            sb.append(ReflectLivenessState.this.a);
            sb.append(" 当前版本：3.6.9.2");
            put(StateEvent.Name.WARNING_TIPS, sb.toString());
        }
    }

    public class d extends HashMap<String, Object> {
        public d() {
            StringBuilder sb = new StringBuilder("反光库版本异常！目标版本：");
            sb.append(ReflectLivenessState.this.a);
            sb.append(" 当前版本：3.6.9.2");
            put(StateEvent.Name.WARNING_TIPS, sb.toString());
        }
    }

    public class e extends HashMap<String, Object> {
        public e() {
            StringBuilder sb = new StringBuilder("反光库版本过低！目标版本：");
            sb.append(ReflectLivenessState.this.a);
            sb.append(" 当前版本：3.6.9.2");
            put(StateEvent.Name.WARNING_TIPS, sb.toString());
        }
    }

    public class f extends HashMap<String, Object> {
        public final /* synthetic */ int a;

        public f(ReflectLivenessState reflectLivenessState, int i) {
            this.a = i;
            put(StateEvent.Name.PROCESS_RESULT, StateEvent.ProcessResult.FAILED);
            put(StateEvent.Name.ERROR_CODE, Integer.valueOf(ErrorCode.YT_SDK_REFLECT_INIT_FAILED));
            StringBuilder sb = new StringBuilder("Init YTReflect SDK failed with ");
            sb.append(i);
            put("message", CommonUtils.makeMessageJson(ErrorCode.YT_SDK_REFLECT_INIT_FAILED, StringCode.MSG_PARAM_ERROR, sb.toString()));
        }
    }

    public class g implements com.tencent.youtu.ytagreflectlivecheck.notice.a {
        public g() {
        }
    }

    public class h implements YTAGReflectLiveCheckInterface.IYTReflectListener {
        public h() {
        }

        @Override // com.tencent.youtu.ytagreflectlivecheck.YTAGReflectLiveCheckInterface.IYTReflectListener
        public float onGetAppBrightness() {
            try {
                return YtFSM.getInstance().getContext().reflectListener.onGetAppBrightness();
            } catch (Exception e) {
                YtLogger.e("ReflectLivenessState", "onGetAppBrightness error", e);
                return -1.0f;
            }
        }

        @Override // com.tencent.youtu.ytagreflectlivecheck.YTAGReflectLiveCheckInterface.IYTReflectListener
        public void onReflectStart(long j) {
            try {
                YtFSM.getInstance().getContext().reflectListener.onReflectStart(j);
            } catch (Exception e) {
                YtLogger.e("ReflectLivenessState", "onReflectStart error", e);
            }
        }

        @Override // com.tencent.youtu.ytagreflectlivecheck.YTAGReflectLiveCheckInterface.IYTReflectListener
        public void onReflectEvent(ColorMatrixColorFilter colorMatrixColorFilter, float f) {
            try {
                if (!ReflectLivenessState.this.stateData.containsKey("refcontrol_begin")) {
                    ReflectLivenessState.this.stateData.put("refcontrol_begin", String.valueOf(System.currentTimeMillis() * 1000));
                }
                YtFSM.getInstance().getContext().reflectListener.onReflectEvent(colorMatrixColorFilter, f);
            } catch (Exception e) {
                YtLogger.e("ReflectLivenessState", "onReflectEvent error", e);
            }
        }
    }

    public class i implements YTAGReflectLiveCheckJNIInterface.IYtLoggerListener {
        public i(ReflectLivenessState reflectLivenessState) {
        }

        @Override // com.tencent.youtu.ytagreflectlivecheck.jni.YTAGReflectLiveCheckJNIInterface.IYtLoggerListener
        public void log(String str, String str2) {
            YtLogger.d(str, str2);
        }
    }

    public class j extends HashMap<String, Object> {
        public j(ReflectLivenessState reflectLivenessState) {
            put(StateEvent.Name.PROCESS_RESULT, StateEvent.ProcessResult.FAILED);
            put(StateEvent.Name.ERROR_CODE, Integer.valueOf(ErrorCode.YT_SDK_FACETRACE_INIT_FAILED));
            put("message", CommonUtils.makeMessageJson(ErrorCode.YT_SDK_FACETRACE_INIT_FAILED, StringCode.MSG_PARAM_ERROR, "Init YTFaceTrack SDK failed with "));
        }
    }

    public class k extends HashMap<String, Object> {
        public k(ReflectLivenessState reflectLivenessState) {
            put(StateEvent.Name.UI_TIPS, StringCode.FL_POSE_KEEP);
        }
    }

    public enum l {
        RPT_TIPWAIT,
        RPT_INIT,
        RPT_REFLECT,
        RPT_FINISH
    }

    public final ReflectColorData b(com.tencent.youtu.ytagreflectlivecheck.a aVar) {
        CommonUtils.benchMarkBegin("make_pack_use_time_reflection");
        StringBuilder sb = new StringBuilder("translation reflectImagesShortenStrategy：");
        sb.append(this.A);
        YtLogger.d("ReflectLivenessState", sb.toString());
        int i2 = 0;
        if (this.A == 1) {
            int i3 = 0;
            while (true) {
                RawImgData[] rawImgDataArr = aVar.a;
                if (i3 >= rawImgDataArr.length) {
                    break;
                }
                if (i3 > 2 && i3 < rawImgDataArr.length - 2 && i3 % 2 != 0) {
                    rawImgDataArr[i3].frameBuffer = new byte[0];
                }
                i3++;
            }
        }
        ReflectColorData reflectColorData = new ReflectColorData();
        ArrayList<ColorImgData> arrayList = new ArrayList<>();
        int i4 = 0;
        while (true) {
            RawImgData[] rawImgDataArr2 = aVar.a;
            if (i4 >= rawImgDataArr2.length) {
                break;
            }
            RawImgData rawImgData = rawImgDataArr2[i4];
            ColorImgData colorImgData = new ColorImgData();
            colorImgData.setImage(new String(Base64.encode(rawImgData.frameBuffer, 2)));
            colorImgData.checksum = rawImgData.checksum;
            colorImgData.setCapture_time(rawImgData.captureTime);
            colorImgData.setX(rawImgData.f255x);
            colorImgData.setY(rawImgData.y);
            arrayList.add(colorImgData);
            i4++;
        }
        reflectColorData.setImages_data(arrayList);
        reflectColorData.setBegin_time(aVar.b);
        reflectColorData.setChangepoint_time(aVar.c);
        reflectColorData.changepoint_time_list = new ArrayList<>();
        while (true) {
            long[] jArr = aVar.d;
            if (i2 >= jArr.length) {
                break;
            }
            reflectColorData.changepoint_time_list.add(Long.valueOf(jArr[i2]));
            i2++;
        }
        reflectColorData.setOffset_sys(aVar.e);
        reflectColorData.setFrame_num(aVar.f);
        reflectColorData.setLandmark_num(aVar.g);
        reflectColorData.setWidth(aVar.h);
        reflectColorData.setHeight(aVar.i);
        reflectColorData.version = YTAGReflectLiveCheckInterface.VERSION;
        try {
            reflectColorData.setLog(new String(aVar.k, "UTF-8"));
        } catch (UnsupportedEncodingException unused) {
        }
        reflectColorData.setConfig_begin(aVar.j);
        OperateInfoManager.getInstance().setPackUseTime(CommonUtils.benchMarkEnd("make_pack_use_time_reflection"));
        return reflectColorData;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0071 A[Catch: Exception -> 0x0124, TryCatch #0 {Exception -> 0x0124, blocks: (B:3:0x0011, B:5:0x0047, B:7:0x0055, B:8:0x005d, B:12:0x0067, B:14:0x0071, B:9:0x0060, B:11:0x0064, B:15:0x0073, B:17:0x007b, B:19:0x0086, B:21:0x008b, B:23:0x0097, B:25:0x00a1, B:26:0x00a9, B:28:0x00ac, B:30:0x00b6, B:31:0x00be, B:33:0x00c1, B:35:0x00cb, B:40:0x00da, B:41:0x00dc, B:42:0x00df, B:44:0x00ef, B:45:0x00f9, B:47:0x00ff, B:49:0x0103, B:51:0x0107, B:53:0x010a, B:54:0x0116, B:56:0x011b), top: B:62:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d9 A[PHI: r5
      0x00d9: PHI (r5v7 int) = (r5v6 int), (r5v8 int) binds: [B:36:0x00d3, B:38:0x00d7] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.tencent.youtu.sdkkitframework.framework.YtFSMBaseState
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void enter() {
        /*
            Method dump skipped, instruction units count: 313
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.youtu.sdkkitframework.liveness.ReflectLivenessState.enter():void");
    }

    @Override // com.tencent.youtu.sdkkitframework.framework.YtFSMBaseState
    public void enterFirst() {
        YtLogger.o("ReflectLivenessState", makeStateInfo("ReflectLivenessState", 1));
        YtFSMBaseState stateByName = YtFSM.getInstance().getStateByName(YtSDKKitCommon.StateNameHelper.classNameOfState(YtSDKKitCommon.StateNameHelper.StateClassName.SILENT_STATE));
        stateByName.handleStateAction("reset_timeout", null);
        YTFaceTracker yTFaceTracker = (YTFaceTracker) stateByName.getStateDataBy("detect_instance");
        this.v = yTFaceTracker;
        if (yTFaceTracker != null) {
            YTFaceTracker.Param param = yTFaceTracker.getParam();
            this.p = param;
            if (param != null) {
                param.detInterval = -1;
                this.v.setParam(param);
            }
        } else {
            YtSDKStats.getInstance().reportError(ErrorCode.YT_SDK_VERIFY_MODEL_INIT_FAIL, "模式初始化失败");
            YtFSM.getInstance().sendFSMEvent(new j(this));
        }
        this.y.reset();
        YtFSM.getInstance().cleanUpQueue();
    }

    @Override // com.tencent.youtu.sdkkitframework.framework.YtFSMBaseState
    public void exit() {
        super.exit();
    }

    @Override // com.tencent.youtu.sdkkitframework.framework.YtFSMBaseState
    public void handleEvent(YtSDKKitFramework.YtFrameworkFireEventType ytFrameworkFireEventType, Object obj) {
        super.handleEvent(ytFrameworkFireEventType, obj);
        if (this.u && ytFrameworkFireEventType == YtSDKKitFramework.YtFrameworkFireEventType.YT_EVENT_TRIGGER_CANCEL_LIVENESS) {
            a();
        }
    }

    @Override // com.tencent.youtu.sdkkitframework.framework.YtFSMBaseState
    public void loadStateWith(String str, JSONObject jSONObject, YtSdkConfig ytSdkConfig) {
        super.loadStateWith(str, jSONObject, ytSdkConfig);
        YtLogger.i("ReflectLivenessState", "Reflection version:3.6.9.2");
        String[] strArrSplit = YTAGReflectLiveCheckInterface.VERSION.split("\\.");
        String str2 = this.a;
        StringBuilder sb = new StringBuilder("Wanted Reflection Version: ");
        sb.append(str2);
        YtLogger.i("ReflectLivenessState", sb.toString());
        String[] strArrSplit2 = str2.split("\\.");
        if (Integer.parseInt(strArrSplit[0]) != Integer.parseInt(strArrSplit2[0])) {
            YtFSM.getInstance().sendFSMEvent(new c());
        } else if (Integer.parseInt(strArrSplit[1]) != Integer.parseInt(strArrSplit2[1])) {
            YtFSM.getInstance().sendFSMEvent(new d());
        } else if (Integer.parseInt(strArrSplit[2]) < Integer.parseInt(strArrSplit2[2])) {
            YtFSM.getInstance().sendFSMEvent(new e());
        }
        int iInitModel = YTAGReflectLiveCheckInterface.initModel(this.c, YtSDKKitFramework.getInstance().version().split(Global.HYPHEN)[0]);
        if (iInitModel != 0) {
            StringBuilder sb2 = new StringBuilder("failed to init reflect sdk ");
            sb2.append(iInitModel);
            YtLogger.e("ReflectLivenessState", sb2.toString(), null);
            YtSDKStats.getInstance().reportError(iInitModel, "failed to init reflect sdk");
            YtFSM.getInstance().sendFSMEvent(new f(this, iInitModel));
        }
        if (this.t) {
            this.f251o = YTAGReflectLiveCheckJNIInterface.FRGenConfigData(this.s, this.r);
        }
        YTAGReflectLiveCheckInterface.setReflectNotice(new g());
        if (YtFSM.getInstance().getContext().reflectListener != null) {
            YTAGReflectLiveCheckInterface.setReflectListener(new h());
        } else {
            YTAGReflectLiveCheckInterface.setReflectListener(null);
        }
        YTAGReflectLiveCheckJNIInterface.configNativeLog(true);
        YTAGReflectLiveCheckJNIInterface.updateParam("log_level", "3");
        YTAGReflectLiveCheckJNIInterface.updateParam("is_alone_raw_push", AdkSettings.PLATFORM_TYPE_MOBILE);
        YTAGReflectLiveCheckJNIInterface.setLoggerListener(new i(this));
    }

    @Override // com.tencent.youtu.sdkkitframework.framework.YtFSMBaseState
    public void moveToNextState() {
        super.moveToNextState();
        if (this.j != YtSDKKitCommon.StateNameHelper.StateClassName.SILENT_STATE) {
            YtFSM.getInstance().transitNow(YtSDKKitCommon.StateNameHelper.classNameOfState(this.j));
        } else if (YtFSM.getInstance().transitNextRound(YtSDKKitCommon.StateNameHelper.classNameOfState(this.j)) == -1) {
            sendFSMTransitError(YtSDKKitCommon.StateNameHelper.classNameOfState(this.j));
        }
    }

    @Override // com.tencent.youtu.sdkkitframework.framework.YtFSMBaseState
    public void onPause() {
        super.onPause();
    }

    @Override // com.tencent.youtu.sdkkitframework.framework.YtFSMBaseState
    public void onResume() {
        super.onResume();
    }

    @Override // com.tencent.youtu.sdkkitframework.framework.YtFSMBaseState
    public void reset() {
        a();
        super.reset();
    }

    @Override // com.tencent.youtu.sdkkitframework.framework.YtFSMBaseState
    public void unload() {
        super.unload();
        YTAGReflectLiveCheckInterface.cancel();
        YTAGReflectLiveCheckInterface.releaseModel();
    }

    @Override // com.tencent.youtu.sdkkitframework.framework.YtFSMBaseState
    public void update(YTImageData yTImageData, long j2) {
        int i2;
        YTFaceTracker.TrackedFace[] trackedFaceArr;
        int i3;
        YTFaceTracker.TrackedFace[] trackedFaceArr2;
        super.update(yTImageData, j2);
        if (this.B && (trackedFaceArr2 = this.i) != null && trackedFaceArr2.length > 0 && !o.a(trackedFaceArr2[0], this.C, this.D, this.E)) {
            YtLogger.o("ReflectLivenessState", "reflect face angle error");
            YtFSM.getInstance().sendFSMEvent(new a(this));
            this.j = YtSDKKitCommon.StateNameHelper.StateClassName.IDLE_STATE;
        }
        int iOrdinal = this.g.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                if (this.h > this.n && (((i2 = this.f) == 0 || i2 == 9) && (trackedFaceArr = this.i) != null && trackedFaceArr.length > 0)) {
                    YtFSM.getInstance().sendFSMEvent(new m(this));
                    this.g = l.RPT_REFLECT;
                    YTAGReflectSettings aGSettings = YTAGReflectLiveCheckInterface.getAGSettings();
                    aGSettings.safetylevel = this.l;
                    aGSettings.isEncodeReflectData = false;
                    aGSettings.isActionReflect = YtFSM.getInstance().getWorkMode() == YtSDKKitFramework.YtSDKKitFrameworkWorkMode.YT_FW_ACTREFLECT_TYPE;
                    YTAGReflectLiveCheckInterface.setAGSettings(aGSettings);
                    StringBuilder sb = new StringBuilder("Settings: safetyLevel ");
                    sb.append(aGSettings.safetylevel);
                    YtLogger.i("ReflectLivenessState", sb.toString());
                    StringBuilder sb2 = new StringBuilder("Settings: isEncodeReflectData ");
                    sb2.append(aGSettings.isEncodeReflectData);
                    YtLogger.i("ReflectLivenessState", sb2.toString());
                    StringBuilder sb3 = new StringBuilder("Settings: isActionReflect ");
                    sb3.append(aGSettings.isActionReflect);
                    YtLogger.i("ReflectLivenessState", sb3.toString());
                    YtSDKKitFramework.YtSDKPlatformContext context = YtFSM.getInstance().getContext();
                    YTAGReflectLiveCheckInterface.start(context.currentAppContext, context.currentCamera, context.currentRotateState, this.b, new n(this));
                }
                this.j = YtSDKKitCommon.StateNameHelper.StateClassName.SILENT_STATE;
            } else if (iOrdinal == 2) {
                StringBuilder sb4 = new StringBuilder("reflect continuous_detect_count ");
                sb4.append(this.h);
                sb4.append("pass flag ");
                sb4.append(this.f != 0);
                YtLogger.d("ReflectLivenessState", sb4.toString());
                StringBuilder sb5 = new StringBuilder("reflect pose state ");
                sb5.append(this.f);
                YtLogger.d("ReflectLivenessState", sb5.toString());
                if (this.k && ((this.q && (i3 = this.f) != 0 && i3 != 9) || ((this.z && this.f == 1) || this.f == 1))) {
                    YtLogger.o("ReflectLivenessState", "reflect error: no face");
                    YTAGReflectLiveCheckInterface.cancel();
                    a(-1, "检测异常", "请保持姿态");
                }
                if (this.i != null) {
                    byte[] bArr = yTImageData.imgData;
                    int i4 = yTImageData.width;
                    int i5 = yTImageData.height;
                    int i6 = YtFSM.getInstance().getContext().currentRotateState;
                    YTFaceTracker.TrackedFace[] trackedFaceArr3 = this.i;
                    YTAGReflectLiveCheckInterface.pushImageData(bArr, i4, i5, j2, i6, trackedFaceArr3[0].faceShape, trackedFaceArr3[0].pitch, trackedFaceArr3[0].yaw, trackedFaceArr3[0].roll);
                }
            }
        } else if (!this.y.isRunning() || this.y.checkTimeout()) {
            this.y.cancel();
            this.g = l.RPT_INIT;
        } else if (this.h <= 1) {
            this.y.reset();
        } else {
            YtFSM.getInstance().sendFSMEvent(new b(this));
        }
        moveToNextState();
    }

    @Override // com.tencent.youtu.sdkkitframework.framework.YtFSMBaseState
    public void updateSDKSetting(JSONObject jSONObject) {
        try {
            if (jSONObject.has("similarity_threshold")) {
                jSONObject.getInt("similarity_threshold");
            }
            if (jSONObject.has("reflect_security_level")) {
                this.l = jSONObject.getInt("reflect_security_level");
            }
            if (jSONObject.has("local_config_flag")) {
                this.m = jSONObject.getBoolean("local_config_flag");
            }
            if (jSONObject.has("color_data")) {
                this.b = jSONObject.getString("color_data");
            }
            if (jSONObject.has("stable_frame_num")) {
                this.n = jSONObject.getInt("stable_frame_num");
            }
            if (jSONObject.has("backend_proto_type")) {
                jSONObject.getInt("backend_proto_type");
            }
            if (jSONObject.has("force_pose_check")) {
                this.q = jSONObject.getBoolean("force_pose_check");
            }
            if (jSONObject.has("manual_trigger")) {
                this.u = jSONObject.getBoolean("manual_trigger");
            }
            if (jSONObject.has("reflect_tips_countdown_ms")) {
                this.y.init(Math.max(0, Math.min(10000, jSONObject.getInt("reflect_tips_countdown_ms"))), false);
            }
            if (jSONObject.has("control_config")) {
                this.w = jSONObject.getString("control_config");
            }
            this.c = jSONObject.getString("app_id");
            if (jSONObject.has("extra_config")) {
                this.r = jSONObject.getString("extra_config");
            }
            if (jSONObject.has("change_point_num")) {
                this.s = jSONObject.getInt("change_point_num");
            }
            if (jSONObject.has("need_random_flag")) {
                this.t = jSONObject.getBoolean("need_random_flag");
            }
            if (jSONObject.has("secondary_yaw_threshold")) {
                this.C = (float) jSONObject.getDouble("secondary_yaw_threshold");
            }
            if (jSONObject.has("secondary_pitch_threshold")) {
                this.D = (float) jSONObject.getDouble("secondary_pitch_threshold");
            }
            if (jSONObject.has("secondary_roll_threshold")) {
                this.E = (float) jSONObject.getDouble("secondary_roll_threshold");
            }
            this.B = jSONObject.optBoolean("need_angle_detect_reflection", false);
            this.z = jSONObject.optBoolean("need_check_multiface", false);
        } catch (JSONException e2) {
            e2.printStackTrace();
            YtLogger.e("ReflectLivenessState", "Failed to parse json:", e2);
        }
    }

    public final void a() {
        this.g = l.RPT_TIPWAIT;
        this.h = 0;
        this.f = -1;
        this.k = true;
        this.j = YtSDKKitCommon.StateNameHelper.StateClassName.SILENT_STATE;
        YTAGReflectLiveCheckInterface.cancel();
    }

    public static Bitmap a(Bitmap bitmap, int i2, int i3) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Matrix matrix = new Matrix();
        matrix.postScale(i2 / width, i3 / height);
        return Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
    }

    public final void a(com.tencent.youtu.ytagreflectlivecheck.a aVar) {
        String str;
        if (YtFSM.getInstance().getWorkMode() == YtSDKKitFramework.YtSDKKitFrameworkWorkMode.YT_FW_ACTREFLECT_TYPE) {
            try {
                ActionReflectReq actionReflectReqA = a(aVar, new YTActReflectData(new YTActReflectImage(this.d.best.image, this.d.best.xys, this.d.best.checksum), new YTActReflectImage(this.d.eye.image, this.d.eye.xys, this.d.eye.checksum), new YTActReflectImage(this.d.mouth.image, this.d.mouth.xys, this.d.mouth.checksum), this.e), this.b);
                actionReflectReqA.app_id = this.c;
                Bitmap bitmapA = YtFSM.getInstance().getContext().imageToCompare;
                if (bitmapA != null) {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    int width = bitmapA.getWidth();
                    int height = bitmapA.getHeight();
                    int i2 = width > height ? width : height;
                    if (i2 > 640) {
                        bitmapA = a(bitmapA, (width * 640) / i2, (height * 640) / i2);
                        StringBuilder sb = new StringBuilder("resize image. from w:");
                        sb.append(width);
                        sb.append(" h:");
                        sb.append(height);
                        sb.append(" to w:");
                        sb.append(bitmapA.getWidth());
                        sb.append(" h:");
                        sb.append(bitmapA.getHeight());
                        YtLogger.d("ReflectLivenessState", sb.toString());
                    }
                    bitmapA.compress(Bitmap.CompressFormat.JPEG, 95, byteArrayOutputStream);
                    actionReflectReqA.compare_image = new YTImageInfo(new YTActReflectImage(byteArrayOutputStream.toByteArray(), null, null));
                }
                actionReflectReqA.color_data = this.b;
                this.stateData.put("reflect_request_object", actionReflectReqA);
            } catch (Exception e2) {
                YtLogger.e("ReflectLivenessState", "Handle actref data failed:", e2);
            }
        } else {
            String str2 = this.b;
            ReflectLiveReq reflectLiveReq = new ReflectLiveReq();
            reflectLiveReq.color_data = str2;
            reflectLiveReq.platform = 2;
            if (aVar != null) {
                reflectLiveReq.reflect_data = b(aVar);
                str = null;
                reflectLiveReq.live_image = null;
            } else {
                str = null;
            }
            reflectLiveReq.compare_image = str;
            reflectLiveReq.session_id = str;
            reflectLiveReq.app_id = YTAGReflectLiveCheckInterface.mAppId;
            Bitmap bitmapA2 = YtFSM.getInstance().getContext().imageToCompare;
            if (bitmapA2 != null) {
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                int width2 = bitmapA2.getWidth();
                int height2 = bitmapA2.getHeight();
                int i3 = width2 > height2 ? width2 : height2;
                if (i3 > 640) {
                    bitmapA2 = a(bitmapA2, (width2 * 640) / i3, (height2 * 640) / i3);
                    StringBuilder sb2 = new StringBuilder("resize image. from w:");
                    sb2.append(width2);
                    sb2.append(" h:");
                    sb2.append(height2);
                    sb2.append(" to w:");
                    sb2.append(bitmapA2.getWidth());
                    sb2.append(" h:");
                    sb2.append(bitmapA2.getHeight());
                    YtLogger.d("ReflectLivenessState", sb2.toString());
                }
                bitmapA2.compress(Bitmap.CompressFormat.JPEG, 95, byteArrayOutputStream2);
                reflectLiveReq.compare_image = new String(Base64.encode(byteArrayOutputStream2.toByteArray(), 2));
            }
            YtLogger.d("ReflectLivenessState", "on Request...");
            reflectLiveReq.color_data = this.b;
            reflectLiveReq.select_data = this.e;
            this.stateData.put("reflect_request_object", reflectLiveReq);
        }
        this.j = YtSDKKitCommon.StateNameHelper.StateClassName.NET_LIVENESS_REQ_RESULT_STATE;
    }

    public final void a(int i2, String str, String str2) {
        StringBuilder sb = new StringBuilder("message:");
        sb.append(str);
        sb.append("\ntips:");
        sb.append(str2);
        sb.append("\ncode:");
        sb.append(i2);
        String string = sb.toString();
        StringBuilder sb2 = new StringBuilder("failed :");
        sb2.append(string);
        YtLogger.e("ReflectLivenessState", sb2.toString(), null);
        String strMakeMessageJson = CommonUtils.makeMessageJson(ErrorCode.YT_SDK_VERIFY_ERROR, str, str);
        YtSDKStats.getInstance().reportError(i2, str);
        HashMap<String, Object> map = new HashMap<>();
        map.put(StateEvent.Name.UI_TIPS, StringCode.RST_FAILED);
        map.put(StateEvent.Name.UI_ACTION, StateEvent.ActionValue.PROCESS_FIN);
        map.put(StateEvent.Name.PROCESS_RESULT, StateEvent.ProcessResult.FAILED);
        if (i2 == 500) {
            strMakeMessageJson = CommonUtils.makeMessageJson(ErrorCode.YT_SDK_REFLECTION_COLOR_DATA_PARSE_ERROR, str, str);
            map.put(StateEvent.Name.ERROR_CODE, Integer.valueOf(ErrorCode.YT_SDK_REFLECTION_COLOR_DATA_PARSE_ERROR));
        } else {
            map.put(StateEvent.Name.ERROR_CODE, Integer.valueOf(ErrorCode.YT_SDK_VERIFY_ERROR));
        }
        map.put(StateEvent.Name.ERROR_REASON_CODE, Integer.valueOf(i2));
        map.put("message", strMakeMessageJson);
        YtFSM.getInstance().sendFSMEvent(map);
        this.g = l.RPT_FINISH;
    }

    public final ActionReflectReq a(com.tencent.youtu.ytagreflectlivecheck.a aVar, YTActReflectData yTActReflectData, String str) {
        ActionReflectReq actionReflectReq = new ActionReflectReq();
        actionReflectReq.app_id = YTAGReflectLiveCheckInterface.mAppId;
        actionReflectReq.color_data = str;
        actionReflectReq.platform = 2;
        actionReflectReq.select_data = yTActReflectData.select_data;
        if (aVar != null) {
            actionReflectReq.reflect_data = b(aVar);
        }
        actionReflectReq.live_image = new YTImageInfo(yTActReflectData.best);
        actionReflectReq.eye_image = new YTImageInfo(yTActReflectData.eye);
        actionReflectReq.mouth_image = new YTImageInfo(yTActReflectData.mouth);
        actionReflectReq.compare_image = null;
        actionReflectReq.mode = 0;
        actionReflectReq.session_id = null;
        return actionReflectReq;
    }
}
