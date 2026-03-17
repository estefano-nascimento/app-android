package br.com.xp.push.pendingItem.fragments.rolloutOrder.domain;

import android.content.SharedPreferences;
import br.com.xp.push.pendingItem.fragments.rolloutOrder.domain.RolloutOrderViewContract;
import br.com.xp.push.summary.domain.model.PendingRolloutOrderItem;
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
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B#\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ9\u0010\u000e\u001a$\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r*\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b0\u000b0\n2\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u000e\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0013R\u0014\u0010\u0010\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0014"}, d2 = {"Lbr/com/xp/push/pendingItem/fragments/rolloutOrder/domain/RolloutOrderViewInteractor;", "Lbr/com/xp/push/pendingItem/fragments/rolloutOrder/domain/RolloutOrderViewContract$IInteractor;", "Lbr/com/xp/push/pendingItem/fragments/rolloutOrder/domain/RolloutOrderViewContract$IRepository;", "p0", "Landroid/content/SharedPreferences;", "p1", "", "p2", "<init>", "(Lbr/com/xp/push/pendingItem/fragments/rolloutOrder/domain/RolloutOrderViewContract$IRepository;Landroid/content/SharedPreferences;Ljava/lang/String;)V", "Lio/reactivex/Single;", "Lkotlin/Pair;", "", "Lbr/com/xp/push/summary/domain/model/PendingRolloutOrderItem;", "IsEnabledMessageCompanion", "(Ljava/lang/String;)Lio/reactivex/Single;", "ColorUtils", "Lbr/com/xp/push/pendingItem/fragments/rolloutOrder/domain/RolloutOrderViewContract$IRepository;", "ColorUtilsCompanion", "Landroid/content/SharedPreferences;", "Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RolloutOrderViewInteractor implements RolloutOrderViewContract.IInteractor {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final RolloutOrderViewContract.IRepository ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final String ColorUtils;
    private final SharedPreferences IsEnabledMessageCompanion;

    @Inject
    public RolloutOrderViewInteractor(RolloutOrderViewContract.IRepository iRepository, SharedPreferences sharedPreferences, @Named(IsEnabledMessage = "BaseUrl") String str) {
        Intrinsics.checkNotNullParameter(iRepository, "");
        Intrinsics.checkNotNullParameter(sharedPreferences, "");
        Intrinsics.checkNotNullParameter(str, "");
        this.ColorUtilsCompanion = iRepository;
        this.IsEnabledMessageCompanion = sharedPreferences;
        this.ColorUtils = str;
    }

    private static final Pair ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 67;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Pair pair = (Pair) function1.invoke(obj);
        int i4 = FlutterError + 101;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 41 / 0;
        }
        return pair;
    }

    @Override // br.com.xp.push.pendingItem.fragments.rolloutOrder.domain.RolloutOrderViewContract.IInteractor
    public final Single<Pair<Integer, PendingRolloutOrderItem>> IsEnabledMessageCompanion(String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        RolloutOrderViewContract.IRepository iRepository = this.ColorUtilsCompanion;
        String str = this.ColorUtils;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(p0);
        Single<Response<PendingRolloutOrderItem>> singleColorUtilsCompanion = iRepository.ColorUtilsCompanion(sb.toString());
        final Function1 function1 = new Function1() { // from class: br.com.xp.push.pendingItem.fragments.rolloutOrder.domain.RolloutOrderViewInteractor$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 85;
                ColorUtils = i3 % 128;
                Response response = (Response) obj;
                if (i3 % 2 == 0) {
                    return RolloutOrderViewInteractor.$r8$lambda$uHvxSgyaT4WIANwVuepHWZppIDM(response);
                }
                RolloutOrderViewInteractor.$r8$lambda$uHvxSgyaT4WIANwVuepHWZppIDM(response);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Single map = singleColorUtilsCompanion.map(new Function() { // from class: br.com.xp.push.pendingItem.fragments.rolloutOrder.domain.RolloutOrderViewInteractor$$ExternalSyntheticLambda1
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 109;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Pair pair$r8$lambda$rbbQaRdx91n62n6uniOuJOSw8z0 = RolloutOrderViewInteractor.$r8$lambda$rbbQaRdx91n62n6uniOuJOSw8z0(function1, obj);
                int i5 = FlutterError + 19;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    return pair$r8$lambda$rbbQaRdx91n62n6uniOuJOSw8z0;
                }
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = FlutterError + 125;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return map;
        }
        throw null;
    }

    private static final Pair ColorUtilsCompanion(Response response) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(response, "");
        Pair pairAccess$toPendingOrderPair = RolloutOrderViewInteractorKt.access$toPendingOrderPair(response);
        int i4 = IsEnabledMessage + 13;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return pairAccess$toPendingOrderPair;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Pair $r8$lambda$uHvxSgyaT4WIANwVuepHWZppIDM(Response response) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 35;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion(response);
        }
        ColorUtilsCompanion(response);
        throw null;
    }

    public static /* synthetic */ Pair $r8$lambda$rbbQaRdx91n62n6uniOuJOSw8z0(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 121;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion(function1, obj);
            throw null;
        }
        Pair pairColorUtilsCompanion = ColorUtilsCompanion(function1, obj);
        int i3 = IsEnabledMessage + 69;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            return pairColorUtilsCompanion;
        }
        throw null;
    }
}
