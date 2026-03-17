package br.com.xpinc.widgets.tabbar.data.remote;

import br.com.xpinc.widgets.tabbar.data.model.TabBarList;
import io.reactivex.Single;
import kotlin.Metadata;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000 \n2\u00020\u0001:\u0001\nJ3\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u0002H'¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/xpinc/widgets/tabbar/data/remote/TabBarService;", "", "", "p0", "p1", "p2", "Lio/reactivex/Single;", "Lbr/com/xpinc/widgets/tabbar/data/model/TabBarList;", "ColorUtilsCompanion", "(ZZZ)Lio/reactivex/Single;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface TabBarService {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.IsEnabledMessageCompanion;
    public static final String NAVIGATION_URL = "global-bff/api/v1/sections/navbar";

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    @GET(ColorUtilsCompanion = NAVIGATION_URL)
    Single<TabBarList> ColorUtilsCompanion(@Query(ColorUtils = "isTabProductEnabled") boolean p0, @Query(ColorUtils = "isWlTabBarEnabled") boolean p1, @Query(ColorUtils = "isHolder") boolean p2);

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/widgets/tabbar/data/remote/TabBarService$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;
        static final /* synthetic */ Companion IsEnabledMessageCompanion = new Companion();

        private Companion() {
        }

        static {
            int i = ColorUtils + 85;
            ColorUtilsCompanion = i % 128;
            int i2 = i % 2;
        }
    }
}
