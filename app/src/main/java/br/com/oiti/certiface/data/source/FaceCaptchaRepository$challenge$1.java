package br.com.oiti.certiface.data.source;

import android.graphics.BitmapFactory;
import br.com.oiti.certiface.UserData;
import br.com.oiti.certiface.data.model.challenge.ChallengeDataResponse;
import br.com.oiti.certiface.data.model.challenge.ChallengeResponse;
import br.com.oiti.certiface.data.source.remote.FaceCaptchaDataSource;
import br.com.oiti.certiface.data.source.remote.api.FaceCaptchaApi;
import br.com.oiti.certiface.data.util.CryptoData;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.bouncycastle.util.encoders.Base64;
import retrofit2.Call;
import retrofit2.Response;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "ColorUtils", "()V"}, k = 3, mv = {1, 4, 2})
final class FaceCaptchaRepository$challenge$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ Function0 $ColorUtils;
    final /* synthetic */ Function1 $FlutterError;
    final /* synthetic */ UserData $IsEnabledMessage;
    final /* synthetic */ FaceCaptchaRepository IsEnabledMessageCompanion;

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ Unit invoke() {
        ColorUtils();
        return Unit.INSTANCE;
    }

    public final void ColorUtils() {
        Call<String> callColorUtils;
        String string;
        List<ChallengeDataResponse> challenges;
        try {
            FaceCaptchaDataSource faceCaptchaDataSource = this.IsEnabledMessageCompanion.ColorUtils;
            if (faceCaptchaDataSource != null) {
                UserData userData = this.$IsEnabledMessage;
                StringBuilder sb = new StringBuilder("user,");
                sb.append(userData.WakelockPlusApi);
                sb.append(",cpf,");
                sb.append(userData.ColorUtilsCompanion);
                sb.append(",nome,");
                sb.append(userData.FlutterError);
                sb.append(",nascimento,");
                sb.append(userData.ColorUtils);
                String string2 = sb.toString();
                Intrinsics.checkNotNullParameter(string2, "");
                FaceCaptchaApi faceCaptchaApi = faceCaptchaDataSource.IsEnabledMessage;
                if (faceCaptchaApi != null) {
                    String str = faceCaptchaDataSource.ColorUtilsCompanion;
                    CryptoData cryptoData = faceCaptchaDataSource.ColorUtils;
                    Intrinsics.checkNotNull(cryptoData);
                    callColorUtils = faceCaptchaApi.ColorUtils(str, cryptoData.IsEnabledMessageCompanion(string2));
                } else {
                    callColorUtils = null;
                }
                Response<String> responseIsEnabledMessageCompanion = callColorUtils != null ? callColorUtils.IsEnabledMessageCompanion() : null;
                String str2 = responseIsEnabledMessageCompanion != null ? responseIsEnabledMessageCompanion.body : null;
                CryptoData cryptoData2 = faceCaptchaDataSource.ColorUtils;
                if (cryptoData2 != null) {
                    if (str2 == null) {
                        str2 = "";
                    }
                    Intrinsics.checkNotNullParameter(str2, "");
                    cryptoData2.IsEnabledMessage.init(2, cryptoData2.IsEnabledMessageCompanion, cryptoData2.ColorUtilsCompanion);
                    byte[] bytes = str2.getBytes(Charsets.UTF_8);
                    Intrinsics.checkNotNullExpressionValue(bytes, "");
                    byte[] bArrDoFinal = cryptoData2.IsEnabledMessage.doFinal(Base64.decode(bytes));
                    Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "");
                    string = StringsKt.trim((CharSequence) new String(bArrDoFinal, Charsets.UTF_8)).toString();
                } else {
                    string = null;
                }
                Gson gson = faceCaptchaDataSource.IsEnabledMessageCompanion;
                challengeResponse = gson != null ? (ChallengeResponse) gson.fromJson(string, ChallengeResponse.class) : null;
                if (challengeResponse != null && (challenges = challengeResponse.getChallenges()) != null) {
                    List<ChallengeDataResponse> list = challenges;
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                    for (ChallengeDataResponse challengeDataResponse : list) {
                        byte[] bArrDecode = android.util.Base64.decode(challengeDataResponse.getMensagem(), 0);
                        challengeDataResponse.setDecodedMessage(BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length));
                        byte[] bArrDecode2 = android.util.Base64.decode(challengeDataResponse.getTipoFace().getImagem(), 0);
                        challengeDataResponse.setDecodedIcon(BitmapFactory.decodeByteArray(bArrDecode2, 0, bArrDecode2.length));
                        arrayList.add(Unit.INSTANCE);
                    }
                }
            }
            if (challengeResponse != null) {
                FaceCaptchaRepository.FlutterError(this.IsEnabledMessageCompanion, new Function0<Unit>() { // from class: br.com.oiti.certiface.data.source.FaceCaptchaRepository$challenge$1$$special$$inlined$let$lambda$1
                    @Override // kotlin.jvm.functions.Function0
                    public final /* synthetic */ Unit invoke() {
                        ColorUtilsCompanion();
                        return Unit.INSTANCE;
                    }

                    public final void ColorUtilsCompanion() {
                        this.$FlutterError.invoke(challengeResponse);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }
                });
            } else {
                FaceCaptchaRepository.FlutterError(this.IsEnabledMessageCompanion, new Function0<Unit>() { // from class: br.com.oiti.certiface.data.source.FaceCaptchaRepository$challenge$1.2
                    @Override // kotlin.jvm.functions.Function0
                    public final /* synthetic */ Unit invoke() {
                        ColorUtils();
                        return Unit.INSTANCE;
                    }

                    public final void ColorUtils() {
                        FaceCaptchaRepository$challenge$1.this.$ColorUtils.invoke();
                    }

                    {
                        super(0);
                    }
                });
            }
        } catch (Exception unused) {
            FaceCaptchaRepository.FlutterError(this.IsEnabledMessageCompanion, new Function0<Unit>() { // from class: br.com.oiti.certiface.data.source.FaceCaptchaRepository$challenge$1.3
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Unit invoke() {
                    IsEnabledMessage();
                    return Unit.INSTANCE;
                }

                public final void IsEnabledMessage() {
                    FaceCaptchaRepository$challenge$1.this.$ColorUtils.invoke();
                }

                {
                    super(0);
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FaceCaptchaRepository$challenge$1(FaceCaptchaRepository faceCaptchaRepository, UserData userData, Function1 function1, Function0 function0) {
        super(0);
        this.IsEnabledMessageCompanion = faceCaptchaRepository;
        this.$IsEnabledMessage = userData;
        this.$FlutterError = function1;
        this.$ColorUtils = function0;
    }
}
