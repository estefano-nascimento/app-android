package br.com.xpinc.acquisition.base.domain.mapper.component;

import br.com.xpinc.acquisition.base.domain.mapper.actioncell.AcquisitionActionCellMapper;
import br.com.xpinc.acquisition.base.domain.mapper.button.AcquisitionButtonMapper;
import br.com.xpinc.acquisition.base.domain.mapper.cellwithicon.AcquisitionCellWithIconMapper;
import br.com.xpinc.acquisition.base.domain.mapper.checkbox.AcquisitionCheckboxMapper;
import br.com.xpinc.acquisition.base.domain.mapper.checkboxterm.AcquisitionCheckboxTermMapper;
import br.com.xpinc.acquisition.base.domain.mapper.datepicker.AcquisitionDatePickerMapper;
import br.com.xpinc.acquisition.base.domain.mapper.dialog.AcquisitionDialogMapper;
import br.com.xpinc.acquisition.base.domain.mapper.divider.AcquisitionDividerMapper;
import br.com.xpinc.acquisition.base.domain.mapper.feedback.AcquisitionFeedbackMapper;
import br.com.xpinc.acquisition.base.domain.mapper.iconvalue.AcquisitionIconValueMapper;
import br.com.xpinc.acquisition.base.domain.mapper.inputquantity.AcquisitionInputQuantityMapper;
import br.com.xpinc.acquisition.base.domain.mapper.inputvalue.AcquisitionInputValueMapper;
import br.com.xpinc.acquisition.base.domain.mapper.radiobutton.AcquisitionRadioButtonMapper;
import br.com.xpinc.acquisition.base.domain.mapper.riskgenius.AcquisitionRiskGeniusBottomSheetMapper;
import br.com.xpinc.acquisition.base.domain.mapper.riskgenius.AcquisitionRiskGeniusSummaryMapper;
import br.com.xpinc.acquisition.base.domain.mapper.simpletitle.AcquisitionSimpleTitleMapper;
import br.com.xpinc.acquisition.base.domain.mapper.step.AcquisitionStepMapper;
import br.com.xpinc.acquisition.base.domain.mapper.titlevalue.AcquisitionTitleValueMapper;
import br.com.xpinc.acquisition.base.domain.mapper.welcomeinfo.AcquisitionWelcomeInfoMapper;
import br.com.xpinc.acquisition.base.model.AcquisitionComponentResponse;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import br.com.xpinc.acquisition.components.model.types.AcquisitionComponentType;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentVO;
import br.com.xpinc.acquisition.components.titlevalue.model.AcquisitionTitleValueVO;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b+\u0018\u00002\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u0001B¡\u0001\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 \u0012\u0006\u0010#\u001a\u00020\"\u0012\u0006\u0010%\u001a\u00020$\u0012\u0006\u0010'\u001a\u00020&\u0012\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b*\u0010+J\u0019\u0010,\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b,\u0010-R\u0014\u00100\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00103\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u0010,\u001a\u00020\b8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u00108\u001a\u00020\n8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010;\u001a\u00020\f8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010>\u001a\u00020\u000e8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u00101\u001a\u00020\u00108\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b3\u0010?R\u0014\u0010B\u001a\u00020\u00128\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0014\u0010<\u001a\u00020\u00148\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b0\u0010CR\u0014\u0010E\u001a\u00020\u00168\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\bB\u0010DR\u0014\u0010G\u001a\u00020\u00188\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b>\u0010FR\u0014\u00106\u001a\u00020\u001a8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u0014\u0010H\u001a\u00020\u001c8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b;\u0010JR\u0014\u00109\u001a\u00020\u001e8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\bG\u0010KR\u0014\u0010M\u001a\u00020 8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\bE\u0010LR\u0014\u0010@\u001a\u00020\"8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u0014\u0010.\u001a\u00020$8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b8\u0010PR\u0014\u00104\u001a\u00020&8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\bM\u0010QR\u0014\u0010S\u001a\u00020(8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b,\u0010R"}, d2 = {"Lbr/com/xpinc/acquisition/base/domain/mapper/component/AcquisitionComponentMapper;", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "Lbr/com/xpinc/acquisition/base/model/AcquisitionComponentResponse;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentVO;", "Lbr/com/xpinc/acquisition/base/domain/mapper/titlevalue/AcquisitionTitleValueMapper;", "p0", "Lbr/com/xpinc/acquisition/base/domain/mapper/iconvalue/AcquisitionIconValueMapper;", "p1", "Lbr/com/xpinc/acquisition/base/domain/mapper/simpletitle/AcquisitionSimpleTitleMapper;", "p2", "Lbr/com/xpinc/acquisition/base/domain/mapper/inputquantity/AcquisitionInputQuantityMapper;", "p3", "Lbr/com/xpinc/acquisition/base/domain/mapper/inputvalue/AcquisitionInputValueMapper;", "p4", "Lbr/com/xpinc/acquisition/base/domain/mapper/divider/AcquisitionDividerMapper;", "p5", "Lbr/com/xpinc/acquisition/base/domain/mapper/button/AcquisitionButtonMapper;", "p6", "Lbr/com/xpinc/acquisition/base/domain/mapper/step/AcquisitionStepMapper;", "p7", "Lbr/com/xpinc/acquisition/base/domain/mapper/checkbox/AcquisitionCheckboxMapper;", "p8", "Lbr/com/xpinc/acquisition/base/domain/mapper/dialog/AcquisitionDialogMapper;", "p9", "Lbr/com/xpinc/acquisition/base/domain/mapper/datepicker/AcquisitionDatePickerMapper;", "p10", "Lbr/com/xpinc/acquisition/base/domain/mapper/riskgenius/AcquisitionRiskGeniusBottomSheetMapper;", "p11", "Lbr/com/xpinc/acquisition/base/domain/mapper/actioncell/AcquisitionActionCellMapper;", "p12", "Lbr/com/xpinc/acquisition/base/domain/mapper/radiobutton/AcquisitionRadioButtonMapper;", "p13", "Lbr/com/xpinc/acquisition/base/domain/mapper/feedback/AcquisitionFeedbackMapper;", "p14", "Lbr/com/xpinc/acquisition/base/domain/mapper/welcomeinfo/AcquisitionWelcomeInfoMapper;", "p15", "Lbr/com/xpinc/acquisition/base/domain/mapper/checkboxterm/AcquisitionCheckboxTermMapper;", "p16", "Lbr/com/xpinc/acquisition/base/domain/mapper/riskgenius/AcquisitionRiskGeniusSummaryMapper;", "p17", "Lbr/com/xpinc/acquisition/base/domain/mapper/cellwithicon/AcquisitionCellWithIconMapper;", "p18", "<init>", "(Lbr/com/xpinc/acquisition/base/domain/mapper/titlevalue/AcquisitionTitleValueMapper;Lbr/com/xpinc/acquisition/base/domain/mapper/iconvalue/AcquisitionIconValueMapper;Lbr/com/xpinc/acquisition/base/domain/mapper/simpletitle/AcquisitionSimpleTitleMapper;Lbr/com/xpinc/acquisition/base/domain/mapper/inputquantity/AcquisitionInputQuantityMapper;Lbr/com/xpinc/acquisition/base/domain/mapper/inputvalue/AcquisitionInputValueMapper;Lbr/com/xpinc/acquisition/base/domain/mapper/divider/AcquisitionDividerMapper;Lbr/com/xpinc/acquisition/base/domain/mapper/button/AcquisitionButtonMapper;Lbr/com/xpinc/acquisition/base/domain/mapper/step/AcquisitionStepMapper;Lbr/com/xpinc/acquisition/base/domain/mapper/checkbox/AcquisitionCheckboxMapper;Lbr/com/xpinc/acquisition/base/domain/mapper/dialog/AcquisitionDialogMapper;Lbr/com/xpinc/acquisition/base/domain/mapper/datepicker/AcquisitionDatePickerMapper;Lbr/com/xpinc/acquisition/base/domain/mapper/riskgenius/AcquisitionRiskGeniusBottomSheetMapper;Lbr/com/xpinc/acquisition/base/domain/mapper/actioncell/AcquisitionActionCellMapper;Lbr/com/xpinc/acquisition/base/domain/mapper/radiobutton/AcquisitionRadioButtonMapper;Lbr/com/xpinc/acquisition/base/domain/mapper/feedback/AcquisitionFeedbackMapper;Lbr/com/xpinc/acquisition/base/domain/mapper/welcomeinfo/AcquisitionWelcomeInfoMapper;Lbr/com/xpinc/acquisition/base/domain/mapper/checkboxterm/AcquisitionCheckboxTermMapper;Lbr/com/xpinc/acquisition/base/domain/mapper/riskgenius/AcquisitionRiskGeniusSummaryMapper;Lbr/com/xpinc/acquisition/base/domain/mapper/cellwithicon/AcquisitionCellWithIconMapper;)V", "FlutterError", "(Lbr/com/xpinc/acquisition/base/model/AcquisitionComponentResponse;)Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentVO;", "ICustomTabsCallback", "Lbr/com/xpinc/acquisition/base/domain/mapper/titlevalue/AcquisitionTitleValueMapper;", "IsEnabledMessageCompanion", "Messages_gKt", "Lbr/com/xpinc/acquisition/base/domain/mapper/iconvalue/AcquisitionIconValueMapper;", "IsEnabledMessage", "_CREATION", "Lbr/com/xpinc/acquisition/base/domain/mapper/simpletitle/AcquisitionSimpleTitleMapper;", "WakelockPlusApiCompanioncodec2", "Lbr/com/xpinc/acquisition/base/domain/mapper/inputquantity/AcquisitionInputQuantityMapper;", "ColorUtils", "ArtificialStackFrames", "Lbr/com/xpinc/acquisition/base/domain/mapper/inputvalue/AcquisitionInputValueMapper;", "ColorUtilsCompanion", "ToggleMessageCompanion", "Lbr/com/xpinc/acquisition/base/domain/mapper/divider/AcquisitionDividerMapper;", "WakelockPlusApiCompanion", "Lbr/com/xpinc/acquisition/base/domain/mapper/button/AcquisitionButtonMapper;", "_BOUNDARY", "Lbr/com/xpinc/acquisition/base/domain/mapper/step/AcquisitionStepMapper;", "ToggleMessage", "Lbr/com/xpinc/acquisition/base/domain/mapper/checkbox/AcquisitionCheckboxMapper;", "Lbr/com/xpinc/acquisition/base/domain/mapper/dialog/AcquisitionDialogMapper;", "WakelockPlusApi", "Lbr/com/xpinc/acquisition/base/domain/mapper/datepicker/AcquisitionDatePickerMapper;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "WakelockPlusApiCodec", "Lbr/com/xpinc/acquisition/base/domain/mapper/riskgenius/AcquisitionRiskGeniusBottomSheetMapper;", "Lbr/com/xpinc/acquisition/base/domain/mapper/actioncell/AcquisitionActionCellMapper;", "Lbr/com/xpinc/acquisition/base/domain/mapper/radiobutton/AcquisitionRadioButtonMapper;", "Lbr/com/xpinc/acquisition/base/domain/mapper/feedback/AcquisitionFeedbackMapper;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "ICustomTabsCallbackDefault", "Lbr/com/xpinc/acquisition/base/domain/mapper/welcomeinfo/AcquisitionWelcomeInfoMapper;", "Lbr/com/xpinc/acquisition/base/domain/mapper/checkboxterm/AcquisitionCheckboxTermMapper;", "Lbr/com/xpinc/acquisition/base/domain/mapper/riskgenius/AcquisitionRiskGeniusSummaryMapper;", "Lbr/com/xpinc/acquisition/base/domain/mapper/cellwithicon/AcquisitionCellWithIconMapper;", "CoroutineDebuggingKt"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionComponentMapper implements IMapper<AcquisitionComponentResponse, AcquisitionComponentVO> {
    private static int CoroutineDebuggingKt = 0;
    private static int ICustomTabsService = 1;

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private final AcquisitionInputValueMapper ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final AcquisitionCheckboxTermMapper ICustomTabsCallback;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final AcquisitionActionCellMapper WakelockPlusApiCodec;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final AcquisitionCellWithIconMapper CoroutineDebuggingKt;

    /* JADX INFO: renamed from: ICustomTabsCallback, reason: from kotlin metadata */
    private final AcquisitionTitleValueMapper IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ICustomTabsCallbackDefault, reason: from kotlin metadata */
    private final AcquisitionWelcomeInfoMapper _BOUNDARY;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final AcquisitionButtonMapper Messages_gKt;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final AcquisitionCheckboxMapper ToggleMessageCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final AcquisitionIconValueMapper IsEnabledMessage;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final AcquisitionDialogMapper WakelockPlusApi;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final AcquisitionDividerMapper WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final AcquisitionFeedbackMapper WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private final AcquisitionRiskGeniusBottomSheetMapper WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final AcquisitionDatePickerMapper WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private final AcquisitionRiskGeniusSummaryMapper _CREATION;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private final AcquisitionRadioButtonMapper ArtificialStackFrames;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private final AcquisitionInputQuantityMapper ColorUtils;

    /* JADX INFO: renamed from: _BOUNDARY, reason: from kotlin metadata */
    private final AcquisitionStepMapper ToggleMessage;

    /* JADX INFO: renamed from: _CREATION, reason: from kotlin metadata */
    private final AcquisitionSimpleTitleMapper FlutterError;

    @Inject
    public AcquisitionComponentMapper(AcquisitionTitleValueMapper acquisitionTitleValueMapper, AcquisitionIconValueMapper acquisitionIconValueMapper, AcquisitionSimpleTitleMapper acquisitionSimpleTitleMapper, AcquisitionInputQuantityMapper acquisitionInputQuantityMapper, AcquisitionInputValueMapper acquisitionInputValueMapper, AcquisitionDividerMapper acquisitionDividerMapper, AcquisitionButtonMapper acquisitionButtonMapper, AcquisitionStepMapper acquisitionStepMapper, AcquisitionCheckboxMapper acquisitionCheckboxMapper, AcquisitionDialogMapper acquisitionDialogMapper, AcquisitionDatePickerMapper acquisitionDatePickerMapper, AcquisitionRiskGeniusBottomSheetMapper acquisitionRiskGeniusBottomSheetMapper, AcquisitionActionCellMapper acquisitionActionCellMapper, AcquisitionRadioButtonMapper acquisitionRadioButtonMapper, AcquisitionFeedbackMapper acquisitionFeedbackMapper, AcquisitionWelcomeInfoMapper acquisitionWelcomeInfoMapper, AcquisitionCheckboxTermMapper acquisitionCheckboxTermMapper, AcquisitionRiskGeniusSummaryMapper acquisitionRiskGeniusSummaryMapper, AcquisitionCellWithIconMapper acquisitionCellWithIconMapper) {
        Intrinsics.checkNotNullParameter(acquisitionTitleValueMapper, "");
        Intrinsics.checkNotNullParameter(acquisitionIconValueMapper, "");
        Intrinsics.checkNotNullParameter(acquisitionSimpleTitleMapper, "");
        Intrinsics.checkNotNullParameter(acquisitionInputQuantityMapper, "");
        Intrinsics.checkNotNullParameter(acquisitionInputValueMapper, "");
        Intrinsics.checkNotNullParameter(acquisitionDividerMapper, "");
        Intrinsics.checkNotNullParameter(acquisitionButtonMapper, "");
        Intrinsics.checkNotNullParameter(acquisitionStepMapper, "");
        Intrinsics.checkNotNullParameter(acquisitionCheckboxMapper, "");
        Intrinsics.checkNotNullParameter(acquisitionDialogMapper, "");
        Intrinsics.checkNotNullParameter(acquisitionDatePickerMapper, "");
        Intrinsics.checkNotNullParameter(acquisitionRiskGeniusBottomSheetMapper, "");
        Intrinsics.checkNotNullParameter(acquisitionActionCellMapper, "");
        Intrinsics.checkNotNullParameter(acquisitionRadioButtonMapper, "");
        Intrinsics.checkNotNullParameter(acquisitionFeedbackMapper, "");
        Intrinsics.checkNotNullParameter(acquisitionWelcomeInfoMapper, "");
        Intrinsics.checkNotNullParameter(acquisitionCheckboxTermMapper, "");
        Intrinsics.checkNotNullParameter(acquisitionRiskGeniusSummaryMapper, "");
        Intrinsics.checkNotNullParameter(acquisitionCellWithIconMapper, "");
        this.IsEnabledMessageCompanion = acquisitionTitleValueMapper;
        this.IsEnabledMessage = acquisitionIconValueMapper;
        this.FlutterError = acquisitionSimpleTitleMapper;
        this.ColorUtils = acquisitionInputQuantityMapper;
        this.ColorUtilsCompanion = acquisitionInputValueMapper;
        this.WakelockPlusApiCompanion = acquisitionDividerMapper;
        this.Messages_gKt = acquisitionButtonMapper;
        this.ToggleMessage = acquisitionStepMapper;
        this.ToggleMessageCompanion = acquisitionCheckboxMapper;
        this.WakelockPlusApi = acquisitionDialogMapper;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = acquisitionDatePickerMapper;
        this.WakelockPlusApiCompanioncodec2 = acquisitionRiskGeniusBottomSheetMapper;
        this.WakelockPlusApiCodec = acquisitionActionCellMapper;
        this.ArtificialStackFrames = acquisitionRadioButtonMapper;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = acquisitionFeedbackMapper;
        this._BOUNDARY = acquisitionWelcomeInfoMapper;
        this.ICustomTabsCallback = acquisitionCheckboxTermMapper;
        this._CREATION = acquisitionRiskGeniusSummaryMapper;
        this.CoroutineDebuggingKt = acquisitionCellWithIconMapper;
    }

    @Override // br.com.xpinc.acquisition.commons.mapper.IMapper
    public final /* synthetic */ AcquisitionComponentVO map(AcquisitionComponentResponse acquisitionComponentResponse) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 51;
        ICustomTabsService = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionComponentVO acquisitionComponentVOFlutterError = FlutterError(acquisitionComponentResponse);
        int i4 = ICustomTabsService + 19;
        CoroutineDebuggingKt = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionComponentVOFlutterError;
    }

    private AcquisitionComponentVO FlutterError(AcquisitionComponentResponse p0) {
        AcquisitionTitleValueVO acquisitionTitleValueVOFlutterError;
        int i = 2 % 2;
        if (p0 != null) {
            int i2 = ICustomTabsService + 13;
            CoroutineDebuggingKt = i2 % 128;
            if (i2 % 2 == 0) {
                AcquisitionComponentType.Companion companion = AcquisitionComponentType.INSTANCE;
                switch (WhenMappings.$EnumSwitchMapping$0[AcquisitionComponentType.Companion.IsEnabledMessage(p0.getId()).ordinal()]) {
                    case 1:
                        acquisitionTitleValueVOFlutterError = this.IsEnabledMessageCompanion.FlutterError(p0);
                        break;
                    case 2:
                        acquisitionTitleValueVOFlutterError = AcquisitionIconValueMapper.IsEnabledMessage(p0);
                        break;
                    case 3:
                        acquisitionTitleValueVOFlutterError = this.FlutterError.IsEnabledMessageCompanion(p0);
                        break;
                    case 4:
                        acquisitionTitleValueVOFlutterError = this.ColorUtils.FlutterError(p0);
                        break;
                    case 5:
                        acquisitionTitleValueVOFlutterError = this.ColorUtilsCompanion.FlutterError(p0);
                        break;
                    case 6:
                        acquisitionTitleValueVOFlutterError = this.WakelockPlusApiCompanion.IsEnabledMessage(p0);
                        break;
                    case 7:
                        acquisitionTitleValueVOFlutterError = this.Messages_gKt.IsEnabledMessage(p0);
                        break;
                    case 8:
                        acquisitionTitleValueVOFlutterError = this.ToggleMessage.ColorUtils(p0);
                        break;
                    case 9:
                        acquisitionTitleValueVOFlutterError = this.ToggleMessageCompanion.ColorUtilsCompanion(p0);
                        break;
                    case 10:
                        acquisitionTitleValueVOFlutterError = this.WakelockPlusApi.FlutterError(p0);
                        break;
                    case 11:
                        acquisitionTitleValueVOFlutterError = this.WakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion(p0);
                        int i3 = ICustomTabsService + 7;
                        CoroutineDebuggingKt = i3 % 128;
                        int i4 = i3 % 2;
                        break;
                    case 12:
                        acquisitionTitleValueVOFlutterError = this.ArtificialStackFrames.IsEnabledMessage(p0);
                        break;
                    case 13:
                        acquisitionTitleValueVOFlutterError = AcquisitionRiskGeniusBottomSheetMapper.FlutterError(p0);
                        break;
                    case 14:
                        acquisitionTitleValueVOFlutterError = this.WakelockPlusApiCodec.ColorUtilsCompanion(p0);
                        break;
                    case 15:
                        acquisitionTitleValueVOFlutterError = AcquisitionFeedbackMapper.FlutterError(p0);
                        break;
                    case 16:
                        acquisitionTitleValueVOFlutterError = AcquisitionWelcomeInfoMapper.IsEnabledMessageCompanion(p0);
                        break;
                    case 17:
                        acquisitionTitleValueVOFlutterError = this.ICustomTabsCallback.ColorUtils(p0);
                        break;
                    case 18:
                        acquisitionTitleValueVOFlutterError = AcquisitionRiskGeniusSummaryMapper.FlutterError(p0);
                        break;
                    case 19:
                        acquisitionTitleValueVOFlutterError = this.CoroutineDebuggingKt.ColorUtils(p0);
                        break;
                    case 20:
                        acquisitionTitleValueVOFlutterError = AcquisitionComponentVO.INSTANCE.getDEFAULT();
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
                if (acquisitionTitleValueVOFlutterError != null) {
                    return acquisitionTitleValueVOFlutterError;
                }
            } else {
                AcquisitionComponentType.Companion companion2 = AcquisitionComponentType.INSTANCE;
                int i5 = WhenMappings.$EnumSwitchMapping$0[AcquisitionComponentType.Companion.IsEnabledMessage(p0.getId()).ordinal()];
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }
        return AcquisitionComponentVO.INSTANCE.getDEFAULT();
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtils = 1;
        private static int FlutterError;

        static {
            int[] iArr = new int[AcquisitionComponentType.values().length];
            try {
                iArr[AcquisitionComponentType.TITLE_VALUE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AcquisitionComponentType.ICON_VALUE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AcquisitionComponentType.SIMPLE_TITLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AcquisitionComponentType.INPUT_QUANTITY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AcquisitionComponentType.INPUT_VALUE.ordinal()] = 5;
                int i = ColorUtils + 37;
                FlutterError = i % 128;
                if (i % 2 == 0) {
                    int i2 = 2 % 2;
                }
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[AcquisitionComponentType.DIVIDER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[AcquisitionComponentType.BUTTON.ordinal()] = 7;
                int i3 = 2 % 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[AcquisitionComponentType.STEP.ordinal()] = 8;
                int i4 = ColorUtils + 41;
                FlutterError = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 2 % 2;
                }
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[AcquisitionComponentType.CHECKBOX.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[AcquisitionComponentType.DIALOG.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[AcquisitionComponentType.DATE_PICKER.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[AcquisitionComponentType.RADIO_BUTTON.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[AcquisitionComponentType.RISK_GENIUS_BOTTOM_SHEET.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[AcquisitionComponentType.ACTION_CELL.ordinal()] = 14;
                int i6 = 2 % 2;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[AcquisitionComponentType.FEEDBACK.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[AcquisitionComponentType.WELCOME_INFO.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[AcquisitionComponentType.CHECKBOX_TERM.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[AcquisitionComponentType.RISK_GENIUS_SUMMARY.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[AcquisitionComponentType.TITLE_VALUE_ICON.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[AcquisitionComponentType.UNKNOWN.ordinal()] = 20;
                int i7 = 2 % 2;
            } catch (NoSuchFieldError unused20) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }
}
