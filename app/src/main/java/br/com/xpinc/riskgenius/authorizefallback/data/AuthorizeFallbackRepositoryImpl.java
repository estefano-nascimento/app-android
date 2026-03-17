package br.com.xpinc.riskgenius.authorizefallback.data;

import br.com.xpinc.riskgenius.authorizefallback.data.service.AuthorizeFallbackApi;
import br.com.xpinc.riskgenius.authorizefallback.domain.model.RiskGeniusFallbackException;
import br.com.xpinc.riskgenius.library.retrofit.StatusCodeHandlerKt;
import br.com.xpinc.riskgenius.resource.exception.RiskGeniusNotAuthorizedRequestException;
import io.reactivex.Completable;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ResponseBody;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J.\u0010\f\u001a\u00020\u000b2\u001d\u0010\u0003\u001a\u0019\u0012\u0004\u0012\u00020\u0007\u0012\u000b\u0012\t\u0018\u00010\b¢\u0006\u0002\b\t0\u0006j\u0002`\nH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/riskgenius/authorizefallback/data/AuthorizeFallbackRepositoryImpl;", "Lbr/com/xpinc/riskgenius/authorizefallback/data/AuthorizeFallbackRepository;", "Lbr/com/xpinc/riskgenius/authorizefallback/data/service/AuthorizeFallbackApi;", "p0", "<init>", "(Lbr/com/xpinc/riskgenius/authorizefallback/data/service/AuthorizeFallbackApi;)V", "", "", "", "Lkotlin/jvm/JvmSuppressWildcards;", "Lbr/com/xpinc/riskgenius/authorize/domain/model/exceptions/AuthorizeRequestBody;", "Lio/reactivex/Completable;", "IsEnabledMessageCompanion", "(Ljava/util/Map;)Lio/reactivex/Completable;", "FlutterError", "Lbr/com/xpinc/riskgenius/authorizefallback/data/service/AuthorizeFallbackApi;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AuthorizeFallbackRepositoryImpl implements AuthorizeFallbackRepository {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final AuthorizeFallbackApi IsEnabledMessage;

    public AuthorizeFallbackRepositoryImpl(AuthorizeFallbackApi authorizeFallbackApi) {
        Intrinsics.checkNotNullParameter(authorizeFallbackApi, "");
        this.IsEnabledMessage = authorizeFallbackApi;
    }

    private static final Response ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 93;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Response response = (Response) function1.invoke(obj);
        int i3 = IsEnabledMessageCompanion + 83;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 1 / 0;
        }
        return response;
    }

    @Override // br.com.xpinc.riskgenius.authorizefallback.data.AuthorizeFallbackRepository
    public final Completable IsEnabledMessageCompanion(Map<String, Object> p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single<Response<ResponseBody>> singleColorUtils = this.IsEnabledMessage.ColorUtils(p0);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.riskgenius.authorizefallback.data.AuthorizeFallbackRepositoryImpl$$ExternalSyntheticLambda0
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) throws RiskGeniusFallbackException, RiskGeniusNotAuthorizedRequestException {
                int i2 = 2 % 2;
                int i3 = FlutterError + 5;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Response responseIsEnabledMessage = AuthorizeFallbackRepositoryImpl.IsEnabledMessage((Response) obj);
                if (i4 != 0) {
                    int i5 = 49 / 0;
                }
                int i6 = FlutterError + 49;
                IsEnabledMessage = i6 % 128;
                int i7 = i6 % 2;
                return responseIsEnabledMessage;
            }
        };
        Completable completableIgnoreElement = singleColorUtils.map(new Function() { // from class: br.com.xpinc.riskgenius.authorizefallback.data.AuthorizeFallbackRepositoryImpl$$ExternalSyntheticLambda1
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                Response responseColorUtils;
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 17;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    responseColorUtils = AuthorizeFallbackRepositoryImpl.ColorUtils(function1, obj);
                    int i4 = 15 / 0;
                } else {
                    responseColorUtils = AuthorizeFallbackRepositoryImpl.ColorUtils(function1, obj);
                }
                int i5 = IsEnabledMessageCompanion + 85;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return responseColorUtils;
            }
        }).ignoreElement();
        Intrinsics.checkNotNullExpressionValue(completableIgnoreElement, "");
        int i2 = ColorUtils + 93;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return completableIgnoreElement;
        }
        throw null;
    }

    private static final Response FlutterError(Response response) throws RiskGeniusFallbackException, RiskGeniusNotAuthorizedRequestException {
        int i = 2 % 2;
        int i2 = ColorUtils + 113;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(response, "");
            StatusCodeHandlerKt.FlutterError(response.rawResponse.code());
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(response, "");
        int iCode = response.rawResponse.code();
        if (!StatusCodeHandlerKt.FlutterError(iCode) && (!StatusCodeHandlerKt.ColorUtilsCompanion(iCode))) {
            if (StatusCodeHandlerKt.IsEnabledMessage(iCode)) {
                throw new RiskGeniusNotAuthorizedRequestException();
            }
            throw new RiskGeniusFallbackException(iCode);
        }
        int i3 = ColorUtils + 99;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return response;
    }

    public static /* synthetic */ Response ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 29;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Response responseColorUtilsCompanion = ColorUtilsCompanion(function1, obj);
        int i4 = ColorUtils + 9;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return responseColorUtilsCompanion;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ Response IsEnabledMessage(Response response) throws RiskGeniusFallbackException, RiskGeniusNotAuthorizedRequestException {
        int i = 2 % 2;
        int i2 = ColorUtils + 1;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Response responseFlutterError = FlutterError(response);
        int i4 = IsEnabledMessageCompanion + 1;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return responseFlutterError;
    }
}
