package com.tencent.could.huiyansdk.api;

import android.content.Context;
import android.os.Message;
import android.text.TextUtils;
import android.util.SparseArray;
import com.tencent.could.huiyansdk.R;
import com.tencent.could.huiyansdk.api.j;
import com.tencent.could.huiyansdk.base.HuiYanBaseCallBack;
import com.tencent.could.huiyansdk.entity.AuthUiConfig;
import com.tencent.could.huiyansdk.entity.CompareResult;
import com.tencent.could.huiyansdk.entity.HuiYanSdkConfig;
import com.tencent.could.huiyansdk.enums.AuthState;
import com.tencent.could.huiyansdk.enums.HuiYanAuthEvent;
import com.tencent.could.huiyansdk.enums.HuiYanAuthTipsEvent;
import com.tencent.could.huiyansdk.enums.HuiYanLiveMode;
import com.tencent.could.huiyansdk.enums.PageColorStyle;
import com.tencent.could.huiyansdk.helper.b;
import com.tencent.could.huiyansdk.manager.b;
import com.tencent.could.huiyansdk.manager.e;
import com.tencent.could.huiyansdk.turing.f;
import com.tencent.could.huiyansdk.utils.CommonUtils;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class i implements HuiYanBaseCallBack {
    public final /* synthetic */ j a;

    public i(j jVar) {
        this.a = jVar;
    }

    @Override // com.tencent.could.huiyansdk.base.HuiYanBaseCallBack
    public void a() {
        b.C0259b.a.a(AuthState.ON_EXIT_BOT, (Object) null);
    }

    @Override // com.tencent.could.huiyansdk.base.HuiYanBaseCallBack
    public void b(String str) {
        e.a.a.a(2, "HuiYanSdkImp", "get compare result data.");
        b.C0259b.a.a(str);
    }

    @Override // com.tencent.could.huiyansdk.base.HuiYanBaseCallBack
    public void c() {
        b.C0259b.a.a(AuthState.ON_ENTRY_BOT, (Object) null);
    }

    @Override // com.tencent.could.huiyansdk.base.HuiYanBaseCallBack
    public void onFail(int i, String str) {
        CommonUtils.closeCurrentFragment();
        this.a.a(i, str);
        j jVar = this.a;
        StringBuilder sb = new StringBuilder("code: ");
        sb.append(i);
        sb.append(" msg: ");
        sb.append(str);
        String string = sb.toString();
        b bVar = jVar.g;
        if (bVar != null) {
            bVar.onBuriedPointCallBack("InitSDKStage", "HuiYanInitError", string);
        }
    }

    @Override // com.tencent.could.huiyansdk.base.HuiYanBaseCallBack
    public void onOperateTimeEvent(String str, int i, boolean z, String str2) {
        b bVar = this.a.g;
        if (bVar != null) {
            bVar.onOperateTimeEvent(str, i, z, str2);
        }
    }

    @Override // com.tencent.could.huiyansdk.base.HuiYanBaseCallBack
    public void updateOperateInfo(String str, int i, long j, String str2) {
        b bVar = this.a.g;
        if (bVar != null) {
            bVar.updateOperateInfo(str, i, j, str2);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.tencent.could.huiyansdk.base.HuiYanBaseCallBack
    public void a(HashMap<String, Object> map) {
        int identifier;
        PageColorStyle pageColorStyle;
        HuiYanAuthTipsEvent huiYanAuthTipsEvent;
        HuiYanAuthTipsEvent huiYanAuthTipsEvent2;
        com.tencent.could.huiyansdk.manager.b bVar = b.C0259b.a;
        Context context = CommonUtils.getContext();
        if (context == null) {
            e.a.a.a(2, "AuthStateManager", "context is null");
            return;
        }
        if (map.containsKey(StateEvent.Name.UI_EXTRA_TIPS)) {
            String str = (String) map.get(StateEvent.Name.UI_EXTRA_TIPS);
            if (TextUtils.isEmpty(str)) {
                HuiYanAuthTipsEvent huiYanAuthTipsEvent3 = HuiYanAuthTipsEvent.NONE;
                com.tencent.could.huiyansdk.callback.b bVar2 = bVar.c;
                if (bVar2 != null) {
                    ((com.tencent.could.huiyansdk.fragments.f) bVar2).a(context, -1, huiYanAuthTipsEvent3);
                }
            } else {
                int identifier2 = context.getResources().getIdentifier(str, "string", context.getPackageName());
                if (bVar.a(identifier2, bVar.g)) {
                    SparseArray<HuiYanAuthTipsEvent> sparseArray = bVar.m;
                    if (sparseArray == null || (huiYanAuthTipsEvent2 = sparseArray.get(identifier2)) == null) {
                        huiYanAuthTipsEvent2 = HuiYanAuthTipsEvent.NONE;
                    }
                    com.tencent.could.huiyansdk.callback.b bVar3 = bVar.c;
                    if (bVar3 != null) {
                        ((com.tencent.could.huiyansdk.fragments.f) bVar3).a(context, identifier2, huiYanAuthTipsEvent2);
                    }
                }
            }
        } else {
            HuiYanAuthTipsEvent huiYanAuthTipsEvent4 = HuiYanAuthTipsEvent.NONE;
            com.tencent.could.huiyansdk.callback.b bVar4 = bVar.c;
            if (bVar4 != null) {
                ((com.tencent.could.huiyansdk.fragments.f) bVar4).a(context, -1, huiYanAuthTipsEvent4);
            }
        }
        String str2 = (String) map.get(StateEvent.Name.UI_TIPS);
        com.tencent.could.huiyansdk.manager.e eVar = e.a.a;
        if (eVar.c != null && eVar.d != null) {
            Message messageObtainMessage = eVar.d.obtainMessage();
            messageObtainMessage.what = 0;
            messageObtainMessage.obj = str2;
            eVar.d.sendMessage(messageObtainMessage);
        }
        if (TextUtils.isEmpty(str2)) {
            identifier = -1;
        } else {
            identifier = context.getResources().getIdentifier(str2, "string", context.getPackageName());
            if (identifier == R.string.rst_failed) {
                String string = context.getString(R.string.txy_local_check_fail);
                if (map.containsKey(StateEvent.Name.ERROR_CODE)) {
                    Integer num = (Integer) map.get(StateEvent.Name.ERROR_CODE);
                    if (num.intValue() == 4194307) {
                        string = context.getString(R.string.txy_local_check_out_time);
                    }
                    StringBuilder sb = new StringBuilder();
                    sb.append(string);
                    sb.append("(code:");
                    sb.append(num);
                    sb.append(")");
                    string = sb.toString();
                }
                b bVar5 = j.a.a.g;
                if (bVar5 != null) {
                    bVar5.onBuriedPointCallBack("AuthCheckStage", "YouTuLocalCheckError", string);
                }
                CompareResult compareResult = new CompareResult();
                compareResult.setErrorCode(228);
                compareResult.setErrorMsg(string);
                bVar.a(AuthState.AUTH_FAIL, compareResult);
            } else if (!bVar.a(identifier, bVar.h)) {
                if (identifier != -1 && identifier != R.string.fl_no_face && identifier != R.string.msg_fsm_pause && !bVar.d) {
                    bVar.d = true;
                    f.a.a.b = true;
                    if (j.a.a.b().isOpenLongCheck()) {
                        bVar.a(AuthState.ON_ENTRY_BOT, (Object) null);
                    } else {
                        bVar.a(AuthState.ON_FIRST_FOUND_FACE, (Object) null);
                    }
                    e.a.a.a(2, "AuthStateManager", "found face!");
                }
            }
            identifier = -1;
        }
        if (identifier != -1) {
            if (bVar.j == identifier) {
                bVar.k = 0;
                return;
            }
            int i = bVar.k;
            if (i >= 3) {
                bVar.j = identifier;
                bVar.i = identifier;
                bVar.k = 0;
                if (identifier != -1) {
                    int color = bVar.p;
                    j jVar = j.a.a;
                    AuthUiConfig authUiConfig = jVar.c;
                    HuiYanSdkConfig huiYanSdkConfig = jVar.b;
                    if (huiYanSdkConfig == null) {
                        pageColorStyle = PageColorStyle.Light;
                    } else {
                        pageColorStyle = huiYanSdkConfig.getPageColorStyle();
                    }
                    if (pageColorStyle == PageColorStyle.Dark && authUiConfig != null && authUiConfig.getFeedBackTxtColor() == -1) {
                        color = context.getResources().getColor(R.color.txy_white);
                    }
                    if (identifier != -1 && bVar.a(identifier, bVar.e)) {
                        color = bVar.f235o;
                    }
                    String string2 = context.getResources().getString(identifier);
                    com.tencent.could.huiyansdk.callback.b bVar6 = bVar.c;
                    if (bVar6 != null) {
                        ((com.tencent.could.huiyansdk.fragments.f) bVar6).a(string2, color);
                    }
                    int color2 = context.getResources().getColor(R.color.txy_circle_color);
                    if (bVar.a(identifier, bVar.e)) {
                        bVar.a(bVar.q);
                    } else if (identifier != -1) {
                        if (bVar.a(identifier, bVar.f)) {
                            bVar.a(bVar.r);
                        } else {
                            com.tencent.could.huiyansdk.callback.b bVar7 = bVar.c;
                            if (bVar7 != null) {
                                ((com.tencent.could.huiyansdk.fragments.f) bVar7).b(color2);
                            }
                        }
                    }
                    SparseArray<HuiYanAuthTipsEvent> sparseArray2 = bVar.m;
                    if (sparseArray2 == null || (huiYanAuthTipsEvent = sparseArray2.get(identifier)) == null) {
                        huiYanAuthTipsEvent = HuiYanAuthTipsEvent.NONE;
                    }
                    if (huiYanAuthTipsEvent == null) {
                        j.a.a.a(HuiYanAuthTipsEvent.NONE, false);
                        return;
                    } else {
                        if (bVar.n != huiYanAuthTipsEvent) {
                            j.a.a.a(huiYanAuthTipsEvent, false);
                            bVar.n = huiYanAuthTipsEvent;
                            return;
                        }
                        return;
                    }
                }
                return;
            }
            if (bVar.i != identifier) {
                bVar.i = identifier;
                bVar.k = 0;
            } else {
                bVar.k = i + 1;
            }
        }
    }

    @Override // com.tencent.could.huiyansdk.base.HuiYanBaseCallBack
    public void b() {
        int[] iArrChangeActions;
        int iOrdinal;
        j jVar = this.a;
        HuiYanSdkConfig huiYanSdkConfig = jVar.b;
        if (huiYanSdkConfig != null) {
            try {
                b.a.a.a("change_point_num", huiYanSdkConfig.getChangePointNum());
                int i = 1;
                e.a.a.a(1, "HuiYanSdkImp", "update you tu config!");
                b.a.a.c = huiYanSdkConfig.isOpenFullLog();
                b.a.a.a("timeout_countdown_ms", huiYanSdkConfig.getAuthTimeOutMs());
                com.tencent.could.huiyansdk.helper.b bVar = b.a.a;
                try {
                    iOrdinal = huiYanSdkConfig.getPackageTest().ordinal();
                } catch (Exception unused) {
                }
                long j = (iOrdinal == 0 || iOrdinal == 1) ? 8L : 20L;
                bVar.a("action_frame_num", j);
                b.a.a.a("secondary_roll_threshold", huiYanSdkConfig.getBestImageRoll());
                b.a.a.a("secondary_yaw_threshold", huiYanSdkConfig.getBestImageYaw());
                b.a.a.a("secondary_pitch_threshold", huiYanSdkConfig.getBestImagePitch());
                b.a.a.a("continuous_angle_num_threshold", jVar.b.getBestImageContinuousFrameNum());
                b.a.a.b("need_angle_detect_reflection", huiYanSdkConfig.isOpenAngleDetect());
                b.a.a.a("bigface_ratio_threshold", huiYanSdkConfig.getBigFaceRatioThreshold());
                if (huiYanSdkConfig.isOpenAngleDetect()) {
                    b.a.a.b("correction_angle_action_type", "1,5");
                } else {
                    com.tencent.could.huiyansdk.helper.b bVar2 = b.a.a;
                    if (bVar2.a != null) {
                        String strA = bVar2.a();
                        if (bVar2.a.has(strA)) {
                            JSONObject jSONObject = bVar2.a.getJSONObject(strA);
                            jSONObject.remove("correction_angle_action_type");
                            bVar2.a.put(strA, jSONObject);
                        }
                    }
                }
                if (huiYanSdkConfig.isLandMode()) {
                    b.a.a.a("screen_orientation", 1L);
                    b.a.a.a("smallface_ratio_threshold", huiYanSdkConfig.getLandCloseRatio());
                } else {
                    b.a.a.a("screen_orientation", 0L);
                    b.a.a.a("smallface_ratio_threshold", huiYanSdkConfig.getPortraitCloseRatio());
                }
                if (huiYanSdkConfig.isOpenLongCheck()) {
                    b.a.a.b("need_face_quality", true);
                    b.a.a.b("need_local_face_best_image", true);
                    b.a.a.a("local_face_best_image_quality", huiYanSdkConfig.getLongCheckBestImageQuality());
                    if (huiYanSdkConfig.isLongCheckUseLocalCloseMouthThreshold()) {
                        b.a.a.b("need_local_close_mouth_threshold", true);
                    }
                    if (huiYanSdkConfig.isNeedCropBestImageMode()) {
                        b.a.a.a("quality_face_real_min_height_threshold", huiYanSdkConfig.getLongCheckFaceRealMinHeightThreshold());
                    } else {
                        b.a.a.a("quality_face_real_min_height_threshold", huiYanSdkConfig.getLongCheckFaceMinHeightThreshold());
                    }
                    b.a.a.a("continuous_quality_num_threshold", 10L);
                }
                if (huiYanSdkConfig.isUseBestFaceImage()) {
                    b.a.a.b("need_face_quality", true);
                    b.a.a.b("need_local_face_best_image", false);
                }
                if (huiYanSdkConfig.isOpenLongCheck() || huiYanSdkConfig.isUseBestFaceImage()) {
                    b.a.a.a("quality_face_max_height_threshold", huiYanSdkConfig.getLongCheckFaceMaxHeightThreshold());
                    b.a.a.a("quality_face_min_height_threshold", huiYanSdkConfig.getLongCheckFaceMinHeightThreshold());
                    b.a.a.a("quality_close_mouth_threshold", huiYanSdkConfig.getLongCheckCloseMouthThreshold());
                    b.a.a.a("quality_close_eye_right_threshold", huiYanSdkConfig.getLongCheckCloseEyeRightThreshold());
                    b.a.a.a("quality_close_eye_left_threshold", huiYanSdkConfig.getLongCheckCloseEyeLeftThreshold());
                }
                if (huiYanSdkConfig.isUseBackCamera()) {
                    b.a.a.a("rear_camera_tag", 1L);
                }
                b.a.a.a("need_best_original_size", huiYanSdkConfig.getLongCheckNeedBestOriginalSize());
                com.tencent.could.huiyansdk.helper.b bVar3 = b.a.a;
                String useCustomerModelPath = huiYanSdkConfig.getUseCustomerModelPath();
                if (TextUtils.isEmpty(useCustomerModelPath)) {
                    e.a.a.a(1, "YouTuSdkHelper", "no need load model!");
                } else {
                    bVar3.b("resource_online", true);
                    if (!useCustomerModelPath.endsWith("/")) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(useCustomerModelPath);
                        sb.append("/");
                        useCustomerModelPath = sb.toString();
                    }
                    bVar3.b("resource_download_path", useCustomerModelPath);
                }
                HuiYanLiveMode huiYanLiveMode = huiYanSdkConfig.getHuiYanLiveMode();
                if (huiYanLiveMode == HuiYanLiveMode.ACTION_REFLECT_MODE) {
                    b.a.a.b("need_encrypt", !huiYanSdkConfig.isCloseEncrypt());
                    if (!huiYanSdkConfig.isCloseEncrypt()) {
                        b.a.a.a("enhance_encrypt_method", huiYanSdkConfig.getEncryptMode().ordinal() != 1 ? 0 : 1);
                    }
                }
                b.a.a.b("relaxed_shelter_threshold", huiYanSdkConfig.isRelaxed());
                com.tencent.could.huiyansdk.helper.b bVar4 = b.a.a;
                int iOrdinal2 = jVar.b.getFaceOcclusionLevel().ordinal();
                if (iOrdinal2 == 1) {
                    i = 2;
                } else if (iOrdinal2 == 2) {
                    i = 3;
                } else if (iOrdinal2 == 3) {
                    i = 4;
                }
                bVar4.a("shelter_judge_level", i);
                b.a.a.b("need_pose_check_mouth_open", huiYanSdkConfig.isOtherActionCheckMouthOpen());
                if (huiYanLiveMode == HuiYanLiveMode.ACTION_MODE && (iArrChangeActions = CommonUtils.changeActions(huiYanSdkConfig.getActions())) != null) {
                    b.a.a.a("action_default_seq", iArrChangeActions);
                }
            } catch (Exception unused2) {
                e.a.a.a(2, "HuiYanSdkImp", "update you tu config error!");
            }
        }
        b bVar5 = this.a.g;
        if (bVar5 != null) {
            bVar5.onOperateTimeEvent("StartYTAuthUseTime", 2, false, "");
        }
    }

    @Override // com.tencent.could.huiyansdk.base.HuiYanBaseCallBack
    public void a(int i, boolean z, boolean z2) {
        HuiYanAuthEvent huiYanAuthEvent;
        j jVar = this.a;
        switch (i) {
            case 1:
                huiYanAuthEvent = !z ? HuiYanAuthEvent.BLINK_CHECK : HuiYanAuthEvent.BLINK_CHECK_DONE;
                break;
            case 2:
                huiYanAuthEvent = !z ? HuiYanAuthEvent.OPEN_MOUTH_CHECK : HuiYanAuthEvent.OPEN_MOUTH_CHECK_DONE;
                break;
            case 3:
                huiYanAuthEvent = !z ? HuiYanAuthEvent.NOD_HEAD_CHECK : HuiYanAuthEvent.NOD_HEAD_CHECK_DONE;
                break;
            case 4:
                huiYanAuthEvent = !z ? HuiYanAuthEvent.SHAKE_HEAD_CHECK : HuiYanAuthEvent.SHAKE_HEAD_CHECK_DONE;
                break;
            case 5:
                huiYanAuthEvent = !z ? HuiYanAuthEvent.SILENCE_CHECK : HuiYanAuthEvent.SILENCE_CHECK_DONE;
                break;
            case 6:
                huiYanAuthEvent = HuiYanAuthEvent.ALL_ACTION_DONE;
                break;
            default:
                huiYanAuthEvent = HuiYanAuthEvent.NONE;
                break;
        }
        jVar.a(huiYanAuthEvent, z2);
        if (z) {
            return;
        }
        com.tencent.could.huiyansdk.manager.b bVar = b.C0259b.a;
        if (bVar.d) {
            bVar.a(AuthState.ON_ENTRY_OTHER_ACTION, (Object) null);
        }
    }

    @Override // com.tencent.could.huiyansdk.base.HuiYanBaseCallBack
    public void a(String str) {
        j jVar = this.a;
        if (jVar.e) {
            e.a.a.a(2, "HuiYanSdkImp", "ConfigDataSuccess but isCurrentFinish is ture!");
            return;
        }
        f fVar = jVar.f;
        if (fVar != null) {
            fVar.onSelectSuccess(str);
        }
    }
}
