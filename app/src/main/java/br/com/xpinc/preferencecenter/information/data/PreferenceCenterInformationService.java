package br.com.xpinc.preferencecenter.information.data;

import br.com.xpinc.preferencecenter.information.domain.model.PreferenceCenterInformationVO;
import io.reactivex.Single;
import kotlin.Metadata;
import retrofit2.http.GET;
import retrofit2.http.Path;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000 \b2\u00020\u0001:\u0001\bJ\u001f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lbr/com/xpinc/preferencecenter/information/data/PreferenceCenterInformationService;", "", "", "p0", "Lio/reactivex/Single;", "Lbr/com/xpinc/preferencecenter/information/domain/model/PreferenceCenterInformationVO;", "ColorUtilsCompanion", "(Ljava/lang/String;)Lio/reactivex/Single;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface PreferenceCenterInformationService {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.ColorUtils;
    public static final String PREFERENCE_CENTER_INFORMATION_BY_ID_URL = "/xpinc-mobile-preferencecenter-bff/v1/api/v1/PreferenceCenter/Information/{id}";

    @GET(ColorUtilsCompanion = PREFERENCE_CENTER_INFORMATION_BY_ID_URL)
    Single<PreferenceCenterInformationVO> ColorUtilsCompanion(@Path(IsEnabledMessageCompanion = "id") String p0);

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/preferencecenter/information/data/PreferenceCenterInformationService$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion ColorUtils = new Companion();
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;

        private Companion() {
        }

        static {
            int i = IsEnabledMessage + 109;
            ColorUtilsCompanion = i % 128;
            if (i % 2 == 0) {
                throw null;
            }
        }
    }
}
