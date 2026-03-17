package br.com.xpinc.riskgenius.authorize.data;

import br.com.xpinc.riskgenius.authorize.data.service.AuthorizeApi;
import br.com.xpinc.riskgenius.authorize.domain.model.exceptions.RiskGeniusOfflineException;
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
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J.\u0010\f\u001a\u00020\u000b2\u001d\u0010\u0003\u001a\u0019\u0012\u0004\u0012\u00020\u0007\u0012\u000b\u0012\t\u0018\u00010\b¢\u0006\u0002\b\t0\u0006j\u0002`\nH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000e"}, d2 = {"Lbr/com/xpinc/riskgenius/authorize/data/AuthorizeRepositoryImpl;", "Lbr/com/xpinc/riskgenius/authorize/data/AuthorizeRepository;", "Lbr/com/xpinc/riskgenius/authorize/data/service/AuthorizeApi;", "p0", "<init>", "(Lbr/com/xpinc/riskgenius/authorize/data/service/AuthorizeApi;)V", "", "", "", "Lkotlin/jvm/JvmSuppressWildcards;", "Lbr/com/xpinc/riskgenius/authorize/domain/model/exceptions/AuthorizeRequestBody;", "Lio/reactivex/Completable;", "IsEnabledMessage", "(Ljava/util/Map;)Lio/reactivex/Completable;", "Lbr/com/xpinc/riskgenius/authorize/data/service/AuthorizeApi;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AuthorizeRepositoryImpl implements AuthorizeRepository {
    private static int ColorUtils = 1;
    private static int FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final AuthorizeApi IsEnabledMessageCompanion;

    public AuthorizeRepositoryImpl(AuthorizeApi authorizeApi) {
        Intrinsics.checkNotNullParameter(authorizeApi, "");
        this.IsEnabledMessageCompanion = authorizeApi;
    }

    private static final Response IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (Response) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        throw null;
    }

    @Override // br.com.xpinc.riskgenius.authorize.data.AuthorizeRepository
    public final Completable IsEnabledMessage(Map<String, Object> p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single<Response<ResponseBody>> singleFlutterError = this.IsEnabledMessageCompanion.FlutterError(p0);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.riskgenius.authorize.data.AuthorizeRepositoryImpl$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) throws RiskGeniusOfflineException, RiskGeniusNotAuthorizedRequestException {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 49;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Response responseColorUtilsCompanion = AuthorizeRepositoryImpl.ColorUtilsCompanion((Response) obj);
                int i5 = ColorUtilsCompanion + 115;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    return responseColorUtilsCompanion;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Completable completableIgnoreElement = singleFlutterError.map(new Function() { // from class: br.com.xpinc.riskgenius.authorize.data.AuthorizeRepositoryImpl$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 7;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Response responseFlutterError = AuthorizeRepositoryImpl.FlutterError(function1, obj);
                int i5 = ColorUtilsCompanion + 79;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return responseFlutterError;
            }
        }).ignoreElement();
        Intrinsics.checkNotNullExpressionValue(completableIgnoreElement, "");
        int i2 = FlutterError + 99;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return completableIgnoreElement;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Response FlutterError(Response response) throws RiskGeniusOfflineException, RiskGeniusNotAuthorizedRequestException {
        int i = 2 % 2;
        int i2 = FlutterError + 17;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(response, "");
        int iCode = response.rawResponse.code();
        if (StatusCodeHandlerKt.ColorUtilsCompanion(iCode)) {
            return response;
        }
        if (!StatusCodeHandlerKt.IsEnabledMessage(iCode)) {
            throw new RiskGeniusOfflineException(iCode);
        }
        RiskGeniusNotAuthorizedRequestException riskGeniusNotAuthorizedRequestException = new RiskGeniusNotAuthorizedRequestException();
        int i4 = ColorUtils + 43;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        throw riskGeniusNotAuthorizedRequestException;
    }

    public static /* synthetic */ Response FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 41;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Response responseIsEnabledMessage = IsEnabledMessage(function1, obj);
        if (i3 == 0) {
            int i4 = 34 / 0;
        }
        int i5 = FlutterError + 11;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return responseIsEnabledMessage;
    }

    public static /* synthetic */ Response ColorUtilsCompanion(Response response) throws RiskGeniusOfflineException, RiskGeniusNotAuthorizedRequestException {
        int i = 2 % 2;
        int i2 = FlutterError + 9;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError(response);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Response responseFlutterError = FlutterError(response);
        int i3 = FlutterError + 13;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 83 / 0;
        }
        return responseFlutterError;
    }
}
