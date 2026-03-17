package br.com.xp.productoperations.acquisition.presentation;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.BackStackRecord;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentManager.PopBackStackState;
import br.com.xp.base.ExpandableToolbarMvvm;
import br.com.xp.components.XPSnackBar;
import br.com.xp.productoperations.R;
import br.com.xp.productoperations.acquisition.data.AcquisitionFlowAnalytics;
import br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract;
import br.com.xp.productoperations.acquisition.domain.AcquisitionFlowNavigation;
import br.com.xp.productoperations.acquisition.domain.model.CoeOrderRequest;
import br.com.xp.productoperations.acquisition.domain.model.CustomerBoundCompany;
import br.com.xp.productoperations.acquisition.domain.model.FixedIncomeOrderRequest;
import br.com.xp.productoperations.acquisition.domain.model.FooterInfo;
import br.com.xp.productoperations.acquisition.domain.model.FundsOrderRequest;
import br.com.xp.productoperations.acquisition.domain.model.ModalityValidation;
import br.com.xp.productoperations.acquisition.domain.model.OrderProductValidation;
import br.com.xp.productoperations.acquisition.domain.model.PrivateCreditTerm;
import br.com.xp.productoperations.acquisition.domain.model.TreasuryOrderRequest;
import br.com.xp.productoperations.databinding.ActivityAcquisitionBinding;
import br.com.xp.productoperations.flow.BoundCompanyCallback;
import br.com.xp.productoperations.flow.BoundCompanyFragment;
import br.com.xp.productoperations.flow.DuplicateOrderCallback;
import br.com.xp.productoperations.flow.DuplicateOrderFragment;
import br.com.xp.productoperations.flow.PrivateCreditTermCallback;
import br.com.xp.productoperations.flow.PrivateCreditTermFragment;
import br.com.xp.productoperations.flow.base.AmountToSimulateRisk;
import br.com.xp.productoperations.flow.dateSelector.presentation.DatePickerCallback;
import br.com.xp.productoperations.flow.dateSelector.presentation.DatePickerFragment;
import br.com.xp.productoperations.flow.dateSelector.presentation.DateValidatorCallback;
import br.com.xp.productoperations.flow.digitalaccount.presentation.DigitalAccountFragment;
import br.com.xp.productoperations.flow.errorGeneric.ErrorFragment;
import br.com.xp.productoperations.flow.errorGeneric.ErrorViewCallback;
import br.com.xp.productoperations.flow.legalBlock.LegalBlockCallback;
import br.com.xp.productoperations.flow.legalBlock.LegalBlockFragment;
import br.com.xp.productoperations.flow.modality.ModalityCallback;
import br.com.xp.productoperations.flow.modality.ModalityFragment;
import br.com.xp.productoperations.flow.quantitySelector.presentation.QuantitySelectorCallback;
import br.com.xp.productoperations.flow.quantitySelector.presentation.QuantitySelectorFragment;
import br.com.xp.productoperations.flow.scheduledTerm.ScheduledTermCallback;
import br.com.xp.productoperations.flow.scheduledTerm.ScheduledTermFragment;
import br.com.xp.productoperations.flow.summary.ApplicationSummaryFragment;
import br.com.xp.productoperations.flow.summary.InvestmentSummary;
import br.com.xp.productoperations.flow.summary.SummaryCallback;
import br.com.xp.productoperations.flow.valueSelector.presentation.ValuePickerCallback;
import br.com.xp.productoperations.flow.valueSelector.presentation.ValuePickerListener;
import br.com.xp.productoperations.pdfTerms.presentation.PdfTermCallback;
import br.com.xp.productoperations.pdfTerms.presentation.PdfTermsFragment;
import br.com.xp.productoperations.success.domain.model.AnalyticsPurchaseItemEvent;
import br.com.xp.productoperations.suitability.data.service.model.SuitabilityAcceptRequest;
import br.com.xp.productoperations.suitability.presentation.SuitabilityFragment;
import br.com.xp.productoperations.suitability.presentation.SuitabilityStatusCallback;
import br.com.xp.productoperations.terms.presentation.TermsContractCallback;
import br.com.xp.productoperations.terms.presentation.TermsWebViewFragment;
import br.com.xp.shared.extensions.ActivityExtensionsKt;
import br.com.xp.shared.extensions.StringExtensionsKt;
import br.com.xpinc.brands.repository.XpIncBrandsRepository;
import br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt;
import br.com.xpinc.riskgenius.config.XpRiskGeniusSdk;
import br.com.xpinc.stock.home.investment.presentation.view.InvestmentFragment$special$$inlined$appViewModel$2;
import br.com.xpinc.stock.management.R;
import com.appsamurai.storyly.exoplayer2.core.DefaultLoadControl;
import com.dynatrace.android.callback.Callback;
import com.google.android.material.internal.NavigationMenuPresenter;
import com.google.common.base.Ascii;
import com.google.firebase.dynamiclinks.DynamicLink;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.samsung.android.sdk.samsungpay.v2.AppToAppConstants;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import o.ICustomTabsService;
import o.WakelockPlusApiCompanionExternalSyntheticLambda0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000â\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0004\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 í\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\t2\u00020\n2\u00020\u000b2\u00020\f2\u00020\r2\u00020\u000e2\u00020\u000f2\u00020\u00102\u00020\u0011:\u0002í\u0001B\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010V\u001a\u00020W2\b\u0010X\u001a\u0004\u0018\u00010YH\u0014J\u0010\u0010Z\u001a\u00020\u00152\u0006\u0010[\u001a\u00020\u0015H\u0002J\u0010\u0010\\\u001a\u00020W2\u0006\u0010H\u001a\u00020IH\u0016J\b\u0010]\u001a\u00020WH\u0016J\b\u0010^\u001a\u00020WH\u0016J\b\u0010_\u001a\u00020WH\u0016J\u0018\u0010`\u001a\u00020W2\u0006\u0010a\u001a\u00020b2\u0006\u0010c\u001a\u00020\u0015H\u0016J&\u0010d\u001a\u00020W2\b\b\u0001\u0010e\u001a\u00020f2\b\b\u0001\u0010g\u001a\u00020\u00152\b\b\u0002\u0010h\u001a\u00020KH\u0004J\u0010\u0010i\u001a\u00020W2\u0006\u0010j\u001a\u00020\u0015H\u0016J\u0018\u0010k\u001a\u00020W2\u0006\u0010l\u001a\u00020N2\u0006\u0010m\u001a\u00020nH\u0016J \u0010o\u001a\u00020W2\u0006\u0010p\u001a\u00020K2\u0006\u0010q\u001a\u00020N2\u0006\u0010m\u001a\u00020nH\u0016J\u0010\u0010r\u001a\u00020W2\u0006\u0010s\u001a\u00020NH\u0016J\u0018\u0010t\u001a\u00020W2\u0006\u0010u\u001a\u00020\u00152\u0006\u0010v\u001a\u00020KH\u0016J\u0018\u0010w\u001a\u00020W2\u0006\u0010u\u001a\u00020\u00152\u0006\u0010x\u001a\u00020yH\u0016J\u0010\u0010z\u001a\u00020W2\u0006\u0010{\u001a\u00020\u0015H\u0016J\b\u0010|\u001a\u00020WH\u0016J\b\u0010}\u001a\u00020WH\u0016J\b\u0010~\u001a\u00020WH\u0016J\u0011\u0010\u007f\u001a\u00020W2\u0007\u0010\u0080\u0001\u001a\u00020\u0015H\u0016J\t\u0010\u0081\u0001\u001a\u00020WH\u0016J\t\u0010\u0082\u0001\u001a\u00020WH\u0016J\u0012\u0010\u0083\u0001\u001a\u00020W2\u0007\u0010\u0080\u0001\u001a\u00020\u0015H\u0016J\u001b\u0010\u0084\u0001\u001a\u00020W2\b\u0010\u0085\u0001\u001a\u00030\u0086\u00012\u0006\u0010l\u001a\u00020NH\u0016J\t\u0010\u0087\u0001\u001a\u00020WH\u0016J\t\u0010\u0088\u0001\u001a\u00020WH\u0016J\t\u0010\u0089\u0001\u001a\u00020WH\u0016J\u0012\u0010\u008a\u0001\u001a\u00020W2\u0007\u0010\u008b\u0001\u001a\u00020KH\u0016J\t\u0010\u008c\u0001\u001a\u00020WH\u0016J\t\u0010\u008d\u0001\u001a\u00020WH\u0016J\t\u0010\u008e\u0001\u001a\u00020WH\u0016J<\u0010\u008f\u0001\u001a\u00020W2\b\u0010\u0090\u0001\u001a\u00030\u0091\u00012\u0007\u0010\u0092\u0001\u001a\u00020N2\t\u0010\u0093\u0001\u001a\u0004\u0018\u00010\u00152\u0007\u0010\u0094\u0001\u001a\u00020\u00152\n\u0010\u0095\u0001\u001a\u0005\u0018\u00010\u0096\u0001H\u0016J/\u0010\u0097\u0001\u001a\u00020W2\b\u0010\u0098\u0001\u001a\u00030\u0099\u00012\u0007\u0010\u009a\u0001\u001a\u00020\u001e2\b\u0010P\u001a\u0004\u0018\u00010\u00152\u0007\u0010\u009b\u0001\u001a\u00020\u0015H\u0016J\u0013\u0010\u009c\u0001\u001a\u00020W2\b\u0010\u009d\u0001\u001a\u00030\u009e\u0001H\u0016J7\u0010\u009f\u0001\u001a\u00020W2\u0007\u0010 \u0001\u001a\u00020\u00152\u0007\u0010¡\u0001\u001a\u00020\u00152\u0007\u0010¢\u0001\u001a\u00020N2\u0006\u0010c\u001a\u00020\u00152\t\u0010£\u0001\u001a\u0004\u0018\u00010\u0015H\u0016J)\u0010¤\u0001\u001a\u00020W2\u0015\u0010¥\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u00150¦\u00010¦\u00012\u0007\u0010§\u0001\u001a\u00020\u0015H\u0016J$\u0010¨\u0001\u001a\u00020W2\u0007\u0010©\u0001\u001a\u00020\u00152\u0007\u0010ª\u0001\u001a\u00020\u00152\u0007\u0010«\u0001\u001a\u00020KH\u0016J9\u0010¬\u0001\u001a\u00020W2\b\u0010\u00ad\u0001\u001a\u00030®\u00012\u0007\u0010«\u0001\u001a\u00020K2\u0007\u0010\u009b\u0001\u001a\u00020\u00152\t\u0010¯\u0001\u001a\u0004\u0018\u00010\u00152\u0007\u0010°\u0001\u001a\u00020KH\u0016J\u0012\u0010±\u0001\u001a\u00020W2\u0007\u0010²\u0001\u001a\u00020\u001eH\u0016J/\u0010³\u0001\u001a\u00020W2\u0007\u0010´\u0001\u001a\u00020\u00152\u0007\u0010\u0080\u0001\u001a\u00020\u00152\t\u0010\u009b\u0001\u001a\u0004\u0018\u00010\u00152\u0007\u0010«\u0001\u001a\u00020KH\u0016J-\u0010µ\u0001\u001a\u00020W2\u0007\u0010´\u0001\u001a\u00020\u00152\u0007\u0010\u0080\u0001\u001a\u00020\u00152\u0007\u0010\u009b\u0001\u001a\u00020\u00152\u0007\u0010«\u0001\u001a\u00020KH\u0016J$\u0010¶\u0001\u001a\u00020W2\u0006\u0010D\u001a\u00020N2\u0007\u0010·\u0001\u001a\u00020N2\b\u0010\u0090\u0001\u001a\u00030\u0091\u0001H\u0016J#\u0010¸\u0001\u001a\u00020W2\u000f\u0010¹\u0001\u001a\n\u0012\u0005\u0012\u00030º\u00010¦\u00012\u0007\u0010«\u0001\u001a\u00020KH\u0016J\u0012\u0010»\u0001\u001a\u00020W2\u0007\u0010¼\u0001\u001a\u00020\u0015H\u0016J\u0012\u0010½\u0001\u001a\u00020W2\u0007\u0010¾\u0001\u001a\u00020\u0015H\u0016J\u0012\u0010¿\u0001\u001a\u00020W2\u0007\u0010À\u0001\u001a\u00020\u0015H\u0016J\t\u0010Á\u0001\u001a\u00020WH\u0016J\u0013\u0010Â\u0001\u001a\u00020W2\b\u0010\u008b\u0001\u001a\u00030Ã\u0001H\u0016J\u0012\u0010Ä\u0001\u001a\u00020W2\u0007\u0010Å\u0001\u001a\u00020\u0015H\u0016J$\u0010Æ\u0001\u001a\u00020W2\u0007\u0010\u009b\u0001\u001a\u00020\u00152\u0007\u0010À\u0001\u001a\u00020\u00152\u0007\u0010Ç\u0001\u001a\u00020\u0015H\u0016J\t\u0010È\u0001\u001a\u00020WH\u0016J\u0011\u0010É\u0001\u001a\u00020W2\u0006\u0010R\u001a\u00020\u0015H\u0016J2\u0010Ê\u0001\u001a\u00020W2\b\u0010Ë\u0001\u001a\u00030Ì\u00012\t\u0010Í\u0001\u001a\u0004\u0018\u00010\u00152\n\u0010Î\u0001\u001a\u0005\u0018\u00010Ï\u00012\u0006\u0010v\u001a\u00020KH\u0016J'\u0010Ê\u0001\u001a\u00020W2\b\u0010Ë\u0001\u001a\u00030Ð\u00012\n\u0010Î\u0001\u001a\u0005\u0018\u00010Ï\u00012\u0006\u0010v\u001a\u00020KH\u0016J'\u0010Ê\u0001\u001a\u00020W2\b\u0010Ë\u0001\u001a\u00030Ñ\u00012\n\u0010Î\u0001\u001a\u0005\u0018\u00010Ï\u00012\u0006\u0010v\u001a\u00020KH\u0016J'\u0010Ê\u0001\u001a\u00020W2\b\u0010Ë\u0001\u001a\u00030Ò\u00012\n\u0010Î\u0001\u001a\u0005\u0018\u00010Ï\u00012\u0006\u0010v\u001a\u00020KH\u0016J'\u0010Ó\u0001\u001a\u00020W2\u0007\u0010Ô\u0001\u001a\u00020\u001e2\u0007\u0010Õ\u0001\u001a\u00020\u001e2\n\u0010Ö\u0001\u001a\u0005\u0018\u00010×\u0001H\u0014J\u0011\u0010Ø\u0001\u001a\u00020W2\u0006\u0010c\u001a\u00020\u001eH\u0016J0\u0010Ù\u0001\u001a\u00020W2\b\u0010Ú\u0001\u001a\u00030Û\u00012\u000f\u0010Ü\u0001\u001a\n\u0012\u0005\u0012\u00030Ý\u00010¦\u00012\n\u0010Þ\u0001\u001a\u0005\u0018\u00010ß\u0001H\u0016J\t\u0010à\u0001\u001a\u00020WH\u0016J\t\u0010á\u0001\u001a\u00020WH\u0016J\u0012\u0010â\u0001\u001a\u00020W2\u0007\u0010¼\u0001\u001a\u00020\u0015H\u0016J\u0012\u0010ã\u0001\u001a\u00020W2\u0007\u0010¼\u0001\u001a\u00020\u0015H\u0016J\t\u0010ä\u0001\u001a\u00020WH\u0016J\t\u0010å\u0001\u001a\u00020WH\u0016J\t\u0010æ\u0001\u001a\u00020WH\u0016J\t\u0010ç\u0001\u001a\u00020WH\u0014J\u0013\u0010è\u0001\u001a\u00020K2\b\u0010é\u0001\u001a\u00030ê\u0001H\u0016J\t\u0010ë\u0001\u001a\u00020WH\u0002J\t\u0010ì\u0001\u001a\u00020WH\u0016R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0017\"\u0004\b\u001c\u0010\u0019R\u001e\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0086\u000e¢\u0006\u0010\n\u0002\u0010#\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001e\u0010$\u001a\u00020%8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001e\u0010*\u001a\u00020+8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001e\u00100\u001a\u0002018\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u001e\u00106\u001a\u0002078\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u001e\u0010<\u001a\u00020=8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\u000e\u0010B\u001a\u00020CX\u0082.¢\u0006\u0002\n\u0000R \u0010D\u001a\u0012\u0012\u0004\u0012\u00020\u00150Fj\b\u0012\u0004\u0012\u00020\u0015`EX\u0082\u0004¢\u0006\u0004\n\u0002\u0010GR\u0010\u0010H\u001a\u0004\u0018\u00010IX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020KX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u00020KX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010M\u001a\u00020NX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010O\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010P\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010Q\u001a\u00020KX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010R\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bT\u0010U\u001a\u0004\bS\u0010\u0017¨\u0006î\u0001"}, d2 = {"Lbr/com/xp/productoperations/acquisition/presentation/AcquisitionFlowActivity;", "Lbr/com/xp/base/ExpandableToolbarMvvm;", "Lbr/com/xp/productoperations/acquisition/domain/AcquisitionFlowContract$IView;", "Lbr/com/xp/productoperations/flow/valueSelector/presentation/ValuePickerCallback;", "Lbr/com/xp/productoperations/flow/dateSelector/presentation/DatePickerCallback;", "Lbr/com/xp/productoperations/suitability/presentation/SuitabilityStatusCallback;", "Lbr/com/xp/productoperations/terms/presentation/TermsContractCallback;", "Lbr/com/xp/productoperations/flow/summary/SummaryCallback;", "Lbr/com/xp/productoperations/flow/scheduledTerm/ScheduledTermCallback;", "Lbr/com/xp/productoperations/pdfTerms/presentation/PdfTermCallback;", "Lbr/com/xp/productoperations/flow/quantitySelector/presentation/QuantitySelectorCallback;", "Lbr/com/xp/productoperations/flow/errorGeneric/ErrorViewCallback;", "Lbr/com/xp/productoperations/flow/legalBlock/LegalBlockCallback;", "Lbr/com/xp/productoperations/flow/DuplicateOrderCallback;", "Lbr/com/xp/productoperations/flow/PrivateCreditTermCallback;", "Lbr/com/xp/productoperations/flow/BoundCompanyCallback;", "Lbr/com/xp/productoperations/flow/modality/ModalityCallback;", "Lbr/com/xp/productoperations/flow/base/AmountToSimulateRisk;", "<init>", "()V", "selectedInvestmentID", "", "getSelectedInvestmentID", "()Ljava/lang/String;", "setSelectedInvestmentID", "(Ljava/lang/String;)V", "selectedInvestmentName", "getSelectedInvestmentName", "setSelectedInvestmentName", "productTypes", "", "getProductTypes", "()Ljava/lang/Integer;", "setProductTypes", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "analytics", "Lbr/com/xp/productoperations/acquisition/data/AcquisitionFlowAnalytics;", "getAnalytics", "()Lbr/com/xp/productoperations/acquisition/data/AcquisitionFlowAnalytics;", "setAnalytics", "(Lbr/com/xp/productoperations/acquisition/data/AcquisitionFlowAnalytics;)V", "presenter", "Lbr/com/xp/productoperations/acquisition/domain/AcquisitionFlowContract$IPresenter;", "getPresenter", "()Lbr/com/xp/productoperations/acquisition/domain/AcquisitionFlowContract$IPresenter;", "setPresenter", "(Lbr/com/xp/productoperations/acquisition/domain/AcquisitionFlowContract$IPresenter;)V", "navigator", "Lbr/com/xp/productoperations/acquisition/domain/AcquisitionFlowNavigation;", "getNavigator", "()Lbr/com/xp/productoperations/acquisition/domain/AcquisitionFlowNavigation;", "setNavigator", "(Lbr/com/xp/productoperations/acquisition/domain/AcquisitionFlowNavigation;)V", "geniusSdk", "Lbr/com/xpinc/riskgenius/config/XpRiskGeniusSdk;", "getGeniusSdk", "()Lbr/com/xpinc/riskgenius/config/XpRiskGeniusSdk;", "setGeniusSdk", "(Lbr/com/xpinc/riskgenius/config/XpRiskGeniusSdk;)V", "brandsRepository", "Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;", "getBrandsRepository", "()Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;", "setBrandsRepository", "(Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;)V", "binding", "Lbr/com/xp/productoperations/databinding/ActivityAcquisitionBinding;", "headerValue", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "Ljava/util/ArrayList;", "productPresenter", "Lbr/com/xp/productoperations/acquisition/domain/AcquisitionFlowContract$IProductPresenter;", "showError", "", "showTotalValueButton", "previousSelectedAmount", "", "notificationId", "scheduledDate", "isElectronicSignatureBeingShown", "errorMessage", "getErrorMessage", "errorMessage$delegate", "Lkotlin/Lazy;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "getCheckoutUrl", "investmentId", "setProductPresenter", "onInitialValidationDone", "showContainerError", "showContainerInternetError", "trackPurchaseEvent", "analyticsPurchaseItemEvent", "Lbr/com/xp/productoperations/success/domain/model/AnalyticsPurchaseItemEvent;", "id", "addFragment", "fragment", "Landroidx/fragment/app/Fragment;", "fragmentTag", "animation", "removeFragment", "tag", "onValueSelected", "selectedValue", "observer", "Lbr/com/xp/productoperations/flow/valueSelector/presentation/ValuePickerListener;", "onValueChanged", "isRiskGeniusOk", "newVal", "onAmountToSimulateRiskChanged", "amount", "onDateSelected", "selectedDate", "scheduled", "onDateChanged", "param", "Lbr/com/xp/productoperations/flow/dateSelector/presentation/DateValidatorCallback;", "onSuitabilityAccepted", "suitabilityOptionKey", "onSuitabilityDone", "onSuitabilityBlocked", "onTermsAdherenceContractAccepted", "onTermsWebViewContractAccepted", "categoryValue", "onSummaryContinue", "onAcceptScheduledTermSelected", "onAcceptPdfTerms", "onQuantitySelected", "selectedQuantity", "", "onErrorButtonClick", "onLegalBlockButtonClick", "onDuplicateOrderContinueClick", "onBoundCompanyDone", "customerBoundCompany", "sendEmitterTermScreenName", "sendAccessionTermScreenName", "onAcceptPrivateCreditTerm", "inflateValuePickerFragment", "orderProductValidation", "Lbr/com/xp/productoperations/acquisition/domain/model/OrderProductValidation;", "userPosition", "footerText", "valueSelectorTitle", "multiplierList", "", "inflateDatePickerFragment", "footerInfo", "Lbr/com/xp/productoperations/acquisition/domain/model/FooterInfo;", "viewType", "title", "showPrivateCreditTerm", "privateCreditTerm", "Lbr/com/xp/productoperations/acquisition/domain/model/PrivateCreditTerm;", "inflateSuitabilityTermsFragment", "productType", "product", "value", "duration", "setupToolbar", "plusData", "", "investmentName", "inflateTermsContractFragment", "assetCode", "pageTitle", "animated", "inflateApplicationSummaryFragment", "investmentSummary", "Lbr/com/xp/productoperations/flow/summary/InvestmentSummary;", "disclaimer", "showWarranty", "inflateScheduledTermFragment", "layoutId", "inflatePDFTermsFragment", DynamicLink.Builder.KEY_LINK, "inflateWebViewTermsFragment", "inflateEditQuantityFragment", "quantitySelected", "inflateModalityFragment", "modality", "Lbr/com/xp/productoperations/acquisition/domain/model/ModalityValidation;", "inflateDigitalAccountFragment", "message", "inflateLegalBlockFragment", "bacenJud", "inflateDuplicateOrderFragment", "text", "inflateQualifiedInvestorBlockFragment", "inflateBoundCompanyFragment", "Lbr/com/xp/productoperations/acquisition/domain/model/CustomerBoundCompany;", "redirectToCheckout", "deeplink", "inflateErrorFragment", "fromFragmentTag", "showElectronicSignatureActivity", "restartAcquisitionProcess", "doOrderRequest", "orderRequest", "Lbr/com/xp/productoperations/acquisition/domain/model/FundsOrderRequest;", "productTermId", "suitabilityAcceptRequest", "Lbr/com/xp/productoperations/suitability/data/service/model/SuitabilityAcceptRequest;", "Lbr/com/xp/productoperations/acquisition/domain/model/FixedIncomeOrderRequest;", "Lbr/com/xp/productoperations/acquisition/domain/model/CoeOrderRequest;", "Lbr/com/xp/productoperations/acquisition/domain/model/TreasuryOrderRequest;", "onActivityResult", "requestCode", "resultCode", "data", "Landroid/content/Intent;", "onModalitySelected", "showCreateOrderSuccess", "successAcquisitionView", "Lbr/com/xp/productoperations/success/domain/model/SuccessViewInfo;", "signatureKeys", "Lbr/com/xp/components/keyboard/model/Key;", "operationEnum", "Lbr/com/xp/productoperations/success/presentation/ProductOperationEnum;", "userNotQualified", "userLegalBlocked", "showCreateOrderError", "showErrorMessage", "showAcceptTermError", "showSuitabilityError", "showDigitalSignatureError", "onDestroy", "onOptionsItemSelected", "item", "Landroid/view/MenuItem;", "backButtonAction", "onBackPressed", "Companion", "productoperations_ricoRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionFlowActivity extends ExpandableToolbarMvvm implements AcquisitionFlowContract.IView, ValuePickerCallback, DatePickerCallback, SuitabilityStatusCallback, TermsContractCallback, SummaryCallback, ScheduledTermCallback, PdfTermCallback, QuantitySelectorCallback, ErrorViewCallback, LegalBlockCallback, DuplicateOrderCallback, PrivateCreditTermCallback, BoundCompanyCallback, ModalityCallback, AmountToSimulateRisk {
    public static final Companion ColorUtils;
    private static char CoroutineDebuggingKt;
    private static int ICustomTabsCallbackDefault;
    private static char[] WakelockPlusApiCompanionExternalSyntheticLambda0;
    private boolean ArtificialStackFrames;
    private ActivityAcquisitionBinding ColorUtilsCompanion;
    public String IsEnabledMessage;
    private boolean Messages_gKt;
    private String ToggleMessage;
    private double WakelockPlusApi;
    private AcquisitionFlowContract.IProductPresenter WakelockPlusApiCodec;
    private boolean WakelockPlusApiCompanionExternalSyntheticLambda1;
    private String WakelockPlusApiCompanioncodec2;

    @Inject
    public AcquisitionFlowAnalytics analytics;

    @Inject
    public XpIncBrandsRepository brandsRepository;

    @Inject
    public XpRiskGeniusSdk geniusSdk;

    @Inject
    public AcquisitionFlowNavigation navigator;

    @Inject
    public AcquisitionFlowContract.IPresenter presenter;
    private static final byte[] $$h = {46, 47, 92, Ascii.DC2};
    private static final int $$i = 228;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$d = {Ascii.CAN, -89, -40, -119, -42, 46, -41, Ascii.CR, -1, -10, 7, 1, Ascii.ETB, -24, -14, 0, Ascii.DC2, -6, 2, 34, -44, 2, -3, Ascii.SI, -13, 5, -6, 1, -44, 3, -3, -3, Ascii.GS, -31, Ascii.VT, -3, -7, -38, -9, 1, 0, Ascii.SI, -13, 45, -45, 0, 3, -3};
    private static final int $$e = 127;
    private static int _BOUNDARY = 1;
    private static int _CREATION = 0;
    private static int ICustomTabsCallback = 1;
    public String FlutterError = "";
    public Integer IsEnabledMessageCompanion = 0;
    private final ArrayList<String> ToggleMessageCompanion = new ArrayList<>();
    private final Lazy WakelockPlusApiCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowActivity$$ExternalSyntheticLambda0
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessageCompanion;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            String str$r8$lambda$vYTQHjIaozsewVIHsV1RmjH8YZY;
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 1;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                str$r8$lambda$vYTQHjIaozsewVIHsV1RmjH8YZY = AcquisitionFlowActivity.$r8$lambda$vYTQHjIaozsewVIHsV1RmjH8YZY(this.FlutterError);
                int i3 = 9 / 0;
            } else {
                str$r8$lambda$vYTQHjIaozsewVIHsV1RmjH8YZY = AcquisitionFlowActivity.$r8$lambda$vYTQHjIaozsewVIHsV1RmjH8YZY(this.FlutterError);
            }
            int i4 = IsEnabledMessageCompanion + 119;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return str$r8$lambda$vYTQHjIaozsewVIHsV1RmjH8YZY;
        }
    });

    /* JADX WARN: Removed duplicated region for block: B:20:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0028  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0028 -> B:23:0x002c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$j(short r6, byte r7, byte r8) {
        /*
            int r6 = r6 * 3
            int r6 = 3 - r6
            int r7 = 120 - r7
            byte[] r0 = br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowActivity.$$h
            int r8 = r8 * 4
            int r1 = 1 - r8
            byte[] r1 = new byte[r1]
            r2 = 0
            int r8 = 0 - r8
            if (r0 != 0) goto L17
            r7 = r6
            r3 = r8
            r4 = r2
            goto L2c
        L17:
            r3 = r2
            r5 = r7
            r7 = r6
            r6 = r5
        L1b:
            byte r4 = (byte) r6
            r1[r3] = r4
            int r4 = r3 + 1
            if (r3 != r8) goto L28
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L28:
            int r7 = r7 + 1
            r3 = r0[r7]
        L2c:
            int r6 = r6 + r3
            r3 = r4
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowActivity.$$j(short, byte, byte):java.lang.String");
    }

    public static /* synthetic */ Object FlutterError(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i4;
        int i8 = ~((~i5) | i7);
        int i9 = ~(i6 | i7);
        int i10 = i8 | i9;
        int i11 = i9 | i5;
        int i12 = ~(i7 | i5);
        int i13 = i4 + i5 + i + (1577873432 * i2) + (977123338 * i3);
        int i14 = i13 * i13;
        int i15 = (((-1026819430) * i4) - 865599488) + ((-647756440) * i5) + (i10 * 189531495) + ((-189531495) * i11) + (189531495 * i12) + ((-837287936) * i) + ((-767557632) * i2) + (1290797056 * i3) + ((-539361280) * i14);
        int i16 = (i4 * (-1177406726)) + 1326046462 + (i5 * (-1177405720)) + (i10 * 503) + (i11 * AppToAppConstants.ERROR_INVALID_CARDINPUT) + (i12 * 503) + (i * (-1177406223)) + (i2 * 1546282648) + (i3 * (-1884272278)) + (i14 * 70909952);
        switch (i15 + (i16 * i16 * 451280896)) {
            case 1:
                return IsEnabledMessage(objArr);
            case 2:
                return ColorUtilsCompanion(objArr);
            case 3:
                return ColorUtils(objArr);
            case 4:
                return IsEnabledMessageCompanion(objArr);
            case 5:
                AcquisitionFlowActivity acquisitionFlowActivity = (AcquisitionFlowActivity) objArr[0];
                InvestmentSummary investmentSummary = (InvestmentSummary) objArr[1];
                String str = (String) objArr[2];
                String str2 = (String) objArr[3];
                boolean zBooleanValue = ((Boolean) objArr[4]).booleanValue();
                int i17 = 2 % 2;
                int i18 = _CREATION + 87;
                ICustomTabsCallback = i18 % 128;
                int i19 = i18 % 2;
                Intrinsics.checkNotNullParameter(investmentSummary, "");
                Intrinsics.checkNotNullParameter(str, "");
                acquisitionFlowActivity.ColorUtilsCompanion(ApplicationSummaryFragment.Companion.newInstance$default(ApplicationSummaryFragment.INSTANCE, investmentSummary, acquisitionFlowActivity.ToggleMessageCompanion, str, str2, zBooleanValue, null, 32, null), "ApplicationSummaryFragment");
                acquisitionFlowActivity.getAnalytics().Messages_gKt(acquisitionFlowActivity);
                int i20 = ICustomTabsCallback + 31;
                _CREATION = i20 % 128;
                int i21 = i20 % 2;
                return null;
            case 6:
                return ToggleMessage(objArr);
            case 7:
                return ToggleMessageCompanion(objArr);
            case 8:
                return WakelockPlusApi(objArr);
            case 9:
                return WakelockPlusApiCompanion(objArr);
            case 10:
                return Messages_gKt(objArr);
            case 11:
                return WakelockPlusApiCompanionExternalSyntheticLambda1(objArr);
            case 12:
                return ArtificialStackFrames(objArr);
            case 13:
                return WakelockPlusApiCodec(objArr);
            case 14:
                return WakelockPlusApiCompanionExternalSyntheticLambda0(objArr);
            default:
                return FlutterError(objArr);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0025  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0025 -> B:23:0x002a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void c(byte r7, int r8, int r9, java.lang.Object[] r10) {
        /*
            int r9 = r9 + 4
            int r7 = r7 * 3
            int r7 = r7 + 67
            byte[] r0 = br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowActivity.$$d
            int r8 = r8 + 10
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L13
            r7 = r8
            r3 = r9
            r5 = r2
            goto L2a
        L13:
            r3 = r2
        L14:
            int r9 = r9 + 1
            byte r4 = (byte) r7
            int r5 = r3 + 1
            r1[r3] = r4
            if (r5 != r8) goto L25
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            r10[r2] = r7
            return
        L25:
            r3 = r0[r9]
            r6 = r3
            r3 = r9
            r9 = r6
        L2a:
            int r9 = -r9
            int r7 = r7 + r9
            r9 = r3
            r3 = r5
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowActivity.c(byte, int, int, java.lang.Object[]):void");
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jj\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u00052\b\b\u0002\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u0010 \u001a\u00020\u00052\b\b\u0002\u0010!\u001a\u00020\"2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0086T¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lbr/com/xp/productoperations/acquisition/presentation/AcquisitionFlowActivity$Companion;", "", "<init>", "()V", "BUNDLE_INVESTMENT", "", "BUNDLE_INVESTMENT_NAME", "BUNDLE_PRODUCTYPE", "BUNDLE_SHOW_ERROR", "BUNDLE_ERROR_MESSAGE", "BUNDLE_SCHEDULED_DATE", "BUNDLE_PREVIOUS_SELECTED_AMOUNT", "BUNDLE_FROM_NOTIFICATION_ID", "BUNDLE_RISK", "QUERY_PARAM_ENDPOINT", "CHECKOUT_ENDPOINT", "FIXED_INCOME_CHECKOUT_ENDPOINT", "TREASURY_CHECKOUT_ENDPOINT", "QUERY_PARAM_CHECKOUT_TYPE", "CHECKOUT_TYPE", "BUNDLE_RETURN_VALUE", "requestCodeElectronicSignature", "", "newInstance", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "investmentId", "productTypes", "investmentName", "showError", "", "errorMessage", "previousAmount", "", "notificationId", "scheduledDate", "risk", "productoperations_ricoRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        public static /* synthetic */ Intent newInstance$default(Companion companion, Context context, String str, int i, String str2, boolean z, String str3, double d, String str4, String str5, String str6, int i2, Object obj) {
            double d2;
            String str7;
            String str8;
            String str9;
            int i3 = 2 % 2;
            boolean z2 = (i2 & 16) != 0 ? false : z;
            String str10 = (i2 & 32) != 0 ? "Desculpe, estamos com uma instabilidade no momento e não foi possível completar a operação. Tente novamente mais tarde" : str3;
            if ((i2 & 64) != 0) {
                int i4 = ColorUtils + 101;
                IsEnabledMessageCompanion = i4 % 128;
                d2 = i4 % 2 != 0 ? 1.0d : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
            } else {
                d2 = d;
            }
            if ((i2 & 128) != 0) {
                int i5 = IsEnabledMessageCompanion + 103;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                str7 = null;
            } else {
                str7 = str4;
            }
            if ((i2 & 256) != 0) {
                int i7 = ColorUtils + 77;
                IsEnabledMessageCompanion = i7 % 128;
                int i8 = i7 % 2;
                str8 = null;
            } else {
                str8 = str5;
            }
            if ((i2 & 512) != 0) {
                int i9 = IsEnabledMessageCompanion + 1;
                ColorUtils = i9 % 128;
                int i10 = i9 % 2;
                str9 = null;
            } else {
                str9 = str6;
            }
            return ColorUtils(context, str, i, str2, z2, str10, d2, str7, str8, str9);
        }

        private static Intent ColorUtils(Context context, String str, int i, String str2, boolean z, String str3, double d, String str4, String str5, String str6) {
            int i2 = 2 % 2;
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            Intrinsics.checkNotNullParameter(str3, "");
            Intent intentPutExtra = new Intent(context, (Class<?>) AcquisitionFlowActivity.class).putExtra("investment", str).putExtra("productType", i).putExtra("showError", z).putExtra("showErrorMessage", str3).putExtra("investment_name", str2).putExtra("BUNDLE_SCHEDULED_DATE", str5).putExtra("previous_selected_amount", d).putExtra("from_notification_id", str4).putExtra("risk", str6);
            Intrinsics.checkNotNullExpressionValue(intentPutExtra, "");
            int i3 = IsEnabledMessageCompanion + 13;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            return intentPutExtra;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final AcquisitionFlowAnalytics getAnalytics() {
        int i = 2 % 2;
        AcquisitionFlowAnalytics acquisitionFlowAnalytics = this.analytics;
        if (acquisitionFlowAnalytics != null) {
            int i2 = _CREATION + 39;
            ICustomTabsCallback = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 22 / 0;
            }
            return acquisitionFlowAnalytics;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        int i4 = ICustomTabsCallback + 121;
        _CREATION = i4 % 128;
        if (i4 % 2 == 0) {
            return null;
        }
        throw null;
    }

    public final AcquisitionFlowContract.IPresenter getPresenter() {
        int i = 2 % 2;
        int i2 = _CREATION;
        int i3 = i2 + 55;
        ICustomTabsCallback = i3 % 128;
        int i4 = i3 % 2;
        AcquisitionFlowContract.IPresenter iPresenter = this.presenter;
        if (iPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i5 = i2 + 37;
        ICustomTabsCallback = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 98 / 0;
        }
        return iPresenter;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0014, code lost:
    
        if (r1 != null) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0019, code lost:
    
        if (r1 != null) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x001b, code lost:
    
        r2 = r2 + 31;
        br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowActivity._CREATION = r2 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0022, code lost:
    
        if ((r2 % 2) == 0) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0024, code lost:
    
        r0 = 44 / 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0028, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0029, code lost:
    
        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("");
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x002f, code lost:
    
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final br.com.xp.productoperations.acquisition.domain.AcquisitionFlowNavigation getNavigator() {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowActivity._CREATION
            int r1 = r1 + 15
            int r2 = r1 % 128
            br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowActivity.ICustomTabsCallback = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L17
            br.com.xp.productoperations.acquisition.domain.AcquisitionFlowNavigation r1 = r4.navigator
            r3 = 8
            int r3 = r3 / 0
            if (r1 == 0) goto L29
            goto L1b
        L17:
            br.com.xp.productoperations.acquisition.domain.AcquisitionFlowNavigation r1 = r4.navigator
            if (r1 == 0) goto L29
        L1b:
            int r2 = r2 + 31
            int r3 = r2 % 128
            br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowActivity._CREATION = r3
            int r2 = r2 % r0
            if (r2 == 0) goto L28
            r0 = 44
            int r0 = r0 / 0
        L28:
            return r1
        L29:
            java.lang.String r0 = ""
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowActivity.getNavigator():br.com.xp.productoperations.acquisition.domain.AcquisitionFlowNavigation");
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0014, code lost:
    
        if (r1 != null) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0019, code lost:
    
        if (r1 != null) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x001b, code lost:
    
        r2 = r2 + 61;
        br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowActivity.ICustomTabsCallback = r2 % 128;
        r2 = r2 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0022, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0023, code lost:
    
        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("");
        r1 = br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowActivity.ICustomTabsCallback + 105;
        br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowActivity._CREATION = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0032, code lost:
    
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final br.com.xpinc.riskgenius.config.XpRiskGeniusSdk getGeniusSdk() {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowActivity.ICustomTabsCallback
            int r1 = r1 + 109
            int r2 = r1 % 128
            br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowActivity._CREATION = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L17
            br.com.xpinc.riskgenius.config.XpRiskGeniusSdk r1 = r4.geniusSdk
            r3 = 79
            int r3 = r3 / 0
            if (r1 == 0) goto L23
            goto L1b
        L17:
            br.com.xpinc.riskgenius.config.XpRiskGeniusSdk r1 = r4.geniusSdk
            if (r1 == 0) goto L23
        L1b:
            int r2 = r2 + 61
            int r3 = r2 % 128
            br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowActivity.ICustomTabsCallback = r3
            int r2 = r2 % r0
            return r1
        L23:
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            int r1 = br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowActivity.ICustomTabsCallback
            int r1 = r1 + 105
            int r2 = r1 % 128
            br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowActivity._CREATION = r2
            int r1 = r1 % r0
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowActivity.getGeniusSdk():br.com.xpinc.riskgenius.config.XpRiskGeniusSdk");
    }

    public final XpIncBrandsRepository getBrandsRepository() {
        int i = 2 % 2;
        int i2 = _CREATION + 65;
        int i3 = i2 % 128;
        ICustomTabsCallback = i3;
        int i4 = i2 % 2;
        XpIncBrandsRepository xpIncBrandsRepository = this.brandsRepository;
        if (xpIncBrandsRepository != null) {
            int i5 = i3 + 105;
            _CREATION = i5 % 128;
            int i6 = i5 % 2;
            return xpIncBrandsRepository;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        int i7 = ICustomTabsCallback + 51;
        _CREATION = i7 % 128;
        int i8 = i7 % 2;
        return null;
    }

    private final String ICustomTabsCallbackStub() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 15;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        String str = (String) this.WakelockPlusApiCompanion.getValue();
        int i4 = _CREATION + 31;
        ICustomTabsCallback = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0027 A[PHI: r3
      0x0027: PHI (r3v2 android.content.Intent) = (r3v1 android.content.Intent), (r3v6 android.content.Intent) binds: [B:24:0x0025, B:21:0x001b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final java.lang.String FlutterError(br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowActivity r3) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowActivity._CREATION
            int r1 = r1 + 35
            int r2 = r1 % 128
            br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowActivity.ICustomTabsCallback = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 != 0) goto L1e
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            android.content.Intent r3 = r3.getIntent()
            r1 = 31
            int r1 = r1 / 0
            if (r3 == 0) goto L3e
            goto L27
        L1e:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            android.content.Intent r3 = r3.getIntent()
            if (r3 == 0) goto L3e
        L27:
            int r1 = br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowActivity.ICustomTabsCallback
            int r1 = r1 + 21
            int r2 = r1 % 128
            br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowActivity._CREATION = r2
            int r1 = r1 % r0
            android.os.Bundle r3 = r3.getExtras()
            if (r3 == 0) goto L3e
            java.lang.String r0 = "showErrorMessage"
            java.lang.String r3 = r3.getString(r0)
            if (r3 != 0) goto L40
        L3e:
            java.lang.String r3 = "Desculpe, estamos com uma instabilidade no momento e não foi possível completar a operação. Tente novamente mais tarde"
        L40:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowActivity.FlutterError(br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowActivity):java.lang.String");
    }

    private static final void ColorUtils(AcquisitionFlowActivity acquisitionFlowActivity) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 69;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(acquisitionFlowActivity, "");
        AcquisitionFlowContract.IPresenter presenter = acquisitionFlowActivity.getPresenter();
        Integer num = acquisitionFlowActivity.IsEnabledMessageCompanion;
        Intrinsics.checkNotNull(num);
        AcquisitionFlowContract.IPresenter.DefaultImpls.attachView$default(presenter, num.intValue(), acquisitionFlowActivity.IsEnabledMessage, acquisitionFlowActivity.FlutterError, null, null, null, 56, null);
        int i4 = ICustomTabsCallback + 121;
        _CREATION = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:146:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x015e A[PHI: r2
      0x015e: PHI (r2v10 android.net.Uri) = (r2v9 android.net.Uri), (r2v11 android.net.Uri) binds: [B:200:0x015c, B:197:0x0155] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // br.com.xp.base.ExpandableToolbarMvvm, br.com.xp.base.BaseActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onCreate(android.os.Bundle r17) {
        /*
            Method dump skipped, instruction units count: 826
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowActivity.onCreate(android.os.Bundle):void");
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IView
    public final void ColorUtilsCompanion(AcquisitionFlowContract.IProductPresenter iProductPresenter) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(iProductPresenter, "");
        this.WakelockPlusApiCodec = iProductPresenter;
        if (iProductPresenter != null) {
            int i2 = _CREATION + 49;
            ICustomTabsCallback = i2 % 128;
            int i3 = i2 % 2;
            iProductPresenter.IsEnabledMessageCompanion();
        }
        int i4 = ICustomTabsCallback + 67;
        _CREATION = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 30 / 0;
        }
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IView
    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 21;
        int i3 = i2 % 128;
        _CREATION = i3;
        int i4 = i2 % 2;
        AcquisitionFlowContract.IProductPresenter iProductPresenter = this.WakelockPlusApiCodec;
        if (iProductPresenter != null) {
            int i5 = i3 + 81;
            ICustomTabsCallback = i5 % 128;
            int i6 = i5 % 2;
            iProductPresenter.FlutterError();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x001b  */
    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void WakelockPlusApiCompanion() {
        /*
            r3 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowActivity.ICustomTabsCallback
            int r1 = r1 + 117
            int r2 = r1 % 128
            br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowActivity._CREATION = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L17
            br.com.xp.productoperations.databinding.ActivityAcquisitionBinding r1 = r3.ColorUtilsCompanion
            r2 = 92
            int r2 = r2 / 0
            if (r1 != 0) goto L2a
            goto L1b
        L17:
            br.com.xp.productoperations.databinding.ActivityAcquisitionBinding r1 = r3.ColorUtilsCompanion
            if (r1 != 0) goto L2a
        L1b:
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            int r1 = br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowActivity.ICustomTabsCallback
            int r1 = r1 + 113
            int r2 = r1 % 128
            br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowActivity._CREATION = r2
            int r1 = r1 % r0
            r1 = 0
        L2a:
            android.widget.ViewFlipper r0 = r1.FlutterError
            r1 = 1
            r0.setDisplayedChild(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowActivity.WakelockPlusApiCompanion():void");
    }

    private static void d(int i, char[] cArr, byte b, Object[] objArr) throws Throwable {
        int i2;
        Object obj;
        int length;
        char[] cArr2;
        int i3 = 2;
        int i4 = 2 % 2;
        WakelockPlusApiCompanionExternalSyntheticLambda0 wakelockPlusApiCompanionExternalSyntheticLambda0 = new WakelockPlusApiCompanionExternalSyntheticLambda0();
        char[] cArr3 = WakelockPlusApiCompanionExternalSyntheticLambda0;
        int i5 = 64823;
        Object obj2 = null;
        int i6 = 8;
        if (cArr3 != null) {
            int i7 = $11 + 33;
            $10 = i7 % 128;
            if (i7 % 2 != 0) {
                length = cArr3.length;
                cArr2 = new char[length];
            } else {
                length = cArr3.length;
                cArr2 = new char[length];
            }
            int i8 = 0;
            while (i8 < length) {
                int i9 = $10 + 101;
                $11 = i9 % 128;
                int i10 = i9 % i3;
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr3[i8])};
                    Object objColorUtils = ICustomTabsService.ColorUtils(115803413);
                    if (objColorUtils == null) {
                        byte b2 = (byte) 0;
                        byte b3 = (byte) (b2 + 1);
                        objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) (i5 - View.combineMeasuredStates(0, 0)), 1221 - (ViewConfiguration.getWindowTouchSlop() >> i6), (ViewConfiguration.getDoubleTapTimeout() >> 16) + 26, -44787503, false, $$j(b2, b3, (byte) (b3 - 1)), new Class[]{Integer.TYPE});
                    }
                    cArr2[i8] = ((Character) ((Method) objColorUtils).invoke(null, objArr2)).charValue();
                    i8++;
                    i3 = 2;
                    i5 = 64823;
                    i6 = 8;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }
            cArr3 = cArr2;
        }
        Object[] objArr3 = {Integer.valueOf(CoroutineDebuggingKt)};
        Object objColorUtils2 = ICustomTabsService.ColorUtils(115803413);
        if (objColorUtils2 == null) {
            byte b4 = (byte) 0;
            byte b5 = (byte) (b4 + 1);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) (View.resolveSize(0, 0) + 64823), (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 1220, (ViewConfiguration.getPressedStateDuration() >> 16) + 26, -44787503, false, $$j(b4, b5, (byte) (b5 - 1)), new Class[]{Integer.TYPE});
        }
        char cCharValue = ((Character) ((Method) objColorUtils2).invoke(null, objArr3)).charValue();
        char[] cArr4 = new char[i];
        if (i % 2 != 0) {
            i2 = i - 1;
            cArr4[i2] = (char) (cArr[i2] - b);
        } else {
            i2 = i;
        }
        if (i2 > 1) {
            int i11 = $11 + 115;
            $10 = i11 % 128;
            if (i11 % 2 != 0) {
                wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion = 1;
            } else {
                wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion = 0;
            }
            while (wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion < i2) {
                int i12 = $10 + 123;
                $11 = i12 % 128;
                int i13 = i12 % 2;
                wakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError = cArr[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion];
                wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessage = cArr[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion + 1];
                if (wakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError == wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessage) {
                    int i14 = $10 + 97;
                    $11 = i14 % 128;
                    if (i14 % 2 == 0) {
                        cArr4[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion] = (char) (wakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError / b);
                        cArr4[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion >> 1] = (char) (wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessage << b);
                    } else {
                        cArr4[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion] = (char) (wakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError - b);
                        cArr4[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion + 1] = (char) (wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessage - b);
                    }
                    obj = obj2;
                } else {
                    Object[] objArr4 = {wakelockPlusApiCompanionExternalSyntheticLambda0, wakelockPlusApiCompanionExternalSyntheticLambda0, Integer.valueOf(cCharValue), wakelockPlusApiCompanionExternalSyntheticLambda0, wakelockPlusApiCompanionExternalSyntheticLambda0, Integer.valueOf(cCharValue), wakelockPlusApiCompanionExternalSyntheticLambda0, wakelockPlusApiCompanionExternalSyntheticLambda0, Integer.valueOf(cCharValue), wakelockPlusApiCompanionExternalSyntheticLambda0, wakelockPlusApiCompanionExternalSyntheticLambda0, Integer.valueOf(cCharValue), wakelockPlusApiCompanionExternalSyntheticLambda0};
                    Object objColorUtils3 = ICustomTabsService.ColorUtils(870301042);
                    if (objColorUtils3 == null) {
                        objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getMinimumFlingVelocity() >> 16), 133 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 23, -932437834, false, "v", new Class[]{Object.class, Object.class, Integer.TYPE, Object.class, Object.class, Integer.TYPE, Object.class, Object.class, Integer.TYPE, Object.class, Object.class, Integer.TYPE, Object.class});
                    }
                    if (((Integer) ((Method) objColorUtils3).invoke(null, objArr4)).intValue() == wakelockPlusApiCompanionExternalSyntheticLambda0.WakelockPlusApiCompanion) {
                        int i15 = $11 + 83;
                        $10 = i15 % 128;
                        int i16 = i15 % 2;
                        Object[] objArr5 = {wakelockPlusApiCompanionExternalSyntheticLambda0, wakelockPlusApiCompanionExternalSyntheticLambda0, Integer.valueOf(cCharValue), Integer.valueOf(cCharValue), wakelockPlusApiCompanionExternalSyntheticLambda0, wakelockPlusApiCompanionExternalSyntheticLambda0, Integer.valueOf(cCharValue), Integer.valueOf(cCharValue), wakelockPlusApiCompanionExternalSyntheticLambda0, Integer.valueOf(cCharValue), wakelockPlusApiCompanionExternalSyntheticLambda0};
                        Object objColorUtils4 = ICustomTabsService.ColorUtils(-884257853);
                        if (objColorUtils4 == null) {
                            byte b6 = (byte) 0;
                            byte b7 = b6;
                            objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (19931 - Color.argb(0, 0, 0, 0)), 400 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), 29 - MotionEvent.axisFromString(""), 821614087, false, $$j(b6, b7, b7), new Class[]{Object.class, Object.class, Integer.TYPE, Integer.TYPE, Object.class, Object.class, Integer.TYPE, Integer.TYPE, Object.class, Integer.TYPE, Object.class});
                        }
                        obj = null;
                        int iIntValue = ((Integer) ((Method) objColorUtils4).invoke(null, objArr5)).intValue();
                        int i17 = (wakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils * cCharValue) + wakelockPlusApiCompanionExternalSyntheticLambda0.WakelockPlusApiCompanion;
                        cArr4[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion] = cArr3[iIntValue];
                        cArr4[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion + 1] = cArr3[i17];
                        int i18 = $11 + 111;
                        $10 = i18 % 128;
                        int i19 = i18 % 2;
                    } else {
                        obj = null;
                        if (wakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtilsCompanion == wakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils) {
                            int i20 = $10 + 59;
                            $11 = i20 % 128;
                            int i21 = i20 % 2;
                            wakelockPlusApiCompanionExternalSyntheticLambda0.ToggleMessageCompanion = ((wakelockPlusApiCompanionExternalSyntheticLambda0.ToggleMessageCompanion + cCharValue) - 1) % cCharValue;
                            wakelockPlusApiCompanionExternalSyntheticLambda0.WakelockPlusApiCompanion = ((wakelockPlusApiCompanionExternalSyntheticLambda0.WakelockPlusApiCompanion + cCharValue) - 1) % cCharValue;
                            int i22 = (wakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtilsCompanion * cCharValue) + wakelockPlusApiCompanionExternalSyntheticLambda0.ToggleMessageCompanion;
                            int i23 = (wakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils * cCharValue) + wakelockPlusApiCompanionExternalSyntheticLambda0.WakelockPlusApiCompanion;
                            cArr4[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion] = cArr3[i22];
                            cArr4[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion + 1] = cArr3[i23];
                        } else {
                            int i24 = (wakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtilsCompanion * cCharValue) + wakelockPlusApiCompanionExternalSyntheticLambda0.WakelockPlusApiCompanion;
                            int i25 = (wakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils * cCharValue) + wakelockPlusApiCompanionExternalSyntheticLambda0.ToggleMessageCompanion;
                            cArr4[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion] = cArr3[i24];
                            cArr4[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion + 1] = cArr3[i25];
                        }
                    }
                }
                wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion += 2;
                obj2 = obj;
            }
        }
        for (int i26 = 0; i26 < i; i26++) {
            cArr4[i26] = (char) (cArr4[i26] ^ 13722);
        }
        objArr[0] = new String(cArr4);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object FlutterError(java.lang.Object[] r4) {
        /*
            r0 = 0
            r4 = r4[r0]
            br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowActivity r4 = (br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowActivity) r4
            r1 = 2
            int r2 = r1 % r1
            int r2 = br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowActivity.ICustomTabsCallback
            int r2 = r2 + 113
            int r3 = r2 % 128
            br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowActivity._CREATION = r3
            int r2 = r2 % r1
            r3 = 0
            if (r2 == 0) goto L1c
            br.com.xp.productoperations.databinding.ActivityAcquisitionBinding r4 = r4.ColorUtilsCompanion
            r2 = 31
            int r2 = r2 / r0
            if (r4 != 0) goto L2f
            goto L20
        L1c:
            br.com.xp.productoperations.databinding.ActivityAcquisitionBinding r4 = r4.ColorUtilsCompanion
            if (r4 != 0) goto L2f
        L20:
            java.lang.String r4 = ""
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
            int r4 = br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowActivity.ICustomTabsCallback
            int r4 = r4 + 67
            int r0 = r4 % 128
            br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowActivity._CREATION = r0
            int r4 = r4 % r1
            r4 = r3
        L2f:
            android.widget.ViewFlipper r4 = r4.FlutterError
            r4.setDisplayedChild(r1)
            int r4 = br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowActivity._CREATION
            int r4 = r4 + 77
            int r0 = r4 % 128
            br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowActivity.ICustomTabsCallback = r0
            int r4 = r4 % r1
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowActivity.FlutterError(java.lang.Object[]):java.lang.Object");
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IView
    public final void ColorUtilsCompanion(AnalyticsPurchaseItemEvent analyticsPurchaseItemEvent, String str) {
        int i = 2 % 2;
        int i2 = _CREATION + 87;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(analyticsPurchaseItemEvent, "");
        Intrinsics.checkNotNullParameter(str, "");
        AcquisitionFlowAnalytics.IsEnabledMessageCompanion(-424525667, 424525668, new Object[]{getAnalytics(), analyticsPurchaseItemEvent, str}, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion());
        int i4 = ICustomTabsCallback + 53;
        _CREATION = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void addFragment$default(AcquisitionFlowActivity acquisitionFlowActivity, Fragment fragment, String str, boolean z, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = _CREATION + 53;
        ICustomTabsCallback = i3 % 128;
        int i4 = i3 % 2;
        acquisitionFlowActivity.ColorUtilsCompanion(fragment, str);
        int i5 = ICustomTabsCallback + 11;
        _CREATION = i5 % 128;
        int i6 = i5 % 2;
    }

    private void ColorUtilsCompanion(Fragment fragment, String str) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(fragment, "");
        Intrinsics.checkNotNullParameter(str, "");
        if (ActivityExtensionsKt.ColorUtilsCompanion(this)) {
            int i2 = ICustomTabsCallback + 13;
            _CREATION = i2 % 128;
            int i3 = i2 % 2;
            Object obj = null;
            if (Intrinsics.areEqual(str, "ValuePickerFragment")) {
                int i4 = ICustomTabsCallback + 115;
                _CREATION = i4 % 128;
                if (i4 % 2 != 0) {
                    ColorUtilsCompanion(str);
                    obj.hashCode();
                    throw null;
                }
                ColorUtilsCompanion(str);
            }
            BackStackRecord backStackRecord = new BackStackRecord(getSupportFragmentManager());
            int i5 = R.anim.IsEnabledMessageCompanion;
            int i6 = R.anim.FlutterError;
            int i7 = R.anim.FlutterError;
            int i8 = R.anim.FlutterError;
            backStackRecord.WakelockPlusApiCompanionExternalSyntheticLambda1 = i5;
            backStackRecord.WakelockPlusApiCompanionExternalSyntheticLambda0 = i6;
            backStackRecord.ICustomTabsCallback = i7;
            backStackRecord._BOUNDARY = i8;
            backStackRecord.ColorUtils(R.id.IEngagementSignalsCallback_Parcel, fragment, str, 1);
            if (!backStackRecord.ToggleMessage) {
                throw new IllegalStateException("This FragmentTransaction is not allowed to be added to the back stack.");
            }
            backStackRecord.ColorUtils = true;
            backStackRecord.ArtificialStackFrames = null;
            int i9 = ICustomTabsCallback + 29;
            _CREATION = i9 % 128;
            int i10 = i9 % 2;
            backStackRecord.FlutterError();
        }
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IView
    public final void ColorUtilsCompanion(String str) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 37;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Fragment fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag(str);
        if (fragmentFindFragmentByTag != null) {
            new BackStackRecord(getSupportFragmentManager()).ColorUtils(fragmentFindFragmentByTag).FlutterError();
            int i4 = ICustomTabsCallback + 69;
            _CREATION = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    @Override // br.com.xp.productoperations.flow.valueSelector.presentation.ValuePickerCallback
    public final void IsEnabledMessageCompanion(double d, ValuePickerListener valuePickerListener) {
        int i = 2 % 2;
        int i2 = _CREATION + 95;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(valuePickerListener, "");
        AcquisitionFlowContract.IProductPresenter iProductPresenter = this.WakelockPlusApiCodec;
        if (iProductPresenter != null) {
            int i4 = _CREATION + 81;
            ICustomTabsCallback = i4 % 128;
            int i5 = i4 % 2;
            iProductPresenter.FlutterError(d);
            int i6 = ICustomTabsCallback + 71;
            _CREATION = i6 % 128;
            int i7 = i6 % 2;
        }
        int i8 = ICustomTabsCallback + 93;
        _CREATION = i8 % 128;
        int i9 = i8 % 2;
    }

    @Override // br.com.xp.productoperations.flow.valueSelector.presentation.ValuePickerCallback, br.com.xp.productoperations.flow.quantitySelector.presentation.QuantitySelectorCallback
    public final void ColorUtilsCompanion(boolean z, double d, ValuePickerListener valuePickerListener) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(valuePickerListener, "");
        AcquisitionFlowContract.IProductPresenter iProductPresenter = this.WakelockPlusApiCodec;
        if (iProductPresenter != null) {
            int i2 = ICustomTabsCallback + 115;
            _CREATION = i2 % 128;
            int i3 = i2 % 2;
            iProductPresenter.ColorUtils(z, d, valuePickerListener);
            if (i3 != 0) {
                throw null;
            }
        }
        int i4 = ICustomTabsCallback + 85;
        _CREATION = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 93 / 0;
        }
    }

    @Override // br.com.xp.productoperations.flow.base.AmountToSimulateRisk
    public final void ColorUtils(double d) {
        int i = 2 % 2;
        AcquisitionFlowContract.IProductPresenter iProductPresenter = this.WakelockPlusApiCodec;
        if (iProductPresenter != null) {
            int i2 = _CREATION + 25;
            ICustomTabsCallback = i2 % 128;
            int i3 = i2 % 2;
            iProductPresenter.ColorUtilsCompanion(d);
            if (i3 == 0) {
                throw null;
            }
            int i4 = _CREATION + 79;
            ICustomTabsCallback = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    @Override // br.com.xp.productoperations.flow.dateSelector.presentation.DatePickerCallback
    public final void IsEnabledMessage(String str, boolean z) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 45;
        _CREATION = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(str, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(str, "");
        AcquisitionFlowContract.IProductPresenter iProductPresenter = this.WakelockPlusApiCodec;
        if (iProductPresenter != null) {
            iProductPresenter.ColorUtilsCompanion(str, z);
        }
        int i3 = ICustomTabsCallback + 61;
        _CREATION = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    @Override // br.com.xp.productoperations.flow.dateSelector.presentation.DatePickerCallback
    public final void ColorUtils(String str, DateValidatorCallback dateValidatorCallback) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(dateValidatorCallback, "");
        AcquisitionFlowContract.IProductPresenter iProductPresenter = this.WakelockPlusApiCodec;
        if (iProductPresenter != null) {
            int i2 = ICustomTabsCallback + 71;
            _CREATION = i2 % 128;
            int i3 = i2 % 2;
            iProductPresenter.ColorUtilsCompanion(str, dateValidatorCallback);
            if (i3 != 0) {
                throw null;
            }
        }
        int i4 = ICustomTabsCallback + 45;
        _CREATION = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanion(Object[] objArr) {
        AcquisitionFlowActivity acquisitionFlowActivity = (AcquisitionFlowActivity) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        int i2 = _CREATION + 53;
        ICustomTabsCallback = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(str, "");
            AcquisitionFlowContract.IProductPresenter iProductPresenter = acquisitionFlowActivity.WakelockPlusApiCodec;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(str, "");
        AcquisitionFlowContract.IProductPresenter iProductPresenter2 = acquisitionFlowActivity.WakelockPlusApiCodec;
        if (iProductPresenter2 != null) {
            iProductPresenter2.ColorUtils(str);
        }
        int i3 = ICustomTabsCallback + 43;
        _CREATION = i3 % 128;
        int i4 = i3 % 2;
        return null;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanionExternalSyntheticLambda0(Object[] objArr) {
        int i = 2 % 2;
        AcquisitionFlowContract.IProductPresenter iProductPresenter = ((AcquisitionFlowActivity) objArr[0]).WakelockPlusApiCodec;
        if (iProductPresenter != null) {
            int i2 = ICustomTabsCallback + 39;
            _CREATION = i2 % 128;
            int i3 = i2 % 2;
            iProductPresenter.ToggleMessageCompanion();
        }
        int i4 = _CREATION + 109;
        ICustomTabsCallback = i4 % 128;
        Object obj = null;
        if (i4 % 2 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.productoperations.suitability.presentation.SuitabilityStatusCallback
    public final void ICustomTabsCallbackDefault() {
        AcquisitionFlowContract.IProductPresenter iProductPresenter;
        int i = 2 % 2;
        int i2 = ICustomTabsCallback;
        int i3 = i2 + 65;
        _CREATION = i3 % 128;
        if (i3 % 2 != 0) {
            iProductPresenter = this.WakelockPlusApiCodec;
            int i4 = 68 / 0;
            if (iProductPresenter == null) {
                return;
            }
        } else {
            iProductPresenter = this.WakelockPlusApiCodec;
            if (iProductPresenter == null) {
                return;
            }
        }
        int i5 = i2 + 109;
        _CREATION = i5 % 128;
        int i6 = i5 % 2;
        iProductPresenter.ToggleMessage();
        if (i6 != 0) {
            throw null;
        }
    }

    @Override // br.com.xp.productoperations.terms.presentation.TermsContractCallback
    public final void ICustomTabsService() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 107;
        _CREATION = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        AcquisitionFlowContract.IProductPresenter iProductPresenter = this.WakelockPlusApiCodec;
        if (iProductPresenter != null) {
            iProductPresenter.WakelockPlusApiCompanionExternalSyntheticLambda0();
            int i3 = _CREATION + 57;
            ICustomTabsCallback = i3 % 128;
            int i4 = i3 % 2;
        }
    }

    @Override // br.com.xp.productoperations.terms.presentation.TermsContractCallback
    public final void ToggleMessageCompanion(String str) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        AcquisitionFlowContract.IProductPresenter iProductPresenter = this.WakelockPlusApiCodec;
        if (iProductPresenter != null) {
            int i2 = _CREATION + 73;
            ICustomTabsCallback = i2 % 128;
            int i3 = i2 % 2;
            iProductPresenter.IsEnabledMessage(str);
            if (i3 == 0) {
                int i4 = 21 / 0;
            }
            int i5 = ICustomTabsCallback + 11;
            _CREATION = i5 % 128;
            int i6 = i5 % 2;
        }
    }

    @Override // br.com.xp.productoperations.flow.summary.SummaryCallback
    public final void ICustomTabsServiceDefault() {
        int i = 2 % 2;
        int i2 = _CREATION + 73;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionFlowContract.IProductPresenter iProductPresenter = this.WakelockPlusApiCodec;
        if (iProductPresenter != null) {
            iProductPresenter.WakelockPlusApi();
            int i4 = _CREATION + 79;
            ICustomTabsCallback = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    private static /* synthetic */ Object WakelockPlusApi(Object[] objArr) {
        AcquisitionFlowActivity acquisitionFlowActivity = (AcquisitionFlowActivity) objArr[0];
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 9;
        int i3 = i2 % 128;
        _CREATION = i3;
        int i4 = i2 % 2;
        AcquisitionFlowContract.IProductPresenter iProductPresenter = acquisitionFlowActivity.WakelockPlusApiCodec;
        if (iProductPresenter == null) {
            return null;
        }
        int i5 = i3 + 17;
        ICustomTabsCallback = i5 % 128;
        int i6 = i5 % 2;
        iProductPresenter.ColorUtils();
        int i7 = _CREATION + 59;
        ICustomTabsCallback = i7 % 128;
        int i8 = i7 % 2;
        return null;
    }

    @Override // br.com.xp.productoperations.pdfTerms.presentation.PdfTermCallback
    public final void ToggleMessage(String str) {
        int i = 2 % 2;
        int i2 = _CREATION + 119;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        AcquisitionFlowContract.IProductPresenter iProductPresenter = this.WakelockPlusApiCodec;
        if (iProductPresenter != null) {
            int i4 = ICustomTabsCallback + 53;
            _CREATION = i4 % 128;
            int i5 = i4 % 2;
            iProductPresenter.IsEnabledMessage(str);
        }
    }

    @Override // br.com.xp.productoperations.flow.quantitySelector.presentation.QuantitySelectorCallback
    public final void IsEnabledMessage(Number number, double d) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 71;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(number, "");
        AcquisitionFlowContract.IProductPresenter iProductPresenter = this.WakelockPlusApiCodec;
        if (iProductPresenter != null) {
            int i4 = ICustomTabsCallback + 45;
            _CREATION = i4 % 128;
            int i5 = i4 % 2;
            iProductPresenter.ColorUtilsCompanion(number, d);
            if (i5 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        AcquisitionFlowActivity acquisitionFlowActivity = (AcquisitionFlowActivity) objArr[0];
        int i = 2 % 2;
        int i2 = _CREATION + 41;
        ICustomTabsCallback = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            AcquisitionFlowContract.IProductPresenter iProductPresenter = acquisitionFlowActivity.WakelockPlusApiCodec;
            obj.hashCode();
            throw null;
        }
        AcquisitionFlowContract.IProductPresenter iProductPresenter2 = acquisitionFlowActivity.WakelockPlusApiCodec;
        if (iProductPresenter2 != null) {
            iProductPresenter2.Messages_gKt();
        }
        int i3 = ICustomTabsCallback + 33;
        _CREATION = i3 % 128;
        int i4 = i3 % 2;
        return null;
    }

    @Override // br.com.xp.productoperations.flow.legalBlock.LegalBlockCallback
    public final void _BOUNDARY() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 95;
        _CREATION = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        AcquisitionFlowContract.IProductPresenter iProductPresenter = this.WakelockPlusApiCodec;
        if (iProductPresenter != null) {
            iProductPresenter.WakelockPlusApiCompanion();
            int i3 = ICustomTabsCallback + 23;
            _CREATION = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 5 / 2;
            }
        }
        int i5 = ICustomTabsCallback + 121;
        _CREATION = i5 % 128;
        int i6 = i5 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x001b A[PHI: r2
      0x001b: PHI (r2v3 br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract$IProductPresenter) = 
      (r2v2 br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract$IProductPresenter)
      (r2v5 br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract$IProductPresenter)
     binds: [B:24:0x0019, B:21:0x0014] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // br.com.xp.productoperations.flow.DuplicateOrderCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void CoroutineDebuggingKt() {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowActivity.ICustomTabsCallback
            int r2 = r1 + 21
            int r3 = r2 % 128
            br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowActivity._CREATION = r3
            int r2 = r2 % r0
            if (r2 == 0) goto L17
            br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract$IProductPresenter r2 = r4.WakelockPlusApiCodec
            r3 = 27
            int r3 = r3 / 0
            if (r2 == 0) goto L2d
            goto L1b
        L17:
            br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract$IProductPresenter r2 = r4.WakelockPlusApiCodec
            if (r2 == 0) goto L2d
        L1b:
            int r1 = r1 + 45
            int r3 = r1 % 128
            br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowActivity._CREATION = r3
            int r1 = r1 % r0
            r2.ColorUtilsCompanion()
            if (r1 != 0) goto L28
            goto L2d
        L28:
            r0 = 0
            r0.hashCode()
            throw r0
        L2d:
            int r1 = br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowActivity.ICustomTabsCallback
            int r1 = r1 + 91
            int r2 = r1 % 128
            br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowActivity._CREATION = r2
            int r1 = r1 % r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowActivity.CoroutineDebuggingKt():void");
    }

    @Override // br.com.xp.productoperations.flow.BoundCompanyCallback
    public final void ColorUtilsCompanion(boolean z) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 51;
        _CREATION = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        AcquisitionFlowContract.IProductPresenter iProductPresenter = this.WakelockPlusApiCodec;
        if (iProductPresenter != null) {
            iProductPresenter.ColorUtilsCompanion(z);
        }
        int i3 = ICustomTabsCallback + 109;
        _CREATION = i3 % 128;
        if (i3 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IView
    public final void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 17;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        getAnalytics();
        AcquisitionFlowActivity acquisitionFlowActivity = this;
        if (i3 == 0) {
            AcquisitionFlowAnalytics.ColorUtils(acquisitionFlowActivity);
        } else {
            AcquisitionFlowAnalytics.ColorUtils(acquisitionFlowActivity);
            int i4 = 84 / 0;
        }
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IView
    public final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = _CREATION + 63;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        getAnalytics();
        if (i3 == 0) {
            AcquisitionFlowAnalytics.ColorUtilsCompanion((AppCompatActivity) this);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        AcquisitionFlowAnalytics.ColorUtilsCompanion((AppCompatActivity) this);
        int i4 = ICustomTabsCallback + 115;
        _CREATION = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 15 / 0;
        }
    }

    @Override // br.com.xp.productoperations.flow.PrivateCreditTermCallback
    public final void WakelockPlusApiCompanionExternalSyntheticLambda1() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 91;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionFlowContract.IProductPresenter iProductPresenter = this.WakelockPlusApiCodec;
        if (iProductPresenter != null) {
            iProductPresenter.IsEnabledMessage();
            int i4 = _CREATION + 115;
            ICustomTabsCallback = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0067  */
    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void IsEnabledMessage(br.com.xp.productoperations.acquisition.domain.model.OrderProductValidation r18, double r19, java.lang.String r21, float[] r22) {
        /*
            r17 = this;
            r6 = r17
            r0 = r18
            r1 = r21
            r2 = 2
            int r3 = r2 % r2
            int r3 = br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowActivity.ICustomTabsCallback
            int r3 = r3 + 55
            int r4 = r3 % 128
            br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowActivity._CREATION = r4
            int r3 = r3 % r2
            java.lang.String r4 = "Saldo disponível"
            java.lang.String r5 = ""
            if (r3 == 0) goto L39
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r5)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r5)
            java.util.ArrayList<java.lang.String> r3 = r6.ToggleMessageCompanion
            r3.add(r4)
            java.util.ArrayList<java.lang.String> r3 = r6.ToggleMessageCompanion
            java.lang.Double r4 = java.lang.Double.valueOf(r19)
            java.lang.String r4 = br.com.xp.shared.extensions.KotlinExtensionsKt.ColorUtilsCompanion(r4)
            r3.add(r4)
            boolean r3 = r6.WakelockPlusApiCompanionExternalSyntheticLambda1
            r4 = 8
            int r4 = r4 / 0
            if (r3 == 0) goto L55
            goto L67
        L39:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r5)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r5)
            java.util.ArrayList<java.lang.String> r3 = r6.ToggleMessageCompanion
            r3.add(r4)
            java.util.ArrayList<java.lang.String> r3 = r6.ToggleMessageCompanion
            java.lang.Double r4 = java.lang.Double.valueOf(r19)
            java.lang.String r4 = br.com.xp.shared.extensions.KotlinExtensionsKt.ColorUtilsCompanion(r4)
            r3.add(r4)
            boolean r3 = r6.WakelockPlusApiCompanionExternalSyntheticLambda1
            if (r3 != 0) goto L67
        L55:
            int r3 = br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowActivity.ICustomTabsCallback
            int r3 = r3 + 41
            int r4 = r3 % 128
            br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowActivity._CREATION = r4
            int r3 = r3 % r2
            if (r3 == 0) goto L63
            r2 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            goto L65
        L63:
            r2 = 0
        L65:
            r12 = r2
            goto L69
        L67:
            r12 = r19
        L69:
            br.com.xp.productoperations.flow.valueSelector.presentation.ValuePickerFragment$Companion r2 = br.com.xp.productoperations.flow.valueSelector.presentation.ValuePickerFragment.INSTANCE
            java.util.ArrayList<java.lang.String> r8 = r6.ToggleMessageCompanion
            boolean r9 = r6.ArtificialStackFrames
            r10 = 0
            double r2 = r6.WakelockPlusApi
            r7 = r18
            r11 = r21
            r14 = r22
            r15 = r2
            androidx.fragment.app.Fragment r1 = br.com.xp.productoperations.flow.valueSelector.presentation.ValuePickerFragment.Companion.IsEnabledMessage(r7, r8, r9, r10, r11, r12, r14, r15)
            java.lang.String r2 = "ValuePickerFragment"
            r3 = 0
            r4 = 4
            r5 = 0
            r0 = r17
            addFragment$default(r0, r1, r2, r3, r4, r5)
            br.com.xp.productoperations.acquisition.data.AcquisitionFlowAnalytics r0 = r17.getAnalytics()
            r1 = r6
            androidx.appcompat.app.AppCompatActivity r1 = (androidx.appcompat.app.AppCompatActivity) r1
            r0.IsEnabledMessageCompanion(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowActivity.IsEnabledMessage(br.com.xp.productoperations.acquisition.domain.model.OrderProductValidation, double, java.lang.String, float[]):void");
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IView
    public final void IsEnabledMessage(FooterInfo footerInfo, int i, String str, String str2) {
        int i2 = 2 % 2;
        int i3 = ICustomTabsCallback + 87;
        _CREATION = i3 % 128;
        int i4 = i3 % 2;
        Intrinsics.checkNotNullParameter(footerInfo, "");
        Intrinsics.checkNotNullParameter(str2, "");
        DatePickerFragment.Companion companion = DatePickerFragment.INSTANCE;
        addFragment$default(this, DatePickerFragment.Companion.FlutterError(this.ToggleMessageCompanion, footerInfo, i, str, str2), "DatePickerFragment", false, 4, null);
        getAnalytics().IsEnabledMessage(this);
        int i5 = _CREATION + 81;
        ICustomTabsCallback = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IView
    public final void FlutterError(PrivateCreditTerm privateCreditTerm) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 27;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(privateCreditTerm, "");
        PrivateCreditTermFragment.Companion companion = PrivateCreditTermFragment.INSTANCE;
        addFragment$default(this, PrivateCreditTermFragment.Companion.ColorUtilsCompanion(privateCreditTerm.getTitle(), privateCreditTerm.getSubtitle()), "DatePickerFragment", false, 4, null);
        int i4 = ICustomTabsCallback + 49;
        _CREATION = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IView
    public final void ColorUtilsCompanion(String str, String str2, double d, String str3, String str4) {
        int i = 2 % 2;
        int i2 = _CREATION + 55;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        SuitabilityFragment.Companion companion = SuitabilityFragment.INSTANCE;
        addFragment$default(this, SuitabilityFragment.Companion.IsEnabledMessageCompanion(str, str2, d, str3, str4), "SuitabilityFragment", false, 4, null);
        getAnalytics().FlutterError(this);
        int i4 = _CREATION + 43;
        ICustomTabsCallback = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ToggleMessageCompanion(Object[] objArr) {
        AcquisitionFlowActivity acquisitionFlowActivity = (AcquisitionFlowActivity) objArr[0];
        List<? extends List<String>> list = (List) objArr[1];
        String str = (String) objArr[2];
        int i = 2 % 2;
        int i2 = _CREATION + 119;
        ICustomTabsCallback = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(list, "");
            Intrinsics.checkNotNullParameter(str, "");
            acquisitionFlowActivity.IsEnabledMessageCompanion(list);
            acquisitionFlowActivity.a_(str);
            throw null;
        }
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(str, "");
        acquisitionFlowActivity.IsEnabledMessageCompanion(list);
        acquisitionFlowActivity.a_(str);
        int i3 = ICustomTabsCallback + 97;
        _CREATION = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 45 / 0;
        }
        return null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        TermsWebViewFragment.Companion companion;
        String str;
        String str2;
        int i;
        AcquisitionFlowActivity acquisitionFlowActivity = (AcquisitionFlowActivity) objArr[0];
        String str3 = (String) objArr[1];
        String str4 = (String) objArr[2];
        int i2 = 2 % 2;
        int i3 = _CREATION + 47;
        ICustomTabsCallback = i3 % 128;
        if (i3 % 2 == 0) {
            Intrinsics.checkNotNullParameter(str3, "");
            Intrinsics.checkNotNullParameter(str4, "");
            companion = TermsWebViewFragment.INSTANCE;
            str = null;
            str2 = null;
            i = 77;
        } else {
            Intrinsics.checkNotNullParameter(str3, "");
            Intrinsics.checkNotNullParameter(str4, "");
            companion = TermsWebViewFragment.INSTANCE;
            str = null;
            str2 = null;
            i = 6;
        }
        acquisitionFlowActivity.ColorUtilsCompanion(TermsWebViewFragment.Companion.newInstance$default(companion, str3, str, str2, str4, i, null), "TermsWebViewFragment");
        int i4 = _CREATION + 53;
        ICustomTabsCallback = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private static /* synthetic */ Object WakelockPlusApiCodec(Object[] objArr) {
        AcquisitionFlowActivity acquisitionFlowActivity = (AcquisitionFlowActivity) objArr[0];
        int iIntValue = ((Number) objArr[1]).intValue();
        int i = 2 % 2;
        int i2 = _CREATION + 3;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        ScheduledTermFragment.Companion companion = ScheduledTermFragment.INSTANCE;
        addFragment$default(acquisitionFlowActivity, ScheduledTermFragment.Companion.IsEnabledMessage(iIntValue), "ScheduledTermFragment", false, 4, null);
        int i4 = ICustomTabsCallback + 11;
        _CREATION = i4 % 128;
        if (i4 % 2 == 0) {
            return null;
        }
        throw null;
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IView
    public final void ColorUtils(String str, String str2, String str3) {
        int i = 2 % 2;
        int i2 = _CREATION + 3;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        PdfTermsFragment.Companion companion = PdfTermsFragment.INSTANCE;
        ColorUtilsCompanion(PdfTermsFragment.Companion.IsEnabledMessageCompanion(str, str2, str3), "PdfTermsFragment");
        int i4 = _CREATION + 47;
        ICustomTabsCallback = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 19 / 0;
        }
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IView
    public final void IsEnabledMessageCompanion(String str, String str2, String str3) {
        TermsWebViewFragment termsWebViewFragmentNewInstance$default;
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 115;
        _CREATION = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            Intrinsics.checkNotNullParameter(str3, "");
            termsWebViewFragmentNewInstance$default = TermsWebViewFragment.Companion.newInstance$default(TermsWebViewFragment.INSTANCE, null, str, str2, str3, 1, null);
        } else {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            Intrinsics.checkNotNullParameter(str3, "");
            termsWebViewFragmentNewInstance$default = TermsWebViewFragment.Companion.newInstance$default(TermsWebViewFragment.INSTANCE, null, str, str2, str3, 1, null);
        }
        ColorUtilsCompanion(termsWebViewFragmentNewInstance$default, "TermsWebViewFragment");
        int i3 = ICustomTabsCallback + 11;
        _CREATION = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IView
    public final void ColorUtilsCompanion(double d, double d2, OrderProductValidation orderProductValidation) {
        AcquisitionFlowAnalytics analytics;
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 115;
        _CREATION = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(orderProductValidation, "");
            addFragment$default(this, QuantitySelectorFragment.Companion.newInstance$default(QuantitySelectorFragment.INSTANCE, d, d2, orderProductValidation, null, null, 106, null), "QuantitySelectorFragment", false, 4, null);
            analytics = getAnalytics();
        } else {
            Intrinsics.checkNotNullParameter(orderProductValidation, "");
            addFragment$default(this, QuantitySelectorFragment.Companion.newInstance$default(QuantitySelectorFragment.INSTANCE, d, d2, orderProductValidation, null, null, 24, null), "QuantitySelectorFragment", false, 4, null);
            analytics = getAnalytics();
        }
        analytics.IsEnabledMessageCompanion(this);
        int i3 = _CREATION + 65;
        ICustomTabsCallback = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IView
    public final void IsEnabledMessage(List<ModalityValidation> list) {
        int i = 2 % 2;
        int i2 = _CREATION + 49;
        ICustomTabsCallback = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(list, "");
            ModalityFragment.Companion companion = ModalityFragment.INSTANCE;
            ColorUtilsCompanion(ModalityFragment.Companion.IsEnabledMessageCompanion(list), "ModalityFragment");
            int i3 = 23 / 0;
        } else {
            Intrinsics.checkNotNullParameter(list, "");
            ModalityFragment.Companion companion2 = ModalityFragment.INSTANCE;
            ColorUtilsCompanion(ModalityFragment.Companion.IsEnabledMessageCompanion(list), "ModalityFragment");
        }
        int i4 = ICustomTabsCallback + 101;
        _CREATION = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IView
    public final void ColorUtils(String str) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 89;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        DigitalAccountFragment.Companion companion = DigitalAccountFragment.INSTANCE;
        addFragment$default(this, DigitalAccountFragment.Companion.ColorUtils(str), "DigitalAccountFragment", false, 4, null);
        int i4 = ICustomTabsCallback + 77;
        _CREATION = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IView
    public final void IsEnabledMessage(String str) {
        LegalBlockFragment legalBlockFragmentIsEnabledMessageCompanion;
        String str2;
        boolean z;
        int i;
        int i2 = 2 % 2;
        int i3 = ICustomTabsCallback + 123;
        _CREATION = i3 % 128;
        if (i3 % 2 != 0) {
            Intrinsics.checkNotNullParameter(str, "");
            LegalBlockFragment.Companion companion = LegalBlockFragment.INSTANCE;
            legalBlockFragmentIsEnabledMessageCompanion = LegalBlockFragment.Companion.IsEnabledMessageCompanion(str);
            str2 = "LegalBlockFragment";
            z = true;
            i = 5;
        } else {
            Intrinsics.checkNotNullParameter(str, "");
            LegalBlockFragment.Companion companion2 = LegalBlockFragment.INSTANCE;
            legalBlockFragmentIsEnabledMessageCompanion = LegalBlockFragment.Companion.IsEnabledMessageCompanion(str);
            str2 = "LegalBlockFragment";
            z = false;
            i = 4;
        }
        addFragment$default(this, legalBlockFragmentIsEnabledMessageCompanion, str2, z, i, null);
        int i4 = _CREATION + 79;
        ICustomTabsCallback = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IView
    public final void FlutterError(String str) {
        int i = 2 % 2;
        int i2 = _CREATION + 105;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        DuplicateOrderFragment.Companion companion = DuplicateOrderFragment.INSTANCE;
        addFragment$default(this, DuplicateOrderFragment.Companion.ColorUtilsCompanion(str), "LegalBlockFragment", false, 4, null);
        int i4 = _CREATION + 57;
        ICustomTabsCallback = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IView
    public final void ColorUtils() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 107;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        ErrorFragment.Companion companion = ErrorFragment.INSTANCE;
        String string = getString(R.string.FlutterError);
        Intrinsics.checkNotNullExpressionValue(string, "");
        String string2 = getString(R.string.WakelockPlusApiCompanion, getBrandsRepository().FlutterError());
        Intrinsics.checkNotNullExpressionValue(string2, "");
        addFragment$default(this, ErrorFragment.Companion.ColorUtils(string, string2), "ErrorFragment", false, 4, null);
        int i4 = ICustomTabsCallback + 45;
        _CREATION = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        AcquisitionFlowActivity acquisitionFlowActivity = (AcquisitionFlowActivity) objArr[0];
        CustomerBoundCompany customerBoundCompany = (CustomerBoundCompany) objArr[1];
        int i = 2 % 2;
        int i2 = _CREATION + 25;
        ICustomTabsCallback = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(customerBoundCompany, "");
            BoundCompanyFragment.Companion companion = BoundCompanyFragment.INSTANCE;
            addFragment$default(acquisitionFlowActivity, BoundCompanyFragment.Companion.IsEnabledMessageCompanion(customerBoundCompany), "BoundCompanyFragment", true, 2, null);
            AcquisitionFlowAnalytics.IsEnabledMessageCompanion(197684094, -197684092, new Object[]{acquisitionFlowActivity.getAnalytics(), acquisitionFlowActivity}, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion());
        } else {
            Intrinsics.checkNotNullParameter(customerBoundCompany, "");
            BoundCompanyFragment.Companion companion2 = BoundCompanyFragment.INSTANCE;
            addFragment$default(acquisitionFlowActivity, BoundCompanyFragment.Companion.IsEnabledMessageCompanion(customerBoundCompany), "BoundCompanyFragment", false, 4, null);
            AcquisitionFlowAnalytics.IsEnabledMessageCompanion(197684094, -197684092, new Object[]{acquisitionFlowActivity.getAnalytics(), acquisitionFlowActivity}, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion());
        }
        int i3 = _CREATION + 17;
        ICustomTabsCallback = i3 % 128;
        int i4 = i3 % 2;
        return null;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanionExternalSyntheticLambda1(Object[] objArr) {
        AcquisitionFlowActivity acquisitionFlowActivity = (AcquisitionFlowActivity) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        int i2 = _CREATION + 13;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        acquisitionFlowActivity.getLifecycle().removeObserver(acquisitionFlowActivity.getGeniusSdk());
        DeeplinkExtensionsKt.IsEnabledMessage(DeeplinkExtensionsKt.ColorUtils(StringExtensionsKt.IsEnabledMessage(str)), acquisitionFlowActivity);
        acquisitionFlowActivity.finish();
        int i4 = _CREATION + 23;
        ICustomTabsCallback = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IView
    public final void ColorUtilsCompanion(String str, String str2, String str3) {
        int i = 2 % 2;
        int i2 = _CREATION + 87;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        ErrorFragment.Companion companion = ErrorFragment.INSTANCE;
        addFragment$default(this, ErrorFragment.Companion.ColorUtils(str, str2), "ErrorFragment", false, 4, null);
        ColorUtilsCompanion(str3);
        int i4 = _CREATION + 61;
        ICustomTabsCallback = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IView
    public final void WakelockPlusApi() {
        int i = 2 % 2;
        if (!this.Messages_gKt) {
            int i2 = ICustomTabsCallback + 73;
            _CREATION = i2 % 128;
            int i3 = i2 % 2;
            getNavigator().ColorUtilsCompanion(this, "aplicacao fundos - autenticacao", 3);
            this.Messages_gKt = true;
            overridePendingTransition(R.anim.ColorUtils, R.anim.ColorUtilsCompanion);
            int i4 = _CREATION + 5;
            ICustomTabsCallback = i4 % 128;
            int i5 = i4 % 2;
        }
        int i6 = _CREATION + 115;
        ICustomTabsCallback = i6 % 128;
        int i7 = i6 % 2;
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IView
    public final void IsEnabledMessageCompanion(String str) {
        int i = 2 % 2;
        int i2 = _CREATION + 73;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        getLifecycle().removeObserver(getGeniusSdk());
        Companion companion = ColorUtils;
        AcquisitionFlowActivity acquisitionFlowActivity = this;
        String str2 = this.IsEnabledMessage;
        Intrinsics.checkNotNull(str2);
        Integer num = this.IsEnabledMessageCompanion;
        Intrinsics.checkNotNull(num);
        int iIntValue = num.intValue();
        String str3 = this.FlutterError;
        if (str3 == null) {
            str3 = "";
        }
        startActivity(Companion.newInstance$default(companion, acquisitionFlowActivity, str2, iIntValue, str3, true, str, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, null, null, null, 896, null));
        overridePendingTransition(R.anim.IsEnabledMessage, R.anim.ColorUtilsCompanion);
        finish();
        int i4 = _CREATION + 73;
        ICustomTabsCallback = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IView
    public final void ColorUtilsCompanion(FundsOrderRequest fundsOrderRequest, String str, SuitabilityAcceptRequest suitabilityAcceptRequest, boolean z) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 77;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(fundsOrderRequest, "");
        fundsOrderRequest.setNotificationId(this.ToggleMessage);
        AcquisitionFlowContract.IProductPresenter iProductPresenter = this.WakelockPlusApiCodec;
        if (iProductPresenter != null) {
            int i4 = _CREATION + 111;
            ICustomTabsCallback = i4 % 128;
            int i5 = i4 % 2;
            iProductPresenter.ColorUtilsCompanion(fundsOrderRequest, str, suitabilityAcceptRequest, z);
        }
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        AcquisitionFlowActivity acquisitionFlowActivity = (AcquisitionFlowActivity) objArr[0];
        FixedIncomeOrderRequest fixedIncomeOrderRequest = (FixedIncomeOrderRequest) objArr[1];
        SuitabilityAcceptRequest suitabilityAcceptRequest = (SuitabilityAcceptRequest) objArr[2];
        boolean zBooleanValue = ((Boolean) objArr[3]).booleanValue();
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 85;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(fixedIncomeOrderRequest, "");
        fixedIncomeOrderRequest.setNotificationId(acquisitionFlowActivity.ToggleMessage);
        AcquisitionFlowContract.IProductPresenter iProductPresenter = acquisitionFlowActivity.WakelockPlusApiCodec;
        if (iProductPresenter != null) {
            iProductPresenter.FlutterError(fixedIncomeOrderRequest, suitabilityAcceptRequest, zBooleanValue);
        }
        int i4 = _CREATION + 49;
        ICustomTabsCallback = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IView
    public final void ColorUtils(CoeOrderRequest coeOrderRequest, SuitabilityAcceptRequest suitabilityAcceptRequest, boolean z) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 35;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(coeOrderRequest, "");
        coeOrderRequest.setNotificationId(this.ToggleMessage);
        AcquisitionFlowContract.IProductPresenter iProductPresenter = this.WakelockPlusApiCodec;
        if (iProductPresenter != null) {
            int i4 = _CREATION + 59;
            ICustomTabsCallback = i4 % 128;
            int i5 = i4 % 2;
            iProductPresenter.IsEnabledMessageCompanion(coeOrderRequest, suitabilityAcceptRequest, z);
            if (i5 == 0) {
                throw null;
            }
        }
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IView
    public final void ColorUtilsCompanion(TreasuryOrderRequest treasuryOrderRequest, SuitabilityAcceptRequest suitabilityAcceptRequest, boolean z) {
        int i = 2 % 2;
        int i2 = _CREATION + 5;
        ICustomTabsCallback = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(treasuryOrderRequest, "");
            treasuryOrderRequest.setNotificationId(this.ToggleMessage);
            throw null;
        }
        Intrinsics.checkNotNullParameter(treasuryOrderRequest, "");
        treasuryOrderRequest.setNotificationId(this.ToggleMessage);
        AcquisitionFlowContract.IProductPresenter iProductPresenter = this.WakelockPlusApiCodec;
        if (iProductPresenter != null) {
            iProductPresenter.IsEnabledMessage(treasuryOrderRequest, suitabilityAcceptRequest, z);
            int i3 = _CREATION + 59;
            ICustomTabsCallback = i3 % 128;
            int i4 = i3 % 2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0031  */
    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onActivityResult(int r5, int r6, android.content.Intent r7) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            r1 = 3
            if (r5 != r1) goto L3b
            r1 = 0
            r4.Messages_gKt = r1
            r1 = -1
            if (r6 != r1) goto L3b
            if (r7 == 0) goto L31
            int r1 = br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowActivity.ICustomTabsCallback
            int r1 = r1 + 53
            int r2 = r1 % 128
            br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowActivity._CREATION = r2
            int r1 = r1 % r0
            android.os.Bundle r1 = r7.getExtras()
            if (r1 == 0) goto L31
            java.lang.String r2 = "returnValue"
            java.util.ArrayList r1 = r1.getParcelableArrayList(r2)
            int r2 = br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowActivity.ICustomTabsCallback
            int r2 = r2 + 95
            int r3 = r2 % 128
            br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowActivity._CREATION = r3
            int r2 = r2 % r0
            if (r2 == 0) goto L32
            int r0 = r0 % 4
            goto L32
        L31:
            r1 = 0
        L32:
            if (r1 == 0) goto L3b
            br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract$IProductPresenter r0 = r4.WakelockPlusApiCodec
            if (r0 == 0) goto L3b
            r0.IsEnabledMessageCompanion(r1)
        L3b:
            super.onActivityResult(r5, r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowActivity.onActivityResult(int, int, android.content.Intent):void");
    }

    @Override // br.com.xp.productoperations.flow.modality.ModalityCallback
    public final void FlutterError(int i) {
        int i2 = 2 % 2;
        int i3 = _CREATION + 17;
        ICustomTabsCallback = i3 % 128;
        int i4 = i3 % 2;
        AcquisitionFlowContract.IProductPresenter iProductPresenter = this.WakelockPlusApiCodec;
        if (iProductPresenter != null) {
            iProductPresenter.FlutterError(i);
            int i5 = _CREATION + 101;
            ICustomTabsCallback = i5 % 128;
            int i6 = i5 % 2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x003f  */
    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void IsEnabledMessage(br.com.xp.productoperations.success.domain.model.SuccessViewInfo r12, java.util.List<br.com.xp.components.keyboard.model.Key> r13, br.com.xp.productoperations.success.presentation.ProductOperationEnum r14) {
        /*
            r11 = this;
            r0 = 2
            int r1 = r0 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r1)
            br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract$IPresenter r2 = r11.getPresenter()
            android.content.Intent r3 = r11.getIntent()
            r4 = 0
            if (r3 == 0) goto L3f
            int r5 = br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowActivity.ICustomTabsCallback
            int r5 = r5 + 57
            int r6 = r5 % 128
            br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowActivity._CREATION = r6
            int r5 = r5 % r0
            android.os.Bundle r3 = r3.getExtras()
            if (r3 == 0) goto L3f
            int r5 = br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowActivity.ICustomTabsCallback
            int r5 = r5 + 87
            int r6 = r5 % 128
            br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowActivity._CREATION = r6
            int r5 = r5 % r0
            java.lang.String r6 = "from_notification_id"
            if (r5 == 0) goto L3a
            java.lang.String r3 = r3.getString(r6)
            r5 = 76
            int r5 = r5 / r4
            goto L40
        L3a:
            java.lang.String r3 = r3.getString(r6)
            goto L40
        L3f:
            r3 = 0
        L40:
            r5 = 1
            r2.ColorUtilsCompanion(r3, r5)
            br.com.xp.productoperations.success.presentation.SuccessActivity$Companion_ r2 = br.com.xp.productoperations.success.presentation.SuccessActivity.INSTANCE
            java.lang.String r2 = r11.FlutterError
            if (r2 != 0) goto L4c
            r7 = r1
            goto L4d
        L4c:
            r7 = r2
        L4d:
            java.lang.Integer r1 = r11.IsEnabledMessageCompanion
            if (r1 == 0) goto L5e
            int r4 = r1.intValue()
            int r1 = br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowActivity._CREATION
            int r1 = r1 + 105
            int r2 = r1 % 128
            br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowActivity.ICustomTabsCallback = r2
            int r1 = r1 % r0
        L5e:
            r9 = r4
            r5 = r11
            android.content.Context r5 = (android.content.Context) r5
            java.lang.String r8 = "aplicacao fundos"
            r6 = r12
            r10 = r14
            android.content.Intent r12 = br.com.xp.productoperations.success.presentation.SuccessActivity.Companion.IsEnabledMessage(r5, r6, r7, r8, r9, r10)
            r11.startActivity(r12)
            android.content.Intent r12 = new android.content.Intent
            r12.<init>()
            java.util.ArrayList r14 = new java.util.ArrayList
            java.util.Collection r13 = (java.util.Collection) r13
            r14.<init>(r13)
            java.lang.String r13 = "returnValue"
            r12.putParcelableArrayListExtra(r13, r14)
            r13 = -1
            r11.setResult(r13, r12)
            r11.finish()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowActivity.IsEnabledMessage(br.com.xp.productoperations.success.domain.model.SuccessViewInfo, java.util.List, br.com.xp.productoperations.success.presentation.ProductOperationEnum):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0027 A[PHI: r1 r3
      0x0027: PHI (r1v5 br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract$IPresenter) = 
      (r1v4 br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract$IPresenter)
      (r1v8 br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract$IPresenter)
     binds: [B:23:0x0025, B:20:0x001a] A[DONT_GENERATE, DONT_INLINE]
      0x0027: PHI (r3v1 android.content.Intent) = (r3v0 android.content.Intent), (r3v3 android.content.Intent) binds: [B:23:0x0025, B:20:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x003d A[PHI: r1
      0x003d: PHI (r1v7 br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract$IPresenter) = 
      (r1v4 br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract$IPresenter)
      (r1v5 br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract$IPresenter)
      (r1v8 br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract$IPresenter)
     binds: [B:23:0x0025, B:25:0x0034, B:20:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void WakelockPlusApiCompanioncodec2() {
        /*
            r6 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowActivity._CREATION
            int r1 = r1 + 91
            int r2 = r1 % 128
            br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowActivity.ICustomTabsCallback = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 != 0) goto L1d
            br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract$IPresenter r1 = r6.getPresenter()
            android.content.Intent r3 = r6.getIntent()
            r4 = 60
            int r4 = r4 / r2
            if (r3 == 0) goto L3d
            goto L27
        L1d:
            br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract$IPresenter r1 = r6.getPresenter()
            android.content.Intent r3 = r6.getIntent()
            if (r3 == 0) goto L3d
        L27:
            int r4 = br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowActivity._CREATION
            int r4 = r4 + 51
            int r5 = r4 % 128
            br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowActivity.ICustomTabsCallback = r5
            int r4 = r4 % r0
            android.os.Bundle r0 = r3.getExtras()
            if (r0 == 0) goto L3d
            java.lang.String r3 = "from_notification_id"
            java.lang.String r0 = r0.getString(r3)
            goto L3e
        L3d:
            r0 = 0
        L3e:
            r1.ColorUtilsCompanion(r0, r2)
            android.content.Intent r0 = new android.content.Intent
            r0.<init>()
            r6.setResult(r2, r0)
            r6.finish()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowActivity.WakelockPlusApiCompanioncodec2():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0037  */
    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void WakelockPlusApiCodec() {
        /*
            r6 = this;
            r0 = 2
            int r1 = r0 % r0
            br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract$IPresenter r1 = r6.getPresenter()
            android.content.Intent r2 = r6.getIntent()
            r3 = 0
            if (r2 == 0) goto L37
            int r4 = br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowActivity.ICustomTabsCallback
            int r4 = r4 + 111
            int r5 = r4 % 128
            br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowActivity._CREATION = r5
            int r4 = r4 % r0
            android.os.Bundle r2 = r2.getExtras()
            if (r2 == 0) goto L37
            int r4 = br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowActivity.ICustomTabsCallback
            int r4 = r4 + 27
            int r5 = r4 % 128
            br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowActivity._CREATION = r5
            int r4 = r4 % r0
            java.lang.String r0 = "from_notification_id"
            if (r4 == 0) goto L32
            java.lang.String r0 = r2.getString(r0)
            r2 = 95
            int r2 = r2 / r3
            goto L38
        L32:
            java.lang.String r0 = r2.getString(r0)
            goto L38
        L37:
            r0 = 0
        L38:
            r1.ColorUtilsCompanion(r0, r3)
            android.content.Intent r0 = new android.content.Intent
            r0.<init>()
            r6.setResult(r3, r0)
            r6.finish()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowActivity.WakelockPlusApiCodec():void");
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IView
    public final void WakelockPlusApiCompanion(String str) {
        int i = 2 % 2;
        int i2 = _CREATION + 37;
        ICustomTabsCallback = i2 % 128;
        ActivityAcquisitionBinding activityAcquisitionBinding = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(str, "");
            XPSnackBar xPSnackBar = XPSnackBar.INSTANCE;
            throw null;
        }
        Intrinsics.checkNotNullParameter(str, "");
        XPSnackBar xPSnackBar2 = XPSnackBar.INSTANCE;
        ActivityAcquisitionBinding activityAcquisitionBinding2 = this.ColorUtilsCompanion;
        if (activityAcquisitionBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i3 = _CREATION + 11;
            ICustomTabsCallback = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 2 / 4;
            }
        } else {
            activityAcquisitionBinding = activityAcquisitionBinding2;
        }
        FrameLayout frameLayout = activityAcquisitionBinding.IsEnabledMessage;
        Intrinsics.checkNotNullExpressionValue(frameLayout, "");
        XPSnackBar.IsEnabledMessage(frameLayout, str, 0, 0).setDuration(DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_AFTER_REBUFFER_MS).show();
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        AcquisitionFlowActivity acquisitionFlowActivity = (AcquisitionFlowActivity) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        int i2 = _CREATION + 9;
        ICustomTabsCallback = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(str, "");
            XPSnackBar xPSnackBar = XPSnackBar.INSTANCE;
            ActivityAcquisitionBinding activityAcquisitionBinding = acquisitionFlowActivity.ColorUtilsCompanion;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(str, "");
        XPSnackBar xPSnackBar2 = XPSnackBar.INSTANCE;
        ActivityAcquisitionBinding activityAcquisitionBinding2 = acquisitionFlowActivity.ColorUtilsCompanion;
        if (activityAcquisitionBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i3 = _CREATION + 15;
            ICustomTabsCallback = i3 % 128;
            int i4 = i3 % 2;
            activityAcquisitionBinding2 = null;
        }
        FrameLayout frameLayout = activityAcquisitionBinding2.IsEnabledMessage;
        Intrinsics.checkNotNullExpressionValue(frameLayout, "");
        XPSnackBar.IsEnabledMessage(frameLayout, str, 0, 0).show();
        return null;
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IView
    public final void Messages_gKt() {
        int i = 2 % 2;
        XPSnackBar xPSnackBar = XPSnackBar.INSTANCE;
        ActivityAcquisitionBinding activityAcquisitionBinding = this.ColorUtilsCompanion;
        if (activityAcquisitionBinding == null) {
            int i2 = ICustomTabsCallback + 61;
            _CREATION = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = _CREATION + 101;
            ICustomTabsCallback = i4 % 128;
            int i5 = i4 % 2;
            activityAcquisitionBinding = null;
        }
        FrameLayout frameLayout = activityAcquisitionBinding.IsEnabledMessage;
        Intrinsics.checkNotNullExpressionValue(frameLayout, "");
        String string = getResources().getString(R.string.WakelockPlusApi);
        Intrinsics.checkNotNullExpressionValue(string, "");
        XPSnackBar.IsEnabledMessage(frameLayout, string, 0, 0).show();
    }

    private static /* synthetic */ Object ArtificialStackFrames(Object[] objArr) {
        AcquisitionFlowActivity acquisitionFlowActivity = (AcquisitionFlowActivity) objArr[0];
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 89;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        XPSnackBar xPSnackBar = XPSnackBar.INSTANCE;
        ActivityAcquisitionBinding activityAcquisitionBinding = acquisitionFlowActivity.ColorUtilsCompanion;
        if (activityAcquisitionBinding == null) {
            int i4 = _CREATION + 59;
            ICustomTabsCallback = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityAcquisitionBinding = null;
        }
        FrameLayout frameLayout = activityAcquisitionBinding.IsEnabledMessage;
        Intrinsics.checkNotNullExpressionValue(frameLayout, "");
        String string = acquisitionFlowActivity.getResources().getString(R.string.ToggleMessageCompanion);
        Intrinsics.checkNotNullExpressionValue(string, "");
        XPSnackBar.IsEnabledMessage(frameLayout, string, 0, 0).show();
        int i6 = ICustomTabsCallback + 91;
        _CREATION = i6 % 128;
        if (i6 % 2 == 0) {
            return null;
        }
        throw null;
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IView
    public final void ToggleMessageCompanion() {
        int i = 2 % 2;
        XPSnackBar xPSnackBar = XPSnackBar.INSTANCE;
        ActivityAcquisitionBinding activityAcquisitionBinding = this.ColorUtilsCompanion;
        if (activityAcquisitionBinding == null) {
            int i2 = _CREATION + 83;
            ICustomTabsCallback = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = ICustomTabsCallback + 13;
            _CREATION = i4 % 128;
            int i5 = i4 % 2;
            activityAcquisitionBinding = null;
        }
        FrameLayout frameLayout = activityAcquisitionBinding.IsEnabledMessage;
        Intrinsics.checkNotNullExpressionValue(frameLayout, "");
        String string = getResources().getString(R.string.IsEnabledMessage);
        Intrinsics.checkNotNullExpressionValue(string, "");
        XPSnackBar.IsEnabledMessage(frameLayout, string, 0, 0).show();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 113;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        getAnalytics().FlutterError();
        hideLoadingNow();
        getPresenter().detachView();
        super.onDestroy();
        int i4 = _CREATION + 27;
        ICustomTabsCallback = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    @Override // br.com.xp.base.BaseActivity, android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem item) {
        int i = 2 % 2;
        int i2 = _CREATION + 119;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        Callback.onOptionsItemSelected_enter(item);
        try {
            Intrinsics.checkNotNullParameter(item, "");
            if (item.getItemId() == 16908332) {
                int i4 = _CREATION + 83;
                ICustomTabsCallback = i4 % 128;
                int i5 = i4 % 2;
                ICustomTabsCallback_Parcel();
            }
            return true;
        } finally {
            Callback.onOptionsItemSelected_exit();
        }
    }

    private final void ICustomTabsCallback_Parcel() {
        int i;
        int i2 = 2 % 2;
        int i3 = ICustomTabsCallback + 87;
        _CREATION = i3 % 128;
        int i4 = i3 % 2;
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        int size = supportFragmentManager.IsEnabledMessage.size();
        if (supportFragmentManager.IEngagementSignalsCallback != null) {
            i = 1;
        } else {
            int i5 = ICustomTabsCallback + 55;
            _CREATION = i5 % 128;
            int i6 = i5 % 2;
            i = 0;
        }
        if (size + i > 1) {
            FragmentManager supportFragmentManager2 = getSupportFragmentManager();
            supportFragmentManager2.IsEnabledMessageCompanion((FragmentManager.OpGenerator) supportFragmentManager2.new PopBackStackState(null, -1, 0), false);
            return;
        }
        AcquisitionFlowAnalytics analytics = getAnalytics();
        String str = this.FlutterError;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" aplicacao");
        analytics.FlutterError(sb.toString(), "voltar");
        setResult(1, new Intent());
        finish();
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        AcquisitionFlowActivity acquisitionFlowActivity = (AcquisitionFlowActivity) objArr[0];
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 111;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        acquisitionFlowActivity.ICustomTabsCallback_Parcel();
        if (i3 == 0) {
            return null;
        }
        throw null;
    }

    @Override // br.com.xp.base.ExpandableToolbarMvvm, br.com.xp.base.BaseActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        int i;
        int i2 = 2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char c = (char) (1 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)));
            int iIndexOf = TextUtils.indexOf("", "") + 872;
            int i3 = 36 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1));
            byte[] bArr = $$d;
            Object[] objArr2 = new Object[1];
            c(bArr[18], bArr[23], bArr[8], objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(c, iIndexOf, i3, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        d(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(9) - 77, new char[]{4, 17, 22, '\r', '\t', 7, 21, '\r', 5, '\r', '\n', 16, '\n', 11, '\b', '\f', 24, 6, 6, '\t', 23, 2}, (byte) (38 - TextUtils.indexOf((CharSequence) "", '0')), objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        d(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() - 3, new char[]{'\n', '\b', 4, 22, 11, 14, 24, 3, '\f', 3, 6, '\b', 11, 1, 13848}, (byte) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(13) - 86), objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char edgeSlop = (char) (ViewConfiguration.getEdgeSlop() >> 16);
            int fadingEdgeLength = 872 - (ViewConfiguration.getFadingEdgeLength() >> 16);
            int iIndexOf2 = 35 - TextUtils.indexOf("", "", 0);
            byte b = $$d[15];
            Object[] objArr5 = new Object[1];
            c(b, b, r17[12], objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(edgeSlop, fadingEdgeLength, iIndexOf2, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            int i4 = _CREATION + 91;
            ICustomTabsCallback = i4 % 128;
            int i5 = i4 % 2;
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char maximumFlingVelocity = (char) (ViewConfiguration.getMaximumFlingVelocity() >> 16);
                int defaultSize = View.getDefaultSize(0, 0) + 872;
                int i6 = 35 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
                byte[] bArr2 = $$d;
                Object[] objArr6 = new Object[1];
                c(bArr2[11], bArr2[18], (byte) ($$e & 160), objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(maximumFlingVelocity, defaultSize, i6, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i7 = ((int[]) objArr7[2])[0];
            int i8 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int i9 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 618651003;
            int i10 = ~i9;
            int i11 = ((((-1928232760) + ((1071638386 | i10) * (-369))) + (((~((-492652371) | i10)) | 662938162) * (-369))) + ((((~(i9 | 492652370)) | 578986016) | (~(i10 | (-408700225)))) * 369)) - 1937504844;
            int i12 = (i11 << 13) ^ i11;
            int i13 = i12 ^ (i12 >>> 17);
            ((int[]) objArr[0])[0] = i13 ^ (i13 << 5);
            i = 2;
        } else {
            Object[] objArr8 = new Object[1];
            d(TextUtils.indexOf("", "", 0) + 16, new char[]{1, 3, 22, 7, '\n', 6, 4, 17, 6, 16, 19, '\n', '\f', 5, 11, 23}, (byte) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_bottom_sheet_dismiss_description).substring(0, 3).length() + 77), objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            d((ViewConfiguration.getDoubleTapTimeout() >> 16) + 16, new char[]{'\b', 21, 14, 18, '\b', 7, '\t', '\f', 22, 0, 11, 15, 5, '\t', 3, 18}, (byte) (TextUtils.indexOf("", "", 0) + 88), objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {-2127403327};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) ExpandableListView.getPackedPositionType(0L), TextUtils.lastIndexOf("", '0', 0, 0) + 1189, (ViewConfiguration.getPressedStateDuration() >> 16) + 33, 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, -1937504844, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char cResolveSizeAndState = (char) View.resolveSizeAndState(0, 0, 0);
                    int iMyTid = (Process.myTid() >> 22) + 872;
                    int iMyTid2 = (Process.myTid() >> 22) + 35;
                    byte[] bArr3 = $$d;
                    Object[] objArr12 = new Object[1];
                    c(bArr3[11], bArr3[18], (byte) ($$e & 160), objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(cResolveSizeAndState, iMyTid, iMyTid2, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), 1090 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), (ViewConfiguration.getFadingEdgeLength() >> 16) + 52), Boolean.TYPE});
                }
                objArr = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char touchSlop = (char) (ViewConfiguration.getTouchSlop() >> 8);
                    int size = View.MeasureSpec.getSize(0) + 872;
                    int packedPositionGroup = 35 - ExpandableListView.getPackedPositionGroup(0L);
                    byte[] bArr4 = $$d;
                    Object[] objArr13 = new Object[1];
                    c(bArr4[11], bArr4[18], (byte) ($$e & 160), objArr13);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(touchSlop, size, packedPositionGroup, 1224434860, false, (String) objArr13[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr);
                try {
                    Object[] objArr14 = new Object[1];
                    d(Color.alpha(0) + 22, new char[]{4, 17, 22, '\r', '\t', 7, 21, '\r', 5, '\r', '\n', 16, '\n', 11, '\b', '\f', 24, 6, 6, '\t', 23, 2}, (byte) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.st_desc_story_index).substring(0, 11).length() + 28), objArr14);
                    Class<?> cls3 = Class.forName((String) objArr14[0]);
                    Object[] objArr15 = new Object[1];
                    d(15 - KeyEvent.normalizeMetaState(0), new char[]{'\n', '\b', 4, 22, 11, 14, 24, 3, '\f', 3, 6, '\b', 11, 1, 13848}, (byte) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 10), objArr15);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr15[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char scrollBarSize = (char) (ViewConfiguration.getScrollBarSize() >> 8);
                        int iIndexOf3 = 871 - TextUtils.indexOf((CharSequence) "", '0');
                        int i14 = 36 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1));
                        byte b2 = $$d[15];
                        Object[] objArr16 = new Object[1];
                        c(b2, b2, r3[12], objArr16);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(scrollBarSize, iIndexOf3, i14, -1719256914, false, (String) objArr16[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char absoluteGravity = (char) Gravity.getAbsoluteGravity(0, 0);
                        int modifierMetaStateMask = ((byte) KeyEvent.getModifierMetaStateMask()) + 873;
                        int i15 = 36 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1));
                        byte[] bArr5 = $$d;
                        Object[] objArr17 = new Object[1];
                        c(bArr5[18], bArr5[23], bArr5[8], objArr17);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(absoluteGravity, modifierMetaStateMask, i15, 573025130, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
                    int i16 = ICustomTabsCallback + 123;
                    _CREATION = i16 % 128;
                    i = 2;
                    int i17 = i16 % 2;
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
        if (((int[]) objArr[i])[0] != ((int[]) objArr[3])[0]) {
            ArrayList arrayList = new ArrayList();
            String[] strArr2 = (String[]) objArr[1];
            if (strArr2 == null) {
                throw null;
            }
            for (String str : strArr2) {
                arrayList.add(str);
            }
            throw null;
        }
        int i18 = ICustomTabsCallback + 87;
        _CREATION = i18 % 128;
        int i19 = i18 % i;
        Object[] objArr18 = new Object[4];
        objArr18[0] = new int[1];
        objArr18[i] = new int[]{i};
        objArr18[3] = new int[]{i};
        int i20 = ((int[]) objArr[0])[0];
        int i21 = ((int[]) objArr[i])[0];
        int i22 = ((int[]) objArr[3])[0];
        objArr18[1] = (String[]) objArr[1];
        int i23 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getConfiguration().screenHeightDp;
        int i24 = i20 + (-1317784949) + (((~(i23 | 627537310)) | 528053222) * 191) + (((~((~i23) | 627537310)) | 437781088) * 191);
        int i25 = (i24 << 13) ^ i24;
        int i26 = i25 ^ (i25 >>> 17);
        ((int[]) objArr18[0])[0] = i26 ^ (i26 << 5);
    }

    static void ICustomTabsCallbackStubProxy() {
        WakelockPlusApiCompanionExternalSyntheticLambda0 = new char[]{20810, 20807, 20801, 20811, 20850, 20812, 20809, 20820, 20815, 20835, 20819, 20750, 20818, 20805, 20825, 20851, 20808, 20822, 20802, 20814, 20840, 20813, 20803, 20804, 20816};
        CoroutineDebuggingKt = (char) 25791;
    }

    @Override // br.com.xp.base.ExpandableToolbarMvvm, br.com.xp.base.BaseActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        int i = 2 % 2;
        int i2 = _CREATION + 59;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        int i4 = ICustomTabsCallback + 103;
        _CREATION = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    @Override // br.com.xp.base.ExpandableToolbarMvvm, br.com.xp.base.BaseActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        int i = 2 % 2;
        int i2 = _CREATION + 97;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        super.onResume();
        if (i3 == 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = _CREATION + 75;
        ICustomTabsCallback = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    @Override // br.com.xp.base.ExpandableToolbarMvvm, br.com.xp.base.BaseActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        int i = 2 % 2;
        int i2 = _CREATION + 3;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        int i4 = ICustomTabsCallback + 7;
        _CREATION = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 91 / 0;
        }
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IView
    public final void ArtificialStackFrames() {
        FlutterError(R.font.IsEnabledMessageCompanion(), R.font.IsEnabledMessageCompanion(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), -598936440, 598936452, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.fingerprint_dialog_touch_sensor).substring(0, 2).length() - 1286927352, new Object[]{this});
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IView
    public final void Messages_gKt(String str) {
        FlutterError(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.st_desc_quiz_before).substring(0, 10).length() + 1573281735, R.font.IsEnabledMessageCompanion(), R.font.IsEnabledMessageCompanion(), 104035410, -104035409, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.biometric_prompt_message).substring(0, 4).codePointAt(2) - 292626100, new Object[]{this, str});
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IView
    public final void ToggleMessage() {
        FlutterError(1842407475 + ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), 2135501925, -2135501925, R.font.IsEnabledMessageCompanion(), new Object[]{this});
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IView
    public final void ColorUtilsCompanion(List<? extends List<String>> list, String str) {
        FlutterError(R.font.IsEnabledMessageCompanion(), R.font.IsEnabledMessageCompanion(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), -985598470, 985598477, R.font.IsEnabledMessageCompanion(), new Object[]{this, list, str});
    }

    public final void setPresenter(AcquisitionFlowContract.IPresenter iPresenter) {
        int i = 2 % 2;
        int i2 = _CREATION + 123;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        Intrinsics.checkNotNullParameter(iPresenter, "");
        this.presenter = iPresenter;
        if (i3 == 0) {
            throw null;
        }
        int i4 = ICustomTabsCallback + 73;
        _CREATION = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public final void setNavigator(AcquisitionFlowNavigation acquisitionFlowNavigation) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 81;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(acquisitionFlowNavigation, "");
        this.navigator = acquisitionFlowNavigation;
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setGeniusSdk(XpRiskGeniusSdk xpRiskGeniusSdk) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 41;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(xpRiskGeniusSdk, "");
        this.geniusSdk = xpRiskGeniusSdk;
        int i4 = _CREATION + 107;
        ICustomTabsCallback = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public final void setBrandsRepository(XpIncBrandsRepository xpIncBrandsRepository) {
        int i = 2 % 2;
        int i2 = _CREATION + 87;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(xpIncBrandsRepository, "");
        this.brandsRepository = xpIncBrandsRepository;
        int i4 = ICustomTabsCallback + 13;
        _CREATION = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setAnalytics(AcquisitionFlowAnalytics acquisitionFlowAnalytics) {
        int i = 2 % 2;
        int i2 = _CREATION + 49;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(acquisitionFlowAnalytics, "");
        this.analytics = acquisitionFlowAnalytics;
        if (i3 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = ICustomTabsCallback + 43;
        _CREATION = i4 % 128;
        int i5 = i4 % 2;
    }

    private void WakelockPlusApiCompanionExternalSyntheticLambda1(String str) {
        FlutterError(R.font.IsEnabledMessageCompanion(), R.font.IsEnabledMessageCompanion(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), -177616639, 177616650, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), new Object[]{this, str});
    }

    @Override // br.com.xp.productoperations.suitability.presentation.SuitabilityStatusCallback
    public final void _CREATION() {
        FlutterError(R.font.IsEnabledMessageCompanion(), R.font.IsEnabledMessageCompanion(), R.font.IsEnabledMessageCompanion(), 1232402541, -1232402527, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), new Object[]{this});
    }

    @Override // br.com.xp.productoperations.suitability.presentation.SuitabilityStatusCallback
    public final void WakelockPlusApi(String str) {
        FlutterError(R.font.IsEnabledMessageCompanion(), R.font.IsEnabledMessageCompanion(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), 123061531, -123061522, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), new Object[]{this, str});
    }

    @Override // br.com.xp.productoperations.flow.errorGeneric.ErrorViewCallback
    public final void ICustomTabsCallback() {
        FlutterError((-600387301) + ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(13), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), R.font.IsEnabledMessageCompanion(), 43309071, -43309065, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), new Object[]{this});
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        FlutterError(NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_search_bar_search).substring(1, 2).length() + 616365830, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_time_picker_hour_suffix).substring(0, 4).codePointAt(1) - 896640701, -1753662388, 1753662390, 253024949 + ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.exo_download_paused).substring(0, 14).length(), new Object[]{this});
    }

    @Override // br.com.xp.productoperations.flow.scheduledTerm.ScheduledTermCallback
    public final void WakelockPlusApiCompanionExternalSyntheticLambda0() {
        FlutterError(R.font.IsEnabledMessageCompanion(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.call_notification_decline_action).substring(1, 3).length() + 984650799, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), -415508425, 415508433, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), new Object[]{this});
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IView
    public final void ColorUtils(String str, String str2) {
        FlutterError(R.font.IsEnabledMessageCompanion(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), R.font.IsEnabledMessageCompanion(), 2115101265, -2115101261, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 1874524795, new Object[]{this, str, str2});
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IView
    public final void ColorUtils(int i) {
        FlutterError(NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 1659715978, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), 1405179639, -1405179626, R.font.IsEnabledMessageCompanion(), new Object[]{this, Integer.valueOf(i)});
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IView
    public final void IsEnabledMessageCompanion(CustomerBoundCompany customerBoundCompany) {
        FlutterError(R.font.IsEnabledMessageCompanion(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), -2136467502, 2136467512, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), new Object[]{this, customerBoundCompany});
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IView
    public final void IsEnabledMessageCompanion(InvestmentSummary investmentSummary, String str, String str2, boolean z) {
        FlutterError(R.font.IsEnabledMessageCompanion(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), -1766551049, 1766551054, R.font.IsEnabledMessageCompanion(), new Object[]{this, investmentSummary, str, str2, Boolean.valueOf(z)});
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IView
    public final void ColorUtilsCompanion(FixedIncomeOrderRequest fixedIncomeOrderRequest, SuitabilityAcceptRequest suitabilityAcceptRequest, boolean z) {
        FlutterError(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 436323635, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 1064038450, R.font.IsEnabledMessageCompanion(), 1774985869, -1774985866, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), new Object[]{this, fixedIncomeOrderRequest, suitabilityAcceptRequest, Boolean.valueOf(z)});
    }

    private static /* synthetic */ void IsEnabledMessage(AcquisitionFlowActivity acquisitionFlowActivity, View view) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 109;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            ColorUtils(acquisitionFlowActivity);
            Callback.onClick_exit();
            int i4 = ICustomTabsCallback + 77;
            _CREATION = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    static {
        ICustomTabsCallbackDefault = 0;
        ICustomTabsCallbackStubProxy();
        ColorUtils = new Companion(null);
        int i = _BOUNDARY + 101;
        ICustomTabsCallbackDefault = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ String $r8$lambda$vYTQHjIaozsewVIHsV1RmjH8YZY(AcquisitionFlowActivity acquisitionFlowActivity) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 39;
        _CREATION = i2 % 128;
        if (i2 % 2 != 0) {
            FlutterError(acquisitionFlowActivity);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String strFlutterError = FlutterError(acquisitionFlowActivity);
        int i3 = ICustomTabsCallback + 109;
        _CREATION = i3 % 128;
        int i4 = i3 % 2;
        return strFlutterError;
    }

    public static /* synthetic */ void $r8$lambda$QqNwljIWF7eHQA5uGJhwXKfPO3s(AcquisitionFlowActivity acquisitionFlowActivity, View view) {
        int i = 2 % 2;
        int i2 = _CREATION + 87;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(acquisitionFlowActivity, view);
        int i4 = ICustomTabsCallback + 79;
        _CREATION = i4 % 128;
        int i5 = i4 % 2;
    }
}
