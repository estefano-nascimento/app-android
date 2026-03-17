package br.com.xpinc.finance.transference.lobby.presentation;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Bundle;
import android.os.Process;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.appcompat.app.ActionBar;
import androidx.databinding.DataBindingUtil;
import br.com.xpinc.finance.extensions.FinanceDeepLinkExtKt;
import br.com.xpinc.finance.transference.commons.model.NavigateUsing;
import br.com.xpinc.finance.transference.lobby.R;
import br.com.xpinc.finance.transference.lobby.databinding.ActivityBankTransferLobbyBinding;
import br.com.xpinc.financecomponenents.comingsoon.ComingSoonActivity;
import br.com.xpinc.mobile.commons.base.BaseMvvmActivity;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.ViewModelDelegate;
import br.com.xpinc.mobile.commons.flutter.crossing.FlutterCrossingManager;
import br.com.xpinc.pix.withdraw.places.di.PixWithdrawPlacesModuleBuilder;
import com.dynatrace.android.callback.Callback;
import com.google.common.base.Ascii;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.qualtrics.digital.AbstractC0374c;
import com.xpinc.soma.toolbar.SomaToolbar;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import o.ICustomTabsCallback;
import o.ICustomTabsService;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eR\u001d\u0010\u0013\u001a\u00020\u000f8C@BX\u0082\u008c\u0002¢\u0006\f\n\u0004\b\u000b\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\r\u001a\u00020\u00148\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u0011\u0010\u0015R\"\u0010\u0017\u001a\u00020\u00168\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c"}, d2 = {"Lbr/com/xpinc/finance/transference/lobby/presentation/BankTransferLobbyActivity;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmActivity;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "finish", "FlutterError", "ColorUtilsCompanion", "", "IsEnabledMessage", "(Ljava/lang/String;)V", "Lbr/com/xpinc/finance/transference/lobby/presentation/BankTransferLobbyViewModel;", "Lbr/com/xpinc/mobile/commons/base/ViewModelDelegate;", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/finance/transference/lobby/presentation/BankTransferLobbyViewModel;", "ColorUtils", "Lbr/com/xpinc/finance/transference/lobby/databinding/ActivityBankTransferLobbyBinding;", "Lbr/com/xpinc/finance/transference/lobby/databinding/ActivityBankTransferLobbyBinding;", "Lbr/com/xpinc/mobile/commons/flutter/crossing/FlutterCrossingManager;", "flutterCrossingManager", "Lbr/com/xpinc/mobile/commons/flutter/crossing/FlutterCrossingManager;", "getFlutterCrossingManager", "()Lbr/com/xpinc/mobile/commons/flutter/crossing/FlutterCrossingManager;", "setFlutterCrossingManager", "(Lbr/com/xpinc/mobile/commons/flutter/crossing/FlutterCrossingManager;)V", "Companion_"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BankTransferLobbyActivity extends BaseMvvmActivity {

    /* JADX INFO: renamed from: Companion_, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    static final /* synthetic */ KProperty<Object>[] FlutterError;
    private static int[] IsEnabledMessage;
    private static int ToggleMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final ViewModelDelegate ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private ActivityBankTransferLobbyBinding IsEnabledMessage;

    @Inject
    public FlutterCrossingManager flutterCrossingManager;
    private static final byte[] $$c = {63, 82, Ascii.DC2, 66};
    private static final int $$d = 109;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {19, -119, -37, -89, -42, 46, -41, Ascii.CR, -1, -10, 7, 1, Ascii.ETB, -24, -14, 0, Ascii.DC2, -6, 2, 34, -44, 2, -3, Ascii.SI, -13, 5, -6, 1, -44, 3, -3, -3, Ascii.GS, -31, Ascii.VT, -3, -7, -38, -9, 1, 0, Ascii.SI, -13, 45, -45, 0, 3, -3};
    private static final int $$b = 241;
    private static int WakelockPlusApiCompanion = 1;
    private static int ColorUtils = 0;
    private static int WakelockPlusApi = 1;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(short r6, byte r7, int r8) {
        /*
            int r6 = r6 * 4
            int r6 = 4 - r6
            byte[] r0 = br.com.xpinc.finance.transference.lobby.presentation.BankTransferLobbyActivity.$$c
            int r8 = r8 * 3
            int r1 = 1 - r8
            int r7 = r7 * 8
            int r7 = r7 + 103
            byte[] r1 = new byte[r1]
            r2 = 0
            int r8 = 0 - r8
            if (r0 != 0) goto L19
            r3 = r7
            r4 = r2
            r7 = r6
            goto L2e
        L19:
            r3 = r2
        L1a:
            byte r4 = (byte) r7
            r1[r3] = r4
            if (r3 != r8) goto L25
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L25:
            r4 = r0[r6]
            int r3 = r3 + 1
            r5 = r7
            r7 = r6
            r6 = r4
            r4 = r3
            r3 = r5
        L2e:
            int r6 = r6 + r3
            int r7 = r7 + 1
            r3 = r4
            r5 = r7
            r7 = r6
            r6 = r5
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.transference.lobby.presentation.BankTransferLobbyActivity.$$e(short, byte, int):java.lang.String");
    }

    public static /* synthetic */ Object FlutterError(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
        int i7 = ~i;
        int i8 = ~i5;
        int i9 = (~(i7 | i8)) | i3;
        int i10 = i8 | i3;
        int i11 = (~((~i3) | i)) | (~i10);
        int i12 = (~(i5 | i7 | i3)) | (~(i10 | i));
        int i13 = i3 + i + i4 + (528639218 * i2) + ((-532493036) * i6);
        int i14 = i13 * i13;
        int i15 = ((i3 * 873666089) - 1460666368) + (873666089 * i) + ((-875965520) * i9) + (437982760 * i11) + ((-437982760) * i12) + (435683328 * i4) + (1819279360 * i2) + ((-1621098496) * i6) + (586088448 * i14);
        int i16 = (i3 * (-1573143961)) + 2078511484 + (i * (-1573143961)) + (i9 * 1872) + (i11 * (-936)) + (i12 * 936) + (i4 * (-1573143025)) + (i2 * 123045422) + (i6 * (-1548035028)) + (i14 * 1845559296);
        int i17 = i15 + (i16 * i16 * 1848705024);
        return i17 != 1 ? i17 != 2 ? ColorUtilsCompanion(objArr) : IsEnabledMessage(objArr) : IsEnabledMessageCompanion(objArr);
    }

    private static void a(int i, int i2, int i3, Object[] objArr) {
        int i4 = (i2 * 3) + 67;
        int i5 = i + 4;
        byte[] bArr = $$a;
        byte[] bArr2 = new byte[25 - i3];
        int i6 = 24 - i3;
        int i7 = -1;
        if (bArr == null) {
            i7 = -1;
            i4 = (-i5) + i6;
            i5 = i5;
        }
        while (true) {
            int i8 = i7 + 1;
            int i9 = i5 + 1;
            bArr2[i8] = (byte) i4;
            if (i8 == i6) {
                objArr[0] = new String(bArr2, 0);
                return;
            }
            i7 = i8;
            i4 = (-bArr[i9]) + i4;
            i5 = i9;
        }
    }

    /* JADX INFO: renamed from: br.com.xpinc.finance.transference.lobby.presentation.BankTransferLobbyActivity$Companion_, reason: from kotlin metadata */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/transference/lobby/presentation/BankTransferLobbyActivity$Companion_;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public BankTransferLobbyActivity() {
        final BankTransferLobbyActivity bankTransferLobbyActivity = this;
        this.ColorUtils = new ViewModelDelegate(Reflection.getOrCreateKotlinClass(BankTransferLobbyViewModel.class), bankTransferLobbyActivity, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.finance.transference.lobby.presentation.BankTransferLobbyActivity$special$$inlined$appViewModel$1
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            private DaggerViewModelFactory ColorUtilsCompanion() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 67;
                IsEnabledMessageCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    bankTransferLobbyActivity.getVmFactory();
                    throw null;
                }
                DaggerViewModelFactory vmFactory = bankTransferLobbyActivity.getVmFactory();
                int i3 = IsEnabledMessageCompanion + 113;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                return vmFactory;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 59;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory daggerViewModelFactoryColorUtilsCompanion = ColorUtilsCompanion();
                int i4 = IsEnabledMessage + 95;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    return daggerViewModelFactoryColorUtilsCompanion;
                }
                throw null;
            }
        });
    }

    static {
        ToggleMessage = 0;
        IsEnabledMessage();
        FlutterError = new KProperty[]{Reflection.mutableProperty1(new MutablePropertyReference1Impl(BankTransferLobbyActivity.class, "viewModel", "getViewModel()Lbr/com/xpinc/finance/transference/lobby/presentation/BankTransferLobbyViewModel;", 0))};
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = WakelockPlusApiCompanion + 25;
        ToggleMessage = i % 128;
        if (i % 2 == 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }

    private final BankTransferLobbyViewModel IsEnabledMessageCompanion() {
        ViewModelDelegate viewModelDelegate;
        BankTransferLobbyActivity bankTransferLobbyActivity;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 11;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            viewModelDelegate = this.ColorUtils;
            bankTransferLobbyActivity = this;
            kProperty = FlutterError[1];
        } else {
            viewModelDelegate = this.ColorUtils;
            bankTransferLobbyActivity = this;
            kProperty = FlutterError[0];
        }
        return (BankTransferLobbyViewModel) viewModelDelegate.FlutterError(bankTransferLobbyActivity, kProperty);
    }

    public final FlutterCrossingManager getFlutterCrossingManager() {
        int i = 2 % 2;
        FlutterCrossingManager flutterCrossingManager = this.flutterCrossingManager;
        Object obj = null;
        if (flutterCrossingManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i2 = WakelockPlusApi + 39;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return null;
        }
        int i4 = ColorUtils + 107;
        int i5 = i4 % 128;
        WakelockPlusApi = i5;
        int i6 = i4 % 2;
        int i7 = i5 + 115;
        ColorUtils = i7 % 128;
        if (i7 % 2 == 0) {
            return flutterCrossingManager;
        }
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        BankTransferLobbyActivity bankTransferLobbyActivity = (BankTransferLobbyActivity) objArr[0];
        Bundle bundle = (Bundle) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 53;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate(bundle);
        ActivityBankTransferLobbyBinding activityBankTransferLobbyBinding = (ActivityBankTransferLobbyBinding) DataBindingUtil.setContentView(bankTransferLobbyActivity, R.layout.FlutterError);
        activityBankTransferLobbyBinding.setLifecycleOwner(bankTransferLobbyActivity);
        activityBankTransferLobbyBinding.FlutterError(bankTransferLobbyActivity.IsEnabledMessageCompanion());
        bankTransferLobbyActivity.IsEnabledMessage = activityBankTransferLobbyBinding;
        FlutterError(25169075, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.exo_download_completed).substring(0, 11).length() - 941281233, new Object[]{bankTransferLobbyActivity}, -25169073, PixWithdrawPlacesModuleBuilder.Companion.FlutterError(), AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage());
        bankTransferLobbyActivity.FlutterError();
        int i4 = ColorUtils + 39;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        BankTransferLobbyActivity bankTransferLobbyActivity = (BankTransferLobbyActivity) objArr[0];
        int i = 2 % 2;
        int i2 = ColorUtils + 125;
        WakelockPlusApi = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            super.finish();
            bankTransferLobbyActivity.overridePendingTransition(R.anim.IsEnabledMessage, R.anim.IsEnabledMessageCompanion);
            return null;
        }
        super.finish();
        bankTransferLobbyActivity.overridePendingTransition(R.anim.IsEnabledMessage, R.anim.IsEnabledMessageCompanion);
        obj.hashCode();
        throw null;
    }

    private final void FlutterError() {
        int i = 2 % 2;
        IsEnabledMessageCompanion().WakelockPlusApiCompanion().observe(this, new BankTransferLobbyActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.finance.transference.lobby.presentation.BankTransferLobbyActivity$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 95;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                BankTransferLobbyActivity bankTransferLobbyActivity = this.IsEnabledMessageCompanion;
                NavigateUsing navigateUsing = (NavigateUsing) obj;
                if (i4 == 0) {
                    return BankTransferLobbyActivity.IsEnabledMessageCompanion(bankTransferLobbyActivity, navigateUsing);
                }
                BankTransferLobbyActivity.IsEnabledMessageCompanion(bankTransferLobbyActivity, navigateUsing);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }));
        int i2 = ColorUtils + 31;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit ColorUtils(BankTransferLobbyActivity bankTransferLobbyActivity, NavigateUsing navigateUsing) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(bankTransferLobbyActivity, "");
        Intrinsics.checkNotNullParameter(navigateUsing, "");
        if (navigateUsing instanceof NavigateUsing.DeepLink) {
            FinanceDeepLinkExtKt.FlutterError(bankTransferLobbyActivity, ((NavigateUsing.DeepLink) navigateUsing).getValue());
        } else if (navigateUsing instanceof NavigateUsing.Intent) {
            int i2 = WakelockPlusApi + 115;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            ComingSoonActivity.Companion companion = ComingSoonActivity.INSTANCE;
            bankTransferLobbyActivity.startActivity(ComingSoonActivity.Companion.ColorUtils(bankTransferLobbyActivity, null, Integer.valueOf(R.string.IsEnabledMessageCompanion), 2));
            bankTransferLobbyActivity.finishAffinity();
        } else {
            if (!(navigateUsing instanceof NavigateUsing.FlutterIntent)) {
                throw new NoWhenBranchMatchedException();
            }
            bankTransferLobbyActivity.IsEnabledMessage(((NavigateUsing.FlutterIntent) navigateUsing).getValue());
            int i4 = ColorUtils + 27;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
        }
        return Unit.INSTANCE;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        final BankTransferLobbyActivity bankTransferLobbyActivity = (BankTransferLobbyActivity) objArr[0];
        int i = 2 % 2;
        ActivityBankTransferLobbyBinding activityBankTransferLobbyBinding = bankTransferLobbyActivity.IsEnabledMessage;
        if (activityBankTransferLobbyBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i2 = ColorUtils + 5;
            WakelockPlusApi = i2 % 128;
            int i3 = i2 % 2;
            activityBankTransferLobbyBinding = null;
        }
        SomaToolbar somaToolbar = activityBankTransferLobbyBinding.ColorUtils;
        bankTransferLobbyActivity.setSupportActionBar(somaToolbar);
        ActionBar supportActionBar = bankTransferLobbyActivity.getSupportActionBar();
        if (supportActionBar != null) {
            int i4 = WakelockPlusApi + 101;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                supportActionBar.IsEnabledMessage(somaToolbar.getResources().getString(R.string.FlutterError));
                int i5 = 60 / 0;
            } else {
                supportActionBar.IsEnabledMessage(somaToolbar.getResources().getString(R.string.FlutterError));
            }
        }
        SomaToolbar.setBackEnabled$default(somaToolbar, bankTransferLobbyActivity, true, null, 4, null);
        somaToolbar.setNavigationIcon(R.drawable.IsEnabledMessageCompanion);
        somaToolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.finance.transference.lobby.presentation.BankTransferLobbyActivity$$ExternalSyntheticLambda1
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i6 = 2 % 2;
                int i7 = IsEnabledMessage + 101;
                FlutterError = i7 % 128;
                Object obj = null;
                if (i7 % 2 != 0) {
                    BankTransferLobbyActivity.ColorUtilsCompanion(this.IsEnabledMessageCompanion, view);
                    obj.hashCode();
                    throw null;
                }
                BankTransferLobbyActivity.ColorUtilsCompanion(this.IsEnabledMessageCompanion, view);
                int i8 = IsEnabledMessage + 49;
                FlutterError = i8 % 128;
                if (i8 % 2 == 0) {
                    return;
                }
                obj.hashCode();
                throw null;
            }
        });
        return null;
    }

    private static final void IsEnabledMessage(BankTransferLobbyActivity bankTransferLobbyActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 9;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(bankTransferLobbyActivity, "");
            bankTransferLobbyActivity.onBackPressed();
        } else {
            Intrinsics.checkNotNullParameter(bankTransferLobbyActivity, "");
            bankTransferLobbyActivity.onBackPressed();
            int i3 = 46 / 0;
        }
    }

    private final void IsEnabledMessage(String p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 51;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        FlutterCrossingManager.DefaultImpls.crossToFlutter$default(getFlutterCrossingManager(), this, p0, false, 4, null);
        int i4 = WakelockPlusApi + 23;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 73 / 0;
        }
    }

    private static void b(int i, int[] iArr, Object[] objArr) throws Throwable {
        int length;
        int[] iArr2;
        int i2;
        int i3;
        int i4 = 2;
        int i5 = 2 % 2;
        ICustomTabsCallback iCustomTabsCallback = new ICustomTabsCallback();
        char[] cArr = new char[4];
        char[] cArr2 = new char[iArr.length * 2];
        int[] iArr3 = IsEnabledMessage;
        int i6 = 503835884;
        int i7 = 1;
        int i8 = 0;
        if (iArr3 != null) {
            int i9 = $11 + 105;
            $10 = i9 % 128;
            int i10 = i9 % 2;
            int length2 = iArr3.length;
            int[] iArr4 = new int[length2];
            int i11 = 0;
            while (i11 < length2) {
                int i12 = $10 + 7;
                $11 = i12 % 128;
                int i13 = i12 % i4;
                try {
                    Object[] objArr2 = new Object[1];
                    objArr2[i8] = Integer.valueOf(iArr3[i11]);
                    Object objColorUtils = ICustomTabsService.ColorUtils(i6);
                    if (objColorUtils == null) {
                        byte b = (byte) i8;
                        byte b2 = b;
                        objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) TextUtils.indexOf("", "", i8), 2885 - Color.blue(i8), 41 - (ViewConfiguration.getScrollDefaultDelay() >> 16), -441159384, false, $$e(b, b2, b2), new Class[]{Integer.TYPE});
                    }
                    iArr4[i11] = ((Integer) ((Method) objColorUtils).invoke(null, objArr2)).intValue();
                    i11++;
                    i4 = 2;
                    i6 = 503835884;
                    i8 = 0;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }
            iArr3 = iArr4;
        }
        int length3 = iArr3.length;
        int[] iArr5 = new int[length3];
        int[] iArr6 = IsEnabledMessage;
        if (iArr6 != null) {
            int i14 = $10 + 27;
            $11 = i14 % 128;
            if (i14 % 2 == 0) {
                length = iArr6.length;
                iArr2 = new int[length];
                i2 = 1;
            } else {
                length = iArr6.length;
                iArr2 = new int[length];
                i2 = 0;
            }
            while (i2 < length) {
                int i15 = $11 + 125;
                $10 = i15 % 128;
                if (i15 % 2 != 0) {
                    try {
                        Object[] objArr3 = new Object[i7];
                        objArr3[0] = Integer.valueOf(iArr6[i2]);
                        Object objColorUtils2 = ICustomTabsService.ColorUtils(503835884);
                        if (objColorUtils2 == null) {
                            byte b3 = (byte) 0;
                            byte b4 = b3;
                            i3 = length;
                            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) ((Process.getThreadPriority(0) + 20) >> 6), 2885 - (ViewConfiguration.getEdgeSlop() >> 16), 41 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), -441159384, false, $$e(b3, b4, b4), new Class[]{Integer.TYPE});
                        } else {
                            i3 = length;
                        }
                        iArr2[i2] = ((Integer) ((Method) objColorUtils2).invoke(null, objArr3)).intValue();
                        i2 >>>= 1;
                    } catch (Throwable th2) {
                        Throwable cause2 = th2.getCause();
                        if (cause2 == null) {
                            throw th2;
                        }
                        throw cause2;
                    }
                } else {
                    i3 = length;
                    Object[] objArr4 = {Integer.valueOf(iArr6[i2])};
                    Object objColorUtils3 = ICustomTabsService.ColorUtils(503835884);
                    if (objColorUtils3 == null) {
                        byte b5 = (byte) 0;
                        byte b6 = b5;
                        objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) (Process.getGidForName("") + 1), (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 2884, 42 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), -441159384, false, $$e(b5, b6, b6), new Class[]{Integer.TYPE});
                    }
                    iArr2[i2] = ((Integer) ((Method) objColorUtils3).invoke(null, objArr4)).intValue();
                    i2++;
                }
                length = i3;
                i7 = 1;
            }
            iArr6 = iArr2;
        }
        char c = 0;
        System.arraycopy(iArr6, 0, iArr5, 0, length3);
        iCustomTabsCallback.ColorUtilsCompanion = 0;
        while (iCustomTabsCallback.ColorUtilsCompanion < iArr.length) {
            cArr[c] = (char) (iArr[iCustomTabsCallback.ColorUtilsCompanion] >> 16);
            cArr[1] = (char) iArr[iCustomTabsCallback.ColorUtilsCompanion];
            cArr[2] = (char) (iArr[iCustomTabsCallback.ColorUtilsCompanion + 1] >> 16);
            cArr[3] = (char) iArr[iCustomTabsCallback.ColorUtilsCompanion + 1];
            iCustomTabsCallback.FlutterError = (cArr[0] << 16) + cArr[1];
            iCustomTabsCallback.IsEnabledMessageCompanion = (cArr[2] << 16) + cArr[3];
            ICustomTabsCallback.IsEnabledMessageCompanion(iArr5);
            int i16 = 0;
            for (int i17 = 16; i16 < i17; i17 = 16) {
                iCustomTabsCallback.FlutterError ^= iArr5[i16];
                Object[] objArr5 = {iCustomTabsCallback, Integer.valueOf(ICustomTabsCallback.IsEnabledMessageCompanion(iCustomTabsCallback.FlutterError)), iCustomTabsCallback, iCustomTabsCallback};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(1963206936);
                if (objColorUtils4 == null) {
                    byte b7 = (byte) 0;
                    byte b8 = (byte) (b7 + 1);
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) ((-16777216) - Color.rgb(0, 0, 0)), (ViewConfiguration.getTapTimeout() >> 16) + 3547, 21 - (ViewConfiguration.getScrollDefaultDelay() >> 16), -1900563236, false, $$e(b7, b8, (byte) (b8 - 1)), new Class[]{Object.class, Integer.TYPE, Object.class, Object.class});
                }
                int iIntValue = ((Integer) ((Method) objColorUtils4).invoke(null, objArr5)).intValue();
                iCustomTabsCallback.FlutterError = iCustomTabsCallback.IsEnabledMessageCompanion;
                iCustomTabsCallback.IsEnabledMessageCompanion = iIntValue;
                i16++;
                int i18 = $11 + 3;
                $10 = i18 % 128;
                int i19 = i18 % 2;
            }
            int i20 = iCustomTabsCallback.FlutterError;
            iCustomTabsCallback.FlutterError = iCustomTabsCallback.IsEnabledMessageCompanion;
            iCustomTabsCallback.IsEnabledMessageCompanion = i20;
            iCustomTabsCallback.IsEnabledMessageCompanion ^= iArr5[16];
            iCustomTabsCallback.FlutterError ^= iArr5[17];
            int i21 = iCustomTabsCallback.FlutterError;
            int i22 = iCustomTabsCallback.IsEnabledMessageCompanion;
            cArr[0] = (char) (iCustomTabsCallback.FlutterError >>> 16);
            cArr[1] = (char) iCustomTabsCallback.FlutterError;
            cArr[2] = (char) (iCustomTabsCallback.IsEnabledMessageCompanion >>> 16);
            cArr[3] = (char) iCustomTabsCallback.IsEnabledMessageCompanion;
            ICustomTabsCallback.IsEnabledMessageCompanion(iArr5);
            cArr2[iCustomTabsCallback.ColorUtilsCompanion * 2] = cArr[0];
            cArr2[(iCustomTabsCallback.ColorUtilsCompanion * 2) + 1] = cArr[1];
            cArr2[(iCustomTabsCallback.ColorUtilsCompanion * 2) + 2] = cArr[2];
            cArr2[(iCustomTabsCallback.ColorUtilsCompanion * 2) + 3] = cArr[3];
            Object[] objArr6 = {iCustomTabsCallback, iCustomTabsCallback};
            Object objColorUtils5 = ICustomTabsService.ColorUtils(-1478229478);
            if (objColorUtils5 == null) {
                objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion((char) (TextUtils.lastIndexOf("", '0', 0, 0) + 1), TextUtils.lastIndexOf("", '0', 0) + 133, TextUtils.lastIndexOf("", '0') + 25, 1549246430, false, "n", new Class[]{Object.class, Object.class});
            }
            ((Method) objColorUtils5).invoke(null, objArr6);
            c = 0;
        }
        objArr[0] = new String(cArr2, 0, i);
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        char c;
        int i = 2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        int i2 = 0;
        if (objColorUtils == null) {
            char cRed = (char) Color.red(0);
            int trimmedLength = TextUtils.getTrimmedLength("") + 872;
            int iIndexOf = 35 - TextUtils.indexOf("", "", 0);
            byte[] bArr = $$a;
            Object[] objArr2 = new Object[1];
            a(bArr[8], bArr[18], bArr[15], objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(cRed, trimmedLength, iIndexOf, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 13, new int[]{-1633401019, -536503940, -605977875, 850902629, -1425831162, 433252541, 864190733, -1600663146, 1563025914, -2051505397, 1491899759, -696925764}, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.abc_menu_ctrl_shortcut_label).substring(0, 5).codePointAt(1) - 101, new int[]{72678607, -540556111, 999251526, 181513128, 1920871622, -584720193, 889916429, 169172931}, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char c2 = (char) (1 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)));
            int iKeyCodeFromString = 872 - KeyEvent.keyCodeFromString("");
            int i3 = (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 34;
            byte[] bArr2 = $$a;
            Object[] objArr5 = new Object[1];
            a(bArr2[12], bArr2[15], bArr2[23], objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(c2, iKeyCodeFromString, i3, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char cCombineMeasuredStates = (char) View.combineMeasuredStates(0, 0);
                int iCombineMeasuredStates = View.combineMeasuredStates(0, 0) + 872;
                int maximumDrawingCacheSize = 35 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
                byte b = (byte) ($$b & 40);
                byte[] bArr3 = $$a;
                byte b2 = bArr3[11];
                byte b3 = bArr3[7];
                Object[] objArr6 = new Object[1];
                a(b, b2, b3, objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(cCombineMeasuredStates, iCombineMeasuredStates, maximumDrawingCacheSize, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i4 = ((int[]) objArr7[2])[0];
            int i5 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int iCodePointAt = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.abc_search_hint).substring(1, 2).codePointAt(0) - 1631449364;
            int i6 = ~iCodePointAt;
            int i7 = ((((-887544164) + (((~(iCodePointAt | 119108687)) | ((~((-83981318) | i6)) | (-1071609216))) * (-68))) + ((~((-952500529) | i6)) * (-68))) + (((~((-119108688) | i6)) | (-1036481846)) * 68)) - 244594646;
            int i8 = (i7 << 13) ^ i7;
            int i9 = i8 ^ (i8 >>> 17);
            ((int[]) objArr[0])[0] = i9 ^ (i9 << 5);
            c = 3;
        } else {
            Object[] objArr8 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(16) - 92, new int[]{307441632, -628948219, 545726304, -682410342, 1634956815, 1662777938, 1202600247, -1358203399}, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(10) - 95, new int[]{-1308773052, 1733304020, -471380516, -656247949, 1053843004, -1013310343, 2043725027, -185817860}, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {-850509630};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) View.getDefaultSize(0, 0), (ViewConfiguration.getKeyRepeatDelay() >> 16) + 1188, 32 - TextUtils.indexOf((CharSequence) "", '0', 0), 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, -244594646, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char scrollBarSize = (char) (ViewConfiguration.getScrollBarSize() >> 8);
                    int minimumFlingVelocity = 872 - (ViewConfiguration.getMinimumFlingVelocity() >> 16);
                    int iIndexOf2 = 34 - TextUtils.indexOf((CharSequence) "", '0', 0, 0);
                    byte b4 = (byte) ($$b & 40);
                    byte[] bArr4 = $$a;
                    Object[] objArr12 = new Object[1];
                    a(b4, bArr4[11], bArr4[7], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(scrollBarSize, minimumFlingVelocity, iIndexOf2, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) TextUtils.getCapsMode("", 0, 0), Drawable.resolveOpacity(0, 0) + 1090, (ViewConfiguration.getLongPressTimeout() >> 16) + 52), Boolean.TYPE});
                }
                objArr = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char c3 = (char) (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1));
                    int longPressTimeout = 872 - (ViewConfiguration.getLongPressTimeout() >> 16);
                    int iIndexOf3 = 35 - TextUtils.indexOf("", "");
                    byte b5 = (byte) ($$b & 40);
                    byte[] bArr5 = $$a;
                    Object[] objArr13 = new Object[1];
                    a(b5, bArr5[11], bArr5[7], objArr13);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(c3, longPressTimeout, iIndexOf3, 1224434860, false, (String) objArr13[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr);
                try {
                    Object[] objArr14 = new Object[1];
                    b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(7) - 92, new int[]{-1633401019, -536503940, -605977875, 850902629, -1425831162, 433252541, 864190733, -1600663146, 1563025914, -2051505397, 1491899759, -696925764}, objArr14);
                    Class<?> cls3 = Class.forName((String) objArr14[0]);
                    Object[] objArr15 = new Object[1];
                    b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_bottom_sheet_expand_description).substring(16, 17).length() + 14, new int[]{72678607, -540556111, 999251526, 181513128, 1920871622, -584720193, 889916429, 169172931}, objArr15);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr15[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char capsMode = (char) TextUtils.getCapsMode("", 0, 0);
                        int touchSlop = 872 - (ViewConfiguration.getTouchSlop() >> 8);
                        int iIndexOf4 = 35 - TextUtils.indexOf("", "", 0, 0);
                        byte[] bArr6 = $$a;
                        Object[] objArr16 = new Object[1];
                        a(bArr6[12], bArr6[15], bArr6[23], objArr16);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(capsMode, touchSlop, iIndexOf4, -1719256914, false, (String) objArr16[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char cRed2 = (char) Color.red(0);
                        int gidForName = Process.getGidForName("") + 873;
                        int iIndexOf5 = 34 - TextUtils.indexOf((CharSequence) "", '0');
                        byte[] bArr7 = $$a;
                        Object[] objArr17 = new Object[1];
                        a(bArr7[8], bArr7[18], bArr7[15], objArr17);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(cRed2, gidForName, iIndexOf5, 573025130, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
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
        if (((int[]) objArr[2])[0] == ((int[]) objArr[c])[0]) {
            Object[] objArr18 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i10 = ((int[]) objArr[0])[0];
            int i11 = ((int[]) objArr[2])[0];
            int i12 = ((int[]) objArr[3])[0];
            String[] strArr2 = (String[]) objArr[1];
            int i13 = (int) Runtime.getRuntime().totalMemory();
            int i14 = ~((-100739593) | i13);
            int i15 = ~i13;
            int i16 = i10 + (-1130776796) + ((i14 | (~((-272798725) | i15))) * 920) + (((~((-782052217) | i15)) | 100739592) * 920) + (((~(i13 | (-272798725))) | (~((-100739593) | i15)) | (~((-681312625) | i13))) * 920);
            int i17 = (i16 << 13) ^ i16;
            int i18 = i17 ^ (i17 >>> 17);
            ((int[]) objArr18[0])[0] = i18 ^ (i18 << 5);
            int i19 = ColorUtils + 89;
            WakelockPlusApi = i19 % 128;
            int i20 = i19 % 2;
            return;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr3 = (String[]) objArr[1];
        if (strArr3 != null) {
            while (i2 < strArr3.length) {
                int i21 = WakelockPlusApi + 89;
                ColorUtils = i21 % 128;
                if (i21 % 2 != 0) {
                    arrayList.add(strArr3[i2]);
                    i2 += 61;
                } else {
                    arrayList.add(strArr3[i2]);
                    i2++;
                }
            }
        }
        throw null;
    }

    static void IsEnabledMessage() {
        IsEnabledMessage = new int[]{-548223173, 340932848, 89583720, -1964617960, -1488895094, -1599918953, -1567097343, -320432364, 1212887168, 402636211, 897716384, -1385982701, 1971396142, 1273533612, -1624939147, 1971707754, -1429549527, 589301636};
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        int i = 2 % 2;
        int i2 = ColorUtils + 77;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        super.onPause();
        if (i3 == 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = WakelockPlusApi + 5;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        int i = 2 % 2;
        int i2 = ColorUtils + 115;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        int i4 = ColorUtils + 15;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        int i = 2 % 2;
        int i2 = ColorUtils + 115;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        if (i3 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = ColorUtils + 59;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setFlutterCrossingManager(FlutterCrossingManager flutterCrossingManager) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 37;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        Intrinsics.checkNotNullParameter(flutterCrossingManager, "");
        this.flutterCrossingManager = flutterCrossingManager;
        if (i3 != 0) {
            throw null;
        }
        int i4 = WakelockPlusApi + 49;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle p0) {
        FlutterError(1635841259, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 1248903822, new Object[]{this, p0}, -1635841259, AbstractC0374c.IsEnabledMessage(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_date_picker_no_selection_description).substring(0, 1).codePointAt(0) - 662704875, AbstractC0374c.IsEnabledMessage());
    }

    @Override // android.app.Activity
    public final void finish() {
        FlutterError(1310751108, AbstractC0374c.IsEnabledMessage(), new Object[]{this}, -1310751107, PixWithdrawPlacesModuleBuilder.Companion.FlutterError(), AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage());
    }

    private final void ColorUtilsCompanion() {
        FlutterError(25169075, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.exo_download_completed).substring(0, 11).length() - 941281233, new Object[]{this}, -25169073, PixWithdrawPlacesModuleBuilder.Companion.FlutterError(), AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage());
    }

    private static /* synthetic */ void ColorUtils(BankTransferLobbyActivity bankTransferLobbyActivity, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 55;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                IsEnabledMessage(bankTransferLobbyActivity);
                Callback.onClick_exit();
                int i4 = 87 / 0;
            } else {
                IsEnabledMessage(bankTransferLobbyActivity);
                Callback.onClick_exit();
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public static /* synthetic */ void ColorUtilsCompanion(BankTransferLobbyActivity bankTransferLobbyActivity, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 59;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(bankTransferLobbyActivity, view);
        if (i3 != 0) {
            int i4 = 51 / 0;
        }
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(BankTransferLobbyActivity bankTransferLobbyActivity, NavigateUsing navigateUsing) {
        int i = 2 % 2;
        int i2 = ColorUtils + 37;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(bankTransferLobbyActivity, navigateUsing);
        int i4 = WakelockPlusApi + 37;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 44 / 0;
        }
        return unitColorUtils;
    }
}
