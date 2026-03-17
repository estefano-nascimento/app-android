package br.com.xpinc.plugin.facetec;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Base64;
import br.com.xpinc.plugin.facetec.models.theme.FacetecTheme;
import br.com.xpinc.plugin.facetec.models.theme.FacetecThemeHelper;
import com.dynatrace.android.agent.Global;
import com.facetec.sdk.FaceTecAuditTrailType;
import com.facetec.sdk.FaceTecCustomization;
import com.facetec.sdk.FaceTecFaceScanProcessor;
import com.facetec.sdk.FaceTecFaceScanResultCallback;
import com.facetec.sdk.FaceTecSDK;
import com.facetec.sdk.FaceTecSessionActivity;
import com.facetec.sdk.FaceTecSessionResult;
import com.facetec.sdk.FaceTecSessionStatus;
import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.Moshi;
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.reactivex.internal.operators.flowable.FlowableSamplePublisher;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\rJ\u001f\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u001f\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\fJ\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0016\u0010\u0005J\u000f\u0010\u0017\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0017\u0010\u0005J\u0017\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0018\u0010\u0015J\u001f\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0019\u0010\fJ\u0017\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001a\u0010\u0012J-\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u001b2\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u001d\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u001cH\u0002¢\u0006\u0004\b\u000f\u0010\u001fJ\u001f\u0010 \u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b \u0010\fJ\u001f\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\fJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\u0005R\u0016\u0010\u000e\u001a\u00020!8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000f\u0010\"R\u0016\u0010\u000f\u001a\u00020\u001b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000e\u0010#R\u0016\u0010\u000b\u001a\u00020$8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000b\u0010%R\u0016\u0010'\u001a\u00020&8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b'\u0010("}, d2 = {"Lbr/com/xpinc/plugin/facetec/FacetecPlugin;", "Lio/flutter/embedding/engine/plugins/FlutterPlugin;", "Lio/flutter/plugin/common/MethodChannel$MethodCallHandler;", "Lio/flutter/embedding/engine/plugins/activity/ActivityAware;", "<init>", "()V", "Lio/flutter/plugin/common/MethodCall;", "p0", "Lio/flutter/plugin/common/MethodChannel$Result;", "p1", "", "ColorUtilsCompanion", "(Lio/flutter/plugin/common/MethodCall;Lio/flutter/plugin/common/MethodChannel$Result;)V", "(Lio/flutter/plugin/common/MethodChannel$Result;)V", "IsEnabledMessage", "ColorUtils", "Lio/flutter/embedding/engine/plugins/activity/ActivityPluginBinding;", "onAttachedToActivity", "(Lio/flutter/embedding/engine/plugins/activity/ActivityPluginBinding;)V", "Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;", "onAttachedToEngine", "(Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;)V", "onDetachedFromActivity", "onDetachedFromActivityForConfigChanges", "onDetachedFromEngine", "onMethodCall", "onReattachedToActivityForConfigChanges", "Lio/flutter/plugin/common/MethodChannel;", "", "", "", "(Lio/flutter/plugin/common/MethodChannel;Ljava/util/Map;)V", "FlutterError", "Landroid/app/Activity;", "Landroid/app/Activity;", "Lio/flutter/plugin/common/MethodChannel;", "Landroid/content/Context;", "Landroid/content/Context;", "Lcom/squareup/moshi/Moshi;", "IsEnabledMessageCompanion", "Lcom/squareup/moshi/Moshi;"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class FacetecPlugin implements FlutterPlugin, MethodChannel.MethodCallHandler, ActivityAware {
    private static int FlutterError = 0;
    private static int ToggleMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private Activity IsEnabledMessage;
    private Context ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private MethodChannel ColorUtils;
    private Moshi IsEnabledMessageCompanion;

    public static /* synthetic */ Object FlutterError(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~i2;
        int i8 = ~(i7 | i3);
        int i9 = ~i3;
        int i10 = ~((~i5) | i9);
        int i11 = ~(i9 | i2);
        int i12 = i10 | i11;
        int i13 = (~(i5 | i7)) | i11 | i8;
        int i14 = i3 + i2 + i + ((-168536539) * i6) + (1787681333 * i4);
        int i15 = i14 * i14;
        int i16 = ((-1349843359) * i3) + 1460535296 + ((-923239215) * i2) + ((-1716058528) * i8) + (i12 * (-1289454384)) + ((-1289454384) * i13) + (366215168 * i) + (1604583424 * i6) + (216268800 * i4) + (1778253824 * i15);
        int i17 = (i3 * (-925914073)) + 175428941 + (i2 * (-925912777)) + (i8 * (-864)) + (i12 * 432) + (i13 * 432) + (i * (-925913209)) + (i6 * 1252505731) + (i4 * 30625011) + (i15 * (-2030960640));
        int i18 = i16 + (i17 * i17 * 899809280);
        if (i18 == 1) {
            return FlutterError(objArr);
        }
        if (i18 == 2) {
            return IsEnabledMessageCompanion(objArr);
        }
        if (i18 != 3) {
            return ColorUtils(objArr);
        }
        MethodChannel methodChannel = (MethodChannel) objArr[0];
        Map map = (Map) objArr[1];
        int i19 = 2 % 2;
        int i20 = ToggleMessageCompanion + 111;
        FlutterError = i20 % 128;
        int i21 = i20 % 2;
        ColorUtils(methodChannel, (Map<String, ? extends Object>) map);
        int i22 = ToggleMessageCompanion + 13;
        FlutterError = i22 % 128;
        int i23 = i22 % 2;
        return null;
    }

    public static final /* synthetic */ MethodChannel ColorUtils(FacetecPlugin facetecPlugin) {
        int i = 2 % 2;
        int i2 = FlutterError + 79;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        MethodChannel methodChannel = facetecPlugin.ColorUtils;
        if (i3 == 0) {
            int i4 = 24 / 0;
        }
        return methodChannel;
    }

    public static final /* synthetic */ Moshi IsEnabledMessageCompanion(FacetecPlugin facetecPlugin) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 35;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        Moshi moshi = facetecPlugin.IsEnabledMessageCompanion;
        if (i4 != 0) {
            throw null;
        }
        int i5 = i2 + 15;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return moshi;
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        MethodChannel methodChannel = new MethodChannel(p0.getBinaryMessenger(), "facetec");
        this.ColorUtils = methodChannel;
        methodChannel.setMethodCallHandler(this);
        Context applicationContext = p0.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "");
        this.ColorUtilsCompanion = applicationContext;
        Moshi moshiBuild = new Moshi.Builder().add((JsonAdapter.Factory) new KotlinJsonAdapterFactory()).build();
        Intrinsics.checkNotNullExpressionValue(moshiBuild, "");
        this.IsEnabledMessageCompanion = moshiBuild;
        int i2 = ToggleMessageCompanion + 7;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public final void onMethodCall(MethodCall p0, MethodChannel.Result p1) throws Throwable {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        try {
            String str = p0.method;
            if (str != null) {
                switch (str.hashCode()) {
                    case -1311978863:
                        if (str.equals("setCustomization")) {
                            IsEnabledMessage(p0, p1);
                            return;
                        }
                        break;
                    case -1087348281:
                        if (str.equals("setAuditTrailType")) {
                            int iColorUtilsCompanion = FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion();
                            FlutterError(FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), 949174390, -949174388, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), new Object[]{p0, p1}, iColorUtilsCompanion, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion());
                            int i2 = FlutterError + 85;
                            ToggleMessageCompanion = i2 % 128;
                            if (i2 % 2 == 0) {
                                throw null;
                            }
                            return;
                        }
                        break;
                    case -830341583:
                        if (str.equals("initializeInProductionMode")) {
                            ColorUtils(p0, p1);
                            return;
                        }
                        break;
                    case 353636328:
                        if (str.equals("createAndLaunchSession")) {
                            ColorUtilsCompanion(p0, p1);
                            int i3 = FlutterError + 91;
                            ToggleMessageCompanion = i3 % 128;
                            int i4 = i3 % 2;
                            return;
                        }
                        break;
                    case 803533544:
                        if (str.equals("getStatus")) {
                            ColorUtilsCompanion(p1);
                            return;
                        }
                        break;
                    case 1388468386:
                        if (str.equals("getVersion")) {
                            IsEnabledMessage(p1);
                            return;
                        }
                        break;
                }
            }
            p1.notImplemented();
        } catch (Exception e) {
            String message = e.getMessage();
            StringBuilder sb = new StringBuilder("-- FACETEC ANDROID SDK EXCEPTION: ");
            sb.append(message);
            System.out.println((Object) sb.toString());
        }
    }

    private static void IsEnabledMessage(MethodChannel.Result result) {
        int i = 2 % 2;
        int i2 = FlutterError + 31;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        result.success(FaceTecSDK.version());
        if (i3 == 0) {
            int i4 = 9 / 0;
        }
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        MethodChannel.Result result = (MethodChannel.Result) objArr[0];
        boolean zBooleanValue = ((Boolean) objArr[1]).booleanValue();
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 37;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(result, "");
        result.success(Boolean.valueOf(zBooleanValue));
        int i4 = ToggleMessageCompanion + 117;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 25 / 0;
        }
        return null;
    }

    private final void ColorUtils(MethodCall p0, final MethodChannel.Result p1) throws Throwable {
        int i = 2 % 2;
        String str = (String) p0.argument("deviceKeyIdentifier");
        String str2 = (String) p0.argument("faceScanEncryptionKey");
        String str3 = (String) p0.argument("productionKeyText");
        FaceTecSDK.InitializeCallback initializeCallback = new FaceTecSDK.InitializeCallback() { // from class: br.com.xpinc.plugin.facetec.FacetecPlugin$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // com.facetec.sdk.FaceTecSDK.InitializeCallback
            public final void onCompletion(boolean z) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 77;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                FacetecPlugin.FlutterError(p1, z);
                if (i4 != 0) {
                    throw null;
                }
            }
        };
        Context context = this.ColorUtilsCompanion;
        if (context == null) {
            int i2 = ToggleMessageCompanion + 117;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = FlutterError + 111;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            context = null;
        }
        FaceTecSDK.initializeInProductionMode(context, String.valueOf(str3), String.valueOf(str), String.valueOf(str2), initializeCallback);
    }

    private final void IsEnabledMessage(MethodCall p0, MethodChannel.Result p1) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 119;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = (String) p0.argument("interfaceCustomization");
        Moshi moshi = this.IsEnabledMessageCompanion;
        FaceTecCustomization faceTecCustomizationIsEnabledMessage = null;
        Context context = null;
        if (moshi == null) {
            int i4 = ToggleMessageCompanion + 91;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            moshi = null;
        }
        FacetecTheme facetecTheme = (FacetecTheme) moshi.adapter(FacetecTheme.class).fromJson(String.valueOf(str));
        if (facetecTheme != null) {
            new FacetecThemeHelper();
            Context context2 = this.ColorUtilsCompanion;
            if (context2 == null) {
                int i6 = ToggleMessageCompanion + 27;
                FlutterError = i6 % 128;
                if (i6 % 2 != 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    faceTecCustomizationIsEnabledMessage.hashCode();
                    throw null;
                }
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                context = context2;
            }
            faceTecCustomizationIsEnabledMessage = FacetecThemeHelper.IsEnabledMessage(context, facetecTheme);
        }
        FaceTecSDK.setCustomization(faceTecCustomizationIsEnabledMessage);
        ColorUtilsCompanion();
        p1.success(Boolean.TRUE);
    }

    private static void ColorUtilsCompanion() {
        int i = 2 % 2;
        HashMap map = new HashMap();
        map.put(Integer.valueOf(com.facetec.sdk.R.string.FaceTec_accessibility_cancel_button), "Cancelar");
        map.put(Integer.valueOf(com.facetec.sdk.R.string.FaceTec_accessibility_torch_button), "Alternar a iluminação do aplicativo");
        map.put(Integer.valueOf(com.facetec.sdk.R.string.FaceTec_accessibility_tap_guidance), "Toque duas vezes em qualquer lugar na tela para receber dicas sobre a posição do seu rosto.");
        map.put(Integer.valueOf(com.facetec.sdk.R.string.FaceTec_accessibility_feedback_move_phone_away), "Seu rosto está muito próximo");
        map.put(Integer.valueOf(com.facetec.sdk.R.string.FaceTec_accessibility_feedback_move_phone_closer), "Enquadre seu rosto no círculo");
        map.put(Integer.valueOf(com.facetec.sdk.R.string.FaceTec_accessibility_feedback_face_too_far_left), "Seu rosto está muito à esquerda");
        map.put(Integer.valueOf(com.facetec.sdk.R.string.FaceTec_accessibility_feedback_face_too_far_right), "Seu rosto está muito à direita");
        map.put(Integer.valueOf(com.facetec.sdk.R.string.FaceTec_accessibility_feedback_face_too_low), "Levante um pouco a cabeça");
        map.put(Integer.valueOf(com.facetec.sdk.R.string.FaceTec_accessibility_feedback_face_too_high), "Abaixe um pouco a cabeça");
        map.put(Integer.valueOf(com.facetec.sdk.R.string.FaceTec_accessibility_feedback_face_rotated_too_far_left), "Seu rosto está muito virado para a esquerda");
        map.put(Integer.valueOf(com.facetec.sdk.R.string.FaceTec_accessibility_feedback_face_rotated_too_far_right), "Seu rosto está muito virado para a direita");
        map.put(Integer.valueOf(com.facetec.sdk.R.string.FaceTec_accessibility_feedback_face_pointing_too_far_left), "Seu rosto está apontando muito para a esquerda");
        map.put(Integer.valueOf(com.facetec.sdk.R.string.FaceTec_accessibility_feedback_face_pointing_too_far_right), "Seu rosto está apontando muito para a direita");
        map.put(Integer.valueOf(com.facetec.sdk.R.string.FaceTec_accessibility_feedback_face_not_on_camera), "Seu rosto está fora da câmera");
        map.put(Integer.valueOf(com.facetec.sdk.R.string.FaceTec_accessibility_feedback_hold_device_to_eye_level), "Segure o dispositivo na altura dos seus olhos");
        map.put(Integer.valueOf(com.facetec.sdk.R.string.FaceTec_action_ok), "OK");
        map.put(Integer.valueOf(com.facetec.sdk.R.string.FaceTec_action_im_ready), "Confirmar identidade");
        map.put(Integer.valueOf(com.facetec.sdk.R.string.FaceTec_action_try_again), "TIRAR OUTRA SELFIE");
        map.put(Integer.valueOf(com.facetec.sdk.R.string.FaceTec_action_continue), "CONTINUAR");
        map.put(Integer.valueOf(com.facetec.sdk.R.string.FaceTec_action_take_photo), "TIRAR FOTO");
        map.put(Integer.valueOf(com.facetec.sdk.R.string.FaceTec_action_retake_photo), "REFAZER");
        map.put(Integer.valueOf(com.facetec.sdk.R.string.FaceTec_action_accept_photo), "ACEITAR");
        map.put(Integer.valueOf(com.facetec.sdk.R.string.FaceTec_action_confirm), "Confirmar identidade");
        map.put(Integer.valueOf(com.facetec.sdk.R.string.FaceTec_action_scan_nfc), Global.HYPHEN);
        map.put(Integer.valueOf(com.facetec.sdk.R.string.FaceTec_action_skip_nfc), Global.HYPHEN);
        map.put(Integer.valueOf(com.facetec.sdk.R.string.FaceTec_camera_permission_header), "Uso da câmera");
        map.put(Integer.valueOf(com.facetec.sdk.R.string.FaceTec_camera_permission_message_enroll), "Para continuar você precisará permitir o uso da câmera do seu aparelho.");
        map.put(Integer.valueOf(com.facetec.sdk.R.string.FaceTec_camera_permission_message_auth), "Não temos permissão para utilizar a sua câmera. Por favor, ajuste esta permissão nas configurações do aparelho.");
        map.put(Integer.valueOf(com.facetec.sdk.R.string.FaceTec_camera_permission_enable_camera), "PERMITIR USO DA CÂMERA");
        map.put(Integer.valueOf(com.facetec.sdk.R.string.FaceTec_camera_permission_launch_settings), "ABRIR CONFIGURAÇÕES");
        map.put(Integer.valueOf(com.facetec.sdk.R.string.FaceTec_feedback_center_face), "Centralize seu rosto no círculo");
        map.put(Integer.valueOf(com.facetec.sdk.R.string.FaceTec_feedback_face_not_found), "Centralize seu rosto no círculo");
        map.put(Integer.valueOf(com.facetec.sdk.R.string.FaceTec_feedback_face_not_looking_straight_ahead), "Olhe para sua imagem");
        map.put(Integer.valueOf(com.facetec.sdk.R.string.FaceTec_feedback_face_not_upright), "Mantenha sua cabeça reta");
        map.put(Integer.valueOf(com.facetec.sdk.R.string.FaceTec_feedback_hold_steady), "Mantenha a posição");
        map.put(Integer.valueOf(com.facetec.sdk.R.string.FaceTec_feedback_move_phone_away), "Afaste seu rosto");
        map.put(Integer.valueOf(com.facetec.sdk.R.string.FaceTec_feedback_move_phone_closer), "Chegue mais perto");
        map.put(Integer.valueOf(com.facetec.sdk.R.string.FaceTec_feedback_move_phone_to_eye_level), "Deixe a câmera no nível dos olhos");
        map.put(Integer.valueOf(com.facetec.sdk.R.string.FaceTec_feedback_use_even_lighting), "A iluminação do local está prejudicando a foto.");
        map.put(Integer.valueOf(com.facetec.sdk.R.string.FaceTec_instructions_header_ready_1), "Prepare-se para");
        map.put(Integer.valueOf(com.facetec.sdk.R.string.FaceTec_instructions_header_ready_2), "confirmar sua identidade");
        map.put(Integer.valueOf(com.facetec.sdk.R.string.FaceTec_instructions_message_ready_1), "Posicione e mantenha seu rosto dentro do");
        map.put(Integer.valueOf(com.facetec.sdk.R.string.FaceTec_instructions_message_ready_2), "círculo e toque no botão começar.");
        map.put(Integer.valueOf(com.facetec.sdk.R.string.FaceTec_presession_frame_your_face), "Enquadre seu rosto no círculo");
        map.put(Integer.valueOf(com.facetec.sdk.R.string.FaceTec_presession_position_face_straight_in_oval), "Olhe para frente");
        map.put(Integer.valueOf(com.facetec.sdk.R.string.FaceTec_presession_hold_steady_3), "Mantenha a posição por: 3");
        map.put(Integer.valueOf(com.facetec.sdk.R.string.FaceTec_presession_hold_steady_2), "Mantenha a posição por: 2");
        map.put(Integer.valueOf(com.facetec.sdk.R.string.FaceTec_presession_hold_steady_1), "Mantenha a posição por: 1");
        map.put(Integer.valueOf(com.facetec.sdk.R.string.FaceTec_presession_remove_dark_glasses), "Remova os óculos");
        map.put(Integer.valueOf(com.facetec.sdk.R.string.FaceTec_presession_neutral_expression), "Fique com a expressão neutra");
        map.put(Integer.valueOf(com.facetec.sdk.R.string.FaceTec_presession_conditions_too_bright), "Local com muita luz");
        map.put(Integer.valueOf(com.facetec.sdk.R.string.FaceTec_presession_brighten_your_environment), "Local muio escuro");
        map.put(Integer.valueOf(com.facetec.sdk.R.string.FaceTec_result_facescan_upload_message), "Confirmando sua identidade");
        map.put(Integer.valueOf(com.facetec.sdk.R.string.FaceTec_result_success_message), "Foto recebida com\nsucesso");
        map.put(Integer.valueOf(com.facetec.sdk.R.string.FaceTec_retry_header), "Vamos tentar novamente?");
        map.put(Integer.valueOf(com.facetec.sdk.R.string.FaceTec_retry_subheader_message), "Siga as instruções e tire outra foto:");
        map.put(Integer.valueOf(com.facetec.sdk.R.string.FaceTec_retry_instruction_message_1), "Mantenha a expressão neutra.");
        map.put(Integer.valueOf(com.facetec.sdk.R.string.FaceTec_retry_instruction_message_2), "Procure um local iluminado e sem sombras.");
        map.put(Integer.valueOf(com.facetec.sdk.R.string.FaceTec_retry_instruction_message_3), "Limpe a câmera para melhorar sua foto.");
        map.put(Integer.valueOf(com.facetec.sdk.R.string.FaceTec_retry_your_image_label), "Sua foto");
        map.put(Integer.valueOf(com.facetec.sdk.R.string.FaceTec_retry_ideal_image_label), "Foto ideal");
        FaceTecSDK.setDynamicStrings(map);
        int i2 = FlutterError + 115;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        int iIntValue = 0;
        MethodCall methodCall = (MethodCall) objArr[0];
        MethodChannel.Result result = (MethodChannel.Result) objArr[1];
        int i = 2 % 2;
        Integer num = (Integer) methodCall.argument("auditTrailType");
        FaceTecAuditTrailType[] faceTecAuditTrailTypeArrValues = FaceTecAuditTrailType.values();
        if (num != null) {
            int i2 = ToggleMessageCompanion + 35;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            iIntValue = num.intValue();
        } else {
            int i4 = ToggleMessageCompanion + 79;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        }
        FaceTecSDK.setAuditTrailType(faceTecAuditTrailTypeArrValues[iIntValue]);
        result.success(Boolean.TRUE);
        return null;
    }

    private static final void IsEnabledMessage(final FacetecPlugin facetecPlugin, FaceTecSessionResult faceTecSessionResult, final FaceTecFaceScanResultCallback faceTecFaceScanResultCallback) {
        String string;
        String string2;
        String str;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(facetecPlugin, "");
        final HashMap mapHashMapOf = MapsKt.hashMapOf(TuplesKt.to("status", Integer.valueOf(faceTecSessionResult.getStatus().ordinal())));
        MethodChannel methodChannel = null;
        if (faceTecSessionResult.getStatus() != FaceTecSessionStatus.SESSION_COMPLETED_SUCCESSFULLY) {
            faceTecFaceScanResultCallback.cancel();
            MethodChannel methodChannel2 = facetecPlugin.ColorUtils;
            if (methodChannel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                methodChannel = methodChannel2;
            }
            ColorUtils(methodChannel, mapHashMapOf);
            return;
        }
        String[] auditTrailCompressedBase64 = faceTecSessionResult.getAuditTrailCompressedBase64();
        Intrinsics.checkNotNullExpressionValue(auditTrailCompressedBase64, "");
        if (ArraysKt.firstOrNull(auditTrailCompressedBase64) != null) {
            int i2 = FlutterError + 87;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            String[] auditTrailCompressedBase642 = faceTecSessionResult.getAuditTrailCompressedBase64();
            Intrinsics.checkNotNullExpressionValue(auditTrailCompressedBase642, "");
            string = ((String) ArraysKt.first(auditTrailCompressedBase642)).toString();
        } else {
            int i4 = ToggleMessageCompanion + 55;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            string = null;
        }
        String[] lowQualityAuditTrailCompressedBase64 = faceTecSessionResult.getLowQualityAuditTrailCompressedBase64();
        Intrinsics.checkNotNullExpressionValue(lowQualityAuditTrailCompressedBase64, "");
        if (ArraysKt.firstOrNull(lowQualityAuditTrailCompressedBase64) != null) {
            int i6 = ToggleMessageCompanion + 37;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            String[] lowQualityAuditTrailCompressedBase642 = faceTecSessionResult.getLowQualityAuditTrailCompressedBase64();
            Intrinsics.checkNotNullExpressionValue(lowQualityAuditTrailCompressedBase642, "");
            string2 = ((String) ArraysKt.first(lowQualityAuditTrailCompressedBase642)).toString();
        } else {
            string2 = null;
        }
        if (faceTecSessionResult.getFaceScan() != null) {
            byte[] bArrEncode = Base64.encode(faceTecSessionResult.getFaceScan(), 0);
            Intrinsics.checkNotNullExpressionValue(bArrEncode, "");
            str = new String(bArrEncode, Charsets.UTF_8);
        } else {
            int i8 = FlutterError + 45;
            ToggleMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            str = null;
        }
        HashMap mapHashMapOf2 = MapsKt.hashMapOf(TuplesKt.to("faceScan", str), TuplesKt.to("auditTrailImage", string), TuplesKt.to("lowQualityAuditTrailImage", string2), TuplesKt.to("status", Integer.valueOf(faceTecSessionResult.getStatus().ordinal())));
        MethodChannel methodChannel3 = facetecPlugin.ColorUtils;
        if (methodChannel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            methodChannel = methodChannel3;
        }
        methodChannel.invokeMethod("sendResultToServer", mapHashMapOf2, new MethodChannel.Result() { // from class: br.com.xpinc.plugin.facetec.FacetecPlugin$createAndLaunchSession$1$1
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            /* JADX WARN: Code restructure failed: missing block: B:12:0x0049, code lost:
            
                if (r13.getWasProcessed() != false) goto L16;
             */
            /* JADX WARN: Code restructure failed: missing block: B:15:0x0050, code lost:
            
                if (r13.getWasProcessed() != false) goto L16;
             */
            /* JADX WARN: Code restructure failed: missing block: B:16:0x0052, code lost:
            
                r2.put("transactionId", r13.getTransactionId());
                r3.proceedToNextStep(java.lang.String.valueOf(r13.getScanResultBlob()));
                r13 = br.com.xpinc.plugin.facetec.FacetecPlugin.ColorUtils(r12.ColorUtilsCompanion);
             */
            /* JADX WARN: Code restructure failed: missing block: B:17:0x0072, code lost:
            
                if (r13 != null) goto L23;
             */
            /* JADX WARN: Code restructure failed: missing block: B:18:0x0074, code lost:
            
                r13 = br.com.xpinc.plugin.facetec.FacetecPlugin$createAndLaunchSession$1$1.IsEnabledMessageCompanion + 11;
                br.com.xpinc.plugin.facetec.FacetecPlugin$createAndLaunchSession$1$1.FlutterError = r13 % 128;
             */
            /* JADX WARN: Code restructure failed: missing block: B:19:0x007d, code lost:
            
                if ((r13 % 2) == 0) goto L21;
             */
            /* JADX WARN: Code restructure failed: missing block: B:20:0x007f, code lost:
            
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("");
             */
            /* JADX WARN: Code restructure failed: missing block: B:21:0x0083, code lost:
            
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("");
                r3.hashCode();
             */
            /* JADX WARN: Code restructure failed: missing block: B:22:0x0089, code lost:
            
                throw null;
             */
            /* JADX WARN: Code restructure failed: missing block: B:23:0x008a, code lost:
            
                r3 = r13;
             */
            /* JADX WARN: Code restructure failed: missing block: B:24:0x008b, code lost:
            
                br.com.xpinc.plugin.facetec.FacetecPlugin.FlutterError(io.reactivex.internal.operators.flowable.FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), 1985481411, -1985481408, io.reactivex.internal.operators.flowable.FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), new java.lang.Object[]{r3, r2}, io.reactivex.internal.operators.flowable.FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), io.reactivex.internal.operators.flowable.FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion());
             */
            /* JADX WARN: Code restructure failed: missing block: B:25:0x00af, code lost:
            
                return;
             */
            /* JADX WARN: Code restructure failed: missing block: B:26:0x00b0, code lost:
            
                ColorUtils();
             */
            /* JADX WARN: Code restructure failed: missing block: B:27:0x00b3, code lost:
            
                return;
             */
            @Override // io.flutter.plugin.common.MethodChannel.Result
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final void success(java.lang.Object r13) {
                /*
                    r12 = this;
                    r0 = 2
                    int r1 = r0 % r0
                    int r1 = br.com.xpinc.plugin.facetec.FacetecPlugin$createAndLaunchSession$1$1.IsEnabledMessageCompanion
                    int r1 = r1 + 55
                    int r2 = r1 % 128
                    br.com.xpinc.plugin.facetec.FacetecPlugin$createAndLaunchSession$1$1.FlutterError = r2
                    int r1 = r1 % r0
                    boolean r1 = r13 instanceof java.lang.String
                    if (r1 == 0) goto Lb8
                    int r2 = r2 + 27
                    int r1 = r2 % 128
                    br.com.xpinc.plugin.facetec.FacetecPlugin$createAndLaunchSession$1$1.IsEnabledMessageCompanion = r1
                    int r2 = r2 % r0
                    br.com.xpinc.plugin.facetec.FacetecPlugin r1 = r12.ColorUtilsCompanion
                    com.squareup.moshi.Moshi r1 = br.com.xpinc.plugin.facetec.FacetecPlugin.IsEnabledMessageCompanion(r1)
                    java.lang.String r2 = ""
                    r3 = 0
                    if (r1 != 0) goto L26
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
                    r1 = r3
                L26:
                    java.lang.Class<br.com.xpinc.plugin.facetec.models.UserResponse> r4 = br.com.xpinc.plugin.facetec.models.UserResponse.class
                    com.squareup.moshi.JsonAdapter r1 = r1.adapter(r4)
                    java.lang.String r13 = (java.lang.String) r13
                    java.lang.Object r13 = r1.fromJson(r13)
                    br.com.xpinc.plugin.facetec.models.UserResponse r13 = (br.com.xpinc.plugin.facetec.models.UserResponse) r13
                    if (r13 == 0) goto Lb4
                    int r1 = br.com.xpinc.plugin.facetec.FacetecPlugin$createAndLaunchSession$1$1.IsEnabledMessageCompanion
                    int r1 = r1 + 35
                    int r4 = r1 % 128
                    br.com.xpinc.plugin.facetec.FacetecPlugin$createAndLaunchSession$1$1.FlutterError = r4
                    int r1 = r1 % r0
                    r4 = 0
                    if (r1 != 0) goto L4c
                    boolean r1 = r13.getWasProcessed()
                    r5 = 60
                    int r5 = r5 / r4
                    if (r1 == 0) goto Lb0
                    goto L52
                L4c:
                    boolean r1 = r13.getWasProcessed()
                    if (r1 == 0) goto Lb0
                L52:
                    java.util.HashMap<java.lang.String, java.lang.Object> r1 = r2
                    java.util.Map r1 = (java.util.Map) r1
                    java.lang.String r5 = "transactionId"
                    java.lang.String r6 = r13.getTransactionId()
                    r1.put(r5, r6)
                    com.facetec.sdk.FaceTecFaceScanResultCallback r1 = r3
                    java.lang.String r13 = r13.getScanResultBlob()
                    java.lang.String r13 = java.lang.String.valueOf(r13)
                    r1.proceedToNextStep(r13)
                    br.com.xpinc.plugin.facetec.FacetecPlugin r13 = r12.ColorUtilsCompanion
                    io.flutter.plugin.common.MethodChannel r13 = br.com.xpinc.plugin.facetec.FacetecPlugin.ColorUtils(r13)
                    if (r13 != 0) goto L8a
                    int r13 = br.com.xpinc.plugin.facetec.FacetecPlugin$createAndLaunchSession$1$1.IsEnabledMessageCompanion
                    int r13 = r13 + 11
                    int r1 = r13 % 128
                    br.com.xpinc.plugin.facetec.FacetecPlugin$createAndLaunchSession$1$1.FlutterError = r1
                    int r13 = r13 % r0
                    if (r13 == 0) goto L83
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
                    goto L8b
                L83:
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
                    r3.hashCode()
                    throw r3
                L8a:
                    r3 = r13
                L8b:
                    java.util.HashMap<java.lang.String, java.lang.Object> r13 = r2
                    java.util.Map r13 = (java.util.Map) r13
                    java.lang.Object[] r9 = new java.lang.Object[r0]
                    r9[r4] = r3
                    r0 = 1
                    r9[r0] = r13
                    int r10 = io.reactivex.internal.operators.flowable.FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion()
                    int r5 = io.reactivex.internal.operators.flowable.FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion()
                    int r11 = io.reactivex.internal.operators.flowable.FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion()
                    int r8 = io.reactivex.internal.operators.flowable.FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion()
                    r7 = -1985481408(0xffffffff89a7f540, float:-4.043442E-33)
                    r6 = 1985481411(0x76580ac3, float:1.0954633E33)
                    br.com.xpinc.plugin.facetec.FacetecPlugin.FlutterError(r5, r6, r7, r8, r9, r10, r11)
                    return
                Lb0:
                    r12.ColorUtils()
                    return
                Lb4:
                    r12.ColorUtils()
                    return
                Lb8:
                    r12.ColorUtils()
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.plugin.facetec.FacetecPlugin$createAndLaunchSession$1$1.success(java.lang.Object):void");
            }

            @Override // io.flutter.plugin.common.MethodChannel.Result
            public final void error(String p0, String p1, Object p2) {
                int i10 = 2 % 2;
                int i11 = IsEnabledMessageCompanion + 25;
                FlutterError = i11 % 128;
                int i12 = i11 % 2;
                Intrinsics.checkNotNullParameter(p0, "");
                ColorUtils();
                int i13 = FlutterError + 123;
                IsEnabledMessageCompanion = i13 % 128;
                int i14 = i13 % 2;
            }

            @Override // io.flutter.plugin.common.MethodChannel.Result
            public final void notImplemented() {
                int i10 = 2 % 2;
                int i11 = IsEnabledMessageCompanion + 125;
                FlutterError = i11 % 128;
                int i12 = i11 % 2;
                ColorUtils();
                if (i12 == 0) {
                    int i13 = 98 / 0;
                }
            }

            private void ColorUtils() {
                int i10 = 2 % 2;
                faceTecFaceScanResultCallback.cancel();
                MethodChannel methodChannelColorUtils = FacetecPlugin.ColorUtils(this.ColorUtilsCompanion);
                if (methodChannelColorUtils == null) {
                    int i11 = FlutterError + 113;
                    IsEnabledMessageCompanion = i11 % 128;
                    int i12 = i11 % 2;
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    methodChannelColorUtils = null;
                }
                FacetecPlugin.FlutterError(FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), 1985481411, -1985481408, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), new Object[]{methodChannelColorUtils, mapHashMapOf}, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion());
                int i13 = IsEnabledMessageCompanion + 11;
                FlutterError = i13 % 128;
                int i14 = i13 % 2;
            }
        });
    }

    private final void ColorUtilsCompanion(MethodCall p0, MethodChannel.Result p1) {
        int i = 2 % 2;
        int i2 = FlutterError + 87;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = (String) p0.argument("sessionToken");
        Activity activity = this.IsEnabledMessage;
        if (activity == null) {
            int i4 = ToggleMessageCompanion + 101;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            activity = null;
        }
        FaceTecSessionActivity.createAndLaunchSession(activity, new FaceTecFaceScanProcessor() { // from class: br.com.xpinc.plugin.facetec.FacetecPlugin$$ExternalSyntheticLambda1
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // com.facetec.sdk.FaceTecFaceScanProcessor
            public final void processSessionWhileFaceTecSDKWaits(FaceTecSessionResult faceTecSessionResult, FaceTecFaceScanResultCallback faceTecFaceScanResultCallback) {
                int i5 = 2 % 2;
                int i6 = IsEnabledMessage + 91;
                IsEnabledMessageCompanion = i6 % 128;
                int i7 = i6 % 2;
                FacetecPlugin.ColorUtilsCompanion(this.ColorUtils, faceTecSessionResult, faceTecFaceScanResultCallback);
                int i8 = IsEnabledMessage + 65;
                IsEnabledMessageCompanion = i8 % 128;
                int i9 = i8 % 2;
            }
        }, String.valueOf(str));
        p1.success(Boolean.TRUE);
    }

    private static void ColorUtils(final MethodChannel p0, final Map<String, ? extends Object> p1) {
        int i = 2 % 2;
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: br.com.xpinc.plugin.facetec.FacetecPlugin$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // java.lang.Runnable
            public final void run() {
                int i2 = 2 % 2;
                int i3 = FlutterError + 91;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                FacetecPlugin.IsEnabledMessage(p0, p1);
                int i5 = ColorUtilsCompanion + 67;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 59 / 0;
                }
            }
        });
        int i2 = ToggleMessageCompanion + 43;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void ColorUtilsCompanion(MethodChannel methodChannel, Map map) {
        int i = 2 % 2;
        int i2 = FlutterError + 107;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(methodChannel, "");
        Intrinsics.checkNotNullParameter(map, "");
        methodChannel.invokeMethod("resultCallback", map);
        int i4 = ToggleMessageCompanion + 57;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void ColorUtilsCompanion(MethodChannel.Result result) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 81;
        ToggleMessageCompanion = i3 % 128;
        Context context = null;
        if (i3 % 2 == 0) {
            context.hashCode();
            throw null;
        }
        Context context2 = this.ColorUtilsCompanion;
        if (context2 == null) {
            int i4 = i2 + 11;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i5 == 0) {
                context.hashCode();
                throw null;
            }
        } else {
            context = context2;
        }
        result.success(FaceTecSDK.getStatus(context).toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onDetachedFromEngine(io.flutter.embedding.engine.plugins.FlutterPlugin.FlutterPluginBinding r5) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.plugin.facetec.FacetecPlugin.FlutterError
            int r1 = r1 + 25
            int r2 = r1 % 128
            br.com.xpinc.plugin.facetec.FacetecPlugin.ToggleMessageCompanion = r2
            int r1 = r1 % r0
            r2 = 0
            java.lang.String r3 = ""
            if (r1 != 0) goto L1d
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r3)
            io.flutter.plugin.common.MethodChannel r5 = r4.ColorUtils
            r1 = 34
            int r1 = r1 / 0
            if (r5 != 0) goto L35
            goto L24
        L1d:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r3)
            io.flutter.plugin.common.MethodChannel r5 = r4.ColorUtils
            if (r5 != 0) goto L35
        L24:
            int r5 = br.com.xpinc.plugin.facetec.FacetecPlugin.ToggleMessageCompanion
            int r5 = r5 + 79
            int r1 = r5 % 128
            br.com.xpinc.plugin.facetec.FacetecPlugin.FlutterError = r1
            int r5 = r5 % r0
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            if (r5 != 0) goto L34
            r5 = r2
            goto L35
        L34:
            throw r2
        L35:
            r5.setMethodCallHandler(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.plugin.facetec.FacetecPlugin.onDetachedFromEngine(io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding):void");
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onAttachedToActivity(ActivityPluginBinding p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 93;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Activity activity = p0.getActivity();
        Intrinsics.checkNotNullExpressionValue(activity, "");
        this.IsEnabledMessage = activity;
        int i4 = ToggleMessageCompanion + 35;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 51;
        FlutterError = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onReattachedToActivityForConfigChanges(ActivityPluginBinding p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 55;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        int i4 = ToggleMessageCompanion + 55;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onDetachedFromActivityForConfigChanges() {
        int iColorUtilsCompanion = FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion();
        FlutterError(FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), -1687623760, 1687623761, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), new Object[]{this}, iColorUtilsCompanion, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion());
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onDetachedFromActivity() {
        int i = 2 % 2;
        int i2 = FlutterError + 43;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    private static void FlutterError(MethodCall p0, MethodChannel.Result p1) {
        int iColorUtilsCompanion = FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion();
        FlutterError(FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), 949174390, -949174388, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), new Object[]{p0, p1}, iColorUtilsCompanion, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion());
    }

    private static final void IsEnabledMessageCompanion(MethodChannel.Result result, boolean z) {
        FlutterError(FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), 1851033063, -1851033063, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), new Object[]{result, Boolean.valueOf(z)}, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion());
    }

    public static final /* synthetic */ void IsEnabledMessageCompanion(MethodChannel methodChannel, Map map) {
        int iColorUtilsCompanion = FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion();
        FlutterError(FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), 1985481411, -1985481408, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), new Object[]{methodChannel, map}, iColorUtilsCompanion, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion());
    }

    public static /* synthetic */ void ColorUtilsCompanion(FacetecPlugin facetecPlugin, FaceTecSessionResult faceTecSessionResult, FaceTecFaceScanResultCallback faceTecFaceScanResultCallback) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 91;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(facetecPlugin, faceTecSessionResult, faceTecFaceScanResultCallback);
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void FlutterError(MethodChannel.Result result, boolean z) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 119;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), 1851033063, -1851033063, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), new Object[]{result, Boolean.valueOf(z)}, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion());
        int i4 = ToggleMessageCompanion + 85;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ void IsEnabledMessage(MethodChannel methodChannel, Map map) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 43;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(methodChannel, map);
        if (i3 != 0) {
            int i4 = 34 / 0;
        }
        int i5 = FlutterError + 23;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }
}
