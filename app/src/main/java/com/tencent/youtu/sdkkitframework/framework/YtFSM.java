package com.tencent.youtu.sdkkitframework.framework;

import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import com.dynatrace.android.agent.Global;
import com.tencent.youtu.sdkkitframework.common.CommonUtils;
import com.tencent.youtu.sdkkitframework.common.ErrorCode;
import com.tencent.youtu.sdkkitframework.common.OperateInfoManager;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import com.tencent.youtu.sdkkitframework.common.StringCode;
import com.tencent.youtu.sdkkitframework.common.YTImageData;
import com.tencent.youtu.sdkkitframework.common.YtLogger;
import com.tencent.youtu.sdkkitframework.common.YtSDKStats;
import com.tencent.youtu.sdkkitframework.framework.YtSDKKitCommon;
import com.tencent.youtu.sdkkitframework.framework.YtSDKKitFramework;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class YtFSM {
    public static final String TAG = "YtFSM";
    public static YtFSM instance;
    public YTImageData currentImageData;
    public YtFSMBaseState currentState;
    public YtSDKKitFramework.IYtSDKKitFrameworkEventListener eventListener;
    public String firstStateName;
    public YtSDKKitFramework.YtSDKPlatformContext sdkPlatformContex;
    public Thread updateEventHandler;
    public YtSDKKitFramework.YtSDKKitFrameworkWorkMode currentWorkMode = YtSDKKitFramework.YtSDKKitFrameworkWorkMode.YT_FW_UNKNOWN;
    public boolean isStarted = false;
    public boolean needEventHandler = false;
    public YtFSMUpdateStrategy currentStrategy = YtFSMUpdateStrategy.CacheStrategy;
    public long feedTimeMs = 0;
    public boolean checkUpdateTimerFlag = true;
    public Map<String, YtFSMBaseState> stateMap = new ConcurrentHashMap();
    public Lock stateLock = new ReentrantLock();
    public Lock startStopLock = new ReentrantLock();
    public ConcurrentLinkedQueue<YtFSMUpdateData> updateQueue = new ConcurrentLinkedQueue<>();
    public ConcurrentLinkedQueue<Object> eventQueue = new ConcurrentLinkedQueue<>();

    public class YtFSMFireEventData {
        public YtSDKKitFramework.YtFrameworkFireEventType eventType;
        public Object extraData;

        public YtFSMFireEventData(YtSDKKitFramework.YtFrameworkFireEventType ytFrameworkFireEventType, Object obj) {
            this.eventType = ytFrameworkFireEventType;
            this.extraData = obj;
        }
    }

    public enum YtFSMUpdateStrategy {
        CacheStrategy,
        NoCacheStrategy
    }

    public void cleanUpQueue() {
        this.updateQueue.clear();
    }

    public YtFSMBaseState getStateByName(String str) {
        if (this.stateMap.containsKey(str)) {
            return this.stateMap.get(str);
        }
        return null;
    }

    public void handleEvent(YtSDKKitFramework.YtFrameworkFireEventType ytFrameworkFireEventType, Object obj) {
        try {
            this.eventQueue.add(new YtFSMFireEventData(ytFrameworkFireEventType, obj));
        } catch (Exception e) {
            OperateInfoManager.getInstance().setCatchErrorData(Log.getStackTraceString(e));
            YtLogger.e(TAG, "Handle event failed:", e);
        }
    }

    public void handlePauseEvent() {
        Iterator<YtFSMBaseState> it = this.stateMap.values().iterator();
        while (it.hasNext()) {
            it.next().onPause();
        }
    }

    public void handleResumeEvent() {
        Iterator<YtFSMBaseState> it = this.stateMap.values().iterator();
        while (it.hasNext()) {
            it.next().onResume();
        }
    }

    public int registerState(YtFSMBaseState ytFSMBaseState) {
        YtSDKStats.getInstance().registerStateName(ytFSMBaseState.getStateSimpleName());
        this.stateMap.put(ytFSMBaseState.getStateName(), ytFSMBaseState);
        return 0;
    }

    public void reset() {
        String str = TAG;
        StringBuilder sb = new StringBuilder("FSM reset work mode ");
        sb.append(this.currentWorkMode);
        YtLogger.i(str, sb.toString());
        try {
            this.eventQueue.add("reset");
        } catch (Exception e) {
            OperateInfoManager.getInstance().setCatchErrorData(Log.getStackTraceString(e));
            YtLogger.e(TAG, "handle reset failed:", e);
        }
    }

    public void start(String str, YtSDKKitFramework.YtSDKKitFrameworkWorkMode ytSDKKitFrameworkWorkMode, final int i, final long j, final int i2, final int i3) {
        String str2 = TAG;
        StringBuilder sb = new StringBuilder("FSM start use work mode ");
        sb.append(ytSDKKitFrameworkWorkMode);
        YtLogger.i(str2, sb.toString());
        try {
            this.startStopLock.lock();
            if (!this.isStarted) {
                this.firstStateName = str;
                this.currentWorkMode = ytSDKKitFrameworkWorkMode;
                this.isStarted = true;
                this.needEventHandler = true;
                this.checkUpdateTimerFlag = true;
                if (this.stateMap.containsKey(str)) {
                    StringBuilder sb2 = new StringBuilder("start set current state:");
                    sb2.append(str);
                    YtLogger.d(str2, sb2.toString());
                    YtFSMBaseState ytFSMBaseState = this.stateMap.get(this.firstStateName);
                    this.currentState = ytFSMBaseState;
                    ytFSMBaseState.enter();
                } else {
                    StringBuilder sb3 = new StringBuilder("Start ");
                    sb3.append(str);
                    sb3.append(" failed which is not found");
                    YtLogger.e(str2, sb3.toString(), null);
                }
                this.updateQueue.clear();
                Thread thread = new Thread(new Runnable() { // from class: com.tencent.youtu.sdkkitframework.framework.YtFSM.1
                    @Override // java.lang.Runnable
                    public void run() {
                        YtFSMUpdateData ytFSMUpdateData;
                        Process.setThreadPriority(i);
                        while (YtFSM.this.needEventHandler) {
                            if (YtFSM.this.isStarted) {
                                while (true) {
                                    ytFSMUpdateData = null;
                                    if (YtFSM.this.eventQueue.isEmpty()) {
                                        try {
                                            break;
                                        } finally {
                                            YtFSM.this.stateLock.unlock();
                                        }
                                    }
                                    Object objPoll = YtFSM.this.eventQueue.poll();
                                    if (objPoll instanceof String) {
                                        if (((String) objPoll).equals("reset")) {
                                            Iterator it = YtFSM.this.stateMap.values().iterator();
                                            while (it.hasNext()) {
                                                ((YtFSMBaseState) it.next()).reset();
                                            }
                                            if (YtFSM.this.stateMap.containsKey(YtFSM.this.firstStateName)) {
                                                String str3 = YtFSM.TAG;
                                                StringBuilder sb4 = new StringBuilder("reset set current state:");
                                                sb4.append(YtFSM.this.firstStateName);
                                                YtLogger.d(str3, sb4.toString());
                                                YtFSM ytFSM = YtFSM.this;
                                                ytFSM.currentState = (YtFSMBaseState) ytFSM.stateMap.get(YtFSM.this.firstStateName);
                                                YtFSM.this.currentState.enter();
                                            } else {
                                                String str4 = YtFSM.TAG;
                                                StringBuilder sb5 = new StringBuilder("reset failed: ");
                                                sb5.append(YtFSM.this.firstStateName);
                                                sb5.append(" state is not found");
                                                YtLogger.e(str4, sb5.toString(), null);
                                            }
                                            YtFSM.this.updateQueue.clear();
                                            YtFSM.this.checkUpdateTimerFlag = true;
                                        }
                                    } else if (objPoll instanceof YtFSMFireEventData) {
                                        YtFSMFireEventData ytFSMFireEventData = (YtFSMFireEventData) objPoll;
                                        String str5 = YtFSM.TAG;
                                        StringBuilder sb6 = new StringBuilder("handleevent ");
                                        sb6.append(ytFSMFireEventData.eventType);
                                        sb6.append(" for all states");
                                        YtLogger.d(str5, sb6.toString());
                                        Iterator it2 = YtFSM.this.stateMap.values().iterator();
                                        while (it2.hasNext()) {
                                            ((YtFSMBaseState) it2.next()).handleEvent(ytFSMFireEventData.eventType, ytFSMFireEventData.extraData);
                                        }
                                    }
                                }
                                YtFSM.this.stateLock.lock();
                                if (YtFSM.this.currentStrategy == YtFSMUpdateStrategy.CacheStrategy) {
                                    ytFSMUpdateData = (YtFSMUpdateData) YtFSM.this.updateQueue.poll();
                                } else if (YtFSM.this.currentStrategy == YtFSMUpdateStrategy.NoCacheStrategy) {
                                    String str6 = YtFSM.TAG;
                                    StringBuilder sb7 = new StringBuilder();
                                    sb7.append("no cache str size:");
                                    sb7.append(YtFSM.this.updateQueue.size());
                                    YtLogger.i(str6, sb7.toString());
                                    while (YtFSM.this.updateQueue.size() > 0) {
                                        ytFSMUpdateData = (YtFSMUpdateData) YtFSM.this.updateQueue.poll();
                                    }
                                } else {
                                    String str7 = YtFSM.TAG;
                                    StringBuilder sb8 = new StringBuilder();
                                    sb8.append("unknown strategy ");
                                    sb8.append(YtFSM.this.currentStrategy);
                                    YtLogger.e(str7, sb8.toString(), null);
                                }
                                if (ytFSMUpdateData != null) {
                                    if (i2 == 1) {
                                        ytFSMUpdateData.mirror();
                                    }
                                    YtFSM.this.currentImageData = YtSDKKitFrameworkTool.yuvRotateAnd2bgrImge(ytFSMUpdateData.imageData, i2 == 0 ? ytFSMUpdateData.imageWidth : ytFSMUpdateData.imageHeight, i2 == 0 ? ytFSMUpdateData.imageHeight : ytFSMUpdateData.imageWidth, YtFSM.getInstance().getContext().currentRotateState, i3);
                                    YtFSM.this.currentImageData.timeStamp = ytFSMUpdateData.timeStamp;
                                    if (YtFSM.this.currentState != null) {
                                        YtFSM.this.currentState.update(YtFSM.this.currentImageData, YtFSM.this.currentImageData.timeStamp);
                                    }
                                }
                            }
                            try {
                                Thread.sleep(2L);
                            } catch (InterruptedException e) {
                                YtLogger.e(YtFSM.TAG, "sleep failed", e);
                                OperateInfoManager.getInstance().setCatchErrorData(Log.getStackTraceString(e));
                            }
                            if (YtFSM.this.currentState != null && YtFSM.this.currentState.getStateSimpleName().contains("ReqResult")) {
                                YtFSM.this.checkUpdateTimerFlag = false;
                            }
                            if (YtFSM.this.checkUpdateTimerFlag && YtFSM.this.feedTimeMs > 0 && j > 0 && System.currentTimeMillis() > YtFSM.this.feedTimeMs + j) {
                                YtFSM.getInstance().sendFSMEvent(new HashMap<String, Object>() { // from class: com.tencent.youtu.sdkkitframework.framework.YtFSM.1.1
                                    {
                                        put(StateEvent.Name.UI_ACTION, StateEvent.ActionValue.PROCESS_FIN);
                                        put(StateEvent.Name.UI_TIPS, StringCode.RST_FAILED);
                                        put(StateEvent.Name.PROCESS_RESULT, StateEvent.ProcessResult.FAILED);
                                        put(StateEvent.Name.ERROR_CODE, Integer.valueOf(ErrorCode.YT_SDK_VERIFY_TIMEOUT));
                                        put("message", CommonUtils.makeMessageJson(ErrorCode.YT_SDK_VERIFY_TIMEOUT, StringCode.MSG_TIMEOUT_ERROR, "Timeout"));
                                    }
                                });
                                YtFSM.getInstance().transitNow(YtSDKKitCommon.StateNameHelper.classNameOfState(YtSDKKitCommon.StateNameHelper.StateClassName.IDLE_STATE));
                                return;
                            }
                        }
                    }
                });
                this.updateEventHandler = thread;
                thread.setName("YtEventUpdateThread");
                this.updateEventHandler.start();
            }
        } catch (Exception e) {
            YtLogger.e(TAG, "FSM error", e);
            OperateInfoManager.getInstance().setCatchErrorData(Log.getStackTraceString(e));
        } finally {
            this.startStopLock.unlock();
        }
    }

    public void stop() {
        String str = TAG;
        StringBuilder sb = new StringBuilder("FSM stop work mode ");
        sb.append(this.currentWorkMode);
        YtLogger.i(str, sb.toString());
        try {
            this.startStopLock.lock();
            this.needEventHandler = false;
            Thread thread = this.updateEventHandler;
            if (thread != null && thread.isAlive()) {
                this.updateEventHandler.join();
            }
            if (this.isStarted) {
                this.isStarted = false;
                Iterator<YtFSMBaseState> it = this.stateMap.values().iterator();
                while (it.hasNext()) {
                    it.next().unload();
                }
                this.stateMap.clear();
                this.updateQueue.clear();
            }
        } catch (InterruptedException e) {
            YtLogger.e(TAG, "FSM strop error", e);
            OperateInfoManager.getInstance().setCatchErrorData(Log.getStackTraceString(e));
        } finally {
            this.startStopLock.unlock();
        }
    }

    public int transitNextRound(String str) {
        if (!this.stateMap.containsKey(str)) {
            String str2 = TAG;
            StringBuilder sb = new StringBuilder("transitnextround faild:");
            sb.append(str);
            sb.append(" state is not found");
            YtLogger.e(str2, sb.toString(), null);
            return -1;
        }
        this.currentState.exit();
        String str3 = TAG;
        StringBuilder sb2 = new StringBuilder("transitnextround set current state:");
        sb2.append(str);
        YtLogger.d(str3, sb2.toString());
        YtFSMBaseState ytFSMBaseState = this.stateMap.get(str);
        this.currentState = ytFSMBaseState;
        if (ytFSMBaseState == null) {
            return -1;
        }
        ytFSMBaseState.enter();
        return 0;
    }

    public int transitNow(String str) {
        if (!this.stateMap.containsKey(str)) {
            String str2 = TAG;
            StringBuilder sb = new StringBuilder("transitnow failed:");
            sb.append(str);
            sb.append(" state is not found");
            YtLogger.e(str2, sb.toString(), null);
            return -1;
        }
        this.currentState.exit();
        String str3 = TAG;
        StringBuilder sb2 = new StringBuilder("transitnow set current state:");
        sb2.append(str);
        YtLogger.d(str3, sb2.toString());
        YtFSMBaseState ytFSMBaseState = this.stateMap.get(str);
        this.currentState = ytFSMBaseState;
        ytFSMBaseState.enter();
        YTImageData yTImageData = this.currentImageData;
        if (yTImageData != null) {
            this.currentState.update(yTImageData, yTImageData.timeStamp);
        }
        return 0;
    }

    public void updateSDKSetting(JSONObject jSONObject) {
        Iterator<YtFSMBaseState> it = this.stateMap.values().iterator();
        while (it.hasNext()) {
            it.next().updateSDKSetting(jSONObject);
        }
    }

    public static YtFSM getInstance() {
        YtFSM ytFSM;
        synchronized (YtFSM.class) {
            if (instance == null) {
                instance = new YtFSM();
            }
            ytFSM = instance;
        }
        return ytFSM;
    }

    public YtSDKKitFramework.YtSDKPlatformContext getContext() {
        if (this.sdkPlatformContex == null) {
            this.sdkPlatformContex = new YtSDKKitFramework.YtSDKPlatformContext();
        }
        return this.sdkPlatformContex;
    }

    public void sendFSMEvent(HashMap<String, Object> map) {
        if (this.eventListener == null) {
            YtLogger.e(TAG, "Event listener not init", null);
            return;
        }
        if (map.containsKey(StateEvent.Name.PROCESS_RESULT)) {
            String strMakePackUseTime = OperateInfoManager.getInstance().makePackUseTime();
            String strMakeCatchErrorData = OperateInfoManager.getInstance().makeCatchErrorData();
            if (!TextUtils.isEmpty(strMakePackUseTime)) {
                StringBuilder sb = new StringBuilder("FSM EVENT:");
                sb.append(strMakePackUseTime);
                sb.append(Global.NEWLINE);
                sb.append(strMakeCatchErrorData);
                YtLogger.d("OPERATE", sb.toString());
                map.put(StateEvent.Name.OPERATE_CATCH_ERROR, strMakeCatchErrorData);
                map.put(StateEvent.Name.OPERATE_PACK_USE_TIME, strMakePackUseTime);
            }
            String str = TAG;
            StringBuilder sb2 = new StringBuilder("send framework event result: ");
            sb2.append(map.get(StateEvent.Name.PROCESS_RESULT));
            sb2.append(" errorcode:");
            sb2.append(map.get(StateEvent.Name.ERROR_CODE));
            YtLogger.d(str, sb2.toString());
        }
        String str2 = TAG;
        StringBuilder sb3 = new StringBuilder("eventDict=");
        sb3.append(map);
        YtLogger.d(str2, sb3.toString());
        this.eventListener.onFrameworkEvent(map);
    }

    public void sendNetworkRequest(String str, String str2, String str3, HashMap<String, String> map, YtSDKKitFramework.IYtSDKKitNetResponseParser iYtSDKKitNetResponseParser) {
        if (this.eventListener == null) {
            YtLogger.e(TAG, "Event listener not init", null);
        } else {
            sendFSMEvent(new HashMap<String, Object>(str) { // from class: com.tencent.youtu.sdkkitframework.framework.YtFSM.2
                public final /* synthetic */ String val$netType;

                {
                    this.val$netType = str;
                    String strMakePackUseTime = OperateInfoManager.getInstance().makePackUseTime();
                    String strMakeCatchErrorData = OperateInfoManager.getInstance().makeCatchErrorData();
                    if (!TextUtils.isEmpty(strMakePackUseTime)) {
                        StringBuilder sb = new StringBuilder("NETWORK EVENT:");
                        sb.append(strMakePackUseTime);
                        sb.append(Global.NEWLINE);
                        sb.append(strMakeCatchErrorData);
                        YtLogger.d("OPERATE", sb.toString());
                        put(StateEvent.Name.OPERATE_CATCH_ERROR, strMakeCatchErrorData);
                        put(StateEvent.Name.OPERATE_PACK_USE_TIME, strMakePackUseTime);
                    }
                    put(StateEvent.Name.UI_TIPS, str);
                }
            });
            this.eventListener.onNetworkRequestEvent(str2, str3, map, iYtSDKKitNetResponseParser);
        }
    }

    public static void clearInstance() {
        synchronized (YtFSM.class) {
            if (instance != null) {
                instance = null;
            }
        }
    }

    public class YtFSMUpdateData {
        public byte[] imageData;
        public int imageHeight;
        public int imageWidth;
        public long timeStamp;

        public YtFSMUpdateData() {
        }

        public void mirror() {
            int i;
            int i2 = 0;
            int i3 = 0;
            while (true) {
                i = this.imageHeight;
                if (i3 >= i) {
                    break;
                }
                int i4 = this.imageWidth;
                int i5 = i3 * i4;
                i3++;
                for (int i6 = (i4 * i3) - 1; i5 < i6; i6--) {
                    byte[] bArr = this.imageData;
                    byte b = bArr[i5];
                    bArr[i5] = bArr[i6];
                    bArr[i6] = b;
                    i5++;
                }
            }
            int i7 = this.imageWidth * i;
            while (i2 < this.imageHeight / 2) {
                int i8 = this.imageWidth;
                int i9 = i2 * i8;
                i2++;
                for (int i10 = (i8 * i2) - 2; i9 < i10; i10 -= 2) {
                    byte[] bArr2 = this.imageData;
                    int i11 = i9 + i7;
                    byte b2 = bArr2[i11];
                    int i12 = i10 + i7;
                    bArr2[i11] = bArr2[i12];
                    bArr2[i12] = b2;
                    int i13 = i11 + 1;
                    byte b3 = bArr2[i13];
                    int i14 = i12 + 1;
                    bArr2[i13] = bArr2[i14];
                    bArr2[i14] = b3;
                    i9 += 2;
                }
            }
        }
    }

    public void update(byte[] bArr, int i, int i2, long j) {
        if (this.isStarted) {
            if (bArr == null) {
                YtLogger.i(TAG, "imageData == null");
                return;
            }
            if (bArr.length == 0) {
                YtLogger.i(TAG, "imageData.length == 0");
                return;
            }
            if (!this.updateQueue.isEmpty()) {
                this.updateQueue.clear();
            }
            try {
                YtFSMUpdateData ytFSMUpdateData = new YtFSMUpdateData();
                ytFSMUpdateData.imageData = (byte[]) bArr.clone();
                ytFSMUpdateData.imageWidth = i;
                ytFSMUpdateData.imageHeight = i2;
                ytFSMUpdateData.timeStamp = j;
                this.updateQueue.add(ytFSMUpdateData);
            } catch (Exception e) {
                YtLogger.w(TAG, "YtFSMUpdateData create fail", e);
            }
            this.feedTimeMs = System.currentTimeMillis();
        }
    }

    public void updateCacheStrategy(YtFSMUpdateStrategy ytFSMUpdateStrategy) {
        this.currentStrategy = ytFSMUpdateStrategy;
    }

    public void setEventListener(YtSDKKitFramework.IYtSDKKitFrameworkEventListener iYtSDKKitFrameworkEventListener) {
        this.eventListener = iYtSDKKitFrameworkEventListener;
    }

    public void setContext(YtSDKKitFramework.YtSDKPlatformContext ytSDKPlatformContext) {
        this.sdkPlatformContex = ytSDKPlatformContext;
    }

    public YtSDKKitFramework.YtSDKKitFrameworkWorkMode getWorkMode() {
        return this.currentWorkMode;
    }
}
