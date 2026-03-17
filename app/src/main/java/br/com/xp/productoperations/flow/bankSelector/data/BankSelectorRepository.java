package br.com.xp.productoperations.flow.bankSelector.data;

import br.com.xp.productoperations.redemption.data.model.BankAccount;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xp/productoperations/flow/bankSelector/data/BankSelectorRepository;", "Lbr/com/xp/productoperations/flow/bankSelector/data/IBankSelectorRepository;", "Lbr/com/xp/productoperations/flow/bankSelector/data/IBankSelectorCache;", "p0", "<init>", "(Lbr/com/xp/productoperations/flow/bankSelector/data/IBankSelectorCache;)V", "Lio/reactivex/Single;", "", "Lbr/com/xp/productoperations/redemption/data/model/BankAccount;", "IsEnabledMessageCompanion", "()Lio/reactivex/Single;", "FlutterError", "Lbr/com/xp/productoperations/flow/bankSelector/data/IBankSelectorCache;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BankSelectorRepository implements IBankSelectorRepository {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final IBankSelectorCache ColorUtilsCompanion;

    @Inject
    public BankSelectorRepository(IBankSelectorCache iBankSelectorCache) {
        Intrinsics.checkNotNullParameter(iBankSelectorCache, "");
        this.ColorUtilsCompanion = iBankSelectorCache;
    }

    private static final List ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 55;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        List list = (List) function1.invoke(obj);
        int i4 = IsEnabledMessageCompanion + 35;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    private static final List FlutterError(List list) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 117;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(list, "");
            return CollectionsKt.toList(list);
        }
        Intrinsics.checkNotNullParameter(list, "");
        CollectionsKt.toList(list);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Single<List<BankAccount>> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        Single<List<BankAccount>> singleColorUtilsCompanion = this.ColorUtilsCompanion.ColorUtilsCompanion();
        final Function1 function1 = new Function1() { // from class: br.com.xp.productoperations.flow.bankSelector.data.BankSelectorRepository$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 97;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                List list$r8$lambda$zSa7goBNK1PxiYtwEOLmNt2QeLk = BankSelectorRepository.$r8$lambda$zSa7goBNK1PxiYtwEOLmNt2QeLk((List) obj);
                int i5 = ColorUtilsCompanion + 31;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    return list$r8$lambda$zSa7goBNK1PxiYtwEOLmNt2QeLk;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Single map = singleColorUtilsCompanion.map(new Function() { // from class: br.com.xp.productoperations.flow.bankSelector.data.BankSelectorRepository$$ExternalSyntheticLambda1
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 87;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                List listM291$r8$lambda$D2Crm1gBfdE4E8LidQXBXVy4sE = BankSelectorRepository.m291$r8$lambda$D2Crm1gBfdE4E8LidQXBXVy4sE(function1, obj);
                if (i4 == 0) {
                    int i5 = 39 / 0;
                }
                return listM291$r8$lambda$D2Crm1gBfdE4E8LidQXBXVy4sE;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = IsEnabledMessageCompanion + 39;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return map;
        }
        throw null;
    }

    public static /* synthetic */ List $r8$lambda$zSa7goBNK1PxiYtwEOLmNt2QeLk(List list) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 91;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError(list);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        List listFlutterError = FlutterError(list);
        int i3 = IsEnabledMessageCompanion + 67;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return listFlutterError;
    }

    /* JADX INFO: renamed from: $r8$lambda$D2C-rm1gBfdE4E8LidQXBXVy4sE, reason: not valid java name */
    public static /* synthetic */ List m291$r8$lambda$D2Crm1gBfdE4E8LidQXBXVy4sE(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 99;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        List listColorUtilsCompanion = ColorUtilsCompanion(function1, obj);
        int i4 = IsEnabledMessageCompanion + 115;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return listColorUtilsCompanion;
    }
}
