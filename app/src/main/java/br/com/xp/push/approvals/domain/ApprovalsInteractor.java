package br.com.xp.push.approvals.domain;

import br.com.xp.notificationcenter.domain.model.CentralVersion;
import br.com.xp.push.approvals.domain.ApprovalsContract;
import br.com.xp.push.summary.domain.model.PendingItem;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\r\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\t0\bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xp/push/approvals/domain/ApprovalsInteractor;", "Lbr/com/xp/push/approvals/domain/ApprovalsContract$IInteractor;", "Lbr/com/xp/push/approvals/domain/ApprovalsContract$IRepository;", "p0", "Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;", "p1", "<init>", "(Lbr/com/xp/push/approvals/domain/ApprovalsContract$IRepository;Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;)V", "Lio/reactivex/Single;", "Lkotlin/Pair;", "", "", "Lbr/com/xp/push/summary/domain/model/PendingItem;", "ColorUtils", "()Lio/reactivex/Single;", "IsEnabledMessage", "Lbr/com/xp/push/approvals/domain/ApprovalsContract$IRepository;", "IsEnabledMessageCompanion", "FlutterError", "Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ApprovalsInteractor implements ApprovalsContract.IInteractor {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final FirebaseRemoteConfig IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final ApprovalsContract.IRepository IsEnabledMessageCompanion;

    @Inject
    public ApprovalsInteractor(ApprovalsContract.IRepository iRepository, FirebaseRemoteConfig firebaseRemoteConfig) {
        Intrinsics.checkNotNullParameter(iRepository, "");
        Intrinsics.checkNotNullParameter(firebaseRemoteConfig, "");
        this.IsEnabledMessageCompanion = iRepository;
        this.IsEnabledMessage = firebaseRemoteConfig;
    }

    private static final Pair ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 63;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Pair pair = (Pair) function1.invoke(obj);
        int i4 = ColorUtils + 51;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return pair;
        }
        throw null;
    }

    private static final Pair IsEnabledMessageCompanion(Response response) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 47;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(response, "");
        int iCode = response.rawResponse.code();
        List listEmptyList = (List) response.body;
        if (listEmptyList == null) {
            int i4 = ColorUtilsCompanion + 111;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            listEmptyList = CollectionsKt.emptyList();
        }
        return new Pair(Integer.valueOf(iCode), listEmptyList);
    }

    public final Single<Pair<Integer, List<PendingItem>>> ColorUtils() {
        int i = 2 % 2;
        ApprovalsContract.IRepository iRepository = this.IsEnabledMessageCompanion;
        CentralVersion.Companion companion = CentralVersion.INSTANCE;
        Single<Response<List<PendingItem>>> singleIsEnabledMessage = iRepository.IsEnabledMessage(CentralVersion.Companion.IsEnabledMessageCompanion((int) this.IsEnabledMessage.getLong("notification_center_apim_version")));
        final Function1 function1 = new Function1() { // from class: br.com.xp.push.approvals.domain.ApprovalsInteractor$$ExternalSyntheticLambda0
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 61;
                FlutterError = i3 % 128;
                Response response = (Response) obj;
                if (i3 % 2 != 0) {
                    return ApprovalsInteractor.$r8$lambda$XXXLonVBYM389lvyp4Z5Xn41gsI(response);
                }
                ApprovalsInteractor.$r8$lambda$XXXLonVBYM389lvyp4Z5Xn41gsI(response);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Single map = singleIsEnabledMessage.map(new Function() { // from class: br.com.xp.push.approvals.domain.ApprovalsInteractor$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 79;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Pair pairM348$r8$lambda$x6GcpZmhsm6Y2gUcQBzaGDwCo = ApprovalsInteractor.m348$r8$lambda$x6GcpZmhsm6Y2gUcQBzaGDwCo(function1, obj);
                int i5 = ColorUtilsCompanion + 75;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    return pairM348$r8$lambda$x6GcpZmhsm6Y2gUcQBzaGDwCo;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = ColorUtils + 117;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    /* JADX INFO: renamed from: $r8$lambda$x6-G-cpZmhsm6Y2gUcQBzaGDwCo, reason: not valid java name */
    public static /* synthetic */ Pair m348$r8$lambda$x6GcpZmhsm6Y2gUcQBzaGDwCo(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 111;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Pair pairColorUtilsCompanion = ColorUtilsCompanion(function1, obj);
        int i4 = ColorUtils + 13;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return pairColorUtilsCompanion;
    }

    public static /* synthetic */ Pair $r8$lambda$XXXLonVBYM389lvyp4Z5Xn41gsI(Response response) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 93;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion(response);
        }
        IsEnabledMessageCompanion(response);
        throw null;
    }
}
