package br.com.xpinc.plugin.huiyan;

import android.app.Activity;
import android.content.Context;
import com.adobe.marketing.mobile.internal.configuration.ConfigurationDownloader;
import com.tencent.could.aicamare.enums.CameraZoom;
import com.tencent.could.huiyansdk.entity.AuthUiConfig;
import com.tencent.could.huiyansdk.entity.HuiYanOsAuthResult;
import com.tencent.could.huiyansdk.entity.LanguageStyle;
import com.tencent.could.huiyansdk.enums.FaceAngleValidation;
import com.tencent.could.huiyansdk.enums.VideoSize;
import com.tencent.could.huiyansdk.overseas.HuiYanOsApi;
import com.tencent.could.huiyansdk.overseas.HuiYanOsAuthCallBack;
import com.tencent.could.huiyansdk.overseas.HuiYanOsConfig;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.HashMap;

/* JADX INFO: loaded from: classes8.dex */
public class HuiyanPlugin implements FlutterPlugin, MethodChannel.MethodCallHandler, ActivityAware {
    private static int ColorUtilsCompanion = 0;
    private static int ToggleMessageCompanion = 1;
    private Context ColorUtils;
    private MethodChannel FlutterError;
    private FlutterPlugin.FlutterAssets IsEnabledMessage;
    private Activity IsEnabledMessageCompanion;

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        int i = 2 % 2;
        MethodChannel methodChannel = new MethodChannel(flutterPluginBinding.getBinaryMessenger(), "huiyan");
        this.FlutterError = methodChannel;
        methodChannel.setMethodCallHandler(this);
        this.ColorUtils = flutterPluginBinding.getApplicationContext();
        this.IsEnabledMessage = flutterPluginBinding.getFlutterAssets();
        int i2 = ColorUtilsCompanion + 51;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public void onMethodCall(MethodCall methodCall, final MethodChannel.Result result) throws Throwable {
        int i = 2 % 2;
        Object obj = null;
        if (!methodCall.method.equals("start")) {
            if (!methodCall.method.equals("release")) {
                result.notImplemented();
                return;
            }
            int i2 = ToggleMessageCompanion + 51;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                HuiYanOsApi.release();
                result.success(null);
                return;
            } else {
                HuiYanOsApi.release();
                result.success(null);
                int i3 = 30 / 0;
                return;
            }
        }
        String str = (String) methodCall.argument("token");
        HashMap map = (HashMap) methodCall.argument(ConfigurationDownloader.CONFIG_CACHE_NAME);
        HuiYanOsConfig huiYanOsConfig = new HuiYanOsConfig();
        huiYanOsConfig.authUiConfig = new AuthUiConfig();
        if (map.containsKey("auth_license")) {
            huiYanOsConfig.setAuthLicense(this.IsEnabledMessage.getAssetFilePathBySubpath((String) map.get("auth_license")));
        }
        if (map.containsKey("auth_timeout_ms")) {
            int i4 = ColorUtilsCompanion + 89;
            ToggleMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                huiYanOsConfig.setAuthTimeOutMs(((Integer) map.get("auth_timeout_ms")).intValue());
                int i5 = 24 / 0;
            } else {
                huiYanOsConfig.setAuthTimeOutMs(((Integer) map.get("auth_timeout_ms")).intValue());
            }
        }
        if (map.containsKey("show_guide_page")) {
            huiYanOsConfig.setShowGuidePage(((Boolean) map.get("show_guide_page")).booleanValue());
        }
        if (map.containsKey("language")) {
            int iIntValue = ((Integer) map.get("language")).intValue();
            if (iIntValue > 4) {
                iIntValue = 0;
            }
            huiYanOsConfig.setLanguageStyle(LanguageStyle.values()[iIntValue]);
        }
        if (map.containsKey("video_size")) {
            int i6 = ColorUtilsCompanion + 23;
            ToggleMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            huiYanOsConfig.authUiConfig.setVideoSize(VideoSize.values()[((Integer) map.get("video_size")).intValue()]);
        }
        if (map.containsKey("is_use_back_camera")) {
            huiYanOsConfig.setUseBackCamera(((Boolean) map.get("is_use_back_camera")).booleanValue());
        }
        if (map.containsKey("is_open_log")) {
            huiYanOsConfig.setOpenLog(((Boolean) map.get("is_open_log")).booleanValue());
        }
        if (map.containsKey("is_show_count_down")) {
            int i8 = ColorUtilsCompanion + 85;
            ToggleMessageCompanion = i8 % 128;
            if (i8 % 2 == 0) {
                huiYanOsConfig.authUiConfig.setShowCountdown(((Boolean) map.get("is_show_count_down")).booleanValue());
                throw null;
            }
            huiYanOsConfig.authUiConfig.setShowCountdown(((Boolean) map.get("is_show_count_down")).booleanValue());
        }
        if (map.containsKey("is_show_error_dialog")) {
            int i9 = ToggleMessageCompanion + 25;
            ColorUtilsCompanion = i9 % 128;
            if (i9 % 2 != 0) {
                huiYanOsConfig.authUiConfig.setShowErrorDialog(((Boolean) map.get("is_show_error_dialog")).booleanValue());
                obj.hashCode();
                throw null;
            }
            huiYanOsConfig.authUiConfig.setShowErrorDialog(((Boolean) map.get("is_show_error_dialog")).booleanValue());
        }
        if (map.containsKey("auth_layout_res_id")) {
            huiYanOsConfig.authUiConfig.setAuthLayoutResId(((Integer) map.get("auth_layout_res_id")).intValue());
        }
        if (map.containsKey("land_auth_layout_res_id")) {
            int i10 = ColorUtilsCompanion + 25;
            ToggleMessageCompanion = i10 % 128;
            if (i10 % 2 == 0) {
                huiYanOsConfig.authUiConfig.setLandAuthLayoutResId(((Integer) map.get("land_auth_layout_res_id")).intValue());
                int i11 = 71 / 0;
            } else {
                huiYanOsConfig.authUiConfig.setLandAuthLayoutResId(((Integer) map.get("land_auth_layout_res_id")).intValue());
            }
        }
        if (map.containsKey("auth_with_long_check_720_layout_res_id")) {
            huiYanOsConfig.authUiConfig.setAuthWithLongCheck720LayoutResId(((Integer) map.get("auth_with_long_check_720_layout_res_id")).intValue());
        }
        if (map.containsKey("feed_back_error_color")) {
            int i12 = ToggleMessageCompanion + 17;
            ColorUtilsCompanion = i12 % 128;
            if (i12 % 2 != 0) {
                huiYanOsConfig.authUiConfig.setFeedBackErrorColor(((Integer) map.get("feed_back_error_color")).intValue());
                throw null;
            }
            huiYanOsConfig.authUiConfig.setFeedBackErrorColor(((Integer) map.get("feed_back_error_color")).intValue());
        }
        if (map.containsKey("feed_back_extra_tip_color")) {
            huiYanOsConfig.authUiConfig.setFeedBackExtraTipColor(((Integer) map.get("feed_back_extra_tip_color")).intValue());
        }
        if (map.containsKey("feed_back_txt_color")) {
            huiYanOsConfig.authUiConfig.setFeedBackTxtColor(((Integer) map.get("feed_back_txt_color")).intValue());
        }
        if (map.containsKey("auth_circle_error_color")) {
            huiYanOsConfig.authUiConfig.setAuthCircleErrorColor(((Integer) map.get("auth_circle_error_color")).intValue());
        }
        if (map.containsKey("auth_circle_correct_color")) {
            huiYanOsConfig.authUiConfig.setAuthCircleCorrectColor(((Integer) map.get("auth_circle_correct_color")).intValue());
        }
        if (map.containsKey("auth_layout_bg_color")) {
            huiYanOsConfig.authUiConfig.setAuthLayoutBgColor(((Integer) map.get("auth_layout_bg_color")).intValue());
        }
        if (map.containsKey("loading_stage_bg_color")) {
            huiYanOsConfig.authUiConfig.setLoadingStageBgColor(((Integer) map.get("loading_stage_bg_color")).intValue());
        }
        if (map.containsKey("main_activity_theme_id")) {
            huiYanOsConfig.authUiConfig.setMainActivityThemeId(((Integer) map.get("main_activity_theme_id")).intValue());
        }
        if (map.containsKey("status_bar_color")) {
            int i13 = ToggleMessageCompanion + 37;
            ColorUtilsCompanion = i13 % 128;
            if (i13 % 2 != 0) {
                huiYanOsConfig.authUiConfig.setStatusBarColor(((Integer) map.get("status_bar_color")).intValue());
                obj.hashCode();
                throw null;
            }
            huiYanOsConfig.authUiConfig.setStatusBarColor(((Integer) map.get("status_bar_color")).intValue());
        }
        if (map.containsKey("is_transparent_status_bar")) {
            huiYanOsConfig.authUiConfig.setTransparentStatusBar(((Boolean) map.get("is_transparent_status_bar")).booleanValue());
            int i14 = ToggleMessageCompanion + 79;
            ColorUtilsCompanion = i14 % 128;
            int i15 = i14 % 2;
        }
        if (map.containsKey("transparent_status_bar_move_height")) {
            huiYanOsConfig.authUiConfig.setTransparentStatusBarMoveHeight(((Integer) map.get("transparent_status_bar_move_height")).intValue());
        }
        if (map.containsKey("use_deep_color_status_bar_icon")) {
            huiYanOsConfig.authUiConfig.setUseDeepColorStatusBarIcon(((Boolean) map.get("use_deep_color_status_bar_icon")).booleanValue());
        }
        if (map.containsKey("is_hide_front_circle_view_on_start")) {
            huiYanOsConfig.authUiConfig.setHideFrontCircleViewOnStart(((Boolean) map.get("is_hide_front_circle_view_on_start")).booleanValue());
        }
        if (map.containsKey("is_hide_front_circle_view_on_check")) {
            huiYanOsConfig.authUiConfig.setHideFrontCircleViewOnCheck(((Boolean) map.get("is_hide_front_circle_view_on_check")).booleanValue());
        }
        if (map.containsKey("is_hide_front_circle_view_on_reflect")) {
            huiYanOsConfig.authUiConfig.setHideFrontCircleViewOnReflect(((Boolean) map.get("is_hide_front_circle_view_on_reflect")).booleanValue());
        }
        if (map.containsKey("is_hide_avatar_guide_frame")) {
            int i16 = ColorUtilsCompanion + 7;
            ToggleMessageCompanion = i16 % 128;
            if (i16 % 2 == 0) {
                huiYanOsConfig.authUiConfig.setHideAvatarGuideFrame(((Boolean) map.get("is_hide_avatar_guide_frame")).booleanValue());
                int i17 = 20 / 0;
            } else {
                huiYanOsConfig.authUiConfig.setHideAvatarGuideFrame(((Boolean) map.get("is_hide_avatar_guide_frame")).booleanValue());
            }
        }
        if (map.containsKey("loading_text_color")) {
            huiYanOsConfig.authUiConfig.setLoadingStageTipsColor(((Integer) map.get("loading_text_color")).intValue());
        }
        if (map.containsKey("zoom_type")) {
            huiYanOsConfig.setZoomLevel(CameraZoom.values()[((Integer) map.get("zoom_type")).intValue()]);
        }
        if (map.containsKey("big_face_ratio_threshold")) {
            huiYanOsConfig.setBigFaceRatioThreshold((float) ((Double) map.get("big_face_ratio_threshold")).doubleValue());
        }
        if (map.containsKey("small_face_ratio_threshold")) {
            huiYanOsConfig.setSmallFaceRatioThreshold((float) ((Double) map.get("small_face_ratio_threshold")).doubleValue());
        }
        if (map.containsKey("language_code")) {
            huiYanOsConfig.setLanguageCode((String) map.get("language_code"));
        }
        if (map.containsKey("is_open_bot_check")) {
            huiYanOsConfig.setOpenBOTCheck(((Boolean) map.get("is_open_bot_check")).booleanValue());
        }
        if (map.containsKey("show_privacy_policy_dialog")) {
            huiYanOsConfig.setShowPrivacyPolicyDialog(((Boolean) map.get("show_privacy_policy_dialog")).booleanValue());
        }
        if (map.containsKey("long_check_timeout_ms")) {
            huiYanOsConfig.setLongCheckTimeOutMs(((Integer) map.get("long_check_timeout_ms")).intValue());
        }
        if (map.containsKey("disableSystemRecordScreen")) {
            huiYanOsConfig.setDisableSystemRecordScreen(((Boolean) map.get("disableSystemRecordScreen")).booleanValue());
        }
        if (map.containsKey("isOtherActionCheckMouthOpen")) {
            huiYanOsConfig.setOtherActionCheckMouthOpen(((Boolean) map.get("isOtherActionCheckMouthOpen")).booleanValue());
        }
        if (map.containsKey("cancelTxtColor")) {
            huiYanOsConfig.authUiConfig.setCancelTxtColor(((Integer) map.get("cancelTxtColor")).intValue());
        }
        if (map.containsKey("countDownTxtColor")) {
            huiYanOsConfig.authUiConfig.setCountDownTxtColor(((Integer) map.get("countDownTxtColor")).intValue());
        }
        if (map.containsKey("faceAngleValidation")) {
            huiYanOsConfig.setFaceAngleValidation(FaceAngleValidation.values()[((Integer) map.get("faceAngleValidation")).intValue()]);
        }
        if (map.containsKey("openCheckRiskMode")) {
            huiYanOsConfig.setOpenCheckRiskMode(((Boolean) map.get("openCheckRiskMode")).booleanValue());
        }
        if (map.containsKey("riskLicense")) {
            huiYanOsConfig.setRiskLicense(this.IsEnabledMessage.getAssetFilePathBySubpath((String) map.get("riskLicense")));
        }
        HuiYanOsApi.init(this.ColorUtils);
        Activity activity = this.IsEnabledMessageCompanion;
        if (activity != null && (activity instanceof Activity)) {
            huiYanOsConfig.setStartActivityContext(activity);
        }
        HuiYanOsApi.startHuiYanAuth(str, huiYanOsConfig, new HuiYanOsAuthCallBack() { // from class: br.com.xpinc.plugin.huiyan.HuiyanPlugin.1
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // com.tencent.could.huiyansdk.overseas.HuiYanOsAuthCallBack
            public void onSuccess(HuiYanOsAuthResult huiYanOsAuthResult) {
                int i18 = 2 % 2;
                int i19 = FlutterError + 3;
                ColorUtilsCompanion = i19 % 128;
                int i20 = i19 % 2;
                result.success(huiYanOsAuthResult.token);
                int i21 = ColorUtilsCompanion + 97;
                FlutterError = i21 % 128;
                int i22 = i21 % 2;
            }

            @Override // com.tencent.could.huiyansdk.overseas.HuiYanOsAuthCallBack
            public void onFail(int i18, String str2, String str3) {
                int i19 = 2 % 2;
                int i20 = FlutterError + 73;
                ColorUtilsCompanion = i20 % 128;
                if (i20 % 2 == 0) {
                    result.error(String.valueOf(i18), str2, str3);
                } else {
                    result.error(String.valueOf(i18), str2, str3);
                    throw null;
                }
            }
        });
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 111;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.FlutterError.setMethodCallHandler(null);
        this.ColorUtils = null;
        this.IsEnabledMessage = null;
        int i4 = ToggleMessageCompanion + 67;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onAttachedToActivity(ActivityPluginBinding activityPluginBinding) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 23;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessageCompanion = activityPluginBinding.getActivity();
        int i4 = ToggleMessageCompanion + 49;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onReattachedToActivityForConfigChanges(ActivityPluginBinding activityPluginBinding) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 45;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessageCompanion = activityPluginBinding.getActivity();
        int i4 = ToggleMessageCompanion + 33;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivityForConfigChanges() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 55;
        int i3 = i2 % 128;
        ToggleMessageCompanion = i3;
        int i4 = i2 % 2;
        this.IsEnabledMessageCompanion = null;
        int i5 = i3 + 107;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivity() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 61;
        int i3 = i2 % 128;
        ToggleMessageCompanion = i3;
        int i4 = i2 % 2;
        this.IsEnabledMessageCompanion = null;
        int i5 = i3 + 39;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }
}
