package br.com.xpinc.financecomponenents.comingsoon;

import android.content.Context;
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
import androidx.databinding.DataBindingUtil;
import br.com.xp.productoperations.acquisition.domain.AcquisitionFlowInteractor$$ExternalSyntheticLambda37;
import br.com.xpinc.financecomponenents.DebounceClickListener;
import br.com.xpinc.financecomponenents.R;
import br.com.xpinc.financecomponenents.comingsoon.model.ComingSoon;
import br.com.xpinc.financecomponenents.databinding.ActivityComingSoonBinding;
import br.com.xpinc.mobile.commons.base.BaseMvvmActivity;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.ViewModelDelegate;
import com.dynatrace.android.callback.Callback;
import com.google.common.base.Ascii;
import com.google.crypto.tink.util.SecretBytes;
import com.xpinc.soma.buttons.SomaButton;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import o.ICustomTabsService;
import o.WakelockPlusApiCompanionExternalSyntheticLambda0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\u0003R\u001b\u0010\u000f\u001a\u00020\r8CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u000b\u001a\u00020\u00118\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xpinc/financecomponenents/comingsoon/ComingSoonActivity;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmActivity;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "finish", "onBackPressed", "IsEnabledMessageCompanion", "FlutterError", "Lbr/com/xpinc/financecomponenents/comingsoon/ComingSoonViewModel;", "Lbr/com/xpinc/mobile/commons/base/ViewModelDelegate;", "ColorUtilsCompanion", "()Lbr/com/xpinc/financecomponenents/comingsoon/ComingSoonViewModel;", "Lbr/com/xpinc/financecomponenents/databinding/ActivityComingSoonBinding;", "ColorUtils", "Lbr/com/xpinc/financecomponenents/databinding/ActivityComingSoonBinding;", "Companion_"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ComingSoonActivity extends BaseMvvmActivity {
    private static char[] ColorUtilsCompanion;

    /* JADX INFO: renamed from: Companion_, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static char FlutterError;
    static final /* synthetic */ KProperty<Object>[] IsEnabledMessage;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private ActivityComingSoonBinding IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final ViewModelDelegate ColorUtilsCompanion;
    private static final byte[] $$c = {83, -15, 105, -44};
    private static final int $$d = 167;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {Ascii.ESC, 106, -47, 60, -42, 46, -41, Ascii.CR, -1, -10, 7, 1, Ascii.ETB, -24, -14, 0, Ascii.DC2, -6, 2, 34, -44, 2, -3, Ascii.SI, -13, 5, -6, 1, -44, 3, -3, -3, Ascii.GS, -31, Ascii.VT, -3, -7, -38, -9, 1, 0, Ascii.SI, -13, 45, -45, 0, 3, -3};
    private static final int $$b = 37;
    private static int ToggleMessage = 0;
    private static int Messages_gKt = 0;
    private static int ToggleMessageCompanion = 1;

    private static String $$e(byte b, byte b2, byte b3) {
        byte[] bArr = $$c;
        int i = b * 4;
        int i2 = b3 + 119;
        int i3 = b2 + 4;
        byte[] bArr2 = new byte[i + 1];
        int i4 = -1;
        if (bArr == null) {
            i2 = i3 + i;
            i3 = i3;
        }
        while (true) {
            i4++;
            int i5 = i3 + 1;
            bArr2[i4] = (byte) i2;
            if (i4 == i) {
                return new String(bArr2, 0);
            }
            i2 += bArr[i5];
            i3 = i5;
        }
    }

    public static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i6;
        int i8 = (~(i7 | i4)) | (~(i7 | i3));
        int i9 = (~i4) | i6;
        int i10 = ~(i9 | i3);
        int i11 = (~(i4 | (~i3))) | (~i9);
        int i12 = i6 + i3 + i2 + (243328196 * i) + (549715570 * i5);
        int i13 = i12 * i12;
        int i14 = ((-90835549) * i6) + 1264254976 + ((-1099560353) * i3) + (i8 * 1643121246) + (1643121246 * i10) + ((-1643121246) * i11) + (1552285696 * i2) + (781713408 * i) + (665583616 * i5) + (1005256704 * i13);
        int i15 = (i6 * 1467389705) + 421362043 + (i3 * 1467387837) + (i8 * (-934)) + (i10 * (-934)) + (i11 * 934) + (i2 * 1467388771) + (i * (-1383267380)) + (i5 * 1030937622) + (i13 * 484507648);
        int i16 = i14 + (i15 * i15 * 1164771328);
        return i16 != 1 ? i16 != 2 ? ColorUtilsCompanion(objArr) : IsEnabledMessage(objArr) : FlutterError(objArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0024  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0024 -> B:23:0x0029). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(short r7, byte r8, int r9, java.lang.Object[] r10) {
        /*
            int r8 = 25 - r8
            int r7 = r7 * 3
            int r7 = r7 + 4
            int r9 = r9 * 3
            int r9 = 73 - r9
            byte[] r0 = br.com.xpinc.financecomponenents.comingsoon.ComingSoonActivity.$$a
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L14
            r3 = r8
            r4 = r2
            goto L29
        L14:
            r3 = r2
        L15:
            int r4 = r3 + 1
            byte r5 = (byte) r9
            r1[r3] = r5
            if (r4 != r8) goto L24
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            r10[r2] = r7
            return
        L24:
            r3 = r0[r7]
            r6 = r3
            r3 = r9
            r9 = r6
        L29:
            int r9 = -r9
            int r7 = r7 + 1
            int r9 = r9 + r3
            r3 = r4
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.financecomponenents.comingsoon.ComingSoonActivity.a(short, byte, int, java.lang.Object[]):void");
    }

    public ComingSoonActivity() {
        final ComingSoonActivity comingSoonActivity = this;
        this.ColorUtilsCompanion = new ViewModelDelegate(Reflection.getOrCreateKotlinClass(ComingSoonViewModel.class), comingSoonActivity, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.financecomponenents.comingsoon.ComingSoonActivity$special$$inlined$appViewModel$1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            private DaggerViewModelFactory IsEnabledMessage() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 41;
                IsEnabledMessageCompanion = i2 % 128;
                if (i2 % 2 != 0) {
                    comingSoonActivity.getVmFactory();
                    throw null;
                }
                DaggerViewModelFactory vmFactory = comingSoonActivity.getVmFactory();
                int i3 = ColorUtilsCompanion + 109;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                return vmFactory;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 25;
                IsEnabledMessageCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    return IsEnabledMessage();
                }
                IsEnabledMessage();
                throw null;
            }
        });
    }

    /* JADX INFO: renamed from: br.com.xpinc.financecomponenents.comingsoon.ComingSoonActivity$Companion_, reason: from kotlin metadata */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0002\u0010\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lbr/com/xpinc/financecomponenents/comingsoon/ComingSoonActivity$Companion;", "", "<init>", "()V", "BUNDLE_COMING_SOON", "", "BUNDLE_PRODUCT_ANALYTICS_TAG", "newInstance", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "comingSoon", "Lbr/com/xpinc/financecomponenents/comingsoon/model/ComingSoon;", "analyticsTag", "", "(Landroid/content/Context;Lbr/com/xpinc/financecomponenents/comingsoon/model/ComingSoon;Ljava/lang/Integer;)Landroid/content/Intent;", "financecomponents_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int FlutterError = 1;

        private Companion() {
        }

        public static /* synthetic */ Intent ColorUtils(Context context, ComingSoon comingSoon, Integer num, int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 119;
            int i4 = i3 % 128;
            ColorUtils = i4;
            int i5 = i3 % 2;
            if ((i & 2) != 0) {
                comingSoon = null;
            }
            if ((i & 4) != 0) {
                int i6 = i4 + 43;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
                num = null;
            }
            Intent intentColorUtilsCompanion = ColorUtilsCompanion(context, comingSoon, num);
            int i8 = ColorUtils + 69;
            FlutterError = i8 % 128;
            if (i8 % 2 != 0) {
                return intentColorUtilsCompanion;
            }
            throw null;
        }

        private static Intent ColorUtilsCompanion(Context context, ComingSoon comingSoon, Integer num) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(context, "");
            Intent intentPutExtra = new Intent(context, (Class<?>) ComingSoonActivity.class).putExtra("coming_soon", comingSoon).putExtra("analytics_tag", num);
            Intrinsics.checkNotNullExpressionValue(intentPutExtra, "");
            int i2 = ColorUtils + 65;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 48 / 0;
            }
            return intentPutExtra;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        WakelockPlusApiCompanion = 1;
        IsEnabledMessage();
        IsEnabledMessage = new KProperty[]{Reflection.property1(new PropertyReference1Impl(ComingSoonActivity.class, "vm", "getVm()Lbr/com/xpinc/financecomponenents/comingsoon/ComingSoonViewModel;", 0))};
        INSTANCE = new Companion(null);
        int i = ToggleMessage + 89;
        WakelockPlusApiCompanion = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    private final ComingSoonViewModel ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 71;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ComingSoonViewModel comingSoonViewModel = (ComingSoonViewModel) this.ColorUtilsCompanion.FlutterError(this, IsEnabledMessage[0]);
        int i4 = Messages_gKt + 47;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 11 / 0;
        }
        return comingSoonViewModel;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        ComingSoonActivity comingSoonActivity = (ComingSoonActivity) objArr[0];
        Bundle bundle = (Bundle) objArr[1];
        int i = 2 % 2;
        int i2 = Messages_gKt + 67;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate(bundle);
        ActivityComingSoonBinding activityComingSoonBinding = (ActivityComingSoonBinding) DataBindingUtil.setContentView(comingSoonActivity, R.layout.IsEnabledMessageCompanion);
        activityComingSoonBinding.ColorUtils(comingSoonActivity.ColorUtilsCompanion());
        activityComingSoonBinding.setLifecycleOwner(comingSoonActivity);
        comingSoonActivity.IsEnabledMessageCompanion = activityComingSoonBinding;
        IsEnabledMessageCompanion(new Object[]{comingSoonActivity}, SecretBytes.ColorUtils(), AcquisitionFlowInteractor$$ExternalSyntheticLambda37.FlutterError(), 1021185925, SecretBytes.ColorUtils(), AcquisitionFlowInteractor$$ExternalSyntheticLambda37.FlutterError(), -1021185923);
        comingSoonActivity.IsEnabledMessageCompanion();
        int i4 = Messages_gKt + 29;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        ComingSoonActivity comingSoonActivity = (ComingSoonActivity) objArr[0];
        int i = 2 % 2;
        int i2 = Messages_gKt + 95;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.finish();
        comingSoonActivity.overridePendingTransition(R.anim.FlutterError, R.anim.ColorUtilsCompanion);
        int i4 = ToggleMessageCompanion + 15;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 58 / 0;
        }
        return null;
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 3;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        super.onBackPressed();
        finish();
        int i4 = Messages_gKt + 7;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 29;
        Messages_gKt = i2 % 128;
        ActivityComingSoonBinding activityComingSoonBinding = null;
        if (i2 % 2 != 0) {
            DebounceClickListener.Companion companion = DebounceClickListener.INSTANCE;
            throw null;
        }
        DebounceClickListener.Companion companion2 = DebounceClickListener.INSTANCE;
        ActivityComingSoonBinding activityComingSoonBinding2 = this.IsEnabledMessageCompanion;
        if (activityComingSoonBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i3 = ToggleMessageCompanion + 43;
            Messages_gKt = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 4 / 2;
            }
        } else {
            activityComingSoonBinding = activityComingSoonBinding2;
        }
        SomaButton somaButton = activityComingSoonBinding.ColorUtils;
        Intrinsics.checkNotNullExpressionValue(somaButton, "");
        DebounceClickListener.Companion.IsEnabledMessage(somaButton, new Function0() { // from class: br.com.xpinc.financecomponenents.comingsoon.ComingSoonActivity$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = 2 % 2;
                int i6 = ColorUtilsCompanion + 71;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
                ComingSoonActivity comingSoonActivity = this.IsEnabledMessageCompanion;
                if (i7 == 0) {
                    return ComingSoonActivity.IsEnabledMessage(comingSoonActivity);
                }
                ComingSoonActivity.IsEnabledMessage(comingSoonActivity);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
    }

    private static final Unit ColorUtils(ComingSoonActivity comingSoonActivity) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 53;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(comingSoonActivity, "");
        comingSoonActivity.ColorUtilsCompanion().ColorUtilsCompanion();
        comingSoonActivity.finish();
        Unit unit = Unit.INSTANCE;
        int i4 = ToggleMessageCompanion + 99;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final void FlutterError(ComingSoonActivity comingSoonActivity) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 25;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(comingSoonActivity, "");
        comingSoonActivity.onBackPressed();
        int i4 = ToggleMessageCompanion + 3;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object IsEnabledMessage(java.lang.Object[] r8) {
        /*
            r0 = 0
            r8 = r8[r0]
            br.com.xpinc.financecomponenents.comingsoon.ComingSoonActivity r8 = (br.com.xpinc.financecomponenents.comingsoon.ComingSoonActivity) r8
            r1 = 2
            int r2 = r1 % r1
            int r2 = br.com.xpinc.financecomponenents.comingsoon.ComingSoonActivity.Messages_gKt
            int r3 = r2 + 17
            int r4 = r3 % 128
            br.com.xpinc.financecomponenents.comingsoon.ComingSoonActivity.ToggleMessageCompanion = r4
            int r3 = r3 % r1
            java.lang.String r4 = ""
            r5 = 0
            if (r3 != 0) goto L1e
            br.com.xpinc.financecomponenents.databinding.ActivityComingSoonBinding r3 = r8.IsEnabledMessageCompanion
            r6 = 77
            int r6 = r6 / r0
            if (r3 != 0) goto L34
            goto L22
        L1e:
            br.com.xpinc.financecomponenents.databinding.ActivityComingSoonBinding r3 = r8.IsEnabledMessageCompanion
            if (r3 != 0) goto L34
        L22:
            int r2 = r2 + 17
            int r3 = r2 % 128
            br.com.xpinc.financecomponenents.comingsoon.ComingSoonActivity.ToggleMessageCompanion = r3
            int r2 = r2 % r1
            if (r2 == 0) goto L30
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
            r3 = r5
            goto L34
        L30:
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
            throw r5
        L34:
            com.xpinc.soma.toolbar.SomaToolbar r2 = r3.Messages_gKt
            androidx.appcompat.widget.Toolbar r2 = (androidx.appcompat.widget.Toolbar) r2
            r8.setSupportActionBar(r2)
            androidx.appcompat.app.ActionBar r2 = r8.getSupportActionBar()
            r3 = 1
            if (r2 == 0) goto L54
            int r6 = br.com.xpinc.financecomponenents.comingsoon.ComingSoonActivity.Messages_gKt
            int r6 = r6 + 37
            int r7 = r6 % 128
            br.com.xpinc.financecomponenents.comingsoon.ComingSoonActivity.ToggleMessageCompanion = r7
            int r6 = r6 % r1
            if (r6 != 0) goto L51
            r2.FlutterError(r3)
            goto L54
        L51:
            r2.FlutterError(r0)
        L54:
            br.com.xpinc.financecomponenents.databinding.ActivityComingSoonBinding r0 = r8.IsEnabledMessageCompanion
            if (r0 != 0) goto L5c
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
            r0 = r5
        L5c:
            com.xpinc.soma.toolbar.SomaToolbar r0 = r0.Messages_gKt
            br.com.xpinc.financecomponenents.comingsoon.ComingSoonActivity$$ExternalSyntheticLambda1 r1 = new br.com.xpinc.financecomponenents.comingsoon.ComingSoonActivity$$ExternalSyntheticLambda1
            r1.<init>()
            r0.setNavigationOnClickListener(r1)
            br.com.xpinc.financecomponenents.databinding.ActivityComingSoonBinding r0 = r8.IsEnabledMessageCompanion
            if (r0 != 0) goto L6e
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
            r0 = r5
        L6e:
            com.xpinc.soma.toolbar.SomaToolbar r0 = r0.Messages_gKt
            r1 = r8
            androidx.appcompat.app.AppCompatActivity r1 = (androidx.appcompat.app.AppCompatActivity) r1
            android.content.Context r8 = (android.content.Context) r8
            int r2 = br.com.xpinc.financecomponenents.R.drawable.WakelockPlusApiCompanionExternalSyntheticLambda1
            android.graphics.drawable.Drawable r8 = androidx.core.content.ContextCompat.getDrawable(r8, r2)
            r0.setBackEnabled(r1, r3, r8)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.financecomponenents.comingsoon.ComingSoonActivity.IsEnabledMessage(java.lang.Object[]):java.lang.Object");
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        int i;
        char c;
        int i2 = 2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char trimmedLength = (char) TextUtils.getTrimmedLength("");
            int i3 = 873 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1));
            int iIndexOf = 35 - TextUtils.indexOf("", "", 0, 0);
            byte b = $$a[15];
            byte b2 = b;
            Object[] objArr2 = new Object[1];
            a(b, b2, b2, objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(trimmedLength, i3, iIndexOf, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b((byte) (35 - (ViewConfiguration.getDoubleTapTimeout() >> 16)), new char[]{5, 11, 17, 6, 1, '\f', 19, 21, 7, 22, 20, 22, 7, 18, '\n', 24, '\b', 15, 2, 3, 14, '\b'}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.abc_searchview_description_submit).substring(6, 7).length() + 21, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b((byte) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_date_input_headline).substring(2, 3).codePointAt(0) - 49), new char[]{21, 0, 5, 1, 15, 22, 18, 1, 21, 5, 4, 11, '\n', 6, 13890}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 20, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char c2 = (char) (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1));
            int maxKeyCode = (KeyEvent.getMaxKeyCode() >> 16) + 872;
            int i4 = 36 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1));
            Object[] objArr5 = new Object[1];
            a((byte) ($$a[10] + 1), r17[23], r17[18], objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(c2, maxKeyCode, i4, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            int i5 = ToggleMessageCompanion + 77;
            Messages_gKt = i5 % 128;
            int i6 = i5 % 2;
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char cArgb = (char) Color.argb(0, 0, 0, 0);
                int iIndexOf2 = 872 - TextUtils.indexOf("", "");
                int packedPositionChild = ExpandableListView.getPackedPositionChild(0L) + 36;
                byte[] bArr = $$a;
                byte b3 = bArr[34];
                byte b4 = bArr[7];
                byte b5 = bArr[11];
                Object[] objArr6 = new Object[1];
                a(b3, b4, b5, objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(cArgb, iIndexOf2, packedPositionChild, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i7 = ((int[]) objArr7[2])[0];
            int i8 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int i9 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getConfiguration().keyboard;
            int i10 = ~i9;
            int i11 = (-559052588) + (((~((-1071303870) | i10)) | 84020357 | (~((-84286664) | i10)) | (~(1071570175 | i9))) * (-84));
            int i12 = (~(i9 | (-84286664))) | 1071303869;
            int i13 = ~(i10 | 84286663);
            int i14 = ((i11 + ((i12 | i13) * (-84))) + (((-1071570176) | i13) * 84)) - 49864671;
            int i15 = (i14 << 13) ^ i14;
            int i16 = i15 ^ (i15 >>> 17);
            ((int[]) objArr[0])[0] = i16 ^ (i16 << 5);
            int i17 = Messages_gKt + 71;
            ToggleMessageCompanion = i17 % 128;
            int i18 = i17 % 2;
            c = 3;
            i = 2;
        } else {
            Object[] objArr8 = new Object[1];
            b((byte) (91 - (ViewConfiguration.getLongPressTimeout() >> 16)), new char[]{21, 7, 16, '\t', 21, 4, 5, 11, 14, 22, 23, 6, 19, '\f', 0, '\n'}, 16 - Color.alpha(0), objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b((byte) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 95), new char[]{16, 21, 0, 15, '\n', '\f', '\r', '\t', 1, '\t', 18, 16, 17, 3, 15, 21}, 16 - View.MeasureSpec.getSize(0), objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {664137560};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (1 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1))), TextUtils.getCapsMode("", 0, 0) + 1188, 33 - (ViewConfiguration.getJumpTapTimeout() >> 16), 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, -49864671, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char scrollBarFadeDuration = (char) (ViewConfiguration.getScrollBarFadeDuration() >> 16);
                    int modifierMetaStateMask = 871 - ((byte) KeyEvent.getModifierMetaStateMask());
                    int edgeSlop = 35 - (ViewConfiguration.getEdgeSlop() >> 16);
                    byte[] bArr2 = $$a;
                    Object[] objArr12 = new Object[1];
                    a(bArr2[34], bArr2[7], bArr2[11], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(scrollBarFadeDuration, modifierMetaStateMask, edgeSlop, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (ViewConfiguration.getTapTimeout() >> 16), 1089 - TextUtils.indexOf((CharSequence) "", '0'), (Process.myTid() >> 22) + 52), Boolean.TYPE});
                }
                objArr = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char cIndexOf = (char) TextUtils.indexOf("", "", 0, 0);
                    int iCombineMeasuredStates = 872 - View.combineMeasuredStates(0, 0);
                    int offsetBefore = TextUtils.getOffsetBefore("", 0) + 35;
                    byte[] bArr3 = $$a;
                    Object[] objArr13 = new Object[1];
                    a(bArr3[34], bArr3[7], bArr3[11], objArr13);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf, iCombineMeasuredStates, offsetBefore, 1224434860, false, (String) objArr13[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr);
                try {
                    Object[] objArr14 = new Object[1];
                    b((byte) ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion, new char[]{5, 11, 17, 6, 1, '\f', 19, 21, 7, 22, 20, 22, 7, 18, '\n', 24, '\b', 15, 2, 3, 14, '\b'}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.abc_shareactionprovider_share_with).substring(7, 8).length() + 21, objArr14);
                    Class<?> cls3 = Class.forName((String) objArr14[0]);
                    Object[] objArr15 = new Object[1];
                    b((byte) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 32), new char[]{21, 0, 5, 1, 15, 22, 18, 1, 21, 5, 4, 11, '\n', 6, 13890}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.zxing_msg_camera_framework_bug).substring(18, 19).codePointAt(0) - 17, objArr15);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr15[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char trimmedLength2 = (char) TextUtils.getTrimmedLength("");
                        int maxKeyCode2 = 872 - (KeyEvent.getMaxKeyCode() >> 16);
                        int trimmedLength3 = 35 - TextUtils.getTrimmedLength("");
                        Object[] objArr16 = new Object[1];
                        a((byte) ($$a[10] + 1), r3[23], r3[18], objArr16);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(trimmedLength2, maxKeyCode2, trimmedLength3, -1719256914, false, (String) objArr16[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char cMyTid = (char) (Process.myTid() >> 22);
                        int iArgb = Color.argb(0, 0, 0, 0) + 872;
                        int threadPriority = ((Process.getThreadPriority(0) + 20) >> 6) + 35;
                        byte b6 = $$a[15];
                        byte b7 = b6;
                        Object[] objArr17 = new Object[1];
                        a(b6, b7, b7, objArr17);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(cMyTid, iArgb, threadPriority, 573025130, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
                    int i19 = ToggleMessageCompanion + 87;
                    Messages_gKt = i19 % 128;
                    i = 2;
                    int i20 = i19 % 2;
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
        int i21 = ((int[]) objArr[c])[0];
        int i22 = ((int[]) objArr[i])[0];
        if (i22 != i21) {
            ArrayList arrayList = new ArrayList();
            String[] strArr2 = (String[]) objArr[1];
            if (strArr2 != null) {
                for (String str : strArr2) {
                    arrayList.add(str);
                }
            }
            throw new RuntimeException(String.valueOf(i22));
        }
        int i23 = Messages_gKt + 117;
        ToggleMessageCompanion = i23 % 128;
        int i24 = i23 % i;
        Object[] objArr18 = new Object[4];
        objArr18[0] = new int[1];
        objArr18[i] = new int[]{i};
        objArr18[3] = new int[]{i};
        int i25 = ((int[]) objArr[0])[0];
        int i26 = ((int[]) objArr[i])[0];
        int i27 = ((int[]) objArr[3])[0];
        objArr18[1] = (String[]) objArr[1];
        int i28 = (int) Runtime.getRuntime().totalMemory();
        int i29 = i25 + 1893990344 + ((~((-47185925) | i28)) * 623) + (((~i28) | 537845760) * (-623)) + (((~(i28 | 823125184)) | (~((-332465349) | i28)) | 47185924) * 623);
        int i30 = (i29 << 13) ^ i29;
        int i31 = i30 ^ (i30 >>> 17);
        ((int[]) objArr18[0])[0] = i31 ^ (i31 << 5);
    }

    private static void b(byte b, char[] cArr, int i, Object[] objArr) throws Throwable {
        int i2;
        Object obj;
        int i3 = 2;
        int i4 = 2 % 2;
        WakelockPlusApiCompanionExternalSyntheticLambda0 wakelockPlusApiCompanionExternalSyntheticLambda0 = new WakelockPlusApiCompanionExternalSyntheticLambda0();
        char[] cArr2 = ColorUtilsCompanion;
        int i5 = 115803413;
        float f = 0.0f;
        Object obj2 = null;
        if (cArr2 != null) {
            int length = cArr2.length;
            char[] cArr3 = new char[length];
            int i6 = 0;
            while (i6 < length) {
                int i7 = $11 + 83;
                $10 = i7 % 128;
                int i8 = i7 % i3;
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr2[i6])};
                    Object objColorUtils = ICustomTabsService.ColorUtils(i5);
                    if (objColorUtils == null) {
                        char packedPositionChild = (char) (64822 - ExpandableListView.getPackedPositionChild(0L));
                        int gidForName = 1220 - Process.getGidForName("");
                        int i9 = 26 - (AudioTrack.getMinVolume() > f ? 1 : (AudioTrack.getMinVolume() == f ? 0 : -1));
                        byte b2 = (byte) 0;
                        byte b3 = (byte) (b2 - 1);
                        objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(packedPositionChild, gidForName, i9, -44787503, false, $$e(b2, b3, (byte) (b3 + 1)), new Class[]{Integer.TYPE});
                    }
                    cArr3[i6] = ((Character) ((Method) objColorUtils).invoke(null, objArr2)).charValue();
                    i6++;
                    int i10 = $11 + 25;
                    $10 = i10 % 128;
                    int i11 = i10 % 2;
                    i3 = 2;
                    i5 = 115803413;
                    f = 0.0f;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }
            cArr2 = cArr3;
        }
        Object[] objArr3 = {Integer.valueOf(FlutterError)};
        Object objColorUtils2 = ICustomTabsService.ColorUtils(115803413);
        if (objColorUtils2 == null) {
            byte b4 = (byte) 0;
            byte b5 = (byte) (b4 - 1);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) (64823 - Drawable.resolveOpacity(0, 0)), 1221 - (ViewConfiguration.getFadingEdgeLength() >> 16), 26 - TextUtils.indexOf("", "", 0, 0), -44787503, false, $$e(b4, b5, (byte) (b5 + 1)), new Class[]{Integer.TYPE});
        }
        char cCharValue = ((Character) ((Method) objColorUtils2).invoke(null, objArr3)).charValue();
        char[] cArr4 = new char[i];
        if (i % 2 != 0) {
            i2 = i - 1;
            cArr4[i2] = (char) (cArr[i2] - b);
        } else {
            i2 = i;
        }
        if (i2 > 1) {
            int i12 = $10 + 57;
            $11 = i12 % 128;
            int i13 = i12 % 2;
            wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion = 0;
            while (wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion < i2) {
                wakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError = cArr[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion];
                wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessage = cArr[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion + 1];
                if (wakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError == wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessage) {
                    cArr4[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion] = (char) (wakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError - b);
                    cArr4[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion + 1] = (char) (wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessage - b);
                    obj = obj2;
                } else {
                    Object[] objArr4 = {wakelockPlusApiCompanionExternalSyntheticLambda0, wakelockPlusApiCompanionExternalSyntheticLambda0, Integer.valueOf(cCharValue), wakelockPlusApiCompanionExternalSyntheticLambda0, wakelockPlusApiCompanionExternalSyntheticLambda0, Integer.valueOf(cCharValue), wakelockPlusApiCompanionExternalSyntheticLambda0, wakelockPlusApiCompanionExternalSyntheticLambda0, Integer.valueOf(cCharValue), wakelockPlusApiCompanionExternalSyntheticLambda0, wakelockPlusApiCompanionExternalSyntheticLambda0, Integer.valueOf(cCharValue), wakelockPlusApiCompanionExternalSyntheticLambda0};
                    Object objColorUtils3 = ICustomTabsService.ColorUtils(870301042);
                    if (objColorUtils3 == null) {
                        objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) ((Process.getThreadPriority(0) + 20) >> 6), 132 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), TextUtils.indexOf("", "") + 24, -932437834, false, "v", new Class[]{Object.class, Object.class, Integer.TYPE, Object.class, Object.class, Integer.TYPE, Object.class, Object.class, Integer.TYPE, Object.class, Object.class, Integer.TYPE, Object.class});
                    }
                    if (((Integer) ((Method) objColorUtils3).invoke(null, objArr4)).intValue() == wakelockPlusApiCompanionExternalSyntheticLambda0.WakelockPlusApiCompanion) {
                        int i14 = $11 + 17;
                        $10 = i14 % 128;
                        int i15 = i14 % 2;
                        Object[] objArr5 = {wakelockPlusApiCompanionExternalSyntheticLambda0, wakelockPlusApiCompanionExternalSyntheticLambda0, Integer.valueOf(cCharValue), Integer.valueOf(cCharValue), wakelockPlusApiCompanionExternalSyntheticLambda0, wakelockPlusApiCompanionExternalSyntheticLambda0, Integer.valueOf(cCharValue), Integer.valueOf(cCharValue), wakelockPlusApiCompanionExternalSyntheticLambda0, Integer.valueOf(cCharValue), wakelockPlusApiCompanionExternalSyntheticLambda0};
                        Object objColorUtils4 = ICustomTabsService.ColorUtils(-884257853);
                        if (objColorUtils4 == null) {
                            byte b6 = (byte) 0;
                            byte b7 = (byte) (b6 - 1);
                            objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (19930 - TextUtils.lastIndexOf("", '0')), 400 - (Process.myTid() >> 22), (ViewConfiguration.getScrollDefaultDelay() >> 16) + 30, 821614087, false, $$e(b6, b7, (byte) (-b7)), new Class[]{Object.class, Object.class, Integer.TYPE, Integer.TYPE, Object.class, Object.class, Integer.TYPE, Integer.TYPE, Object.class, Integer.TYPE, Object.class});
                        }
                        obj = null;
                        int iIntValue = ((Integer) ((Method) objColorUtils4).invoke(null, objArr5)).intValue();
                        int i16 = (wakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils * cCharValue) + wakelockPlusApiCompanionExternalSyntheticLambda0.WakelockPlusApiCompanion;
                        cArr4[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion] = cArr2[iIntValue];
                        cArr4[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion + 1] = cArr2[i16];
                    } else {
                        obj = null;
                        if (wakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtilsCompanion == wakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils) {
                            wakelockPlusApiCompanionExternalSyntheticLambda0.ToggleMessageCompanion = ((wakelockPlusApiCompanionExternalSyntheticLambda0.ToggleMessageCompanion + cCharValue) - 1) % cCharValue;
                            wakelockPlusApiCompanionExternalSyntheticLambda0.WakelockPlusApiCompanion = ((wakelockPlusApiCompanionExternalSyntheticLambda0.WakelockPlusApiCompanion + cCharValue) - 1) % cCharValue;
                            int i17 = (wakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtilsCompanion * cCharValue) + wakelockPlusApiCompanionExternalSyntheticLambda0.ToggleMessageCompanion;
                            int i18 = (wakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils * cCharValue) + wakelockPlusApiCompanionExternalSyntheticLambda0.WakelockPlusApiCompanion;
                            cArr4[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion] = cArr2[i17];
                            cArr4[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion + 1] = cArr2[i18];
                        } else {
                            int i19 = (wakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtilsCompanion * cCharValue) + wakelockPlusApiCompanionExternalSyntheticLambda0.WakelockPlusApiCompanion;
                            int i20 = (wakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils * cCharValue) + wakelockPlusApiCompanionExternalSyntheticLambda0.ToggleMessageCompanion;
                            cArr4[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion] = cArr2[i19];
                            cArr4[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion + 1] = cArr2[i20];
                        }
                    }
                }
                wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion += 2;
                obj2 = obj;
            }
        }
        for (int i21 = 0; i21 < i; i21++) {
            cArr4[i21] = (char) (cArr4[i21] ^ 13722);
        }
        String str = new String(cArr4);
        int i22 = $11 + 95;
        $10 = i22 % 128;
        int i23 = i22 % 2;
        objArr[0] = str;
    }

    static void IsEnabledMessage() {
        ColorUtilsCompanion = new char[]{20816, 20812, 20815, 20850, 20840, 20813, 20801, 20818, 20825, 20811, 20814, 20809, 20807, 20803, 20820, 20808, 20804, 20819, 20835, 20822, 20805, 20851, 20810, 20817, 20750};
        FlutterError = (char) 25791;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 119;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        int i4 = ToggleMessageCompanion + 99;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 121;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        int i4 = Messages_gKt + 63;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 97;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        int i4 = ToggleMessageCompanion + 15;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle p0) {
        IsEnabledMessageCompanion(new Object[]{this, p0}, AcquisitionFlowInteractor$$ExternalSyntheticLambda37.FlutterError(), SecretBytes.ColorUtils(), -1550677446, AcquisitionFlowInteractor$$ExternalSyntheticLambda37.FlutterError(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.exo_download_paused_for_network).substring(0, 10).codePointAt(5) - 1936217640, 1550677447);
    }

    @Override // android.app.Activity
    public final void finish() {
        int iColorUtils = SecretBytes.ColorUtils();
        IsEnabledMessageCompanion(new Object[]{this}, SecretBytes.ColorUtils(), AcquisitionFlowInteractor$$ExternalSyntheticLambda37.FlutterError(), -1901629767, iColorUtils, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.confirm_device_credential_password).substring(0, 2).length() + 246433544, 1901629767);
    }

    private final void FlutterError() {
        IsEnabledMessageCompanion(new Object[]{this}, SecretBytes.ColorUtils(), AcquisitionFlowInteractor$$ExternalSyntheticLambda37.FlutterError(), 1021185925, SecretBytes.ColorUtils(), AcquisitionFlowInteractor$$ExternalSyntheticLambda37.FlutterError(), -1021185923);
    }

    private static /* synthetic */ void IsEnabledMessage(ComingSoonActivity comingSoonActivity, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 117;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                FlutterError(comingSoonActivity);
                Callback.onClick_exit();
            } else {
                FlutterError(comingSoonActivity);
                Callback.onClick_exit();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public static /* synthetic */ Unit IsEnabledMessage(ComingSoonActivity comingSoonActivity) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 101;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(comingSoonActivity);
        if (i3 != 0) {
            int i4 = 19 / 0;
        }
        int i5 = ToggleMessageCompanion + 33;
        Messages_gKt = i5 % 128;
        if (i5 % 2 == 0) {
            return unitColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void ColorUtilsCompanion(ComingSoonActivity comingSoonActivity, View view) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 77;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(comingSoonActivity, view);
        if (i3 == 0) {
            int i4 = 9 / 0;
        }
        int i5 = Messages_gKt + 63;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
