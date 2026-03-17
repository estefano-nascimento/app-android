package com.tencent.youtu.ytposedetect;

import android.content.Context;
import android.util.Log;
import com.microsoft.appcenter.ingestion.models.CommonProperties;
import com.tencent.youtu.sdkkitframework.common.CommonUtils;
import com.tencent.youtu.sdkkitframework.common.ErrorCode;
import com.tencent.youtu.sdkkitframework.common.OperateInfoManager;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import com.tencent.youtu.sdkkitframework.common.StringCode;
import com.tencent.youtu.sdkkitframework.common.YTImageData;
import com.tencent.youtu.sdkkitframework.common.YtLogger;
import com.tencent.youtu.sdkkitframework.common.YtSDKStats;
import com.tencent.youtu.sdkkitframework.framework.YtFSM;
import com.tencent.youtu.sdkkitframework.framework.YtSDKKitCommon;
import com.tencent.youtu.sdkkitframework.framework.YtSDKKitFramework;
import com.tencent.youtu.sdkkitframework.liveness.ActionLivenessState;
import com.tencent.youtu.sdkkitframework.liveness.d;
import com.tencent.youtu.sdkkitframework.liveness.o;
import com.tencent.youtu.sdkkitframework.liveness.p;
import com.tencent.youtu.ytposedetect.data.ActionData;
import com.tencent.youtu.ytposedetect.data.PoseDetectData;
import com.tencent.youtu.ytposedetect.data.YTActRefData;
import com.tencent.youtu.ytposedetect.data.YTActRefImage;
import com.tencent.youtu.ytposedetect.jni.YTPoseDetectJNIInterface;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes10.dex */
public class YTPoseDetectInterface {
    public static final String TAG = "YoutuFaceDetect";
    public static final String VERSION = "3.6.0";
    public static c mCheckResult = null;
    public static int mInitModel = 0;
    public static boolean mIsStarted = false;
    public static int mModelRetainCount = 0;
    public static com.tencent.youtu.ytposedetect.manager.a mPoseDetectProcessManager = null;
    public static int mRotateTag = 1;
    public static b sPoseDetectOnFrame;

    public interface a {
        void a(byte[] bArr, int i, int i2);
    }

    public interface b {
    }

    public interface c {
        void a();

        void onFailed(int i, String str, String str2);
    }

    public static YTActRefData getActReflectData() {
        return YTPoseDetectJNIInterface.getActionReflectData(mPoseDetectProcessManager.b);
    }

    public static void getBestImage(a aVar, boolean z) {
        int i = z ? mPoseDetectProcessManager.b : 1;
        byte[] bestImage = YTPoseDetectJNIInterface.getBestImage();
        if (i == 5 || i == 6 || i == 7 || i == 8) {
            com.tencent.youtu.ytposedetect.manager.a aVar2 = mPoseDetectProcessManager;
            aVar.a(bestImage, aVar2.d, aVar2.c);
        } else {
            com.tencent.youtu.ytposedetect.manager.a aVar3 = mPoseDetectProcessManager;
            aVar.a(bestImage, aVar3.c, aVar3.d);
        }
    }

    public static com.tencent.youtu.ytposedetect.a getEyeImage(int i) {
        com.tencent.youtu.ytposedetect.a aVar = new com.tencent.youtu.ytposedetect.a();
        YTPoseDetectJNIInterface.getEyeImage(i);
        if (i == 5 || i == 6 || i == 7 || i == 8) {
            com.tencent.youtu.ytposedetect.manager.a aVar2 = mPoseDetectProcessManager;
            int i2 = aVar2.d;
            int i3 = aVar2.c;
        } else {
            com.tencent.youtu.ytposedetect.manager.a aVar3 = mPoseDetectProcessManager;
            int i4 = aVar3.c;
            int i5 = aVar3.d;
        }
        return aVar;
    }

    public static com.tencent.youtu.ytposedetect.a getMouthImage(int i) {
        com.tencent.youtu.ytposedetect.a aVar = new com.tencent.youtu.ytposedetect.a();
        YTPoseDetectJNIInterface.getMouthImage(i);
        if (i == 5 || i == 6 || i == 7 || i == 8) {
            com.tencent.youtu.ytposedetect.manager.a aVar2 = mPoseDetectProcessManager;
            int i2 = aVar2.d;
            int i3 = aVar2.c;
        } else {
            com.tencent.youtu.ytposedetect.manager.a aVar3 = mPoseDetectProcessManager;
            int i4 = aVar3.c;
            int i5 = aVar3.d;
        }
        return aVar;
    }

    public static String getVersion() {
        StringBuilder sb = new StringBuilder("jar3.6.0_native");
        sb.append(YTPoseDetectJNIInterface.getVersion());
        return sb.toString();
    }

    public static int initModel() {
        try {
            YTPoseDetectJNIInterface.nativeLog(TAG, "[YTFacePreviewInterface.initModel] ---");
            if (mInitModel > 0) {
                YTPoseDetectJNIInterface.nativeLog(TAG, "[YTFacePreviewInterface.initModel] has already inited.");
                mInitModel++;
                return 0;
            }
            int iInitModel = YTPoseDetectJNIInterface.initModel("");
            if (iInitModel != 0) {
                return iInitModel;
            }
            mPoseDetectProcessManager = new com.tencent.youtu.ytposedetect.manager.a();
            mInitModel++;
            return 0;
        } catch (Exception e) {
            StringBuilder sb = new StringBuilder("initModel failed. message: ");
            sb.append(Log.getStackTraceString(e));
            YTPoseDetectJNIInterface.nativeLog(TAG, sb.toString());
            return 10;
        }
    }

    public static boolean isDetecting() {
        com.tencent.youtu.ytposedetect.manager.a aVar = mPoseDetectProcessManager;
        return aVar != null && aVar.a;
    }

    public static void noticeFailed(int i, String str, String str2) {
        StringBuilder sb = new StringBuilder("[YTPoseDetectInterface.noticeFailed] resultCode: ");
        sb.append(i);
        sb.append(" \r\nmessage: ");
        sb.append(str);
        sb.append(" \r\ntips: ");
        sb.append(str2);
        YTPoseDetectJNIInterface.nativeLog(TAG, sb.toString());
        mCheckResult.onFailed(i, str, str2);
        mCheckResult = null;
        mIsStarted = false;
    }

    public static void noticeSuccess() {
        YTPoseDetectJNIInterface.nativeLog(TAG, "[YTPoseDetectInterface.noticeSuccess] ---");
        mCheckResult.a();
        mCheckResult = null;
        mIsStarted = true;
    }

    public static void releaseModel() {
        YTPoseDetectJNIInterface.nativeLog(TAG, "[YTFacePreviewInterface.finalize] ---");
        sPoseDetectOnFrame = null;
        int i = mInitModel - 1;
        mInitModel = i;
        if (i <= 0) {
            YTPoseDetectJNIInterface.releaseAll();
            mInitModel = 0;
        }
    }

    public static void reset() {
        YTPoseDetectJNIInterface.resetDetect();
    }

    public static void setSafetyLevel(int i) {
        if (i < 0 || i >= 3) {
            return;
        }
        YTPoseDetectJNIInterface.setSafetyLevel(i);
    }

    public static int start(Context context, int i, c cVar) {
        YTPoseDetectJNIInterface.nativeLog(TAG, "[YTPoseDetectInterface.start] ---");
        if (cVar == null) {
            return -1;
        }
        mCheckResult = cVar;
        if (mInitModel <= 0) {
            noticeFailed(2, "Not init model.", "Call YTPoseDetectInterface.initModel() before.");
            return 0;
        }
        com.tencent.youtu.ytposedetect.manager.a aVar = mPoseDetectProcessManager;
        if (aVar.a) {
            YTPoseDetectJNIInterface.nativeLog("FaceDetectProcess", "Restart FaceDetect process. YTPoseDetectInterface.stop() should be called before the next start, or maybe camera's parameter may be setting wrong.");
        }
        aVar.b = i;
        aVar.a = true;
        noticeSuccess();
        return 0;
    }

    public static void stop() {
        YTPoseDetectJNIInterface.nativeLog(TAG, "[YTPoseDetectInterface.stop] ---");
        com.tencent.youtu.ytposedetect.manager.a aVar = mPoseDetectProcessManager;
        if (aVar != null && aVar.a) {
            aVar.a = false;
            YTPoseDetectJNIInterface.resetDetect();
        }
        mIsStarted = false;
    }

    public static boolean callbackFrame(byte[] bArr, int i, int i2, int i3) {
        b bVar = sPoseDetectOnFrame;
        if (bVar != null) {
            return ((ActionLivenessState.j) bVar).a(bArr, i, i2, i3);
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void callbackFrameList(com.tencent.youtu.ytposedetect.data.YTActRefImage[] r12) {
        /*
            Method dump skipped, instruction units count: 236
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.youtu.ytposedetect.YTPoseDetectInterface.callbackFrameList(com.tencent.youtu.ytposedetect.data.YTActRefImage[]):void");
    }

    public static void poseDetect(PoseDetectData poseDetectData, b bVar, int i) {
        JSONArray jSONArray;
        sPoseDetectOnFrame = bVar;
        if (mInitModel <= 0) {
            ((ActionLivenessState.j) bVar).a(2, "Not init model on poseDetect.", "Call YTPoseDetectInterface.initModel() before.");
            return;
        }
        if (!mIsStarted) {
            ((ActionLivenessState.j) bVar).a(3, "Not call start() interface before.", "Call YTPoseDetectInterface.start() before.");
            return;
        }
        com.tencent.youtu.ytposedetect.manager.a aVar = mPoseDetectProcessManager;
        aVar.c = poseDetectData.frameW;
        aVar.d = poseDetectData.frameH;
        int iPoseDetect = YTPoseDetectJNIInterface.poseDetect(poseDetectData);
        ActionLivenessState.j jVar = (ActionLivenessState.j) bVar;
        ActionLivenessState actionLivenessState = ActionLivenessState.this;
        actionLivenessState.u = "";
        actionLivenessState.v = null;
        if (iPoseDetect == 1) {
            StringBuilder sb = new StringBuilder("Detect pose with sequence ");
            sb.append(ActionLivenessState.this.h.length);
            YtLogger.d("ActionLivenessState", sb.toString());
            if (YtFSM.getInstance().getContext().baseFunctionListener != null) {
                YtFSM.getInstance().getContext().baseFunctionListener.detectActionDone(ActionLivenessState.this.g);
            }
            YtFSM.getInstance().sendFSMEvent(new com.tencent.youtu.sdkkitframework.liveness.a(jVar));
            ActionLivenessState actionLivenessState2 = ActionLivenessState.this;
            if (actionLivenessState2.a(actionLivenessState2.h, actionLivenessState2.i + 1)) {
                StringBuilder sb2 = new StringBuilder("start check pose: ");
                sb2.append(ActionLivenessState.this.g);
                YtLogger.i("ActionLivenessState", sb2.toString());
            } else {
                YtLogger.i("ActionLivenessState", "action seq all done");
                ActionLivenessState.this.l = true;
            }
        } else if (iPoseDetect == -3) {
            actionLivenessState.v = StringCode.FL_INCOMPLETE_FACE;
            actionLivenessState.w = StateEvent.ActionValue.STAGE_NOTPASS;
        } else if (iPoseDetect == -1026) {
            actionLivenessState.v = StringCode.FL_POSE_KEEP;
            actionLivenessState.w = StateEvent.ActionValue.STAGE_PASS;
        } else if (iPoseDetect == -1025) {
            actionLivenessState.v = o.a(actionLivenessState.d);
            ActionLivenessState.this.w = StateEvent.ActionValue.STAGE_NOTPASS;
        } else if (iPoseDetect == -1029) {
            actionLivenessState.v = o.b(actionLivenessState.e);
            ActionLivenessState.this.w = StateEvent.ActionValue.STAGE_NOTPASS;
        } else if (iPoseDetect == -1030) {
            actionLivenessState.v = StringCode.FL_POSE_INCORRECT;
            actionLivenessState.w = StateEvent.ActionValue.STAGE_NOTPASS;
        } else if (iPoseDetect == -1031) {
            actionLivenessState.v = StringCode.FL_POSE_OPEN_EYE;
            actionLivenessState.w = StateEvent.ActionValue.STAGE_NOTPASS;
        } else if (iPoseDetect == -1032) {
            actionLivenessState.v = StringCode.FL_CLOSE_MOUTH;
            actionLivenessState.w = StateEvent.ActionValue.STAGE_NOTPASS;
        } else if (iPoseDetect == -1033) {
            actionLivenessState.v = StringCode.FL_ACT_SCREEN_SHAKING;
            actionLivenessState.w = StateEvent.ActionValue.STAGE_NOTPASS;
        } else if (iPoseDetect == 0) {
            actionLivenessState.w = StateEvent.ActionValue.STAGE_PASS;
        } else if (iPoseDetect == -5) {
            StringBuilder sb3 = new StringBuilder("Act failed ");
            sb3.append(iPoseDetect);
            YtLogger.w("ActionLivenessState", sb3.toString(), null);
            ActionLivenessState.this.u = StringCode.FL_ACT_SCREEN_SHAKING;
        } else if (iPoseDetect != -1 && iPoseDetect != 0) {
            StringBuilder sb4 = new StringBuilder("Act failed ");
            sb4.append(iPoseDetect);
            YtLogger.w("ActionLivenessState", sb4.toString(), null);
        }
        YtSDKStats ytSDKStats = YtSDKStats.getInstance();
        StringBuilder sb5 = new StringBuilder("pose state ");
        sb5.append(iPoseDetect);
        ytSDKStats.reportInfo(sb5.toString());
        if (YTPoseDetectJNIInterface.canReflect()) {
            CommonUtils.benchMarkBegin("make_pack_use_time_best_img");
            ActionLivenessState.this.p = getActReflectData();
            YTActRefImage yTActRefImage = ActionLivenessState.this.p.best;
            if (yTActRefImage != null && yTActRefImage.image.length != 0) {
                OperateInfoManager.getInstance().setPackUseTime(CommonUtils.benchMarkEnd("make_pack_use_time_best_img"));
            } else {
                YtSDKStats.getInstance().reportError(ErrorCode.YT_SDK_VERIFY_ERROR, "pose detect error");
                YtFSM.getInstance().sendFSMEvent(new com.tencent.youtu.sdkkitframework.liveness.b(jVar));
                reset();
            }
        }
        if (YTPoseDetectJNIInterface.isRecordingDone()) {
            int i2 = mPoseDetectProcessManager.b;
            int i3 = (i == 1 && (i2 == 5 || i2 == 6 || i2 == 7 || i2 == 8)) ? mPoseDetectProcessManager.d : mPoseDetectProcessManager.c;
            int i4 = (i == 1 && (i2 == 5 || i2 == 6 || i2 == 7 || i2 == 8)) ? mPoseDetectProcessManager.c : mPoseDetectProcessManager.d;
            YTPoseDetectJNIInterface.getOneActionFrame(i4, i3);
            ActionLivenessState actionLivenessState3 = ActionLivenessState.this;
            if (!actionLivenessState3.l) {
                reset();
                return;
            }
            try {
                if (actionLivenessState3.m != null) {
                    actionLivenessState3.m.a.stopEncoding();
                }
            } catch (Exception e) {
                StringBuilder sb6 = new StringBuilder("encode stop error! ");
                sb6.append(Log.getStackTraceString(e));
                YtLogger.d("ActionLivenessState", sb6.toString());
            }
            ActionLivenessState actionLivenessState4 = ActionLivenessState.this;
            p pVar = actionLivenessState4.m;
            if (pVar != null && (jSONArray = pVar.g) != null) {
                actionLivenessState4.stateData.put(CommonProperties.FRAMES, jSONArray.toString());
                YtFSM.getInstance().sendFSMEvent(new com.tencent.youtu.sdkkitframework.liveness.c(jVar, OperateInfoManager.getInstance().conservationVideoErrorData(ActionLivenessState.this.m.h, Integer.valueOf(ErrorCode.YT_SDK_ACTION_VIDEO_CONSERVATION_SUCCESS))));
                ActionLivenessState actionLivenessState5 = ActionLivenessState.this;
                actionLivenessState5.C = actionLivenessState5.m.f;
                YtFSM.getInstance().getStateByName(YtSDKKitCommon.StateNameHelper.classNameOfState(YtSDKKitCommon.StateNameHelper.StateClassName.NET_FETCH_STATE)).updateDataBy("control_config", ActionLivenessState.this.C);
            } else {
                ActionData actionData = YTPoseDetectJNIInterface.getActionData();
                if (!actionData.isSuccess) {
                    YtFSM.getInstance().sendFSMEvent(new d(jVar));
                    return;
                }
                ActionLivenessState.this.stateData.put(CommonProperties.FRAMES, actionData);
            }
            ActionLivenessState actionLivenessState6 = ActionLivenessState.this;
            if (YtFSM.getInstance().getWorkMode() == YtSDKKitFramework.YtSDKKitFrameworkWorkMode.YT_FW_ACTREFLECT_TYPE) {
                actionLivenessState6.stateData.put("act_reflect_data", actionLivenessState6.p);
                actionLivenessState6.k = YtSDKKitCommon.StateNameHelper.StateClassName.REFLECT_STATE;
            } else {
                YTImageData yTImageData = new YTImageData(YTPoseDetectJNIInterface.getBestImage(), i4, i3);
                yTImageData.imgData = yTImageData.bgr2JPEG(100);
                actionLivenessState6.stateData.put("best_frame", yTImageData);
                actionLivenessState6.k = YtSDKKitCommon.StateNameHelper.StateClassName.NET_LIVENESS_REQ_RESULT_STATE;
            }
        }
    }

    public static com.tencent.youtu.ytposedetect.a getBestImage(int i) {
        com.tencent.youtu.ytposedetect.a aVar = new com.tencent.youtu.ytposedetect.a();
        YTPoseDetectJNIInterface.getBestImage();
        if (i != 5 && i != 6 && i != 7 && i != 8) {
            com.tencent.youtu.ytposedetect.manager.a aVar2 = mPoseDetectProcessManager;
            int i2 = aVar2.c;
            int i3 = aVar2.d;
        } else {
            com.tencent.youtu.ytposedetect.manager.a aVar3 = mPoseDetectProcessManager;
            int i4 = aVar3.d;
            int i5 = aVar3.c;
        }
        return aVar;
    }
}
