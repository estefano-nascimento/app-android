package br.com.xpinc.preferencecenter.information.presentation;

import android.content.Context;
import android.graphics.Color;
import android.graphics.PointF;
import android.media.AudioTrack;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import androidx.appcompat.app.ActionBar;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.finance.loading.domain.usecase.NavigationUseCase$$ExternalSyntheticLambda6;
import br.com.xpinc.mobile.commons.base.BaseMvvmActivity;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.ViewModelDelegate;
import br.com.xpinc.mobile.commons.livedata.SafeObserver;
import br.com.xpinc.mobile.soma.error.SomaXpErrorView;
import br.com.xpinc.preferencecenter.R;
import br.com.xpinc.preferencecenter.databinding.PreferenceCenterInformationActivityBinding;
import br.com.xpinc.preferencecenter.information.domain.model.PreferenceCenterInformationItemVO;
import com.google.common.base.Ascii;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.pichillilorenzo.flutter_inappwebview_android.webview.WebViewChannelDelegate;
import com.xpinc.soma.toolbar.SomaToolbar;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import o.ICustomTabsCallback;
import o.ICustomTabsService;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u0003J\u001d\u0010\f\u001a\u00020\u00062\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002¢\u0006\u0004\b\f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u001b\u0010\u0018\u001a\u00020\u00168GX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001b\u001a\u00020\u001a8\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c"}, d2 = {"Lbr/com/xpinc/preferencecenter/information/presentation/PreferenceCenterInformationActivity;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmActivity;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "ColorUtils", "WakelockPlusApiCompanion", "ToggleMessageCompanion", "ColorUtilsCompanion", "IsEnabledMessage", "", "Lbr/com/xpinc/preferencecenter/information/domain/model/PreferenceCenterInformationItemVO;", "(Ljava/util/List;)V", "Landroid/view/MenuItem;", "item", "", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "Lbr/com/xpinc/preferencecenter/information/presentation/PreferenceCenterInformationViewModel;", "Lbr/com/xpinc/mobile/commons/base/ViewModelDelegate;", "FlutterError", "()Lbr/com/xpinc/preferencecenter/information/presentation/PreferenceCenterInformationViewModel;", "Lbr/com/xpinc/preferencecenter/databinding/PreferenceCenterInformationActivityBinding;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/preferencecenter/databinding/PreferenceCenterInformationActivityBinding;", "Companion_"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PreferenceCenterInformationActivity extends BaseMvvmActivity {
    private static int[] ColorUtils;
    static final /* synthetic */ KProperty<Object>[] ColorUtilsCompanion;

    /* JADX INFO: renamed from: Companion_, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int ToggleMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final ViewModelDelegate FlutterError;
    private PreferenceCenterInformationActivityBinding IsEnabledMessageCompanion;
    private static final byte[] $$c = {Ascii.SO, 70, 56, 4};
    private static final int $$d = 110;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {54, Ascii.SYN, 97, -108, -42, 46, -41, Ascii.CR, -1, -10, 7, 1, Ascii.ETB, -24, -14, 0, Ascii.DC2, -6, 2, 34, -44, 2, -3, Ascii.SI, -13, 5, -6, 1, -44, 3, -3, -3, Ascii.GS, -31, Ascii.VT, -3, -7, -38, -9, 1, 0, Ascii.SI, -13, 45, -45, 0, 3, -3};
    private static final int $$b = 30;
    private static int WakelockPlusApiCompanion = 0;
    private static int FlutterError = 0;
    private static int WakelockPlusApi = 1;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(int r6, short r7, short r8) {
        /*
            int r8 = r8 + 4
            int r6 = r6 * 2
            int r6 = r6 + 1
            int r7 = r7 * 8
            int r7 = 111 - r7
            byte[] r0 = br.com.xpinc.preferencecenter.information.presentation.PreferenceCenterInformationActivity.$$c
            byte[] r1 = new byte[r6]
            r2 = 0
            if (r0 != 0) goto L15
            r4 = r6
            r7 = r8
            r3 = r2
            goto L2a
        L15:
            r3 = r2
        L16:
            int r8 = r8 + 1
            byte r4 = (byte) r7
            r1[r3] = r4
            int r3 = r3 + 1
            if (r3 != r6) goto L25
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L25:
            r4 = r0[r8]
            r5 = r8
            r8 = r7
            r7 = r5
        L2a:
            int r4 = -r4
            int r8 = r8 + r4
            r5 = r8
            r8 = r7
            r7 = r5
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.preferencecenter.information.presentation.PreferenceCenterInformationActivity.$$e(int, short, short):java.lang.String");
    }

    public static /* synthetic */ Object FlutterError(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~i3;
        int i8 = ~(i7 | i4);
        int i9 = ~i4;
        int i10 = i8 | (~(i9 | i3 | i2));
        int i11 = ~(i7 | i9);
        int i12 = (~i2) | i9;
        int i13 = i11 | (~i12);
        int i14 = ~(i12 | i3);
        int i15 = i3 + i4 + i6 + ((-1261570137) * i) + (2040842291 * i5);
        int i16 = i15 * i15;
        int i17 = ((i3 * (-750812765)) - 1471086592) + ((-750812765) * i4) + (1493335646 * i10) + ((-1308296004) * i13) + ((-1493335646) * i14) + (742522880 * i6) + ((-1928462336) * i) + (1629880320 * i5) + (2096168960 * i16);
        int i18 = ((i3 * 1408203179) - 1033136887) + (i4 * 1408203179) + (i10 * (-338)) + (i13 * (-676)) + (i14 * 338) + (i6 * 1408202841) + (i * (-1046847217)) + (i5 * (-121732677)) + (i16 * 1741225984);
        int i19 = i17 + (i18 * i18 * 838795264);
        return i19 != 1 ? i19 != 2 ? ColorUtilsCompanion(objArr) : IsEnabledMessage(objArr) : IsEnabledMessageCompanion(objArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(byte r6, short r7, short r8, java.lang.Object[] r9) {
        /*
            int r6 = r6 * 3
            int r6 = 73 - r6
            int r7 = r7 * 3
            int r7 = 37 - r7
            int r0 = 25 - r8
            byte[] r1 = br.com.xpinc.preferencecenter.information.presentation.PreferenceCenterInformationActivity.$$a
            byte[] r0 = new byte[r0]
            int r8 = 24 - r8
            r2 = 0
            if (r1 != 0) goto L17
            r3 = r7
            r6 = r8
            r4 = r2
            goto L2d
        L17:
            r3 = r2
        L18:
            byte r4 = (byte) r6
            r0[r3] = r4
            if (r3 != r8) goto L25
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            r9[r2] = r6
            return
        L25:
            int r3 = r3 + 1
            r4 = r1[r7]
            r5 = r3
            r3 = r7
            r7 = r4
            r4 = r5
        L2d:
            int r7 = -r7
            int r6 = r6 + r7
            int r7 = r3 + 1
            r3 = r4
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.preferencecenter.information.presentation.PreferenceCenterInformationActivity.a(byte, short, short, java.lang.Object[]):void");
    }

    public PreferenceCenterInformationActivity() {
        final PreferenceCenterInformationActivity preferenceCenterInformationActivity = this;
        this.FlutterError = new ViewModelDelegate(Reflection.getOrCreateKotlinClass(PreferenceCenterInformationViewModel.class), preferenceCenterInformationActivity, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.preferencecenter.information.presentation.PreferenceCenterInformationActivity$special$$inlined$appViewModel$1
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            private DaggerViewModelFactory IsEnabledMessage() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 61;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory vmFactory = preferenceCenterInformationActivity.getVmFactory();
                int i4 = ColorUtils + 59;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return vmFactory;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 79;
                ColorUtilsCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    IsEnabledMessage();
                    throw null;
                }
                DaggerViewModelFactory daggerViewModelFactoryIsEnabledMessage = IsEnabledMessage();
                int i3 = ColorUtilsCompanion + 113;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    int i4 = 34 / 0;
                }
                return daggerViewModelFactoryIsEnabledMessage;
            }
        });
    }

    static {
        ToggleMessage = 1;
        IsEnabledMessageCompanion();
        ColorUtilsCompanion = new KProperty[]{Reflection.property1(new PropertyReference1Impl(PreferenceCenterInformationActivity.class, "vm", "getVm()Lbr/com/xpinc/preferencecenter/information/presentation/PreferenceCenterInformationViewModel;", 0))};
        INSTANCE = new Companion(null);
        int i = WakelockPlusApiCompanion + 13;
        ToggleMessage = i % 128;
        int i2 = i % 2;
    }

    public final PreferenceCenterInformationViewModel FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 97;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        PreferenceCenterInformationViewModel preferenceCenterInformationViewModel = (PreferenceCenterInformationViewModel) this.FlutterError.FlutterError(this, ColorUtilsCompanion[0]);
        int i4 = FlutterError + 13;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return preferenceCenterInformationViewModel;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 17;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate(p0);
        getLifecycle().addObserver(FlutterError());
        PreferenceCenterInformationActivityBinding preferenceCenterInformationActivityBinding = (PreferenceCenterInformationActivityBinding) DataBindingUtil.setContentView(this, R.layout.WakelockPlusApi);
        this.IsEnabledMessageCompanion = preferenceCenterInformationActivityBinding;
        PreferenceCenterInformationActivityBinding preferenceCenterInformationActivityBinding2 = null;
        if (preferenceCenterInformationActivityBinding == null) {
            int i4 = FlutterError + 65;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            preferenceCenterInformationActivityBinding = null;
        }
        preferenceCenterInformationActivityBinding.setLifecycleOwner(this);
        PreferenceCenterInformationActivityBinding preferenceCenterInformationActivityBinding3 = this.IsEnabledMessageCompanion;
        if (preferenceCenterInformationActivityBinding3 == null) {
            int i6 = FlutterError + 57;
            WakelockPlusApi = i6 % 128;
            if (i6 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                preferenceCenterInformationActivityBinding2.hashCode();
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            preferenceCenterInformationActivityBinding2 = preferenceCenterInformationActivityBinding3;
        }
        preferenceCenterInformationActivityBinding2.ColorUtilsCompanion(FlutterError());
        ColorUtils();
        IsEnabledMessage();
    }

    private final void ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 117;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApiCompanion();
        ToggleMessageCompanion();
        ColorUtilsCompanion();
        int i4 = FlutterError + 61;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void WakelockPlusApiCompanion() {
        int i = 2 % 2;
        PreferenceCenterInformationActivityBinding preferenceCenterInformationActivityBinding = this.IsEnabledMessageCompanion;
        PreferenceCenterInformationActivityBinding preferenceCenterInformationActivityBinding2 = null;
        if (preferenceCenterInformationActivityBinding == null) {
            int i2 = WakelockPlusApi + 79;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            preferenceCenterInformationActivityBinding = null;
        }
        setSupportActionBar(preferenceCenterInformationActivityBinding.ColorUtilsCompanion);
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            int i4 = FlutterError + 23;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
            supportActionBar.ColorUtilsCompanion(true);
        }
        PreferenceCenterInformationActivityBinding preferenceCenterInformationActivityBinding3 = this.IsEnabledMessageCompanion;
        if (preferenceCenterInformationActivityBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            preferenceCenterInformationActivityBinding2 = preferenceCenterInformationActivityBinding3;
        }
        SomaToolbar.setBackEnabled$default(preferenceCenterInformationActivityBinding2.ColorUtilsCompanion, this, true, null, 4, null);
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
            int r1 = br.com.xpinc.preferencecenter.information.presentation.PreferenceCenterInformationActivity.WakelockPlusApi
            int r1 = r1 + 73
            int r2 = r1 % 128
            br.com.xpinc.preferencecenter.information.presentation.PreferenceCenterInformationActivity.FlutterError = r2
            int r1 = r1 % r0
            java.lang.String r3 = ""
            if (r1 == 0) goto L19
            br.com.xpinc.preferencecenter.databinding.PreferenceCenterInformationActivityBinding r1 = r5.IsEnabledMessageCompanion
            r4 = 78
            int r4 = r4 / 0
            if (r1 != 0) goto L2f
            goto L1d
        L19:
            br.com.xpinc.preferencecenter.databinding.PreferenceCenterInformationActivityBinding r1 = r5.IsEnabledMessageCompanion
            if (r1 != 0) goto L2f
        L1d:
            int r2 = r2 + 53
            int r1 = r2 % 128
            br.com.xpinc.preferencecenter.information.presentation.PreferenceCenterInformationActivity.WakelockPlusApi = r1
            int r2 = r2 % r0
            r1 = 0
            if (r2 == 0) goto L2b
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            goto L2f
        L2b:
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            throw r1
        L2f:
            androidx.recyclerview.widget.RecyclerView r0 = r1.IsEnabledMessageCompanion
            android.content.Context r1 = r0.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r3)
            br.com.xpinc.preferencecenter.information.presentation.decoration.ItemDecorationDivider r2 = new br.com.xpinc.preferencecenter.information.presentation.decoration.ItemDecorationDivider
            int r3 = br.com.xpinc.preferencecenter.R.drawable.ColorUtils
            android.graphics.drawable.Drawable r1 = br.com.xpinc.widgets.shared.extensions.ContextExtensionKt.IsEnabledMessageCompanion(r1, r3)
            r2.<init>(r1)
            androidx.recyclerview.widget.RecyclerView$ItemDecoration r2 = (androidx.recyclerview.widget.RecyclerView.ItemDecoration) r2
            r0.addItemDecoration(r2)
            br.com.xpinc.preferencecenter.information.presentation.PreferenceCenterInformationAdapter r1 = new br.com.xpinc.preferencecenter.information.presentation.PreferenceCenterInformationAdapter
            r1.<init>()
            androidx.recyclerview.widget.RecyclerView$Adapter r1 = (androidx.recyclerview.widget.RecyclerView.Adapter) r1
            r0.setAdapter(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.preferencecenter.information.presentation.PreferenceCenterInformationActivity.ToggleMessageCompanion():void");
    }

    private final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 121;
        FlutterError = i2 % 128;
        PreferenceCenterInformationActivityBinding preferenceCenterInformationActivityBinding = null;
        if (i2 % 2 != 0) {
            preferenceCenterInformationActivityBinding.hashCode();
            throw null;
        }
        PreferenceCenterInformationActivityBinding preferenceCenterInformationActivityBinding2 = this.IsEnabledMessageCompanion;
        if (preferenceCenterInformationActivityBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i3 = FlutterError + 105;
            WakelockPlusApi = i3 % 128;
            int i4 = i3 % 2;
        } else {
            preferenceCenterInformationActivityBinding = preferenceCenterInformationActivityBinding2;
        }
        preferenceCenterInformationActivityBinding.IsEnabledMessage.setRetryClickListener(new SomaXpErrorView.RetryClickListener() { // from class: br.com.xpinc.preferencecenter.information.presentation.PreferenceCenterInformationActivity$setupErrorView$1
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // br.com.xpinc.mobile.soma.error.SomaXpErrorView.RetryClickListener
            public final void IsEnabledMessageCompanion() {
                int i5 = 2 % 2;
                int i6 = ColorUtils + 79;
                IsEnabledMessage = i6 % 128;
                if (i6 % 2 != 0) {
                    this.IsEnabledMessageCompanion.FlutterError().IsEnabledMessage();
                    return;
                }
                this.IsEnabledMessageCompanion.FlutterError().IsEnabledMessage();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
    }

    private static final Unit IsEnabledMessage(PreferenceCenterInformationActivity preferenceCenterInformationActivity, String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 55;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(preferenceCenterInformationActivity, "");
            preferenceCenterInformationActivity.setTitle(str);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(preferenceCenterInformationActivity, "");
        preferenceCenterInformationActivity.setTitle(str);
        Unit unit = Unit.INSTANCE;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object ColorUtilsCompanion(java.lang.Object[] r5) {
        /*
            r0 = 0
            r0 = r5[r0]
            br.com.xpinc.preferencecenter.information.presentation.PreferenceCenterInformationActivity r0 = (br.com.xpinc.preferencecenter.information.presentation.PreferenceCenterInformationActivity) r0
            r1 = 1
            r5 = r5[r1]
            java.lang.Integer r5 = (java.lang.Integer) r5
            r1 = 2
            int r2 = r1 % r1
            int r2 = br.com.xpinc.preferencecenter.information.presentation.PreferenceCenterInformationActivity.WakelockPlusApi
            int r2 = r2 + 79
            int r3 = r2 % 128
            br.com.xpinc.preferencecenter.information.presentation.PreferenceCenterInformationActivity.FlutterError = r3
            int r2 = r2 % r1
            java.lang.String r2 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r2)
            br.com.xpinc.preferencecenter.information.presentation.PreferenceCenterInformationState r2 = br.com.xpinc.preferencecenter.information.presentation.PreferenceCenterInformationState.IsEnabledMessage
            int r2 = r2.IsEnabledMessageCompanion()
            if (r5 == 0) goto L32
            int r3 = br.com.xpinc.preferencecenter.information.presentation.PreferenceCenterInformationActivity.WakelockPlusApi
            int r3 = r3 + 91
            int r4 = r3 % 128
            br.com.xpinc.preferencecenter.information.presentation.PreferenceCenterInformationActivity.FlutterError = r4
            int r3 = r3 % r1
            int r3 = r5.intValue()
            if (r3 == r2) goto L41
        L32:
            br.com.xpinc.preferencecenter.information.presentation.PreferenceCenterInformationState r2 = br.com.xpinc.preferencecenter.information.presentation.PreferenceCenterInformationState.ColorUtilsCompanion
            int r2 = r2.IsEnabledMessageCompanion()
            if (r5 == 0) goto L4d
            int r5 = r5.intValue()
            if (r5 == r2) goto L41
            goto L4d
        L41:
            int r5 = br.com.xpinc.preferencecenter.R.string.FlutterError
            java.lang.String r5 = r0.getString(r5)
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5
            r0.setTitle(r5)
            goto L61
        L4d:
            java.lang.Class r5 = r0.getClass()
            kotlin.reflect.KClass r5 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r5)
            r5.getSimpleName()
            int r5 = br.com.xpinc.preferencecenter.information.presentation.PreferenceCenterInformationActivity.WakelockPlusApi
            int r5 = r5 + 29
            int r0 = r5 % 128
            br.com.xpinc.preferencecenter.information.presentation.PreferenceCenterInformationActivity.FlutterError = r0
            int r5 = r5 % r1
        L61:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.preferencecenter.information.presentation.PreferenceCenterInformationActivity.ColorUtilsCompanion(java.lang.Object[]):java.lang.Object");
    }

    private final void IsEnabledMessage() {
        int i = 2 % 2;
        PreferenceCenterInformationActivity preferenceCenterInformationActivity = this;
        FlutterError().ColorUtils().observe(preferenceCenterInformationActivity, new SafeObserver(new Function1() { // from class: br.com.xpinc.preferencecenter.information.presentation.PreferenceCenterInformationActivity$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 75;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessageCompanion = PreferenceCenterInformationActivity.IsEnabledMessageCompanion(this.FlutterError, (String) obj);
                int i5 = IsEnabledMessageCompanion + 123;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessageCompanion;
            }
        }));
        FlutterError().FlutterError().observe(preferenceCenterInformationActivity, new SafeObserver(new Function1() { // from class: br.com.xpinc.preferencecenter.information.presentation.PreferenceCenterInformationActivity$$ExternalSyntheticLambda1
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 65;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unit = (Unit) PreferenceCenterInformationActivity.FlutterError(NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), -288552434, 288552435, new Object[]{this.IsEnabledMessage, (Integer) obj}, NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError());
                int i5 = FlutterError + 107;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unit;
            }
        }));
        FlutterError().IsEnabledMessageCompanion().observe(preferenceCenterInformationActivity, new SafeObserver(new Function1() { // from class: br.com.xpinc.preferencecenter.information.presentation.PreferenceCenterInformationActivity$$ExternalSyntheticLambda2
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 33;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtilsCompanion = PreferenceCenterInformationActivity.ColorUtilsCompanion(this.FlutterError, (List) obj);
                int i5 = ColorUtilsCompanion + 95;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 67 / 0;
                }
                return unitColorUtilsCompanion;
            }
        }));
        int i2 = WakelockPlusApi + 25;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit FlutterError(PreferenceCenterInformationActivity preferenceCenterInformationActivity, List list) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 1;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(preferenceCenterInformationActivity, "");
            Intrinsics.checkNotNull(list);
            preferenceCenterInformationActivity.ColorUtilsCompanion((List<PreferenceCenterInformationItemVO>) list);
            Unit unit = Unit.INSTANCE;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(preferenceCenterInformationActivity, "");
        Intrinsics.checkNotNull(list);
        preferenceCenterInformationActivity.ColorUtilsCompanion((List<PreferenceCenterInformationItemVO>) list);
        Unit unit2 = Unit.INSTANCE;
        int i3 = FlutterError + 65;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        return unit2;
    }

    private final void ColorUtilsCompanion(List<PreferenceCenterInformationItemVO> p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 43;
        FlutterError = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            throw null;
        }
        PreferenceCenterInformationActivityBinding preferenceCenterInformationActivityBinding = this.IsEnabledMessageCompanion;
        if (preferenceCenterInformationActivityBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            preferenceCenterInformationActivityBinding = null;
        }
        RecyclerView.Adapter adapter = preferenceCenterInformationActivityBinding.IsEnabledMessageCompanion.getAdapter();
        PreferenceCenterInformationAdapter preferenceCenterInformationAdapter = !((adapter instanceof PreferenceCenterInformationAdapter) ^ true) ? (PreferenceCenterInformationAdapter) adapter : null;
        if (preferenceCenterInformationAdapter != null) {
            int i3 = WakelockPlusApi + 67;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            preferenceCenterInformationAdapter.ColorUtilsCompanion(p0);
            if (i4 != 0) {
                obj.hashCode();
                throw null;
            }
            int i5 = WakelockPlusApi + 27;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
        }
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem item) {
        int i;
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(item, "");
        if (item.getItemId() == 16908332) {
            finish();
            i = FlutterError + 117;
        } else {
            Reflection.getOrCreateKotlinClass(getClass()).getSimpleName();
            i = FlutterError + 39;
        }
        WakelockPlusApi = i % 128;
        int i3 = i % 2;
        return super.onOptionsItemSelected(item);
    }

    /* JADX INFO: renamed from: br.com.xpinc.preferencecenter.information.presentation.PreferenceCenterInformationActivity$Companion_, reason: from kotlin metadata */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/preferencecenter/information/presentation/PreferenceCenterInformationActivity$Companion_;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static void b(int i, int[] iArr, Object[] objArr) throws Throwable {
        int[] iArr2;
        int i2 = 2 % 2;
        ICustomTabsCallback iCustomTabsCallback = new ICustomTabsCallback();
        char[] cArr = new char[4];
        char[] cArr2 = new char[iArr.length * 2];
        int[] iArr3 = ColorUtils;
        float f = 0.0f;
        int i3 = 503835884;
        char c = '0';
        int i4 = 1;
        int i5 = 0;
        if (iArr3 != null) {
            int length = iArr3.length;
            int[] iArr4 = new int[length];
            int i6 = 0;
            while (i6 < length) {
                try {
                    Object[] objArr2 = new Object[1];
                    objArr2[i5] = Integer.valueOf(iArr3[i6]);
                    Object objColorUtils = ICustomTabsService.ColorUtils(i3);
                    if (objColorUtils == null) {
                        byte b = (byte) i5;
                        byte b2 = (byte) (b + 1);
                        objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) (TypedValue.complexToFloat(i5) > f ? 1 : (TypedValue.complexToFloat(i5) == f ? 0 : -1)), TextUtils.lastIndexOf("", c) + 2886, 41 - View.resolveSizeAndState(i5, i5, i5), -441159384, false, $$e(b, b2, (byte) (-b2)), new Class[]{Integer.TYPE});
                    }
                    iArr4[i6] = ((Integer) ((Method) objColorUtils).invoke(null, objArr2)).intValue();
                    i6++;
                    int i7 = $10 + 79;
                    $11 = i7 % 128;
                    int i8 = i7 % 2;
                    f = 0.0f;
                    i3 = 503835884;
                    c = '0';
                    i5 = 0;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }
            int i9 = $11 + 99;
            $10 = i9 % 128;
            if (i9 % 2 != 0) {
                int i10 = 5 % 3;
            }
            iArr3 = iArr4;
        }
        int length2 = iArr3.length;
        int[] iArr5 = new int[length2];
        int[] iArr6 = ColorUtils;
        if (iArr6 != null) {
            int i11 = $11 + 51;
            $10 = i11 % 128;
            int i12 = i11 % 2;
            int length3 = iArr6.length;
            int[] iArr7 = new int[length3];
            int i13 = 0;
            while (i13 < length3) {
                Object[] objArr3 = new Object[i4];
                objArr3[0] = Integer.valueOf(iArr6[i13]);
                Object objColorUtils2 = ICustomTabsService.ColorUtils(503835884);
                if (objColorUtils2 == null) {
                    byte b3 = (byte) 0;
                    byte b4 = (byte) (b3 + 1);
                    iArr2 = iArr6;
                    objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 2885, Color.rgb(0, 0, 0) + 16777257, -441159384, false, $$e(b3, b4, (byte) (-b4)), new Class[]{Integer.TYPE});
                } else {
                    iArr2 = iArr6;
                }
                iArr7[i13] = ((Integer) ((Method) objColorUtils2).invoke(null, objArr3)).intValue();
                i13++;
                iArr6 = iArr2;
                i4 = 1;
            }
            iArr6 = iArr7;
        }
        System.arraycopy(iArr6, 0, iArr5, 0, length2);
        iCustomTabsCallback.ColorUtilsCompanion = 0;
        while (iCustomTabsCallback.ColorUtilsCompanion < iArr.length) {
            int i14 = $11 + 103;
            $10 = i14 % 128;
            int i15 = i14 % 2;
            cArr[0] = (char) (iArr[iCustomTabsCallback.ColorUtilsCompanion] >> 16);
            cArr[1] = (char) iArr[iCustomTabsCallback.ColorUtilsCompanion];
            cArr[2] = (char) (iArr[iCustomTabsCallback.ColorUtilsCompanion + 1] >> 16);
            cArr[3] = (char) iArr[iCustomTabsCallback.ColorUtilsCompanion + 1];
            iCustomTabsCallback.FlutterError = (cArr[0] << 16) + cArr[1];
            iCustomTabsCallback.IsEnabledMessageCompanion = (cArr[2] << 16) + cArr[3];
            ICustomTabsCallback.IsEnabledMessageCompanion(iArr5);
            int i16 = 0;
            for (int i17 = 16; i16 < i17; i17 = 16) {
                int i18 = $10 + 93;
                $11 = i18 % 128;
                int i19 = i18 % 2;
                iCustomTabsCallback.FlutterError ^= iArr5[i16];
                Object[] objArr4 = {iCustomTabsCallback, Integer.valueOf(ICustomTabsCallback.IsEnabledMessageCompanion(iCustomTabsCallback.FlutterError)), iCustomTabsCallback, iCustomTabsCallback};
                Object objColorUtils3 = ICustomTabsService.ColorUtils(1963206936);
                if (objColorUtils3 == null) {
                    byte b5 = (byte) 0;
                    byte b6 = b5;
                    objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) KeyEvent.getDeadChar(0, 0), 3546 - TextUtils.indexOf((CharSequence) "", '0'), (Process.myTid() >> 22) + 21, -1900563236, false, $$e(b5, b6, (byte) (b6 - 1)), new Class[]{Object.class, Integer.TYPE, Object.class, Object.class});
                }
                int iIntValue = ((Integer) ((Method) objColorUtils3).invoke(null, objArr4)).intValue();
                iCustomTabsCallback.FlutterError = iCustomTabsCallback.IsEnabledMessageCompanion;
                iCustomTabsCallback.IsEnabledMessageCompanion = iIntValue;
                i16++;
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
            try {
                Object[] objArr5 = {iCustomTabsCallback, iCustomTabsCallback};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1478229478);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) TextUtils.getOffsetAfter("", 0), 131 - TextUtils.indexOf((CharSequence) "", '0', 0, 0), (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 23, 1549246430, false, "n", new Class[]{Object.class, Object.class});
                }
                ((Method) objColorUtils4).invoke(null, objArr5);
            } catch (Throwable th2) {
                Throwable cause2 = th2.getCause();
                if (cause2 == null) {
                    throw th2;
                }
                throw cause2;
            }
        }
        objArr[0] = new String(cArr2, 0, i);
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        int i;
        int i2 = 2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char c = (char) (1 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)));
            int i3 = (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1)) + 872;
            int offsetAfter = TextUtils.getOffsetAfter("", 0) + 35;
            byte b = $$a[15];
            Object[] objArr2 = new Object[1];
            a(b, r1[34], b, objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(c, i3, offsetAfter, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b(22 - KeyEvent.keyCodeFromString(""), new int[]{583310683, 2062039638, -2031789761, 558713480, 1002879582, -1851613622, -995362368, 1951184460, -363268964, 1465798537, -1990434817, 365391911}, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() - 3, new int[]{-1052808829, -980034656, -1664323849, 1701213746, 1461457917, 973624827, -1085844819, 1117077362}, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char windowTouchSlop = (char) (ViewConfiguration.getWindowTouchSlop() >> 8);
            int iRed = Color.red(0) + 872;
            int tapTimeout = (ViewConfiguration.getTapTimeout() >> 16) + 35;
            byte[] bArr = $$a;
            Object[] objArr5 = new Object[1];
            a(bArr[18], bArr[29], bArr[23], objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(windowTouchSlop, iRed, tapTimeout, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char cResolveSize = (char) View.resolveSize(0, 0);
                int trimmedLength = TextUtils.getTrimmedLength("") + 872;
                int defaultSize = View.getDefaultSize(0, 0) + 35;
                byte[] bArr2 = $$a;
                byte b2 = bArr2[11];
                byte b3 = bArr2[15];
                byte b4 = bArr2[7];
                Object[] objArr6 = new Object[1];
                a(b2, b3, b4, objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(cResolveSize, trimmedLength, defaultSize, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i4 = ((int[]) objArr7[2])[0];
            int i5 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int i6 = ~((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getConfiguration().screenHeightDp;
            int i7 = (((~((-607369141) | i6)) | 539046288) * (-241)) + 5526996 + (((~(i6 | (-68322853))) | 9175104) * 241) + 60573315;
            int i8 = (i7 << 13) ^ i7;
            int i9 = i8 ^ (i8 >>> 17);
            ((int[]) objArr[0])[0] = i9 ^ (i9 << 5);
            i = 2;
        } else {
            Object[] objArr8 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() - 2, new int[]{-518818992, -1744562124, 1493228139, -1465102259, -439507375, 885162415, -1496347577, -1817788200}, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.preference_copied).substring(0, 11).codePointAt(4) - 99, new int[]{-1230835892, -988463872, -356198713, -1954676711, -1097167941, -1155482663, -458599645, 654396324}, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {-1411869868};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) KeyEvent.keyCodeFromString(""), (Process.myPid() >> 22) + 1188, (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1)) + 33, 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, 60573315, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char c2 = (char) (1 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)));
                    int longPressTimeout = 872 - (ViewConfiguration.getLongPressTimeout() >> 16);
                    int offsetBefore = TextUtils.getOffsetBefore("", 0) + 35;
                    byte[] bArr3 = $$a;
                    Object[] objArr12 = new Object[1];
                    a(bArr3[11], bArr3[15], bArr3[7], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(c2, longPressTimeout, offsetBefore, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (MotionEvent.axisFromString("") + 1), 1090 - (ViewConfiguration.getDoubleTapTimeout() >> 16), ExpandableListView.getPackedPositionType(0L) + 52), Boolean.TYPE});
                }
                objArr = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char c3 = (char) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
                    int i10 = 873 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1));
                    int i11 = (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 34;
                    byte[] bArr4 = $$a;
                    Object[] objArr13 = new Object[1];
                    a(bArr4[11], bArr4[15], bArr4[7], objArr13);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(c3, i10, i11, 1224434860, false, (String) objArr13[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr);
                try {
                    Object[] objArr14 = new Object[1];
                    b(View.resolveSize(0, 0) + 22, new int[]{583310683, 2062039638, -2031789761, 558713480, 1002879582, -1851613622, -995362368, 1951184460, -363268964, 1465798537, -1990434817, 365391911}, objArr14);
                    Class<?> cls3 = Class.forName((String) objArr14[0]);
                    Object[] objArr15 = new Object[1];
                    b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 20, new int[]{-1052808829, -980034656, -1664323849, 1701213746, 1461457917, 973624827, -1085844819, 1117077362}, objArr15);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr15[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char c4 = (char) (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1));
                        int capsMode = 872 - TextUtils.getCapsMode("", 0, 0);
                        int i12 = 36 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1));
                        byte[] bArr5 = $$a;
                        Object[] objArr16 = new Object[1];
                        a(bArr5[18], bArr5[29], bArr5[23], objArr16);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(c4, capsMode, i12, -1719256914, false, (String) objArr16[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char mode = (char) View.MeasureSpec.getMode(0);
                        int iRgb = Color.rgb(0, 0, 0) + 16778088;
                        int iRgb2 = Color.rgb(0, 0, 0) + 16777251;
                        byte b5 = $$a[15];
                        Object[] objArr17 = new Object[1];
                        a(b5, r3[34], b5, objArr17);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(mode, iRgb, iRgb2, 573025130, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
                    int i13 = FlutterError + 71;
                    WakelockPlusApi = i13 % 128;
                    i = 2;
                    int i14 = i13 % 2;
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
        if (((int[]) objArr[i])[0] != ((int[]) objArr[3])[0]) {
            ArrayList arrayList = new ArrayList();
            String[] strArr2 = (String[]) objArr[1];
            if (strArr2 == null) {
                throw null;
            }
            for (String str : strArr2) {
                arrayList.add(str);
            }
            throw null;
        }
        int i15 = WakelockPlusApi + 71;
        FlutterError = i15 % 128;
        int i16 = i15 % i;
        Object[] objArr18 = new Object[4];
        objArr18[0] = new int[1];
        objArr18[i] = new int[]{i};
        objArr18[3] = new int[]{i};
        int i17 = ((int[]) objArr[0])[0];
        int i18 = ((int[]) objArr[i])[0];
        int i19 = ((int[]) objArr[3])[0];
        objArr18[1] = (String[]) objArr[1];
        int i20 = i17 + ((((~((-935993965) | r1)) | 987555188) * 262) - 1465046044) + (((~((~System.identityHashCode(this)) | (-935993965))) | 987555188) * 262);
        int i21 = (i20 << 13) ^ i20;
        int i22 = i21 ^ (i21 >>> 17);
        ((int[]) objArr18[0])[0] = i22 ^ (i22 << 5);
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        PreferenceCenterInformationActivity preferenceCenterInformationActivity = (PreferenceCenterInformationActivity) objArr[0];
        int i = 2 % 2;
        int i2 = FlutterError + 5;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        if (i3 == 0) {
            int i4 = 49 / 0;
        }
        int i5 = WakelockPlusApi + 29;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return null;
        }
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        PreferenceCenterInformationActivity preferenceCenterInformationActivity = (PreferenceCenterInformationActivity) objArr[0];
        Integer num = (Integer) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 55;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unit = (Unit) FlutterError(NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), -1252987232, 1252987232, new Object[]{preferenceCenterInformationActivity, num}, NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError());
        int i3 = WakelockPlusApi + 97;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return unit;
    }

    static void IsEnabledMessageCompanion() {
        ColorUtils = new int[]{914435476, 1575763296, 295576406, -1793626270, 1039753306, -1351280216, -454408234, 17226399, -1956475109, -1413315516, -91640103, -908774839, -1161865364, -563470061, -1252995088, 395357480, -323405085, 1385029356};
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        int i = 2 % 2;
        int i2 = FlutterError + 69;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        if (i3 == 0) {
            throw null;
        }
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        FlutterError(NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), -967372036, 967372038, new Object[]{this}, NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), WebViewChannelDelegate.JsBeforeUnloadCallback.IsEnabledMessageCompanion());
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        int i = 2 % 2;
        int i2 = FlutterError + 67;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit IsEnabledMessage(PreferenceCenterInformationActivity preferenceCenterInformationActivity, Integer num) {
        return (Unit) FlutterError(NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), -1252987232, 1252987232, new Object[]{preferenceCenterInformationActivity, num}, NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError());
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(PreferenceCenterInformationActivity preferenceCenterInformationActivity, List list) {
        int i = 2 % 2;
        int i2 = FlutterError + 115;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError(preferenceCenterInformationActivity, list);
            throw null;
        }
        Unit unitFlutterError = FlutterError(preferenceCenterInformationActivity, list);
        int i3 = FlutterError + 31;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        return unitFlutterError;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(PreferenceCenterInformationActivity preferenceCenterInformationActivity, String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 5;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(preferenceCenterInformationActivity, str);
        if (i3 != 0) {
            int i4 = 22 / 0;
        }
        int i5 = WakelockPlusApi + 41;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 34 / 0;
        }
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(PreferenceCenterInformationActivity preferenceCenterInformationActivity, Integer num) {
        return (Unit) FlutterError(NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), -288552434, 288552435, new Object[]{preferenceCenterInformationActivity, num}, NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError());
    }
}
