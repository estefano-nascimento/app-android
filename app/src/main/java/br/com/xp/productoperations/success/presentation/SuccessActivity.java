package br.com.xp.productoperations.success.presentation;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import br.com.rico.mobile.R;
import br.com.xp.base.BaseActivity;
import br.com.xp.components.XPEventStatusView;
import br.com.xp.productoperations.databinding.ActivityAcquisitionSuccessBinding;
import br.com.xp.productoperations.databinding.ItemAcquisitionInfoSuccessBinding;
import br.com.xp.productoperations.success.data.SuccessOrderAnalytics;
import br.com.xp.productoperations.success.domain.SuccessFlowContract;
import br.com.xp.productoperations.success.domain.SuccessNavigation;
import br.com.xp.productoperations.success.domain.model.EventStatus;
import br.com.xp.productoperations.success.domain.model.SuccessViewInfo;
import br.com.xpinc.mobile.commons.cache.ICache;
import br.com.xpinc.mobile.soma.mygoalprojection.SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4;
import com.dynatrace.android.callback.Callback;
import com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper;
import com.google.android.gms.measurement.internal.zzhm;
import com.google.common.base.Ascii;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import o.ArtificialStackFrames;
import o.ICustomTabsService;
import org.bouncycastle.crypto.signers.PSSSigner;
import org.bouncycastle.pqc.math.linearalgebra.Matrix;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 F2\u00020\u00012\u00020\u0002:\u0001FB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\n\u0010\u0004J\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0010\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0012\u0010\u0004J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0006\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u0010\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\u0004R\"\u0010\u001c\u001a\u00020\u001b8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010#\u001a\u00020\"8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u0010*\u001a\u00020)8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\"\u00101\u001a\u0002008\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u0016\u0010:\u001a\u0002078\u0006@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b8\u00109R\u0018\u0010\u0010\u001a\u0004\u0018\u00010;8\u0006@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b:\u0010<R\"\u0010\f\u001a\u00020=8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b\u0010\u0010>\u001a\u0004\b:\u0010?\"\u0004\b\u0010\u0010@R\"\u00108\u001a\u00020=8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b\f\u0010>\u001a\u0004\b8\u0010?\"\u0004\b\f\u0010@R\"\u0010B\u001a\u00020A8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bB\u0010D\"\u0004\bB\u0010E"}, d2 = {"Lbr/com/xp/productoperations/success/presentation/SuccessActivity;", "Lbr/com/xp/base/BaseActivity;", "Lbr/com/xp/productoperations/success/domain/SuccessFlowContract$IView;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "Lbr/com/xp/productoperations/success/domain/model/SuccessViewInfo;", "IsEnabledMessageCompanion", "(Lbr/com/xp/productoperations/success/domain/model/SuccessViewInfo;)V", "", "Lbr/com/xp/productoperations/success/domain/model/EventStatus;", "FlutterError", "(Ljava/util/List;)V", "onDestroy", "Landroid/view/Menu;", "", "onCreateOptionsMenu", "(Landroid/view/Menu;)Z", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "Lbr/com/xp/productoperations/success/domain/SuccessFlowContract$IPresenter;", "presenter", "Lbr/com/xp/productoperations/success/domain/SuccessFlowContract$IPresenter;", "getPresenter", "()Lbr/com/xp/productoperations/success/domain/SuccessFlowContract$IPresenter;", "setPresenter", "(Lbr/com/xp/productoperations/success/domain/SuccessFlowContract$IPresenter;)V", "Lbr/com/xp/productoperations/success/data/SuccessOrderAnalytics;", "analytics", "Lbr/com/xp/productoperations/success/data/SuccessOrderAnalytics;", "getAnalytics", "()Lbr/com/xp/productoperations/success/data/SuccessOrderAnalytics;", "setAnalytics", "(Lbr/com/xp/productoperations/success/data/SuccessOrderAnalytics;)V", "Lbr/com/xp/productoperations/success/domain/SuccessNavigation;", "navigator", "Lbr/com/xp/productoperations/success/domain/SuccessNavigation;", "getNavigator", "()Lbr/com/xp/productoperations/success/domain/SuccessNavigation;", "setNavigator", "(Lbr/com/xp/productoperations/success/domain/SuccessNavigation;)V", "Lbr/com/xpinc/mobile/commons/cache/ICache;", "cache", "Lbr/com/xpinc/mobile/commons/cache/ICache;", "getCache", "()Lbr/com/xpinc/mobile/commons/cache/ICache;", "setCache", "(Lbr/com/xpinc/mobile/commons/cache/ICache;)V", "", "ColorUtils", "I", "ColorUtilsCompanion", "Lbr/com/xp/productoperations/success/presentation/ProductOperationEnum;", "Lbr/com/xp/productoperations/success/presentation/ProductOperationEnum;", "", "Ljava/lang/String;", "()Ljava/lang/String;", "(Ljava/lang/String;)V", "Lbr/com/xp/productoperations/databinding/ActivityAcquisitionSuccessBinding;", "IsEnabledMessage", "Lbr/com/xp/productoperations/databinding/ActivityAcquisitionSuccessBinding;", "()Lbr/com/xp/productoperations/databinding/ActivityAcquisitionSuccessBinding;", "(Lbr/com/xp/productoperations/databinding/ActivityAcquisitionSuccessBinding;)V", "Companion_"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SuccessActivity extends BaseActivity implements SuccessFlowContract.IView {
    private static int ArtificialStackFrames;

    /* JADX INFO: renamed from: Companion_, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static long WakelockPlusApi;
    private static char[] WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public int ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public ProductOperationEnum FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public String IsEnabledMessageCompanion;
    public ActivityAcquisitionSuccessBinding IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public String ColorUtils;

    @Inject
    public SuccessOrderAnalytics analytics;

    @Inject
    public ICache cache;

    @Inject
    public SuccessNavigation navigator;

    @Inject
    public SuccessFlowContract.IPresenter presenter;
    private static final byte[] $$c = {108, PSSSigner.TRAILER_IMPLICIT, 74, -36};
    private static final int $$d = 254;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {44, ByteSourceJsonBootstrapper.UTF8_BOM_1, -39, -107, -42, 46, -41, Ascii.CR, -1, -10, 7, 1, Ascii.ETB, -24, -14, 0, Ascii.DC2, -6, 2, 34, -44, 2, -3, Ascii.SI, -13, 5, -6, 1, -44, 3, -3, -3, Ascii.GS, -31, Ascii.VT, -3, -7, -38, -9, 1, 0, Ascii.SI, -13, 45, -45, 0, 3, -3};
    private static final int $$b = 9;
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 0;
    private static int Messages_gKt = 1;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:11:0x0026). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(byte r5, int r6, short r7) {
        /*
            int r5 = r5 * 3
            int r5 = r5 + 98
            byte[] r0 = br.com.xp.productoperations.success.presentation.SuccessActivity.$$c
            int r6 = r6 * 2
            int r6 = r6 + 4
            int r7 = r7 * 4
            int r1 = r7 + 1
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L16
            r4 = r7
            r3 = r2
            goto L26
        L16:
            r3 = r2
        L17:
            byte r4 = (byte) r5
            r1[r3] = r4
            if (r3 != r7) goto L22
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            return r5
        L22:
            int r3 = r3 + 1
            r4 = r0[r6]
        L26:
            int r4 = -r4
            int r5 = r5 + r4
            int r6 = r6 + 1
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.success.presentation.SuccessActivity.$$e(byte, int, short):java.lang.String");
    }

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~i3;
        int i8 = ~((~i4) | i7 | i2);
        int i9 = ~i2;
        int i10 = (~(i7 | i4)) | (~(i7 | i9)) | (~(i9 | i4));
        int i11 = (~(i9 | i3)) | i4;
        int i12 = i3 + i4 + i5 + ((-946781377) * i) + ((-59450693) * i6);
        int i13 = i12 * i12;
        int i14 = (((-143250568) * i3) - 346488832) + (357422218 * i4) + (i8 * (-1897147255)) + ((-1897147255) * i10) + (1897147255 * i11) + ((-2040397824) * i5) + ((-1205993472) * i) + ((-1651113984) * i6) + ((-884408320) * i13);
        int i15 = ((i3 * 358501064) - 1042343473) + (i4 * 358500518) + (i8 * (-273)) + (i10 * (-273)) + (i11 * 273) + (i5 * 358500791) + (i * (-249165559)) + (i6 * 1905372845) + (i13 * 573505536);
        int i16 = i14 + (i15 * i15 * (-553189376));
        return i16 != 1 ? i16 != 2 ? IsEnabledMessage(objArr) : IsEnabledMessageCompanion(objArr) : ColorUtils(objArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x002a -> B:11:0x002c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(byte r6, short r7, short r8, java.lang.Object[] r9) {
        /*
            int r6 = r6 * 3
            int r6 = 36 - r6
            int r7 = r7 + 10
            int r8 = r8 * 3
            int r8 = 73 - r8
            byte[] r0 = br.com.xp.productoperations.success.presentation.SuccessActivity.$$a
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L15
            r8 = r6
            r4 = r7
            r3 = r2
            goto L2c
        L15:
            r3 = r2
            r5 = r8
            r8 = r6
            r6 = r5
        L19:
            byte r4 = (byte) r6
            r1[r3] = r4
            int r3 = r3 + 1
            int r8 = r8 + 1
            if (r3 != r7) goto L2a
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L2a:
            r4 = r0[r8]
        L2c:
            int r4 = -r4
            int r6 = r6 + r4
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.success.presentation.SuccessActivity.a(byte, short, short, java.lang.Object[]):void");
    }

    /* JADX INFO: renamed from: br.com.xp.productoperations.success.presentation.SuccessActivity$Companion_, reason: from kotlin metadata */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J>\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lbr/com/xp/productoperations/success/presentation/SuccessActivity$Companion;", "", "<init>", "()V", "BUNDLE_SUCCESS_ACQUISITION_VIEW", "", "BUNDLE_SCREEN_ASSET_NAME", "BUNDLE_PRODUCT_ID", "CACHE_DEEPLINK", "BUNDLE_PRODUCT_OPERATION_TYPE", "BUNDLE_SCREEN_FLOW", "newInstance", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "successViewInfo", "Lbr/com/xp/productoperations/success/domain/model/SuccessViewInfo;", "assetName", "screenFlow", "productType", "", "productOperationEnum", "Lbr/com/xp/productoperations/success/presentation/ProductOperationEnum;", "productoperations_ricoRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int FlutterError = 1;
        private static int IsEnabledMessage;

        private Companion() {
        }

        public static /* synthetic */ Intent newInstance$default(Companion companion, Context context, SuccessViewInfo successViewInfo, String str, String str2, int i, ProductOperationEnum productOperationEnum, int i2, Object obj) {
            String str3;
            String str4;
            int i3 = 2 % 2;
            int i4 = FlutterError;
            int i5 = i4 + 57;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            if ((i2 & 4) != 0) {
                int i7 = i4 + 103;
                IsEnabledMessage = i7 % 128;
                int i8 = i7 % 2;
                str3 = "";
            } else {
                str3 = str;
            }
            if ((i2 & 8) != 0) {
                int i9 = i4 + 121;
                IsEnabledMessage = i9 % 128;
                if (i9 % 2 != 0) {
                    int i10 = 3 % 4;
                }
                str4 = "";
            } else {
                str4 = str2;
            }
            Intent intentIsEnabledMessage = IsEnabledMessage(context, successViewInfo, str3, str4, i, (i2 & 32) != 0 ? null : productOperationEnum);
            int i11 = FlutterError + 55;
            IsEnabledMessage = i11 % 128;
            if (i11 % 2 == 0) {
                return intentIsEnabledMessage;
            }
            throw null;
        }

        public static Intent IsEnabledMessage(Context context, SuccessViewInfo successViewInfo, String str, String str2, int i, ProductOperationEnum productOperationEnum) {
            String strIsEnabledMessage;
            int i2 = 2 % 2;
            Intrinsics.checkNotNullParameter(context, "");
            Intrinsics.checkNotNullParameter(successViewInfo, "");
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            Intent intentPutExtra = new Intent(context, (Class<?>) SuccessActivity.class).putExtra("success_acquisition_view", successViewInfo).putExtra("bundle_asset_name", str).putExtra("bundle_screen_flow", str2).putExtra("productId", i);
            if (productOperationEnum != null) {
                int i3 = IsEnabledMessage + 39;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                strIsEnabledMessage = productOperationEnum.IsEnabledMessage();
            } else {
                int i5 = FlutterError + 95;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                strIsEnabledMessage = null;
            }
            Intent intentPutExtra2 = intentPutExtra.putExtra("bundle_product_operation_type", strIsEnabledMessage);
            Intrinsics.checkNotNullExpressionValue(intentPutExtra2, "");
            return intentPutExtra2;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final SuccessFlowContract.IPresenter getPresenter() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 89;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        int i4 = i2 % 2;
        SuccessFlowContract.IPresenter iPresenter = this.presenter;
        if (iPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i5 = i3 + 47;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return iPresenter;
        }
        throw null;
    }

    public final SuccessOrderAnalytics getAnalytics() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 49;
        int i3 = i2 % 128;
        ToggleMessageCompanion = i3;
        int i4 = i2 % 2;
        SuccessOrderAnalytics successOrderAnalytics = this.analytics;
        if (successOrderAnalytics == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i5 = i3 + 49;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        return successOrderAnalytics;
    }

    public final SuccessNavigation getNavigator() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 111;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SuccessNavigation successNavigation = this.navigator;
        if (successNavigation != null) {
            return successNavigation;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        int i4 = Messages_gKt + 5;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    public final ICache getCache() {
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 119;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        ICache iCache = this.cache;
        if (iCache == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i5 = i2 + 87;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 87 / 0;
        }
        return iCache;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        SuccessActivity successActivity = (SuccessActivity) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 9;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            String str = successActivity.IsEnabledMessageCompanion;
            throw null;
        }
        String str2 = successActivity.IsEnabledMessageCompanion;
        if (str2 != null) {
            return str2;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        int i3 = ToggleMessageCompanion + 1;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        return null;
    }

    private String ColorUtils() {
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 49;
        ToggleMessageCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.ColorUtils;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i4 = i2 + 57;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    private ActivityAcquisitionSuccessBinding IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 21;
        Messages_gKt = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        ActivityAcquisitionSuccessBinding activityAcquisitionSuccessBinding = this.IsEnabledMessage;
        if (activityAcquisitionSuccessBinding != null) {
            return activityAcquisitionSuccessBinding;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        int i3 = ToggleMessageCompanion + 21;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        return null;
    }

    private static void b(int i, int i2, char c, Object[] objArr) throws Throwable {
        int i3 = 2 % 2;
        ArtificialStackFrames artificialStackFrames = new ArtificialStackFrames();
        long[] jArr = new long[i];
        artificialStackFrames.IsEnabledMessage = 0;
        int i4 = $11 + 49;
        $10 = i4 % 128;
        int i5 = i4 % 2;
        while (artificialStackFrames.IsEnabledMessage < i) {
            int i6 = $11 + 103;
            $10 = i6 % 128;
            int i7 = i6 % 2;
            int i8 = artificialStackFrames.IsEnabledMessage;
            try {
                Object[] objArr2 = {Integer.valueOf(WakelockPlusApiCompanion[i2 + i8])};
                Object objColorUtils = ICustomTabsService.ColorUtils(749395485);
                if (objColorUtils == null) {
                    byte b = (byte) 1;
                    byte b2 = (byte) (b - 1);
                    objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) (View.getDefaultSize(0, 0) + 46918), 1681 - ImageFormat.getBitsPerPixel(0), 33 - TextUtils.getOffsetBefore("", 0), -686210087, false, $$e(b, b2, b2), new Class[]{Integer.TYPE});
                }
                Object[] objArr3 = {Long.valueOf(((Long) ((Method) objColorUtils).invoke(null, objArr2)).longValue()), Long.valueOf(i8), Long.valueOf(WakelockPlusApi), Integer.valueOf(c)};
                Object objColorUtils2 = ICustomTabsService.ColorUtils(1912295340);
                if (objColorUtils2 == null) {
                    byte b3 = (byte) 0;
                    byte b4 = b3;
                    objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) ((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) - 1), View.getDefaultSize(0, 0) + 2638, TextUtils.getOffsetBefore("", 0) + 42, -1974939032, false, $$e(b3, b4, b4), new Class[]{Long.TYPE, Long.TYPE, Long.TYPE, Integer.TYPE});
                }
                jArr[i8] = ((Long) ((Method) objColorUtils2).invoke(null, objArr3)).longValue();
                Object[] objArr4 = {artificialStackFrames, artificialStackFrames};
                Object objColorUtils3 = ICustomTabsService.ColorUtils(1612511129);
                if (objColorUtils3 == null) {
                    objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) (1 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1))), 5125 - Drawable.resolveOpacity(0, 0), 80 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), -1683002787, false, "d", new Class[]{Object.class, Object.class});
                }
                ((Method) objColorUtils3).invoke(null, objArr4);
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
        char[] cArr = new char[i];
        artificialStackFrames.IsEnabledMessage = 0;
        while (artificialStackFrames.IsEnabledMessage < i) {
            int i9 = $10 + 45;
            $11 = i9 % 128;
            int i10 = i9 % 2;
            cArr[artificialStackFrames.IsEnabledMessage] = (char) jArr[artificialStackFrames.IsEnabledMessage];
            Object[] objArr5 = {artificialStackFrames, artificialStackFrames};
            Object objColorUtils4 = ICustomTabsService.ColorUtils(1612511129);
            if (objColorUtils4 == null) {
                objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) Color.green(0), 5126 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), (-16777137) - Color.rgb(0, 0, 0), -1683002787, false, "d", new Class[]{Object.class, Object.class});
            }
            ((Method) objColorUtils4).invoke(null, objArr5);
        }
        objArr[0] = new String(cArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x07c8 A[PHI: r0
      0x07c8: PHI (r0v88 android.os.Bundle) = (r0v87 android.os.Bundle), (r0v90 android.os.Bundle) binds: [B:59:0x07c6, B:56:0x07bf] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x07f7 A[PHI: r0
      0x07f7: PHI (r0v85 android.os.Bundle) = (r0v84 android.os.Bundle), (r0v86 android.os.Bundle) binds: [B:72:0x07f5, B:69:0x07ee] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // br.com.xp.base.BaseActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onCreate(android.os.Bundle r27) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 2166
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.success.presentation.SuccessActivity.onCreate(android.os.Bundle):void");
    }

    @Override // br.com.xp.base.BaseActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 43;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        getAnalytics().ColorUtilsCompanion(this, this.ColorUtilsCompanion, ColorUtils(), (String) ColorUtilsCompanion((-1421599623) + ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(4), zzhm.ColorUtilsCompanion(), 1301837884, -1301837882, new Object[]{this}, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion()));
        int i4 = Messages_gKt + 83;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void IsEnabledMessageCompanion(SuccessViewInfo p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 31;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage().Messages_gKt.setText(p0.getAssetName());
        Iterator<T> it = p0.getMiddleValues().iterator();
        while (it.hasNext()) {
            int i4 = ToggleMessageCompanion + 115;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
            List list = (List) it.next();
            ItemAcquisitionInfoSuccessBinding itemAcquisitionInfoSuccessBindingColorUtils = ItemAcquisitionInfoSuccessBinding.ColorUtils(LayoutInflater.from(this), IsEnabledMessage().WakelockPlusApi);
            Intrinsics.checkNotNullExpressionValue(itemAcquisitionInfoSuccessBindingColorUtils, "");
            itemAcquisitionInfoSuccessBindingColorUtils.ColorUtils.setText((CharSequence) list.get(0));
            itemAcquisitionInfoSuccessBindingColorUtils.IsEnabledMessageCompanion.setText((CharSequence) list.get(1));
            IsEnabledMessage().WakelockPlusApi.addView(itemAcquisitionInfoSuccessBindingColorUtils.ColorUtilsCompanion());
        }
        IsEnabledMessage().ToggleMessageCompanion.setTitle(p0.getHeaderText());
        IsEnabledMessage().FlutterError.setText(p0.getFooterText());
        FlutterError(p0.getEventStatusList());
        IsEnabledMessage().IsEnabledMessage.setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.productoperations.success.presentation.SuccessActivity$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i6 = 2 % 2;
                int i7 = ColorUtilsCompanion + 111;
                ColorUtils = i7 % 128;
                int i8 = i7 % 2;
                SuccessActivity.$r8$lambda$MymaStqpzaoYQv9zj90id7QB6fE(this.IsEnabledMessageCompanion, view);
                int i9 = ColorUtilsCompanion + 105;
                ColorUtils = i9 % 128;
                if (i9 % 2 == 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
    }

    private static final void ColorUtilsCompanion(SuccessActivity successActivity) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 29;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(successActivity, "");
            ColorUtilsCompanion(zzhm.ColorUtilsCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), 1419734443, -1419734442, new Object[]{successActivity}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.abc_action_bar_up_description).substring(0, 3).codePointAt(1) - 1213526029, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion());
            int i3 = 67 / 0;
        } else {
            Intrinsics.checkNotNullParameter(successActivity, "");
            ColorUtilsCompanion(zzhm.ColorUtilsCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), 1419734443, -1419734442, new Object[]{successActivity}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.abc_action_bar_up_description).substring(0, 3).codePointAt(1) - 1213526029, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion());
        }
        int i4 = ToggleMessageCompanion + 23;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void FlutterError(List<EventStatus> p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 115;
        ToggleMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            for (EventStatus eventStatus : p0) {
                XPEventStatusView xPEventStatusView = new XPEventStatusView(this, null);
                xPEventStatusView.setDottedLine(eventStatus.getDotted());
                xPEventStatusView.setTitle(eventStatus.getTitle());
                xPEventStatusView.setTextBody(eventStatus.getText());
                IsEnabledMessage().IsEnabledMessageCompanion.addView(xPEventStatusView);
            }
            int i3 = Messages_gKt + 9;
            ToggleMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            return;
        }
        p0.iterator();
        obj.hashCode();
        throw null;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 119;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        getPresenter().ColorUtils();
        super.onDestroy();
        int i4 = Messages_gKt + 95;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0051  */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onCreateOptionsMenu(android.view.Menu r6) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.productoperations.success.presentation.SuccessActivity.ToggleMessageCompanion
            int r1 = r1 + 117
            int r2 = r1 % 128
            br.com.xp.productoperations.success.presentation.SuccessActivity.Messages_gKt = r2
            int r1 = r1 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r1)
            android.view.MenuInflater r1 = r5.getMenuInflater()
            int r2 = br.com.xp.productoperations.R.menu.IsEnabledMessageCompanion
            r1.inflate(r2, r6)
            int r1 = br.com.xp.productoperations.R.id.ITrustedWebActivityServiceDefault
            android.view.MenuItem r6 = r6.findItem(r1)
            if (r6 == 0) goto L5e
            br.com.xpinc.mobile.commons.cache.ICache r1 = r5.getCache()
            java.lang.String r2 = "cacheInvestmentsDeeplink"
            java.lang.Object r1 = r1.ColorUtils(r2)
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            if (r1 == 0) goto L51
            int r3 = br.com.xp.productoperations.success.presentation.SuccessActivity.Messages_gKt
            int r3 = r3 + 25
            int r4 = r3 % 128
            br.com.xp.productoperations.success.presentation.SuccessActivity.ToggleMessageCompanion = r4
            int r3 = r3 % r0
            boolean r1 = kotlin.text.StringsKt.isBlank(r1)
            if (r1 != 0) goto L51
            br.com.xpinc.mobile.commons.cache.ICache r1 = r5.getCache()
            java.lang.Object r1 = r1.ColorUtils(r2)
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            if (r1 == 0) goto L51
            int r1 = r1.length()
            if (r1 != 0) goto L5e
        L51:
            r1 = 0
            r6.setVisible(r1)
            int r6 = br.com.xp.productoperations.success.presentation.SuccessActivity.Messages_gKt
            int r6 = r6 + 57
            int r1 = r6 % 128
            br.com.xp.productoperations.success.presentation.SuccessActivity.ToggleMessageCompanion = r1
            int r6 = r6 % r0
        L5e:
            int r6 = br.com.xp.productoperations.success.presentation.SuccessActivity.Messages_gKt
            int r6 = r6 + 63
            int r1 = r6 % 128
            br.com.xp.productoperations.success.presentation.SuccessActivity.ToggleMessageCompanion = r1
            int r6 = r6 % r0
            r6 = 1
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.success.presentation.SuccessActivity.onCreateOptionsMenu(android.view.Menu):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0034 A[Catch: all -> 0x0023, TryCatch #0 {all -> 0x0023, blocks: (B:5:0x0014, B:17:0x0056, B:20:0x0064, B:21:0x00b2, B:13:0x0034, B:15:0x0042, B:11:0x0029), top: B:25:0x000f }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0056 A[Catch: all -> 0x0023, PHI: r1
      0x0056: PHI (r1v11 int) = (r1v4 int), (r1v25 int) binds: [B:12:0x0032, B:6:0x0020] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0023, blocks: (B:5:0x0014, B:17:0x0056, B:20:0x0064, B:21:0x00b2, B:13:0x0034, B:15:0x0042, B:11:0x0029), top: B:25:0x000f }] */
    @Override // br.com.xp.base.BaseActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onOptionsItemSelected(android.view.MenuItem r12) {
        /*
            r11 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.productoperations.success.presentation.SuccessActivity.Messages_gKt
            int r1 = r1 + 37
            int r2 = r1 % 128
            br.com.xp.productoperations.success.presentation.SuccessActivity.ToggleMessageCompanion = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            r3 = 0
            if (r1 == 0) goto L26
            com.dynatrace.android.callback.Callback.onOptionsItemSelected_enter(r12)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r2)     // Catch: java.lang.Throwable -> L23
            int r1 = r12.getItemId()     // Catch: java.lang.Throwable -> L23
            int r2 = br.com.xp.productoperations.R.id.ITrustedWebActivityServiceDefault     // Catch: java.lang.Throwable -> L23
            r4 = 64
            int r4 = r4 / r3
            if (r1 != r2) goto L56
            goto L34
        L23:
            r12 = move-exception
            goto Lba
        L26:
            com.dynatrace.android.callback.Callback.onOptionsItemSelected_enter(r12)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r2)     // Catch: java.lang.Throwable -> L23
            int r1 = r12.getItemId()     // Catch: java.lang.Throwable -> L23
            int r2 = br.com.xp.productoperations.R.id.ITrustedWebActivityServiceDefault     // Catch: java.lang.Throwable -> L23
            if (r1 != r2) goto L56
        L34:
            br.com.xpinc.mobile.commons.cache.ICache r1 = r11.getCache()     // Catch: java.lang.Throwable -> L23
            java.lang.String r2 = "cacheInvestmentsDeeplink"
            java.lang.Object r1 = r1.ColorUtils(r2)     // Catch: java.lang.Throwable -> L23
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> L23
            if (r1 == 0) goto Lb2
            br.com.xp.productoperations.success.domain.SuccessNavigation r2 = r11.getNavigator()     // Catch: java.lang.Throwable -> L23
            r3 = r11
            android.content.Context r3 = (android.content.Context) r3     // Catch: java.lang.Throwable -> L23
            r2.IsEnabledMessageCompanion(r3, r1)     // Catch: java.lang.Throwable -> L23
            int r1 = br.com.xp.productoperations.success.presentation.SuccessActivity.ToggleMessageCompanion
            int r1 = r1 + 11
            int r2 = r1 % 128
            br.com.xp.productoperations.success.presentation.SuccessActivity.Messages_gKt = r2
            int r1 = r1 % r0
            goto Lb2
        L56:
            int r2 = br.com.xp.productoperations.R.id.ITrustedWebActivityCallback     // Catch: java.lang.Throwable -> L23
            if (r1 != r2) goto Lb2
            int r1 = br.com.xp.productoperations.success.presentation.SuccessActivity.ToggleMessageCompanion
            int r1 = r1 + 93
            int r2 = r1 % 128
            br.com.xp.productoperations.success.presentation.SuccessActivity.Messages_gKt = r2
            int r1 = r1 % r0
            r0 = 1
            java.lang.Object[] r8 = new java.lang.Object[r0]     // Catch: java.lang.Throwable -> L23
            r8[r3] = r11     // Catch: java.lang.Throwable -> L23
            int r5 = br.com.xpinc.mobile.soma.mygoalprojection.SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion()     // Catch: java.lang.Throwable -> L23
            java.lang.String r1 = "android.app.ActivityThread"
            java.lang.Class r1 = java.lang.Class.forName(r1)     // Catch: java.lang.Throwable -> L23
            java.lang.String r2 = "currentApplication"
            java.lang.Class[] r4 = new java.lang.Class[r3]     // Catch: java.lang.Throwable -> L23
            java.lang.reflect.Method r1 = r1.getMethod(r2, r4)     // Catch: java.lang.Throwable -> L23
            r2 = 0
            r4 = r2
            java.lang.Object[] r4 = (java.lang.Object[]) r4     // Catch: java.lang.Throwable -> L23
            java.lang.Object r1 = r1.invoke(r2, r2)     // Catch: java.lang.Throwable -> L23
            android.content.Context r1 = (android.content.Context) r1     // Catch: java.lang.Throwable -> L23
            android.content.Context r1 = r1.getApplicationContext()     // Catch: java.lang.Throwable -> L23
            android.content.res.Resources r1 = r1.getResources()     // Catch: java.lang.Throwable -> L23
            r2 = 2131951728(0x7f130070, float:1.9539879E38)
            java.lang.String r1 = r1.getString(r2)     // Catch: java.lang.Throwable -> L23
            r2 = 3
            java.lang.String r1 = r1.substring(r3, r2)     // Catch: java.lang.Throwable -> L23
            int r0 = r1.codePointAt(r0)     // Catch: java.lang.Throwable -> L23
            r1 = -1213526029(0xffffffffb7ab0ff3, float:-2.0392215E-5)
            int r9 = r0 + r1
            int r4 = com.google.android.gms.measurement.internal.zzhm.ColorUtilsCompanion()     // Catch: java.lang.Throwable -> L23
            int r10 = br.com.xpinc.mobile.soma.mygoalprojection.SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion()     // Catch: java.lang.Throwable -> L23
            r6 = 1419734443(0x549f6dab, float:5.477918E12)
            r7 = -1419734442(0xffffffffab609256, float:-7.978387E-13)
            ColorUtilsCompanion(r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L23
        Lb2:
            boolean r12 = super.onOptionsItemSelected(r12)     // Catch: java.lang.Throwable -> L23
            com.dynatrace.android.callback.Callback.onOptionsItemSelected_exit()     // Catch: java.lang.Throwable -> L23
            return r12
        Lba:
            com.dynatrace.android.callback.Callback.onOptionsItemSelected_exit()
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.success.presentation.SuccessActivity.onOptionsItemSelected(android.view.MenuItem):boolean");
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        SuccessActivity successActivity = (SuccessActivity) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 39;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        successActivity.finish();
        int i4 = ToggleMessageCompanion + 87;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return null;
        }
        throw null;
    }

    @Override // br.com.xp.base.BaseActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        int i = 2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char c = (char) (1 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)));
            int iRed = Color.red(0) + 872;
            int iGreen = Color.green(0) + 35;
            byte[] bArr = $$a;
            Object[] objArr2 = new Object[1];
            a(bArr[34], bArr[23], bArr[15], objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(c, iRed, iGreen, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.fallback_menu_item_share_link).substring(7, 8).length() + 21, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.fingerprint_error_user_canceled).substring(11, 12).codePointAt(0) - 32, (char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(9) - 99), objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.nav_app_bar_open_drawer_description).substring(15, 16).length() + 14, 22 - ((Process.getThreadPriority(0) + 20) >> 6), (char) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) - 1), objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char cLastIndexOf = (char) (TextUtils.lastIndexOf("", '0') + 1);
            int jumpTapTimeout = 872 - (ViewConfiguration.getJumpTapTimeout() >> 16);
            int iGreen2 = 35 - Color.green(0);
            byte[] bArr2 = $$a;
            Object[] objArr5 = new Object[1];
            a(bArr2[29], bArr2[15], bArr2[18], objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(cLastIndexOf, jumpTapTimeout, iGreen2, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char cResolveOpacity = (char) Drawable.resolveOpacity(0, 0);
                int i2 = 872 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
                int iKeyCodeFromString = KeyEvent.keyCodeFromString("") + 35;
                byte[] bArr3 = $$a;
                Object[] objArr6 = new Object[1];
                a(bArr3[15], bArr3[18], bArr3[11], objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(cResolveOpacity, i2, iKeyCodeFromString, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i3 = ((int[]) objArr7[2])[0];
            int i4 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int i5 = ~System.identityHashCode(this);
            int i6 = (((~((-665960306) | i5)) | 86059537) * (-241)) + 1944813987 + (((~(i5 | (-579900769))) | 403570690) * 241) + 412642769;
            int i7 = (i6 << 13) ^ i6;
            int i8 = i7 ^ (i7 >>> 17);
            ((int[]) objArr[0])[0] = i8 ^ (i8 << 5);
        } else {
            Object[] objArr8 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 19, Color.argb(0, 0, 0, 0) + 37, (char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 35), objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.abc_menu_sym_shortcut_label).substring(0, 4).length() + 12, (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1)) + 53, (char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 35), objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {1714021833};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (Process.myTid() >> 22), 1187 - MotionEvent.axisFromString(""), 32 - TextUtils.indexOf((CharSequence) "", '0'), 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, 412642769, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char c2 = (char) (1 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)));
                    int keyRepeatTimeout = (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 872;
                    int touchSlop = 35 - (ViewConfiguration.getTouchSlop() >> 8);
                    byte[] bArr4 = $$a;
                    Object[] objArr12 = new Object[1];
                    a(bArr4[15], bArr4[18], bArr4[11], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(c2, keyRepeatTimeout, touchSlop, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (ViewConfiguration.getEdgeSlop() >> 16), 1090 - (Process.myTid() >> 22), 52 - (ViewConfiguration.getLongPressTimeout() >> 16)), Boolean.TYPE});
                }
                Object[] objArr13 = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char c3 = (char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
                    int iLastIndexOf = 871 - TextUtils.lastIndexOf("", '0', 0, 0);
                    int modifierMetaStateMask = ((byte) KeyEvent.getModifierMetaStateMask()) + 36;
                    byte[] bArr5 = $$a;
                    Object[] objArr14 = new Object[1];
                    a(bArr5[15], bArr5[18], bArr5[11], objArr14);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(c3, iLastIndexOf, modifierMetaStateMask, 1224434860, false, (String) objArr14[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr13);
                try {
                    Object[] objArr15 = new Object[1];
                    b(ExpandableListView.getPackedPositionGroup(0L) + 22, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 35, (char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.st_video_backward_forward_info).substring(0, 7).length() - 7), objArr15);
                    Class<?> cls3 = Class.forName((String) objArr15[0]);
                    Object[] objArr16 = new Object[1];
                    b(14 - TextUtils.lastIndexOf("", '0', 0), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 13, (char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 35), objArr16);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr16[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char maxKeyCode = (char) (KeyEvent.getMaxKeyCode() >> 16);
                        int trimmedLength = 872 - TextUtils.getTrimmedLength("");
                        int jumpTapTimeout2 = (ViewConfiguration.getJumpTapTimeout() >> 16) + 35;
                        byte[] bArr6 = $$a;
                        Object[] objArr17 = new Object[1];
                        a(bArr6[29], bArr6[15], bArr6[18], objArr17);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(maxKeyCode, trimmedLength, jumpTapTimeout2, -1719256914, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char keyRepeatTimeout2 = (char) (ViewConfiguration.getKeyRepeatTimeout() >> 16);
                        int windowTouchSlop = (ViewConfiguration.getWindowTouchSlop() >> 8) + 872;
                        int i9 = (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 34;
                        byte[] bArr7 = $$a;
                        Object[] objArr18 = new Object[1];
                        a(bArr7[34], bArr7[23], bArr7[15], objArr18);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(keyRepeatTimeout2, windowTouchSlop, i9, 573025130, false, (String) objArr18[0], null);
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
        int i10 = ((int[]) objArr[3])[0];
        int i11 = ((int[]) objArr[2])[0];
        if (i11 != i10) {
            ArrayList arrayList = new ArrayList();
            String[] strArr2 = (String[]) objArr[1];
            if (strArr2 != null) {
                int i12 = Messages_gKt + 33;
                ToggleMessageCompanion = i12 % 128;
                for (int i13 = i12 % 2 == 0 ? 0 : 1; i13 < strArr2.length; i13++) {
                    arrayList.add(strArr2[i13]);
                }
            }
            throw new RuntimeException(String.valueOf(i11));
        }
        int i14 = Messages_gKt + 79;
        ToggleMessageCompanion = i14 % 128;
        int i15 = i14 % 2;
        Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i16 = ((int[]) objArr[0])[0];
        int i17 = ((int[]) objArr[2])[0];
        int i18 = ((int[]) objArr[3])[0];
        String[] strArr3 = (String[]) objArr[1];
        int i19 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getConfiguration().keyboardHidden;
        int i20 = i16 + 445247396 + (((-991881595) | i19) * 376) + (((~((~i19) | 268394621)) | (-1073736064)) * (-376)) + (((~(i19 | (-268394622))) | 887195911) * 376);
        int i21 = (i20 << 13) ^ i20;
        int i22 = i21 ^ (i21 >>> 17);
        ((int[]) objArr19[0])[0] = i22 ^ (i22 << 5);
        int i23 = ToggleMessageCompanion + 31;
        Messages_gKt = i23 % 128;
        if (i23 % 2 == 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        SuccessActivity successActivity = (SuccessActivity) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 75;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        int i4 = ToggleMessageCompanion + 109;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 35 / 0;
        }
        return null;
    }

    static void IsEnabledMessageCompanion() {
        WakelockPlusApiCompanion = new char[]{13135, 65418, 43742, 21762, 'i', 52405, 65526, 43654, 21777, 'G', 52452, 65491, 43567, 21791, 'V', 52381, 65507, 43527, 21878, 447, 52357, 65495, 13131, 65416, 43739, 21760, 'u', 52409, 65526, 43770, 21787, Matrix.MATRIX_TYPE_RANDOM_UT, 52390, 65524, 43583, 21761, 'G', 13124, 65413, 43724, 21777, '(', 52400, 65523, 43718, 21785, 26, 52377, 65529, 43557, 21784, 'G', 52373, 13127, 65408, 43743, 21790, 'r', 52405, 65510, 43729, 21814, Matrix.MATRIX_TYPE_RANDOM_UT, 52409, 65512, 43541, 21763, 'F', 52381};
        WakelockPlusApi = -6315601630273339420L;
    }

    @Override // br.com.xp.base.BaseActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 109;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        super.onPause();
        if (i3 == 0) {
            throw null;
        }
        int i4 = ToggleMessageCompanion + 121;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.base.BaseActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        ColorUtilsCompanion(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 1217147643, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(9) - 713013885, 256568166, -256568166, new Object[]{this}, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.use_biometric_label).substring(0, 2).codePointAt(1) + 1045524333);
    }

    private void IsEnabledMessageCompanion(String str) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 25;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.ColorUtils = str;
        int i4 = Messages_gKt + 85;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setPresenter(SuccessFlowContract.IPresenter iPresenter) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 23;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(iPresenter, "");
        this.presenter = iPresenter;
        int i4 = ToggleMessageCompanion + 85;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public final void setNavigator(SuccessNavigation successNavigation) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 41;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(successNavigation, "");
        this.navigator = successNavigation;
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = ToggleMessageCompanion + 7;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setCache(ICache iCache) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 45;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(iCache, "");
        this.cache = iCache;
        if (i3 != 0) {
            int i4 = 47 / 0;
        }
        int i5 = Messages_gKt + 107;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 7 / 0;
        }
    }

    private void IsEnabledMessage(ActivityAcquisitionSuccessBinding activityAcquisitionSuccessBinding) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 3;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(activityAcquisitionSuccessBinding, "");
        this.IsEnabledMessage = activityAcquisitionSuccessBinding;
        int i4 = Messages_gKt + 73;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private void FlutterError(String str) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 41;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.IsEnabledMessageCompanion = str;
        int i4 = Messages_gKt + 81;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setAnalytics(SuccessOrderAnalytics successOrderAnalytics) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 99;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(successOrderAnalytics, "");
        this.analytics = successOrderAnalytics;
        int i4 = ToggleMessageCompanion + 33;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    private String ColorUtilsCompanion() {
        return (String) ColorUtilsCompanion((-1421599623) + ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(4), zzhm.ColorUtilsCompanion(), 1301837884, -1301837882, new Object[]{this}, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion());
    }

    private void FlutterError() {
        ColorUtilsCompanion(zzhm.ColorUtilsCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), 1419734443, -1419734442, new Object[]{this}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.abc_action_bar_up_description).substring(0, 3).codePointAt(1) - 1213526029, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion());
    }

    /* JADX WARN: Finally extract failed */
    private static /* synthetic */ void ColorUtils(SuccessActivity successActivity, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 45;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                ColorUtilsCompanion(successActivity);
                Callback.onClick_exit();
                obj.hashCode();
                throw null;
            }
            ColorUtilsCompanion(successActivity);
            Callback.onClick_exit();
            int i4 = ToggleMessageCompanion + 39;
            Messages_gKt = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    static {
        ArtificialStackFrames = 1;
        IsEnabledMessageCompanion();
        INSTANCE = new Companion(null);
        int i = ToggleMessage + 35;
        ArtificialStackFrames = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ void $r8$lambda$MymaStqpzaoYQv9zj90id7QB6fE(SuccessActivity successActivity, View view) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 13;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(successActivity, view);
        int i4 = ToggleMessageCompanion + 87;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }
}
