package br.com.xp.push.summary.domain;

import br.com.xp.push.summary.domain.PushSummaryContract;
import br.com.xp.push.summary.domain.model.PendingItem;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J/\u0010\r\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\t0\b2\u0006\u0010\u0003\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0011"}, d2 = {"Lbr/com/xp/push/summary/domain/PushSummaryInteractor;", "Lbr/com/xp/push/summary/domain/PushSummaryContract$IInteractor;", "Lbr/com/xp/push/summary/domain/PushSummaryContract$IRepository;", "p0", "", "p1", "<init>", "(Lbr/com/xp/push/summary/domain/PushSummaryContract$IRepository;Ljava/lang/String;)V", "Lio/reactivex/Single;", "Lkotlin/Pair;", "", "", "Lbr/com/xp/push/summary/domain/model/PendingItem;", "IsEnabledMessageCompanion", "(Ljava/lang/String;)Lio/reactivex/Single;", "ColorUtils", "Lbr/com/xp/push/summary/domain/PushSummaryContract$IRepository;", "Ljava/lang/String;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PushSummaryInteractor implements PushSummaryContract.IInteractor {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final PushSummaryContract.IRepository IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final String FlutterError;

    @Inject
    public PushSummaryInteractor(PushSummaryContract.IRepository iRepository, @Named(IsEnabledMessage = "BaseUrl") String str) {
        Intrinsics.checkNotNullParameter(iRepository, "");
        Intrinsics.checkNotNullParameter(str, "");
        this.IsEnabledMessageCompanion = iRepository;
        this.FlutterError = str;
    }

    private static final Pair IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 93;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (Pair) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Pair pair = (Pair) function1.invoke(obj);
        int i3 = 38 / 0;
        return pair;
    }

    @Override // br.com.xp.push.summary.domain.PushSummaryContract.IInteractor
    public final Single<Pair<Integer, List<PendingItem>>> IsEnabledMessageCompanion(String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        PushSummaryContract.IRepository iRepository = this.IsEnabledMessageCompanion;
        String str = this.FlutterError;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(p0);
        Single<Response<List<PendingItem>>> singleColorUtils = iRepository.ColorUtils(sb.toString());
        final Function1 function1 = new Function1() { // from class: br.com.xp.push.summary.domain.PushSummaryInteractor$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 35;
                ColorUtilsCompanion = i3 % 128;
                Response response = (Response) obj;
                if (i3 % 2 != 0) {
                    return PushSummaryInteractor.m388$r8$lambda$upHTGMXYYXpPnmP6D0l_LF5qYk(response);
                }
                PushSummaryInteractor.m388$r8$lambda$upHTGMXYYXpPnmP6D0l_LF5qYk(response);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Single map = singleColorUtils.map(new Function() { // from class: br.com.xp.push.summary.domain.PushSummaryInteractor$$ExternalSyntheticLambda1
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 69;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 == 0) {
                    PushSummaryInteractor.m387$r8$lambda$fo5iIwM9GtMXjPYFejmWsEurI(function1, obj);
                    throw null;
                }
                Pair pairM387$r8$lambda$fo5iIwM9GtMXjPYFejmWsEurI = PushSummaryInteractor.m387$r8$lambda$fo5iIwM9GtMXjPYFejmWsEurI(function1, obj);
                int i4 = IsEnabledMessage + 105;
                FlutterError = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 69 / 0;
                }
                return pairM387$r8$lambda$fo5iIwM9GtMXjPYFejmWsEurI;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = FlutterError + 49;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    private static final Pair ColorUtilsCompanion(Response response) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(response, "");
        int iCode = response.rawResponse.code();
        List listEmptyList = (List) response.body;
        if (listEmptyList == null) {
            int i2 = FlutterError + 5;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                listEmptyList = CollectionsKt.emptyList();
                int i3 = 24 / 0;
            } else {
                listEmptyList = CollectionsKt.emptyList();
            }
            int i4 = IsEnabledMessage + 91;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 2 % 5;
            }
        }
        return new Pair(Integer.valueOf(iCode), listEmptyList);
    }

    /* JADX INFO: renamed from: $r8$lambda$upHTGMXYYXp-PnmP6D0l_LF5qYk, reason: not valid java name */
    public static /* synthetic */ Pair m388$r8$lambda$upHTGMXYYXpPnmP6D0l_LF5qYk(Response response) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 43;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion(response);
        }
        ColorUtilsCompanion(response);
        throw null;
    }

    /* JADX INFO: renamed from: $r8$lambda$fo5iIwM9Gt-MXjPY-FejmWsEurI, reason: not valid java name */
    public static /* synthetic */ Pair m387$r8$lambda$fo5iIwM9GtMXjPYFejmWsEurI(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 115;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Pair pairIsEnabledMessage = IsEnabledMessage(function1, obj);
        int i4 = IsEnabledMessage + 93;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return pairIsEnabledMessage;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
