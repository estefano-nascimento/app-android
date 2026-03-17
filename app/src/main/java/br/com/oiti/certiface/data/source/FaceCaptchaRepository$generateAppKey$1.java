package br.com.oiti.certiface.data.source;

import br.com.oiti.certiface.UserData;
import br.com.oiti.certiface.data.model.challenge.AppKeyResponse;
import br.com.oiti.certiface.data.source.remote.FaceCaptchaDataSource;
import br.com.oiti.certiface.data.source.remote.api.FaceCaptchaApi;
import com.google.gson.Gson;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Response;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "ColorUtils", "()V"}, k = 3, mv = {1, 4, 2})
public final class FaceCaptchaRepository$generateAppKey$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ Function1 $ColorUtilsCompanion;
    final /* synthetic */ Function0 $FlutterError;
    final /* synthetic */ UserData $IsEnabledMessage;
    final /* synthetic */ FaceCaptchaRepository ColorUtils;

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ Unit invoke() {
        ColorUtils();
        return Unit.INSTANCE;
    }

    public final void ColorUtils() {
        String strString;
        String str = "";
        try {
            FaceCaptchaDataSource faceCaptchaDataSource = this.ColorUtils.ColorUtils;
            final String str2 = null;
            if (faceCaptchaDataSource != null) {
                UserData userData = this.$IsEnabledMessage;
                Intrinsics.checkNotNullParameter(userData, "");
                FaceCaptchaApi faceCaptchaApi = faceCaptchaDataSource.IsEnabledMessage;
                Call<ResponseBody> callIsEnabledMessageCompanion = faceCaptchaApi != null ? faceCaptchaApi.IsEnabledMessageCompanion(userData.WakelockPlusApi, userData.IsEnabledMessageCompanion) : null;
                Response<ResponseBody> responseIsEnabledMessageCompanion = callIsEnabledMessageCompanion != null ? callIsEnabledMessageCompanion.IsEnabledMessageCompanion() : null;
                ResponseBody responseBody = responseIsEnabledMessageCompanion != null ? responseIsEnabledMessageCompanion.body : null;
                if (responseBody != null && (strString = responseBody.string()) != null) {
                    str = strString;
                }
                str2 = str;
            }
            if (str2 != null) {
                FaceCaptchaRepository.FlutterError(this.ColorUtils, new Function0<Unit>() { // from class: br.com.oiti.certiface.data.source.FaceCaptchaRepository$generateAppKey$1$$special$$inlined$let$lambda$1
                    @Override // kotlin.jvm.functions.Function0
                    public final /* synthetic */ Unit invoke() {
                        FlutterError();
                        return Unit.INSTANCE;
                    }

                    public final void FlutterError() {
                        String strString2;
                        FaceCaptchaDataSource faceCaptchaDataSource2 = this.ColorUtils.ColorUtils;
                        final String appkey = null;
                        if (faceCaptchaDataSource2 != null) {
                            String str3 = str2;
                            UserData userData2 = this.$IsEnabledMessage;
                            String str4 = "";
                            Intrinsics.checkNotNullParameter(str3, "");
                            Intrinsics.checkNotNullParameter(userData2, "");
                            FaceCaptchaApi faceCaptchaApi2 = faceCaptchaDataSource2.IsEnabledMessage;
                            Call<ResponseBody> callColorUtils = faceCaptchaApi2 != null ? faceCaptchaApi2.ColorUtils(userData2.WakelockPlusApi, str3, userData2.FlutterError, userData2.ColorUtilsCompanion, userData2.ColorUtils) : null;
                            Response<ResponseBody> responseIsEnabledMessageCompanion2 = callColorUtils != null ? callColorUtils.IsEnabledMessageCompanion() : null;
                            ResponseBody responseBody2 = responseIsEnabledMessageCompanion2 != null ? responseIsEnabledMessageCompanion2.body : null;
                            if (responseBody2 != null && (strString2 = responseBody2.string()) != null) {
                                str4 = strString2;
                            }
                            Gson gson = faceCaptchaDataSource2.IsEnabledMessageCompanion;
                            AppKeyResponse appKeyResponse = gson != null ? (AppKeyResponse) gson.fromJson(str4, AppKeyResponse.class) : null;
                            if (appKeyResponse != null) {
                                appkey = appKeyResponse.getAppkey();
                            }
                        }
                        if (appkey != null) {
                            FaceCaptchaRepository.FlutterError(this.ColorUtils, new Function0<Unit>() { // from class: br.com.oiti.certiface.data.source.FaceCaptchaRepository$generateAppKey$1$$special$$inlined$let$lambda$1.1
                                @Override // kotlin.jvm.functions.Function0
                                public final /* synthetic */ Unit invoke() {
                                    ColorUtilsCompanion();
                                    return Unit.INSTANCE;
                                }

                                public final void ColorUtilsCompanion() {
                                    this.ColorUtils.ColorUtils = new FaceCaptchaDataSource(this.ColorUtils.FlutterError, appkey);
                                    this.$ColorUtilsCompanion.invoke(appkey);
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }
                            });
                        } else {
                            FaceCaptchaRepository.FlutterError(this.ColorUtils, new Function0<Unit>() { // from class: br.com.oiti.certiface.data.source.FaceCaptchaRepository$generateAppKey$1$$special$$inlined$let$lambda$1.2
                                @Override // kotlin.jvm.functions.Function0
                                public final /* synthetic */ Unit invoke() {
                                    FlutterError();
                                    return Unit.INSTANCE;
                                }

                                public final void FlutterError() {
                                    this.$FlutterError.invoke();
                                }

                                {
                                    super(0);
                                }
                            });
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }
                });
            } else {
                FaceCaptchaRepository.FlutterError(this.ColorUtils, new Function0<Unit>() { // from class: br.com.oiti.certiface.data.source.FaceCaptchaRepository$generateAppKey$1.2
                    @Override // kotlin.jvm.functions.Function0
                    public final /* synthetic */ Unit invoke() {
                        ColorUtils();
                        return Unit.INSTANCE;
                    }

                    public final void ColorUtils() {
                        FaceCaptchaRepository$generateAppKey$1.this.$FlutterError.invoke();
                    }

                    {
                        super(0);
                    }
                });
            }
        } catch (Exception e) {
            e.printStackTrace();
            FaceCaptchaRepository.FlutterError(this.ColorUtils, new Function0<Unit>() { // from class: br.com.oiti.certiface.data.source.FaceCaptchaRepository$generateAppKey$1.3
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Unit invoke() {
                    IsEnabledMessageCompanion();
                    return Unit.INSTANCE;
                }

                public final void IsEnabledMessageCompanion() {
                    FaceCaptchaRepository$generateAppKey$1.this.$FlutterError.invoke();
                }

                {
                    super(0);
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FaceCaptchaRepository$generateAppKey$1(FaceCaptchaRepository faceCaptchaRepository, UserData userData, Function1 function1, Function0 function0) {
        super(0);
        this.ColorUtils = faceCaptchaRepository;
        this.$IsEnabledMessage = userData;
        this.$ColorUtilsCompanion = function1;
        this.$FlutterError = function0;
    }
}
