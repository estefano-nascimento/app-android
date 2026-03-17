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
import retrofit2.http.Url;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001J\u001a\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\u0007\u001a\u00020\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0007\u0010\u0006J\u001a\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\t\u0010\u0006J$\u0010\r\u001a\u00020\f2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u000b\u001a\u00020\nH§@¢\u0006\u0004\b\r\u0010\u000e"}, d2 = {"Lbr/com/xpinc/termspolicy/core/data/service/TermsPolicyCustomRemoteService;", "", "", "p0", "Lbr/com/xpinc/termspolicy/core/data/model/TermsData;", "IsEnabledMessage", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ColorUtils", "Lbr/com/xpinc/termspolicy/core/data/model/TermsDetailData;", "FlutterError", "Lbr/com/xpinc/termspolicy/core/data/model/TermsAccordance;", "p1", "", "IsEnabledMessageCompanion", "(Ljava/lang/String;Lbr/com/xpinc/termspolicy/core/data/model/TermsAccordance;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface TermsPolicyCustomRemoteService {
    @GET
    Object ColorUtils(@Url String str, Continuation<? super TermsData> continuation);

    @GET
    Object FlutterError(@Url String str, Continuation<? super TermsDetailData> continuation);

    @GET
    Object IsEnabledMessage(@Url String str, Continuation<? super TermsData> continuation);

    @POST
    Object IsEnabledMessageCompanion(@Url String str, @Body TermsAccordance termsAccordance, Continuation<? super Unit> continuation);
}
