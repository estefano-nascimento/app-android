package br.com.xp.push.summary.data;

import br.com.xp.push.summary.data.service.PushSummaryService;
import br.com.xp.push.summary.domain.PushSummaryContract;
import br.com.xp.push.summary.domain.model.PendingItem;
import io.reactivex.Single;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\b0\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e"}, d2 = {"Lbr/com/xp/push/summary/data/PushSummaryRepository;", "Lbr/com/xp/push/summary/domain/PushSummaryContract$IRepository;", "Lbr/com/xp/push/summary/data/service/PushSummaryService;", "p0", "<init>", "(Lbr/com/xp/push/summary/data/service/PushSummaryService;)V", "", "Lio/reactivex/Single;", "Lretrofit2/Response;", "", "Lbr/com/xp/push/summary/domain/model/PendingItem;", "ColorUtils", "(Ljava/lang/String;)Lio/reactivex/Single;", "FlutterError", "Lbr/com/xp/push/summary/data/service/PushSummaryService;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PushSummaryRepository implements PushSummaryContract.IRepository {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final PushSummaryService ColorUtils;

    @Inject
    public PushSummaryRepository(PushSummaryService pushSummaryService) {
        Intrinsics.checkNotNullParameter(pushSummaryService, "");
        this.ColorUtils = pushSummaryService;
    }

    @Override // br.com.xp.push.summary.domain.PushSummaryContract.IRepository
    public final Single<Response<List<PendingItem>>> ColorUtils(String p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 13;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single<Response<List<PendingItem>>> singleColorUtils = this.ColorUtils.ColorUtils(p0);
        int i4 = ColorUtils + 21;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return singleColorUtils;
    }
}
