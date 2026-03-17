package br.com.xpinc.preferencecenter.preferencecenterworker.data;

import io.reactivex.Completable;
import kotlin.Metadata;
import retrofit2.http.GET;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000 \u00052\u00020\u0001:\u0001\u0005J\u000f\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lbr/com/xpinc/preferencecenter/preferencecenterworker/data/WarmupService;", "", "Lio/reactivex/Completable;", "ColorUtilsCompanion", "()Lio/reactivex/Completable;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface WarmupService {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.IsEnabledMessage;

    @GET(ColorUtilsCompanion = "/xpinc-mobile-preferencecenter-bff/v1/api/v1/WarmUp/Third")
    Completable ColorUtilsCompanion();

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/preferencecenter/preferencecenterworker/data/WarmupService$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 0;
        static final /* synthetic */ Companion IsEnabledMessage = new Companion();
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        static {
            int i = ColorUtils + 97;
            IsEnabledMessageCompanion = i % 128;
            if (i % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }
}
