package br.com.xp.push.pendingItem.fragments.order.domain;

import br.com.xp.push.pendingItem.fragments.order.domain.OrderViewContract;
import br.com.xp.push.summary.domain.model.PendingOrderItem;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J9\u0010\f\u001a$\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t0\t0\b2\u0006\u0010\u0003\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u000e\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012"}, d2 = {"Lbr/com/xp/push/pendingItem/fragments/order/domain/OrderViewInteractor;", "Lbr/com/xp/push/pendingItem/fragments/order/domain/OrderViewContract$IInteractor;", "Lbr/com/xp/push/pendingItem/fragments/order/domain/OrderViewContract$IRepository;", "p0", "", "p1", "<init>", "(Lbr/com/xp/push/pendingItem/fragments/order/domain/OrderViewContract$IRepository;Ljava/lang/String;)V", "Lio/reactivex/Single;", "Lkotlin/Pair;", "", "Lbr/com/xp/push/summary/domain/model/PendingOrderItem;", "IsEnabledMessage", "(Ljava/lang/String;)Lio/reactivex/Single;", "ColorUtilsCompanion", "Lbr/com/xp/push/pendingItem/fragments/order/domain/OrderViewContract$IRepository;", "IsEnabledMessageCompanion", "ColorUtils", "Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class OrderViewInteractor implements OrderViewContract.IInteractor {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final String ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final OrderViewContract.IRepository IsEnabledMessageCompanion;

    @Inject
    public OrderViewInteractor(OrderViewContract.IRepository iRepository, @Named(IsEnabledMessage = "BaseUrl") String str) {
        Intrinsics.checkNotNullParameter(iRepository, "");
        Intrinsics.checkNotNullParameter(str, "");
        this.IsEnabledMessageCompanion = iRepository;
        this.ColorUtilsCompanion = str;
    }

    private static final Pair IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 23;
        FlutterError = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Pair pair = (Pair) function1.invoke(obj);
        int i3 = IsEnabledMessage + 117;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            return pair;
        }
        obj2.hashCode();
        throw null;
    }

    @Override // br.com.xp.push.pendingItem.fragments.order.domain.OrderViewContract.IInteractor
    public final Single<Pair<Integer, PendingOrderItem>> IsEnabledMessage(String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        OrderViewContract.IRepository iRepository = this.IsEnabledMessageCompanion;
        String str = this.ColorUtilsCompanion;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(p0);
        Single<Response<PendingOrderItem>> singleColorUtilsCompanion = iRepository.ColorUtilsCompanion(sb.toString());
        final Function1 function1 = new Function1() { // from class: br.com.xp.push.pendingItem.fragments.order.domain.OrderViewInteractor$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 79;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Pair pairM363$r8$lambda$LJOb5n7R_kEAb6gKUWvL6xcODw = OrderViewInteractor.m363$r8$lambda$LJOb5n7R_kEAb6gKUWvL6xcODw((Response) obj);
                int i5 = ColorUtils + 5;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return pairM363$r8$lambda$LJOb5n7R_kEAb6gKUWvL6xcODw;
            }
        };
        Single map = singleColorUtilsCompanion.map(new Function() { // from class: br.com.xp.push.pendingItem.fragments.order.domain.OrderViewInteractor$$ExternalSyntheticLambda1
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 41;
                IsEnabledMessage = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 != 0) {
                    OrderViewInteractor.m362$r8$lambda$Jw260EWk6ZWP51W5aTGt6HreyM(function1, obj);
                    throw null;
                }
                Pair pairM362$r8$lambda$Jw260EWk6ZWP51W5aTGt6HreyM = OrderViewInteractor.m362$r8$lambda$Jw260EWk6ZWP51W5aTGt6HreyM(function1, obj);
                int i4 = IsEnabledMessage + 77;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    return pairM362$r8$lambda$Jw260EWk6ZWP51W5aTGt6HreyM;
                }
                obj2.hashCode();
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = FlutterError + 121;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 54 / 0;
        }
        return map;
    }

    private static final Pair IsEnabledMessage(Response response) {
        int i = 2 % 2;
        int i2 = FlutterError + 73;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(response, "");
        Pair pairAccess$toPendingOrderPair = OrderViewInteractorKt.access$toPendingOrderPair(response);
        int i4 = FlutterError + 67;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return pairAccess$toPendingOrderPair;
    }

    /* JADX INFO: renamed from: $r8$lambda$LJOb-5n7R_kEAb6gKUWvL6xcODw, reason: not valid java name */
    public static /* synthetic */ Pair m363$r8$lambda$LJOb5n7R_kEAb6gKUWvL6xcODw(Response response) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 123;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Pair pairIsEnabledMessage = IsEnabledMessage(response);
        int i4 = FlutterError + 47;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return pairIsEnabledMessage;
        }
        throw null;
    }

    /* JADX INFO: renamed from: $r8$lambda$Jw260EWk6Z-WP51W5aTGt6HreyM, reason: not valid java name */
    public static /* synthetic */ Pair m362$r8$lambda$Jw260EWk6ZWP51W5aTGt6HreyM(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 39;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Pair pairIsEnabledMessageCompanion = IsEnabledMessageCompanion(function1, obj);
        int i4 = FlutterError + 57;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return pairIsEnabledMessageCompanion;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
