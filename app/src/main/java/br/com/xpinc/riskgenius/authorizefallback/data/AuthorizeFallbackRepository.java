package br.com.xpinc.riskgenius.authorizefallback.data;

import io.reactivex.Completable;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J.\u0010\b\u001a\u00020\u00072\u001d\u0010\u0006\u001a\u0019\u0012\u0004\u0012\u00020\u0003\u0012\u000b\u0012\t\u0018\u00010\u0001¢\u0006\u0002\b\u00040\u0002j\u0002`\u0005H&¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/xpinc/riskgenius/authorizefallback/data/AuthorizeFallbackRepository;", "", "", "", "Lkotlin/jvm/JvmSuppressWildcards;", "Lbr/com/xpinc/riskgenius/authorize/domain/model/exceptions/AuthorizeRequestBody;", "p0", "Lio/reactivex/Completable;", "IsEnabledMessageCompanion", "(Ljava/util/Map;)Lio/reactivex/Completable;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface AuthorizeFallbackRepository {
    Completable IsEnabledMessageCompanion(Map<String, Object> p0);
}
