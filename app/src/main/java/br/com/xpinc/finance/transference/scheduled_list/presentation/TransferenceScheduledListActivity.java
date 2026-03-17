package br.com.xpinc.finance.transference.scheduled_list.presentation;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import androidx.appcompat.app.AlertDialog;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.finance.financecomponents.extensions.SomaAlertExtKt;
import br.com.xpinc.finance.financecomponents.extensions.model.SomaAlertVO;
import br.com.xpinc.finance.transference.scheduled_list.R;
import br.com.xpinc.finance.transference.scheduled_list.databinding.ActivityTransferenceScheduledListBinding;
import br.com.xpinc.finance.transference.scheduled_list.domain.model.FutureWithdrawalVO;
import br.com.xpinc.finance.transference.scheduled_list.domain.model.Withdrawal;
import br.com.xpinc.finance.transference.scheduled_list.presentation.TransferenceScheduledListIntent;
import br.com.xpinc.finance.transference.scheduled_list.presentation.adapter.TransferItemDecoration;
import br.com.xpinc.finance.transference.scheduled_list.presentation.adapter.TransferSchedulesItemAdapter;
import br.com.xpinc.financecomponenents.extensions.ToolbarExtKt;
import br.com.xpinc.mobile.commons.base.BaseMvvmActivity;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.ViewModelDelegate;
import br.com.xpinc.mobile.commons.signatureprovider.SignatureProvider;
import br.com.xpinc.mobile.soma.error.SomaXpErrorView;
import com.google.android.gms.common.api.Api;
import com.google.common.base.Ascii;
import com.xpinc.soma.toolbar.SomaToolbar;
import io.reactivex.internal.operators.flowable.FlowableSamplePublisher;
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
import kotlin.io.encoding.Base64;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import o.ICustomTabsService;
import o._CREATION;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 '2\u00020\u0001:\u0001'B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\u0003J\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0015\u001a\u00020\u00148\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001b\u0010\u0010\u001a\u00020\u001b8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u001c\u001a\u0004\b\u0012\u0010\u001dR\u0016\u0010\u0012\u001a\u00020\u001e8\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u0010\u0010\u001fR\u001b\u0010$\u001a\u00020 8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b\u000e\u0010#R\u001b\u0010!\u001a\u00020%8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\"\u001a\u0004\b\u0010\u0010&"}, d2 = {"Lbr/com/xpinc/finance/transference/scheduled_list/presentation/TransferenceScheduledListActivity;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmActivity;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "ToggleMessage", "ToggleMessageCompanion", "WakelockPlusApiCompanion", "Messages_gKt", "Lbr/com/xpinc/finance/transference/scheduled_list/domain/model/Withdrawal;", "IsEnabledMessage", "(Lbr/com/xpinc/finance/transference/scheduled_list/domain/model/Withdrawal;)V", "FlutterError", "Lbr/com/xpinc/finance/transference/scheduled_list/domain/model/FutureWithdrawalVO;", "ColorUtilsCompanion", "(Lbr/com/xpinc/finance/transference/scheduled_list/domain/model/FutureWithdrawalVO;)V", "Lbr/com/xpinc/mobile/commons/signatureprovider/SignatureProvider;", "signatureView", "Lbr/com/xpinc/mobile/commons/signatureprovider/SignatureProvider;", "getSignatureView", "()Lbr/com/xpinc/mobile/commons/signatureprovider/SignatureProvider;", "setSignatureView", "(Lbr/com/xpinc/mobile/commons/signatureprovider/SignatureProvider;)V", "Lbr/com/xpinc/finance/transference/scheduled_list/presentation/TransferenceScheduledListViewModel;", "Lbr/com/xpinc/mobile/commons/base/ViewModelDelegate;", "()Lbr/com/xpinc/finance/transference/scheduled_list/presentation/TransferenceScheduledListViewModel;", "Lbr/com/xpinc/finance/transference/scheduled_list/databinding/ActivityTransferenceScheduledListBinding;", "Lbr/com/xpinc/finance/transference/scheduled_list/databinding/ActivityTransferenceScheduledListBinding;", "Lbr/com/xpinc/finance/transference/scheduled_list/presentation/adapter/TransferSchedulesItemAdapter;", "IsEnabledMessageCompanion", "Lkotlin/Lazy;", "()Lbr/com/xpinc/finance/transference/scheduled_list/presentation/adapter/TransferSchedulesItemAdapter;", "ColorUtils", "Lbr/com/xpinc/finance/transference/scheduled_list/presentation/TransferenceScheduledListActivity$retryClickListener$2$1;", "()Lbr/com/xpinc/finance/transference/scheduled_list/presentation/TransferenceScheduledListActivity$retryClickListener$2$1;", "Companion_"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TransferenceScheduledListActivity extends BaseMvvmActivity {
    static final /* synthetic */ KProperty<Object>[] ColorUtils;

    /* JADX INFO: renamed from: Companion_, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static char[] WakelockPlusApi;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final ViewModelDelegate FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private ActivityTransferenceScheduledListBinding ColorUtilsCompanion;

    @Inject
    public SignatureProvider signatureView;
    private static final byte[] $$c = {88, -38, Base64.padSymbol, 112};
    private static final int $$d = 185;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {101, 111, 86, -102, 42, -46, 41, -13, 1, 10, -7, -1, -23, Ascii.CAN, Ascii.SO, 0, -18, 6, -2, -34, 44, -2, 3, -15, Ascii.CR, -5, 6, -1, 44, -3, 3, 3, -29, Ascii.US, -11, 3, 7, 38, 9, -1, 0, -15, Ascii.CR, -45, 45, 0, -3, 3};
    private static final int $$b = 183;
    private static int ToggleMessage = 1;
    private static int Messages_gKt = 0;
    private static int ToggleMessageCompanion = 1;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Lazy ColorUtils = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.scheduled_list.presentation.TransferenceScheduledListActivity$$ExternalSyntheticLambda6
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 77;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            TransferSchedulesItemAdapter transferSchedulesItemAdapterColorUtilsCompanion = TransferenceScheduledListActivity.ColorUtilsCompanion(this.FlutterError);
            int i4 = ColorUtilsCompanion + 83;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 77 / 0;
            }
            return transferSchedulesItemAdapterColorUtilsCompanion;
        }
    });

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Lazy IsEnabledMessageCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.scheduled_list.presentation.TransferenceScheduledListActivity$$ExternalSyntheticLambda7
        private static int ColorUtils = 0;
        private static int IsEnabledMessage = 1;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 87;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            TransferenceScheduledListActivity$retryClickListener$2$1 transferenceScheduledListActivity$retryClickListener$2$1ColorUtils = TransferenceScheduledListActivity.ColorUtils(this.IsEnabledMessageCompanion);
            int i4 = IsEnabledMessage + 93;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 77 / 0;
            }
            return transferenceScheduledListActivity$retryClickListener$2$1ColorUtils;
        }
    });

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x0028). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(short r7, byte r8, int r9) {
        /*
            int r7 = 106 - r7
            byte[] r0 = br.com.xpinc.finance.transference.scheduled_list.presentation.TransferenceScheduledListActivity.$$c
            int r8 = r8 * 2
            int r8 = r8 + 1
            int r9 = r9 * 3
            int r9 = 4 - r9
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L15
            r7 = r8
            r3 = r9
            r4 = r2
            goto L28
        L15:
            r3 = r2
        L16:
            int r4 = r3 + 1
            byte r5 = (byte) r7
            r1[r3] = r5
            if (r4 != r8) goto L23
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            return r7
        L23:
            r3 = r0[r9]
            r6 = r3
            r3 = r9
            r9 = r6
        L28:
            int r9 = -r9
            int r7 = r7 + r9
            int r9 = r3 + 1
            r3 = r4
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.transference.scheduled_list.presentation.TransferenceScheduledListActivity.$$e(short, byte, int):java.lang.String");
    }

    public static /* synthetic */ Object ColorUtils(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i3;
        int i8 = ~i5;
        int i9 = ~(i7 | i8);
        int i10 = (~((~i2) | i7)) | i9;
        int i11 = (~(i2 | i7)) | i9;
        int i12 = ~(i8 | i3);
        int i13 = i3 + i5 + i + (104229478 * i4) + ((-1414784667) * i6);
        int i14 = i13 * i13;
        int i15 = ((i3 * (-393484327)) - 513802240) + ((-393484327) * i5) + (i10 * 23337000) + (i11 * 23337000) + (23337000 * i12) + ((-370147328) * i) + ((-1784676352) * i4) + ((-1146093568) * i6) + ((-1043988480) * i14);
        int i16 = ((i3 * 256725217) - 1927268364) + (i5 * 256725217) + (i10 * 872) + (i11 * 872) + (i12 * 872) + (i * 256726089) + (i4 * (-1692676330)) + (i6 * (-87465523)) + (i14 * 964034560);
        int i17 = i15 + (i16 * i16 * (-1055260672));
        if (i17 != 1) {
            return i17 != 2 ? i17 != 3 ? i17 != 4 ? i17 != 5 ? IsEnabledMessageCompanion(objArr) : FlutterError(objArr) : IsEnabledMessage(objArr) : ColorUtils(objArr) : ColorUtilsCompanion(objArr);
        }
        TransferenceScheduledListActivity transferenceScheduledListActivity = (TransferenceScheduledListActivity) objArr[0];
        FutureWithdrawalVO futureWithdrawalVO = (FutureWithdrawalVO) objArr[1];
        int i18 = 2 % 2;
        int i19 = Messages_gKt + 3;
        ToggleMessageCompanion = i19 % 128;
        int i20 = i19 % 2;
        ColorUtils(FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), new Object[]{transferenceScheduledListActivity, futureWithdrawalVO}, Api.AnyClientKey.IsEnabledMessageCompanion(), 1963849924, Api.AnyClientKey.IsEnabledMessageCompanion(), -1963849924, Api.AnyClientKey.IsEnabledMessageCompanion());
        int i21 = Messages_gKt + 121;
        ToggleMessageCompanion = i21 % 128;
        int i22 = i21 % 2;
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x0029). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(int r5, short r6, int r7, java.lang.Object[] r8) {
        /*
            int r7 = r7 * 3
            int r7 = r7 + 67
            int r0 = r5 + 10
            int r6 = r6 * 3
            int r6 = 37 - r6
            byte[] r1 = br.com.xpinc.finance.transference.scheduled_list.presentation.TransferenceScheduledListActivity.$$a
            byte[] r0 = new byte[r0]
            int r5 = r5 + 9
            r2 = 0
            if (r1 != 0) goto L17
            r4 = r5
            r7 = r6
            r3 = r2
            goto L29
        L17:
            r3 = r2
        L18:
            byte r4 = (byte) r7
            r0[r3] = r4
            if (r3 != r5) goto L25
            java.lang.String r5 = new java.lang.String
            r5.<init>(r0, r2)
            r8[r2] = r5
            return
        L25:
            int r3 = r3 + 1
            r4 = r1[r6]
        L29:
            int r6 = r6 + 1
            int r7 = r7 + r4
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.transference.scheduled_list.presentation.TransferenceScheduledListActivity.a(int, short, int, java.lang.Object[]):void");
    }

    public TransferenceScheduledListActivity() {
        final TransferenceScheduledListActivity transferenceScheduledListActivity = this;
        this.FlutterError = new ViewModelDelegate(Reflection.getOrCreateKotlinClass(TransferenceScheduledListViewModel.class), transferenceScheduledListActivity, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.finance.transference.scheduled_list.presentation.TransferenceScheduledListActivity$special$$inlined$appViewModel$1
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            private DaggerViewModelFactory IsEnabledMessage() {
                DaggerViewModelFactory vmFactory;
                int i = 2 % 2;
                int i2 = ColorUtils + 19;
                ColorUtilsCompanion = i2 % 128;
                if (i2 % 2 != 0) {
                    vmFactory = transferenceScheduledListActivity.getVmFactory();
                    int i3 = 69 / 0;
                } else {
                    vmFactory = transferenceScheduledListActivity.getVmFactory();
                }
                int i4 = ColorUtilsCompanion + 103;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return vmFactory;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 25;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory daggerViewModelFactoryIsEnabledMessage = IsEnabledMessage();
                int i4 = ColorUtils + 113;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 18 / 0;
                }
                return daggerViewModelFactoryIsEnabledMessage;
            }
        });
    }

    public static final /* synthetic */ void ColorUtils(TransferenceScheduledListActivity transferenceScheduledListActivity, Withdrawal withdrawal) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 113;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        transferenceScheduledListActivity.FlutterError(withdrawal);
        int i4 = Messages_gKt + 55;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        TransferenceScheduledListActivity transferenceScheduledListActivity = (TransferenceScheduledListActivity) objArr[0];
        Withdrawal withdrawal = (Withdrawal) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 91;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        transferenceScheduledListActivity.IsEnabledMessage(withdrawal);
        if (i3 != 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = ToggleMessageCompanion + 115;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    public static final /* synthetic */ TransferenceScheduledListViewModel IsEnabledMessage(TransferenceScheduledListActivity transferenceScheduledListActivity) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 91;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        TransferenceScheduledListViewModel transferenceScheduledListViewModelColorUtilsCompanion = transferenceScheduledListActivity.ColorUtilsCompanion();
        if (i3 != 0) {
            int i4 = 15 / 0;
        }
        int i5 = Messages_gKt + 13;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return transferenceScheduledListViewModelColorUtilsCompanion;
    }

    /* JADX INFO: renamed from: br.com.xpinc.finance.transference.scheduled_list.presentation.TransferenceScheduledListActivity$Companion_, reason: from kotlin metadata */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/finance/transference/scheduled_list/presentation/TransferenceScheduledListActivity$Companion_;", "", "<init>", "()V", "Landroid/content/Context;", "p0", "Lbr/com/xpinc/finance/transference/scheduled_list/domain/model/FutureWithdrawalVO;", "p1", "Landroid/content/Intent;", "ColorUtilsCompanion", "(Landroid/content/Context;Lbr/com/xpinc/finance/transference/scheduled_list/domain/model/FutureWithdrawalVO;)Landroid/content/Intent;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        public static Intent ColorUtilsCompanion(Context p0, FutureWithdrawalVO p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intent intentPutExtra = new Intent(p0, (Class<?>) TransferenceScheduledListActivity.class).putExtra("bundle_withdrawal_items", p1);
            Intrinsics.checkNotNullExpressionValue(intentPutExtra, "");
            int i2 = FlutterError + 59;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return intentPutExtra;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final SignatureProvider getSignatureView() {
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 85;
        ToggleMessageCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        SignatureProvider signatureProvider = this.signatureView;
        if (signatureProvider == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i4 = i2 + 105;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return signatureProvider;
        }
        throw null;
    }

    static {
        WakelockPlusApiCompanion = 0;
        ColorUtils();
        ColorUtils = new KProperty[]{Reflection.property1(new PropertyReference1Impl(TransferenceScheduledListActivity.class, "vm", "getVm()Lbr/com/xpinc/finance/transference/scheduled_list/presentation/TransferenceScheduledListViewModel;", 0))};
        INSTANCE = new Companion(null);
        int i = ToggleMessage + 69;
        WakelockPlusApiCompanion = i % 128;
        int i2 = i % 2;
    }

    private final TransferenceScheduledListViewModel ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 1;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        TransferenceScheduledListViewModel transferenceScheduledListViewModel = (TransferenceScheduledListViewModel) this.FlutterError.FlutterError(this, ColorUtils[0]);
        int i4 = Messages_gKt + 17;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return transferenceScheduledListViewModel;
    }

    private final TransferSchedulesItemAdapter IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 71;
        ToggleMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            throw null;
        }
        TransferSchedulesItemAdapter transferSchedulesItemAdapter = (TransferSchedulesItemAdapter) this.ColorUtils.getValue();
        int i3 = Messages_gKt + 35;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return transferSchedulesItemAdapter;
        }
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        TransferenceScheduledListActivity transferenceScheduledListActivity = (TransferenceScheduledListActivity) objArr[0];
        Withdrawal withdrawal = (Withdrawal) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(transferenceScheduledListActivity, "");
        Intrinsics.checkNotNullParameter(withdrawal, "");
        transferenceScheduledListActivity.ColorUtilsCompanion().FlutterError(new TransferenceScheduledListIntent.CancelClicked(withdrawal));
        Unit unit = Unit.INSTANCE;
        int i2 = ToggleMessageCompanion + 87;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 72 / 0;
        }
        return unit;
    }

    private static final TransferSchedulesItemAdapter WakelockPlusApi(final TransferenceScheduledListActivity transferenceScheduledListActivity) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(transferenceScheduledListActivity, "");
        TransferSchedulesItemAdapter transferSchedulesItemAdapter = new TransferSchedulesItemAdapter(new Function1() { // from class: br.com.xpinc.finance.transference.scheduled_list.presentation.TransferenceScheduledListActivity$$ExternalSyntheticLambda5
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unitFlutterError;
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 21;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 == 0) {
                    unitFlutterError = TransferenceScheduledListActivity.FlutterError(this.ColorUtils, (Withdrawal) obj);
                    int i4 = 24 / 0;
                } else {
                    unitFlutterError = TransferenceScheduledListActivity.FlutterError(this.ColorUtils, (Withdrawal) obj);
                }
                int i5 = IsEnabledMessageCompanion + 63;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    return unitFlutterError;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        transferSchedulesItemAdapter.setHasStableIds(true);
        int i2 = ToggleMessageCompanion + 115;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            return transferSchedulesItemAdapter;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        TransferenceScheduledListActivity transferenceScheduledListActivity = (TransferenceScheduledListActivity) objArr[0];
        int i = 2 % 2;
        int i2 = Messages_gKt + 93;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return (TransferenceScheduledListActivity$retryClickListener$2$1) transferenceScheduledListActivity.IsEnabledMessageCompanion.getValue();
        }
        throw null;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [br.com.xpinc.finance.transference.scheduled_list.presentation.TransferenceScheduledListActivity$retryClickListener$2$1] */
    private static final TransferenceScheduledListActivity$retryClickListener$2$1 FlutterError(final TransferenceScheduledListActivity transferenceScheduledListActivity) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(transferenceScheduledListActivity, "");
        ?? r1 = new SomaXpErrorView.RetryClickListener() { // from class: br.com.xpinc.finance.transference.scheduled_list.presentation.TransferenceScheduledListActivity$retryClickListener$2$1
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // br.com.xpinc.mobile.soma.error.SomaXpErrorView.RetryClickListener
            public final void IsEnabledMessageCompanion() {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 113;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    TransferenceScheduledListActivity.IsEnabledMessage(this.IsEnabledMessage).FlutterError(TransferenceScheduledListIntent.RetryClicked.INSTANCE);
                } else {
                    TransferenceScheduledListActivity.IsEnabledMessage(this.IsEnabledMessage).FlutterError(TransferenceScheduledListIntent.RetryClicked.INSTANCE);
                    int i4 = 88 / 0;
                }
            }
        };
        int i2 = Messages_gKt + 85;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return r1;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 53;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate(p0);
        ActivityTransferenceScheduledListBinding activityTransferenceScheduledListBinding = (ActivityTransferenceScheduledListBinding) DataBindingUtil.setContentView(this, R.layout.IsEnabledMessage);
        activityTransferenceScheduledListBinding.setLifecycleOwner(this);
        activityTransferenceScheduledListBinding.FlutterError(ColorUtilsCompanion());
        this.ColorUtilsCompanion = activityTransferenceScheduledListBinding;
        WakelockPlusApiCompanion();
        ToggleMessageCompanion();
        ToggleMessage();
        Messages_gKt();
        int i4 = ToggleMessageCompanion + 75;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void ToggleMessage() {
        int i = 2 % 2;
        ActivityTransferenceScheduledListBinding activityTransferenceScheduledListBinding = this.ColorUtilsCompanion;
        if (activityTransferenceScheduledListBinding == null) {
            int i2 = Messages_gKt + 35;
            ToggleMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i3 = 27 / 0;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("");
            }
            activityTransferenceScheduledListBinding = null;
        }
        RecyclerView recyclerView = activityTransferenceScheduledListBinding.IsEnabledMessageCompanion;
        recyclerView.setAdapter(IsEnabledMessage());
        recyclerView.addItemDecoration(new TransferItemDecoration(this));
        int i4 = Messages_gKt + 39;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private final void ToggleMessageCompanion() {
        int i = 2 % 2;
        ActivityTransferenceScheduledListBinding activityTransferenceScheduledListBinding = this.ColorUtilsCompanion;
        Object obj = null;
        if (activityTransferenceScheduledListBinding == null) {
            int i2 = Messages_gKt + 97;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i3 == 0) {
                obj.hashCode();
                throw null;
            }
            int i4 = ToggleMessageCompanion + 69;
            Messages_gKt = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 2 / 2;
            }
            activityTransferenceScheduledListBinding = null;
        }
        activityTransferenceScheduledListBinding.FlutterError.setRetryClickListener((TransferenceScheduledListActivity$retryClickListener$2$1) ColorUtils(Api.AnyClientKey.IsEnabledMessageCompanion(), new Object[]{this}, Api.AnyClientKey.IsEnabledMessageCompanion(), 1431688378, Api.AnyClientKey.IsEnabledMessageCompanion(), -1431688374, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.use_fingerprint_or_screen_lock_label).substring(0, 2).length() - 969743515));
    }

    private final void WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 67;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        ActivityTransferenceScheduledListBinding activityTransferenceScheduledListBinding = null;
        if (i2 % 2 != 0) {
            throw null;
        }
        ActivityTransferenceScheduledListBinding activityTransferenceScheduledListBinding2 = this.ColorUtilsCompanion;
        if (activityTransferenceScheduledListBinding2 == null) {
            int i4 = i3 + 5;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            activityTransferenceScheduledListBinding = activityTransferenceScheduledListBinding2;
        }
        SomaToolbar somaToolbar = activityTransferenceScheduledListBinding.ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(somaToolbar, "");
        ToolbarExtKt.ColorUtilsCompanion(somaToolbar, this, getResources().getString(R.string.WakelockPlusApi), true, Integer.valueOf(R.drawable.IsEnabledMessageCompanion), new Function0() { // from class: br.com.xpinc.finance.transference.scheduled_list.presentation.TransferenceScheduledListActivity$$ExternalSyntheticLambda2
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = 2 % 2;
                int i7 = ColorUtils + 111;
                IsEnabledMessageCompanion = i7 % 128;
                int i8 = i7 % 2;
                Unit unitIsEnabledMessageCompanion = TransferenceScheduledListActivity.IsEnabledMessageCompanion(this.IsEnabledMessage);
                if (i8 != 0) {
                    int i9 = 7 / 0;
                }
                return unitIsEnabledMessageCompanion;
            }
        });
        int i6 = Messages_gKt + 69;
        ToggleMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
    }

    private static final Unit ToggleMessage(TransferenceScheduledListActivity transferenceScheduledListActivity) {
        Unit unit;
        int i = 2 % 2;
        int i2 = Messages_gKt + 7;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(transferenceScheduledListActivity, "");
            super.onBackPressed();
            unit = Unit.INSTANCE;
            int i3 = 40 / 0;
        } else {
            Intrinsics.checkNotNullParameter(transferenceScheduledListActivity, "");
            super.onBackPressed();
            unit = Unit.INSTANCE;
        }
        int i4 = Messages_gKt + 17;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final Unit IsEnabledMessage(TransferenceScheduledListActivity transferenceScheduledListActivity, SomaAlertVO somaAlertVO) {
        Unit unit;
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 51;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(transferenceScheduledListActivity, "");
            Intrinsics.checkNotNullParameter(somaAlertVO, "");
            SomaAlertExtKt.ColorUtilsCompanion(transferenceScheduledListActivity, somaAlertVO);
            unit = Unit.INSTANCE;
            int i3 = 43 / 0;
        } else {
            Intrinsics.checkNotNullParameter(transferenceScheduledListActivity, "");
            Intrinsics.checkNotNullParameter(somaAlertVO, "");
            SomaAlertExtKt.ColorUtilsCompanion(transferenceScheduledListActivity, somaAlertVO);
            unit = Unit.INSTANCE;
        }
        int i4 = Messages_gKt + 97;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private final void Messages_gKt() {
        int i = 2 % 2;
        TransferenceScheduledListActivity transferenceScheduledListActivity = this;
        ColorUtilsCompanion().Messages_gKt().observe(transferenceScheduledListActivity, new TransferenceScheduledListActivity$sam$androidx_lifecycle_Observer$0(new TransferenceScheduledListActivity$setupObserver$1(this)));
        ColorUtilsCompanion().ToggleMessage().observe(transferenceScheduledListActivity, new TransferenceScheduledListActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.finance.transference.scheduled_list.presentation.TransferenceScheduledListActivity$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 49;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                TransferenceScheduledListActivity transferenceScheduledListActivity2 = this.ColorUtils;
                SomaAlertVO somaAlertVO = (SomaAlertVO) obj;
                if (i4 == 0) {
                    return TransferenceScheduledListActivity.IsEnabledMessageCompanion(transferenceScheduledListActivity2, somaAlertVO);
                }
                TransferenceScheduledListActivity.IsEnabledMessageCompanion(transferenceScheduledListActivity2, somaAlertVO);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }));
        ColorUtilsCompanion().WakelockPlusApiCompanion().observe(transferenceScheduledListActivity, new TransferenceScheduledListActivity$sam$androidx_lifecycle_Observer$0(new TransferenceScheduledListActivity$setupObserver$3(this)));
        ColorUtilsCompanion().WakelockPlusApi().observe(transferenceScheduledListActivity, new TransferenceScheduledListActivity$sam$androidx_lifecycle_Observer$0(new TransferenceScheduledListActivity$setupObserver$4(this)));
        int i2 = Messages_gKt + 83;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void IsEnabledMessage(Withdrawal p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 39;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessage().FlutterError(p0);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        IsEnabledMessage().FlutterError(p0);
        int i3 = Messages_gKt + 125;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    private static final void IsEnabledMessage(final TransferenceScheduledListActivity transferenceScheduledListActivity, final Withdrawal withdrawal) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(transferenceScheduledListActivity, "");
        Intrinsics.checkNotNullParameter(withdrawal, "");
        SignatureProvider signatureView = transferenceScheduledListActivity.getSignatureView();
        FragmentManager supportFragmentManager = transferenceScheduledListActivity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "");
        signatureView.IsEnabledMessageCompanion(supportFragmentManager, new Function1() { // from class: br.com.xpinc.finance.transference.scheduled_list.presentation.TransferenceScheduledListActivity$$ExternalSyntheticLambda3
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 49;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unit = (Unit) TransferenceScheduledListActivity.ColorUtils(FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), new Object[]{this.FlutterError, withdrawal, (List) obj}, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), -435329634, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), 435329636, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion());
                int i5 = ColorUtilsCompanion + 71;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return unit;
            }
        });
        int i2 = Messages_gKt + 71;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit ColorUtils(TransferenceScheduledListActivity transferenceScheduledListActivity, Withdrawal withdrawal, List list) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(transferenceScheduledListActivity, "");
        Intrinsics.checkNotNullParameter(withdrawal, "");
        Intrinsics.checkNotNullParameter(list, "");
        transferenceScheduledListActivity.ColorUtilsCompanion().FlutterError(new TransferenceScheduledListIntent.RequestWithdrawalCancellation(withdrawal, list));
        Unit unit = Unit.INSTANCE;
        int i2 = ToggleMessageCompanion + 107;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return unit;
    }

    private final void FlutterError(final Withdrawal p0) {
        int i = 2 % 2;
        new AlertDialog.Builder(this).setMessage(getString(R.string.IsEnabledMessage)).setPositiveButton(getString(R.string.ColorUtilsCompanion), new DialogInterface.OnClickListener() { // from class: br.com.xpinc.finance.transference.scheduled_list.presentation.TransferenceScheduledListActivity$$ExternalSyntheticLambda0
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                int i3 = 2 % 2;
                int i4 = FlutterError + 107;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                TransferenceScheduledListActivity.ColorUtilsCompanion(this.IsEnabledMessageCompanion, p0);
                int i6 = IsEnabledMessage + 89;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
            }
        }).setNegativeButton(getString(R.string.ColorUtils), new DialogInterface.OnClickListener() { // from class: br.com.xpinc.finance.transference.scheduled_list.presentation.TransferenceScheduledListActivity$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                int i3 = 2 % 2;
                int i4 = FlutterError + 35;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                TransferenceScheduledListActivity.IsEnabledMessageCompanion();
                int i6 = FlutterError + 93;
                ColorUtils = i6 % 128;
                if (i6 % 2 == 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }).show();
        int i2 = Messages_gKt + 71;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        TransferenceScheduledListActivity transferenceScheduledListActivity = (TransferenceScheduledListActivity) objArr[0];
        FutureWithdrawalVO futureWithdrawalVO = (FutureWithdrawalVO) objArr[1];
        int i = 2 % 2;
        int i2 = Messages_gKt + 7;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        transferenceScheduledListActivity.IsEnabledMessage().IsEnabledMessage(futureWithdrawalVO.getTransactions());
        int i4 = ToggleMessageCompanion + 45;
        Messages_gKt = i4 % 128;
        Object obj = null;
        if (i4 % 2 == 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    private static void b(boolean z, int[] iArr, byte[] bArr, Object[] objArr) throws Throwable {
        int i;
        int i2 = 2 % 2;
        _CREATION _creation = new _CREATION();
        int i3 = 0;
        int i4 = iArr[0];
        int i5 = 1;
        int i6 = iArr[1];
        int i7 = iArr[2];
        int i8 = iArr[3];
        char[] cArr = WakelockPlusApi;
        int i9 = 65428;
        char c = '0';
        if (cArr != null) {
            int length = cArr.length;
            char[] cArr2 = new char[length];
            int i10 = $10 + 107;
            $11 = i10 % 128;
            int i11 = i10 % 2;
            int i12 = 0;
            while (i12 < length) {
                try {
                    Object[] objArr2 = new Object[i5];
                    objArr2[i3] = Integer.valueOf(cArr[i12]);
                    Object objColorUtils = ICustomTabsService.ColorUtils(515509154);
                    if (objColorUtils == null) {
                        char cMyPid = (char) ((Process.myPid() >> 22) + i9);
                        int size = 3080 - View.MeasureSpec.getSize(i3);
                        int iIndexOf = TextUtils.indexOf("", c, i3) + 41;
                        byte b = (byte) 2;
                        byte b2 = (byte) (b - 2);
                        objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(cMyPid, size, iIndexOf, -452356506, false, $$e(b, b2, b2), new Class[]{Integer.TYPE});
                    }
                    cArr2[i12] = ((Character) ((Method) objColorUtils).invoke(null, objArr2)).charValue();
                    i12++;
                    i3 = 0;
                    i5 = 1;
                    i9 = 65428;
                    c = '0';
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
        char[] cArr3 = new char[i6];
        System.arraycopy(cArr, i4, cArr3, 0, i6);
        if (bArr != null) {
            char[] cArr4 = new char[i6];
            _creation.FlutterError = 0;
            char c2 = 0;
            while (_creation.FlutterError < i6) {
                if (bArr[_creation.FlutterError] == 1) {
                    int i13 = $10 + 113;
                    $11 = i13 % 128;
                    int i14 = i13 % 2;
                    int i15 = _creation.FlutterError;
                    try {
                        Object[] objArr3 = {Integer.valueOf(cArr3[_creation.FlutterError]), Integer.valueOf(c2)};
                        Object objColorUtils2 = ICustomTabsService.ColorUtils(-1316338894);
                        if (objColorUtils2 == null) {
                            char doubleTapTimeout = (char) (ViewConfiguration.getDoubleTapTimeout() >> 16);
                            int size2 = 981 - View.MeasureSpec.getSize(0);
                            int size3 = View.MeasureSpec.getSize(0) + 48;
                            byte b3 = (byte) ($$d & 7);
                            byte b4 = (byte) (b3 - 1);
                            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(doubleTapTimeout, size2, size3, 1245306614, false, $$e(b3, b4, b4), new Class[]{Integer.TYPE, Integer.TYPE});
                        }
                        cArr4[i15] = ((Character) ((Method) objColorUtils2).invoke(null, objArr3)).charValue();
                    } catch (Throwable th2) {
                        Throwable cause2 = th2.getCause();
                        if (cause2 == null) {
                            throw th2;
                        }
                        throw cause2;
                    }
                } else {
                    int i16 = _creation.FlutterError;
                    try {
                        Object[] objArr4 = {Integer.valueOf(cArr3[_creation.FlutterError]), Integer.valueOf(c2)};
                        Object objColorUtils3 = ICustomTabsService.ColorUtils(1757979146);
                        if (objColorUtils3 == null) {
                            objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) (TextUtils.lastIndexOf("", '0') + 1), 219 - Process.getGidForName(""), 27 - Drawable.resolveOpacity(0, 0), -1820639282, false, "f", new Class[]{Integer.TYPE, Integer.TYPE});
                        }
                        cArr4[i16] = ((Character) ((Method) objColorUtils3).invoke(null, objArr4)).charValue();
                    } catch (Throwable th3) {
                        Throwable cause3 = th3.getCause();
                        if (cause3 == null) {
                            throw th3;
                        }
                        throw cause3;
                    }
                }
                c2 = cArr4[_creation.FlutterError];
                Object[] objArr5 = {_creation, _creation};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1513402235);
                if (objColorUtils4 == null) {
                    byte b5 = (byte) 0;
                    byte b6 = b5;
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) ((ViewConfiguration.getLongPressTimeout() >> 16) + 65428), TextUtils.getOffsetAfter("", 0) + 3080, (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 39, 1584975169, false, $$e(b5, b6, b6), new Class[]{Object.class, Object.class});
                }
                ((Method) objColorUtils4).invoke(null, objArr5);
                int i17 = $11 + 43;
                $10 = i17 % 128;
                int i18 = i17 % 2;
            }
            cArr3 = cArr4;
        }
        if (i8 > 0) {
            int i19 = $10 + 85;
            $11 = i19 % 128;
            int i20 = i19 % 2;
            char[] cArr5 = new char[i6];
            i = 0;
            System.arraycopy(cArr3, 0, cArr5, 0, i6);
            int i21 = i6 - i8;
            System.arraycopy(cArr5, 0, cArr3, i21, i8);
            System.arraycopy(cArr5, i8, cArr3, 0, i21);
        } else {
            i = 0;
        }
        if (z) {
            char[] cArr6 = new char[i6];
            while (true) {
                _creation.FlutterError = i;
                if (_creation.FlutterError >= i6) {
                    break;
                }
                cArr6[_creation.FlutterError] = cArr3[(i6 - _creation.FlutterError) - 1];
                i = _creation.FlutterError + 1;
            }
            cArr3 = cArr6;
        }
        if (i7 > 0) {
            int i22 = $11 + 23;
            $10 = i22 % 128;
            int i23 = i22 % 2;
            int i24 = 0;
            while (true) {
                _creation.FlutterError = i24;
                if (_creation.FlutterError >= i6) {
                    break;
                }
                cArr3[_creation.FlutterError] = (char) (cArr3[_creation.FlutterError] - iArr[2]);
                i24 = _creation.FlutterError + 1;
            }
        }
        objArr[0] = new String(cArr3);
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        int i = 2 % 2;
        int i2 = Messages_gKt + 101;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char cIndexOf = (char) TextUtils.indexOf("", "", 0, 0);
            int iLastIndexOf = 871 - TextUtils.lastIndexOf("", '0', 0);
            int i4 = 35 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1));
            byte[] bArr = $$a;
            Object[] objArr2 = new Object[1];
            a((byte) (-bArr[23]), (byte) (-bArr[34]), (byte) (-bArr[18]), objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf, iLastIndexOf, i4, 573025130, false, (String) objArr2[0], null);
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
            char scrollDefaultDelay = (char) (ViewConfiguration.getScrollDefaultDelay() >> 16);
            int capsMode = TextUtils.getCapsMode("", 0, 0) + 872;
            int i5 = 35 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1));
            byte b = $$a[15];
            Object[] objArr5 = new Object[1];
            a(b, r19[22], b, objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(scrollDefaultDelay, capsMode, i5, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            int i6 = ToggleMessageCompanion + 75;
            Messages_gKt = i6 % 128;
            int i7 = i6 % 2;
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char deadChar = (char) KeyEvent.getDeadChar(0, 0);
                int i8 = 873 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1));
                int iMyTid = 35 - (Process.myTid() >> 22);
                Object[] objArr6 = new Object[1];
                a((byte) (-$$a[18]), r2[15], r2[8], objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(deadChar, i8, iMyTid, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i9 = ((int[]) objArr7[2])[0];
            int i10 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int i11 = ~System.identityHashCode(this);
            int i12 = 1495340036 + (((~((-159068419) | i11)) | (-996522115)) * (-933)) + (((~(i11 | (-996522115))) | 839157888) * 933) + 1554460227;
            int i13 = (i12 << 13) ^ i12;
            int i14 = i13 ^ (i13 >>> 17);
            ((int[]) objArr[0])[0] = i14 ^ (i14 << 5);
        } else {
            Object[] objArr8 = new Object[1];
            b(true, new int[]{37, 16, 179, 0}, new byte[]{0, 0, 1, 1, 0, 0, 1, 1, 1, 1, 1, 0, 1, 1, 1, 1}, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b(false, new int[]{53, 16, 0, 0}, new byte[]{1, 1, 1, 1, 0, 1, 1, 1, 1, 1, 0, 1, 1, 0, 1, 1}, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {120012208};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) Color.alpha(0), 1188 - View.getDefaultSize(0, 0), (ViewConfiguration.getPressedStateDuration() >> 16) + 33, 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, 891701426, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char c = (char) (1 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)));
                    int windowTouchSlop = 872 - (ViewConfiguration.getWindowTouchSlop() >> 8);
                    int iRed = 35 - Color.red(0);
                    Object[] objArr12 = new Object[1];
                    a((byte) (-$$a[18]), r13[15], r13[8], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(c, windowTouchSlop, iRed, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) TextUtils.getCapsMode("", 0, 0), (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 1089, 52 - (ViewConfiguration.getFadingEdgeLength() >> 16)), Boolean.TYPE});
                }
                objArr = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char c2 = (char) (1 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)));
                    int fadingEdgeLength = 872 - (ViewConfiguration.getFadingEdgeLength() >> 16);
                    int threadPriority = ((Process.getThreadPriority(0) + 20) >> 6) + 35;
                    Object[] objArr13 = new Object[1];
                    a((byte) (-$$a[18]), r6[15], r6[8], objArr13);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(c2, fadingEdgeLength, threadPriority, 1224434860, false, (String) objArr13[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr);
                try {
                    Object[] objArr14 = new Object[1];
                    b(false, new int[]{0, 22, 0, 0}, new byte[]{1, 1, 0, 0, 1, 0, 1, 0, 1, 0, 1, 1, 0, 0, 1, 1, 0, 0, 1, 1, 0, 0}, objArr14);
                    Class<?> cls3 = Class.forName((String) objArr14[0]);
                    Object[] objArr15 = new Object[1];
                    b(true, new int[]{22, 15, 0, 0}, new byte[]{1, 0, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 1, 1, 1}, objArr15);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr15[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char minimumFlingVelocity = (char) (ViewConfiguration.getMinimumFlingVelocity() >> 16);
                        int mode = View.MeasureSpec.getMode(0) + 872;
                        int i15 = 36 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1));
                        byte b2 = $$a[15];
                        Object[] objArr16 = new Object[1];
                        a(b2, r13[22], b2, objArr16);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(minimumFlingVelocity, mode, i15, -1719256914, false, (String) objArr16[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char cNormalizeMetaState = (char) KeyEvent.normalizeMetaState(0);
                        int jumpTapTimeout = 872 - (ViewConfiguration.getJumpTapTimeout() >> 16);
                        int windowTouchSlop2 = 35 - (ViewConfiguration.getWindowTouchSlop() >> 8);
                        byte[] bArr2 = $$a;
                        Object[] objArr17 = new Object[1];
                        a((byte) (-bArr2[23]), (byte) (-bArr2[34]), (byte) (-bArr2[18]), objArr17);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(cNormalizeMetaState, jumpTapTimeout, windowTouchSlop2, 573025130, false, (String) objArr17[0], null);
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
        int i16 = ((int[]) objArr[3])[0];
        int i17 = ((int[]) objArr[2])[0];
        if (i17 != i16) {
            ArrayList arrayList = new ArrayList();
            String[] strArr2 = (String[]) objArr[1];
            if (strArr2 != null) {
                int i18 = ToggleMessageCompanion + 83;
                Messages_gKt = i18 % 128;
                int i19 = i18 % 2;
                for (String str : strArr2) {
                    arrayList.add(str);
                }
            }
            throw new RuntimeException(String.valueOf(i17));
        }
        Object[] objArr18 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i20 = ((int[]) objArr[0])[0];
        int i21 = ((int[]) objArr[2])[0];
        int i22 = ((int[]) objArr[3])[0];
        String[] strArr3 = (String[]) objArr[1];
        int iIdentityHashCode = System.identityHashCode(this);
        int i23 = ~iIdentityHashCode;
        int i24 = i20 + (-1531078116) + (((~(1070479591 | i23)) | 85110941) * (-328)) + ((iIdentityHashCode | 85110941) * 164) + (((~(iIdentityHashCode | (-1070479592))) | 84029573 | (~(i23 | 1071560959))) * 164);
        int i25 = (i24 << 13) ^ i24;
        int i26 = i25 ^ (i25 >>> 17);
        ((int[]) objArr18[0])[0] = i26 ^ (i26 << 5);
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        TransferenceScheduledListActivity transferenceScheduledListActivity = (TransferenceScheduledListActivity) objArr[0];
        Withdrawal withdrawal = (Withdrawal) objArr[1];
        List list = (List) objArr[2];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 115;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(transferenceScheduledListActivity, withdrawal, list);
        int i4 = ToggleMessageCompanion + 73;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtils;
    }

    static void ColorUtils() {
        WakelockPlusApi = new char[]{7789, 7738, 7732, 7734, 7725, 7729, 7739, 7700, 7699, 7724, 7693, 7709, 7739, 7723, 7726, 7729, 7732, 7685, 7690, 7728, 7732, 7738, 7791, 7732, 7734, 7731, 7725, 7739, 7742, 7686, 7686, 7737, 7729, 7724, 7733, 7739, 7733, 7885, 8001, 8002, 8059, 8052, 8004, 7854, 7840, 8000, 8007, 8004, 8029, 7847, 8003, 8003, 8005, 7785, 7739, 7737, 7732, 7724, 7731, 7731, 7723, 7741, 7689, 7735, 7728, 7688, 7684, 7732, 7737};
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 41;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        int i4 = Messages_gKt + 49;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 105;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        int i4 = Messages_gKt + 21;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 79;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        if (i3 != 0) {
            int i4 = 34 / 0;
        }
    }

    public final void setSignatureView(SignatureProvider signatureProvider) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 77;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(signatureProvider, "");
        this.signatureView = signatureProvider;
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit ToggleMessageCompanion(TransferenceScheduledListActivity transferenceScheduledListActivity, Withdrawal withdrawal) {
        return (Unit) ColorUtils(FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), new Object[]{transferenceScheduledListActivity, withdrawal}, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), -753340478, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), 753340481, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion());
    }

    private final void ColorUtilsCompanion(FutureWithdrawalVO p0) {
        ColorUtils(FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), new Object[]{this, p0}, Api.AnyClientKey.IsEnabledMessageCompanion(), 1963849924, Api.AnyClientKey.IsEnabledMessageCompanion(), -1963849924, Api.AnyClientKey.IsEnabledMessageCompanion());
    }

    private final TransferenceScheduledListActivity$retryClickListener$2$1 FlutterError() {
        return (TransferenceScheduledListActivity$retryClickListener$2$1) ColorUtils(Api.AnyClientKey.IsEnabledMessageCompanion(), new Object[]{this}, Api.AnyClientKey.IsEnabledMessageCompanion(), 1431688378, Api.AnyClientKey.IsEnabledMessageCompanion(), -1431688374, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.use_fingerprint_or_screen_lock_label).substring(0, 2).length() - 969743515);
    }

    public static /* synthetic */ TransferenceScheduledListActivity$retryClickListener$2$1 ColorUtils(TransferenceScheduledListActivity transferenceScheduledListActivity) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 93;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        TransferenceScheduledListActivity$retryClickListener$2$1 transferenceScheduledListActivity$retryClickListener$2$1FlutterError = FlutterError(transferenceScheduledListActivity);
        int i4 = ToggleMessageCompanion + 17;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return transferenceScheduledListActivity$retryClickListener$2$1FlutterError;
    }

    public static /* synthetic */ Unit FlutterError(TransferenceScheduledListActivity transferenceScheduledListActivity, Withdrawal withdrawal) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 105;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) ColorUtils(FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), new Object[]{transferenceScheduledListActivity, withdrawal}, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), -753340478, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), 753340481, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion());
        int i4 = Messages_gKt + 67;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(TransferenceScheduledListActivity transferenceScheduledListActivity, Withdrawal withdrawal, List list) {
        return (Unit) ColorUtils(FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), new Object[]{transferenceScheduledListActivity, withdrawal, list}, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), -435329634, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), 435329636, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion());
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(TransferenceScheduledListActivity transferenceScheduledListActivity, SomaAlertVO somaAlertVO) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 85;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(transferenceScheduledListActivity, somaAlertVO);
        int i4 = Messages_gKt + 117;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 13;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ TransferSchedulesItemAdapter ColorUtilsCompanion(TransferenceScheduledListActivity transferenceScheduledListActivity) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 75;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        TransferSchedulesItemAdapter transferSchedulesItemAdapterWakelockPlusApi = WakelockPlusApi(transferenceScheduledListActivity);
        if (i3 != 0) {
            int i4 = 52 / 0;
        }
        int i5 = Messages_gKt + 77;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return transferSchedulesItemAdapterWakelockPlusApi;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(TransferenceScheduledListActivity transferenceScheduledListActivity) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 53;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitToggleMessage = ToggleMessage(transferenceScheduledListActivity);
        int i4 = ToggleMessageCompanion + 115;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return unitToggleMessage;
    }

    public static /* synthetic */ void ColorUtilsCompanion(TransferenceScheduledListActivity transferenceScheduledListActivity, Withdrawal withdrawal) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 81;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(transferenceScheduledListActivity, withdrawal);
        int i4 = ToggleMessageCompanion + 23;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }
}
