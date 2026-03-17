package com.tencent.youtu.sdkkitframework.liveness;

import android.content.Context;
import com.tencent.youtu.liveness.YTFaceTracker;
import com.tencent.youtu.sdkkitframework.common.CommonUtils;
import com.tencent.youtu.sdkkitframework.common.ErrorCode;
import com.tencent.youtu.sdkkitframework.common.FileUtils;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import com.tencent.youtu.sdkkitframework.common.StringCode;
import com.tencent.youtu.sdkkitframework.common.YTImageData;
import com.tencent.youtu.sdkkitframework.common.YtLogger;
import com.tencent.youtu.sdkkitframework.common.YtSDKStats;
import com.tencent.youtu.sdkkitframework.common.YtSdkConfig;
import com.tencent.youtu.sdkkitframework.framework.YtFSM;
import com.tencent.youtu.sdkkitframework.framework.YtFSMBaseState;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class DetectOnlyState extends YtFSMBaseState {
    public boolean a = false;
    public String b = "";
    public boolean c = false;
    public int d = 80;
    public YTFaceTracker e;

    public class a extends HashMap<String, Object> {
        public a(DetectOnlyState detectOnlyState) {
            put(StateEvent.Name.PROCESS_RESULT, StateEvent.ProcessResult.FAILED);
            put(StateEvent.Name.ERROR_CODE, Integer.valueOf(ErrorCode.YT_SDK_FACETRACE_INIT_FAILED));
            put("message", CommonUtils.makeMessageJson(ErrorCode.YT_SDK_FACETRACE_INIT_FAILED, StringCode.MSG_PARAM_ERROR, "检测初始化失败"));
        }
    }

    @Override // com.tencent.youtu.sdkkitframework.framework.YtFSMBaseState
    public void enterFirst() {
    }

    @Override // com.tencent.youtu.sdkkitframework.framework.YtFSMBaseState
    public void loadStateWith(String str, JSONObject jSONObject, YtSdkConfig ytSdkConfig) throws Throwable {
        super.loadStateWith(str, jSONObject, ytSdkConfig);
        try {
            if (jSONObject.has("resource_online")) {
                this.a = jSONObject.getBoolean("resource_online");
            }
            if (jSONObject.has("resource_download_path")) {
                this.b = jSONObject.getString("resource_download_path");
            }
            if (jSONObject.has("need_big_face_mode")) {
                this.c = jSONObject.getBoolean("need_big_face_mode");
            }
            if (jSONObject.has("min_face_size")) {
                this.d = jSONObject.getInt("min_face_size");
            }
        } catch (Exception e) {
            YtLogger.e("DetectOnlyState", "Failed to parse json:", e);
        }
        if (!this.a) {
            FileUtils.loadLibrary("YTFaceTracker");
        }
        Context context = YtFSM.getInstance().getContext().currentAppContext;
        String absolutePath = context.getFilesDir().getAbsolutePath();
        if (this.a) {
            absolutePath = this.b;
            StringBuilder sb = new StringBuilder("Use online path:");
            sb.append(absolutePath);
            YtLogger.i("DetectOnlyState", sb.toString());
        } else {
            StringBuilder sb2 = new StringBuilder("Use local path:");
            sb2.append(absolutePath);
            YtLogger.i("DetectOnlyState", sb2.toString());
        }
        try {
            if (this.a) {
                this.e = new YTFaceTracker(absolutePath, "config.ini");
            } else {
                this.e = new YTFaceTracker(context.getAssets(), "models/face-tracker-v001", "config.ini");
            }
            YTFaceTracker.Param param = this.e.getParam();
            StringBuilder sb3 = new StringBuilder("big face mode");
            sb3.append(this.c);
            YtLogger.i("DetectOnlyState", sb3.toString());
            param.biggerFaceMode = this.c ? 1 : 0;
            param.minFaceSize = this.d;
            param.detInterval = -1;
            this.e.setParam(param);
            StringBuilder sb4 = new StringBuilder("Detect version:");
            sb4.append(YTFaceTracker.getVersion());
            YtLogger.i("DetectOnlyState", sb4.toString());
        } catch (Exception e2) {
            YtLogger.e("DetectOnlyState", "init YTFaceTracker error", e2);
            e2.printStackTrace();
            YtSDKStats.getInstance().reportError(1, "failed to init face trace sdk");
            YtFSM.getInstance().sendFSMEvent(new a(this));
        }
    }

    @Override // com.tencent.youtu.sdkkitframework.framework.YtFSMBaseState
    public void update(YTImageData yTImageData, long j) {
        super.update(yTImageData, j);
    }
}
