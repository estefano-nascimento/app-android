package br.com.xpinc.finance.transference.ted.presentation;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.inputmethod.InputMethodManager;
import android.widget.ExpandableListView;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.Fragment;
import androidx.view.NavController;
import androidx.view.NavDestination;
import androidx.view.NavGraph;
import androidx.view.fragment.NavHostFragment;
import br.com.xp.xpviewcomponents.databinding.ItemRadioBinding;
import br.com.xpinc.finance.navigations.model.feedback.ToFeedbackNavDirection;
import br.com.xpinc.finance.navigations.model.feedback.model.FeedbackVO;
import br.com.xpinc.finance.navigations.model.transference.ToTEDNavDirection;
import br.com.xpinc.finance.transference.receipt.collapsed.presentation.CollapsedTransferReceiptActivity;
import br.com.xpinc.finance.transference.ted.R;
import br.com.xpinc.finance.transference.ted.databinding.ActivityTransferenceUsingAgencyAndAccountBinding;
import br.com.xpinc.finance.transference.ui.components.progress_bar.ProgressbarHelper;
import br.com.xpinc.financecomponenents.extensions.ToolbarExtKt;
import br.com.xpinc.financecomponenents.feedback.FeedbackActivity;
import br.com.xpinc.financecomponenents.success.model.ReceiptVO;
import br.com.xpinc.mobile.commons.base.BaseMvvmActivity;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.ViewModelDelegate;
import br.com.xpinc.mobile.commons.flutter.crossing.FlutterCrossingManager;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import br.com.xpinc.mobile.commons.navigation.internal.domain.model.IntentResolver;
import br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection;
import br.com.xpinc.riskgenius.simulate.presentation.PortfolioRiskBottomSheetView$$ExternalSyntheticLambda1;
import br.com.xpinc.stock.R;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.TsExtractor;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.tagmanager.ModuleDescriptor;
import com.google.common.base.Ascii;
import com.xpinc.soma.alerts.SomaAlert;
import com.xpinc.soma.toolbar.SomaProgressBar;
import com.xpinc.soma.toolbar.SomaToolbar;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import o.ICustomTabsService;
import o._CREATION;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 ;2\u00020\u0001:\u0001;B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\r\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\fH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\tH\u0014¢\u0006\u0004\b\u000f\u0010\u0003J\u0019\u0010\u0012\u001a\u00020\u00112\b\u0010\u0005\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0015\u0010\u0003J\u0017\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u001eH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020!H\u0002¢\u0006\u0004\b\u0017\u0010\"R\"\u0010$\u001a\u00020#8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001d\u0010.\u001a\u00020*8C@BX\u0083\u008c\u0002¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b\u001a\u0010-R\u0016\u0010\u001a\u001a\u00020/8\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b.\u00100R\u001b\u0010\u001c\u001a\u0002018CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u00102\u001a\u0004\b\u001c\u00103R\u001b\u0010\u001f\u001a\u0002048CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u00102\u001a\u0004\b\u001f\u00105R\u001b\u0010\u0017\u001a\u0002068CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b7\u00102\u001a\u0004\b.\u00108R\u0014\u0010\u0014\u001a\u0002098\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010:"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/TransferenceUsingAgencyAndAccountActivity;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmActivity;", "<init>", "()V", "", "p0", "p1", "Landroid/content/Intent;", "p2", "", "onActivityResult", "(IILandroid/content/Intent;)V", "Landroid/os/Bundle;", "onCreate", "(Landroid/os/Bundle;)V", "onDestroy", "Landroid/view/MotionEvent;", "", "dispatchTouchEvent", "(Landroid/view/MotionEvent;)Z", "Messages_gKt", "ToggleMessage", "Lbr/com/xpinc/finance/navigations/model/feedback/model/FeedbackVO;", "ColorUtilsCompanion", "(Lbr/com/xpinc/finance/navigations/model/feedback/model/FeedbackVO;)V", "Lbr/com/xpinc/finance/navigations/model/feedback/model/FeedbackVO$Values;", "ColorUtils", "(Lbr/com/xpinc/finance/navigations/model/feedback/model/FeedbackVO$Values;)V", "IsEnabledMessageCompanion", "(I)V", "", "IsEnabledMessage", "(Ljava/lang/String;)V", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVO;", "(Lbr/com/xpinc/financecomponenents/success/model/ReceiptVO;)V", "Lbr/com/xpinc/mobile/commons/flutter/crossing/FlutterCrossingManager;", "flutterCrossingManager", "Lbr/com/xpinc/mobile/commons/flutter/crossing/FlutterCrossingManager;", "getFlutterCrossingManager", "()Lbr/com/xpinc/mobile/commons/flutter/crossing/FlutterCrossingManager;", "setFlutterCrossingManager", "(Lbr/com/xpinc/mobile/commons/flutter/crossing/FlutterCrossingManager;)V", "Lbr/com/xpinc/finance/transference/ted/presentation/TransferenceUsingAgencyAndAccountViewModel;", "ToggleMessageCompanion", "Lbr/com/xpinc/mobile/commons/base/ViewModelDelegate;", "()Lbr/com/xpinc/finance/transference/ted/presentation/TransferenceUsingAgencyAndAccountViewModel;", "FlutterError", "Lbr/com/xpinc/finance/transference/ted/databinding/ActivityTransferenceUsingAgencyAndAccountBinding;", "Lbr/com/xpinc/finance/transference/ted/databinding/ActivityTransferenceUsingAgencyAndAccountBinding;", "Landroidx/navigation/NavController;", "Lkotlin/Lazy;", "()Landroidx/navigation/NavController;", "Landroidx/navigation/NavGraph;", "()Landroidx/navigation/NavGraph;", "Lbr/com/xpinc/finance/transference/ui/components/progress_bar/ProgressbarHelper;", "WakelockPlusApi", "()Lbr/com/xpinc/finance/transference/ui/components/progress_bar/ProgressbarHelper;", "Landroidx/navigation/NavController$OnDestinationChangedListener;", "Landroidx/navigation/NavController$OnDestinationChangedListener;", "Companion_"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TransferenceUsingAgencyAndAccountActivity extends BaseMvvmActivity {

    /* JADX INFO: renamed from: Companion_, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    static final /* synthetic */ KProperty<Object>[] IsEnabledMessageCompanion;
    private static char[] ToggleMessage;
    private static int WakelockPlusApiCodec;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private ActivityTransferenceUsingAgencyAndAccountBinding ColorUtils;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final ViewModelDelegate FlutterError;

    @Inject
    public FlutterCrossingManager flutterCrossingManager;
    private static final byte[] $$c = {60, -23, 83, 101};
    private static final int $$d = ModuleDescriptor.MODULE_VERSION;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {Ascii.SI, 92, -71, -85, 42, -46, 41, -13, 1, 10, -7, -1, -23, Ascii.CAN, Ascii.SO, 0, -18, 6, -2, -34, 44, -2, 3, -15, Ascii.CR, -5, 6, -1, 44, -3, 3, 3, -29, Ascii.US, -11, 3, 7, 38, 9, -1, 0, -15, Ascii.CR, -45, 45, 0, -3, 3};
    private static final int $$b = 1;
    private static int ArtificialStackFrames = 0;
    private static int WakelockPlusApiCompanion = 0;
    private static int Messages_gKt = 1;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Lazy IsEnabledMessageCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.ted.presentation.TransferenceUsingAgencyAndAccountActivity$$ExternalSyntheticLambda1
        private static int ColorUtils = 1;
        private static int FlutterError;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = FlutterError + 91;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                TransferenceUsingAgencyAndAccountActivity.FlutterError(this.IsEnabledMessageCompanion);
                throw null;
            }
            NavController navControllerFlutterError = TransferenceUsingAgencyAndAccountActivity.FlutterError(this.IsEnabledMessageCompanion);
            int i3 = FlutterError + 115;
            ColorUtils = i3 % 128;
            if (i3 % 2 != 0) {
                return navControllerFlutterError;
            }
            throw null;
        }
    });

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Lazy IsEnabledMessage = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.ted.presentation.TransferenceUsingAgencyAndAccountActivity$$ExternalSyntheticLambda2
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = ColorUtils + 61;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                TransferenceUsingAgencyAndAccountActivity.IsEnabledMessageCompanion(this.FlutterError);
                throw null;
            }
            NavGraph navGraphIsEnabledMessageCompanion = TransferenceUsingAgencyAndAccountActivity.IsEnabledMessageCompanion(this.FlutterError);
            int i3 = ColorUtilsCompanion + 41;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            return navGraphIsEnabledMessageCompanion;
        }
    });

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final Lazy ColorUtilsCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.ted.presentation.TransferenceUsingAgencyAndAccountActivity$$ExternalSyntheticLambda3
        private static int ColorUtils = 0;
        private static int IsEnabledMessageCompanion = 1;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 27;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            ProgressbarHelper progressbarHelperIsEnabledMessage = TransferenceUsingAgencyAndAccountActivity.IsEnabledMessage(this.FlutterError);
            if (i3 != 0) {
                int i4 = 17 / 0;
            }
            return progressbarHelperIsEnabledMessage;
        }
    });

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final NavController.OnDestinationChangedListener Messages_gKt = new NavController.OnDestinationChangedListener() { // from class: br.com.xpinc.finance.transference.ted.presentation.TransferenceUsingAgencyAndAccountActivity$$ExternalSyntheticLambda4
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;

        @Override // androidx.navigation.NavController.OnDestinationChangedListener
        public final void IsEnabledMessage(NavController navController, NavDestination navDestination, Bundle bundle) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 67;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            TransferenceUsingAgencyAndAccountActivity.ColorUtilsCompanion(this.IsEnabledMessage, navController, navDestination);
            int i4 = ColorUtilsCompanion + 79;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
    };

    /* JADX WARN: Removed duplicated region for block: B:20:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0027  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0027 -> B:23:0x0029). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(int r6, int r7, short r8) {
        /*
            int r6 = r6 + 4
            int r8 = r8 * 3
            int r0 = 1 - r8
            byte[] r1 = br.com.xpinc.finance.transference.ted.presentation.TransferenceUsingAgencyAndAccountActivity.$$c
            int r7 = r7 + 104
            byte[] r0 = new byte[r0]
            r2 = 0
            int r8 = 0 - r8
            r3 = -1
            if (r1 != 0) goto L15
            r7 = r6
            r4 = r8
            goto L29
        L15:
            r5 = r7
            r7 = r6
            r6 = r5
        L18:
            int r3 = r3 + 1
            byte r4 = (byte) r6
            r0[r3] = r4
            int r7 = r7 + 1
            if (r3 != r8) goto L27
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L27:
            r4 = r1[r7]
        L29:
            int r6 = r6 + r4
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.transference.ted.presentation.TransferenceUsingAgencyAndAccountActivity.$$e(int, int, short):java.lang.String");
    }

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i6;
        int i8 = ~(i7 | i2);
        int i9 = ~(i4 | i2);
        int i10 = ~i4;
        int i11 = ~i2;
        int i12 = i8 | i9 | (~(i10 | i11 | i6));
        int i13 = i8 | (~(i7 | i4)) | i9;
        int i14 = (~(i2 | i6)) | (~(i10 | i2)) | (~(i7 | i11 | i4));
        int i15 = i6 + i4 + i3 + (1880080305 * i5) + (458392769 * i);
        int i16 = i15 * i15;
        int i17 = ((766573918 * i6) - Integer.MIN_VALUE) + (1582236324 * i4) + (i12 * (-407831203)) + (815662406 * i13) + ((-407831203) * i14) + (1174405120 * i3) + (1711276032 * i5) + ((-973078528) * i) + (68288512 * i16);
        int i18 = ((i6 * 319678698) - 2002258816) + (i4 * 319678284) + (i12 * 207) + (i13 * (-414)) + (i14 * 207) + (i3 * 319678491) + (i5 * (-161570901)) + (i * (-1160779685)) + (i16 * (-1109000192));
        int i19 = i17 + (i18 * i18 * (-1432485888));
        return i19 != 1 ? i19 != 2 ? i19 != 3 ? i19 != 4 ? i19 != 5 ? IsEnabledMessageCompanion(objArr) : ToggleMessage(objArr) : FlutterError(objArr) : IsEnabledMessage(objArr) : ColorUtils(objArr) : ColorUtilsCompanion(objArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0027  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0027 -> B:23:0x0030). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(int r6, byte r7, int r8, java.lang.Object[] r9) {
        /*
            byte[] r0 = br.com.xpinc.finance.transference.ted.presentation.TransferenceUsingAgencyAndAccountActivity.$$a
            int r6 = r6 * 3
            int r6 = 36 - r6
            int r1 = 25 - r7
            int r8 = r8 * 3
            int r8 = r8 + 67
            byte[] r1 = new byte[r1]
            int r7 = 24 - r7
            r2 = 0
            if (r0 != 0) goto L17
            r8 = r6
            r3 = r7
            r4 = r2
            goto L30
        L17:
            r3 = r2
        L18:
            int r6 = r6 + 1
            byte r4 = (byte) r8
            r1[r3] = r4
            if (r3 != r7) goto L27
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L27:
            r4 = r0[r6]
            int r3 = r3 + 1
            r5 = r8
            r8 = r6
            r6 = r4
            r4 = r3
            r3 = r5
        L30:
            int r6 = r6 + r3
            r3 = r4
            r5 = r8
            r8 = r6
            r6 = r5
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.transference.ted.presentation.TransferenceUsingAgencyAndAccountActivity.a(int, byte, int, java.lang.Object[]):void");
    }

    public TransferenceUsingAgencyAndAccountActivity() {
        final TransferenceUsingAgencyAndAccountActivity transferenceUsingAgencyAndAccountActivity = this;
        this.FlutterError = new ViewModelDelegate(Reflection.getOrCreateKotlinClass(TransferenceUsingAgencyAndAccountViewModel.class), transferenceUsingAgencyAndAccountActivity, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.finance.transference.ted.presentation.TransferenceUsingAgencyAndAccountActivity$special$$inlined$appViewModel$1
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            private DaggerViewModelFactory FlutterError() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 65;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory vmFactory = transferenceUsingAgencyAndAccountActivity.getVmFactory();
                int i4 = ColorUtilsCompanion + 65;
                FlutterError = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 32 / 0;
                }
                return vmFactory;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                DaggerViewModelFactory daggerViewModelFactoryFlutterError;
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 109;
                FlutterError = i2 % 128;
                if (i2 % 2 != 0) {
                    daggerViewModelFactoryFlutterError = FlutterError();
                    int i3 = 51 / 0;
                } else {
                    daggerViewModelFactoryFlutterError = FlutterError();
                }
                int i4 = FlutterError + 1;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    return daggerViewModelFactoryFlutterError;
                }
                throw null;
            }
        });
    }

    public static final /* synthetic */ void ColorUtils(TransferenceUsingAgencyAndAccountActivity transferenceUsingAgencyAndAccountActivity, FeedbackVO feedbackVO) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 113;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        transferenceUsingAgencyAndAccountActivity.ColorUtilsCompanion(feedbackVO);
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static final /* synthetic */ void ColorUtilsCompanion(TransferenceUsingAgencyAndAccountActivity transferenceUsingAgencyAndAccountActivity, String str) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 11;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        transferenceUsingAgencyAndAccountActivity.IsEnabledMessage(str);
        int i4 = WakelockPlusApiCompanion + 57;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    public static final /* synthetic */ void IsEnabledMessage(TransferenceUsingAgencyAndAccountActivity transferenceUsingAgencyAndAccountActivity, int i) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanion + 41;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        transferenceUsingAgencyAndAccountActivity.IsEnabledMessageCompanion(i);
        if (i4 == 0) {
            int i5 = 37 / 0;
        }
    }

    public static final /* synthetic */ void IsEnabledMessageCompanion(TransferenceUsingAgencyAndAccountActivity transferenceUsingAgencyAndAccountActivity, FeedbackVO.Values values) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 59;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        transferenceUsingAgencyAndAccountActivity.ColorUtils(values);
        if (i3 != 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = WakelockPlusApiCompanion + 125;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public static final /* synthetic */ void IsEnabledMessageCompanion(TransferenceUsingAgencyAndAccountActivity transferenceUsingAgencyAndAccountActivity, ReceiptVO receiptVO) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 105;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        transferenceUsingAgencyAndAccountActivity.ColorUtilsCompanion(receiptVO);
        int i4 = WakelockPlusApiCompanion + 59;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX INFO: renamed from: br.com.xpinc.finance.transference.ted.presentation.TransferenceUsingAgencyAndAccountActivity$Companion_, reason: from kotlin metadata */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\f"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/TransferenceUsingAgencyAndAccountActivity$Companion_;", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/IntentResolver;", "Lbr/com/xpinc/finance/navigations/model/transference/ToTEDNavDirection;", "<init>", "()V", "Landroid/content/Context;", "p0", "", "p1", "Landroid/content/Intent;", "FlutterError", "(Landroid/content/Context;Z)Landroid/content/Intent;", "(Landroid/content/Context;Lbr/com/xpinc/finance/navigations/model/transference/ToTEDNavDirection;)Landroid/content/Intent;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion implements IntentResolver<ToTEDNavDirection> {
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        @Override // br.com.xpinc.mobile.commons.navigation.internal.domain.model.IntentResolver
        public final /* synthetic */ Intent ColorUtilsCompanion(Context context, NavDirection navDirection) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 17;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intent intentFlutterError = FlutterError(context, (ToTEDNavDirection) navDirection);
            int i4 = IsEnabledMessage + 57;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return intentFlutterError;
        }

        public static Intent FlutterError(Context p0, boolean p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intent intent = new Intent(p0, (Class<?>) TransferenceUsingAgencyAndAccountActivity.class);
            intent.putExtra("is_to_same_ownership", p1);
            int i2 = IsEnabledMessageCompanion + 13;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return intent;
        }

        /* JADX WARN: Multi-variable type inference failed */
        private static Intent FlutterError(Context p0, ToTEDNavDirection p1) {
            Intent intent;
            int i;
            int i2 = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            if (p1 instanceof ToTEDNavDirection.FromBankContacts) {
                intent = new Intent(p0, (Class<?>) TransferenceUsingAgencyAndAccountActivity.class);
                intent.putExtra("bank_data", (Parcelable) p1);
                i = IsEnabledMessage + 97;
                IsEnabledMessageCompanion = i % 128;
            } else {
                if (!(p1 instanceof ToTEDNavDirection.FromOwnershipLobby)) {
                    StringBuilder sb = new StringBuilder("You shall not pass! Unknown navDirection {");
                    sb.append(p1);
                    sb.append("}");
                    throw new IllegalArgumentException(sb.toString());
                }
                intent = new Intent(p0, (Class<?>) TransferenceUsingAgencyAndAccountActivity.class);
                i = IsEnabledMessageCompanion + 115;
                IsEnabledMessage = i % 128;
            }
            int i3 = i % 2;
            return intent;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final FlutterCrossingManager getFlutterCrossingManager() {
        int i = 2 % 2;
        FlutterCrossingManager flutterCrossingManager = this.flutterCrossingManager;
        if (flutterCrossingManager != null) {
            int i2 = WakelockPlusApiCompanion + 99;
            Messages_gKt = i2 % 128;
            int i3 = i2 % 2;
            return flutterCrossingManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        int i4 = WakelockPlusApiCompanion + 71;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    static {
        WakelockPlusApiCodec = 1;
        ColorUtilsCompanion();
        IsEnabledMessageCompanion = new KProperty[]{Reflection.mutableProperty1(new MutablePropertyReference1Impl(TransferenceUsingAgencyAndAccountActivity.class, "vm", "getVm()Lbr/com/xpinc/finance/transference/ted/presentation/TransferenceUsingAgencyAndAccountViewModel;", 0))};
        INSTANCE = new Companion(null);
        int i = ArtificialStackFrames + 63;
        WakelockPlusApiCodec = i % 128;
        if (i % 2 == 0) {
            int i2 = 28 / 0;
        }
    }

    private final TransferenceUsingAgencyAndAccountViewModel ColorUtils() {
        ViewModelDelegate viewModelDelegate;
        TransferenceUsingAgencyAndAccountActivity transferenceUsingAgencyAndAccountActivity;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 69;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            viewModelDelegate = this.FlutterError;
            transferenceUsingAgencyAndAccountActivity = this;
            kProperty = IsEnabledMessageCompanion[0];
        } else {
            viewModelDelegate = this.FlutterError;
            transferenceUsingAgencyAndAccountActivity = this;
            kProperty = IsEnabledMessageCompanion[0];
        }
        TransferenceUsingAgencyAndAccountViewModel transferenceUsingAgencyAndAccountViewModel = (TransferenceUsingAgencyAndAccountViewModel) viewModelDelegate.FlutterError(transferenceUsingAgencyAndAccountActivity, kProperty);
        int i3 = Messages_gKt + 81;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return transferenceUsingAgencyAndAccountViewModel;
        }
        throw null;
    }

    private final NavController IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 45;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        NavController navController = (NavController) this.IsEnabledMessageCompanion.getValue();
        int i4 = WakelockPlusApiCompanion + 125;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return navController;
        }
        throw null;
    }

    private static final NavController ColorUtils(TransferenceUsingAgencyAndAccountActivity transferenceUsingAgencyAndAccountActivity) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 9;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(transferenceUsingAgencyAndAccountActivity, "");
        Fragment fragmentFindFragmentById = transferenceUsingAgencyAndAccountActivity.getSupportFragmentManager().findFragmentById(R.id.ICustomTabsService_Parcel);
        Intrinsics.checkNotNull(fragmentFindFragmentById, "");
        NavController navControllerFlutterError = ((NavHostFragment) fragmentFindFragmentById).FlutterError();
        int i4 = WakelockPlusApiCompanion + 25;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return navControllerFlutterError;
    }

    private final NavGraph IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 81;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return (NavGraph) this.IsEnabledMessage.getValue();
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final NavGraph Messages_gKt(TransferenceUsingAgencyAndAccountActivity transferenceUsingAgencyAndAccountActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 67;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(transferenceUsingAgencyAndAccountActivity, "");
            return transferenceUsingAgencyAndAccountActivity.IsEnabledMessageCompanion().WakelockPlusApiCompanion().IsEnabledMessage(R.navigation.FlutterError);
        }
        Intrinsics.checkNotNullParameter(transferenceUsingAgencyAndAccountActivity, "");
        int i3 = 71 / 0;
        return transferenceUsingAgencyAndAccountActivity.IsEnabledMessageCompanion().WakelockPlusApiCompanion().IsEnabledMessage(R.navigation.FlutterError);
    }

    private final ProgressbarHelper FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 47;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ProgressbarHelper progressbarHelper = (ProgressbarHelper) this.ColorUtilsCompanion.getValue();
        int i4 = Messages_gKt + 9;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return progressbarHelper;
        }
        throw null;
    }

    private static final ProgressbarHelper ToggleMessageCompanion(TransferenceUsingAgencyAndAccountActivity transferenceUsingAgencyAndAccountActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 47;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(transferenceUsingAgencyAndAccountActivity, "");
        ActivityTransferenceUsingAgencyAndAccountBinding activityTransferenceUsingAgencyAndAccountBinding = transferenceUsingAgencyAndAccountActivity.ColorUtils;
        if (activityTransferenceUsingAgencyAndAccountBinding == null) {
            int i4 = Messages_gKt + 45;
            WakelockPlusApiCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i5 = Messages_gKt + 1;
            WakelockPlusApiCompanion = i5 % 128;
            int i6 = i5 % 2;
            activityTransferenceUsingAgencyAndAccountBinding = null;
        }
        SomaProgressBar somaProgressBar = activityTransferenceUsingAgencyAndAccountBinding.ColorUtils;
        Intrinsics.checkNotNullExpressionValue(somaProgressBar, "");
        return new ProgressbarHelper(somaProgressBar, transferenceUsingAgencyAndAccountActivity.IsEnabledMessageCompanion());
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        int i;
        TransferenceUsingAgencyAndAccountActivity transferenceUsingAgencyAndAccountActivity = (TransferenceUsingAgencyAndAccountActivity) objArr[0];
        NavController navController = (NavController) objArr[1];
        NavDestination navDestination = (NavDestination) objArr[2];
        int i2 = 2 % 2;
        int i3 = Messages_gKt + 21;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        Intrinsics.checkNotNullParameter(transferenceUsingAgencyAndAccountActivity, "");
        Intrinsics.checkNotNullParameter(navController, "");
        Intrinsics.checkNotNullParameter(navDestination, "");
        ActivityTransferenceUsingAgencyAndAccountBinding activityTransferenceUsingAgencyAndAccountBinding = transferenceUsingAgencyAndAccountActivity.ColorUtils;
        if (activityTransferenceUsingAgencyAndAccountBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i5 = Messages_gKt + 95;
            WakelockPlusApiCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 4 % 4;
            }
            activityTransferenceUsingAgencyAndAccountBinding = null;
        }
        activityTransferenceUsingAgencyAndAccountBinding.IsEnabledMessage.setTitle(navDestination.ToggleMessage);
        if (navDestination.Messages_gKt == R.id.ICustomTabsCallbackStub) {
            transferenceUsingAgencyAndAccountActivity.FlutterError().IsEnabledMessageCompanion();
            i = Messages_gKt + 79;
        } else {
            transferenceUsingAgencyAndAccountActivity.FlutterError().FlutterError();
            i = Messages_gKt + 39;
        }
        WakelockPlusApiCompanion = i % 128;
        int i7 = i % 2;
        transferenceUsingAgencyAndAccountActivity.FlutterError().ColorUtils(navDestination);
        return null;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    public final void onActivityResult(int p0, int p1, Intent p2) {
        int i = 2 % 2;
        super.onActivityResult(p0, p1, p2);
        if (p0 == 4421) {
            int i2 = WakelockPlusApiCompanion + 71;
            Messages_gKt = i2 % 128;
            if (i2 % 2 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            if (p1 == 0) {
                finishAffinity();
                int i3 = WakelockPlusApiCompanion + 117;
                Messages_gKt = i3 % 128;
                int i4 = i3 % 2;
            }
        }
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 117;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate(p0);
        ActivityTransferenceUsingAgencyAndAccountBinding activityTransferenceUsingAgencyAndAccountBinding = (ActivityTransferenceUsingAgencyAndAccountBinding) DataBindingUtil.setContentView(this, R.layout.FlutterError);
        getLifecycle().addObserver(ColorUtils());
        activityTransferenceUsingAgencyAndAccountBinding.setLifecycleOwner(this);
        this.ColorUtils = activityTransferenceUsingAgencyAndAccountBinding;
        Messages_gKt();
        ToggleMessage();
        ProgressbarHelper.FlutterError(FlutterError(), this.Messages_gKt);
        int i4 = Messages_gKt + 85;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        TransferenceUsingAgencyAndAccountActivity transferenceUsingAgencyAndAccountActivity = (TransferenceUsingAgencyAndAccountActivity) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 23;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        super.onDestroy();
        transferenceUsingAgencyAndAccountActivity.FlutterError().FlutterError(transferenceUsingAgencyAndAccountActivity.Messages_gKt);
        int i4 = Messages_gKt + 95;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        TransferenceUsingAgencyAndAccountActivity transferenceUsingAgencyAndAccountActivity = (TransferenceUsingAgencyAndAccountActivity) objArr[0];
        MotionEvent motionEvent = (MotionEvent) objArr[1];
        int i = 2 % 2;
        if (transferenceUsingAgencyAndAccountActivity.getCurrentFocus() != null) {
            Object systemService = transferenceUsingAgencyAndAccountActivity.getSystemService("input_method");
            Intrinsics.checkNotNull(systemService, "");
            InputMethodManager inputMethodManager = (InputMethodManager) systemService;
            View currentFocus = transferenceUsingAgencyAndAccountActivity.getCurrentFocus();
            inputMethodManager.hideSoftInputFromWindow(currentFocus != null ? currentFocus.getWindowToken() : null, 0);
            int i2 = WakelockPlusApiCompanion + 17;
            Messages_gKt = i2 % 128;
            int i3 = i2 % 2;
        }
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        int i4 = Messages_gKt + 41;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return Boolean.valueOf(zDispatchTouchEvent);
    }

    private final void Messages_gKt() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 51;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ActivityTransferenceUsingAgencyAndAccountBinding activityTransferenceUsingAgencyAndAccountBinding = this.ColorUtils;
        if (activityTransferenceUsingAgencyAndAccountBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = WakelockPlusApiCompanion + 73;
            Messages_gKt = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 4 / 5;
            }
            activityTransferenceUsingAgencyAndAccountBinding = null;
        }
        SomaToolbar somaToolbar = activityTransferenceUsingAgencyAndAccountBinding.IsEnabledMessage;
        Intrinsics.checkNotNullExpressionValue(somaToolbar, "");
        ToolbarExtKt.ColorUtilsCompanion(somaToolbar, this, getResources().getString(R.string.AudioAttributesImplApi26Parcelizer), true, Integer.valueOf(R.drawable.FlutterError), new Function0() { // from class: br.com.xpinc.finance.transference.ted.presentation.TransferenceUsingAgencyAndAccountActivity$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = 2 % 2;
                int i7 = ColorUtils + 9;
                FlutterError = i7 % 128;
                int i8 = i7 % 2;
                Unit unit = (Unit) TransferenceUsingAgencyAndAccountActivity.IsEnabledMessageCompanion(R.drawable.ColorUtils(), new Object[]{this.IsEnabledMessageCompanion}, R.drawable.ColorUtils(), R.drawable.ColorUtils(), -295897927, R.drawable.ColorUtils(), 295897931);
                int i9 = FlutterError + 15;
                ColorUtils = i9 % 128;
                if (i9 % 2 != 0) {
                    return unit;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        TransferenceUsingAgencyAndAccountActivity transferenceUsingAgencyAndAccountActivity = (TransferenceUsingAgencyAndAccountActivity) objArr[0];
        int i = 2 % 2;
        int i2 = Messages_gKt + 55;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(transferenceUsingAgencyAndAccountActivity, "");
        transferenceUsingAgencyAndAccountActivity.onBackPressed();
        Unit unit = Unit.INSTANCE;
        int i4 = Messages_gKt + 35;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private final void ToggleMessage() {
        int i = 2 % 2;
        TransferenceUsingAgencyAndAccountActivity transferenceUsingAgencyAndAccountActivity = this;
        ColorUtils().WakelockPlusApiCompanionExternalSyntheticLambda1().observe(transferenceUsingAgencyAndAccountActivity, new TransferenceUsingAgencyAndAccountActivity$sam$androidx_lifecycle_Observer$0(new TransferenceUsingAgencyAndAccountActivity$setupObservers$1(this)));
        ColorUtils().WakelockPlusApi().observe(transferenceUsingAgencyAndAccountActivity, new TransferenceUsingAgencyAndAccountActivity$sam$androidx_lifecycle_Observer$0(new TransferenceUsingAgencyAndAccountActivity$setupObservers$2(this)));
        ColorUtils().ToggleMessageCompanion().observe(transferenceUsingAgencyAndAccountActivity, new TransferenceUsingAgencyAndAccountActivity$sam$androidx_lifecycle_Observer$0(new TransferenceUsingAgencyAndAccountActivity$setupObservers$3(this)));
        ColorUtils().WakelockPlusApiCompanion().observe(transferenceUsingAgencyAndAccountActivity, new TransferenceUsingAgencyAndAccountActivity$sam$androidx_lifecycle_Observer$0(new TransferenceUsingAgencyAndAccountActivity$setupObservers$4(this)));
        ((SingleLiveEvent) TransferenceUsingAgencyAndAccountViewModel.IsEnabledMessageCompanion(1163937741, new Object[]{ColorUtils()}, ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), -1163937737)).observe(transferenceUsingAgencyAndAccountActivity, new TransferenceUsingAgencyAndAccountActivity$sam$androidx_lifecycle_Observer$0(new TransferenceUsingAgencyAndAccountActivity$setupObservers$5(this)));
        int i2 = Messages_gKt + 31;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private final void ColorUtilsCompanion(FeedbackVO p0) {
        int i = 2 % 2;
        FeedbackActivity.Companion companion = FeedbackActivity.ColorUtils;
        startActivity(FeedbackActivity.Companion.ColorUtils(this, new ToFeedbackNavDirection(p0)));
        finish();
        int i2 = WakelockPlusApiCompanion + 97;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 14 / 0;
        }
    }

    private final void ColorUtils(FeedbackVO.Values p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 73;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        StyleTextExtensionKt.IsEnabledMessage(p0.getDescription(), Style.FlutterError);
        String infoDescription = p0.getInfoDescription();
        if (infoDescription != null) {
            StyleTextExtensionKt.IsEnabledMessage(infoDescription, Style.FlutterError);
        }
        FeedbackActivity.Companion companion = FeedbackActivity.ColorUtils;
        startActivity(FeedbackActivity.Companion.ColorUtils(this, new ToFeedbackNavDirection(p0)));
        finish();
        int i4 = WakelockPlusApiCompanion + 41;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void IsEnabledMessageCompanion(int p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 51;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessage().ColorUtils(p0);
            NavController navControllerIsEnabledMessageCompanion = IsEnabledMessageCompanion();
            NavGraph navGraphIsEnabledMessage = IsEnabledMessage();
            Intrinsics.checkNotNullParameter(navGraphIsEnabledMessage, "");
            navControllerIsEnabledMessageCompanion.IsEnabledMessage(navGraphIsEnabledMessage, null);
            return;
        }
        IsEnabledMessage().ColorUtils(p0);
        NavController navControllerIsEnabledMessageCompanion2 = IsEnabledMessageCompanion();
        NavGraph navGraphIsEnabledMessage2 = IsEnabledMessage();
        Intrinsics.checkNotNullParameter(navGraphIsEnabledMessage2, "");
        navControllerIsEnabledMessageCompanion2.IsEnabledMessage(navGraphIsEnabledMessage2, null);
        throw null;
    }

    private final void IsEnabledMessage(String p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 91;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        SomaAlert.Companion companion = SomaAlert.INSTANCE;
        TransferenceUsingAgencyAndAccountActivity transferenceUsingAgencyAndAccountActivity = this;
        SomaAlert.Companion.IsEnabledMessage(transferenceUsingAgencyAndAccountActivity, null, p0, SomaAlert.Mode.Type.ColorUtilsCompanion, SomaAlert.Gravity.Type.ColorUtils, 4000L, false, 66).show();
        int i4 = Messages_gKt + 125;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void ColorUtilsCompanion(ReceiptVO p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 35;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            CollapsedTransferReceiptActivity.Companion companion = CollapsedTransferReceiptActivity.INSTANCE;
            startActivity(CollapsedTransferReceiptActivity.Companion.ColorUtilsCompanion(this, p0));
            finishAffinity();
            int i3 = 96 / 0;
        } else {
            CollapsedTransferReceiptActivity.Companion companion2 = CollapsedTransferReceiptActivity.INSTANCE;
            startActivity(CollapsedTransferReceiptActivity.Companion.ColorUtilsCompanion(this, p0));
            finishAffinity();
        }
        int i4 = Messages_gKt + 9;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private static void b(boolean z, int[] iArr, byte[] bArr, Object[] objArr) throws Throwable {
        int i;
        int i2 = 2 % 2;
        _CREATION _creation = new _CREATION();
        char c = 0;
        int i3 = iArr[0];
        int i4 = iArr[1];
        int i5 = iArr[2];
        int i6 = iArr[3];
        char[] cArr = ToggleMessage;
        int i7 = -1;
        if (cArr != null) {
            int length = cArr.length;
            char[] cArr2 = new char[length];
            int i8 = 0;
            while (i8 < length) {
                try {
                    Object[] objArr2 = new Object[1];
                    objArr2[c] = Integer.valueOf(cArr[i8]);
                    Object objColorUtils = ICustomTabsService.ColorUtils(515509154);
                    if (objColorUtils == null) {
                        byte b = (byte) i7;
                        byte b2 = (byte) (b + 1);
                        objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 65427), 3080 - (ViewConfiguration.getJumpTapTimeout() >> 16), (ViewConfiguration.getLongPressTimeout() >> 16) + 40, -452356506, false, $$e(b, b2, b2), new Class[]{Integer.TYPE});
                    }
                    cArr2[i8] = ((Character) ((Method) objColorUtils).invoke(null, objArr2)).charValue();
                    i8++;
                    c = 0;
                    i7 = -1;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }
            cArr = cArr2;
        }
        char[] cArr3 = new char[i4];
        System.arraycopy(cArr, i3, cArr3, 0, i4);
        if (bArr != null) {
            int i9 = $11 + 69;
            $10 = i9 % 128;
            int i10 = i9 % 2;
            char[] cArr4 = new char[i4];
            _creation.FlutterError = 0;
            char c2 = 0;
            while (_creation.FlutterError < i4) {
                int i11 = $11 + 15;
                $10 = i11 % 128;
                int i12 = i11 % 2;
                if (bArr[_creation.FlutterError] == 1) {
                    int i13 = $11 + 109;
                    $10 = i13 % 128;
                    int i14 = i13 % 2;
                    int i15 = _creation.FlutterError;
                    Object[] objArr3 = {Integer.valueOf(cArr3[_creation.FlutterError]), Integer.valueOf(c2)};
                    Object objColorUtils2 = ICustomTabsService.ColorUtils(-1316338894);
                    if (objColorUtils2 == null) {
                        byte b3 = (byte) (-1);
                        byte b4 = (byte) (-b3);
                        objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) ((-1) - TextUtils.indexOf((CharSequence) "", '0', 0)), 981 - (ViewConfiguration.getPressedStateDuration() >> 16), (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 48, 1245306614, false, $$e(b3, b4, (byte) (b4 - 1)), new Class[]{Integer.TYPE, Integer.TYPE});
                    }
                    cArr4[i15] = ((Character) ((Method) objColorUtils2).invoke(null, objArr3)).charValue();
                } else {
                    int i16 = _creation.FlutterError;
                    Object[] objArr4 = {Integer.valueOf(cArr3[_creation.FlutterError]), Integer.valueOf(c2)};
                    Object objColorUtils3 = ICustomTabsService.ColorUtils(1757979146);
                    if (objColorUtils3 == null) {
                        objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) ((-1) - TextUtils.indexOf((CharSequence) "", '0', 0, 0)), ExpandableListView.getPackedPositionChild(0L) + 221, (ViewConfiguration.getScrollDefaultDelay() >> 16) + 27, -1820639282, false, "f", new Class[]{Integer.TYPE, Integer.TYPE});
                    }
                    cArr4[i16] = ((Character) ((Method) objColorUtils3).invoke(null, objArr4)).charValue();
                }
                c2 = cArr4[_creation.FlutterError];
                try {
                    Object[] objArr5 = {_creation, _creation};
                    Object objColorUtils4 = ICustomTabsService.ColorUtils(-1513402235);
                    if (objColorUtils4 == null) {
                        byte b5 = (byte) (-1);
                        byte b6 = (byte) (b5 + 3);
                        objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (Gravity.getAbsoluteGravity(0, 0) + 65428), 3080 - (KeyEvent.getMaxKeyCode() >> 16), 40 - (KeyEvent.getMaxKeyCode() >> 16), 1584975169, false, $$e(b5, b6, (byte) (b6 - 2)), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objColorUtils4).invoke(null, objArr5);
                } catch (Throwable th2) {
                    Throwable cause2 = th2.getCause();
                    if (cause2 == null) {
                        throw th2;
                    }
                    throw cause2;
                }
            }
            cArr3 = cArr4;
        }
        if (i6 > 0) {
            int i17 = $10 + 67;
            $11 = i17 % 128;
            if (i17 % 2 == 0) {
                char[] cArr5 = new char[i4];
                i = 0;
                System.arraycopy(cArr3, 0, cArr5, 0, i4);
                System.arraycopy(cArr5, 0, cArr3, i4 >>> i6, i6);
                System.arraycopy(cArr5, i6, cArr3, 1, i4 >> i6);
            } else {
                i = 0;
                char[] cArr6 = new char[i4];
                System.arraycopy(cArr3, 0, cArr6, 0, i4);
                int i18 = i4 - i6;
                System.arraycopy(cArr6, 0, cArr3, i18, i6);
                System.arraycopy(cArr6, i6, cArr3, 0, i18);
            }
        } else {
            i = 0;
        }
        if (z) {
            char[] cArr7 = new char[i4];
            _creation.FlutterError = i;
            while (_creation.FlutterError < i4) {
                cArr7[_creation.FlutterError] = cArr3[(i4 - _creation.FlutterError) - 1];
                _creation.FlutterError++;
                int i19 = $11 + 93;
                $10 = i19 % 128;
                int i20 = i19 % 2;
            }
            cArr3 = cArr7;
        }
        if (i5 > 0) {
            _creation.FlutterError = 0;
            while (_creation.FlutterError < i4) {
                cArr3[_creation.FlutterError] = (char) (cArr3[_creation.FlutterError] - iArr[2]);
                _creation.FlutterError++;
                int i21 = $11 + 71;
                $10 = i21 % 128;
                int i22 = i21 % 2;
            }
        }
        objArr[0] = new String(cArr3);
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) throws Throwable {
        Object[] objArr2;
        TransferenceUsingAgencyAndAccountActivity transferenceUsingAgencyAndAccountActivity = (TransferenceUsingAgencyAndAccountActivity) objArr[0];
        int i = 2 % 2;
        super.attachBaseContext((Context) objArr[1]);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char cResolveOpacity = (char) Drawable.resolveOpacity(0, 0);
            int iIndexOf = TextUtils.indexOf((CharSequence) "", '0') + 873;
            int iLastIndexOf = 34 - TextUtils.lastIndexOf("", '0', 0, 0);
            byte[] bArr = $$a;
            Object[] objArr3 = new Object[1];
            a((byte) (-bArr[34]), bArr[15], (byte) (-bArr[18]), objArr3);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(cResolveOpacity, iIndexOf, iLastIndexOf, 573025130, false, (String) objArr3[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr4 = new Object[1];
        b(false, new int[]{0, 22, 0, 0}, new byte[]{1, 1, 0, 0, 1, 0, 1, 0, 1, 0, 1, 1, 0, 0, 1, 1, 0, 0, 1, 1, 0, 0}, objArr4);
        Class<?> cls = Class.forName((String) objArr4[0]);
        Object[] objArr5 = new Object[1];
        b(false, new int[]{22, 15, 121, 0}, new byte[]{0, 1, 1, 1, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 0}, objArr5);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr5[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char packedPositionGroup = (char) ExpandableListView.getPackedPositionGroup(0L);
            int i2 = (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 872;
            int scrollBarFadeDuration = 35 - (ViewConfiguration.getScrollBarFadeDuration() >> 16);
            byte[] bArr2 = $$a;
            Object[] objArr6 = new Object[1];
            a(bArr2[22], bArr2[0], bArr2[15], objArr6);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(packedPositionGroup, i2, scrollBarFadeDuration, -1719256914, false, (String) objArr6[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char offsetBefore = (char) TextUtils.getOffsetBefore("", 0);
                int i3 = (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 871;
                int iIndexOf2 = 35 - TextUtils.indexOf("", "", 0);
                byte[] bArr3 = $$a;
                Object[] objArr7 = new Object[1];
                a(bArr3[15], bArr3[24], (byte) $$b, objArr7);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(offsetBefore, i3, iIndexOf2, 1224434860, false, (String) objArr7[0], null);
            }
            Object[] objArr8 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr2 = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i4 = ((int[]) objArr8[2])[0];
            int i5 = ((int[]) objArr8[3])[0];
            String[] strArr = (String[]) objArr8[1];
            int elapsedCpuTime = (int) Process.getElapsedCpuTime();
            int i6 = (-1717340310) + (((~((~elapsedCpuTime) | 308353381)) | (-847239552)) * 529) + (((~(elapsedCpuTime | 308353381)) | (-847237152)) * 529) + 1748170463;
            int i7 = (i6 << 13) ^ i6;
            int i8 = i7 ^ (i7 >>> 17);
            ((int[]) objArr2[0])[0] = i8 ^ (i8 << 5);
        } else {
            Object[] objArr9 = new Object[1];
            b(false, new int[]{37, 16, 0, 11}, new byte[]{0, 1, 1, 1, 1, 1, 0, 0, 1, 1, 0, 1, 1, 1, 1, 1}, objArr9);
            Class<?> cls2 = Class.forName((String) objArr9[0]);
            Object[] objArr10 = new Object[1];
            b(true, new int[]{53, 16, 95, 0}, new byte[]{0, 1, 1, 0, 1, 1, 0, 1, 1, 1, 1, 1, 0, 1, 1, 1}, objArr10);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr10[0], Object.class).invoke(null, transferenceUsingAgencyAndAccountActivity)).intValue();
            try {
                Object[] objArr11 = {-1752642157};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) View.resolveSize(0, 0), TextUtils.indexOf("", "") + 1188, ExpandableListView.getPackedPositionType(0L) + 33, 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr12 = {Integer.valueOf(iIntValue), 0, 1748170463, ((Constructor) objColorUtils4).newInstance(objArr11), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char trimmedLength = (char) TextUtils.getTrimmedLength("");
                    int iArgb = Color.argb(0, 0, 0, 0) + 872;
                    int jumpTapTimeout = (ViewConfiguration.getJumpTapTimeout() >> 16) + 35;
                    byte[] bArr4 = $$a;
                    Object[] objArr13 = new Object[1];
                    a(bArr4[15], bArr4[24], (byte) $$b, objArr13);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(trimmedLength, iArgb, jumpTapTimeout, -905420359, false, (String) objArr13[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) ((-1) - TextUtils.lastIndexOf("", '0', 0, 0)), 1090 - View.MeasureSpec.getMode(0), (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 51), Boolean.TYPE});
                }
                objArr2 = (Object[]) ((Method) objColorUtils5).invoke(null, objArr12);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char windowTouchSlop = (char) (ViewConfiguration.getWindowTouchSlop() >> 8);
                    int iMyTid = (Process.myTid() >> 22) + 872;
                    int maximumDrawingCacheSize = (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 35;
                    byte[] bArr5 = $$a;
                    Object[] objArr14 = new Object[1];
                    a(bArr5[15], bArr5[24], (byte) $$b, objArr14);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(windowTouchSlop, iMyTid, maximumDrawingCacheSize, 1224434860, false, (String) objArr14[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr2);
                try {
                    Object[] objArr15 = new Object[1];
                    b(false, new int[]{0, 22, 0, 0}, new byte[]{1, 1, 0, 0, 1, 0, 1, 0, 1, 0, 1, 1, 0, 0, 1, 1, 0, 0, 1, 1, 0, 0}, objArr15);
                    Class<?> cls3 = Class.forName((String) objArr15[0]);
                    Object[] objArr16 = new Object[1];
                    b(false, new int[]{22, 15, 121, 0}, new byte[]{0, 1, 1, 1, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 0}, objArr16);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr16[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char capsMode = (char) TextUtils.getCapsMode("", 0, 0);
                        int iKeyCodeFromString = KeyEvent.keyCodeFromString("") + 872;
                        int iLastIndexOf2 = 34 - TextUtils.lastIndexOf("", '0', 0);
                        byte[] bArr6 = $$a;
                        Object[] objArr17 = new Object[1];
                        a(bArr6[22], bArr6[0], bArr6[15], objArr17);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(capsMode, iKeyCodeFromString, iLastIndexOf2, -1719256914, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char cArgb = (char) Color.argb(0, 0, 0, 0);
                        int keyRepeatTimeout = 872 - (ViewConfiguration.getKeyRepeatTimeout() >> 16);
                        int i9 = 34 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1));
                        byte[] bArr7 = $$a;
                        Object[] objArr18 = new Object[1];
                        a((byte) (-bArr7[34]), bArr7[15], (byte) (-bArr7[18]), objArr18);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(cArgb, keyRepeatTimeout, i9, 573025130, false, (String) objArr18[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
                } catch (Exception unused) {
                    throw new RuntimeException();
                }
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th;
            }
        }
        if (((int[]) objArr2[2])[0] != ((int[]) objArr2[3])[0]) {
            ArrayList arrayList = new ArrayList();
            String[] strArr2 = (String[]) objArr2[1];
            if (strArr2 == null) {
                throw null;
            }
            int i10 = WakelockPlusApiCompanion + 47;
            Messages_gKt = i10 % 128;
            int i11 = i10 % 2;
            for (String str : strArr2) {
                arrayList.add(str);
            }
            throw null;
        }
        int i12 = Messages_gKt + 65;
        WakelockPlusApiCompanion = i12 % 128;
        int i13 = i12 % 2;
        Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i14 = ((int[]) objArr2[0])[0];
        int i15 = ((int[]) objArr2[2])[0];
        int i16 = ((int[]) objArr2[3])[0];
        String[] strArr3 = (String[]) objArr2[1];
        int i17 = i14 + (((~((~r2) | (-974422041))) * TsExtractor.TS_STREAM_TYPE_HDMV_DTS) - 1036787564) + (((~(Process.myPid() | (-974422041))) | 550496) * TsExtractor.TS_STREAM_TYPE_HDMV_DTS);
        int i18 = (i17 << 13) ^ i17;
        int i19 = i18 ^ (i18 >>> 17);
        ((int[]) objArr19[0])[0] = i19 ^ (i19 << 5);
        int i20 = Messages_gKt + 69;
        WakelockPlusApiCompanion = i20 % 128;
        if (i20 % 2 == 0) {
            return null;
        }
        throw null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        TransferenceUsingAgencyAndAccountActivity transferenceUsingAgencyAndAccountActivity = (TransferenceUsingAgencyAndAccountActivity) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 83;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) IsEnabledMessageCompanion(R.drawable.ColorUtils(), new Object[]{transferenceUsingAgencyAndAccountActivity}, R.drawable.ColorUtils(), R.drawable.ColorUtils(), -1831268944, R.drawable.ColorUtils(), 1831268945);
        int i4 = WakelockPlusApiCompanion + 109;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static void ColorUtilsCompanion() {
        ToggleMessage = new char[]{7789, 7738, 7732, 7734, 7725, 7729, 7739, 7700, 7699, 7724, 7693, 7709, 7739, 7723, 7726, 7729, 7732, 7685, 7690, 7728, 7732, 7738, 7730, 7868, 7810, 7868, 7863, 7864, 7808, 7817, 7817, 7809, 7810, 7860, 7866, 7865, 7871, 7787, 7739, 7738, 7735, 7703, 7709, 7739, 7723, 7726, 7729, 7732, 7734, 7736, 7734, 7734, 7706, 7743, 7838, 7829, 7909, 7913, 7825, 7828, 7918, 7906, 7816, 7824, 7824, 7821, 7829, 7838, 7832};
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        IsEnabledMessageCompanion(R.drawable.ColorUtils(), new Object[]{this, context}, PortfolioRiskBottomSheetView$$ExternalSyntheticLambda1.IsEnabledMessageCompanion(), PortfolioRiskBottomSheetView$$ExternalSyntheticLambda1.IsEnabledMessageCompanion(), -619444618, PortfolioRiskBottomSheetView$$ExternalSyntheticLambda1.IsEnabledMessageCompanion(), 619444623);
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 95;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        int i4 = Messages_gKt + 17;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 94 / 0;
        }
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 53;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        int i4 = WakelockPlusApiCompanion + 33;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 43;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        int i4 = WakelockPlusApiCompanion + 67;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setFlutterCrossingManager(FlutterCrossingManager flutterCrossingManager) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 79;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(flutterCrossingManager, "");
        this.flutterCrossingManager = flutterCrossingManager;
        int i4 = WakelockPlusApiCompanion + 101;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        IsEnabledMessageCompanion(PortfolioRiskBottomSheetView$$ExternalSyntheticLambda1.IsEnabledMessageCompanion(), new Object[]{this}, PortfolioRiskBottomSheetView$$ExternalSyntheticLambda1.IsEnabledMessageCompanion(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.abc_action_menu_overflow_description).substring(4, 7).length() + 1094341032, 2060593654, R.drawable.ColorUtils(), -2060593652);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent p0) {
        return ((Boolean) IsEnabledMessageCompanion(PortfolioRiskBottomSheetView$$ExternalSyntheticLambda1.IsEnabledMessageCompanion(), new Object[]{this, p0}, PortfolioRiskBottomSheetView$$ExternalSyntheticLambda1.IsEnabledMessageCompanion(), PortfolioRiskBottomSheetView$$ExternalSyntheticLambda1.IsEnabledMessageCompanion(), -161255442, PortfolioRiskBottomSheetView$$ExternalSyntheticLambda1.IsEnabledMessageCompanion(), 161255442)).booleanValue();
    }

    private static final Unit ToggleMessage(TransferenceUsingAgencyAndAccountActivity transferenceUsingAgencyAndAccountActivity) {
        return (Unit) IsEnabledMessageCompanion(R.drawable.ColorUtils(), new Object[]{transferenceUsingAgencyAndAccountActivity}, R.drawable.ColorUtils(), R.drawable.ColorUtils(), -1831268944, R.drawable.ColorUtils(), 1831268945);
    }

    private static final void IsEnabledMessage(TransferenceUsingAgencyAndAccountActivity transferenceUsingAgencyAndAccountActivity, NavController navController, NavDestination navDestination) {
        IsEnabledMessageCompanion(R.drawable.ColorUtils(), new Object[]{transferenceUsingAgencyAndAccountActivity, navController, navDestination}, R.drawable.ColorUtils(), R.drawable.ColorUtils(), -937835751, R.drawable.ColorUtils(), 937835754);
    }

    public static /* synthetic */ ProgressbarHelper IsEnabledMessage(TransferenceUsingAgencyAndAccountActivity transferenceUsingAgencyAndAccountActivity) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 119;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        ProgressbarHelper progressbarHelperToggleMessageCompanion = ToggleMessageCompanion(transferenceUsingAgencyAndAccountActivity);
        if (i3 != 0) {
            int i4 = 43 / 0;
        }
        return progressbarHelperToggleMessageCompanion;
    }

    public static /* synthetic */ void ColorUtilsCompanion(TransferenceUsingAgencyAndAccountActivity transferenceUsingAgencyAndAccountActivity, NavController navController, NavDestination navDestination) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 87;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(R.drawable.ColorUtils(), new Object[]{transferenceUsingAgencyAndAccountActivity, navController, navDestination}, R.drawable.ColorUtils(), R.drawable.ColorUtils(), -937835751, R.drawable.ColorUtils(), 937835754);
        int i4 = Messages_gKt + 71;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ NavController FlutterError(TransferenceUsingAgencyAndAccountActivity transferenceUsingAgencyAndAccountActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 91;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils(transferenceUsingAgencyAndAccountActivity);
            throw null;
        }
        NavController navControllerColorUtils = ColorUtils(transferenceUsingAgencyAndAccountActivity);
        int i3 = WakelockPlusApiCompanion + 69;
        Messages_gKt = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 54 / 0;
        }
        return navControllerColorUtils;
    }

    public static /* synthetic */ NavGraph IsEnabledMessageCompanion(TransferenceUsingAgencyAndAccountActivity transferenceUsingAgencyAndAccountActivity) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 55;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Messages_gKt(transferenceUsingAgencyAndAccountActivity);
            throw null;
        }
        NavGraph navGraphMessages_gKt = Messages_gKt(transferenceUsingAgencyAndAccountActivity);
        int i3 = Messages_gKt + 109;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        return navGraphMessages_gKt;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(TransferenceUsingAgencyAndAccountActivity transferenceUsingAgencyAndAccountActivity) {
        return (Unit) IsEnabledMessageCompanion(R.drawable.ColorUtils(), new Object[]{transferenceUsingAgencyAndAccountActivity}, R.drawable.ColorUtils(), R.drawable.ColorUtils(), -295897927, R.drawable.ColorUtils(), 295897931);
    }
}
