package br.com.oiti.certiface.data.source;

import br.com.oiti.certiface.data.model.challenge.CaptchaResponse;
import br.com.oiti.certiface.data.source.remote.FaceCaptchaDataSource;
import br.com.oiti.certiface.data.source.remote.api.FaceCaptchaApi;
import br.com.oiti.certiface.data.util.CryptoData;
import java.net.URLEncoder;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import retrofit2.Call;
import retrofit2.Response;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "ColorUtilsCompanion", "()V"}, k = 3, mv = {1, 4, 2})
public final class FaceCaptchaRepository$captcha$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ Function0 $ColorUtils;
    final /* synthetic */ Map $ColorUtilsCompanion;
    final /* synthetic */ String $FlutterError;
    final /* synthetic */ Function1 $IsEnabledMessage;
    final /* synthetic */ Function0 $IsEnabledMessageCompanion;
    final /* synthetic */ FaceCaptchaRepository WakelockPlusApiCompanion;

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ Unit invoke() {
        ColorUtilsCompanion();
        return Unit.INSTANCE;
    }

    public final void ColorUtilsCompanion() {
        Call<CaptchaResponse> callIsEnabledMessageCompanion;
        try {
            FaceCaptchaDataSource faceCaptchaDataSource = this.WakelockPlusApiCompanion.ColorUtils;
            final CaptchaResponse captchaResponse = null;
            if (faceCaptchaDataSource != null) {
                String str = this.$FlutterError;
                Map map = this.$ColorUtilsCompanion;
                Intrinsics.checkNotNullParameter(str, "");
                Intrinsics.checkNotNullParameter(map, "");
                String strIsEnabledMessage = FaceCaptchaDataSource.IsEnabledMessage(map);
                CryptoData cryptoData = faceCaptchaDataSource.ColorUtils;
                String strEncode = URLEncoder.encode(cryptoData != null ? cryptoData.IsEnabledMessageCompanion(strIsEnabledMessage) : null, "UTF-8");
                FaceCaptchaApi faceCaptchaApi = faceCaptchaDataSource.IsEnabledMessage;
                if (faceCaptchaApi != null) {
                    String str2 = faceCaptchaDataSource.ColorUtilsCompanion;
                    Intrinsics.checkNotNullExpressionValue(strEncode, "");
                    callIsEnabledMessageCompanion = faceCaptchaApi.IsEnabledMessageCompanion(str2, str, strEncode);
                } else {
                    callIsEnabledMessageCompanion = null;
                }
                Response<CaptchaResponse> responseIsEnabledMessageCompanion = callIsEnabledMessageCompanion != null ? callIsEnabledMessageCompanion.IsEnabledMessageCompanion() : null;
                if (responseIsEnabledMessageCompanion != null) {
                    captchaResponse = responseIsEnabledMessageCompanion.body;
                }
            }
            if (captchaResponse != null) {
                FaceCaptchaRepository.FlutterError(this.WakelockPlusApiCompanion, new Function0<Unit>() { // from class: br.com.oiti.certiface.data.source.FaceCaptchaRepository$captcha$1$$special$$inlined$let$lambda$1
                    @Override // kotlin.jvm.functions.Function0
                    public final /* synthetic */ Unit invoke() {
                        IsEnabledMessage();
                        return Unit.INSTANCE;
                    }

                    public final void IsEnabledMessage() {
                        this.$IsEnabledMessage.invoke(captchaResponse);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }
                });
            } else {
                FaceCaptchaRepository.FlutterError(this.WakelockPlusApiCompanion, new Function0<Unit>() { // from class: br.com.oiti.certiface.data.source.FaceCaptchaRepository$captcha$1.2
                    @Override // kotlin.jvm.functions.Function0
                    public final /* synthetic */ Unit invoke() {
                        ColorUtilsCompanion();
                        return Unit.INSTANCE;
                    }

                    public final void ColorUtilsCompanion() {
                        FaceCaptchaRepository$captcha$1.this.$IsEnabledMessageCompanion.invoke();
                    }

                    {
                        super(0);
                    }
                });
            }
        } catch (Exception unused) {
            FaceCaptchaRepository.FlutterError(this.WakelockPlusApiCompanion, new Function0<Unit>() { // from class: br.com.oiti.certiface.data.source.FaceCaptchaRepository$captcha$1.3
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Unit invoke() {
                    FlutterError();
                    return Unit.INSTANCE;
                }

                public final void FlutterError() {
                    FaceCaptchaRepository$captcha$1.this.$IsEnabledMessageCompanion.invoke();
                }

                {
                    super(0);
                }
            });
        } catch (OutOfMemoryError unused2) {
            FaceCaptchaRepository.FlutterError(this.WakelockPlusApiCompanion, new Function0<Unit>() { // from class: br.com.oiti.certiface.data.source.FaceCaptchaRepository$captcha$1.4
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Unit invoke() {
                    ColorUtils();
                    return Unit.INSTANCE;
                }

                public final void ColorUtils() {
                    FaceCaptchaRepository$captcha$1.this.$ColorUtils.invoke();
                }

                {
                    super(0);
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FaceCaptchaRepository$captcha$1(FaceCaptchaRepository faceCaptchaRepository, String str, Map map, Function1 function1, Function0 function0, Function0 function02) {
        super(0);
        this.WakelockPlusApiCompanion = faceCaptchaRepository;
        this.$FlutterError = str;
        this.$ColorUtilsCompanion = map;
        this.$IsEnabledMessage = function1;
        this.$IsEnabledMessageCompanion = function0;
        this.$ColorUtils = function02;
    }
}
