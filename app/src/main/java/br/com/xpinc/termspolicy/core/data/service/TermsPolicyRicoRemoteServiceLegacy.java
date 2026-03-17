package br.com.xpinc.termspolicy.core.data.service;

import br.com.xpinc.termspolicy.core.data.model.TermsAccordance;
import br.com.xpinc.termspolicy.core.data.model.TermsData;
import br.com.xpinc.termspolicy.core.data.model.TermsDetailData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import retrofit2.http.Body;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\b`\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0005\u0010\u0004J\u001a\u0010\u0003\u001a\u00020\b2\b\b\u0001\u0010\u0007\u001a\u00020\u0006H§@¢\u0006\u0004\b\u0003\u0010\tJ\u001a\u0010\u0003\u001a\u00020\u000b2\b\b\u0001\u0010\u0007\u001a\u00020\nH§@¢\u0006\u0004\b\u0003\u0010\f"}, d2 = {"Lbr/com/xpinc/termspolicy/core/data/service/TermsPolicyRicoRemoteServiceLegacy;", "", "Lbr/com/xpinc/termspolicy/core/data/model/TermsData;", "ColorUtils", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "FlutterError", "", "p0", "Lbr/com/xpinc/termspolicy/core/data/model/TermsDetailData;", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lbr/com/xpinc/termspolicy/core/data/model/TermsAccordance;", "", "(Lbr/com/xpinc/termspolicy/core/data/model/TermsAccordance;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface TermsPolicyRicoRemoteServiceLegacy {
    @POST(ColorUtilsCompanion = "v1/get-privacy-term-detail")
    Object ColorUtils(@Query(ColorUtils = "id") int i, Continuation<? super TermsDetailData> continuation);

    @POST(ColorUtilsCompanion = "v1/send-privacy-terms-accordance")
    Object ColorUtils(@Body TermsAccordance termsAccordance, Continuation<? super Unit> continuation);

    @POST(ColorUtilsCompanion = "v1/get-all-privacy-terms")
    Object ColorUtils(Continuation<? super TermsData> continuation);

    @POST(ColorUtilsCompanion = "v1/get-pending-privacy-terms")
    Object FlutterError(Continuation<? super TermsData> continuation);
}
