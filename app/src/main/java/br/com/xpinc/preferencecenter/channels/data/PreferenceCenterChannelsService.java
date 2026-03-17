package br.com.xpinc.preferencecenter.channels.data;

import br.com.xpinc.preferencecenter.channels.data.model.PreferenceCenterChannelUpdateRequest;
import br.com.xpinc.preferencecenter.channels.data.model.PreferenceCenterChannels;
import io.reactivex.Single;
import kotlin.Metadata;
import kotlin.Unit;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.PUT;
import retrofit2.http.Path;
import retrofit2.http.Url;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eJ\u001f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0006\u0010\u0007J/\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\t\u001a\u00020\bH'¢\u0006\u0004\b\f\u0010\r"}, d2 = {"Lbr/com/xpinc/preferencecenter/channels/data/PreferenceCenterChannelsService;", "", "", "p0", "Lio/reactivex/Single;", "Lbr/com/xpinc/preferencecenter/channels/data/model/PreferenceCenterChannels;", "IsEnabledMessageCompanion", "(Ljava/lang/String;)Lio/reactivex/Single;", "Lbr/com/xpinc/preferencecenter/channels/data/model/PreferenceCenterChannelUpdateRequest;", "p1", "Lretrofit2/Response;", "", "FlutterError", "(Ljava/lang/String;Lbr/com/xpinc/preferencecenter/channels/data/model/PreferenceCenterChannelUpdateRequest;)Lio/reactivex/Single;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface PreferenceCenterChannelsService {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.ColorUtilsCompanion;
    public static final String PREFERENCE_CENTER_CHANNELS_GET_URL = "/xpinc-mobile-preferencecenter-bff/v1/api/v1/PreferenceCenter/Category/{id}/Channels";
    public static final String PREFERENCE_CENTER_CHANNELS_PUT_URL = "/xpinc-mobile-preferencecenter-bff/v1/api/v1/PreferenceCenter/Channels";

    @PUT
    Single<Response<Unit>> FlutterError(@Url String p0, @Body PreferenceCenterChannelUpdateRequest p1);

    @GET(ColorUtilsCompanion = PREFERENCE_CENTER_CHANNELS_GET_URL)
    Single<PreferenceCenterChannels> IsEnabledMessageCompanion(@Path(IsEnabledMessageCompanion = "id") String p0);

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/preferencecenter/channels/data/PreferenceCenterChannelsService$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 1;
        static final /* synthetic */ Companion ColorUtilsCompanion = new Companion();
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        static {
            int i = ColorUtils + 47;
            IsEnabledMessageCompanion = i % 128;
            int i2 = i % 2;
        }
    }
}
