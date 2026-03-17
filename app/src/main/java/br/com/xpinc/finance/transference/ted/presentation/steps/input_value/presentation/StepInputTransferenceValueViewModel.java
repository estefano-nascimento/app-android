package br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation;

import br.com.xpinc.finance.appconfig.firebase.overdraft.IOverdraftFeatureToggle;
import br.com.xpinc.finance.appconfig.firebase.transference.new_experience.ISummaryTEDScreenInFlutterFeatureToggle;
import br.com.xpinc.finance.extensions.FinanceCurrencyExtKt;
import br.com.xpinc.finance.extensions.FinanceDateExtKt;
import br.com.xpinc.finance.financecomponents.bottomsheet.changelimitwarning.model.WarningBottomSheetVO;
import br.com.xpinc.finance.navigations.model.deposit.ToDepositHubNavDirection;
import br.com.xpinc.finance.navigations.model.feedback.ToFeedbackNavDirection;
import br.com.xpinc.finance.navigations.model.feedback.model.FeedbackVO;
import br.com.xpinc.finance.navigations.model.limits.ToListLimitsNavDirection;
import br.com.xpinc.finance.navigations.model.limits.model.LimitProductID;
import br.com.xpinc.finance.transference.commons.model.InputTransferenceValue;
import br.com.xpinc.finance.transference.commons.model.OperationType;
import br.com.xpinc.finance.transference.commons.model.OverdraftData;
import br.com.xpinc.finance.transference.commons.pattern.strategy.model.ValueException;
import br.com.xpinc.finance.transference.service.model.TedUsingAgencyAndAccountFlutter;
import br.com.xpinc.finance.transference.ted.R;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.analytics.IInputTransferenceValueAnalytics;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.interactor.IInputTransferenceValueInteractor;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.model.Calendar;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.model.CheckLimit;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.model.BusinessDayValidationVO;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.model.InputValueVO;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.model.OverdraftDataVO;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.model.StepInputTransferenceValueIntent;
import br.com.xpinc.finance.transference.ui.components.vo.InfoSheetVO;
import br.com.xpinc.financecomponenents.FinanceButtonState;
import br.com.xpinc.financecomponenents.ScreenState;
import br.com.xpinc.financecomponenents.dateoption.model.OperationWindow;
import br.com.xpinc.financecomponenents.patterns.IDateHelper;
import br.com.xpinc.financecomponenents.patterns.RXExtKt;
import br.com.xpinc.financecomponenents.patterns.SchedulerFacade;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.PsExtractor;
import com.appsamurai.storyly.storylypresenter.cart.sheet.d;
import com.google.firebase.crashlytics.internal.metadata.QueueFile;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import io.reactivex.Completable;
import io.reactivex.Single;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.rxkotlin.DisposableKt;
import io.reactivex.rxkotlin.SubscribersKt;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Æ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 s2\u00020\u0001:\u0001sBI\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u0017H\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001a\u0010\u0016J\u000f\u0010\u001b\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001b\u0010\u0016J\u000f\u0010\u001c\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001c\u0010\u0016J\u000f\u0010\u001d\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001d\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u001eH\u0002¢\u0006\u0004\b\u0018\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0014H\u0002¢\u0006\u0004\b \u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020!H\u0002¢\u0006\u0004\b\u0018\u0010\"J\u000f\u0010#\u001a\u00020\u0014H\u0002¢\u0006\u0004\b#\u0010\u0016J\u0017\u0010$\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u001eH\u0002¢\u0006\u0004\b$\u0010\u001fJ\u0017\u0010%\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u001eH\u0002¢\u0006\u0004\b%\u0010\u001fJ\u000f\u0010&\u001a\u00020\u0014H\u0002¢\u0006\u0004\b&\u0010\u0016J\u000f\u0010'\u001a\u00020\u0014H\u0002¢\u0006\u0004\b'\u0010\u0016J\u000f\u0010(\u001a\u00020\u0014H\u0002¢\u0006\u0004\b(\u0010\u0016J\u0017\u0010%\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020)H\u0002¢\u0006\u0004\b%\u0010*J\u0017\u0010,\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020+H\u0002¢\u0006\u0004\b,\u0010-J\u000f\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u0014H\u0002¢\u0006\u0004\b1\u0010\u0016J\u0017\u0010,\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020.H\u0002¢\u0006\u0004\b,\u00102J\u0017\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020.H\u0002¢\u0006\u0004\b\u0018\u00102J\u000f\u00103\u001a\u00020\u0014H\u0002¢\u0006\u0004\b3\u0010\u0016J\u000f\u00104\u001a\u00020\u0014H\u0002¢\u0006\u0004\b4\u0010\u0016J\u0019\u0010\u0018\u001a\u0004\u0018\u0001062\u0006\u0010\u0003\u001a\u000205H\u0002¢\u0006\u0004\b\u0018\u00107R\u0014\u0010:\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010%\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010,\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010$\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0014\u0010\u0018\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u0010A\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010CR\u0014\u0010F\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0014\u0010I\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR!\u0010O\u001a\b\u0012\u0004\u0012\u00020K0J8GX\u0086\u0084\u0002¢\u0006\f\n\u0004\bF\u0010L\u001a\u0004\bM\u0010NR!\u0010Q\u001a\b\u0012\u0004\u0012\u00020P0J8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\bQ\u0010L\u001a\u0004\bG\u0010NR!\u0010T\u001a\b\u0012\u0004\u0012\u00020R0J8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\bI\u0010L\u001a\u0004\bS\u0010NR!\u0010W\u001a\b\u0012\u0004\u0012\u00020U0J8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\bO\u0010L\u001a\u0004\bV\u0010NR!\u0010X\u001a\b\u0012\u0004\u0012\u00020\u00140J8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\bX\u0010L\u001a\u0004\bY\u0010NR!\u0010;\u001a\b\u0012\u0004\u0012\u00020.0J8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\bZ\u0010L\u001a\u0004\b[\u0010NR!\u0010Z\u001a\b\u0012\u0004\u0012\u00020\\0J8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\bW\u0010L\u001a\u0004\b]\u0010NR!\u0010_\u001a\b\u0012\u0004\u0012\u0002050J8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b]\u0010L\u001a\u0004\b^\u0010NR!\u0010a\u001a\b\u0012\u0004\u0012\u00020\u00140J8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\bM\u0010L\u001a\u0004\b`\u0010NR!\u00108\u001a\b\u0012\u0004\u0012\u00020\u00140J8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\ba\u0010L\u001a\u0004\bb\u0010NR!\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00140J8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b_\u0010L\u001a\u0004\b?\u0010NR!\u0010D\u001a\b\u0012\u0004\u0012\u00020c0J8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\bb\u0010L\u001a\u0004\bd\u0010NR!\u0010M\u001a\b\u0012\u0004\u0012\u00020c0J8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b[\u0010L\u001a\u0004\be\u0010NR!\u0010V\u001a\b\u0012\u0004\u0012\u00020c0J8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\bY\u0010L\u001a\u0004\bf\u0010NR!\u0010S\u001a\b\u0012\u0004\u0012\u00020c0J8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\bV\u0010L\u001a\u0004\bg\u0010NR-\u0010G\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020c\u0012\u0004\u0012\u00020+0h0J8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\bS\u0010L\u001a\u0004\bi\u0010NR#\u0010[\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010j0J8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\bT\u0010L\u001a\u0004\bk\u0010NR!\u0010?\u001a\b\u0012\u0004\u0012\u00020l0J8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b:\u0010L\u001a\u0004\b=\u0010NR\u0016\u0010]\u001a\u00020m8\u0006@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b\u0018\u0010nR\u0016\u0010b\u001a\u00020+8\u0006@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b%\u0010oR\"\u0010Y\u001a\u00020)8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b,\u0010p\u001a\u0004\bq\u0010r\"\u0004\b$\u0010*"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/StepInputTransferenceValueViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;", "p0", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/interactor/IInputTransferenceValueInteractor;", "p1", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p2", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/IStepInputTransferenceValueUIModel;", "p3", "Lbr/com/xpinc/financecomponenents/patterns/IDateHelper;", "p4", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/analytics/IInputTransferenceValueAnalytics;", "p5", "Lbr/com/xpinc/finance/appconfig/firebase/overdraft/IOverdraftFeatureToggle;", "p6", "Lbr/com/xpinc/finance/appconfig/firebase/transference/new_experience/ISummaryTEDScreenInFlutterFeatureToggle;", "p7", "<init>", "(Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/interactor/IInputTransferenceValueInteractor;Lbr/com/xpinc/mobile/commons/reporter/IReporter;Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/IStepInputTransferenceValueUIModel;Lbr/com/xpinc/financecomponenents/patterns/IDateHelper;Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/analytics/IInputTransferenceValueAnalytics;Lbr/com/xpinc/finance/appconfig/firebase/overdraft/IOverdraftFeatureToggle;Lbr/com/xpinc/finance/appconfig/firebase/transference/new_experience/ISummaryTEDScreenInFlutterFeatureToggle;)V", "", "onCreate", "()V", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/model/StepInputTransferenceValueIntent;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/model/StepInputTransferenceValueIntent;)V", "INotificationSideChannelStubProxy", "ITrustedWebActivityCallbackStub", "ITrustedWebActivityServiceDefault", "MediaBrowserCompatCustomActionResultReceiver", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/model/CheckLimit;", "(Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/model/CheckLimit;)V", "MediaBrowserCompatConnectionCallbackConnectionCallbackInternal", "", "(D)V", "ITrustedWebActivityServiceStubProxy", "ColorUtilsCompanion", "FlutterError", "AudioAttributesImplApi26Parcelizer", "MediaBrowserCompatConnectionCallbackConnectionCallbackApi21", "MediaBrowserCompatApi21Impl", "Lbr/com/xpinc/finance/transference/commons/model/OperationType;", "(Lbr/com/xpinc/finance/transference/commons/model/OperationType;)V", "", "IsEnabledMessage", "(Z)V", "", "AudioAttributesImplBaseParcelizer", "()Ljava/lang/String;", "MediaBrowserCompat", "(Ljava/lang/String;)V", "ITrustedWebActivityServiceStub", "ITrustedWebActivityCallback", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/model/InputValueVO;", "Lbr/com/xpinc/finance/transference/commons/model/OverdraftData;", "(Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/model/InputValueVO;)Lbr/com/xpinc/finance/transference/commons/model/OverdraftData;", "_CREATION", "Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;", "ColorUtils", "WakelockPlusApiCodec", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/interactor/IInputTransferenceValueInteractor;", "CoroutineDebuggingKt", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "ICustomTabsServiceStub", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/IStepInputTransferenceValueUIModel;", "WakelockPlusApiCompanion", "Lbr/com/xpinc/financecomponenents/patterns/IDateHelper;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/analytics/IInputTransferenceValueAnalytics;", "ICustomTabsCallback", "Lbr/com/xpinc/finance/appconfig/firebase/overdraft/IOverdraftFeatureToggle;", "ToggleMessage", "ICustomTabsService", "Lbr/com/xpinc/finance/appconfig/firebase/transference/new_experience/ISummaryTEDScreenInFlutterFeatureToggle;", "Messages_gKt", "Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "Lbr/com/xpinc/financecomponenents/ScreenState;", "Lkotlin/Lazy;", "ICustomTabsCallbackStubProxy", "()Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "ToggleMessageCompanion", "Lbr/com/xpinc/financecomponenents/FinanceButtonState;", "WakelockPlusApi", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/model/Calendar;", "ICustomTabsServiceDefault", "ArtificialStackFrames", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/model/BusinessDayValidationVO;", "ICustomTabsCallback_Parcel", "WakelockPlusApiCompanionExternalSyntheticLambda0", "WakelockPlusApiCompanionExternalSyntheticLambda1", "ICustomTabsService_Parcel", "WakelockPlusApiCompanioncodec2", "ICustomTabsCallbackStub", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "IEngagementSignalsCallback", "IPostMessageServiceStub", "ICustomTabsCallbackDefault", "IEngagementSignalsCallbackStub", "_BOUNDARY", "IEngagementSignalsCallbackDefault", "Lbr/com/xpinc/finance/financecomponents/bottomsheet/changelimitwarning/model/WarningBottomSheetVO;", "IPostMessageService_Parcel", "IEngagementSignalsCallback_Parcel", "IPostMessageServiceDefault", "IPostMessageService", "Lkotlin/Pair;", "IEngagementSignalsCallbackStubProxy", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/model/OverdraftDataVO;", "ICustomTabsServiceStubProxy", "Lbr/com/xpinc/finance/transference/ui/components/vo/InfoSheetVO;", "Lbr/com/xpinc/finance/transference/commons/model/InputTransferenceValue;", "Lbr/com/xpinc/finance/transference/commons/model/InputTransferenceValue;", "Z", "Lbr/com/xpinc/finance/transference/commons/model/OperationType;", "MediaBrowserCompatCustomActionCallback", "()Lbr/com/xpinc/finance/transference/commons/model/OperationType;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StepInputTransferenceValueViewModel extends BaseViewModel {
    private static final Companion Companion = new Companion(null);
    private static int ICustomTabsServiceStubProxy = 0;
    private static int IEngagementSignalsCallbackStub = 0;
    private static int IEngagementSignalsCallbackStubProxy = 1;
    private static int IPostMessageServiceDefault = 1;

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private final Lazy ICustomTabsCallbackStub;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Lazy ICustomTabsServiceStub;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final IInputTransferenceValueAnalytics WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: CoroutineDebuggingKt, reason: from kotlin metadata */
    private final IReporter IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public boolean IEngagementSignalsCallbackDefault;

    /* JADX INFO: renamed from: ICustomTabsCallback, reason: from kotlin metadata */
    private final IOverdraftFeatureToggle ToggleMessage;

    /* JADX INFO: renamed from: ICustomTabsCallbackDefault, reason: from kotlin metadata */
    private final Lazy CoroutineDebuggingKt;

    /* JADX INFO: renamed from: ICustomTabsCallbackStub, reason: from kotlin metadata */
    private final Lazy ICustomTabsCallbackStubProxy;

    /* JADX INFO: renamed from: ICustomTabsCallbackStubProxy, reason: from kotlin metadata */
    private final Lazy _BOUNDARY;

    /* JADX INFO: renamed from: ICustomTabsCallback_Parcel, reason: from kotlin metadata */
    private final Lazy ICustomTabsServiceDefault;

    /* JADX INFO: renamed from: ICustomTabsService, reason: from kotlin metadata */
    private final ISummaryTEDScreenInFlutterFeatureToggle Messages_gKt;

    /* JADX INFO: renamed from: ICustomTabsServiceDefault, reason: from kotlin metadata */
    private final Lazy ICustomTabsService;

    /* JADX INFO: renamed from: ICustomTabsServiceStub, reason: from kotlin metadata */
    private final IStepInputTransferenceValueUIModel ColorUtilsCompanion;

    /* JADX INFO: renamed from: ICustomTabsService_Parcel, reason: from kotlin metadata */
    private final Lazy ICustomTabsCallback_Parcel;

    /* JADX INFO: renamed from: IEngagementSignalsCallback, reason: from kotlin metadata */
    private final Lazy ICustomTabsCallbackDefault;

    /* JADX INFO: renamed from: IEngagementSignalsCallbackDefault, reason: from kotlin metadata */
    private final Lazy ICustomTabsCallback;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public OperationType ICustomTabsService_Parcel;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public InputTransferenceValue IEngagementSignalsCallback;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final Lazy ArtificialStackFrames;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final Lazy ToggleMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final Lazy WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final Lazy WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private final IInputTransferenceValueInteractor FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final IDateHelper IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private final Lazy WakelockPlusApiCompanioncodec2;
    private final Lazy WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private final Lazy WakelockPlusApiCodec;

    /* JADX INFO: renamed from: _BOUNDARY, reason: from kotlin metadata */
    private final Lazy _CREATION;

    /* JADX INFO: renamed from: _CREATION, reason: from kotlin metadata */
    private final SchedulerFacade ColorUtils;

    public static /* synthetic */ Object IsEnabledMessage(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i5;
        int i8 = ~i3;
        int i9 = (~(i7 | i8)) | (~(i5 | i3)) | (~(i | i3));
        int i10 = ~i;
        int i11 = (~(i10 | i3)) | i5;
        int i12 = (~(i3 | i5 | i)) | (~(i8 | i10));
        int i13 = i5 + i + i4 + ((-373584967) * i6) + ((-1711780345) * i2);
        int i14 = i13 * i13;
        int i15 = (i5 * 1075882953) + 1902575616 + (1075882953 * i) + ((-462509112) * i9) + (925018224 * i11) + (462509112 * i12) + (1538392064 * i4) + ((-375259136) * i6) + ((-1109524480) * i2) + (585564160 * i14);
        int i16 = ((i5 * 235012993) - 778813113) + (i * 235012993) + (i9 * (-632)) + (i11 * 1264) + (i12 * 632) + (i4 * 235013625) + (i6 * 915899377) + (i2 * (-1709701169)) + (i14 * 1974403072);
        switch (i15 + (i16 * i16 * (-848756736))) {
            case 1:
                StepInputTransferenceValueViewModel stepInputTransferenceValueViewModel = (StepInputTransferenceValueViewModel) objArr[0];
                int i17 = 2 % 2;
                Intrinsics.checkNotNullParameter(stepInputTransferenceValueViewModel, "");
                stepInputTransferenceValueViewModel.ICustomTabsService().setValue(new FinanceButtonState.Loading(R.string.ColorUtilsCompanion));
                Unit unit = Unit.INSTANCE;
                int i18 = ICustomTabsServiceStubProxy + 67;
                IEngagementSignalsCallbackStubProxy = i18 % 128;
                int i19 = i18 % 2;
                return unit;
            case 2:
                return IsEnabledMessage(objArr);
            case 3:
                return ColorUtils(objArr);
            case 4:
                return FlutterError(objArr);
            case 5:
                return ColorUtilsCompanion(objArr);
            case 6:
                int i20 = 2 % 2;
                SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
                int i21 = IEngagementSignalsCallbackStubProxy + 97;
                ICustomTabsServiceStubProxy = i21 % 128;
                int i22 = i21 % 2;
                return singleLiveEvent;
            case 7:
                return Messages_gKt(objArr);
            case 8:
                return WakelockPlusApiCompanion(objArr);
            case 9:
                return ToggleMessage(objArr);
            case 10:
                return ToggleMessageCompanion(objArr);
            case 11:
                return WakelockPlusApi(objArr);
            case 12:
                return ArtificialStackFrames(objArr);
            case 13:
                return WakelockPlusApiCompanionExternalSyntheticLambda0(objArr);
            case 14:
                return WakelockPlusApiCodec(objArr);
            case 15:
                return WakelockPlusApiCompanioncodec2(objArr);
            case 16:
                return WakelockPlusApiCompanionExternalSyntheticLambda1(objArr);
            case 17:
                return CoroutineDebuggingKt(objArr);
            case 18:
                return ICustomTabsCallback(objArr);
            case 19:
                return ICustomTabsCallbackDefault(objArr);
            case 20:
                return _BOUNDARY(objArr);
            case 21:
                return _CREATION(objArr);
            case 22:
                return ICustomTabsCallbackStub(objArr);
            default:
                return IsEnabledMessageCompanion(objArr);
        }
    }

    @Inject
    public StepInputTransferenceValueViewModel(SchedulerFacade schedulerFacade, IInputTransferenceValueInteractor iInputTransferenceValueInteractor, IReporter iReporter, IStepInputTransferenceValueUIModel iStepInputTransferenceValueUIModel, IDateHelper iDateHelper, IInputTransferenceValueAnalytics iInputTransferenceValueAnalytics, IOverdraftFeatureToggle iOverdraftFeatureToggle, ISummaryTEDScreenInFlutterFeatureToggle iSummaryTEDScreenInFlutterFeatureToggle) {
        Intrinsics.checkNotNullParameter(schedulerFacade, "");
        Intrinsics.checkNotNullParameter(iInputTransferenceValueInteractor, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        Intrinsics.checkNotNullParameter(iStepInputTransferenceValueUIModel, "");
        Intrinsics.checkNotNullParameter(iDateHelper, "");
        Intrinsics.checkNotNullParameter(iInputTransferenceValueAnalytics, "");
        Intrinsics.checkNotNullParameter(iOverdraftFeatureToggle, "");
        Intrinsics.checkNotNullParameter(iSummaryTEDScreenInFlutterFeatureToggle, "");
        this.ColorUtils = schedulerFacade;
        this.FlutterError = iInputTransferenceValueInteractor;
        this.IsEnabledMessage = iReporter;
        this.ColorUtilsCompanion = iStepInputTransferenceValueUIModel;
        this.IsEnabledMessageCompanion = iDateHelper;
        this.WakelockPlusApiCompanion = iInputTransferenceValueAnalytics;
        this.ToggleMessage = iOverdraftFeatureToggle;
        this.Messages_gKt = iSummaryTEDScreenInFlutterFeatureToggle;
        this.ToggleMessageCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.StepInputTransferenceValueViewModel$$ExternalSyntheticLambda32
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 51;
                FlutterError = i2 % 128;
                if (i2 % 2 == 0) {
                    return StepInputTransferenceValueViewModel.ICustomTabsCallbackDefault();
                }
                StepInputTransferenceValueViewModel.ICustomTabsCallbackDefault();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        this.WakelockPlusApi = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.StepInputTransferenceValueViewModel$$ExternalSyntheticLambda5
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 31;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                SingleLiveEvent singleLiveEventWakelockPlusApi = StepInputTransferenceValueViewModel.WakelockPlusApi();
                int i4 = ColorUtilsCompanion + 65;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    return singleLiveEventWakelockPlusApi;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        this.ArtificialStackFrames = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.StepInputTransferenceValueViewModel$$ExternalSyntheticLambda6
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 115;
                ColorUtilsCompanion = i2 % 128;
                if (i2 % 2 != 0) {
                    StepInputTransferenceValueViewModel.IsEnabledMessage();
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                SingleLiveEvent singleLiveEventIsEnabledMessage = StepInputTransferenceValueViewModel.IsEnabledMessage();
                int i3 = ColorUtilsCompanion + 115;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                return singleLiveEventIsEnabledMessage;
            }
        });
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.StepInputTransferenceValueViewModel$$ExternalSyntheticLambda7
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 39;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                SingleLiveEvent singleLiveEventWakelockPlusApiCompanion = StepInputTransferenceValueViewModel.WakelockPlusApiCompanion();
                int i4 = ColorUtils + 75;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return singleLiveEventWakelockPlusApiCompanion;
            }
        });
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.StepInputTransferenceValueViewModel$$ExternalSyntheticLambda8
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 73;
                FlutterError = i2 % 128;
                if (i2 % 2 != 0) {
                    StepInputTransferenceValueViewModel.FlutterError();
                    throw null;
                }
                SingleLiveEvent singleLiveEventFlutterError = StepInputTransferenceValueViewModel.FlutterError();
                int i3 = FlutterError + 103;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    return singleLiveEventFlutterError;
                }
                throw null;
            }
        });
        this.WakelockPlusApiCodec = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.StepInputTransferenceValueViewModel$$ExternalSyntheticLambda9
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 15;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                SingleLiveEvent singleLiveEventIsEnabledMessageCompanion = StepInputTransferenceValueViewModel.IsEnabledMessageCompanion();
                int i4 = IsEnabledMessage + 55;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return singleLiveEventIsEnabledMessageCompanion;
            }
        });
        this.WakelockPlusApiCompanioncodec2 = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.StepInputTransferenceValueViewModel$$ExternalSyntheticLambda10
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = FlutterError + 69;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                SingleLiveEvent singleLiveEventColorUtils = StepInputTransferenceValueViewModel.ColorUtils();
                int i4 = FlutterError + 69;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 77 / 0;
                }
                return singleLiveEventColorUtils;
            }
        });
        this.ICustomTabsCallbackDefault = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.StepInputTransferenceValueViewModel$$ExternalSyntheticLambda12
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 97;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                Object[] objArr = new Object[0];
                int iColorUtils = d.g.ColorUtils();
                int iColorUtils2 = d.g.ColorUtils();
                int iColorUtils3 = d.g.ColorUtils();
                int iColorUtils4 = d.g.ColorUtils();
                if (i3 == 0) {
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                SingleLiveEvent singleLiveEvent = (SingleLiveEvent) StepInputTransferenceValueViewModel.IsEnabledMessage(objArr, 1127044168, iColorUtils4, iColorUtils, iColorUtils2, -1127044157, iColorUtils3);
                int i4 = ColorUtils + 99;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return singleLiveEvent;
            }
        });
        this._BOUNDARY = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.StepInputTransferenceValueViewModel$$ExternalSyntheticLambda13
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 57;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                SingleLiveEvent singleLiveEvent = (SingleLiveEvent) StepInputTransferenceValueViewModel.IsEnabledMessage(new Object[0], 719394883, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils(), -719394870, d.g.ColorUtils());
                int i4 = ColorUtils + 121;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    return singleLiveEvent;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        this._CREATION = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.StepInputTransferenceValueViewModel$$ExternalSyntheticLambda14
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = FlutterError + 105;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                SingleLiveEvent singleLiveEventICustomTabsCallback = StepInputTransferenceValueViewModel.ICustomTabsCallback();
                int i4 = FlutterError + 115;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    return singleLiveEventICustomTabsCallback;
                }
                throw null;
            }
        });
        this.CoroutineDebuggingKt = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.StepInputTransferenceValueViewModel$$ExternalSyntheticLambda33
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = FlutterError + 119;
                ColorUtilsCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    return StepInputTransferenceValueViewModel._BOUNDARY();
                }
                StepInputTransferenceValueViewModel._BOUNDARY();
                throw null;
            }
        });
        this.ICustomTabsCallback = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.StepInputTransferenceValueViewModel$$ExternalSyntheticLambda34
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 119;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                SingleLiveEvent singleLiveEvent_CREATION = StepInputTransferenceValueViewModel._CREATION();
                int i4 = ColorUtilsCompanion + 59;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return singleLiveEvent_CREATION;
            }
        });
        this.ICustomTabsCallbackStubProxy = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.StepInputTransferenceValueViewModel$$ExternalSyntheticLambda35
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                SingleLiveEvent singleLiveEvent;
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 33;
                ColorUtils = i2 % 128;
                if (i2 % 2 != 0) {
                    singleLiveEvent = (SingleLiveEvent) StepInputTransferenceValueViewModel.IsEnabledMessage(new Object[0], 447038165, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils(), -447038165, d.g.ColorUtils());
                    int i3 = 45 / 0;
                } else {
                    singleLiveEvent = (SingleLiveEvent) StepInputTransferenceValueViewModel.IsEnabledMessage(new Object[0], 447038165, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils(), -447038165, d.g.ColorUtils());
                }
                int i4 = ColorUtilsCompanion + 53;
                ColorUtils = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 56 / 0;
                }
                return singleLiveEvent;
            }
        });
        this.ICustomTabsCallback_Parcel = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.StepInputTransferenceValueViewModel$$ExternalSyntheticLambda36
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 49;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                SingleLiveEvent singleLiveEvent = (SingleLiveEvent) StepInputTransferenceValueViewModel.IsEnabledMessage(new Object[0], -302452309, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils(), 302452316, d.g.ColorUtils());
                int i4 = ColorUtils + 121;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return singleLiveEvent;
            }
        });
        this.ICustomTabsServiceDefault = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.StepInputTransferenceValueViewModel$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 21;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                SingleLiveEvent singleLiveEventToggleMessageCompanion = StepInputTransferenceValueViewModel.ToggleMessageCompanion();
                int i4 = ColorUtilsCompanion + 37;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return singleLiveEventToggleMessageCompanion;
            }
        });
        this.ICustomTabsService = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.StepInputTransferenceValueViewModel$$ExternalSyntheticLambda2
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 37;
                ColorUtils = i2 % 128;
                if (i2 % 2 == 0) {
                    return StepInputTransferenceValueViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1();
                }
                StepInputTransferenceValueViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1();
                throw null;
            }
        });
        this.ICustomTabsCallbackStub = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.StepInputTransferenceValueViewModel$$ExternalSyntheticLambda3
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 25;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                SingleLiveEvent singleLiveEventMessages_gKt = StepInputTransferenceValueViewModel.Messages_gKt();
                int i4 = ColorUtils + 1;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 == 0) {
                    return singleLiveEventMessages_gKt;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        this.ICustomTabsServiceStub = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.StepInputTransferenceValueViewModel$$ExternalSyntheticLambda4
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 121;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                SingleLiveEvent singleLiveEventWakelockPlusApiCodec = StepInputTransferenceValueViewModel.WakelockPlusApiCodec();
                int i4 = ColorUtils + 123;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    return singleLiveEventWakelockPlusApiCodec;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        this.IEngagementSignalsCallback = new InputTransferenceValue(null, null, false, false, null, null, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, 127, null);
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/StepInputTransferenceValueViewModel$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static final SingleLiveEvent ITrustedWebActivityService() {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = IEngagementSignalsCallbackStubProxy + 49;
        ICustomTabsServiceStubProxy = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 12 / 0;
        }
        return singleLiveEvent;
    }

    public final SingleLiveEvent<ScreenState> ICustomTabsCallbackStubProxy() {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStubProxy + 15;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        if (i2 % 2 != 0) {
            return (SingleLiveEvent) this.ToggleMessageCompanion.getValue();
        }
        throw null;
    }

    private static final SingleLiveEvent ITrustedWebActivityCallback_Parcel() {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = ICustomTabsServiceStubProxy + 119;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 44 / 0;
        }
        return singleLiveEvent;
    }

    public final SingleLiveEvent<FinanceButtonState> ICustomTabsService() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 113;
        ICustomTabsServiceStubProxy = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent<FinanceButtonState> singleLiveEvent = (SingleLiveEvent) this.WakelockPlusApi.getValue();
        int i4 = ICustomTabsServiceStubProxy + 1;
        IEngagementSignalsCallbackStubProxy = i4 % 128;
        if (i4 % 2 != 0) {
            return singleLiveEvent;
        }
        throw null;
    }

    private static final SingleLiveEvent ITrustedWebActivityCallbackStubProxy() {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = IEngagementSignalsCallbackStubProxy + 95;
        ICustomTabsServiceStubProxy = i2 % 128;
        int i3 = i2 % 2;
        return singleLiveEvent;
    }

    public final SingleLiveEvent<Calendar> ICustomTabsServiceDefault() {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStubProxy + 119;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent<Calendar> singleLiveEvent = (SingleLiveEvent) this.ArtificialStackFrames.getValue();
        int i4 = ICustomTabsServiceStubProxy + 23;
        IEngagementSignalsCallbackStubProxy = i4 % 128;
        if (i4 % 2 != 0) {
            return singleLiveEvent;
        }
        throw null;
    }

    private static /* synthetic */ Object ArtificialStackFrames(Object[] objArr) {
        StepInputTransferenceValueViewModel stepInputTransferenceValueViewModel = (StepInputTransferenceValueViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 53;
        ICustomTabsServiceStubProxy = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent singleLiveEvent = (SingleLiveEvent) stepInputTransferenceValueViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0.getValue();
        int i4 = IEngagementSignalsCallbackStubProxy + 21;
        ICustomTabsServiceStubProxy = i4 % 128;
        int i5 = i4 % 2;
        return singleLiveEvent;
    }

    private static final SingleLiveEvent IPostMessageServiceStubProxy() {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = ICustomTabsServiceStubProxy + 39;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        return singleLiveEvent;
    }

    private static final SingleLiveEvent ITrustedWebActivityService_Parcel() {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = ICustomTabsServiceStubProxy + 29;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 4 / 0;
        }
        return singleLiveEvent;
    }

    public final SingleLiveEvent<Unit> ICustomTabsService_Parcel() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 63;
        ICustomTabsServiceStubProxy = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent<Unit> singleLiveEvent = (SingleLiveEvent) this.WakelockPlusApiCompanionExternalSyntheticLambda1.getValue();
        int i4 = IEngagementSignalsCallbackStubProxy + 79;
        ICustomTabsServiceStubProxy = i4 % 128;
        int i5 = i4 % 2;
        return singleLiveEvent;
    }

    private static final SingleLiveEvent INotificationSideChannelDefault() {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = ICustomTabsServiceStubProxy + 1;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        if (i2 % 2 != 0) {
            return singleLiveEvent;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanion(Object[] objArr) {
        StepInputTransferenceValueViewModel stepInputTransferenceValueViewModel = (StepInputTransferenceValueViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 77;
        ICustomTabsServiceStubProxy = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent singleLiveEvent = (SingleLiveEvent) stepInputTransferenceValueViewModel.WakelockPlusApiCodec.getValue();
        int i4 = ICustomTabsServiceStubProxy + 51;
        IEngagementSignalsCallbackStubProxy = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 7 / 0;
        }
        return singleLiveEvent;
    }

    private static final SingleLiveEvent INotificationSideChannel() {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = ICustomTabsServiceStubProxy + 45;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        if (i2 % 2 != 0) {
            return singleLiveEvent;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final SingleLiveEvent<NavDirection> IEngagementSignalsCallback() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 107;
        ICustomTabsServiceStubProxy = i2 % 128;
        if (i2 % 2 == 0) {
            return (SingleLiveEvent) this.WakelockPlusApiCompanioncodec2.getValue();
        }
        throw null;
    }

    private static final SingleLiveEvent MediaBrowserCompatCallbackHandler() {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = IEngagementSignalsCallbackStubProxy + 83;
        ICustomTabsServiceStubProxy = i2 % 128;
        int i3 = i2 % 2;
        return singleLiveEvent;
    }

    public final SingleLiveEvent<InputValueVO> IPostMessageServiceStub() {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStubProxy + 35;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent<InputValueVO> singleLiveEvent = (SingleLiveEvent) this.ICustomTabsCallbackDefault.getValue();
        int i4 = IEngagementSignalsCallbackStubProxy + 29;
        ICustomTabsServiceStubProxy = i4 % 128;
        if (i4 % 2 == 0) {
            return singleLiveEvent;
        }
        throw null;
    }

    private static final SingleLiveEvent INotificationSideChannelStub() {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = IEngagementSignalsCallbackStubProxy + 47;
        ICustomTabsServiceStubProxy = i2 % 128;
        if (i2 % 2 == 0) {
            return singleLiveEvent;
        }
        throw null;
    }

    public final SingleLiveEvent<Unit> IEngagementSignalsCallbackStub() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 121;
        ICustomTabsServiceStubProxy = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent<Unit> singleLiveEvent = (SingleLiveEvent) this._BOUNDARY.getValue();
        int i4 = IEngagementSignalsCallbackStubProxy + 67;
        ICustomTabsServiceStubProxy = i4 % 128;
        int i5 = i4 % 2;
        return singleLiveEvent;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = ICustomTabsServiceStubProxy + 29;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        if (i2 % 2 != 0) {
            return singleLiveEvent;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final SingleLiveEvent<Unit> IEngagementSignalsCallbackDefault() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 33;
        ICustomTabsServiceStubProxy = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent<Unit> singleLiveEvent = (SingleLiveEvent) this._CREATION.getValue();
        int i4 = IEngagementSignalsCallbackStubProxy + 47;
        ICustomTabsServiceStubProxy = i4 % 128;
        int i5 = i4 % 2;
        return singleLiveEvent;
    }

    private static final SingleLiveEvent read() {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = IEngagementSignalsCallbackStubProxy + 25;
        ICustomTabsServiceStubProxy = i2 % 128;
        int i3 = i2 % 2;
        return singleLiveEvent;
    }

    public final SingleLiveEvent<Unit> ICustomTabsServiceStub() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 17;
        ICustomTabsServiceStubProxy = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent<Unit> singleLiveEvent = (SingleLiveEvent) this.CoroutineDebuggingKt.getValue();
        int i4 = IEngagementSignalsCallbackStubProxy + 89;
        ICustomTabsServiceStubProxy = i4 % 128;
        int i5 = i4 % 2;
        return singleLiveEvent;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        StepInputTransferenceValueViewModel stepInputTransferenceValueViewModel = (StepInputTransferenceValueViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStubProxy + 75;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent singleLiveEvent = (SingleLiveEvent) stepInputTransferenceValueViewModel.ICustomTabsCallback.getValue();
        int i4 = ICustomTabsServiceStubProxy + 59;
        IEngagementSignalsCallbackStubProxy = i4 % 128;
        int i5 = i4 % 2;
        return singleLiveEvent;
    }

    private static final SingleLiveEvent MediaBrowserCompatItemCallback() {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = ICustomTabsServiceStubProxy + 105;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        return singleLiveEvent;
    }

    private static final SingleLiveEvent write() {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = IEngagementSignalsCallbackStubProxy + 101;
        ICustomTabsServiceStubProxy = i2 % 128;
        if (i2 % 2 == 0) {
            return singleLiveEvent;
        }
        throw null;
    }

    public final SingleLiveEvent<WarningBottomSheetVO> IEngagementSignalsCallback_Parcel() {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStubProxy + 121;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        if (i2 % 2 != 0) {
            return (SingleLiveEvent) this.ICustomTabsCallbackStubProxy.getValue();
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final SingleLiveEvent AudioAttributesCompatParcelizer() {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = ICustomTabsServiceStubProxy + 11;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        if (i2 % 2 != 0) {
            return singleLiveEvent;
        }
        throw null;
    }

    public final SingleLiveEvent<WarningBottomSheetVO> IPostMessageServiceDefault() {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStubProxy + 87;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent<WarningBottomSheetVO> singleLiveEvent = (SingleLiveEvent) this.ICustomTabsCallback_Parcel.getValue();
        int i4 = ICustomTabsServiceStubProxy + 95;
        IEngagementSignalsCallbackStubProxy = i4 % 128;
        if (i4 % 2 != 0) {
            return singleLiveEvent;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object _CREATION(Object[] objArr) {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = ICustomTabsServiceStubProxy + 125;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        return singleLiveEvent;
    }

    public final SingleLiveEvent<WarningBottomSheetVO> IPostMessageService() {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStubProxy + 49;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        SingleLiveEvent<WarningBottomSheetVO> singleLiveEvent = (SingleLiveEvent) this.ICustomTabsServiceDefault.getValue();
        int i3 = ICustomTabsServiceStubProxy + 5;
        IEngagementSignalsCallbackStubProxy = i3 % 128;
        if (i3 % 2 != 0) {
            return singleLiveEvent;
        }
        throw null;
    }

    private static final SingleLiveEvent AudioAttributesImplApi21Parcelizer() {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = ICustomTabsServiceStubProxy + 97;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        if (i2 % 2 != 0) {
            return singleLiveEvent;
        }
        throw null;
    }

    public final SingleLiveEvent<Pair<WarningBottomSheetVO, Boolean>> IEngagementSignalsCallbackStubProxy() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 113;
        ICustomTabsServiceStubProxy = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent<Pair<WarningBottomSheetVO, Boolean>> singleLiveEvent = (SingleLiveEvent) this.ICustomTabsService.getValue();
        int i4 = IEngagementSignalsCallbackStubProxy + 29;
        ICustomTabsServiceStubProxy = i4 % 128;
        int i5 = i4 % 2;
        return singleLiveEvent;
    }

    public final SingleLiveEvent<OverdraftDataVO> ICustomTabsServiceStubProxy() {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStubProxy + 103;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent<OverdraftDataVO> singleLiveEvent = (SingleLiveEvent) this.ICustomTabsCallbackStub.getValue();
        int i4 = ICustomTabsServiceStubProxy + 31;
        IEngagementSignalsCallbackStubProxy = i4 % 128;
        int i5 = i4 % 2;
        return singleLiveEvent;
    }

    private static /* synthetic */ Object ICustomTabsCallback(Object[] objArr) {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = ICustomTabsServiceStubProxy + 43;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        if (i2 % 2 != 0) {
            return singleLiveEvent;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final SingleLiveEvent<InfoSheetVO> CoroutineDebuggingKt() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 101;
        ICustomTabsServiceStubProxy = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        SingleLiveEvent<InfoSheetVO> singleLiveEvent = (SingleLiveEvent) this.ICustomTabsServiceStub.getValue();
        int i3 = IEngagementSignalsCallbackStubProxy + 21;
        ICustomTabsServiceStubProxy = i3 % 128;
        if (i3 % 2 == 0) {
            return singleLiveEvent;
        }
        throw null;
    }

    private OperationType MediaBrowserCompatCustomActionCallback() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 33;
        ICustomTabsServiceStubProxy = i2 % 128;
        int i3 = i2 % 2;
        OperationType operationType = this.ICustomTabsService_Parcel;
        if (operationType != null) {
            return operationType;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        int i4 = ICustomTabsServiceStubProxy + 93;
        IEngagementSignalsCallbackStubProxy = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 60 / 0;
        }
        return null;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onCreate() {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStubProxy + 35;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate();
        this.WakelockPlusApiCompanion.WakelockPlusApi();
        ITrustedWebActivityCallback();
        int i4 = ICustomTabsServiceStubProxy + 1;
        IEngagementSignalsCallbackStubProxy = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        StepInputTransferenceValueViewModel stepInputTransferenceValueViewModel = (StepInputTransferenceValueViewModel) objArr[0];
        StepInputTransferenceValueIntent stepInputTransferenceValueIntent = (StepInputTransferenceValueIntent) objArr[1];
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStubProxy + 43;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stepInputTransferenceValueIntent, "");
        Object obj = null;
        if (!(!(stepInputTransferenceValueIntent instanceof StepInputTransferenceValueIntent.DateToggleChecked))) {
            IsEnabledMessage(new Object[]{stepInputTransferenceValueViewModel, Boolean.valueOf(((StepInputTransferenceValueIntent.DateToggleChecked) stepInputTransferenceValueIntent).isEnabled())}, -1544233620, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils(), 1544233636, d.g.ColorUtils());
            return null;
        }
        if (!(!(stepInputTransferenceValueIntent instanceof StepInputTransferenceValueIntent.GoToSummary))) {
            stepInputTransferenceValueViewModel.WakelockPlusApiCompanion.ColorUtils();
            IsEnabledMessage(new Object[]{stepInputTransferenceValueViewModel}, -727000236, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils(), 727000246, d.g.ColorUtils());
            stepInputTransferenceValueViewModel.ITrustedWebActivityCallbackStub();
            return null;
        }
        if (stepInputTransferenceValueIntent instanceof StepInputTransferenceValueIntent.RetryClicked) {
            int i4 = IEngagementSignalsCallbackStubProxy + 77;
            ICustomTabsServiceStubProxy = i4 % 128;
            if (i4 % 2 == 0) {
                stepInputTransferenceValueViewModel.ITrustedWebActivityCallback();
                return null;
            }
            stepInputTransferenceValueViewModel.ITrustedWebActivityCallback();
            obj.hashCode();
            throw null;
        }
        if (stepInputTransferenceValueIntent instanceof StepInputTransferenceValueIntent.OpenDatePicker) {
            stepInputTransferenceValueViewModel.ITrustedWebActivityServiceStub();
            return null;
        }
        if (stepInputTransferenceValueIntent instanceof StepInputTransferenceValueIntent.DateSelected) {
            Date date = ((StepInputTransferenceValueIntent.DateSelected) stepInputTransferenceValueIntent).getDate();
            TimeZone timeZone = TimeZone.getTimeZone("GMT");
            Intrinsics.checkNotNullExpressionValue(timeZone, "");
            stepInputTransferenceValueViewModel.IsEnabledMessage(FinanceDateExtKt.ColorUtilsCompanion(date, null, "yyyy-MM-dd", timeZone, 1));
            return null;
        }
        if (stepInputTransferenceValueIntent instanceof StepInputTransferenceValueIntent.DuplicityBottomSheet.CancelClicked) {
            stepInputTransferenceValueViewModel.WakelockPlusApiCompanion.ToggleMessageCompanion();
            return null;
        }
        if (stepInputTransferenceValueIntent instanceof StepInputTransferenceValueIntent.DuplicityBottomSheet.ContinueAnywayClicked) {
            stepInputTransferenceValueViewModel.WakelockPlusApiCompanion.ToggleMessage();
            stepInputTransferenceValueViewModel.INotificationSideChannelStubProxy();
            return null;
        }
        if (stepInputTransferenceValueIntent instanceof StepInputTransferenceValueIntent.ChangeLimitClicked) {
            stepInputTransferenceValueViewModel.WakelockPlusApiCompanion.IsEnabledMessage();
            stepInputTransferenceValueViewModel.IEngagementSignalsCallback().setValue(new ToListLimitsNavDirection(LimitProductID.TRANSFERENCE));
            return null;
        }
        if (stepInputTransferenceValueIntent instanceof StepInputTransferenceValueIntent.CheckLimitClicked) {
            stepInputTransferenceValueViewModel.WakelockPlusApiCompanion.FlutterError();
            stepInputTransferenceValueViewModel.IEngagementSignalsCallback().setValue(new ToListLimitsNavDirection(LimitProductID.TRANSFERENCE));
            return null;
        }
        if (stepInputTransferenceValueIntent instanceof StepInputTransferenceValueIntent.ValueChanged) {
            stepInputTransferenceValueViewModel.IEngagementSignalsCallback = InputTransferenceValue.copy$default(stepInputTransferenceValueViewModel.IEngagementSignalsCallback, Double.valueOf(((StepInputTransferenceValueIntent.ValueChanged) stepInputTransferenceValueIntent).getTypedValue()), null, false, false, null, null, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, 126, null);
            IsEnabledMessage(new Object[]{stepInputTransferenceValueViewModel}, 546583363, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils(), -546583349, d.g.ColorUtils());
            return null;
        }
        if (stepInputTransferenceValueIntent instanceof StepInputTransferenceValueIntent.LimitsBottomSheet.AdjustValueClicked) {
            stepInputTransferenceValueViewModel.WakelockPlusApiCompanion.IsEnabledMessageCompanion();
            return null;
        }
        if (stepInputTransferenceValueIntent instanceof StepInputTransferenceValueIntent.LimitsBottomSheet.ChangeDateClicked) {
            stepInputTransferenceValueViewModel.WakelockPlusApiCompanion.ColorUtilsCompanion();
            return null;
        }
        if (stepInputTransferenceValueIntent instanceof StepInputTransferenceValueIntent.LimitsBottomSheet.RaiseValueLaterClicked) {
            stepInputTransferenceValueViewModel.WakelockPlusApiCompanion.Messages_gKt();
            stepInputTransferenceValueViewModel.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21();
            return null;
        }
        if (!(!(stepInputTransferenceValueIntent instanceof StepInputTransferenceValueIntent.OverdraftBottomSheet.ContinueClicked))) {
            stepInputTransferenceValueViewModel.INotificationSideChannelStubProxy();
            return null;
        }
        if (!(stepInputTransferenceValueIntent instanceof StepInputTransferenceValueIntent.OverdraftBottomSheet.DepositClicked)) {
            throw new NoWhenBranchMatchedException();
        }
        stepInputTransferenceValueViewModel.IEngagementSignalsCallback().setValue(ToDepositHubNavDirection.INSTANCE);
        return null;
    }

    private static /* synthetic */ Object ICustomTabsCallbackDefault(Object[] objArr) {
        StepInputTransferenceValueViewModel stepInputTransferenceValueViewModel = (StepInputTransferenceValueViewModel) objArr[0];
        TedUsingAgencyAndAccountFlutter tedUsingAgencyAndAccountFlutter = (TedUsingAgencyAndAccountFlutter) objArr[1];
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStubProxy + 39;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stepInputTransferenceValueViewModel, "");
        Intrinsics.checkNotNullParameter(tedUsingAgencyAndAccountFlutter, "");
        ((SingleLiveEvent) IsEnabledMessage(new Object[]{stepInputTransferenceValueViewModel}, -615851474, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils(), 615851482, d.g.ColorUtils())).setValue(tedUsingAgencyAndAccountFlutter.toJson());
        Unit unit = Unit.INSTANCE;
        int i4 = ICustomTabsServiceStubProxy + 87;
        IEngagementSignalsCallbackStubProxy = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void INotificationSideChannelStubProxy() {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStubProxy + 25;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        if (!this.Messages_gKt.IsEnabledMessage()) {
            ICustomTabsService_Parcel().setValue(Unit.INSTANCE);
            return;
        }
        DisposableKt.addTo(SubscribersKt.subscribeBy(RXExtKt.FlutterError(this.FlutterError.ColorUtilsCompanion(), this.ColorUtils), new StepInputTransferenceValueViewModel$resolveTEDSummary$1(this.IsEnabledMessage), new Function1() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.StepInputTransferenceValueViewModel$$ExternalSyntheticLambda20
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i4 = 2 % 2;
                int i5 = IsEnabledMessageCompanion + 101;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                Unit unitIsEnabledMessageCompanion = StepInputTransferenceValueViewModel.IsEnabledMessageCompanion(this.IsEnabledMessage, (TedUsingAgencyAndAccountFlutter) obj);
                int i7 = IsEnabledMessageCompanion + 11;
                FlutterError = i7 % 128;
                int i8 = i7 % 2;
                return unitIsEnabledMessageCompanion;
            }
        }), getCompositeDisposable());
        int i4 = IEngagementSignalsCallbackStubProxy + 71;
        ICustomTabsServiceStubProxy = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 44 / 0;
        }
    }

    private final void ITrustedWebActivityCallbackStub() {
        int i = 2 % 2;
        if (MediaBrowserCompatCustomActionCallback() instanceof OperationType.RequestWithOverdraft) {
            if (this.IEngagementSignalsCallbackDefault) {
                IsEnabledMessageCompanion(this.IEngagementSignalsCallback.getConsumedValue());
                return;
            }
            ITrustedWebActivityServiceStubProxy();
            int i2 = ICustomTabsServiceStubProxy + 83;
            IEngagementSignalsCallbackStubProxy = i2 % 128;
            int i3 = i2 % 2;
        }
        int i4 = IEngagementSignalsCallbackStubProxy + 115;
        ICustomTabsServiceStubProxy = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 81 / 0;
        }
    }

    private static /* synthetic */ Object ToggleMessageCompanion(Object[] objArr) {
        StepInputTransferenceValueViewModel stepInputTransferenceValueViewModel = (StepInputTransferenceValueViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStubProxy + 113;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        String schedulingDate = stepInputTransferenceValueViewModel.IEngagementSignalsCallback.getSchedulingDate();
        if (schedulingDate != null) {
            int i4 = ICustomTabsServiceStubProxy + 69;
            IEngagementSignalsCallbackStubProxy = i4 % 128;
            if (i4 % 2 == 0) {
                StringsKt.isBlank(schedulingDate);
                throw null;
            }
            if (!StringsKt.isBlank(schedulingDate)) {
                stepInputTransferenceValueViewModel.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal();
                int i5 = ICustomTabsServiceStubProxy + 19;
                IEngagementSignalsCallbackStubProxy = i5 % 128;
                if (i5 % 2 != 0) {
                    return null;
                }
                throw null;
            }
        }
        stepInputTransferenceValueViewModel.MediaBrowserCompatCustomActionResultReceiver();
        return null;
    }

    private static final Unit ColorUtilsCompanion(StepInputTransferenceValueViewModel stepInputTransferenceValueViewModel, CheckLimit checkLimit) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStubProxy + 79;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stepInputTransferenceValueViewModel, "");
        Intrinsics.checkNotNullParameter(checkLimit, "");
        stepInputTransferenceValueViewModel.IsEnabledMessageCompanion(checkLimit);
        Unit unit = Unit.INSTANCE;
        int i4 = IEngagementSignalsCallbackStubProxy + 65;
        ICustomTabsServiceStubProxy = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final Unit WakelockPlusApi(StepInputTransferenceValueViewModel stepInputTransferenceValueViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStubProxy + 67;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stepInputTransferenceValueViewModel, "");
            Intrinsics.checkNotNullParameter(th, "");
            stepInputTransferenceValueViewModel.IsEnabledMessage.FlutterError(th);
            stepInputTransferenceValueViewModel.AudioAttributesImplApi26Parcelizer();
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(stepInputTransferenceValueViewModel, "");
        Intrinsics.checkNotNullParameter(th, "");
        stepInputTransferenceValueViewModel.IsEnabledMessage.FlutterError(th);
        stepInputTransferenceValueViewModel.AudioAttributesImplApi26Parcelizer();
        int i3 = 49 / 0;
        return Unit.INSTANCE;
    }

    private final void MediaBrowserCompatCustomActionResultReceiver() {
        int i = 2 % 2;
        DisposableKt.addTo(SubscribersKt.subscribeBy(RXExtKt.FlutterError(this.FlutterError.ColorUtilsCompanion(this.IEngagementSignalsCallback.getAmount()), this.ColorUtils), (Function1<? super Throwable, Unit>) new Function1() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.StepInputTransferenceValueViewModel$$ExternalSyntheticLambda21
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 91;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtilsCompanion = StepInputTransferenceValueViewModel.ColorUtilsCompanion(this.IsEnabledMessage, (Throwable) obj);
                int i5 = IsEnabledMessageCompanion + 55;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtilsCompanion;
            }
        }, new Function1() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.StepInputTransferenceValueViewModel$$ExternalSyntheticLambda23
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 59;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitFlutterError = StepInputTransferenceValueViewModel.FlutterError(this.IsEnabledMessage, (CheckLimit) obj);
                int i5 = FlutterError + 95;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitFlutterError;
            }
        }), getCompositeDisposable());
        int i2 = ICustomTabsServiceStubProxy + 87;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
    }

    private final void IsEnabledMessageCompanion(CheckLimit p0) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStubProxy + 31;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        if (p0.getHasLimit()) {
            MediaBrowserCompatConnectionCallbackConnectionCallbackApi21();
            int i4 = ICustomTabsServiceStubProxy + 43;
            IEngagementSignalsCallbackStubProxy = i4 % 128;
            int i5 = i4 % 2;
            return;
        }
        IEngagementSignalsCallback_Parcel().setValue(this.ColorUtilsCompanion.IsEnabledMessageCompanion(p0.getTitle(), p0.getDescription()));
        int i6 = ICustomTabsServiceStubProxy + 79;
        IEngagementSignalsCallbackStubProxy = i6 % 128;
        int i7 = i6 % 2;
    }

    private static final Unit IsEnabledMessageCompanion(StepInputTransferenceValueViewModel stepInputTransferenceValueViewModel, CheckLimit checkLimit) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStubProxy + 17;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(stepInputTransferenceValueViewModel, "");
            Intrinsics.checkNotNullParameter(checkLimit, "");
            stepInputTransferenceValueViewModel.ColorUtilsCompanion(checkLimit);
            Unit unit = Unit.INSTANCE;
            throw null;
        }
        Intrinsics.checkNotNullParameter(stepInputTransferenceValueViewModel, "");
        Intrinsics.checkNotNullParameter(checkLimit, "");
        stepInputTransferenceValueViewModel.ColorUtilsCompanion(checkLimit);
        Unit unit2 = Unit.INSTANCE;
        int i3 = ICustomTabsServiceStubProxy + 27;
        IEngagementSignalsCallbackStubProxy = i3 % 128;
        if (i3 % 2 != 0) {
            return unit2;
        }
        throw null;
    }

    private static final Unit ToggleMessageCompanion(StepInputTransferenceValueViewModel stepInputTransferenceValueViewModel, Throwable th) {
        Unit unit;
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStubProxy + 57;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(stepInputTransferenceValueViewModel, "");
            Intrinsics.checkNotNullParameter(th, "");
            stepInputTransferenceValueViewModel.IsEnabledMessage.FlutterError(th);
            stepInputTransferenceValueViewModel.AudioAttributesImplApi26Parcelizer();
            unit = Unit.INSTANCE;
            int i3 = 46 / 0;
        } else {
            Intrinsics.checkNotNullParameter(stepInputTransferenceValueViewModel, "");
            Intrinsics.checkNotNullParameter(th, "");
            stepInputTransferenceValueViewModel.IsEnabledMessage.FlutterError(th);
            stepInputTransferenceValueViewModel.AudioAttributesImplApi26Parcelizer();
            unit = Unit.INSTANCE;
        }
        int i4 = ICustomTabsServiceStubProxy + 11;
        IEngagementSignalsCallbackStubProxy = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private final void MediaBrowserCompatConnectionCallbackConnectionCallbackInternal() {
        int i = 2 % 2;
        DisposableKt.addTo(SubscribersKt.subscribeBy(RXExtKt.FlutterError(this.FlutterError.ColorUtils(this.IEngagementSignalsCallback.getAmount(), this.IEngagementSignalsCallback.getSchedulingDate()), this.ColorUtils), (Function1<? super Throwable, Unit>) new Function1() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.StepInputTransferenceValueViewModel$$ExternalSyntheticLambda30
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 95;
                IsEnabledMessageCompanion = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 != 0) {
                    StepInputTransferenceValueViewModel.FlutterError(this.ColorUtilsCompanion, (Throwable) obj);
                    obj2.hashCode();
                    throw null;
                }
                Unit unitFlutterError = StepInputTransferenceValueViewModel.FlutterError(this.ColorUtilsCompanion, (Throwable) obj);
                int i4 = IsEnabledMessage + 7;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    return unitFlutterError;
                }
                throw null;
            }
        }, new Function1() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.StepInputTransferenceValueViewModel$$ExternalSyntheticLambda31
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 33;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    return (Unit) StepInputTransferenceValueViewModel.IsEnabledMessage(new Object[]{this.IsEnabledMessageCompanion, (CheckLimit) obj}, -1911047089, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils(), 1911047092, d.g.ColorUtils());
                }
                int i4 = 29 / 0;
                return (Unit) StepInputTransferenceValueViewModel.IsEnabledMessage(new Object[]{this.IsEnabledMessageCompanion, (CheckLimit) obj}, -1911047089, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils(), 1911047092, d.g.ColorUtils());
            }
        }), getCompositeDisposable());
        int i2 = IEngagementSignalsCallbackStubProxy + 101;
        ICustomTabsServiceStubProxy = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    private final void IsEnabledMessageCompanion(double p0) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 67;
        ICustomTabsServiceStubProxy = i2 % 128;
        int i3 = i2 % 2;
        IEngagementSignalsCallbackStubProxy().setValue(TuplesKt.to(this.ColorUtilsCompanion.ColorUtils(FinanceCurrencyExtKt.IsEnabledMessage(p0, null, null, 3)), Boolean.TRUE));
        int i4 = ICustomTabsServiceStubProxy + 47;
        IEngagementSignalsCallbackStubProxy = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private final void ITrustedWebActivityServiceStubProxy() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 79;
        ICustomTabsServiceStubProxy = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent<Pair<WarningBottomSheetVO, Boolean>> singleLiveEventIEngagementSignalsCallbackStubProxy = IEngagementSignalsCallbackStubProxy();
        if (i3 == 0) {
            singleLiveEventIEngagementSignalsCallbackStubProxy.setValue(TuplesKt.to(this.ColorUtilsCompanion.ColorUtilsCompanion(), Boolean.FALSE));
            return;
        }
        singleLiveEventIEngagementSignalsCallbackStubProxy.setValue(TuplesKt.to(this.ColorUtilsCompanion.ColorUtilsCompanion(), Boolean.FALSE));
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void ColorUtilsCompanion(CheckLimit p0) {
        int i = 2 % 2;
        if (!(!p0.getHasLimit())) {
            int i2 = IEngagementSignalsCallbackStubProxy + 59;
            ICustomTabsServiceStubProxy = i2 % 128;
            int i3 = i2 % 2;
            MediaBrowserCompatConnectionCallbackConnectionCallbackApi21();
            int i4 = IEngagementSignalsCallbackStubProxy + 83;
            ICustomTabsServiceStubProxy = i4 % 128;
            int i5 = i4 % 2;
            return;
        }
        IsEnabledMessage(new Object[]{this, p0}, 354993182, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils(), -354993165, d.g.ColorUtils());
    }

    private static /* synthetic */ Object CoroutineDebuggingKt(Object[] objArr) {
        StepInputTransferenceValueViewModel stepInputTransferenceValueViewModel = (StepInputTransferenceValueViewModel) objArr[0];
        CheckLimit checkLimit = (CheckLimit) objArr[1];
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 67;
        ICustomTabsServiceStubProxy = i2 % 128;
        int i3 = i2 % 2;
        if (!checkLimit.isTransferForTomorrow()) {
            stepInputTransferenceValueViewModel.IPostMessageService().setValue(stepInputTransferenceValueViewModel.ColorUtilsCompanion.FlutterError(checkLimit.getTitle(), checkLimit.getDescription()));
            return null;
        }
        int i4 = IEngagementSignalsCallbackStubProxy + 39;
        ICustomTabsServiceStubProxy = i4 % 128;
        if (i4 % 2 == 0) {
            stepInputTransferenceValueViewModel.IPostMessageServiceDefault().setValue(stepInputTransferenceValueViewModel.ColorUtilsCompanion.ColorUtils(checkLimit.getTitle(), checkLimit.getDescription()));
            return null;
        }
        stepInputTransferenceValueViewModel.IPostMessageServiceDefault().setValue(stepInputTransferenceValueViewModel.ColorUtilsCompanion.ColorUtils(checkLimit.getTitle(), checkLimit.getDescription()));
        throw null;
    }

    private final void AudioAttributesImplApi26Parcelizer() {
        int i = 2 % 2;
        IEngagementSignalsCallback().setValue(new ToFeedbackNavDirection(new FeedbackVO.Res(R.string.ToggleMessageCompanion, R.string.FlutterError, R.string.IEngagementSignalsCallbackDefault, R.drawable.ToggleMessage, null, null, null, null, PsExtractor.VIDEO_STREAM_MASK, null)));
        int i2 = IEngagementSignalsCallbackStubProxy + 85;
        ICustomTabsServiceStubProxy = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit WakelockPlusApi(StepInputTransferenceValueViewModel stepInputTransferenceValueViewModel) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStubProxy + 51;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stepInputTransferenceValueViewModel, "");
        ((SingleLiveEvent) IsEnabledMessage(new Object[]{stepInputTransferenceValueViewModel}, 1786189037, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils(), -1786189033, d.g.ColorUtils())).setValue(stepInputTransferenceValueViewModel.ColorUtilsCompanion.FlutterError(stepInputTransferenceValueViewModel.IEngagementSignalsCallback.getSchedulingDate()));
        Unit unit = Unit.INSTANCE;
        int i4 = ICustomTabsServiceStubProxy + 103;
        IEngagementSignalsCallbackStubProxy = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    private static final Unit Messages_gKt(StepInputTransferenceValueViewModel stepInputTransferenceValueViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 55;
        ICustomTabsServiceStubProxy = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stepInputTransferenceValueViewModel, "");
            Intrinsics.checkNotNullParameter(th, "");
            stepInputTransferenceValueViewModel.IsEnabledMessage.FlutterError(th);
            boolean z = stepInputTransferenceValueViewModel.MediaBrowserCompatCustomActionCallback() instanceof OperationType.Request;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(stepInputTransferenceValueViewModel, "");
        Intrinsics.checkNotNullParameter(th, "");
        stepInputTransferenceValueViewModel.IsEnabledMessage.FlutterError(th);
        OperationType operationTypeMediaBrowserCompatCustomActionCallback = stepInputTransferenceValueViewModel.MediaBrowserCompatCustomActionCallback();
        if ((operationTypeMediaBrowserCompatCustomActionCallback instanceof OperationType.Request) || (operationTypeMediaBrowserCompatCustomActionCallback instanceof OperationType.Schedule)) {
            stepInputTransferenceValueViewModel.INotificationSideChannelStubProxy();
            int i3 = IEngagementSignalsCallbackStubProxy + 29;
            ICustomTabsServiceStubProxy = i3 % 128;
            int i4 = i3 % 2;
        }
        return Unit.INSTANCE;
    }

    private final void MediaBrowserCompatConnectionCallbackConnectionCallbackApi21() {
        int i = 2 % 2;
        Object[] objArr = {this.FlutterError.IsEnabledMessage(this.IEngagementSignalsCallback.getAmount(), this.IEngagementSignalsCallback.getSchedulingDate()), this.ColorUtils};
        DisposableKt.addTo(SubscribersKt.subscribeBy(RXExtKt.ColorUtils((Completable) RXExtKt.ColorUtilsCompanion(QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), 1438456690, -1438456681, objArr, QueueFile.ElementInputStream.ColorUtilsCompanion()), ICustomTabsService(), R.string.ColorUtilsCompanion), (Function1<? super Throwable, Unit>) new Function1() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.StepInputTransferenceValueViewModel$$ExternalSyntheticLambda11
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 83;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                StepInputTransferenceValueViewModel stepInputTransferenceValueViewModel = this.IsEnabledMessageCompanion;
                Throwable th = (Throwable) obj;
                if (i4 == 0) {
                    return StepInputTransferenceValueViewModel.IsEnabledMessageCompanion(stepInputTransferenceValueViewModel, th);
                }
                StepInputTransferenceValueViewModel.IsEnabledMessageCompanion(stepInputTransferenceValueViewModel, th);
                throw null;
            }
        }, (Function0<Unit>) new Function0() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.StepInputTransferenceValueViewModel$$ExternalSyntheticLambda22
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 27;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtilsCompanion = StepInputTransferenceValueViewModel.ColorUtilsCompanion(this.IsEnabledMessageCompanion);
                int i5 = FlutterError + 119;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtilsCompanion;
            }
        }), getCompositeDisposable());
        int i2 = IEngagementSignalsCallbackStubProxy + 39;
        ICustomTabsServiceStubProxy = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 24 / 0;
        }
    }

    private static final Unit ColorUtils(StepInputTransferenceValueViewModel stepInputTransferenceValueViewModel, OperationType operationType) {
        int i;
        int i2 = 2 % 2;
        int i3 = ICustomTabsServiceStubProxy + 65;
        IEngagementSignalsCallbackStubProxy = i3 % 128;
        int i4 = i3 % 2;
        Intrinsics.checkNotNullParameter(stepInputTransferenceValueViewModel, "");
        Intrinsics.checkNotNullParameter(operationType, "");
        stepInputTransferenceValueViewModel.IEngagementSignalsCallbackDefault().setValue(Unit.INSTANCE);
        if (!(!(operationType instanceof OperationType.Request))) {
            int i5 = ICustomTabsServiceStubProxy + 71;
            IEngagementSignalsCallbackStubProxy = i5 % 128;
            if (i5 % 2 == 0) {
                stepInputTransferenceValueViewModel.ColorUtilsCompanion(operationType);
                int i6 = 59 / 0;
            } else {
                stepInputTransferenceValueViewModel.ColorUtilsCompanion(operationType);
            }
            i = ICustomTabsServiceStubProxy + 109;
            IEngagementSignalsCallbackStubProxy = i % 128;
        } else {
            if (operationType instanceof OperationType.Schedule) {
                stepInputTransferenceValueViewModel.ColorUtilsCompanion(operationType);
                stepInputTransferenceValueViewModel.IEngagementSignalsCallback = InputTransferenceValue.copy$default(stepInputTransferenceValueViewModel.IEngagementSignalsCallback, null, null, false, false, null, null, ((OperationType.Schedule) operationType).getUsedValue(), 63, null);
                stepInputTransferenceValueViewModel.FlutterError(operationType);
                return Unit.INSTANCE;
            }
            if (!(operationType instanceof OperationType.RequestWithOverdraft)) {
                throw new NoWhenBranchMatchedException();
            }
            int i7 = ICustomTabsServiceStubProxy + 83;
            IEngagementSignalsCallbackStubProxy = i7 % 128;
            int i8 = i7 % 2;
            stepInputTransferenceValueViewModel.ColorUtilsCompanion(operationType);
            OperationType.RequestWithOverdraft requestWithOverdraft = (OperationType.RequestWithOverdraft) operationType;
            stepInputTransferenceValueViewModel.IEngagementSignalsCallbackDefault = requestWithOverdraft.getCanTransfer();
            stepInputTransferenceValueViewModel.IEngagementSignalsCallback = InputTransferenceValue.copy$default(stepInputTransferenceValueViewModel.IEngagementSignalsCallback, null, null, false, false, null, null, requestWithOverdraft.getUsedValue(), 63, null);
            i = IEngagementSignalsCallbackStubProxy + 101;
            ICustomTabsServiceStubProxy = i % 128;
        }
        int i9 = i % 2;
        stepInputTransferenceValueViewModel.FlutterError(operationType);
        return Unit.INSTANCE;
    }

    private static final Unit IsEnabledMessage(StepInputTransferenceValueViewModel stepInputTransferenceValueViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 91;
        ICustomTabsServiceStubProxy = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stepInputTransferenceValueViewModel, "");
        Intrinsics.checkNotNullParameter(th, "");
        stepInputTransferenceValueViewModel.IsEnabledMessage.FlutterError(th);
        if (th instanceof ValueException) {
            int i4 = ICustomTabsServiceStubProxy + 97;
            IEngagementSignalsCallbackStubProxy = i4 % 128;
            if (i4 % 2 == 0) {
                stepInputTransferenceValueViewModel.IEngagementSignalsCallbackStub().setValue(Unit.INSTANCE);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            stepInputTransferenceValueViewModel.IEngagementSignalsCallbackStub().setValue(Unit.INSTANCE);
        } else {
            stepInputTransferenceValueViewModel.IEngagementSignalsCallbackDefault().setValue(Unit.INSTANCE);
            int i5 = IEngagementSignalsCallbackStubProxy + 101;
            ICustomTabsServiceStubProxy = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 4 / 2;
            }
        }
        stepInputTransferenceValueViewModel.ICustomTabsService().setValue(new FinanceButtonState.Disabled(R.string.ColorUtilsCompanion));
        return Unit.INSTANCE;
    }

    private static /* synthetic */ Object WakelockPlusApiCodec(Object[] objArr) {
        final StepInputTransferenceValueViewModel stepInputTransferenceValueViewModel = (StepInputTransferenceValueViewModel) objArr[0];
        int i = 2 % 2;
        DisposableKt.addTo(SubscribersKt.subscribeBy(RXExtKt.FlutterError(stepInputTransferenceValueViewModel.FlutterError.ColorUtils(stepInputTransferenceValueViewModel.IEngagementSignalsCallback), stepInputTransferenceValueViewModel.ColorUtils), (Function1<? super Throwable, Unit>) new Function1() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.StepInputTransferenceValueViewModel$$ExternalSyntheticLambda17
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 71;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtils = StepInputTransferenceValueViewModel.ColorUtils(this.ColorUtils, (Throwable) obj);
                int i5 = FlutterError + 79;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtils;
            }
        }, new Function1() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.StepInputTransferenceValueViewModel$$ExternalSyntheticLambda18
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 17;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                StepInputTransferenceValueViewModel stepInputTransferenceValueViewModel2 = this.ColorUtils;
                OperationType operationType = (OperationType) obj;
                if (i4 != 0) {
                    return StepInputTransferenceValueViewModel.IsEnabledMessage(stepInputTransferenceValueViewModel2, operationType);
                }
                StepInputTransferenceValueViewModel.IsEnabledMessage(stepInputTransferenceValueViewModel2, operationType);
                throw null;
            }
        }), stepInputTransferenceValueViewModel.getCompositeDisposable());
        int i2 = ICustomTabsServiceStubProxy + 71;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    private static final Unit MediaBrowserCompatConnectionCallback() {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStubProxy + 59;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = Unit.INSTANCE;
        int i4 = IEngagementSignalsCallbackStubProxy + 87;
        ICustomTabsServiceStubProxy = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 5 / 0;
        }
        return unit;
    }

    private final void FlutterError(OperationType p0) {
        Double dValueOf;
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStubProxy + 93;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        IInputTransferenceValueInteractor iInputTransferenceValueInteractor = this.FlutterError;
        double consumedValue = this.IEngagementSignalsCallback.getConsumedValue();
        OverdraftData overdraftData = this.IEngagementSignalsCallback.getOverdraftData();
        if (overdraftData != null) {
            int i4 = ICustomTabsServiceStubProxy + 89;
            IEngagementSignalsCallbackStubProxy = i4 % 128;
            if (i4 % 2 == 0) {
                dValueOf = Double.valueOf(overdraftData.getOverdraftConsumed());
                int i5 = 59 / 0;
            } else {
                dValueOf = Double.valueOf(overdraftData.getOverdraftConsumed());
            }
        } else {
            int i6 = IEngagementSignalsCallbackStubProxy + 103;
            ICustomTabsServiceStubProxy = i6 % 128;
            int i7 = i6 % 2;
            dValueOf = null;
        }
        Object[] objArr = {iInputTransferenceValueInteractor.IsEnabledMessage(p0, consumedValue, dValueOf), this.ColorUtils};
        DisposableKt.addTo(SubscribersKt.subscribeBy(RXExtKt.ColorUtilsCompanion((Completable) RXExtKt.ColorUtilsCompanion(QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), 1438456690, -1438456681, objArr, QueueFile.ElementInputStream.ColorUtilsCompanion()), ICustomTabsService(), R.string.ColorUtilsCompanion), new StepInputTransferenceValueViewModel$updateBuilder$1(this.IsEnabledMessage), (Function0<Unit>) new Function0() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.StepInputTransferenceValueViewModel$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i8 = 2 % 2;
                int i9 = ColorUtilsCompanion + 99;
                ColorUtils = i9 % 128;
                int i10 = i9 % 2;
                Unit unitArtificialStackFrames = StepInputTransferenceValueViewModel.ArtificialStackFrames();
                int i11 = ColorUtils + 55;
                ColorUtilsCompanion = i11 % 128;
                int i12 = i11 % 2;
                return unitArtificialStackFrames;
            }
        }), getCompositeDisposable());
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object WakelockPlusApiCompanionExternalSyntheticLambda1(java.lang.Object[] r17) {
        /*
            r0 = 0
            r1 = r17[r0]
            br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.StepInputTransferenceValueViewModel r1 = (br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.StepInputTransferenceValueViewModel) r1
            r2 = 1
            r3 = r17[r2]
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            r4 = 2
            int r5 = r4 % r4
            r5 = 0
            if (r3 != r2) goto L7a
            int r3 = br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.StepInputTransferenceValueViewModel.ICustomTabsServiceStubProxy
            int r3 = r3 + 83
            int r6 = r3 % 128
            br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.StepInputTransferenceValueViewModel.IEngagementSignalsCallbackStubProxy = r6
            int r3 = r3 % r4
            if (r3 != 0) goto L2a
            br.com.xpinc.finance.transference.commons.model.InputTransferenceValue r3 = r1.IEngagementSignalsCallback
            java.lang.String r3 = r3.getSchedulingDate()
            r6 = 1
            int r6 = r6 / r0
            if (r3 == 0) goto L3d
            goto L32
        L2a:
            br.com.xpinc.finance.transference.commons.model.InputTransferenceValue r3 = r1.IEngagementSignalsCallback
            java.lang.String r3 = r3.getSchedulingDate()
            if (r3 == 0) goto L3d
        L32:
            int r3 = br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.StepInputTransferenceValueViewModel.IEngagementSignalsCallbackStubProxy
            int r3 = r3 + 91
            int r6 = r3 % 128
            br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.StepInputTransferenceValueViewModel.ICustomTabsServiceStubProxy = r6
            int r3 = r3 % r4
            r3 = r2
            goto L3e
        L3d:
            r3 = r0
        L3e:
            br.com.xpinc.finance.transference.commons.model.InputTransferenceValue r6 = r1.IEngagementSignalsCallback
            boolean r6 = r6.isDateToggleEnabled()
            if (r3 == 0) goto L72
            if (r6 == 0) goto L72
            int r3 = br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.StepInputTransferenceValueViewModel.IEngagementSignalsCallbackStubProxy
            int r3 = r3 + 73
            int r6 = r3 % 128
            br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.StepInputTransferenceValueViewModel.ICustomTabsServiceStubProxy = r6
            int r3 = r3 % r4
            if (r3 == 0) goto L54
            goto L72
        L54:
            java.lang.Object[] r6 = new java.lang.Object[r2]
            r6[r0] = r1
            int r9 = com.appsamurai.storyly.storylypresenter.cart.sheet.d.g.ColorUtils()
            int r10 = com.appsamurai.storyly.storylypresenter.cart.sheet.d.g.ColorUtils()
            int r12 = com.appsamurai.storyly.storylypresenter.cart.sheet.d.g.ColorUtils()
            int r8 = com.appsamurai.storyly.storylypresenter.cart.sheet.d.g.ColorUtils()
            r11 = -1138003512(0xffffffffbc2b71c8, float:-0.010464139)
            r7 = 1138003534(0x43d48e4e, float:425.11176)
            IsEnabledMessage(r6, r7, r8, r9, r10, r11, r12)
            return r5
        L72:
            java.lang.String r0 = r1.AudioAttributesImplBaseParcelizer()
            r1.IsEnabledMessage(r0)
            return r5
        L7a:
            if (r3 != 0) goto Lb7
            br.com.xpinc.finance.transference.commons.model.InputTransferenceValue r6 = r1.IEngagementSignalsCallback
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r15 = 121(0x79, float:1.7E-43)
            r16 = 0
            br.com.xpinc.finance.transference.commons.model.InputTransferenceValue r3 = br.com.xpinc.finance.transference.commons.model.InputTransferenceValue.copy$default(r6, r7, r8, r9, r10, r11, r12, r13, r15, r16)
            r1.IEngagementSignalsCallback = r3
            br.com.xpinc.mobile.commons.livedata.SingleLiveEvent r3 = r1.ICustomTabsServiceStub()
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            r3.setValue(r4)
            java.lang.Object[] r6 = new java.lang.Object[r2]
            r6[r0] = r1
            int r9 = com.appsamurai.storyly.storylypresenter.cart.sheet.d.g.ColorUtils()
            int r10 = com.appsamurai.storyly.storylypresenter.cart.sheet.d.g.ColorUtils()
            int r12 = com.appsamurai.storyly.storylypresenter.cart.sheet.d.g.ColorUtils()
            int r8 = com.appsamurai.storyly.storylypresenter.cart.sheet.d.g.ColorUtils()
            r11 = -546583349(0xffffffffdf6bcccb, float:-1.6991179E19)
            r7 = 546583363(0x20943343, float:2.5106097E-19)
            IsEnabledMessage(r6, r7, r8, r9, r10, r11, r12)
            return r5
        Lb7:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.StepInputTransferenceValueViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1(java.lang.Object[]):java.lang.Object");
    }

    private final String AudioAttributesImplBaseParcelizer() {
        String closestDate;
        Locale locale;
        String str;
        String str2;
        TimeZone timeZone;
        TimeZone timeZone2;
        int i;
        int i2 = 2 % 2;
        int i3 = ICustomTabsServiceStubProxy + 17;
        IEngagementSignalsCallbackStubProxy = i3 % 128;
        int i4 = i3 % 2;
        boolean zIsPerformingOperationInOutsideWindow = this.IEngagementSignalsCallback.isPerformingOperationInOutsideWindow();
        if (!zIsPerformingOperationInOutsideWindow) {
            if (zIsPerformingOperationInOutsideWindow) {
                throw new NoWhenBranchMatchedException();
            }
            IDateHelper iDateHelper = this.IsEnabledMessageCompanion;
            return FinanceDateExtKt.ColorUtilsCompanion(iDateHelper.IsEnabledMessage(iDateHelper.ColorUtilsCompanion()), null, "yyyy-MM-dd", null, 5);
        }
        int i5 = ICustomTabsServiceStubProxy + 121;
        IEngagementSignalsCallbackStubProxy = i5 % 128;
        if (i5 % 2 == 0) {
            closestDate = this.IEngagementSignalsCallback.getClosestDate();
            Intrinsics.checkNotNull(closestDate);
            locale = null;
            str = "dd/MM/yyyy";
            str2 = "yyyy-MM-dd";
            timeZone = null;
            timeZone2 = null;
            i = 84;
        } else {
            closestDate = this.IEngagementSignalsCallback.getClosestDate();
            Intrinsics.checkNotNull(closestDate);
            locale = null;
            str = "dd/MM/yyyy";
            str2 = "yyyy-MM-dd";
            timeZone = null;
            timeZone2 = null;
            i = 25;
        }
        String strIsEnabledMessageCompanion = FinanceDateExtKt.IsEnabledMessageCompanion(closestDate, locale, str, str2, timeZone, timeZone2, i);
        int i6 = IEngagementSignalsCallbackStubProxy + 19;
        ICustomTabsServiceStubProxy = i6 % 128;
        int i7 = i6 % 2;
        return strIsEnabledMessageCompanion;
    }

    private static /* synthetic */ Object ICustomTabsCallbackStub(Object[] objArr) {
        StepInputTransferenceValueViewModel stepInputTransferenceValueViewModel = (StepInputTransferenceValueViewModel) objArr[0];
        int i = 2 % 2;
        String schedulingDate = stepInputTransferenceValueViewModel.IEngagementSignalsCallback.getSchedulingDate();
        Intrinsics.checkNotNull(schedulingDate);
        Object obj = null;
        ((SingleLiveEvent) IsEnabledMessage(new Object[]{stepInputTransferenceValueViewModel}, 1901676017, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils(), -1901676005, d.g.ColorUtils())).setValue(new BusinessDayValidationVO(schedulingDate, null, 2, null));
        int i2 = ICustomTabsServiceStubProxy + 107;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        if (i2 % 2 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    private static final void WakelockPlusApiCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStubProxy + 59;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
    }

    private static final BusinessDayValidationVO Messages_gKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 17;
        ICustomTabsServiceStubProxy = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        BusinessDayValidationVO businessDayValidationVO = (BusinessDayValidationVO) function1.invoke(obj);
        int i4 = IEngagementSignalsCallbackStubProxy + 69;
        ICustomTabsServiceStubProxy = i4 % 128;
        if (i4 % 2 == 0) {
            return businessDayValidationVO;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final void IsEnabledMessage(StepInputTransferenceValueViewModel stepInputTransferenceValueViewModel) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 77;
        ICustomTabsServiceStubProxy = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stepInputTransferenceValueViewModel, "");
        IsEnabledMessage(new Object[]{stepInputTransferenceValueViewModel}, 546583363, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils(), -546583349, d.g.ColorUtils());
        int i4 = ICustomTabsServiceStubProxy + 47;
        IEngagementSignalsCallbackStubProxy = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit ColorUtilsCompanion(StepInputTransferenceValueViewModel stepInputTransferenceValueViewModel, BusinessDayValidationVO businessDayValidationVO) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 61;
        ICustomTabsServiceStubProxy = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stepInputTransferenceValueViewModel, "");
        stepInputTransferenceValueViewModel.IEngagementSignalsCallback = InputTransferenceValue.copy$default(stepInputTransferenceValueViewModel.IEngagementSignalsCallback, null, businessDayValidationVO.getDate(), true, false, null, null, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, 121, null);
        ((SingleLiveEvent) IsEnabledMessage(new Object[]{stepInputTransferenceValueViewModel}, 1901676017, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils(), -1901676005, d.g.ColorUtils())).setValue(businessDayValidationVO);
        Unit unit = Unit.INSTANCE;
        int i4 = IEngagementSignalsCallbackStubProxy + 13;
        ICustomTabsServiceStubProxy = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 56 / 0;
        }
        return unit;
    }

    private static final Unit IsEnabledMessage(StepInputTransferenceValueViewModel stepInputTransferenceValueViewModel, String str, Throwable th) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStubProxy + 63;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stepInputTransferenceValueViewModel, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(th, "");
        stepInputTransferenceValueViewModel.IsEnabledMessage.FlutterError(th);
        IsEnabledMessage(new Object[]{stepInputTransferenceValueViewModel, str}, -742627367, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils(), 742627382, d.g.ColorUtils());
        Unit unit = Unit.INSTANCE;
        int i4 = IEngagementSignalsCallbackStubProxy + 59;
        ICustomTabsServiceStubProxy = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private final void IsEnabledMessage(final String p0) {
        int i = 2 % 2;
        Single singleFlutterError = RXExtKt.FlutterError(this.FlutterError.FlutterError(p0), this.ColorUtils);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.StepInputTransferenceValueViewModel$$ExternalSyntheticLambda24
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 1;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                StepInputTransferenceValueViewModel stepInputTransferenceValueViewModel = this.ColorUtilsCompanion;
                if (i4 != 0) {
                    return StepInputTransferenceValueViewModel.ColorUtils(stepInputTransferenceValueViewModel);
                }
                Unit unitColorUtils = StepInputTransferenceValueViewModel.ColorUtils(stepInputTransferenceValueViewModel);
                int i5 = 7 / 0;
                return unitColorUtils;
            }
        };
        Single singleDoOnSubscribe = singleFlutterError.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.StepInputTransferenceValueViewModel$$ExternalSyntheticLambda25
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 65;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                StepInputTransferenceValueViewModel.ColorUtilsCompanion(function1, obj);
                int i5 = IsEnabledMessage + 99;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        final StepInputTransferenceValueViewModel$onDateSelected$2 stepInputTransferenceValueViewModel$onDateSelected$2 = new StepInputTransferenceValueViewModel$onDateSelected$2(this.ColorUtilsCompanion);
        Single singleDoAfterTerminate = singleDoOnSubscribe.map(new Function() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.StepInputTransferenceValueViewModel$$ExternalSyntheticLambda26
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 103;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                BusinessDayValidationVO businessDayValidationVOColorUtils = StepInputTransferenceValueViewModel.ColorUtils(stepInputTransferenceValueViewModel$onDateSelected$2, obj);
                int i5 = IsEnabledMessageCompanion + 57;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return businessDayValidationVOColorUtils;
            }
        }).doAfterTerminate(new Action() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.StepInputTransferenceValueViewModel$$ExternalSyntheticLambda27
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 87;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    StepInputTransferenceValueViewModel.FlutterError(this.IsEnabledMessage);
                    int i4 = 27 / 0;
                } else {
                    StepInputTransferenceValueViewModel.FlutterError(this.IsEnabledMessage);
                }
                int i5 = ColorUtilsCompanion + 67;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    throw null;
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleDoAfterTerminate, "");
        DisposableKt.addTo(SubscribersKt.subscribeBy(singleDoAfterTerminate, (Function1<? super Throwable, Unit>) new Function1() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.StepInputTransferenceValueViewModel$$ExternalSyntheticLambda28
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit;
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 23;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    unit = (Unit) StepInputTransferenceValueViewModel.IsEnabledMessage(new Object[]{this.ColorUtils, p0, (Throwable) obj}, 180737764, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils(), -180737744, d.g.ColorUtils());
                    int i4 = 57 / 0;
                } else {
                    unit = (Unit) StepInputTransferenceValueViewModel.IsEnabledMessage(new Object[]{this.ColorUtils, p0, (Throwable) obj}, 180737764, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils(), -180737744, d.g.ColorUtils());
                }
                int i5 = IsEnabledMessageCompanion + 91;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    return unit;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }, new Function1() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.StepInputTransferenceValueViewModel$$ExternalSyntheticLambda29
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 25;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                StepInputTransferenceValueViewModel stepInputTransferenceValueViewModel = this.ColorUtils;
                BusinessDayValidationVO businessDayValidationVO = (BusinessDayValidationVO) obj;
                if (i4 == 0) {
                    return StepInputTransferenceValueViewModel.FlutterError(stepInputTransferenceValueViewModel, businessDayValidationVO);
                }
                StepInputTransferenceValueViewModel.FlutterError(stepInputTransferenceValueViewModel, businessDayValidationVO);
                throw null;
            }
        }), getCompositeDisposable());
        int i2 = IEngagementSignalsCallbackStubProxy + 3;
        ICustomTabsServiceStubProxy = i2 % 128;
        int i3 = i2 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStubProxy + 31;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        BusinessDayValidationVO businessDayValidationVO = (BusinessDayValidationVO) function1.invoke(obj);
        int i3 = ICustomTabsServiceStubProxy + 55;
        IEngagementSignalsCallbackStubProxy = i3 % 128;
        int i4 = i3 % 2;
        return businessDayValidationVO;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanioncodec2(Object[] objArr) {
        StepInputTransferenceValueViewModel stepInputTransferenceValueViewModel = (StepInputTransferenceValueViewModel) objArr[0];
        int i = 2 % 2;
        Single singleFlutterError = RXExtKt.FlutterError(stepInputTransferenceValueViewModel.FlutterError.IsEnabledMessageCompanion((String) objArr[1]), stepInputTransferenceValueViewModel.ColorUtils);
        final StepInputTransferenceValueViewModel$useTodayAsFallback$1 stepInputTransferenceValueViewModel$useTodayAsFallback$1 = new StepInputTransferenceValueViewModel$useTodayAsFallback$1(stepInputTransferenceValueViewModel.ColorUtilsCompanion);
        Single map = singleFlutterError.map(new Function() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.StepInputTransferenceValueViewModel$$ExternalSyntheticLambda19
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 109;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    StepInputTransferenceValueViewModel.IsEnabledMessageCompanion(stepInputTransferenceValueViewModel$useTodayAsFallback$1, obj);
                    throw null;
                }
                BusinessDayValidationVO businessDayValidationVOIsEnabledMessageCompanion = StepInputTransferenceValueViewModel.IsEnabledMessageCompanion(stepInputTransferenceValueViewModel$useTodayAsFallback$1, obj);
                int i4 = FlutterError + 15;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return businessDayValidationVOIsEnabledMessageCompanion;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        DisposableKt.addTo(SubscribersKt.subscribeBy(map, new StepInputTransferenceValueViewModel$useTodayAsFallback$3(stepInputTransferenceValueViewModel.IsEnabledMessage), new StepInputTransferenceValueViewModel$useTodayAsFallback$2(stepInputTransferenceValueViewModel.ICustomTabsCallback_Parcel())), stepInputTransferenceValueViewModel.getCompositeDisposable());
        int i2 = IEngagementSignalsCallbackStubProxy + 5;
        ICustomTabsServiceStubProxy = i2 % 128;
        if (i2 % 2 == 0) {
            return null;
        }
        throw null;
    }

    private final void ITrustedWebActivityServiceStub() {
        int i = 2 % 2;
        DisposableKt.addTo(SubscribersKt.subscribeBy(RXExtKt.FlutterError(this.FlutterError.ColorUtils(), this.ColorUtils), new StepInputTransferenceValueViewModel$getCalendar$2(this.IsEnabledMessage), new StepInputTransferenceValueViewModel$getCalendar$1(ICustomTabsServiceDefault())), getCompositeDisposable());
        int i2 = ICustomTabsServiceStubProxy + 57;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final InputValueVO IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 89;
        ICustomTabsServiceStubProxy = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        InputValueVO inputValueVO = (InputValueVO) function1.invoke(obj);
        int i4 = IEngagementSignalsCallbackStubProxy + 97;
        ICustomTabsServiceStubProxy = i4 % 128;
        int i5 = i4 % 2;
        return inputValueVO;
    }

    private static final Unit FlutterError(StepInputTransferenceValueViewModel stepInputTransferenceValueViewModel, InputValueVO inputValueVO) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 101;
        ICustomTabsServiceStubProxy = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stepInputTransferenceValueViewModel, "");
        InputTransferenceValue inputTransferenceValue = stepInputTransferenceValueViewModel.IEngagementSignalsCallback;
        boolean z = inputValueVO.getOperationWindow() instanceof OperationWindow.Outside;
        boolean z2 = inputValueVO.getOperationWindow() instanceof OperationWindow.Outside;
        String closestDate = inputValueVO.getOperationWindow().getClosestDate();
        Intrinsics.checkNotNull(inputValueVO);
        stepInputTransferenceValueViewModel.IEngagementSignalsCallback = InputTransferenceValue.copy$default(inputTransferenceValue, null, null, z, z2, closestDate, stepInputTransferenceValueViewModel.IsEnabledMessageCompanion(inputValueVO), FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, 67, null);
        stepInputTransferenceValueViewModel.ICustomTabsServiceStubProxy().setValue(stepInputTransferenceValueViewModel.ColorUtilsCompanion.FlutterError(stepInputTransferenceValueViewModel.IEngagementSignalsCallback.getOverdraftData()));
        stepInputTransferenceValueViewModel.CoroutineDebuggingKt().setValue(stepInputTransferenceValueViewModel.ColorUtilsCompanion.IsEnabledMessageCompanion(inputValueVO.getFrom()));
        stepInputTransferenceValueViewModel.IPostMessageServiceStub().setValue(inputValueVO);
        Unit unit = Unit.INSTANCE;
        int i4 = ICustomTabsServiceStubProxy + 97;
        IEngagementSignalsCallbackStubProxy = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void ITrustedWebActivityCallback() {
        int i = 2 % 2;
        Single singleIsEnabledMessage = RXExtKt.IsEnabledMessage(RXExtKt.FlutterError(this.FlutterError.IsEnabledMessage(), this.ColorUtils), ICustomTabsCallbackStubProxy());
        final StepInputTransferenceValueViewModel$buildUI$1 stepInputTransferenceValueViewModel$buildUI$1 = new StepInputTransferenceValueViewModel$buildUI$1(this.ColorUtilsCompanion);
        Single map = singleIsEnabledMessage.map(new Function() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.StepInputTransferenceValueViewModel$$ExternalSyntheticLambda15
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 61;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    StepInputTransferenceValueViewModel.FlutterError(stepInputTransferenceValueViewModel$buildUI$1, obj);
                    throw null;
                }
                InputValueVO inputValueVOFlutterError = StepInputTransferenceValueViewModel.FlutterError(stepInputTransferenceValueViewModel$buildUI$1, obj);
                int i4 = FlutterError + 115;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return inputValueVOFlutterError;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        DisposableKt.addTo(SubscribersKt.subscribeBy(map, new StepInputTransferenceValueViewModel$buildUI$2(this.IsEnabledMessage), new Function1() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.StepInputTransferenceValueViewModel$$ExternalSyntheticLambda16
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 125;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                StepInputTransferenceValueViewModel stepInputTransferenceValueViewModel = this.ColorUtils;
                InputValueVO inputValueVO = (InputValueVO) obj;
                if (i4 != 0) {
                    return StepInputTransferenceValueViewModel.IsEnabledMessageCompanion(stepInputTransferenceValueViewModel, inputValueVO);
                }
                StepInputTransferenceValueViewModel.IsEnabledMessageCompanion(stepInputTransferenceValueViewModel, inputValueVO);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }), getCompositeDisposable());
        int i2 = ICustomTabsServiceStubProxy + 11;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
    }

    private final OverdraftData IsEnabledMessageCompanion(InputValueVO p0) {
        int i = 2 % 2;
        if (p0.getOverdraftTransaction().getLimit() > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            int i2 = IEngagementSignalsCallbackStubProxy + 105;
            ICustomTabsServiceStubProxy = i2 % 128;
            int i3 = i2 % 2;
            if (this.ToggleMessage.IsEnabledMessage()) {
                OverdraftData overdraftData = new OverdraftData(p0.getOverdraftTransaction().getAvailable(), p0.getOverdraftTransaction().getConsumed(), this.ToggleMessage.IsEnabledMessage(), p0.getAmountWithOverdraft(), p0.getFrom().getBalance());
                int i4 = ICustomTabsServiceStubProxy + 109;
                IEngagementSignalsCallbackStubProxy = i4 % 128;
                int i5 = i4 % 2;
                return overdraftData;
            }
        }
        return null;
    }

    private static /* synthetic */ Object _BOUNDARY(Object[] objArr) {
        StepInputTransferenceValueViewModel stepInputTransferenceValueViewModel = (StepInputTransferenceValueViewModel) objArr[0];
        String str = (String) objArr[1];
        Throwable th = (Throwable) objArr[2];
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 51;
        ICustomTabsServiceStubProxy = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(stepInputTransferenceValueViewModel, str, th);
        int i4 = ICustomTabsServiceStubProxy + 125;
        IEngagementSignalsCallbackStubProxy = i4 % 128;
        if (i4 % 2 != 0) {
            return unitIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanionExternalSyntheticLambda0(Object[] objArr) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStubProxy + 79;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent singleLiveEventINotificationSideChannelStub = INotificationSideChannelStub();
        int i4 = ICustomTabsServiceStubProxy + 3;
        IEngagementSignalsCallbackStubProxy = i4 % 128;
        if (i4 % 2 != 0) {
            return singleLiveEventINotificationSideChannelStub;
        }
        throw null;
    }

    private static /* synthetic */ Object WakelockPlusApi(Object[] objArr) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 107;
        ICustomTabsServiceStubProxy = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent singleLiveEventMediaBrowserCompatCallbackHandler = MediaBrowserCompatCallbackHandler();
        int i4 = IEngagementSignalsCallbackStubProxy + 101;
        ICustomTabsServiceStubProxy = i4 % 128;
        int i5 = i4 % 2;
        return singleLiveEventMediaBrowserCompatCallbackHandler;
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 13;
        ICustomTabsServiceStubProxy = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent singleLiveEventAudioAttributesCompatParcelizer = AudioAttributesCompatParcelizer();
        int i4 = IEngagementSignalsCallbackStubProxy + 33;
        ICustomTabsServiceStubProxy = i4 % 128;
        if (i4 % 2 == 0) {
            return singleLiveEventAudioAttributesCompatParcelizer;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        StepInputTransferenceValueViewModel stepInputTransferenceValueViewModel = (StepInputTransferenceValueViewModel) objArr[0];
        CheckLimit checkLimit = (CheckLimit) objArr[1];
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 17;
        ICustomTabsServiceStubProxy = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion(stepInputTransferenceValueViewModel, checkLimit);
        }
        IsEnabledMessageCompanion(stepInputTransferenceValueViewModel, checkLimit);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 101;
        ICustomTabsServiceStubProxy = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent singleLiveEventWrite = write();
        if (i3 != 0) {
            int i4 = 76 / 0;
        }
        return singleLiveEventWrite;
    }

    private void ColorUtilsCompanion(OperationType operationType) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStubProxy + 29;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(operationType, "");
        this.ICustomTabsService_Parcel = operationType;
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void IsEnabledMessageCompanion(StepInputTransferenceValueIntent p0) {
        IsEnabledMessage(new Object[]{this, p0}, 1665537314, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils(), -1665537305, d.g.ColorUtils());
    }

    public final SingleLiveEvent<WarningBottomSheetVO> IPostMessageService_Parcel() {
        return (SingleLiveEvent) IsEnabledMessage(new Object[]{this}, 1786189037, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils(), -1786189033, d.g.ColorUtils());
    }

    public final SingleLiveEvent<String> ICustomTabsCallbackStub() {
        return (SingleLiveEvent) IsEnabledMessage(new Object[]{this}, -615851474, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils(), 615851482, d.g.ColorUtils());
    }

    public final SingleLiveEvent<BusinessDayValidationVO> ICustomTabsCallback_Parcel() {
        return (SingleLiveEvent) IsEnabledMessage(new Object[]{this}, 1901676017, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils(), -1901676005, d.g.ColorUtils());
    }

    private final void MediaBrowserCompatApi21Impl() {
        IsEnabledMessage(new Object[]{this}, 546583363, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils(), -546583349, d.g.ColorUtils());
    }

    private static final BusinessDayValidationVO ToggleMessage(Function1 function1, Object obj) {
        return (BusinessDayValidationVO) IsEnabledMessage(new Object[]{function1, obj}, 898346787, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils(), -898346785, d.g.ColorUtils());
    }

    private final void IsEnabledMessageCompanion(String p0) {
        IsEnabledMessage(new Object[]{this, p0}, -742627367, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils(), 742627382, d.g.ColorUtils());
    }

    private final void MediaBrowserCompat() {
        IsEnabledMessage(new Object[]{this}, 1138003534, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils(), -1138003512, d.g.ColorUtils());
    }

    private static final SingleLiveEvent IconCompatParcelizer() {
        return (SingleLiveEvent) IsEnabledMessage(new Object[0], -194491531, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils(), 194491552, d.g.ColorUtils());
    }

    private static final Unit FlutterError(StepInputTransferenceValueViewModel stepInputTransferenceValueViewModel, TedUsingAgencyAndAccountFlutter tedUsingAgencyAndAccountFlutter) {
        return (Unit) IsEnabledMessage(new Object[]{stepInputTransferenceValueViewModel, tedUsingAgencyAndAccountFlutter}, 187499870, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils(), -187499851, d.g.ColorUtils());
    }

    private static final SingleLiveEvent RemoteActionCompatParcelizer() {
        return (SingleLiveEvent) IsEnabledMessage(new Object[0], 1908379317, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils(), -1908379312, d.g.ColorUtils());
    }

    private static final SingleLiveEvent INotificationSideChannel_Parcel() {
        return (SingleLiveEvent) IsEnabledMessage(new Object[0], -1424396918, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils(), 1424396924, d.g.ColorUtils());
    }

    private final void IsEnabledMessage(boolean p0) {
        IsEnabledMessage(new Object[]{this, Boolean.valueOf(p0)}, -1544233620, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils(), 1544233636, d.g.ColorUtils());
    }

    private static final Unit IsEnabledMessageCompanion(StepInputTransferenceValueViewModel stepInputTransferenceValueViewModel) {
        return (Unit) IsEnabledMessage(new Object[]{stepInputTransferenceValueViewModel}, -1153581310, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils(), 1153581311, d.g.ColorUtils());
    }

    private final void ITrustedWebActivityServiceDefault() {
        IsEnabledMessage(new Object[]{this}, -727000236, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils(), 727000246, d.g.ColorUtils());
    }

    private final void FlutterError(CheckLimit p0) {
        IsEnabledMessage(new Object[]{this, p0}, 354993182, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils(), -354993165, d.g.ColorUtils());
    }

    private static final SingleLiveEvent ITrustedWebActivityCallbackDefault() {
        return (SingleLiveEvent) IsEnabledMessage(new Object[0], 516452018, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils(), -516452000, d.g.ColorUtils());
    }

    static {
        int i = IEngagementSignalsCallbackStub + 5;
        IPostMessageServiceDefault = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ SingleLiveEvent ICustomTabsCallback() {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStubProxy + 99;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        SingleLiveEvent singleLiveEvent = (SingleLiveEvent) IsEnabledMessage(new Object[0], 1908379317, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils(), -1908379312, d.g.ColorUtils());
        int i3 = ICustomTabsServiceStubProxy + 119;
        IEngagementSignalsCallbackStubProxy = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 90 / 0;
        }
        return singleLiveEvent;
    }

    public static /* synthetic */ SingleLiveEvent _CREATION() {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStubProxy + 47;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent singleLiveEventMediaBrowserCompatItemCallback = MediaBrowserCompatItemCallback();
        int i4 = ICustomTabsServiceStubProxy + 11;
        IEngagementSignalsCallbackStubProxy = i4 % 128;
        if (i4 % 2 != 0) {
            return singleLiveEventMediaBrowserCompatItemCallback;
        }
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(StepInputTransferenceValueViewModel stepInputTransferenceValueViewModel, String str, Throwable th) {
        return (Unit) IsEnabledMessage(new Object[]{stepInputTransferenceValueViewModel, str, th}, 180737764, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils(), -180737744, d.g.ColorUtils());
    }

    public static /* synthetic */ void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStubProxy + 19;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApiCompanion(function1, obj);
        int i4 = IEngagementSignalsCallbackStubProxy + 91;
        ICustomTabsServiceStubProxy = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(StepInputTransferenceValueViewModel stepInputTransferenceValueViewModel, InputValueVO inputValueVO) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 13;
        ICustomTabsServiceStubProxy = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(stepInputTransferenceValueViewModel, inputValueVO);
        int i4 = ICustomTabsServiceStubProxy + 1;
        IEngagementSignalsCallbackStubProxy = i4 % 128;
        int i5 = i4 % 2;
        return unitFlutterError;
    }

    public static /* synthetic */ SingleLiveEvent _BOUNDARY() {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStubProxy + 67;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent singleLiveEvent = read();
        int i4 = IEngagementSignalsCallbackStubProxy + 19;
        ICustomTabsServiceStubProxy = i4 % 128;
        int i5 = i4 % 2;
        return singleLiveEvent;
    }

    public static /* synthetic */ SingleLiveEvent ICustomTabsCallbackDefault() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 51;
        ICustomTabsServiceStubProxy = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent singleLiveEventITrustedWebActivityService = ITrustedWebActivityService();
        int i4 = ICustomTabsServiceStubProxy + 27;
        IEngagementSignalsCallbackStubProxy = i4 % 128;
        if (i4 % 2 != 0) {
            return singleLiveEventITrustedWebActivityService;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit FlutterError(StepInputTransferenceValueViewModel stepInputTransferenceValueViewModel, CheckLimit checkLimit) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStubProxy + 23;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(stepInputTransferenceValueViewModel, checkLimit);
        int i4 = IEngagementSignalsCallbackStubProxy + 33;
        ICustomTabsServiceStubProxy = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtilsCompanion;
    }

    public static /* synthetic */ Unit ArtificialStackFrames() {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStubProxy + 29;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        if (i2 % 2 != 0) {
            return MediaBrowserCompatConnectionCallback();
        }
        MediaBrowserCompatConnectionCallback();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(StepInputTransferenceValueViewModel stepInputTransferenceValueViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 5;
        ICustomTabsServiceStubProxy = i2 % 128;
        int i3 = i2 % 2;
        Unit unitMessages_gKt = Messages_gKt(stepInputTransferenceValueViewModel, th);
        int i4 = IEngagementSignalsCallbackStubProxy + 87;
        ICustomTabsServiceStubProxy = i4 % 128;
        if (i4 % 2 == 0) {
            return unitMessages_gKt;
        }
        throw null;
    }

    public static /* synthetic */ SingleLiveEvent WakelockPlusApiCompanionExternalSyntheticLambda1() {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStubProxy + 7;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent singleLiveEventAudioAttributesImplApi21Parcelizer = AudioAttributesImplApi21Parcelizer();
        int i4 = IEngagementSignalsCallbackStubProxy + 95;
        ICustomTabsServiceStubProxy = i4 % 128;
        int i5 = i4 % 2;
        return singleLiveEventAudioAttributesImplApi21Parcelizer;
    }

    public static /* synthetic */ InputValueVO FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 83;
        ICustomTabsServiceStubProxy = i2 % 128;
        int i3 = i2 % 2;
        InputValueVO inputValueVOIsEnabledMessage = IsEnabledMessage(function1, obj);
        if (i3 != 0) {
            int i4 = 49 / 0;
        }
        int i5 = IEngagementSignalsCallbackStubProxy + 83;
        ICustomTabsServiceStubProxy = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 58 / 0;
        }
        return inputValueVOIsEnabledMessage;
    }

    public static /* synthetic */ BusinessDayValidationVO ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStubProxy + 15;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        BusinessDayValidationVO businessDayValidationVOMessages_gKt = Messages_gKt(function1, obj);
        int i4 = ICustomTabsServiceStubProxy + 9;
        IEngagementSignalsCallbackStubProxy = i4 % 128;
        int i5 = i4 % 2;
        return businessDayValidationVOMessages_gKt;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(StepInputTransferenceValueViewModel stepInputTransferenceValueViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStubProxy + 111;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        if (i2 % 2 != 0) {
            return WakelockPlusApi(stepInputTransferenceValueViewModel, th);
        }
        WakelockPlusApi(stepInputTransferenceValueViewModel, th);
        throw null;
    }

    public static /* synthetic */ Unit FlutterError(StepInputTransferenceValueViewModel stepInputTransferenceValueViewModel, BusinessDayValidationVO businessDayValidationVO) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 71;
        ICustomTabsServiceStubProxy = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(stepInputTransferenceValueViewModel, businessDayValidationVO);
        int i4 = ICustomTabsServiceStubProxy + 79;
        IEngagementSignalsCallbackStubProxy = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtilsCompanion;
    }

    public static /* synthetic */ Unit IsEnabledMessage(StepInputTransferenceValueViewModel stepInputTransferenceValueViewModel, OperationType operationType) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 71;
        ICustomTabsServiceStubProxy = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(stepInputTransferenceValueViewModel, operationType);
        int i4 = ICustomTabsServiceStubProxy + 103;
        IEngagementSignalsCallbackStubProxy = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 67 / 0;
        }
        return unitColorUtils;
    }

    public static /* synthetic */ SingleLiveEvent WakelockPlusApiCompanioncodec2() {
        return (SingleLiveEvent) IsEnabledMessage(new Object[0], 1127044168, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils(), -1127044157, d.g.ColorUtils());
    }

    public static /* synthetic */ SingleLiveEvent WakelockPlusApiCompanionExternalSyntheticLambda0() {
        return (SingleLiveEvent) IsEnabledMessage(new Object[0], -302452309, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils(), 302452316, d.g.ColorUtils());
    }

    public static /* synthetic */ SingleLiveEvent WakelockPlusApiCodec() {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStubProxy + 103;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent singleLiveEvent = (SingleLiveEvent) IsEnabledMessage(new Object[0], 516452018, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils(), -516452000, d.g.ColorUtils());
        int i4 = ICustomTabsServiceStubProxy + 53;
        IEngagementSignalsCallbackStubProxy = i4 % 128;
        int i5 = i4 % 2;
        return singleLiveEvent;
    }

    public static /* synthetic */ SingleLiveEvent ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 51;
        ICustomTabsServiceStubProxy = i2 % 128;
        if (i2 % 2 == 0) {
            return (SingleLiveEvent) IsEnabledMessage(new Object[0], -194491531, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils(), 194491552, d.g.ColorUtils());
        }
        int i3 = 53 / 0;
        return (SingleLiveEvent) IsEnabledMessage(new Object[0], -194491531, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils(), 194491552, d.g.ColorUtils());
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(StepInputTransferenceValueViewModel stepInputTransferenceValueViewModel, TedUsingAgencyAndAccountFlutter tedUsingAgencyAndAccountFlutter) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStubProxy + 57;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        if (i2 % 2 != 0) {
            return (Unit) IsEnabledMessage(new Object[]{stepInputTransferenceValueViewModel, tedUsingAgencyAndAccountFlutter}, 187499870, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils(), -187499851, d.g.ColorUtils());
        }
        Object[] objArr = {stepInputTransferenceValueViewModel, tedUsingAgencyAndAccountFlutter};
        int i3 = 42 / 0;
        return (Unit) IsEnabledMessage(objArr, 187499870, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils(), -187499851, d.g.ColorUtils());
    }

    public static /* synthetic */ Unit ColorUtils(StepInputTransferenceValueViewModel stepInputTransferenceValueViewModel) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStubProxy + 75;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        Object obj = null;
        Object[] objArr = new Object[1];
        if (i2 % 2 == 0) {
            objArr[0] = stepInputTransferenceValueViewModel;
            obj.hashCode();
            throw null;
        }
        objArr[0] = stepInputTransferenceValueViewModel;
        Unit unit = (Unit) IsEnabledMessage(objArr, -1153581310, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils(), 1153581311, d.g.ColorUtils());
        int i3 = ICustomTabsServiceStubProxy + 123;
        IEngagementSignalsCallbackStubProxy = i3 % 128;
        if (i3 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    public static /* synthetic */ SingleLiveEvent Messages_gKt() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 51;
        ICustomTabsServiceStubProxy = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent singleLiveEvent = (SingleLiveEvent) IsEnabledMessage(new Object[0], -1424396918, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils(), 1424396924, d.g.ColorUtils());
        int i4 = ICustomTabsServiceStubProxy + 63;
        IEngagementSignalsCallbackStubProxy = i4 % 128;
        if (i4 % 2 != 0) {
            return singleLiveEvent;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ SingleLiveEvent ToggleMessage() {
        return (SingleLiveEvent) IsEnabledMessage(new Object[0], 719394883, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils(), -719394870, d.g.ColorUtils());
    }

    public static /* synthetic */ Unit ColorUtils(StepInputTransferenceValueViewModel stepInputTransferenceValueViewModel, CheckLimit checkLimit) {
        return (Unit) IsEnabledMessage(new Object[]{stepInputTransferenceValueViewModel, checkLimit}, -1911047089, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils(), 1911047092, d.g.ColorUtils());
    }

    public static /* synthetic */ SingleLiveEvent WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 101;
        ICustomTabsServiceStubProxy = i2 % 128;
        if (i2 % 2 != 0) {
            IPostMessageServiceStubProxy();
            throw null;
        }
        SingleLiveEvent singleLiveEventIPostMessageServiceStubProxy = IPostMessageServiceStubProxy();
        int i3 = ICustomTabsServiceStubProxy + 41;
        IEngagementSignalsCallbackStubProxy = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 12 / 0;
        }
        return singleLiveEventIPostMessageServiceStubProxy;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(StepInputTransferenceValueViewModel stepInputTransferenceValueViewModel) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStubProxy + 19;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        if (i2 % 2 != 0) {
            return WakelockPlusApi(stepInputTransferenceValueViewModel);
        }
        WakelockPlusApi(stepInputTransferenceValueViewModel);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ SingleLiveEvent WakelockPlusApi() {
        SingleLiveEvent singleLiveEventITrustedWebActivityCallback_Parcel;
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 79;
        ICustomTabsServiceStubProxy = i2 % 128;
        if (i2 % 2 != 0) {
            singleLiveEventITrustedWebActivityCallback_Parcel = ITrustedWebActivityCallback_Parcel();
            int i3 = 67 / 0;
        } else {
            singleLiveEventITrustedWebActivityCallback_Parcel = ITrustedWebActivityCallback_Parcel();
        }
        int i4 = IEngagementSignalsCallbackStubProxy + 3;
        ICustomTabsServiceStubProxy = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 19 / 0;
        }
        return singleLiveEventITrustedWebActivityCallback_Parcel;
    }

    public static /* synthetic */ void FlutterError(StepInputTransferenceValueViewModel stepInputTransferenceValueViewModel) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 81;
        ICustomTabsServiceStubProxy = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(stepInputTransferenceValueViewModel);
        if (i3 != 0) {
            throw null;
        }
        int i4 = IEngagementSignalsCallbackStubProxy + 33;
        ICustomTabsServiceStubProxy = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ Unit FlutterError(StepInputTransferenceValueViewModel stepInputTransferenceValueViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 89;
        ICustomTabsServiceStubProxy = i2 % 128;
        int i3 = i2 % 2;
        Unit unitToggleMessageCompanion = ToggleMessageCompanion(stepInputTransferenceValueViewModel, th);
        if (i3 != 0) {
            int i4 = 63 / 0;
        }
        return unitToggleMessageCompanion;
    }

    public static /* synthetic */ SingleLiveEvent ColorUtilsCompanion() {
        return (SingleLiveEvent) IsEnabledMessage(new Object[0], 447038165, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils(), -447038165, d.g.ColorUtils());
    }

    public static /* synthetic */ SingleLiveEvent IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 19;
        ICustomTabsServiceStubProxy = i2 % 128;
        if (i2 % 2 == 0) {
            return ITrustedWebActivityCallbackStubProxy();
        }
        ITrustedWebActivityCallbackStubProxy();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ BusinessDayValidationVO IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 45;
        ICustomTabsServiceStubProxy = i2 % 128;
        if (i2 % 2 == 0) {
            return (BusinessDayValidationVO) IsEnabledMessage(new Object[]{function1, obj}, 898346787, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils(), -898346785, d.g.ColorUtils());
        }
        throw null;
    }

    public static /* synthetic */ SingleLiveEvent ColorUtils() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 27;
        ICustomTabsServiceStubProxy = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent singleLiveEventINotificationSideChannel = INotificationSideChannel();
        int i4 = IEngagementSignalsCallbackStubProxy + 67;
        ICustomTabsServiceStubProxy = i4 % 128;
        int i5 = i4 % 2;
        return singleLiveEventINotificationSideChannel;
    }

    public static /* synthetic */ SingleLiveEvent FlutterError() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 123;
        ICustomTabsServiceStubProxy = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent singleLiveEventITrustedWebActivityService_Parcel = ITrustedWebActivityService_Parcel();
        int i4 = ICustomTabsServiceStubProxy + 111;
        IEngagementSignalsCallbackStubProxy = i4 % 128;
        if (i4 % 2 != 0) {
            return singleLiveEventITrustedWebActivityService_Parcel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ColorUtils(StepInputTransferenceValueViewModel stepInputTransferenceValueViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStubProxy + 119;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessage(stepInputTransferenceValueViewModel, th);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitIsEnabledMessage = IsEnabledMessage(stepInputTransferenceValueViewModel, th);
        int i3 = IEngagementSignalsCallbackStubProxy + 69;
        ICustomTabsServiceStubProxy = i3 % 128;
        int i4 = i3 % 2;
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ SingleLiveEvent IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 7;
        ICustomTabsServiceStubProxy = i2 % 128;
        if (i2 % 2 != 0) {
            INotificationSideChannelDefault();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        SingleLiveEvent singleLiveEventINotificationSideChannelDefault = INotificationSideChannelDefault();
        int i3 = IEngagementSignalsCallbackStubProxy + 123;
        ICustomTabsServiceStubProxy = i3 % 128;
        int i4 = i3 % 2;
        return singleLiveEventINotificationSideChannelDefault;
    }
}
