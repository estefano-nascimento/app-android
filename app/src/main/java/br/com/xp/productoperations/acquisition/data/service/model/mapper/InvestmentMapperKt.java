package br.com.xp.productoperations.acquisition.data.service.model.mapper;

import br.com.xp.base.ResponseStatus;
import br.com.xp.productoperations.acquisition.domain.model.BaseOrderResponse;
import br.com.xp.productoperations.acquisition.domain.model.CreateOrderGenericResponse;
import br.com.xp.productoperations.acquisition.domain.model.CreateOrderResponse;
import br.com.xp.productoperations.terms.data.service.model.InvestmentTermResponse;
import br.com.xp.productoperations.terms.domain.model.InvestmentTerm;
import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.Moshi;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ResponseBody;
import org.json.JSONObject;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u001a#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\u0007\u001a\u00020\u0004*\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a+\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\u0002*\b\u0012\u0004\u0012\u00020\t0\u00002\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0007\u0010\f\u001a!\u0010\u0005\u001a\u00020\t*\b\u0012\u0004\u0012\u00020\t0\u00002\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0005\u0010\r\u001a%\u0010\u0010\u001a\u00020\t*\u0004\u0018\u00010\u000e2\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a#\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00120\u0002*\b\u0012\u0004\u0012\u00020\u00120\u0000¢\u0006\u0004\b\u0013\u0010\u0006"}, d2 = {"Lretrofit2/Response;", "Lbr/com/xp/productoperations/terms/data/service/model/InvestmentTermResponse;", "Lkotlin/Pair;", "", "Lbr/com/xp/productoperations/terms/domain/model/InvestmentTerm;", "ColorUtils", "(Lretrofit2/Response;)Lkotlin/Pair;", "IsEnabledMessageCompanion", "(Lbr/com/xp/productoperations/terms/data/service/model/InvestmentTermResponse;)Lbr/com/xp/productoperations/terms/domain/model/InvestmentTerm;", "Lbr/com/xp/productoperations/acquisition/domain/model/BaseOrderResponse;", "Lcom/squareup/moshi/Moshi;", "p0", "(Lretrofit2/Response;Lcom/squareup/moshi/Moshi;)Lkotlin/Pair;", "(Lretrofit2/Response;Lcom/squareup/moshi/Moshi;)Lbr/com/xp/productoperations/acquisition/domain/model/BaseOrderResponse;", "Lokhttp3/ResponseBody;", "p1", "ColorUtilsCompanion", "(Lokhttp3/ResponseBody;ILcom/squareup/moshi/Moshi;)Lbr/com/xp/productoperations/acquisition/domain/model/BaseOrderResponse;", "Lbr/com/xp/productoperations/acquisition/domain/model/CreateOrderGenericResponse;", "IsEnabledMessage"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class InvestmentMapperKt {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;

    public static final Pair<Integer, InvestmentTerm> ColorUtils(Response<InvestmentTermResponse> response) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(response, "");
        Pair<Integer, InvestmentTerm> pair = new Pair<>(Integer.valueOf(response.rawResponse.code()), IsEnabledMessageCompanion(response.body));
        int i2 = ColorUtils + 13;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return pair;
    }

    private static InvestmentTerm IsEnabledMessageCompanion(InvestmentTermResponse investmentTermResponse) {
        String html;
        Long id;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 95;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        long jLongValue = (investmentTermResponse == null || (id = investmentTermResponse.getId()) == null) ? 0L : id.longValue();
        if (investmentTermResponse == null || (html = investmentTermResponse.getHtml()) == null) {
            int i3 = IsEnabledMessage + 15;
            ColorUtils = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 3 / 2;
            }
            html = "";
        }
        return new InvestmentTerm(jLongValue, html);
    }

    public static final Pair<Integer, BaseOrderResponse> IsEnabledMessageCompanion(Response<BaseOrderResponse> response, Moshi moshi) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(response, "");
        Intrinsics.checkNotNullParameter(moshi, "");
        Pair<Integer, BaseOrderResponse> pair = new Pair<>(Integer.valueOf(response.rawResponse.code()), ColorUtils(response, moshi));
        int i2 = IsEnabledMessage + 81;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return pair;
        }
        throw null;
    }

    private static final BaseOrderResponse ColorUtils(Response<BaseOrderResponse> response, Moshi moshi) {
        int i = 2 % 2;
        int i2 = ColorUtils + 19;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        BaseOrderResponse baseOrderResponseColorUtilsCompanion = response.body;
        if (baseOrderResponseColorUtilsCompanion == null) {
            int i4 = ColorUtils + 53;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            baseOrderResponseColorUtilsCompanion = ColorUtilsCompanion(response.errorBody, response.rawResponse.code(), moshi);
        }
        int i6 = IsEnabledMessage + 25;
        ColorUtils = i6 % 128;
        if (i6 % 2 == 0) {
            return baseOrderResponseColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final BaseOrderResponse ColorUtilsCompanion(ResponseBody responseBody, int i, Moshi moshi) {
        int i2 = 2 % 2;
        JsonAdapter jsonAdapterAdapter = moshi.adapter(BaseOrderResponse.class);
        BaseOrderResponse baseOrderResponse = new BaseOrderResponse(null, new ResponseStatus(i, false, "Desculpe, estamos com uma instabilidade no momento e não foi possível completar a operação. Tente novamente mais tarde"));
        try {
            Intrinsics.checkNotNull(responseBody);
            BaseOrderResponse baseOrderResponse2 = (BaseOrderResponse) jsonAdapterAdapter.fromJson(responseBody.string());
            if (baseOrderResponse2 == null) {
                int i3 = ColorUtils + 119;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
            } else {
                baseOrderResponse = baseOrderResponse2;
            }
        } catch (Exception unused) {
        }
        int i5 = ColorUtils + 1;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return baseOrderResponse;
    }

    public static final Pair<Integer, CreateOrderGenericResponse> IsEnabledMessage(Response<CreateOrderGenericResponse> response) {
        String strString;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(response, "");
        String string = null;
        CreateOrderGenericResponse createOrderGenericResponse = new CreateOrderGenericResponse(new CreateOrderResponse(null, null), null, null, null, 12, null);
        if (response.rawResponse.isSuccessful()) {
            CreateOrderGenericResponse createOrderGenericResponse2 = response.body;
            if (createOrderGenericResponse2 == null) {
                int i2 = IsEnabledMessage + 25;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
            } else {
                createOrderGenericResponse = createOrderGenericResponse2;
            }
        } else {
            try {
                ResponseBody responseBody = response.errorBody;
                JSONObject jSONObject = (responseBody == null || (strString = responseBody.string()) == null) ? null : new JSONObject(strString);
                if (jSONObject != null) {
                    int i4 = ColorUtils + 5;
                    IsEnabledMessage = i4 % 128;
                    if (i4 % 2 == 0) {
                        jSONObject.getString("message");
                        throw null;
                    }
                    string = jSONObject.getString("message");
                }
                createOrderGenericResponse = new CreateOrderGenericResponse(null, null, null, string, 7, null);
            } catch (Exception unused) {
            }
        }
        return new Pair<>(Integer.valueOf(response.rawResponse.code()), createOrderGenericResponse);
    }
}
