package br.com.xpinc.pix.pix_receipts.expanded.presentation;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.PointF;
import android.media.AudioTrack;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.appcompat.app.ActionBar;
import androidx.core.content.ContextCompat;
import androidx.databinding.DataBindingUtil;
import br.com.xpinc.finance.navigations.model.pix.ToPixReceiptExpandedNavDirection;
import br.com.xpinc.financecomponenents.headerView.HeaderView;
import br.com.xpinc.financecomponenents.success.base.BaseExpandedReceiptActivity;
import br.com.xpinc.financecomponenents.success.base.BaseExpandedReceiptViewModel;
import br.com.xpinc.financecomponenents.success.model.ReceiptVO;
import br.com.xpinc.financecomponenents.success.model.ReceiptVOSections;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.ViewModelDelegate;
import br.com.xpinc.mobile.commons.navigation.internal.domain.model.IntentResolver;
import br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection;
import br.com.xpinc.pix.pix_receipts.R;
import br.com.xpinc.pix.pix_receipts.databinding.ActivityPixReceiptExpandedBinding;
import com.adobe.marketing.mobile.services.ui.common.PresentationObserver;
import com.google.apphosting.datastore.testing.DatastoreTestTrace;
import com.google.common.base.Ascii;
import com.google.common.util.concurrent.AggregateFutureState;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import o.ICustomTabsService;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 '2\u00020\u0001:\u0001'B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0003J\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0011\u0010\u0017R\u0014\u0010\u0014\u001a\u00020\u00188WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0011\u001a\u00020\u001b8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u001e8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\"\u0010#R\u001b\u0010\"\u001a\u00020\u00188CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010%\u001a\u0004\b&\u0010\u001a"}, d2 = {"Lbr/com/xpinc/pix/pix_receipts/expanded/presentation/PixReceiptExpandedActivity;", "Lbr/com/xpinc/financecomponenents/success/base/BaseExpandedReceiptActivity;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/MenuItem;", "item", "", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "onBackPressed", "WakelockPlusApiCompanioncodec2", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVO;", "FlutterError", "(Lbr/com/xpinc/financecomponenents/success/model/ReceiptVO;)V", "", "ColorUtilsCompanion", "(Ljava/lang/String;)V", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOSections;", "(Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOSections;)V", "Lbr/com/xpinc/pix/pix_receipts/expanded/presentation/PixReceiptExpandedViewModel;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "()Lbr/com/xpinc/pix/pix_receipts/expanded/presentation/PixReceiptExpandedViewModel;", "Lbr/com/xpinc/financecomponenents/headerView/HeaderView;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "()Lbr/com/xpinc/financecomponenents/headerView/HeaderView;", "Landroid/widget/ListView;", "ColorUtils", "()Landroid/widget/ListView;", "Lbr/com/xpinc/pix/pix_receipts/databinding/ActivityPixReceiptExpandedBinding;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/pix/pix_receipts/databinding/ActivityPixReceiptExpandedBinding;", "IsEnabledMessage", "Lbr/com/xpinc/mobile/commons/base/ViewModelDelegate;", "ToggleMessageCompanion", "Companion__"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PixReceiptExpandedActivity extends BaseExpandedReceiptActivity {
    static final /* synthetic */ KProperty<Object>[] ColorUtilsCompanion;

    /* JADX INFO: renamed from: Companion__, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int IsEnabledMessage;
    private static int ToggleMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final ViewModelDelegate IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private ActivityPixReceiptExpandedBinding IsEnabledMessage;
    private static final byte[] $$c = {99, -27, 72, -83};
    private static final int $$f = 78;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {49, Ascii.NAK, Ascii.ETB, -6, -42, 46, -41, Ascii.CR, -1, -10, 7, 1, Ascii.ETB, -24, -14, 0, Ascii.DC2, -6, 2, 34, -44, 2, -3, Ascii.SI, -13, 5, -6, 1, -44, 3, -3, -3, Ascii.GS, -31, Ascii.VT, -3, -7, -38, -9, 1, 0, Ascii.SI, -13, 45, -45, 0, 3, -3};
    private static final int $$b = 229;
    private static int Messages_gKt = 0;
    private static int WakelockPlusApiCompanion = 1;
    private static int ColorUtils = 0;

    /* JADX WARN: Removed duplicated region for block: B:20:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0025  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0025 -> B:23:0x002b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$i(int r7, int r8, int r9) {
        /*
            int r8 = r8 * 3
            int r8 = 70 - r8
            int r7 = r7 + 4
            byte[] r0 = br.com.xpinc.pix.pix_receipts.expanded.presentation.PixReceiptExpandedActivity.$$c
            int r9 = r9 * 2
            int r9 = r9 + 1
            byte[] r1 = new byte[r9]
            r2 = 0
            if (r0 != 0) goto L15
            r8 = r7
            r3 = r9
            r4 = r2
            goto L2b
        L15:
            r3 = r2
        L16:
            int r4 = r3 + 1
            byte r5 = (byte) r8
            r1[r3] = r5
            int r7 = r7 + 1
            if (r4 != r9) goto L25
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            return r7
        L25:
            r3 = r0[r7]
            r6 = r8
            r8 = r7
            r7 = r3
            r3 = r6
        L2b:
            int r7 = -r7
            int r7 = r7 + r3
            r3 = r4
            r6 = r8
            r8 = r7
            r7 = r6
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pix.pix_receipts.expanded.presentation.PixReceiptExpandedActivity.$$i(int, int, int):java.lang.String");
    }

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i6;
        int i8 = ~i3;
        int i9 = (~(i7 | i8)) | i5;
        int i10 = i8 | i5;
        int i11 = (~((~i5) | i6)) | (~i10);
        int i12 = (~(i3 | i7 | i5)) | (~(i10 | i6));
        int i13 = i5 + i6 + i4 + (528639218 * i) + ((-532493036) * i2);
        int i14 = i13 * i13;
        int i15 = ((i5 * 873666089) - 1460666368) + (873666089 * i6) + ((-875965520) * i9) + (437982760 * i11) + ((-437982760) * i12) + (435683328 * i4) + (1819279360 * i) + ((-1621098496) * i2) + (586088448 * i14);
        int i16 = (i5 * (-1573143961)) + 2078511484 + (i6 * (-1573143961)) + (i9 * 1872) + (i11 * (-936)) + (i12 * 936) + (i4 * (-1573143025)) + (i * 123045422) + (i2 * (-1548035028)) + (i14 * 1845559296);
        int i17 = i15 + (i16 * i16 * 1848705024);
        return i17 != 1 ? i17 != 2 ? FlutterError(objArr) : ColorUtilsCompanion(objArr) : IsEnabledMessageCompanion(objArr);
    }

    private static void a(byte b, int i, short s, Object[] objArr) {
        int i2 = (i * 3) + 67;
        byte[] bArr = $$a;
        int i3 = s + 4;
        byte[] bArr2 = new byte[25 - b];
        int i4 = 24 - b;
        int i5 = -1;
        if (bArr == null) {
            i2 = (-i2) + i3;
            i3 = i3;
            i5 = -1;
        }
        while (true) {
            int i6 = i5 + 1;
            int i7 = i3 + 1;
            bArr2[i6] = (byte) i2;
            if (i6 == i4) {
                objArr[0] = new String(bArr2, 0);
                return;
            }
            i2 = (-bArr[i7]) + i2;
            i3 = i7;
            i5 = i6;
        }
    }

    /* JADX INFO: renamed from: br.com.xpinc.pix.pix_receipts.expanded.presentation.PixReceiptExpandedActivity$Companion__, reason: from kotlin metadata */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\f\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\r"}, d2 = {"Lbr/com/xpinc/pix/pix_receipts/expanded/presentation/PixReceiptExpandedActivity$Companion__;", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/IntentResolver;", "Lbr/com/xpinc/finance/navigations/model/pix/ToPixReceiptExpandedNavDirection;", "<init>", "()V", "Landroid/content/Context;", "p0", "", "p1", "Landroid/content/Intent;", "ColorUtils", "(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent;", "ColorUtilsCompanion", "(Landroid/content/Context;Lbr/com/xpinc/finance/navigations/model/pix/ToPixReceiptExpandedNavDirection;)Landroid/content/Intent;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion implements IntentResolver<ToPixReceiptExpandedNavDirection> {
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        @Override // br.com.xpinc.mobile.commons.navigation.internal.domain.model.IntentResolver
        public final /* synthetic */ Intent ColorUtilsCompanion(Context context, NavDirection navDirection) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 21;
            FlutterError = i2 % 128;
            ToPixReceiptExpandedNavDirection toPixReceiptExpandedNavDirection = (ToPixReceiptExpandedNavDirection) navDirection;
            if (i2 % 2 == 0) {
                ColorUtilsCompanion(context, toPixReceiptExpandedNavDirection);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            Intent intentColorUtilsCompanion = ColorUtilsCompanion(context, toPixReceiptExpandedNavDirection);
            int i3 = FlutterError + 11;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            return intentColorUtilsCompanion;
        }

        public static Intent ColorUtils(Context p0, String p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Intent intentPutExtra = new Intent(p0, (Class<?>) PixReceiptExpandedActivity.class).putExtra("id_information", p1);
            Intrinsics.checkNotNullExpressionValue(intentPutExtra, "");
            int i2 = FlutterError + 75;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return intentPutExtra;
            }
            throw null;
        }

        private static Intent ColorUtilsCompanion(Context p0, ToPixReceiptExpandedNavDirection p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Intent intentPutExtra = new Intent(p0, (Class<?>) PixReceiptExpandedActivity.class).putExtra("id_information", p1.getPaymentID());
            Intrinsics.checkNotNullExpressionValue(intentPutExtra, "");
            int i2 = IsEnabledMessageCompanion + 57;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return intentPutExtra;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public PixReceiptExpandedActivity() {
        final PixReceiptExpandedActivity pixReceiptExpandedActivity = this;
        this.IsEnabledMessageCompanion = new ViewModelDelegate(Reflection.getOrCreateKotlinClass(PixReceiptExpandedViewModel.class), pixReceiptExpandedActivity, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.pix.pix_receipts.expanded.presentation.PixReceiptExpandedActivity$special$$inlined$appViewModel$1
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            private DaggerViewModelFactory ColorUtilsCompanion() {
                int i = 2 % 2;
                int i2 = ColorUtils + 21;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory vmFactory = pixReceiptExpandedActivity.getVmFactory();
                int i4 = ColorUtils + 1;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 == 0) {
                    return vmFactory;
                }
                throw null;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 61;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory daggerViewModelFactoryColorUtilsCompanion = ColorUtilsCompanion();
                int i4 = ColorUtils + 19;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 == 0) {
                    return daggerViewModelFactoryColorUtilsCompanion;
                }
                throw null;
            }
        });
    }

    @Override // br.com.xpinc.financecomponenents.success.base.BaseExpandedReceiptActivity
    public final /* synthetic */ LinearLayout ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 79;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        HeaderView headerViewWakelockPlusApiCompanionExternalSyntheticLambda0 = WakelockPlusApiCompanionExternalSyntheticLambda0();
        if (i3 == 0) {
            int i4 = 31 / 0;
        }
        return headerViewWakelockPlusApiCompanionExternalSyntheticLambda0;
    }

    @Override // br.com.xpinc.financecomponenents.success.base.BaseExpandedReceiptActivity
    public final /* synthetic */ BaseExpandedReceiptViewModel FlutterError() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 35;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            WakelockPlusApiCompanionExternalSyntheticLambda1();
            throw null;
        }
        PixReceiptExpandedViewModel pixReceiptExpandedViewModelWakelockPlusApiCompanionExternalSyntheticLambda1 = WakelockPlusApiCompanionExternalSyntheticLambda1();
        int i3 = WakelockPlusApiCompanion + 27;
        Messages_gKt = i3 % 128;
        if (i3 % 2 == 0) {
            return pixReceiptExpandedViewModelWakelockPlusApiCompanionExternalSyntheticLambda1;
        }
        throw null;
    }

    private PixReceiptExpandedViewModel WakelockPlusApiCompanionExternalSyntheticLambda1() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 51;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            return ToggleMessageCompanion();
        }
        ToggleMessageCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private HeaderView WakelockPlusApiCompanionExternalSyntheticLambda0() {
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 19;
        WakelockPlusApiCompanion = i3 % 128;
        ActivityPixReceiptExpandedBinding activityPixReceiptExpandedBinding = null;
        if (i3 % 2 == 0) {
            activityPixReceiptExpandedBinding.hashCode();
            throw null;
        }
        ActivityPixReceiptExpandedBinding activityPixReceiptExpandedBinding2 = this.IsEnabledMessage;
        if (activityPixReceiptExpandedBinding2 == null) {
            int i4 = i2 + 33;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i5 == 0) {
                int i6 = 82 / 0;
            }
            int i7 = WakelockPlusApiCompanion + 85;
            Messages_gKt = i7 % 128;
            int i8 = i7 % 2;
        } else {
            activityPixReceiptExpandedBinding = activityPixReceiptExpandedBinding2;
        }
        HeaderView headerView = activityPixReceiptExpandedBinding.IsEnabledMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(headerView, "");
        return headerView;
    }

    @Override // br.com.xpinc.financecomponenents.success.base.BaseExpandedReceiptActivity
    public final ListView ColorUtils() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 7;
        int i3 = i2 % 128;
        WakelockPlusApiCompanion = i3;
        int i4 = i2 % 2;
        ActivityPixReceiptExpandedBinding activityPixReceiptExpandedBinding = this.IsEnabledMessage;
        if (activityPixReceiptExpandedBinding == null) {
            int i5 = i3 + 55;
            Messages_gKt = i5 % 128;
            int i6 = i5 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityPixReceiptExpandedBinding = null;
        }
        ListView listView = activityPixReceiptExpandedBinding.IsEnabledMessage;
        Intrinsics.checkNotNullExpressionValue(listView, "");
        return listView;
    }

    static {
        ToggleMessage = 1;
        IsEnabledMessage();
        ColorUtilsCompanion = new KProperty[]{Reflection.property1(new PropertyReference1Impl(PixReceiptExpandedActivity.class, "viewModel", "getViewModel()Lbr/com/xpinc/pix/pix_receipts/expanded/presentation/PixReceiptExpandedViewModel;", 0))};
        Object obj = null;
        INSTANCE = new Companion(null);
        int i = ColorUtils + 59;
        ToggleMessage = i % 128;
        if (i % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    private final PixReceiptExpandedViewModel ToggleMessageCompanion() {
        ViewModelDelegate viewModelDelegate;
        PixReceiptExpandedActivity pixReceiptExpandedActivity;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = Messages_gKt + 65;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            viewModelDelegate = this.IsEnabledMessageCompanion;
            pixReceiptExpandedActivity = this;
            kProperty = ColorUtilsCompanion[1];
        } else {
            viewModelDelegate = this.IsEnabledMessageCompanion;
            pixReceiptExpandedActivity = this;
            kProperty = ColorUtilsCompanion[0];
        }
        PixReceiptExpandedViewModel pixReceiptExpandedViewModel = (PixReceiptExpandedViewModel) viewModelDelegate.FlutterError(pixReceiptExpandedActivity, kProperty);
        int i3 = WakelockPlusApiCompanion + 65;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        return pixReceiptExpandedViewModel;
    }

    @Override // br.com.xpinc.financecomponenents.success.base.BaseExpandedReceiptActivity, br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 103;
        WakelockPlusApiCompanion = i2 % 128;
        ActivityPixReceiptExpandedBinding activityPixReceiptExpandedBinding = null;
        if (i2 % 2 != 0) {
            super.onCreate(p0);
            ActivityPixReceiptExpandedBinding activityPixReceiptExpandedBinding2 = (ActivityPixReceiptExpandedBinding) DataBindingUtil.setContentView(this, R.layout.FlutterError);
            this.IsEnabledMessage = activityPixReceiptExpandedBinding2;
            if (activityPixReceiptExpandedBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i3 = Messages_gKt + 83;
                WakelockPlusApiCompanion = i3 % 128;
                int i4 = i3 % 2;
            } else {
                activityPixReceiptExpandedBinding = activityPixReceiptExpandedBinding2;
            }
            activityPixReceiptExpandedBinding.IsEnabledMessageCompanion(ToggleMessageCompanion());
            activityPixReceiptExpandedBinding.setLifecycleOwner(this);
            activityPixReceiptExpandedBinding.IsEnabledMessage.setAdapter((ListAdapter) WakelockPlusApi());
            WakelockPlusApiCompanioncodec2();
            Messages_gKt();
            return;
        }
        super.onCreate(p0);
        this.IsEnabledMessage = (ActivityPixReceiptExpandedBinding) DataBindingUtil.setContentView(this, R.layout.FlutterError);
        activityPixReceiptExpandedBinding.hashCode();
        throw null;
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem item) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 109;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(item, "");
        if (item.getItemId() == 16908332) {
            int i4 = Messages_gKt + 115;
            WakelockPlusApiCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                onBackPressed();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            onBackPressed();
            int i5 = WakelockPlusApiCompanion + 61;
            Messages_gKt = i5 % 128;
            int i6 = i5 % 2;
        }
        return super.onOptionsItemSelected(item);
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        PixReceiptExpandedActivity pixReceiptExpandedActivity = (PixReceiptExpandedActivity) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 85;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        super.onBackPressed();
        pixReceiptExpandedActivity.finishAffinity();
        int i4 = WakelockPlusApiCompanion + 13;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private void WakelockPlusApiCompanioncodec2() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 13;
        int i3 = i2 % 128;
        WakelockPlusApiCompanion = i3;
        int i4 = i2 % 2;
        ActivityPixReceiptExpandedBinding activityPixReceiptExpandedBinding = this.IsEnabledMessage;
        ActivityPixReceiptExpandedBinding activityPixReceiptExpandedBinding2 = null;
        if (activityPixReceiptExpandedBinding == null) {
            int i5 = i3 + 123;
            Messages_gKt = i5 % 128;
            int i6 = i5 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityPixReceiptExpandedBinding = null;
        }
        setSupportActionBar(activityPixReceiptExpandedBinding.ToggleMessage);
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.IsEnabledMessage(getString(R.string._CREATION));
        }
        ActivityPixReceiptExpandedBinding activityPixReceiptExpandedBinding3 = this.IsEnabledMessage;
        if (activityPixReceiptExpandedBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i7 = WakelockPlusApiCompanion + 57;
            Messages_gKt = i7 % 128;
            int i8 = i7 % 2;
        } else {
            activityPixReceiptExpandedBinding2 = activityPixReceiptExpandedBinding3;
        }
        activityPixReceiptExpandedBinding2.ToggleMessage.setBackEnabled(this, true, ContextCompat.getDrawable(this, R.drawable.FlutterError));
    }

    @Override // br.com.xpinc.financecomponenents.success.base.BaseExpandedReceiptActivity
    public final void FlutterError(ReceiptVO p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 123;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            ColorUtilsCompanion(p0.getText().getHeader());
            IsEnabledMessage(AggregateFutureState.AnonymousClass1.ColorUtilsCompanion(), PresentationObserver.Companion.IsEnabledMessageCompanion(), PresentationObserver.Companion.IsEnabledMessageCompanion(), PresentationObserver.Companion.IsEnabledMessageCompanion(), 4020101, -4020099, new Object[]{this, p0.getSections()});
            return;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        ColorUtilsCompanion(p0.getText().getHeader());
        IsEnabledMessage(AggregateFutureState.AnonymousClass1.ColorUtilsCompanion(), PresentationObserver.Companion.IsEnabledMessageCompanion(), PresentationObserver.Companion.IsEnabledMessageCompanion(), PresentationObserver.Companion.IsEnabledMessageCompanion(), 4020101, -4020099, new Object[]{this, p0.getSections()});
        throw null;
    }

    private final void ColorUtilsCompanion(String p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 29;
        int i3 = i2 % 128;
        WakelockPlusApiCompanion = i3;
        int i4 = i2 % 2;
        ActivityPixReceiptExpandedBinding activityPixReceiptExpandedBinding = this.IsEnabledMessage;
        Object obj = null;
        if (activityPixReceiptExpandedBinding == null) {
            int i5 = i3 + 55;
            Messages_gKt = i5 % 128;
            int i6 = i5 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i6 != 0) {
                throw null;
            }
            activityPixReceiptExpandedBinding = null;
        }
        activityPixReceiptExpandedBinding.IsEnabledMessageCompanion.setHeaderViewText(p0);
        int i7 = Messages_gKt + 1;
        WakelockPlusApiCompanion = i7 % 128;
        if (i7 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        PixReceiptExpandedActivity pixReceiptExpandedActivity = (PixReceiptExpandedActivity) objArr[0];
        ReceiptVOSections receiptVOSections = (ReceiptVOSections) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 65;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        pixReceiptExpandedActivity.WakelockPlusApi().IsEnabledMessage(receiptVOSections);
        int i4 = Messages_gKt + 67;
        WakelockPlusApiCompanion = i4 % 128;
        Object obj = null;
        if (i4 % 2 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0173  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void b(int r25, boolean r26, int r27, int r28, char[] r29, java.lang.Object[] r30) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 381
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pix.pix_receipts.expanded.presentation.PixReceiptExpandedActivity.b(int, boolean, int, int, char[], java.lang.Object[]):void");
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) throws Throwable {
        char c;
        Object[] objArr2;
        PixReceiptExpandedActivity pixReceiptExpandedActivity = (PixReceiptExpandedActivity) objArr[0];
        Context context = (Context) objArr[1];
        int i = 2 % 2;
        int i2 = Messages_gKt + 69;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char c2 = (char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
            int scrollBarFadeDuration = (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 872;
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0) + 35;
            byte[] bArr = $$a;
            Object[] objArr3 = new Object[1];
            a(bArr[15], bArr[18], bArr[8], objArr3);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(c2, scrollBarFadeDuration, iMakeMeasureSpec, 573025130, false, (String) objArr3[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr4 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 13, true, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 28, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + DatastoreTestTrace.FirestoreV1Action.MATCHING_DOCUMENTS_FIELD_NUMBER, new char[]{1, 6, '\f', 15, 1, 11, 65534, '\b', 0, '\f', '\t', 65504, '\n', 2, 17, 16, 22, 65520, 65483, 16, '\f', 65483}, objArr4);
        Class<?> cls = Class.forName((String) objArr4[0]);
        Object[] objArr5 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 20, false, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 30, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 224, new char[]{5, '\r', 2, 6, 65534, 65534, 5, 65530, '\t', '\f', 65534, 65533, 65515, 65534, 65530}, objArr5);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr5[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            int offsetAfter = TextUtils.getOffsetAfter("", 0) + 872;
            int i4 = 35 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
            byte[] bArr2 = $$a;
            Object[] objArr6 = new Object[1];
            a(bArr2[23], bArr2[15], bArr2[2], objArr6);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) ((SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) - 1), offsetAfter, i4, -1719256914, false, (String) objArr6[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            int i5 = WakelockPlusApiCompanion + 65;
            Messages_gKt = i5 % 128;
            int i6 = i5 % 2;
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char c3 = (char) (1 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)));
                int pressedStateDuration = 872 - (ViewConfiguration.getPressedStateDuration() >> 16);
                int maximumFlingVelocity = (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 35;
                byte[] bArr3 = $$a;
                Object[] objArr7 = new Object[1];
                a(bArr3[7], bArr3[11], (byte) ($$b & 56), objArr7);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(c3, pressedStateDuration, maximumFlingVelocity, 1224434860, false, (String) objArr7[0], null);
            }
            Object[] objArr8 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr2 = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i7 = ((int[]) objArr8[2])[0];
            int i8 = ((int[]) objArr8[3])[0];
            String[] strArr = (String[]) objArr8[1];
            int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
            int i9 = (((1764078340 + ((~((~iFreeMemory) | (-538198017))) * 433)) + (((~((-449549699) | iFreeMemory)) | (-706040835)) * (-433))) + (((~(iFreeMemory | (-706040835))) | (-987747715)) * 433)) - 1947582753;
            int i10 = (i9 << 13) ^ i9;
            int i11 = i10 ^ (i10 >>> 17);
            ((int[]) objArr2[0])[0] = i11 ^ (i11 << 5);
            c = 2;
        } else {
            Object[] objArr9 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() - 2, true, 17 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.fingerprint_or_screen_lock_prompt_message).substring(0, 4).length() + 233, new char[]{11, 3, 18, 17, 23, 65521, 65484, 5, '\f', 65535, '\n', 65484, 65535, 20, 65535, '\b'}, objArr9);
            Class<?> cls2 = Class.forName((String) objArr9[0]);
            Object[] objArr10 = new Object[1];
            b(16 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), true, TextUtils.getOffsetBefore("", 0) + 10, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 206, new char[]{65531, 65506, 19, 14, 3, 14, '\b', 65535, 65534, 3, 65535, 65534, '\t', 65501, 2, '\r'}, objArr10);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr10[0], Object.class).invoke(null, pixReceiptExpandedActivity)).intValue();
            try {
                Object[] objArr11 = {-2016606248};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (Color.rgb(0, 0, 0) + 16777216), (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 1187, 34 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr12 = {Integer.valueOf(iIntValue), 0, -1947582753, ((Constructor) objColorUtils4).newInstance(objArr11), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char size = (char) View.MeasureSpec.getSize(0);
                    int scrollBarSize = (ViewConfiguration.getScrollBarSize() >> 8) + 872;
                    int maxKeyCode = 35 - (KeyEvent.getMaxKeyCode() >> 16);
                    byte[] bArr4 = $$a;
                    Object[] objArr13 = new Object[1];
                    a(bArr4[7], bArr4[11], (byte) ($$b & 56), objArr13);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(size, scrollBarSize, maxKeyCode, -905420359, false, (String) objArr13[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (ViewConfiguration.getTapTimeout() >> 16), Color.green(0) + 1090, (Process.myTid() >> 22) + 52), Boolean.TYPE});
                }
                Object[] objArr14 = (Object[]) ((Method) objColorUtils5).invoke(null, objArr12);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char c4 = (char) (1 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)));
                    int offsetAfter2 = 872 - TextUtils.getOffsetAfter("", 0);
                    int packedPositionType = ExpandableListView.getPackedPositionType(0L) + 35;
                    byte[] bArr5 = $$a;
                    Object[] objArr15 = new Object[1];
                    a(bArr5[7], bArr5[11], (byte) ($$b & 56), objArr15);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(c4, offsetAfter2, packedPositionType, 1224434860, false, (String) objArr15[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr14);
                try {
                    Object[] objArr16 = new Object[1];
                    b(KeyEvent.keyCodeFromString("") + 22, true, KeyEvent.keyCodeFromString("") + 7, (ViewConfiguration.getTapTimeout() >> 16) + 238, new char[]{1, 6, '\f', 15, 1, 11, 65534, '\b', 0, '\f', '\t', 65504, '\n', 2, 17, 16, 22, 65520, 65483, 16, '\f', 65483}, objArr16);
                    Class<?> cls3 = Class.forName((String) objArr16[0]);
                    Object[] objArr17 = new Object[1];
                    b(15 - (Process.myTid() >> 22), false, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.st_desc_story_index).substring(0, 11).length() - 6, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 224, new char[]{5, '\r', 2, 6, 65534, 65534, 5, 65530, '\t', '\f', 65534, 65533, 65515, 65534, 65530}, objArr17);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr17[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char edgeSlop = (char) (ViewConfiguration.getEdgeSlop() >> 16);
                        int iMyTid = 872 - (Process.myTid() >> 22);
                        int windowTouchSlop = (ViewConfiguration.getWindowTouchSlop() >> 8) + 35;
                        byte[] bArr6 = $$a;
                        Object[] objArr18 = new Object[1];
                        a(bArr6[23], bArr6[15], bArr6[2], objArr18);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(edgeSlop, iMyTid, windowTouchSlop, -1719256914, false, (String) objArr18[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        int jumpTapTimeout = (ViewConfiguration.getJumpTapTimeout() >> 16) + 872;
                        int maxKeyCode2 = 35 - (KeyEvent.getMaxKeyCode() >> 16);
                        byte[] bArr7 = $$a;
                        Object[] objArr19 = new Object[1];
                        a(bArr7[15], bArr7[18], bArr7[8], objArr19);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion((char) (AndroidCharacter.getMirror('0') - '0'), jumpTapTimeout, maxKeyCode2, 573025130, false, (String) objArr19[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
                    int i12 = Messages_gKt + 125;
                    WakelockPlusApiCompanion = i12 % 128;
                    c = 2;
                    int i13 = i12 % 2;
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
        int i14 = ((int[]) objArr2[3])[0];
        int i15 = ((int[]) objArr2[c])[0];
        if (i15 != i14) {
            ArrayList arrayList = new ArrayList();
            String[] strArr2 = (String[]) objArr2[1];
            if (strArr2 != null) {
                for (String str : strArr2) {
                    arrayList.add(str);
                }
            }
            throw new RuntimeException(String.valueOf(i15));
        }
        Object[] objArr20 = new Object[4];
        objArr20[0] = new int[1];
        objArr20[c] = new int[]{i};
        objArr20[3] = new int[]{i};
        int i16 = ((int[]) objArr2[0])[0];
        int i17 = ((int[]) objArr2[c])[0];
        int i18 = ((int[]) objArr2[3])[0];
        objArr20[1] = (String[]) objArr2[1];
        int elapsedCpuTime = (int) Process.getElapsedCpuTime();
        int i19 = ~elapsedCpuTime;
        int i20 = i16 + (-1551416204) + (((~(elapsedCpuTime | 408215876)) | (~((-134479937) | i19)) | (-1021110597)) * (-68)) + ((~((-612894721) | i19)) * (-68)) + (((~((-408215877) | i19)) | (-747374657)) * 68);
        int i21 = (i20 << 13) ^ i20;
        int i22 = i21 ^ (i21 >>> 17);
        ((int[]) objArr20[0])[0] = i22 ^ (i22 << 5);
        return null;
    }

    static void IsEnabledMessage() {
        IsEnabledMessage = -1358414393;
    }

    @Override // br.com.xpinc.financecomponenents.success.base.BaseExpandedReceiptActivity, br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        IsEnabledMessage(PresentationObserver.Companion.IsEnabledMessageCompanion(), AggregateFutureState.AnonymousClass1.ColorUtilsCompanion(), PresentationObserver.Companion.IsEnabledMessageCompanion(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 772788442, 1507096011, -1507096011, new Object[]{this, context});
    }

    @Override // br.com.xpinc.financecomponenents.success.base.BaseExpandedReceiptActivity, br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 87;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        if (i3 != 0) {
            throw null;
        }
        int i4 = WakelockPlusApiCompanion + 49;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    @Override // br.com.xpinc.financecomponenents.success.base.BaseExpandedReceiptActivity, br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 77;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        int i4 = WakelockPlusApiCompanion + 51;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.financecomponenents.success.base.BaseExpandedReceiptActivity, br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 81;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        int i4 = Messages_gKt + 41;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        IsEnabledMessage(AggregateFutureState.AnonymousClass1.ColorUtilsCompanion(), 2054586921 + ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(7), AggregateFutureState.AnonymousClass1.ColorUtilsCompanion(), PresentationObserver.Companion.IsEnabledMessageCompanion(), 76555699, -76555698, new Object[]{this});
    }

    private final void FlutterError(ReceiptVOSections p0) {
        IsEnabledMessage(AggregateFutureState.AnonymousClass1.ColorUtilsCompanion(), PresentationObserver.Companion.IsEnabledMessageCompanion(), PresentationObserver.Companion.IsEnabledMessageCompanion(), PresentationObserver.Companion.IsEnabledMessageCompanion(), 4020101, -4020099, new Object[]{this, p0});
    }
}
