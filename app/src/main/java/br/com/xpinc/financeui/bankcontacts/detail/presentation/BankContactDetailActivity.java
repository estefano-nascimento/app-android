package br.com.xpinc.financeui.bankcontacts.detail.presentation;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.FragmentManager;
import androidx.transition.ChangeScroll;
import androidx.transition.TransitionManager;
import br.com.xpinc.finance.navigations.model.bankcontacts.ToBankContactsDetailNavDirection;
import br.com.xpinc.financecomponenents.DebounceClickListener;
import br.com.xpinc.financecomponenents.bottomsheet.transferenceoptions.TransferOptionTypeBottomSheetFragment;
import br.com.xpinc.financecomponenents.bottomsheet.transferenceoptions.domain.SelectedTransferType;
import br.com.xpinc.financecomponenents.extensions.ToolbarExtKt;
import br.com.xpinc.financecomponenents.handler.IPixIntentHandler;
import br.com.xpinc.financeui.bankcontacts.contacts.R;
import br.com.xpinc.financeui.bankcontacts.contacts.databinding.ActivityBankContactDetailBinding;
import br.com.xpinc.financeui.bankcontacts.detail.presentation.BankContactDetailViewModelState;
import br.com.xpinc.financeui.bankcontacts.detail.presentation.model.BankContactListItem;
import br.com.xpinc.financeui.bankcontacts.detail.presentation.recycler.adapter.TransferAccountOptionAccountAdapter;
import br.com.xpinc.global.security.antifraud.R;
import br.com.xpinc.mobile.commons.base.BaseMvvmActivity;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.ViewModelDelegate;
import br.com.xpinc.mobile.commons.navigation.internal.Navigator;
import br.com.xpinc.mobile.commons.navigation.internal.domain.model.IntentResolver;
import br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection;
import com.google.android.gms.internal.gtm.zzqq;
import com.google.apphosting.datastore.testing.DatastoreTestTrace;
import com.google.common.base.Ascii;
import com.qualtrics.digital.SamplingUtil;
import com.xpinc.soma.alerts.SomaAlert;
import com.xpinc.soma.buttons.SomaLoadingButton;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import o.ICustomTabsService;
import o.WakelockPlusApiCompanionExternalSyntheticLambda1;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u0000 82\u00020\u0001:\u00018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$H\u0014J\b\u0010%\u001a\u00020\"H\u0016J\b\u0010&\u001a\u00020\"H\u0002J\u000e\u0010'\u001a\b\u0012\u0004\u0012\u00020\"0(H\u0002J\u000e\u0010)\u001a\b\u0012\u0004\u0012\u00020\"0(H\u0002J\b\u0010*\u001a\u00020\"H\u0002J\b\u0010+\u001a\u00020\"H\u0002J\u0010\u0010,\u001a\u00020\"2\u0006\u0010-\u001a\u00020.H\u0002J\b\u0010/\u001a\u00020\"H\u0002J\u0010\u00100\u001a\u00020\"2\u0006\u00101\u001a\u000202H\u0002J\u001c\u00103\u001a\u00020\"2\b\b\u0001\u00104\u001a\u0002052\b\b\u0002\u00106\u001a\u000207H\u0002R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR+\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u00118B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u001b\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001d\u0010\u001e¨\u00069"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/BankContactDetailActivity;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmActivity;", "<init>", "()V", "navigator", "Lbr/com/xpinc/mobile/commons/navigation/internal/Navigator;", "getNavigator", "()Lbr/com/xpinc/mobile/commons/navigation/internal/Navigator;", "setNavigator", "(Lbr/com/xpinc/mobile/commons/navigation/internal/Navigator;)V", "handler", "Lbr/com/xpinc/financecomponenents/handler/IPixIntentHandler;", "getHandler", "()Lbr/com/xpinc/financecomponenents/handler/IPixIntentHandler;", "setHandler", "(Lbr/com/xpinc/financecomponenents/handler/IPixIntentHandler;)V", "<set-?>", "Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/BankContactDetailViewModel;", "vm", "getVm", "()Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/BankContactDetailViewModel;", "setVm", "(Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/BankContactDetailViewModel;)V", "vm$delegate", "Lbr/com/xpinc/mobile/commons/base/ViewModelDelegate;", "binding", "Lbr/com/xpinc/financeui/bankcontacts/contacts/databinding/ActivityBankContactDetailBinding;", "accountsAdapter", "Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/recycler/adapter/TransferAccountOptionAccountAdapter;", "getAccountsAdapter", "()Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/recycler/adapter/TransferAccountOptionAccountAdapter;", "accountsAdapter$delegate", "Lkotlin/Lazy;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "finish", "setupToolbar", "getEditAction", "Lkotlin/Function0;", "getCancelAction", "bindRecyclerView", "startListeners", "onNavigate", "navDirection", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "setupUi", "onDeleteContactAccountClick", "bankContactListItem", "Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/model/BankContactListItem;", "showSomaAlert", "messageRes", "", "isSuccess", "", "Companion", "contacts_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BankContactDetailActivity extends BaseMvvmActivity {
    public static final Companion IsEnabledMessage;
    static final /* synthetic */ KProperty<Object>[] IsEnabledMessageCompanion;
    private static char Messages_gKt;
    private static char ToggleMessageCompanion;
    private static char WakelockPlusApi;
    private static char WakelockPlusApiCompanion;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final ViewModelDelegate ColorUtils;
    private final Lazy ColorUtilsCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.financeui.bankcontacts.detail.presentation.BankContactDetailActivity$$ExternalSyntheticLambda7
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = ColorUtils + 17;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            TransferAccountOptionAccountAdapter transferAccountOptionAccountAdapterWakelockPlusApiCompanion = BankContactDetailActivity.WakelockPlusApiCompanion(this.IsEnabledMessageCompanion);
            int i4 = ColorUtils + 3;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return transferAccountOptionAccountAdapterWakelockPlusApiCompanion;
        }
    });
    private ActivityBankContactDetailBinding FlutterError;

    @Inject
    public IPixIntentHandler handler;

    @Inject
    public Navigator navigator;
    private static final byte[] $$c = {Ascii.SO, 70, 56, 4};
    private static final int $$d = 2;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {96, 16, 65, -32, 42, -46, 41, -13, 1, 10, -7, -1, -23, Ascii.CAN, Ascii.SO, 0, -18, 6, -2, -34, 44, -2, 3, -15, Ascii.CR, -5, 6, -1, 44, -3, 3, 3, -29, Ascii.US, -11, 3, 7, 38, 9, -1, 0, -15, Ascii.CR, -45, 45, 0, -3, 3};
    private static final int $$b = DatastoreTestTrace.FirestoreV1Action.DATABASE_CONTENTS_BEFORE_ACTION_FIELD_NUMBER;
    private static int WakelockPlusApiCompanioncodec2 = 0;
    private static int ToggleMessage = 0;
    private static int ArtificialStackFrames = 1;

    /* JADX WARN: Removed duplicated region for block: B:20:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0024  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0024 -> B:23:0x0028). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(short r5, int r6, int r7) {
        /*
            byte[] r0 = br.com.xpinc.financeui.bankcontacts.detail.presentation.BankContactDetailActivity.$$c
            int r5 = r5 * 2
            int r5 = 3 - r5
            int r6 = r6 * 4
            int r6 = 1 - r6
            int r7 = r7 * 4
            int r7 = r7 + 107
            byte[] r1 = new byte[r6]
            r2 = 0
            if (r0 != 0) goto L16
            r4 = r6
            r3 = r2
            goto L28
        L16:
            r3 = r2
        L17:
            byte r4 = (byte) r7
            r1[r3] = r4
            int r3 = r3 + 1
            if (r3 != r6) goto L24
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            return r5
        L24:
            int r5 = r5 + 1
            r4 = r0[r5]
        L28:
            int r7 = r7 + r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.financeui.bankcontacts.detail.presentation.BankContactDetailActivity.$$e(short, int, int):java.lang.String");
    }

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
        int i7 = ~i6;
        int i8 = ~i4;
        int i9 = ~i2;
        int i10 = (~(i7 | i8 | i9)) | (~(i4 | i2));
        int i11 = ~(i7 | i9);
        int i12 = i4 | i11;
        int i13 = (~(i2 | i6)) | i11 | (~(i8 | i6));
        int i14 = i6 + i4 + i3 + (296844165 * i5) + (1729652556 * i);
        int i15 = i14 * i14;
        int i16 = ((i6 * 599922083) - 580124672) + (599922083 * i4) + (2088888926 * i10) + ((-117189444) * i12) + ((-2088888926) * i13) + ((-1606156288) * i3) + ((-279707648) * i5) + ((-265289728) * i) + (2117271552 * i15);
        int i17 = (i6 * (-1181628991)) + 1322814002 + (i4 * (-1181628991)) + (i10 * (-118)) + (i12 * (-236)) + (i13 * 118) + (i3 * (-1181629109)) + (i5 * (-698251017)) + (i * 1773125444) + (i15 * 938541056);
        switch (i16 + (i17 * i17 * (-109772800))) {
            case 1:
                return ColorUtils(objArr);
            case 2:
                return ColorUtilsCompanion(objArr);
            case 3:
                BankContactDetailActivity bankContactDetailActivity = (BankContactDetailActivity) objArr[0];
                BankContactListItem bankContactListItem = (BankContactListItem) objArr[1];
                int i18 = 2 % 2;
                int i19 = ToggleMessage + 101;
                ArtificialStackFrames = i19 % 128;
                int i20 = i19 % 2;
                ColorUtils(bankContactDetailActivity, bankContactListItem);
                int i21 = ToggleMessage + 13;
                ArtificialStackFrames = i21 % 128;
                int i22 = i21 % 2;
                return null;
            case 4:
                return FlutterError(objArr);
            case 5:
                return IsEnabledMessage(objArr);
            case 6:
                return WakelockPlusApiCompanion(objArr);
            case 7:
                return ToggleMessage(objArr);
            default:
                return IsEnabledMessageCompanion(objArr);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0024  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0024 -> B:23:0x0028). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(short r5, short r6, byte r7, java.lang.Object[] r8) {
        /*
            int r6 = r6 * 3
            int r6 = r6 + 4
            byte[] r0 = br.com.xpinc.financeui.bankcontacts.detail.presentation.BankContactDetailActivity.$$a
            int r1 = r5 + 10
            int r7 = r7 * 3
            int r7 = r7 + 67
            byte[] r1 = new byte[r1]
            int r5 = r5 + 9
            r2 = 0
            if (r0 != 0) goto L16
            r4 = r6
            r3 = r2
            goto L28
        L16:
            r3 = r2
        L17:
            byte r4 = (byte) r7
            r1[r3] = r4
            if (r3 != r5) goto L24
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            r8[r2] = r5
            return
        L24:
            int r3 = r3 + 1
            r4 = r0[r6]
        L28:
            int r6 = r6 + 1
            int r7 = r7 + r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.financeui.bankcontacts.detail.presentation.BankContactDetailActivity.a(short, short, byte, java.lang.Object[]):void");
    }

    public BankContactDetailActivity() {
        final BankContactDetailActivity bankContactDetailActivity = this;
        this.ColorUtils = new ViewModelDelegate(Reflection.getOrCreateKotlinClass(BankContactDetailViewModel.class), bankContactDetailActivity, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.financeui.bankcontacts.detail.presentation.BankContactDetailActivity$special$$inlined$appViewModel$1
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            private DaggerViewModelFactory IsEnabledMessageCompanion() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 125;
                IsEnabledMessageCompanion = i2 % 128;
                if (i2 % 2 != 0) {
                    bankContactDetailActivity.getVmFactory();
                    throw null;
                }
                DaggerViewModelFactory vmFactory = bankContactDetailActivity.getVmFactory();
                int i3 = IsEnabledMessage + 59;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    int i4 = 65 / 0;
                }
                return vmFactory;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 91;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory daggerViewModelFactoryIsEnabledMessageCompanion = IsEnabledMessageCompanion();
                if (i3 == 0) {
                    int i4 = 91 / 0;
                }
                return daggerViewModelFactoryIsEnabledMessageCompanion;
            }
        });
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        BankContactDetailActivity bankContactDetailActivity = (BankContactDetailActivity) objArr[0];
        BankContactListItem bankContactListItem = (BankContactListItem) objArr[1];
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 49;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        bankContactDetailActivity.IsEnabledMessageCompanion(bankContactListItem);
        if (i3 == 0) {
            return null;
        }
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        BankContactDetailActivity bankContactDetailActivity = (BankContactDetailActivity) objArr[0];
        NavDirection navDirection = (NavDirection) objArr[1];
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 65;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        bankContactDetailActivity.IsEnabledMessage(navDirection);
        if (i3 != 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = ToggleMessage + 3;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 31 / 0;
        }
        return null;
    }

    public final Navigator getNavigator() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 57;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Navigator navigator = this.navigator;
        if (navigator != null) {
            return navigator;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        int i4 = ArtificialStackFrames + 53;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 95 / 0;
        }
        return null;
    }

    public final IPixIntentHandler getHandler() {
        int i = 2 % 2;
        int i2 = ToggleMessage;
        int i3 = i2 + 13;
        ArtificialStackFrames = i3 % 128;
        int i4 = i3 % 2;
        IPixIntentHandler iPixIntentHandler = this.handler;
        if (iPixIntentHandler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i5 = i2 + 71;
        int i6 = i5 % 128;
        ArtificialStackFrames = i6;
        int i7 = i5 % 2;
        int i8 = i6 + 39;
        ToggleMessage = i8 % 128;
        int i9 = i8 % 2;
        return iPixIntentHandler;
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/BankContactDetailActivity$Companion;", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/IntentResolver;", "Lbr/com/xpinc/finance/navigations/model/bankcontacts/ToBankContactsDetailNavDirection;", "<init>", "()V", "Landroid/content/Context;", "p0", "p1", "Landroid/content/Intent;", "IsEnabledMessage", "(Landroid/content/Context;Lbr/com/xpinc/finance/navigations/model/bankcontacts/ToBankContactsDetailNavDirection;)Landroid/content/Intent;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion implements IntentResolver<ToBankContactsDetailNavDirection> {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;

        private Companion() {
        }

        @Override // br.com.xpinc.mobile.commons.navigation.internal.domain.model.IntentResolver
        public final /* synthetic */ Intent ColorUtilsCompanion(Context context, NavDirection navDirection) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 93;
            ColorUtilsCompanion = i2 % 128;
            ToBankContactsDetailNavDirection toBankContactsDetailNavDirection = (ToBankContactsDetailNavDirection) navDirection;
            if (i2 % 2 == 0) {
                IsEnabledMessage(context, toBankContactsDetailNavDirection);
                throw null;
            }
            Intent intentIsEnabledMessage = IsEnabledMessage(context, toBankContactsDetailNavDirection);
            int i3 = IsEnabledMessage + 125;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                return intentIsEnabledMessage;
            }
            throw null;
        }

        private static Intent IsEnabledMessage(Context p0, ToBankContactsDetailNavDirection p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Intent intent = new Intent(p0, (Class<?>) BankContactDetailActivity.class);
            int i2 = IsEnabledMessage + 77;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return intent;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
        FlutterError();
        IsEnabledMessageCompanion = new KProperty[]{Reflection.mutableProperty1(new MutablePropertyReference1Impl(BankContactDetailActivity.class, "vm", "getVm()Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/BankContactDetailViewModel;", 0))};
        IsEnabledMessage = new Companion(null);
        int i = WakelockPlusApiCompanioncodec2 + 23;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i % 128;
        if (i % 2 == 0) {
            int i2 = 97 / 0;
        }
    }

    private final BankContactDetailViewModel Messages_gKt() {
        ViewModelDelegate viewModelDelegate;
        BankContactDetailActivity bankContactDetailActivity;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 11;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            viewModelDelegate = this.ColorUtils;
            bankContactDetailActivity = this;
            kProperty = IsEnabledMessageCompanion[1];
        } else {
            viewModelDelegate = this.ColorUtils;
            bankContactDetailActivity = this;
            kProperty = IsEnabledMessageCompanion[0];
        }
        BankContactDetailViewModel bankContactDetailViewModel = (BankContactDetailViewModel) viewModelDelegate.FlutterError(bankContactDetailActivity, kProperty);
        int i3 = ToggleMessage + 1;
        ArtificialStackFrames = i3 % 128;
        if (i3 % 2 != 0) {
            return bankContactDetailViewModel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final TransferAccountOptionAccountAdapter ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 43;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        TransferAccountOptionAccountAdapter transferAccountOptionAccountAdapter = (TransferAccountOptionAccountAdapter) this.ColorUtilsCompanion.getValue();
        int i4 = ToggleMessage + 7;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 33 / 0;
        }
        return transferAccountOptionAccountAdapter;
    }

    private static final TransferAccountOptionAccountAdapter ToggleMessageCompanion(BankContactDetailActivity bankContactDetailActivity) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(bankContactDetailActivity, "");
        TransferAccountOptionAccountAdapter transferAccountOptionAccountAdapter = new TransferAccountOptionAccountAdapter(new BankContactDetailActivity$accountsAdapter$2$1(bankContactDetailActivity), new BankContactDetailActivity$accountsAdapter$2$2(bankContactDetailActivity.Messages_gKt()), new BankContactDetailActivity$accountsAdapter$2$3(bankContactDetailActivity.Messages_gKt()), new BankContactDetailActivity$accountsAdapter$2$4(bankContactDetailActivity.Messages_gKt()));
        int i2 = ArtificialStackFrames + 83;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        return transferAccountOptionAccountAdapter;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        BankContactDetailActivity bankContactDetailActivity = (BankContactDetailActivity) objArr[0];
        int i = 2 % 2;
        super.onCreate((Bundle) objArr[1]);
        bankContactDetailActivity.FlutterError = (ActivityBankContactDetailBinding) DataBindingUtil.setContentView(bankContactDetailActivity, R.layout.IsEnabledMessage);
        bankContactDetailActivity.getLifecycle().addObserver(bankContactDetailActivity.Messages_gKt());
        ActivityBankContactDetailBinding activityBankContactDetailBinding = bankContactDetailActivity.FlutterError;
        if (activityBankContactDetailBinding == null) {
            int i2 = ArtificialStackFrames + 87;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityBankContactDetailBinding = null;
        }
        activityBankContactDetailBinding.setLifecycleOwner(bankContactDetailActivity);
        ActivityBankContactDetailBinding activityBankContactDetailBinding2 = bankContactDetailActivity.FlutterError;
        if (activityBankContactDetailBinding2 == null) {
            int i4 = ToggleMessage + 105;
            ArtificialStackFrames = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i6 = ArtificialStackFrames + 35;
            ToggleMessage = i6 % 128;
            int i7 = i6 % 2;
            activityBankContactDetailBinding2 = null;
        }
        activityBankContactDetailBinding2.IsEnabledMessage(bankContactDetailActivity.Messages_gKt());
        IsEnabledMessageCompanion(zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), new Object[]{bankContactDetailActivity}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.summary_collapsed_preference_list).substring(0, 10).codePointAt(6) + 38044351, -1739496663, R.id.IsEnabledMessageCompanion(), 1739496665);
        bankContactDetailActivity.ToggleMessage();
        bankContactDetailActivity.WakelockPlusApiCompanion();
        bankContactDetailActivity.ToggleMessageCompanion();
        int i8 = ArtificialStackFrames + 121;
        ToggleMessage = i8 % 128;
        if (i8 % 2 != 0) {
            int i9 = 0 / 0;
        }
        return null;
    }

    @Override // android.app.Activity
    public final void finish() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 23;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            super.finish();
            overridePendingTransition(br.com.xpinc.financeui.bankcontacts.contacts.R.anim.ColorUtils, br.com.xpinc.financeui.bankcontacts.contacts.R.anim.IsEnabledMessageCompanion);
            int i3 = 36 / 0;
        } else {
            super.finish();
            overridePendingTransition(br.com.xpinc.financeui.bankcontacts.contacts.R.anim.ColorUtils, br.com.xpinc.financeui.bankcontacts.contacts.R.anim.IsEnabledMessageCompanion);
        }
        int i4 = ToggleMessage + 81;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit WakelockPlusApiCodec(BankContactDetailActivity bankContactDetailActivity) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 91;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(bankContactDetailActivity, "");
        bankContactDetailActivity.onBackPressed();
        Unit unit = Unit.INSTANCE;
        int i4 = ToggleMessage + 101;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private final void WakelockPlusApiCompanion() {
        int i = 2 % 2;
        ActivityBankContactDetailBinding activityBankContactDetailBinding = this.FlutterError;
        ActivityBankContactDetailBinding activityBankContactDetailBinding2 = null;
        if (activityBankContactDetailBinding == null) {
            int i2 = ArtificialStackFrames + 27;
            ToggleMessage = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityBankContactDetailBinding = null;
        }
        SomaToolbar somaToolbar = activityBankContactDetailBinding.Messages_gKt;
        Intrinsics.checkNotNullExpressionValue(somaToolbar, "");
        ToolbarExtKt.FlutterError(somaToolbar, this, getString(br.com.xpinc.financeui.bankcontacts.contacts.R.string.ToggleMessage), false, null, new Function0() { // from class: br.com.xpinc.financeui.bankcontacts.detail.presentation.BankContactDetailActivity$$ExternalSyntheticLambda6
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = 2 % 2;
                int i4 = FlutterError + 95;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                BankContactDetailActivity bankContactDetailActivity = this.IsEnabledMessageCompanion;
                if (i5 == 0) {
                    return BankContactDetailActivity.ToggleMessage(bankContactDetailActivity);
                }
                BankContactDetailActivity.ToggleMessage(bankContactDetailActivity);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }, 12);
        ActivityBankContactDetailBinding activityBankContactDetailBinding3 = this.FlutterError;
        if (activityBankContactDetailBinding3 == null) {
            int i3 = ArtificialStackFrames + 9;
            ToggleMessage = i3 % 128;
            int i4 = i3 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i4 != 0) {
                int i5 = 63 / 0;
            }
        } else {
            activityBankContactDetailBinding2 = activityBankContactDetailBinding3;
        }
        activityBankContactDetailBinding2.Messages_gKt.setRightAction(getString(br.com.xpinc.financeui.bankcontacts.contacts.R.string.WakelockPlusApiCompanion), IsEnabledMessage());
    }

    private final Function0<Unit> IsEnabledMessage() {
        int i = 2 % 2;
        Function0<Unit> function0 = new Function0() { // from class: br.com.xpinc.financeui.bankcontacts.detail.presentation.BankContactDetailActivity$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 43;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitFlutterError = BankContactDetailActivity.FlutterError(this.ColorUtils);
                int i5 = ColorUtilsCompanion + 3;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    return unitFlutterError;
                }
                throw null;
            }
        };
        int i2 = ArtificialStackFrames + 69;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        return function0;
    }

    private static void b(int i, char[] cArr, Object[] objArr) throws Throwable {
        char c;
        int i2 = 2 % 2;
        WakelockPlusApiCompanionExternalSyntheticLambda1 wakelockPlusApiCompanionExternalSyntheticLambda1 = new WakelockPlusApiCompanionExternalSyntheticLambda1();
        char[] cArr2 = new char[cArr.length];
        int i3 = 0;
        wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion = 0;
        char[] cArr3 = new char[2];
        char c2 = 3;
        int i4 = $11 + 3;
        $10 = i4 % 128;
        int i5 = i4 % 2;
        while (wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion < cArr.length) {
            cArr3[i3] = cArr[wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion];
            char c3 = 1;
            cArr3[1] = cArr[wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion + 1];
            int i6 = 58224;
            int i7 = i3;
            while (i7 < 16) {
                char c4 = cArr3[c3];
                char c5 = cArr3[i3];
                int i8 = (c5 + i6) ^ ((c5 << 4) + ((char) (((long) WakelockPlusApiCompanion) ^ 4302155562274205189L)));
                int i9 = c5 >>> 5;
                try {
                    Object[] objArr2 = new Object[4];
                    objArr2[c2] = Integer.valueOf(ToggleMessageCompanion);
                    objArr2[2] = Integer.valueOf(i9);
                    objArr2[c3] = Integer.valueOf(i8);
                    objArr2[0] = Integer.valueOf(c4);
                    Object objColorUtils = ICustomTabsService.ColorUtils(-482195779);
                    if (objColorUtils == null) {
                        char cLastIndexOf = (char) ((-1) - TextUtils.lastIndexOf("", '0', 0, 0));
                        int i10 = (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 906;
                        int keyRepeatDelay = 37 - (ViewConfiguration.getKeyRepeatDelay() >> 16);
                        byte b = (byte) ($$d - 2);
                        byte b2 = b;
                        String str$$e = $$e(b, b2, b2);
                        Class[] clsArr = new Class[4];
                        clsArr[0] = Integer.TYPE;
                        clsArr[c3] = Integer.TYPE;
                        clsArr[2] = Integer.TYPE;
                        clsArr[3] = Integer.TYPE;
                        objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(cLastIndexOf, i10, keyRepeatDelay, 418503545, false, str$$e, clsArr);
                    }
                    char cCharValue = ((Character) ((Method) objColorUtils).invoke(null, objArr2)).charValue();
                    cArr3[c3] = cCharValue;
                    int i11 = i7;
                    Object[] objArr3 = {Integer.valueOf(cArr3[0]), Integer.valueOf((cCharValue + i6) ^ ((cCharValue << 4) + ((char) (((long) WakelockPlusApi) ^ 4302155562274205189L)))), Integer.valueOf(cCharValue >>> 5), Integer.valueOf(Messages_gKt)};
                    Object objColorUtils2 = ICustomTabsService.ColorUtils(-482195779);
                    if (objColorUtils2 == null) {
                        char cLastIndexOf2 = (char) (TextUtils.lastIndexOf("", '0', 0) + 1);
                        int keyRepeatDelay2 = 907 - (ViewConfiguration.getKeyRepeatDelay() >> 16);
                        int iIndexOf = 37 - TextUtils.indexOf("", "", 0);
                        byte b3 = (byte) ($$d - 2);
                        byte b4 = b3;
                        c = 3;
                        objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(cLastIndexOf2, keyRepeatDelay2, iIndexOf, 418503545, false, $$e(b3, b4, b4), new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE});
                    } else {
                        c = 3;
                    }
                    cArr3[0] = ((Character) ((Method) objColorUtils2).invoke(null, objArr3)).charValue();
                    i6 -= 40503;
                    i7 = i11 + 1;
                    int i12 = $10 + 103;
                    $11 = i12 % 128;
                    int i13 = i12 % 2;
                    c2 = c;
                    i3 = 0;
                    c3 = 1;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }
            char c6 = c2;
            cArr2[wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion] = cArr3[0];
            cArr2[wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion + 1] = cArr3[1];
            Object[] objArr4 = {wakelockPlusApiCompanionExternalSyntheticLambda1, wakelockPlusApiCompanionExternalSyntheticLambda1};
            Object objColorUtils3 = ICustomTabsService.ColorUtils(2009783849);
            if (objColorUtils3 == null) {
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) (1 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1))), 47 - Drawable.resolveOpacity(0, 0), TextUtils.getOffsetBefore("", 0) + 27, -1938209811, false, "l", new Class[]{Object.class, Object.class});
            }
            ((Method) objColorUtils3).invoke(null, objArr4);
            c2 = c6;
            i3 = 0;
        }
        String str = new String(cArr2, 0, i);
        int i14 = $10 + 41;
        $11 = i14 % 128;
        int i15 = i14 % 2;
        objArr[0] = str;
    }

    private static final Unit Messages_gKt(BankContactDetailActivity bankContactDetailActivity) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 17;
        ToggleMessage = i2 % 128;
        ActivityBankContactDetailBinding activityBankContactDetailBinding = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(bankContactDetailActivity, "");
            bankContactDetailActivity.ColorUtilsCompanion().ColorUtils();
            ActivityBankContactDetailBinding activityBankContactDetailBinding2 = bankContactDetailActivity.FlutterError;
            activityBankContactDetailBinding.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(bankContactDetailActivity, "");
        bankContactDetailActivity.ColorUtilsCompanion().ColorUtils();
        ActivityBankContactDetailBinding activityBankContactDetailBinding3 = bankContactDetailActivity.FlutterError;
        if (activityBankContactDetailBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityBankContactDetailBinding3 = null;
        }
        activityBankContactDetailBinding3.Messages_gKt.setRightAction(bankContactDetailActivity.getString(br.com.xpinc.financeui.bankcontacts.contacts.R.string.Messages_gKt), bankContactDetailActivity.IsEnabledMessageCompanion());
        ActivityBankContactDetailBinding activityBankContactDetailBinding4 = bankContactDetailActivity.FlutterError;
        if (activityBankContactDetailBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i3 = ArtificialStackFrames + 69;
            ToggleMessage = i3 % 128;
            int i4 = i3 % 2;
            activityBankContactDetailBinding4 = null;
        }
        ConstraintLayout constraintLayout = activityBankContactDetailBinding4.ColorUtilsCompanion;
        Intrinsics.checkNotNull(constraintLayout, "");
        TransitionManager.ColorUtils(constraintLayout, new ChangeScroll());
        ActivityBankContactDetailBinding activityBankContactDetailBinding5 = bankContactDetailActivity.FlutterError;
        if (activityBankContactDetailBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            activityBankContactDetailBinding = activityBankContactDetailBinding5;
        }
        activityBankContactDetailBinding.ColorUtils.setVisibility(0);
        return Unit.INSTANCE;
    }

    private final Function0<Unit> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        Function0<Unit> function0 = new Function0() { // from class: br.com.xpinc.financeui.bankcontacts.detail.presentation.BankContactDetailActivity$$ExternalSyntheticLambda8
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = FlutterError + 95;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtilsCompanion = BankContactDetailActivity.ColorUtilsCompanion(this.IsEnabledMessageCompanion);
                int i5 = FlutterError + 55;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    return unitColorUtilsCompanion;
                }
                throw null;
            }
        };
        int i2 = ToggleMessage + 125;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            return function0;
        }
        throw null;
    }

    private static final Unit WakelockPlusApi(BankContactDetailActivity bankContactDetailActivity) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 63;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(bankContactDetailActivity, "");
        bankContactDetailActivity.ColorUtilsCompanion().ColorUtils();
        ActivityBankContactDetailBinding activityBankContactDetailBinding = bankContactDetailActivity.FlutterError;
        ActivityBankContactDetailBinding activityBankContactDetailBinding2 = null;
        if (activityBankContactDetailBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityBankContactDetailBinding = null;
        }
        activityBankContactDetailBinding.Messages_gKt.setRightAction(bankContactDetailActivity.getString(br.com.xpinc.financeui.bankcontacts.contacts.R.string.WakelockPlusApiCompanion), bankContactDetailActivity.IsEnabledMessage());
        ActivityBankContactDetailBinding activityBankContactDetailBinding3 = bankContactDetailActivity.FlutterError;
        if (activityBankContactDetailBinding3 == null) {
            int i4 = ToggleMessage + 117;
            ArtificialStackFrames = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityBankContactDetailBinding3 = null;
        }
        ConstraintLayout constraintLayout = activityBankContactDetailBinding3.ColorUtilsCompanion;
        Intrinsics.checkNotNull(constraintLayout, "");
        TransitionManager.ColorUtils(constraintLayout, new ChangeScroll());
        ActivityBankContactDetailBinding activityBankContactDetailBinding4 = bankContactDetailActivity.FlutterError;
        if (activityBankContactDetailBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i6 = ArtificialStackFrames + 59;
            ToggleMessage = i6 % 128;
            int i7 = i6 % 2;
        } else {
            activityBankContactDetailBinding2 = activityBankContactDetailBinding4;
        }
        activityBankContactDetailBinding2.ColorUtils.setVisibility(8);
        return Unit.INSTANCE;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        BankContactDetailActivity bankContactDetailActivity = (BankContactDetailActivity) objArr[0];
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 99;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        ActivityBankContactDetailBinding activityBankContactDetailBinding = bankContactDetailActivity.FlutterError;
        if (activityBankContactDetailBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = ToggleMessage + 107;
            ArtificialStackFrames = i4 % 128;
            int i5 = i4 % 2;
            activityBankContactDetailBinding = null;
        }
        activityBankContactDetailBinding.IsEnabledMessage.setAdapter(bankContactDetailActivity.ColorUtilsCompanion());
        return null;
    }

    private final void ToggleMessage() {
        int i = 2 % 2;
        BankContactDetailActivity bankContactDetailActivity = this;
        Messages_gKt().ColorUtilsCompanion().observe(bankContactDetailActivity, new BankContactDetailActivity$sam$androidx_lifecycle_Observer$0(new BankContactDetailActivity$startListeners$1(this)));
        Messages_gKt().WakelockPlusApi().observe(bankContactDetailActivity, new BankContactDetailActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.financeui.bankcontacts.detail.presentation.BankContactDetailActivity$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 19;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessageCompanion = BankContactDetailActivity.IsEnabledMessageCompanion(this.IsEnabledMessage, (BankContactDetailViewModelState) obj);
                int i5 = ColorUtils + 31;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessageCompanion;
            }
        }));
        int i2 = ToggleMessage + 21;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    private static final Unit FlutterError(BankContactDetailActivity bankContactDetailActivity, BankContactDetailViewModelState bankContactDetailViewModelState, SelectedTransferType selectedTransferType) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 81;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(bankContactDetailActivity, "");
            Intrinsics.checkNotNullParameter(bankContactDetailViewModelState, "");
            Intrinsics.checkNotNullParameter(selectedTransferType, "");
            bankContactDetailActivity.Messages_gKt().IsEnabledMessageCompanion(((BankContactDetailViewModelState.OnShowChooseTransferType) bankContactDetailViewModelState).ColorUtils(), selectedTransferType);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(bankContactDetailActivity, "");
        Intrinsics.checkNotNullParameter(bankContactDetailViewModelState, "");
        Intrinsics.checkNotNullParameter(selectedTransferType, "");
        bankContactDetailActivity.Messages_gKt().IsEnabledMessageCompanion(((BankContactDetailViewModelState.OnShowChooseTransferType) bankContactDetailViewModelState).ColorUtils(), selectedTransferType);
        int i3 = 75 / 0;
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.Object, kotlin.jvm.functions.Function0, kotlin.jvm.internal.DefaultConstructorMarker] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [br.com.xpinc.financeui.bankcontacts.contacts.databinding.ActivityBankContactDetailBinding] */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    private static /* synthetic */ Object WakelockPlusApiCompanion(Object[] objArr) {
        final BankContactDetailActivity bankContactDetailActivity = (BankContactDetailActivity) objArr[0];
        final BankContactDetailViewModelState bankContactDetailViewModelState = (BankContactDetailViewModelState) objArr[1];
        int i = 2;
        int i2 = 2 % 2;
        int i3 = ToggleMessage + 47;
        ArtificialStackFrames = i3 % 128;
        int i4 = i3 % 2;
        Intrinsics.checkNotNullParameter(bankContactDetailActivity, "");
        Intrinsics.checkNotNullParameter(bankContactDetailViewModelState, "");
        ?? r6 = 0;
        ActivityBankContactDetailBinding activityBankContactDetailBinding = null;
        ActivityBankContactDetailBinding activityBankContactDetailBinding2 = null;
        if (bankContactDetailViewModelState instanceof BankContactDetailViewModelState.OnShowChooseTransferType) {
            TransferOptionTypeBottomSheetFragment transferOptionTypeBottomSheetFragment = new TransferOptionTypeBottomSheetFragment(new Function1() { // from class: br.com.xpinc.financeui.bankcontacts.detail.presentation.BankContactDetailActivity$$ExternalSyntheticLambda11
                private static int ColorUtilsCompanion = 1;
                private static int IsEnabledMessage;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i5 = 2 % 2;
                    int i6 = ColorUtilsCompanion + 91;
                    IsEnabledMessage = i6 % 128;
                    int i7 = i6 % 2;
                    Unit unitIsEnabledMessage = BankContactDetailActivity.IsEnabledMessage(this.FlutterError, bankContactDetailViewModelState, (SelectedTransferType) obj);
                    int i8 = ColorUtilsCompanion + 19;
                    IsEnabledMessage = i8 % 128;
                    if (i8 % 2 == 0) {
                        return unitIsEnabledMessage;
                    }
                    throw null;
                }
            }, r6, i, r6);
            FragmentManager supportFragmentManager = bankContactDetailActivity.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "");
            transferOptionTypeBottomSheetFragment.ColorUtilsCompanion(supportFragmentManager);
        } else if (bankContactDetailViewModelState instanceof BankContactDetailViewModelState.OnGetBankContactDetail) {
            bankContactDetailActivity.ColorUtilsCompanion().ColorUtils.IsEnabledMessage((List<T>) ((BankContactDetailViewModelState.OnGetBankContactDetail) bankContactDetailViewModelState).IsEnabledMessageCompanion());
            ActivityBankContactDetailBinding activityBankContactDetailBinding3 = bankContactDetailActivity.FlutterError;
            if (activityBankContactDetailBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                activityBankContactDetailBinding = activityBankContactDetailBinding3;
            }
            activityBankContactDetailBinding.WakelockPlusApiCompanion.setDisplayedChild(0);
        } else if (bankContactDetailViewModelState instanceof BankContactDetailViewModelState.OnGetBankContactDetailAfterRemoval) {
            int i5 = ToggleMessage + 125;
            ArtificialStackFrames = i5 % 128;
            if (i5 % 2 == 0) {
                bankContactDetailActivity.ColorUtilsCompanion().ColorUtils.IsEnabledMessage((List<T>) ((BankContactDetailViewModelState.OnGetBankContactDetailAfterRemoval) bankContactDetailViewModelState).IsEnabledMessage());
                ActivityBankContactDetailBinding activityBankContactDetailBinding4 = bankContactDetailActivity.FlutterError;
                r6.hashCode();
                throw null;
            }
            bankContactDetailActivity.ColorUtilsCompanion().ColorUtils.IsEnabledMessage((List<T>) ((BankContactDetailViewModelState.OnGetBankContactDetailAfterRemoval) bankContactDetailViewModelState).IsEnabledMessage());
            ActivityBankContactDetailBinding activityBankContactDetailBinding5 = bankContactDetailActivity.FlutterError;
            if (activityBankContactDetailBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                activityBankContactDetailBinding5 = null;
            }
            activityBankContactDetailBinding5.IsEnabledMessage.setAdapter(bankContactDetailActivity.ColorUtilsCompanion());
            ActivityBankContactDetailBinding activityBankContactDetailBinding6 = bankContactDetailActivity.FlutterError;
            if (activityBankContactDetailBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                activityBankContactDetailBinding2 = activityBankContactDetailBinding6;
            }
            activityBankContactDetailBinding2.WakelockPlusApiCompanion.setDisplayedChild(0);
            bankContactDetailActivity.setResult(6275);
        } else if (bankContactDetailViewModelState instanceof BankContactDetailViewModelState.OnGoToTransferTEDFlow) {
            bankContactDetailActivity.startActivity(bankContactDetailActivity.getNavigator().IsEnabledMessageCompanion(bankContactDetailActivity, ((BankContactDetailViewModelState.OnGoToTransferTEDFlow) bankContactDetailViewModelState).ColorUtils()));
        } else if (bankContactDetailViewModelState instanceof BankContactDetailViewModelState.OnDeleteFullContactSuccess) {
            bankContactDetailActivity.setResult(-1);
            bankContactDetailActivity.finish();
        } else if (bankContactDetailViewModelState instanceof BankContactDetailViewModelState.OnDeleteFullContactError) {
            int i6 = ArtificialStackFrames + 19;
            ToggleMessage = i6 % 128;
            int i7 = i6 % 2;
            bankContactDetailActivity.IsEnabledMessageCompanion(br.com.xpinc.financeui.bankcontacts.contacts.R.string.WakelockPlusApi, false);
        } else if (bankContactDetailViewModelState instanceof BankContactDetailViewModelState.OnDeleteContactAccountSuccess) {
            ColorUtilsCompanion(bankContactDetailActivity, br.com.xpinc.financeui.bankcontacts.contacts.R.string.ColorUtilsCompanion);
        } else if (!(!(bankContactDetailViewModelState instanceof BankContactDetailViewModelState.OnDeleteContactAccountError))) {
            bankContactDetailActivity.IsEnabledMessageCompanion(br.com.xpinc.financeui.bankcontacts.contacts.R.string.ColorUtils, false);
        } else if (!(!Intrinsics.areEqual(bankContactDetailViewModelState, BankContactDetailViewModelState.OnGetBankContactDetailError.INSTANCE))) {
            ActivityBankContactDetailBinding activityBankContactDetailBinding7 = bankContactDetailActivity.FlutterError;
            if (activityBankContactDetailBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                r6 = activityBankContactDetailBinding7;
            }
            r6.WakelockPlusApiCompanion.setDisplayedChild(1);
            int i8 = ToggleMessage + 119;
            ArtificialStackFrames = i8 % 128;
            int i9 = i8 % 2;
        } else {
            ColorUtilsCompanion(bankContactDetailActivity, br.com.xpinc.financeui.bankcontacts.contacts.R.string.WakelockPlusApiCodec);
        }
        return Unit.INSTANCE;
    }

    private final void IsEnabledMessage(NavDirection navDirection) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 13;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        startActivity(getNavigator().IsEnabledMessageCompanion(this, navDirection));
        int i4 = ToggleMessage + 33;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit WakelockPlusApiCompanionExternalSyntheticLambda0(BankContactDetailActivity bankContactDetailActivity) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 121;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(bankContactDetailActivity, "");
            bankContactDetailActivity.finish();
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(bankContactDetailActivity, "");
        bankContactDetailActivity.finish();
        int i3 = 40 / 0;
        return Unit.INSTANCE;
    }

    private final void ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames;
        int i3 = i2 + 85;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        ActivityBankContactDetailBinding activityBankContactDetailBinding = this.FlutterError;
        ActivityBankContactDetailBinding activityBankContactDetailBinding2 = null;
        if (activityBankContactDetailBinding == null) {
            int i5 = i2 + 99;
            ToggleMessage = i5 % 128;
            if (i5 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                activityBankContactDetailBinding2.hashCode();
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityBankContactDetailBinding = null;
        }
        activityBankContactDetailBinding.FlutterError.setPrimaryActionClickListener(new Function0() { // from class: br.com.xpinc.financeui.bankcontacts.detail.presentation.BankContactDetailActivity$$ExternalSyntheticLambda9
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = 2 % 2;
                int i7 = FlutterError + 61;
                ColorUtils = i7 % 128;
                int i8 = i7 % 2;
                Unit unitColorUtils = BankContactDetailActivity.ColorUtils(this.IsEnabledMessageCompanion);
                int i9 = ColorUtils + 111;
                FlutterError = i9 % 128;
                if (i9 % 2 != 0) {
                    return unitColorUtils;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        ActivityBankContactDetailBinding activityBankContactDetailBinding3 = this.FlutterError;
        if (activityBankContactDetailBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityBankContactDetailBinding3 = null;
        }
        activityBankContactDetailBinding3.ColorUtils.setTextColor(ContextCompat.getColor(this, br.com.xpinc.financeui.bankcontacts.contacts.R.color.FlutterError));
        DebounceClickListener.Companion companion = DebounceClickListener.INSTANCE;
        ActivityBankContactDetailBinding activityBankContactDetailBinding4 = this.FlutterError;
        if (activityBankContactDetailBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i6 = ToggleMessage + 5;
            ArtificialStackFrames = i6 % 128;
            int i7 = i6 % 2;
        } else {
            activityBankContactDetailBinding2 = activityBankContactDetailBinding4;
        }
        SomaLoadingButton somaLoadingButton = activityBankContactDetailBinding2.ColorUtils;
        Intrinsics.checkNotNullExpressionValue(somaLoadingButton, "");
        DebounceClickListener.Companion.IsEnabledMessage(somaLoadingButton, new Function0() { // from class: br.com.xpinc.financeui.bankcontacts.detail.presentation.BankContactDetailActivity$$ExternalSyntheticLambda10
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i8 = 2 % 2;
                int i9 = ColorUtils + 89;
                IsEnabledMessageCompanion = i9 % 128;
                int i10 = i9 % 2;
                BankContactDetailActivity bankContactDetailActivity = this.IsEnabledMessage;
                if (i10 != 0) {
                    return BankContactDetailActivity.IsEnabledMessageCompanion(bankContactDetailActivity);
                }
                BankContactDetailActivity.IsEnabledMessageCompanion(bankContactDetailActivity);
                throw null;
            }
        });
        int i8 = ToggleMessage + 71;
        ArtificialStackFrames = i8 % 128;
        if (i8 % 2 == 0) {
            int i9 = 77 / 0;
        }
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        BankContactDetailActivity bankContactDetailActivity = (BankContactDetailActivity) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessage + 115;
        ArtificialStackFrames = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(bankContactDetailActivity, "");
            bankContactDetailActivity.Messages_gKt().Messages_gKt();
            return null;
        }
        Intrinsics.checkNotNullParameter(bankContactDetailActivity, "");
        bankContactDetailActivity.Messages_gKt().Messages_gKt();
        obj.hashCode();
        throw null;
    }

    private static final void ColorUtils(DialogInterface dialogInterface) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 7;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        dialogInterface.dismiss();
        int i4 = ToggleMessage + 105;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private static final Unit WakelockPlusApiCompanionExternalSyntheticLambda1(final BankContactDetailActivity bankContactDetailActivity) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(bankContactDetailActivity, "");
        new AlertDialog.Builder(bankContactDetailActivity).setMessage(bankContactDetailActivity.getString(br.com.xpinc.financeui.bankcontacts.contacts.R.string.WakelockPlusApiCompanioncodec2)).setPositiveButton(br.com.xpinc.financeui.bankcontacts.contacts.R.string.ArtificialStackFrames, new DialogInterface.OnClickListener() { // from class: br.com.xpinc.financeui.bankcontacts.detail.presentation.BankContactDetailActivity$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                int i3 = 2 % 2;
                int i4 = ColorUtilsCompanion + 35;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                BankContactDetailActivity.IsEnabledMessage(this.IsEnabledMessage);
                if (i5 == 0) {
                    int i6 = 14 / 0;
                }
            }
        }).setNegativeButton(br.com.xpinc.financeui.bankcontacts.contacts.R.string.WakelockPlusApiCompanionExternalSyntheticLambda0, new DialogInterface.OnClickListener() { // from class: br.com.xpinc.financeui.bankcontacts.detail.presentation.BankContactDetailActivity$$ExternalSyntheticLambda5
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                int i3 = 2 % 2;
                int i4 = IsEnabledMessageCompanion + 57;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                BankContactDetailActivity.FlutterError(dialogInterface);
                if (i5 != 0) {
                    int i6 = 78 / 0;
                }
            }
        }).setCancelable(true).show();
        Unit unit = Unit.INSTANCE;
        int i2 = ToggleMessage + 97;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        return unit;
    }

    private static final void ColorUtils(BankContactDetailActivity bankContactDetailActivity, BankContactListItem bankContactListItem) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 105;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(bankContactDetailActivity, "");
            Intrinsics.checkNotNullParameter(bankContactListItem, "");
            BankContactDetailViewModel.ColorUtilsCompanion(-1723683881, SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), new Object[]{bankContactDetailActivity.Messages_gKt(), bankContactListItem}, 1723683881, SamplingUtil.IsEnabledMessage());
            return;
        }
        Intrinsics.checkNotNullParameter(bankContactDetailActivity, "");
        Intrinsics.checkNotNullParameter(bankContactListItem, "");
        BankContactDetailViewModel.ColorUtilsCompanion(-1723683881, SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), new Object[]{bankContactDetailActivity.Messages_gKt(), bankContactListItem}, 1723683881, SamplingUtil.IsEnabledMessage());
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void ColorUtilsCompanion(DialogInterface dialogInterface) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 13;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        dialogInterface.dismiss();
        if (i3 != 0) {
            int i4 = 76 / 0;
        }
    }

    private final void IsEnabledMessageCompanion(final BankContactListItem bankContactListItem) {
        int i = 2 % 2;
        new AlertDialog.Builder(this).setMessage(br.com.xpinc.financeui.bankcontacts.contacts.R.string.WakelockPlusApiCompanionExternalSyntheticLambda1).setPositiveButton(br.com.xpinc.financeui.bankcontacts.contacts.R.string.ArtificialStackFrames, new DialogInterface.OnClickListener() { // from class: br.com.xpinc.financeui.bankcontacts.detail.presentation.BankContactDetailActivity$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                int i3 = 2 % 2;
                int i4 = ColorUtils + 81;
                FlutterError = i4 % 128;
                if (i4 % 2 != 0) {
                    BankContactDetailActivity.IsEnabledMessageCompanion(zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), new Object[]{this.IsEnabledMessageCompanion, bankContactListItem}, zzqq.ColorUtilsCompanion(), -899289893, zzqq.ColorUtilsCompanion(), 899289896);
                } else {
                    BankContactDetailActivity.IsEnabledMessageCompanion(zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), new Object[]{this.IsEnabledMessageCompanion, bankContactListItem}, zzqq.ColorUtilsCompanion(), -899289893, zzqq.ColorUtilsCompanion(), 899289896);
                    int i5 = 57 / 0;
                }
            }
        }).setNegativeButton(br.com.xpinc.financeui.bankcontacts.contacts.R.string.WakelockPlusApiCompanionExternalSyntheticLambda0, new DialogInterface.OnClickListener() { // from class: br.com.xpinc.financeui.bankcontacts.detail.presentation.BankContactDetailActivity$$ExternalSyntheticLambda3
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                int i3 = 2 % 2;
                int i4 = FlutterError + 5;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                BankContactDetailActivity.IsEnabledMessageCompanion(zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), new Object[]{dialogInterface}, zzqq.ColorUtilsCompanion(), -298672753, zzqq.ColorUtilsCompanion(), 298672760);
                int i6 = ColorUtils + 65;
                FlutterError = i6 % 128;
                if (i6 % 2 == 0) {
                    int i7 = 10 / 0;
                }
            }
        }).setCancelable(true).show();
        int i2 = ToggleMessage + 27;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ void ColorUtilsCompanion(BankContactDetailActivity bankContactDetailActivity, int i) {
        int i2 = 2 % 2;
        int i3 = ArtificialStackFrames + 123;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        bankContactDetailActivity.IsEnabledMessageCompanion(i, true);
    }

    private final void IsEnabledMessageCompanion(int i, boolean z) {
        SomaAlert.Mode.Type type;
        int i2 = 2 % 2;
        SomaAlert.Companion companion = SomaAlert.INSTANCE;
        String string = getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "");
        SomaAlert.Gravity.Type type2 = SomaAlert.Gravity.Type.ColorUtils;
        if (z) {
            int i3 = ToggleMessage + 71;
            ArtificialStackFrames = i3 % 128;
            if (i3 % 2 == 0) {
                SomaAlert.Mode.Type type3 = SomaAlert.Mode.Type.IsEnabledMessageCompanion;
                throw null;
            }
            type = SomaAlert.Mode.Type.IsEnabledMessageCompanion;
            int i4 = ArtificialStackFrames + 57;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
        } else {
            type = SomaAlert.Mode.Type.ColorUtilsCompanion;
        }
        SomaAlert.Companion.IsEnabledMessage(this, null, string, type, type2, 4000L, false, 66).show();
        int i6 = ArtificialStackFrames + 53;
        ToggleMessage = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 52 / 0;
        }
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        char c;
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 89;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char c2 = (char) (1 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)));
            int longPressTimeout = (ViewConfiguration.getLongPressTimeout() >> 16) + 872;
            int iRed = 35 - Color.red(0);
            byte[] bArr = $$a;
            Object[] objArr2 = new Object[1];
            a((byte) (-bArr[23]), bArr[15], (byte) (-bArr[18]), objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(c2, longPressTimeout, iRed, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b(TextUtils.getCapsMode("", 0, 0) + 22, new char[]{54816, 43274, 46879, 14057, 53497, 43567, 59348, 25318, 3627, 10513, 32211, 2836, 9947, 6819, 32813, 13947, 16932, 1298, 49831, 33221, 61171, 18533}, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 20, new char[]{30439, 29759, 22538, 47791, 28658, 52694, 54977, 51804, 38749, 54537, 37090, 56409, 41355, 34324, 11440, 1218}, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char doubleTapTimeout = (char) (ViewConfiguration.getDoubleTapTimeout() >> 16);
            int iLastIndexOf = TextUtils.lastIndexOf("", '0', 0, 0) + 873;
            int capsMode = TextUtils.getCapsMode("", 0, 0) + 35;
            byte b = $$a[15];
            byte b2 = b;
            Object[] objArr5 = new Object[1];
            a(b2, (byte) (b2 | 8), b, objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(doubleTapTimeout, iLastIndexOf, capsMode, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char cRed = (char) Color.red(0);
                int trimmedLength = 872 - TextUtils.getTrimmedLength("");
                int iRed2 = Color.red(0) + 35;
                byte[] bArr2 = $$a;
                Object[] objArr6 = new Object[1];
                a((byte) (-bArr2[18]), (byte) (-bArr2[34]), bArr2[8], objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(cRed, trimmedLength, iRed2, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i4 = ((int[]) objArr7[2])[0];
            int i5 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int iIdentityHashCode = System.identityHashCode(this);
            int i6 = (-897653884) + (((~(541418120 | iIdentityHashCode)) | 614172412) * 672);
            int i7 = ~iIdentityHashCode;
            int i8 = i6 + (((~(iIdentityHashCode | 614172412)) | (~((-541418121) | i7))) * (-672)) + (((~((-614172413) | i7)) | 77235316) * 672) + 1474146125;
            int i9 = (i8 << 13) ^ i8;
            int i10 = i9 ^ (i9 >>> 17);
            ((int[]) objArr[0])[0] = i10 ^ (i10 << 5);
            int i11 = ArtificialStackFrames + 123;
            ToggleMessage = i11 % 128;
            if (i11 % 2 != 0) {
                int i12 = 3 % 2;
            }
            c = 3;
        } else {
            Object[] objArr8 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 19, new char[]{33527, 55319, 25024, 34074, 34631, 65481, 54816, 43274, 63278, 30093, 53166, 27002, 1332, 9140, 32972, 54463}, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(3) - 83, new char[]{49271, 1238, 50738, 39635, 59701, 61347, 28426, 30776, 43041, 19046, 56437, 16484, 46195, 7835, 42941, 39909}, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {-378321930};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getJumpTapTimeout() >> 16), (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 1189, 32 - TextUtils.indexOf((CharSequence) "", '0'), 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, 1474146125, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char cRed2 = (char) Color.red(0);
                    int touchSlop = (ViewConfiguration.getTouchSlop() >> 8) + 872;
                    int keyRepeatTimeout = 35 - (ViewConfiguration.getKeyRepeatTimeout() >> 16);
                    byte[] bArr3 = $$a;
                    Object[] objArr12 = new Object[1];
                    a((byte) (-bArr3[18]), (byte) (-bArr3[34]), bArr3[8], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(cRed2, touchSlop, keyRepeatTimeout, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) TextUtils.indexOf("", ""), (Process.myTid() >> 22) + 1090, (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 52), Boolean.TYPE});
                }
                Object[] objArr13 = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char cIndexOf = (char) TextUtils.indexOf("", "", 0, 0);
                    int i13 = 871 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1));
                    int modifierMetaStateMask = 34 - ((byte) KeyEvent.getModifierMetaStateMask());
                    byte[] bArr4 = $$a;
                    Object[] objArr14 = new Object[1];
                    a((byte) (-bArr4[18]), (byte) (-bArr4[34]), bArr4[8], objArr14);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf, i13, modifierMetaStateMask, 1224434860, false, (String) objArr14[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr13);
                try {
                    Object[] objArr15 = new Object[1];
                    b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.fingerprint_dialog_touch_sensor).substring(0, 2).length() + 20, new char[]{54816, 43274, 46879, 14057, 53497, 43567, 59348, 25318, 3627, 10513, 32211, 2836, 9947, 6819, 32813, 13947, 16932, 1298, 49831, 33221, 61171, 18533}, objArr15);
                    Class<?> cls3 = Class.forName((String) objArr15[0]);
                    Object[] objArr16 = new Object[1];
                    b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.st_promo_code_tooltip_copied_text).substring(0, 4).length() + 11, new char[]{30439, 29759, 22538, 47791, 28658, 52694, 54977, 51804, 38749, 54537, 37090, 56409, 41355, 34324, 11440, 1218}, objArr16);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr16[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char cMakeMeasureSpec = (char) View.MeasureSpec.makeMeasureSpec(0, 0);
                        int i14 = (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 871;
                        int tapTimeout = 35 - (ViewConfiguration.getTapTimeout() >> 16);
                        byte b3 = $$a[15];
                        byte b4 = b3;
                        Object[] objArr17 = new Object[1];
                        a(b4, (byte) (b4 | 8), b3, objArr17);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(cMakeMeasureSpec, i14, tapTimeout, -1719256914, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char gidForName = (char) ((-1) - Process.getGidForName(""));
                        int minimumFlingVelocity = 872 - (ViewConfiguration.getMinimumFlingVelocity() >> 16);
                        int iMyTid = (Process.myTid() >> 22) + 35;
                        byte[] bArr5 = $$a;
                        Object[] objArr18 = new Object[1];
                        a((byte) (-bArr5[23]), bArr5[15], (byte) (-bArr5[18]), objArr18);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(gidForName, minimumFlingVelocity, iMyTid, 573025130, false, (String) objArr18[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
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
        int i15 = ((int[]) objArr[c])[0];
        int i16 = ((int[]) objArr[2])[0];
        if (i16 == i15) {
            int i17 = ArtificialStackFrames + 71;
            ToggleMessage = i17 % 128;
            int i18 = i17 % 2;
            Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i19 = ((int[]) objArr[0])[0];
            int i20 = ((int[]) objArr[2])[0];
            int i21 = ((int[]) objArr[3])[0];
            String[] strArr2 = (String[]) objArr[1];
            int iIdentityHashCode2 = System.identityHashCode(this);
            int i22 = ~((-107099298) | iIdentityHashCode2);
            int i23 = ~iIdentityHashCode2;
            int i24 = i19 + (-253510447) + ((i22 | (~((-404521025) | i23))) * 497) + (((~(iIdentityHashCode2 | (-404521025))) | (~((-643970212) | i23)) | 536870914) * 497);
            int i25 = (i24 << 13) ^ i24;
            int i26 = i25 ^ (i25 >>> 17);
            ((int[]) objArr19[0])[0] = i26 ^ (i26 << 5);
            return;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr3 = (String[]) objArr[1];
        if (strArr3 != null) {
            int i27 = ArtificialStackFrames + 71;
            ToggleMessage = i27 % 128;
            int i28 = i27 % 2;
            int i29 = 0;
            while (i29 < strArr3.length) {
                arrayList.add(strArr3[i29]);
                i29++;
                int i30 = ToggleMessage + 91;
                ArtificialStackFrames = i30 % 128;
                int i31 = i30 % 2;
            }
        }
        int[] iArr = new int[i16];
        int i32 = i16 - 1;
        iArr[i32] = 1;
        Toast.makeText((Context) null, iArr[((i16 * i32) % 2) - 1], 1).show();
        Object[] objArr20 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i33 = ((int[]) objArr[0])[0];
        int i34 = ((int[]) objArr[2])[0];
        int i35 = ((int[]) objArr[3])[0];
        String[] strArr4 = (String[]) objArr[1];
        int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
        int i36 = ~iMaxMemory;
        int i37 = (-559052588) + (((~((-129626063) | i36)) | 86043014 | (~((-1025964471) | i36)) | (~(1069547518 | iMaxMemory))) * (-84));
        int i38 = (~(iMaxMemory | (-1025964471))) | 129626062;
        int i39 = ~(i36 | 1025964470);
        int i40 = i33 + i37 + ((i38 | i39) * (-84)) + (((-1069547519) | i39) * 84);
        int i41 = (i40 << 13) ^ i40;
        int i42 = i41 ^ (i41 >>> 17);
        ((int[]) objArr20[0])[0] = i42 ^ (i42 << 5);
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        DialogInterface dialogInterface = (DialogInterface) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessage + 87;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(dialogInterface);
        if (i3 == 0) {
            throw null;
        }
        int i4 = ArtificialStackFrames + 35;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return null;
        }
        throw null;
    }

    static void FlutterError() {
        WakelockPlusApi = (char) 50145;
        Messages_gKt = (char) 49891;
        WakelockPlusApiCompanion = (char) 30737;
        ToggleMessageCompanion = (char) 32352;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 107;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        if (i3 != 0) {
            throw null;
        }
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 7;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 43;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setNavigator(Navigator navigator) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 43;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(navigator, "");
        this.navigator = navigator;
        if (i3 == 0) {
            throw null;
        }
    }

    public final void setHandler(IPixIntentHandler iPixIntentHandler) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 83;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(iPixIntentHandler, "");
        this.handler = iPixIntentHandler;
        int i4 = ToggleMessage + 21;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 46 / 0;
        }
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle savedInstanceState) {
        IsEnabledMessageCompanion(R.id.IsEnabledMessageCompanion(), zzqq.ColorUtilsCompanion(), new Object[]{this, savedInstanceState}, R.id.IsEnabledMessageCompanion(), 701932237, zzqq.ColorUtilsCompanion(), -701932237);
    }

    private static final Unit FlutterError(BankContactDetailActivity bankContactDetailActivity, BankContactDetailViewModelState bankContactDetailViewModelState) {
        return (Unit) IsEnabledMessageCompanion(zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), new Object[]{bankContactDetailActivity, bankContactDetailViewModelState}, zzqq.ColorUtilsCompanion(), 1161023263, zzqq.ColorUtilsCompanion(), -1161023257);
    }

    private static final void ArtificialStackFrames(BankContactDetailActivity bankContactDetailActivity) {
        IsEnabledMessageCompanion(zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), new Object[]{bankContactDetailActivity}, zzqq.ColorUtilsCompanion(), 2116547302, zzqq.ColorUtilsCompanion(), -2116547301);
    }

    private final void ColorUtils() {
        IsEnabledMessageCompanion(zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), new Object[]{this}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.summary_collapsed_preference_list).substring(0, 10).codePointAt(6) + 38044351, -1739496663, R.id.IsEnabledMessageCompanion(), 1739496665);
    }

    public static /* synthetic */ TransferAccountOptionAccountAdapter WakelockPlusApiCompanion(BankContactDetailActivity bankContactDetailActivity) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 99;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        TransferAccountOptionAccountAdapter transferAccountOptionAccountAdapterToggleMessageCompanion = ToggleMessageCompanion(bankContactDetailActivity);
        if (i3 == 0) {
            int i4 = 71 / 0;
        }
        int i5 = ArtificialStackFrames + 3;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
        return transferAccountOptionAccountAdapterToggleMessageCompanion;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(BankContactDetailActivity bankContactDetailActivity, BankContactDetailViewModelState bankContactDetailViewModelState) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 51;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            return (Unit) IsEnabledMessageCompanion(zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), new Object[]{bankContactDetailActivity, bankContactDetailViewModelState}, zzqq.ColorUtilsCompanion(), 1161023263, zzqq.ColorUtilsCompanion(), -1161023257);
        }
        throw null;
    }

    public static /* synthetic */ Unit ToggleMessage(BankContactDetailActivity bankContactDetailActivity) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 49;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApiCodec = WakelockPlusApiCodec(bankContactDetailActivity);
        int i4 = ArtificialStackFrames + 49;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 92 / 0;
        }
        return unitWakelockPlusApiCodec;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(BankContactDetailActivity bankContactDetailActivity) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 73;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApi = WakelockPlusApi(bankContactDetailActivity);
        int i4 = ToggleMessage + 101;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return unitWakelockPlusApi;
    }

    public static /* synthetic */ Unit FlutterError(BankContactDetailActivity bankContactDetailActivity) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 113;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Unit unitMessages_gKt = Messages_gKt(bankContactDetailActivity);
        int i4 = ToggleMessage + 37;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 5 / 0;
        }
        return unitMessages_gKt;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(BankContactDetailActivity bankContactDetailActivity) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 27;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApiCompanionExternalSyntheticLambda1 = WakelockPlusApiCompanionExternalSyntheticLambda1(bankContactDetailActivity);
        int i4 = ArtificialStackFrames + 23;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return unitWakelockPlusApiCompanionExternalSyntheticLambda1;
        }
        throw null;
    }

    public static /* synthetic */ Unit ColorUtils(BankContactDetailActivity bankContactDetailActivity) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 125;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            return WakelockPlusApiCompanionExternalSyntheticLambda0(bankContactDetailActivity);
        }
        WakelockPlusApiCompanionExternalSyntheticLambda0(bankContactDetailActivity);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void FlutterError(DialogInterface dialogInterface) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 11;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(dialogInterface);
        int i4 = ArtificialStackFrames + 7;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 96 / 0;
        }
    }

    public static /* synthetic */ Unit IsEnabledMessage(BankContactDetailActivity bankContactDetailActivity, BankContactDetailViewModelState bankContactDetailViewModelState, SelectedTransferType selectedTransferType) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 51;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(bankContactDetailActivity, bankContactDetailViewModelState, selectedTransferType);
        int i4 = ArtificialStackFrames + 125;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return unitFlutterError;
    }

    public static /* synthetic */ void IsEnabledMessage(BankContactDetailActivity bankContactDetailActivity) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 11;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), new Object[]{bankContactDetailActivity}, zzqq.ColorUtilsCompanion(), 2116547302, zzqq.ColorUtilsCompanion(), -2116547301);
        int i4 = ArtificialStackFrames + 67;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
