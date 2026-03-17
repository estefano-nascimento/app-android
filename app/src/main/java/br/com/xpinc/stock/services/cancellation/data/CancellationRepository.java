package br.com.xpinc.stock.services.cancellation.data;

import br.com.xpinc.stock.services.cancellation.data.model.CancellationReasonsResponse;
import br.com.xpinc.stock.services.feedback.domain.model.Feedback;
import io.reactivex.Single;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001JL\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\bH&J\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&¨\u0006\u000f"}, d2 = {"Lbr/com/xpinc/stock/services/cancellation/data/CancellationRepository;", "", "postCancellation", "Lio/reactivex/Single;", "Lbr/com/xpinc/stock/services/feedback/domain/model/Feedback;", "serviceId", "", "otpCode", "", "reasonId", "otherReasonDescription", "antifraudId", "productAggregateId", "getCancellationReasons", "Lbr/com/xpinc/stock/services/cancellation/data/model/CancellationReasonsResponse;", "services_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface CancellationRepository {
    Single<CancellationReasonsResponse> FlutterError(int i);

    Single<Feedback> IsEnabledMessage(int i, String str, int i2, String str2, String str3, String str4);

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion;

        public static /* synthetic */ Single ColorUtilsCompanion(CancellationRepository cancellationRepository, int i, String str, int i2, String str2, String str3, String str4, int i3) {
            String str5;
            int i4 = 2 % 2;
            int i5 = FlutterError;
            int i6 = i5 + 15;
            IsEnabledMessageCompanion = i6 % 128;
            String str6 = (i6 % 2 == 0 ? (i3 & 2) == 0 : (i3 & 4) == 0) ? str : null;
            String str7 = (i3 & 16) != 0 ? null : str3;
            if ((i3 & 32) != 0) {
                int i7 = i5 + 41;
                int i8 = i7 % 128;
                IsEnabledMessageCompanion = i8;
                if (i7 % 2 != 0) {
                    int i9 = 99 / 0;
                }
                int i10 = i8 + 69;
                FlutterError = i10 % 128;
                int i11 = i10 % 2;
                str5 = null;
            } else {
                str5 = str4;
            }
            return cancellationRepository.IsEnabledMessage(i, str6, i2, str2, str7, str5);
        }
    }
}
