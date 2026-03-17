package br.com.xpinc.financeui.bankcontacts.contacts.presentation;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.ExpandableListView;
import android.widget.Toast;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;
import br.com.rico.mobile.R;
import br.com.xpinc.finance.extensions.FinanceDeepLinkExtKt;
import br.com.xpinc.finance.extensions.FinanceStringExtKt;
import br.com.xpinc.finance.navigations.deeplinks.transference.TransferenceBetweenMyAccountsDeeplink;
import br.com.xpinc.finance.navigations.model.bankcontacts.ToBankContactsDetailNavDirection;
import br.com.xpinc.finance.navigations.model.bankcontacts.ToBankContactsNavDirection;
import br.com.xpinc.finance.navigations.model.bankcontacts.model.BankContact;
import br.com.xpinc.financecomponenents.DebounceClickListener;
import br.com.xpinc.financecomponenents.cell.FinanceCellBetweenMyXpAccountsView;
import br.com.xpinc.financecomponenents.divider.DividerItemDecoration;
import br.com.xpinc.financecomponenents.extensions.ToolbarExtKt;
import br.com.xpinc.financecomponenents.handler.IPixIntentHandler;
import br.com.xpinc.financeui.bankcontacts.contacts.databinding.ActivityBankContactsBinding;
import br.com.xpinc.financeui.bankcontacts.contacts.domain.model.BankTransferContactsLobbyType;
import br.com.xpinc.financeui.bankcontacts.contacts.domain.model.HeaderLobbyOptionsVO;
import br.com.xpinc.financeui.bankcontacts.contacts.presentation.LobbyNavigationState;
import br.com.xpinc.financeui.bankcontacts.contacts.presentation.adapter.BankContactAdapter;
import br.com.xpinc.financeui.bankcontacts.contacts.presentation.adapter.TransactionOptionsViewAdapter;
import br.com.xpinc.mobile.commons.base.BaseMvvmActivity;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.ViewModelDelegate;
import br.com.xpinc.mobile.commons.extensions.ContextExtKt;
import br.com.xpinc.mobile.commons.flutter.crossing.FlutterCrossingManager;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import br.com.xpinc.mobile.commons.navigation.internal.Navigator;
import br.com.xpinc.mobile.commons.navigation.internal.domain.model.IntentResolver;
import br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection;
import br.com.xpinc.mobile.filters.simple.SomaXpSimpleFilterResultVO;
import br.com.xpinc.mobile.soma.cards.databinding.SomaXpCardStockLabelValueSkeletonBinding;
import br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingViewModel$$ExternalSyntheticLambda41;
import com.google.android.gms.internal.measurement.zzee;
import com.google.android.material.appbar.AppBarLayout;
import com.google.common.base.Ascii;
import com.xpinc.soma.alerts.SomaAlert;
import com.xpinc.soma.toolbar.SomaToolbar;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import o.ICustomTabsService;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 A2\u00020\u0001:\u0001AB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u0017\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0003J\u000f\u0010\u0017\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\u0003J\u000f\u0010\u0018\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0018\u0010\u0003J\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u0011\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u001eH\u0002¢\u0006\u0004\b\u001f\u0010 R\u001b\u0010\u0011\u001a\u00020!8CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\"\u001a\u0004\b\u001a\u0010#R\u0016\u0010&\u001a\u00020$8\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u0011\u0010%R\u001b\u0010\u001f\u001a\u00020'8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010(\u001a\u0004\b&\u0010)R\u001b\u0010\u0014\u001a\u00020*8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010(\u001a\u0004\b\u0014\u0010+R\"\u0010-\u001a\u00020,8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\"\u00104\u001a\u0002038\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\"\u0010;\u001a\u00020:8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/contacts/presentation/BankContactsActivity;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmActivity;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "", "p1", "Landroid/content/Intent;", "p2", "onActivityResult", "(IILandroid/content/Intent;)V", "Messages_gKt", "WakelockPlusApi", "FlutterError", "WakelockPlusApiCompanionExternalSyntheticLambda0", "Lbr/com/xpinc/finance/navigations/model/bankcontacts/model/BankContact;", "ColorUtils", "(Lbr/com/xpinc/finance/navigations/model/bankcontacts/model/BankContact;)V", "ToggleMessage", "ToggleMessageCompanion", "WakelockPlusApiCompanion", "Lbr/com/xpinc/financeui/bankcontacts/contacts/presentation/LobbyNavigationState;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/financeui/bankcontacts/contacts/presentation/LobbyNavigationState;)V", "", "(Z)V", "", "IsEnabledMessage", "(Ljava/lang/String;)V", "Lbr/com/xpinc/financeui/bankcontacts/contacts/presentation/BankContactsViewModel;", "Lbr/com/xpinc/mobile/commons/base/ViewModelDelegate;", "()Lbr/com/xpinc/financeui/bankcontacts/contacts/presentation/BankContactsViewModel;", "Lbr/com/xpinc/financeui/bankcontacts/contacts/databinding/ActivityBankContactsBinding;", "Lbr/com/xpinc/financeui/bankcontacts/contacts/databinding/ActivityBankContactsBinding;", "ColorUtilsCompanion", "Lbr/com/xpinc/financeui/bankcontacts/contacts/presentation/adapter/BankContactAdapter;", "Lkotlin/Lazy;", "()Lbr/com/xpinc/financeui/bankcontacts/contacts/presentation/adapter/BankContactAdapter;", "Lbr/com/xpinc/financeui/bankcontacts/contacts/presentation/adapter/TransactionOptionsViewAdapter;", "()Lbr/com/xpinc/financeui/bankcontacts/contacts/presentation/adapter/TransactionOptionsViewAdapter;", "Lbr/com/xpinc/mobile/commons/navigation/internal/Navigator;", "navigator", "Lbr/com/xpinc/mobile/commons/navigation/internal/Navigator;", "getNavigator", "()Lbr/com/xpinc/mobile/commons/navigation/internal/Navigator;", "setNavigator", "(Lbr/com/xpinc/mobile/commons/navigation/internal/Navigator;)V", "Lbr/com/xpinc/financecomponenents/handler/IPixIntentHandler;", "pixIntentHandler", "Lbr/com/xpinc/financecomponenents/handler/IPixIntentHandler;", "getPixIntentHandler", "()Lbr/com/xpinc/financecomponenents/handler/IPixIntentHandler;", "setPixIntentHandler", "(Lbr/com/xpinc/financecomponenents/handler/IPixIntentHandler;)V", "Lbr/com/xpinc/mobile/commons/flutter/crossing/FlutterCrossingManager;", "flutterCrossingManager", "Lbr/com/xpinc/mobile/commons/flutter/crossing/FlutterCrossingManager;", "getFlutterCrossingManager", "()Lbr/com/xpinc/mobile/commons/flutter/crossing/FlutterCrossingManager;", "setFlutterCrossingManager", "(Lbr/com/xpinc/mobile/commons/flutter/crossing/FlutterCrossingManager;)V", "Companion_"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BankContactsActivity extends BaseMvvmActivity {
    static final /* synthetic */ KProperty<Object>[] ColorUtilsCompanion;

    /* JADX INFO: renamed from: Companion_, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static char[] Messages_gKt;
    private static int ToggleMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private ActivityBankContactsBinding ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final ViewModelDelegate FlutterError;

    @Inject
    public FlutterCrossingManager flutterCrossingManager;

    @Inject
    public Navigator navigator;

    @Inject
    public IPixIntentHandler pixIntentHandler;
    private static final byte[] $$c = {46, 95, -106, 16};
    private static final int $$d = 57;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {118, 116, 82, -64, 42, -46, 41, -13, 1, 10, -7, -1, -23, Ascii.CAN, Ascii.SO, 0, -18, 6, -2, -34, 44, -2, 3, -15, Ascii.CR, -5, 6, -1, 44, -3, 3, 3, -29, Ascii.US, -11, 3, 7, 38, 9, -1, 0, -15, Ascii.CR, -45, 45, 0, -3, 3};
    private static final int $$b = 155;
    private static int ToggleMessage = 1;
    private static int WakelockPlusApiCompanion = 0;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Lazy IsEnabledMessage = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.financeui.bankcontacts.contacts.presentation.BankContactsActivity$$ExternalSyntheticLambda0
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 43;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                BankContactsActivity.IsEnabledMessage(this.ColorUtils);
                throw null;
            }
            BankContactAdapter bankContactAdapterIsEnabledMessage = BankContactsActivity.IsEnabledMessage(this.ColorUtils);
            int i3 = IsEnabledMessage + 119;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            return bankContactAdapterIsEnabledMessage;
        }
    });

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Lazy ColorUtils = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.financeui.bankcontacts.contacts.presentation.BankContactsActivity$$ExternalSyntheticLambda2
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 83;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            TransactionOptionsViewAdapter transactionOptionsViewAdapter = (TransactionOptionsViewAdapter) BankContactsActivity.IsEnabledMessage(600100731, -600100729, zzee.ColorUtils(), new Object[]{this.ColorUtils}, zzee.ColorUtils(), zzee.ColorUtils(), zzee.ColorUtils());
            int i4 = IsEnabledMessageCompanion + 73;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 66 / 0;
            }
            return transactionOptionsViewAdapter;
        }
    });

    /* JADX WARN: Removed duplicated region for block: B:20:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x001f -> B:23:0x002a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(short r6, int r7, byte r8) {
        /*
            int r8 = 106 - r8
            int r7 = r7 * 2
            int r0 = r7 + 1
            byte[] r1 = br.com.xpinc.financeui.bankcontacts.contacts.presentation.BankContactsActivity.$$c
            int r6 = r6 + 4
            byte[] r0 = new byte[r0]
            r2 = 0
            if (r1 != 0) goto L13
            r3 = r8
            r4 = r2
            r8 = r6
            goto L2a
        L13:
            r3 = r2
        L14:
            byte r4 = (byte) r8
            r0[r3] = r4
            if (r3 != r7) goto L1f
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L1f:
            int r3 = r3 + 1
            int r6 = r6 + 1
            r4 = r1[r6]
            r5 = r8
            r8 = r6
            r6 = r4
            r4 = r3
            r3 = r5
        L2a:
            int r6 = r6 + r3
            r3 = r4
            r5 = r8
            r8 = r6
            r6 = r5
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.financeui.bankcontacts.contacts.presentation.BankContactsActivity.$$e(short, int, byte):java.lang.String");
    }

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = ~i2;
        int i8 = ~i;
        int i9 = ~(i7 | i8);
        int i10 = (~(i7 | i5)) | i9;
        int i11 = (~((~i5) | i7 | i)) | (~(i8 | i2));
        int i12 = i2 + i + i3 + (531708263 * i4) + ((-608630064) * i6);
        int i13 = i12 * i12;
        int i14 = (i2 * (-228234701)) + 730857472 + ((-228234701) * i) + (i9 * (-1010133554)) + (i10 * (-1010133554)) + ((-1010133554) * i11) + ((-1238368256) * i3) + ((-45088768) * i4) + ((-419430400) * i6) + ((-1471938560) * i13);
        int i15 = ((i2 * (-1679524527)) - 150938974) + (i * (-1679524527)) + (i9 * 282) + (i10 * 282) + (i11 * 282) + (i3 * (-1679524245)) + (i4 * (-166744051)) + (i6 * 2062148848) + (i13 * (-865337344));
        switch (i14 + (i15 * i15 * (-1617166336))) {
            case 1:
                return IsEnabledMessageCompanion(objArr);
            case 2:
                return IsEnabledMessage(objArr);
            case 3:
                return ColorUtilsCompanion(objArr);
            case 4:
                return ColorUtils(objArr);
            case 5:
                return ToggleMessageCompanion(objArr);
            case 6:
                return Messages_gKt(objArr);
            case 7:
                BankContactsActivity bankContactsActivity = (BankContactsActivity) objArr[0];
                Unit unit = (Unit) objArr[1];
                int i16 = 2 % 2;
                int i17 = WakelockPlusApi + 77;
                WakelockPlusApiCompanion = i17 % 128;
                int i18 = i17 % 2;
                Unit unitColorUtilsCompanion = ColorUtilsCompanion(bankContactsActivity, unit);
                int i19 = WakelockPlusApiCompanion + 69;
                WakelockPlusApi = i19 % 128;
                int i20 = i19 % 2;
                return unitColorUtilsCompanion;
            default:
                return FlutterError(objArr);
        }
    }

    private static void a(byte b, int i, short s, Object[] objArr) {
        int i2 = 37 - (s * 3);
        byte[] bArr = $$a;
        int i3 = 73 - (b * 3);
        byte[] bArr2 = new byte[25 - i];
        int i4 = 24 - i;
        int i5 = -1;
        if (bArr == null) {
            i2++;
            i3 = i4 + i3;
        }
        while (true) {
            i5++;
            bArr2[i5] = (byte) i3;
            if (i5 == i4) {
                objArr[0] = new String(bArr2, 0);
                return;
            } else {
                byte b2 = bArr[i2];
                i2++;
                i3 += b2;
            }
        }
    }

    public BankContactsActivity() {
        final BankContactsActivity bankContactsActivity = this;
        this.FlutterError = new ViewModelDelegate(Reflection.getOrCreateKotlinClass(BankContactsViewModel.class), bankContactsActivity, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.financeui.bankcontacts.contacts.presentation.BankContactsActivity$special$$inlined$appViewModel$1
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            private DaggerViewModelFactory IsEnabledMessageCompanion() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 1;
                IsEnabledMessageCompanion = i2 % 128;
                if (i2 % 2 != 0) {
                    return bankContactsActivity.getVmFactory();
                }
                int i3 = 76 / 0;
                return bankContactsActivity.getVmFactory();
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 43;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory daggerViewModelFactoryIsEnabledMessageCompanion = IsEnabledMessageCompanion();
                int i4 = IsEnabledMessageCompanion + 101;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 == 0) {
                    return daggerViewModelFactoryIsEnabledMessageCompanion;
                }
                throw null;
            }
        });
    }

    public static final /* synthetic */ BankContactsViewModel ColorUtils(BankContactsActivity bankContactsActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 27;
        WakelockPlusApi = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            return (BankContactsViewModel) IsEnabledMessage(1693472140, -1693472137, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.fingerprint_or_screen_lock_prompt_message).substring(0, 4).codePointAt(2) + 39508925, new Object[]{bankContactsActivity}, zzee.ColorUtils(), SomaXpCardStockLabelValueSkeletonBinding.FlutterError(), SomaXpCardStockLabelValueSkeletonBinding.FlutterError());
        }
        obj.hashCode();
        throw null;
    }

    public static final /* synthetic */ void ColorUtils(BankContactsActivity bankContactsActivity, LobbyNavigationState lobbyNavigationState) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 45;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        bankContactsActivity.IsEnabledMessageCompanion(lobbyNavigationState);
        int i4 = WakelockPlusApi + 93;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX INFO: renamed from: br.com.xpinc.financeui.bankcontacts.contacts.presentation.BankContactsActivity$Companion_, reason: from kotlin metadata */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\f\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\r"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/contacts/presentation/BankContactsActivity$Companion_;", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/IntentResolver;", "Lbr/com/xpinc/finance/navigations/model/bankcontacts/ToBankContactsNavDirection;", "<init>", "()V", "Landroid/content/Context;", "p0", "p1", "Landroid/content/Intent;", "IsEnabledMessage", "(Landroid/content/Context;Lbr/com/xpinc/finance/navigations/model/bankcontacts/ToBankContactsNavDirection;)Landroid/content/Intent;", "Lbr/com/xpinc/financeui/bankcontacts/contacts/domain/model/BankTransferContactsLobbyType;", "IsEnabledMessageCompanion", "(Landroid/content/Context;Lbr/com/xpinc/financeui/bankcontacts/contacts/domain/model/BankTransferContactsLobbyType;)Landroid/content/Intent;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion implements IntentResolver<ToBankContactsNavDirection> {
        private static int ColorUtils = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        @Override // br.com.xpinc.mobile.commons.navigation.internal.domain.model.IntentResolver
        public final /* synthetic */ Intent ColorUtilsCompanion(Context context, NavDirection navDirection) {
            int i = 2 % 2;
            int i2 = ColorUtils + 121;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intent intentIsEnabledMessage = IsEnabledMessage(context, (ToBankContactsNavDirection) navDirection);
            if (i3 == 0) {
                int i4 = 31 / 0;
            }
            int i5 = IsEnabledMessageCompanion + 49;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 5 / 0;
            }
            return intentIsEnabledMessage;
        }

        /* JADX WARN: Removed duplicated region for block: B:26:0x0029  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x002e  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private static android.content.Intent IsEnabledMessage(android.content.Context r4, br.com.xpinc.finance.navigations.model.bankcontacts.ToBankContactsNavDirection r5) {
            /*
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xpinc.financeui.bankcontacts.contacts.presentation.BankContactsActivity.Companion.IsEnabledMessageCompanion
                int r1 = r1 + 99
                int r2 = r1 % 128
                br.com.xpinc.financeui.bankcontacts.contacts.presentation.BankContactsActivity.Companion.ColorUtils = r2
                int r1 = r1 % r0
                java.lang.String r2 = ""
                if (r1 == 0) goto L1f
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
                boolean r1 = r5 instanceof br.com.xpinc.finance.navigations.model.bankcontacts.ToBankContactsNavDirection.ToDigitalAccountTransferenceLobby
                r3 = 23
                int r3 = r3 / 0
                if (r1 == 0) goto L2e
                goto L29
            L1f:
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
                boolean r1 = r5 instanceof br.com.xpinc.finance.navigations.model.bankcontacts.ToBankContactsNavDirection.ToDigitalAccountTransferenceLobby
                if (r1 == 0) goto L2e
            L29:
                br.com.xpinc.financeui.bankcontacts.contacts.domain.model.BankTransferContactsLobbyType$Transference r5 = br.com.xpinc.financeui.bankcontacts.contacts.domain.model.BankTransferContactsLobbyType.Transference.INSTANCE
                br.com.xpinc.financeui.bankcontacts.contacts.domain.model.BankTransferContactsLobbyType r5 = (br.com.xpinc.financeui.bankcontacts.contacts.domain.model.BankTransferContactsLobbyType) r5
                goto L3f
            L2e:
                boolean r5 = r5 instanceof br.com.xpinc.finance.navigations.model.bankcontacts.ToBankContactsNavDirection.ToPixLobby
                if (r5 == 0) goto L52
                int r5 = br.com.xpinc.financeui.bankcontacts.contacts.presentation.BankContactsActivity.Companion.IsEnabledMessageCompanion
                int r5 = r5 + 57
                int r1 = r5 % 128
                br.com.xpinc.financeui.bankcontacts.contacts.presentation.BankContactsActivity.Companion.ColorUtils = r1
                int r5 = r5 % r0
                br.com.xpinc.financeui.bankcontacts.contacts.domain.model.BankTransferContactsLobbyType$Pix r5 = br.com.xpinc.financeui.bankcontacts.contacts.domain.model.BankTransferContactsLobbyType.Pix.INSTANCE
                br.com.xpinc.financeui.bankcontacts.contacts.domain.model.BankTransferContactsLobbyType r5 = (br.com.xpinc.financeui.bankcontacts.contacts.domain.model.BankTransferContactsLobbyType) r5
            L3f:
                android.content.Intent r0 = new android.content.Intent
                java.lang.Class<br.com.xpinc.financeui.bankcontacts.contacts.presentation.BankContactsActivity> r1 = br.com.xpinc.financeui.bankcontacts.contacts.presentation.BankContactsActivity.class
                r0.<init>(r4, r1)
                java.lang.String r4 = "lobby_type_bundle"
                android.os.Parcelable r5 = (android.os.Parcelable) r5
                android.content.Intent r4 = r0.putExtra(r4, r5)
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r2)
                return r4
            L52:
                kotlin.NoWhenBranchMatchedException r4 = new kotlin.NoWhenBranchMatchedException
                r4.<init>()
                throw r4
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.financeui.bankcontacts.contacts.presentation.BankContactsActivity.Companion.IsEnabledMessage(android.content.Context, br.com.xpinc.finance.navigations.model.bankcontacts.ToBankContactsNavDirection):android.content.Intent");
        }

        public static Intent IsEnabledMessageCompanion(Context p0, BankTransferContactsLobbyType p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Intent intentPutExtra = new Intent(p0, (Class<?>) BankContactsActivity.class).putExtra("lobby_type_bundle", p1);
            Intrinsics.checkNotNullExpressionValue(intentPutExtra, "");
            int i2 = IsEnabledMessageCompanion + 53;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 44 / 0;
            }
            return intentPutExtra;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        ToggleMessageCompanion = 0;
        IsEnabledMessage();
        ColorUtilsCompanion = new KProperty[]{Reflection.property1(new PropertyReference1Impl(BankContactsActivity.class, "vm", "getVm()Lbr/com/xpinc/financeui/bankcontacts/contacts/presentation/BankContactsViewModel;", 0))};
        INSTANCE = new Companion(null);
        int i = ToggleMessage + 35;
        ToggleMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        BankContactsActivity bankContactsActivity = (BankContactsActivity) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 73;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        BankContactsViewModel bankContactsViewModel = (BankContactsViewModel) bankContactsActivity.FlutterError.FlutterError(bankContactsActivity, ColorUtilsCompanion[0]);
        int i4 = WakelockPlusApiCompanion + 1;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            return bankContactsViewModel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final BankContactAdapter ColorUtilsCompanion() {
        BankContactAdapter bankContactAdapter;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 21;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            bankContactAdapter = (BankContactAdapter) this.IsEnabledMessage.getValue();
            int i3 = 21 / 0;
        } else {
            bankContactAdapter = (BankContactAdapter) this.IsEnabledMessage.getValue();
        }
        int i4 = WakelockPlusApiCompanion + 27;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return bankContactAdapter;
    }

    private static final BankContactAdapter FlutterError(BankContactsActivity bankContactsActivity) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(bankContactsActivity, "");
        BankContactAdapter bankContactAdapter = new BankContactAdapter(new BankContactsActivity$approvalsInfoItemAdapter$2$1((BankContactsViewModel) IsEnabledMessage(1693472140, -1693472137, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.fingerprint_or_screen_lock_prompt_message).substring(0, 4).codePointAt(2) + 39508925, new Object[]{bankContactsActivity}, zzee.ColorUtils(), SomaXpCardStockLabelValueSkeletonBinding.FlutterError(), SomaXpCardStockLabelValueSkeletonBinding.FlutterError())));
        int i2 = WakelockPlusApi + 1;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        return bankContactAdapter;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        BankContactsActivity bankContactsActivity = (BankContactsActivity) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 23;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        TransactionOptionsViewAdapter transactionOptionsViewAdapter = (TransactionOptionsViewAdapter) bankContactsActivity.ColorUtils.getValue();
        int i4 = WakelockPlusApi + 113;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 58 / 0;
        }
        return transactionOptionsViewAdapter;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        BankContactsActivity bankContactsActivity = (BankContactsActivity) objArr[0];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(bankContactsActivity, "");
        TransactionOptionsViewAdapter transactionOptionsViewAdapter = new TransactionOptionsViewAdapter(new BankContactsActivity$transactionOptionsViewAdapter$2$1(bankContactsActivity.IsEnabledMessageCompanion()));
        int i2 = WakelockPlusApi + 39;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return transactionOptionsViewAdapter;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Navigator getNavigator() {
        int i = 2 % 2;
        Navigator navigator = this.navigator;
        Object obj = null;
        if (navigator == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i2 = WakelockPlusApiCompanion + 65;
            WakelockPlusApi = i2 % 128;
            if (i2 % 2 != 0) {
                return null;
            }
            throw null;
        }
        int i3 = WakelockPlusApiCompanion;
        int i4 = i3 + 29;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
        int i5 = i3 + 33;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 != 0) {
            return navigator;
        }
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0014, code lost:
    
        if (r2 != null) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0019, code lost:
    
        if (r2 != null) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x001b, code lost:
    
        r1 = r1 + 25;
        br.com.xpinc.financeui.bankcontacts.contacts.presentation.BankContactsActivity.WakelockPlusApiCompanion = r1 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0022, code lost:
    
        if ((r1 % 2) != 0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0024, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0025, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0026, code lost:
    
        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("");
        r1 = br.com.xpinc.financeui.bankcontacts.contacts.presentation.BankContactsActivity.WakelockPlusApiCompanion + 121;
        br.com.xpinc.financeui.bankcontacts.contacts.presentation.BankContactsActivity.WakelockPlusApi = r1 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0034, code lost:
    
        if ((r1 % 2) != 0) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0036, code lost:
    
        r0 = 52 / 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x003a, code lost:
    
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final br.com.xpinc.financecomponenents.handler.IPixIntentHandler getPixIntentHandler() {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.financeui.bankcontacts.contacts.presentation.BankContactsActivity.WakelockPlusApi
            int r2 = r1 + 1
            int r3 = r2 % 128
            br.com.xpinc.financeui.bankcontacts.contacts.presentation.BankContactsActivity.WakelockPlusApiCompanion = r3
            int r2 = r2 % r0
            r3 = 0
            if (r2 == 0) goto L17
            br.com.xpinc.financecomponenents.handler.IPixIntentHandler r2 = r5.pixIntentHandler
            r4 = 5
            int r4 = r4 / 0
            if (r2 == 0) goto L26
            goto L1b
        L17:
            br.com.xpinc.financecomponenents.handler.IPixIntentHandler r2 = r5.pixIntentHandler
            if (r2 == 0) goto L26
        L1b:
            int r1 = r1 + 25
            int r4 = r1 % 128
            br.com.xpinc.financeui.bankcontacts.contacts.presentation.BankContactsActivity.WakelockPlusApiCompanion = r4
            int r1 = r1 % r0
            if (r1 != 0) goto L25
            return r2
        L25:
            throw r3
        L26:
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            int r1 = br.com.xpinc.financeui.bankcontacts.contacts.presentation.BankContactsActivity.WakelockPlusApiCompanion
            int r1 = r1 + 121
            int r2 = r1 % 128
            br.com.xpinc.financeui.bankcontacts.contacts.presentation.BankContactsActivity.WakelockPlusApi = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L3a
            r0 = 52
            int r0 = r0 / 0
        L3a:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.financeui.bankcontacts.contacts.presentation.BankContactsActivity.getPixIntentHandler():br.com.xpinc.financecomponenents.handler.IPixIntentHandler");
    }

    public final FlutterCrossingManager getFlutterCrossingManager() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 107;
        WakelockPlusApi = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        FlutterCrossingManager flutterCrossingManager = this.flutterCrossingManager;
        if (flutterCrossingManager != null) {
            return flutterCrossingManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        int i3 = WakelockPlusApi + 31;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 68 / 0;
        }
        return null;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle p0) {
        int i = 2 % 2;
        super.onCreate(p0);
        this.ColorUtilsCompanion = (ActivityBankContactsBinding) DataBindingUtil.setContentView(this, br.com.xpinc.financeui.bankcontacts.contacts.R.layout.ColorUtils);
        getLifecycle().addObserver((BankContactsViewModel) IsEnabledMessage(1693472140, -1693472137, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.fingerprint_or_screen_lock_prompt_message).substring(0, 4).codePointAt(2) + 39508925, new Object[]{this}, zzee.ColorUtils(), SomaXpCardStockLabelValueSkeletonBinding.FlutterError(), SomaXpCardStockLabelValueSkeletonBinding.FlutterError()));
        ActivityBankContactsBinding activityBankContactsBinding = this.ColorUtilsCompanion;
        if (activityBankContactsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityBankContactsBinding = null;
        }
        activityBankContactsBinding.setLifecycleOwner(this);
        ActivityBankContactsBinding activityBankContactsBinding2 = this.ColorUtilsCompanion;
        if (activityBankContactsBinding2 == null) {
            int i2 = WakelockPlusApi + 83;
            WakelockPlusApiCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i3 = WakelockPlusApiCompanion + 7;
            WakelockPlusApi = i3 % 128;
            int i4 = i3 % 2;
            activityBankContactsBinding2 = null;
        }
        activityBankContactsBinding2.IsEnabledMessage((BankContactsViewModel) IsEnabledMessage(1693472140, -1693472137, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.fingerprint_or_screen_lock_prompt_message).substring(0, 4).codePointAt(2) + 39508925, new Object[]{this}, zzee.ColorUtils(), SomaXpCardStockLabelValueSkeletonBinding.FlutterError(), SomaXpCardStockLabelValueSkeletonBinding.FlutterError()));
        FlutterError();
        WakelockPlusApi();
        WakelockPlusApiCompanionExternalSyntheticLambda0();
        IsEnabledMessage(1676557105, -1676557105, SomaXpCardStockLabelValueSkeletonBinding.FlutterError(), new Object[]{this}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(4) - 791339719, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 1018521596, zzee.ColorUtils());
        ToggleMessage();
        int i5 = WakelockPlusApi + 123;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    public final void onActivityResult(int p0, int p1, Intent p2) {
        int i = 2 % 2;
        super.onActivityResult(p0, p1, p2);
        Object obj = null;
        if (p1 == -1) {
            int i2 = WakelockPlusApi + 7;
            WakelockPlusApiCompanion = i2 % 128;
            if (i2 % 2 == 0 ? p0 == 1550 : p0 == 31575) {
                SomaAlert.Companion companion = SomaAlert.INSTANCE;
                String string = getString(br.com.xpinc.financeui.bankcontacts.contacts.R.string.ToggleMessageCompanion);
                Intrinsics.checkNotNullExpressionValue(string, "");
                SomaAlert.Companion.IsEnabledMessage(this, null, string, SomaAlert.Mode.Type.IsEnabledMessageCompanion, SomaAlert.Gravity.Type.ColorUtils, 4000L, false, 66).show();
                ((BankContactsViewModel) IsEnabledMessage(1693472140, -1693472137, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.fingerprint_or_screen_lock_prompt_message).substring(0, 4).codePointAt(2) + 39508925, new Object[]{this}, zzee.ColorUtils(), SomaXpCardStockLabelValueSkeletonBinding.FlutterError(), SomaXpCardStockLabelValueSkeletonBinding.FlutterError())).onCreate();
                return;
            }
        }
        if (p1 == 6275) {
            int i3 = WakelockPlusApiCompanion + 95;
            WakelockPlusApi = i3 % 128;
            if (i3 % 2 != 0) {
                ((BankContactsViewModel) IsEnabledMessage(1693472140, -1693472137, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.fingerprint_or_screen_lock_prompt_message).substring(0, 4).codePointAt(2) + 39508925, new Object[]{this}, zzee.ColorUtils(), SomaXpCardStockLabelValueSkeletonBinding.FlutterError(), SomaXpCardStockLabelValueSkeletonBinding.FlutterError())).onCreate();
            } else {
                ((BankContactsViewModel) IsEnabledMessage(1693472140, -1693472137, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.fingerprint_or_screen_lock_prompt_message).substring(0, 4).codePointAt(2) + 39508925, new Object[]{this}, zzee.ColorUtils(), SomaXpCardStockLabelValueSkeletonBinding.FlutterError(), SomaXpCardStockLabelValueSkeletonBinding.FlutterError())).onCreate();
                obj.hashCode();
                throw null;
            }
        }
    }

    private static final Unit ColorUtils(BankContactsActivity bankContactsActivity, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 103;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(bankContactsActivity, "");
        Intrinsics.checkNotNullParameter(view, "");
        ((BankContactsViewModel) IsEnabledMessage(1693472140, -1693472137, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.fingerprint_or_screen_lock_prompt_message).substring(0, 4).codePointAt(2) + 39508925, new Object[]{bankContactsActivity}, zzee.ColorUtils(), SomaXpCardStockLabelValueSkeletonBinding.FlutterError(), SomaXpCardStockLabelValueSkeletonBinding.FlutterError())).ICustomTabsCallback();
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanion + 61;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 58 / 0;
        }
        return unit;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        final BankContactsActivity bankContactsActivity = (BankContactsActivity) objArr[0];
        int i = 2 % 2;
        ActivityBankContactsBinding activityBankContactsBinding = bankContactsActivity.ColorUtilsCompanion;
        if (activityBankContactsBinding == null) {
            int i2 = WakelockPlusApi + 115;
            WakelockPlusApiCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i3 = 56 / 0;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("");
            }
            activityBankContactsBinding = null;
        }
        activityBankContactsBinding.IsEnabledMessageCompanion.setOnQueryTextFocusChangeListener(new Function2() { // from class: br.com.xpinc.financeui.bankcontacts.contacts.presentation.BankContactsActivity$$ExternalSyntheticLambda10
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                int i4 = 2 % 2;
                int i5 = ColorUtils + 107;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                Unit unitColorUtilsCompanion = BankContactsActivity.ColorUtilsCompanion(this.ColorUtilsCompanion, (View) obj);
                int i7 = ColorUtils + 29;
                IsEnabledMessageCompanion = i7 % 128;
                int i8 = i7 % 2;
                return unitColorUtilsCompanion;
            }
        });
        ActivityBankContactsBinding activityBankContactsBinding2 = bankContactsActivity.ColorUtilsCompanion;
        if (activityBankContactsBinding2 == null) {
            int i4 = WakelockPlusApi + 13;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityBankContactsBinding2 = null;
        }
        activityBankContactsBinding2.WakelockPlusApi.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: br.com.xpinc.financeui.bankcontacts.contacts.presentation.BankContactsActivity$setupFilter$2
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrollStateChanged(RecyclerView p0, int p1) {
                int i6 = 2 % 2;
                int i7 = IsEnabledMessageCompanion + 103;
                ColorUtils = i7 % 128;
                if (i7 % 2 != 0) {
                    Intrinsics.checkNotNullParameter(p0, "");
                    super.onScrollStateChanged(p0, p1);
                    BankContactsActivity.ColorUtils(this.ColorUtilsCompanion).ColorUtils(p1);
                } else {
                    Intrinsics.checkNotNullParameter(p0, "");
                    super.onScrollStateChanged(p0, p1);
                    BankContactsActivity.ColorUtils(this.ColorUtilsCompanion).ColorUtils(p1);
                    throw null;
                }
            }
        });
        ActivityBankContactsBinding activityBankContactsBinding3 = bankContactsActivity.ColorUtilsCompanion;
        if (activityBankContactsBinding3 == null) {
            int i6 = WakelockPlusApi + 97;
            WakelockPlusApiCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i7 = 61 / 0;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("");
            }
            int i8 = WakelockPlusApi + 113;
            WakelockPlusApiCompanion = i8 % 128;
            int i9 = i8 % 2;
            activityBankContactsBinding3 = null;
        }
        activityBankContactsBinding3.IsEnabledMessageCompanion.setOnFilterChanged(new Function1() { // from class: br.com.xpinc.financeui.bankcontacts.contacts.presentation.BankContactsActivity$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i10 = 2 % 2;
                int i11 = IsEnabledMessage + 49;
                ColorUtils = i11 % 128;
                int i12 = i11 % 2;
                BankContactsActivity bankContactsActivity2 = this.FlutterError;
                SomaXpSimpleFilterResultVO somaXpSimpleFilterResultVO = (SomaXpSimpleFilterResultVO) obj;
                if (i12 != 0) {
                    return BankContactsActivity.ColorUtils(bankContactsActivity2, somaXpSimpleFilterResultVO);
                }
                Unit unitColorUtils = BankContactsActivity.ColorUtils(bankContactsActivity2, somaXpSimpleFilterResultVO);
                int i13 = 72 / 0;
                return unitColorUtils;
            }
        });
        return null;
    }

    private static final Unit IsEnabledMessageCompanion(BankContactsActivity bankContactsActivity, SomaXpSimpleFilterResultVO somaXpSimpleFilterResultVO) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 47;
        WakelockPlusApi = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(bankContactsActivity, "");
            Intrinsics.checkNotNullParameter(somaXpSimpleFilterResultVO, "");
            ((BankContactsViewModel) IsEnabledMessage(1693472140, -1693472137, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.fingerprint_or_screen_lock_prompt_message).substring(0, 4).codePointAt(2) + 39508925, new Object[]{bankContactsActivity}, zzee.ColorUtils(), SomaXpCardStockLabelValueSkeletonBinding.FlutterError(), SomaXpCardStockLabelValueSkeletonBinding.FlutterError())).IsEnabledMessageCompanion(somaXpSimpleFilterResultVO);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(bankContactsActivity, "");
        Intrinsics.checkNotNullParameter(somaXpSimpleFilterResultVO, "");
        ((BankContactsViewModel) IsEnabledMessage(1693472140, -1693472137, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.fingerprint_or_screen_lock_prompt_message).substring(0, 4).codePointAt(2) + 39508925, new Object[]{bankContactsActivity}, zzee.ColorUtils(), SomaXpCardStockLabelValueSkeletonBinding.FlutterError(), SomaXpCardStockLabelValueSkeletonBinding.FlutterError())).IsEnabledMessageCompanion(somaXpSimpleFilterResultVO);
        Unit unit = Unit.INSTANCE;
        obj.hashCode();
        throw null;
    }

    private final void WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 55;
        int i3 = i2 % 128;
        WakelockPlusApi = i3;
        int i4 = i2 % 2;
        ActivityBankContactsBinding activityBankContactsBinding = this.ColorUtilsCompanion;
        Object obj = null;
        if (activityBankContactsBinding == null) {
            int i5 = i3 + 9;
            WakelockPlusApiCompanion = i5 % 128;
            int i6 = i5 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i6 != 0) {
                int i7 = 46 / 0;
            }
            activityBankContactsBinding = null;
        }
        SomaToolbar somaToolbar = activityBankContactsBinding.WakelockPlusApiCodec;
        Intrinsics.checkNotNullExpressionValue(somaToolbar, "");
        ToolbarExtKt.FlutterError(somaToolbar, this, getString(br.com.xpinc.financeui.bankcontacts.contacts.R.string.ICustomTabsServiceStubProxy), false, null, null, 28);
        int i8 = WakelockPlusApi + 9;
        WakelockPlusApiCompanion = i8 % 128;
        if (i8 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    private final void FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 17;
        WakelockPlusApiCompanion = i2 % 128;
        ActivityBankContactsBinding activityBankContactsBinding = null;
        if (i2 % 2 != 0) {
            activityBankContactsBinding.hashCode();
            throw null;
        }
        ActivityBankContactsBinding activityBankContactsBinding2 = this.ColorUtilsCompanion;
        if (activityBankContactsBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i3 = WakelockPlusApiCompanion + 101;
            WakelockPlusApi = i3 % 128;
            int i4 = i3 % 2;
            activityBankContactsBinding2 = null;
        }
        RecyclerView recyclerView = activityBankContactsBinding2.WakelockPlusApi;
        recyclerView.setAdapter(ColorUtilsCompanion());
        Context context = recyclerView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        recyclerView.addItemDecoration(new DividerItemDecoration(context, br.com.xpinc.financeui.bankcontacts.contacts.R.drawable.IsEnabledMessage, null, 4, null));
        ActivityBankContactsBinding activityBankContactsBinding3 = this.ColorUtilsCompanion;
        if (activityBankContactsBinding3 == null) {
            int i5 = WakelockPlusApiCompanion + 39;
            WakelockPlusApi = i5 % 128;
            if (i5 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            activityBankContactsBinding = activityBankContactsBinding3;
        }
        activityBankContactsBinding.WakelockPlusApiCompanion.setAdapter((TransactionOptionsViewAdapter) IsEnabledMessage(578719365, -578719364, SomaXpCardStockLabelValueSkeletonBinding.FlutterError(), new Object[]{this}, SomaXpCardStockLabelValueSkeletonBinding.FlutterError(), zzee.ColorUtils(), SomaXpCardStockLabelValueSkeletonBinding.FlutterError()));
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x005d  */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object ToggleMessageCompanion(java.lang.Object[] r12) {
        /*
            Method dump skipped, instruction units count: 307
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.financeui.bankcontacts.contacts.presentation.BankContactsActivity.ToggleMessageCompanion(java.lang.Object[]):java.lang.Object");
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    private static final Unit FlutterError(BankContactsActivity bankContactsActivity, HeaderLobbyOptionsVO headerLobbyOptionsVO) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 123;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(bankContactsActivity, "");
        ((TransactionOptionsViewAdapter) IsEnabledMessage(578719365, -578719364, SomaXpCardStockLabelValueSkeletonBinding.FlutterError(), new Object[]{bankContactsActivity}, SomaXpCardStockLabelValueSkeletonBinding.FlutterError(), zzee.ColorUtils(), SomaXpCardStockLabelValueSkeletonBinding.FlutterError())).ColorUtils.IsEnabledMessage((List<T>) headerLobbyOptionsVO.getOptions());
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApi + 5;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit ColorUtils(BankContactsActivity bankContactsActivity, Unit unit) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 105;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(bankContactsActivity, "");
        Intrinsics.checkNotNullParameter(unit, "");
        bankContactsActivity.ToggleMessageCompanion();
        Unit unit2 = Unit.INSTANCE;
        int i4 = WakelockPlusApi + 65;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit2;
    }

    private static final Unit ToggleMessageCompanion(BankContactsActivity bankContactsActivity, Unit unit) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 5;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(bankContactsActivity, "");
            Intrinsics.checkNotNullParameter(unit, "");
            bankContactsActivity.WakelockPlusApiCompanion();
            Unit unit2 = Unit.INSTANCE;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(bankContactsActivity, "");
        Intrinsics.checkNotNullParameter(unit, "");
        bankContactsActivity.WakelockPlusApiCompanion();
        Unit unit3 = Unit.INSTANCE;
        int i3 = WakelockPlusApi + 89;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        return unit3;
    }

    private static final Unit ColorUtilsCompanion(BankContactsActivity bankContactsActivity, Unit unit) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(bankContactsActivity, "");
        Intrinsics.checkNotNullParameter(unit, "");
        BankContactsActivity bankContactsActivity2 = bankContactsActivity;
        FinanceDeepLinkExtKt.FlutterError(bankContactsActivity2, new TransferenceBetweenMyAccountsDeeplink(FinanceStringExtKt.FlutterError(ContextExtKt.IsEnabledMessageCompanion(bankContactsActivity2, "scheme_app")), true).ColorUtils());
        Unit unit2 = Unit.INSTANCE;
        int i2 = WakelockPlusApiCompanion + 3;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        return unit2;
    }

    private final void WakelockPlusApiCompanionExternalSyntheticLambda0() {
        int i = 2 % 2;
        BankContactsActivity bankContactsActivity = this;
        ((BankContactsViewModel) IsEnabledMessage(1693472140, -1693472137, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.fingerprint_or_screen_lock_prompt_message).substring(0, 4).codePointAt(2) + 39508925, new Object[]{this}, zzee.ColorUtils(), SomaXpCardStockLabelValueSkeletonBinding.FlutterError(), SomaXpCardStockLabelValueSkeletonBinding.FlutterError())).WakelockPlusApiCompanioncodec2().observe(bankContactsActivity, new BankContactsActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.financeui.bankcontacts.contacts.presentation.BankContactsActivity$$ExternalSyntheticLambda4
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 33;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                BankContactsActivity bankContactsActivity2 = this.ColorUtils;
                BankContactsViewModelState bankContactsViewModelState = (BankContactsViewModelState) obj;
                if (i4 == 0) {
                    return BankContactsActivity.FlutterError(bankContactsActivity2, bankContactsViewModelState);
                }
                BankContactsActivity.FlutterError(bankContactsActivity2, bankContactsViewModelState);
                throw null;
            }
        }));
        ((BankContactsViewModel) IsEnabledMessage(1693472140, -1693472137, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.fingerprint_or_screen_lock_prompt_message).substring(0, 4).codePointAt(2) + 39508925, new Object[]{this}, zzee.ColorUtils(), SomaXpCardStockLabelValueSkeletonBinding.FlutterError(), SomaXpCardStockLabelValueSkeletonBinding.FlutterError())).ToggleMessageCompanion().observe(bankContactsActivity, new BankContactsActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.financeui.bankcontacts.contacts.presentation.BankContactsActivity$$ExternalSyntheticLambda5
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 113;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtilsCompanion = BankContactsActivity.ColorUtilsCompanion(this.ColorUtils, (HeaderLobbyOptionsVO) obj);
                int i5 = IsEnabledMessageCompanion + 107;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtilsCompanion;
            }
        }));
        ((SingleLiveEvent) BankContactsViewModel.IsEnabledMessage(StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), 2053397373, -2053397373, StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), new Object[]{(BankContactsViewModel) IsEnabledMessage(1693472140, -1693472137, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.fingerprint_or_screen_lock_prompt_message).substring(0, 4).codePointAt(2) + 39508925, new Object[]{this}, zzee.ColorUtils(), SomaXpCardStockLabelValueSkeletonBinding.FlutterError(), SomaXpCardStockLabelValueSkeletonBinding.FlutterError())})).observe(bankContactsActivity, new BankContactsActivity$sam$androidx_lifecycle_Observer$0(new BankContactsActivity$startListeners$3(this)));
        ((BankContactsViewModel) IsEnabledMessage(1693472140, -1693472137, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.fingerprint_or_screen_lock_prompt_message).substring(0, 4).codePointAt(2) + 39508925, new Object[]{this}, zzee.ColorUtils(), SomaXpCardStockLabelValueSkeletonBinding.FlutterError(), SomaXpCardStockLabelValueSkeletonBinding.FlutterError())).WakelockPlusApiCompanionExternalSyntheticLambda1().observe(bankContactsActivity, new BankContactsActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.financeui.bankcontacts.contacts.presentation.BankContactsActivity$$ExternalSyntheticLambda6
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 115;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    BankContactsActivity.FlutterError(this.ColorUtils, (Unit) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unitFlutterError = BankContactsActivity.FlutterError(this.ColorUtils, (Unit) obj);
                int i4 = IsEnabledMessage + 111;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 9 / 0;
                }
                return unitFlutterError;
            }
        }));
        ((SingleLiveEvent) BankContactsViewModel.IsEnabledMessage(StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), -152379563, 152379567, StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), new Object[]{(BankContactsViewModel) IsEnabledMessage(1693472140, -1693472137, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.fingerprint_or_screen_lock_prompt_message).substring(0, 4).codePointAt(2) + 39508925, new Object[]{this}, zzee.ColorUtils(), SomaXpCardStockLabelValueSkeletonBinding.FlutterError(), SomaXpCardStockLabelValueSkeletonBinding.FlutterError())})).observe(bankContactsActivity, new BankContactsActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.financeui.bankcontacts.contacts.presentation.BankContactsActivity$$ExternalSyntheticLambda7
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 103;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessageCompanion = BankContactsActivity.IsEnabledMessageCompanion(this.FlutterError, (Unit) obj);
                int i5 = ColorUtils + 25;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return unitIsEnabledMessageCompanion;
                }
                throw null;
            }
        }));
        ((BankContactsViewModel) IsEnabledMessage(1693472140, -1693472137, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.fingerprint_or_screen_lock_prompt_message).substring(0, 4).codePointAt(2) + 39508925, new Object[]{this}, zzee.ColorUtils(), SomaXpCardStockLabelValueSkeletonBinding.FlutterError(), SomaXpCardStockLabelValueSkeletonBinding.FlutterError())).WakelockPlusApiCodec().observe(bankContactsActivity, new BankContactsActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.financeui.bankcontacts.contacts.presentation.BankContactsActivity$$ExternalSyntheticLambda8
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 59;
                IsEnabledMessage = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 == 0) {
                    obj2.hashCode();
                    throw null;
                }
                Unit unit = (Unit) BankContactsActivity.IsEnabledMessage(-1853346939, 1853346946, zzee.ColorUtils(), new Object[]{this.IsEnabledMessageCompanion, (Unit) obj}, zzee.ColorUtils(), zzee.ColorUtils(), zzee.ColorUtils());
                int i4 = IsEnabledMessage + 125;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    return unit;
                }
                throw null;
            }
        }));
        ((BankContactsViewModel) IsEnabledMessage(1693472140, -1693472137, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.fingerprint_or_screen_lock_prompt_message).substring(0, 4).codePointAt(2) + 39508925, new Object[]{this}, zzee.ColorUtils(), SomaXpCardStockLabelValueSkeletonBinding.FlutterError(), SomaXpCardStockLabelValueSkeletonBinding.FlutterError())).Messages_gKt().observe(bankContactsActivity, new BankContactsActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.financeui.bankcontacts.contacts.presentation.BankContactsActivity$$ExternalSyntheticLambda9
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 3;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessage = BankContactsActivity.IsEnabledMessage(this.ColorUtils, (String) obj);
                int i5 = IsEnabledMessage + 65;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return unitIsEnabledMessage;
                }
                throw null;
            }
        }));
        int i2 = WakelockPlusApiCompanion + 37;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit ColorUtils(BankContactsActivity bankContactsActivity, String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 45;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(bankContactsActivity, "");
        Intrinsics.checkNotNullParameter(str, "");
        bankContactsActivity.IsEnabledMessage(str);
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApi + 49;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void ColorUtils(BankContact p0) {
        Intent intentIsEnabledMessageCompanion;
        int i;
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanion + 53;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 == 0) {
            intentIsEnabledMessageCompanion = getNavigator().IsEnabledMessageCompanion(this, ToBankContactsDetailNavDirection.INSTANCE.set(p0));
            i = 7913;
        } else {
            intentIsEnabledMessageCompanion = getNavigator().IsEnabledMessageCompanion(this, ToBankContactsDetailNavDirection.INSTANCE.set(p0));
            i = 1550;
        }
        startActivityForResult(intentIsEnabledMessageCompanion, i);
        int i4 = WakelockPlusApiCompanion + 107;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void ToggleMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 5;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        DebounceClickListener.Companion companion = DebounceClickListener.INSTANCE;
        ActivityBankContactsBinding activityBankContactsBinding = this.ColorUtilsCompanion;
        Object obj = null;
        if (activityBankContactsBinding == null) {
            int i4 = WakelockPlusApiCompanion + 115;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i6 = WakelockPlusApi + 125;
            WakelockPlusApiCompanion = i6 % 128;
            int i7 = i6 % 2;
            activityBankContactsBinding = null;
        }
        FinanceCellBetweenMyXpAccountsView financeCellBetweenMyXpAccountsView = activityBankContactsBinding.ColorUtils;
        Intrinsics.checkNotNullExpressionValue(financeCellBetweenMyXpAccountsView, "");
        DebounceClickListener.Companion.IsEnabledMessage(financeCellBetweenMyXpAccountsView, new Function0() { // from class: br.com.xpinc.financeui.bankcontacts.contacts.presentation.BankContactsActivity$$ExternalSyntheticLambda3
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i8 = 2 % 2;
                int i9 = FlutterError + 31;
                ColorUtils = i9 % 128;
                int i10 = i9 % 2;
                BankContactsActivity bankContactsActivity = this.IsEnabledMessageCompanion;
                if (i10 == 0) {
                    return BankContactsActivity.IsEnabledMessageCompanion(bankContactsActivity);
                }
                BankContactsActivity.IsEnabledMessageCompanion(bankContactsActivity);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        int i8 = WakelockPlusApiCompanion + 83;
        WakelockPlusApi = i8 % 128;
        if (i8 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x00d6 A[PHI: r10
      0x00d6: PHI (r10v2 char) = (r10v1 char), (r10v14 char) binds: [B:126:0x00d4, B:122:0x00c9] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void b(boolean r25, int[] r26, byte[] r27, java.lang.Object[] r28) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 678
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.financeui.bankcontacts.contacts.presentation.BankContactsActivity.b(boolean, int[], byte[], java.lang.Object[]):void");
    }

    private static final Unit ToggleMessageCompanion(BankContactsActivity bankContactsActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 109;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(bankContactsActivity, "");
        ((BankContactsViewModel) IsEnabledMessage(1693472140, -1693472137, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.fingerprint_or_screen_lock_prompt_message).substring(0, 4).codePointAt(2) + 39508925, new Object[]{bankContactsActivity}, zzee.ColorUtils(), SomaXpCardStockLabelValueSkeletonBinding.FlutterError(), SomaXpCardStockLabelValueSkeletonBinding.FlutterError())).ToggleMessage();
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanion + 17;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private final void ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 5;
        int i3 = i2 % 128;
        WakelockPlusApiCompanion = i3;
        int i4 = i2 % 2;
        ActivityBankContactsBinding activityBankContactsBinding = this.ColorUtilsCompanion;
        Object obj = null;
        if (activityBankContactsBinding == null) {
            int i5 = i3 + 53;
            WakelockPlusApi = i5 % 128;
            int i6 = i5 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i6 == 0) {
                obj.hashCode();
                throw null;
            }
            activityBankContactsBinding = null;
        }
        activityBankContactsBinding.IsEnabledMessageCompanion.setError(br.com.xpinc.financeui.bankcontacts.contacts.R.string.ICustomTabsCallback);
        int i7 = WakelockPlusApi + 7;
        WakelockPlusApiCompanion = i7 % 128;
        if (i7 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    private final void WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 29;
        int i3 = i2 % 128;
        WakelockPlusApi = i3;
        int i4 = i2 % 2;
        ActivityBankContactsBinding activityBankContactsBinding = this.ColorUtilsCompanion;
        if (activityBankContactsBinding == null) {
            int i5 = i3 + 119;
            WakelockPlusApiCompanion = i5 % 128;
            int i6 = i5 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i6 != 0) {
                int i7 = 63 / 0;
            }
            int i8 = WakelockPlusApi + 1;
            WakelockPlusApiCompanion = i8 % 128;
            int i9 = i8 % 2;
            activityBankContactsBinding = null;
        }
        activityBankContactsBinding.IsEnabledMessageCompanion.ColorUtils();
    }

    private final void IsEnabledMessageCompanion(LobbyNavigationState p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 49;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            boolean z = p0 instanceof LobbyNavigationState.NavigateUsingDeeplink;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (p0 instanceof LobbyNavigationState.NavigateUsingDeeplink) {
            FinanceDeepLinkExtKt.FlutterError(this, ((LobbyNavigationState.NavigateUsingDeeplink) p0).FlutterError());
            int i3 = WakelockPlusApiCompanion + 109;
            WakelockPlusApi = i3 % 128;
            int i4 = i3 % 2;
        }
        int i5 = WakelockPlusApiCompanion + 95;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        BankContactsActivity bankContactsActivity = (BankContactsActivity) objArr[0];
        final boolean zBooleanValue = ((Boolean) objArr[1]).booleanValue();
        int i = 2 % 2;
        ActivityBankContactsBinding activityBankContactsBinding = bankContactsActivity.ColorUtilsCompanion;
        if (activityBankContactsBinding == null) {
            int i2 = WakelockPlusApiCompanion + 83;
            WakelockPlusApi = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityBankContactsBinding = null;
        }
        ViewGroup.LayoutParams layoutParams = activityBankContactsBinding.IsEnabledMessage.getLayoutParams();
        CoordinatorLayout.LayoutParams layoutParams2 = layoutParams instanceof CoordinatorLayout.LayoutParams ? (CoordinatorLayout.LayoutParams) layoutParams : null;
        AppBarLayout.Behavior behavior = new AppBarLayout.Behavior();
        behavior.setDragCallback(new AppBarLayout.Behavior.DragCallback() { // from class: br.com.xpinc.financeui.bankcontacts.contacts.presentation.BankContactsActivity$setAppBarBehavior$1
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior.BaseDragCallback
            public final boolean canDrag(AppBarLayout p0) {
                int i4 = 2 % 2;
                int i5 = ColorUtils + 71;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                Intrinsics.checkNotNullParameter(p0, "");
                boolean z = zBooleanValue;
                int i7 = ColorUtils + 113;
                ColorUtilsCompanion = i7 % 128;
                int i8 = i7 % 2;
                return z;
            }
        });
        if (layoutParams2 != null) {
            layoutParams2.ColorUtils(behavior);
            int i4 = WakelockPlusApiCompanion + 9;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
        }
        return null;
    }

    private final void IsEnabledMessage(String p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 17;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        FlutterCrossingManager.DefaultImpls.crossToFlutter$default(getFlutterCrossingManager(), this, p0, false, 4, null);
        int i4 = WakelockPlusApiCompanion + 67;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 83 / 0;
        }
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 111;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char cArgb = (char) Color.argb(0, 0, 0, 0);
            int packedPositionGroup = ExpandableListView.getPackedPositionGroup(0L) + 872;
            int packedPositionGroup2 = ExpandableListView.getPackedPositionGroup(0L) + 35;
            byte[] bArr = $$a;
            byte b = bArr[15];
            Object[] objArr2 = new Object[1];
            a(b, b, (byte) (-bArr[34]), objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(cArgb, packedPositionGroup, packedPositionGroup2, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b(false, new int[]{0, 22, 0, 0}, new byte[]{1, 1, 0, 0, 1, 0, 1, 0, 1, 0, 1, 1, 0, 0, 1, 1, 0, 0, 1, 1, 0, 0}, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b(true, new int[]{22, 15, 0, 0}, new byte[]{1, 0, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 1, 1, 1}, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char cIndexOf = (char) TextUtils.indexOf("", "", 0);
            int offsetAfter = TextUtils.getOffsetAfter("", 0) + 872;
            int mode = View.MeasureSpec.getMode(0) + 35;
            byte[] bArr2 = $$a;
            Object[] objArr5 = new Object[1];
            a((byte) (-bArr2[18]), (byte) (-bArr2[23]), bArr2[22], objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf, offsetAfter, mode, -1719256914, false, (String) objArr5[0], null);
        }
        if (j != ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object[] objArr6 = new Object[1];
            b(true, new int[]{37, 16, 32, 0}, new byte[]{1, 0, 1, 1, 0, 0, 1, 1, 1, 1, 1, 0, 1, 1, 1, 1}, objArr6);
            Class<?> cls2 = Class.forName((String) objArr6[0]);
            Object[] objArr7 = new Object[1];
            b(true, new int[]{53, 16, 0, 15}, new byte[]{0, 1, 0, 1, 1, 0, 1, 1, 1, 1, 1, 0, 1, 1, 1, 0}, objArr7);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr7[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr8 = {-1959796712};
                Object objColorUtils3 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils3 == null) {
                    objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getWindowTouchSlop() >> 8), 1188 - (ViewConfiguration.getLongPressTimeout() >> 16), Drawable.resolveOpacity(0, 0) + 33, 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr9 = {Integer.valueOf(iIntValue), 0, -1373634892, ((Constructor) objColorUtils3).newInstance(objArr8), false};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils4 == null) {
                    char doubleTapTimeout = (char) (ViewConfiguration.getDoubleTapTimeout() >> 16);
                    int i4 = 873 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1));
                    int i5 = (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 34;
                    byte[] bArr3 = $$a;
                    Object[] objArr10 = new Object[1];
                    a(bArr3[8], bArr3[24], bArr3[15], objArr10);
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion(doubleTapTimeout, i4, i5, -905420359, false, (String) objArr10[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (1 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))), ImageFormat.getBitsPerPixel(0) + 1091, 52 - TextUtils.getOffsetBefore("", 0)), Boolean.TYPE});
                }
                Object[] objArr11 = (Object[]) ((Method) objColorUtils4).invoke(null, objArr9);
                Object objColorUtils5 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils5 == null) {
                    int gidForName = Process.getGidForName("") + 873;
                    int scrollDefaultDelay = (ViewConfiguration.getScrollDefaultDelay() >> 16) + 35;
                    byte[] bArr4 = $$a;
                    Object[] objArr12 = new Object[1];
                    a(bArr4[8], bArr4[24], bArr4[15], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion((char) ((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) - 1), gidForName, scrollDefaultDelay, 1224434860, false, (String) objArr12[0], null);
                }
                ((Field) objColorUtils5).set(null, objArr11);
                try {
                    Object[] objArr13 = new Object[1];
                    b(false, new int[]{0, 22, 0, 0}, new byte[]{1, 1, 0, 0, 1, 0, 1, 0, 1, 0, 1, 1, 0, 0, 1, 1, 0, 0, 1, 1, 0, 0}, objArr13);
                    Class<?> cls3 = Class.forName((String) objArr13[0]);
                    Object[] objArr14 = new Object[1];
                    b(true, new int[]{22, 15, 0, 0}, new byte[]{1, 0, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 1, 1, 1}, objArr14);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr14[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils6 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils6 == null) {
                        char cIndexOf2 = (char) TextUtils.indexOf("", "", 0, 0);
                        int jumpTapTimeout = 872 - (ViewConfiguration.getJumpTapTimeout() >> 16);
                        int iArgb = Color.argb(0, 0, 0, 0) + 35;
                        byte[] bArr5 = $$a;
                        Object[] objArr15 = new Object[1];
                        a((byte) (-bArr5[18]), (byte) (-bArr5[23]), bArr5[22], objArr15);
                        objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf2, jumpTapTimeout, iArgb, -1719256914, false, (String) objArr15[0], null);
                    }
                    ((Field) objColorUtils6).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils7 == null) {
                        char c = (char) (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1));
                        int iIndexOf = 872 - TextUtils.indexOf("", "", 0);
                        int trimmedLength = TextUtils.getTrimmedLength("") + 35;
                        byte[] bArr6 = $$a;
                        byte b2 = bArr6[15];
                        Object[] objArr16 = new Object[1];
                        a(b2, b2, (byte) (-bArr6[34]), objArr16);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(c, iIndexOf, trimmedLength, 573025130, false, (String) objArr16[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf2);
                    objArr = objArr11;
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
        } else {
            int i6 = WakelockPlusApiCompanion + 27;
            WakelockPlusApi = i6 % 128;
            int i7 = i6 % 2;
            Object objColorUtils8 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils8 == null) {
                char offsetAfter2 = (char) TextUtils.getOffsetAfter("", 0);
                int iIndexOf2 = TextUtils.indexOf((CharSequence) "", '0', 0) + 873;
                int tapTimeout = (ViewConfiguration.getTapTimeout() >> 16) + 35;
                byte[] bArr7 = $$a;
                Object[] objArr17 = new Object[1];
                a(bArr7[8], bArr7[24], bArr7[15], objArr17);
                objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(offsetAfter2, iIndexOf2, tapTimeout, 1224434860, false, (String) objArr17[0], null);
            }
            Object[] objArr18 = (Object[]) ((Field) objColorUtils8).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i8 = ((int[]) objArr18[2])[0];
            int i9 = ((int[]) objArr18[3])[0];
            String[] strArr = (String[]) objArr18[1];
            int i10 = (((((~((-484909392) | r1)) | 403054922) * (-283)) - 743983534) + ((~(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getConfiguration().screenHeightDp | (-81854470))) * 283)) - 1373634892;
            int i11 = (i10 << 13) ^ i10;
            int i12 = i11 ^ (i11 >>> 17);
            ((int[]) objArr[0])[0] = i12 ^ (i12 << 5);
        }
        int i13 = ((int[]) objArr[3])[0];
        int i14 = ((int[]) objArr[2])[0];
        if (i14 == i13) {
            Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i15 = ((int[]) objArr[0])[0];
            int i16 = ((int[]) objArr[2])[0];
            int i17 = ((int[]) objArr[3])[0];
            String[] strArr2 = (String[]) objArr[1];
            int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
            int i18 = i15 + 1004538372 + (((~((-151060871) | (~iMaxMemory))) | (~(1004529662 | iMaxMemory))) * (-272)) + (((~((-466985351) | iMaxMemory)) | 315924480) * (-272)) + (((~(iMaxMemory | 466985350)) | 688605182) * 272);
            int i19 = (i18 << 13) ^ i18;
            int i20 = i19 ^ (i19 >>> 17);
            ((int[]) objArr19[0])[0] = i20 ^ (i20 << 5);
            return;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr3 = (String[]) objArr[1];
        if (strArr3 != null) {
            int i21 = WakelockPlusApi + 35;
            WakelockPlusApiCompanion = i21 % 128;
            int i22 = i21 % 2;
            for (String str : strArr3) {
                arrayList.add(str);
            }
        }
        int[] iArr = new int[i14];
        int i23 = i14 - 1;
        iArr[i23] = 1;
        Toast.makeText((Context) null, iArr[((i14 * i23) % 2) - 1], 1).show();
        Object[] objArr20 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i24 = ((int[]) objArr[0])[0];
        int i25 = ((int[]) objArr[2])[0];
        int i26 = ((int[]) objArr[3])[0];
        String[] strArr4 = (String[]) objArr[1];
        int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
        int i27 = ~iFreeMemory;
        int i28 = (~((-399100893) | i27)) | 315146836;
        int i29 = ~(iFreeMemory | (-672535585));
        int i30 = i24 + (-259516328) + ((i28 | i29) * (-713)) + (i29 * 1426) + ((~((-756489641) | i27)) * 713);
        int i31 = (i30 << 13) ^ i30;
        int i32 = i31 ^ (i31 >>> 17);
        ((int[]) objArr20[0])[0] = i32 ^ (i32 << 5);
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        BankContactsActivity bankContactsActivity = (BankContactsActivity) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 9;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        TransactionOptionsViewAdapter transactionOptionsViewAdapter = (TransactionOptionsViewAdapter) IsEnabledMessage(-127698539, 127698543, zzee.ColorUtils(), new Object[]{bankContactsActivity}, zzee.ColorUtils(), zzee.ColorUtils(), zzee.ColorUtils());
        int i3 = WakelockPlusApi + 99;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        return transactionOptionsViewAdapter;
    }

    static void IsEnabledMessage() {
        Messages_gKt = new char[]{7789, 7738, 7732, 7734, 7725, 7729, 7739, 7700, 7699, 7724, 7693, 7709, 7739, 7723, 7726, 7729, 7732, 7685, 7690, 7728, 7732, 7738, 7791, 7732, 7734, 7731, 7725, 7739, 7742, 7686, 7686, 7737, 7729, 7724, 7733, 7739, 7733, 7707, 7892, 7889, 7886, 7883, 7899, 7741, 7735, 7895, 7898, 7899, 7728, 7738, 7894, 7894, 7896, 7791, 7732, 7684, 7688, 7728, 7735, 7689, 7741, 7723, 7731, 7731, 7724, 7732, 7737, 7739, 7738};
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 31;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = WakelockPlusApi + 55;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 89;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        int i4 = WakelockPlusApi + 69;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 121;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        if (i3 == 0) {
            throw null;
        }
    }

    public final void setPixIntentHandler(IPixIntentHandler iPixIntentHandler) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 69;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(iPixIntentHandler, "");
        this.pixIntentHandler = iPixIntentHandler;
        int i4 = WakelockPlusApi + 113;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setNavigator(Navigator navigator) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 9;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(navigator, "");
        this.navigator = navigator;
        int i4 = WakelockPlusApiCompanion + 53;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public final void setFlutterCrossingManager(FlutterCrossingManager flutterCrossingManager) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 31;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(flutterCrossingManager, "");
        this.flutterCrossingManager = flutterCrossingManager;
        if (i3 == 0) {
            throw null;
        }
    }

    private static final TransactionOptionsViewAdapter ToggleMessage(BankContactsActivity bankContactsActivity) {
        return (TransactionOptionsViewAdapter) IsEnabledMessage(-127698539, 127698543, zzee.ColorUtils(), new Object[]{bankContactsActivity}, zzee.ColorUtils(), zzee.ColorUtils(), zzee.ColorUtils());
    }

    private static final Unit IsEnabledMessage(BankContactsActivity bankContactsActivity, BankContactsViewModelState bankContactsViewModelState) {
        return (Unit) IsEnabledMessage(1598778242, -1598778237, zzee.ColorUtils(), new Object[]{bankContactsActivity, bankContactsViewModelState}, zzee.ColorUtils(), zzee.ColorUtils(), zzee.ColorUtils());
    }

    private final void Messages_gKt() {
        IsEnabledMessage(1676557105, -1676557105, SomaXpCardStockLabelValueSkeletonBinding.FlutterError(), new Object[]{this}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(4) - 791339719, 1018521596 + ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length(), zzee.ColorUtils());
    }

    private final void FlutterError(boolean p0) {
        IsEnabledMessage(-149967498, 149967504, zzee.ColorUtils(), new Object[]{this, Boolean.valueOf(p0)}, SomaXpCardStockLabelValueSkeletonBinding.FlutterError(), SomaXpCardStockLabelValueSkeletonBinding.FlutterError(), SomaXpCardStockLabelValueSkeletonBinding.FlutterError());
    }

    private final BankContactsViewModel IsEnabledMessageCompanion() {
        return (BankContactsViewModel) IsEnabledMessage(1693472140, -1693472137, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.fingerprint_or_screen_lock_prompt_message).substring(0, 4).codePointAt(2) + 39508925, new Object[]{this}, zzee.ColorUtils(), SomaXpCardStockLabelValueSkeletonBinding.FlutterError(), SomaXpCardStockLabelValueSkeletonBinding.FlutterError());
    }

    private final TransactionOptionsViewAdapter ColorUtils() {
        return (TransactionOptionsViewAdapter) IsEnabledMessage(578719365, -578719364, SomaXpCardStockLabelValueSkeletonBinding.FlutterError(), new Object[]{this}, SomaXpCardStockLabelValueSkeletonBinding.FlutterError(), zzee.ColorUtils(), SomaXpCardStockLabelValueSkeletonBinding.FlutterError());
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(BankContactsActivity bankContactsActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 37;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            ToggleMessageCompanion(bankContactsActivity);
            throw null;
        }
        Unit unitToggleMessageCompanion = ToggleMessageCompanion(bankContactsActivity);
        int i3 = WakelockPlusApi + 35;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        return unitToggleMessageCompanion;
    }

    public static /* synthetic */ Unit IsEnabledMessage(BankContactsActivity bankContactsActivity, String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 5;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtils(bankContactsActivity, str);
        }
        ColorUtils(bankContactsActivity, str);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(BankContactsActivity bankContactsActivity, Unit unit) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 45;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return ToggleMessageCompanion(bankContactsActivity, unit);
        }
        ToggleMessageCompanion(bankContactsActivity, unit);
        throw null;
    }

    public static /* synthetic */ Unit FlutterError(BankContactsActivity bankContactsActivity, Unit unit) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 87;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils(bankContactsActivity, unit);
        }
        ColorUtils(bankContactsActivity, unit);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit FlutterError(BankContactsActivity bankContactsActivity, BankContactsViewModelState bankContactsViewModelState) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 77;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return (Unit) IsEnabledMessage(1598778242, -1598778237, zzee.ColorUtils(), new Object[]{bankContactsActivity, bankContactsViewModelState}, zzee.ColorUtils(), zzee.ColorUtils(), zzee.ColorUtils());
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(BankContactsActivity bankContactsActivity, HeaderLobbyOptionsVO headerLobbyOptionsVO) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 85;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(bankContactsActivity, headerLobbyOptionsVO);
        int i4 = WakelockPlusApi + 47;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 93 / 0;
        }
        return unitFlutterError;
    }

    public static /* synthetic */ Unit IsEnabledMessage(BankContactsActivity bankContactsActivity, Unit unit) {
        return (Unit) IsEnabledMessage(-1853346939, 1853346946, zzee.ColorUtils(), new Object[]{bankContactsActivity, unit}, zzee.ColorUtils(), zzee.ColorUtils(), zzee.ColorUtils());
    }

    public static /* synthetic */ TransactionOptionsViewAdapter ColorUtilsCompanion(BankContactsActivity bankContactsActivity) {
        return (TransactionOptionsViewAdapter) IsEnabledMessage(600100731, -600100729, zzee.ColorUtils(), new Object[]{bankContactsActivity}, zzee.ColorUtils(), zzee.ColorUtils(), zzee.ColorUtils());
    }

    public static /* synthetic */ Unit ColorUtils(BankContactsActivity bankContactsActivity, SomaXpSimpleFilterResultVO somaXpSimpleFilterResultVO) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 3;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion(bankContactsActivity, somaXpSimpleFilterResultVO);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(bankContactsActivity, somaXpSimpleFilterResultVO);
        int i3 = WakelockPlusApi + 49;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        return unitIsEnabledMessageCompanion;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(BankContactsActivity bankContactsActivity, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 65;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(bankContactsActivity, view);
        int i4 = WakelockPlusApi + 125;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtils;
    }

    public static /* synthetic */ BankContactAdapter IsEnabledMessage(BankContactsActivity bankContactsActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 1;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        BankContactAdapter bankContactAdapterFlutterError = FlutterError(bankContactsActivity);
        if (i3 == 0) {
            int i4 = 71 / 0;
        }
        return bankContactAdapterFlutterError;
    }
}
