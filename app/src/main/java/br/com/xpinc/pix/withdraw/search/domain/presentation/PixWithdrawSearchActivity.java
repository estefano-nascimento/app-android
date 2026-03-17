package br.com.xpinc.pix.withdraw.search.domain.presentation;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import br.com.xp.repository.BuildConfig;
import br.com.xpinc.finance.navigations.model.pix.ToPixWithdrawSearch;
import br.com.xpinc.financecomponenents.extensions.ToolbarExtKt;
import br.com.xpinc.mobile.commons.base.BaseMvvmActivity;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.ViewModelDelegate;
import br.com.xpinc.mobile.commons.navigation.internal.Navigator;
import br.com.xpinc.mobile.commons.navigation.internal.domain.model.IntentResolver;
import br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection;
import br.com.xpinc.pix.withdraw.R;
import br.com.xpinc.pix.withdraw.databinding.ActivityPixWithdrawSearchBinding;
import com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper;
import com.google.common.base.Ascii;
import com.xpinc.soma.cards.SomaCardService$$ExternalSyntheticLambda4;
import com.xpinc.soma.textfield.SomaEditText;
import com.xpinc.soma.toolbar.SomaToolbar;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import o.ICustomTabsService;
import o.WakelockPlusApiCompanionExternalSyntheticLambda1;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0003R\"\u0010\f\u001a\u00020\u000b8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0016\u001a\u00020\u00128CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\n\u001a\u00020\u00178\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u0016\u0010\u0018"}, d2 = {"Lbr/com/xpinc/pix/withdraw/search/domain/presentation/PixWithdrawSearchActivity;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmActivity;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "ColorUtils", "ColorUtilsCompanion", "Lbr/com/xpinc/mobile/commons/navigation/internal/Navigator;", "navigator", "Lbr/com/xpinc/mobile/commons/navigation/internal/Navigator;", "getNavigator", "()Lbr/com/xpinc/mobile/commons/navigation/internal/Navigator;", "setNavigator", "(Lbr/com/xpinc/mobile/commons/navigation/internal/Navigator;)V", "Lbr/com/xpinc/pix/withdraw/search/domain/presentation/PixWithdrawSearchViewModel;", "Lbr/com/xpinc/mobile/commons/base/ViewModelDelegate;", "FlutterError", "()Lbr/com/xpinc/pix/withdraw/search/domain/presentation/PixWithdrawSearchViewModel;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/pix/withdraw/databinding/ActivityPixWithdrawSearchBinding;", "Lbr/com/xpinc/pix/withdraw/databinding/ActivityPixWithdrawSearchBinding;", "Companion_"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PixWithdrawSearchActivity extends BaseMvvmActivity {
    private static char ColorUtils;

    /* JADX INFO: renamed from: Companion_, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    static final /* synthetic */ KProperty<Object>[] FlutterError;
    private static char IsEnabledMessage;
    private static int ToggleMessage;
    private static char WakelockPlusApi;
    private static char WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final ViewModelDelegate IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private ActivityPixWithdrawSearchBinding ColorUtilsCompanion;

    @Inject
    public Navigator navigator;
    private static final byte[] $$c = {88, ByteSourceJsonBootstrapper.UTF8_BOM_2, -118, -78};
    private static final int $$d = 252;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {104, 10, -30, -64, 42, -46, 41, -13, 1, 10, -7, -1, -23, Ascii.CAN, Ascii.SO, 0, -18, 6, -2, -34, 44, -2, 3, -15, Ascii.CR, -5, 6, -1, 44, -3, 3, 3, -29, Ascii.US, -11, 3, 7, 38, 9, -1, 0, -15, Ascii.CR, -45, 45, 0, -3, 3};
    private static final int $$b = 107;
    private static int ArtificialStackFrames = 1;
    private static int ToggleMessageCompanion = 0;
    private static int Messages_gKt = 1;

    /* JADX WARN: Removed duplicated region for block: B:20:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0026  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0026 -> B:23:0x002d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(int r6, int r7, int r8) {
        /*
            int r6 = r6 * 4
            int r6 = 3 - r6
            int r8 = r8 * 3
            int r8 = 107 - r8
            byte[] r0 = br.com.xpinc.pix.withdraw.search.domain.presentation.PixWithdrawSearchActivity.$$c
            int r7 = r7 * 3
            int r1 = 1 - r7
            byte[] r1 = new byte[r1]
            r2 = 0
            int r7 = 0 - r7
            if (r0 != 0) goto L18
            r3 = r7
            r4 = r2
            goto L2d
        L18:
            r3 = r2
        L19:
            byte r4 = (byte) r8
            r1[r3] = r4
            int r4 = r3 + 1
            if (r3 != r7) goto L26
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L26:
            int r6 = r6 + 1
            r3 = r0[r6]
            r5 = r3
            r3 = r8
            r8 = r5
        L2d:
            int r8 = -r8
            int r8 = r8 + r3
            r3 = r4
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pix.withdraw.search.domain.presentation.PixWithdrawSearchActivity.$$e(int, int, int):java.lang.String");
    }

    public static /* synthetic */ Object FlutterError(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i2;
        int i8 = ~i6;
        int i9 = ~(i7 | i8);
        int i10 = ~i5;
        int i11 = ~(i8 | i10);
        int i12 = i9 | i11;
        int i13 = (~(i5 | i8 | i2)) | (~(i7 | i6)) | (~(i10 | i7));
        int i14 = i2 + i6 + i4 + ((-1336646162) * i) + (1706069763 * i3);
        int i15 = i14 * i14;
        int i16 = ((i2 * (-1709230891)) - 203685888) + ((-1709230891) * i6) + ((-1137600936) * i12) + (568800468 * i11) + ((-568800468) * i13) + (2016935936 * i4) + ((-602931200) * i) + ((-1331167232) * i3) + ((-1604583424) * i15);
        int i17 = ((i2 * 112646815) - 831444653) + (i6 * 112646815) + (i12 * 520) + (i11 * (-260)) + (i13 * 260) + (i4 * 112647075) + (i * (-2078048118)) + (i3 * (-2015059991)) + (i15 * (-829161472));
        return i16 + ((i17 * i17) * (-1266417664)) != 1 ? IsEnabledMessage(objArr) : FlutterError(objArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0025  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0025 -> B:23:0x002c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(int r7, short r8, int r9, java.lang.Object[] r10) {
        /*
            byte[] r0 = br.com.xpinc.pix.withdraw.search.domain.presentation.PixWithdrawSearchActivity.$$a
            int r7 = r7 + 4
            int r8 = 25 - r8
            int r9 = r9 * 3
            int r9 = r9 + 67
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L12
            r3 = r7
            r5 = r2
            goto L2c
        L12:
            r3 = r2
            r6 = r9
            r9 = r7
            r7 = r6
        L16:
            byte r4 = (byte) r7
            int r5 = r3 + 1
            r1[r3] = r4
            if (r5 != r8) goto L25
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            r10[r2] = r7
            return
        L25:
            int r9 = r9 + 1
            r3 = r0[r9]
            r6 = r3
            r3 = r9
            r9 = r6
        L2c:
            int r7 = r7 + r9
            r9 = r3
            r3 = r5
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pix.withdraw.search.domain.presentation.PixWithdrawSearchActivity.a(int, short, int, java.lang.Object[]):void");
    }

    public PixWithdrawSearchActivity() {
        final PixWithdrawSearchActivity pixWithdrawSearchActivity = this;
        this.IsEnabledMessageCompanion = new ViewModelDelegate(Reflection.getOrCreateKotlinClass(PixWithdrawSearchViewModel.class), pixWithdrawSearchActivity, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.pix.withdraw.search.domain.presentation.PixWithdrawSearchActivity$special$$inlined$appViewModel$1
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            private DaggerViewModelFactory ColorUtils() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 1;
                FlutterError = i2 % 128;
                if (i2 % 2 != 0) {
                    return pixWithdrawSearchActivity.getVmFactory();
                }
                pixWithdrawSearchActivity.getVmFactory();
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = FlutterError + 115;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory daggerViewModelFactoryColorUtils = ColorUtils();
                int i4 = IsEnabledMessageCompanion + 13;
                FlutterError = i4 % 128;
                if (i4 % 2 != 0) {
                    return daggerViewModelFactoryColorUtils;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        PixWithdrawSearchActivity pixWithdrawSearchActivity = (PixWithdrawSearchActivity) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 113;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        PixWithdrawSearchViewModel pixWithdrawSearchViewModelFlutterError = pixWithdrawSearchActivity.FlutterError();
        int i4 = ToggleMessageCompanion + 25;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return pixWithdrawSearchViewModelFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Navigator getNavigator() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 61;
        Messages_gKt = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            throw null;
        }
        Navigator navigator = this.navigator;
        if (navigator == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i4 = i2 + 53;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return navigator;
        }
        obj.hashCode();
        throw null;
    }

    /* JADX INFO: renamed from: br.com.xpinc.pix.withdraw.search.domain.presentation.PixWithdrawSearchActivity$Companion_, reason: from kotlin metadata */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/pix/withdraw/search/domain/presentation/PixWithdrawSearchActivity$Companion_;", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/IntentResolver;", "Lbr/com/xpinc/finance/navigations/model/pix/ToPixWithdrawSearch;", "<init>", "()V", "Landroid/content/Context;", "p0", "p1", "Landroid/content/Intent;", "ColorUtilsCompanion", "(Landroid/content/Context;Lbr/com/xpinc/finance/navigations/model/pix/ToPixWithdrawSearch;)Landroid/content/Intent;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion implements IntentResolver<ToPixWithdrawSearch> {
        private static int ColorUtils = 1;
        private static int FlutterError;

        private Companion() {
        }

        @Override // br.com.xpinc.mobile.commons.navigation.internal.domain.model.IntentResolver
        public final /* synthetic */ Intent ColorUtilsCompanion(Context context, NavDirection navDirection) {
            int i = 2 % 2;
            int i2 = FlutterError + 83;
            ColorUtils = i2 % 128;
            ToPixWithdrawSearch toPixWithdrawSearch = (ToPixWithdrawSearch) navDirection;
            if (i2 % 2 != 0) {
                return ColorUtilsCompanion(context, toPixWithdrawSearch);
            }
            ColorUtilsCompanion(context, toPixWithdrawSearch);
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static Intent ColorUtilsCompanion(Context p0, ToPixWithdrawSearch p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Intent intent = new Intent(p0, (Class<?>) PixWithdrawSearchActivity.class);
            int i2 = ColorUtils + 79;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                return intent;
            }
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        ToggleMessage = 0;
        IsEnabledMessage();
        FlutterError = new KProperty[]{Reflection.property1(new PropertyReference1Impl(PixWithdrawSearchActivity.class, "vm", "getVm()Lbr/com/xpinc/pix/withdraw/search/domain/presentation/PixWithdrawSearchViewModel;", 0))};
        INSTANCE = new Companion(null);
        int i = ArtificialStackFrames + 3;
        ToggleMessage = i % 128;
        int i2 = i % 2;
    }

    private final PixWithdrawSearchViewModel FlutterError() {
        ViewModelDelegate viewModelDelegate;
        PixWithdrawSearchActivity pixWithdrawSearchActivity;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = Messages_gKt + 103;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            viewModelDelegate = this.IsEnabledMessageCompanion;
            pixWithdrawSearchActivity = this;
            kProperty = FlutterError[0];
        } else {
            viewModelDelegate = this.IsEnabledMessageCompanion;
            pixWithdrawSearchActivity = this;
            kProperty = FlutterError[0];
        }
        PixWithdrawSearchViewModel pixWithdrawSearchViewModel = (PixWithdrawSearchViewModel) viewModelDelegate.FlutterError(pixWithdrawSearchActivity, kProperty);
        int i3 = Messages_gKt + 3;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 8 / 0;
        }
        return pixWithdrawSearchViewModel;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x003a  */
    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onCreate(android.os.Bundle r5) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.pix.withdraw.search.domain.presentation.PixWithdrawSearchActivity.Messages_gKt
            int r1 = r1 + 69
            int r2 = r1 % 128
            br.com.xpinc.pix.withdraw.search.domain.presentation.PixWithdrawSearchActivity.ToggleMessageCompanion = r2
            int r1 = r1 % r0
            r2 = 0
            java.lang.String r3 = ""
            if (r1 == 0) goto L28
            super.onCreate(r5)
            r5 = r4
            android.app.Activity r5 = (android.app.Activity) r5
            int r1 = br.com.xpinc.pix.withdraw.R.layout.IsEnabledMessage
            androidx.databinding.ViewDataBinding r5 = androidx.databinding.DataBindingUtil.setContentView(r5, r1)
            br.com.xpinc.pix.withdraw.databinding.ActivityPixWithdrawSearchBinding r5 = (br.com.xpinc.pix.withdraw.databinding.ActivityPixWithdrawSearchBinding) r5
            r4.ColorUtilsCompanion = r5
            r1 = 11
            int r1 = r1 / 0
            if (r5 != 0) goto L47
            goto L3a
        L28:
            super.onCreate(r5)
            r5 = r4
            android.app.Activity r5 = (android.app.Activity) r5
            int r1 = br.com.xpinc.pix.withdraw.R.layout.IsEnabledMessage
            androidx.databinding.ViewDataBinding r5 = androidx.databinding.DataBindingUtil.setContentView(r5, r1)
            br.com.xpinc.pix.withdraw.databinding.ActivityPixWithdrawSearchBinding r5 = (br.com.xpinc.pix.withdraw.databinding.ActivityPixWithdrawSearchBinding) r5
            r4.ColorUtilsCompanion = r5
            if (r5 != 0) goto L47
        L3a:
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            int r5 = br.com.xpinc.pix.withdraw.search.domain.presentation.PixWithdrawSearchActivity.Messages_gKt
            int r5 = r5 + 97
            int r1 = r5 % 128
            br.com.xpinc.pix.withdraw.search.domain.presentation.PixWithdrawSearchActivity.ToggleMessageCompanion = r1
            int r5 = r5 % r0
            r5 = r2
        L47:
            r1 = r4
            androidx.lifecycle.LifecycleOwner r1 = (androidx.view.LifecycleOwner) r1
            r5.setLifecycleOwner(r1)
            br.com.xpinc.pix.withdraw.databinding.ActivityPixWithdrawSearchBinding r5 = r4.ColorUtilsCompanion
            if (r5 != 0) goto L5e
            int r5 = br.com.xpinc.pix.withdraw.search.domain.presentation.PixWithdrawSearchActivity.ToggleMessageCompanion
            int r5 = r5 + 95
            int r1 = r5 % 128
            br.com.xpinc.pix.withdraw.search.domain.presentation.PixWithdrawSearchActivity.Messages_gKt = r1
            int r5 = r5 % r0
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            goto L5f
        L5e:
            r2 = r5
        L5f:
            br.com.xpinc.pix.withdraw.search.domain.presentation.PixWithdrawSearchViewModel r5 = r4.FlutterError()
            r2.IsEnabledMessageCompanion(r5)
            r4.ColorUtils()
            r4.ColorUtilsCompanion()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pix.withdraw.search.domain.presentation.PixWithdrawSearchActivity.onCreate(android.os.Bundle):void");
    }

    private final void ColorUtilsCompanion() {
        int i = 2 % 2;
        FlutterError().WakelockPlusApiCompanion().observe(this, new PixWithdrawSearchActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.pix.withdraw.search.domain.presentation.PixWithdrawSearchActivity$$ExternalSyntheticLambda0
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 59;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessageCompanion = PixWithdrawSearchActivity.IsEnabledMessageCompanion(this.IsEnabledMessage, (NavDirection) obj);
                int i5 = IsEnabledMessageCompanion + 117;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    return unitIsEnabledMessageCompanion;
                }
                throw null;
            }
        }));
        int i2 = ToggleMessageCompanion + 79;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit FlutterError(PixWithdrawSearchActivity pixWithdrawSearchActivity, NavDirection navDirection) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 45;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(pixWithdrawSearchActivity, "");
            Intrinsics.checkNotNullParameter(navDirection, "");
            pixWithdrawSearchActivity.startActivity(pixWithdrawSearchActivity.getNavigator().IsEnabledMessageCompanion(pixWithdrawSearchActivity, navDirection));
            pixWithdrawSearchActivity.finish();
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(pixWithdrawSearchActivity, "");
        Intrinsics.checkNotNullParameter(navDirection, "");
        pixWithdrawSearchActivity.startActivity(pixWithdrawSearchActivity.getNavigator().IsEnabledMessageCompanion(pixWithdrawSearchActivity, navDirection));
        pixWithdrawSearchActivity.finish();
        int i3 = 26 / 0;
        return Unit.INSTANCE;
    }

    private final void ColorUtils() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 105;
        Messages_gKt = i2 % 128;
        ActivityPixWithdrawSearchBinding activityPixWithdrawSearchBinding = null;
        if (i2 % 2 == 0) {
            activityPixWithdrawSearchBinding.hashCode();
            throw null;
        }
        ActivityPixWithdrawSearchBinding activityPixWithdrawSearchBinding2 = this.ColorUtilsCompanion;
        if (activityPixWithdrawSearchBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityPixWithdrawSearchBinding2 = null;
        }
        SomaToolbar somaToolbar = activityPixWithdrawSearchBinding2.WakelockPlusApiCompanion;
        Intrinsics.checkNotNullExpressionValue(somaToolbar, "");
        ToolbarExtKt.FlutterError(somaToolbar, this, getString(R.string.ColorUtilsCompanion), false, null, null, 28);
        ActivityPixWithdrawSearchBinding activityPixWithdrawSearchBinding3 = this.ColorUtilsCompanion;
        if (activityPixWithdrawSearchBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i3 = ToggleMessageCompanion + 43;
            Messages_gKt = i3 % 128;
            int i4 = i3 % 2;
        } else {
            activityPixWithdrawSearchBinding = activityPixWithdrawSearchBinding3;
        }
        SomaEditText somaEditText = activityPixWithdrawSearchBinding.Messages_gKt;
        Intrinsics.checkNotNullExpressionValue(somaEditText, "");
        somaEditText.addTextChangedListener(new TextWatcher() { // from class: br.com.xpinc.pix.withdraw.search.domain.presentation.PixWithdrawSearchActivity$setupUi$$inlined$doOnTextChanged$1
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence p0, int p1, int p2, int p3) {
                int i5 = 2 % 2;
                int i6 = IsEnabledMessage + 51;
                IsEnabledMessageCompanion = i6 % 128;
                int i7 = i6 % 2;
                Object[] objArr = {this.ColorUtils};
                ((PixWithdrawSearchViewModel) PixWithdrawSearchActivity.FlutterError(BuildConfig.ColorUtilsCompanion(), -1640860350, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), 1640860350, objArr)).FlutterError(String.valueOf(p0));
                int i8 = IsEnabledMessageCompanion + 61;
                IsEnabledMessage = i8 % 128;
                if (i8 % 2 != 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence p0, int p1, int p2, int p3) {
                int i5 = 2 % 2;
                int i6 = IsEnabledMessageCompanion + 67;
                IsEnabledMessage = i6 % 128;
                int i7 = i6 % 2;
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable p0) {
                int i5 = 2 % 2;
                int i6 = IsEnabledMessage + 63;
                IsEnabledMessageCompanion = i6 % 128;
                int i7 = i6 % 2;
            }
        });
    }

    private static void b(int i, char[] cArr, Object[] objArr) throws Throwable {
        int i2;
        int i3;
        int i4 = 2;
        int i5 = 2 % 2;
        WakelockPlusApiCompanionExternalSyntheticLambda1 wakelockPlusApiCompanionExternalSyntheticLambda1 = new WakelockPlusApiCompanionExternalSyntheticLambda1();
        char[] cArr2 = new char[cArr.length];
        int i6 = 0;
        wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion = 0;
        char[] cArr3 = new char[2];
        while (wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion < cArr.length) {
            int i7 = $10 + 23;
            $11 = i7 % 128;
            int i8 = 58224;
            if (i7 % i4 == 0) {
                cArr3[1] = cArr[wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion];
                cArr3[1] = cArr[wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion];
                i2 = 1;
            } else {
                cArr3[i6] = cArr[wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion];
                cArr3[1] = cArr[wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion + 1];
                i2 = i6;
            }
            while (i2 < 16) {
                int i9 = $11 + 43;
                $10 = i9 % 128;
                int i10 = i9 % i4;
                char c = cArr3[1];
                char c2 = cArr3[i6];
                int i11 = (c2 + i8) ^ ((c2 << 4) + ((char) (((long) WakelockPlusApiCompanion) ^ 4302155562274205189L)));
                int i12 = c2 >>> 5;
                try {
                    Object[] objArr2 = new Object[4];
                    objArr2[3] = Integer.valueOf(WakelockPlusApi);
                    objArr2[i4] = Integer.valueOf(i12);
                    objArr2[1] = Integer.valueOf(i11);
                    objArr2[i6] = Integer.valueOf(c);
                    Object objColorUtils = ICustomTabsService.ColorUtils(-482195779);
                    if (objColorUtils == null) {
                        char c3 = (char) (1 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)));
                        int modifierMetaStateMask = 906 - ((byte) KeyEvent.getModifierMetaStateMask());
                        int mode = 37 - View.MeasureSpec.getMode(i6);
                        byte b = (byte) i6;
                        byte b2 = b;
                        String str$$e = $$e(b, b2, b2);
                        Class[] clsArr = new Class[4];
                        clsArr[i6] = Integer.TYPE;
                        clsArr[1] = Integer.TYPE;
                        clsArr[2] = Integer.TYPE;
                        clsArr[3] = Integer.TYPE;
                        objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(c3, modifierMetaStateMask, mode, 418503545, false, str$$e, clsArr);
                    }
                    char cCharValue = ((Character) ((Method) objColorUtils).invoke(null, objArr2)).charValue();
                    cArr3[1] = cCharValue;
                    char[] cArr4 = cArr3;
                    Object[] objArr3 = {Integer.valueOf(cArr3[i6]), Integer.valueOf((cCharValue + i8) ^ ((cCharValue << 4) + ((char) (((long) IsEnabledMessage) ^ 4302155562274205189L)))), Integer.valueOf(cCharValue >>> 5), Integer.valueOf(ColorUtils)};
                    Object objColorUtils2 = ICustomTabsService.ColorUtils(-482195779);
                    if (objColorUtils2 == null) {
                        byte b3 = (byte) 0;
                        byte b4 = b3;
                        objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), (ViewConfiguration.getWindowTouchSlop() >> 8) + 907, 36 - TextUtils.indexOf((CharSequence) "", '0'), 418503545, false, $$e(b3, b4, b4), new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE});
                    }
                    cArr4[0] = ((Character) ((Method) objColorUtils2).invoke(null, objArr3)).charValue();
                    i8 -= 40503;
                    i2++;
                    cArr3 = cArr4;
                    i4 = 2;
                    i6 = 0;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }
            char[] cArr5 = cArr3;
            cArr2[wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion] = cArr5[0];
            cArr2[wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion + 1] = cArr5[1];
            Object[] objArr4 = {wakelockPlusApiCompanionExternalSyntheticLambda1, wakelockPlusApiCompanionExternalSyntheticLambda1};
            Object objColorUtils3 = ICustomTabsService.ColorUtils(2009783849);
            if (objColorUtils3 == null) {
                i3 = 2;
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), 46 - TextUtils.indexOf((CharSequence) "", '0', 0, 0), 28 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), -1938209811, false, "l", new Class[]{Object.class, Object.class});
            } else {
                i3 = 2;
            }
            ((Method) objColorUtils3).invoke(null, objArr4);
            i4 = i3;
            cArr3 = cArr5;
            i6 = 0;
        }
        objArr[0] = new String(cArr2, 0, i);
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        int i = 2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        int i2 = 0;
        if (objColorUtils == null) {
            char cBlue = (char) Color.blue(0);
            int iMyPid = (Process.myPid() >> 22) + 872;
            int size = View.MeasureSpec.getSize(0) + 35;
            Object[] objArr2 = new Object[1];
            a(r1[11], r1[15], (byte) (-$$a[18]), objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(cBlue, iMyPid, size, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b(Color.red(0) + 22, new char[]{1066, 1815, 30925, 55375, 48411, 52665, 38471, 35613, 49317, 51679, 8766, 65330, 50776, 59578, 63993, 39429, 6588, 23278, 51953, 4381, 16603, 7953}, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.st_share_sheet_screenshot_via).substring(13, 14).length() + 14, new char[]{12150, 55928, 13193, 26009, 33491, 30200, 23400, 57492, 786, 48853, 23372, 56974, 8118, 24944, 34128, 41849}, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char jumpTapTimeout = (char) (ViewConfiguration.getJumpTapTimeout() >> 16);
            int iRgb = Color.rgb(0, 0, 0) + 16778088;
            int i3 = 36 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1));
            byte[] bArr = $$a;
            Object[] objArr5 = new Object[1];
            a((byte) (-bArr[12]), (byte) (-bArr[23]), bArr[15], objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(jumpTapTimeout, iRgb, i3, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            int i4 = Messages_gKt + 121;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char offsetBefore = (char) TextUtils.getOffsetBefore("", 0);
                int packedPositionType = ExpandableListView.getPackedPositionType(0L) + 872;
                int i6 = (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 35;
                byte b = (byte) ($$b & 176);
                byte[] bArr2 = $$a;
                byte b2 = bArr2[24];
                byte b3 = bArr2[8];
                Object[] objArr6 = new Object[1];
                a(b, b2, b3, objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(offsetBefore, packedPositionType, i6, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i7 = ((int[]) objArr7[2])[0];
            int i8 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int iIdentityHashCode = System.identityHashCode(this);
            int i9 = ~iIdentityHashCode;
            int i10 = (-772642228) + (((~((-1030255163) | iIdentityHashCode)) | (~((-125335371) | i9))) * (-370)) + (((~(iIdentityHashCode | (-125335371))) | (~((-1030255163) | i9)) | (-1064859515)) * (-370)) + 141711130;
            int i11 = (i10 << 13) ^ i10;
            int i12 = i11 ^ (i11 >>> 17);
            ((int[]) objArr[0])[0] = i12 ^ (i12 << 5);
        } else {
            Object[] objArr8 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 19, new char[]{14366, 26362, 40376, 39973, 18308, 20372, 1066, 1815, 63893, 3379, 46535, 27824, 20152, 52522, 21685, 29213}, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_time_picker_hour_suffix).substring(0, 4).length() + 12, new char[]{63994, 64110, 61626, 30313, 49816, 10098, 31453, 58844, 10831, 21241, 54317, 34369, 32677, 35868, 806, 37186}, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {1843111760};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) TextUtils.getTrimmedLength(""), TextUtils.lastIndexOf("", '0', 0, 0) + 1189, KeyEvent.normalizeMetaState(0) + 33, 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, -997259552, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char c = (char) ((-1) - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)));
                    int iIndexOf = TextUtils.indexOf((CharSequence) "", '0') + 873;
                    int iAlpha = Color.alpha(0) + 35;
                    byte b4 = (byte) ($$b & 176);
                    byte[] bArr3 = $$a;
                    Object[] objArr12 = new Object[1];
                    a(b4, bArr3[24], bArr3[8], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(c, iIndexOf, iAlpha, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (ViewConfiguration.getEdgeSlop() >> 16), TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 1091, ImageFormat.getBitsPerPixel(0) + 53), Boolean.TYPE});
                }
                objArr = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char cMyTid = (char) (Process.myTid() >> 22);
                    int bitsPerPixel = ImageFormat.getBitsPerPixel(0) + 873;
                    int mode = View.MeasureSpec.getMode(0) + 35;
                    byte b5 = (byte) ($$b & 176);
                    byte[] bArr4 = $$a;
                    Object[] objArr13 = new Object[1];
                    a(b5, bArr4[24], bArr4[8], objArr13);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(cMyTid, bitsPerPixel, mode, 1224434860, false, (String) objArr13[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr);
                try {
                    Object[] objArr14 = new Object[1];
                    b(21 - ExpandableListView.getPackedPositionChild(0L), new char[]{1066, 1815, 30925, 55375, 48411, 52665, 38471, 35613, 49317, 51679, 8766, 65330, 50776, 59578, 63993, 39429, 6588, 23278, 51953, 4381, 16603, 7953}, objArr14);
                    Class<?> cls3 = Class.forName((String) objArr14[0]);
                    Object[] objArr15 = new Object[1];
                    b(16 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), new char[]{12150, 55928, 13193, 26009, 33491, 30200, 23400, 57492, 786, 48853, 23372, 56974, 8118, 24944, 34128, 41849}, objArr15);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr15[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char c2 = (char) (1 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)));
                        int minimumFlingVelocity = 872 - (ViewConfiguration.getMinimumFlingVelocity() >> 16);
                        int iRgb2 = Color.rgb(0, 0, 0) + 16777251;
                        byte[] bArr5 = $$a;
                        Object[] objArr16 = new Object[1];
                        a((byte) (-bArr5[12]), (byte) (-bArr5[23]), bArr5[15], objArr16);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(c2, minimumFlingVelocity, iRgb2, -1719256914, false, (String) objArr16[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char keyRepeatDelay = (char) (ViewConfiguration.getKeyRepeatDelay() >> 16);
                        int size2 = 872 - View.MeasureSpec.getSize(0);
                        int windowTouchSlop = (ViewConfiguration.getWindowTouchSlop() >> 8) + 35;
                        Object[] objArr17 = new Object[1];
                        a(r7[11], r7[15], (byte) (-$$a[18]), objArr17);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(keyRepeatDelay, size2, windowTouchSlop, 573025130, false, (String) objArr17[0], null);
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
        if (((int[]) objArr[2])[0] != ((int[]) objArr[3])[0]) {
            ArrayList arrayList = new ArrayList();
            String[] strArr2 = (String[]) objArr[1];
            if (strArr2 != null) {
                while (i2 < strArr2.length) {
                    int i13 = ToggleMessageCompanion + 59;
                    Messages_gKt = i13 % 128;
                    int i14 = i13 % 2;
                    arrayList.add(strArr2[i2]);
                    i2++;
                    int i15 = ToggleMessageCompanion + 53;
                    Messages_gKt = i15 % 128;
                    int i16 = i15 % 2;
                }
            }
            throw null;
        }
        int i17 = ToggleMessageCompanion + 69;
        Messages_gKt = i17 % 128;
        int i18 = i17 % 2;
        Object[] objArr18 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i19 = ((int[]) objArr[0])[0];
        int i20 = ((int[]) objArr[2])[0];
        int i21 = ((int[]) objArr[3])[0];
        String[] strArr3 = (String[]) objArr[1];
        int iCodePointAt = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.preference_copied).substring(0, 11).codePointAt(9) + 220518090;
        int i22 = i19 + 1908815520 + (((~((-276765407) | iCodePointAt)) | 274795142) * 345) + (((~((-276765407) | (~iCodePointAt))) | 604029984) * 345) + ((~(iCodePointAt | (-274795143))) * 345);
        int i23 = (i22 << 13) ^ i22;
        int i24 = i23 ^ (i23 >>> 17);
        ((int[]) objArr18[0])[0] = i24 ^ (i24 << 5);
        int i25 = ToggleMessageCompanion + 75;
        Messages_gKt = i25 % 128;
        int i26 = i25 % 2;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        PixWithdrawSearchActivity pixWithdrawSearchActivity = (PixWithdrawSearchActivity) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 25;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        super.onResume();
        if (i3 == 0) {
            throw null;
        }
        int i4 = ToggleMessageCompanion + 65;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    static void IsEnabledMessage() {
        IsEnabledMessage = (char) 50506;
        ColorUtils = (char) 62685;
        WakelockPlusApiCompanion = (char) 27686;
        WakelockPlusApi = (char) 55083;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 51;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        if (i3 == 0) {
            int i4 = 89 / 0;
        }
        int i5 = Messages_gKt + 3;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        int iColorUtilsCompanion = BuildConfig.ColorUtilsCompanion();
        FlutterError(1752401899 + ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.st_desc_imagecta).substring(5, 6).codePointAt(0), 1327348065, BuildConfig.ColorUtilsCompanion(), SomaCardService$$ExternalSyntheticLambda4.ColorUtils(), iColorUtilsCompanion, -1327348064, new Object[]{this});
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 73;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        int i4 = ToggleMessageCompanion + 85;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setNavigator(Navigator navigator) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 93;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(navigator, "");
        this.navigator = navigator;
        if (i3 == 0) {
            throw null;
        }
        int i4 = ToggleMessageCompanion + 5;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    public static final /* synthetic */ PixWithdrawSearchViewModel IsEnabledMessageCompanion(PixWithdrawSearchActivity pixWithdrawSearchActivity) {
        Object[] objArr = {pixWithdrawSearchActivity};
        return (PixWithdrawSearchViewModel) FlutterError(BuildConfig.ColorUtilsCompanion(), -1640860350, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), 1640860350, objArr);
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(PixWithdrawSearchActivity pixWithdrawSearchActivity, NavDirection navDirection) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 43;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(pixWithdrawSearchActivity, navDirection);
        int i4 = Messages_gKt + 29;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unitFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
