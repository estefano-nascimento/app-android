package br.com.xpinc.preferencecenter.categories.data;

import br.com.xpinc.preferencecenter.categories.domain.model.PreferenceCenterCategoriesVO;
import br.com.xpinc.preferencecenter.categories.domain.model.PreferenceCenterPermitAllRequest;
import io.reactivex.Completable;
import io.reactivex.Single;
import kotlin.Metadata;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.PUT;
import retrofit2.http.Query;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u0000 \f2\u00020\u0001:\u0001\fJ\u001f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\u0006\u001a\u00020\n2\b\b\u0001\u0010\u0003\u001a\u00020\b2\b\b\u0001\u0010\t\u001a\u00020\u0002H'¢\u0006\u0004\b\u0006\u0010\u000b"}, d2 = {"Lbr/com/xpinc/preferencecenter/categories/data/PreferenceCenterCategoriesService;", "", "", "p0", "Lio/reactivex/Single;", "Lbr/com/xpinc/preferencecenter/categories/domain/model/PreferenceCenterCategoriesVO;", "IsEnabledMessage", "(I)Lio/reactivex/Single;", "Lbr/com/xpinc/preferencecenter/categories/domain/model/PreferenceCenterPermitAllRequest;", "p1", "Lio/reactivex/Completable;", "(Lbr/com/xpinc/preferencecenter/categories/domain/model/PreferenceCenterPermitAllRequest;I)Lio/reactivex/Completable;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface PreferenceCenterCategoriesService {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.ColorUtils;
    public static final String PREFERENCE_CENTER_CATEGORIES_URL = "/xpinc-mobile-preferencecenter-bff/v1/api/v1/PreferenceCenter/Categories";

    @PUT(FlutterError = PREFERENCE_CENTER_CATEGORIES_URL)
    Completable IsEnabledMessage(@Body PreferenceCenterPermitAllRequest p0, @Query(ColorUtils = "exhibitionType") int p1);

    @GET(ColorUtilsCompanion = PREFERENCE_CENTER_CATEGORIES_URL)
    Single<PreferenceCenterCategoriesVO> IsEnabledMessage(@Query(ColorUtils = "exhibitionType") int p0);

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/preferencecenter/categories/data/PreferenceCenterCategoriesService$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion ColorUtils = new Companion();
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        static {
            int i = ColorUtilsCompanion + 75;
            IsEnabledMessageCompanion = i % 128;
            if (i % 2 != 0) {
                throw null;
            }
        }
    }
}
