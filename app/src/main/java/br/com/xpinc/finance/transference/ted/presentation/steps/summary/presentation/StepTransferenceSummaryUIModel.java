package br.com.xpinc.finance.transference.ted.presentation.steps.summary.presentation;

import android.content.res.Resources;
import br.com.xpinc.finance.extensions.FinanceCurrencyExtKt;
import br.com.xpinc.finance.extensions.FinanceDateExtKt;
import br.com.xpinc.finance.transference.ted.R;
import br.com.xpinc.finance.transference.ted.presentation.steps.summary.domain.model.TransferenceSummary;
import br.com.xpinc.finance.transference.ted.presentation.steps.summary.presentation.model.TransferenceSummaryVO;
import br.com.xpinc.finance.transference.ui.components.vo.InfoSheetVO;
import br.com.xpinc.financecomponenents.cell.HeaderSummaryInfoVO;
import br.com.xpinc.financecomponenents.patterns.IDateHelper;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0003\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/summary/presentation/StepTransferenceSummaryUIModel;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/summary/presentation/IStepTransferenceSummaryUIModel;", "Landroid/content/res/Resources;", "p0", "Lbr/com/xpinc/financecomponenents/patterns/IDateHelper;", "p1", "<init>", "(Landroid/content/res/Resources;Lbr/com/xpinc/financecomponenents/patterns/IDateHelper;)V", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/summary/domain/model/TransferenceSummary;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/summary/presentation/model/TransferenceSummaryVO;", "ColorUtilsCompanion", "(Lbr/com/xpinc/finance/transference/ted/presentation/steps/summary/domain/model/TransferenceSummary;)Lbr/com/xpinc/finance/transference/ted/presentation/steps/summary/presentation/model/TransferenceSummaryVO;", "Lbr/com/xpinc/finance/transference/ui/components/vo/InfoSheetVO;", "FlutterError", "(Lbr/com/xpinc/finance/transference/ted/presentation/steps/summary/domain/model/TransferenceSummary;)Lbr/com/xpinc/finance/transference/ui/components/vo/InfoSheetVO;", "IsEnabledMessageCompanion", "Landroid/content/res/Resources;", "IsEnabledMessage", "Lbr/com/xpinc/financecomponenents/patterns/IDateHelper;", "ColorUtils", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StepTransferenceSummaryUIModel implements IStepTransferenceSummaryUIModel {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static final Companion Companion = new Companion(null);
    private static int FlutterError = 0;
    private static int Messages_gKt = 1;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final IDateHelper ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Resources ColorUtilsCompanion;

    @Inject
    public StepTransferenceSummaryUIModel(Resources resources, IDateHelper iDateHelper) {
        Intrinsics.checkNotNullParameter(resources, "");
        Intrinsics.checkNotNullParameter(iDateHelper, "");
        this.ColorUtilsCompanion = resources;
        this.ColorUtils = iDateHelper;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/summary/presentation/StepTransferenceSummaryUIModel$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.finance.transference.ted.presentation.steps.summary.presentation.IStepTransferenceSummaryUIModel
    public final TransferenceSummaryVO ColorUtilsCompanion(TransferenceSummary p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        HeaderSummaryInfoVO headerSummaryInfoVO = new HeaderSummaryInfoVO(p0.getTo(), p0.getDocument(), p0.getBankName(), p0.getAgency(), p0.getAccount());
        String string = this.ColorUtilsCompanion.getString(R.string.WakelockPlusApiCodec);
        Intrinsics.checkNotNullExpressionValue(string, "");
        String string2 = this.ColorUtilsCompanion.getString(R.string.AudioAttributesImplApi21Parcelizer);
        Intrinsics.checkNotNullExpressionValue(string2, "");
        InfoSheetVO infoSheetVO = new InfoSheetVO(string, string2);
        String string3 = this.ColorUtilsCompanion.getString(R.string.ICustomTabsServiceStubProxy);
        Intrinsics.checkNotNullExpressionValue(string3, "");
        InfoSheetVO infoSheetVO2 = new InfoSheetVO(string3, p0.getTransferenceDate());
        String string4 = this.ColorUtilsCompanion.getString(R.string.IEngagementSignalsCallback);
        Intrinsics.checkNotNullExpressionValue(string4, "");
        InfoSheetVO infoSheetVO3 = new InfoSheetVO(string4, FinanceCurrencyExtKt.IsEnabledMessage(p0.getTransferenceValue(), null, null, 3));
        String string5 = this.ColorUtilsCompanion.getString(R.string.ICustomTabsCallbackDefault, p0.getFrom());
        Intrinsics.checkNotNullExpressionValue(string5, "");
        TransferenceSummaryVO transferenceSummaryVO = new TransferenceSummaryVO(headerSummaryInfoVO, infoSheetVO3, infoSheetVO, infoSheetVO2, FlutterError(p0), string5);
        int i2 = Messages_gKt + 115;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 98 / 0;
        }
        return transferenceSummaryVO;
    }

    private final InfoSheetVO FlutterError(TransferenceSummary p0) {
        int i = 2 % 2;
        InfoSheetVO infoSheetVO = null;
        if (this.ColorUtils.IsEnabledMessageCompanion(FinanceDateExtKt.ColorUtilsCompanion(p0.getTransferenceDate(), "dd/MM/yyyy"))) {
            int i2 = ColorUtilsCompanion + 113;
            Messages_gKt = i2 % 128;
            if (i2 % 2 != 0 ? p0.getUsedOverdraft() > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE : p0.getUsedOverdraft() > 1.0d) {
                String string = this.ColorUtilsCompanion.getString(R.string.ICustomTabsCallback);
                Intrinsics.checkNotNullExpressionValue(string, "");
                infoSheetVO = new InfoSheetVO(string, FinanceCurrencyExtKt.IsEnabledMessage(p0.getUsedOverdraft(), null, null, 3));
            }
        }
        int i3 = ColorUtilsCompanion + 47;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        return infoSheetVO;
    }

    static {
        int i = FlutterError + 61;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }
}
