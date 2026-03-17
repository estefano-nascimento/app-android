package br.com.xpinc.finance.activation.advertisement.presentation.advertisement;

import br.com.xpinc.finance.activation.advertisement.R;
import br.com.xpinc.finance.activation.advertisement.domain.model.DigitalAccountBanner;
import br.com.xpinc.finance.activation.advertisement.domain.model.DigitalAccountWaitListFeedback;
import br.com.xpinc.finance.activation.advertisement.presentation.model.PageVO;
import br.com.xpinc.finance.activation.advertisement.presentation.pattern.IDigitalAccountAdvertisementFeedbackBuilder;
import br.com.xpinc.finance.appconfig.firebase.activation.advertisement.IDigitalAccountAdvertisementFeatureToggle;
import br.com.xpinc.finance.financecomponents.patterns.strategy.IRunningAppStrategy;
import br.com.xpinc.finance.navigations.deeplinks.faq.FaqDeeplink;
import br.com.xpinc.finance.navigations.model.feedback.model.FeedbackVO;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.PsExtractor;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 %2\u00020\u0001:\u0001%B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0015\u001a\u00020\u00182\u0006\u0010\u0003\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0015\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u0003\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001a\u0010\u001dJ\u0017\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001a\u0010\u001eJ\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u001fJ\u0017\u0010\u0011\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0011\u0010\u001fR\u0014\u0010\u001a\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\u0011\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\"R\u0014\u0010 \u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010#R\u0014\u0010\r\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010$"}, d2 = {"Lbr/com/xpinc/finance/activation/advertisement/presentation/advertisement/DigitalAccountAdvertisementUIModel;", "Lbr/com/xpinc/finance/activation/advertisement/presentation/advertisement/IDigitalAccountAdvertisementUIModel;", "Lbr/com/xpinc/finance/activation/advertisement/presentation/pattern/IDigitalAccountAdvertisementFeedbackBuilder;", "p0", "Lbr/com/xpinc/finance/financecomponents/patterns/strategy/IRunningAppStrategy;", "p1", "", "p2", "Lbr/com/xpinc/finance/appconfig/firebase/activation/advertisement/IDigitalAccountAdvertisementFeatureToggle;", "p3", "<init>", "(Lbr/com/xpinc/finance/activation/advertisement/presentation/pattern/IDigitalAccountAdvertisementFeedbackBuilder;Lbr/com/xpinc/finance/financecomponents/patterns/strategy/IRunningAppStrategy;Ljava/lang/String;Lbr/com/xpinc/finance/appconfig/firebase/activation/advertisement/IDigitalAccountAdvertisementFeatureToggle;)V", "Lbr/com/xpinc/finance/navigations/deeplinks/faq/FaqDeeplink;", "FlutterError", "()Lbr/com/xpinc/finance/navigations/deeplinks/faq/FaqDeeplink;", "", "Lbr/com/xpinc/finance/activation/advertisement/presentation/model/PageVO;", "IsEnabledMessageCompanion", "()Ljava/util/List;", "", "", "ColorUtils", "(Z)I", "Lbr/com/xpinc/finance/activation/advertisement/domain/model/DigitalAccountWaitListFeedback;", "Lbr/com/xpinc/finance/navigations/model/feedback/model/FeedbackVO;", "(Lbr/com/xpinc/finance/activation/advertisement/domain/model/DigitalAccountWaitListFeedback;)Lbr/com/xpinc/finance/navigations/model/feedback/model/FeedbackVO;", "IsEnabledMessage", "()Lbr/com/xpinc/finance/navigations/model/feedback/model/FeedbackVO;", "Lbr/com/xpinc/finance/activation/advertisement/domain/model/DigitalAccountBanner$Feedback;", "(Lbr/com/xpinc/finance/activation/advertisement/domain/model/DigitalAccountBanner$Feedback;)Lbr/com/xpinc/finance/navigations/model/feedback/model/FeedbackVO;", "(I)Lbr/com/xpinc/finance/activation/advertisement/presentation/model/PageVO;", "(I)I", "ColorUtilsCompanion", "Lbr/com/xpinc/finance/activation/advertisement/presentation/pattern/IDigitalAccountAdvertisementFeedbackBuilder;", "Lbr/com/xpinc/finance/financecomponents/patterns/strategy/IRunningAppStrategy;", "Ljava/lang/String;", "Lbr/com/xpinc/finance/appconfig/firebase/activation/advertisement/IDigitalAccountAdvertisementFeatureToggle;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DigitalAccountAdvertisementUIModel implements IDigitalAccountAdvertisementUIModel {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessageCompanion = 0;
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final IRunningAppStrategy IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final IDigitalAccountAdvertisementFeedbackBuilder IsEnabledMessage;
    private final IDigitalAccountAdvertisementFeatureToggle FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final String ColorUtilsCompanion;

    @Inject
    public DigitalAccountAdvertisementUIModel(IDigitalAccountAdvertisementFeedbackBuilder iDigitalAccountAdvertisementFeedbackBuilder, IRunningAppStrategy iRunningAppStrategy, String str, IDigitalAccountAdvertisementFeatureToggle iDigitalAccountAdvertisementFeatureToggle) {
        Intrinsics.checkNotNullParameter(iDigitalAccountAdvertisementFeedbackBuilder, "");
        Intrinsics.checkNotNullParameter(iRunningAppStrategy, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(iDigitalAccountAdvertisementFeatureToggle, "");
        this.IsEnabledMessage = iDigitalAccountAdvertisementFeedbackBuilder;
        this.IsEnabledMessageCompanion = iRunningAppStrategy;
        this.ColorUtilsCompanion = str;
        this.FlutterError = iDigitalAccountAdvertisementFeatureToggle;
    }

    @Override // br.com.xpinc.finance.activation.advertisement.presentation.advertisement.IDigitalAccountAdvertisementUIModel
    public final FaqDeeplink FlutterError() {
        int i = 2 % 2;
        FaqDeeplink faqDeeplink = new FaqDeeplink(this.ColorUtilsCompanion, this.IsEnabledMessageCompanion.WakelockPlusApiCompanion());
        int i2 = WakelockPlusApiCompanion + 11;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return faqDeeplink;
    }

    @Override // br.com.xpinc.finance.activation.advertisement.presentation.advertisement.IDigitalAccountAdvertisementUIModel
    public final List<PageVO> IsEnabledMessageCompanion() {
        List listMutableListOf;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 119;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0 ? !this.IsEnabledMessageCompanion.WakelockPlusApiCompanion() : !this.IsEnabledMessageCompanion.WakelockPlusApiCompanion()) {
            listMutableListOf = CollectionsKt.mutableListOf(TuplesKt.to(Integer.valueOf(R.layout.ColorUtilsCompanion), "ContaDigital_horizontal_capa"), TuplesKt.to(Integer.valueOf(R.layout.Messages_gKt), "ContaDigital_horizontal_transferencias"), TuplesKt.to(Integer.valueOf(R.layout.WakelockPlusApi), "ContaDigital_horizontal_cartao_debito"), TuplesKt.to(Integer.valueOf(R.layout.WakelockPlusApiCompanionExternalSyntheticLambda0), "ContaDigital_horizontal_portabilidade"));
            if (this.FlutterError.FlutterError()) {
                listMutableListOf.add(3, TuplesKt.to(Integer.valueOf(R.layout.IsEnabledMessageCompanion), "ContaDigital_horizontal_debito_automatico"));
            }
        } else {
            listMutableListOf = CollectionsKt.mutableListOf(TuplesKt.to(Integer.valueOf(R.layout.ColorUtils), "ContaDigital_horizontal_capa"), TuplesKt.to(Integer.valueOf(R.layout.Messages_gKt), "ContaDigital_horizontal_transferencias"), TuplesKt.to(Integer.valueOf(R.layout.ToggleMessageCompanion), "ContaDigital_horizontal_cartao_debito"), TuplesKt.to(Integer.valueOf(R.layout.WakelockPlusApiCompanioncodec2), "ContaDigital_horizontal_portabilidade"));
            if (this.FlutterError.FlutterError()) {
                int i3 = ToggleMessageCompanion + 109;
                WakelockPlusApiCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    listMutableListOf.add(4, TuplesKt.to(Integer.valueOf(R.layout.FlutterError), "ContaDigital_horizontal_debito_automatico"));
                } else {
                    listMutableListOf.add(3, TuplesKt.to(Integer.valueOf(R.layout.FlutterError), "ContaDigital_horizontal_debito_automatico"));
                }
                int i4 = WakelockPlusApiCompanion + 33;
                ToggleMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
            }
        }
        ArrayList arrayList = new ArrayList();
        int i6 = 0;
        for (Object obj : listMutableListOf) {
            int i7 = i6 + 1;
            if (i6 < 0) {
                int i8 = ToggleMessageCompanion + 35;
                WakelockPlusApiCompanion = i8 % 128;
                if (i8 % 2 == 0) {
                    CollectionsKt.throwIndexOverflow();
                    int i9 = 19 / 0;
                } else {
                    CollectionsKt.throwIndexOverflow();
                }
            }
            Pair pair = (Pair) obj;
            arrayList.add(new PageVO(((Number) pair.getFirst()).intValue(), ColorUtils(i6), IsEnabledMessageCompanion(i6), i6, (String) pair.getSecond()));
            i6 = i7;
        }
        int i10 = WakelockPlusApiCompanion + 11;
        ToggleMessageCompanion = i10 % 128;
        int i11 = i10 % 2;
        return arrayList;
    }

    @Override // br.com.xpinc.finance.activation.advertisement.presentation.advertisement.IDigitalAccountAdvertisementUIModel
    public final int ColorUtils(boolean p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 111;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        if (!p0) {
            return R.string.IsEnabledMessageCompanion;
        }
        int i3 = R.string.WakelockPlusApiCodec;
        int i4 = ToggleMessageCompanion + 55;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return i3;
    }

    @Override // br.com.xpinc.finance.activation.advertisement.presentation.advertisement.IDigitalAccountAdvertisementUIModel
    public final FeedbackVO ColorUtils(DigitalAccountWaitListFeedback p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        FeedbackVO.Values values = new FeedbackVO.Values(p0.getTitle(), p0.getDescription(), p0.getButton(), null, 0, null, null, null, p0.getIllustration(), 232, null);
        int i2 = ToggleMessageCompanion + 67;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 29 / 0;
        }
        return values;
    }

    @Override // br.com.xpinc.finance.activation.advertisement.presentation.advertisement.IDigitalAccountAdvertisementUIModel
    public final FeedbackVO IsEnabledMessage() {
        int i = 2 % 2;
        FeedbackVO.Res res = new FeedbackVO.Res(R.string.ToggleMessageCompanion, R.string.ToggleMessage, R.string.FlutterError, R.drawable.ColorUtils, null, null, null, null, PsExtractor.VIDEO_STREAM_MASK, null);
        int i2 = WakelockPlusApiCompanion + 13;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return res;
    }

    @Override // br.com.xpinc.finance.activation.advertisement.presentation.advertisement.IDigitalAccountAdvertisementUIModel
    public final FeedbackVO IsEnabledMessage(DigitalAccountBanner.Feedback p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 19;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        FeedbackVO.Res resIsEnabledMessageCompanion = this.IsEnabledMessage.FlutterError(p0).Messages_gKt().FlutterError().ColorUtilsCompanion().IsEnabledMessage().ColorUtils().IsEnabledMessageCompanion();
        int i4 = WakelockPlusApiCompanion + 75;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return resIsEnabledMessageCompanion;
    }

    @Override // br.com.xpinc.finance.activation.advertisement.presentation.advertisement.IDigitalAccountAdvertisementUIModel
    public final PageVO IsEnabledMessage(int p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 7;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            this.IsEnabledMessageCompanion.WakelockPlusApiCompanion();
            throw null;
        }
        if (!this.IsEnabledMessageCompanion.WakelockPlusApiCompanion()) {
            return new PageVO(R.layout.WakelockPlusApiCodec, R.color.IsEnabledMessageCompanion, R.drawable.ColorUtilsCompanion, p0, "ContaDigital_horizontal_tela_final");
        }
        PageVO pageVO = new PageVO(R.layout.ArtificialStackFrames, R.color.IsEnabledMessageCompanion, R.drawable.ColorUtilsCompanion, p0, "ContaDigital_horizontal_tela_final");
        int i3 = WakelockPlusApiCompanion + 77;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return pageVO;
    }

    private static int ColorUtils(int p0) {
        int i;
        int i2;
        int i3 = 2 % 2;
        int i4 = WakelockPlusApiCompanion + 21;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (p0 == 0) {
            i = R.color.ColorUtils;
            i2 = ToggleMessageCompanion + 17;
            WakelockPlusApiCompanion = i2 % 128;
        } else {
            i = R.color.IsEnabledMessageCompanion;
            i2 = WakelockPlusApiCompanion + 87;
            ToggleMessageCompanion = i2 % 128;
        }
        int i5 = i2 % 2;
        return i;
    }

    private static int IsEnabledMessageCompanion(int p0) {
        int i;
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanion;
        int i4 = i3 + 1;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (p0 == 0) {
            int i5 = i3 + 31;
            ToggleMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            i = R.drawable.IsEnabledMessageCompanion;
        } else {
            i = R.drawable.ColorUtilsCompanion;
        }
        int i7 = WakelockPlusApiCompanion + 57;
        ToggleMessageCompanion = i7 % 128;
        int i8 = i7 % 2;
        return i;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/activation/advertisement/presentation/advertisement/DigitalAccountAdvertisementUIModel$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = ToggleMessage + 29;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }
}
