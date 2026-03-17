package br.com.xpinc.financecomponenents.feedback;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.media.AudioTrack;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import androidx.appcompat.app.ActionBar;
import androidx.core.content.ContextCompat;
import androidx.databinding.DataBindingUtil;
import br.com.xpinc.antifraud.AntifraudProductActionResult;
import br.com.xpinc.finance.extensions.FinanceDeepLinkExtKt;
import br.com.xpinc.finance.navigations.model.feedback.ToFeedbackNavDirection;
import br.com.xpinc.finance.navigations.model.feedback.model.FeedbackVO;
import br.com.xpinc.financecomponenents.R;
import br.com.xpinc.financecomponenents.databinding.ActivityFeedbackBinding;
import br.com.xpinc.mobile.commons.base.BaseMvvmActivity;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.ViewModelDelegate;
import br.com.xpinc.mobile.commons.navigation.internal.Navigator;
import br.com.xpinc.mobile.commons.navigation.internal.domain.model.IntentResolver;
import br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection;
import br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel$$ExternalSyntheticLambda54;
import com.adobe.marketing.mobile.services.ui.alert.views.AlertTestTags;
import com.dynatrace.android.callback.Callback;
import com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.samsung.android.sdk.samsungpay.v2.payment.PaymentManager;
import com.xpinc.soma.utils.Style;
import com.xpinc.soma.utils.StyleTextExtensionKt;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.serialization.json.internal.JsonToStringWriter;
import o.ICustomTabsService;
import o.WakelockPlusApiCodec;
import org.bouncycastle.crypto.signers.PSSSigner;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 52\u00020\u0001:\u00015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0014J\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0016J\b\u0010 \u001a\u00020\u0019H\u0016J\b\u0010!\u001a\u00020\u0019H\u0002J\b\u0010\"\u001a\u00020\u0019H\u0002J\u0010\u0010#\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0010\u0010$\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00020%H\u0002J\b\u0010&\u001a\u00020\u0019H\u0002J,\u0010'\u001a\u00020\u00192\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020)2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010)H\u0002J\"\u0010-\u001a\u00020\u0019*\u00020\u000b2\u0006\u0010.\u001a\u00020)2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u001900H\u0002J\f\u00101\u001a\u00020\u0019*\u00020\u000bH\u0002J\u0014\u00102\u001a\u00020\u0019*\u00020\u000b2\u0006\u00103\u001a\u00020\u001dH\u0002J\f\u00104\u001a\u00020\u001d*\u00020%H\u0002R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\f\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0012\u001a\u0004\u0018\u00010\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u0015¨\u00066"}, d2 = {"Lbr/com/xpinc/financecomponenents/feedback/FeedbackActivity;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmActivity;", "<init>", "()V", "navigator", "Lbr/com/xpinc/mobile/commons/navigation/internal/Navigator;", "getNavigator", "()Lbr/com/xpinc/mobile/commons/navigation/internal/Navigator;", "setNavigator", "(Lbr/com/xpinc/mobile/commons/navigation/internal/Navigator;)V", "binding", "Lbr/com/xpinc/financecomponenents/databinding/ActivityFeedbackBinding;", "vm", "Lbr/com/xpinc/financecomponenents/feedback/FeedbackActivityViewModel;", "getVm", "()Lbr/com/xpinc/financecomponenents/feedback/FeedbackActivityViewModel;", "vm$delegate", "Lbr/com/xpinc/mobile/commons/base/ViewModelDelegate;", "feedback", "Lbr/com/xpinc/finance/navigations/model/feedback/model/FeedbackVO;", "getFeedback", "()Lbr/com/xpinc/finance/navigations/model/feedback/model/FeedbackVO;", "feedback$delegate", "Lkotlin/Lazy;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onOptionsItemSelected", "", "item", "Landroid/view/MenuItem;", "onBackPressed", "setupToolbar", "setupObservers", "setupFeedbackView", "setupAntifraudFeedbackView", "Lbr/com/xpinc/finance/navigations/model/feedback/model/FeedbackVO$AntifraudValues;", "setupDefaultFeedbackView", "setupMessages", "buttonText", "", AlertTestTags.TITLE_TEXT, "subtitleText", "infoDescription", "setupActionButton", "title", "onClick", "Lkotlin/Function0;", "hideActionButton", "setButtonsLoading", "isLoading", "shouldEnrollBiometry", "Companion", "financecomponents_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FeedbackActivity extends BaseMvvmActivity {
    private static int ArtificialStackFrames;
    public static final Companion ColorUtils;
    static final /* synthetic */ KProperty<Object>[] FlutterError;
    private static int Messages_gKt;
    private static int ToggleMessage;
    private static short[] ToggleMessageCompanion;
    private static int WakelockPlusApi;
    private static byte[] WakelockPlusApiCompanion;
    private ActivityFeedbackBinding ColorUtilsCompanion;
    private final Lazy IsEnabledMessage = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.financecomponenents.feedback.FeedbackActivity$$ExternalSyntheticLambda5
        private static int ColorUtils = 0;
        private static int IsEnabledMessage = 1;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = ColorUtils + 109;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            FeedbackVO feedbackVOIsEnabledMessageCompanion = FeedbackActivity.IsEnabledMessageCompanion(this.FlutterError);
            int i4 = ColorUtils + 89;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                return feedbackVOIsEnabledMessageCompanion;
            }
            throw null;
        }
    });
    private final ViewModelDelegate IsEnabledMessageCompanion;

    @Inject
    public Navigator navigator;
    private static final byte[] $$c = {118, 16, -114, Ascii.SO};
    private static final int $$d = 210;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {49, 126, -32, 82, 42, -46, 41, -13, 1, 10, -7, -1, -23, Ascii.CAN, Ascii.SO, 0, -18, 6, -2, -34, 44, -2, 3, -15, Ascii.CR, -5, 6, -1, 44, -3, 3, 3, -29, Ascii.US, -11, 3, 7, 38, 9, -1, 0, -15, Ascii.CR, -45, 45, 0, -3, 3};
    private static final int $$b = 151;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 0;
    private static int WakelockPlusApiCompanioncodec2 = 1;

    private static String $$e(int i, byte b, int i2) {
        int i3 = b + 4;
        byte[] bArr = $$c;
        int i4 = i * 4;
        int i5 = 116 - i2;
        byte[] bArr2 = new byte[1 - i4];
        int i6 = 0 - i4;
        int i7 = -1;
        if (bArr == null) {
            i5 = (-i5) + i6;
            i7 = -1;
        }
        while (true) {
            i3++;
            int i8 = i7 + 1;
            bArr2[i8] = (byte) i5;
            if (i8 == i6) {
                return new String(bArr2, 0);
            }
            i5 = (-bArr[i3]) + i5;
            i7 = i8;
        }
    }

    public static /* synthetic */ Object ColorUtils(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
        int i7 = ~i6;
        int i8 = (~(i7 | i4)) | i2;
        int i9 = ~i4;
        int i10 = ~i2;
        int i11 = (~(i9 | i10)) | i6;
        int i12 = (~(i2 | i9 | i6)) | (~(i7 | i9 | i10)) | (~(i10 | i4 | i6));
        int i13 = i4 + i6 + i + ((-104759182) * i5) + ((-453318476) * i3);
        int i14 = i13 * i13;
        int i15 = (i4 * 1504131295) + 1805123584 + (1504131295 * i6) + (179255518 * i8) + ((-358511036) * i11) + ((-179255518) * i12) + (1324875776 * i) + (711983104 * i5) + (1180696576 * i3) + (1022754816 * i14);
        int i16 = ((i4 * (-1431886989)) - 1507491630) + (i6 * (-1431886989)) + (i8 * (-122)) + (i11 * 244) + (i12 * 122) + (i * (-1431886867)) + (i5 * 722567050) + (i3 * (-1618605404)) + (i14 * 297664512);
        int i17 = i15 + (i16 * i16 * (-277217280));
        return i17 != 1 ? i17 != 2 ? i17 != 3 ? i17 != 4 ? i17 != 5 ? IsEnabledMessage(objArr) : ToggleMessageCompanion(objArr) : FlutterError(objArr) : IsEnabledMessageCompanion(objArr) : ColorUtilsCompanion(objArr) : ColorUtils(objArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0025  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0025 -> B:23:0x002d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(short r6, short r7, short r8, java.lang.Object[] r9) {
        /*
            int r6 = r6 + 4
            int r0 = r7 + 10
            int r8 = r8 * 3
            int r8 = 73 - r8
            byte[] r1 = br.com.xpinc.financecomponenents.feedback.FeedbackActivity.$$a
            byte[] r0 = new byte[r0]
            int r7 = r7 + 9
            r2 = 0
            if (r1 != 0) goto L15
            r8 = r6
            r3 = r7
            r4 = r2
            goto L2d
        L15:
            r3 = r2
        L16:
            byte r4 = (byte) r8
            r0[r3] = r4
            int r4 = r3 + 1
            if (r3 != r7) goto L25
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            r9[r2] = r6
            return
        L25:
            int r6 = r6 + 1
            r3 = r1[r6]
            r5 = r8
            r8 = r6
            r6 = r3
            r3 = r5
        L2d:
            int r6 = r6 + r3
            r3 = r4
            r5 = r8
            r8 = r6
            r6 = r5
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.financecomponenents.feedback.FeedbackActivity.a(short, short, short, java.lang.Object[]):void");
    }

    public FeedbackActivity() {
        final FeedbackActivity feedbackActivity = this;
        this.IsEnabledMessageCompanion = new ViewModelDelegate(Reflection.getOrCreateKotlinClass(FeedbackActivityViewModel.class), feedbackActivity, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.financecomponenents.feedback.FeedbackActivity$special$$inlined$appViewModel$1
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            private DaggerViewModelFactory ColorUtilsCompanion() {
                int i = 2 % 2;
                int i2 = ColorUtils + 3;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory vmFactory = feedbackActivity.getVmFactory();
                int i4 = ColorUtilsCompanion + 99;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return vmFactory;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 31;
                ColorUtils = i2 % 128;
                Object obj = null;
                if (i2 % 2 != 0) {
                    ColorUtilsCompanion();
                    obj.hashCode();
                    throw null;
                }
                DaggerViewModelFactory daggerViewModelFactoryColorUtilsCompanion = ColorUtilsCompanion();
                int i3 = ColorUtilsCompanion + 25;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    return daggerViewModelFactoryColorUtilsCompanion;
                }
                obj.hashCode();
                throw null;
            }
        });
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/financecomponenents/feedback/FeedbackActivity$Companion;", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/IntentResolver;", "Lbr/com/xpinc/finance/navigations/model/feedback/ToFeedbackNavDirection;", "<init>", "()V", "Landroid/content/Context;", "p0", "p1", "Landroid/content/Intent;", "ColorUtils", "(Landroid/content/Context;Lbr/com/xpinc/finance/navigations/model/feedback/ToFeedbackNavDirection;)Landroid/content/Intent;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion implements IntentResolver<ToFeedbackNavDirection> {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;

        private Companion() {
        }

        @Override // br.com.xpinc.mobile.commons.navigation.internal.domain.model.IntentResolver
        public final /* synthetic */ Intent ColorUtilsCompanion(Context context, NavDirection navDirection) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 85;
            FlutterError = i2 % 128;
            Object obj = null;
            ToFeedbackNavDirection toFeedbackNavDirection = (ToFeedbackNavDirection) navDirection;
            if (i2 % 2 != 0) {
                ColorUtils(context, toFeedbackNavDirection);
                throw null;
            }
            Intent intentColorUtils = ColorUtils(context, toFeedbackNavDirection);
            int i3 = ColorUtilsCompanion + 9;
            FlutterError = i3 % 128;
            if (i3 % 2 == 0) {
                return intentColorUtils;
            }
            obj.hashCode();
            throw null;
        }

        public static Intent ColorUtils(Context p0, ToFeedbackNavDirection p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Intent intentPutExtra = new Intent(p0, (Class<?>) FeedbackActivity.class).putExtra("feedback", p1.getFeedbackVO());
            Intrinsics.checkNotNullExpressionValue(intentPutExtra, "");
            int i2 = ColorUtilsCompanion + 75;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return intentPutExtra;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final Navigator getNavigator() {
        int i = 2 % 2;
        Navigator navigator = this.navigator;
        if (navigator == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i2 = WakelockPlusApiCompanioncodec2 + 99;
        int i3 = i2 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        int i4 = i3 + 79;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            return navigator;
        }
        throw null;
    }

    static {
        ArtificialStackFrames = 0;
        IsEnabledMessage();
        FlutterError = new KProperty[]{Reflection.property1(new PropertyReference1Impl(FeedbackActivity.class, "vm", "getVm()Lbr/com/xpinc/financecomponenents/feedback/FeedbackActivityViewModel;", 0))};
        ColorUtils = new Companion(null);
        int i = WakelockPlusApiCompanionExternalSyntheticLambda0 + 69;
        ArtificialStackFrames = i % 128;
        int i2 = i % 2;
    }

    private final FeedbackActivityViewModel FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 93;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        FeedbackActivityViewModel feedbackActivityViewModel = (FeedbackActivityViewModel) this.IsEnabledMessageCompanion.FlutterError(this, FlutterError[0]);
        int i4 = WakelockPlusApiCompanioncodec2 + 115;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
        return feedbackActivityViewModel;
    }

    private final FeedbackVO ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 11;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        FeedbackVO feedbackVO = (FeedbackVO) this.IsEnabledMessage.getValue();
        int i4 = WakelockPlusApiCompanioncodec2 + 75;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
        return feedbackVO;
    }

    private static final FeedbackVO ColorUtils(FeedbackActivity feedbackActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 79;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(feedbackActivity, "");
            feedbackActivity.getIntent().getExtras();
            throw null;
        }
        Intrinsics.checkNotNullParameter(feedbackActivity, "");
        Bundle extras = feedbackActivity.getIntent().getExtras();
        if (extras == null) {
            return null;
        }
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 1;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        int i4 = i3 % 2;
        FeedbackVO feedbackVO = (FeedbackVO) extras.getParcelable("feedback");
        if (i4 == 0) {
            int i5 = 8 / 0;
        }
        return feedbackVO;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle savedInstanceState) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 67;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        ActivityFeedbackBinding activityFeedbackBinding = null;
        if (i2 % 2 != 0) {
            super.onCreate(savedInstanceState);
            this.ColorUtilsCompanion = (ActivityFeedbackBinding) DataBindingUtil.setContentView(this, R.layout.FlutterError);
            WakelockPlusApiCompanion();
            FeedbackVO feedbackVOColorUtils = ColorUtils();
            if (feedbackVOColorUtils != null) {
                ColorUtils(WatchlistViewModel$$ExternalSyntheticLambda54.ColorUtilsCompanion(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 1654861595, new Object[]{this, feedbackVOColorUtils}, WatchlistViewModel$$ExternalSyntheticLambda54.ColorUtilsCompanion(), 718969316, WatchlistViewModel$$ExternalSyntheticLambda54.ColorUtilsCompanion(), -718969315);
            } else {
                ColorUtilsCompanion();
            }
            getLifecycle().addObserver(FlutterError());
            ActivityFeedbackBinding activityFeedbackBinding2 = this.ColorUtilsCompanion;
            if (activityFeedbackBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                activityFeedbackBinding2 = null;
            }
            activityFeedbackBinding2.ColorUtils(FlutterError());
            ActivityFeedbackBinding activityFeedbackBinding3 = this.ColorUtilsCompanion;
            if (activityFeedbackBinding3 == null) {
                int i3 = WakelockPlusApiCompanioncodec2 + 21;
                WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
                int i4 = i3 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                activityFeedbackBinding = activityFeedbackBinding3;
            }
            activityFeedbackBinding.setLifecycleOwner(this);
            IsEnabledMessageCompanion();
            return;
        }
        super.onCreate(savedInstanceState);
        this.ColorUtilsCompanion = (ActivityFeedbackBinding) DataBindingUtil.setContentView(this, R.layout.FlutterError);
        WakelockPlusApiCompanion();
        ColorUtils();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x002a  */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onOptionsItemSelected(android.view.MenuItem r5) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.financecomponenents.feedback.FeedbackActivity.WakelockPlusApiCompanioncodec2
            int r1 = r1 + 115
            int r2 = r1 % 128
            br.com.xpinc.financecomponenents.feedback.FeedbackActivity.WakelockPlusApiCompanionExternalSyntheticLambda1 = r2
            int r1 = r1 % r0
            r2 = 16908332(0x102002c, float:2.3877352E-38)
            java.lang.String r3 = ""
            if (r1 == 0) goto L21
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r3)
            int r1 = r5.getItemId()
            r3 = 10
            int r3 = r3 / 0
            if (r1 != r2) goto L36
            goto L2a
        L21:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r3)
            int r1 = r5.getItemId()
            if (r1 != r2) goto L36
        L2a:
            r4.onBackPressed()
            int r1 = br.com.xpinc.financecomponenents.feedback.FeedbackActivity.WakelockPlusApiCompanioncodec2
            int r1 = r1 + 25
            int r2 = r1 % 128
            br.com.xpinc.financecomponenents.feedback.FeedbackActivity.WakelockPlusApiCompanionExternalSyntheticLambda1 = r2
            int r1 = r1 % r0
        L36:
            boolean r5 = super.onOptionsItemSelected(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.financecomponenents.feedback.FeedbackActivity.onOptionsItemSelected(android.view.MenuItem):boolean");
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 67;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 == 0) {
            super.onBackPressed();
            FlutterError().FlutterError();
            finish();
        } else {
            super.onBackPressed();
            FlutterError().FlutterError();
            finish();
            throw null;
        }
    }

    private final void WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1;
        int i3 = i2 + 5;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        int i4 = i3 % 2;
        ActivityFeedbackBinding activityFeedbackBinding = this.ColorUtilsCompanion;
        ActivityFeedbackBinding activityFeedbackBinding2 = null;
        if (activityFeedbackBinding == null) {
            int i5 = i2 + 115;
            WakelockPlusApiCompanioncodec2 = i5 % 128;
            int i6 = i5 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityFeedbackBinding = null;
        }
        setSupportActionBar(activityFeedbackBinding.ToggleMessage);
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.FlutterError(false);
        }
        ActivityFeedbackBinding activityFeedbackBinding3 = this.ColorUtilsCompanion;
        if (activityFeedbackBinding3 == null) {
            int i7 = WakelockPlusApiCompanioncodec2 + 121;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i7 % 128;
            int i8 = i7 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i8 != 0) {
                activityFeedbackBinding2.hashCode();
                throw null;
            }
        } else {
            activityFeedbackBinding2 = activityFeedbackBinding3;
        }
        activityFeedbackBinding2.ToggleMessage.setBackEnabled(this, true, ContextCompat.getDrawable(this, R.drawable.WakelockPlusApiCompanionExternalSyntheticLambda1));
    }

    private static final Unit IsEnabledMessage(FeedbackActivity feedbackActivity, FeedbackVO feedbackVO) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 37;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        ActivityFeedbackBinding activityFeedbackBinding = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(feedbackActivity, "");
            Intrinsics.checkNotNull(feedbackVO);
            int i3 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 1654861595;
            ColorUtils(WatchlistViewModel$$ExternalSyntheticLambda54.ColorUtilsCompanion(), i3, new Object[]{feedbackActivity, feedbackVO}, WatchlistViewModel$$ExternalSyntheticLambda54.ColorUtilsCompanion(), 718969316, WatchlistViewModel$$ExternalSyntheticLambda54.ColorUtilsCompanion(), -718969315);
            ActivityFeedbackBinding activityFeedbackBinding2 = feedbackActivity.ColorUtilsCompanion;
            throw null;
        }
        Intrinsics.checkNotNullParameter(feedbackActivity, "");
        Intrinsics.checkNotNull(feedbackVO);
        int i4 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 1654861595;
        ColorUtils(WatchlistViewModel$$ExternalSyntheticLambda54.ColorUtilsCompanion(), i4, new Object[]{feedbackActivity, feedbackVO}, WatchlistViewModel$$ExternalSyntheticLambda54.ColorUtilsCompanion(), 718969316, WatchlistViewModel$$ExternalSyntheticLambda54.ColorUtilsCompanion(), -718969315);
        ActivityFeedbackBinding activityFeedbackBinding3 = feedbackActivity.ColorUtilsCompanion;
        if (activityFeedbackBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i5 = WakelockPlusApiCompanioncodec2 + 29;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
            int i6 = i5 % 2;
        } else {
            activityFeedbackBinding = activityFeedbackBinding3;
        }
        IsEnabledMessage(activityFeedbackBinding);
        return Unit.INSTANCE;
    }

    private static final Unit ColorUtils(FeedbackActivity feedbackActivity, Boolean bool) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 117;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(feedbackActivity, "");
        ActivityFeedbackBinding activityFeedbackBinding = feedbackActivity.ColorUtilsCompanion;
        if (activityFeedbackBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityFeedbackBinding = null;
        }
        Intrinsics.checkNotNull(bool);
        ColorUtilsCompanion(activityFeedbackBinding, bool.booleanValue());
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 9;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        FeedbackActivity feedbackActivity = this;
        FlutterError().IsEnabledMessageCompanion().observe(feedbackActivity, new FeedbackActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.financecomponenents.feedback.FeedbackActivity$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 93;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtils = FeedbackActivity.ColorUtils(this.ColorUtils, (FeedbackVO) obj);
                int i5 = ColorUtilsCompanion + 13;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    return unitColorUtils;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }));
        FlutterError().ColorUtilsCompanion().observe(feedbackActivity, new FeedbackActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.financecomponenents.feedback.FeedbackActivity$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 59;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 == 0) {
                    Object[] objArr = {this.ColorUtilsCompanion, (Boolean) obj};
                    return (Unit) FeedbackActivity.ColorUtils(JsonToStringWriter.IsEnabledMessage(), JsonToStringWriter.IsEnabledMessage(), objArr, JsonToStringWriter.IsEnabledMessage(), -1009690138, JsonToStringWriter.IsEnabledMessage(), 1009690143);
                }
                Object[] objArr2 = {this.ColorUtilsCompanion, (Boolean) obj};
                throw null;
            }
        }));
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 101;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:136:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01f4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object ColorUtils(java.lang.Object[] r26) {
        /*
            Method dump skipped, instruction units count: 582
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.financecomponenents.feedback.FeedbackActivity.ColorUtils(java.lang.Object[]):java.lang.Object");
    }

    private static final void IsEnabledMessageCompanion(FeedbackActivity feedbackActivity, FeedbackVO feedbackVO) {
        NavDirection navDirection;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 57;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(feedbackActivity, "");
        Intrinsics.checkNotNullParameter(feedbackVO, "");
        feedbackActivity.FlutterError().ColorUtils();
        String deepLink = feedbackVO.getDeepLink();
        if ((deepLink == null || FinanceDeepLinkExtKt.FlutterError(feedbackActivity, deepLink) == null) && (navDirection = feedbackVO.getNavDirection()) != null) {
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 119;
            WakelockPlusApiCompanioncodec2 = i4 % 128;
            if (i4 % 2 == 0) {
                feedbackActivity.startActivity(feedbackActivity.getNavigator().IsEnabledMessageCompanion(feedbackActivity, navDirection));
                Unit unit = Unit.INSTANCE;
                throw null;
            }
            feedbackActivity.startActivity(feedbackActivity.getNavigator().IsEnabledMessageCompanion(feedbackActivity, navDirection));
            Unit unit2 = Unit.INSTANCE;
        }
        feedbackActivity.setResult(-1, new Intent());
        feedbackActivity.finish();
    }

    private final void IsEnabledMessage(FeedbackVO.AntifraudValues antifraudValues) {
        int i = 2 % 2;
        String string = getString(antifraudValues.getButtonTextRes());
        Intrinsics.checkNotNullExpressionValue(string, "");
        String string2 = getString(antifraudValues.getTitleRes());
        Intrinsics.checkNotNullExpressionValue(string2, "");
        Object[] objArr = {this, string, string2, antifraudValues.getCustomerMessage()};
        ColorUtils(JsonToStringWriter.IsEnabledMessage(), JsonToStringWriter.IsEnabledMessage(), objArr, JsonToStringWriter.IsEnabledMessage(), 1394135303, JsonToStringWriter.IsEnabledMessage(), -1394135303);
        if (ColorUtils(antifraudValues)) {
            int i2 = WakelockPlusApiCompanioncodec2 + 103;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
            int i3 = i2 % 2;
            ActivityFeedbackBinding activityFeedbackBinding = this.ColorUtilsCompanion;
            if (activityFeedbackBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                activityFeedbackBinding = null;
            }
            String string3 = getString(R.string._CREATION);
            Intrinsics.checkNotNullExpressionValue(string3, "");
            IsEnabledMessage(activityFeedbackBinding, string3, new FeedbackActivity$setupAntifraudFeedbackView$1(FlutterError()));
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 111;
            WakelockPlusApiCompanioncodec2 = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    private final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 23;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        String string = getString(R.string.ToggleMessage);
        Intrinsics.checkNotNullExpressionValue(string, "");
        String string2 = getString(R.string.CoroutineDebuggingKt);
        Intrinsics.checkNotNullExpressionValue(string2, "");
        String string3 = getString(R.string._BOUNDARY);
        Intrinsics.checkNotNullExpressionValue(string3, "");
        int iIsEnabledMessage = JsonToStringWriter.IsEnabledMessage();
        ColorUtils(JsonToStringWriter.IsEnabledMessage(), iIsEnabledMessage, new Object[]{this, string, string2, string3}, JsonToStringWriter.IsEnabledMessage(), 1394135303, JsonToStringWriter.IsEnabledMessage(), -1394135303);
        ActivityFeedbackBinding activityFeedbackBinding = this.ColorUtilsCompanion;
        if (activityFeedbackBinding == null) {
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 17;
            WakelockPlusApiCompanioncodec2 = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i5 == 0) {
                int i6 = 29 / 0;
            }
            activityFeedbackBinding = null;
        }
        activityFeedbackBinding.IsEnabledMessageCompanion.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.financecomponenents.feedback.FeedbackActivity$$ExternalSyntheticLambda2
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i7 = 2 % 2;
                int i8 = ColorUtilsCompanion + 119;
                ColorUtils = i8 % 128;
                int i9 = i8 % 2;
                FeedbackActivity.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, view);
                int i10 = ColorUtilsCompanion + 19;
                ColorUtils = i10 % 128;
                if (i10 % 2 == 0) {
                    int i11 = 97 / 0;
                }
            }
        });
    }

    private static final void IsEnabledMessage(FeedbackActivity feedbackActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 121;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(feedbackActivity, "");
        feedbackActivity.FlutterError().ColorUtils();
        feedbackActivity.finishAffinity();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 81;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        FeedbackActivity feedbackActivity = (FeedbackActivity) objArr[0];
        String str = (String) objArr[1];
        String str2 = (String) objArr[2];
        String str3 = (String) objArr[3];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 69;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        int iIsEnabledMessage = JsonToStringWriter.IsEnabledMessage();
        ColorUtils(JsonToStringWriter.IsEnabledMessage(), iIsEnabledMessage, new Object[]{feedbackActivity, str, str2, str3, null}, WatchlistViewModel$$ExternalSyntheticLambda54.ColorUtilsCompanion(), -710432023, WatchlistViewModel$$ExternalSyntheticLambda54.ColorUtilsCompanion(), 710432026);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 89;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        FeedbackActivity feedbackActivity = (FeedbackActivity) objArr[0];
        String str = (String) objArr[1];
        String str2 = (String) objArr[2];
        String str3 = (String) objArr[3];
        String str4 = (String) objArr[4];
        int i = 2 % 2;
        ActivityFeedbackBinding activityFeedbackBinding = feedbackActivity.ColorUtilsCompanion;
        if (activityFeedbackBinding == null) {
            int i2 = WakelockPlusApiCompanioncodec2 + 99;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i3 = 89 / 0;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("");
            }
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 21;
            WakelockPlusApiCompanioncodec2 = i4 % 128;
            int i5 = i4 % 2;
            activityFeedbackBinding = null;
        }
        activityFeedbackBinding.IsEnabledMessageCompanion.setText(str);
        activityFeedbackBinding.Messages_gKt.setText(StyleTextExtensionKt.IsEnabledMessage(str3, Style.FlutterError));
        activityFeedbackBinding.WakelockPlusApiCompanion.setText(str2);
        if (str4 != null) {
            activityFeedbackBinding.ToggleMessageCompanion.setVisibility(0);
            activityFeedbackBinding.ToggleMessageCompanion.setMessage(str4);
            int i6 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 55;
            WakelockPlusApiCompanioncodec2 = i6 % 128;
            int i7 = i6 % 2;
        }
        int i8 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 71;
        WakelockPlusApiCompanioncodec2 = i8 % 128;
        if (i8 % 2 == 0) {
            int i9 = 32 / 0;
        }
        return null;
    }

    private static final void FlutterError(Function0 function0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 91;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function0, "");
        function0.invoke();
        int i4 = WakelockPlusApiCompanioncodec2 + 77;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
    }

    private static void IsEnabledMessage(ActivityFeedbackBinding activityFeedbackBinding, String str, final Function0<Unit> function0) {
        int i = 2 % 2;
        activityFeedbackBinding.FlutterError.setText(str);
        activityFeedbackBinding.FlutterError.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.financecomponenents.feedback.FeedbackActivity$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 55;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                FeedbackActivity.IsEnabledMessage(function0, view);
                if (i4 != 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        activityFeedbackBinding.FlutterError.setVisibility(0);
        int i2 = WakelockPlusApiCompanioncodec2 + 31;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    private static void IsEnabledMessage(ActivityFeedbackBinding activityFeedbackBinding) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 105;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        activityFeedbackBinding.FlutterError.setVisibility(8);
        int i4 = WakelockPlusApiCompanioncodec2 + 33;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
    }

    private static void ColorUtilsCompanion(ActivityFeedbackBinding activityFeedbackBinding, boolean z) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 95;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        activityFeedbackBinding.FlutterError.setLoading(z);
        activityFeedbackBinding.IsEnabledMessageCompanion.setEnabled(!z);
        int i4 = WakelockPlusApiCompanioncodec2 + 47;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
    }

    private static boolean ColorUtils(FeedbackVO.AntifraudValues antifraudValues) {
        boolean z;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 35;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        if (antifraudValues.getProductAction() == AntifraudProductActionResult.ColorUtils) {
            int i4 = WakelockPlusApiCompanioncodec2 + 31;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
            int i5 = i4 % 2;
            z = true;
        } else {
            z = false;
        }
        int i6 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 11;
        WakelockPlusApiCompanioncodec2 = i6 % 128;
        int i7 = i6 % 2;
        return z;
    }

    private static void b(short s, int i, byte b, int i2, int i3, Object[] objArr) throws Throwable {
        boolean z;
        int i4;
        boolean z2;
        int i5 = 2;
        int i6 = 2 % 2;
        WakelockPlusApiCodec wakelockPlusApiCodec = new WakelockPlusApiCodec();
        StringBuilder sb = new StringBuilder();
        try {
            Object[] objArr2 = {Integer.valueOf(i2), Integer.valueOf(WakelockPlusApi)};
            Object objColorUtils = ICustomTabsService.ColorUtils(-61397787);
            if (objColorUtils == null) {
                byte b2 = (byte) 0;
                byte b3 = (byte) (b2 - 1);
                objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) (35024 - TextUtils.indexOf("", "", 0)), TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 945, 37 - View.resolveSizeAndState(0, 0, 0), 132430113, false, $$e(b2, b3, (byte) (b3 + 1)), new Class[]{Integer.TYPE, Integer.TYPE});
            }
            int iIntValue = ((Integer) ((Method) objColorUtils).invoke(null, objArr2)).intValue();
            if (iIntValue == -1) {
                int i7 = $11 + 99;
                $10 = i7 % 128;
                int i8 = i7 % 2;
                z = true;
            } else {
                z = false;
            }
            if (z) {
                byte[] bArr = WakelockPlusApiCompanion;
                float f = 0.0f;
                if (bArr != null) {
                    int length = bArr.length;
                    byte[] bArr2 = new byte[length];
                    int i9 = 0;
                    while (i9 < length) {
                        int i10 = $10 + 15;
                        $11 = i10 % 128;
                        int i11 = i10 % i5;
                        Object[] objArr3 = {Integer.valueOf(bArr[i9])};
                        Object objColorUtils2 = ICustomTabsService.ColorUtils(1960703134);
                        if (objColorUtils2 == null) {
                            byte b4 = (byte) 0;
                            byte b5 = (byte) (b4 - 1);
                            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) TextUtils.getOffsetAfter("", 0), 3296 - (AudioTrack.getMinVolume() > f ? 1 : (AudioTrack.getMinVolume() == f ? 0 : -1)), (ViewConfiguration.getKeyRepeatDelay() >> 16) + 34, -1888589478, false, $$e(b4, b5, (byte) (-b5)), new Class[]{Integer.TYPE});
                        }
                        bArr2[i9] = ((Byte) ((Method) objColorUtils2).invoke(null, objArr3)).byteValue();
                        i9++;
                        i5 = 2;
                        f = 0.0f;
                    }
                    bArr = bArr2;
                }
                if (bArr != null) {
                    byte[] bArr3 = WakelockPlusApiCompanion;
                    try {
                        Object[] objArr4 = {Integer.valueOf(i3), Integer.valueOf(Messages_gKt)};
                        Object objColorUtils3 = ICustomTabsService.ColorUtils(-61397787);
                        if (objColorUtils3 == null) {
                            byte b6 = (byte) 0;
                            byte b7 = (byte) (b6 - 1);
                            objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) (35025 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))), 944 - (ViewConfiguration.getJumpTapTimeout() >> 16), TextUtils.getOffsetBefore("", 0) + 37, 132430113, false, $$e(b6, b7, (byte) (b7 + 1)), new Class[]{Integer.TYPE, Integer.TYPE});
                        }
                        iIntValue = (byte) (((byte) (((long) bArr3[((Integer) ((Method) objColorUtils3).invoke(null, objArr4)).intValue()]) ^ (-5252869659652478536L))) + ((int) (((long) WakelockPlusApi) ^ (-5252869659652478536L))));
                    } catch (Throwable th) {
                        Throwable cause = th.getCause();
                        if (cause == null) {
                            throw th;
                        }
                        throw cause;
                    }
                } else {
                    iIntValue = (short) (((short) (((long) ToggleMessageCompanion[i3 + ((int) (((long) Messages_gKt) ^ (-5252869659652478536L)))]) ^ (-5252869659652478536L))) + ((int) (((long) WakelockPlusApi) ^ (-5252869659652478536L))));
                }
            }
            if (iIntValue > 0) {
                int i12 = $11;
                int i13 = i12 + 1;
                $10 = i13 % 128;
                int i14 = i13 % 2;
                int i15 = ((i3 + iIntValue) - 2) + ((int) (((long) Messages_gKt) ^ (-5252869659652478536L)));
                if (z) {
                    int i16 = i12 + 105;
                    $10 = i16 % 128;
                    int i17 = i16 % 2;
                    i4 = 1;
                } else {
                    i4 = 0;
                }
                wakelockPlusApiCodec.IsEnabledMessage = i15 + i4;
                Object[] objArr5 = {wakelockPlusApiCodec, Integer.valueOf(i), Integer.valueOf(ToggleMessage), sb};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(232379972);
                if (objColorUtils4 == null) {
                    byte b8 = (byte) 0;
                    byte b9 = (byte) (b8 - 1);
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) ('0' - AndroidCharacter.getMirror('0')), View.getDefaultSize(0, 0) + 907, TextUtils.getOffsetAfter("", 0) + 37, -160806016, false, $$e(b8, b9, (byte) (b9 + 3)), new Class[]{Object.class, Integer.TYPE, Integer.TYPE, Object.class});
                }
                ((StringBuilder) ((Method) objColorUtils4).invoke(null, objArr5)).append(wakelockPlusApiCodec.FlutterError);
                wakelockPlusApiCodec.ColorUtilsCompanion = wakelockPlusApiCodec.FlutterError;
                byte[] bArr4 = WakelockPlusApiCompanion;
                if (bArr4 != null) {
                    int length2 = bArr4.length;
                    byte[] bArr5 = new byte[length2];
                    for (int i18 = 0; i18 < length2; i18++) {
                        bArr5[i18] = (byte) (((long) bArr4[i18]) ^ (-5252869659652478536L));
                    }
                    bArr4 = bArr5;
                }
                if (bArr4 != null) {
                    int i19 = $10 + 35;
                    $11 = i19 % 128;
                    int i20 = i19 % 2;
                    z2 = true;
                } else {
                    z2 = false;
                }
                wakelockPlusApiCodec.ColorUtils = 1;
                while (wakelockPlusApiCodec.ColorUtils < iIntValue) {
                    if (!z2) {
                        short[] sArr = ToggleMessageCompanion;
                        wakelockPlusApiCodec.IsEnabledMessage = wakelockPlusApiCodec.IsEnabledMessage - 1;
                        wakelockPlusApiCodec.FlutterError = (char) (wakelockPlusApiCodec.ColorUtilsCompanion + (((short) (((short) (((long) sArr[r7]) ^ (-5252869659652478536L))) + s)) ^ b));
                    } else {
                        int i21 = $11 + 95;
                        $10 = i21 % 128;
                        if (i21 % 2 != 0) {
                            byte[] bArr6 = WakelockPlusApiCompanion;
                            wakelockPlusApiCodec.IsEnabledMessage = wakelockPlusApiCodec.IsEnabledMessage >> 1;
                            wakelockPlusApiCodec.FlutterError = (char) (wakelockPlusApiCodec.ColorUtilsCompanion >>> (((byte) (((byte) (((long) bArr6[r8]) - (-5252869659652478536L))) * s)) ^ b));
                        } else {
                            byte[] bArr7 = WakelockPlusApiCompanion;
                            wakelockPlusApiCodec.IsEnabledMessage = wakelockPlusApiCodec.IsEnabledMessage - 1;
                            wakelockPlusApiCodec.FlutterError = (char) (wakelockPlusApiCodec.ColorUtilsCompanion + (((byte) (((byte) (((long) bArr7[r8]) ^ (-5252869659652478536L))) + s)) ^ b));
                            sb.append(wakelockPlusApiCodec.FlutterError);
                            wakelockPlusApiCodec.ColorUtilsCompanion = wakelockPlusApiCodec.FlutterError;
                            wakelockPlusApiCodec.ColorUtils++;
                        }
                    }
                    sb.append(wakelockPlusApiCodec.FlutterError);
                    wakelockPlusApiCodec.ColorUtilsCompanion = wakelockPlusApiCodec.FlutterError;
                    wakelockPlusApiCodec.ColorUtils++;
                }
            }
            objArr[0] = sb.toString();
        } catch (Throwable th2) {
            Throwable cause2 = th2.getCause();
            if (cause2 == null) {
                throw th2;
            }
            throw cause2;
        }
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        int i = 2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char longPressTimeout = (char) (ViewConfiguration.getLongPressTimeout() >> 16);
            int gidForName = 871 - Process.getGidForName("");
            int scrollBarSize = 35 - (ViewConfiguration.getScrollBarSize() >> 8);
            Object[] objArr2 = new Object[1];
            a(r1[11], (byte) (-$$a[23]), r1[15], objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(longPressTimeout, gidForName, scrollBarSize, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b((short) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() - 18), (-2013002135) - (ViewConfiguration.getScrollDefaultDelay() >> 16), (byte) ((-1) - ((byte) KeyEvent.getModifierMetaStateMask())), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(9) - 124, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.fingerprint_not_recognized).substring(3, 8).codePointAt(1) + 1409999599, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b((short) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 35), ExpandableListView.getPackedPositionGroup(0L) - 2013002131, (byte) (ViewConfiguration.getMaximumFlingVelocity() >> 16), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 67, (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 1409999733, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char bitsPerPixel = (char) ((-1) - ImageFormat.getBitsPerPixel(0));
            int i2 = (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 872;
            int i3 = 36 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1));
            byte[] bArr = $$a;
            Object[] objArr5 = new Object[1];
            a((byte) (-bArr[12]), bArr[15], (byte) (-bArr[18]), objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(bitsPerPixel, i2, i3, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 121;
            WakelockPlusApiCompanioncodec2 = i4 % 128;
            int i5 = i4 % 2;
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char windowTouchSlop = (char) (ViewConfiguration.getWindowTouchSlop() >> 8);
                int iResolveSizeAndState = 872 - View.resolveSizeAndState(0, 0, 0);
                int iIndexOf = TextUtils.indexOf((CharSequence) "", '0') + 36;
                byte[] bArr2 = $$a;
                Object[] objArr6 = new Object[1];
                a((byte) (-bArr2[2]), (byte) (-bArr2[18]), bArr2[8], objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(windowTouchSlop, iResolveSizeAndState, iIndexOf, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i6 = ((int[]) objArr7[2])[0];
            int i7 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int i8 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getDisplayMetrics().heightPixels;
            int i9 = (-676140884) + (((~((~i8) | (-582822279))) | 10223616) * (-245));
            int i10 = ~(i8 | (-582822279));
            int i11 = i9 + (i10 * (-245)) + ((i10 | 572768254) * 245) + 971993197;
            int i12 = (i11 << 13) ^ i11;
            int i13 = i12 ^ (i12 >>> 17);
            ((int[]) objArr[0])[0] = i13 ^ (i13 << 5);
            int i14 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 39;
            WakelockPlusApiCompanioncodec2 = i14 % 128;
            int i15 = i14 % 2;
        } else {
            Object[] objArr8 = new Object[1];
            b((short) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_date_picker_today_description).substring(1, 2).length() - 1), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.exo_download_paused).substring(0, 14).codePointAt(12) - 2013002243, (byte) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_time_picker_hour_24h_suffix).substring(0, 7).codePointAt(1) - 49), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.fingerprint_or_screen_lock_prompt_message).substring(0, 4).codePointAt(0) + PaymentManager.ERROR_SPAY_RESET, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.exo_download_removing).substring(0, 5).length() + 1409999743, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b((short) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 35), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() - 2013002145, (byte) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_date_input_invalid_not_allowed).substring(0, 3).length() - 3), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(17) - 132, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.reminder_off_text).substring(1, 3).length() + 1409999761, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {-256391002};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (ExpandableListView.getPackedPositionChild(0L) + 1), Color.green(0) + 1188, TextUtils.getOffsetAfter("", 0) + 33, 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, 971993197, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char cRed = (char) Color.red(0);
                    int iKeyCodeFromString = KeyEvent.keyCodeFromString("") + 872;
                    int tapTimeout = 35 - (ViewConfiguration.getTapTimeout() >> 16);
                    byte[] bArr3 = $$a;
                    Object[] objArr12 = new Object[1];
                    a((byte) (-bArr3[2]), (byte) (-bArr3[18]), bArr3[8], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(cRed, iKeyCodeFromString, tapTimeout, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) - 1), (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 1089, TextUtils.getTrimmedLength("") + 52), Boolean.TYPE});
                }
                objArr = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char cMakeMeasureSpec = (char) View.MeasureSpec.makeMeasureSpec(0, 0);
                    int pressedStateDuration = 872 - (ViewConfiguration.getPressedStateDuration() >> 16);
                    int iBlue = 35 - Color.blue(0);
                    byte[] bArr4 = $$a;
                    Object[] objArr13 = new Object[1];
                    a((byte) (-bArr4[2]), (byte) (-bArr4[18]), bArr4[8], objArr13);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(cMakeMeasureSpec, pressedStateDuration, iBlue, 1224434860, false, (String) objArr13[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr);
                try {
                    Object[] objArr14 = new Object[1];
                    b((short) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.abc_searchview_description_search).substring(1, 2).length() - 1), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_date_picker_switch_to_day_selection).substring(23, 24).length() - 2013002136, (byte) (ViewConfiguration.getTapTimeout() >> 16), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.not_selected).substring(3, 9).length() - 31, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 1409999678, objArr14);
                    Class<?> cls3 = Class.forName((String) objArr14[0]);
                    Object[] objArr15 = new Object[1];
                    b((short) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.exo_download_paused_for_network).substring(0, 10).length() - 10), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.abc_menu_function_shortcut_label).substring(0, 9).length() - 2013002140, (byte) (ImageFormat.getBitsPerPixel(0) + 1), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.abc_action_menu_overflow_description).substring(4, 7).codePointAt(0) - 64, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_date_input_headline).substring(2, 3).codePointAt(0) + 1409999618, objArr15);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr15[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char cIndexOf = (char) (TextUtils.indexOf((CharSequence) "", '0', 0) + 1);
                        int i16 = 873 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1));
                        int defaultSize = 35 - View.getDefaultSize(0, 0);
                        byte[] bArr5 = $$a;
                        Object[] objArr16 = new Object[1];
                        a((byte) (-bArr5[12]), bArr5[15], (byte) (-bArr5[18]), objArr16);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf, i16, defaultSize, -1719256914, false, (String) objArr16[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char bitsPerPixel2 = (char) (ImageFormat.getBitsPerPixel(0) + 1);
                        int touchSlop = (ViewConfiguration.getTouchSlop() >> 8) + 872;
                        int iIndexOf2 = 35 - TextUtils.indexOf("", "", 0, 0);
                        Object[] objArr17 = new Object[1];
                        a(r5[11], (byte) (-$$a[23]), r5[15], objArr17);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(bitsPerPixel2, touchSlop, iIndexOf2, 573025130, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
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
        if (((int[]) objArr[2])[0] != ((int[]) objArr[3])[0]) {
            ArrayList arrayList = new ArrayList();
            String[] strArr2 = (String[]) objArr[1];
            if (strArr2 == null) {
                throw null;
            }
            int i17 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 83;
            WakelockPlusApiCompanioncodec2 = i17 % 128;
            int i18 = i17 % 2;
            for (String str : strArr2) {
                arrayList.add(str);
            }
            throw null;
        }
        int i19 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 75;
        WakelockPlusApiCompanioncodec2 = i19 % 128;
        int i20 = i19 % 2;
        Object[] objArr18 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i21 = ((int[]) objArr[0])[0];
        int i22 = ((int[]) objArr[2])[0];
        int i23 = ((int[]) objArr[3])[0];
        String[] strArr3 = (String[]) objArr[1];
        int length = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 1421081799;
        int i24 = i21 + (-1484481826) + (((~(length | 392580674)) | (-763009859)) * (-465)) + ((392580674 | (~((-763009859) | length))) * 930) + ((length | (-672698625)) * 465);
        int i25 = (i24 << 13) ^ i24;
        int i26 = i25 ^ (i25 >>> 17);
        ((int[]) objArr18[0])[0] = i26 ^ (i26 << 5);
    }

    private static /* synthetic */ Object ToggleMessageCompanion(Object[] objArr) {
        FeedbackActivity feedbackActivity = (FeedbackActivity) objArr[0];
        Boolean bool = (Boolean) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 59;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(feedbackActivity, bool);
        int i4 = WakelockPlusApiCompanioncodec2 + 123;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtils;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        FeedbackActivity feedbackActivity = (FeedbackActivity) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 11;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        int i4 = WakelockPlusApiCompanioncodec2 + 107;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        Function0 function0 = (Function0) objArr[0];
        View view = (View) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 93;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            FlutterError(function0);
            Callback.onClick_exit();
            int i4 = WakelockPlusApiCompanioncodec2 + 51;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
            int i5 = i4 % 2;
            return null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    static void IsEnabledMessage() {
        Messages_gKt = -1224100569;
        WakelockPlusApi = 486320535;
        ToggleMessage = 1795641408;
        WakelockPlusApiCompanion = new byte[]{-80, 76, ByteSourceJsonBootstrapper.UTF8_BOM_2, -111, 110, -80, 73, -71, 66, -98, -99, 3, PSSSigner.TRAILER_IMPLICIT, -7, 114, 67, 66, 69, -74, 78, -75, SignedBytes.MAX_POWER_OF_TWO, PSSSigner.TRAILER_IMPLICIT, 77, -80, -77, 68, -85, 86, 71, 74, ByteSourceJsonBootstrapper.UTF8_BOM_2, -73, 77, ByteSourceJsonBootstrapper.UTF8_BOM_3, -80, 73, -71, 66, -98, -99, 127, 65, -75, 77, -122, 117, 83, -83, 79, -71, 77, -108, 99, 77, -86, -95, 119, -67, -77, 77, -66, -79, -71, 67, -72, -72, -72, -72};
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        int iColorUtilsCompanion = WatchlistViewModel$$ExternalSyntheticLambda54.ColorUtilsCompanion();
        ColorUtils(WatchlistViewModel$$ExternalSyntheticLambda54.ColorUtilsCompanion(), iColorUtilsCompanion, new Object[]{this}, JsonToStringWriter.IsEnabledMessage(), -895892351, WatchlistViewModel$$ExternalSyntheticLambda54.ColorUtilsCompanion(), 895892355);
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 55;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 73;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 69;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        int i4 = WakelockPlusApiCompanioncodec2 + 49;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setNavigator(Navigator navigator) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 1;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(navigator, "");
        this.navigator = navigator;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 93;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 84 / 0;
        }
    }

    private static /* synthetic */ void FlutterError(FeedbackActivity feedbackActivity, String str, String str2, String str3) {
        int iIsEnabledMessage = JsonToStringWriter.IsEnabledMessage();
        ColorUtils(JsonToStringWriter.IsEnabledMessage(), iIsEnabledMessage, new Object[]{feedbackActivity, str, str2, str3}, JsonToStringWriter.IsEnabledMessage(), 1394135303, JsonToStringWriter.IsEnabledMessage(), -1394135303);
    }

    private final void ColorUtilsCompanion(String str, String str2, String str3, String str4) {
        int iIsEnabledMessage = JsonToStringWriter.IsEnabledMessage();
        ColorUtils(JsonToStringWriter.IsEnabledMessage(), iIsEnabledMessage, new Object[]{this, str, str2, str3, str4}, WatchlistViewModel$$ExternalSyntheticLambda54.ColorUtilsCompanion(), -710432023, WatchlistViewModel$$ExternalSyntheticLambda54.ColorUtilsCompanion(), 710432026);
    }

    private final void FlutterError(FeedbackVO feedbackVO) {
        int i = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 1654861595;
        ColorUtils(WatchlistViewModel$$ExternalSyntheticLambda54.ColorUtilsCompanion(), i, new Object[]{this, feedbackVO}, WatchlistViewModel$$ExternalSyntheticLambda54.ColorUtilsCompanion(), 718969316, WatchlistViewModel$$ExternalSyntheticLambda54.ColorUtilsCompanion(), -718969315);
    }

    private static /* synthetic */ void FlutterError(FeedbackActivity feedbackActivity, FeedbackVO feedbackVO, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 9;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            IsEnabledMessageCompanion(feedbackActivity, feedbackVO);
            Callback.onClick_exit();
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 1;
            WakelockPlusApiCompanioncodec2 = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ void IsEnabledMessage(FeedbackActivity feedbackActivity, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 111;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            IsEnabledMessage(feedbackActivity);
            Callback.onClick_exit();
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 39;
            WakelockPlusApiCompanioncodec2 = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 92 / 0;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ void ColorUtils(Function0 function0, View view) {
        int iIsEnabledMessage = JsonToStringWriter.IsEnabledMessage();
        ColorUtils(JsonToStringWriter.IsEnabledMessage(), iIsEnabledMessage, new Object[]{function0, view}, JsonToStringWriter.IsEnabledMessage(), 1568073815, JsonToStringWriter.IsEnabledMessage(), -1568073813);
    }

    public static /* synthetic */ Unit ColorUtils(FeedbackActivity feedbackActivity, FeedbackVO feedbackVO) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 121;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessage(feedbackActivity, feedbackVO);
        }
        IsEnabledMessage(feedbackActivity, feedbackVO);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(FeedbackActivity feedbackActivity, Boolean bool) {
        Object[] objArr = {feedbackActivity, bool};
        return (Unit) ColorUtils(JsonToStringWriter.IsEnabledMessage(), JsonToStringWriter.IsEnabledMessage(), objArr, JsonToStringWriter.IsEnabledMessage(), -1009690138, JsonToStringWriter.IsEnabledMessage(), 1009690143);
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(FeedbackActivity feedbackActivity, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 123;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(feedbackActivity, view);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 125;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 99 / 0;
        }
    }

    public static /* synthetic */ void ColorUtils(FeedbackActivity feedbackActivity, FeedbackVO feedbackVO, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 13;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(feedbackActivity, feedbackVO, view);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 87;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void IsEnabledMessage(Function0 function0, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 39;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        int iIsEnabledMessage = JsonToStringWriter.IsEnabledMessage();
        ColorUtils(JsonToStringWriter.IsEnabledMessage(), iIsEnabledMessage, new Object[]{function0, view}, JsonToStringWriter.IsEnabledMessage(), 1568073815, JsonToStringWriter.IsEnabledMessage(), -1568073813);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 31;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ FeedbackVO IsEnabledMessageCompanion(FeedbackActivity feedbackActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 71;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtils(feedbackActivity);
        }
        ColorUtils(feedbackActivity);
        throw null;
    }
}
