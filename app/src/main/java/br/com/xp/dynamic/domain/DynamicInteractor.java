package br.com.xp.dynamic.domain;

import br.com.xp.dynamic.data.model.DynamicResponse;
import br.com.xp.dynamic.domain.DynamicContract;
import br.com.xp.dynamic.mapper.DynamicMapperKt;
import io.reactivex.Flowable;
import io.reactivex.functions.Function;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Response;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J3\u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00028\u00000\u000b0\n\"\b\b\u0000\u0010\u0007*\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011"}, d2 = {"Lbr/com/xp/dynamic/domain/DynamicInteractor;", "Lbr/com/xp/dynamic/domain/DynamicContract$IInteractor;", "Lbr/com/xp/dynamic/domain/DynamicContract$IRepository;", "dynamicRepository", "<init>", "(Lbr/com/xp/dynamic/domain/DynamicContract$IRepository;)V", "Lbr/com/xp/dynamic/data/model/DynamicResponse;", "T", "", "url", "Lio/reactivex/Flowable;", "Lkotlin/Pair;", "", "getDynamicView", "(Ljava/lang/String;)Lio/reactivex/Flowable;", "Lbr/com/xp/dynamic/domain/DynamicContract$IRepository;", "getDynamicRepository", "()Lbr/com/xp/dynamic/domain/DynamicContract$IRepository;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class DynamicInteractor implements DynamicContract.IInteractor {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final DynamicContract.IRepository dynamicRepository;

    @Inject
    public DynamicInteractor(DynamicContract.IRepository iRepository) {
        Intrinsics.checkNotNullParameter(iRepository, "");
        this.dynamicRepository = iRepository;
    }

    private static final Pair getDynamicView$lambda$1(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 105;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Pair pair = (Pair) function1.invoke(obj);
        int i4 = FlutterError + 51;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return pair;
    }

    @Override // br.com.xp.dynamic.domain.DynamicContract.IInteractor
    public <T extends DynamicResponse> Flowable<Pair<Integer, T>> getDynamicView(String url) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(url, "");
        Flowable<Response<T>> dynamicView = this.dynamicRepository.getDynamicView(url);
        final Function1 function1 = new Function1() { // from class: br.com.xp.dynamic.domain.DynamicInteractor$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 93;
                ColorUtilsCompanion = i3 % 128;
                Response response = (Response) obj;
                if (i3 % 2 != 0) {
                    return DynamicInteractor.$r8$lambda$DTOUfkLaABxfpMunEsUHxYJ3ihc(response);
                }
                DynamicInteractor.$r8$lambda$DTOUfkLaABxfpMunEsUHxYJ3ihc(response);
                throw null;
            }
        };
        Flowable<Pair<Integer, T>> flowable = (Flowable<Pair<Integer, T>>) dynamicView.map(new Function() { // from class: br.com.xp.dynamic.domain.DynamicInteractor$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 73;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    DynamicInteractor.$r8$lambda$2TWelQiL_FEV1ZUc5xmH8xVhM1U(function1, obj);
                    throw null;
                }
                Pair pair$r8$lambda$2TWelQiL_FEV1ZUc5xmH8xVhM1U = DynamicInteractor.$r8$lambda$2TWelQiL_FEV1ZUc5xmH8xVhM1U(function1, obj);
                int i4 = ColorUtilsCompanion + 125;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 == 0) {
                    return pair$r8$lambda$2TWelQiL_FEV1ZUc5xmH8xVhM1U;
                }
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(flowable, "");
        int i2 = IsEnabledMessageCompanion + 87;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return flowable;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Pair getDynamicView$lambda$0(Response response) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 1;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(response, "");
            Pair<Integer, DynamicResponse> pairColorUtils = DynamicMapperKt.ColorUtils(response);
            Intrinsics.checkNotNull(pairColorUtils, "");
            return pairColorUtils;
        }
        Intrinsics.checkNotNullParameter(response, "");
        Intrinsics.checkNotNull(DynamicMapperKt.ColorUtils(response), "");
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final DynamicContract.IRepository getDynamicRepository() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 43;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        DynamicContract.IRepository iRepository = this.dynamicRepository;
        int i5 = i2 + 33;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 11 / 0;
        }
        return iRepository;
    }

    public static /* synthetic */ Pair $r8$lambda$DTOUfkLaABxfpMunEsUHxYJ3ihc(Response response) {
        int i = 2 % 2;
        int i2 = FlutterError + 63;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            getDynamicView$lambda$0(response);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Pair dynamicView$lambda$0 = getDynamicView$lambda$0(response);
        int i3 = FlutterError + 35;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 11 / 0;
        }
        return dynamicView$lambda$0;
    }

    public static /* synthetic */ Pair $r8$lambda$2TWelQiL_FEV1ZUc5xmH8xVhM1U(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 29;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Pair dynamicView$lambda$1 = getDynamicView$lambda$1(function1, obj);
        int i4 = FlutterError + 109;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return dynamicView$lambda$1;
        }
        throw null;
    }
}
