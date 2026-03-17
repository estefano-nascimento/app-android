package br.com.xp.dynamic.data;

import br.com.xp.dynamic.data.model.DynamicResponse;
import br.com.xp.dynamic.data.service.DynamicService;
import br.com.xp.dynamic.domain.DynamicContract;
import io.reactivex.Flowable;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Response;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J-\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n0\t\"\b\b\u0000\u0010\u0007*\u00020\u00062\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00028\u0004X\u0084\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e"}, d2 = {"Lbr/com/xp/dynamic/data/DynamicRepository;", "Lbr/com/xp/dynamic/domain/DynamicContract$IRepository;", "Lbr/com/xp/dynamic/data/service/DynamicService;", "p0", "<init>", "(Lbr/com/xp/dynamic/data/service/DynamicService;)V", "Lbr/com/xp/dynamic/data/model/DynamicResponse;", "T", "", "Lio/reactivex/Flowable;", "Lretrofit2/Response;", "getDynamicView", "(Ljava/lang/String;)Lio/reactivex/Flowable;", "ColorUtilsCompanion", "Lbr/com/xp/dynamic/data/service/DynamicService;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class DynamicRepository implements DynamicContract.IRepository {
    private static int ColorUtils = 1;
    private static int FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final DynamicService FlutterError;

    @Inject
    public DynamicRepository(DynamicService dynamicService) {
        Intrinsics.checkNotNullParameter(dynamicService, "");
        this.FlutterError = dynamicService;
    }

    @Override // br.com.xp.dynamic.domain.DynamicContract.IRepository
    public <T extends DynamicResponse> Flowable<Response<T>> getDynamicView(String p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 101;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Flowable<Response<T>> flowable = (Flowable<Response<T>>) this.FlutterError.FlutterError(p0);
        Intrinsics.checkNotNull(flowable, "");
        int i4 = FlutterError + 29;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return flowable;
    }
}
