package br.com.xpinc.commons.shared.sse;

import io.reactivex.Single;
import kotlin.Metadata;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0003\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lbr/com/xpinc/commons/shared/sse/SseTokenService;", "", "Lbr/com/xpinc/commons/shared/sse/SseLinkRequest;", "p0", "Lio/reactivex/Single;", "Lbr/com/xpinc/commons/shared/sse/SseLinkResponse;", "ColorUtils", "(Lbr/com/xpinc/commons/shared/sse/SseLinkRequest;)Lio/reactivex/Single;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface SseTokenService {
    @POST(ColorUtilsCompanion = "xpinc-mobile-rv-tokenvalidation-api/v1/Tokens")
    Single<SseLinkResponse> ColorUtils(@Body SseLinkRequest p0);

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        public static /* synthetic */ Single ColorUtils$default(SseTokenService sseTokenService, SseLinkRequest sseLinkRequest, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage + 99;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getSseToken");
            }
            if ((i & 1) != 0) {
                sseLinkRequest = new SseLinkRequest(null, null, 3, null);
                int i4 = IsEnabledMessage + 115;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
            }
            return sseTokenService.ColorUtils(sseLinkRequest);
        }
    }
}
