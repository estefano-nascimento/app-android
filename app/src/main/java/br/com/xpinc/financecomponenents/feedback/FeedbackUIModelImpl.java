package br.com.xpinc.financecomponenents.feedback;

import br.com.xpinc.finance.navigations.model.feedback.model.FeedbackVO;
import br.com.xpinc.financecomponenents.R;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.PsExtractor;
import javax.inject.Inject;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\u0006"}, d2 = {"Lbr/com/xpinc/financecomponenents/feedback/FeedbackUIModelImpl;", "Lbr/com/xpinc/financecomponenents/feedback/FeedbackUIModel;", "<init>", "()V", "Lbr/com/xpinc/finance/navigations/model/feedback/model/FeedbackVO;", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/finance/navigations/model/feedback/model/FeedbackVO;", "IsEnabledMessage", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FeedbackUIModelImpl implements FeedbackUIModel {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Inject
    public FeedbackUIModelImpl() {
    }

    @Override // br.com.xpinc.financecomponenents.feedback.FeedbackUIModel
    public final FeedbackVO IsEnabledMessageCompanion() {
        int i = 2 % 2;
        FeedbackVO.Res res = new FeedbackVO.Res(R.string.WakelockPlusApiCompanioncodec2, R.string.WakelockPlusApiCompanionExternalSyntheticLambda0, R.string.ToggleMessage, R.drawable.ICustomTabsServiceDefault, null, null, null, null, PsExtractor.VIDEO_STREAM_MASK, null);
        int i2 = ColorUtilsCompanion + 105;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return res;
    }

    @Override // br.com.xpinc.financecomponenents.feedback.FeedbackUIModel
    public final FeedbackVO IsEnabledMessage() {
        int i = 2 % 2;
        FeedbackVO.Res res = new FeedbackVO.Res(R.string.ArtificialStackFrames, R.string.WakelockPlusApi, R.string.ToggleMessage, R.drawable.ICustomTabsService, null, null, null, null, PsExtractor.VIDEO_STREAM_MASK, null);
        int i2 = ColorUtilsCompanion + 73;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return res;
    }

    @Override // br.com.xpinc.financecomponenents.feedback.FeedbackUIModel
    public final FeedbackVO FlutterError() {
        int i = 2 % 2;
        FeedbackVO.Res res = new FeedbackVO.Res(R.string.WakelockPlusApiCodec, R.string.WakelockPlusApiCompanionExternalSyntheticLambda1, R.string.ToggleMessage, R.drawable.ICustomTabsServiceDefault, null, null, null, null, PsExtractor.VIDEO_STREAM_MASK, null);
        int i2 = IsEnabledMessageCompanion + 103;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return res;
    }
}
