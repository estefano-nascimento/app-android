package br.com.xpinc.finance.transference.ted.presentation;

import br.com.xpinc.antifraud.AntifraudProductActionResult;
import br.com.xpinc.finance.navigations.model.feedback.model.FeedbackVO;
import com.google.firebase.messaging.Constants;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H'J \u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fH&J\b\u0010\r\u001a\u00020\u000eH&¨\u0006\u000f"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/ITransferenceUsingAgencyAndAccountUIModel;", "", "parseError", "", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "", "getNavStartDirection", "", "getErrorVO", "Lbr/com/xpinc/finance/navigations/model/feedback/model/FeedbackVO;", "customerMessage", "productAction", "Lbr/com/xpinc/antifraud/AntifraudProductActionResult;", "getAnalysisVO", "Lbr/com/xpinc/finance/navigations/model/feedback/model/FeedbackVO$Values;", "ted_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface ITransferenceUsingAgencyAndAccountUIModel {
    int ColorUtilsCompanion();

    FeedbackVO.Values FlutterError();

    FeedbackVO IsEnabledMessage(String str, AntifraudProductActionResult antifraudProductActionResult);

    String IsEnabledMessage(Throwable th);

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;

        public static /* synthetic */ FeedbackVO FlutterError(ITransferenceUsingAgencyAndAccountUIModel iTransferenceUsingAgencyAndAccountUIModel) {
            int i = 2 % 2;
            int i2 = FlutterError + 19;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            FeedbackVO feedbackVOIsEnabledMessage = iTransferenceUsingAgencyAndAccountUIModel.IsEnabledMessage(null, null);
            int i4 = IsEnabledMessageCompanion + 37;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return feedbackVOIsEnabledMessage;
        }
    }
}
