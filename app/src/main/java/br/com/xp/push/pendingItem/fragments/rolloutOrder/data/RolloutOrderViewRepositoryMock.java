package br.com.xp.push.pendingItem.fragments.rolloutOrder.data;

import android.content.Context;
import br.com.xp.push.pendingItem.fragments.rolloutOrder.domain.RolloutOrderViewContract;
import br.com.xp.push.summary.domain.model.PendingRolloutOrderItem;
import br.com.xp.shared.extensions.ContextExtensionKt;
import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.Moshi;
import io.reactivex.Single;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Response;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t2\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011"}, d2 = {"Lbr/com/xp/push/pendingItem/fragments/rolloutOrder/data/RolloutOrderViewRepositoryMock;", "Lbr/com/xp/push/pendingItem/fragments/rolloutOrder/domain/RolloutOrderViewContract$IRepository;", "Landroid/content/Context;", "p0", "Lcom/squareup/moshi/Moshi;", "p1", "<init>", "(Landroid/content/Context;Lcom/squareup/moshi/Moshi;)V", "", "Lio/reactivex/Single;", "Lretrofit2/Response;", "Lbr/com/xp/push/summary/domain/model/PendingRolloutOrderItem;", "ColorUtilsCompanion", "(Ljava/lang/String;)Lio/reactivex/Single;", "FlutterError", "Landroid/content/Context;", "ColorUtils", "Lcom/squareup/moshi/Moshi;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RolloutOrderViewRepositoryMock implements RolloutOrderViewContract.IRepository {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Moshi IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Context ColorUtils;

    @Inject
    public RolloutOrderViewRepositoryMock(Context context, Moshi moshi) {
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(moshi, "");
        this.ColorUtils = context;
        this.IsEnabledMessage = moshi;
    }

    @Override // br.com.xp.push.pendingItem.fragments.rolloutOrder.domain.RolloutOrderViewContract.IRepository
    public final Single<Response<PendingRolloutOrderItem>> ColorUtilsCompanion(String p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 71;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        JsonAdapter jsonAdapterAdapter = this.IsEnabledMessage.adapter(PendingRolloutOrderItem.class);
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "");
        Single<Response<PendingRolloutOrderItem>> singleJust = Single.just(Response.ColorUtilsCompanion(jsonAdapterAdapter.fromJson(ContextExtensionKt.ColorUtils(this.ColorUtils, "push_rollout_edit_order.json"))));
        Intrinsics.checkNotNullExpressionValue(singleJust, "");
        int i4 = IsEnabledMessage + 9;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return singleJust;
    }
}
