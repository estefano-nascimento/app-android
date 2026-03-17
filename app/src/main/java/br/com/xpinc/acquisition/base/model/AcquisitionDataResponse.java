package br.com.xpinc.acquisition.base.model;

import br.com.xpinc.acquisition.base.model.actioncell.AcquisitionActionCellDataResponse;
import br.com.xpinc.acquisition.base.model.button.AcquisitionButtonDataResponse;
import br.com.xpinc.acquisition.base.model.cellwithicon.AcquisitionCellWithIconResponse;
import br.com.xpinc.acquisition.base.model.checkbox.AcquisitionCheckboxDataResponse;
import br.com.xpinc.acquisition.base.model.checkboxterm.AcquisitionCheckboxTermDataResponse;
import br.com.xpinc.acquisition.base.model.datepicker.AcquisitionDatePickerDataResponse;
import br.com.xpinc.acquisition.base.model.dialog.AcquisitionDialogDataResponse;
import br.com.xpinc.acquisition.base.model.divider.AcquisitionDividerDataResponse;
import br.com.xpinc.acquisition.base.model.feedback.AcquisitionFeedbackDataResponse;
import br.com.xpinc.acquisition.base.model.iconvalue.AcquisitionIconValueResponse;
import br.com.xpinc.acquisition.base.model.inputquantity.AcquisitionInputQuantityDataResponse;
import br.com.xpinc.acquisition.base.model.inputvalue.AcquisitionInputValueDataResponse;
import br.com.xpinc.acquisition.base.model.radiobutton.AcquisitionRadioButtonResponse;
import br.com.xpinc.acquisition.base.model.riskgenius.AcquisitionRiskGeniusBottomSheetDataResponse;
import br.com.xpinc.acquisition.base.model.riskgenius.AcquisitionRiskGeniusWidgetResponse;
import br.com.xpinc.acquisition.base.model.simpletitle.AcquisitionSimpleTitleDataResponse;
import br.com.xpinc.acquisition.base.model.step.CheckoutStepDataResponse;
import br.com.xpinc.acquisition.base.model.titlevalue.AcquisitionTitleValueDataResponse;
import br.com.xpinc.acquisition.base.model.welcomeinfo.AcquisitionWelcomeInfoResponse;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b,\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b(\b\u0087\b\u0018\u00002\u00020\u0001Bë\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 \u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010$\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010&¢\u0006\u0004\b(\u0010)J\u0012\u0010*\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b*\u0010+J\u0012\u0010,\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b,\u0010-J\u0012\u0010.\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b.\u0010/J\u0012\u00100\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b0\u00101J\u0012\u00102\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b2\u00103J\u0012\u00104\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b4\u00105J\u0012\u00106\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\b6\u00107J\u0012\u00108\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0004\b8\u00109J\u0012\u0010:\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0004\b:\u0010;J\u0012\u0010<\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0004\b<\u0010=J\u0012\u0010>\u001a\u0004\u0018\u00010\u0016HÆ\u0003¢\u0006\u0004\b>\u0010?J\u0012\u0010@\u001a\u0004\u0018\u00010\u0018HÆ\u0003¢\u0006\u0004\b@\u0010AJ\u0012\u0010B\u001a\u0004\u0018\u00010\u001aHÆ\u0003¢\u0006\u0004\bB\u0010CJ\u0012\u0010D\u001a\u0004\u0018\u00010\u001cHÆ\u0003¢\u0006\u0004\bD\u0010EJ\u0012\u0010F\u001a\u0004\u0018\u00010\u001eHÆ\u0003¢\u0006\u0004\bF\u0010GJ\u0012\u0010H\u001a\u0004\u0018\u00010 HÆ\u0003¢\u0006\u0004\bH\u0010IJ\u0012\u0010J\u001a\u0004\u0018\u00010\"HÆ\u0003¢\u0006\u0004\bJ\u0010KJ\u0012\u0010L\u001a\u0004\u0018\u00010$HÆ\u0003¢\u0006\u0004\bL\u0010MJ\u0012\u0010N\u001a\u0004\u0018\u00010&HÆ\u0003¢\u0006\u0004\bN\u0010OJô\u0001\u0010P\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010$2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010&HÆ\u0001¢\u0006\u0004\bP\u0010QJ\u001a\u0010T\u001a\u00020S2\b\u0010R\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\bT\u0010UJ\u0010\u0010W\u001a\u00020VHÖ\u0001¢\u0006\u0004\bW\u0010XJ\u0010\u0010Z\u001a\u00020YHÖ\u0001¢\u0006\u0004\bZ\u0010[R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\\\u001a\u0004\b]\u0010+R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010^\u001a\u0004\b_\u0010-R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010`\u001a\u0004\ba\u0010/R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010b\u001a\u0004\bc\u00101R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010d\u001a\u0004\be\u00103R\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010f\u001a\u0004\bg\u00105R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010h\u001a\u0004\bi\u00107R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010j\u001a\u0004\bk\u00109R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010l\u001a\u0004\bm\u0010;R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010n\u001a\u0004\bo\u0010=R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010p\u001a\u0004\bq\u0010?R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010r\u001a\u0004\bs\u0010AR\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010t\u001a\u0004\bu\u0010CR\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010v\u001a\u0004\bw\u0010ER\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010x\u001a\u0004\by\u0010GR\u001c\u0010!\u001a\u0004\u0018\u00010 8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010z\u001a\u0004\b{\u0010IR\u001c\u0010#\u001a\u0004\u0018\u00010\"8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010|\u001a\u0004\b}\u0010KR\u001c\u0010%\u001a\u0004\u0018\u00010$8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b%\u0010~\u001a\u0004\b\u007f\u0010MR\u001e\u0010'\u001a\u0004\u0018\u00010&8\u0007X\u0087\u0004¢\u0006\u000e\n\u0005\b'\u0010\u0080\u0001\u001a\u0005\b\u0081\u0001\u0010O"}, d2 = {"Lbr/com/xpinc/acquisition/base/model/AcquisitionDataResponse;", "", "Lbr/com/xpinc/acquisition/base/model/titlevalue/AcquisitionTitleValueDataResponse;", "titleValue", "Lbr/com/xpinc/acquisition/base/model/simpletitle/AcquisitionSimpleTitleDataResponse;", "simpleTitle", "Lbr/com/xpinc/acquisition/base/model/step/CheckoutStepDataResponse;", "step", "Lbr/com/xpinc/acquisition/base/model/inputvalue/AcquisitionInputValueDataResponse;", "inputValue", "Lbr/com/xpinc/acquisition/base/model/inputquantity/AcquisitionInputQuantityDataResponse;", "inputQuantity", "Lbr/com/xpinc/acquisition/base/model/button/AcquisitionButtonDataResponse;", "button", "Lbr/com/xpinc/acquisition/base/model/divider/AcquisitionDividerDataResponse;", "divider", "Lbr/com/xpinc/acquisition/base/model/checkbox/AcquisitionCheckboxDataResponse;", "checkbox", "Lbr/com/xpinc/acquisition/base/model/checkboxterm/AcquisitionCheckboxTermDataResponse;", "checkboxTerm", "Lbr/com/xpinc/acquisition/base/model/feedback/AcquisitionFeedbackDataResponse;", "feedback", "Lbr/com/xpinc/acquisition/base/model/dialog/AcquisitionDialogDataResponse;", "dialog", "Lbr/com/xpinc/acquisition/base/model/datepicker/AcquisitionDatePickerDataResponse;", "datePicker", "Lbr/com/xpinc/acquisition/base/model/iconvalue/AcquisitionIconValueResponse;", "iconValue", "Lbr/com/xpinc/acquisition/base/model/radiobutton/AcquisitionRadioButtonResponse;", "radioButton", "Lbr/com/xpinc/acquisition/base/model/riskgenius/AcquisitionRiskGeniusBottomSheetDataResponse;", "riskGenius", "Lbr/com/xpinc/acquisition/base/model/actioncell/AcquisitionActionCellDataResponse;", "actionCell", "Lbr/com/xpinc/acquisition/base/model/welcomeinfo/AcquisitionWelcomeInfoResponse;", "welcomeInfo", "Lbr/com/xpinc/acquisition/base/model/riskgenius/AcquisitionRiskGeniusWidgetResponse;", "riskGeniusSummary", "Lbr/com/xpinc/acquisition/base/model/cellwithicon/AcquisitionCellWithIconResponse;", "titleValueIcon", "<init>", "(Lbr/com/xpinc/acquisition/base/model/titlevalue/AcquisitionTitleValueDataResponse;Lbr/com/xpinc/acquisition/base/model/simpletitle/AcquisitionSimpleTitleDataResponse;Lbr/com/xpinc/acquisition/base/model/step/CheckoutStepDataResponse;Lbr/com/xpinc/acquisition/base/model/inputvalue/AcquisitionInputValueDataResponse;Lbr/com/xpinc/acquisition/base/model/inputquantity/AcquisitionInputQuantityDataResponse;Lbr/com/xpinc/acquisition/base/model/button/AcquisitionButtonDataResponse;Lbr/com/xpinc/acquisition/base/model/divider/AcquisitionDividerDataResponse;Lbr/com/xpinc/acquisition/base/model/checkbox/AcquisitionCheckboxDataResponse;Lbr/com/xpinc/acquisition/base/model/checkboxterm/AcquisitionCheckboxTermDataResponse;Lbr/com/xpinc/acquisition/base/model/feedback/AcquisitionFeedbackDataResponse;Lbr/com/xpinc/acquisition/base/model/dialog/AcquisitionDialogDataResponse;Lbr/com/xpinc/acquisition/base/model/datepicker/AcquisitionDatePickerDataResponse;Lbr/com/xpinc/acquisition/base/model/iconvalue/AcquisitionIconValueResponse;Lbr/com/xpinc/acquisition/base/model/radiobutton/AcquisitionRadioButtonResponse;Lbr/com/xpinc/acquisition/base/model/riskgenius/AcquisitionRiskGeniusBottomSheetDataResponse;Lbr/com/xpinc/acquisition/base/model/actioncell/AcquisitionActionCellDataResponse;Lbr/com/xpinc/acquisition/base/model/welcomeinfo/AcquisitionWelcomeInfoResponse;Lbr/com/xpinc/acquisition/base/model/riskgenius/AcquisitionRiskGeniusWidgetResponse;Lbr/com/xpinc/acquisition/base/model/cellwithicon/AcquisitionCellWithIconResponse;)V", "component1", "()Lbr/com/xpinc/acquisition/base/model/titlevalue/AcquisitionTitleValueDataResponse;", "component2", "()Lbr/com/xpinc/acquisition/base/model/simpletitle/AcquisitionSimpleTitleDataResponse;", "component3", "()Lbr/com/xpinc/acquisition/base/model/step/CheckoutStepDataResponse;", "component4", "()Lbr/com/xpinc/acquisition/base/model/inputvalue/AcquisitionInputValueDataResponse;", "component5", "()Lbr/com/xpinc/acquisition/base/model/inputquantity/AcquisitionInputQuantityDataResponse;", "component6", "()Lbr/com/xpinc/acquisition/base/model/button/AcquisitionButtonDataResponse;", "component7", "()Lbr/com/xpinc/acquisition/base/model/divider/AcquisitionDividerDataResponse;", "component8", "()Lbr/com/xpinc/acquisition/base/model/checkbox/AcquisitionCheckboxDataResponse;", "component9", "()Lbr/com/xpinc/acquisition/base/model/checkboxterm/AcquisitionCheckboxTermDataResponse;", "component10", "()Lbr/com/xpinc/acquisition/base/model/feedback/AcquisitionFeedbackDataResponse;", "component11", "()Lbr/com/xpinc/acquisition/base/model/dialog/AcquisitionDialogDataResponse;", "component12", "()Lbr/com/xpinc/acquisition/base/model/datepicker/AcquisitionDatePickerDataResponse;", "component13", "()Lbr/com/xpinc/acquisition/base/model/iconvalue/AcquisitionIconValueResponse;", "component14", "()Lbr/com/xpinc/acquisition/base/model/radiobutton/AcquisitionRadioButtonResponse;", "component15", "()Lbr/com/xpinc/acquisition/base/model/riskgenius/AcquisitionRiskGeniusBottomSheetDataResponse;", "component16", "()Lbr/com/xpinc/acquisition/base/model/actioncell/AcquisitionActionCellDataResponse;", "component17", "()Lbr/com/xpinc/acquisition/base/model/welcomeinfo/AcquisitionWelcomeInfoResponse;", "component18", "()Lbr/com/xpinc/acquisition/base/model/riskgenius/AcquisitionRiskGeniusWidgetResponse;", "component19", "()Lbr/com/xpinc/acquisition/base/model/cellwithicon/AcquisitionCellWithIconResponse;", "copy", "(Lbr/com/xpinc/acquisition/base/model/titlevalue/AcquisitionTitleValueDataResponse;Lbr/com/xpinc/acquisition/base/model/simpletitle/AcquisitionSimpleTitleDataResponse;Lbr/com/xpinc/acquisition/base/model/step/CheckoutStepDataResponse;Lbr/com/xpinc/acquisition/base/model/inputvalue/AcquisitionInputValueDataResponse;Lbr/com/xpinc/acquisition/base/model/inputquantity/AcquisitionInputQuantityDataResponse;Lbr/com/xpinc/acquisition/base/model/button/AcquisitionButtonDataResponse;Lbr/com/xpinc/acquisition/base/model/divider/AcquisitionDividerDataResponse;Lbr/com/xpinc/acquisition/base/model/checkbox/AcquisitionCheckboxDataResponse;Lbr/com/xpinc/acquisition/base/model/checkboxterm/AcquisitionCheckboxTermDataResponse;Lbr/com/xpinc/acquisition/base/model/feedback/AcquisitionFeedbackDataResponse;Lbr/com/xpinc/acquisition/base/model/dialog/AcquisitionDialogDataResponse;Lbr/com/xpinc/acquisition/base/model/datepicker/AcquisitionDatePickerDataResponse;Lbr/com/xpinc/acquisition/base/model/iconvalue/AcquisitionIconValueResponse;Lbr/com/xpinc/acquisition/base/model/radiobutton/AcquisitionRadioButtonResponse;Lbr/com/xpinc/acquisition/base/model/riskgenius/AcquisitionRiskGeniusBottomSheetDataResponse;Lbr/com/xpinc/acquisition/base/model/actioncell/AcquisitionActionCellDataResponse;Lbr/com/xpinc/acquisition/base/model/welcomeinfo/AcquisitionWelcomeInfoResponse;Lbr/com/xpinc/acquisition/base/model/riskgenius/AcquisitionRiskGeniusWidgetResponse;Lbr/com/xpinc/acquisition/base/model/cellwithicon/AcquisitionCellWithIconResponse;)Lbr/com/xpinc/acquisition/base/model/AcquisitionDataResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/acquisition/base/model/titlevalue/AcquisitionTitleValueDataResponse;", "getTitleValue", "Lbr/com/xpinc/acquisition/base/model/simpletitle/AcquisitionSimpleTitleDataResponse;", "getSimpleTitle", "Lbr/com/xpinc/acquisition/base/model/step/CheckoutStepDataResponse;", "getStep", "Lbr/com/xpinc/acquisition/base/model/inputvalue/AcquisitionInputValueDataResponse;", "getInputValue", "Lbr/com/xpinc/acquisition/base/model/inputquantity/AcquisitionInputQuantityDataResponse;", "getInputQuantity", "Lbr/com/xpinc/acquisition/base/model/button/AcquisitionButtonDataResponse;", "getButton", "Lbr/com/xpinc/acquisition/base/model/divider/AcquisitionDividerDataResponse;", "getDivider", "Lbr/com/xpinc/acquisition/base/model/checkbox/AcquisitionCheckboxDataResponse;", "getCheckbox", "Lbr/com/xpinc/acquisition/base/model/checkboxterm/AcquisitionCheckboxTermDataResponse;", "getCheckboxTerm", "Lbr/com/xpinc/acquisition/base/model/feedback/AcquisitionFeedbackDataResponse;", "getFeedback", "Lbr/com/xpinc/acquisition/base/model/dialog/AcquisitionDialogDataResponse;", "getDialog", "Lbr/com/xpinc/acquisition/base/model/datepicker/AcquisitionDatePickerDataResponse;", "getDatePicker", "Lbr/com/xpinc/acquisition/base/model/iconvalue/AcquisitionIconValueResponse;", "getIconValue", "Lbr/com/xpinc/acquisition/base/model/radiobutton/AcquisitionRadioButtonResponse;", "getRadioButton", "Lbr/com/xpinc/acquisition/base/model/riskgenius/AcquisitionRiskGeniusBottomSheetDataResponse;", "getRiskGenius", "Lbr/com/xpinc/acquisition/base/model/actioncell/AcquisitionActionCellDataResponse;", "getActionCell", "Lbr/com/xpinc/acquisition/base/model/welcomeinfo/AcquisitionWelcomeInfoResponse;", "getWelcomeInfo", "Lbr/com/xpinc/acquisition/base/model/riskgenius/AcquisitionRiskGeniusWidgetResponse;", "getRiskGeniusSummary", "Lbr/com/xpinc/acquisition/base/model/cellwithicon/AcquisitionCellWithIconResponse;", "getTitleValueIcon"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionDataResponse {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final AcquisitionActionCellDataResponse actionCell;
    private final AcquisitionButtonDataResponse button;
    private final AcquisitionCheckboxDataResponse checkbox;
    private final AcquisitionCheckboxTermDataResponse checkboxTerm;
    private final AcquisitionDatePickerDataResponse datePicker;
    private final AcquisitionDialogDataResponse dialog;
    private final AcquisitionDividerDataResponse divider;
    private final AcquisitionFeedbackDataResponse feedback;
    private final AcquisitionIconValueResponse iconValue;
    private final AcquisitionInputQuantityDataResponse inputQuantity;
    private final AcquisitionInputValueDataResponse inputValue;
    private final AcquisitionRadioButtonResponse radioButton;
    private final AcquisitionRiskGeniusBottomSheetDataResponse riskGenius;
    private final AcquisitionRiskGeniusWidgetResponse riskGeniusSummary;
    private final AcquisitionSimpleTitleDataResponse simpleTitle;
    private final CheckoutStepDataResponse step;
    private final AcquisitionTitleValueDataResponse titleValue;
    private final AcquisitionCellWithIconResponse titleValueIcon;
    private final AcquisitionWelcomeInfoResponse welcomeInfo;

    public AcquisitionDataResponse(AcquisitionTitleValueDataResponse acquisitionTitleValueDataResponse, AcquisitionSimpleTitleDataResponse acquisitionSimpleTitleDataResponse, CheckoutStepDataResponse checkoutStepDataResponse, AcquisitionInputValueDataResponse acquisitionInputValueDataResponse, AcquisitionInputQuantityDataResponse acquisitionInputQuantityDataResponse, AcquisitionButtonDataResponse acquisitionButtonDataResponse, AcquisitionDividerDataResponse acquisitionDividerDataResponse, AcquisitionCheckboxDataResponse acquisitionCheckboxDataResponse, AcquisitionCheckboxTermDataResponse acquisitionCheckboxTermDataResponse, AcquisitionFeedbackDataResponse acquisitionFeedbackDataResponse, AcquisitionDialogDataResponse acquisitionDialogDataResponse, AcquisitionDatePickerDataResponse acquisitionDatePickerDataResponse, AcquisitionIconValueResponse acquisitionIconValueResponse, AcquisitionRadioButtonResponse acquisitionRadioButtonResponse, AcquisitionRiskGeniusBottomSheetDataResponse acquisitionRiskGeniusBottomSheetDataResponse, AcquisitionActionCellDataResponse acquisitionActionCellDataResponse, AcquisitionWelcomeInfoResponse acquisitionWelcomeInfoResponse, AcquisitionRiskGeniusWidgetResponse acquisitionRiskGeniusWidgetResponse, AcquisitionCellWithIconResponse acquisitionCellWithIconResponse) {
        this.titleValue = acquisitionTitleValueDataResponse;
        this.simpleTitle = acquisitionSimpleTitleDataResponse;
        this.step = checkoutStepDataResponse;
        this.inputValue = acquisitionInputValueDataResponse;
        this.inputQuantity = acquisitionInputQuantityDataResponse;
        this.button = acquisitionButtonDataResponse;
        this.divider = acquisitionDividerDataResponse;
        this.checkbox = acquisitionCheckboxDataResponse;
        this.checkboxTerm = acquisitionCheckboxTermDataResponse;
        this.feedback = acquisitionFeedbackDataResponse;
        this.dialog = acquisitionDialogDataResponse;
        this.datePicker = acquisitionDatePickerDataResponse;
        this.iconValue = acquisitionIconValueResponse;
        this.radioButton = acquisitionRadioButtonResponse;
        this.riskGenius = acquisitionRiskGeniusBottomSheetDataResponse;
        this.actionCell = acquisitionActionCellDataResponse;
        this.welcomeInfo = acquisitionWelcomeInfoResponse;
        this.riskGeniusSummary = acquisitionRiskGeniusWidgetResponse;
        this.titleValueIcon = acquisitionCellWithIconResponse;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ AcquisitionDataResponse(AcquisitionTitleValueDataResponse acquisitionTitleValueDataResponse, AcquisitionSimpleTitleDataResponse acquisitionSimpleTitleDataResponse, CheckoutStepDataResponse checkoutStepDataResponse, AcquisitionInputValueDataResponse acquisitionInputValueDataResponse, AcquisitionInputQuantityDataResponse acquisitionInputQuantityDataResponse, AcquisitionButtonDataResponse acquisitionButtonDataResponse, AcquisitionDividerDataResponse acquisitionDividerDataResponse, AcquisitionCheckboxDataResponse acquisitionCheckboxDataResponse, AcquisitionCheckboxTermDataResponse acquisitionCheckboxTermDataResponse, AcquisitionFeedbackDataResponse acquisitionFeedbackDataResponse, AcquisitionDialogDataResponse acquisitionDialogDataResponse, AcquisitionDatePickerDataResponse acquisitionDatePickerDataResponse, AcquisitionIconValueResponse acquisitionIconValueResponse, AcquisitionRadioButtonResponse acquisitionRadioButtonResponse, AcquisitionRiskGeniusBottomSheetDataResponse acquisitionRiskGeniusBottomSheetDataResponse, AcquisitionActionCellDataResponse acquisitionActionCellDataResponse, AcquisitionWelcomeInfoResponse acquisitionWelcomeInfoResponse, AcquisitionRiskGeniusWidgetResponse acquisitionRiskGeniusWidgetResponse, AcquisitionCellWithIconResponse acquisitionCellWithIconResponse, int i, DefaultConstructorMarker defaultConstructorMarker) {
        AcquisitionInputValueDataResponse acquisitionInputValueDataResponse2;
        AcquisitionInputQuantityDataResponse acquisitionInputQuantityDataResponse2;
        AcquisitionCheckboxDataResponse acquisitionCheckboxDataResponse2;
        AcquisitionCheckboxTermDataResponse acquisitionCheckboxTermDataResponse2;
        AcquisitionFeedbackDataResponse acquisitionFeedbackDataResponse2;
        AcquisitionIconValueResponse acquisitionIconValueResponse2;
        AcquisitionRadioButtonResponse acquisitionRadioButtonResponse2;
        AcquisitionActionCellDataResponse acquisitionActionCellDataResponse2;
        AcquisitionRiskGeniusBottomSheetDataResponse acquisitionRiskGeniusBottomSheetDataResponse2;
        AcquisitionCellWithIconResponse acquisitionCellWithIconResponse2;
        Object obj = null;
        AcquisitionTitleValueDataResponse acquisitionTitleValueDataResponse2 = (i & 1) != 0 ? null : acquisitionTitleValueDataResponse;
        AcquisitionSimpleTitleDataResponse acquisitionSimpleTitleDataResponse2 = (i & 2) != 0 ? null : acquisitionSimpleTitleDataResponse;
        CheckoutStepDataResponse checkoutStepDataResponse2 = (i & 4) != 0 ? null : checkoutStepDataResponse;
        if ((i & 8) != 0) {
            int i2 = FlutterError + 109;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 73 / 0;
            }
            int i4 = 2 % 2;
            acquisitionInputValueDataResponse2 = null;
        } else {
            acquisitionInputValueDataResponse2 = acquisitionInputValueDataResponse;
        }
        if ((i & 16) != 0) {
            int i5 = ColorUtils + 5;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
            acquisitionInputQuantityDataResponse2 = null;
        } else {
            acquisitionInputQuantityDataResponse2 = acquisitionInputQuantityDataResponse;
        }
        AcquisitionButtonDataResponse acquisitionButtonDataResponse2 = (i & 32) != 0 ? null : acquisitionButtonDataResponse;
        AcquisitionDividerDataResponse acquisitionDividerDataResponse2 = (i & 64) != 0 ? null : acquisitionDividerDataResponse;
        if ((i & 128) != 0) {
            int i8 = ColorUtils + 113;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
            acquisitionCheckboxDataResponse2 = null;
        } else {
            acquisitionCheckboxDataResponse2 = acquisitionCheckboxDataResponse;
        }
        if ((i & 256) != 0) {
            int i10 = FlutterError + 101;
            ColorUtils = i10 % 128;
            if (i10 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            acquisitionCheckboxTermDataResponse2 = null;
        } else {
            acquisitionCheckboxTermDataResponse2 = acquisitionCheckboxTermDataResponse;
        }
        if ((i & 512) != 0) {
            int i11 = ColorUtils + 75;
            FlutterError = i11 % 128;
            int i12 = i11 % 2;
            acquisitionFeedbackDataResponse2 = null;
        } else {
            acquisitionFeedbackDataResponse2 = acquisitionFeedbackDataResponse;
        }
        AcquisitionDialogDataResponse acquisitionDialogDataResponse2 = (i & 1024) != 0 ? null : acquisitionDialogDataResponse;
        AcquisitionDatePickerDataResponse acquisitionDatePickerDataResponse2 = (i & 2048) != 0 ? null : acquisitionDatePickerDataResponse;
        if ((i & 4096) != 0) {
            int i13 = ColorUtils + 93;
            FlutterError = i13 % 128;
            int i14 = i13 % 2;
            acquisitionIconValueResponse2 = null;
        } else {
            acquisitionIconValueResponse2 = acquisitionIconValueResponse;
        }
        AcquisitionRadioButtonResponse acquisitionRadioButtonResponse3 = (i & 8192) != 0 ? null : acquisitionRadioButtonResponse;
        if ((i & 16384) != 0) {
            int i15 = ColorUtils + 95;
            acquisitionRadioButtonResponse2 = acquisitionRadioButtonResponse3;
            FlutterError = i15 % 128;
            if (i15 % 2 != 0) {
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            acquisitionActionCellDataResponse2 = null;
            acquisitionRiskGeniusBottomSheetDataResponse2 = null;
        } else {
            acquisitionRadioButtonResponse2 = acquisitionRadioButtonResponse3;
            acquisitionActionCellDataResponse2 = null;
            acquisitionRiskGeniusBottomSheetDataResponse2 = acquisitionRiskGeniusBottomSheetDataResponse;
        }
        AcquisitionActionCellDataResponse acquisitionActionCellDataResponse3 = (i & 32768) != 0 ? acquisitionActionCellDataResponse2 : acquisitionActionCellDataResponse;
        Object obj3 = (i & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? acquisitionActionCellDataResponse2 : acquisitionWelcomeInfoResponse;
        Object obj4 = (i & 131072) != 0 ? acquisitionActionCellDataResponse2 : acquisitionRiskGeniusWidgetResponse;
        if ((i & 262144) != 0) {
            int i16 = ColorUtils + 41;
            FlutterError = i16 % 128;
            if (i16 % 2 == 0) {
                int i17 = 2 % 2;
            }
            acquisitionCellWithIconResponse2 = null;
        } else {
            acquisitionCellWithIconResponse2 = acquisitionCellWithIconResponse;
        }
        this(acquisitionTitleValueDataResponse2, acquisitionSimpleTitleDataResponse2, checkoutStepDataResponse2, acquisitionInputValueDataResponse2, acquisitionInputQuantityDataResponse2, acquisitionButtonDataResponse2, acquisitionDividerDataResponse2, acquisitionCheckboxDataResponse2, acquisitionCheckboxTermDataResponse2, acquisitionFeedbackDataResponse2, acquisitionDialogDataResponse2, acquisitionDatePickerDataResponse2, acquisitionIconValueResponse2, acquisitionRadioButtonResponse2, acquisitionRiskGeniusBottomSheetDataResponse2, acquisitionActionCellDataResponse3, obj3, obj4, acquisitionCellWithIconResponse2);
    }

    public final String toString() {
        int i = 2 % 2;
        AcquisitionTitleValueDataResponse acquisitionTitleValueDataResponse = this.titleValue;
        AcquisitionSimpleTitleDataResponse acquisitionSimpleTitleDataResponse = this.simpleTitle;
        CheckoutStepDataResponse checkoutStepDataResponse = this.step;
        AcquisitionInputValueDataResponse acquisitionInputValueDataResponse = this.inputValue;
        AcquisitionInputQuantityDataResponse acquisitionInputQuantityDataResponse = this.inputQuantity;
        AcquisitionButtonDataResponse acquisitionButtonDataResponse = this.button;
        AcquisitionDividerDataResponse acquisitionDividerDataResponse = this.divider;
        AcquisitionCheckboxDataResponse acquisitionCheckboxDataResponse = this.checkbox;
        AcquisitionCheckboxTermDataResponse acquisitionCheckboxTermDataResponse = this.checkboxTerm;
        AcquisitionFeedbackDataResponse acquisitionFeedbackDataResponse = this.feedback;
        AcquisitionDialogDataResponse acquisitionDialogDataResponse = this.dialog;
        AcquisitionDatePickerDataResponse acquisitionDatePickerDataResponse = this.datePicker;
        AcquisitionIconValueResponse acquisitionIconValueResponse = this.iconValue;
        AcquisitionRadioButtonResponse acquisitionRadioButtonResponse = this.radioButton;
        AcquisitionRiskGeniusBottomSheetDataResponse acquisitionRiskGeniusBottomSheetDataResponse = this.riskGenius;
        AcquisitionActionCellDataResponse acquisitionActionCellDataResponse = this.actionCell;
        AcquisitionWelcomeInfoResponse acquisitionWelcomeInfoResponse = this.welcomeInfo;
        AcquisitionRiskGeniusWidgetResponse acquisitionRiskGeniusWidgetResponse = this.riskGeniusSummary;
        AcquisitionCellWithIconResponse acquisitionCellWithIconResponse = this.titleValueIcon;
        StringBuilder sb = new StringBuilder("AcquisitionDataResponse(titleValue=");
        sb.append(acquisitionTitleValueDataResponse);
        sb.append(", simpleTitle=");
        sb.append(acquisitionSimpleTitleDataResponse);
        sb.append(", step=");
        sb.append(checkoutStepDataResponse);
        sb.append(", inputValue=");
        sb.append(acquisitionInputValueDataResponse);
        sb.append(", inputQuantity=");
        sb.append(acquisitionInputQuantityDataResponse);
        sb.append(", button=");
        sb.append(acquisitionButtonDataResponse);
        sb.append(", divider=");
        sb.append(acquisitionDividerDataResponse);
        sb.append(", checkbox=");
        sb.append(acquisitionCheckboxDataResponse);
        sb.append(", checkboxTerm=");
        sb.append(acquisitionCheckboxTermDataResponse);
        sb.append(", feedback=");
        sb.append(acquisitionFeedbackDataResponse);
        sb.append(", dialog=");
        sb.append(acquisitionDialogDataResponse);
        sb.append(", datePicker=");
        sb.append(acquisitionDatePickerDataResponse);
        sb.append(", iconValue=");
        sb.append(acquisitionIconValueResponse);
        sb.append(", radioButton=");
        sb.append(acquisitionRadioButtonResponse);
        sb.append(", riskGenius=");
        sb.append(acquisitionRiskGeniusBottomSheetDataResponse);
        sb.append(", actionCell=");
        sb.append(acquisitionActionCellDataResponse);
        sb.append(", welcomeInfo=");
        sb.append(acquisitionWelcomeInfoResponse);
        sb.append(", riskGeniusSummary=");
        sb.append(acquisitionRiskGeniusWidgetResponse);
        sb.append(", titleValueIcon=");
        sb.append(acquisitionCellWithIconResponse);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 71;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        AcquisitionTitleValueDataResponse acquisitionTitleValueDataResponse;
        int i;
        int i2;
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int i3;
        int i4;
        int iHashCode5;
        int i5;
        int iHashCode6;
        int i6;
        int iHashCode7;
        int i7 = 2 % 2;
        int i8 = FlutterError + 63;
        ColorUtils = i8 % 128;
        if (i8 % 2 == 0) {
            acquisitionTitleValueDataResponse = this.titleValue;
            if (acquisitionTitleValueDataResponse == null) {
                i2 = 1;
                i = i2;
                iHashCode = 0;
            } else {
                i = 1;
                iHashCode = acquisitionTitleValueDataResponse.hashCode();
            }
        } else {
            acquisitionTitleValueDataResponse = this.titleValue;
            if (acquisitionTitleValueDataResponse == null) {
                i2 = 0;
                i = i2;
                iHashCode = 0;
            } else {
                i = 0;
                iHashCode = acquisitionTitleValueDataResponse.hashCode();
            }
        }
        AcquisitionSimpleTitleDataResponse acquisitionSimpleTitleDataResponse = this.simpleTitle;
        int iHashCode8 = acquisitionSimpleTitleDataResponse == null ? 0 : acquisitionSimpleTitleDataResponse.hashCode();
        CheckoutStepDataResponse checkoutStepDataResponse = this.step;
        int iHashCode9 = checkoutStepDataResponse == null ? 0 : checkoutStepDataResponse.hashCode();
        AcquisitionInputValueDataResponse acquisitionInputValueDataResponse = this.inputValue;
        int iHashCode10 = acquisitionInputValueDataResponse == null ? 0 : acquisitionInputValueDataResponse.hashCode();
        AcquisitionInputQuantityDataResponse acquisitionInputQuantityDataResponse = this.inputQuantity;
        int iHashCode11 = acquisitionInputQuantityDataResponse == null ? 0 : acquisitionInputQuantityDataResponse.hashCode();
        AcquisitionButtonDataResponse acquisitionButtonDataResponse = this.button;
        int iHashCode12 = acquisitionButtonDataResponse == null ? 0 : acquisitionButtonDataResponse.hashCode();
        AcquisitionDividerDataResponse acquisitionDividerDataResponse = this.divider;
        if (acquisitionDividerDataResponse == null) {
            int i9 = FlutterError + 103;
            ColorUtils = i9 % 128;
            int i10 = i9 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = acquisitionDividerDataResponse.hashCode();
        }
        AcquisitionCheckboxDataResponse acquisitionCheckboxDataResponse = this.checkbox;
        int iHashCode13 = acquisitionCheckboxDataResponse == null ? 0 : acquisitionCheckboxDataResponse.hashCode();
        AcquisitionCheckboxTermDataResponse acquisitionCheckboxTermDataResponse = this.checkboxTerm;
        int iHashCode14 = acquisitionCheckboxTermDataResponse == null ? 0 : acquisitionCheckboxTermDataResponse.hashCode();
        AcquisitionFeedbackDataResponse acquisitionFeedbackDataResponse = this.feedback;
        if (acquisitionFeedbackDataResponse == null) {
            int i11 = FlutterError + 109;
            ColorUtils = i11 % 128;
            int i12 = i11 % 2;
            iHashCode3 = 0;
        } else {
            iHashCode3 = acquisitionFeedbackDataResponse.hashCode();
        }
        AcquisitionDialogDataResponse acquisitionDialogDataResponse = this.dialog;
        int iHashCode15 = acquisitionDialogDataResponse == null ? 0 : acquisitionDialogDataResponse.hashCode();
        AcquisitionDatePickerDataResponse acquisitionDatePickerDataResponse = this.datePicker;
        int iHashCode16 = acquisitionDatePickerDataResponse == null ? 0 : acquisitionDatePickerDataResponse.hashCode();
        AcquisitionIconValueResponse acquisitionIconValueResponse = this.iconValue;
        int iHashCode17 = acquisitionIconValueResponse == null ? 0 : acquisitionIconValueResponse.hashCode();
        AcquisitionRadioButtonResponse acquisitionRadioButtonResponse = this.radioButton;
        if (acquisitionRadioButtonResponse == null) {
            i3 = i;
            iHashCode4 = 0;
        } else {
            iHashCode4 = acquisitionRadioButtonResponse.hashCode();
            i3 = i;
        }
        AcquisitionRiskGeniusBottomSheetDataResponse acquisitionRiskGeniusBottomSheetDataResponse = this.riskGenius;
        if (acquisitionRiskGeniusBottomSheetDataResponse == null) {
            int i13 = ColorUtils + 121;
            i4 = iHashCode4;
            FlutterError = i13 % 128;
            iHashCode5 = i13 % 2 != 0 ? 1 : 0;
        } else {
            i4 = iHashCode4;
            iHashCode5 = acquisitionRiskGeniusBottomSheetDataResponse.hashCode();
        }
        AcquisitionActionCellDataResponse acquisitionActionCellDataResponse = this.actionCell;
        int iHashCode18 = acquisitionActionCellDataResponse == null ? 0 : acquisitionActionCellDataResponse.hashCode();
        AcquisitionWelcomeInfoResponse acquisitionWelcomeInfoResponse = this.welcomeInfo;
        int iHashCode19 = acquisitionWelcomeInfoResponse == null ? 0 : acquisitionWelcomeInfoResponse.hashCode();
        AcquisitionRiskGeniusWidgetResponse acquisitionRiskGeniusWidgetResponse = this.riskGeniusSummary;
        if (acquisitionRiskGeniusWidgetResponse == null) {
            int i14 = FlutterError + 125;
            i5 = iHashCode18;
            ColorUtils = i14 % 128;
            int i15 = i14 % 2;
            iHashCode6 = 0;
        } else {
            i5 = iHashCode18;
            iHashCode6 = acquisitionRiskGeniusWidgetResponse.hashCode();
        }
        AcquisitionCellWithIconResponse acquisitionCellWithIconResponse = this.titleValueIcon;
        if (acquisitionCellWithIconResponse != null) {
            int i16 = FlutterError + 45;
            i6 = iHashCode6;
            ColorUtils = i16 % 128;
            int i17 = i16 % 2;
            iHashCode7 = acquisitionCellWithIconResponse.hashCode();
        } else {
            i6 = iHashCode6;
            iHashCode7 = i3;
        }
        return (((((((((((((((((((((((((((((((((((iHashCode * 31) + iHashCode8) * 31) + iHashCode9) * 31) + iHashCode10) * 31) + iHashCode11) * 31) + iHashCode12) * 31) + iHashCode2) * 31) + iHashCode13) * 31) + iHashCode14) * 31) + iHashCode3) * 31) + iHashCode15) * 31) + iHashCode16) * 31) + iHashCode17) * 31) + i4) * 31) + iHashCode5) * 31) + i5) * 31) + iHashCode19) * 31) + i6) * 31) + iHashCode7;
    }

    public final AcquisitionWelcomeInfoResponse getWelcomeInfo() {
        int i = 2 % 2;
        int i2 = FlutterError + 35;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        AcquisitionWelcomeInfoResponse acquisitionWelcomeInfoResponse = this.welcomeInfo;
        int i5 = i3 + 79;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return acquisitionWelcomeInfoResponse;
    }

    public final AcquisitionCellWithIconResponse getTitleValueIcon() {
        int i = 2 % 2;
        int i2 = FlutterError + 117;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.titleValueIcon;
        }
        throw null;
    }

    public final AcquisitionTitleValueDataResponse getTitleValue() {
        int i = 2 % 2;
        int i2 = FlutterError + 105;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.titleValue;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final CheckoutStepDataResponse getStep() {
        int i = 2 % 2;
        int i2 = ColorUtils + 55;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        CheckoutStepDataResponse checkoutStepDataResponse = this.step;
        int i5 = i3 + 11;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return checkoutStepDataResponse;
    }

    public final AcquisitionSimpleTitleDataResponse getSimpleTitle() {
        AcquisitionSimpleTitleDataResponse acquisitionSimpleTitleDataResponse;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 87;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            acquisitionSimpleTitleDataResponse = this.simpleTitle;
            int i4 = 60 / 0;
        } else {
            acquisitionSimpleTitleDataResponse = this.simpleTitle;
        }
        int i5 = i2 + 3;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return acquisitionSimpleTitleDataResponse;
        }
        throw null;
    }

    public final AcquisitionRiskGeniusWidgetResponse getRiskGeniusSummary() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 83;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        AcquisitionRiskGeniusWidgetResponse acquisitionRiskGeniusWidgetResponse = this.riskGeniusSummary;
        int i5 = i2 + 93;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return acquisitionRiskGeniusWidgetResponse;
    }

    public final AcquisitionRiskGeniusBottomSheetDataResponse getRiskGenius() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 109;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        AcquisitionRiskGeniusBottomSheetDataResponse acquisitionRiskGeniusBottomSheetDataResponse = this.riskGenius;
        int i4 = i2 + 123;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionRiskGeniusBottomSheetDataResponse;
    }

    public final AcquisitionRadioButtonResponse getRadioButton() {
        int i = 2 % 2;
        int i2 = ColorUtils + 109;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        AcquisitionRadioButtonResponse acquisitionRadioButtonResponse = this.radioButton;
        int i5 = i3 + 85;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 21 / 0;
        }
        return acquisitionRadioButtonResponse;
    }

    public final AcquisitionInputValueDataResponse getInputValue() {
        int i = 2 % 2;
        int i2 = FlutterError + 75;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionInputValueDataResponse acquisitionInputValueDataResponse = this.inputValue;
        if (i3 == 0) {
            int i4 = 96 / 0;
        }
        return acquisitionInputValueDataResponse;
    }

    public final AcquisitionInputQuantityDataResponse getInputQuantity() {
        AcquisitionInputQuantityDataResponse acquisitionInputQuantityDataResponse;
        int i = 2 % 2;
        int i2 = ColorUtils + 23;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            acquisitionInputQuantityDataResponse = this.inputQuantity;
            int i4 = 22 / 0;
        } else {
            acquisitionInputQuantityDataResponse = this.inputQuantity;
        }
        int i5 = i3 + 71;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return acquisitionInputQuantityDataResponse;
    }

    public final AcquisitionIconValueResponse getIconValue() {
        int i = 2 % 2;
        int i2 = FlutterError + 71;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.iconValue;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final AcquisitionFeedbackDataResponse getFeedback() {
        int i = 2 % 2;
        int i2 = ColorUtils + 91;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.feedback;
        }
        throw null;
    }

    public final AcquisitionDividerDataResponse getDivider() {
        int i = 2 % 2;
        int i2 = FlutterError + 105;
        int i3 = i2 % 128;
        ColorUtils = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            throw null;
        }
        AcquisitionDividerDataResponse acquisitionDividerDataResponse = this.divider;
        int i4 = i3 + 27;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return acquisitionDividerDataResponse;
        }
        obj.hashCode();
        throw null;
    }

    public final AcquisitionDialogDataResponse getDialog() {
        int i = 2 % 2;
        int i2 = ColorUtils + 43;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.dialog;
        }
        throw null;
    }

    public final AcquisitionDatePickerDataResponse getDatePicker() {
        int i = 2 % 2;
        int i2 = ColorUtils + 87;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        AcquisitionDatePickerDataResponse acquisitionDatePickerDataResponse = this.datePicker;
        int i5 = i3 + 55;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return acquisitionDatePickerDataResponse;
    }

    public final AcquisitionCheckboxTermDataResponse getCheckboxTerm() {
        int i = 2 % 2;
        int i2 = ColorUtils + 65;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.checkboxTerm;
        }
        throw null;
    }

    public final AcquisitionCheckboxDataResponse getCheckbox() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 5;
        FlutterError = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            throw null;
        }
        AcquisitionCheckboxDataResponse acquisitionCheckboxDataResponse = this.checkbox;
        int i4 = i2 + 67;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return acquisitionCheckboxDataResponse;
        }
        obj.hashCode();
        throw null;
    }

    public final AcquisitionButtonDataResponse getButton() {
        int i = 2 % 2;
        int i2 = ColorUtils + 35;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.button;
        }
        throw null;
    }

    public final AcquisitionActionCellDataResponse getActionCell() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 11;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        AcquisitionActionCellDataResponse acquisitionActionCellDataResponse = this.actionCell;
        int i5 = i2 + 99;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return acquisitionActionCellDataResponse;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = FlutterError + 73;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof AcquisitionDataResponse)) {
            int i4 = FlutterError + 21;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        AcquisitionDataResponse acquisitionDataResponse = (AcquisitionDataResponse) other;
        if (!Intrinsics.areEqual(this.titleValue, acquisitionDataResponse.titleValue)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.simpleTitle, acquisitionDataResponse.simpleTitle)) {
            int i6 = FlutterError + 39;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.step, acquisitionDataResponse.step)) {
            int i8 = FlutterError + 61;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.inputValue, acquisitionDataResponse.inputValue) || !Intrinsics.areEqual(this.inputQuantity, acquisitionDataResponse.inputQuantity)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.button, acquisitionDataResponse.button)) {
            int i10 = FlutterError + 15;
            ColorUtils = i10 % 128;
            int i11 = i10 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.divider, acquisitionDataResponse.divider) || !Intrinsics.areEqual(this.checkbox, acquisitionDataResponse.checkbox)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.checkboxTerm, acquisitionDataResponse.checkboxTerm)) {
            int i12 = ColorUtils + 31;
            FlutterError = i12 % 128;
            int i13 = i12 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.feedback, acquisitionDataResponse.feedback) || !Intrinsics.areEqual(this.dialog, acquisitionDataResponse.dialog) || !Intrinsics.areEqual(this.datePicker, acquisitionDataResponse.datePicker) || !Intrinsics.areEqual(this.iconValue, acquisitionDataResponse.iconValue) || !Intrinsics.areEqual(this.radioButton, acquisitionDataResponse.radioButton) || !Intrinsics.areEqual(this.riskGenius, acquisitionDataResponse.riskGenius) || !Intrinsics.areEqual(this.actionCell, acquisitionDataResponse.actionCell) || !Intrinsics.areEqual(this.welcomeInfo, acquisitionDataResponse.welcomeInfo) || !Intrinsics.areEqual(this.riskGeniusSummary, acquisitionDataResponse.riskGeniusSummary) || !Intrinsics.areEqual(this.titleValueIcon, acquisitionDataResponse.titleValueIcon)) {
            return false;
        }
        int i14 = FlutterError + 61;
        ColorUtils = i14 % 128;
        if (i14 % 2 == 0) {
            int i15 = 8 / 0;
        }
        return true;
    }

    public final AcquisitionDataResponse copy(AcquisitionTitleValueDataResponse titleValue, AcquisitionSimpleTitleDataResponse simpleTitle, CheckoutStepDataResponse step, AcquisitionInputValueDataResponse inputValue, AcquisitionInputQuantityDataResponse inputQuantity, AcquisitionButtonDataResponse button, AcquisitionDividerDataResponse divider, AcquisitionCheckboxDataResponse checkbox, AcquisitionCheckboxTermDataResponse checkboxTerm, AcquisitionFeedbackDataResponse feedback, AcquisitionDialogDataResponse dialog, AcquisitionDatePickerDataResponse datePicker, AcquisitionIconValueResponse iconValue, AcquisitionRadioButtonResponse radioButton, AcquisitionRiskGeniusBottomSheetDataResponse riskGenius, AcquisitionActionCellDataResponse actionCell, AcquisitionWelcomeInfoResponse welcomeInfo, AcquisitionRiskGeniusWidgetResponse riskGeniusSummary, AcquisitionCellWithIconResponse titleValueIcon) {
        int i = 2 % 2;
        AcquisitionDataResponse acquisitionDataResponse = new AcquisitionDataResponse(titleValue, simpleTitle, step, inputValue, inputQuantity, button, divider, checkbox, checkboxTerm, feedback, dialog, datePicker, iconValue, radioButton, riskGenius, actionCell, welcomeInfo, riskGeniusSummary, titleValueIcon);
        int i2 = ColorUtils + 55;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionDataResponse;
    }

    public final AcquisitionCheckboxTermDataResponse component9() {
        int i = 2 % 2;
        int i2 = FlutterError + 49;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        AcquisitionCheckboxTermDataResponse acquisitionCheckboxTermDataResponse = this.checkboxTerm;
        int i5 = i3 + 3;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return acquisitionCheckboxTermDataResponse;
        }
        throw null;
    }

    public final AcquisitionCheckboxDataResponse component8() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 27;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        AcquisitionCheckboxDataResponse acquisitionCheckboxDataResponse = this.checkbox;
        int i5 = i2 + 57;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return acquisitionCheckboxDataResponse;
        }
        throw null;
    }

    public final AcquisitionDividerDataResponse component7() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 41;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        AcquisitionDividerDataResponse acquisitionDividerDataResponse = this.divider;
        int i5 = i2 + 65;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return acquisitionDividerDataResponse;
    }

    public final AcquisitionButtonDataResponse component6() {
        int i = 2 % 2;
        int i2 = ColorUtils + 33;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        AcquisitionButtonDataResponse acquisitionButtonDataResponse = this.button;
        int i5 = i3 + 45;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 65 / 0;
        }
        return acquisitionButtonDataResponse;
    }

    public final AcquisitionInputQuantityDataResponse component5() {
        int i = 2 % 2;
        int i2 = ColorUtils + 33;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.inputQuantity;
        }
        throw null;
    }

    public final AcquisitionInputValueDataResponse component4() {
        int i = 2 % 2;
        int i2 = ColorUtils + 17;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        AcquisitionInputValueDataResponse acquisitionInputValueDataResponse = this.inputValue;
        int i5 = i3 + 69;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return acquisitionInputValueDataResponse;
        }
        throw null;
    }

    public final CheckoutStepDataResponse component3() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 15;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        CheckoutStepDataResponse checkoutStepDataResponse = this.step;
        int i5 = i2 + 105;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return checkoutStepDataResponse;
    }

    public final AcquisitionSimpleTitleDataResponse component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 47;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        AcquisitionSimpleTitleDataResponse acquisitionSimpleTitleDataResponse = this.simpleTitle;
        int i5 = i3 + 123;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return acquisitionSimpleTitleDataResponse;
        }
        throw null;
    }

    public final AcquisitionCellWithIconResponse component19() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 111;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        AcquisitionCellWithIconResponse acquisitionCellWithIconResponse = this.titleValueIcon;
        int i5 = i2 + 65;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 18 / 0;
        }
        return acquisitionCellWithIconResponse;
    }

    public final AcquisitionRiskGeniusWidgetResponse component18() {
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.riskGeniusSummary;
        }
        throw null;
    }

    public final AcquisitionWelcomeInfoResponse component17() {
        int i = 2 % 2;
        int i2 = FlutterError + 61;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        AcquisitionWelcomeInfoResponse acquisitionWelcomeInfoResponse = this.welcomeInfo;
        int i5 = i3 + 63;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return acquisitionWelcomeInfoResponse;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final AcquisitionActionCellDataResponse component16() {
        int i = 2 % 2;
        int i2 = ColorUtils + 75;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        AcquisitionActionCellDataResponse acquisitionActionCellDataResponse = this.actionCell;
        int i4 = i3 + 55;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionActionCellDataResponse;
    }

    public final AcquisitionRiskGeniusBottomSheetDataResponse component15() {
        int i = 2 % 2;
        int i2 = FlutterError + 83;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionRiskGeniusBottomSheetDataResponse acquisitionRiskGeniusBottomSheetDataResponse = this.riskGenius;
        if (i3 == 0) {
            int i4 = 61 / 0;
        }
        return acquisitionRiskGeniusBottomSheetDataResponse;
    }

    public final AcquisitionRadioButtonResponse component14() {
        int i = 2 % 2;
        int i2 = FlutterError + 43;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.radioButton;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final AcquisitionIconValueResponse component13() {
        int i = 2 % 2;
        int i2 = FlutterError + 19;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.iconValue;
        }
        throw null;
    }

    public final AcquisitionDatePickerDataResponse component12() {
        int i = 2 % 2;
        int i2 = FlutterError + 1;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.datePicker;
        }
        throw null;
    }

    public final AcquisitionDialogDataResponse component11() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 79;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        AcquisitionDialogDataResponse acquisitionDialogDataResponse = this.dialog;
        int i5 = i2 + 15;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return acquisitionDialogDataResponse;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final AcquisitionFeedbackDataResponse component10() {
        int i = 2 % 2;
        int i2 = FlutterError + 119;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        AcquisitionFeedbackDataResponse acquisitionFeedbackDataResponse = this.feedback;
        int i5 = i3 + 17;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return acquisitionFeedbackDataResponse;
        }
        throw null;
    }

    public final AcquisitionTitleValueDataResponse component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 111;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        AcquisitionTitleValueDataResponse acquisitionTitleValueDataResponse = this.titleValue;
        int i4 = i2 + 95;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionTitleValueDataResponse;
    }

    public static /* synthetic */ AcquisitionDataResponse copy$default(AcquisitionDataResponse acquisitionDataResponse, AcquisitionTitleValueDataResponse acquisitionTitleValueDataResponse, AcquisitionSimpleTitleDataResponse acquisitionSimpleTitleDataResponse, CheckoutStepDataResponse checkoutStepDataResponse, AcquisitionInputValueDataResponse acquisitionInputValueDataResponse, AcquisitionInputQuantityDataResponse acquisitionInputQuantityDataResponse, AcquisitionButtonDataResponse acquisitionButtonDataResponse, AcquisitionDividerDataResponse acquisitionDividerDataResponse, AcquisitionCheckboxDataResponse acquisitionCheckboxDataResponse, AcquisitionCheckboxTermDataResponse acquisitionCheckboxTermDataResponse, AcquisitionFeedbackDataResponse acquisitionFeedbackDataResponse, AcquisitionDialogDataResponse acquisitionDialogDataResponse, AcquisitionDatePickerDataResponse acquisitionDatePickerDataResponse, AcquisitionIconValueResponse acquisitionIconValueResponse, AcquisitionRadioButtonResponse acquisitionRadioButtonResponse, AcquisitionRiskGeniusBottomSheetDataResponse acquisitionRiskGeniusBottomSheetDataResponse, AcquisitionActionCellDataResponse acquisitionActionCellDataResponse, AcquisitionWelcomeInfoResponse acquisitionWelcomeInfoResponse, AcquisitionRiskGeniusWidgetResponse acquisitionRiskGeniusWidgetResponse, AcquisitionCellWithIconResponse acquisitionCellWithIconResponse, int i, Object obj) {
        AcquisitionCheckboxDataResponse acquisitionCheckboxDataResponse2;
        AcquisitionCheckboxTermDataResponse acquisitionCheckboxTermDataResponse2;
        AcquisitionFeedbackDataResponse acquisitionFeedbackDataResponse2;
        AcquisitionIconValueResponse acquisitionIconValueResponse2;
        AcquisitionRadioButtonResponse acquisitionRadioButtonResponse2;
        AcquisitionRadioButtonResponse acquisitionRadioButtonResponse3;
        AcquisitionRiskGeniusBottomSheetDataResponse acquisitionRiskGeniusBottomSheetDataResponse2;
        AcquisitionRiskGeniusBottomSheetDataResponse acquisitionRiskGeniusBottomSheetDataResponse3;
        AcquisitionWelcomeInfoResponse acquisitionWelcomeInfoResponse2;
        AcquisitionRiskGeniusWidgetResponse acquisitionRiskGeniusWidgetResponse2;
        int i2 = 2 % 2;
        int i3 = FlutterError;
        int i4 = i3 + 81;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        AcquisitionTitleValueDataResponse acquisitionTitleValueDataResponse2 = (i & 1) != 0 ? acquisitionDataResponse.titleValue : acquisitionTitleValueDataResponse;
        AcquisitionSimpleTitleDataResponse acquisitionSimpleTitleDataResponse2 = (i & 2) != 0 ? acquisitionDataResponse.simpleTitle : acquisitionSimpleTitleDataResponse;
        CheckoutStepDataResponse checkoutStepDataResponse2 = (i & 4) != 0 ? acquisitionDataResponse.step : checkoutStepDataResponse;
        AcquisitionInputValueDataResponse acquisitionInputValueDataResponse2 = (i & 8) != 0 ? acquisitionDataResponse.inputValue : acquisitionInputValueDataResponse;
        AcquisitionInputQuantityDataResponse acquisitionInputQuantityDataResponse2 = (i & 16) != 0 ? acquisitionDataResponse.inputQuantity : acquisitionInputQuantityDataResponse;
        AcquisitionButtonDataResponse acquisitionButtonDataResponse2 = (i & 32) != 0 ? acquisitionDataResponse.button : acquisitionButtonDataResponse;
        AcquisitionDividerDataResponse acquisitionDividerDataResponse2 = (i & 64) != 0 ? acquisitionDataResponse.divider : acquisitionDividerDataResponse;
        if ((i & 128) != 0) {
            int i6 = i3 + 27;
            ColorUtils = i6 % 128;
            if (i6 % 2 == 0) {
                acquisitionCheckboxDataResponse2 = acquisitionDataResponse.checkbox;
                int i7 = 3 / 0;
            } else {
                acquisitionCheckboxDataResponse2 = acquisitionDataResponse.checkbox;
            }
        } else {
            acquisitionCheckboxDataResponse2 = acquisitionCheckboxDataResponse;
        }
        if ((i & 256) != 0) {
            int i8 = ColorUtils + 19;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
            acquisitionCheckboxTermDataResponse2 = acquisitionDataResponse.checkboxTerm;
        } else {
            acquisitionCheckboxTermDataResponse2 = acquisitionCheckboxTermDataResponse;
        }
        Object obj2 = null;
        if ((i & 512) != 0) {
            int i10 = ColorUtils + 45;
            FlutterError = i10 % 128;
            if (i10 % 2 != 0) {
                AcquisitionFeedbackDataResponse acquisitionFeedbackDataResponse3 = acquisitionDataResponse.feedback;
                obj2.hashCode();
                throw null;
            }
            acquisitionFeedbackDataResponse2 = acquisitionDataResponse.feedback;
        } else {
            acquisitionFeedbackDataResponse2 = acquisitionFeedbackDataResponse;
        }
        AcquisitionDialogDataResponse acquisitionDialogDataResponse2 = (i & 1024) != 0 ? acquisitionDataResponse.dialog : acquisitionDialogDataResponse;
        AcquisitionDatePickerDataResponse acquisitionDatePickerDataResponse2 = (i & 2048) != 0 ? acquisitionDataResponse.datePicker : acquisitionDatePickerDataResponse;
        AcquisitionIconValueResponse acquisitionIconValueResponse3 = (i & 4096) != 0 ? acquisitionDataResponse.iconValue : acquisitionIconValueResponse;
        if ((i & 8192) != 0) {
            int i11 = FlutterError + 109;
            acquisitionIconValueResponse2 = acquisitionIconValueResponse3;
            ColorUtils = i11 % 128;
            if (i11 % 2 == 0) {
                AcquisitionRadioButtonResponse acquisitionRadioButtonResponse4 = acquisitionDataResponse.radioButton;
                throw null;
            }
            acquisitionRadioButtonResponse2 = acquisitionDataResponse.radioButton;
        } else {
            acquisitionIconValueResponse2 = acquisitionIconValueResponse3;
            acquisitionRadioButtonResponse2 = acquisitionRadioButtonResponse;
        }
        if ((i & 16384) != 0) {
            int i12 = ColorUtils + 63;
            acquisitionRadioButtonResponse3 = acquisitionRadioButtonResponse2;
            FlutterError = i12 % 128;
            if (i12 % 2 != 0) {
                AcquisitionRiskGeniusBottomSheetDataResponse acquisitionRiskGeniusBottomSheetDataResponse4 = acquisitionDataResponse.riskGenius;
                Object obj3 = null;
                obj3.hashCode();
                throw null;
            }
            acquisitionRiskGeniusBottomSheetDataResponse2 = acquisitionDataResponse.riskGenius;
        } else {
            acquisitionRadioButtonResponse3 = acquisitionRadioButtonResponse2;
            acquisitionRiskGeniusBottomSheetDataResponse2 = acquisitionRiskGeniusBottomSheetDataResponse;
        }
        AcquisitionActionCellDataResponse acquisitionActionCellDataResponse2 = (32768 & i) != 0 ? acquisitionDataResponse.actionCell : acquisitionActionCellDataResponse;
        AcquisitionWelcomeInfoResponse acquisitionWelcomeInfoResponse3 = (i & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? acquisitionDataResponse.welcomeInfo : acquisitionWelcomeInfoResponse;
        if ((i & 131072) != 0) {
            acquisitionWelcomeInfoResponse2 = acquisitionWelcomeInfoResponse3;
            int i13 = ColorUtils + 59;
            acquisitionRiskGeniusBottomSheetDataResponse3 = acquisitionRiskGeniusBottomSheetDataResponse2;
            FlutterError = i13 % 128;
            int i14 = i13 % 2;
            acquisitionRiskGeniusWidgetResponse2 = acquisitionDataResponse.riskGeniusSummary;
        } else {
            acquisitionRiskGeniusBottomSheetDataResponse3 = acquisitionRiskGeniusBottomSheetDataResponse2;
            acquisitionWelcomeInfoResponse2 = acquisitionWelcomeInfoResponse3;
            acquisitionRiskGeniusWidgetResponse2 = acquisitionRiskGeniusWidgetResponse;
        }
        return acquisitionDataResponse.copy(acquisitionTitleValueDataResponse2, acquisitionSimpleTitleDataResponse2, checkoutStepDataResponse2, acquisitionInputValueDataResponse2, acquisitionInputQuantityDataResponse2, acquisitionButtonDataResponse2, acquisitionDividerDataResponse2, acquisitionCheckboxDataResponse2, acquisitionCheckboxTermDataResponse2, acquisitionFeedbackDataResponse2, acquisitionDialogDataResponse2, acquisitionDatePickerDataResponse2, acquisitionIconValueResponse2, acquisitionRadioButtonResponse3, acquisitionRiskGeniusBottomSheetDataResponse3, acquisitionActionCellDataResponse2, acquisitionWelcomeInfoResponse2, acquisitionRiskGeniusWidgetResponse2, (i & 262144) != 0 ? acquisitionDataResponse.titleValueIcon : acquisitionCellWithIconResponse);
    }

    public AcquisitionDataResponse() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 524287, null);
    }
}
