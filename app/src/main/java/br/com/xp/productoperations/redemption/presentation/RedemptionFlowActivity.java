package br.com.xp.productoperations.redemption.presentation;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import android.widget.FrameLayout;
import androidx.fragment.app.BackStackRecord;
import androidx.fragment.app.Fragment;
import br.com.topaz.g0.f;
import br.com.xp.base.ExpandableToolbar;
import br.com.xp.components.XPSnackBar;
import br.com.xp.components.keyboard.model.Key;
import br.com.xp.productoperations.R;
import br.com.xp.productoperations.acquisition.domain.model.FixedIncomeOrderRequest;
import br.com.xp.productoperations.acquisition.domain.model.FooterInfo;
import br.com.xp.productoperations.acquisition.domain.model.FundsOrderRequest;
import br.com.xp.productoperations.acquisition.domain.model.OrderProductValidation;
import br.com.xp.productoperations.acquisition.domain.model.RedemptionInformative;
import br.com.xp.productoperations.acquisition.domain.model.TreasuryOrderRequest;
import br.com.xp.productoperations.databinding.ActivityRedemptionBinding;
import br.com.xp.productoperations.flow.DuplicateOrderCallback;
import br.com.xp.productoperations.flow.DuplicateOrderFragment;
import br.com.xp.productoperations.flow.bankSelector.BankSelectorFragment;
import br.com.xp.productoperations.flow.bankSelector.domain.IBankSelectorAnalytics;
import br.com.xp.productoperations.flow.base.AmountToSimulateRisk;
import br.com.xp.productoperations.flow.dateSelector.presentation.DatePickerCallback;
import br.com.xp.productoperations.flow.dateSelector.presentation.DatePickerFragment;
import br.com.xp.productoperations.flow.dateSelector.presentation.DateValidatorCallback;
import br.com.xp.productoperations.flow.errorGeneric.ErrorFragment;
import br.com.xp.productoperations.flow.errorGeneric.ErrorViewCallback;
import br.com.xp.productoperations.flow.legalBlock.LegalBlockCallback;
import br.com.xp.productoperations.flow.legalBlock.LegalBlockFragment;
import br.com.xp.productoperations.flow.quantitySelector.presentation.QuantitySelectorCallback;
import br.com.xp.productoperations.flow.quantitySelector.presentation.QuantitySelectorFragment;
import br.com.xp.productoperations.flow.scheduledTerm.ScheduledTermCallback;
import br.com.xp.productoperations.flow.scheduledTerm.ScheduledTermFragment;
import br.com.xp.productoperations.flow.summary.ApplicationSummaryFragment;
import br.com.xp.productoperations.flow.summary.InvestmentSummary;
import br.com.xp.productoperations.flow.summary.SummaryCallback;
import br.com.xp.productoperations.flow.valueSelector.presentation.ValuePickerCallback;
import br.com.xp.productoperations.flow.valueSelector.presentation.ValuePickerFragment;
import br.com.xp.productoperations.flow.valueSelector.presentation.ValuePickerListener;
import br.com.xp.productoperations.redemption.data.model.BankAccount;
import br.com.xp.productoperations.redemption.domain.RedemptionFlowContract;
import br.com.xp.productoperations.redemption.domain.RedemptionFlowNavigation;
import br.com.xp.productoperations.success.deflector.presentation.SuccessDeflectorActivity;
import br.com.xp.productoperations.success.domain.model.SuccessViewInfo;
import br.com.xp.productoperations.success.presentation.ProductOperationEnum;
import br.com.xp.productoperations.success.presentation.SuccessActivity;
import br.com.xp.shared.extensions.ActivityExtensionsKt;
import br.com.xp.shared.extensions.KotlinExtensionsKt;
import br.com.xp.shared.extensions.StringExtensionsKt;
import br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt;
import br.com.xpinc.riskgenius.config.XpRiskGeniusSdk;
import br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingViewModel$$ExternalSyntheticLambda41;
import com.appsamurai.storyly.data.managers.network.g;
import com.dynatrace.android.callback.Callback;
import com.google.common.base.Ascii;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import o.ICustomTabsService;
import o.ToggleMessage;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0090\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0004\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u0000 \u0087\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\t2\u00020\n2\u00020\u000b2\u00020\f:\u0002\u0087\u0001B\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u000eJ\u0017\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u0016\u0010\u001bJ9\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u001c2\u0006\u0010\u001a\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001f\u001a\u00020\u00192\u0006\u0010 \u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u0016\u0010!J1\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\"2\u0006\u0010\u001a\u001a\u00020#2\b\u0010\u001e\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001f\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u0016\u0010$J3\u0010'\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020%2\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001e\u001a\u0004\u0018\u00010\u00192\b\u0010\u001f\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0004\b'\u0010(J9\u0010)\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u00192\b\u0010 \u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010)\u001a\u00020\u0011H\u0016¢\u0006\u0004\b)\u0010\u000eJ\u0017\u0010'\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020#H\u0016¢\u0006\u0004\b'\u0010+J\u0017\u0010,\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0019H\u0016¢\u0006\u0004\b,\u0010-J'\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u0016\u0010.J\u0017\u0010/\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0019H\u0016¢\u0006\u0004\b/\u0010-J\u000f\u00100\u001a\u00020\u0011H\u0016¢\u0006\u0004\b0\u0010\u000eJ\u000f\u00101\u001a\u00020\u0011H\u0016¢\u0006\u0004\b1\u0010\u000eJ\u001f\u0010'\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u000202H\u0016¢\u0006\u0004\b'\u00103J'\u0010)\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u0002042\u0006\u0010\u001a\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u000202H\u0016¢\u0006\u0004\b)\u00105J\u001f\u0010,\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u000204H\u0016¢\u0006\u0004\b,\u00106J\u0017\u00108\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u000207H\u0016¢\u0006\u0004\b8\u00109J\u000f\u00108\u001a\u00020:H\u0016¢\u0006\u0004\b8\u0010;J\u001f\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020<H\u0016¢\u0006\u0004\b\u0016\u0010=J\u000f\u0010>\u001a\u00020\u0011H\u0016¢\u0006\u0004\b>\u0010\u000eJ\u000f\u0010?\u001a\u00020\u0011H\u0016¢\u0006\u0004\b?\u0010\u000eJ\u001f\u0010,\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020@2\u0006\u0010\u001a\u001a\u00020\u001dH\u0016¢\u0006\u0004\b,\u0010AJ\u000f\u0010\u0016\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u000eJ\u000f\u0010,\u001a\u00020\u0011H\u0016¢\u0006\u0004\b,\u0010\u000eJ\u0017\u0010B\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0019H\u0016¢\u0006\u0004\bB\u0010-J)\u0010D\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020#2\u0006\u0010\u001a\u001a\u00020#2\b\u0010\u001e\u001a\u0004\u0018\u00010CH\u0014¢\u0006\u0004\bD\u0010EJ\u001f\u0010)\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020F2\u0006\u0010\u001a\u001a\u000204H\u0016¢\u0006\u0004\b)\u0010GJ\u001f\u0010)\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020H2\u0006\u0010\u001a\u001a\u000204H\u0016¢\u0006\u0004\b)\u0010IJ\u001f\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020J2\u0006\u0010\u001a\u001a\u000204H\u0016¢\u0006\u0004\b\u0016\u0010KJ\u0017\u0010'\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0019H\u0016¢\u0006\u0004\b'\u0010-J/\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020L2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020N0M2\b\u0010\u001e\u001a\u0004\u0018\u00010OH\u0016¢\u0006\u0004\b\u0016\u0010PJ%\u00108\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020L2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020N0MH\u0016¢\u0006\u0004\b8\u0010QJ\u0017\u0010)\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0019H\u0016¢\u0006\u0004\b)\u0010-J\u001d\u00108\u001a\u00020\u00112\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020N0MH\u0002¢\u0006\u0004\b8\u0010RJ\u0017\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u0016\u0010-J\u0017\u00108\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0019H\u0016¢\u0006\u0004\b8\u0010-J\u000f\u0010S\u001a\u00020\u0011H\u0014¢\u0006\u0004\bS\u0010\u000eJ\u0017\u0010V\u001a\u0002042\u0006\u0010U\u001a\u00020TH\u0016¢\u0006\u0004\bV\u0010WJ\u000f\u0010X\u001a\u00020\u0011H\u0016¢\u0006\u0004\bX\u0010\u000eJ\u000f\u0010Y\u001a\u00020\u0011H\u0002¢\u0006\u0004\bY\u0010\u000eJ\u000f\u0010Z\u001a\u00020\u0011H\u0016¢\u0006\u0004\bZ\u0010\u000eJ\u0017\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u0016\u0010[R\u0018\u0010)\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010\\R\u0016\u0010,\u001a\u00020#8\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b8\u0010]R\u0018\u0010'\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010^R$\u00108\u001a\u0012\u0012\u0004\u0012\u00020\u00190_j\b\u0012\u0004\u0012\u00020\u0019``8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010aR\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\\R\"\u0010c\u001a\u00020b8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\bc\u0010d\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR\"\u0010j\u001a\u00020i8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\bj\u0010k\u001a\u0004\bl\u0010m\"\u0004\bn\u0010oR\"\u0010p\u001a\u00020:8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\bp\u0010q\u001a\u0004\br\u0010;\"\u0004\bs\u0010tR\"\u0010v\u001a\u00020u8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\bv\u0010w\u001a\u0004\bx\u0010y\"\u0004\bz\u0010{R%\u0010}\u001a\u00020|8\u0007@\u0007X\u0087.¢\u0006\u0015\n\u0004\b}\u0010~\u001a\u0005\b\u007f\u0010\u0080\u0001\"\u0006\b\u0081\u0001\u0010\u0082\u0001R\u0018\u0010/\u001a\u00030\u0083\u00018\u0002@\u0002X\u0083.¢\u0006\u0007\n\u0005\b)\u0010\u0084\u0001R\u0016\u0010B\u001a\u00020\u00198\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b/\u0010\\R\u0019\u0010\u0085\u0001\u001a\u00020\u001d8\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001R\u0018\u0010Y\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b'\u0010\\"}, d2 = {"Lbr/com/xp/productoperations/redemption/presentation/RedemptionFlowActivity;", "Lbr/com/xp/productoperations/redemption/domain/RedemptionFlowContract$IView;", "Lbr/com/xp/base/ExpandableToolbar;", "Lbr/com/xp/productoperations/flow/valueSelector/presentation/ValuePickerCallback;", "Lbr/com/xp/productoperations/flow/dateSelector/presentation/DatePickerCallback;", "Lbr/com/xp/productoperations/flow/summary/SummaryCallback;", "Lbr/com/xp/productoperations/flow/bankSelector/BankSelectorFragment$BankSelectorCallback;", "Lbr/com/xp/productoperations/flow/quantitySelector/presentation/QuantitySelectorCallback;", "Lbr/com/xp/productoperations/flow/scheduledTerm/ScheduledTermCallback;", "Lbr/com/xp/productoperations/flow/legalBlock/LegalBlockCallback;", "Lbr/com/xp/productoperations/flow/DuplicateOrderCallback;", "Lbr/com/xp/productoperations/flow/errorGeneric/ErrorViewCallback;", "Lbr/com/xp/productoperations/flow/base/AmountToSimulateRisk;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "WakelockPlusApiCompanion", "Lbr/com/xp/productoperations/redemption/domain/RedemptionFlowContract$IProductPresenter;", "ColorUtils", "(Lbr/com/xp/productoperations/redemption/domain/RedemptionFlowContract$IProductPresenter;)V", "Landroidx/fragment/app/Fragment;", "", "p1", "(Landroidx/fragment/app/Fragment;Ljava/lang/String;)V", "Lbr/com/xp/productoperations/acquisition/domain/model/OrderProductValidation;", "", "p2", "p3", "p4", "(Lbr/com/xp/productoperations/acquisition/domain/model/OrderProductValidation;DLjava/lang/String;Ljava/lang/String;D)V", "Lbr/com/xp/productoperations/acquisition/domain/model/FooterInfo;", "", "(Lbr/com/xp/productoperations/acquisition/domain/model/FooterInfo;ILjava/lang/String;Ljava/lang/String;)V", "Lbr/com/xp/productoperations/flow/summary/InvestmentSummary;", "Lbr/com/xp/productoperations/acquisition/domain/model/RedemptionInformative;", "IsEnabledMessageCompanion", "(Lbr/com/xp/productoperations/flow/summary/InvestmentSummary;Ljava/lang/String;Ljava/lang/String;Lbr/com/xp/productoperations/acquisition/domain/model/RedemptionInformative;)V", "ColorUtilsCompanion", "(DDLbr/com/xp/productoperations/acquisition/domain/model/OrderProductValidation;Ljava/lang/String;Ljava/lang/Double;)V", "(I)V", "IsEnabledMessage", "(Ljava/lang/String;)V", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "WakelockPlusApi", "ICustomTabsCallback", "CoroutineDebuggingKt", "Lbr/com/xp/productoperations/flow/valueSelector/presentation/ValuePickerListener;", "(DLbr/com/xp/productoperations/flow/valueSelector/presentation/ValuePickerListener;)V", "", "(ZDLbr/com/xp/productoperations/flow/valueSelector/presentation/ValuePickerListener;)V", "(Ljava/lang/String;Z)V", "Lbr/com/xp/productoperations/redemption/data/model/BankAccount;", "FlutterError", "(Lbr/com/xp/productoperations/redemption/data/model/BankAccount;)V", "Lbr/com/xp/productoperations/flow/bankSelector/domain/IBankSelectorAnalytics;", "()Lbr/com/xp/productoperations/flow/bankSelector/domain/IBankSelectorAnalytics;", "Lbr/com/xp/productoperations/flow/dateSelector/presentation/DateValidatorCallback;", "(Ljava/lang/String;Lbr/com/xp/productoperations/flow/dateSelector/presentation/DateValidatorCallback;)V", "WakelockPlusApiCompanionExternalSyntheticLambda0", "ICustomTabsServiceDefault", "", "(Ljava/lang/Number;D)V", "Messages_gKt", "Landroid/content/Intent;", "onActivityResult", "(IILandroid/content/Intent;)V", "Lbr/com/xp/productoperations/acquisition/domain/model/FundsOrderRequest;", "(Lbr/com/xp/productoperations/acquisition/domain/model/FundsOrderRequest;Z)V", "Lbr/com/xp/productoperations/acquisition/domain/model/TreasuryOrderRequest;", "(Lbr/com/xp/productoperations/acquisition/domain/model/TreasuryOrderRequest;Z)V", "Lbr/com/xp/productoperations/acquisition/domain/model/FixedIncomeOrderRequest;", "(Lbr/com/xp/productoperations/acquisition/domain/model/FixedIncomeOrderRequest;Z)V", "Lbr/com/xp/productoperations/success/domain/model/SuccessViewInfo;", "", "Lbr/com/xp/components/keyboard/model/Key;", "Lbr/com/xp/productoperations/success/presentation/ProductOperationEnum;", "(Lbr/com/xp/productoperations/success/domain/model/SuccessViewInfo;Ljava/util/List;Lbr/com/xp/productoperations/success/presentation/ProductOperationEnum;)V", "(Lbr/com/xp/productoperations/success/domain/model/SuccessViewInfo;Ljava/util/List;)V", "(Ljava/util/List;)V", "onDestroy", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "_BOUNDARY", "ToggleMessageCompanion", "onBackPressed", "(D)V", "Ljava/lang/String;", "I", "Lbr/com/xp/productoperations/redemption/domain/RedemptionFlowContract$IProductPresenter;", "Ljava/util/ArrayList;", "Lkotlin/collections/ColorUtilsCompanion;", "Ljava/util/ArrayList;", "Lbr/com/xp/productoperations/redemption/domain/RedemptionFlowContract$IPresenter;", "presenter", "Lbr/com/xp/productoperations/redemption/domain/RedemptionFlowContract$IPresenter;", "getPresenter", "()Lbr/com/xp/productoperations/redemption/domain/RedemptionFlowContract$IPresenter;", "setPresenter", "(Lbr/com/xp/productoperations/redemption/domain/RedemptionFlowContract$IPresenter;)V", "Lbr/com/xp/productoperations/redemption/presentation/RedemptionFlowAnalytics;", "analytics", "Lbr/com/xp/productoperations/redemption/presentation/RedemptionFlowAnalytics;", "getAnalytics", "()Lbr/com/xp/productoperations/redemption/presentation/RedemptionFlowAnalytics;", "setAnalytics", "(Lbr/com/xp/productoperations/redemption/presentation/RedemptionFlowAnalytics;)V", "bankAnalytics", "Lbr/com/xp/productoperations/flow/bankSelector/domain/IBankSelectorAnalytics;", "getBankAnalytics", "setBankAnalytics", "(Lbr/com/xp/productoperations/flow/bankSelector/domain/IBankSelectorAnalytics;)V", "Lbr/com/xp/productoperations/redemption/domain/RedemptionFlowNavigation;", "navigator", "Lbr/com/xp/productoperations/redemption/domain/RedemptionFlowNavigation;", "getNavigator", "()Lbr/com/xp/productoperations/redemption/domain/RedemptionFlowNavigation;", "setNavigator", "(Lbr/com/xp/productoperations/redemption/domain/RedemptionFlowNavigation;)V", "Lbr/com/xpinc/riskgenius/config/XpRiskGeniusSdk;", "geniusSdk", "Lbr/com/xpinc/riskgenius/config/XpRiskGeniusSdk;", "getGeniusSdk", "()Lbr/com/xpinc/riskgenius/config/XpRiskGeniusSdk;", "setGeniusSdk", "(Lbr/com/xpinc/riskgenius/config/XpRiskGeniusSdk;)V", "Lbr/com/xp/productoperations/databinding/ActivityRedemptionBinding;", "Lbr/com/xp/productoperations/databinding/ActivityRedemptionBinding;", "ToggleMessage", "D", "Companion_"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class RedemptionFlowActivity extends ExpandableToolbar implements RedemptionFlowContract.IView, ValuePickerCallback, DatePickerCallback, SummaryCallback, BankSelectorFragment.BankSelectorCallback, QuantitySelectorCallback, ScheduledTermCallback, LegalBlockCallback, DuplicateOrderCallback, ErrorViewCallback, AmountToSimulateRisk {

    /* JADX INFO: renamed from: Companion_, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static long WakelockPlusApiCodec;
    private static int WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private ActivityRedemptionBinding WakelockPlusApi;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public int IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private String ToggleMessageCompanion;
    private double ToggleMessage;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private RedemptionFlowContract.IProductPresenter IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private String ColorUtils;

    @Inject
    public RedemptionFlowAnalytics analytics;

    @Inject
    public IBankSelectorAnalytics bankAnalytics;

    @Inject
    public XpRiskGeniusSdk geniusSdk;

    @Inject
    public RedemptionFlowNavigation navigator;

    @Inject
    public RedemptionFlowContract.IPresenter presenter;
    private static final byte[] $$h = {10, 16, -20, 93};
    private static final int $$i = 163;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$d = {96, 16, 65, -32, 42, -46, 41, -13, 1, 10, -7, -1, -23, Ascii.CAN, Ascii.SO, 0, -18, 6, -2, -34, 44, -2, 3, -15, Ascii.CR, -5, 6, -1, 44, -3, 3, 3, -29, Ascii.US, -11, 3, 7, 38, 9, -1, 0, -15, Ascii.CR, -45, 45, 0, -3, 3};
    private static final int $$e = 82;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 0;
    private static int ArtificialStackFrames = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private String ColorUtilsCompanion = "";

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final ArrayList<String> FlutterError = new ArrayList<>();

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private String Messages_gKt = "";

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$j(short r7, byte r8, short r9) {
        /*
            byte[] r0 = br.com.xp.productoperations.redemption.presentation.RedemptionFlowActivity.$$h
            int r9 = r9 + 4
            int r8 = r8 * 4
            int r8 = 1 - r8
            int r7 = r7 * 4
            int r7 = r7 + 109
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L15
            r7 = r8
            r3 = r9
            r4 = r2
            goto L2a
        L15:
            r3 = r2
        L16:
            int r4 = r3 + 1
            int r9 = r9 + 1
            byte r5 = (byte) r7
            r1[r3] = r5
            if (r4 != r8) goto L25
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            return r7
        L25:
            r3 = r0[r9]
            r6 = r3
            r3 = r9
            r9 = r6
        L2a:
            int r9 = -r9
            int r7 = r7 + r9
            r9 = r3
            r3 = r4
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.redemption.presentation.RedemptionFlowActivity.$$j(short, byte, short):java.lang.String");
    }

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~i3;
        int i8 = ~i5;
        int i9 = ~(i7 | i8);
        int i10 = ~(i7 | i5);
        int i11 = ~i;
        int i12 = (~(i8 | i11 | i3)) | i10;
        int i13 = (~(i5 | i11)) | (~(i7 | i11));
        int i14 = i3 + i + i2 + (1941422536 * i4) + ((-555707305) * i6);
        int i15 = i14 * i14;
        int i16 = (i3 * (-2131549542)) + 177471488 + ((-2131549542) * i) + (i9 * (-207299225)) + (i12 * (-207299225)) + ((-207299225) * i13) + (1956118528 * i2) + ((-1363148800) * i4) + (2141716480 * i6) + ((-573308928) * i15);
        int i17 = ((i3 * 487360618) - 1291405921) + (i * 487360618) + (i9 * 543) + (i12 * 543) + (i13 * 543) + (i2 * 487361161) + (i4 * (-1188264952)) + (i6 * 624576655) + (i15 * (-25952256));
        switch (i16 + (i17 * i17 * 74186752)) {
            case 1:
                return ColorUtilsCompanion(objArr);
            case 2:
                return ColorUtils(objArr);
            case 3:
                return IsEnabledMessageCompanion(objArr);
            case 4:
                return IsEnabledMessage(objArr);
            case 5:
                return ToggleMessageCompanion(objArr);
            case 6:
                return WakelockPlusApiCompanion(objArr);
            default:
                return FlutterError(objArr);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0027 -> B:11:0x002d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void c(short r6, byte r7, int r8, java.lang.Object[] r9) {
        /*
            byte[] r0 = br.com.xp.productoperations.redemption.presentation.RedemptionFlowActivity.$$d
            int r1 = r6 + 10
            int r8 = r8 * 3
            int r8 = r8 + 67
            int r7 = r7 * 3
            int r7 = 37 - r7
            byte[] r1 = new byte[r1]
            int r6 = r6 + 9
            r2 = 0
            if (r0 != 0) goto L17
            r3 = r6
            r8 = r7
            r4 = r2
            goto L2d
        L17:
            r3 = r2
        L18:
            byte r4 = (byte) r8
            r1[r3] = r4
            int r4 = r3 + 1
            if (r3 != r6) goto L27
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L27:
            r3 = r0[r7]
            r5 = r8
            r8 = r7
            r7 = r3
            r3 = r5
        L2d:
            int r7 = r7 + r3
            int r8 = r8 + 1
            r3 = r4
            r5 = r8
            r8 = r7
            r7 = r5
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.redemption.presentation.RedemptionFlowActivity.c(short, byte, int, java.lang.Object[]):void");
    }

    /* JADX INFO: renamed from: br.com.xp.productoperations.redemption.presentation.RedemptionFlowActivity$Companion_, reason: from kotlin metadata */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JL\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u00052\b\b\u0002\u0010\u001f\u001a\u00020 2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lbr/com/xp/productoperations/redemption/presentation/RedemptionFlowActivity$Companion;", "", "<init>", "()V", "BUNDLE_INVESTMENT", "", "BUNDLE_INVESTMENT_NAME", "BUNDLE_CARD_PRODUCT", "BUNDLE_CARD_PRODUCT_TYPE", "BUNDLE_ASSET_NAME", "BUNDLE_SCHEDULED_DATE", "BUNDLE_PREVIOUS_SELECTED_AMOUNT", "BUNDLE_FROM_NOTIFICATION_ID", "QUERY_PARAM_ENDPOINT", "CHECKOUT_ENDPOINT", "FIXED_INCOME_CHECKOUT_ENDPOINT", "TREASURY_CHECKOUT_ENDPOINT", "QUERY_PARAM_CHECKOUT_TYPE", "CHECKOUT_TYPE", "QUERY_PARAM_FROM_FLUTTER", "requestCodeElectronicSignature", "", "operationTypePartialRemoval", "operationTypeTotalRemoval", "newInstance", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "investmentId", "productType", "investmentName", "previousAmount", "", "notificationId", "scheduledDate", "productoperations_ricoRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;

        private Companion() {
        }

        public static /* synthetic */ Intent newInstance$default(Companion companion, Context context, String str, int i, String str2, double d, String str3, String str4, int i2, Object obj) {
            double d2;
            String str5;
            String str6;
            int i3 = 2 % 2;
            int i4 = IsEnabledMessage;
            int i5 = i4 + 83;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0 ? (i2 & 16) == 0 : (i2 & 28) == 0) {
                d2 = d;
            } else {
                int i6 = i4 + 123;
                int i7 = i6 % 128;
                ColorUtilsCompanion = i7;
                int i8 = i6 % 2;
                int i9 = i7 + 9;
                IsEnabledMessage = i9 % 128;
                int i10 = i9 % 2;
                d2 = 0.0d;
            }
            if ((i2 & 32) != 0) {
                int i11 = IsEnabledMessage + 119;
                ColorUtilsCompanion = i11 % 128;
                if (i11 % 2 != 0) {
                    throw null;
                }
                str5 = null;
            } else {
                str5 = str3;
            }
            if ((i2 & 64) != 0) {
                int i12 = IsEnabledMessage;
                int i13 = i12 + 67;
                ColorUtilsCompanion = i13 % 128;
                int i14 = i13 % 2;
                int i15 = i12 + 23;
                ColorUtilsCompanion = i15 % 128;
                int i16 = i15 % 2;
                str6 = null;
            } else {
                str6 = str4;
            }
            return IsEnabledMessageCompanion(context, str, i, str2, d2, str5, str6);
        }

        public static Intent IsEnabledMessageCompanion(Context context, String str, int i, String str2, double d, String str3, String str4) {
            int i2 = 2 % 2;
            Intrinsics.checkNotNullParameter(str2, "");
            Intent intentPutExtra = new Intent(context, (Class<?>) RedemptionFlowActivity.class).putExtra("investment", str).putExtra("productType", i).putExtra("investment_name", str2).putExtra("BUNDLE_SCHEDULED_DATE", str4).putExtra("previous_selected_amount", d).putExtra("from_notification_id", str3);
            Intrinsics.checkNotNullExpressionValue(intentPutExtra, "");
            int i3 = IsEnabledMessage + 25;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                return intentPutExtra;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static void d(int i, char[] cArr, Object[] objArr) throws Throwable {
        int i2 = 2 % 2;
        ToggleMessage toggleMessage = new ToggleMessage();
        toggleMessage.IsEnabledMessage = i;
        int length = cArr.length;
        long[] jArr = new long[length];
        toggleMessage.IsEnabledMessageCompanion = 0;
        int i3 = $11 + 39;
        $10 = i3 % 128;
        int i4 = i3 % 2;
        while (toggleMessage.IsEnabledMessageCompanion < cArr.length) {
            int i5 = toggleMessage.IsEnabledMessageCompanion;
            try {
                Object[] objArr2 = {Integer.valueOf(cArr[toggleMessage.IsEnabledMessageCompanion]), toggleMessage, toggleMessage};
                Object objColorUtils = ICustomTabsService.ColorUtils(1141310207);
                if (objColorUtils == null) {
                    byte b = (byte) 0;
                    byte b2 = b;
                    objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) ((TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 56295), 1481 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), (Process.myTid() >> 22) + 36, -1078681797, false, $$j(b, b2, (byte) (b2 - 1)), new Class[]{Integer.TYPE, Object.class, Object.class});
                }
                jArr[i5] = ((Long) ((Method) objColorUtils).invoke(null, objArr2)).longValue() ^ (WakelockPlusApiCodec ^ (-6171705376137800136L));
                try {
                    Object[] objArr3 = {toggleMessage, toggleMessage};
                    Object objColorUtils2 = ICustomTabsService.ColorUtils(-77753429);
                    if (objColorUtils2 == null) {
                        char packedPositionChild = (char) ((-1) - ExpandableListView.getPackedPositionChild(0L));
                        int i6 = 704 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1));
                        int gidForName = 34 - Process.getGidForName("");
                        byte b3 = (byte) ($$i & 5);
                        byte b4 = (byte) (b3 - 1);
                        objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(packedPositionChild, i6, gidForName, 15601263, false, $$j(b3, b4, (byte) (b4 - 1)), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objColorUtils2).invoke(null, objArr3);
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            } catch (Throwable th2) {
                Throwable cause2 = th2.getCause();
                if (cause2 == null) {
                    throw th2;
                }
                throw cause2;
            }
        }
        char[] cArr2 = new char[length];
        toggleMessage.IsEnabledMessageCompanion = 0;
        while (toggleMessage.IsEnabledMessageCompanion < cArr.length) {
            cArr2[toggleMessage.IsEnabledMessageCompanion] = (char) jArr[toggleMessage.IsEnabledMessageCompanion];
            try {
                Object[] objArr4 = {toggleMessage, toggleMessage};
                Object objColorUtils3 = ICustomTabsService.ColorUtils(-77753429);
                if (objColorUtils3 == null) {
                    char cIndexOf = (char) TextUtils.indexOf("", "");
                    int iArgb = 703 - Color.argb(0, 0, 0, 0);
                    int absoluteGravity = 35 - Gravity.getAbsoluteGravity(0, 0);
                    byte b5 = (byte) ($$i & 5);
                    byte b6 = (byte) (b5 - 1);
                    objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf, iArgb, absoluteGravity, 15601263, false, $$j(b5, b6, (byte) (b6 - 1)), new Class[]{Object.class, Object.class});
                }
                ((Method) objColorUtils3).invoke(null, objArr4);
                int i7 = $10 + 89;
                $11 = i7 % 128;
                int i8 = i7 % 2;
            } catch (Throwable th3) {
                Throwable cause3 = th3.getCause();
                if (cause3 == null) {
                    throw th3;
                }
                throw cause3;
            }
        }
        objArr[0] = new String(cArr2);
    }

    public final RedemptionFlowContract.IPresenter getPresenter() {
        int i = 2 % 2;
        RedemptionFlowContract.IPresenter iPresenter = this.presenter;
        if (iPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i2 = ArtificialStackFrames;
        int i3 = i2 + 97;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 34 / 0;
        }
        int i5 = i2 + 31;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 44 / 0;
        }
        return iPresenter;
    }

    public final RedemptionFlowAnalytics getAnalytics() {
        int i = 2 % 2;
        RedemptionFlowAnalytics redemptionFlowAnalytics = this.analytics;
        if (redemptionFlowAnalytics != null) {
            int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 63;
            ArtificialStackFrames = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 57 / 0;
            }
            return redemptionFlowAnalytics;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        int i4 = ArtificialStackFrames + 3;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 10 / 0;
        }
        return null;
    }

    public final IBankSelectorAnalytics getBankAnalytics() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 47;
        int i3 = i2 % 128;
        ArtificialStackFrames = i3;
        int i4 = i2 % 2;
        IBankSelectorAnalytics iBankSelectorAnalytics = this.bankAnalytics;
        if (iBankSelectorAnalytics == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i5 = ArtificialStackFrames + 37;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
            int i6 = i5 % 2;
            return null;
        }
        int i7 = i3 + 75;
        int i8 = i7 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i8;
        int i9 = i7 % 2;
        int i10 = i8 + 73;
        ArtificialStackFrames = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 4 / 0;
        }
        return iBankSelectorAnalytics;
    }

    public final RedemptionFlowNavigation getNavigator() {
        int i = 2 % 2;
        RedemptionFlowNavigation redemptionFlowNavigation = this.navigator;
        if (redemptionFlowNavigation != null) {
            int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 113;
            ArtificialStackFrames = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 75 / 0;
            }
            return redemptionFlowNavigation;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 119;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    public final XpRiskGeniusSdk getGeniusSdk() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames;
        int i3 = i2 + 17;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        int i4 = i3 % 2;
        XpRiskGeniusSdk xpRiskGeniusSdk = this.geniusSdk;
        if (xpRiskGeniusSdk == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i5 = i2 + 5;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
        int i6 = i5 % 2;
        return xpRiskGeniusSdk;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0053  */
    @Override // br.com.xp.base.ExpandableToolbar, br.com.xp.base.BaseActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r14) {
        /*
            Method dump skipped, instruction units count: 516
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.redemption.presentation.RedemptionFlowActivity.onCreate(android.os.Bundle):void");
    }

    private final void WakelockPlusApiCompanion() {
        Uri data;
        int i;
        double d;
        int i2 = 2 % 2;
        Intent intent = getIntent();
        if (intent == null || (data = intent.getData()) == null) {
            return;
        }
        this.ColorUtilsCompanion = data.getQueryParameter("investment");
        String queryParameter = data.getQueryParameter("investment_name");
        if (queryParameter == null) {
            int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1;
            int i4 = i3 + 71;
            ArtificialStackFrames = i4 % 128;
            if (i4 % 2 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            int i5 = i3 + 25;
            ArtificialStackFrames = i5 % 128;
            int i6 = i5 % 2;
            queryParameter = "";
        }
        this.Messages_gKt = queryParameter;
        String queryParameter2 = data.getQueryParameter("productType");
        if (queryParameter2 != null) {
            int i7 = ArtificialStackFrames + 113;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i7 % 128;
            int i8 = i7 % 2;
            i = Integer.parseInt(queryParameter2);
        } else {
            i = -1;
        }
        this.IsEnabledMessage = i;
        String queryParameter3 = data.getQueryParameter("previous_selected_amount");
        if (queryParameter3 != null) {
            int i9 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 13;
            ArtificialStackFrames = i9 % 128;
            if (i9 % 2 == 0) {
                d = Double.parseDouble(queryParameter3);
                int i10 = 64 / 0;
            } else {
                d = Double.parseDouble(queryParameter3);
            }
        } else {
            int i11 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 81;
            ArtificialStackFrames = i11 % 128;
            int i12 = i11 % 2;
            d = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }
        this.ToggleMessage = d;
        this.ToggleMessageCompanion = data.getQueryParameter("from_notification_id");
        this.ColorUtils = data.getQueryParameter("BUNDLE_SCHEDULED_DATE");
    }

    @Override // br.com.xp.productoperations.redemption.domain.RedemptionFlowContract.IView
    public final void ColorUtils(RedemptionFlowContract.IProductPresenter p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 59;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.IsEnabledMessageCompanion = p0;
        p0.IsEnabledMessageCompanion();
        int i4 = ArtificialStackFrames + 39;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void ColorUtils(Fragment p0, String p1) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 21;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            if (ActivityExtensionsKt.ColorUtilsCompanion(this)) {
                BackStackRecord backStackRecord = new BackStackRecord(getSupportFragmentManager());
                int i3 = R.anim.IsEnabledMessageCompanion;
                int i4 = R.anim.FlutterError;
                int i5 = R.anim.FlutterError;
                int i6 = R.anim.FlutterError;
                backStackRecord.WakelockPlusApiCompanionExternalSyntheticLambda1 = i3;
                backStackRecord.WakelockPlusApiCompanionExternalSyntheticLambda0 = i4;
                backStackRecord.ICustomTabsCallback = i5;
                backStackRecord._BOUNDARY = i6;
                backStackRecord.ColorUtils(R.id.IEngagementSignalsCallback_Parcel, p0, p1, 1);
                if (!(!backStackRecord.ToggleMessage)) {
                    backStackRecord.ColorUtils = true;
                    backStackRecord.ArtificialStackFrames = null;
                    backStackRecord.FlutterError();
                    int i7 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 67;
                    ArtificialStackFrames = i7 % 128;
                    int i8 = i7 % 2;
                    return;
                }
                throw new IllegalStateException("This FragmentTransaction is not allowed to be added to the back stack.");
            }
            return;
        }
        ActivityExtensionsKt.ColorUtilsCompanion(this);
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        RedemptionFlowActivity redemptionFlowActivity = (RedemptionFlowActivity) objArr[0];
        OrderProductValidation orderProductValidation = (OrderProductValidation) objArr[1];
        double dDoubleValue = ((Number) objArr[2]).doubleValue();
        String str = (String) objArr[3];
        String str2 = (String) objArr[4];
        double dDoubleValue2 = ((Number) objArr[5]).doubleValue();
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 119;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(orderProductValidation, "");
        Intrinsics.checkNotNullParameter(str2, "");
        redemptionFlowActivity.FlutterError.add("Posição");
        redemptionFlowActivity.FlutterError.add(KotlinExtensionsKt.ColorUtilsCompanion(Double.valueOf(dDoubleValue)));
        ValuePickerFragment.Companion companion = ValuePickerFragment.INSTANCE;
        redemptionFlowActivity.ColorUtils(ValuePickerFragment.Companion.IsEnabledMessage(orderProductValidation, redemptionFlowActivity.FlutterError, false, str, str2, dDoubleValue2, null, redemptionFlowActivity.ToggleMessage), "ValuePickerFragment");
        redemptionFlowActivity.getAnalytics().ToggleMessageCompanion("ValuePickerFragment");
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 51;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 != 0) {
            return null;
        }
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        RedemptionFlowActivity redemptionFlowActivity = (RedemptionFlowActivity) objArr[0];
        FooterInfo footerInfo = (FooterInfo) objArr[1];
        int iIntValue = ((Number) objArr[2]).intValue();
        String str = (String) objArr[3];
        String str2 = (String) objArr[4];
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 115;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(footerInfo, "");
        Intrinsics.checkNotNullParameter(str2, "");
        DatePickerFragment.Companion companion = DatePickerFragment.INSTANCE;
        redemptionFlowActivity.ColorUtils(DatePickerFragment.Companion.FlutterError(redemptionFlowActivity.FlutterError, footerInfo, iIntValue, str, str2), "DatePickerFragment");
        redemptionFlowActivity.getAnalytics().ColorUtils("DatePickerFragment");
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 39;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    @Override // br.com.xp.productoperations.redemption.domain.RedemptionFlowContract.IView
    public final void IsEnabledMessageCompanion(InvestmentSummary p0, String p1, String p2, RedemptionInformative p3) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 27;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        ColorUtils(ApplicationSummaryFragment.Companion.newInstance$default(ApplicationSummaryFragment.INSTANCE, p0, this.FlutterError, p1, p2, false, p3, 16, null), "ApplicationSummaryFragment");
        getAnalytics().WakelockPlusApiCompanion("ApplicationSummaryFragment");
        int i4 = ArtificialStackFrames + 109;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xp.productoperations.redemption.domain.RedemptionFlowContract.IView
    public final void ColorUtilsCompanion(double p0, double p1, OrderProductValidation p2, String p3, Double p4) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 111;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p2, "");
        Intrinsics.checkNotNullParameter(p3, "");
        QuantitySelectorFragment.Companion companion = QuantitySelectorFragment.INSTANCE;
        ColorUtils(QuantitySelectorFragment.Companion.ColorUtils(p0, p1, p2, p4, p3), "QuantitySelectorFragment");
        getAnalytics().WakelockPlusApi("QuantitySelectorFragment");
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 91;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xp.productoperations.redemption.domain.RedemptionFlowContract.IView
    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 3;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            BankSelectorFragment.Companion companion = BankSelectorFragment.INSTANCE;
            ColorUtils(BankSelectorFragment.Companion.IsEnabledMessage(this.FlutterError), "BankSelectorFragment");
            Object[] objArr = {getAnalytics(), "BankSelectorFragment"};
            RedemptionFlowAnalytics.ColorUtilsCompanion(f.ColorUtils(), 426534171, -426534170, f.ColorUtils(), f.ColorUtils(), f.ColorUtils(), objArr);
            int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 99;
            ArtificialStackFrames = i3 % 128;
            int i4 = i3 % 2;
            return;
        }
        BankSelectorFragment.Companion companion2 = BankSelectorFragment.INSTANCE;
        ColorUtils(BankSelectorFragment.Companion.IsEnabledMessage(this.FlutterError), "BankSelectorFragment");
        Object[] objArr2 = {getAnalytics(), "BankSelectorFragment"};
        RedemptionFlowAnalytics.ColorUtilsCompanion(f.ColorUtils(), 426534171, -426534170, f.ColorUtils(), f.ColorUtils(), f.ColorUtils(), objArr2);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        RedemptionFlowActivity redemptionFlowActivity = (RedemptionFlowActivity) objArr[0];
        int iIntValue = ((Number) objArr[1]).intValue();
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 101;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        ScheduledTermFragment.Companion companion = ScheduledTermFragment.INSTANCE;
        redemptionFlowActivity.ColorUtils(ScheduledTermFragment.Companion.IsEnabledMessage(iIntValue), "ScheduledTermFragment");
        redemptionFlowActivity.getAnalytics().Messages_gKt("ScheduledTermFragment");
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 81;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 != 0) {
            return null;
        }
        throw null;
    }

    @Override // br.com.xp.productoperations.redemption.domain.RedemptionFlowContract.IView
    public final void IsEnabledMessage(String p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 99;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        DuplicateOrderFragment.Companion companion = DuplicateOrderFragment.INSTANCE;
        ColorUtils(DuplicateOrderFragment.Companion.ColorUtilsCompanion(p0), "LegalBlockFragment");
        Object[] objArr = {getAnalytics(), "DuplicateOrderFragment"};
        RedemptionFlowAnalytics.ColorUtilsCompanion(f.ColorUtils(), 1053664203, -1053664203, f.ColorUtils(), f.ColorUtils(), f.ColorUtils(), objArr);
        int i4 = ArtificialStackFrames + 3;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.productoperations.redemption.domain.RedemptionFlowContract.IView
    public final void ColorUtils(String p0, String p1, String p2) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 3;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        ErrorFragment.Companion companion = ErrorFragment.INSTANCE;
        ColorUtils(ErrorFragment.Companion.ColorUtils(p0, p1), "ErrorFragment");
        WakelockPlusApi(p2);
        getAnalytics().IsEnabledMessageCompanion("ErrorFragment");
        int i4 = ArtificialStackFrames + 41;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
    }

    private void WakelockPlusApi(String p0) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 11;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            getSupportFragmentManager().findFragmentByTag(p0);
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        Fragment fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag(p0);
        if (fragmentFindFragmentByTag != null) {
            new BackStackRecord(getSupportFragmentManager()).ColorUtils(fragmentFindFragmentByTag).FlutterError();
        }
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 25;
        ArtificialStackFrames = i3 % 128;
        if (i3 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.productoperations.flow.errorGeneric.ErrorViewCallback
    public final void ICustomTabsCallback() {
        int i = 2 % 2;
        setResult(0, new Intent());
        finish();
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 29;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    @Override // br.com.xp.productoperations.flow.DuplicateOrderCallback
    public final void CoroutineDebuggingKt() {
        int i = 2 % 2;
        RedemptionFlowContract.IProductPresenter iProductPresenter = this.IsEnabledMessageCompanion;
        if (iProductPresenter != null) {
            int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 85;
            ArtificialStackFrames = i2 % 128;
            int i3 = i2 % 2;
            iProductPresenter.ColorUtilsCompanion();
        }
        int i4 = ArtificialStackFrames + 93;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.productoperations.flow.valueSelector.presentation.ValuePickerCallback
    public final void IsEnabledMessageCompanion(double p0, ValuePickerListener p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p1, "");
        RedemptionFlowContract.IProductPresenter iProductPresenter = this.IsEnabledMessageCompanion;
        if (iProductPresenter != null) {
            int i2 = ArtificialStackFrames + 69;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
            int i3 = i2 % 2;
            iProductPresenter.IsEnabledMessage(p0);
            if (i3 != 0) {
                throw null;
            }
        }
        int i4 = ArtificialStackFrames + 83;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 41 / 0;
        }
    }

    private static /* synthetic */ Object WakelockPlusApiCompanion(Object[] objArr) {
        RedemptionFlowActivity redemptionFlowActivity = (RedemptionFlowActivity) objArr[0];
        ((Boolean) objArr[1]).booleanValue();
        double dDoubleValue = ((Number) objArr[2]).doubleValue();
        ValuePickerListener valuePickerListener = (ValuePickerListener) objArr[3];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 11;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(valuePickerListener, "");
        RedemptionFlowContract.IProductPresenter iProductPresenter = redemptionFlowActivity.IsEnabledMessageCompanion;
        if (iProductPresenter != null) {
            iProductPresenter.FlutterError(dDoubleValue, valuePickerListener);
        }
        int i4 = ArtificialStackFrames + 33;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        RedemptionFlowActivity redemptionFlowActivity = (RedemptionFlowActivity) objArr[0];
        String str = (String) objArr[1];
        boolean zBooleanValue = ((Boolean) objArr[2]).booleanValue();
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 47;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        RedemptionFlowContract.IProductPresenter iProductPresenter = redemptionFlowActivity.IsEnabledMessageCompanion;
        if (iProductPresenter == null) {
            return null;
        }
        int i4 = ArtificialStackFrames + 23;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
        iProductPresenter.IsEnabledMessage(str, zBooleanValue);
        return null;
    }

    @Override // br.com.xp.productoperations.flow.bankSelector.BankSelectorFragment.BankSelectorCallback
    public final void FlutterError(BankAccount p0) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 43;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        RedemptionFlowContract.IProductPresenter iProductPresenter = this.IsEnabledMessageCompanion;
        if (iProductPresenter != null) {
            int i4 = ArtificialStackFrames + 125;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
            int i5 = i4 % 2;
            iProductPresenter.ColorUtilsCompanion(p0);
        }
        int i6 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 93;
        ArtificialStackFrames = i6 % 128;
        int i7 = i6 % 2;
    }

    @Override // br.com.xp.productoperations.flow.bankSelector.BankSelectorFragment.BankSelectorCallback
    public final IBankSelectorAnalytics FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 121;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        IBankSelectorAnalytics bankAnalytics = getBankAnalytics();
        int i4 = ArtificialStackFrames + 11;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
        return bankAnalytics;
    }

    @Override // br.com.xp.productoperations.flow.dateSelector.presentation.DatePickerCallback
    public final void ColorUtils(String p0, DateValidatorCallback p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        RedemptionFlowContract.IProductPresenter iProductPresenter = this.IsEnabledMessageCompanion;
        if (iProductPresenter != null) {
            int i2 = ArtificialStackFrames + 85;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
            int i3 = i2 % 2;
            iProductPresenter.ColorUtilsCompanion(p0, p1);
            if (i3 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            int i4 = ArtificialStackFrames + 55;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    @Override // br.com.xp.productoperations.flow.scheduledTerm.ScheduledTermCallback
    public final void WakelockPlusApiCompanionExternalSyntheticLambda0() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 123;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        RedemptionFlowContract.IProductPresenter iProductPresenter = this.IsEnabledMessageCompanion;
        if (iProductPresenter != null) {
            iProductPresenter.FlutterError();
        }
        int i3 = ArtificialStackFrames + 95;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    @Override // br.com.xp.productoperations.flow.summary.SummaryCallback
    public final void ICustomTabsServiceDefault() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 59;
        int i3 = i2 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3;
        int i4 = i2 % 2;
        RedemptionFlowContract.IProductPresenter iProductPresenter = this.IsEnabledMessageCompanion;
        if (iProductPresenter != null) {
            int i5 = i3 + 91;
            ArtificialStackFrames = i5 % 128;
            int i6 = i5 % 2;
            iProductPresenter.ColorUtils();
        }
    }

    @Override // br.com.xp.productoperations.flow.quantitySelector.presentation.QuantitySelectorCallback
    public final void IsEnabledMessage(Number p0, double p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        RedemptionFlowContract.IProductPresenter iProductPresenter = this.IsEnabledMessageCompanion;
        if (iProductPresenter != null) {
            int i2 = ArtificialStackFrames + 9;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
            int i3 = i2 % 2;
            iProductPresenter.ColorUtilsCompanion(p0, p1);
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 13;
            ArtificialStackFrames = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    @Override // br.com.xp.productoperations.redemption.domain.RedemptionFlowContract.IView
    public final void ColorUtils() {
        RedemptionFlowNavigation navigator;
        RedemptionFlowActivity redemptionFlowActivity;
        int i;
        int i2 = 2 % 2;
        int i3 = ArtificialStackFrames + 19;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        if (i3 % 2 != 0) {
            navigator = getNavigator();
            redemptionFlowActivity = this;
            i = 5;
        } else {
            navigator = getNavigator();
            redemptionFlowActivity = this;
            i = 3;
        }
        navigator.FlutterError(redemptionFlowActivity, "resgate fundos - autenticacao", i);
        overridePendingTransition(R.anim.ColorUtils, R.anim.ColorUtilsCompanion);
    }

    @Override // br.com.xp.productoperations.redemption.domain.RedemptionFlowContract.IView
    public final void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 79;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        XPSnackBar xPSnackBar = XPSnackBar.INSTANCE;
        ActivityRedemptionBinding activityRedemptionBinding = this.WakelockPlusApi;
        if (activityRedemptionBinding == null) {
            int i4 = ArtificialStackFrames + 53;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityRedemptionBinding = null;
        }
        FrameLayout frameLayout = activityRedemptionBinding.ColorUtils;
        Intrinsics.checkNotNullExpressionValue(frameLayout, "");
        String string = getResources().getString(R.string.IsEnabledMessage);
        Intrinsics.checkNotNullExpressionValue(string, "");
        XPSnackBar.IsEnabledMessage(frameLayout, string, -1, 0).show();
    }

    private void Messages_gKt(String p0) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 77;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            DeeplinkExtensionsKt.IsEnabledMessage(DeeplinkExtensionsKt.ColorUtils(StringExtensionsKt.IsEnabledMessage(p0)), this);
            finish();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        DeeplinkExtensionsKt.IsEnabledMessage(DeeplinkExtensionsKt.ColorUtils(StringExtensionsKt.IsEnabledMessage(p0)), this);
        finish();
        int i3 = ArtificialStackFrames + 117;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        int i4 = i3 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002b A[PHI: r1
      0x002b: PHI (r1v11 android.os.Bundle) = (r1v10 android.os.Bundle), (r1v13 android.os.Bundle) binds: [B:12:0x0029, B:9:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0032  */
    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onActivityResult(int r5, int r6, android.content.Intent r7) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            r1 = -1
            if (r6 != r1) goto L4e
            int r1 = br.com.xp.productoperations.redemption.presentation.RedemptionFlowActivity.ArtificialStackFrames
            int r2 = r1 + 37
            int r3 = r2 % 128
            br.com.xp.productoperations.redemption.presentation.RedemptionFlowActivity.WakelockPlusApiCompanionExternalSyntheticLambda1 = r3
            int r2 = r2 % r0
            if (r7 == 0) goto L32
            int r1 = r1 + 43
            int r2 = r1 % 128
            br.com.xp.productoperations.redemption.presentation.RedemptionFlowActivity.WakelockPlusApiCompanionExternalSyntheticLambda1 = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L25
            android.os.Bundle r1 = r7.getExtras()
            r2 = 60
            int r2 = r2 / 0
            if (r1 == 0) goto L32
            goto L2b
        L25:
            android.os.Bundle r1 = r7.getExtras()
            if (r1 == 0) goto L32
        L2b:
            java.lang.String r2 = "returnValue"
            java.util.ArrayList r1 = r1.getParcelableArrayList(r2)
            goto L33
        L32:
            r1 = 0
        L33:
            if (r1 == 0) goto L4e
            int r2 = br.com.xp.productoperations.redemption.presentation.RedemptionFlowActivity.WakelockPlusApiCompanionExternalSyntheticLambda1
            int r2 = r2 + 17
            int r3 = r2 % 128
            br.com.xp.productoperations.redemption.presentation.RedemptionFlowActivity.ArtificialStackFrames = r3
            int r2 = r2 % r0
            br.com.xp.productoperations.redemption.domain.RedemptionFlowContract$IProductPresenter r2 = r4.IsEnabledMessageCompanion
            if (r2 == 0) goto L4e
            r2.FlutterError(r1)
            int r1 = br.com.xp.productoperations.redemption.presentation.RedemptionFlowActivity.ArtificialStackFrames
            int r1 = r1 + 109
            int r2 = r1 % 128
            br.com.xp.productoperations.redemption.presentation.RedemptionFlowActivity.WakelockPlusApiCompanionExternalSyntheticLambda1 = r2
            int r1 = r1 % r0
        L4e:
            super.onActivityResult(r5, r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.redemption.presentation.RedemptionFlowActivity.onActivityResult(int, int, android.content.Intent):void");
    }

    @Override // br.com.xp.productoperations.redemption.domain.RedemptionFlowContract.IView
    public final void ColorUtilsCompanion(FundsOrderRequest p0, boolean p1) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 1;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        p0.setNotificationId(this.ToggleMessageCompanion);
        RedemptionFlowContract.IProductPresenter iProductPresenter = this.IsEnabledMessageCompanion;
        if (iProductPresenter != null) {
            int i4 = ArtificialStackFrames + 7;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
            int i5 = i4 % 2;
            iProductPresenter.IsEnabledMessageCompanion(p0, p1, p0.getFundId(), this.IsEnabledMessage);
        }
    }

    @Override // br.com.xp.productoperations.redemption.domain.RedemptionFlowContract.IView
    public final void ColorUtilsCompanion(TreasuryOrderRequest p0, boolean p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        p0.setNotificationId(this.ToggleMessageCompanion);
        RedemptionFlowContract.IProductPresenter iProductPresenter = this.IsEnabledMessageCompanion;
        if (iProductPresenter != null) {
            int i2 = ArtificialStackFrames + 67;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
            int i3 = i2 % 2;
            iProductPresenter.ColorUtils(p0, p1, String.valueOf(p0.getCodeBond()), this.IsEnabledMessage);
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 119;
            ArtificialStackFrames = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    @Override // br.com.xp.productoperations.redemption.domain.RedemptionFlowContract.IView
    public final void ColorUtils(FixedIncomeOrderRequest p0, boolean p1) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 7;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        p0.setNotificationId(this.ToggleMessageCompanion);
        RedemptionFlowContract.IProductPresenter iProductPresenter = this.IsEnabledMessageCompanion;
        if (iProductPresenter != null) {
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 37;
            ArtificialStackFrames = i4 % 128;
            int i5 = i4 % 2;
            int id = p0.getId();
            iProductPresenter.ColorUtilsCompanion(p0, p1, String.valueOf(id), this.IsEnabledMessage);
        }
        int i6 = ArtificialStackFrames + 35;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i6 % 128;
        int i7 = i6 % 2;
    }

    @Override // br.com.xp.productoperations.redemption.domain.RedemptionFlowContract.IView
    public final void IsEnabledMessageCompanion(String p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 5;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        super.b_(p0);
        int i4 = ArtificialStackFrames + 91;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xp.productoperations.redemption.domain.RedemptionFlowContract.IView
    public final void ColorUtils(SuccessViewInfo p0, List<Key> p1, ProductOperationEnum p2) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 87;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        SuccessActivity.Companion companion_ = SuccessActivity.INSTANCE;
        startActivity(SuccessActivity.Companion.IsEnabledMessage(this, p0, this.Messages_gKt, "resgate fundos", this.IsEnabledMessage, p2));
        FlutterError(p1);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 47;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xp.productoperations.redemption.domain.RedemptionFlowContract.IView
    public final void FlutterError(SuccessViewInfo p0, List<Key> p1) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 65;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        SuccessDeflectorActivity.Companion companion_ = SuccessDeflectorActivity.INSTANCE;
        startActivity(SuccessDeflectorActivity.Companion.ColorUtilsCompanion(this, p0));
        FlutterError(p1);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 17;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 80 / 0;
        }
    }

    private static /* synthetic */ Object ToggleMessageCompanion(Object[] objArr) {
        RedemptionFlowActivity redemptionFlowActivity = (RedemptionFlowActivity) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 19;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        redemptionFlowActivity.getAnalytics().WakelockPlusApiCompanioncodec2(str);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 123;
        ArtificialStackFrames = i4 % 128;
        Object obj = null;
        if (i4 % 2 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    private final void FlutterError(List<Key> p0) {
        int i = 2 % 2;
        Intent intent = new Intent();
        intent.putParcelableArrayListExtra("returnValue", new ArrayList<>(p0));
        setResult(-1, intent);
        finish();
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 27;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
    }

    @Override // br.com.xp.productoperations.redemption.domain.RedemptionFlowContract.IView
    public final void ColorUtils(String p0) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 43;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        XPSnackBar xPSnackBar = XPSnackBar.INSTANCE;
        ActivityRedemptionBinding activityRedemptionBinding = this.WakelockPlusApi;
        if (activityRedemptionBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityRedemptionBinding = null;
        }
        FrameLayout frameLayout = activityRedemptionBinding.ColorUtils;
        Intrinsics.checkNotNullExpressionValue(frameLayout, "");
        XPSnackBar.IsEnabledMessage(frameLayout, p0, 0, 0).show();
        int i4 = ArtificialStackFrames + 119;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xp.productoperations.redemption.domain.RedemptionFlowContract.IView
    public final void FlutterError(String p0) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 21;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            LegalBlockFragment.Companion companion = LegalBlockFragment.INSTANCE;
            ColorUtils(LegalBlockFragment.Companion.IsEnabledMessageCompanion(p0), "LegalBlockFragment");
            getAnalytics().FlutterError("LegalBlockFragment");
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        LegalBlockFragment.Companion companion2 = LegalBlockFragment.INSTANCE;
        ColorUtils(LegalBlockFragment.Companion.IsEnabledMessageCompanion(p0), "LegalBlockFragment");
        getAnalytics().FlutterError("LegalBlockFragment");
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 49;
        ArtificialStackFrames = i3 % 128;
        int i4 = i3 % 2;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 117;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        getAnalytics().ColorUtilsCompanion();
        hideLoadingNow();
        super.onDestroy();
        int i4 = ArtificialStackFrames + 75;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.base.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 67;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Callback.onOptionsItemSelected_enter(item);
        try {
            Intrinsics.checkNotNullParameter(item, "");
            if (item.getItemId() == 16908332) {
                int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 99;
                ArtificialStackFrames = i4 % 128;
                int i5 = i4 % 2;
                ToggleMessageCompanion();
            }
            boolean zOnOptionsItemSelected = super.onOptionsItemSelected(item);
            Callback.onOptionsItemSelected_exit();
            int i6 = ArtificialStackFrames + 113;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i6 % 128;
            if (i6 % 2 == 0) {
                return zOnOptionsItemSelected;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        } catch (Throwable th) {
            Callback.onOptionsItemSelected_exit();
            throw th;
        }
    }

    @Override // br.com.xp.productoperations.flow.legalBlock.LegalBlockCallback
    public final void _BOUNDARY() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 31;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        finish();
        if (i3 == 0) {
            throw null;
        }
        int i4 = ArtificialStackFrames + 119;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003b A[PHI: r4
      0x003b: PHI (r4v6 int) = (r4v1 int), (r4v8 int) binds: [B:8:0x002e, B:5:0x001f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0030 A[PHI: r4
      0x0030: PHI (r4v2 int) = (r4v1 int), (r4v8 int) binds: [B:8:0x002e, B:5:0x001f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void ToggleMessageCompanion() {
        /*
            r6 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.productoperations.redemption.presentation.RedemptionFlowActivity.WakelockPlusApiCompanionExternalSyntheticLambda1
            int r1 = r1 + 47
            int r2 = r1 % 128
            br.com.xp.productoperations.redemption.presentation.RedemptionFlowActivity.ArtificialStackFrames = r2
            int r1 = r1 % r0
            r2 = 1
            r3 = 0
            if (r1 != 0) goto L22
            androidx.fragment.app.FragmentManager r1 = r6.getSupportFragmentManager()
            java.util.ArrayList<androidx.fragment.app.BackStackRecord> r4 = r1.IsEnabledMessage
            int r4 = r4.size()
            androidx.fragment.app.BackStackRecord r1 = r1.IEngagementSignalsCallback
            r5 = 92
            int r5 = r5 / r3
            if (r1 == 0) goto L3b
            goto L30
        L22:
            androidx.fragment.app.FragmentManager r1 = r6.getSupportFragmentManager()
            java.util.ArrayList<androidx.fragment.app.BackStackRecord> r4 = r1.IsEnabledMessage
            int r4 = r4.size()
            androidx.fragment.app.BackStackRecord r1 = r1.IEngagementSignalsCallback
            if (r1 == 0) goto L3b
        L30:
            int r1 = br.com.xp.productoperations.redemption.presentation.RedemptionFlowActivity.WakelockPlusApiCompanionExternalSyntheticLambda1
            int r1 = r1 + 11
            int r5 = r1 % 128
            br.com.xp.productoperations.redemption.presentation.RedemptionFlowActivity.ArtificialStackFrames = r5
            int r1 = r1 % r0
            r0 = r2
            goto L3c
        L3b:
            r0 = r3
        L3c:
            int r4 = r4 + r0
            if (r4 <= r2) goto L4e
            androidx.fragment.app.FragmentManager r0 = r6.getSupportFragmentManager()
            androidx.fragment.app.FragmentManager$PopBackStackState r1 = new androidx.fragment.app.FragmentManager$PopBackStackState
            r2 = 0
            r4 = -1
            r1.<init>(r2, r4, r3)
            r0.IsEnabledMessageCompanion(r1, r3)
            return
        L4e:
            android.content.Intent r0 = new android.content.Intent
            r0.<init>()
            r6.setResult(r2, r0)
            r6.finish()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.redemption.presentation.RedemptionFlowActivity.ToggleMessageCompanion():void");
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 29;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        ToggleMessageCompanion();
        if (i3 == 0) {
            throw null;
        }
    }

    @Override // br.com.xp.base.ExpandableToolbar, br.com.xp.base.BaseActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) throws Throwable {
        int i;
        Object[] objArr;
        char c;
        int i2 = 2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char c2 = (char) (1 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)));
            int iLastIndexOf = 871 - TextUtils.lastIndexOf("", '0', 0, 0);
            int i3 = (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 35;
            byte[] bArr = $$d;
            Object[] objArr2 = new Object[1];
            c((byte) (-bArr[23]), (byte) (-bArr[34]), (byte) (-bArr[18]), objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(c2, iLastIndexOf, i3, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        d(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(3) + 55442, new char[]{10880, 62074, 39791, 41036, 18778, 5697, 16187, 50300, 60710, 35343, 21341, 30773, 484, 12003, 63475, 40159, 42460, 17127, 27575, 12449, 55718, 59027}, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        d(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(10) + 34760, new char[]{10884, 41658, 15086, 45620, 2638, 33687, 7119, 37682, 27452, 58223, 30891, 61640, 18460, 49223, 22918}, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char c3 = (char) (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1));
            int mode = View.MeasureSpec.getMode(0) + 872;
            int iIndexOf = 34 - TextUtils.indexOf((CharSequence) "", '0', 0);
            byte b = $$d[15];
            Object[] objArr5 = new Object[1];
            c(b, r4[22], b, objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(c3, mode, iIndexOf, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            int i4 = ArtificialStackFrames + 47;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
            int i5 = i4 % 2;
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char cIndexOf = (char) TextUtils.indexOf("", "", 0, 0);
                int i6 = (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 872;
                int defaultSize = View.getDefaultSize(0, 0) + 35;
                byte[] bArr2 = $$d;
                byte b2 = (byte) (-bArr2[18]);
                byte b3 = bArr2[15];
                byte b4 = bArr2[8];
                Object[] objArr6 = new Object[1];
                c(b2, b3, b4, objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf, i6, defaultSize, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i7 = ((int[]) objArr7[2])[0];
            int i8 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int elapsedCpuTime = (int) Process.getElapsedCpuTime();
            int i9 = (-2016349112) + (((-86059526) | (~elapsedCpuTime)) * (-490)) + (((~(elapsedCpuTime | (-497762166))) | 411702640) * 490) + 998417463;
            int i10 = (i9 << 13) ^ i9;
            int i11 = i10 ^ (i10 >>> 17);
            ((int[]) objArr[0])[0] = i11 ^ (i11 << 5);
            c = 3;
            i = 2;
        } else {
            Object[] objArr8 = new Object[1];
            d(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.summary_collapsed_preference_list).substring(0, 10).length() + 7983, new char[]{10891, 13753, 5349, 30507, 22059, 46736, 37334, 61440, 54094, 13262, 4744, 32235, 23614, 49008, 40858, 65243}, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            d(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(5) + 38040, new char[]{10888, 49024, 142, 38272, 32385, 50065, 21643, 14779, 33409, 6061, 63648, 19902, 54942, 48079, 3267, 37327}, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {1865412607};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) KeyEvent.getDeadChar(0, 0), 1188 - Color.red(0), 33 - View.resolveSize(0, 0), 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, 1211770583, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char cKeyCodeFromString = (char) KeyEvent.keyCodeFromString("");
                    int maxKeyCode = (KeyEvent.getMaxKeyCode() >> 16) + 872;
                    int iResolveSize = View.resolveSize(0, 0) + 35;
                    Object[] objArr12 = new Object[1];
                    c((byte) (-$$d[18]), r14[15], r14[8], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(cKeyCodeFromString, maxKeyCode, iResolveSize, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (KeyEvent.getMaxKeyCode() >> 16), (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 1089, (ViewConfiguration.getWindowTouchSlop() >> 8) + 52), Boolean.TYPE});
                }
                Object[] objArr13 = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char cLastIndexOf = (char) (TextUtils.lastIndexOf("", '0', 0) + 1);
                    int i12 = 873 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1));
                    int i13 = (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 34;
                    byte[] bArr3 = $$d;
                    byte b5 = (byte) (-bArr3[18]);
                    byte b6 = bArr3[15];
                    byte b7 = bArr3[8];
                    Object[] objArr14 = new Object[1];
                    c(b5, b6, b7, objArr14);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(cLastIndexOf, i12, i13, 1224434860, false, (String) objArr14[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr13);
                try {
                    Object[] objArr15 = new Object[1];
                    d(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 55506, new char[]{10880, 62074, 39791, 41036, 18778, 5697, 16187, 50300, 60710, 35343, 21341, 30773, 484, 12003, 63475, 40159, 42460, 17127, 27575, 12449, 55718, 59027}, objArr15);
                    Class<?> cls3 = Class.forName((String) objArr15[0]);
                    Object[] objArr16 = new Object[1];
                    d(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_time_picker_minute_suffix).substring(0, 10).length() + 34861, new char[]{10884, 41658, 15086, 45620, 2638, 33687, 7119, 37682, 27452, 58223, 30891, 61640, 18460, 49223, 22918}, objArr16);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr16[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char cIndexOf2 = (char) TextUtils.indexOf("", "", 0);
                        int iBlue = 872 - Color.blue(0);
                        int scrollDefaultDelay = 35 - (ViewConfiguration.getScrollDefaultDelay() >> 16);
                        byte b8 = $$d[15];
                        Object[] objArr17 = new Object[1];
                        c(b8, r9[22], b8, objArr17);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf2, iBlue, scrollDefaultDelay, -1719256914, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char gidForName = (char) (Process.getGidForName("") + 1);
                        int i14 = (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 871;
                        int i15 = 36 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1));
                        byte[] bArr4 = $$d;
                        Object[] objArr18 = new Object[1];
                        c((byte) (-bArr4[23]), (byte) (-bArr4[34]), (byte) (-bArr4[18]), objArr18);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(gidForName, i14, i15, 573025130, false, (String) objArr18[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
                    int i16 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 87;
                    ArtificialStackFrames = i16 % 128;
                    i = 2;
                    int i17 = i16 % 2;
                    objArr = objArr13;
                    c = 3;
                } catch (Exception unused) {
                    throw new RuntimeException();
                }
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
        int i18 = ((int[]) objArr[c])[0];
        int i19 = ((int[]) objArr[i])[0];
        if (i19 != i18) {
            ArrayList arrayList = new ArrayList();
            String[] strArr2 = (String[]) objArr[1];
            if (strArr2 != null) {
                int i20 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 1;
                ArtificialStackFrames = i20 % 128;
                int i21 = i20 % 2;
                for (String str : strArr2) {
                    arrayList.add(str);
                }
            }
            throw new RuntimeException(String.valueOf(i19));
        }
        int i22 = ArtificialStackFrames + 103;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i22 % 128;
        int i23 = i22 % i;
        Object[] objArr19 = new Object[4];
        objArr19[0] = new int[1];
        objArr19[i] = new int[]{i};
        objArr19[3] = new int[]{i};
        int i24 = ((int[]) objArr[0])[0];
        int i25 = ((int[]) objArr[i])[0];
        int i26 = ((int[]) objArr[3])[0];
        objArr19[1] = (String[]) objArr[1];
        int i27 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getDisplayMetrics().heightPixels;
        int i28 = ~i27;
        int i29 = i24 + (-1969765488) + (((~((-748644216) | i28)) | (~((-406946318) | i28))) * (-867)) + (((~((-748644216) | i27)) | 134283781 | (~((-406946318) | i27))) * (-1734)) + (((~(i27 | (-272662537))) | (~(i28 | (-134283782))) | (~((-614360435) | i27))) * 867);
        int i30 = (i29 << 13) ^ i29;
        int i31 = i30 ^ (i30 >>> 17);
        ((int[]) objArr19[0])[0] = i31 ^ (i31 << 5);
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        ((Number) objArr[1]).doubleValue();
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 71;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 29 / 0;
        }
        return null;
    }

    static void ToggleMessage() {
        WakelockPlusApiCodec = -3056602266560217895L;
    }

    @Override // br.com.xp.base.ExpandableToolbar, br.com.xp.base.BaseActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onPause() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 103;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        if (i3 == 0) {
            int i4 = 7 / 0;
        }
        int i5 = ArtificialStackFrames + 55;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
        int i6 = i5 % 2;
    }

    @Override // br.com.xp.base.ExpandableToolbar, br.com.xp.base.BaseActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onResume() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 29;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        super.onResume();
        if (i3 != 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 23;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    @Override // br.com.xp.base.ExpandableToolbar, br.com.xp.base.BaseActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStart() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 85;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 91;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 63 / 0;
        }
    }

    @Override // br.com.xp.productoperations.redemption.domain.RedemptionFlowContract.IView
    public final void ColorUtilsCompanion(String p0) {
        IsEnabledMessageCompanion(-487876228, StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), 487876233, StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), new Object[]{this, p0}, g.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion());
    }

    public final void setPresenter(RedemptionFlowContract.IPresenter iPresenter) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 59;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(iPresenter, "");
        this.presenter = iPresenter;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 39;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setNavigator(RedemptionFlowNavigation redemptionFlowNavigation) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 43;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(redemptionFlowNavigation, "");
        this.navigator = redemptionFlowNavigation;
        int i4 = ArtificialStackFrames + 59;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 11 / 0;
        }
    }

    public final void setGeniusSdk(XpRiskGeniusSdk xpRiskGeniusSdk) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 31;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(xpRiskGeniusSdk, "");
        this.geniusSdk = xpRiskGeniusSdk;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 107;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setBankAnalytics(IBankSelectorAnalytics iBankSelectorAnalytics) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 39;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(iBankSelectorAnalytics, "");
        this.bankAnalytics = iBankSelectorAnalytics;
        int i4 = ArtificialStackFrames + 67;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setAnalytics(RedemptionFlowAnalytics redemptionFlowAnalytics) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 65;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(redemptionFlowAnalytics, "");
        this.analytics = redemptionFlowAnalytics;
        int i4 = ArtificialStackFrames + 39;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xp.productoperations.flow.valueSelector.presentation.ValuePickerCallback, br.com.xp.productoperations.flow.quantitySelector.presentation.QuantitySelectorCallback
    public final void ColorUtilsCompanion(boolean p0, double p1, ValuePickerListener p2) {
        Object[] objArr = {this, Boolean.valueOf(p0), Double.valueOf(p1), p2};
        IsEnabledMessageCompanion(-622770528, g.IsEnabledMessageCompanion(), 622770534, StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), objArr, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.abc_menu_delete_shortcut_label).substring(0, 6).length() + 1383957924, StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion());
    }

    @Override // br.com.xp.productoperations.flow.dateSelector.presentation.DatePickerCallback
    public final void IsEnabledMessage(String p0, boolean p1) {
        IsEnabledMessageCompanion(-368845638, StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), 368845641, g.IsEnabledMessageCompanion(), new Object[]{this, p0, Boolean.valueOf(p1)}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_date_picker_navigate_to_year_description).substring(0, 3).length() - 569460153, StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion());
    }

    @Override // br.com.xp.productoperations.flow.base.AmountToSimulateRisk
    public final void ColorUtils(double p0) {
        IsEnabledMessageCompanion(-1035939392, StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), 1035939392, g.IsEnabledMessageCompanion(), new Object[]{this, Double.valueOf(p0)}, g.IsEnabledMessageCompanion(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(10) + 1231036237);
    }

    @Override // br.com.xp.productoperations.redemption.domain.RedemptionFlowContract.IView
    public final void ColorUtils(OrderProductValidation p0, double p1, String p2, String p3, double p4) {
        IsEnabledMessageCompanion(1269483933, StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), -1269483931, g.IsEnabledMessageCompanion(), new Object[]{this, p0, Double.valueOf(p1), p2, p3, Double.valueOf(p4)}, g.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion());
    }

    @Override // br.com.xp.productoperations.redemption.domain.RedemptionFlowContract.IView
    public final void IsEnabledMessageCompanion(int p0) {
        IsEnabledMessageCompanion(-573258311, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 461276510, 573258312, g.IsEnabledMessageCompanion(), new Object[]{this, Integer.valueOf(p0)}, g.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion());
    }

    @Override // br.com.xp.productoperations.redemption.domain.RedemptionFlowContract.IView
    public final void ColorUtils(FooterInfo p0, int p1, String p2, String p3) {
        IsEnabledMessageCompanion(-1906849649, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 1342071527, 1906849653, g.IsEnabledMessageCompanion(), new Object[]{this, p0, Integer.valueOf(p1), p2, p3}, g.IsEnabledMessageCompanion(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 134887869);
    }

    static {
        WakelockPlusApiCompanioncodec2 = 0;
        ToggleMessage();
        INSTANCE = new Companion(null);
        int i = WakelockPlusApiCompanionExternalSyntheticLambda0 + 49;
        WakelockPlusApiCompanioncodec2 = i % 128;
        int i2 = i % 2;
    }
}
