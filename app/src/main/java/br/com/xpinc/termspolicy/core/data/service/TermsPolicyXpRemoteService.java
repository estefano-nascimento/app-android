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
import retrofit2.http.Query;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\b`\u0018\u00002\u00020\u0001J\u001a\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\u0007\u001a\u00020\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0007\u0010\u0006J$\u0010\u000b\u001a\u00020\n2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\t\u001a\u00020\bH§@¢\u0006\u0004\b\u000b\u0010\fJ$\u0010\u000b\u001a\u00020\u000e2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\t\u001a\u00020\rH§@¢\u0006\u0004\b\u000b\u0010\u000f"}, d2 = {"Lbr/com/xpinc/termspolicy/core/data/service/TermsPolicyXpRemoteService;", "", "", "p0", "Lbr/com/xpinc/termspolicy/core/data/model/TermsData;", "IsEnabledMessageCompanion", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "FlutterError", "", "p1", "Lbr/com/xpinc/termspolicy/core/data/model/TermsDetailData;", "ColorUtils", "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lbr/com/xpinc/termspolicy/core/data/model/TermsAccordance;", "", "(Ljava/lang/String;Lbr/com/xpinc/termspolicy/core/data/model/TermsAccordance;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface TermsPolicyXpRemoteService {
    @GET(ColorUtilsCompanion = "privacy/v1/terms/details")
    Object ColorUtils(@Query(ColorUtils = "brand") String str, @Query(ColorUtils = "id") int i, Continuation<? super TermsDetailData> continuation);

    @POST(ColorUtilsCompanion = "privacy/v1/terms/accordance")
    Object ColorUtils(@Query(ColorUtils = "brand") String str, @Body TermsAccordance termsAccordance, Continuation<? super Unit> continuation);

    @GET(ColorUtilsCompanion = "privacy/v1/terms/pendings")
    Object FlutterError(@Query(ColorUtils = "brand") String str, Continuation<? super TermsData> continuation);

    @GET(ColorUtilsCompanion = "privacy/v1/Terms")
    Object IsEnabledMessageCompanion(@Query(ColorUtils = "brand") String str, Continuation<? super TermsData> continuation);
}
