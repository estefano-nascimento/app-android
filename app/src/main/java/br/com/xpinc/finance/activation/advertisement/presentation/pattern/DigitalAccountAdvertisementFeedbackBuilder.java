package br.com.xpinc.finance.activation.advertisement.presentation.pattern;

import br.com.xpinc.finance.activation.advertisement.R;
import br.com.xpinc.finance.activation.advertisement.domain.model.DigitalAccountAdvertisementFlowException;
import br.com.xpinc.finance.activation.advertisement.domain.model.DigitalAccountBanner;
import br.com.xpinc.finance.navigations.model.feedback.model.FeedbackAnalyticsDataVO;
import br.com.xpinc.finance.navigations.model.feedback.model.FeedbackVO;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u0006\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u0006\u0010\tJ\u000f\u0010\n\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\u000b\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u000b\u0010\tJ\u000f\u0010\f\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\f\u0010\tJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0006\u001a\u00020\u00108\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u000b\u001a\u00020\u00108\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u000e\u0010\u0012R\u0016\u0010\f\u001a\u00020\u00108\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\b\u0010\u0012R\u0016\u0010\u000e\u001a\u00020\u00108\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\n\u0010\u0012R\u0016\u0010\b\u001a\u00020\u00108\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0006\u0010\u0012R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\f\u0010\u0014R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u000b\u0010\u0016"}, d2 = {"Lbr/com/xpinc/finance/activation/advertisement/presentation/pattern/DigitalAccountAdvertisementFeedbackBuilder;", "Lbr/com/xpinc/finance/activation/advertisement/presentation/pattern/IDigitalAccountAdvertisementFeedbackBuilder;", "<init>", "()V", "Lbr/com/xpinc/finance/activation/advertisement/domain/model/DigitalAccountBanner$Feedback;", "p0", "FlutterError", "(Lbr/com/xpinc/finance/activation/advertisement/domain/model/DigitalAccountBanner$Feedback;)Lbr/com/xpinc/finance/activation/advertisement/presentation/pattern/IDigitalAccountAdvertisementFeedbackBuilder;", "IsEnabledMessage", "()Lbr/com/xpinc/finance/activation/advertisement/presentation/pattern/IDigitalAccountAdvertisementFeedbackBuilder;", "Messages_gKt", "ColorUtilsCompanion", "ColorUtils", "Lbr/com/xpinc/finance/navigations/model/feedback/model/FeedbackVO$Res;", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/finance/navigations/model/feedback/model/FeedbackVO$Res;", "", "ToggleMessage", "I", "Lbr/com/xpinc/finance/navigations/model/feedback/model/FeedbackAnalyticsDataVO;", "Lbr/com/xpinc/finance/navigations/model/feedback/model/FeedbackAnalyticsDataVO;", "WakelockPlusApiCompanion", "Lbr/com/xpinc/finance/activation/advertisement/domain/model/DigitalAccountBanner$Feedback;", "ToggleMessageCompanion", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DigitalAccountAdvertisementFeedbackBuilder implements IDigitalAccountAdvertisementFeedbackBuilder {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCompanion = 0;
    private static int WakelockPlusApiCompanioncodec2 = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public FeedbackAnalyticsDataVO WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public DigitalAccountBanner.Feedback ToggleMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public int IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public int ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public int ColorUtilsCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    public int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    public int FlutterError;

    @Inject
    public DigitalAccountAdvertisementFeedbackBuilder() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/activation/advertisement/presentation/pattern/DigitalAccountAdvertisementFeedbackBuilder$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.finance.activation.advertisement.presentation.pattern.IDigitalAccountAdvertisementFeedbackBuilder
    public final IDigitalAccountAdvertisementFeedbackBuilder FlutterError(DigitalAccountBanner.Feedback p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 47;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.ToggleMessageCompanion = p0;
            return this;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        this.ToggleMessageCompanion = p0;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.finance.activation.advertisement.presentation.pattern.IDigitalAccountAdvertisementFeedbackBuilder
    public final IDigitalAccountAdvertisementFeedbackBuilder IsEnabledMessage() throws DigitalAccountAdvertisementFlowException {
        int i;
        int i2 = 2 % 2;
        DigitalAccountBanner.Feedback feedback = this.ToggleMessageCompanion;
        if (Intrinsics.areEqual(feedback, DigitalAccountBanner.Feedback.AlreadyActive.INSTANCE)) {
            i = R.string.WakelockPlusApiCompanionExternalSyntheticLambda1;
        } else {
            if (!Intrinsics.areEqual(feedback, DigitalAccountBanner.Feedback.AlreadyInAwaitingList.INSTANCE)) {
                int i3 = WakelockPlusApiCompanioncodec2 + 13;
                ToggleMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                if (!Intrinsics.areEqual(feedback, DigitalAccountBanner.Feedback.Gone.INSTANCE) && !Intrinsics.areEqual(feedback, DigitalAccountBanner.Feedback.Pending.INSTANCE)) {
                    int i5 = ToggleMessageCompanion + 79;
                    WakelockPlusApiCompanioncodec2 = i5 % 128;
                    if (i5 % 2 != 0) {
                        throw DigitalAccountAdvertisementFlowException.INSTANCE;
                    }
                    DigitalAccountAdvertisementFlowException digitalAccountAdvertisementFlowException = DigitalAccountAdvertisementFlowException.INSTANCE;
                    throw null;
                }
            }
            i = R.string.FlutterError;
        }
        this.ColorUtils = i;
        return this;
    }

    @Override // br.com.xpinc.finance.activation.advertisement.presentation.pattern.IDigitalAccountAdvertisementFeedbackBuilder
    public final IDigitalAccountAdvertisementFeedbackBuilder FlutterError() throws DigitalAccountAdvertisementFlowException {
        int i;
        int i2 = 2 % 2;
        DigitalAccountBanner.Feedback feedback = this.ToggleMessageCompanion;
        if (!(!(feedback instanceof DigitalAccountBanner.Feedback.AlreadyActive))) {
            i = R.string.CoroutineDebuggingKt;
        } else if (feedback instanceof DigitalAccountBanner.Feedback.AlreadyInAwaitingList) {
            int i3 = ToggleMessageCompanion + 117;
            WakelockPlusApiCompanioncodec2 = i3 % 128;
            int i4 = i3 % 2;
            i = R.string._BOUNDARY;
            int i5 = ToggleMessageCompanion + 39;
            WakelockPlusApiCompanioncodec2 = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 4 % 3;
            }
        } else if (feedback instanceof DigitalAccountBanner.Feedback.Gone) {
            int i7 = ToggleMessageCompanion + 21;
            WakelockPlusApiCompanioncodec2 = i7 % 128;
            int i8 = i7 % 2;
            i = R.string.ArtificialStackFrames;
        } else {
            if (!(feedback instanceof DigitalAccountBanner.Feedback.Pending)) {
                throw DigitalAccountAdvertisementFlowException.INSTANCE;
            }
            i = R.string.ColorUtils;
        }
        this.FlutterError = i;
        return this;
    }

    @Override // br.com.xpinc.finance.activation.advertisement.presentation.pattern.IDigitalAccountAdvertisementFeedbackBuilder
    public final IDigitalAccountAdvertisementFeedbackBuilder Messages_gKt() throws DigitalAccountAdvertisementFlowException {
        int i;
        int i2 = 2 % 2;
        DigitalAccountBanner.Feedback feedback = this.ToggleMessageCompanion;
        if (Intrinsics.areEqual(feedback, DigitalAccountBanner.Feedback.AlreadyActive.INSTANCE) || Intrinsics.areEqual(feedback, DigitalAccountBanner.Feedback.AlreadyInAwaitingList.INSTANCE)) {
            i = R.drawable.IsEnabledMessage;
        } else if (Intrinsics.areEqual(feedback, DigitalAccountBanner.Feedback.Gone.INSTANCE)) {
            int i3 = ToggleMessageCompanion + 95;
            WakelockPlusApiCompanioncodec2 = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = R.drawable.ColorUtils;
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            i = R.drawable.ColorUtils;
        } else {
            if (!Intrinsics.areEqual(feedback, DigitalAccountBanner.Feedback.Pending.INSTANCE)) {
                throw DigitalAccountAdvertisementFlowException.INSTANCE;
            }
            int i5 = ToggleMessageCompanion + 47;
            WakelockPlusApiCompanioncodec2 = i5 % 128;
            int i6 = i5 % 2;
            i = R.drawable.IsEnabledMessage;
        }
        this.IsEnabledMessageCompanion = i;
        return this;
    }

    @Override // br.com.xpinc.finance.activation.advertisement.presentation.pattern.IDigitalAccountAdvertisementFeedbackBuilder
    public final IDigitalAccountAdvertisementFeedbackBuilder ColorUtilsCompanion() throws DigitalAccountAdvertisementFlowException {
        int i;
        int i2 = 2 % 2;
        DigitalAccountBanner.Feedback feedback = this.ToggleMessageCompanion;
        if (feedback instanceof DigitalAccountBanner.Feedback.AlreadyActive) {
            i = R.string._CREATION;
        } else if (feedback instanceof DigitalAccountBanner.Feedback.AlreadyInAwaitingList) {
            int i3 = R.string.WakelockPlusApiCompanioncodec2;
            int i4 = ToggleMessageCompanion + 57;
            WakelockPlusApiCompanioncodec2 = i4 % 128;
            int i5 = i4 % 2;
            i = i3;
        } else if (feedback instanceof DigitalAccountBanner.Feedback.Gone) {
            i = R.string.WakelockPlusApiCompanionExternalSyntheticLambda0;
        } else {
            if (!(feedback instanceof DigitalAccountBanner.Feedback.Pending)) {
                throw DigitalAccountAdvertisementFlowException.INSTANCE;
            }
            int i6 = ToggleMessageCompanion + 95;
            WakelockPlusApiCompanioncodec2 = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = R.string.IsEnabledMessage;
                throw null;
            }
            i = R.string.IsEnabledMessage;
        }
        this.ColorUtilsCompanion = i;
        return this;
    }

    @Override // br.com.xpinc.finance.activation.advertisement.presentation.pattern.IDigitalAccountAdvertisementFeedbackBuilder
    public final IDigitalAccountAdvertisementFeedbackBuilder ColorUtils() throws DigitalAccountAdvertisementFlowException {
        Pair pair;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2;
        int i3 = i2 + 19;
        int i4 = i3 % 128;
        ToggleMessageCompanion = i4;
        Object obj = null;
        if (i3 % 2 != 0) {
            boolean z = this.ToggleMessageCompanion instanceof DigitalAccountBanner.Feedback.AlreadyActive;
            obj.hashCode();
            throw null;
        }
        DigitalAccountBanner.Feedback feedback = this.ToggleMessageCompanion;
        if (feedback instanceof DigitalAccountBanner.Feedback.AlreadyActive) {
            int i5 = i2 + 25;
            ToggleMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            pair = TuplesKt.to("ContaDigital_ativacao_conta_ja_ativa", "botao_ir_para_conta_digital");
        } else if (feedback instanceof DigitalAccountBanner.Feedback.AlreadyInAwaitingList) {
            int i7 = i2 + 79;
            ToggleMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            pair = TuplesKt.to("ContaDigital_ativacao_lista_de_espera", "botao_voltar_para_inicio");
        } else if (feedback instanceof DigitalAccountBanner.Feedback.Gone) {
            int i9 = i4 + 77;
            WakelockPlusApiCompanioncodec2 = i9 % 128;
            int i10 = i9 % 2;
            pair = TuplesKt.to("ContaDigital_ativacao_indisponivel", "botao_voltar_para_inicio");
        } else {
            if (!(feedback instanceof DigitalAccountBanner.Feedback.Pending)) {
                if (feedback != null) {
                    throw new NoWhenBranchMatchedException();
                }
                int i11 = i4 + 115;
                WakelockPlusApiCompanioncodec2 = i11 % 128;
                if (i11 % 2 != 0) {
                    throw DigitalAccountAdvertisementFlowException.INSTANCE;
                }
                DigitalAccountAdvertisementFlowException digitalAccountAdvertisementFlowException = DigitalAccountAdvertisementFlowException.INSTANCE;
                throw null;
            }
            pair = TuplesKt.to("ContaDigital_ativacao_solicitada", "botao_voltar_para_inicio");
        }
        String str = (String) pair.component1();
        this.WakelockPlusApiCompanion = new FeedbackAnalyticsDataVO(str, str, "clique", (String) pair.component2());
        return this;
    }

    @Override // br.com.xpinc.finance.activation.advertisement.presentation.pattern.IDigitalAccountAdvertisementFeedbackBuilder
    public final FeedbackVO.Res IsEnabledMessageCompanion() {
        int i = 2 % 2;
        FeedbackVO.Res res = new FeedbackVO.Res(this.FlutterError, this.ColorUtilsCompanion, this.ColorUtils, this.IsEnabledMessageCompanion, Integer.valueOf(this.IsEnabledMessage), this.WakelockPlusApiCompanion, null, null, 192, null);
        int i2 = WakelockPlusApiCompanioncodec2 + 119;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 71 / 0;
        }
        return res;
    }

    static {
        int i = WakelockPlusApi + 77;
        WakelockPlusApiCompanion = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }
}
