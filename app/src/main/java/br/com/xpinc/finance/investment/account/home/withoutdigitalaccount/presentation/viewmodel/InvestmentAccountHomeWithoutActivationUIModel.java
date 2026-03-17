package br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.viewmodel;

import android.content.res.Resources;
import br.com.xpinc.finance.financecomponents.patterns.strategy.IRunningAppStrategy;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.R;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.Banner;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.DigitalAccountWaitListFeedback;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.InvestmentAccountHomeBanner;
import br.com.xpinc.finance.navigations.model.feedback.model.FeedbackVO;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.PsExtractor;
import com.xpinc.soma.banners.image.model.SomaBannerBackgroundResVO;
import com.xpinc.soma.banners.image.model.SomaBannerImageResVO;
import com.xpinc.soma.banners.image.model.SomaChipResVO;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0010 \n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\r\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\r\u0010\u0011J\u001b\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00100\u00132\u0006\u0010\u0003\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0016R\u0014\u0010\r\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0017"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/viewmodel/InvestmentAccountHomeWithoutActivationUIModel;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/viewmodel/IInvestmentAccountHomeWithoutActivationUIModel;", "Landroid/content/res/Resources;", "p0", "Lbr/com/xpinc/finance/financecomponents/patterns/strategy/IRunningAppStrategy;", "p1", "<init>", "(Landroid/content/res/Resources;Lbr/com/xpinc/finance/financecomponents/patterns/strategy/IRunningAppStrategy;)V", "Lbr/com/xpinc/finance/navigations/model/feedback/model/FeedbackVO$Res;", "ColorUtils", "()Lbr/com/xpinc/finance/navigations/model/feedback/model/FeedbackVO$Res;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/DigitalAccountWaitListFeedback;", "Lbr/com/xpinc/finance/navigations/model/feedback/model/FeedbackVO;", "FlutterError", "(Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/DigitalAccountWaitListFeedback;)Lbr/com/xpinc/finance/navigations/model/feedback/model/FeedbackVO;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/Banner;", "Lcom/xpinc/soma/banners/image/model/SomaBannerImageResVO;", "(Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/Banner;)Lcom/xpinc/soma/banners/image/model/SomaBannerImageResVO;", "", "", "ColorUtilsCompanion", "(Z)Ljava/util/List;", "Landroid/content/res/Resources;", "Lbr/com/xpinc/finance/financecomponents/patterns/strategy/IRunningAppStrategy;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InvestmentAccountHomeWithoutActivationUIModel implements IInvestmentAccountHomeWithoutActivationUIModel {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final IRunningAppStrategy FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Resources ColorUtils;

    @Inject
    public InvestmentAccountHomeWithoutActivationUIModel(Resources resources, IRunningAppStrategy iRunningAppStrategy) {
        Intrinsics.checkNotNullParameter(resources, "");
        Intrinsics.checkNotNullParameter(iRunningAppStrategy, "");
        this.ColorUtils = resources;
        this.FlutterError = iRunningAppStrategy;
    }

    @Override // br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.viewmodel.IInvestmentAccountHomeWithoutActivationUIModel
    public final /* synthetic */ FeedbackVO FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 101;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FeedbackVO.Res resColorUtils = ColorUtils();
        int i4 = IsEnabledMessage + 35;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return resColorUtils;
    }

    private static FeedbackVO.Res ColorUtils() {
        int i = 2 % 2;
        FeedbackVO.Res res = new FeedbackVO.Res(R.string.ToggleMessageCompanion, R.string.ICustomTabsServiceStubProxy, R.string.IsEnabledMessage, R.drawable.ToggleMessageCompanion, null, null, null, null, PsExtractor.VIDEO_STREAM_MASK, null);
        int i2 = IsEnabledMessageCompanion + 45;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return res;
    }

    @Override // br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.viewmodel.IInvestmentAccountHomeWithoutActivationUIModel
    public final FeedbackVO FlutterError(DigitalAccountWaitListFeedback p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        FeedbackVO.Values values = new FeedbackVO.Values(p0.getTitle(), p0.getDescription(), p0.getButton(), null, 0, null, null, null, p0.getIllustration(), 232, null);
        int i2 = IsEnabledMessage + 1;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 79 / 0;
        }
        return values;
    }

    @Override // br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.viewmodel.IInvestmentAccountHomeWithoutActivationUIModel
    public final SomaBannerImageResVO FlutterError(Banner p0) {
        boolean z;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 43;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            p0.getType();
            InvestmentAccountHomeBanner investmentAccountHomeBanner = InvestmentAccountHomeBanner.AlreadyInAwaitingList;
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        if (p0.getType() == InvestmentAccountHomeBanner.AlreadyInAwaitingList) {
            z = true;
        } else {
            int i3 = IsEnabledMessage + 35;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            z = false;
        }
        return (SomaBannerImageResVO) CollectionsKt.first(CollectionsKt.shuffled(ColorUtilsCompanion(z)));
    }

    private List<SomaBannerImageResVO> ColorUtilsCompanion(boolean p0) {
        Pair pair;
        int i = 2 % 2;
        int i2 = R.color.IsEnabledMessage;
        int i3 = R.string.FlutterError;
        SomaChipResVO somaChipResVO = new SomaChipResVO(Integer.valueOf(i3), null, Integer.valueOf(R.drawable.WakelockPlusApi), null, R.color.ColorUtils, R.color.ColorUtilsCompanion, i2, R.dimen.FlutterError, 10, null);
        if (p0) {
            pair = new Pair(null, somaChipResVO);
        } else {
            if (p0) {
                throw new NoWhenBranchMatchedException();
            }
            pair = new Pair(Integer.valueOf(R.string.ColorUtils), null);
        }
        Integer num = (Integer) pair.component1();
        SomaChipResVO somaChipResVO2 = (SomaChipResVO) pair.component2();
        List<SomaBannerImageResVO> listListOf = CollectionsKt.listOf((Object[]) new SomaBannerImageResVO[]{new SomaBannerImageResVO(null, null, this.ColorUtils.getString(R.string.ICustomTabsCallback_Parcel, this.FlutterError.IsEnabledMessageCompanion()), num, null, new SomaBannerBackgroundResVO(Integer.valueOf(R.drawable.IsEnabledMessageCompanion), null, Integer.valueOf(R.dimen.FlutterError), null, 10, null), somaChipResVO2, null, false, 403, null), new SomaBannerImageResVO(null, null, this.ColorUtils.getString(R.string.ICustomTabsCallbackStubProxy, this.FlutterError.IsEnabledMessageCompanion()), num, null, new SomaBannerBackgroundResVO(Integer.valueOf(R.drawable.IsEnabledMessageCompanion), null, Integer.valueOf(R.dimen.FlutterError), null, 10, null), somaChipResVO2, null, false, 403, null), new SomaBannerImageResVO(null, null, this.ColorUtils.getString(R.string.ICustomTabsService, this.FlutterError.IsEnabledMessageCompanion()), num, null, new SomaBannerBackgroundResVO(Integer.valueOf(R.drawable.IsEnabledMessageCompanion), null, Integer.valueOf(R.dimen.FlutterError), null, 10, null), somaChipResVO2, null, false, 403, null), new SomaBannerImageResVO(null, null, this.ColorUtils.getString(R.string.ICustomTabsServiceDefault, this.FlutterError.IsEnabledMessageCompanion()), num, null, new SomaBannerBackgroundResVO(Integer.valueOf(R.drawable.IsEnabledMessageCompanion), null, Integer.valueOf(R.dimen.FlutterError), null, 10, null), somaChipResVO2, null, false, 403, null), new SomaBannerImageResVO(null, null, this.ColorUtils.getString(R.string.IEngagementSignalsCallback, this.FlutterError.IsEnabledMessageCompanion()), num, null, new SomaBannerBackgroundResVO(Integer.valueOf(R.drawable.IsEnabledMessageCompanion), null, Integer.valueOf(R.dimen.FlutterError), null, 10, null), somaChipResVO2, null, false, 403, null)});
        int i4 = IsEnabledMessage + 29;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return listListOf;
    }
}
