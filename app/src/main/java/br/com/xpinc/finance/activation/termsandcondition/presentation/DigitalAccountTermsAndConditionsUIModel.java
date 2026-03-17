package br.com.xpinc.finance.activation.termsandcondition.presentation;

import br.com.xpinc.finance.activation.R;
import br.com.xpinc.finance.activation.termsandcondition.domain.model.TermAction;
import br.com.xpinc.finance.activation.termsandcondition.domain.model.TermAndCondition;
import br.com.xpinc.finance.activation.termsandcondition.domain.model.TermAndConditionContent;
import br.com.xpinc.finance.activation.termsandcondition.presentation.model.DigitalAccountActivationResultVO;
import br.com.xpinc.finance.activation.termsandcondition.presentation.model.TermActionVO;
import br.com.xpinc.finance.activation.termsandcondition.presentation.model.TermAndConditionListElementVO;
import br.com.xpinc.finance.activation.termsandcondition.presentation.model.TermAndConditionSectionTitleVO;
import br.com.xpinc.finance.activation.termsandcondition.presentation.model.TermAndConditionVO;
import br.com.xpinc.finance.financecomponents.extensions.model.SomaAlertVO;
import br.com.xpinc.finance.navigations.model.activation.DigitalAccountActivationFeedbackVO;
import com.xpinc.soma.alerts.SomaAlert;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\t2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0016¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0014\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0014\u0010\u0017J\u000f\u0010\f\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\f\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u0019"}, d2 = {"Lbr/com/xpinc/finance/activation/termsandcondition/presentation/DigitalAccountTermsAndConditionsUIModel;", "Lbr/com/xpinc/finance/activation/termsandcondition/presentation/IDigitalAccountTermsAndConditionsUIModel;", "<init>", "()V", "", "p0", "Lbr/com/xpinc/finance/activation/termsandcondition/presentation/model/DigitalAccountActivationResultVO;", "FlutterError", "(Z)Lbr/com/xpinc/finance/activation/termsandcondition/presentation/model/DigitalAccountActivationResultVO;", "", "Lbr/com/xpinc/finance/activation/termsandcondition/domain/model/TermAndCondition;", "Lbr/com/xpinc/finance/activation/termsandcondition/presentation/model/TermAndConditionListElementVO;", "ColorUtilsCompanion", "(Ljava/util/List;)Ljava/util/List;", "Lbr/com/xpinc/finance/activation/termsandcondition/domain/model/TermAndConditionContent;", "", "p1", "Lbr/com/xpinc/finance/activation/termsandcondition/domain/model/TermAction;", "p2", "Lbr/com/xpinc/finance/activation/termsandcondition/presentation/model/TermActionVO;", "ColorUtils", "(Lbr/com/xpinc/finance/activation/termsandcondition/domain/model/TermAndConditionContent;Ljava/lang/String;Lbr/com/xpinc/finance/activation/termsandcondition/domain/model/TermAction;)Lbr/com/xpinc/finance/activation/termsandcondition/presentation/model/TermActionVO;", "Lbr/com/xpinc/finance/financecomponents/extensions/model/SomaAlertVO$SomaAlertResVO;", "()Lbr/com/xpinc/finance/financecomponents/extensions/model/SomaAlertVO$SomaAlertResVO;", "Lbr/com/xpinc/finance/navigations/model/activation/DigitalAccountActivationFeedbackVO;", "()Lbr/com/xpinc/finance/navigations/model/activation/DigitalAccountActivationFeedbackVO;", "IsEnabledMessageCompanion", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DigitalAccountTermsAndConditionsUIModel implements IDigitalAccountTermsAndConditionsUIModel {
    private static int ColorUtils = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;

    @Inject
    public DigitalAccountTermsAndConditionsUIModel() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/activation/termsandcondition/presentation/DigitalAccountTermsAndConditionsUIModel$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.finance.activation.termsandcondition.presentation.IDigitalAccountTermsAndConditionsUIModel
    public final DigitalAccountActivationResultVO FlutterError(boolean p0) {
        DigitalAccountActivationFeedbackVO digitalAccountActivationFeedbackVOColorUtilsCompanion;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 73;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        if (p0) {
            digitalAccountActivationFeedbackVOColorUtilsCompanion = IsEnabledMessageCompanion();
        } else {
            digitalAccountActivationFeedbackVOColorUtilsCompanion = ColorUtilsCompanion();
        }
        DigitalAccountActivationResultVO digitalAccountActivationResultVO = new DigitalAccountActivationResultVO(p0, digitalAccountActivationFeedbackVOColorUtilsCompanion);
        int i3 = IsEnabledMessage + 121;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return digitalAccountActivationResultVO;
    }

    @Override // br.com.xpinc.finance.activation.termsandcondition.presentation.IDigitalAccountTermsAndConditionsUIModel
    public final List<TermAndConditionListElementVO> ColorUtilsCompanion(List<TermAndCondition> p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = p0.iterator();
        while (it.hasNext()) {
            int i2 = ColorUtils + 117;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                ((TermAndCondition) it.next()).isDigitalAccountTerm();
                throw null;
            }
            TermAndCondition termAndCondition = (TermAndCondition) it.next();
            if (termAndCondition.isDigitalAccountTerm()) {
                arrayList.add(new TermAndConditionVO(termAndCondition.getId(), termAndCondition.getTitle(), termAndCondition.getSubtitle(), null, 8, null));
            } else {
                arrayList.add(new TermAndConditionSectionTitleVO(R.string.IsEnabledMessageCompanion, null, 2, null));
                arrayList.add(new TermAndConditionVO(termAndCondition.getId(), termAndCondition.getTitle(), termAndCondition.getSubtitle(), null, 8, null));
            }
        }
        int i3 = IsEnabledMessage + 87;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return arrayList;
    }

    @Override // br.com.xpinc.finance.activation.termsandcondition.presentation.IDigitalAccountTermsAndConditionsUIModel
    public final TermActionVO ColorUtils(TermAndConditionContent p0, String p1, TermAction p2) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 21;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        int i4 = WhenMappings.$EnumSwitchMapping$0[p2.ordinal()];
        if (i4 != 1) {
            if (i4 == 2) {
                return TermActionVO.ReOpenLastShownTerm.INSTANCE;
            }
            throw new NoWhenBranchMatchedException();
        }
        TermActionVO.ShowTerm showTerm = new TermActionVO.ShowTerm(p0.getContent(), p1);
        int i5 = ColorUtils + 121;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return showTerm;
    }

    @Override // br.com.xpinc.finance.activation.termsandcondition.presentation.IDigitalAccountTermsAndConditionsUIModel
    public final SomaAlertVO.SomaAlertResVO ColorUtils() {
        int i = 2 % 2;
        SomaAlertVO.SomaAlertResVO somaAlertResVO = new SomaAlertVO.SomaAlertResVO(R.string.WakelockPlusApiCompanion, SomaAlert.Gravity.Type.ColorUtils, 4000L, SomaAlert.Mode.Type.ColorUtilsCompanion);
        int i2 = ColorUtils + 49;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return somaAlertResVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static DigitalAccountActivationFeedbackVO ColorUtilsCompanion() {
        int i = 2 % 2;
        DigitalAccountActivationFeedbackVO digitalAccountActivationFeedbackVO = new DigitalAccountActivationFeedbackVO(R.drawable.ColorUtilsCompanion, R.string.WakelockPlusApiCompanioncodec2, R.string.WakelockPlusApi, true, false);
        int i2 = IsEnabledMessage + 125;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return digitalAccountActivationFeedbackVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static DigitalAccountActivationFeedbackVO IsEnabledMessageCompanion() {
        int i = 2 % 2;
        DigitalAccountActivationFeedbackVO digitalAccountActivationFeedbackVO = new DigitalAccountActivationFeedbackVO(R.drawable.IsEnabledMessageCompanion, R.string.ColorUtilsCompanion, R.string.FlutterError, false, true);
        int i2 = ColorUtils + 103;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return digitalAccountActivationFeedbackVO;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion;

        static {
            int[] iArr = new int[TermAction.values().length];
            try {
                iArr[TermAction.SHOW_TERM.ordinal()] = 1;
                int i = 2 % 2;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TermAction.REOPEN_LAST_SHOWN_TERM.ordinal()] = 2;
                int i2 = IsEnabledMessageCompanion + 9;
                FlutterError = i2 % 128;
                if (i2 % 2 != 0) {
                    int i3 = 2 % 2;
                }
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i4 = FlutterError + 55;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 37 / 0;
            }
        }
    }

    static {
        int i = FlutterError + 21;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 == 0) {
            int i2 = 45 / 0;
        }
    }
}
