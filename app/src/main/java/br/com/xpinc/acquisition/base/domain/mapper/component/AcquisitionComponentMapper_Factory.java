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
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class AcquisitionComponentMapper_Factory implements Factory<AcquisitionComponentMapper> {
    private static int ICustomTabsCallbackDefault = 0;
    private static int ICustomTabsServiceDefault = 1;
    private final Provider<AcquisitionRiskGeniusSummaryMapper> ArtificialStackFrames;
    private final Provider<AcquisitionActionCellMapper> ColorUtils;
    private final Provider<AcquisitionCellWithIconMapper> ColorUtilsCompanion;
    private final Provider<AcquisitionWelcomeInfoMapper> CoroutineDebuggingKt;
    private final Provider<AcquisitionButtonMapper> FlutterError;
    private final Provider<AcquisitionTitleValueMapper> ICustomTabsCallback;
    private final Provider<AcquisitionCheckboxTermMapper> IsEnabledMessage;
    private final Provider<AcquisitionCheckboxMapper> IsEnabledMessageCompanion;
    private final Provider<AcquisitionFeedbackMapper> Messages_gKt;
    private final Provider<AcquisitionDividerMapper> ToggleMessage;
    private final Provider<AcquisitionIconValueMapper> ToggleMessageCompanion;
    private final Provider<AcquisitionDatePickerMapper> WakelockPlusApi;
    private final Provider<AcquisitionRiskGeniusBottomSheetMapper> WakelockPlusApiCodec;
    private final Provider<AcquisitionDialogMapper> WakelockPlusApiCompanion;
    private final Provider<AcquisitionInputQuantityMapper> WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final Provider<AcquisitionRadioButtonMapper> WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final Provider<AcquisitionInputValueMapper> WakelockPlusApiCompanioncodec2;
    private final Provider<AcquisitionStepMapper> _BOUNDARY;
    private final Provider<AcquisitionSimpleTitleMapper> _CREATION;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        AcquisitionComponentMapper acquisitionComponentMapperFlutterError;
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 21;
        ICustomTabsServiceDefault = i2 % 128;
        if (i2 % 2 == 0) {
            acquisitionComponentMapperFlutterError = FlutterError();
            int i3 = 41 / 0;
        } else {
            acquisitionComponentMapperFlutterError = FlutterError();
        }
        int i4 = ICustomTabsCallbackDefault + 47;
        ICustomTabsServiceDefault = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 25 / 0;
        }
        return acquisitionComponentMapperFlutterError;
    }

    private AcquisitionComponentMapper FlutterError() {
        int i = 2 % 2;
        AcquisitionComponentMapper acquisitionComponentMapper = new AcquisitionComponentMapper(this.ICustomTabsCallback.get(), this.ToggleMessageCompanion.get(), this._CREATION.get(), this.WakelockPlusApiCompanionExternalSyntheticLambda0.get(), this.WakelockPlusApiCompanioncodec2.get(), this.ToggleMessage.get(), this.FlutterError.get(), this._BOUNDARY.get(), this.IsEnabledMessageCompanion.get(), this.WakelockPlusApiCompanion.get(), this.WakelockPlusApi.get(), this.WakelockPlusApiCodec.get(), this.ColorUtils.get(), this.WakelockPlusApiCompanionExternalSyntheticLambda1.get(), this.Messages_gKt.get(), this.CoroutineDebuggingKt.get(), this.IsEnabledMessage.get(), this.ArtificialStackFrames.get(), this.ColorUtilsCompanion.get());
        int i2 = ICustomTabsCallbackDefault + 95;
        ICustomTabsServiceDefault = i2 % 128;
        if (i2 % 2 != 0) {
            return acquisitionComponentMapper;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
