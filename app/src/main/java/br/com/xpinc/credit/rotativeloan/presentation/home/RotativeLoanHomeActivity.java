package br.com.xpinc.credit.rotativeloan.presentation.home;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import br.com.rico.mobile.R;
import br.com.xpinc.credit.network.databinding.CreditNetworkCommonErrorViewBinding;
import br.com.xpinc.credit.network.ext.ErrorViewExtKt;
import br.com.xpinc.credit.network.model.NetworkErrorType;
import br.com.xpinc.credit.rotativeloan.databinding.ActivityRotativeLoanHomeBinding;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanHomeInfoVO;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanHomeModel;
import br.com.xpinc.credit.rotativeloan.presentation.home.RotativeLoanHomeViewAction;
import br.com.xpinc.credit.rotativeloan.presentation.home.RotativeLoanHomeViewState;
import br.com.xpinc.credit.rotativeloan.presentation.home.adapter.RotativeLoanHomeMenuAdapter;
import br.com.xpinc.credit.rotativeloan.presentation.home.adapter.RotativeLoanHomeOptionsAdapter;
import br.com.xpinc.credit.rotativeloan.presentation.home.info.RotativeLoanHomeInfoActivity;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.ViewModelDelegate;
import br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt;
import br.com.xpinc.mobile.commons.linkhandler.base.BaseMvvmActivityWithLinkHandler;
import br.com.xpinc.mobile.soma.base.ExtentionsKt;
import com.adobe.marketing.mobile.edge.identity.IdentityConstants;
import com.appsamurai.storyly.storylypresenter.cart.sheet.d;
import com.dynatrace.android.callback.Callback;
import com.google.common.base.Ascii;
import com.google.firebase.crashlytics.internal.common.CrashlyticsController;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.xpinc.soma.buttons.SomaIconButton;
import com.xpinc.soma.dialog.SomaDialog;
import com.xpinc.soma.progress.SomaProgressView;
import com.xpinc.soma.utils.ContextExtensionKt;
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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeConstructor;
import o.ICustomTabsService;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u0017\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0014\u0010\u0018J\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u0010\u0010\u001aJ\u0019\u0010\r\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b\r\u0010\u001cJ\u0019\u0010\r\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b\r\u0010\u001eJ\u001d\u0010\u0012\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0002¢\u0006\u0004\b\u0012\u0010!J\u0019\u0010\u0014\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0004\b\u0014\u0010#J\u0017\u0010%\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020$H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\r\u0010'R\u001b\u0010%\u001a\u00020(8CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010)\u001a\u0004\b\r\u0010*R\u0016\u0010\u0012\u001a\u00020+8\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b%\u0010,R\u001b\u0010\u0014\u001a\u00020-8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010.\u001a\u0004\b\u0010\u0010/R\u001b\u0010\u0010\u001a\u0002008CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010.\u001a\u0004\b%\u00101"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/home/RotativeLoanHomeActivity;", "Lbr/com/xpinc/mobile/commons/linkhandler/base/BaseMvvmActivityWithLinkHandler;", "<init>", "()V", "", "onResume", "Landroid/os/Bundle;", "p0", "onCreate", "(Landroid/os/Bundle;)V", "ToggleMessageCompanion", "ToggleMessage", "Lbr/com/xpinc/credit/rotativeloan/presentation/home/RotativeLoanHomeViewAction;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/credit/rotativeloan/presentation/home/RotativeLoanHomeViewAction;)V", "Lbr/com/xpinc/credit/rotativeloan/presentation/home/RotativeLoanHomeViewState;", "FlutterError", "(Lbr/com/xpinc/credit/rotativeloan/presentation/home/RotativeLoanHomeViewState;)V", "IsEnabledMessage", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel;", "ColorUtils", "(Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel;)V", "", "p1", "(Ljava/lang/String;Ljava/lang/String;)V", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$Resume;", "(Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$Resume;)V", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$Disclaimer;", "(Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$Disclaimer;)V", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$Options;", "(Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$Options;)V", "", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$MenuItem;", "(Ljava/util/List;)V", "Lbr/com/xpinc/credit/network/model/NetworkErrorType;", "(Lbr/com/xpinc/credit/network/model/NetworkErrorType;)V", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeInfoVO;", "ColorUtilsCompanion", "(Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeInfoVO;)V", "(Ljava/lang/String;)V", "Lbr/com/xpinc/credit/rotativeloan/presentation/home/RotativeLoanHomeViewModel;", "Lbr/com/xpinc/mobile/commons/base/ViewModelDelegate;", "()Lbr/com/xpinc/credit/rotativeloan/presentation/home/RotativeLoanHomeViewModel;", "Lbr/com/xpinc/credit/rotativeloan/databinding/ActivityRotativeLoanHomeBinding;", "Lbr/com/xpinc/credit/rotativeloan/databinding/ActivityRotativeLoanHomeBinding;", "Lbr/com/xpinc/credit/rotativeloan/presentation/home/adapter/RotativeLoanHomeOptionsAdapter;", "Lkotlin/Lazy;", "()Lbr/com/xpinc/credit/rotativeloan/presentation/home/adapter/RotativeLoanHomeOptionsAdapter;", "Lbr/com/xpinc/credit/rotativeloan/presentation/home/adapter/RotativeLoanHomeMenuAdapter;", "()Lbr/com/xpinc/credit/rotativeloan/presentation/home/adapter/RotativeLoanHomeMenuAdapter;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RotativeLoanHomeActivity extends BaseMvvmActivityWithLinkHandler {
    static final /* synthetic */ KProperty<Object>[] IsEnabledMessage;
    private static int Messages_gKt;
    private static int ToggleMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private ActivityRotativeLoanHomeBinding IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final ViewModelDelegate ColorUtilsCompanion;
    private static final byte[] $$c = {91, -58, Ascii.SI, 116};
    private static final int $$f = 143;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {97, 113, 109, -41, -42, 46, -41, Ascii.CR, -1, -10, 7, 1, Ascii.ETB, -24, -14, 0, Ascii.DC2, -6, 2, 34, -44, 2, -3, Ascii.SI, -13, 5, -6, 1, -44, 3, -3, -3, Ascii.GS, -31, Ascii.VT, -3, -7, -38, -9, 1, 0, Ascii.SI, -13, 45, -45, 0, 3, -3};
    private static final int $$b = 213;
    private static int WakelockPlusApiCompanion = 0;
    private static int WakelockPlusApi = 0;
    private static int ToggleMessage = 1;
    private final Lazy ColorUtils = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.credit.rotativeloan.presentation.home.RotativeLoanHomeActivity$$ExternalSyntheticLambda0
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 27;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Object[] objArr = {this.ColorUtilsCompanion};
            RotativeLoanHomeOptionsAdapter rotativeLoanHomeOptionsAdapter = (RotativeLoanHomeOptionsAdapter) RotativeLoanHomeActivity.IsEnabledMessageCompanion(d.g.ColorUtils(), objArr, -1677411972, d.g.ColorUtils(), d.g.ColorUtils(), 1677411978, d.g.ColorUtils());
            int i4 = IsEnabledMessage + 33;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return rotativeLoanHomeOptionsAdapter;
        }
    });

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Lazy FlutterError = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.credit.rotativeloan.presentation.home.RotativeLoanHomeActivity$$ExternalSyntheticLambda1
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 109;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                RotativeLoanHomeActivity.ColorUtilsCompanion(this.ColorUtils);
                throw null;
            }
            RotativeLoanHomeMenuAdapter rotativeLoanHomeMenuAdapterColorUtilsCompanion = RotativeLoanHomeActivity.ColorUtilsCompanion(this.ColorUtils);
            int i3 = ColorUtilsCompanion + 105;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 == 0) {
                return rotativeLoanHomeMenuAdapterColorUtilsCompanion;
            }
            throw null;
        }
    });

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0027 -> B:11:0x002c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$i(int r6, byte r7, int r8) {
        /*
            int r8 = r8 * 3
            int r8 = r8 + 4
            byte[] r0 = br.com.xpinc.credit.rotativeloan.presentation.home.RotativeLoanHomeActivity.$$c
            int r6 = r6 * 4
            int r1 = 1 - r6
            int r7 = r7 * 3
            int r7 = r7 + 70
            byte[] r1 = new byte[r1]
            r2 = 0
            int r6 = 0 - r6
            if (r0 != 0) goto L19
            r7 = r6
            r3 = r8
            r4 = r2
            goto L2c
        L19:
            r3 = r2
        L1a:
            byte r4 = (byte) r7
            r1[r3] = r4
            int r4 = r3 + 1
            if (r3 != r6) goto L27
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L27:
            r3 = r0[r8]
            r5 = r3
            r3 = r8
            r8 = r5
        L2c:
            int r7 = r7 + r8
            int r8 = r3 + 1
            r3 = r4
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.credit.rotativeloan.presentation.home.RotativeLoanHomeActivity.$$i(int, byte, int):java.lang.String");
    }

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i5;
        int i8 = ~i2;
        int i9 = ~i;
        int i10 = (~(i8 | i9)) | i7;
        int i11 = ~(i | i2);
        int i12 = i10 | i11;
        int i13 = (~(i7 | i2)) | (~(i7 | i9)) | (~(i9 | i2));
        int i14 = i2 + i5 + i6 + (669352129 * i4) + (266941808 * i3);
        int i15 = i14 * i14;
        int i16 = (720661947 * i2) + 1572077568 + ((-1243901369) * i5) + (1165201990 * i12) + (i11 * (-1165201990)) + ((-1165201990) * i13) + (1885863936 * i6) + ((-1100480512) * i4) + ((-1249902592) * i3) + ((-491520000) * i15);
        int i17 = (i2 * 1617402437) + 56426783 + (i5 * 1617401273) + (i12 * (-582)) + (i11 * 582) + (i13 * 582) + (i6 * 1617401855) + (i4 * 1244927807) + (i3 * (-404665712)) + (i15 * (-45350912));
        switch (i16 + (i17 * i17 * 1565261824)) {
            case 1:
                return FlutterError(objArr);
            case 2:
                return IsEnabledMessageCompanion(objArr);
            case 3:
                return ColorUtils(objArr);
            case 4:
                return ColorUtilsCompanion(objArr);
            case 5:
                return ToggleMessage(objArr);
            case 6:
                return Messages_gKt(objArr);
            case 7:
                return WakelockPlusApiCompanion(objArr);
            case 8:
                return ToggleMessageCompanion(objArr);
            default:
                return IsEnabledMessage(objArr);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(byte r7, int r8, byte r9, java.lang.Object[] r10) {
        /*
            int r9 = r9 * 3
            int r9 = r9 + 67
            int r7 = r7 * 3
            int r7 = 37 - r7
            byte[] r0 = br.com.xpinc.credit.rotativeloan.presentation.home.RotativeLoanHomeActivity.$$a
            int r8 = 25 - r8
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L15
            r3 = r9
            r4 = r2
            r9 = r7
            goto L2b
        L15:
            r3 = r2
        L16:
            int r4 = r3 + 1
            byte r5 = (byte) r9
            r1[r3] = r5
            if (r4 != r8) goto L25
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            r10[r2] = r7
            return
        L25:
            r3 = r0[r7]
            r6 = r9
            r9 = r7
            r7 = r3
            r3 = r6
        L2b:
            int r7 = -r7
            int r7 = r7 + r3
            int r9 = r9 + 1
            r3 = r4
            r6 = r9
            r9 = r7
            r7 = r6
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.credit.rotativeloan.presentation.home.RotativeLoanHomeActivity.a(byte, int, byte, java.lang.Object[]):void");
    }

    public RotativeLoanHomeActivity() {
        final RotativeLoanHomeActivity rotativeLoanHomeActivity = this;
        this.ColorUtilsCompanion = new ViewModelDelegate(Reflection.getOrCreateKotlinClass(RotativeLoanHomeViewModel.class), rotativeLoanHomeActivity, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.credit.rotativeloan.presentation.home.RotativeLoanHomeActivity$special$$inlined$appViewModel$1
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            private DaggerViewModelFactory FlutterError() {
                int i = 2 % 2;
                int i2 = ColorUtils + 107;
                IsEnabledMessageCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    return rotativeLoanHomeActivity.getVmFactory();
                }
                rotativeLoanHomeActivity.getVmFactory();
                throw null;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                DaggerViewModelFactory daggerViewModelFactoryFlutterError;
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 109;
                ColorUtils = i2 % 128;
                if (i2 % 2 == 0) {
                    daggerViewModelFactoryFlutterError = FlutterError();
                    int i3 = 59 / 0;
                } else {
                    daggerViewModelFactoryFlutterError = FlutterError();
                }
                int i4 = ColorUtils + 121;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return daggerViewModelFactoryFlutterError;
            }
        });
    }

    static {
        Messages_gKt = 1;
        ColorUtils();
        IsEnabledMessage = new KProperty[]{Reflection.property1(new PropertyReference1Impl(RotativeLoanHomeActivity.class, "viewModel", "getViewModel()Lbr/com/xpinc/credit/rotativeloan/presentation/home/RotativeLoanHomeViewModel;", 0))};
        int i = WakelockPlusApiCompanion + 37;
        Messages_gKt = i % 128;
        if (i % 2 == 0) {
            int i2 = 96 / 0;
        }
    }

    private final RotativeLoanHomeViewModel IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 63;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        RotativeLoanHomeViewModel rotativeLoanHomeViewModel = (RotativeLoanHomeViewModel) this.ColorUtilsCompanion.FlutterError(this, IsEnabledMessage[0]);
        int i4 = WakelockPlusApi + 39;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return rotativeLoanHomeViewModel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final RotativeLoanHomeOptionsAdapter FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 91;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        RotativeLoanHomeOptionsAdapter rotativeLoanHomeOptionsAdapter = (RotativeLoanHomeOptionsAdapter) this.ColorUtils.getValue();
        int i4 = ToggleMessage + 83;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return rotativeLoanHomeOptionsAdapter;
        }
        throw null;
    }

    private static final RotativeLoanHomeOptionsAdapter IsEnabledMessageCompanion(final RotativeLoanHomeActivity rotativeLoanHomeActivity) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(rotativeLoanHomeActivity, "");
        RotativeLoanHomeOptionsAdapter rotativeLoanHomeOptionsAdapter = new RotativeLoanHomeOptionsAdapter(new Function2() { // from class: br.com.xpinc.credit.rotativeloan.presentation.home.RotativeLoanHomeActivity$$ExternalSyntheticLambda8
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 109;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessageCompanion = RotativeLoanHomeActivity.IsEnabledMessageCompanion(this.ColorUtilsCompanion, (String) obj, (String) obj2);
                int i5 = ColorUtils + 77;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessageCompanion;
            }
        });
        int i2 = WakelockPlusApi + 115;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return rotativeLoanHomeOptionsAdapter;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ToggleMessageCompanion(Object[] objArr) {
        Unit unit;
        RotativeLoanHomeActivity rotativeLoanHomeActivity = (RotativeLoanHomeActivity) objArr[0];
        String str = (String) objArr[1];
        String str2 = (String) objArr[2];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 101;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(rotativeLoanHomeActivity, "");
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            rotativeLoanHomeActivity.IsEnabledMessageCompanion().IsEnabledMessageCompanion(str, str2);
            unit = Unit.INSTANCE;
            int i3 = 43 / 0;
        } else {
            Intrinsics.checkNotNullParameter(rotativeLoanHomeActivity, "");
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            rotativeLoanHomeActivity.IsEnabledMessageCompanion().IsEnabledMessageCompanion(str, str2);
            unit = Unit.INSTANCE;
        }
        int i4 = ToggleMessage + 113;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    private final RotativeLoanHomeMenuAdapter ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 115;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        RotativeLoanHomeMenuAdapter rotativeLoanHomeMenuAdapter = (RotativeLoanHomeMenuAdapter) this.FlutterError.getValue();
        int i3 = ToggleMessage + 105;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        return rotativeLoanHomeMenuAdapter;
    }

    private static final RotativeLoanHomeMenuAdapter IsEnabledMessage(final RotativeLoanHomeActivity rotativeLoanHomeActivity) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(rotativeLoanHomeActivity, "");
        RotativeLoanHomeMenuAdapter rotativeLoanHomeMenuAdapter = new RotativeLoanHomeMenuAdapter(new Function3() { // from class: br.com.xpinc.credit.rotativeloan.presentation.home.RotativeLoanHomeActivity$$ExternalSyntheticLambda6
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 23;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtils = RotativeLoanHomeActivity.ColorUtils(this.IsEnabledMessage, (RotativeLoanHomeModel.MenuItemAction) obj, (String) obj2, (String) obj3);
                int i5 = ColorUtils + 31;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtils;
            }
        });
        int i2 = ToggleMessage + 7;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        return rotativeLoanHomeMenuAdapter;
    }

    private static final Unit IsEnabledMessageCompanion(RotativeLoanHomeActivity rotativeLoanHomeActivity, RotativeLoanHomeModel.MenuItemAction menuItemAction, String str, String str2) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 115;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(rotativeLoanHomeActivity, "");
        Intrinsics.checkNotNullParameter(menuItemAction, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        rotativeLoanHomeActivity.IsEnabledMessageCompanion().IsEnabledMessageCompanion(menuItemAction, str, str2);
        Unit unit = Unit.INSTANCE;
        int i4 = ToggleMessage + 103;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    @Override // br.com.xpinc.mobile.commons.linkhandler.base.BaseMvvmActivityWithLinkHandler, br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 57;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        RotativeLoanHomeViewModel rotativeLoanHomeViewModelIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        String simpleName = getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "");
        RotativeLoanHomeViewModel.IsEnabledMessageCompanion(ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), new Object[]{rotativeLoanHomeViewModelIsEnabledMessageCompanion, simpleName}, ErrorTypeConstructor.ColorUtils(), -52286118, 52286120, ErrorTypeConstructor.ColorUtils());
        int i4 = WakelockPlusApi + 117;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        RotativeLoanHomeActivity rotativeLoanHomeActivity = (RotativeLoanHomeActivity) objArr[0];
        Bundle bundle = (Bundle) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessage + 17;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate(bundle);
        ActivityRotativeLoanHomeBinding activityRotativeLoanHomeBindingIsEnabledMessage = ActivityRotativeLoanHomeBinding.IsEnabledMessage(rotativeLoanHomeActivity.getLayoutInflater());
        rotativeLoanHomeActivity.IsEnabledMessage = activityRotativeLoanHomeBindingIsEnabledMessage;
        Object obj = null;
        if (activityRotativeLoanHomeBindingIsEnabledMessage == null) {
            int i4 = ToggleMessage + 37;
            WakelockPlusApi = i4 % 128;
            if (i4 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                obj.hashCode();
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityRotativeLoanHomeBindingIsEnabledMessage = null;
        }
        rotativeLoanHomeActivity.setContentView(activityRotativeLoanHomeBindingIsEnabledMessage.ColorUtils());
        rotativeLoanHomeActivity.ToggleMessageCompanion();
        rotativeLoanHomeActivity.ToggleMessage();
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void ToggleMessageCompanion() {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.credit.rotativeloan.presentation.home.RotativeLoanHomeActivity.WakelockPlusApi
            int r2 = r1 + 23
            int r3 = r2 % 128
            br.com.xpinc.credit.rotativeloan.presentation.home.RotativeLoanHomeActivity.ToggleMessage = r3
            int r2 = r2 % r0
            java.lang.String r3 = ""
            if (r2 != 0) goto L19
            br.com.xpinc.credit.rotativeloan.databinding.ActivityRotativeLoanHomeBinding r2 = r5.IsEnabledMessage
            r4 = 32
            int r4 = r4 / 0
            if (r2 != 0) goto L28
            goto L1d
        L19:
            br.com.xpinc.credit.rotativeloan.databinding.ActivityRotativeLoanHomeBinding r2 = r5.IsEnabledMessage
            if (r2 != 0) goto L28
        L1d:
            int r1 = r1 + 105
            int r2 = r1 % 128
            br.com.xpinc.credit.rotativeloan.presentation.home.RotativeLoanHomeActivity.ToggleMessage = r2
            int r1 = r1 % r0
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            r2 = 0
        L28:
            com.xpinc.soma.toolbar.SomaToolbar r1 = r2.Messages_gKt
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            r1.setTitle(r3)
            r2 = r1
            androidx.appcompat.widget.Toolbar r2 = (androidx.appcompat.widget.Toolbar) r2
            r5.setSupportActionBar(r2)
            r2 = r5
            androidx.appcompat.app.AppCompatActivity r2 = (androidx.appcompat.app.AppCompatActivity) r2
            r3 = r5
            android.content.Context r3 = (android.content.Context) r3
            int r4 = br.com.xpinc.credit.rotativeloan.R.drawable.IsEnabledMessage
            android.graphics.drawable.Drawable r3 = androidx.core.content.ContextCompat.getDrawable(r3, r4)
            r4 = 1
            r1.setBackEnabled(r2, r4, r3)
            br.com.xpinc.credit.rotativeloan.presentation.home.RotativeLoanHomeActivity$$ExternalSyntheticLambda9 r2 = new br.com.xpinc.credit.rotativeloan.presentation.home.RotativeLoanHomeActivity$$ExternalSyntheticLambda9
            r2.<init>()
            r1.setNavigationOnClickListener(r2)
            int r1 = br.com.xpinc.credit.rotativeloan.presentation.home.RotativeLoanHomeActivity.WakelockPlusApi
            int r1 = r1 + 3
            int r2 = r1 % 128
            br.com.xpinc.credit.rotativeloan.presentation.home.RotativeLoanHomeActivity.ToggleMessage = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L5c
            r0 = 9
            int r0 = r0 / 0
        L5c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.credit.rotativeloan.presentation.home.RotativeLoanHomeActivity.ToggleMessageCompanion():void");
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        RotativeLoanHomeActivity rotativeLoanHomeActivity = (RotativeLoanHomeActivity) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 39;
        ToggleMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(rotativeLoanHomeActivity, "");
            rotativeLoanHomeActivity.onBackPressed();
            return null;
        }
        Intrinsics.checkNotNullParameter(rotativeLoanHomeActivity, "");
        rotativeLoanHomeActivity.onBackPressed();
        obj.hashCode();
        throw null;
    }

    private static final Unit FlutterError(RotativeLoanHomeActivity rotativeLoanHomeActivity, RotativeLoanHomeViewAction rotativeLoanHomeViewAction) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 13;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(rotativeLoanHomeActivity, "");
            Intrinsics.checkNotNull(rotativeLoanHomeViewAction);
            rotativeLoanHomeActivity.IsEnabledMessageCompanion(rotativeLoanHomeViewAction);
            Unit unit = Unit.INSTANCE;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(rotativeLoanHomeActivity, "");
        Intrinsics.checkNotNull(rotativeLoanHomeViewAction);
        rotativeLoanHomeActivity.IsEnabledMessageCompanion(rotativeLoanHomeViewAction);
        Unit unit2 = Unit.INSTANCE;
        int i3 = ToggleMessage + 13;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        return unit2;
    }

    private final void ToggleMessage() {
        int i = 2 % 2;
        RotativeLoanHomeViewModel rotativeLoanHomeViewModelIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        RotativeLoanHomeActivity rotativeLoanHomeActivity = this;
        rotativeLoanHomeViewModelIsEnabledMessageCompanion.ColorUtilsCompanion().observe(rotativeLoanHomeActivity, new RotativeLoanHomeActivityKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.home.RotativeLoanHomeActivity$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 117;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    RotativeLoanHomeActivity.ColorUtils(this.IsEnabledMessageCompanion, (RotativeLoanHomeViewAction) obj);
                    throw null;
                }
                Unit unitColorUtils = RotativeLoanHomeActivity.ColorUtils(this.IsEnabledMessageCompanion, (RotativeLoanHomeViewAction) obj);
                int i4 = ColorUtilsCompanion + 125;
                FlutterError = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 80 / 0;
                }
                return unitColorUtils;
            }
        }));
        rotativeLoanHomeViewModelIsEnabledMessageCompanion.IsEnabledMessage().observe(rotativeLoanHomeActivity, new RotativeLoanHomeActivityKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.home.RotativeLoanHomeActivity$$ExternalSyntheticLambda5
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 101;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitFlutterError = RotativeLoanHomeActivity.FlutterError(this.ColorUtils, (RotativeLoanHomeViewState) obj);
                int i5 = ColorUtilsCompanion + 9;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 41 / 0;
                }
                return unitFlutterError;
            }
        }));
        int i2 = ToggleMessage + 59;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit IsEnabledMessage(RotativeLoanHomeActivity rotativeLoanHomeActivity, RotativeLoanHomeViewState rotativeLoanHomeViewState) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 41;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(rotativeLoanHomeActivity, "");
        Intrinsics.checkNotNull(rotativeLoanHomeViewState);
        rotativeLoanHomeActivity.FlutterError(rotativeLoanHomeViewState);
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApi + 65;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    private final void IsEnabledMessageCompanion(RotativeLoanHomeViewAction p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 91;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        int i4 = i2 % 2;
        if (p0 instanceof RotativeLoanHomeViewAction.NavigateToDetail) {
            int i5 = i3 + 89;
            WakelockPlusApi = i5 % 128;
            if (i5 % 2 == 0) {
                ColorUtilsCompanion(((RotativeLoanHomeViewAction.NavigateToDetail) p0).ColorUtils());
                return;
            } else {
                ColorUtilsCompanion(((RotativeLoanHomeViewAction.NavigateToDetail) p0).ColorUtils());
                throw null;
            }
        }
        if (!(p0 instanceof RotativeLoanHomeViewAction.NavigateWithDeeplink)) {
            throw new NoWhenBranchMatchedException();
        }
        Object[] objArr = {this, ((RotativeLoanHomeViewAction.NavigateWithDeeplink) p0).IsEnabledMessage()};
        IsEnabledMessageCompanion(d.g.ColorUtils(), objArr, 615966951, d.g.ColorUtils(), IdentityConstants.EventDataKeys.IsEnabledMessage(), -615966950, d.g.ColorUtils());
    }

    private final void FlutterError(RotativeLoanHomeViewState p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 73;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        if (i2 % 2 != 0) {
            if (p0 instanceof RotativeLoanHomeViewState.Loading) {
                IsEnabledMessageCompanion(IdentityConstants.EventDataKeys.IsEnabledMessage(), new Object[]{this}, 89688111, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.abc_menu_alt_shortcut_label).substring(0, 4).codePointAt(2) - 488680026, IdentityConstants.EventDataKeys.IsEnabledMessage(), -89688109, d.g.ColorUtils());
                return;
            }
            if (!(!(p0 instanceof RotativeLoanHomeViewState.Success))) {
                int i4 = i3 + 109;
                WakelockPlusApi = i4 % 128;
                if (i4 % 2 != 0) {
                    ColorUtils(((RotativeLoanHomeViewState.Success) p0).IsEnabledMessage());
                    throw null;
                }
                ColorUtils(((RotativeLoanHomeViewState.Success) p0).IsEnabledMessage());
                return;
            }
            if (!(p0 instanceof RotativeLoanHomeViewState.Error)) {
                throw new NoWhenBranchMatchedException();
            }
            ColorUtils(((RotativeLoanHomeViewState.Error) p0).FlutterError());
            int i5 = ToggleMessage + 41;
            WakelockPlusApi = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 3 / 0;
                return;
            }
            return;
        }
        boolean z = p0 instanceof RotativeLoanHomeViewState.Loading;
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        RotativeLoanHomeActivity rotativeLoanHomeActivity = (RotativeLoanHomeActivity) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessage + 75;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ActivityRotativeLoanHomeBinding activityRotativeLoanHomeBinding = rotativeLoanHomeActivity.IsEnabledMessage;
        if (activityRotativeLoanHomeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityRotativeLoanHomeBinding = null;
        }
        SomaProgressView somaProgressView = activityRotativeLoanHomeBinding.IsEnabledMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(somaProgressView, "");
        ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{somaProgressView}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
        ConstraintLayout constraintLayoutColorUtilsCompanion = activityRotativeLoanHomeBinding.ColorUtilsCompanion.ColorUtilsCompanion();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutColorUtilsCompanion, "");
        br.com.xpinc.mobile.soma.ExtentionsKt.IsEnabledMessage(constraintLayoutColorUtilsCompanion);
        ConstraintLayout constraintLayout = activityRotativeLoanHomeBinding.ToggleMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "");
        br.com.xpinc.mobile.soma.ExtentionsKt.IsEnabledMessage(constraintLayout);
        int i4 = WakelockPlusApi + 21;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0176  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void b(int r23, boolean r24, int r25, int r26, char[] r27, java.lang.Object[] r28) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 495
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.credit.rotativeloan.presentation.home.RotativeLoanHomeActivity.b(int, boolean, int, int, char[], java.lang.Object[]):void");
    }

    private final void ColorUtils(RotativeLoanHomeModel p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 31;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        ActivityRotativeLoanHomeBinding activityRotativeLoanHomeBinding = this.IsEnabledMessage;
        if (activityRotativeLoanHomeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i3 = ToggleMessage + 107;
            WakelockPlusApi = i3 % 128;
            int i4 = i3 % 2;
            activityRotativeLoanHomeBinding = null;
        }
        SomaProgressView somaProgressView = activityRotativeLoanHomeBinding.IsEnabledMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(somaProgressView, "");
        br.com.xpinc.mobile.soma.ExtentionsKt.IsEnabledMessage(somaProgressView);
        ConstraintLayout constraintLayout = activityRotativeLoanHomeBinding.ToggleMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "");
        ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{constraintLayout}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
        ColorUtils(p0.getNavigationTitle(), p0.getHelpCenter());
        IsEnabledMessageCompanion(IdentityConstants.EventDataKeys.IsEnabledMessage(), new Object[]{this, p0.getResume()}, -498644666, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.st_desc_story_index).substring(0, 11).length() - 38736532, IdentityConstants.EventDataKeys.IsEnabledMessage(), 498644670, d.g.ColorUtils());
        IsEnabledMessageCompanion(p0.getDisclaimer());
        IsEnabledMessageCompanion(p0.getOptions());
        IsEnabledMessage(p0.getMenu());
    }

    private final void ColorUtils(String p0, final String p1) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 9;
        int i3 = i2 % 128;
        WakelockPlusApi = i3;
        ActivityRotativeLoanHomeBinding activityRotativeLoanHomeBinding = null;
        if (i2 % 2 != 0) {
            activityRotativeLoanHomeBinding.hashCode();
            throw null;
        }
        ActivityRotativeLoanHomeBinding activityRotativeLoanHomeBinding2 = this.IsEnabledMessage;
        if (activityRotativeLoanHomeBinding2 == null) {
            int i4 = i3 + 3;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityRotativeLoanHomeBinding2 = null;
        }
        activityRotativeLoanHomeBinding2.Messages_gKt.setTitle(p0);
        ActivityRotativeLoanHomeBinding activityRotativeLoanHomeBinding3 = this.IsEnabledMessage;
        if (activityRotativeLoanHomeBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            activityRotativeLoanHomeBinding = activityRotativeLoanHomeBinding3;
        }
        SomaIconButton somaIconButton = activityRotativeLoanHomeBinding.FlutterError;
        Intrinsics.checkNotNull(somaIconButton);
        ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{somaIconButton}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
        somaIconButton.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.credit.rotativeloan.presentation.home.RotativeLoanHomeActivity$$ExternalSyntheticLambda7
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i6 = 2 % 2;
                int i7 = ColorUtilsCompanion + 121;
                IsEnabledMessageCompanion = i7 % 128;
                if (i7 % 2 == 0) {
                    Object[] objArr = {this.IsEnabledMessage, p1, view};
                    RotativeLoanHomeActivity.IsEnabledMessageCompanion(d.g.ColorUtils(), objArr, -680107816, d.g.ColorUtils(), d.g.ColorUtils(), 680107821, d.g.ColorUtils());
                    return;
                }
                Object[] objArr2 = {this.IsEnabledMessage, p1, view};
                RotativeLoanHomeActivity.IsEnabledMessageCompanion(d.g.ColorUtils(), objArr2, -680107816, d.g.ColorUtils(), d.g.ColorUtils(), 680107821, d.g.ColorUtils());
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        int i6 = WakelockPlusApi + 45;
        ToggleMessage = i6 % 128;
        int i7 = i6 % 2;
    }

    private static final void FlutterError(RotativeLoanHomeActivity rotativeLoanHomeActivity, String str) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 3;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(rotativeLoanHomeActivity, "");
            Intrinsics.checkNotNullParameter(str, "");
            rotativeLoanHomeActivity.IsEnabledMessageCompanion().IsEnabledMessage(str);
            int i3 = 40 / 0;
        } else {
            Intrinsics.checkNotNullParameter(rotativeLoanHomeActivity, "");
            Intrinsics.checkNotNullParameter(str, "");
            rotativeLoanHomeActivity.IsEnabledMessageCompanion().IsEnabledMessage(str);
        }
        int i4 = WakelockPlusApi + 25;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final void ColorUtils(RotativeLoanHomeActivity rotativeLoanHomeActivity, RotativeLoanHomeModel.Resume resume) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 119;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(rotativeLoanHomeActivity, "");
            Intrinsics.checkNotNullParameter(resume, "");
            rotativeLoanHomeActivity.IsEnabledMessageCompanion().IsEnabledMessageCompanion(resume.getLimitDetail().getLabel(), resume.getLimitInfo());
        } else {
            Intrinsics.checkNotNullParameter(rotativeLoanHomeActivity, "");
            Intrinsics.checkNotNullParameter(resume, "");
            rotativeLoanHomeActivity.IsEnabledMessageCompanion().IsEnabledMessageCompanion(resume.getLimitDetail().getLabel(), resume.getLimitInfo());
            int i3 = 91 / 0;
        }
    }

    private static final void IsEnabledMessage(RotativeLoanHomeActivity rotativeLoanHomeActivity, RotativeLoanHomeModel.Resume resume) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 51;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(rotativeLoanHomeActivity, "");
            Intrinsics.checkNotNullParameter(resume, "");
            rotativeLoanHomeActivity.IsEnabledMessageCompanion().IsEnabledMessageCompanion(resume.getLinkText().getLabel(), resume.getLinkText().getAction(), resume.getConditionsInfo());
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(rotativeLoanHomeActivity, "");
        Intrinsics.checkNotNullParameter(resume, "");
        rotativeLoanHomeActivity.IsEnabledMessageCompanion().IsEnabledMessageCompanion(resume.getLinkText().getLabel(), resume.getLinkText().getAction(), resume.getConditionsInfo());
        int i3 = ToggleMessage + 91;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 39 / 0;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0107, code lost:
    
        if (com.xpinc.soma.utils.ContextExtensionKt.IsEnabledMessageCompanion(r1, r3) != 0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0110, code lost:
    
        if (com.xpinc.soma.utils.ContextExtensionKt.IsEnabledMessageCompanion(r1, r3) != 0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0112, code lost:
    
        r4 = r5.ColorUtilsCompanion;
        kotlin.jvm.internal.Intrinsics.checkNotNull(r4);
        br.com.xpinc.mobile.soma.base.ExtentionsKt.ColorUtils(com.google.firebase.crashlytics.internal.common.CrashlyticsController.AnonymousClass5.IsEnabledMessage(), com.google.firebase.crashlytics.internal.common.CrashlyticsController.AnonymousClass5.IsEnabledMessage(), com.google.firebase.crashlytics.internal.common.CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new java.lang.Object[]{r4}, -178984740, com.google.firebase.crashlytics.internal.common.CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
        r4.setImageDrawable(androidx.core.content.ContextCompat.getDrawable(r1, com.xpinc.soma.utils.ContextExtensionKt.IsEnabledMessageCompanion(r1, r3)));
        br.com.xpinc.mobile.soma.base.ExtentionsKt.ColorUtils(r4, androidx.core.content.ContextCompat.getColor(r1, br.com.xpinc.credit.rotativeloan.R.color.IsEnabledMessage));
        kotlin.jvm.internal.Intrinsics.checkNotNull(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x014e, code lost:
    
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object ColorUtilsCompanion(java.lang.Object[] r17) {
        /*
            Method dump skipped, instruction units count: 346
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.credit.rotativeloan.presentation.home.RotativeLoanHomeActivity.ColorUtilsCompanion(java.lang.Object[]):java.lang.Object");
    }

    private final void IsEnabledMessageCompanion(RotativeLoanHomeModel.Disclaimer p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 105;
        ToggleMessage = i2 % 128;
        ActivityRotativeLoanHomeBinding activityRotativeLoanHomeBinding = null;
        if (i2 % 2 == 0) {
            throw null;
        }
        ActivityRotativeLoanHomeBinding activityRotativeLoanHomeBinding2 = this.IsEnabledMessage;
        if (activityRotativeLoanHomeBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            activityRotativeLoanHomeBinding = activityRotativeLoanHomeBinding2;
        }
        SomaDialog somaDialog = activityRotativeLoanHomeBinding.WakelockPlusApiCompanion;
        if (p0 == null) {
            Intrinsics.checkNotNull(somaDialog);
            br.com.xpinc.mobile.soma.ExtentionsKt.IsEnabledMessage(somaDialog);
            return;
        }
        Intrinsics.checkNotNull(somaDialog);
        ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{somaDialog}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
        int iIsEnabledMessageCompanion = ContextExtensionKt.IsEnabledMessageCompanion(this, p0.getIcon());
        if (iIsEnabledMessageCompanion != 0) {
            int i3 = WakelockPlusApi + 109;
            ToggleMessage = i3 % 128;
            if (i3 % 2 == 0) {
                somaDialog.setInfoIcon(iIsEnabledMessageCompanion);
                int i4 = 54 / 0;
            } else {
                somaDialog.setInfoIcon(iIsEnabledMessageCompanion);
            }
        }
        somaDialog.setTitle(p0.getTitle());
        somaDialog.setMessage(p0.getDescription());
        int i5 = ToggleMessage + 123;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 5 / 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void IsEnabledMessageCompanion(br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanHomeModel.Options r21) {
        /*
            r20 = this;
            r0 = r20
            r1 = 2
            int r2 = r1 % r1
            int r2 = br.com.xpinc.credit.rotativeloan.presentation.home.RotativeLoanHomeActivity.ToggleMessage
            int r2 = r2 + 101
            int r3 = r2 % 128
            br.com.xpinc.credit.rotativeloan.presentation.home.RotativeLoanHomeActivity.WakelockPlusApi = r3
            int r2 = r2 % r1
            r4 = 0
            java.lang.String r5 = ""
            r6 = 0
            if (r2 == 0) goto L1c
            br.com.xpinc.credit.rotativeloan.databinding.ActivityRotativeLoanHomeBinding r2 = r0.IsEnabledMessage
            r7 = 61
            int r7 = r7 / r6
            if (r2 != 0) goto L32
            goto L20
        L1c:
            br.com.xpinc.credit.rotativeloan.databinding.ActivityRotativeLoanHomeBinding r2 = r0.IsEnabledMessage
            if (r2 != 0) goto L32
        L20:
            int r3 = r3 + 13
            int r2 = r3 % 128
            br.com.xpinc.credit.rotativeloan.presentation.home.RotativeLoanHomeActivity.ToggleMessage = r2
            int r3 = r3 % r1
            if (r3 == 0) goto L2e
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r5)
            r2 = r4
            goto L32
        L2e:
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r5)
            throw r4
        L32:
            if (r21 == 0) goto La3
            com.xpinc.soma.typography.SomaTextView r1 = r2.ToggleMessage
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            r3 = r1
            android.view.View r3 = (android.view.View) r3
            r5 = 1
            java.lang.Object[] r10 = new java.lang.Object[r5]
            r10[r6] = r3
            int r9 = com.google.firebase.crashlytics.internal.common.CrashlyticsController.AnonymousClass5.IsEnabledMessage()
            int r7 = com.google.firebase.crashlytics.internal.common.CrashlyticsController.AnonymousClass5.IsEnabledMessage()
            int r8 = com.google.firebase.crashlytics.internal.common.CrashlyticsController.AnonymousClass5.IsEnabledMessage()
            int r12 = com.google.firebase.crashlytics.internal.common.CrashlyticsController.AnonymousClass5.IsEnabledMessage()
            r17 = -178984740(0xfffffffff554e8dc, float:-2.69895E32)
            r19 = 178984742(0xaab1726, float:1.6475408E-32)
            r11 = r17
            r13 = r19
            br.com.xpinc.mobile.soma.base.ExtentionsKt.ColorUtils(r7, r8, r9, r10, r11, r12, r13)
            java.lang.String r7 = r21.getTitle()
            java.lang.CharSequence r7 = (java.lang.CharSequence) r7
            r1.setText(r7)
            r1 = 6
            com.xpinc.soma.utils.AccessibilityExtensionsKt.IsEnabledMessageCompanion(r3, r5, r6, r4, r1)
            androidx.recyclerview.widget.RecyclerView r1 = r2.ColorUtils
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            r2 = r1
            android.view.View r2 = (android.view.View) r2
            java.lang.Object[] r3 = new java.lang.Object[r5]
            r3[r6] = r2
            int r15 = com.google.firebase.crashlytics.internal.common.CrashlyticsController.AnonymousClass5.IsEnabledMessage()
            int r13 = com.google.firebase.crashlytics.internal.common.CrashlyticsController.AnonymousClass5.IsEnabledMessage()
            int r14 = com.google.firebase.crashlytics.internal.common.CrashlyticsController.AnonymousClass5.IsEnabledMessage()
            int r18 = com.google.firebase.crashlytics.internal.common.CrashlyticsController.AnonymousClass5.IsEnabledMessage()
            r16 = r3
            br.com.xpinc.mobile.soma.base.ExtentionsKt.ColorUtils(r13, r14, r15, r16, r17, r18, r19)
            br.com.xpinc.credit.rotativeloan.presentation.home.adapter.RotativeLoanHomeOptionsAdapter r2 = r20.FlutterError()
            androidx.recyclerview.widget.RecyclerView$Adapter r2 = (androidx.recyclerview.widget.RecyclerView.Adapter) r2
            r1.setAdapter(r2)
            br.com.xpinc.credit.rotativeloan.presentation.home.adapter.RotativeLoanHomeOptionsAdapter r1 = r20.FlutterError()
            java.util.List r2 = r21.getList()
            androidx.recyclerview.widget.AsyncListDiffer<T> r1 = r1.ColorUtils
            r1.IsEnabledMessage(r2)
            return
        La3:
            com.xpinc.soma.typography.SomaTextView r1 = r2.ToggleMessage
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r5)
            android.view.View r1 = (android.view.View) r1
            br.com.xpinc.mobile.soma.ExtentionsKt.IsEnabledMessage(r1)
            androidx.recyclerview.widget.RecyclerView r1 = r2.ColorUtils
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r5)
            android.view.View r1 = (android.view.View) r1
            br.com.xpinc.mobile.soma.ExtentionsKt.IsEnabledMessage(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.credit.rotativeloan.presentation.home.RotativeLoanHomeActivity.IsEnabledMessageCompanion(br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanHomeModel$Options):void");
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    private final void IsEnabledMessage(List<RotativeLoanHomeModel.MenuItem> p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 7;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        int i4 = i2 % 2;
        ActivityRotativeLoanHomeBinding activityRotativeLoanHomeBinding = this.IsEnabledMessage;
        if (activityRotativeLoanHomeBinding == null) {
            int i5 = i3 + 55;
            WakelockPlusApi = i5 % 128;
            activityRotativeLoanHomeBinding = null;
            if (i5 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i6 = 19 / 0;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("");
            }
        }
        RecyclerView recyclerView = activityRotativeLoanHomeBinding.IsEnabledMessage;
        Intrinsics.checkNotNull(recyclerView);
        ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{recyclerView}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
        recyclerView.setAdapter(ColorUtilsCompanion());
        ColorUtilsCompanion().ColorUtils.IsEnabledMessage((List<T>) p0);
    }

    private final void ColorUtils(NetworkErrorType p0) {
        int i = 2 % 2;
        ActivityRotativeLoanHomeBinding activityRotativeLoanHomeBinding = this.IsEnabledMessage;
        if (activityRotativeLoanHomeBinding == null) {
            int i2 = ToggleMessage + 45;
            WakelockPlusApi = i2 % 128;
            Object obj = null;
            if (i2 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                obj.hashCode();
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityRotativeLoanHomeBinding = null;
        }
        SomaProgressView somaProgressView = activityRotativeLoanHomeBinding.IsEnabledMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(somaProgressView, "");
        br.com.xpinc.mobile.soma.ExtentionsKt.IsEnabledMessage(somaProgressView);
        CreditNetworkCommonErrorViewBinding creditNetworkCommonErrorViewBinding = activityRotativeLoanHomeBinding.ColorUtilsCompanion;
        ConstraintLayout constraintLayoutColorUtilsCompanion = creditNetworkCommonErrorViewBinding.ColorUtilsCompanion();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutColorUtilsCompanion, "");
        ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{constraintLayoutColorUtilsCompanion}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
        Intrinsics.checkNotNull(creditNetworkCommonErrorViewBinding);
        ErrorViewExtKt.ColorUtilsCompanion(creditNetworkCommonErrorViewBinding, p0, new RotativeLoanHomeActivity$handleError$1$1$1(IsEnabledMessageCompanion()));
        int i3 = ToggleMessage + 9;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
    }

    private final void ColorUtilsCompanion(RotativeLoanHomeInfoVO p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 103;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        RotativeLoanHomeInfoActivity.Companion companion_ = RotativeLoanHomeInfoActivity.INSTANCE;
        startActivity(RotativeLoanHomeInfoActivity.Companion.ColorUtilsCompanion(this, p0));
        int i4 = WakelockPlusApi + 119;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        RotativeLoanHomeActivity rotativeLoanHomeActivity = (RotativeLoanHomeActivity) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 31;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        DeeplinkExtensionsKt.IsEnabledMessage(DeeplinkExtensionsKt.ColorUtils(DeeplinkExtensionsKt.IsEnabledMessageCompanion(str)), rotativeLoanHomeActivity);
        if (i3 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.linkhandler.base.BaseMvvmActivityWithLinkHandler, br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        int i;
        int i2 = 2 % 2;
        int i3 = WakelockPlusApi + 21;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            int i5 = 873 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1));
            int i6 = (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1)) + 35;
            byte[] bArr = $$a;
            Object[] objArr2 = new Object[1];
            a(bArr[34], bArr[15], bArr[18], objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) ((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) - 1), i5, i6, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 13, true, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 13, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.generic_error_no_device_credential).substring(0, 1).length() + 258, new char[]{'\b', 0, '\f', '\t', 65504, '\n', 2, 17, 16, 22, 65520, 65483, 16, '\f', 65483, 1, 6, '\f', 15, 1, 11, 65534}, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 20, false, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() - 11, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.in_progress).substring(2, 3).codePointAt(0) + 231, new char[]{65534, 65530, 5, '\r', 2, 6, 65534, 65534, 5, 65530, '\t', '\f', 65534, 65533, 65515}, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char doubleTapTimeout = (char) (ViewConfiguration.getDoubleTapTimeout() >> 16);
            int maximumFlingVelocity = (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 872;
            int i7 = 35 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1));
            byte[] bArr2 = $$a;
            Object[] objArr5 = new Object[1];
            a(bArr2[29], bArr2[23], bArr2[15], objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(doubleTapTimeout, maximumFlingVelocity, i7, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char c = (char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
                int iKeyCodeFromString = KeyEvent.keyCodeFromString("") + 872;
                int mode = 35 - View.MeasureSpec.getMode(0);
                byte[] bArr3 = $$a;
                byte b = bArr3[15];
                byte b2 = bArr3[7];
                byte b3 = bArr3[11];
                Object[] objArr6 = new Object[1];
                a(b, b2, b3, objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(c, iKeyCodeFromString, mode, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            Object[] objArr8 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i8 = ((int[]) objArr7[2])[0];
            int i9 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int i10 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getDisplayMetrics().densityDpi;
            int i11 = ~i10;
            int i12 = ((((-62944404) + (((-613859657) | i10) * (-676))) + (((~(405349431 | i11)) | 613859656) * 676)) + (((~(i10 | 1019209087)) | ((~(i11 | (-750241102))) | 136381445)) * 676)) - 1184742775;
            int i13 = (i12 << 13) ^ i12;
            int i14 = i13 ^ (i13 >>> 17);
            ((int[]) objArr8[0])[0] = i14 ^ (i14 << 5);
            objArr = objArr8;
            i = 2;
        } else {
            Object[] objArr9 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_bottom_sheet_collapse_description).substring(4, 5).length() + 15, true, TextUtils.indexOf("", "") + 14, 258 - ExpandableListView.getPackedPositionType(0L), new char[]{18, 17, 23, 65521, 65484, 5, '\f', 65535, '\n', 65484, 65535, 20, 65535, '\b', 11, 3}, objArr9);
            Class<?> cls2 = Class.forName((String) objArr9[0]);
            Object[] objArr10 = new Object[1];
            b(16 - TextUtils.indexOf("", ""), true, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 23, (ViewConfiguration.getDoubleTapTimeout() >> 16) + 262, new char[]{2, '\r', 65531, 65506, 19, 14, 3, 14, '\b', 65535, 65534, 3, 65535, 65534, '\t', 65501}, objArr10);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr10[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr11 = {436813122};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) ((-1) - TextUtils.lastIndexOf("", '0', 0, 0)), (ViewConfiguration.getWindowTouchSlop() >> 8) + 1188, TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 34, 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr12 = {Integer.valueOf(iIntValue), 0, -1184742775, ((Constructor) objColorUtils4).newInstance(objArr11), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char cResolveOpacity = (char) Drawable.resolveOpacity(0, 0);
                    int threadPriority = 872 - ((Process.getThreadPriority(0) + 20) >> 6);
                    int i15 = (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 36;
                    byte[] bArr4 = $$a;
                    Object[] objArr13 = new Object[1];
                    a(bArr4[15], bArr4[7], bArr4[11], objArr13);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(cResolveOpacity, threadPriority, i15, -905420359, false, (String) objArr13[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), 1090 - ExpandableListView.getPackedPositionType(0L), (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 51), Boolean.TYPE});
                }
                objArr = (Object[]) ((Method) objColorUtils5).invoke(null, objArr12);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char maxKeyCode = (char) (KeyEvent.getMaxKeyCode() >> 16);
                    int capsMode = 872 - TextUtils.getCapsMode("", 0, 0);
                    int iResolveSizeAndState = View.resolveSizeAndState(0, 0, 0) + 35;
                    byte[] bArr5 = $$a;
                    Object[] objArr14 = new Object[1];
                    a(bArr5[15], bArr5[7], bArr5[11], objArr14);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(maxKeyCode, capsMode, iResolveSizeAndState, 1224434860, false, (String) objArr14[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr);
                try {
                    Object[] objArr15 = new Object[1];
                    b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_date_picker_headline).substring(6, 7).length() + 21, true, 22 - (ViewConfiguration.getTouchSlop() >> 8), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(7) + 145, new char[]{'\b', 0, '\f', '\t', 65504, '\n', 2, 17, 16, 22, 65520, 65483, 16, '\f', 65483, 1, 6, '\f', 15, 1, 11, 65534}, objArr15);
                    Class<?> cls3 = Class.forName((String) objArr15[0]);
                    Object[] objArr16 = new Object[1];
                    b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() - 3, false, (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1)) + 7, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 245, new char[]{65534, 65530, 5, '\r', 2, 6, 65534, 65534, 5, 65530, '\t', '\f', 65534, 65533, 65515}, objArr16);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr16[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char cLastIndexOf = (char) ((-1) - TextUtils.lastIndexOf("", '0', 0));
                        int trimmedLength = TextUtils.getTrimmedLength("") + 872;
                        int iKeyCodeFromString2 = 35 - KeyEvent.keyCodeFromString("");
                        byte[] bArr6 = $$a;
                        Object[] objArr17 = new Object[1];
                        a(bArr6[29], bArr6[23], bArr6[15], objArr17);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(cLastIndexOf, trimmedLength, iKeyCodeFromString2, -1719256914, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char c2 = (char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
                        int tapTimeout = (ViewConfiguration.getTapTimeout() >> 16) + 872;
                        int i16 = 36 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1));
                        byte[] bArr7 = $$a;
                        Object[] objArr18 = new Object[1];
                        a(bArr7[34], bArr7[15], bArr7[18], objArr18);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(c2, tapTimeout, i16, 573025130, false, (String) objArr18[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
                    int i17 = ToggleMessage + 51;
                    WakelockPlusApi = i17 % 128;
                    i = 2;
                    int i18 = i17 % 2;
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
        int i19 = ((int[]) objArr[3])[0];
        int i20 = ((int[]) objArr[i])[0];
        if (i20 != i19) {
            ArrayList arrayList = new ArrayList();
            String[] strArr2 = (String[]) objArr[1];
            if (strArr2 != null) {
                for (String str : strArr2) {
                    arrayList.add(str);
                }
            }
            throw new RuntimeException(String.valueOf(i20));
        }
        int i21 = ToggleMessage + 69;
        WakelockPlusApi = i21 % 128;
        int i22 = i21 % i;
        Object[] objArr19 = new Object[4];
        objArr19[0] = new int[1];
        objArr19[i] = new int[]{i};
        objArr19[3] = new int[]{i};
        int i23 = ((int[]) objArr[0])[0];
        int i24 = ((int[]) objArr[i])[0];
        int i25 = ((int[]) objArr[3])[0];
        objArr19[1] = (String[]) objArr[1];
        int iIdentityHashCode = System.identityHashCode(this);
        int i26 = ~((-134349322) | iIdentityHashCode);
        int i27 = ~iIdentityHashCode;
        int i28 = i23 + 404849593 + ((i26 | (~((-882148723) | i27))) * 497) + (((~(iIdentityHashCode | (-882148723))) | (~((-139092490) | i27)) | 4743168) * 497);
        int i29 = (i28 << 13) ^ i28;
        int i30 = i29 ^ (i29 >>> 17);
        ((int[]) objArr19[0])[0] = i30 ^ (i30 << 5);
    }

    private static /* synthetic */ Object WakelockPlusApiCompanion(Object[] objArr) {
        RotativeLoanHomeActivity rotativeLoanHomeActivity = (RotativeLoanHomeActivity) objArr[0];
        View view = (View) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 81;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(rotativeLoanHomeActivity, view);
        int i4 = ToggleMessage + 47;
        WakelockPlusApi = i4 % 128;
        Object obj = null;
        if (i4 % 2 == 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        RotativeLoanHomeActivity rotativeLoanHomeActivity = (RotativeLoanHomeActivity) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessage + 27;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion(rotativeLoanHomeActivity);
            throw null;
        }
        RotativeLoanHomeOptionsAdapter rotativeLoanHomeOptionsAdapterIsEnabledMessageCompanion = IsEnabledMessageCompanion(rotativeLoanHomeActivity);
        int i3 = WakelockPlusApi + 85;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        return rotativeLoanHomeOptionsAdapterIsEnabledMessageCompanion;
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        RotativeLoanHomeActivity rotativeLoanHomeActivity = (RotativeLoanHomeActivity) objArr[0];
        String str = (String) objArr[1];
        View view = (View) objArr[2];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 75;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        IsEnabledMessage(rotativeLoanHomeActivity, str, view);
        if (i3 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    static void ColorUtils() {
        ToggleMessageCompanion = -1358414356;
    }

    @Override // br.com.xpinc.mobile.commons.linkhandler.base.BaseMvvmActivityWithLinkHandler, br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 39;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        super.onPause();
        if (i3 == 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = WakelockPlusApi + 25;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.linkhandler.base.BaseMvvmActivityWithLinkHandler, br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 29;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        int i4 = ToggleMessage + 101;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.mobile.commons.linkhandler.base.BaseMvvmActivityWithLinkHandler, br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle p0) {
        IsEnabledMessageCompanion(IdentityConstants.EventDataKeys.IsEnabledMessage(), new Object[]{this, p0}, -1845130903, d.g.ColorUtils(), IdentityConstants.EventDataKeys.IsEnabledMessage(), 1845130906, d.g.ColorUtils());
    }

    private static final void FlutterError(RotativeLoanHomeActivity rotativeLoanHomeActivity) {
        IsEnabledMessageCompanion(d.g.ColorUtils(), new Object[]{rotativeLoanHomeActivity}, 1712145649, d.g.ColorUtils(), d.g.ColorUtils(), -1712145649, d.g.ColorUtils());
    }

    private final void FlutterError(RotativeLoanHomeModel.Resume p0) {
        IsEnabledMessageCompanion(IdentityConstants.EventDataKeys.IsEnabledMessage(), new Object[]{this, p0}, -498644666, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.st_desc_story_index).substring(0, 11).length() - 38736532, IdentityConstants.EventDataKeys.IsEnabledMessage(), 498644670, d.g.ColorUtils());
    }

    private static final Unit ColorUtilsCompanion(RotativeLoanHomeActivity rotativeLoanHomeActivity, String str, String str2) {
        Object[] objArr = {rotativeLoanHomeActivity, str, str2};
        return (Unit) IsEnabledMessageCompanion(d.g.ColorUtils(), objArr, 1930097163, d.g.ColorUtils(), d.g.ColorUtils(), -1930097155, d.g.ColorUtils());
    }

    private final void IsEnabledMessageCompanion(String p0) {
        IsEnabledMessageCompanion(d.g.ColorUtils(), new Object[]{this, p0}, 615966951, d.g.ColorUtils(), IdentityConstants.EventDataKeys.IsEnabledMessage(), -615966950, d.g.ColorUtils());
    }

    private static /* synthetic */ void FlutterError(RotativeLoanHomeActivity rotativeLoanHomeActivity, RotativeLoanHomeModel.Resume resume, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 93;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            IsEnabledMessage(rotativeLoanHomeActivity, resume);
            Callback.onClick_exit();
            int i4 = ToggleMessage + 97;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    /* JADX WARN: Finally extract failed */
    private static /* synthetic */ void ColorUtilsCompanion(RotativeLoanHomeActivity rotativeLoanHomeActivity, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 51;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                IsEnabledMessageCompanion(d.g.ColorUtils(), new Object[]{rotativeLoanHomeActivity}, 1712145649, d.g.ColorUtils(), d.g.ColorUtils(), -1712145649, d.g.ColorUtils());
                Callback.onClick_exit();
                throw null;
            }
            IsEnabledMessageCompanion(d.g.ColorUtils(), new Object[]{rotativeLoanHomeActivity}, 1712145649, d.g.ColorUtils(), d.g.ColorUtils(), -1712145649, d.g.ColorUtils());
            Callback.onClick_exit();
            int i4 = ToggleMessage + 105;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ void ColorUtilsCompanion(RotativeLoanHomeActivity rotativeLoanHomeActivity, RotativeLoanHomeModel.Resume resume, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 107;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            ColorUtils(rotativeLoanHomeActivity, resume);
            Callback.onClick_exit();
            int i4 = WakelockPlusApi + 75;
            ToggleMessage = i4 % 128;
            if (i4 % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ void IsEnabledMessage(RotativeLoanHomeActivity rotativeLoanHomeActivity, String str, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 123;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            FlutterError(rotativeLoanHomeActivity, str);
            Callback.onClick_exit();
            int i4 = ToggleMessage + 39;
            WakelockPlusApi = i4 % 128;
            if (i4 % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private final void IsEnabledMessage() {
        IsEnabledMessageCompanion(IdentityConstants.EventDataKeys.IsEnabledMessage(), new Object[]{this}, 89688111, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.abc_menu_alt_shortcut_label).substring(0, 4).codePointAt(2) - 488680026, IdentityConstants.EventDataKeys.IsEnabledMessage(), -89688109, d.g.ColorUtils());
    }

    public static /* synthetic */ Unit ColorUtils(RotativeLoanHomeActivity rotativeLoanHomeActivity, RotativeLoanHomeModel.MenuItemAction menuItemAction, String str, String str2) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 27;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion(rotativeLoanHomeActivity, menuItemAction, str, str2);
        }
        IsEnabledMessageCompanion(rotativeLoanHomeActivity, menuItemAction, str, str2);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ColorUtils(RotativeLoanHomeActivity rotativeLoanHomeActivity, RotativeLoanHomeViewAction rotativeLoanHomeViewAction) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 53;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(rotativeLoanHomeActivity, rotativeLoanHomeViewAction);
        int i4 = WakelockPlusApi + 11;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return unitFlutterError;
    }

    public static /* synthetic */ void ColorUtils(RotativeLoanHomeActivity rotativeLoanHomeActivity, RotativeLoanHomeModel.Resume resume, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 29;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(rotativeLoanHomeActivity, resume, view);
        int i4 = WakelockPlusApi + 49;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(RotativeLoanHomeActivity rotativeLoanHomeActivity, String str, String str2) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 99;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) IsEnabledMessageCompanion(d.g.ColorUtils(), new Object[]{rotativeLoanHomeActivity, str, str2}, 1930097163, d.g.ColorUtils(), d.g.ColorUtils(), -1930097155, d.g.ColorUtils());
        int i4 = WakelockPlusApi + 123;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ RotativeLoanHomeMenuAdapter ColorUtilsCompanion(RotativeLoanHomeActivity rotativeLoanHomeActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 121;
        ToggleMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            IsEnabledMessage(rotativeLoanHomeActivity);
            obj.hashCode();
            throw null;
        }
        RotativeLoanHomeMenuAdapter rotativeLoanHomeMenuAdapterIsEnabledMessage = IsEnabledMessage(rotativeLoanHomeActivity);
        int i3 = ToggleMessage + 15;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 == 0) {
            return rotativeLoanHomeMenuAdapterIsEnabledMessage;
        }
        throw null;
    }

    public static /* synthetic */ RotativeLoanHomeOptionsAdapter ColorUtils(RotativeLoanHomeActivity rotativeLoanHomeActivity) {
        Object[] objArr = {rotativeLoanHomeActivity};
        return (RotativeLoanHomeOptionsAdapter) IsEnabledMessageCompanion(d.g.ColorUtils(), objArr, -1677411972, d.g.ColorUtils(), d.g.ColorUtils(), 1677411978, d.g.ColorUtils());
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(RotativeLoanHomeActivity rotativeLoanHomeActivity, RotativeLoanHomeModel.Resume resume, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 27;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(rotativeLoanHomeActivity, resume, view);
        int i4 = WakelockPlusApi + 57;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ Unit FlutterError(RotativeLoanHomeActivity rotativeLoanHomeActivity, RotativeLoanHomeViewState rotativeLoanHomeViewState) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 109;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(rotativeLoanHomeActivity, rotativeLoanHomeViewState);
        int i4 = ToggleMessage + 31;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessage;
    }
}
