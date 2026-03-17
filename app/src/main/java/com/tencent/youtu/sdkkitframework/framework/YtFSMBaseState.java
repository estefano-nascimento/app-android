package com.tencent.youtu.sdkkitframework.framework;

import android.util.Log;
import com.appsamurai.storyly.exoplayer2.core.ExoPlayer;
import com.tencent.youtu.sdkkitframework.common.CommonUtils;
import com.tencent.youtu.sdkkitframework.common.ErrorCode;
import com.tencent.youtu.sdkkitframework.common.OperateInfoManager;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import com.tencent.youtu.sdkkitframework.common.StringCode;
import com.tencent.youtu.sdkkitframework.common.YTImageData;
import com.tencent.youtu.sdkkitframework.common.YtLogger;
import com.tencent.youtu.sdkkitframework.common.YtSDKStats;
import com.tencent.youtu.sdkkitframework.common.YtSdkConfig;
import com.tencent.youtu.sdkkitframework.framework.YtSDKKitFramework;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public abstract class YtFSMBaseState {
    public static final String TAG = "YtFSMBaseState";
    public boolean isFirstEnter = true;
    public AtomicBoolean isPause = new AtomicBoolean(false);
    public long printFrameLogTime;
    public HashMap<String, Object> stateData;
    public String stateName;
    public String stateSimpleName;

    public boolean containsKey(String str) {
        return this.stateData.containsKey(str);
    }

    public void enter() {
        YtSDKStats.getInstance().enterState(this.stateSimpleName);
        if (this.isFirstEnter) {
            this.isFirstEnter = false;
            enterFirst();
        }
        String str = TAG;
        StringBuilder sb = new StringBuilder();
        sb.append(this.stateName);
        sb.append(" enter");
        YtLogger.d(str, sb.toString());
    }

    public abstract void enterFirst();

    public void exit() {
        String str = TAG;
        StringBuilder sb = new StringBuilder();
        sb.append(this.stateName);
        sb.append(" exit");
        YtLogger.d(str, sb.toString());
    }

    public Object getStateDataBy(String str) {
        return this.stateData.get(str);
    }

    public void handleEvent(YtSDKKitFramework.YtFrameworkFireEventType ytFrameworkFireEventType, Object obj) {
    }

    public void handleStateAction(String str, Object obj) {
    }

    public JSONObject makeStateInfo(String str, int i) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("state_name", str);
            jSONObject.put("state_code", i);
        } catch (JSONException e) {
            YtLogger.e(TAG, "make log info error", e);
        }
        return jSONObject;
    }

    public void moveToNextState() {
        String str = TAG;
        StringBuilder sb = new StringBuilder();
        sb.append(this.stateName);
        sb.append(" move to next");
        YtLogger.d(str, sb.toString());
    }

    public void onPause() {
        this.isPause.getAndSet(true);
    }

    public void onResume() {
        this.isPause.getAndSet(false);
    }

    public void sendFSMTransitError(String str) {
        YtFSM.getInstance().sendFSMEvent(new HashMap<String, Object>(str) { // from class: com.tencent.youtu.sdkkitframework.framework.YtFSMBaseState.1
            public final /* synthetic */ String val$stateName;

            {
                this.val$stateName = str;
                put(StateEvent.Name.PROCESS_RESULT, StateEvent.ProcessResult.FAILED);
                put(StateEvent.Name.ERROR_CODE, Integer.valueOf(ErrorCode.YT_SDK_PARAM_ERROR));
                StringBuilder sb = new StringBuilder("fsm transit next round  error:");
                sb.append(str);
                put("message", CommonUtils.makeMessageJson(ErrorCode.YT_SDK_PARAM_ERROR, StringCode.MSG_INNER_ERROR, sb.toString()));
            }
        });
    }

    public void unload() {
        String str = TAG;
        StringBuilder sb = new StringBuilder("unload ");
        sb.append(this.stateSimpleName);
        YtLogger.i(str, sb.toString());
        this.stateData.clear();
    }

    public void update(YTImageData yTImageData, long j) {
        YtSDKStats.getInstance().updateState(this.stateName);
        if (System.currentTimeMillis() - this.printFrameLogTime > ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS) {
            this.printFrameLogTime = System.currentTimeMillis();
            String str = TAG;
            StringBuilder sb = new StringBuilder();
            sb.append(this.stateName);
            sb.append(" update bgr image width:");
            sb.append(yTImageData.getWidth());
            sb.append(",height:");
            sb.append(yTImageData.height);
            YtLogger.d(str, sb.toString());
        }
    }

    public void updateDataBy(String str, Object obj) {
        this.stateData.put(str, obj);
    }

    public void updateSDKSetting(JSONObject jSONObject) {
    }

    public void reset() {
        this.isFirstEnter = true;
        this.stateData.clear();
        String str = TAG;
        StringBuilder sb = new StringBuilder();
        sb.append(this.stateName);
        sb.append(" reset");
        YtLogger.i(str, sb.toString());
    }

    public void loadStateWith(String str, JSONObject jSONObject, YtSdkConfig ytSdkConfig) {
        this.stateName = str;
        try {
            this.stateSimpleName = Class.forName(str).getSimpleName();
        } catch (Exception e) {
            this.stateSimpleName = str.split("\\.")[r2.length - 1];
            YtLogger.e(TAG, "load state with catch error:", e);
            OperateInfoManager.getInstance().setCatchErrorData(Log.getStackTraceString(e));
        }
        String str2 = TAG;
        StringBuilder sb = new StringBuilder("load ");
        sb.append(this.stateSimpleName);
        YtLogger.i(str2, sb.toString());
        this.stateData = new HashMap<>();
        YtSDKStats.getInstance().registerStateName(this.stateSimpleName);
        updateSDKSetting(jSONObject);
    }

    public String getStateSimpleName() {
        return this.stateSimpleName;
    }

    public String getStateName() {
        return this.stateName;
    }
}
