package br.com.xp.productoperations.terms.data.service.model.mapper;

import br.com.xp.productoperations.terms.data.service.model.AcceptTermResponse;
import br.com.xp.productoperations.terms.domain.model.AcceptTerm;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\u0005\u001a\u00020\u0004*\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0005\u0010\u0007"}, d2 = {"Lretrofit2/Response;", "Lbr/com/xp/productoperations/terms/data/service/model/AcceptTermResponse;", "Lkotlin/Pair;", "", "Lbr/com/xp/productoperations/terms/domain/model/AcceptTerm;", "IsEnabledMessage", "(Lretrofit2/Response;)Lkotlin/Pair;", "(Lbr/com/xp/productoperations/terms/data/service/model/AcceptTermResponse;)Lbr/com/xp/productoperations/terms/domain/model/AcceptTerm;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class TermsWebViewMapperKt {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;

    public static final Pair<Integer, AcceptTerm> IsEnabledMessage(Response<AcceptTermResponse> response) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(response, "");
        Pair<Integer, AcceptTerm> pair = new Pair<>(Integer.valueOf(response.rawResponse.code()), IsEnabledMessage(response.body));
        int i2 = IsEnabledMessage + 121;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return pair;
    }

    private static AcceptTerm IsEnabledMessage(AcceptTermResponse acceptTermResponse) {
        Boolean signed;
        Long id;
        int i = 2 % 2;
        int i2 = ColorUtils + 29;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        long jLongValue = (acceptTermResponse == null || (id = acceptTermResponse.getId()) == null) ? 0L : id.longValue();
        boolean zBooleanValue = false;
        if (acceptTermResponse != null && (signed = acceptTermResponse.getSigned()) != null) {
            int i4 = ColorUtils + 25;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 70 / 0;
                zBooleanValue = signed.booleanValue();
            } else {
                zBooleanValue = signed.booleanValue();
            }
        }
        AcceptTerm acceptTerm = new AcceptTerm(jLongValue, zBooleanValue);
        int i6 = ColorUtils + 39;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return acceptTerm;
    }
}
