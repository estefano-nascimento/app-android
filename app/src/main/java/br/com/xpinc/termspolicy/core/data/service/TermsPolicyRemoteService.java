package br.com.xpinc.termspolicy.core.data.service;

import br.com.xpinc.termspolicy.core.data.model.TermsAccordance;
import br.com.xpinc.termspolicy.core.data.model.TermsData;
import br.com.xpinc.termspolicy.core.data.model.TermsDetailData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.http.Query;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001J\u001a\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\u0007\u001a\u00020\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0007\u0010\u0006J$\u0010\u0005\u001a\u00020\t2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\b\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0005\u0010\nJ$\u0010\r\u001a\u00020\f2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\b\u001a\u00020\u000bH§@¢\u0006\u0004\b\r\u0010\u000e"}, d2 = {"Lbr/com/xpinc/termspolicy/core/data/service/TermsPolicyRemoteService;", "", "", "p0", "Lbr/com/xpinc/termspolicy/core/data/model/TermsData;", "ColorUtils", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "IsEnabledMessageCompanion", "p1", "Lbr/com/xpinc/termspolicy/core/data/model/TermsDetailData;", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lbr/com/xpinc/termspolicy/core/data/model/TermsAccordance;", "", "ColorUtilsCompanion", "(ILbr/com/xpinc/termspolicy/core/data/model/TermsAccordance;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface TermsPolicyRemoteService {
    @GET(ColorUtilsCompanion = "api/v1/{brand}/terms/details")
    Object ColorUtils(@Path(IsEnabledMessageCompanion = "brand") int i, @Query(ColorUtils = "id") int i2, Continuation<? super TermsDetailData> continuation);

    @GET(ColorUtilsCompanion = "api/v1/{brand}/terms/")
    Object ColorUtils(@Path(IsEnabledMessageCompanion = "brand") int i, Continuation<? super TermsData> continuation);

    @POST(ColorUtilsCompanion = "api/v1/{brand}/terms/accordance")
    Object ColorUtilsCompanion(@Path(IsEnabledMessageCompanion = "brand") int i, @Body TermsAccordance termsAccordance, Continuation<? super Unit> continuation);

    @GET(ColorUtilsCompanion = "api/v1/{brand}/terms/pendings")
    Object IsEnabledMessageCompanion(@Path(IsEnabledMessageCompanion = "brand") int i, Continuation<? super TermsData> continuation);
}
