package br.com.xpinc.acquisition.components.adapter;

import android.content.Context;
import android.view.View;
import android.widget.RadioGroup;
import android.widget.Space;
import br.com.xpinc.acquisition.analytics.model.AcquisitionAnalyticsVO;
import br.com.xpinc.acquisition.analytics.model.AcquisitionComponentAnalyticsVO;
import br.com.xpinc.acquisition.analytics.model.IAcquisitionAnalytics;
import br.com.xpinc.acquisition.components.AcquisitionInputQuantityValidator;
import br.com.xpinc.acquisition.components.actioncell.AcquisitionActionCellBuilder;
import br.com.xpinc.acquisition.components.actioncell.model.AcquisitionActionCellVO;
import br.com.xpinc.acquisition.components.button.AcquisitionButtonBuilder;
import br.com.xpinc.acquisition.components.button.model.AcquisitionButtonVO;
import br.com.xpinc.acquisition.components.cellwithicon.AcquisitionCellWithIconBuilder;
import br.com.xpinc.acquisition.components.cellwithicon.model.AcquisitionCellWithIconVO;
import br.com.xpinc.acquisition.components.checkbox.AcquisitionCheckboxBuilder;
import br.com.xpinc.acquisition.components.checkbox.model.AcquisitionCheckboxVO;
import br.com.xpinc.acquisition.components.checkboxterm.model.AcquisitionCheckboxTermVO;
import br.com.xpinc.acquisition.components.datepickerinput.AcquisitionDatePickerBuilder;
import br.com.xpinc.acquisition.components.datepickerinput.model.AcquisitionDatePickerVO;
import br.com.xpinc.acquisition.components.dialog.AcquisitionDialogBuilder;
import br.com.xpinc.acquisition.components.dialog.model.AcquisitionDialogVO;
import br.com.xpinc.acquisition.components.divider.AcquisitionDividerView;
import br.com.xpinc.acquisition.components.divider.model.AcquisitionDividerVO;
import br.com.xpinc.acquisition.components.feedback.AcquisitionFeedbackBuilder;
import br.com.xpinc.acquisition.components.feedback.AcquisitionFeedbackView;
import br.com.xpinc.acquisition.components.feedback.model.AcquisitionFeedbackVO;
import br.com.xpinc.acquisition.components.iconvalue.AcquisitionIconValueBuilder;
import br.com.xpinc.acquisition.components.iconvalue.AcquisitionIconValueView;
import br.com.xpinc.acquisition.components.iconvalue.model.AcquisitionIconValueVO;
import br.com.xpinc.acquisition.components.inputquantity.InputQuantityBuilder;
import br.com.xpinc.acquisition.components.inputquantity.model.AcquisitionInputQuantityVO;
import br.com.xpinc.acquisition.components.inputvalue.AcquisitionInputValueBuilder;
import br.com.xpinc.acquisition.components.inputvalue.model.AcquisitionInputValueVO;
import br.com.xpinc.acquisition.components.inputvalue.model.AcquisitionQuantityRoundType;
import br.com.xpinc.acquisition.components.inputvalue.watchers.AcquisitionCustomWatcherControl;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionActionVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentVO;
import br.com.xpinc.acquisition.components.radiobutton.AcquisitionRadioButtonBuilder;
import br.com.xpinc.acquisition.components.radiobutton.model.AcquisitionRadioButtonVO;
import br.com.xpinc.acquisition.components.riskgenius.bottomsheet.AcquisitionRiskBottomSheetListener;
import br.com.xpinc.acquisition.components.riskgenius.bottomsheet.AcquisitionRiskGeniusBottomSheetBuilder;
import br.com.xpinc.acquisition.components.riskgenius.bottomsheet.AcquisitionRiskGeniusBottomSheetView;
import br.com.xpinc.acquisition.components.riskgenius.model.AcquisitionRiskGeniusBottomSheetVO;
import br.com.xpinc.acquisition.components.riskgenius.model.AcquisitionRiskGeniusWidgetVO;
import br.com.xpinc.acquisition.components.riskgenius.summary.AcquisitionRiskGeniusSummaryBuilder;
import br.com.xpinc.acquisition.components.riskgenius.summary.AcquisitionRiskGeniusSummaryView;
import br.com.xpinc.acquisition.components.simpletitle.AcquisitionSimpleTitleBuilder;
import br.com.xpinc.acquisition.components.simpletitle.AcquisitionSimpleTitleView;
import br.com.xpinc.acquisition.components.simpletitle.model.AcquisitionSimpleTitleVO;
import br.com.xpinc.acquisition.components.spacer.AcquisitionSpacerBuilder;
import br.com.xpinc.acquisition.components.spacer.model.AcquisitionSpacerVO;
import br.com.xpinc.acquisition.components.step.AcquisitionStepBuilder;
import br.com.xpinc.acquisition.components.step.model.AcquisitionStepVO;
import br.com.xpinc.acquisition.components.titlevalue.AcquisitionTitleValueBuilder;
import br.com.xpinc.acquisition.components.titlevalue.AcquisitionTitleValueView;
import br.com.xpinc.acquisition.components.titlevalue.model.AcquisitionTitleValueVO;
import br.com.xpinc.acquisition.components.utils.ComponentDependencyListener;
import br.com.xpinc.acquisition.components.utils.ComponentValidationListener;
import br.com.xpinc.acquisition.components.utils.NotifyChangeListener;
import br.com.xpinc.acquisition.components.welcomeinfo.AcquisitionWelcomeInfoBuilder;
import br.com.xpinc.acquisition.components.welcomeinfo.AcquisitionWelcomeInfoView;
import br.com.xpinc.acquisition.components.welcomeinfo.model.AcquisitionWelcomeInfoVO;
import br.com.xpinc.mobile.commons.dynamiclink.domain.SelectedDynamicLinkEnvironmentImpl_Factory;
import br.com.xpinc.widgets.tabbar.R;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.tencent.could.component.common.ai.log.AiLogConfig;
import com.xpinc.soma.cells.cell.SomaCell;
import com.xpinc.soma.dialog.SomaDialog;
import com.xpinc.soma.inputs.SomaTransactions;
import com.xpinc.soma.inputs.SomaUnits;
import com.xpinc.soma.stepper.somastep.SomaStep;
import com.xpinc.soma.textfield.SomaInputLayout;
import com.xpinc.soma.toggles.SomaCheckBox;
import io.reactivex.internal.operators.observable.ObservableMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000ì\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00062\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000e\u001a\u00020\r2\u0012\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\f0\u000b\"\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u000e\u0010\u0016J\u0017\u0010\u000e\u001a\u00020\u00182\u0006\u0010\u0003\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u000e\u0010\u0019J\u0017\u0010\t\u001a\u00020\u001b2\u0006\u0010\u0003\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\t\u0010\u001cJ\u0017\u0010\t\u001a\u00020\u001e2\u0006\u0010\u0003\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\t\u0010\u001fJ\u0017\u0010\t\u001a\u00020!2\u0006\u0010\u0003\u001a\u00020 H\u0002¢\u0006\u0004\b\t\u0010\"J\u0017\u0010\u0013\u001a\u00020$2\u0006\u0010\u0003\u001a\u00020#H\u0002¢\u0006\u0004\b\u0013\u0010%J\u0017\u0010\t\u001a\u00020'2\u0006\u0010\u0003\u001a\u00020&H\u0002¢\u0006\u0004\b\t\u0010(J\u0017\u0010\u0013\u001a\u00020*2\u0006\u0010\u0003\u001a\u00020)H\u0002¢\u0006\u0004\b\u0013\u0010+J\u0017\u0010.\u001a\u00020-2\u0006\u0010\u0003\u001a\u00020,H\u0002¢\u0006\u0004\b.\u0010/J\u0017\u0010\u0013\u001a\u0002012\u0006\u0010\u0003\u001a\u000200H\u0002¢\u0006\u0004\b\u0013\u00102J\u0017\u0010\t\u001a\u0002042\u0006\u0010\u0003\u001a\u000203H\u0002¢\u0006\u0004\b\t\u00105J\u0017\u0010\u0013\u001a\u0002072\u0006\u0010\u0003\u001a\u000206H\u0002¢\u0006\u0004\b\u0013\u00108J\u0017\u0010:\u001a\u00020\r2\u0006\u0010\u0003\u001a\u000209H\u0002¢\u0006\u0004\b:\u0010;J\u0017\u0010\t\u001a\u00020=2\u0006\u0010\u0003\u001a\u00020<H\u0002¢\u0006\u0004\b\t\u0010>J\u0017\u0010\u0013\u001a\u00020@2\u0006\u0010\u0003\u001a\u00020?H\u0002¢\u0006\u0004\b\u0013\u0010AJ\u0017\u0010:\u001a\u00020C2\u0006\u0010\u0003\u001a\u00020BH\u0002¢\u0006\u0004\b:\u0010DJ\u0017\u0010\u0013\u001a\u00020F2\u0006\u0010\u0003\u001a\u00020EH\u0002¢\u0006\u0004\b\u0013\u0010GJ\u0017\u0010:\u001a\u00020I2\u0006\u0010\u0003\u001a\u00020HH\u0002¢\u0006\u0004\b:\u0010JJ\u0017\u0010\u000e\u001a\u00020@2\u0006\u0010\u0003\u001a\u00020KH\u0002¢\u0006\u0004\b\u000e\u0010LR\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR \u0010:\u001a\b\u0012\u0004\u0012\u00020P0O8\u0017X\u0096\u0004¢\u0006\f\n\u0004\bQ\u0010R\u001a\u0004\b\t\u0010SR \u0010\u000e\u001a\b\u0012\u0004\u0012\u00020T0O8\u0017X\u0097\u0004¢\u0006\f\n\u0004\bU\u0010R\u001a\u0004\b\u0013\u0010SR1\u0010\u0013\u001a\u0017\u0012\u000b\u0012\t\u0018\u00010W¢\u0006\u0002\bX\u0012\u0004\u0012\u00020\r\u0018\u00010V8\u0006@\u0007X\u0087\u000e¢\u0006\f\n\u0004\bY\u0010Z\"\u0004\b\u000e\u0010[R+\u0010.\u001a\u0017\u0012\u000b\u0012\t\u0018\u00010\\¢\u0006\u0002\bX\u0012\u0004\u0012\u00020\r\u0018\u00010V8\u0006@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b.\u0010ZR1\u0010M\u001a\u0017\u0012\u000b\u0012\t\u0018\u000103¢\u0006\u0002\bX\u0012\u0004\u0012\u00020\r\u0018\u00010V8\u0006@\u0007X\u0087\u000e¢\u0006\f\n\u0004\b]\u0010Z\"\u0004\b\t\u0010[R1\u0010Q\u001a\u0017\u0012\u000b\u0012\t\u0018\u000109¢\u0006\u0002\bX\u0012\u0004\u0012\u00020\r\u0018\u00010V8\u0006@\u0007X\u0087\u000e¢\u0006\f\n\u0004\b^\u0010Z\"\u0004\b\u0013\u0010[R8\u0010b\u001a$\u0012\u000b\u0012\t\u0018\u00010`¢\u0006\u0002\bX\u0012\u000b\u0012\t\u0018\u000109¢\u0006\u0002\bX\u0012\u0004\u0012\u00020\r\u0018\u00010_8\u0006@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b:\u0010aR8\u0010c\u001a$\u0012\u000b\u0012\t\u0018\u000109¢\u0006\u0002\bX\u0012\u000b\u0012\t\u0018\u000109¢\u0006\u0002\bX\u0012\u0004\u0012\u00020\r\u0018\u00010_8\u0006@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b\u000e\u0010aR6\u0010e\u001a\"\u0012\t\u0012\u00070d¢\u0006\u0002\bX\u0012\u000b\u0012\t\u0018\u000109¢\u0006\u0002\bX\u0012\u0004\u0012\u00020\r\u0018\u00010_8\u0006@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b\t\u0010aR\u001e\u0010j\u001a\u0004\u0018\u00010f8\u0006@\u0007X\u0087\u000e¢\u0006\f\n\u0004\bg\u0010h\"\u0004\b\u0013\u0010iR\u001e\u0010Y\u001a\u0004\u0018\u00010k8\u0006@\u0007X\u0087\u000e¢\u0006\f\n\u0004\bl\u0010m\"\u0004\b\u000e\u0010nR\u0018\u0010]\u001a\u0004\u0018\u00010o8\u0006@\u0006X\u0087\f¢\u0006\u0006\n\u0004\bb\u0010pR\u001c\u0010u\u001a\u00020q8\u0006@\u0007X\u0087\u000e¢\u0006\f\n\u0004\br\u0010s\"\u0004\b\t\u0010tR\u001e\u0010y\u001a\u0004\u0018\u00010v8\u0006@\u0007X\u0087\u000e¢\u0006\f\n\u0004\bj\u0010w\"\u0004\b\t\u0010xR\u001e\u0010l\u001a\u0004\u0018\u00010z8\u0006@\u0007X\u0087\u000e¢\u0006\f\n\u0004\bc\u0010{\"\u0004\b.\u0010|R?\u0010r\u001a%\u0012\u0019\u0012\u0017\u0012\u0006\u0012\u0004\u0018\u00010W\u0012\u0006\u0012\u0004\u0018\u00010~0}¢\u0006\u0002\bX\u0012\u0004\u0012\u00020\r\u0018\u00010V8\u0006@\u0007X\u0087\u000e¢\u0006\f\n\u0004\bu\u0010Z\"\u0004\b:\u0010[R\u0019\u0010^\u001a\u0004\u0018\u00010\u007f8\u0006@\u0006X\u0087\f¢\u0006\u0007\n\u0005\b\u0013\u0010\u0080\u0001R\u001a\u0010g\u001a\b\u0012\u0004\u0012\u00020\f0O8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\by\u0010R"}, d2 = {"Lbr/com/xpinc/acquisition/components/adapter/AcquisitionComponentAdapter;", "Lbr/com/xpinc/acquisition/components/utils/NotifyChangeListener;", "Landroid/content/Context;", "p0", "<init>", "(Landroid/content/Context;)V", "", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentVO;", "Landroid/view/View;", "IsEnabledMessage", "(Ljava/util/List;)Ljava/util/List;", "", "Lbr/com/xpinc/acquisition/components/inputvalue/watchers/AcquisitionCustomWatcherControl;", "", "IsEnabledMessageCompanion", "([Lbr/com/xpinc/acquisition/components/inputvalue/watchers/AcquisitionCustomWatcherControl;)V", "()V", "Lbr/com/xpinc/acquisition/components/feedback/model/AcquisitionFeedbackVO;", "Lbr/com/xpinc/acquisition/components/feedback/AcquisitionFeedbackView;", "FlutterError", "(Lbr/com/xpinc/acquisition/components/feedback/model/AcquisitionFeedbackVO;)Lbr/com/xpinc/acquisition/components/feedback/AcquisitionFeedbackView;", "Lbr/com/xpinc/acquisition/components/button/model/AcquisitionButtonVO;", "(Lbr/com/xpinc/acquisition/components/button/model/AcquisitionButtonVO;)Landroid/view/View;", "Lbr/com/xpinc/acquisition/components/titlevalue/model/AcquisitionTitleValueVO;", "Lbr/com/xpinc/acquisition/components/titlevalue/AcquisitionTitleValueView;", "(Lbr/com/xpinc/acquisition/components/titlevalue/model/AcquisitionTitleValueVO;)Lbr/com/xpinc/acquisition/components/titlevalue/AcquisitionTitleValueView;", "Lbr/com/xpinc/acquisition/components/simpletitle/model/AcquisitionSimpleTitleVO;", "Lbr/com/xpinc/acquisition/components/simpletitle/AcquisitionSimpleTitleView;", "(Lbr/com/xpinc/acquisition/components/simpletitle/model/AcquisitionSimpleTitleVO;)Lbr/com/xpinc/acquisition/components/simpletitle/AcquisitionSimpleTitleView;", "Lbr/com/xpinc/acquisition/components/checkbox/model/AcquisitionCheckboxVO;", "Lcom/xpinc/soma/toggles/SomaCheckBox;", "(Lbr/com/xpinc/acquisition/components/checkbox/model/AcquisitionCheckboxVO;)Lcom/xpinc/soma/toggles/SomaCheckBox;", "Lbr/com/xpinc/acquisition/components/checkboxterm/model/AcquisitionCheckboxTermVO;", "Lbr/com/xpinc/acquisition/components/checkboxterm/AcquisitionCheckboxTermView;", "(Lbr/com/xpinc/acquisition/components/checkboxterm/model/AcquisitionCheckboxTermVO;)Lbr/com/xpinc/acquisition/components/checkboxterm/AcquisitionCheckboxTermView;", "Lbr/com/xpinc/acquisition/components/dialog/model/AcquisitionDialogVO;", "Lcom/xpinc/soma/dialog/SomaDialog;", "(Lbr/com/xpinc/acquisition/components/dialog/model/AcquisitionDialogVO;)Lcom/xpinc/soma/dialog/SomaDialog;", "Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionInputValueVO;", "Lcom/xpinc/soma/inputs/SomaTransactions;", "(Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionInputValueVO;)Lcom/xpinc/soma/inputs/SomaTransactions;", "Lbr/com/xpinc/acquisition/components/inputquantity/model/AcquisitionInputQuantityVO;", "Lcom/xpinc/soma/inputs/SomaUnits;", "(Lbr/com/xpinc/acquisition/components/inputquantity/model/AcquisitionInputQuantityVO;)Lcom/xpinc/soma/inputs/SomaUnits;", "Lbr/com/xpinc/acquisition/components/step/model/AcquisitionStepVO;", "Lcom/xpinc/soma/stepper/somastep/SomaStep;", "ColorUtils", "(Lbr/com/xpinc/acquisition/components/step/model/AcquisitionStepVO;)Lcom/xpinc/soma/stepper/somastep/SomaStep;", "Lbr/com/xpinc/acquisition/components/spacer/model/AcquisitionSpacerVO;", "Landroid/widget/Space;", "(Lbr/com/xpinc/acquisition/components/spacer/model/AcquisitionSpacerVO;)Landroid/widget/Space;", "Lbr/com/xpinc/acquisition/components/datepickerinput/model/AcquisitionDatePickerVO;", "Lcom/xpinc/soma/textfield/SomaInputLayout;", "(Lbr/com/xpinc/acquisition/components/datepickerinput/model/AcquisitionDatePickerVO;)Lcom/xpinc/soma/textfield/SomaInputLayout;", "Lbr/com/xpinc/acquisition/components/riskgenius/model/AcquisitionRiskGeniusWidgetVO;", "Lbr/com/xpinc/acquisition/components/riskgenius/summary/AcquisitionRiskGeniusSummaryView;", "(Lbr/com/xpinc/acquisition/components/riskgenius/model/AcquisitionRiskGeniusWidgetVO;)Lbr/com/xpinc/acquisition/components/riskgenius/summary/AcquisitionRiskGeniusSummaryView;", "", "ColorUtilsCompanion", "(Ljava/lang/String;)V", "Lbr/com/xpinc/acquisition/components/radiobutton/model/AcquisitionRadioButtonVO;", "Landroid/widget/RadioGroup;", "(Lbr/com/xpinc/acquisition/components/radiobutton/model/AcquisitionRadioButtonVO;)Landroid/widget/RadioGroup;", "Lbr/com/xpinc/acquisition/components/actioncell/model/AcquisitionActionCellVO;", "Lcom/xpinc/soma/cells/cell/SomaCell;", "(Lbr/com/xpinc/acquisition/components/actioncell/model/AcquisitionActionCellVO;)Lcom/xpinc/soma/cells/cell/SomaCell;", "Lbr/com/xpinc/acquisition/components/iconvalue/model/AcquisitionIconValueVO;", "Lbr/com/xpinc/acquisition/components/iconvalue/AcquisitionIconValueView;", "(Lbr/com/xpinc/acquisition/components/iconvalue/model/AcquisitionIconValueVO;)Lbr/com/xpinc/acquisition/components/iconvalue/AcquisitionIconValueView;", "Lbr/com/xpinc/acquisition/components/riskgenius/model/AcquisitionRiskGeniusBottomSheetVO;", "Lbr/com/xpinc/acquisition/components/riskgenius/bottomsheet/AcquisitionRiskGeniusBottomSheetView;", "(Lbr/com/xpinc/acquisition/components/riskgenius/model/AcquisitionRiskGeniusBottomSheetVO;)Lbr/com/xpinc/acquisition/components/riskgenius/bottomsheet/AcquisitionRiskGeniusBottomSheetView;", "Lbr/com/xpinc/acquisition/components/welcomeinfo/model/AcquisitionWelcomeInfoVO;", "Lbr/com/xpinc/acquisition/components/welcomeinfo/AcquisitionWelcomeInfoView;", "(Lbr/com/xpinc/acquisition/components/welcomeinfo/model/AcquisitionWelcomeInfoVO;)Lbr/com/xpinc/acquisition/components/welcomeinfo/AcquisitionWelcomeInfoView;", "Lbr/com/xpinc/acquisition/components/cellwithicon/model/AcquisitionCellWithIconVO;", "(Lbr/com/xpinc/acquisition/components/cellwithicon/model/AcquisitionCellWithIconVO;)Lcom/xpinc/soma/cells/cell/SomaCell;", "Messages_gKt", "Landroid/content/Context;", "", "Lbr/com/xpinc/acquisition/components/utils/ComponentDependencyListener;", "WakelockPlusApiCompanion", "Ljava/util/List;", "()Ljava/util/List;", "Lbr/com/xpinc/acquisition/components/utils/ComponentValidationListener;", "ICustomTabsCallbackDefault", "Lkotlin/Function1;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionActionVO;", "Lkotlin/ParameterName;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Lkotlin/jvm/functions/Function1;", "(Lkotlin/jvm/functions/Function1;)V", "Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsVO;", "ArtificialStackFrames", "CoroutineDebuggingKt", "Lkotlin/Function2;", "", "Lkotlin/jvm/functions/Function2;", "ToggleMessageCompanion", "ToggleMessage", "", "WakelockPlusApi", "Lbr/com/xpinc/acquisition/components/titlevalue/AcquisitionTitleValueView$Listener;", "_BOUNDARY", "Lbr/com/xpinc/acquisition/components/titlevalue/AcquisitionTitleValueView$Listener;", "(Lbr/com/xpinc/acquisition/components/titlevalue/AcquisitionTitleValueView$Listener;)V", "WakelockPlusApiCompanionExternalSyntheticLambda0", "Lbr/com/xpinc/acquisition/components/riskgenius/bottomsheet/AcquisitionRiskBottomSheetListener;", "ICustomTabsCallback", "Lbr/com/xpinc/acquisition/components/riskgenius/bottomsheet/AcquisitionRiskBottomSheetListener;", "(Lbr/com/xpinc/acquisition/components/riskgenius/bottomsheet/AcquisitionRiskBottomSheetListener;)V", "Lbr/com/xpinc/acquisition/components/simpletitle/AcquisitionSimpleTitleView$Listener;", "Lbr/com/xpinc/acquisition/components/simpletitle/AcquisitionSimpleTitleView$Listener;", "Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionQuantityRoundType;", "_CREATION", "Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionQuantityRoundType;", "(Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionQuantityRoundType;)V", "WakelockPlusApiCompanioncodec2", "Lbr/com/xpinc/acquisition/components/adapter/AcquisitionInputValueValidator;", "Lbr/com/xpinc/acquisition/components/adapter/AcquisitionInputValueValidator;", "(Lbr/com/xpinc/acquisition/components/adapter/AcquisitionInputValueValidator;)V", "WakelockPlusApiCodec", "Lbr/com/xpinc/acquisition/components/AcquisitionInputQuantityValidator;", "Lbr/com/xpinc/acquisition/components/AcquisitionInputQuantityValidator;", "(Lbr/com/xpinc/acquisition/components/AcquisitionInputQuantityValidator;)V", "Lkotlin/Pair;", "Lbr/com/xpinc/acquisition/analytics/model/AcquisitionComponentAnalyticsVO;", "Lbr/com/xpinc/acquisition/analytics/model/IAcquisitionAnalytics;", "Lbr/com/xpinc/acquisition/analytics/model/IAcquisitionAnalytics;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionComponentAdapter extends NotifyChangeListener {
    private static int ICustomTabsService = 0;
    private static int ICustomTabsServiceDefault = 1;

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private Function1<? super AcquisitionDatePickerVO, Unit> Messages_gKt;
    public Function1<? super AcquisitionAnalyticsVO, Unit> ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public Function2<? super Integer, ? super String, Unit> ToggleMessageCompanion;

    /* JADX INFO: renamed from: CoroutineDebuggingKt, reason: from kotlin metadata */
    private Function1<? super String, Unit> WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public IAcquisitionAnalytics CoroutineDebuggingKt;

    /* JADX INFO: renamed from: ICustomTabsCallback, reason: from kotlin metadata */
    private AcquisitionRiskBottomSheetListener WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: ICustomTabsCallbackDefault, reason: from kotlin metadata */
    private final List<ComponentValidationListener> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public Function2<? super Boolean, ? super String, Unit> WakelockPlusApi;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public Function2<? super String, ? super String, Unit> ToggleMessage;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final Context IsEnabledMessage;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private AcquisitionInputQuantityValidator ICustomTabsCallback;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    public AcquisitionSimpleTitleView.Listener ArtificialStackFrames;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private final List<AcquisitionCustomWatcherControl> _BOUNDARY;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final List<ComponentDependencyListener> ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private AcquisitionInputValueValidator WakelockPlusApiCodec;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private Function1<? super AcquisitionActionVO, Unit> FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private Function1<? super Pair<AcquisitionActionVO, AcquisitionComponentAnalyticsVO>, Unit> _CREATION;

    /* JADX INFO: renamed from: _BOUNDARY, reason: from kotlin metadata */
    private AcquisitionTitleValueView.Listener WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: _CREATION, reason: from kotlin metadata */
    private AcquisitionQuantityRoundType WakelockPlusApiCompanioncodec2;

    public static /* synthetic */ Object IsEnabledMessage(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i6;
        int i8 = ~(i7 | i4);
        int i9 = ~(i4 | i6);
        int i10 = i7 | (~i4);
        int i11 = i9 | (~(i10 | i3));
        int i12 = (~i3) | i10;
        int i13 = i4 + i6 + i2 + (1134938392 * i) + ((-1730424158) * i5);
        int i14 = i13 * i13;
        int i15 = (1345404558 * i4) + 1061748736 + ((-382549644) * i6) + (1727954202 * i8) + ((-1283506547) * i11) + (1283506547 * i12) + ((-1666056192) * i2) + (1924136960 * i) + (748945408 * i5) + (912850944 * i14);
        int i16 = (i4 * 1914917686) + 639827133 + (i6 * 1914918628) + (i8 * (-942)) + (i11 * (-471)) + (i12 * 471) + (i2 * 1914918157) + (i * (-1451741640)) + (i5 * (-1338016710)) + (i14 * (-1605042176));
        switch (i15 + (i16 * i16 * (-230752256))) {
            case 1:
                return IsEnabledMessage(objArr);
            case 2:
                return ColorUtils(objArr);
            case 3:
                return ColorUtilsCompanion(objArr);
            case 4:
                return IsEnabledMessageCompanion(objArr);
            case 5:
                return ToggleMessageCompanion(objArr);
            case 6:
                return ToggleMessage(objArr);
            case 7:
                return Messages_gKt(objArr);
            case 8:
                return WakelockPlusApi(objArr);
            case 9:
                AcquisitionComponentAdapter acquisitionComponentAdapter = (AcquisitionComponentAdapter) objArr[0];
                AcquisitionDialogVO acquisitionDialogVO = (AcquisitionDialogVO) objArr[1];
                int i17 = 2 % 2;
                AcquisitionDialogBuilder acquisitionDialogBuilder = new AcquisitionDialogBuilder(acquisitionComponentAdapter.IsEnabledMessage);
                acquisitionComponentAdapter.IsEnabledMessage().add(acquisitionDialogBuilder);
                SomaDialog somaDialogColorUtils = acquisitionDialogBuilder.ColorUtils(acquisitionDialogVO);
                int i18 = ICustomTabsServiceDefault + 87;
                ICustomTabsService = i18 % 128;
                int i19 = i18 % 2;
                return somaDialogColorUtils;
            case 10:
                return WakelockPlusApiCompanion(objArr);
            default:
                return FlutterError(objArr);
        }
    }

    public AcquisitionComponentAdapter(Context context) {
        Intrinsics.checkNotNullParameter(context, "");
        this.IsEnabledMessage = context;
        this.ColorUtilsCompanion = new ArrayList();
        this.IsEnabledMessageCompanion = new ArrayList();
        this.WakelockPlusApiCompanioncodec2 = AcquisitionQuantityRoundType.FLOOR;
        this._BOUNDARY = new ArrayList();
    }

    public final List<View> IsEnabledMessage(List<? extends AcquisitionComponentVO> p0) {
        int i = 2;
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = p0.iterator();
        while (true) {
            Object obj = null;
            byte b = 0;
            byte b2 = 0;
            if (!it.hasNext()) {
                int i3 = ICustomTabsServiceDefault + 31;
                ICustomTabsService = i3 % 128;
                if (i3 % 2 == 0) {
                    return arrayList;
                }
                obj.hashCode();
                throw null;
            }
            AcquisitionComponentVO acquisitionComponentVO = (AcquisitionComponentVO) it.next();
            if (acquisitionComponentVO instanceof AcquisitionTitleValueVO) {
                arrayList.add(IsEnabledMessageCompanion((AcquisitionTitleValueVO) acquisitionComponentVO));
            } else if (acquisitionComponentVO instanceof AcquisitionSimpleTitleVO) {
                arrayList.add((AcquisitionSimpleTitleView) IsEnabledMessage(new Object[]{this, (AcquisitionSimpleTitleVO) acquisitionComponentVO}, R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), -1689485761, R.string.IsEnabledMessage(), 1689485769));
            } else if (acquisitionComponentVO instanceof AcquisitionInputValueVO) {
                int i4 = ICustomTabsService + 115;
                ICustomTabsServiceDefault = i4 % 128;
                int i5 = i4 % 2;
                arrayList.add((SomaTransactions) IsEnabledMessage(new Object[]{this, (AcquisitionInputValueVO) acquisitionComponentVO}, R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), -866916502, R.string.IsEnabledMessage(), 866916507));
            } else if (acquisitionComponentVO instanceof AcquisitionInputQuantityVO) {
                int i6 = ICustomTabsServiceDefault + 93;
                ICustomTabsService = i6 % 128;
                if (i6 % 2 != 0) {
                    arrayList.add(FlutterError((AcquisitionInputQuantityVO) acquisitionComponentVO));
                    throw null;
                }
                arrayList.add(FlutterError((AcquisitionInputQuantityVO) acquisitionComponentVO));
            } else if (acquisitionComponentVO instanceof AcquisitionDividerVO) {
                AcquisitionDividerView acquisitionDividerView = new AcquisitionDividerView(this.IsEnabledMessage, b2 == true ? 1 : 0, i, b == true ? 1 : 0);
                acquisitionDividerView.setVo((AcquisitionDividerVO) acquisitionComponentVO);
                arrayList.add(acquisitionDividerView);
            } else if (acquisitionComponentVO instanceof AcquisitionButtonVO) {
                int i7 = ICustomTabsService + 121;
                ICustomTabsServiceDefault = i7 % 128;
                int i8 = i7 % 2;
                arrayList.add(IsEnabledMessageCompanion((AcquisitionButtonVO) acquisitionComponentVO));
            } else if (acquisitionComponentVO instanceof AcquisitionStepVO) {
                int i9 = ICustomTabsServiceDefault + 83;
                ICustomTabsService = i9 % 128;
                int i10 = i9 % 2;
                arrayList.add(ColorUtils((AcquisitionStepVO) acquisitionComponentVO));
            } else if (acquisitionComponentVO instanceof AcquisitionCheckboxVO) {
                int i11 = ICustomTabsServiceDefault + 75;
                ICustomTabsService = i11 % 128;
                if (i11 % 2 != 0) {
                    arrayList.add((SomaCheckBox) IsEnabledMessage(new Object[]{this, (AcquisitionCheckboxVO) acquisitionComponentVO}, R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), 265438471, R.string.IsEnabledMessage(), -265438469));
                    int i12 = 48 / 0;
                } else {
                    arrayList.add((SomaCheckBox) IsEnabledMessage(new Object[]{this, (AcquisitionCheckboxVO) acquisitionComponentVO}, R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), 265438471, R.string.IsEnabledMessage(), -265438469));
                }
            } else if (acquisitionComponentVO instanceof AcquisitionCheckboxTermVO) {
                arrayList.add(IsEnabledMessage((AcquisitionCheckboxTermVO) acquisitionComponentVO));
            } else if (acquisitionComponentVO instanceof AcquisitionSpacerVO) {
                int i13 = ICustomTabsService + 29;
                ICustomTabsServiceDefault = i13 % 128;
                if (i13 % 2 == 0) {
                    arrayList.add(FlutterError((AcquisitionSpacerVO) acquisitionComponentVO));
                    throw null;
                }
                arrayList.add(FlutterError((AcquisitionSpacerVO) acquisitionComponentVO));
            } else if (acquisitionComponentVO instanceof AcquisitionDialogVO) {
                arrayList.add((SomaDialog) IsEnabledMessage(new Object[]{this, (AcquisitionDialogVO) acquisitionComponentVO}, R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), -1013611818, R.string.IsEnabledMessage(), 1013611827));
            } else if (acquisitionComponentVO instanceof AcquisitionDatePickerVO) {
                arrayList.add(IsEnabledMessage((AcquisitionDatePickerVO) acquisitionComponentVO));
            } else if (acquisitionComponentVO instanceof AcquisitionRadioButtonVO) {
                arrayList.add(IsEnabledMessage((AcquisitionRadioButtonVO) acquisitionComponentVO));
            } else if (acquisitionComponentVO instanceof AcquisitionRiskGeniusBottomSheetVO) {
                int i14 = ICustomTabsServiceDefault + 15;
                ICustomTabsService = i14 % 128;
                if (i14 % 2 != 0) {
                    arrayList.add(FlutterError((AcquisitionRiskGeniusBottomSheetVO) acquisitionComponentVO));
                    throw null;
                }
                arrayList.add(FlutterError((AcquisitionRiskGeniusBottomSheetVO) acquisitionComponentVO));
            } else if (acquisitionComponentVO instanceof AcquisitionActionCellVO) {
                arrayList.add(FlutterError((AcquisitionActionCellVO) acquisitionComponentVO));
            } else if (acquisitionComponentVO instanceof AcquisitionIconValueVO) {
                int i15 = ICustomTabsService + 35;
                ICustomTabsServiceDefault = i15 % 128;
                if (i15 % 2 == 0) {
                    arrayList.add(ColorUtilsCompanion((AcquisitionIconValueVO) acquisitionComponentVO));
                    throw null;
                }
                arrayList.add(ColorUtilsCompanion((AcquisitionIconValueVO) acquisitionComponentVO));
            } else if (!(!(acquisitionComponentVO instanceof AcquisitionFeedbackVO))) {
                arrayList.add((AcquisitionFeedbackView) IsEnabledMessage(new Object[]{this, (AcquisitionFeedbackVO) acquisitionComponentVO}, R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), 44827605, R.string.IsEnabledMessage(), -44827602));
            } else if (acquisitionComponentVO instanceof AcquisitionWelcomeInfoVO) {
                arrayList.add(ColorUtilsCompanion((AcquisitionWelcomeInfoVO) acquisitionComponentVO));
            } else if (!(!(acquisitionComponentVO instanceof AcquisitionRiskGeniusWidgetVO))) {
                int i16 = ICustomTabsService + 39;
                ICustomTabsServiceDefault = i16 % 128;
                int i17 = i16 % 2;
                arrayList.add(FlutterError((AcquisitionRiskGeniusWidgetVO) acquisitionComponentVO));
            } else if (acquisitionComponentVO instanceof AcquisitionCellWithIconVO) {
                arrayList.add(IsEnabledMessageCompanion((AcquisitionCellWithIconVO) acquisitionComponentVO));
            }
        }
    }

    private static /* synthetic */ Object WakelockPlusApiCompanion(Object[] objArr) {
        AcquisitionComponentAdapter acquisitionComponentAdapter = (AcquisitionComponentAdapter) objArr[0];
        AcquisitionCustomWatcherControl[] acquisitionCustomWatcherControlArr = (AcquisitionCustomWatcherControl[]) objArr[1];
        int i = 2 % 2;
        int i2 = ICustomTabsServiceDefault + 83;
        ICustomTabsService = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(acquisitionCustomWatcherControlArr, "");
            CollectionsKt.addAll(acquisitionComponentAdapter._BOUNDARY, acquisitionCustomWatcherControlArr);
            throw null;
        }
        Intrinsics.checkNotNullParameter(acquisitionCustomWatcherControlArr, "");
        CollectionsKt.addAll(acquisitionComponentAdapter._BOUNDARY, acquisitionCustomWatcherControlArr);
        int i3 = ICustomTabsService + 123;
        ICustomTabsServiceDefault = i3 % 128;
        int i4 = i3 % 2;
        return null;
    }

    public final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ICustomTabsService + 5;
        ICustomTabsServiceDefault = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            this.FlutterError = null;
            this.Messages_gKt = null;
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = null;
            ColorUtils((Function1<? super Double, Unit>) null);
            int i3 = 81 / 0;
        } else {
            this.FlutterError = null;
            this.Messages_gKt = null;
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = null;
            ColorUtils((Function1<? super Double, Unit>) null);
        }
        int i4 = ICustomTabsServiceDefault + 105;
        ICustomTabsService = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        AcquisitionComponentAdapter acquisitionComponentAdapter = (AcquisitionComponentAdapter) objArr[0];
        int i = 2 % 2;
        AcquisitionFeedbackView acquisitionFeedbackViewIsEnabledMessage = new AcquisitionFeedbackBuilder(acquisitionComponentAdapter.IsEnabledMessage).IsEnabledMessage(acquisitionComponentAdapter.CoroutineDebuggingKt).IsEnabledMessage((AcquisitionFeedbackVO) objArr[1]);
        int i2 = ICustomTabsServiceDefault + 125;
        ICustomTabsService = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 47 / 0;
        }
        return acquisitionFeedbackViewIsEnabledMessage;
    }

    private static final Unit IsEnabledMessage(AcquisitionComponentAdapter acquisitionComponentAdapter, AcquisitionActionVO acquisitionActionVO) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(acquisitionComponentAdapter, "");
        Function1<? super AcquisitionActionVO, Unit> function1 = acquisitionComponentAdapter.FlutterError;
        if (function1 != null) {
            int i2 = ICustomTabsServiceDefault + 69;
            ICustomTabsService = i2 % 128;
            int i3 = i2 % 2;
            function1.invoke(acquisitionActionVO);
            if (i3 != 0) {
                int i4 = 74 / 0;
            }
            int i5 = ICustomTabsServiceDefault + 3;
            ICustomTabsService = i5 % 128;
            int i6 = i5 % 2;
        }
        return Unit.INSTANCE;
    }

    private static final Unit ColorUtilsCompanion(AcquisitionComponentAdapter acquisitionComponentAdapter, AcquisitionAnalyticsVO acquisitionAnalyticsVO) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(acquisitionComponentAdapter, "");
        Function1<? super AcquisitionAnalyticsVO, Unit> function1 = acquisitionComponentAdapter.ColorUtils;
        Object obj = null;
        if (function1 != null) {
            int i2 = ICustomTabsServiceDefault + 113;
            ICustomTabsService = i2 % 128;
            int i3 = i2 % 2;
            function1.invoke(acquisitionAnalyticsVO);
            if (i3 != 0) {
                obj.hashCode();
                throw null;
            }
        }
        Unit unit = Unit.INSTANCE;
        int i4 = ICustomTabsServiceDefault + 69;
        ICustomTabsService = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    private final View IsEnabledMessageCompanion(AcquisitionButtonVO p0) {
        int i = 2 % 2;
        AcquisitionButtonBuilder acquisitionButtonBuilder = new AcquisitionButtonBuilder(this.IsEnabledMessage);
        FlutterError().add(acquisitionButtonBuilder);
        View viewColorUtils = ((AcquisitionButtonBuilder) AcquisitionButtonBuilder.ColorUtils(SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), -1761796386, SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), 1761796387, SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), new Object[]{acquisitionButtonBuilder, new Function1() { // from class: br.com.xpinc.acquisition.components.adapter.AcquisitionComponentAdapter$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 83;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unit = (Unit) AcquisitionComponentAdapter.IsEnabledMessage(new Object[]{this.FlutterError, (AcquisitionActionVO) obj}, R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), 1011299895, R.string.IsEnabledMessage(), -1011299894);
                int i5 = ColorUtils + 45;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    return unit;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }}, SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage())).IsEnabledMessageCompanion(new Function1() { // from class: br.com.xpinc.acquisition.components.adapter.AcquisitionComponentAdapter$$ExternalSyntheticLambda3
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unitIsEnabledMessageCompanion;
                int i2 = 2 % 2;
                int i3 = ColorUtils + 109;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    unitIsEnabledMessageCompanion = AcquisitionComponentAdapter.IsEnabledMessageCompanion(this.IsEnabledMessage, (AcquisitionAnalyticsVO) obj);
                    int i4 = 7 / 0;
                } else {
                    unitIsEnabledMessageCompanion = AcquisitionComponentAdapter.IsEnabledMessageCompanion(this.IsEnabledMessage, (AcquisitionAnalyticsVO) obj);
                }
                int i5 = FlutterError + 19;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    return unitIsEnabledMessageCompanion;
                }
                throw null;
            }
        }).ColorUtils(p0);
        int i2 = ICustomTabsService + 95;
        ICustomTabsServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        return viewColorUtils;
    }

    private final AcquisitionTitleValueView IsEnabledMessageCompanion(AcquisitionTitleValueVO p0) {
        int i = 2 % 2;
        AcquisitionTitleValueBuilder acquisitionTitleValueBuilder = new AcquisitionTitleValueBuilder(this.IsEnabledMessage);
        List<String> notifyIds = p0.getNotifyIds();
        if (notifyIds != null) {
            int i2 = ICustomTabsServiceDefault + 85;
            ICustomTabsService = i2 % 128;
            if (i2 % 2 != 0) {
                notifyIds.isEmpty();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            if (!notifyIds.isEmpty()) {
                IsEnabledMessage().add(acquisitionTitleValueBuilder);
            }
        }
        AcquisitionTitleValueView acquisitionTitleValueViewIsEnabledMessageCompanion = acquisitionTitleValueBuilder.ColorUtilsCompanion(this.WakelockPlusApiCompanionExternalSyntheticLambda0).IsEnabledMessageCompanion(p0);
        int i3 = ICustomTabsService + 33;
        ICustomTabsServiceDefault = i3 % 128;
        int i4 = i3 % 2;
        return acquisitionTitleValueViewIsEnabledMessageCompanion;
    }

    private static /* synthetic */ Object WakelockPlusApi(Object[] objArr) {
        AcquisitionComponentAdapter acquisitionComponentAdapter = (AcquisitionComponentAdapter) objArr[0];
        int i = 2 % 2;
        AcquisitionSimpleTitleView acquisitionSimpleTitleViewColorUtils = new AcquisitionSimpleTitleBuilder(acquisitionComponentAdapter.IsEnabledMessage).FlutterError(acquisitionComponentAdapter.ArtificialStackFrames).ColorUtils((AcquisitionSimpleTitleVO) objArr[1]);
        int i2 = ICustomTabsService + 95;
        ICustomTabsServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionSimpleTitleViewColorUtils;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        final AcquisitionComponentAdapter acquisitionComponentAdapter = (AcquisitionComponentAdapter) objArr[0];
        AcquisitionCheckboxVO acquisitionCheckboxVO = (AcquisitionCheckboxVO) objArr[1];
        int i = 2 % 2;
        AcquisitionCheckboxBuilder acquisitionCheckboxBuilder = new AcquisitionCheckboxBuilder(acquisitionComponentAdapter.IsEnabledMessage, acquisitionComponentAdapter);
        acquisitionComponentAdapter.IsEnabledMessage().add(acquisitionCheckboxBuilder);
        if (!acquisitionCheckboxVO.isChecked()) {
            int i2 = ICustomTabsServiceDefault + 27;
            ICustomTabsService = i2 % 128;
            if (i2 % 2 != 0) {
                acquisitionCheckboxVO.getBlockScreen();
                throw null;
            }
            if (acquisitionCheckboxVO.getBlockScreen()) {
                acquisitionComponentAdapter.ColorUtilsCompanion(acquisitionCheckboxVO.getUniqueId());
                int i3 = ICustomTabsService + 27;
                ICustomTabsServiceDefault = i3 % 128;
                int i4 = i3 % 2;
            }
        }
        return acquisitionCheckboxBuilder.FlutterError(new Function2() { // from class: br.com.xpinc.acquisition.components.adapter.AcquisitionComponentAdapter$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                int i5 = 2 % 2;
                int i6 = IsEnabledMessageCompanion + 19;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
                Unit unitFlutterError = AcquisitionComponentAdapter.FlutterError(this.FlutterError, ((Boolean) obj).booleanValue(), (String) obj2);
                int i8 = ColorUtilsCompanion + 63;
                IsEnabledMessageCompanion = i8 % 128;
                int i9 = i8 % 2;
                return unitFlutterError;
            }
        }).IsEnabledMessage(acquisitionCheckboxVO);
    }

    private static final Unit ColorUtilsCompanion(AcquisitionComponentAdapter acquisitionComponentAdapter, boolean z, String str) {
        int i = 2 % 2;
        int i2 = ICustomTabsService + 93;
        ICustomTabsServiceDefault = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(acquisitionComponentAdapter, "");
            Function2<? super Boolean, ? super String, Unit> function2 = acquisitionComponentAdapter.WakelockPlusApi;
            throw null;
        }
        Intrinsics.checkNotNullParameter(acquisitionComponentAdapter, "");
        Function2<? super Boolean, ? super String, Unit> function22 = acquisitionComponentAdapter.WakelockPlusApi;
        if (function22 != null) {
            function22.invoke(Boolean.valueOf(z), str);
        }
        Unit unit = Unit.INSTANCE;
        int i3 = ICustomTabsServiceDefault + 35;
        ICustomTabsService = i3 % 128;
        int i4 = i3 % 2;
        return unit;
    }

    private static final Unit ToggleMessageCompanion(AcquisitionComponentAdapter acquisitionComponentAdapter, AcquisitionActionVO acquisitionActionVO) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceDefault + 45;
        ICustomTabsService = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(acquisitionComponentAdapter, "");
        Function1<? super AcquisitionActionVO, Unit> function1 = acquisitionComponentAdapter.FlutterError;
        if (function1 != null) {
            int i4 = ICustomTabsService + 93;
            ICustomTabsServiceDefault = i4 % 128;
            int i5 = i4 % 2;
            function1.invoke(acquisitionActionVO);
        }
        Unit unit = Unit.INSTANCE;
        int i6 = ICustomTabsServiceDefault + 9;
        ICustomTabsService = i6 % 128;
        if (i6 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final br.com.xpinc.acquisition.components.checkboxterm.AcquisitionCheckboxTermView IsEnabledMessage(br.com.xpinc.acquisition.components.checkboxterm.model.AcquisitionCheckboxTermVO r5) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            br.com.xpinc.acquisition.components.checkboxterm.AcquisitionCheckboxTermBuilder r1 = new br.com.xpinc.acquisition.components.checkboxterm.AcquisitionCheckboxTermBuilder
            android.content.Context r2 = r4.IsEnabledMessage
            r3 = r4
            br.com.xpinc.acquisition.components.utils.NotifyChangeListener r3 = (br.com.xpinc.acquisition.components.utils.NotifyChangeListener) r3
            r1.<init>(r2, r3)
            java.util.List r2 = r4.IsEnabledMessage()
            r2.add(r1)
            boolean r2 = r5.isChecked()
            if (r2 != 0) goto L3d
            int r2 = br.com.xpinc.acquisition.components.adapter.AcquisitionComponentAdapter.ICustomTabsServiceDefault
            int r2 = r2 + 3
            int r3 = r2 % 128
            br.com.xpinc.acquisition.components.adapter.AcquisitionComponentAdapter.ICustomTabsService = r3
            int r2 = r2 % r0
            if (r2 == 0) goto L30
            boolean r2 = r5.getBlockScreen()
            r3 = 40
            int r3 = r3 / 0
            if (r2 == 0) goto L3d
            goto L36
        L30:
            boolean r2 = r5.getBlockScreen()
            if (r2 == 0) goto L3d
        L36:
            java.lang.String r2 = r5.getUniqueId()
            r4.ColorUtilsCompanion(r2)
        L3d:
            br.com.xpinc.acquisition.components.adapter.AcquisitionComponentAdapter$$ExternalSyntheticLambda5 r2 = new br.com.xpinc.acquisition.components.adapter.AcquisitionComponentAdapter$$ExternalSyntheticLambda5
            r2.<init>()
            br.com.xpinc.acquisition.components.checkboxterm.AcquisitionCheckboxTermBuilder r1 = r1.IsEnabledMessageCompanion(r2)
            br.com.xpinc.acquisition.components.adapter.AcquisitionComponentAdapter$$ExternalSyntheticLambda6 r2 = new br.com.xpinc.acquisition.components.adapter.AcquisitionComponentAdapter$$ExternalSyntheticLambda6
            r2.<init>()
            br.com.xpinc.acquisition.components.checkboxterm.AcquisitionCheckboxTermBuilder r1 = r1.FlutterError(r2)
            br.com.xpinc.acquisition.components.checkboxterm.AcquisitionCheckboxTermView r5 = r1.ColorUtilsCompanion(r5)
            int r1 = br.com.xpinc.acquisition.components.adapter.AcquisitionComponentAdapter.ICustomTabsService
            int r1 = r1 + 5
            int r2 = r1 % 128
            br.com.xpinc.acquisition.components.adapter.AcquisitionComponentAdapter.ICustomTabsServiceDefault = r2
            int r1 = r1 % r0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.components.adapter.AcquisitionComponentAdapter.IsEnabledMessage(br.com.xpinc.acquisition.components.checkboxterm.model.AcquisitionCheckboxTermVO):br.com.xpinc.acquisition.components.checkboxterm.AcquisitionCheckboxTermView");
    }

    private static final Unit IsEnabledMessageCompanion(AcquisitionComponentAdapter acquisitionComponentAdapter, boolean z, String str) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceDefault + 79;
        ICustomTabsService = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(acquisitionComponentAdapter, "");
        Function2<? super Boolean, ? super String, Unit> function2 = acquisitionComponentAdapter.WakelockPlusApi;
        if (function2 != null) {
            function2.invoke(Boolean.valueOf(z), str);
        }
        Unit unit = Unit.INSTANCE;
        int i4 = ICustomTabsService + 27;
        ICustomTabsServiceDefault = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit IsEnabledMessage(AcquisitionComponentAdapter acquisitionComponentAdapter, String str, String str2) {
        int i = 2 % 2;
        int i2 = ICustomTabsService + 59;
        ICustomTabsServiceDefault = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(acquisitionComponentAdapter, "");
            Intrinsics.checkNotNullParameter(str, "");
            Function2<? super String, ? super String, Unit> function2 = acquisitionComponentAdapter.ToggleMessage;
            throw null;
        }
        Intrinsics.checkNotNullParameter(acquisitionComponentAdapter, "");
        Intrinsics.checkNotNullParameter(str, "");
        Function2<? super String, ? super String, Unit> function22 = acquisitionComponentAdapter.ToggleMessage;
        if (function22 != null) {
            function22.invoke(str, str2);
        }
        Unit unit = Unit.INSTANCE;
        int i3 = ICustomTabsServiceDefault + 99;
        ICustomTabsService = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 84 / 0;
        }
        return unit;
    }

    private static /* synthetic */ Object ToggleMessageCompanion(Object[] objArr) {
        final AcquisitionComponentAdapter acquisitionComponentAdapter = (AcquisitionComponentAdapter) objArr[0];
        AcquisitionInputValueVO acquisitionInputValueVO = (AcquisitionInputValueVO) objArr[1];
        int i = 2 % 2;
        AcquisitionInputValueBuilder acquisitionInputValueBuilder = new AcquisitionInputValueBuilder(acquisitionComponentAdapter.IsEnabledMessage, acquisitionComponentAdapter);
        acquisitionComponentAdapter.IsEnabledMessage().add(acquisitionInputValueBuilder);
        SomaTransactions somaTransactionsIsEnabledMessageCompanion = ((AcquisitionInputValueBuilder) AcquisitionInputValueBuilder.IsEnabledMessageCompanion(ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), new Object[]{acquisitionInputValueBuilder.IsEnabledMessage(acquisitionComponentAdapter.WakelockPlusApiCodec), new Function2() { // from class: br.com.xpinc.acquisition.components.adapter.AcquisitionComponentAdapter$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 87;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtils = AcquisitionComponentAdapter.ColorUtils(this.IsEnabledMessageCompanion, (String) obj, (String) obj2);
                int i5 = FlutterError + 55;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtils;
            }
        }}, ObservableMap.ColorUtils(), 1357973836, ObservableMap.ColorUtils(), -1357973832)).IsEnabledMessageCompanion(acquisitionComponentAdapter._BOUNDARY).IsEnabledMessageCompanion(AcquisitionInputValueVO.copy$default(acquisitionInputValueVO, null, null, null, null, null, null, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, false, null, null, null, null, null, acquisitionComponentAdapter.WakelockPlusApiCompanioncodec2, false, 24575, null));
        int i2 = ICustomTabsServiceDefault + 13;
        ICustomTabsService = i2 % 128;
        if (i2 % 2 == 0) {
            return somaTransactionsIsEnabledMessageCompanion;
        }
        throw null;
    }

    private final SomaUnits FlutterError(AcquisitionInputQuantityVO p0) {
        int i = 2 % 2;
        InputQuantityBuilder inputQuantityBuilder = new InputQuantityBuilder(this.IsEnabledMessage, this, this.ICustomTabsCallback);
        ColorUtilsCompanion(p0.getUniqueId());
        IsEnabledMessage().add(inputQuantityBuilder);
        int iFlutterError = AiLogConfig.AiLogConfigBuilder.FlutterError();
        SomaUnits somaUnits = (SomaUnits) InputQuantityBuilder.IsEnabledMessage(AiLogConfig.AiLogConfigBuilder.FlutterError(), AiLogConfig.AiLogConfigBuilder.FlutterError(), AiLogConfig.AiLogConfigBuilder.FlutterError(), iFlutterError, -1062171705, 1062171705, new Object[]{inputQuantityBuilder, p0});
        int i2 = ICustomTabsServiceDefault + 3;
        ICustomTabsService = i2 % 128;
        int i3 = i2 % 2;
        return somaUnits;
    }

    private final SomaStep ColorUtils(AcquisitionStepVO p0) {
        int i = 2 % 2;
        SomaStep somaStepColorUtils = new AcquisitionStepBuilder(this.IsEnabledMessage).ColorUtils(p0);
        int i2 = ICustomTabsServiceDefault + 99;
        ICustomTabsService = i2 % 128;
        if (i2 % 2 == 0) {
            return somaStepColorUtils;
        }
        throw null;
    }

    private final Space FlutterError(AcquisitionSpacerVO p0) {
        int i = 2 % 2;
        Space spaceIsEnabledMessage = new AcquisitionSpacerBuilder(this.IsEnabledMessage).IsEnabledMessage(p0);
        int i2 = ICustomTabsServiceDefault + 81;
        ICustomTabsService = i2 % 128;
        if (i2 % 2 == 0) {
            return spaceIsEnabledMessage;
        }
        throw null;
    }

    private static final Unit ColorUtilsCompanion(AcquisitionComponentAdapter acquisitionComponentAdapter, AcquisitionDatePickerVO acquisitionDatePickerVO) {
        int i = 2 % 2;
        int i2 = ICustomTabsService + 105;
        ICustomTabsServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(acquisitionComponentAdapter, "");
        Intrinsics.checkNotNullParameter(acquisitionDatePickerVO, "");
        Function1<? super AcquisitionDatePickerVO, Unit> function1 = acquisitionComponentAdapter.Messages_gKt;
        if (function1 != null) {
            int i4 = ICustomTabsServiceDefault + 59;
            ICustomTabsService = i4 % 128;
            int i5 = i4 % 2;
            function1.invoke(acquisitionDatePickerVO);
            if (i5 != 0) {
                int i6 = 75 / 0;
            }
        }
        Unit unit = Unit.INSTANCE;
        int i7 = ICustomTabsServiceDefault + 35;
        ICustomTabsService = i7 % 128;
        if (i7 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit IsEnabledMessageCompanion(AcquisitionComponentAdapter acquisitionComponentAdapter, AcquisitionDatePickerVO acquisitionDatePickerVO) {
        int i = 2 % 2;
        int i2 = ICustomTabsService + 55;
        ICustomTabsServiceDefault = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(acquisitionComponentAdapter, "");
            Intrinsics.checkNotNullParameter(acquisitionDatePickerVO, "");
            Function1<? super AcquisitionDatePickerVO, Unit> function1 = acquisitionComponentAdapter.Messages_gKt;
            throw null;
        }
        Intrinsics.checkNotNullParameter(acquisitionComponentAdapter, "");
        Intrinsics.checkNotNullParameter(acquisitionDatePickerVO, "");
        Function1<? super AcquisitionDatePickerVO, Unit> function12 = acquisitionComponentAdapter.Messages_gKt;
        if (function12 != null) {
            function12.invoke(acquisitionDatePickerVO);
        }
        Unit unit = Unit.INSTANCE;
        int i3 = ICustomTabsServiceDefault + 63;
        ICustomTabsService = i3 % 128;
        int i4 = i3 % 2;
        return unit;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0027 A[PHI: r3
      0x0027: PHI (r3v2 kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit>) = 
      (r3v1 kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit>)
      (r3v4 kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit>)
     binds: [B:8:0x0025, B:5:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit IsEnabledMessage(br.com.xpinc.acquisition.components.adapter.AcquisitionComponentAdapter r3, java.lang.String r4) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.acquisition.components.adapter.AcquisitionComponentAdapter.ICustomTabsService
            int r1 = r1 + 73
            int r2 = r1 % 128
            br.com.xpinc.acquisition.components.adapter.AcquisitionComponentAdapter.ICustomTabsServiceDefault = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 != 0) goto L1d
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r3 = r3.WakelockPlusApiCompanion
            r1 = 0
            int r1 = r1 / r1
            if (r3 == 0) goto L33
            goto L27
        L1d:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r3 = r3.WakelockPlusApiCompanion
            if (r3 == 0) goto L33
        L27:
            int r1 = br.com.xpinc.acquisition.components.adapter.AcquisitionComponentAdapter.ICustomTabsService
            int r1 = r1 + 29
            int r2 = r1 % 128
            br.com.xpinc.acquisition.components.adapter.AcquisitionComponentAdapter.ICustomTabsServiceDefault = r2
            int r1 = r1 % r0
            r3.invoke(r4)
        L33:
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            int r4 = br.com.xpinc.acquisition.components.adapter.AcquisitionComponentAdapter.ICustomTabsServiceDefault
            int r4 = r4 + 49
            int r1 = r4 % 128
            br.com.xpinc.acquisition.components.adapter.AcquisitionComponentAdapter.ICustomTabsService = r1
            int r4 = r4 % r0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.components.adapter.AcquisitionComponentAdapter.IsEnabledMessage(br.com.xpinc.acquisition.components.adapter.AcquisitionComponentAdapter, java.lang.String):kotlin.Unit");
    }

    private final SomaInputLayout IsEnabledMessage(final AcquisitionDatePickerVO p0) {
        int i = 2 % 2;
        SomaInputLayout somaInputLayoutColorUtils = new AcquisitionDatePickerBuilder(this.IsEnabledMessage).IsEnabledMessage(new Function0() { // from class: br.com.xpinc.acquisition.components.adapter.AcquisitionComponentAdapter$$ExternalSyntheticLambda7
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 121;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 == 0) {
                    return (Unit) AcquisitionComponentAdapter.IsEnabledMessage(new Object[]{this.FlutterError, p0}, R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), 636142835, R.string.IsEnabledMessage(), -636142835);
                }
                int i4 = 85 / 0;
                return (Unit) AcquisitionComponentAdapter.IsEnabledMessage(new Object[]{this.FlutterError, p0}, R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), 636142835, R.string.IsEnabledMessage(), -636142835);
            }
        }).FlutterError(new Function0() { // from class: br.com.xpinc.acquisition.components.adapter.AcquisitionComponentAdapter$$ExternalSyntheticLambda8
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = FlutterError + 23;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitFlutterError = AcquisitionComponentAdapter.FlutterError(this.IsEnabledMessage, p0);
                int i5 = FlutterError + 63;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitFlutterError;
            }
        }).ColorUtilsCompanion(new Function1() { // from class: br.com.xpinc.acquisition.components.adapter.AcquisitionComponentAdapter$$ExternalSyntheticLambda9
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 77;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    AcquisitionComponentAdapter.FlutterError(this.ColorUtils, (String) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unitFlutterError = AcquisitionComponentAdapter.FlutterError(this.ColorUtils, (String) obj);
                int i4 = IsEnabledMessageCompanion + 79;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return unitFlutterError;
            }
        }).ColorUtils(p0);
        int i2 = ICustomTabsService + 91;
        ICustomTabsServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        return somaInputLayoutColorUtils;
    }

    private final AcquisitionRiskGeniusSummaryView FlutterError(AcquisitionRiskGeniusWidgetVO p0) {
        int i = 2 % 2;
        AcquisitionRiskGeniusSummaryView acquisitionRiskGeniusSummaryViewIsEnabledMessageCompanion = new AcquisitionRiskGeniusSummaryBuilder(this.IsEnabledMessage).IsEnabledMessageCompanion(p0);
        int i2 = ICustomTabsService + 45;
        ICustomTabsServiceDefault = i2 % 128;
        if (i2 % 2 != 0) {
            return acquisitionRiskGeniusSummaryViewIsEnabledMessageCompanion;
        }
        throw null;
    }

    private final void ColorUtilsCompanion(String p0) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceDefault + 61;
        ICustomTabsService = i2 % 128;
        IsEnabledMessageCompanion(i2 % 2 == 0, p0);
    }

    private static final Unit IsEnabledMessageCompanion(AcquisitionComponentAdapter acquisitionComponentAdapter, int i, String str) {
        int i2 = 2 % 2;
        int i3 = ICustomTabsService + 19;
        ICustomTabsServiceDefault = i3 % 128;
        if (i3 % 2 == 0) {
            Intrinsics.checkNotNullParameter(acquisitionComponentAdapter, "");
            Function2<? super Integer, ? super String, Unit> function2 = acquisitionComponentAdapter.ToggleMessageCompanion;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(acquisitionComponentAdapter, "");
        Function2<? super Integer, ? super String, Unit> function22 = acquisitionComponentAdapter.ToggleMessageCompanion;
        if (function22 != null) {
            function22.invoke(Integer.valueOf(i), str);
        }
        Unit unit = Unit.INSTANCE;
        int i4 = ICustomTabsServiceDefault + 33;
        ICustomTabsService = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private final RadioGroup IsEnabledMessage(AcquisitionRadioButtonVO p0) {
        int i = 2 % 2;
        AcquisitionRadioButtonBuilder acquisitionRadioButtonBuilder = new AcquisitionRadioButtonBuilder(this.IsEnabledMessage, this);
        IsEnabledMessage().add(acquisitionRadioButtonBuilder);
        RadioGroup radioGroupColorUtilsCompanion = acquisitionRadioButtonBuilder.IsEnabledMessage(new Function2() { // from class: br.com.xpinc.acquisition.components.adapter.AcquisitionComponentAdapter$$ExternalSyntheticLambda11
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 85;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtils = AcquisitionComponentAdapter.ColorUtils(this.FlutterError, ((Integer) obj).intValue(), (String) obj2);
                int i5 = IsEnabledMessage + 85;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtils;
            }
        }).ColorUtilsCompanion(p0);
        int i2 = ICustomTabsService + 123;
        ICustomTabsServiceDefault = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 62 / 0;
        }
        return radioGroupColorUtilsCompanion;
    }

    private final SomaCell FlutterError(final AcquisitionActionCellVO p0) {
        int i = 2 % 2;
        SomaCell somaCellColorUtilsCompanion = new AcquisitionActionCellBuilder(this.IsEnabledMessage).ColorUtils(new Function1() { // from class: br.com.xpinc.acquisition.components.adapter.AcquisitionComponentAdapter$$ExternalSyntheticLambda10
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 43;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unit = (Unit) AcquisitionComponentAdapter.IsEnabledMessage(new Object[]{this.IsEnabledMessage, p0, (AcquisitionActionVO) obj}, R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), -917320933, R.string.IsEnabledMessage(), 917320937);
                int i5 = ColorUtilsCompanion + 89;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    return unit;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }).ColorUtilsCompanion(p0);
        int i2 = ICustomTabsService + 19;
        ICustomTabsServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        return somaCellColorUtilsCompanion;
    }

    private static final Unit IsEnabledMessageCompanion(AcquisitionComponentAdapter acquisitionComponentAdapter, AcquisitionActionCellVO acquisitionActionCellVO, AcquisitionActionVO acquisitionActionVO) {
        int i = 2 % 2;
        int i2 = ICustomTabsService + 1;
        ICustomTabsServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(acquisitionComponentAdapter, "");
        Intrinsics.checkNotNullParameter(acquisitionActionCellVO, "");
        Function1<? super Pair<AcquisitionActionVO, AcquisitionComponentAnalyticsVO>, Unit> function1 = acquisitionComponentAdapter._CREATION;
        if (function1 != null) {
            function1.invoke(new Pair(acquisitionActionVO, acquisitionActionCellVO.getAnalytics()));
        }
        Unit unit = Unit.INSTANCE;
        int i4 = ICustomTabsService + 3;
        ICustomTabsServiceDefault = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private final AcquisitionIconValueView ColorUtilsCompanion(AcquisitionIconValueVO p0) {
        int i = 2 % 2;
        AcquisitionIconValueView acquisitionIconValueViewIsEnabledMessage = new AcquisitionIconValueBuilder(this.IsEnabledMessage).IsEnabledMessage(p0);
        int i2 = ICustomTabsService + 21;
        ICustomTabsServiceDefault = i2 % 128;
        if (i2 % 2 != 0) {
            return acquisitionIconValueViewIsEnabledMessage;
        }
        throw null;
    }

    private final AcquisitionRiskGeniusBottomSheetView FlutterError(AcquisitionRiskGeniusBottomSheetVO p0) {
        int i = 2 % 2;
        AcquisitionRiskGeniusBottomSheetBuilder acquisitionRiskGeniusBottomSheetBuilder = new AcquisitionRiskGeniusBottomSheetBuilder(this.IsEnabledMessage, this);
        IsEnabledMessage().add(acquisitionRiskGeniusBottomSheetBuilder);
        AcquisitionRiskGeniusBottomSheetView acquisitionRiskGeniusBottomSheetViewIsEnabledMessage = acquisitionRiskGeniusBottomSheetBuilder.IsEnabledMessageCompanion(this.WakelockPlusApiCompanionExternalSyntheticLambda1).IsEnabledMessage(p0);
        int i2 = ICustomTabsServiceDefault + 91;
        ICustomTabsService = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionRiskGeniusBottomSheetViewIsEnabledMessage;
    }

    private final AcquisitionWelcomeInfoView ColorUtilsCompanion(AcquisitionWelcomeInfoVO p0) {
        int i = 2 % 2;
        AcquisitionWelcomeInfoView acquisitionWelcomeInfoViewIsEnabledMessage = new AcquisitionWelcomeInfoBuilder(this.IsEnabledMessage).IsEnabledMessage(p0);
        int i2 = ICustomTabsServiceDefault + 47;
        ICustomTabsService = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionWelcomeInfoViewIsEnabledMessage;
    }

    private static final Unit FlutterError(AcquisitionComponentAdapter acquisitionComponentAdapter, AcquisitionActionVO acquisitionActionVO) {
        int i = 2 % 2;
        int i2 = ICustomTabsService + 67;
        ICustomTabsServiceDefault = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(acquisitionComponentAdapter, "");
            Function1<? super Pair<AcquisitionActionVO, AcquisitionComponentAnalyticsVO>, Unit> function1 = acquisitionComponentAdapter._CREATION;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(acquisitionComponentAdapter, "");
        Function1<? super Pair<AcquisitionActionVO, AcquisitionComponentAnalyticsVO>, Unit> function12 = acquisitionComponentAdapter._CREATION;
        if (function12 != null) {
            function12.invoke(new Pair(acquisitionActionVO, null));
        }
        Unit unit = Unit.INSTANCE;
        int i3 = ICustomTabsServiceDefault + 19;
        ICustomTabsService = i3 % 128;
        if (i3 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    private final SomaCell IsEnabledMessageCompanion(AcquisitionCellWithIconVO p0) {
        int i = 2 % 2;
        SomaCell somaCellIsEnabledMessage = new AcquisitionCellWithIconBuilder(this.IsEnabledMessage).IsEnabledMessage(new Function1() { // from class: br.com.xpinc.acquisition.components.adapter.AcquisitionComponentAdapter$$ExternalSyntheticLambda4
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 89;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 == 0) {
                    AcquisitionComponentAdapter.ColorUtilsCompanion(this.IsEnabledMessageCompanion, (AcquisitionActionVO) obj);
                    throw null;
                }
                Unit unitColorUtilsCompanion = AcquisitionComponentAdapter.ColorUtilsCompanion(this.IsEnabledMessageCompanion, (AcquisitionActionVO) obj);
                int i4 = IsEnabledMessage + 123;
                FlutterError = i4 % 128;
                if (i4 % 2 == 0) {
                    return unitColorUtilsCompanion;
                }
                throw null;
            }
        }).IsEnabledMessage(p0);
        int i2 = ICustomTabsServiceDefault + 59;
        ICustomTabsService = i2 % 128;
        int i3 = i2 % 2;
        return somaCellIsEnabledMessage;
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        AcquisitionComponentAdapter acquisitionComponentAdapter = (AcquisitionComponentAdapter) objArr[0];
        AcquisitionQuantityRoundType acquisitionQuantityRoundType = (AcquisitionQuantityRoundType) objArr[1];
        int i = 2 % 2;
        int i2 = ICustomTabsServiceDefault + 39;
        ICustomTabsService = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(acquisitionQuantityRoundType, "");
        acquisitionComponentAdapter.WakelockPlusApiCompanioncodec2 = acquisitionQuantityRoundType;
        int i4 = ICustomTabsServiceDefault + 7;
        ICustomTabsService = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        AcquisitionComponentAdapter acquisitionComponentAdapter = (AcquisitionComponentAdapter) objArr[0];
        int i = 2 % 2;
        int i2 = ICustomTabsService;
        int i3 = i2 + 95;
        ICustomTabsServiceDefault = i3 % 128;
        int i4 = i3 % 2;
        List<ComponentDependencyListener> list = acquisitionComponentAdapter.ColorUtilsCompanion;
        int i5 = i2 + 87;
        ICustomTabsServiceDefault = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 39 / 0;
        }
        return list;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        AcquisitionComponentAdapter acquisitionComponentAdapter = (AcquisitionComponentAdapter) objArr[0];
        AcquisitionActionCellVO acquisitionActionCellVO = (AcquisitionActionCellVO) objArr[1];
        AcquisitionActionVO acquisitionActionVO = (AcquisitionActionVO) objArr[2];
        int i = 2 % 2;
        int i2 = ICustomTabsService + 69;
        ICustomTabsServiceDefault = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            IsEnabledMessageCompanion(acquisitionComponentAdapter, acquisitionActionCellVO, acquisitionActionVO);
            obj.hashCode();
            throw null;
        }
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(acquisitionComponentAdapter, acquisitionActionCellVO, acquisitionActionVO);
        int i3 = ICustomTabsServiceDefault + 93;
        ICustomTabsService = i3 % 128;
        if (i3 % 2 == 0) {
            return unitIsEnabledMessageCompanion;
        }
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        AcquisitionComponentAdapter acquisitionComponentAdapter = (AcquisitionComponentAdapter) objArr[0];
        AcquisitionActionVO acquisitionActionVO = (AcquisitionActionVO) objArr[1];
        int i = 2 % 2;
        int i2 = ICustomTabsServiceDefault + 93;
        ICustomTabsService = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(acquisitionComponentAdapter, acquisitionActionVO);
        int i4 = ICustomTabsServiceDefault + 73;
        ICustomTabsService = i4 % 128;
        if (i4 % 2 == 0) {
            return unitIsEnabledMessage;
        }
        throw null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        AcquisitionComponentAdapter acquisitionComponentAdapter = (AcquisitionComponentAdapter) objArr[0];
        AcquisitionDatePickerVO acquisitionDatePickerVO = (AcquisitionDatePickerVO) objArr[1];
        int i = 2 % 2;
        int i2 = ICustomTabsServiceDefault + 73;
        ICustomTabsService = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(acquisitionComponentAdapter, acquisitionDatePickerVO);
        if (i3 != 0) {
            int i4 = 23 / 0;
        }
        int i5 = ICustomTabsServiceDefault + 33;
        ICustomTabsService = i5 % 128;
        int i6 = i5 % 2;
        return unitColorUtilsCompanion;
    }

    public final void FlutterError(AcquisitionTitleValueView.Listener listener) {
        int i = 2 % 2;
        int i2 = ICustomTabsService + 93;
        int i3 = i2 % 128;
        ICustomTabsServiceDefault = i3;
        int i4 = i2 % 2;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = listener;
        int i5 = i3 + 87;
        ICustomTabsService = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void IsEnabledMessage(AcquisitionQuantityRoundType acquisitionQuantityRoundType) {
        IsEnabledMessage(new Object[]{this, acquisitionQuantityRoundType}, R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), 638828776, R.string.IsEnabledMessage(), -638828769);
    }

    public final void IsEnabledMessageCompanion(AcquisitionRiskBottomSheetListener acquisitionRiskBottomSheetListener) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceDefault;
        int i3 = i2 + 99;
        ICustomTabsService = i3 % 128;
        int i4 = i3 % 2;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = acquisitionRiskBottomSheetListener;
        int i5 = i2 + 123;
        ICustomTabsService = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void FlutterError(Function1<? super String, Unit> function1) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceDefault + 87;
        int i3 = i2 % 128;
        ICustomTabsService = i3;
        int i4 = i2 % 2;
        this.WakelockPlusApiCompanion = function1;
        if (i4 != 0) {
            throw null;
        }
        int i5 = i3 + 11;
        ICustomTabsServiceDefault = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void IsEnabledMessage(Function1<? super AcquisitionDatePickerVO, Unit> function1) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceDefault + 123;
        int i3 = i2 % 128;
        ICustomTabsService = i3;
        int i4 = i2 % 2;
        this.Messages_gKt = function1;
        int i5 = i3 + 61;
        ICustomTabsServiceDefault = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 73 / 0;
        }
    }

    public final void IsEnabledMessageCompanion(Function1<? super AcquisitionActionVO, Unit> function1) {
        int i = 2 % 2;
        int i2 = ICustomTabsService + 41;
        ICustomTabsServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        this.FlutterError = function1;
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void ColorUtilsCompanion(Function1<? super Pair<AcquisitionActionVO, AcquisitionComponentAnalyticsVO>, Unit> function1) {
        int i = 2 % 2;
        int i2 = ICustomTabsService + 61;
        ICustomTabsServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        this._CREATION = function1;
        if (i3 == 0) {
            int i4 = 10 / 0;
        }
    }

    public final void IsEnabledMessage(AcquisitionInputValueValidator acquisitionInputValueValidator) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceDefault + 25;
        ICustomTabsService = i2 % 128;
        int i3 = i2 % 2;
        this.WakelockPlusApiCodec = acquisitionInputValueValidator;
        if (i3 != 0) {
            int i4 = 9 / 0;
        }
    }

    public final void ColorUtils(AcquisitionInputQuantityValidator acquisitionInputQuantityValidator) {
        int i = 2 % 2;
        int i2 = ICustomTabsService + 81;
        int i3 = i2 % 128;
        ICustomTabsServiceDefault = i3;
        int i4 = i2 % 2;
        this.ICustomTabsCallback = acquisitionInputQuantityValidator;
        int i5 = i3 + 75;
        ICustomTabsService = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    @Override // br.com.xpinc.acquisition.components.utils.NotifyChangeListener
    public final List<ComponentValidationListener> FlutterError() {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceDefault + 95;
        ICustomTabsService = i2 % 128;
        if (i2 % 2 == 0) {
            return this.IsEnabledMessageCompanion;
        }
        throw null;
    }

    @Override // br.com.xpinc.acquisition.components.utils.NotifyChangeListener
    public final List<ComponentDependencyListener> IsEnabledMessage() {
        return (List) IsEnabledMessage(new Object[]{this}, R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), 840115250, R.string.IsEnabledMessage(), -840115244);
    }

    public final void IsEnabledMessageCompanion(AcquisitionCustomWatcherControl... p0) {
        IsEnabledMessage(new Object[]{this, p0}, R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), 885207593, R.string.IsEnabledMessage(), -885207583);
    }

    private final AcquisitionSimpleTitleView IsEnabledMessage(AcquisitionSimpleTitleVO p0) {
        return (AcquisitionSimpleTitleView) IsEnabledMessage(new Object[]{this, p0}, R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), -1689485761, R.string.IsEnabledMessage(), 1689485769);
    }

    private final SomaTransactions IsEnabledMessage(AcquisitionInputValueVO p0) {
        return (SomaTransactions) IsEnabledMessage(new Object[]{this, p0}, R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), -866916502, R.string.IsEnabledMessage(), 866916507);
    }

    private final AcquisitionFeedbackView FlutterError(AcquisitionFeedbackVO p0) {
        return (AcquisitionFeedbackView) IsEnabledMessage(new Object[]{this, p0}, R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), 44827605, R.string.IsEnabledMessage(), -44827602);
    }

    private final SomaDialog FlutterError(AcquisitionDialogVO p0) {
        return (SomaDialog) IsEnabledMessage(new Object[]{this, p0}, R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), -1013611818, R.string.IsEnabledMessage(), 1013611827);
    }

    private final SomaCheckBox IsEnabledMessage(AcquisitionCheckboxVO p0) {
        return (SomaCheckBox) IsEnabledMessage(new Object[]{this, p0}, R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), 265438471, R.string.IsEnabledMessage(), -265438469);
    }

    public static /* synthetic */ Unit FlutterError(AcquisitionComponentAdapter acquisitionComponentAdapter, AcquisitionDatePickerVO acquisitionDatePickerVO) {
        int i = 2 % 2;
        int i2 = ICustomTabsService + 83;
        ICustomTabsServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(acquisitionComponentAdapter, acquisitionDatePickerVO);
        int i4 = ICustomTabsService + 79;
        ICustomTabsServiceDefault = i4 % 128;
        if (i4 % 2 != 0) {
            return unitIsEnabledMessageCompanion;
        }
        throw null;
    }

    public static /* synthetic */ Unit ColorUtils(AcquisitionComponentAdapter acquisitionComponentAdapter, AcquisitionActionVO acquisitionActionVO) {
        return (Unit) IsEnabledMessage(new Object[]{acquisitionComponentAdapter, acquisitionActionVO}, R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), 1011299895, R.string.IsEnabledMessage(), -1011299894);
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(AcquisitionComponentAdapter acquisitionComponentAdapter, AcquisitionAnalyticsVO acquisitionAnalyticsVO) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceDefault + 25;
        ICustomTabsService = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(acquisitionComponentAdapter, acquisitionAnalyticsVO);
        int i4 = ICustomTabsServiceDefault + 95;
        ICustomTabsService = i4 % 128;
        if (i4 % 2 == 0) {
            return unitColorUtilsCompanion;
        }
        throw null;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(AcquisitionComponentAdapter acquisitionComponentAdapter, AcquisitionActionVO acquisitionActionVO) {
        int i = 2 % 2;
        int i2 = ICustomTabsService + 75;
        ICustomTabsServiceDefault = i2 % 128;
        if (i2 % 2 != 0) {
            return FlutterError(acquisitionComponentAdapter, acquisitionActionVO);
        }
        FlutterError(acquisitionComponentAdapter, acquisitionActionVO);
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(AcquisitionComponentAdapter acquisitionComponentAdapter, AcquisitionActionVO acquisitionActionVO) {
        int i = 2 % 2;
        int i2 = ICustomTabsService + 123;
        ICustomTabsServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        Unit unitToggleMessageCompanion = ToggleMessageCompanion(acquisitionComponentAdapter, acquisitionActionVO);
        int i4 = ICustomTabsServiceDefault + 51;
        ICustomTabsService = i4 % 128;
        if (i4 % 2 == 0) {
            return unitToggleMessageCompanion;
        }
        throw null;
    }

    public static /* synthetic */ Unit ColorUtils(AcquisitionComponentAdapter acquisitionComponentAdapter, boolean z, String str) {
        int i = 2 % 2;
        int i2 = ICustomTabsService + 19;
        ICustomTabsServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(acquisitionComponentAdapter, z, str);
        int i4 = ICustomTabsServiceDefault + 69;
        ICustomTabsService = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessageCompanion;
    }

    public static /* synthetic */ Unit IsEnabledMessage(AcquisitionComponentAdapter acquisitionComponentAdapter, AcquisitionDatePickerVO acquisitionDatePickerVO) {
        return (Unit) IsEnabledMessage(new Object[]{acquisitionComponentAdapter, acquisitionDatePickerVO}, R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), 636142835, R.string.IsEnabledMessage(), -636142835);
    }

    public static /* synthetic */ Unit ColorUtils(AcquisitionComponentAdapter acquisitionComponentAdapter, String str, String str2) {
        int i = 2 % 2;
        int i2 = ICustomTabsService + 33;
        ICustomTabsServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(acquisitionComponentAdapter, str, str2);
        int i4 = ICustomTabsServiceDefault + 115;
        ICustomTabsService = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ Unit FlutterError(AcquisitionComponentAdapter acquisitionComponentAdapter, boolean z, String str) {
        int i = 2 % 2;
        int i2 = ICustomTabsService + 37;
        ICustomTabsServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(acquisitionComponentAdapter, z, str);
        if (i3 == 0) {
            int i4 = 36 / 0;
        }
        int i5 = ICustomTabsService + 41;
        ICustomTabsServiceDefault = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 66 / 0;
        }
        return unitColorUtilsCompanion;
    }

    public static /* synthetic */ Unit FlutterError(AcquisitionComponentAdapter acquisitionComponentAdapter, String str) {
        int i = 2 % 2;
        int i2 = ICustomTabsService + 69;
        ICustomTabsServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(acquisitionComponentAdapter, str);
        int i4 = ICustomTabsServiceDefault + 117;
        ICustomTabsService = i4 % 128;
        if (i4 % 2 == 0) {
            return unitIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit FlutterError(AcquisitionComponentAdapter acquisitionComponentAdapter, AcquisitionActionCellVO acquisitionActionCellVO, AcquisitionActionVO acquisitionActionVO) {
        return (Unit) IsEnabledMessage(new Object[]{acquisitionComponentAdapter, acquisitionActionCellVO, acquisitionActionVO}, R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), -917320933, R.string.IsEnabledMessage(), 917320937);
    }

    public static /* synthetic */ Unit ColorUtils(AcquisitionComponentAdapter acquisitionComponentAdapter, int i, String str) {
        int i2 = 2 % 2;
        int i3 = ICustomTabsServiceDefault + 15;
        ICustomTabsService = i3 % 128;
        int i4 = i3 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(acquisitionComponentAdapter, i, str);
        int i5 = ICustomTabsService + 61;
        ICustomTabsServiceDefault = i5 % 128;
        if (i5 % 2 != 0) {
            return unitIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
