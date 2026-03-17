package br.com.xpinc.credit.rotativeloan.presentation.activation.landingpage;

import android.content.Context;
import android.graphics.Color;
import android.graphics.PointF;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.AsyncListDiffer;
import br.com.rico.mobile.R;
import br.com.xpinc.credit.network.databinding.CreditNetworkCommonErrorViewBinding;
import br.com.xpinc.credit.network.ext.ErrorViewExtKt;
import br.com.xpinc.credit.network.model.NetworkErrorType;
import br.com.xpinc.credit.rotativeloan.databinding.ActivityRotativeLoanActivationLandingPageBinding;
import br.com.xpinc.credit.rotativeloan.databinding.RotativeLoanActivationLandingPageProductInterestInfoBinding;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanActivationLandingPageModel;
import br.com.xpinc.credit.rotativeloan.presentation.activation.landingpage.RotativeLoanActivationLandingPageViewAction;
import br.com.xpinc.credit.rotativeloan.presentation.activation.landingpage.RotativeLoanActivationLandingPageViewState;
import br.com.xpinc.credit.rotativeloan.presentation.activation.landingpage.adapter.RotativeLoanActivationLandingPageCarouselAdapter;
import br.com.xpinc.credit.rotativeloan.presentation.activation.landingpage.adapter.RotativeLoanActivationLandingPageMenuAdapter;
import br.com.xpinc.credit.rotativeloan.presentation.activation.terms.RotativeLoanActivationTermsActivity;
import br.com.xpinc.financecomponenents.comingsoon.analytics.ComingSoonAnalytics$$ExternalSyntheticLambda0;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.ViewModelDelegate;
import br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt;
import br.com.xpinc.mobile.commons.linkhandler.base.BaseMvvmActivityWithLinkHandler;
import br.com.xpinc.mobile.commons.livedata.SafeObserver;
import br.com.xpinc.mobile.soma.ExtentionsKt;
import com.dynatrace.android.callback.Callback;
import com.google.common.base.Ascii;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.progress.SomaProgressView;
import com.xpinc.soma.toolbar.SomaToolbar;
import com.xpinc.soma.typography.SomaTextView;
import com.xpinc.soma.utils.AccessibilityExtensionsKt;
import com.xpinc.soma.utils.Style;
import com.xpinc.soma.utils.StyleTextExtensionKt;
import io.ktor.client.statement.DefaultHttpResponse;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import o.ICustomTabsService;
import o.WakelockPlusApiCompanion;
import org.bouncycastle.jcajce.provider.asymmetric.rsa.DigestSignatureSpi;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u0003J\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u000f\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0017\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0017\u0010\u0019J\u0017\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u0015\u0010\u001bJ\u0019\u0010\u0017\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b\u0017\u0010\u001dJ\u001d\u0010\u0017\u001a\u00020\u00062\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0002¢\u0006\u0004\b\u0017\u0010 J\u0017\u0010!\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0014H\u0002¢\u0006\u0004\b!\u0010\u0016J\u000f\u0010\"\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\"\u0010\u0003R\u001b\u0010'\u001a\u00020#8CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010$\u001a\u0004\b%\u0010&R\u0016\u0010\u0017\u001a\u00020(8\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u000f\u0010)R\u001b\u0010\u0015\u001a\u00020*8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010+\u001a\u0004\b\u000f\u0010,R\u001b\u0010!\u001a\u00020-8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b'\u0010+\u001a\u0004\b'\u0010."}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/activation/landingpage/RotativeLoanActivationLandingPageActivity;", "Lbr/com/xpinc/mobile/commons/linkhandler/base/BaseMvvmActivityWithLinkHandler;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "WakelockPlusApiCompanioncodec2", "WakelockPlusApiCompanionExternalSyntheticLambda0", "WakelockPlusApiCompanion", "ToggleMessageCompanion", "Lbr/com/xpinc/credit/rotativeloan/presentation/activation/landingpage/RotativeLoanActivationLandingPageViewState;", "FlutterError", "(Lbr/com/xpinc/credit/rotativeloan/presentation/activation/landingpage/RotativeLoanActivationLandingPageViewState;)V", "ToggleMessage", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationLandingPageModel;", "(Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationLandingPageModel;)V", "", "ColorUtilsCompanion", "(Ljava/lang/String;)V", "IsEnabledMessageCompanion", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationLandingPageModel$Benefits;", "(Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationLandingPageModel$Benefits;)V", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationLandingPageModel$FeeSaving;", "(Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationLandingPageModel$FeeSaving;)V", "Lbr/com/xpinc/credit/network/model/NetworkErrorType;", "(Lbr/com/xpinc/credit/network/model/NetworkErrorType;)V", "", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationLandingPageModel$Menu;", "(Ljava/util/List;)V", "IsEnabledMessage", "Messages_gKt", "Lbr/com/xpinc/credit/rotativeloan/presentation/activation/landingpage/RotativeLoanActivationLandingPageViewModel;", "Lbr/com/xpinc/mobile/commons/base/ViewModelDelegate;", "WakelockPlusApi", "()Lbr/com/xpinc/credit/rotativeloan/presentation/activation/landingpage/RotativeLoanActivationLandingPageViewModel;", "ColorUtils", "Lbr/com/xpinc/credit/rotativeloan/databinding/ActivityRotativeLoanActivationLandingPageBinding;", "Lbr/com/xpinc/credit/rotativeloan/databinding/ActivityRotativeLoanActivationLandingPageBinding;", "Lbr/com/xpinc/credit/rotativeloan/presentation/activation/landingpage/adapter/RotativeLoanActivationLandingPageMenuAdapter;", "Lkotlin/Lazy;", "()Lbr/com/xpinc/credit/rotativeloan/presentation/activation/landingpage/adapter/RotativeLoanActivationLandingPageMenuAdapter;", "Lbr/com/xpinc/credit/rotativeloan/presentation/activation/landingpage/adapter/RotativeLoanActivationLandingPageCarouselAdapter;", "()Lbr/com/xpinc/credit/rotativeloan/presentation/activation/landingpage/adapter/RotativeLoanActivationLandingPageCarouselAdapter;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RotativeLoanActivationLandingPageActivity extends BaseMvvmActivityWithLinkHandler {
    static final /* synthetic */ KProperty<Object>[] ColorUtilsCompanion;
    private static int Messages_gKt;
    private static long ToggleMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private ActivityRotativeLoanActivationLandingPageBinding IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final ViewModelDelegate ColorUtils;
    private static final byte[] $$c = {48, 116, 125, 49};
    private static final int $$f = 160;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {111, -96, -2, 115, 42, -46, 41, -13, 1, 10, -7, -1, -23, Ascii.CAN, Ascii.SO, 0, -18, 6, -2, -34, 44, -2, 3, -15, Ascii.CR, -5, 6, -1, 44, -3, 3, 3, -29, Ascii.US, -11, 3, 7, 38, 9, -1, 0, -15, Ascii.CR, -45, 45, 0, -3, 3};
    private static final int $$b = 68;
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCompanion = 0;
    private static int ToggleMessageCompanion = 1;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Lazy ColorUtilsCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.credit.rotativeloan.presentation.activation.landingpage.RotativeLoanActivationLandingPageActivity$$ExternalSyntheticLambda2
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = FlutterError + 117;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            RotativeLoanActivationLandingPageMenuAdapter rotativeLoanActivationLandingPageMenuAdapterFlutterError = RotativeLoanActivationLandingPageActivity.FlutterError(this.ColorUtils);
            int i4 = ColorUtilsCompanion + 55;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return rotativeLoanActivationLandingPageMenuAdapterFlutterError;
        }
    });

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Lazy IsEnabledMessage = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.credit.rotativeloan.presentation.activation.landingpage.RotativeLoanActivationLandingPageActivity$$ExternalSyntheticLambda3
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 69;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                RotativeLoanActivationLandingPageActivity.IsEnabledMessage();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            RotativeLoanActivationLandingPageCarouselAdapter rotativeLoanActivationLandingPageCarouselAdapterIsEnabledMessage = RotativeLoanActivationLandingPageActivity.IsEnabledMessage();
            int i3 = ColorUtilsCompanion + 7;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 15 / 0;
            }
            return rotativeLoanActivationLandingPageCarouselAdapterIsEnabledMessage;
        }
    });

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$i(short r7, short r8, short r9) {
        /*
            byte[] r0 = br.com.xpinc.credit.rotativeloan.presentation.activation.landingpage.RotativeLoanActivationLandingPageActivity.$$c
            int r7 = r7 * 2
            int r7 = r7 + 97
            int r9 = r9 * 4
            int r9 = 3 - r9
            int r8 = r8 * 3
            int r8 = 1 - r8
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L17
            r3 = r9
            r4 = r2
            r9 = r8
            goto L2d
        L17:
            r3 = r2
        L18:
            int r4 = r3 + 1
            byte r5 = (byte) r7
            r1[r3] = r5
            if (r4 != r8) goto L25
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            return r7
        L25:
            int r9 = r9 + 1
            r3 = r0[r9]
            r6 = r9
            r9 = r7
            r7 = r3
            r3 = r6
        L2d:
            int r7 = -r7
            int r7 = r7 + r9
            r9 = r3
            r3 = r4
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.credit.rotativeloan.presentation.activation.landingpage.RotativeLoanActivationLandingPageActivity.$$i(short, short, short):java.lang.String");
    }

    public static /* synthetic */ Object ColorUtils(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~i2;
        int i8 = ~i5;
        int i9 = i | i7 | i8;
        int i10 = ~(i5 | i7);
        int i11 = (~(i7 | i8)) | (~i);
        int i12 = i + i2 + i4 + ((-1537480081) * i3) + ((-1176924877) * i6);
        int i13 = i12 * i12;
        int i14 = (((-324914750) * i) - 1179058176) + ((-1443770816) * i2) + (1588055615 * i9) + (i10 * (-1588055615)) + ((-1588055615) * i11) + (1263140864 * i4) + (1226178560 * i3) + ((-1044512768) * i6) + (1201733632 * i13);
        int i15 = (i * 1018573086) + 1206756779 + (i2 * 1018572224) + (i9 * (-431)) + (i10 * 431) + (i11 * 431) + (i4 * 1018572655) + (i3 * (-758184159)) + (i6 * (-595421667)) + (i13 * (-1647378432));
        switch (i14 + (i15 * i15 * 1518272512)) {
            case 1:
                return IsEnabledMessageCompanion(objArr);
            case 2:
                return IsEnabledMessage(objArr);
            case 3:
                return ColorUtils(objArr);
            case 4:
                return ColorUtilsCompanion(objArr);
            case 5:
                return Messages_gKt(objArr);
            case 6:
                RotativeLoanActivationLandingPageActivity rotativeLoanActivationLandingPageActivity = (RotativeLoanActivationLandingPageActivity) objArr[0];
                View view = (View) objArr[1];
                int i16 = 2 % 2;
                int i17 = ToggleMessageCompanion + 109;
                WakelockPlusApiCompanion = i17 % 128;
                int i18 = i17 % 2;
                ColorUtilsCompanion(rotativeLoanActivationLandingPageActivity, view);
                int i19 = WakelockPlusApiCompanion + 31;
                ToggleMessageCompanion = i19 % 128;
                int i20 = i19 % 2;
                return null;
            case 7:
                return ToggleMessage(objArr);
            default:
                return FlutterError(objArr);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x0027). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(byte r6, short r7, short r8, java.lang.Object[] r9) {
        /*
            int r8 = 25 - r8
            int r7 = r7 * 3
            int r7 = r7 + 4
            byte[] r0 = br.com.xpinc.credit.rotativeloan.presentation.activation.landingpage.RotativeLoanActivationLandingPageActivity.$$a
            int r6 = r6 * 3
            int r6 = r6 + 67
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L15
            r3 = r6
            r6 = r8
            r4 = r2
            goto L27
        L15:
            r3 = r2
        L16:
            int r4 = r3 + 1
            byte r5 = (byte) r6
            r1[r3] = r5
            if (r4 != r8) goto L25
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L25:
            r3 = r0[r7]
        L27:
            int r6 = r6 + r3
            int r7 = r7 + 1
            r3 = r4
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.credit.rotativeloan.presentation.activation.landingpage.RotativeLoanActivationLandingPageActivity.a(byte, short, short, java.lang.Object[]):void");
    }

    public RotativeLoanActivationLandingPageActivity() {
        final RotativeLoanActivationLandingPageActivity rotativeLoanActivationLandingPageActivity = this;
        this.ColorUtils = new ViewModelDelegate(Reflection.getOrCreateKotlinClass(RotativeLoanActivationLandingPageViewModel.class), rotativeLoanActivationLandingPageActivity, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.credit.rotativeloan.presentation.activation.landingpage.RotativeLoanActivationLandingPageActivity$special$$inlined$appViewModel$1
            private static int ColorUtils = 1;
            private static int FlutterError;

            private DaggerViewModelFactory ColorUtilsCompanion() {
                int i = 2 % 2;
                int i2 = FlutterError + 19;
                ColorUtils = i2 % 128;
                if (i2 % 2 != 0) {
                    return rotativeLoanActivationLandingPageActivity.getVmFactory();
                }
                int i3 = 96 / 0;
                return rotativeLoanActivationLandingPageActivity.getVmFactory();
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = FlutterError + 21;
                ColorUtils = i2 % 128;
                if (i2 % 2 == 0) {
                    ColorUtilsCompanion();
                    throw null;
                }
                DaggerViewModelFactory daggerViewModelFactoryColorUtilsCompanion = ColorUtilsCompanion();
                int i3 = ColorUtils + 51;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                return daggerViewModelFactoryColorUtilsCompanion;
            }
        });
    }

    static {
        Messages_gKt = 0;
        ColorUtilsCompanion();
        ColorUtilsCompanion = new KProperty[]{Reflection.property1(new PropertyReference1Impl(RotativeLoanActivationLandingPageActivity.class, "viewModel", "getViewModel()Lbr/com/xpinc/credit/rotativeloan/presentation/activation/landingpage/RotativeLoanActivationLandingPageViewModel;", 0))};
        int i = WakelockPlusApi + 73;
        Messages_gKt = i % 128;
        int i2 = i % 2;
    }

    private final RotativeLoanActivationLandingPageViewModel WakelockPlusApi() {
        ViewModelDelegate viewModelDelegate;
        RotativeLoanActivationLandingPageActivity rotativeLoanActivationLandingPageActivity;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 49;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            viewModelDelegate = this.ColorUtils;
            rotativeLoanActivationLandingPageActivity = this;
            kProperty = ColorUtilsCompanion[0];
        } else {
            viewModelDelegate = this.ColorUtils;
            rotativeLoanActivationLandingPageActivity = this;
            kProperty = ColorUtilsCompanion[0];
        }
        RotativeLoanActivationLandingPageViewModel rotativeLoanActivationLandingPageViewModel = (RotativeLoanActivationLandingPageViewModel) viewModelDelegate.FlutterError(rotativeLoanActivationLandingPageActivity, kProperty);
        int i3 = ToggleMessageCompanion + 79;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return rotativeLoanActivationLandingPageViewModel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final RotativeLoanActivationLandingPageMenuAdapter FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 9;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        RotativeLoanActivationLandingPageMenuAdapter rotativeLoanActivationLandingPageMenuAdapter = (RotativeLoanActivationLandingPageMenuAdapter) this.ColorUtilsCompanion.getValue();
        int i4 = ToggleMessageCompanion + 77;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return rotativeLoanActivationLandingPageMenuAdapter;
    }

    private static final RotativeLoanActivationLandingPageMenuAdapter ColorUtils(final RotativeLoanActivationLandingPageActivity rotativeLoanActivationLandingPageActivity) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(rotativeLoanActivationLandingPageActivity, "");
        RotativeLoanActivationLandingPageMenuAdapter rotativeLoanActivationLandingPageMenuAdapter = new RotativeLoanActivationLandingPageMenuAdapter(new Function3() { // from class: br.com.xpinc.credit.rotativeloan.presentation.activation.landingpage.RotativeLoanActivationLandingPageActivity$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 59;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtilsCompanion = RotativeLoanActivationLandingPageActivity.ColorUtilsCompanion(this.FlutterError, (RotativeLoanActivationLandingPageModel.Action) obj, (String) obj2, (String) obj3);
                int i5 = IsEnabledMessage + 101;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtilsCompanion;
            }
        });
        int i2 = ToggleMessageCompanion + 37;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 57 / 0;
        }
        return rotativeLoanActivationLandingPageMenuAdapter;
    }

    private static final Unit ColorUtils(RotativeLoanActivationLandingPageActivity rotativeLoanActivationLandingPageActivity, RotativeLoanActivationLandingPageModel.Action action, String str, String str2) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 15;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(rotativeLoanActivationLandingPageActivity, "");
            Intrinsics.checkNotNullParameter(action, "");
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            rotativeLoanActivationLandingPageActivity.WakelockPlusApi().IsEnabledMessageCompanion(action, str, str2);
            Unit unit = Unit.INSTANCE;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(rotativeLoanActivationLandingPageActivity, "");
        Intrinsics.checkNotNullParameter(action, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        rotativeLoanActivationLandingPageActivity.WakelockPlusApi().IsEnabledMessageCompanion(action, str, str2);
        Unit unit2 = Unit.INSTANCE;
        int i3 = ToggleMessageCompanion + 39;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        return unit2;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        int i = 2 % 2;
        RotativeLoanActivationLandingPageCarouselAdapter rotativeLoanActivationLandingPageCarouselAdapter = new RotativeLoanActivationLandingPageCarouselAdapter();
        int i2 = ToggleMessageCompanion + 57;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 45 / 0;
        }
        return rotativeLoanActivationLandingPageCarouselAdapter;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        RotativeLoanActivationLandingPageActivity rotativeLoanActivationLandingPageActivity = (RotativeLoanActivationLandingPageActivity) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 1;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return (RotativeLoanActivationLandingPageCarouselAdapter) rotativeLoanActivationLandingPageActivity.IsEnabledMessage.getValue();
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.linkhandler.base.BaseMvvmActivityWithLinkHandler, br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 31;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate(p0);
        ActivityRotativeLoanActivationLandingPageBinding activityRotativeLoanActivationLandingPageBindingColorUtilsCompanion = ActivityRotativeLoanActivationLandingPageBinding.ColorUtilsCompanion(getLayoutInflater());
        this.IsEnabledMessageCompanion = activityRotativeLoanActivationLandingPageBindingColorUtilsCompanion;
        Object obj = null;
        if (activityRotativeLoanActivationLandingPageBindingColorUtilsCompanion == null) {
            int i4 = ToggleMessageCompanion + 103;
            WakelockPlusApiCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                obj.hashCode();
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityRotativeLoanActivationLandingPageBindingColorUtilsCompanion = null;
        }
        setContentView(activityRotativeLoanActivationLandingPageBindingColorUtilsCompanion.FlutterError());
        ColorUtils(-952631935, 952631942, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_suggestions_available).substring(0, 3).length() + 91021691, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), new Object[]{this}, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError());
        WakelockPlusApiCompanion();
        WakelockPlusApiCompanioncodec2();
        WakelockPlusApiCompanionExternalSyntheticLambda0();
    }

    @Override // br.com.xpinc.mobile.commons.linkhandler.base.BaseMvvmActivityWithLinkHandler, br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 69;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        RotativeLoanActivationLandingPageViewModel rotativeLoanActivationLandingPageViewModelWakelockPlusApi = WakelockPlusApi();
        String simpleName = getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "");
        rotativeLoanActivationLandingPageViewModelWakelockPlusApi.FlutterError(simpleName);
        int i4 = ToggleMessageCompanion + 43;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static void b(int i, char[] cArr, Object[] objArr) throws Throwable {
        int i2 = 2 % 2;
        WakelockPlusApiCompanion wakelockPlusApiCompanion = new WakelockPlusApiCompanion();
        char[] cArrIsEnabledMessage = WakelockPlusApiCompanion.IsEnabledMessage(ToggleMessage ^ (-1117065236237390306L), cArr, i);
        wakelockPlusApiCompanion.IsEnabledMessageCompanion = 4;
        int i3 = $10 + 87;
        while (true) {
            $11 = i3 % 128;
            int i4 = i3 % 2;
            if (wakelockPlusApiCompanion.IsEnabledMessageCompanion >= cArrIsEnabledMessage.length) {
                objArr[0] = new String(cArrIsEnabledMessage, 4, cArrIsEnabledMessage.length - 4);
                return;
            }
            wakelockPlusApiCompanion.FlutterError = wakelockPlusApiCompanion.IsEnabledMessageCompanion - 4;
            int i5 = wakelockPlusApiCompanion.IsEnabledMessageCompanion;
            try {
                Object[] objArr2 = {Long.valueOf(cArrIsEnabledMessage[wakelockPlusApiCompanion.IsEnabledMessageCompanion] ^ cArrIsEnabledMessage[wakelockPlusApiCompanion.IsEnabledMessageCompanion % 4]), Long.valueOf(wakelockPlusApiCompanion.FlutterError), Long.valueOf(ToggleMessage)};
                Object objColorUtils = ICustomTabsService.ColorUtils(557098457);
                if (objColorUtils == null) {
                    byte b = (byte) 1;
                    byte b2 = (byte) (b - 1);
                    objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) (View.MeasureSpec.getSize(0) + 54901), (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 602, KeyEvent.keyCodeFromString("") + 36, -628672483, false, $$i(b, b2, b2), new Class[]{Long.TYPE, Long.TYPE, Long.TYPE});
                }
                cArrIsEnabledMessage[i5] = ((Character) ((Method) objColorUtils).invoke(null, objArr2)).charValue();
                Object[] objArr3 = {wakelockPlusApiCompanion, wakelockPlusApiCompanion};
                Object objColorUtils2 = ICustomTabsService.ColorUtils(1617390644);
                if (objColorUtils2 == null) {
                    byte b3 = (byte) 0;
                    byte b4 = b3;
                    objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) (38272 - (ViewConfiguration.getDoubleTapTimeout() >> 16)), (ViewConfiguration.getDoubleTapTimeout() >> 16) + 2762, 40 - TextUtils.indexOf((CharSequence) "", '0', 0, 0), -1680543248, false, $$i(b3, b4, b4), new Class[]{Object.class, Object.class});
                }
                ((Method) objColorUtils2).invoke(null, objArr3);
                i3 = $10 + 37;
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
    }

    private final void WakelockPlusApiCompanioncodec2() {
        int i = 2 % 2;
        ActivityRotativeLoanActivationLandingPageBinding activityRotativeLoanActivationLandingPageBinding = this.IsEnabledMessageCompanion;
        if (activityRotativeLoanActivationLandingPageBinding == null) {
            int i2 = WakelockPlusApiCompanion + 61;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityRotativeLoanActivationLandingPageBinding = null;
        }
        SomaToolbar somaToolbar = activityRotativeLoanActivationLandingPageBinding.WakelockPlusApiCodec;
        somaToolbar.setTitle("");
        setSupportActionBar(somaToolbar);
        somaToolbar.setBackEnabled(this, true, ContextCompat.getDrawable(this, br.com.xpinc.credit.rotativeloan.R.drawable.IsEnabledMessage));
        somaToolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.credit.rotativeloan.presentation.activation.landingpage.RotativeLoanActivationLandingPageActivity$$ExternalSyntheticLambda6
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i4 = 2 % 2;
                int i5 = IsEnabledMessage + 43;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    RotativeLoanActivationLandingPageActivity.ColorUtils(this.IsEnabledMessageCompanion, view);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                RotativeLoanActivationLandingPageActivity.ColorUtils(this.IsEnabledMessageCompanion, view);
                int i6 = IsEnabledMessage + 23;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
            }
        });
        int i4 = ToggleMessageCompanion + 87;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 1 / 0;
        }
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        RotativeLoanActivationLandingPageActivity rotativeLoanActivationLandingPageActivity = (RotativeLoanActivationLandingPageActivity) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 75;
        ToggleMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(rotativeLoanActivationLandingPageActivity, "");
            rotativeLoanActivationLandingPageActivity.onBackPressed();
            return null;
        }
        Intrinsics.checkNotNullParameter(rotativeLoanActivationLandingPageActivity, "");
        rotativeLoanActivationLandingPageActivity.onBackPressed();
        obj.hashCode();
        throw null;
    }

    private static final Unit ColorUtils(RotativeLoanActivationLandingPageActivity rotativeLoanActivationLandingPageActivity, RotativeLoanActivationLandingPageViewState rotativeLoanActivationLandingPageViewState) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 119;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(rotativeLoanActivationLandingPageActivity, "");
        Intrinsics.checkNotNull(rotativeLoanActivationLandingPageViewState);
        rotativeLoanActivationLandingPageActivity.FlutterError(rotativeLoanActivationLandingPageViewState);
        Unit unit = Unit.INSTANCE;
        int i4 = ToggleMessageCompanion + 61;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private final void WakelockPlusApiCompanionExternalSyntheticLambda0() {
        int i = 2 % 2;
        RotativeLoanActivationLandingPageViewModel rotativeLoanActivationLandingPageViewModelWakelockPlusApi = WakelockPlusApi();
        RotativeLoanActivationLandingPageActivity rotativeLoanActivationLandingPageActivity = this;
        rotativeLoanActivationLandingPageViewModelWakelockPlusApi.ColorUtils().observe(rotativeLoanActivationLandingPageActivity, new RotativeLoanActivationLandingPageActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.activation.landingpage.RotativeLoanActivationLandingPageActivity$$ExternalSyntheticLambda4
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 21;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitFlutterError = RotativeLoanActivationLandingPageActivity.FlutterError(this.IsEnabledMessageCompanion, (RotativeLoanActivationLandingPageViewState) obj);
                int i5 = FlutterError + 53;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    return unitFlutterError;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }));
        rotativeLoanActivationLandingPageViewModelWakelockPlusApi.FlutterError().observe(rotativeLoanActivationLandingPageActivity, new SafeObserver(new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.activation.landingpage.RotativeLoanActivationLandingPageActivity$$ExternalSyntheticLambda5
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 115;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtilsCompanion = RotativeLoanActivationLandingPageActivity.ColorUtilsCompanion(this.FlutterError, (RotativeLoanActivationLandingPageViewAction) obj);
                int i5 = ColorUtils + 109;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 24 / 0;
                }
                return unitColorUtilsCompanion;
            }
        }));
        int i2 = ToggleMessageCompanion + 13;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit FlutterError(RotativeLoanActivationLandingPageActivity rotativeLoanActivationLandingPageActivity, RotativeLoanActivationLandingPageViewAction rotativeLoanActivationLandingPageViewAction) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 57;
        WakelockPlusApiCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(rotativeLoanActivationLandingPageActivity, "");
            boolean z = rotativeLoanActivationLandingPageViewAction instanceof RotativeLoanActivationLandingPageViewAction.NavigateDeeplink;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(rotativeLoanActivationLandingPageActivity, "");
        if (rotativeLoanActivationLandingPageViewAction instanceof RotativeLoanActivationLandingPageViewAction.NavigateDeeplink) {
            rotativeLoanActivationLandingPageActivity.IsEnabledMessage(((RotativeLoanActivationLandingPageViewAction.NavigateDeeplink) rotativeLoanActivationLandingPageViewAction).IsEnabledMessage());
            int i3 = WakelockPlusApiCompanion + 35;
            ToggleMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
        } else {
            if (!(rotativeLoanActivationLandingPageViewAction instanceof RotativeLoanActivationLandingPageViewAction.NavigateToActivationTerms)) {
                throw new NoWhenBranchMatchedException();
            }
            int i5 = ToggleMessageCompanion + 17;
            WakelockPlusApiCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                ColorUtils(-1639677832, 1639677837, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.generic_error_no_device_credential).substring(0, 1).codePointAt(0) - 1142716926, 1304404519 + ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion, new Object[]{rotativeLoanActivationLandingPageActivity}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.st_desc_poll_after_selection).substring(0, 6).length() - 849700007, DefaultHttpResponse.IsEnabledMessage());
                throw null;
            }
            ColorUtils(-1639677832, 1639677837, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.generic_error_no_device_credential).substring(0, 1).codePointAt(0) - 1142716926, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 1304404519, new Object[]{rotativeLoanActivationLandingPageActivity}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.st_desc_poll_after_selection).substring(0, 6).length() - 849700007, DefaultHttpResponse.IsEnabledMessage());
        }
        return Unit.INSTANCE;
    }

    private final void WakelockPlusApiCompanion() {
        int i = 2 % 2;
        ActivityRotativeLoanActivationLandingPageBinding activityRotativeLoanActivationLandingPageBinding = this.IsEnabledMessageCompanion;
        ActivityRotativeLoanActivationLandingPageBinding activityRotativeLoanActivationLandingPageBinding2 = null;
        if (activityRotativeLoanActivationLandingPageBinding == null) {
            int i2 = WakelockPlusApiCompanion + 49;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = WakelockPlusApiCompanion + 89;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            activityRotativeLoanActivationLandingPageBinding = null;
        }
        activityRotativeLoanActivationLandingPageBinding.Messages_gKt.setAdapter((RotativeLoanActivationLandingPageCarouselAdapter) ColorUtils(-1729331097, 1729331099, DefaultHttpResponse.IsEnabledMessage(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), new Object[]{this}, DefaultHttpResponse.IsEnabledMessage(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError()));
        ActivityRotativeLoanActivationLandingPageBinding activityRotativeLoanActivationLandingPageBinding3 = this.IsEnabledMessageCompanion;
        if (activityRotativeLoanActivationLandingPageBinding3 == null) {
            int i6 = WakelockPlusApiCompanion + 55;
            ToggleMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i7 == 0) {
                throw null;
            }
        } else {
            activityRotativeLoanActivationLandingPageBinding2 = activityRotativeLoanActivationLandingPageBinding3;
        }
        activityRotativeLoanActivationLandingPageBinding2.WakelockPlusApiCompanion.setAdapter(FlutterError());
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        final RotativeLoanActivationLandingPageActivity rotativeLoanActivationLandingPageActivity = (RotativeLoanActivationLandingPageActivity) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 51;
        int i3 = i2 % 128;
        ToggleMessageCompanion = i3;
        if (i2 % 2 == 0) {
            ActivityRotativeLoanActivationLandingPageBinding activityRotativeLoanActivationLandingPageBinding = rotativeLoanActivationLandingPageActivity.IsEnabledMessageCompanion;
            throw null;
        }
        ActivityRotativeLoanActivationLandingPageBinding activityRotativeLoanActivationLandingPageBinding2 = rotativeLoanActivationLandingPageActivity.IsEnabledMessageCompanion;
        if (activityRotativeLoanActivationLandingPageBinding2 == null) {
            int i4 = i3 + 117;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i5 != 0) {
                int i6 = 89 / 0;
            }
            activityRotativeLoanActivationLandingPageBinding2 = null;
        }
        activityRotativeLoanActivationLandingPageBinding2.ColorUtils.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.credit.rotativeloan.presentation.activation.landingpage.RotativeLoanActivationLandingPageActivity$$ExternalSyntheticLambda7
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i7 = 2 % 2;
                int i8 = IsEnabledMessage + 109;
                ColorUtilsCompanion = i8 % 128;
                Object obj = null;
                if (i8 % 2 == 0) {
                    RotativeLoanActivationLandingPageActivity.ColorUtils(-1047709954, 1047709960, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), new Object[]{this.IsEnabledMessageCompanion, view}, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError());
                    obj.hashCode();
                    throw null;
                }
                RotativeLoanActivationLandingPageActivity.ColorUtils(-1047709954, 1047709960, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), new Object[]{this.IsEnabledMessageCompanion, view}, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError());
                int i9 = IsEnabledMessage + 63;
                ColorUtilsCompanion = i9 % 128;
                if (i9 % 2 != 0) {
                    return;
                }
                obj.hashCode();
                throw null;
            }
        });
        int i7 = ToggleMessageCompanion + 105;
        WakelockPlusApiCompanion = i7 % 128;
        int i8 = i7 % 2;
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0030 A[PHI: r2
      0x0030: PHI (r2v5 br.com.xpinc.credit.rotativeloan.presentation.activation.landingpage.RotativeLoanActivationLandingPageViewModel) = 
      (r2v4 br.com.xpinc.credit.rotativeloan.presentation.activation.landingpage.RotativeLoanActivationLandingPageViewModel)
      (r2v7 br.com.xpinc.credit.rotativeloan.presentation.activation.landingpage.RotativeLoanActivationLandingPageViewModel)
     binds: [B:8:0x002e, B:5:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object FlutterError(java.lang.Object[] r6) {
        /*
            r0 = 0
            r6 = r6[r0]
            br.com.xpinc.credit.rotativeloan.presentation.activation.landingpage.RotativeLoanActivationLandingPageActivity r6 = (br.com.xpinc.credit.rotativeloan.presentation.activation.landingpage.RotativeLoanActivationLandingPageActivity) r6
            r1 = 2
            int r2 = r1 % r1
            int r2 = br.com.xpinc.credit.rotativeloan.presentation.activation.landingpage.RotativeLoanActivationLandingPageActivity.WakelockPlusApiCompanion
            int r2 = r2 + 115
            int r3 = r2 % 128
            br.com.xpinc.credit.rotativeloan.presentation.activation.landingpage.RotativeLoanActivationLandingPageActivity.ToggleMessageCompanion = r3
            int r2 = r2 % r1
            r3 = 0
            java.lang.String r4 = ""
            if (r2 != 0) goto L25
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r4)
            br.com.xpinc.credit.rotativeloan.presentation.activation.landingpage.RotativeLoanActivationLandingPageViewModel r2 = r6.WakelockPlusApi()
            br.com.xpinc.credit.rotativeloan.databinding.ActivityRotativeLoanActivationLandingPageBinding r6 = r6.IsEnabledMessageCompanion
            r5 = 30
            int r5 = r5 / r0
            if (r6 != 0) goto L34
            goto L30
        L25:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r4)
            br.com.xpinc.credit.rotativeloan.presentation.activation.landingpage.RotativeLoanActivationLandingPageViewModel r2 = r6.WakelockPlusApi()
            br.com.xpinc.credit.rotativeloan.databinding.ActivityRotativeLoanActivationLandingPageBinding r6 = r6.IsEnabledMessageCompanion
            if (r6 != 0) goto L34
        L30:
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
            r6 = r3
        L34:
            com.xpinc.soma.buttons.SomaButton r6 = r6.ColorUtils
            java.lang.CharSequence r6 = r6.getText()
            java.lang.String r6 = r6.toString()
            r2.ColorUtils(r6)
            int r6 = br.com.xpinc.credit.rotativeloan.presentation.activation.landingpage.RotativeLoanActivationLandingPageActivity.WakelockPlusApiCompanion
            int r6 = r6 + 53
            int r0 = r6 % 128
            br.com.xpinc.credit.rotativeloan.presentation.activation.landingpage.RotativeLoanActivationLandingPageActivity.ToggleMessageCompanion = r0
            int r6 = r6 % r1
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.credit.rotativeloan.presentation.activation.landingpage.RotativeLoanActivationLandingPageActivity.FlutterError(java.lang.Object[]):java.lang.Object");
    }

    private final void FlutterError(RotativeLoanActivationLandingPageViewState p0) {
        int i = 2 % 2;
        Object obj = null;
        if (p0 instanceof RotativeLoanActivationLandingPageViewState.Loading) {
            int i2 = ToggleMessageCompanion + 25;
            WakelockPlusApiCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                ToggleMessage();
                return;
            } else {
                ToggleMessage();
                obj.hashCode();
                throw null;
            }
        }
        if (p0 instanceof RotativeLoanActivationLandingPageViewState.Success) {
            FlutterError(((RotativeLoanActivationLandingPageViewState.Success) p0).ColorUtils());
            return;
        }
        if (!(p0 instanceof RotativeLoanActivationLandingPageViewState.Error)) {
            throw new NoWhenBranchMatchedException();
        }
        int i3 = ToggleMessageCompanion + 13;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            IsEnabledMessageCompanion(((RotativeLoanActivationLandingPageViewState.Error) p0).ColorUtils());
            int i4 = 61 / 0;
        } else {
            IsEnabledMessageCompanion(((RotativeLoanActivationLandingPageViewState.Error) p0).ColorUtils());
        }
        int i5 = WakelockPlusApiCompanion + 33;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    private final void ToggleMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 65;
        ToggleMessageCompanion = i2 % 128;
        ActivityRotativeLoanActivationLandingPageBinding activityRotativeLoanActivationLandingPageBinding = null;
        if (i2 % 2 == 0) {
            throw null;
        }
        ActivityRotativeLoanActivationLandingPageBinding activityRotativeLoanActivationLandingPageBinding2 = this.IsEnabledMessageCompanion;
        if (activityRotativeLoanActivationLandingPageBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            activityRotativeLoanActivationLandingPageBinding = activityRotativeLoanActivationLandingPageBinding2;
        }
        ConstraintLayout constraintLayoutColorUtilsCompanion = activityRotativeLoanActivationLandingPageBinding.ColorUtilsCompanion.ColorUtilsCompanion();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutColorUtilsCompanion, "");
        ExtentionsKt.IsEnabledMessage(constraintLayoutColorUtilsCompanion);
        NestedScrollView nestedScrollView = activityRotativeLoanActivationLandingPageBinding.WakelockPlusApi;
        Intrinsics.checkNotNullExpressionValue(nestedScrollView, "");
        ExtentionsKt.IsEnabledMessage(nestedScrollView);
        SomaProgressView somaProgressView = activityRotativeLoanActivationLandingPageBinding.ToggleMessage;
        Intrinsics.checkNotNullExpressionValue(somaProgressView, "");
        int iColorUtils = DigestSignatureSpi.SHA512_256.ColorUtils();
        ExtentionsKt.FlutterError(DigestSignatureSpi.SHA512_256.ColorUtils(), new Object[]{somaProgressView}, DigestSignatureSpi.SHA512_256.ColorUtils(), 949218577, DigestSignatureSpi.SHA512_256.ColorUtils(), -949218576, iColorUtils);
        int i3 = ToggleMessageCompanion + 123;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    private final void FlutterError(RotativeLoanActivationLandingPageModel p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 75;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        ActivityRotativeLoanActivationLandingPageBinding activityRotativeLoanActivationLandingPageBinding = this.IsEnabledMessageCompanion;
        if (activityRotativeLoanActivationLandingPageBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = ToggleMessageCompanion + 63;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
            activityRotativeLoanActivationLandingPageBinding = null;
        }
        SomaProgressView somaProgressView = activityRotativeLoanActivationLandingPageBinding.ToggleMessage;
        Intrinsics.checkNotNullExpressionValue(somaProgressView, "");
        ExtentionsKt.IsEnabledMessage(somaProgressView);
        NestedScrollView nestedScrollView = activityRotativeLoanActivationLandingPageBinding.WakelockPlusApi;
        Intrinsics.checkNotNullExpressionValue(nestedScrollView, "");
        ExtentionsKt.FlutterError(DigestSignatureSpi.SHA512_256.ColorUtils(), new Object[]{nestedScrollView}, DigestSignatureSpi.SHA512_256.ColorUtils(), 949218577, DigestSignatureSpi.SHA512_256.ColorUtils(), -949218576, DigestSignatureSpi.SHA512_256.ColorUtils());
        ColorUtilsCompanion(p0.getHelpCenter());
        IsEnabledMessageCompanion(p0);
        IsEnabledMessageCompanion(p0.getBenefits());
        ColorUtilsCompanion(p0.getFeeSaving());
        List<RotativeLoanActivationLandingPageModel.Menu> menu = p0.getMenu();
        if (menu != null) {
            IsEnabledMessageCompanion(menu);
        }
        String buttonTitle = p0.getButtonTitle();
        if (buttonTitle != null) {
            int i6 = ToggleMessageCompanion + 53;
            WakelockPlusApiCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                SomaButton somaButton = activityRotativeLoanActivationLandingPageBinding.ColorUtils;
                Intrinsics.checkNotNullExpressionValue(somaButton, "");
                ExtentionsKt.FlutterError(DigestSignatureSpi.SHA512_256.ColorUtils(), new Object[]{somaButton}, DigestSignatureSpi.SHA512_256.ColorUtils(), 949218577, DigestSignatureSpi.SHA512_256.ColorUtils(), -949218576, DigestSignatureSpi.SHA512_256.ColorUtils());
                activityRotativeLoanActivationLandingPageBinding.ColorUtils.setText(buttonTitle);
                return;
            }
            SomaButton somaButton2 = activityRotativeLoanActivationLandingPageBinding.ColorUtils;
            Intrinsics.checkNotNullExpressionValue(somaButton2, "");
            ExtentionsKt.FlutterError(DigestSignatureSpi.SHA512_256.ColorUtils(), new Object[]{somaButton2}, DigestSignatureSpi.SHA512_256.ColorUtils(), 949218577, DigestSignatureSpi.SHA512_256.ColorUtils(), -949218576, DigestSignatureSpi.SHA512_256.ColorUtils());
            activityRotativeLoanActivationLandingPageBinding.ColorUtils.setText(buttonTitle);
            throw null;
        }
    }

    private final void ColorUtilsCompanion(final String p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 89;
        ToggleMessageCompanion = i2 % 128;
        ActivityRotativeLoanActivationLandingPageBinding activityRotativeLoanActivationLandingPageBinding = null;
        if (i2 % 2 == 0) {
            throw null;
        }
        ActivityRotativeLoanActivationLandingPageBinding activityRotativeLoanActivationLandingPageBinding2 = this.IsEnabledMessageCompanion;
        if (activityRotativeLoanActivationLandingPageBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            activityRotativeLoanActivationLandingPageBinding = activityRotativeLoanActivationLandingPageBinding2;
        }
        activityRotativeLoanActivationLandingPageBinding.WakelockPlusApiCodec.setRightActionIcon(ContextCompat.getDrawable(this, br.com.xpinc.credit.rotativeloan.R.drawable.FlutterError), getString(br.com.xpinc.credit.rotativeloan.R.string._CREATION), new Function0() { // from class: br.com.xpinc.credit.rotativeloan.presentation.activation.landingpage.RotativeLoanActivationLandingPageActivity$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = 2 % 2;
                int i4 = IsEnabledMessage + 23;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                RotativeLoanActivationLandingPageActivity rotativeLoanActivationLandingPageActivity = this.ColorUtilsCompanion;
                if (i5 != 0) {
                    return RotativeLoanActivationLandingPageActivity.ColorUtils(rotativeLoanActivationLandingPageActivity, p0);
                }
                int i6 = 38 / 0;
                return RotativeLoanActivationLandingPageActivity.ColorUtils(rotativeLoanActivationLandingPageActivity, p0);
            }
        });
        int i3 = WakelockPlusApiCompanion + 87;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    private static final Unit IsEnabledMessageCompanion(RotativeLoanActivationLandingPageActivity rotativeLoanActivationLandingPageActivity, String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 69;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(rotativeLoanActivationLandingPageActivity, "");
        Intrinsics.checkNotNullParameter(str, "");
        rotativeLoanActivationLandingPageActivity.WakelockPlusApi().IsEnabledMessage(str);
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanion + 121;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    private final void IsEnabledMessageCompanion(RotativeLoanActivationLandingPageModel p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion;
        int i3 = i2 + 77;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        ActivityRotativeLoanActivationLandingPageBinding activityRotativeLoanActivationLandingPageBinding = this.IsEnabledMessageCompanion;
        if (activityRotativeLoanActivationLandingPageBinding == null) {
            int i5 = i2 + 103;
            ToggleMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i7 = WakelockPlusApiCompanion + 53;
            ToggleMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            activityRotativeLoanActivationLandingPageBinding = null;
        }
        activityRotativeLoanActivationLandingPageBinding.WakelockPlusApiCompanioncodec2.setText(p0.getTitle());
        SomaTextView somaTextView = activityRotativeLoanActivationLandingPageBinding.WakelockPlusApiCompanionExternalSyntheticLambda1;
        somaTextView.setText(p0.getSubtitle());
        Intrinsics.checkNotNull(somaTextView);
        AccessibilityExtensionsKt.IsEnabledMessageCompanion(somaTextView, true, false, null, 6);
        activityRotativeLoanActivationLandingPageBinding.ToggleMessageCompanion.setText(p0.getDescription());
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    private final void IsEnabledMessageCompanion(RotativeLoanActivationLandingPageModel.Benefits p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 13;
        int i3 = i2 % 128;
        WakelockPlusApiCompanion = i3;
        int i4 = i2 % 2;
        ActivityRotativeLoanActivationLandingPageBinding activityRotativeLoanActivationLandingPageBinding = this.IsEnabledMessageCompanion;
        if (activityRotativeLoanActivationLandingPageBinding == null) {
            int i5 = i3 + 3;
            ToggleMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityRotativeLoanActivationLandingPageBinding = null;
        }
        SomaTextView somaTextView = activityRotativeLoanActivationLandingPageBinding.FlutterError;
        somaTextView.setText(p0.getTitle());
        Intrinsics.checkNotNull(somaTextView);
        AccessibilityExtensionsKt.IsEnabledMessageCompanion(somaTextView, true, false, null, 6);
        ((RotativeLoanActivationLandingPageCarouselAdapter) ColorUtils(-1729331097, 1729331099, DefaultHttpResponse.IsEnabledMessage(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), new Object[]{this}, DefaultHttpResponse.IsEnabledMessage(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError())).ColorUtils.IsEnabledMessage((List<T>) p0.getItems());
        int i7 = ToggleMessageCompanion + 107;
        WakelockPlusApiCompanion = i7 % 128;
        if (i7 % 2 != 0) {
            throw null;
        }
    }

    private final void ColorUtilsCompanion(RotativeLoanActivationLandingPageModel.FeeSaving p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 87;
        int i3 = i2 % 128;
        ToggleMessageCompanion = i3;
        int i4 = i2 % 2;
        ActivityRotativeLoanActivationLandingPageBinding activityRotativeLoanActivationLandingPageBinding = this.IsEnabledMessageCompanion;
        ActivityRotativeLoanActivationLandingPageBinding activityRotativeLoanActivationLandingPageBinding2 = null;
        if (activityRotativeLoanActivationLandingPageBinding == null) {
            int i5 = i3 + 119;
            WakelockPlusApiCompanion = i5 % 128;
            int i6 = i5 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityRotativeLoanActivationLandingPageBinding = null;
        }
        SomaTextView somaTextView = activityRotativeLoanActivationLandingPageBinding.IsEnabledMessageCompanion;
        somaTextView.setText(p0.getTitle());
        Intrinsics.checkNotNull(somaTextView);
        AccessibilityExtensionsKt.IsEnabledMessageCompanion(somaTextView, true, false, null, 6);
        activityRotativeLoanActivationLandingPageBinding.IsEnabledMessage.setText(p0.getSubtitle());
        ActivityRotativeLoanActivationLandingPageBinding activityRotativeLoanActivationLandingPageBinding3 = this.IsEnabledMessageCompanion;
        if (activityRotativeLoanActivationLandingPageBinding3 == null) {
            int i7 = ToggleMessageCompanion + 31;
            WakelockPlusApiCompanion = i7 % 128;
            int i8 = i7 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i9 = WakelockPlusApiCompanion + 115;
            ToggleMessageCompanion = i9 % 128;
            int i10 = i9 % 2;
        } else {
            activityRotativeLoanActivationLandingPageBinding2 = activityRotativeLoanActivationLandingPageBinding3;
        }
        RotativeLoanActivationLandingPageProductInterestInfoBinding rotativeLoanActivationLandingPageProductInterestInfoBinding = activityRotativeLoanActivationLandingPageBinding2.ArtificialStackFrames;
        rotativeLoanActivationLandingPageProductInterestInfoBinding.FlutterError.setText(p0.getWithProduct().getTitle());
        rotativeLoanActivationLandingPageProductInterestInfoBinding.IsEnabledMessageCompanion.setText(StyleTextExtensionKt.IsEnabledMessage(p0.getWithProduct().getSubtitle(), new Style[0]));
        rotativeLoanActivationLandingPageProductInterestInfoBinding.IsEnabledMessage.setText(p0.getWithoutProduct().getTitle());
        rotativeLoanActivationLandingPageProductInterestInfoBinding.ColorUtils.setText(StyleTextExtensionKt.IsEnabledMessage(p0.getWithoutProduct().getSubtitle(), new Style[0]));
    }

    private final void IsEnabledMessageCompanion(NetworkErrorType p0) {
        int i = 2 % 2;
        ActivityRotativeLoanActivationLandingPageBinding activityRotativeLoanActivationLandingPageBinding = this.IsEnabledMessageCompanion;
        if (activityRotativeLoanActivationLandingPageBinding == null) {
            int i2 = WakelockPlusApiCompanion + 107;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityRotativeLoanActivationLandingPageBinding = null;
        }
        SomaProgressView somaProgressView = activityRotativeLoanActivationLandingPageBinding.ToggleMessage;
        Intrinsics.checkNotNullExpressionValue(somaProgressView, "");
        ExtentionsKt.IsEnabledMessage(somaProgressView);
        ConstraintLayout constraintLayoutColorUtilsCompanion = activityRotativeLoanActivationLandingPageBinding.ColorUtilsCompanion.ColorUtilsCompanion();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutColorUtilsCompanion, "");
        int iColorUtils = DigestSignatureSpi.SHA512_256.ColorUtils();
        ExtentionsKt.FlutterError(DigestSignatureSpi.SHA512_256.ColorUtils(), new Object[]{constraintLayoutColorUtilsCompanion}, DigestSignatureSpi.SHA512_256.ColorUtils(), 949218577, DigestSignatureSpi.SHA512_256.ColorUtils(), -949218576, iColorUtils);
        CreditNetworkCommonErrorViewBinding creditNetworkCommonErrorViewBinding = activityRotativeLoanActivationLandingPageBinding.ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(creditNetworkCommonErrorViewBinding, "");
        ErrorViewExtKt.ColorUtilsCompanion(creditNetworkCommonErrorViewBinding, p0, new RotativeLoanActivationLandingPageActivity$handleError$1$1(WakelockPlusApi()));
        int i4 = ToggleMessageCompanion + 87;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    private final void IsEnabledMessageCompanion(List<RotativeLoanActivationLandingPageModel.Menu> p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 53;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        AsyncListDiffer<T> asyncListDiffer = FlutterError().ColorUtils;
        if (i3 == 0) {
            asyncListDiffer.IsEnabledMessage((List<T>) p0);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        asyncListDiffer.IsEnabledMessage((List<T>) p0);
    }

    private final void IsEnabledMessage(String p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 125;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        DeeplinkExtensionsKt.IsEnabledMessage(DeeplinkExtensionsKt.ColorUtils(DeeplinkExtensionsKt.IsEnabledMessageCompanion(p0)), this);
        int i4 = WakelockPlusApiCompanion + 111;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        RotativeLoanActivationLandingPageActivity rotativeLoanActivationLandingPageActivity = (RotativeLoanActivationLandingPageActivity) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 113;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        RotativeLoanActivationTermsActivity.Companion companion_ = RotativeLoanActivationTermsActivity.INSTANCE;
        rotativeLoanActivationLandingPageActivity.startActivity(RotativeLoanActivationTermsActivity.Companion.FlutterError(rotativeLoanActivationLandingPageActivity));
        int i4 = ToggleMessageCompanion + 35;
        WakelockPlusApiCompanion = i4 % 128;
        Object obj = null;
        if (i4 % 2 == 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) throws Throwable {
        int i;
        Object[] objArr2;
        int i2 = 0;
        RotativeLoanActivationLandingPageActivity rotativeLoanActivationLandingPageActivity = (RotativeLoanActivationLandingPageActivity) objArr[0];
        int i3 = 2 % 2;
        super.attachBaseContext((Context) objArr[1]);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char cKeyCodeFromString = (char) KeyEvent.keyCodeFromString("");
            int mirror = 920 - AndroidCharacter.getMirror('0');
            int keyRepeatTimeout = (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 35;
            byte[] bArr = $$a;
            byte b = (byte) (-bArr[2]);
            byte b2 = bArr[15];
            Object[] objArr3 = new Object[1];
            a(b, b2, b2, objArr3);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(cKeyCodeFromString, mirror, keyRepeatTimeout, 573025130, false, (String) objArr3[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr4 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_date_picker_switch_to_year_selection).substring(6, 7).codePointAt(0) - 32, new char[]{43532, 43629, 63832, 48716, 58627, 18292, 46987, 27539, 40019, 50987, 25872, 37224, 37299, 31329, 41337, 33541, 62413, 22553, 33611, 41259, 56769, 17921, 28011, 57097, 16359, 9265}, objArr4);
        Class<?> cls = Class.forName((String) objArr4[0]);
        Object[] objArr5 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 35, new char[]{62479, 62570, 44119, 60225, 61632, 12689, 59796, 32341, 51536, 53997, 5003, 59279, 53178, 12156, 46333, 62917, 44510, 3336, 38556}, objArr5);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr5[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char cMyPid = (char) (Process.myPid() >> 22);
            int longPressTimeout = (ViewConfiguration.getLongPressTimeout() >> 16) + 872;
            int size = View.MeasureSpec.getSize(0) + 35;
            byte[] bArr2 = $$a;
            byte b3 = bArr2[15];
            Object[] objArr6 = new Object[1];
            a(b3, (byte) (b3 | 8), (byte) (-bArr2[23]), objArr6);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(cMyPid, longPressTimeout, size, -1719256914, false, (String) objArr6[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char cResolveSize = (char) View.resolveSize(0, 0);
                int absoluteGravity = Gravity.getAbsoluteGravity(0, 0) + 872;
                int i4 = 35 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
                Object[] objArr7 = new Object[1];
                a(r1[8], (byte) (-$$a[34]), r1[24], objArr7);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(cResolveSize, absoluteGravity, i4, 1224434860, false, (String) objArr7[0], null);
            }
            Object[] objArr8 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr2 = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i5 = ((int[]) objArr8[2])[0];
            int i6 = ((int[]) objArr8[3])[0];
            String[] strArr = (String[]) objArr8[1];
            int iUptimeMillis = (int) SystemClock.uptimeMillis();
            int i7 = ~iUptimeMillis;
            int i8 = 401016420 + (((~((-625634764) | i7)) | 84044169 | (~((-529955770) | i7))) * (-1136)) + (((~((-625634764) | iUptimeMillis)) | (~((-529955770) | iUptimeMillis)) | (~(1071546363 | i7))) * (-568)) + (((~(iUptimeMillis | (-84044170))) | (~(i7 | 529955769)) | (~(625634763 | i7))) * 568) + 139108138;
            int i9 = (i8 << 13) ^ i8;
            int i10 = i9 ^ (i9 >>> 17);
            ((int[]) objArr2[0])[0] = i10 ^ (i10 << 5);
            i = 2;
        } else {
            Object[] objArr9 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 35, new char[]{5535, 5621, 58948, 41311, 26068, 48809, 2137, 60246, 33610, 18411, 40094, 26790, 11816, 25888, 8641, 31457, 19540, 18178, 927, 22765}, objArr9);
            Class<?> cls2 = Class.forName((String) objArr9[0]);
            Object[] objArr10 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 35, new char[]{24528, 24505, 49599, 34465, 22447, 2963, 16972, 55614, 42164, 30102, 10684, 56723, 25672, 17044, 5001, 53189, 1579, 24802, 12790, 60880}, objArr10);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr10[0], Object.class).invoke(null, rotativeLoanActivationLandingPageActivity)).intValue();
            try {
                Object[] objArr11 = {336767805};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) ExpandableListView.getPackedPositionGroup(0L), Color.argb(0, 0, 0, 0) + 1188, 33 - (ViewConfiguration.getScrollBarSize() >> 8), 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr12 = {Integer.valueOf(iIntValue), 0, 139108138, ((Constructor) objColorUtils4).newInstance(objArr11), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char cIndexOf = (char) (TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 1);
                    int i11 = (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 871;
                    int i12 = 34 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1));
                    Object[] objArr13 = new Object[1];
                    a(r12[8], (byte) (-$$a[34]), r12[24], objArr13);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf, i11, i12, -905420359, false, (String) objArr13[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) TextUtils.getOffsetBefore("", 0), 1090 - Color.blue(0), 52 - View.MeasureSpec.getSize(0)), Boolean.TYPE});
                }
                Object[] objArr14 = (Object[]) ((Method) objColorUtils5).invoke(null, objArr12);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char defaultSize = (char) View.getDefaultSize(0, 0);
                    int iCombineMeasuredStates = View.combineMeasuredStates(0, 0) + 872;
                    int longPressTimeout2 = (ViewConfiguration.getLongPressTimeout() >> 16) + 35;
                    Object[] objArr15 = new Object[1];
                    a(r6[8], (byte) (-$$a[34]), r6[24], objArr15);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(defaultSize, iCombineMeasuredStates, longPressTimeout2, 1224434860, false, (String) objArr15[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr14);
                try {
                    Object[] objArr16 = new Object[1];
                    b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 35, new char[]{43532, 43629, 63832, 48716, 58627, 18292, 46987, 27539, 40019, 50987, 25872, 37224, 37299, 31329, 41337, 33541, 62413, 22553, 33611, 41259, 56769, 17921, 28011, 57097, 16359, 9265}, objArr16);
                    Class<?> cls3 = Class.forName((String) objArr16[0]);
                    Object[] objArr17 = new Object[1];
                    b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_date_picker_year_picker_pane_title).substring(1, 2).length() - 1, new char[]{62479, 62570, 44119, 60225, 61632, 12689, 59796, 32341, 51536, 53997, 5003, 59279, 53178, 12156, 46333, 62917, 44510, 3336, 38556}, objArr17);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr17[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char deadChar = (char) KeyEvent.getDeadChar(0, 0);
                        int iAxisFromString = 871 - MotionEvent.axisFromString("");
                        int packedPositionType = 35 - ExpandableListView.getPackedPositionType(0L);
                        byte[] bArr3 = $$a;
                        byte b4 = bArr3[15];
                        Object[] objArr18 = new Object[1];
                        a(b4, (byte) (b4 | 8), (byte) (-bArr3[23]), objArr18);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(deadChar, iAxisFromString, packedPositionType, -1719256914, false, (String) objArr18[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char pressedStateDuration = (char) (ViewConfiguration.getPressedStateDuration() >> 16);
                        int iLastIndexOf = TextUtils.lastIndexOf("", '0') + 873;
                        int i13 = (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 35;
                        byte[] bArr4 = $$a;
                        byte b5 = (byte) (-bArr4[2]);
                        byte b6 = bArr4[15];
                        Object[] objArr19 = new Object[1];
                        a(b5, b6, b6, objArr19);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(pressedStateDuration, iLastIndexOf, i13, 573025130, false, (String) objArr19[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
                    int i14 = ToggleMessageCompanion + 41;
                    WakelockPlusApiCompanion = i14 % 128;
                    i = 2;
                    int i15 = i14 % 2;
                    objArr2 = objArr14;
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
        int i16 = ((int[]) objArr2[3])[0];
        int i17 = ((int[]) objArr2[i])[0];
        if (i17 != i16) {
            ArrayList arrayList = new ArrayList();
            String[] strArr2 = (String[]) objArr2[1];
            if (strArr2 != null) {
                while (i2 < strArr2.length) {
                    arrayList.add(strArr2[i2]);
                    i2++;
                    int i18 = WakelockPlusApiCompanion + 41;
                    ToggleMessageCompanion = i18 % 128;
                    int i19 = i18 % 2;
                }
            }
            throw new RuntimeException(String.valueOf(i17));
        }
        int i20 = ToggleMessageCompanion + 87;
        WakelockPlusApiCompanion = i20 % 128;
        int i21 = i20 % i;
        Object[] objArr20 = new Object[4];
        objArr20[0] = new int[1];
        objArr20[i] = new int[]{i};
        objArr20[3] = new int[]{i};
        int i22 = ((int[]) objArr2[0])[0];
        int i23 = ((int[]) objArr2[i])[0];
        int i24 = ((int[]) objArr2[3])[0];
        objArr20[1] = (String[]) objArr2[1];
        int iUptimeMillis2 = (int) SystemClock.uptimeMillis();
        int i25 = i22 + 706623936 + (((~((-83962386) | iUptimeMillis2)) | (~((~iUptimeMillis2) | 1071628147))) * (-318)) + (((~(801353265 | iUptimeMillis2)) | 270274882) * (-318)) + (((~(iUptimeMillis2 | (-801353266))) | (-354237268)) * 318);
        int i26 = (i25 << 13) ^ i25;
        int i27 = i26 ^ (i26 >>> 17);
        ((int[]) objArr20[0])[0] = i27 ^ (i27 << 5);
        return null;
    }

    static void ColorUtilsCompanion() {
        ToggleMessage = 712854157677930852L;
    }

    @Override // br.com.xpinc.mobile.commons.linkhandler.base.BaseMvvmActivityWithLinkHandler, br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        int iIsEnabledMessage = DefaultHttpResponse.IsEnabledMessage();
        ColorUtils(-841809601, 841809602, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), new Object[]{this, context}, iIsEnabledMessage, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_date_input_title).substring(0, 5).codePointAt(2) - 1444564131);
    }

    @Override // br.com.xpinc.mobile.commons.linkhandler.base.BaseMvvmActivityWithLinkHandler, br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 39;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        if (i3 == 0) {
            throw null;
        }
        int i4 = WakelockPlusApiCompanion + 91;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.mobile.commons.linkhandler.base.BaseMvvmActivityWithLinkHandler, br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 71;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        int i4 = ToggleMessageCompanion + 25;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final void IsEnabledMessageCompanion(RotativeLoanActivationLandingPageActivity rotativeLoanActivationLandingPageActivity) {
        int iFlutterError = ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError();
        ColorUtils(-754103888, 754103892, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), new Object[]{rotativeLoanActivationLandingPageActivity}, iFlutterError, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError());
    }

    private static final void ColorUtilsCompanion(RotativeLoanActivationLandingPageActivity rotativeLoanActivationLandingPageActivity) {
        int iFlutterError = ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError();
        ColorUtils(-105543122, 105543122, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), new Object[]{rotativeLoanActivationLandingPageActivity}, iFlutterError, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError());
    }

    private final void ToggleMessageCompanion() {
        int iFlutterError = ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError();
        ColorUtils(-952631935, 952631942, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_suggestions_available).substring(0, 3).length() + 91021691, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), new Object[]{this}, iFlutterError, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError());
    }

    private final void Messages_gKt() {
        ColorUtils(-1639677832, 1639677837, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.generic_error_no_device_credential).substring(0, 1).codePointAt(0) - 1142716926, 1304404519 + ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion, new Object[]{this}, (-849700007) + ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.st_desc_poll_after_selection).substring(0, 6).length(), DefaultHttpResponse.IsEnabledMessage());
    }

    private static /* synthetic */ void IsEnabledMessage(RotativeLoanActivationLandingPageActivity rotativeLoanActivationLandingPageActivity, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 41;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            int iFlutterError = ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError();
            ColorUtils(-754103888, 754103892, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), new Object[]{rotativeLoanActivationLandingPageActivity}, iFlutterError, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError());
            Callback.onClick_exit();
            int i4 = ToggleMessageCompanion + 69;
            WakelockPlusApiCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 97 / 0;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ void ColorUtilsCompanion(RotativeLoanActivationLandingPageActivity rotativeLoanActivationLandingPageActivity, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 119;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            int iFlutterError = ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError();
            ColorUtils(-105543122, 105543122, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), new Object[]{rotativeLoanActivationLandingPageActivity}, iFlutterError, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError());
            Callback.onClick_exit();
            int i4 = WakelockPlusApiCompanion + 23;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private final RotativeLoanActivationLandingPageCarouselAdapter ColorUtils() {
        return (RotativeLoanActivationLandingPageCarouselAdapter) ColorUtils(-1729331097, 1729331099, DefaultHttpResponse.IsEnabledMessage(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), new Object[]{this}, DefaultHttpResponse.IsEnabledMessage(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError());
    }

    private static final RotativeLoanActivationLandingPageCarouselAdapter IsEnabledMessageCompanion() {
        int iFlutterError = ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError();
        int iFlutterError2 = ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError();
        return (RotativeLoanActivationLandingPageCarouselAdapter) ColorUtils(1152811070, -1152811067, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), iFlutterError2, new Object[0], iFlutterError, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError());
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(RotativeLoanActivationLandingPageActivity rotativeLoanActivationLandingPageActivity, View view) {
        int iFlutterError = ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError();
        ColorUtils(-1047709954, 1047709960, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), new Object[]{rotativeLoanActivationLandingPageActivity, view}, iFlutterError, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError());
    }

    public static /* synthetic */ void ColorUtils(RotativeLoanActivationLandingPageActivity rotativeLoanActivationLandingPageActivity, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 109;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(rotativeLoanActivationLandingPageActivity, view);
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit FlutterError(RotativeLoanActivationLandingPageActivity rotativeLoanActivationLandingPageActivity, RotativeLoanActivationLandingPageViewState rotativeLoanActivationLandingPageViewState) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 21;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(rotativeLoanActivationLandingPageActivity, rotativeLoanActivationLandingPageViewState);
        int i4 = ToggleMessageCompanion + 7;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtils;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(RotativeLoanActivationLandingPageActivity rotativeLoanActivationLandingPageActivity, RotativeLoanActivationLandingPageModel.Action action, String str, String str2) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 71;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(rotativeLoanActivationLandingPageActivity, action, str, str2);
        int i4 = ToggleMessageCompanion + 45;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unitColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ RotativeLoanActivationLandingPageCarouselAdapter IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 15;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iFlutterError = ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError();
        int iFlutterError2 = ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError();
        RotativeLoanActivationLandingPageCarouselAdapter rotativeLoanActivationLandingPageCarouselAdapter = (RotativeLoanActivationLandingPageCarouselAdapter) ColorUtils(1152811070, -1152811067, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), iFlutterError2, new Object[0], iFlutterError, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError());
        int i4 = ToggleMessageCompanion + 11;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return rotativeLoanActivationLandingPageCarouselAdapter;
        }
        throw null;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(RotativeLoanActivationLandingPageActivity rotativeLoanActivationLandingPageActivity, RotativeLoanActivationLandingPageViewAction rotativeLoanActivationLandingPageViewAction) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 37;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError(rotativeLoanActivationLandingPageActivity, rotativeLoanActivationLandingPageViewAction);
            throw null;
        }
        Unit unitFlutterError = FlutterError(rotativeLoanActivationLandingPageActivity, rotativeLoanActivationLandingPageViewAction);
        int i3 = ToggleMessageCompanion + 69;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        return unitFlutterError;
    }

    public static /* synthetic */ Unit ColorUtils(RotativeLoanActivationLandingPageActivity rotativeLoanActivationLandingPageActivity, String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 7;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(rotativeLoanActivationLandingPageActivity, str);
        int i4 = ToggleMessageCompanion + 99;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessageCompanion;
    }

    public static /* synthetic */ RotativeLoanActivationLandingPageMenuAdapter FlutterError(RotativeLoanActivationLandingPageActivity rotativeLoanActivationLandingPageActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 13;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils(rotativeLoanActivationLandingPageActivity);
        }
        ColorUtils(rotativeLoanActivationLandingPageActivity);
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
