package br.com.xp.productoperations.terms.domain;

import br.com.xp.productoperations.acquisition.data.service.model.mapper.InvestmentMapperKt;
import br.com.xp.productoperations.terms.data.service.model.InvestmentTermResponse;
import br.com.xp.productoperations.terms.domain.TermsWebViewContract;
import br.com.xp.productoperations.terms.domain.model.InvestmentTerm;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J)\u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n0\t2\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\b0\t2\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0012"}, d2 = {"Lbr/com/xp/productoperations/terms/domain/TermsWebViewInteractor;", "Lbr/com/xp/productoperations/terms/domain/TermsWebViewContract$IInteractor;", "Lbr/com/xp/productoperations/terms/domain/TermsWebViewContract$IRepository;", "p0", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "p1", "<init>", "(Lbr/com/xp/productoperations/terms/domain/TermsWebViewContract$IRepository;Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;)V", "", "Lio/reactivex/Single;", "Lkotlin/Pair;", "", "Lbr/com/xp/productoperations/terms/domain/model/InvestmentTerm;", "IsEnabledMessage", "(Ljava/lang/String;)Lio/reactivex/Single;", "FlutterError", "ColorUtils", "Lbr/com/xp/productoperations/terms/domain/TermsWebViewContract$IRepository;", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TermsWebViewInteractor implements TermsWebViewContract.IInteractor {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final TermsWebViewContract.IRepository FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final CustomerCache ColorUtilsCompanion;

    @Inject
    public TermsWebViewInteractor(TermsWebViewContract.IRepository iRepository, CustomerCache customerCache) {
        Intrinsics.checkNotNullParameter(iRepository, "");
        Intrinsics.checkNotNullParameter(customerCache, "");
        this.FlutterError = iRepository;
        this.ColorUtilsCompanion = customerCache;
    }

    private static final Pair ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 57;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Pair pair = (Pair) function1.invoke(obj);
        int i4 = IsEnabledMessage + 87;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return pair;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    @Override // br.com.xp.productoperations.terms.domain.TermsWebViewContract.IInteractor
    public final Single<Pair<Integer, InvestmentTerm>> IsEnabledMessage(String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single<Response<InvestmentTermResponse>> singleIsEnabledMessage = this.FlutterError.IsEnabledMessage(p0);
        final Function1 function1 = new Function1() { // from class: br.com.xp.productoperations.terms.domain.TermsWebViewInteractor$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 11;
                IsEnabledMessageCompanion = i3 % 128;
                Response response = (Response) obj;
                if (i3 % 2 == 0) {
                    TermsWebViewInteractor.$r8$lambda$81J0N10qTdUlo4Cf0jOKLv5Lt8A(response);
                    throw null;
                }
                Pair pair$r8$lambda$81J0N10qTdUlo4Cf0jOKLv5Lt8A = TermsWebViewInteractor.$r8$lambda$81J0N10qTdUlo4Cf0jOKLv5Lt8A(response);
                int i4 = IsEnabledMessageCompanion + 17;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return pair$r8$lambda$81J0N10qTdUlo4Cf0jOKLv5Lt8A;
            }
        };
        Single map = singleIsEnabledMessage.map(new Function() { // from class: br.com.xp.productoperations.terms.domain.TermsWebViewInteractor$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 25;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Pair pairM343$r8$lambda$o2SWpstStmVBfMaKM9ZnWkxS9s = TermsWebViewInteractor.m343$r8$lambda$o2SWpstStmVBfMaKM9ZnWkxS9s(function1, obj);
                int i5 = ColorUtilsCompanion + 33;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return pairM343$r8$lambda$o2SWpstStmVBfMaKM9ZnWkxS9s;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = ColorUtilsCompanion + 65;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    private static final Pair ColorUtilsCompanion(Response response) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 15;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(response, "");
        Pair<Integer, InvestmentTerm> pairColorUtils = InvestmentMapperKt.ColorUtils(response);
        int i4 = IsEnabledMessage + 93;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return pairColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.productoperations.terms.domain.TermsWebViewContract.IInteractor
    public final Single<String> FlutterError(String p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 83;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single<String> singleColorUtilsCompanion = this.FlutterError.ColorUtilsCompanion(p0);
        int i4 = ColorUtilsCompanion + 11;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 25 / 0;
        }
        return singleColorUtilsCompanion;
    }

    /* JADX INFO: renamed from: $r8$lambda$o2SWpstStmV-BfMaKM9ZnWkxS9s, reason: not valid java name */
    public static /* synthetic */ Pair m343$r8$lambda$o2SWpstStmVBfMaKM9ZnWkxS9s(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 119;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Pair pairColorUtils = ColorUtils(function1, obj);
        int i4 = ColorUtilsCompanion + 89;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return pairColorUtils;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ Pair $r8$lambda$81J0N10qTdUlo4Cf0jOKLv5Lt8A(Response response) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 115;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Pair pairColorUtilsCompanion = ColorUtilsCompanion(response);
        int i4 = IsEnabledMessage + 11;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return pairColorUtilsCompanion;
    }
}
