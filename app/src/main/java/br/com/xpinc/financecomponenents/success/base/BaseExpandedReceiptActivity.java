package br.com.xpinc.financecomponenents.success.base;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.Toast;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import androidx.view.Observer;
import br.com.rico.mobile.R;
import br.com.xpinc.financecomponenents.headerView.HeaderView;
import br.com.xpinc.financecomponenents.success.adapter.ReceiptAdapter;
import br.com.xpinc.financecomponenents.success.base.BaseExpandedReceiptState;
import br.com.xpinc.financecomponenents.success.model.IListViewHelper;
import br.com.xpinc.financecomponenents.success.model.ReceiptVO;
import br.com.xpinc.mobile.commons.base.BaseMvvmActivity;
import br.com.xpinc.riskgenius.simulate.presentation.PortfolioRiskBottomSheetView$$ExternalSyntheticLambda1;
import br.com.xpinc.stock.R;
import com.appsamurai.storyly.exoplayer2.common.util.MimeTypes;
import com.google.android.material.color.MaterialColors;
import com.google.android.material.transition.platform.MaterialContainerTransform;
import com.google.android.material.transition.platform.MaterialContainerTransformSharedElementCallback;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.xpinc.soma.alerts.SomaAlert;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import o.ICustomTabsService;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u0000 -2\u00020\u0001:\u0001-B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u0003J\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u000bH&¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0004¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0003J\u0011\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00168'X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\u0017R\u0014\u0010\u0014\u001a\u00020\u00198'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\u001c8'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u001dR\"\u0010 \u001a\u00020\u001f8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001b\u0010\u001a\u001a\u00020&8EX\u0085\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010'\u001a\u0004\b(\u0010)R\u001b\u0010\f\u001a\u00020*8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010'\u001a\u0004\b+\u0010,"}, d2 = {"Lbr/com/xpinc/financecomponenents/success/base/BaseExpandedReceiptActivity;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmActivity;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "onDestroy", "finish", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVO;", "FlutterError", "(Lbr/com/xpinc/financecomponenents/success/model/ReceiptVO;)V", "Messages_gKt", "WakelockPlusApiCompanionExternalSyntheticLambda0", "Lcom/google/android/material/transition/platform/MaterialContainerTransform;", "ToggleMessageCompanion", "()Lcom/google/android/material/transition/platform/MaterialContainerTransform;", "Landroid/net/Uri;", "IsEnabledMessageCompanion", "(Landroid/net/Uri;)V", "Lbr/com/xpinc/financecomponenents/success/base/BaseExpandedReceiptViewModel;", "()Lbr/com/xpinc/financecomponenents/success/base/BaseExpandedReceiptViewModel;", "ColorUtils", "Landroid/widget/LinearLayout;", "ColorUtilsCompanion", "()Landroid/widget/LinearLayout;", "Landroid/widget/ListView;", "()Landroid/widget/ListView;", "IsEnabledMessage", "Lbr/com/xpinc/financecomponenents/success/model/IListViewHelper;", "listViewHelper", "Lbr/com/xpinc/financecomponenents/success/model/IListViewHelper;", "getListViewHelper", "()Lbr/com/xpinc/financecomponenents/success/model/IListViewHelper;", "setListViewHelper", "(Lbr/com/xpinc/financecomponenents/success/model/IListViewHelper;)V", "Lbr/com/xpinc/financecomponenents/success/adapter/ReceiptAdapter;", "Lkotlin/Lazy;", "WakelockPlusApi", "()Lbr/com/xpinc/financecomponenents/success/adapter/ReceiptAdapter;", "Lio/reactivex/disposables/CompositeDisposable;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "()Lio/reactivex/disposables/CompositeDisposable;", "Companion_"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class BaseExpandedReceiptActivity extends BaseMvvmActivity {
    private static long ColorUtils;

    /* JADX INFO: renamed from: Companion_, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int ToggleMessageCompanion;

    @Inject
    public IListViewHelper listViewHelper;
    private static final byte[] $$j = {Ascii.SO, 70, 56, 4};
    private static final int $$k = 89;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$d = {SignedBytes.MAX_POWER_OF_TWO, -77, 93, -35, 42, -46, 41, -13, 1, 10, -7, -1, -23, Ascii.CAN, Ascii.SO, 0, -18, 6, -2, -34, 44, -2, 3, -15, Ascii.CR, -5, 6, -1, 44, -3, 3, 3, -29, Ascii.US, -11, 3, 7, 38, 9, -1, 0, -15, Ascii.CR, -45, 45, 0, -3, 3};
    private static final int $$e = 205;
    private static int WakelockPlusApiCompanion = 1;
    private static int IsEnabledMessageCompanion = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Lazy ColorUtilsCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.financecomponenents.success.base.BaseExpandedReceiptActivity$$ExternalSyntheticLambda0
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 105;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return BaseExpandedReceiptActivity.IsEnabledMessageCompanion();
            }
            BaseExpandedReceiptActivity.IsEnabledMessageCompanion();
            throw null;
        }
    });
    private final Lazy FlutterError = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.financecomponenents.success.base.BaseExpandedReceiptActivity$$ExternalSyntheticLambda1
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = FlutterError + 91;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                BaseExpandedReceiptActivity.WakelockPlusApiCompanion();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            CompositeDisposable compositeDisposableWakelockPlusApiCompanion = BaseExpandedReceiptActivity.WakelockPlusApiCompanion();
            int i3 = FlutterError + 21;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 83 / 0;
            }
            return compositeDisposableWakelockPlusApiCompanion;
        }
    });

    /* JADX WARN: Removed duplicated region for block: B:10:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0028 -> B:11:0x002c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$l(byte r6, int r7, byte r8) {
        /*
            int r6 = r6 * 4
            int r6 = 4 - r6
            byte[] r0 = br.com.xpinc.financecomponenents.success.base.BaseExpandedReceiptActivity.$$j
            int r8 = r8 * 4
            int r8 = 113 - r8
            int r7 = r7 * 2
            int r1 = 1 - r7
            byte[] r1 = new byte[r1]
            r2 = 0
            int r7 = 0 - r7
            if (r0 != 0) goto L19
            r4 = r8
            r3 = r2
            r8 = r6
            goto L2c
        L19:
            r3 = r2
            r5 = r8
            r8 = r6
            r6 = r5
        L1d:
            byte r4 = (byte) r6
            r1[r3] = r4
            if (r3 != r7) goto L28
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L28:
            int r3 = r3 + 1
            r4 = r0[r8]
        L2c:
            int r4 = -r4
            int r6 = r6 + r4
            int r8 = r8 + 1
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.financecomponenents.success.base.BaseExpandedReceiptActivity.$$l(byte, int, byte):java.lang.String");
    }

    public static /* synthetic */ Object IsEnabledMessage(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i2;
        int i8 = ~i4;
        int i9 = (~(i7 | i8)) | (~(i8 | i6));
        int i10 = ~i6;
        int i11 = i9 | (~(i10 | i2 | i4));
        int i12 = i8 | i2;
        int i13 = (~(i6 | i2)) | (~i12);
        int i14 = i12 | i10;
        int i15 = i2 + i4 + i5 + ((-1468046718) * i3) + (327422179 * i);
        int i16 = i15 * i15;
        int i17 = (677926197 * i2) + 1810235392 + (1154460365 * i4) + (i11 * (-238267084)) + ((-238267084) * i13) + (238267084 * i14) + (916193280 * i5) + (1933049856 * i3) + (743702528 * i) + (286654464 * i16);
        int i18 = (i2 * (-645773371)) + 280972133 + (i4 * (-645772067)) + (i11 * (-652)) + (i13 * (-652)) + (i14 * 652) + (i5 * (-645772719)) + (i3 * 1523302178) + (i * 1475409363) + (i16 * (-1007288320));
        int i19 = i17 + (i18 * i18 * (-492175360));
        return i19 != 1 ? i19 != 2 ? IsEnabledMessageCompanion(objArr) : FlutterError(objArr) : IsEnabledMessage(objArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void c(short r6, int r7, byte r8, java.lang.Object[] r9) {
        /*
            int r7 = 25 - r7
            int r8 = r8 * 3
            int r8 = 73 - r8
            byte[] r0 = br.com.xpinc.financecomponenents.success.base.BaseExpandedReceiptActivity.$$d
            int r6 = r6 * 3
            int r6 = r6 + 4
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L15
            r4 = r8
            r3 = r2
            r8 = r6
            goto L2a
        L15:
            r3 = r2
        L16:
            byte r4 = (byte) r8
            r1[r3] = r4
            int r3 = r3 + 1
            if (r3 != r7) goto L25
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L25:
            r4 = r0[r6]
            r5 = r8
            r8 = r6
            r6 = r5
        L2a:
            int r6 = r6 + r4
            int r8 = r8 + 1
            r5 = r8
            r8 = r6
            r6 = r5
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.financecomponenents.success.base.BaseExpandedReceiptActivity.c(short, int, byte, java.lang.Object[]):void");
    }

    public abstract ListView ColorUtils();

    public abstract LinearLayout ColorUtilsCompanion();

    public abstract BaseExpandedReceiptViewModel FlutterError();

    public abstract void FlutterError(ReceiptVO p0);

    public static final /* synthetic */ void ColorUtils(BaseExpandedReceiptActivity baseExpandedReceiptActivity, Uri uri) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 45;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iCodePointAt = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(13) + 1291195943;
        IsEnabledMessage(new Object[]{baseExpandedReceiptActivity, uri}, PortfolioRiskBottomSheetView$$ExternalSyntheticLambda1.IsEnabledMessageCompanion(), -865274192, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 1801861165, 865274193, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.st_desc_image_quiz_alt_text).substring(0, 10).codePointAt(2) + 999337264, iCodePointAt);
        int i4 = IsEnabledMessageCompanion + 51;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX INFO: renamed from: br.com.xpinc.financecomponenents.success.base.BaseExpandedReceiptActivity$Companion_, reason: from kotlin metadata */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/financecomponenents/success/base/BaseExpandedReceiptActivity$Companion_;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final IListViewHelper getListViewHelper() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 57;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        IListViewHelper iListViewHelper = this.listViewHelper;
        Object obj = null;
        if (iListViewHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i5 = i2 + 95;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return iListViewHelper;
        }
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        int i = 2 % 2;
        ReceiptAdapter receiptAdapter = new ReceiptAdapter();
        int i2 = IsEnabledMessageCompanion + 57;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return receiptAdapter;
    }

    public final ReceiptAdapter WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 93;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ReceiptAdapter receiptAdapter = (ReceiptAdapter) this.ColorUtilsCompanion.getValue();
        int i4 = ColorUtilsCompanion + 81;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return receiptAdapter;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        BaseExpandedReceiptActivity baseExpandedReceiptActivity = (BaseExpandedReceiptActivity) objArr[0];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 29;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return (CompositeDisposable) baseExpandedReceiptActivity.FlutterError.getValue();
        }
        throw null;
    }

    private static final CompositeDisposable WakelockPlusApiCodec() {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        int i2 = ColorUtilsCompanion + 125;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return compositeDisposable;
        }
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle p0) {
        int i = 2 % 2;
        super.onCreate(p0);
        getWindow().requestFeature(13);
        findViewById(android.R.id.content).setTransitionName("shared_element_end_root");
        setEnterSharedElementCallback(new MaterialContainerTransformSharedElementCallback());
        getWindow().setSharedElementEnterTransition(ToggleMessageCompanion());
        int i2 = IsEnabledMessageCompanion + 17;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 73;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onDestroy();
        int iIsEnabledMessageCompanion = PortfolioRiskBottomSheetView$$ExternalSyntheticLambda1.IsEnabledMessageCompanion();
        ((CompositeDisposable) IsEnabledMessage(new Object[]{this}, PortfolioRiskBottomSheetView$$ExternalSyntheticLambda1.IsEnabledMessageCompanion(), 724875274, R.drawable.ColorUtils(), -724875272, PortfolioRiskBottomSheetView$$ExternalSyntheticLambda1.IsEnabledMessageCompanion(), iIsEnabledMessageCompanion)).dispose();
        int i4 = IsEnabledMessageCompanion + 105;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 69 / 0;
        }
    }

    @Override // android.app.Activity
    public void finish() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 47;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.finish();
        overridePendingTransition(br.com.xpinc.financecomponenents.R.anim.FlutterError, br.com.xpinc.financecomponenents.R.anim.ColorUtilsCompanion);
        int i4 = ColorUtilsCompanion + 53;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void Messages_gKt() {
        int i = 2 % 2;
        FlutterError().ToggleMessage().observe(this, new Observer() { // from class: br.com.xpinc.financecomponenents.success.base.BaseExpandedReceiptActivity$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // androidx.view.Observer
            public final void onChanged(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 93;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                BaseExpandedReceiptActivity.ColorUtils(this.IsEnabledMessageCompanion, (BaseExpandedReceiptState) obj);
                if (i4 == 0) {
                    int i5 = 44 / 0;
                }
            }
        });
        int i2 = ColorUtilsCompanion + 55;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void IsEnabledMessageCompanion(BaseExpandedReceiptActivity baseExpandedReceiptActivity, BaseExpandedReceiptState baseExpandedReceiptState) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 43;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(baseExpandedReceiptActivity, "");
        if (!(!(baseExpandedReceiptState instanceof BaseExpandedReceiptState.PopulateView))) {
            baseExpandedReceiptActivity.FlutterError(((BaseExpandedReceiptState.PopulateView) baseExpandedReceiptState).IsEnabledMessageCompanion());
            int i4 = ColorUtilsCompanion + 107;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                throw null;
            }
            return;
        }
        if (baseExpandedReceiptState instanceof BaseExpandedReceiptState.ShareReceipt) {
            baseExpandedReceiptActivity.WakelockPlusApiCompanionExternalSyntheticLambda0();
            return;
        }
        if (!(baseExpandedReceiptState instanceof BaseExpandedReceiptState.ShowShareReceiptError)) {
            throw new NoWhenBranchMatchedException();
        }
        int i5 = ColorUtilsCompanion + 61;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        SomaAlert.Companion companion = SomaAlert.INSTANCE;
        String string = baseExpandedReceiptActivity.getString(br.com.xpinc.financecomponenents.R.string.ICustomTabsCallbackDefault);
        Intrinsics.checkNotNullExpressionValue(string, "");
        SomaAlert.Companion.IsEnabledMessage(baseExpandedReceiptActivity, null, string, SomaAlert.Mode.Type.ColorUtilsCompanion, SomaAlert.Gravity.Type.FlutterError, 4000L, false, 66).show();
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0144  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void d(int r22, char[] r23, java.lang.Object[] r24) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 348
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.financecomponenents.success.base.BaseExpandedReceiptActivity.d(int, char[], java.lang.Object[]):void");
    }

    private static final void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 117;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = IsEnabledMessageCompanion + 23;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 113;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
    }

    private final void WakelockPlusApiCompanionExternalSyntheticLambda0() {
        int i = 2 % 2;
        IListViewHelper listViewHelper = getListViewHelper();
        LinearLayout linearLayoutColorUtilsCompanion = ColorUtilsCompanion();
        Intrinsics.checkNotNull(linearLayoutColorUtilsCompanion, "");
        Single<Uri> singleGenerateImageToShare = listViewHelper.generateImageToShare((HeaderView) linearLayoutColorUtilsCompanion, ColorUtils(), WakelockPlusApi());
        final BaseExpandedReceiptActivity$generatePDFToShare$1 baseExpandedReceiptActivity$generatePDFToShare$1 = new BaseExpandedReceiptActivity$generatePDFToShare$1(this);
        Consumer<? super Uri> consumer = new Consumer() { // from class: br.com.xpinc.financecomponenents.success.base.BaseExpandedReceiptActivity$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 69;
                FlutterError = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 != 0) {
                    BaseExpandedReceiptActivity.IsEnabledMessageCompanion(baseExpandedReceiptActivity$generatePDFToShare$1, obj);
                    obj2.hashCode();
                    throw null;
                }
                BaseExpandedReceiptActivity.IsEnabledMessageCompanion(baseExpandedReceiptActivity$generatePDFToShare$1, obj);
                int i4 = FlutterError + 113;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    return;
                }
                obj2.hashCode();
                throw null;
            }
        };
        final BaseExpandedReceiptActivity$generatePDFToShare$2 baseExpandedReceiptActivity$generatePDFToShare$2 = new BaseExpandedReceiptActivity$generatePDFToShare$2(FlutterError());
        int iIsEnabledMessageCompanion = PortfolioRiskBottomSheetView$$ExternalSyntheticLambda1.IsEnabledMessageCompanion();
        ((CompositeDisposable) IsEnabledMessage(new Object[]{this}, PortfolioRiskBottomSheetView$$ExternalSyntheticLambda1.IsEnabledMessageCompanion(), 724875274, R.drawable.ColorUtils(), -724875272, PortfolioRiskBottomSheetView$$ExternalSyntheticLambda1.IsEnabledMessageCompanion(), iIsEnabledMessageCompanion)).ColorUtilsCompanion(singleGenerateImageToShare.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.financecomponenents.success.base.BaseExpandedReceiptActivity$$ExternalSyntheticLambda4
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 89;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    BaseExpandedReceiptActivity.IsEnabledMessage(baseExpandedReceiptActivity$generatePDFToShare$2, obj);
                    int i4 = 42 / 0;
                } else {
                    BaseExpandedReceiptActivity.IsEnabledMessage(baseExpandedReceiptActivity$generatePDFToShare$2, obj);
                }
                int i5 = IsEnabledMessage + 21;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        }));
        int i2 = IsEnabledMessageCompanion + 83;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 82 / 0;
        }
    }

    private final MaterialContainerTransform ToggleMessageCompanion() {
        int i = 2 % 2;
        MaterialContainerTransform materialContainerTransform = new MaterialContainerTransform();
        materialContainerTransform.setAllContainerColors(MaterialColors.getColor(findViewById(android.R.id.content), br.com.xpinc.financecomponenents.R.attr.IsEnabledMessage));
        materialContainerTransform.addTarget(android.R.id.content);
        materialContainerTransform.setDuration(300L);
        materialContainerTransform.setInterpolator(new FastOutSlowInInterpolator());
        materialContainerTransform.setFadeMode(0);
        materialContainerTransform.setDrawDebugEnabled(false);
        int i2 = ColorUtilsCompanion + 89;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return materialContainerTransform;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        BaseExpandedReceiptActivity baseExpandedReceiptActivity = (BaseExpandedReceiptActivity) objArr[0];
        Uri uri = (Uri) objArr[1];
        int i = 2 % 2;
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("image/*");
        intent.putExtra("android.intent.extra.STREAM", uri);
        baseExpandedReceiptActivity.startActivity(Intent.createChooser(intent, baseExpandedReceiptActivity.getString(br.com.xpinc.financecomponenents.R.string.ICustomTabsCallback)));
        int i2 = IsEnabledMessageCompanion + 29;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 73 / 0;
        }
        return null;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        Object[] objArr;
        int i = 2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char minimumFlingVelocity = (char) (ViewConfiguration.getMinimumFlingVelocity() >> 16);
            int iMyTid = 872 - (Process.myTid() >> 22);
            int jumpTapTimeout = 35 - (ViewConfiguration.getJumpTapTimeout() >> 16);
            byte b = $$d[15];
            byte b2 = b;
            Object[] objArr2 = new Object[1];
            c(b, b2, b2, objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(minimumFlingVelocity, iMyTid, jumpTapTimeout, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        d(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 15013, new char[]{21203, 26731, 10168, 58085, 47105, 30536, 12956, 51613, 34661, 17070, 6586, 55100, 37471, 43402, 25796, 8814, 63919, 46294, 29184, 2376, 50333, 33754}, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        d(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.abc_shareactionprovider_share_with).substring(7, 8).length() + 30222, new char[]{21207, 9425, 48845, 12527, 35581, 7324, 38540, 26761, 58031, 29780, 52808, 16483, 55919, 44060, 9733}, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char scrollBarFadeDuration = (char) (ViewConfiguration.getScrollBarFadeDuration() >> 16);
            int iGreen = 872 - Color.green(0);
            int trimmedLength = 35 - TextUtils.getTrimmedLength("");
            byte b3 = (byte) ($$e & 58);
            byte[] bArr = $$d;
            Object[] objArr5 = new Object[1];
            c(b3, (byte) (-bArr[23]), (byte) (-bArr[18]), objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(scrollBarFadeDuration, iGreen, trimmedLength, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            int i2 = ColorUtilsCompanion + 63;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char maximumDrawingCacheSize = (char) (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
                int iIndexOf = TextUtils.indexOf((CharSequence) "", '0', 0) + 873;
                int iLastIndexOf = 34 - TextUtils.lastIndexOf("", '0', 0);
                Object[] objArr6 = new Object[1];
                c((byte) (-$$d[34]), r0[24], r0[8], objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(maximumDrawingCacheSize, iIndexOf, iLastIndexOf, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i4 = ((int[]) objArr7[2])[0];
            int i5 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int streamVolume = ((AudioManager) ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getSystemService(MimeTypes.BASE_TYPE_AUDIO)).getStreamVolume(3);
            int i6 = ~streamVolume;
            int i7 = 1384216006 + (((~((-1009496930) | i6)) | (~(1019197283 | streamVolume))) * (-831)) + ((~((-873103681) | streamVolume)) * (-1662)) + (((~(streamVolume | 1009496929)) | (~(i6 | (-146093604))) | (~(146093603 | streamVolume))) * 831) + 147253247;
            int i8 = (i7 << 13) ^ i7;
            int i9 = i8 ^ (i8 >>> 17);
            ((int[]) objArr[0])[0] = i9 ^ (i9 << 5);
        } else {
            Object[] objArr8 = new Object[1];
            d(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_date_range_input_invalid_range_input).substring(7, 8).codePointAt(0) + 56327, new char[]{21208, 36596, 60042, 50854, 8704, 7709, 31289, 22477, 46061, 61379, 52071, 10086, 789, 32573, 22773, 46230}, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            d(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.st_desc_imagecta).substring(5, 6).length() + 24592, new char[]{21211, 12999, 37621, 29423, 53890, 45710, 4768, 62140, 21106, 12874, 37483, 29281, 53821, 45568, 4664, 61992}, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {2106140239};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) TextUtils.indexOf("", "", 0, 0), TextUtils.indexOf("", "") + 1188, 33 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, 147253247, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char edgeSlop = (char) (ViewConfiguration.getEdgeSlop() >> 16);
                    int i10 = (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 873;
                    int iRgb = Color.rgb(0, 0, 0) + 16777251;
                    Object[] objArr12 = new Object[1];
                    c((byte) (-$$d[34]), r13[24], r13[8], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(edgeSlop, i10, iRgb, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (ViewConfiguration.getDoubleTapTimeout() >> 16), (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 1089, (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 51), Boolean.TYPE});
                }
                Object[] objArr13 = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char cIndexOf = (char) (TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 1);
                    int packedPositionType = ExpandableListView.getPackedPositionType(0L) + 872;
                    int iIndexOf2 = TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 36;
                    Object[] objArr14 = new Object[1];
                    c((byte) (-$$d[34]), r2[24], r2[8], objArr14);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf, packedPositionType, iIndexOf2, 1224434860, false, (String) objArr14[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr13);
                try {
                    Object[] objArr15 = new Object[1];
                    d(Color.green(0) + 15031, new char[]{21203, 26731, 10168, 58085, 47105, 30536, 12956, 51613, 34661, 17070, 6586, 55100, 37471, 43402, 25796, 8814, 63919, 46294, 29184, 2376, 50333, 33754}, objArr15);
                    Class<?> cls3 = Class.forName((String) objArr15[0]);
                    Object[] objArr16 = new Object[1];
                    d(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 30205, new char[]{21207, 9425, 48845, 12527, 35581, 7324, 38540, 26761, 58031, 29780, 52808, 16483, 55919, 44060, 9733}, objArr16);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr16[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char cMyPid = (char) (Process.myPid() >> 22);
                        int iGreen2 = 872 - Color.green(0);
                        int packedPositionGroup = ExpandableListView.getPackedPositionGroup(0L) + 35;
                        byte b4 = (byte) ($$e & 58);
                        byte[] bArr2 = $$d;
                        Object[] objArr17 = new Object[1];
                        c(b4, (byte) (-bArr2[23]), (byte) (-bArr2[18]), objArr17);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(cMyPid, iGreen2, packedPositionGroup, -1719256914, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char c = (char) (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1));
                        int scrollDefaultDelay = (ViewConfiguration.getScrollDefaultDelay() >> 16) + 872;
                        int scrollDefaultDelay2 = 35 - (ViewConfiguration.getScrollDefaultDelay() >> 16);
                        byte b5 = $$d[15];
                        byte b6 = b5;
                        Object[] objArr18 = new Object[1];
                        c(b5, b6, b6, objArr18);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(c, scrollDefaultDelay, scrollDefaultDelay2, 573025130, false, (String) objArr18[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
                    objArr = objArr13;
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
        int i11 = ((int[]) objArr[3])[0];
        int i12 = ((int[]) objArr[2])[0];
        if (i12 == i11) {
            int i13 = ColorUtilsCompanion + 43;
            IsEnabledMessageCompanion = i13 % 128;
            int i14 = i13 % 2;
            Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i15 = ((int[]) objArr[0])[0];
            int i16 = ((int[]) objArr[2])[0];
            int i17 = ((int[]) objArr[3])[0];
            String[] strArr2 = (String[]) objArr[1];
            int i18 = ~Process.myUid();
            int i19 = i15 + ((((-1019669852) + (((~(i18 | (-939565057))) | (~((-35537267) | i18))) * (-184))) + (((90244105 | (~((-125781372) | i18))) | (~((-1029809162) | i18))) * 184)) - 1544753048);
            int i20 = (i19 << 13) ^ i19;
            int i21 = i20 ^ (i20 >>> 17);
            ((int[]) objArr19[0])[0] = i21 ^ (i21 << 5);
            return;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr3 = (String[]) objArr[1];
        if (strArr3 != null) {
            int i22 = IsEnabledMessageCompanion + 29;
            ColorUtilsCompanion = i22 % 128;
            int i23 = i22 % 2;
            int i24 = 0;
            while (i24 < strArr3.length) {
                arrayList.add(strArr3[i24]);
                i24++;
                int i25 = IsEnabledMessageCompanion + 23;
                ColorUtilsCompanion = i25 % 128;
                int i26 = i25 % 2;
            }
        }
        int[] iArr = new int[i12];
        int i27 = i12 - 1;
        iArr[i27] = 1;
        Toast.makeText((Context) null, iArr[((i12 * i27) % 2) - 1], 1).show();
        Object[] objArr20 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i28 = ((int[]) objArr[0])[0];
        int i29 = ((int[]) objArr[2])[0];
        int i30 = ((int[]) objArr[3])[0];
        String[] strArr4 = (String[]) objArr[1];
        int iMyPid = Process.myPid();
        int i31 = i28 + ((((270534930 | r2) | (~(750833769 | iMyPid))) * (-338)) - 1892883640) + (((~(iMyPid | 1021368699)) | (~((-750833770) | (~iMyPid)))) * 338);
        int i32 = (i31 << 13) ^ i31;
        int i33 = i32 ^ (i32 >>> 17);
        ((int[]) objArr20[0])[0] = i33 ^ (i33 << 5);
    }

    static void ToggleMessage() {
        ColorUtils = -3584716698612382582L;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onPause() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 123;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        int i4 = IsEnabledMessageCompanion + 45;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onResume() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 19;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = ColorUtilsCompanion + 115;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 58 / 0;
        }
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStart() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 83;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        if (i3 == 0) {
            throw null;
        }
    }

    public final void setListViewHelper(IListViewHelper iListViewHelper) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 81;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(iListViewHelper, "");
        this.listViewHelper = iListViewHelper;
        int i4 = ColorUtilsCompanion + 17;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 30 / 0;
        }
    }

    private final void IsEnabledMessageCompanion(Uri p0) {
        int iCodePointAt = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(13) + 1291195943;
        IsEnabledMessage(new Object[]{this, p0}, PortfolioRiskBottomSheetView$$ExternalSyntheticLambda1.IsEnabledMessageCompanion(), -865274192, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 1801861165, 865274193, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.st_desc_image_quiz_alt_text).substring(0, 10).codePointAt(2) + 999337264, iCodePointAt);
    }

    private final CompositeDisposable WakelockPlusApiCompanionExternalSyntheticLambda1() {
        Object[] objArr = {this};
        int iIsEnabledMessageCompanion = PortfolioRiskBottomSheetView$$ExternalSyntheticLambda1.IsEnabledMessageCompanion();
        return (CompositeDisposable) IsEnabledMessage(objArr, PortfolioRiskBottomSheetView$$ExternalSyntheticLambda1.IsEnabledMessageCompanion(), 724875274, R.drawable.ColorUtils(), -724875272, PortfolioRiskBottomSheetView$$ExternalSyntheticLambda1.IsEnabledMessageCompanion(), iIsEnabledMessageCompanion);
    }

    private static final ReceiptAdapter IsEnabledMessage() {
        int iColorUtils = R.drawable.ColorUtils();
        int iColorUtils2 = R.drawable.ColorUtils();
        return (ReceiptAdapter) IsEnabledMessage(new Object[0], R.drawable.ColorUtils(), 498653337, R.drawable.ColorUtils(), -498653337, iColorUtils2, iColorUtils);
    }

    static {
        ToggleMessageCompanion = 0;
        ToggleMessage();
        INSTANCE = new Companion(null);
        int i = WakelockPlusApiCompanion + 23;
        ToggleMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 67;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(function1, obj);
        if (i3 != 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 57;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(function1, obj);
        int i4 = ColorUtilsCompanion + 97;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ CompositeDisposable WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 119;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        CompositeDisposable compositeDisposableWakelockPlusApiCodec = WakelockPlusApiCodec();
        int i4 = ColorUtilsCompanion + 27;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return compositeDisposableWakelockPlusApiCodec;
        }
        throw null;
    }

    public static /* synthetic */ ReceiptAdapter IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 87;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object[] objArr = new Object[0];
        int iColorUtils = R.drawable.ColorUtils();
        int iColorUtils2 = R.drawable.ColorUtils();
        int iColorUtils3 = R.drawable.ColorUtils();
        int iColorUtils4 = R.drawable.ColorUtils();
        if (i3 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        ReceiptAdapter receiptAdapter = (ReceiptAdapter) IsEnabledMessage(objArr, iColorUtils4, 498653337, iColorUtils3, -498653337, iColorUtils2, iColorUtils);
        int i4 = IsEnabledMessageCompanion + 111;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return receiptAdapter;
    }

    public static /* synthetic */ void ColorUtils(BaseExpandedReceiptActivity baseExpandedReceiptActivity, BaseExpandedReceiptState baseExpandedReceiptState) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 73;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(baseExpandedReceiptActivity, baseExpandedReceiptState);
        int i4 = IsEnabledMessageCompanion + 33;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }
}
