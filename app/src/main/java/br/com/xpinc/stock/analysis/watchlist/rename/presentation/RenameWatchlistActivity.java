package br.com.xpinc.stock.analysis.watchlist.rename.presentation;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.media.AudioManager;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import br.com.xp.signature.screen.presentation.ElectronicSignaturePresenter$$ExternalSyntheticLambda7;
import br.com.xpinc.commons.shared.viewmodel.SafeObserver;
import br.com.xpinc.mobile.commons.base.BaseMvvmActivity;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.ViewModelDelegate;
import br.com.xpinc.stock.analysis.R;
import br.com.xpinc.stock.analysis.databinding.ActivityRenameTradeListBinding;
import br.com.xpinc.stock.analysis.watchlist.rename.presentation.RenameButtonState;
import br.com.xpinc.stock.analysis.watchlist.rename.presentation.RenameWatchlistViewModelState;
import br.com.xpinc.stock.widget.xpviewcomponents.XPSnackBar;
import br.com.xpinc.stock.widget.xpviewcomponents.XPSnackBarKt;
import br.com.xpinc.stock.widget.xpviewcomponents.extensions.SomaToolbarExtensionsKt;
import com.appsamurai.storyly.exoplayer2.common.util.MimeTypes;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.dynatrace.android.callback.Callback;
import com.google.android.gms.internal.gtm.zzqq;
import com.google.common.base.Ascii;
import com.xpinc.soma.toolbar.SomaToolbar;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import o.ICustomTabsService;
import o.WakelockPlusApiCompanioncodec2;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0003R\u001b\u0010\u0013\u001a\u00020\u00118GX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0016\u001a\u00020\u00158\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/rename/presentation/RenameWatchlistActivity;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmActivity;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/MenuItem;", "item", "", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "FlutterError", "IsEnabledMessageCompanion", "ColorUtils", "Lbr/com/xpinc/stock/analysis/watchlist/rename/presentation/RenameWatchlistViewModel;", "Lbr/com/xpinc/mobile/commons/base/ViewModelDelegate;", "ColorUtilsCompanion", "()Lbr/com/xpinc/stock/analysis/watchlist/rename/presentation/RenameWatchlistViewModel;", "Lbr/com/xpinc/stock/analysis/databinding/ActivityRenameTradeListBinding;", "IsEnabledMessage", "Lbr/com/xpinc/stock/analysis/databinding/ActivityRenameTradeListBinding;", "Companion_"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RenameWatchlistActivity extends BaseMvvmActivity {
    private static char[] ColorUtils;
    static final /* synthetic */ KProperty<Object>[] ColorUtilsCompanion;

    /* JADX INFO: renamed from: Companion_, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int IsEnabledMessageCompanion;
    private static boolean Messages_gKt;
    private static boolean WakelockPlusApiCompanion;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final ViewModelDelegate ColorUtilsCompanion;
    private ActivityRenameTradeListBinding IsEnabledMessage;
    private static final byte[] $$c = {38, 68, 73, 54};
    private static final int $$d = 142;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {118, 116, 82, -64, -42, 46, -41, Ascii.CR, -1, -10, 7, 1, Ascii.ETB, -24, -14, 0, Ascii.DC2, -6, 2, 34, -44, 2, -3, Ascii.SI, -13, 5, -6, 1, -44, 3, -3, -3, Ascii.GS, -31, Ascii.VT, -3, -7, -38, -9, 1, 0, Ascii.SI, -13, 45, -45, 0, 3, -3};
    private static final int $$b = 69;
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 1;

    private static String $$e(byte b, int i, int i2) {
        int i3 = i2 + 4;
        byte[] bArr = $$c;
        int i4 = (i * 4) + 117;
        int i5 = b * 3;
        byte[] bArr2 = new byte[i5 + 1];
        int i6 = -1;
        if (bArr == null) {
            i4 = (-i4) + i5;
            i3 = i3;
            i6 = -1;
        }
        while (true) {
            int i7 = i6 + 1;
            bArr2[i7] = (byte) i4;
            if (i7 == i5) {
                return new String(bArr2, 0);
            }
            int i8 = i3 + 1;
            i4 = (-bArr[i8]) + i4;
            i3 = i8;
            i6 = i7;
        }
    }

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i5;
        int i8 = ~i2;
        int i9 = ~(i7 | i8);
        int i10 = ~i4;
        int i11 = ~(i8 | i10);
        int i12 = i9 | i11;
        int i13 = (~(i4 | i8 | i5)) | (~(i7 | i2)) | (~(i10 | i7));
        int i14 = i5 + i2 + i + ((-1336646162) * i6) + (1706069763 * i3);
        int i15 = i14 * i14;
        int i16 = ((i5 * (-1709230891)) - 203685888) + ((-1709230891) * i2) + ((-1137600936) * i12) + (568800468 * i11) + ((-568800468) * i13) + (2016935936 * i) + ((-602931200) * i6) + ((-1331167232) * i3) + ((-1604583424) * i15);
        int i17 = ((i5 * 112646815) - 831444653) + (i2 * 112646815) + (i12 * 520) + (i11 * (-260)) + (i13 * 260) + (i * 112647075) + (i6 * (-2078048118)) + (i3 * (-2015059991)) + (i15 * (-829161472));
        int i18 = i16 + (i17 * i17 * (-1266417664));
        if (i18 != 1) {
            return i18 != 2 ? FlutterError(objArr) : IsEnabledMessageCompanion(objArr);
        }
        RenameWatchlistActivity renameWatchlistActivity = (RenameWatchlistActivity) objArr[0];
        RenameButtonState renameButtonState = (RenameButtonState) objArr[1];
        int i19 = 2 % 2;
        int i20 = WakelockPlusApi + 57;
        ToggleMessageCompanion = i20 % 128;
        int i21 = i20 % 2;
        Intrinsics.checkNotNullParameter(renameWatchlistActivity, "");
        if (!(renameButtonState instanceof RenameButtonState.Loading)) {
            throw new NoWhenBranchMatchedException();
        }
        int i22 = ToggleMessageCompanion + 61;
        WakelockPlusApi = i22 % 128;
        int i23 = i22 % 2;
        ActivityRenameTradeListBinding activityRenameTradeListBinding = renameWatchlistActivity.IsEnabledMessage;
        if (activityRenameTradeListBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityRenameTradeListBinding = null;
        }
        activityRenameTradeListBinding.ColorUtils.setLoading(((RenameButtonState.Loading) renameButtonState).IsEnabledMessageCompanion());
        Unit unit = Unit.INSTANCE;
        int i24 = WakelockPlusApi + 31;
        ToggleMessageCompanion = i24 % 128;
        int i25 = i24 % 2;
        return unit;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(byte r6, int r7, byte r8, java.lang.Object[] r9) {
        /*
            int r6 = r6 * 3
            int r6 = 73 - r6
            byte[] r0 = br.com.xpinc.stock.analysis.watchlist.rename.presentation.RenameWatchlistActivity.$$a
            int r8 = r8 * 3
            int r8 = r8 + 4
            int r1 = 25 - r7
            byte[] r1 = new byte[r1]
            int r7 = 24 - r7
            r2 = 0
            if (r0 != 0) goto L17
            r4 = r7
            r6 = r8
            r3 = r2
            goto L2c
        L17:
            r3 = r2
        L18:
            byte r4 = (byte) r6
            r1[r3] = r4
            if (r3 != r7) goto L25
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L25:
            int r3 = r3 + 1
            r4 = r0[r8]
            r5 = r8
            r8 = r6
            r6 = r5
        L2c:
            int r4 = -r4
            int r8 = r8 + r4
            int r6 = r6 + 1
            r5 = r8
            r8 = r6
            r6 = r5
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.watchlist.rename.presentation.RenameWatchlistActivity.a(byte, int, byte, java.lang.Object[]):void");
    }

    public RenameWatchlistActivity() {
        final RenameWatchlistActivity renameWatchlistActivity = this;
        this.ColorUtilsCompanion = new ViewModelDelegate(Reflection.getOrCreateKotlinClass(RenameWatchlistViewModel.class), renameWatchlistActivity, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.stock.analysis.watchlist.rename.presentation.RenameWatchlistActivity$special$$inlined$appViewModel$1
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            private DaggerViewModelFactory ColorUtils() {
                int i = 2 % 2;
                int i2 = FlutterError + 81;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory vmFactory = renameWatchlistActivity.getVmFactory();
                int i4 = IsEnabledMessage + 1;
                FlutterError = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 50 / 0;
                }
                return vmFactory;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 119;
                FlutterError = i2 % 128;
                if (i2 % 2 == 0) {
                    ColorUtils();
                    throw null;
                }
                DaggerViewModelFactory daggerViewModelFactoryColorUtils = ColorUtils();
                int i3 = FlutterError + 77;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    int i4 = 13 / 0;
                }
                return daggerViewModelFactoryColorUtils;
            }
        });
    }

    /* JADX INFO: renamed from: br.com.xpinc.stock.analysis.watchlist.rename.presentation.RenameWatchlistActivity$Companion_, reason: from kotlin metadata */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/rename/presentation/RenameWatchlistActivity$Companion_;", "", "<init>", "()V", "Landroid/content/Context;", "p0", "", "p1", "p2", "Landroid/content/Intent;", "IsEnabledMessageCompanion", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;

        private Companion() {
        }

        public static Intent IsEnabledMessageCompanion(Context p0, String p1, String p2) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Intrinsics.checkNotNullParameter(p2, "");
            Intent intent = new Intent(p0, (Class<?>) RenameWatchlistActivity.class);
            intent.putExtra("watchlist_input_name", p1);
            intent.putExtra("watchlist_input_description", p2);
            int i2 = IsEnabledMessage + 119;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return intent;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
        IsEnabledMessage();
        ColorUtilsCompanion = new KProperty[]{Reflection.property1(new PropertyReference1Impl(RenameWatchlistActivity.class, "vm", "getVm()Lbr/com/xpinc/stock/analysis/watchlist/rename/presentation/RenameWatchlistViewModel;", 0))};
        INSTANCE = new Companion(null);
        int i = ToggleMessage + 5;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i % 128;
        int i2 = i % 2;
    }

    private RenameWatchlistViewModel ColorUtilsCompanion() {
        ViewModelDelegate viewModelDelegate;
        RenameWatchlistActivity renameWatchlistActivity;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 89;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            viewModelDelegate = this.ColorUtilsCompanion;
            renameWatchlistActivity = this;
            kProperty = ColorUtilsCompanion[1];
        } else {
            viewModelDelegate = this.ColorUtilsCompanion;
            renameWatchlistActivity = this;
            kProperty = ColorUtilsCompanion[0];
        }
        RenameWatchlistViewModel renameWatchlistViewModel = (RenameWatchlistViewModel) viewModelDelegate.FlutterError(renameWatchlistActivity, kProperty);
        int i3 = WakelockPlusApi + 105;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return renameWatchlistViewModel;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle p0) {
        int i = 2 % 2;
        super.onCreate(p0);
        this.IsEnabledMessage = (ActivityRenameTradeListBinding) DataBindingUtil.setContentView(this, R.layout.FlutterError);
        getLifecycle().addObserver(ColorUtilsCompanion());
        ActivityRenameTradeListBinding activityRenameTradeListBinding = this.IsEnabledMessage;
        if (activityRenameTradeListBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i2 = ToggleMessageCompanion + 69;
            WakelockPlusApi = i2 % 128;
            int i3 = i2 % 2;
            activityRenameTradeListBinding = null;
        }
        activityRenameTradeListBinding.setLifecycleOwner(this);
        ActivityRenameTradeListBinding activityRenameTradeListBinding2 = this.IsEnabledMessage;
        if (activityRenameTradeListBinding2 == null) {
            int i4 = ToggleMessageCompanion + 51;
            WakelockPlusApi = i4 % 128;
            if (i4 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityRenameTradeListBinding2 = null;
        }
        activityRenameTradeListBinding2.ColorUtilsCompanion(ColorUtilsCompanion());
        ActivityRenameTradeListBinding activityRenameTradeListBinding3 = this.IsEnabledMessage;
        if (activityRenameTradeListBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityRenameTradeListBinding3 = null;
        }
        SomaToolbar somaToolbar = activityRenameTradeListBinding3.ToggleMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(somaToolbar, "");
        String string = getResources().getString(R.string._CREATION);
        Intrinsics.checkNotNullExpressionValue(string, "");
        SomaToolbarExtensionsKt.FlutterError(somaToolbar, this, string, false, 4);
        IsEnabledMessageCompanion();
        ColorUtilsCompanion(zzqq.ColorUtilsCompanion(), -894712604, zzqq.ColorUtilsCompanion(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 1500196982, 894712606, zzqq.ColorUtilsCompanion(), new Object[]{this});
        FlutterError();
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem item) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 65;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(item, "");
        if (item.getItemId() == 16908332) {
            int i4 = ToggleMessageCompanion + 37;
            WakelockPlusApi = i4 % 128;
            if (i4 % 2 == 0) {
                finish();
                int i5 = 75 / 0;
            } else {
                finish();
            }
        }
        return super.onOptionsItemSelected(item);
    }

    private final void FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 17;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion().FlutterError(getIntent().getStringExtra("watchlist_input_name"));
            RenameWatchlistViewModel.IsEnabledMessage(310388183, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), -310388182, new Object[]{ColorUtilsCompanion(), getIntent().getStringExtra("watchlist_input_description")});
            int i3 = 2 / 0;
            return;
        }
        ColorUtilsCompanion().FlutterError(getIntent().getStringExtra("watchlist_input_name"));
        RenameWatchlistViewModel.IsEnabledMessage(310388183, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), -310388182, new Object[]{ColorUtilsCompanion(), getIntent().getStringExtra("watchlist_input_description")});
    }

    private static final Unit IsEnabledMessage(RenameWatchlistActivity renameWatchlistActivity, RenameWatchlistViewModelState renameWatchlistViewModelState) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 43;
        WakelockPlusApi = i2 % 128;
        ActivityRenameTradeListBinding activityRenameTradeListBinding = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(renameWatchlistActivity, "");
            boolean z = renameWatchlistViewModelState instanceof RenameWatchlistViewModelState.Success;
            activityRenameTradeListBinding.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(renameWatchlistActivity, "");
        if (renameWatchlistViewModelState instanceof RenameWatchlistViewModelState.Success) {
            Intent intent = new Intent();
            intent.putExtra("watchlist", ((RenameWatchlistViewModelState.Success) renameWatchlistViewModelState).ColorUtils());
            renameWatchlistActivity.setResult(-1, intent);
            renameWatchlistActivity.finish();
            int i3 = WakelockPlusApi + 99;
            ToggleMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
        } else {
            if (!Intrinsics.areEqual(renameWatchlistViewModelState, RenameWatchlistViewModelState.Failure.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            XPSnackBar xPSnackBar = XPSnackBar.INSTANCE;
            ActivityRenameTradeListBinding activityRenameTradeListBinding2 = renameWatchlistActivity.IsEnabledMessage;
            if (activityRenameTradeListBinding2 == null) {
                int i5 = WakelockPlusApi + 117;
                ToggleMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                activityRenameTradeListBinding = activityRenameTradeListBinding2;
            }
            ConstraintLayout constraintLayout = activityRenameTradeListBinding.IsEnabledMessageCompanion;
            String string = renameWatchlistActivity.getResources().getString(R.string.WakelockPlusApiCompanioncodec2);
            Intrinsics.checkNotNullExpressionValue(string, "");
            XPSnackBarKt.ColorUtils(xPSnackBar, constraintLayout, string);
        }
        return Unit.INSTANCE;
    }

    private static final Unit IsEnabledMessageCompanion(RenameWatchlistActivity renameWatchlistActivity, Boolean bool) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(renameWatchlistActivity, "");
        ActivityRenameTradeListBinding activityRenameTradeListBinding = renameWatchlistActivity.IsEnabledMessage;
        if (activityRenameTradeListBinding == null) {
            int i2 = WakelockPlusApi + 67;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityRenameTradeListBinding = null;
        }
        activityRenameTradeListBinding.ColorUtils.setEnabled(bool.booleanValue());
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApi + 37;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 39 / 0;
        }
        return unit;
    }

    private final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        RenameWatchlistActivity renameWatchlistActivity = this;
        ColorUtilsCompanion().IsEnabledMessage().observe(renameWatchlistActivity, new SafeObserver(new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.rename.presentation.RenameWatchlistActivity$$ExternalSyntheticLambda1
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 63;
                IsEnabledMessageCompanion = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 == 0) {
                    RenameWatchlistActivity.ColorUtils(this.FlutterError, (RenameWatchlistViewModelState) obj);
                    obj2.hashCode();
                    throw null;
                }
                Unit unitColorUtils = RenameWatchlistActivity.ColorUtils(this.FlutterError, (RenameWatchlistViewModelState) obj);
                int i4 = IsEnabledMessageCompanion + 49;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 == 0) {
                    return unitColorUtils;
                }
                obj2.hashCode();
                throw null;
            }
        }));
        ColorUtilsCompanion().IsEnabledMessageCompanion().observe(renameWatchlistActivity, new SafeObserver(new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.rename.presentation.RenameWatchlistActivity$$ExternalSyntheticLambda2
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 83;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    Object[] objArr = {this.ColorUtilsCompanion, (Boolean) obj};
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Object[] objArr2 = {this.ColorUtilsCompanion, (Boolean) obj};
                Unit unit = (Unit) RenameWatchlistActivity.ColorUtilsCompanion(zzqq.ColorUtilsCompanion(), -1277197916, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), 1277197916, zzqq.ColorUtilsCompanion(), objArr2);
                int i4 = IsEnabledMessageCompanion + 17;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 10 / 0;
                }
                return unit;
            }
        }));
        ColorUtilsCompanion().ColorUtilsCompanion().observe(renameWatchlistActivity, new SafeObserver(new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.rename.presentation.RenameWatchlistActivity$$ExternalSyntheticLambda3
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 9;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessageCompanion = RenameWatchlistActivity.IsEnabledMessageCompanion(this.ColorUtilsCompanion, (RenameButtonState) obj);
                int i5 = IsEnabledMessage + 15;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessageCompanion;
            }
        }));
        int i2 = ToggleMessageCompanion + 85;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object IsEnabledMessageCompanion(java.lang.Object[] r6) {
        /*
            r0 = 0
            r6 = r6[r0]
            br.com.xpinc.stock.analysis.watchlist.rename.presentation.RenameWatchlistActivity r6 = (br.com.xpinc.stock.analysis.watchlist.rename.presentation.RenameWatchlistActivity) r6
            r1 = 2
            int r2 = r1 % r1
            int r2 = br.com.xpinc.stock.analysis.watchlist.rename.presentation.RenameWatchlistActivity.ToggleMessageCompanion
            int r2 = r2 + 101
            int r3 = r2 % 128
            br.com.xpinc.stock.analysis.watchlist.rename.presentation.RenameWatchlistActivity.WakelockPlusApi = r3
            int r2 = r2 % r1
            r4 = 0
            if (r2 != 0) goto L1c
            br.com.xpinc.stock.analysis.databinding.ActivityRenameTradeListBinding r2 = r6.IsEnabledMessage
            r5 = 75
            int r5 = r5 / r0
            if (r2 != 0) goto L32
            goto L20
        L1c:
            br.com.xpinc.stock.analysis.databinding.ActivityRenameTradeListBinding r2 = r6.IsEnabledMessage
            if (r2 != 0) goto L32
        L20:
            int r3 = r3 + 13
            int r2 = r3 % 128
            br.com.xpinc.stock.analysis.watchlist.rename.presentation.RenameWatchlistActivity.ToggleMessageCompanion = r2
            int r3 = r3 % r1
            java.lang.String r2 = ""
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
            if (r3 == 0) goto L31
            r2 = 9
            int r2 = r2 / r0
        L31:
            r2 = r4
        L32:
            com.xpinc.soma.buttons.SomaLoadingButton r0 = r2.ColorUtils
            br.com.xpinc.stock.analysis.watchlist.rename.presentation.RenameWatchlistActivity$$ExternalSyntheticLambda0 r2 = new br.com.xpinc.stock.analysis.watchlist.rename.presentation.RenameWatchlistActivity$$ExternalSyntheticLambda0
            r2.<init>()
            r0.setOnClickListener(r2)
            int r6 = br.com.xpinc.stock.analysis.watchlist.rename.presentation.RenameWatchlistActivity.ToggleMessageCompanion
            int r6 = r6 + 67
            int r0 = r6 % 128
            br.com.xpinc.stock.analysis.watchlist.rename.presentation.RenameWatchlistActivity.WakelockPlusApi = r0
            int r6 = r6 % r1
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.watchlist.rename.presentation.RenameWatchlistActivity.IsEnabledMessageCompanion(java.lang.Object[]):java.lang.Object");
    }

    private static final void ColorUtils(RenameWatchlistActivity renameWatchlistActivity) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(renameWatchlistActivity, "");
        RenameWatchlistViewModel renameWatchlistViewModelColorUtilsCompanion = renameWatchlistActivity.ColorUtilsCompanion();
        ActivityRenameTradeListBinding activityRenameTradeListBinding = renameWatchlistActivity.IsEnabledMessage;
        if (activityRenameTradeListBinding == null) {
            int i2 = ToggleMessageCompanion + 87;
            WakelockPlusApi = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i3 == 0) {
                throw null;
            }
            activityRenameTradeListBinding = null;
        }
        renameWatchlistViewModelColorUtilsCompanion.IsEnabledMessage(activityRenameTradeListBinding.ColorUtils.getText().toString());
        int i4 = WakelockPlusApi + 81;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private static void b(int[] iArr, int i, byte[] bArr, char[] cArr, Object[] objArr) throws Throwable {
        char[] cArr2;
        int i2 = 2 % 2;
        WakelockPlusApiCompanioncodec2 wakelockPlusApiCompanioncodec2 = new WakelockPlusApiCompanioncodec2();
        char[] cArr3 = ColorUtils;
        long j = 0;
        if (cArr3 != null) {
            int length = cArr3.length;
            char[] cArr4 = new char[length];
            int i3 = $10 + 9;
            $11 = i3 % 128;
            int i4 = i3 % 2;
            int i5 = 0;
            while (i5 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr3[i5])};
                    Object objColorUtils = ICustomTabsService.ColorUtils(1327456273);
                    if (objColorUtils == null) {
                        objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) (Color.green(0) + 37382), (ViewConfiguration.getEdgeSlop() >> 16) + 2474, ExpandableListView.getPackedPositionType(j) + 42, -1263731243, false, TtmlNode.TAG_P, new Class[]{Integer.TYPE});
                    }
                    cArr4[i5] = ((Character) ((Method) objColorUtils).invoke(null, objArr2)).charValue();
                    i5++;
                    int i6 = $10 + 15;
                    $11 = i6 % 128;
                    int i7 = i6 % 2;
                    j = 0;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }
            cArr3 = cArr4;
        }
        Object[] objArr3 = {Integer.valueOf(IsEnabledMessageCompanion)};
        Object objColorUtils2 = ICustomTabsService.ColorUtils(-753343651);
        if (objColorUtils2 == null) {
            byte b = (byte) 0;
            byte b2 = b;
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) (TextUtils.indexOf("", "", 0, 0) + 1429), 574 - (Process.myTid() >> 22), (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 29, 682327705, false, $$e(b, b2, (byte) (b2 - 1)), new Class[]{Integer.TYPE});
        }
        int iIntValue = ((Integer) ((Method) objColorUtils2).invoke(null, objArr3)).intValue();
        if (Messages_gKt) {
            int i8 = $11 + 35;
            $10 = i8 % 128;
            if (i8 % 2 != 0) {
                wakelockPlusApiCompanioncodec2.IsEnabledMessage = bArr.length;
                cArr2 = new char[wakelockPlusApiCompanioncodec2.IsEnabledMessage];
                wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion = 1;
            } else {
                wakelockPlusApiCompanioncodec2.IsEnabledMessage = bArr.length;
                cArr2 = new char[wakelockPlusApiCompanioncodec2.IsEnabledMessage];
                wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion = 0;
            }
            while (wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion < wakelockPlusApiCompanioncodec2.IsEnabledMessage) {
                cArr2[wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] = (char) (cArr3[bArr[(wakelockPlusApiCompanioncodec2.IsEnabledMessage - 1) - wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] + i] - iIntValue);
                Object[] objArr4 = {wakelockPlusApiCompanioncodec2, wakelockPlusApiCompanioncodec2};
                Object objColorUtils3 = ICustomTabsService.ColorUtils(278207165);
                if (objColorUtils3 == null) {
                    objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) (46848 - Gravity.getAbsoluteGravity(0, 0)), 74 - Color.alpha(0), (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 30, -349796487, false, "y", new Class[]{Object.class, Object.class});
                }
                ((Method) objColorUtils3).invoke(null, objArr4);
            }
            objArr[0] = new String(cArr2);
            return;
        }
        if (!WakelockPlusApiCompanion) {
            wakelockPlusApiCompanioncodec2.IsEnabledMessage = iArr.length;
            char[] cArr5 = new char[wakelockPlusApiCompanioncodec2.IsEnabledMessage];
            wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion = 0;
            while (wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion < wakelockPlusApiCompanioncodec2.IsEnabledMessage) {
                cArr5[wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] = (char) (cArr3[iArr[(wakelockPlusApiCompanioncodec2.IsEnabledMessage - 1) - wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] - i] - iIntValue);
                wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion++;
            }
            objArr[0] = new String(cArr5);
            return;
        }
        wakelockPlusApiCompanioncodec2.IsEnabledMessage = cArr.length;
        char[] cArr6 = new char[wakelockPlusApiCompanioncodec2.IsEnabledMessage];
        wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion = 0;
        while (wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion < wakelockPlusApiCompanioncodec2.IsEnabledMessage) {
            cArr6[wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] = (char) (cArr3[cArr[(wakelockPlusApiCompanioncodec2.IsEnabledMessage - 1) - wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] - i] - iIntValue);
            Object[] objArr5 = {wakelockPlusApiCompanioncodec2, wakelockPlusApiCompanioncodec2};
            Object objColorUtils4 = ICustomTabsService.ColorUtils(278207165);
            if (objColorUtils4 == null) {
                objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) ((ViewConfiguration.getJumpTapTimeout() >> 16) + 46848), 74 - View.MeasureSpec.makeMeasureSpec(0, 0), (ViewConfiguration.getTouchSlop() >> 8) + 30, -349796487, false, "y", new Class[]{Object.class, Object.class});
            }
            ((Method) objColorUtils4).invoke(null, objArr5);
        }
        String str = new String(cArr6);
        int i9 = $10 + 27;
        $11 = i9 % 128;
        if (i9 % 2 != 0) {
            objArr[0] = str;
        } else {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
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
            char c2 = (char) (1 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)));
            int iIndexOf = TextUtils.indexOf((CharSequence) "", '0', 0) + 873;
            int iAlpha = 35 - Color.alpha(0);
            byte b = $$a[15];
            byte b2 = b;
            Object[] objArr2 = new Object[1];
            a(b, b2, b2, objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(c2, iIndexOf, iAlpha, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b(null, 127 - TextUtils.getTrimmedLength(""), new byte[]{-111, -112, -123, -113, -114, -115, -116, -117, -120, -118, -119, -121, -120, -123, -121, -125, -122, -123, -124, -125, -126, -127}, null, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b(null, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.nav_app_bar_open_drawer_description).substring(15, 16).codePointAt(0) + 95, new byte[]{-116, -115, -122, -117, -113, -127, -116, -109, -125, -116, -120, -110, -127, -113, -116}, null, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char cResolveSize = (char) View.resolveSize(0, 0);
            int iResolveOpacity = 872 - Drawable.resolveOpacity(0, 0);
            int packedPositionChild = ExpandableListView.getPackedPositionChild(0L) + 36;
            byte[] bArr = $$a;
            byte b3 = bArr[18];
            byte b4 = bArr[23];
            Object[] objArr5 = new Object[1];
            a(b3, b4, (byte) (b4 & 56), objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(cResolveSize, iResolveOpacity, packedPositionChild, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char c3 = (char) (1 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)));
                int iLastIndexOf = 871 - TextUtils.lastIndexOf("", '0', 0);
                int iLastIndexOf2 = 34 - TextUtils.lastIndexOf("", '0', 0);
                byte[] bArr2 = $$a;
                Object[] objArr6 = new Object[1];
                a(bArr2[11], bArr2[7], bArr2[34], objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(c3, iLastIndexOf, iLastIndexOf2, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i3 = ((int[]) objArr7[2])[0];
            int i4 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int iIdentityHashCode = System.identityHashCode(this);
            int i5 = (((~((-441629553) | iIdentityHashCode)) | 819762532) * 262) + 52958324 + (((~((~iIdentityHashCode) | (-441629553))) | 819762532) * 262) + 108466793;
            int i6 = (i5 << 13) ^ i5;
            int i7 = i6 ^ (i6 >>> 17);
            ((int[]) objArr[0])[0] = i7 ^ (i7 << 5);
            c = 3;
        } else {
            Object[] objArr8 = new Object[1];
            b(null, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 109, new byte[]{-115, -116, -117, -120, -118, -119, -121, -106, -126, -127, -113, -121, -127, -107, -127, -108}, null, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b(null, Color.red(0) + 127, new byte[]{-116, -125, -123, -114, -104, -120, -127, -105, -118, -117, -122, -117, -126, -116, -125, -122}, null, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {167231002};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getWindowTouchSlop() >> 8), View.MeasureSpec.getSize(0) + 1188, Gravity.getAbsoluteGravity(0, 0) + 33, 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, 108466793, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char fadingEdgeLength = (char) (ViewConfiguration.getFadingEdgeLength() >> 16);
                    int iResolveSize = 872 - View.resolveSize(0, 0);
                    int maximumFlingVelocity = (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 35;
                    byte[] bArr3 = $$a;
                    Object[] objArr12 = new Object[1];
                    a(bArr3[11], bArr3[7], bArr3[34], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(fadingEdgeLength, iResolveSize, maximumFlingVelocity, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (TextUtils.lastIndexOf("", '0', 0) + 1), 1090 - TextUtils.indexOf("", ""), (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 52), Boolean.TYPE});
                }
                objArr = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char size = (char) View.MeasureSpec.getSize(0);
                    int iIndexOf2 = 872 - TextUtils.indexOf("", "", 0, 0);
                    int mode = View.MeasureSpec.getMode(0) + 35;
                    byte[] bArr4 = $$a;
                    Object[] objArr13 = new Object[1];
                    a(bArr4[11], bArr4[7], bArr4[34], objArr13);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(size, iIndexOf2, mode, 1224434860, false, (String) objArr13[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr);
                try {
                    Object[] objArr14 = new Object[1];
                    b(null, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 92, new byte[]{-111, -112, -123, -113, -114, -115, -116, -117, -120, -118, -119, -121, -120, -123, -121, -125, -122, -123, -124, -125, -126, -127}, null, objArr14);
                    Class<?> cls3 = Class.forName((String) objArr14[0]);
                    Object[] objArr15 = new Object[1];
                    b(null, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 109, new byte[]{-116, -115, -122, -117, -113, -127, -116, -109, -125, -116, -120, -110, -127, -113, -116}, null, objArr15);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr15[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char cKeyCodeFromString = (char) KeyEvent.keyCodeFromString("");
                        int iKeyCodeFromString = KeyEvent.keyCodeFromString("") + 872;
                        int offsetAfter = 35 - TextUtils.getOffsetAfter("", 0);
                        byte[] bArr5 = $$a;
                        byte b5 = bArr5[18];
                        byte b6 = bArr5[23];
                        Object[] objArr16 = new Object[1];
                        a(b5, b6, (byte) (b6 & 56), objArr16);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(cKeyCodeFromString, iKeyCodeFromString, offsetAfter, -1719256914, false, (String) objArr16[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        int maximumFlingVelocity2 = (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 872;
                        int scrollBarFadeDuration = 35 - (ViewConfiguration.getScrollBarFadeDuration() >> 16);
                        byte b7 = $$a[15];
                        byte b8 = b7;
                        Object[] objArr17 = new Object[1];
                        a(b7, b8, b8, objArr17);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion((char) ((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) - 1), maximumFlingVelocity2, scrollBarFadeDuration, 573025130, false, (String) objArr17[0], null);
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
        int i8 = ((int[]) objArr[c])[0];
        int i9 = ((int[]) objArr[2])[0];
        if (i9 == i8) {
            int i10 = WakelockPlusApi + 39;
            ToggleMessageCompanion = i10 % 128;
            int i11 = i10 % 2;
            Object[] objArr18 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i12 = ((int[]) objArr[0])[0];
            int i13 = ((int[]) objArr[2])[0];
            int i14 = ((int[]) objArr[3])[0];
            String[] strArr2 = (String[]) objArr[1];
            int streamMaxVolume = ((AudioManager) ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getSystemService(MimeTypes.BASE_TYPE_AUDIO)).getStreamMaxVolume(3);
            int i15 = ~streamMaxVolume;
            int i16 = i12 + (-309326716) + ((9502788 | i15) * (-192)) + (((~((-573503417) | i15)) | 572584328) * (-384)) + (((~(streamMaxVolume | 583006204)) | (~(i15 | (-919089))) | (~((-572584329) | streamMaxVolume))) * 192);
            int i17 = (i16 << 13) ^ i16;
            int i18 = i17 ^ (i17 >>> 17);
            ((int[]) objArr18[0])[0] = i18 ^ (i18 << 5);
            return;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr3 = (String[]) objArr[1];
        if (strArr3 != null) {
            int i19 = ToggleMessageCompanion + 75;
            WakelockPlusApi = i19 % 128;
            int i20 = 2;
            int i21 = i19 % 2;
            while (i2 < strArr3.length) {
                int i22 = ToggleMessageCompanion + 89;
                WakelockPlusApi = i22 % 128;
                int i23 = i22 % i20;
                arrayList.add(strArr3[i2]);
                i2++;
                int i24 = ToggleMessageCompanion + 23;
                WakelockPlusApi = i24 % 128;
                i20 = 2;
                if (i24 % 2 == 0) {
                    int i25 = 4 / 3;
                }
            }
        }
        throw new RuntimeException(String.valueOf(i9));
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        RenameWatchlistActivity renameWatchlistActivity = (RenameWatchlistActivity) objArr[0];
        Boolean bool = (Boolean) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 65;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion(renameWatchlistActivity, bool);
        }
        IsEnabledMessageCompanion(renameWatchlistActivity, bool);
        throw null;
    }

    static void IsEnabledMessage() {
        ColorUtils = new char[]{36905, 36900, 36906, 36920, 36903, 36897, 36964, 36923, 36891, 36913, 36922, 36909, 36901, 36875, 36898, 36907, 36899, 36902, 36888, 36896, 36924, 36911, 36878, 36910};
        IsEnabledMessageCompanion = -1799253834;
        WakelockPlusApiCompanion = true;
        Messages_gKt = true;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 119;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        int i4 = ToggleMessageCompanion + 91;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 55;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        if (i3 != 0) {
            throw null;
        }
        int i4 = WakelockPlusApi + 119;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 5;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        if (i3 != 0) {
            throw null;
        }
    }

    private static final Unit FlutterError(RenameWatchlistActivity renameWatchlistActivity, RenameButtonState renameButtonState) {
        Object[] objArr = {renameWatchlistActivity, renameButtonState};
        return (Unit) ColorUtilsCompanion(zzqq.ColorUtilsCompanion(), -729215834, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), 729215835, zzqq.ColorUtilsCompanion(), objArr);
    }

    private final void ColorUtils() {
        ColorUtilsCompanion(zzqq.ColorUtilsCompanion(), -894712604, zzqq.ColorUtilsCompanion(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 1500196982, 894712606, zzqq.ColorUtilsCompanion(), new Object[]{this});
    }

    private static /* synthetic */ void ColorUtilsCompanion(RenameWatchlistActivity renameWatchlistActivity, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 27;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            ColorUtils(renameWatchlistActivity);
            Callback.onClick_exit();
            int i4 = ToggleMessageCompanion + 75;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public static /* synthetic */ Unit ColorUtils(RenameWatchlistActivity renameWatchlistActivity, RenameWatchlistViewModelState renameWatchlistViewModelState) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 115;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessage(renameWatchlistActivity, renameWatchlistViewModelState);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitIsEnabledMessage = IsEnabledMessage(renameWatchlistActivity, renameWatchlistViewModelState);
        int i3 = WakelockPlusApi + 125;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ void FlutterError(RenameWatchlistActivity renameWatchlistActivity, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 113;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(renameWatchlistActivity, view);
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = WakelockPlusApi + 93;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(RenameWatchlistActivity renameWatchlistActivity, RenameButtonState renameButtonState) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 115;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtilsCompanion = zzqq.ColorUtilsCompanion();
        Unit unit = (Unit) ColorUtilsCompanion(zzqq.ColorUtilsCompanion(), -729215834, zzqq.ColorUtilsCompanion(), iColorUtilsCompanion, 729215835, zzqq.ColorUtilsCompanion(), new Object[]{renameWatchlistActivity, renameButtonState});
        int i4 = ToggleMessageCompanion + 1;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public static /* synthetic */ Unit IsEnabledMessage(RenameWatchlistActivity renameWatchlistActivity, Boolean bool) {
        Object[] objArr = {renameWatchlistActivity, bool};
        return (Unit) ColorUtilsCompanion(zzqq.ColorUtilsCompanion(), -1277197916, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), 1277197916, zzqq.ColorUtilsCompanion(), objArr);
    }
}
