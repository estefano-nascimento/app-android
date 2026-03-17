package br.com.xpinc.riskgenius.authorizefallback.data.mock;

import br.com.xpinc.riskgenius.authorizefallback.data.AuthorizeFallbackRepository;
import io.reactivex.Completable;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\u000b\u001a\u00020\n2\u001d\u0010\t\u001a\u0019\u0012\u0004\u0012\u00020\u0005\u0012\u000b\u0012\t\u0018\u00010\u0006¢\u0006\u0002\b\u00070\u0004j\u0002`\bH\u0016¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/riskgenius/authorizefallback/data/mock/AuthorizeFallbackDecoration;", "Lbr/com/xpinc/riskgenius/authorizefallback/data/AuthorizeFallbackRepository;", "<init>", "()V", "", "", "", "Lkotlin/jvm/JvmSuppressWildcards;", "Lbr/com/xpinc/riskgenius/authorize/domain/model/exceptions/AuthorizeRequestBody;", "p0", "Lio/reactivex/Completable;", "IsEnabledMessageCompanion", "(Ljava/util/Map;)Lio/reactivex/Completable;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AuthorizeFallbackDecoration implements AuthorizeFallbackRepository {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    @Override // br.com.xpinc.riskgenius.authorizefallback.data.AuthorizeFallbackRepository
    public final Completable IsEnabledMessageCompanion(Map<String, Object> p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 99;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Completable completableComplete = Completable.complete();
        Intrinsics.checkNotNullExpressionValue(completableComplete, "");
        int i4 = ColorUtils + 9;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return completableComplete;
        }
        throw null;
    }
}
