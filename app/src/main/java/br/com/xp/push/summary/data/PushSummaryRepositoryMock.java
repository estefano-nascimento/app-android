package br.com.xp.push.summary.data;

import android.content.Context;
import br.com.xp.push.summary.domain.PushSummaryContract;
import br.com.xp.push.summary.domain.model.PendingItem;
import br.com.xp.shared.extensions.ContextExtensionKt;
import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.Moshi;
import com.squareup.moshi.Types;
import io.reactivex.Single;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Response;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J)\u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n0\t2\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xp/push/summary/data/PushSummaryRepositoryMock;", "Lbr/com/xp/push/summary/domain/PushSummaryContract$IRepository;", "Landroid/content/Context;", "p0", "Lcom/squareup/moshi/Moshi;", "p1", "<init>", "(Landroid/content/Context;Lcom/squareup/moshi/Moshi;)V", "", "Lio/reactivex/Single;", "Lretrofit2/Response;", "", "Lbr/com/xp/push/summary/domain/model/PendingItem;", "ColorUtils", "(Ljava/lang/String;)Lio/reactivex/Single;", "IsEnabledMessageCompanion", "Landroid/content/Context;", "ColorUtilsCompanion", "IsEnabledMessage", "Lcom/squareup/moshi/Moshi;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PushSummaryRepositoryMock implements PushSummaryContract.IRepository {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Moshi FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Context ColorUtilsCompanion;

    @Inject
    public PushSummaryRepositoryMock(Context context, Moshi moshi) {
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(moshi, "");
        this.ColorUtilsCompanion = context;
        this.FlutterError = moshi;
    }

    @Override // br.com.xp.push.summary.domain.PushSummaryContract.IRepository
    public final Single<Response<List<PendingItem>>> ColorUtils(String p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 53;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        JsonAdapter jsonAdapterAdapter = this.FlutterError.adapter(Types.newParameterizedType(List.class, PendingItem.class));
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "");
        Single<Response<List<PendingItem>>> singleJust = Single.just(Response.ColorUtilsCompanion(jsonAdapterAdapter.fromJson(ContextExtensionKt.ColorUtils(this.ColorUtilsCompanion, "push_pending_list.json"))));
        Intrinsics.checkNotNullExpressionValue(singleJust, "");
        int i4 = ColorUtilsCompanion + 89;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 57 / 0;
        }
        return singleJust;
    }
}
