package br.com.xpinc.stock.analysis.watchlist.add.presentation;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.PointF;
import android.media.AudioTrack;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import android.widget.FrameLayout;
import android.widget.Toast;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.FragmentManager;
import br.com.xpinc.commons.shared.viewmodel.SafeObserver;
import br.com.xpinc.mobile.commons.base.BaseMvvmActivity;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.ViewModelDelegate;
import br.com.xpinc.stock.analysis.R;
import br.com.xpinc.stock.analysis.databinding.ActivityAddSymbolBinding;
import br.com.xpinc.stock.analysis.watchlist.add.presentation.AddSymbolViewModelState;
import br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.presentation.SymbolSearchFragment;
import br.com.xpinc.stock.commons.extensions.FragmentManagerExtensionsKt;
import br.com.xpinc.stock.commons.extensions.TransitionAnimation;
import br.com.xpinc.stock.widget.bottomsheet.BottomSheetAlertDialog;
import br.com.xpinc.stock.widget.xpviewcomponents.XPSnackBar;
import br.com.xpinc.stock.widget.xpviewcomponents.XPSnackBarKt;
import br.com.xpinc.stock.widget.xpviewcomponents.extensions.SomaToolbarExtensionsKt;
import com.appsamurai.storyly.exoplayer2.extractor.text.SimpleSubtitleDecoder;
import com.dynatrace.android.callback.Callback;
import com.google.common.base.Ascii;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.zxing.oned.rss.expanded.decoders.DecodedChar;
import com.samsung.android.sdk.samsungpay.v2.payment.MstManager;
import com.xpinc.soma.toolbar.SomaToolbar;
import io.flutter.plugins.pathprovider.Messages$PathProviderApi$$ExternalSyntheticLambda6;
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
import o.WakelockPlusApiCompanionExternalSyntheticLambda0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u0003J\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u000e\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0003R\u001b\u0010\u0016\u001a\u00020\u00128CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0011\u001a\u00020\u00178\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u0014\u0010\u0018"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/add/presentation/AddSymbolActivity;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmActivity;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/MenuItem;", "item", "", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "ColorUtils", "", "(Ljava/lang/String;)V", "IsEnabledMessage", "Lbr/com/xpinc/stock/analysis/watchlist/add/presentation/AddSymbolViewModel;", "Lbr/com/xpinc/mobile/commons/base/ViewModelDelegate;", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/stock/analysis/watchlist/add/presentation/AddSymbolViewModel;", "FlutterError", "Lbr/com/xpinc/stock/analysis/databinding/ActivityAddSymbolBinding;", "Lbr/com/xpinc/stock/analysis/databinding/ActivityAddSymbolBinding;", "Companion_"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AddSymbolActivity extends BaseMvvmActivity {
    private static char ColorUtils;
    static final /* synthetic */ KProperty<Object>[] ColorUtilsCompanion;

    /* JADX INFO: renamed from: Companion_, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static char[] FlutterError;
    private static int WakelockPlusApi;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final ViewModelDelegate FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private ActivityAddSymbolBinding IsEnabledMessage;
    private static final byte[] $$c = {1, -54, 37, 114};
    private static final int $$d = 141;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {118, -33, -96, 7, 42, -46, 41, -13, 1, 10, -7, -1, -23, Ascii.CAN, Ascii.SO, 0, -18, 6, -2, -34, 44, -2, 3, -15, Ascii.CR, -5, 6, -1, 44, -3, 3, 3, -29, Ascii.US, -11, 3, 7, 38, 9, -1, 0, -15, Ascii.CR, -45, 45, 0, -3, 3};
    private static final int $$b = 57;
    private static int ToggleMessage = 0;
    private static int Messages_gKt = 0;
    private static int ToggleMessageCompanion = 1;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0021 -> B:11:0x002c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(short r6, int r7, byte r8) {
        /*
            byte[] r0 = br.com.xpinc.stock.analysis.watchlist.add.presentation.AddSymbolActivity.$$c
            int r8 = 120 - r8
            int r7 = r7 + 4
            int r6 = r6 * 3
            int r1 = 1 - r6
            byte[] r1 = new byte[r1]
            r2 = 0
            int r6 = 0 - r6
            if (r0 != 0) goto L15
            r3 = r8
            r4 = r2
            r8 = r7
            goto L2c
        L15:
            r3 = r2
        L16:
            byte r4 = (byte) r8
            r1[r3] = r4
            if (r3 != r6) goto L21
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L21:
            int r7 = r7 + 1
            int r3 = r3 + 1
            r4 = r0[r7]
            r5 = r8
            r8 = r7
            r7 = r4
            r4 = r3
            r3 = r5
        L2c:
            int r7 = r7 + r3
            r3 = r4
            r5 = r8
            r8 = r7
            r7 = r5
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.watchlist.add.presentation.AddSymbolActivity.$$e(short, int, byte):java.lang.String");
    }

    public static /* synthetic */ Object FlutterError(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i4;
        int i8 = ~i6;
        int i9 = ~(i7 | i8);
        int i10 = ~((~i5) | i4);
        int i11 = i9 | i10 | (~(i4 | i6));
        int i12 = (~(i6 | i5)) | (~(i7 | i5));
        int i13 = i8 | i10;
        int i14 = i5 + i4 + i2 + (793188503 * i) + (2090109681 * i3);
        int i15 = i14 * i14;
        int i16 = (837707615 * i5) + 1286602752 + ((-1676358574) * i4) + (i11 * (-838022063)) + (1676044126 * i12) + ((-838022063) * i13) + ((-838336512) * i2) + (1186463744 * i) + (1166540800 * i3) + ((-1956446208) * i15);
        int i17 = ((i5 * 1389925299) - 652765764) + (i4 * 1389927018) + (i11 * 573) + (i12 * (-1146)) + (i13 * 573) + (i2 * 1389926445) + (i * (-1551828341)) + (i3 * (-2047638435)) + (i15 * 1214709760);
        int i18 = i16 + (i17 * i17 * 445972480);
        return i18 != 1 ? i18 != 2 ? i18 != 3 ? ColorUtils(objArr) : IsEnabledMessageCompanion(objArr) : ColorUtilsCompanion(objArr) : IsEnabledMessage(objArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0028 -> B:11:0x002c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(int r6, short r7, short r8, java.lang.Object[] r9) {
        /*
            int r0 = 25 - r6
            int r7 = r7 * 3
            int r7 = r7 + 4
            byte[] r1 = br.com.xpinc.stock.analysis.watchlist.add.presentation.AddSymbolActivity.$$a
            int r8 = r8 * 3
            int r8 = r8 + 67
            byte[] r0 = new byte[r0]
            int r6 = 24 - r6
            r2 = 0
            if (r1 != 0) goto L17
            r4 = r8
            r3 = r2
            r8 = r7
            goto L2c
        L17:
            r3 = r2
            r5 = r8
            r8 = r7
            r7 = r5
        L1b:
            byte r4 = (byte) r7
            r0[r3] = r4
            if (r3 != r6) goto L28
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            r9[r2] = r6
            return
        L28:
            int r3 = r3 + 1
            r4 = r1[r8]
        L2c:
            int r7 = r7 + r4
            int r8 = r8 + 1
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.watchlist.add.presentation.AddSymbolActivity.a(int, short, short, java.lang.Object[]):void");
    }

    public AddSymbolActivity() {
        final AddSymbolActivity addSymbolActivity = this;
        this.FlutterError = new ViewModelDelegate(Reflection.getOrCreateKotlinClass(AddSymbolViewModel.class), addSymbolActivity, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.stock.analysis.watchlist.add.presentation.AddSymbolActivity$special$$inlined$appViewModel$1
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            private DaggerViewModelFactory ColorUtilsCompanion() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 41;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory vmFactory = addSymbolActivity.getVmFactory();
                int i4 = IsEnabledMessageCompanion + 29;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return vmFactory;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 111;
                IsEnabledMessageCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    ColorUtilsCompanion();
                    throw null;
                }
                DaggerViewModelFactory daggerViewModelFactoryColorUtilsCompanion = ColorUtilsCompanion();
                int i3 = ColorUtilsCompanion + 35;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    return daggerViewModelFactoryColorUtilsCompanion;
                }
                throw null;
            }
        });
    }

    /* JADX INFO: renamed from: br.com.xpinc.stock.analysis.watchlist.add.presentation.AddSymbolActivity$Companion_, reason: from kotlin metadata */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/add/presentation/AddSymbolActivity$Companion_;", "", "<init>", "()V", "Landroid/content/Context;", "p0", "", "p1", "Landroid/content/Intent;", "FlutterError", "(Landroid/content/Context;I)Landroid/content/Intent;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int IsEnabledMessage;

        private Companion() {
        }

        public static Intent FlutterError(Context p0, int p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intent intent = new Intent(p0, (Class<?>) AddSymbolActivity.class);
            intent.putExtra("current_symbol_list_qtt_tag", p1);
            int i2 = IsEnabledMessage + 17;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                return intent;
            }
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        WakelockPlusApi = 1;
        FlutterError();
        ColorUtilsCompanion = new KProperty[]{Reflection.property1(new PropertyReference1Impl(AddSymbolActivity.class, "vm", "getVm()Lbr/com/xpinc/stock/analysis/watchlist/add/presentation/AddSymbolViewModel;", 0))};
        INSTANCE = new Companion(null);
        int i = ToggleMessage + 23;
        WakelockPlusApi = i % 128;
        if (i % 2 == 0) {
            int i2 = 83 / 0;
        }
    }

    private final AddSymbolViewModel IsEnabledMessageCompanion() {
        ViewModelDelegate viewModelDelegate;
        AddSymbolActivity addSymbolActivity;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = Messages_gKt + 41;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            viewModelDelegate = this.FlutterError;
            addSymbolActivity = this;
            kProperty = ColorUtilsCompanion[1];
        } else {
            viewModelDelegate = this.FlutterError;
            addSymbolActivity = this;
            kProperty = ColorUtilsCompanion[0];
        }
        return (AddSymbolViewModel) viewModelDelegate.FlutterError(addSymbolActivity, kProperty);
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        AddSymbolActivity addSymbolActivity = (AddSymbolActivity) objArr[0];
        Bundle bundle = (Bundle) objArr[1];
        int i = 2 % 2;
        int i2 = Messages_gKt + 85;
        ToggleMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            super.onCreate(bundle);
            addSymbolActivity.IsEnabledMessage = (ActivityAddSymbolBinding) DataBindingUtil.setContentView(addSymbolActivity, R.layout.ColorUtilsCompanion);
            addSymbolActivity.getLifecycle().addObserver(addSymbolActivity.IsEnabledMessageCompanion());
            ActivityAddSymbolBinding activityAddSymbolBinding = addSymbolActivity.IsEnabledMessage;
            if (activityAddSymbolBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                activityAddSymbolBinding = null;
            }
            activityAddSymbolBinding.setLifecycleOwner(addSymbolActivity);
            ActivityAddSymbolBinding activityAddSymbolBinding2 = addSymbolActivity.IsEnabledMessage;
            if (activityAddSymbolBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                activityAddSymbolBinding2 = null;
            }
            activityAddSymbolBinding2.IsEnabledMessageCompanion(addSymbolActivity.IsEnabledMessageCompanion());
            AddSymbolViewModel.IsEnabledMessageCompanion(1568000593, -1568000593, DecodedChar.FlutterError(), new Object[]{addSymbolActivity.IsEnabledMessageCompanion(), Integer.valueOf(addSymbolActivity.getIntent().getIntExtra("current_symbol_list_qtt_tag", 0))}, DecodedChar.FlutterError(), DecodedChar.FlutterError(), DecodedChar.FlutterError());
            FragmentManager supportFragmentManager = addSymbolActivity.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "");
            int i3 = R.id.IPostMessageService;
            SymbolSearchFragment.Companion companion = SymbolSearchFragment.INSTANCE;
            FragmentManagerExtensionsKt.IsEnabledMessageCompanion(supportFragmentManager, i3, SymbolSearchFragment.Companion.FlutterError(), "SymbolSearchFragment", false, TransitionAnimation.NoAnim.INSTANCE);
            ActivityAddSymbolBinding activityAddSymbolBinding3 = addSymbolActivity.IsEnabledMessage;
            if (activityAddSymbolBinding3 == null) {
                int i4 = Messages_gKt + 31;
                ToggleMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    int i5 = 77 / 0;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                }
                activityAddSymbolBinding3 = null;
            }
            SomaToolbar somaToolbar = activityAddSymbolBinding3.ColorUtilsCompanion;
            Intrinsics.checkNotNullExpressionValue(somaToolbar, "");
            SomaToolbarExtensionsKt.FlutterError(somaToolbar, addSymbolActivity, null, false, 6);
            addSymbolActivity.ColorUtils();
            Object[] objArr2 = {addSymbolActivity};
            FlutterError(SimpleSubtitleDecoder.IsEnabledMessageCompanion(), objArr2, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), 1993348281, -1993348280, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_date_picker_switch_to_calendar_mode).substring(6, 7).length() + 1753774799);
            return null;
        }
        super.onCreate(bundle);
        addSymbolActivity.IsEnabledMessage = (ActivityAddSymbolBinding) DataBindingUtil.setContentView(addSymbolActivity, R.layout.ColorUtilsCompanion);
        addSymbolActivity.getLifecycle().addObserver(addSymbolActivity.IsEnabledMessageCompanion());
        ActivityAddSymbolBinding activityAddSymbolBinding4 = addSymbolActivity.IsEnabledMessage;
        obj.hashCode();
        throw null;
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem item) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 89;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(item, "");
        if (item.getItemId() != 16908332) {
            return super.onOptionsItemSelected(item);
        }
        int i4 = Messages_gKt + 35;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        finish();
        return true;
    }

    private static final Unit IsEnabledMessage(AddSymbolActivity addSymbolActivity, AddSymbolViewModelState addSymbolViewModelState) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 15;
        ToggleMessageCompanion = i2 % 128;
        ActivityAddSymbolBinding activityAddSymbolBinding = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(addSymbolActivity, "");
            boolean z = addSymbolViewModelState instanceof AddSymbolViewModelState.Success;
            activityAddSymbolBinding.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(addSymbolActivity, "");
        if (addSymbolViewModelState instanceof AddSymbolViewModelState.Success) {
            Intent intent = new Intent();
            intent.putStringArrayListExtra("symbols_list", new ArrayList<>(((AddSymbolViewModelState.Success) addSymbolViewModelState).FlutterError()));
            addSymbolActivity.setResult(-1, intent);
            addSymbolActivity.finish();
        } else if (addSymbolViewModelState instanceof AddSymbolViewModelState.Failure) {
            XPSnackBar xPSnackBar = XPSnackBar.INSTANCE;
            ActivityAddSymbolBinding activityAddSymbolBinding2 = addSymbolActivity.IsEnabledMessage;
            if (activityAddSymbolBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                activityAddSymbolBinding = activityAddSymbolBinding2;
            }
            FrameLayout frameLayout = activityAddSymbolBinding.FlutterError;
            String string = addSymbolActivity.getResources().getString(R.string.IsEnabledMessageCompanion);
            Intrinsics.checkNotNullExpressionValue(string, "");
            XPSnackBarKt.ColorUtils(xPSnackBar, frameLayout, string);
        } else {
            if (!(addSymbolViewModelState instanceof AddSymbolViewModelState.SymbolsListLimitReached)) {
                throw new NoWhenBranchMatchedException();
            }
            int i3 = ToggleMessageCompanion + 51;
            Messages_gKt = i3 % 128;
            int i4 = i3 % 2;
            addSymbolActivity.ColorUtils(((AddSymbolViewModelState.SymbolsListLimitReached) addSymbolViewModelState).FlutterError());
        }
        return Unit.INSTANCE;
    }

    private static final Unit ColorUtils(AddSymbolActivity addSymbolActivity, Boolean bool) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 103;
        Messages_gKt = i2 % 128;
        ActivityAddSymbolBinding activityAddSymbolBinding = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(addSymbolActivity, "");
            ActivityAddSymbolBinding activityAddSymbolBinding2 = addSymbolActivity.IsEnabledMessage;
            activityAddSymbolBinding.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(addSymbolActivity, "");
        ActivityAddSymbolBinding activityAddSymbolBinding3 = addSymbolActivity.IsEnabledMessage;
        if (activityAddSymbolBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i3 = ToggleMessageCompanion + 123;
            Messages_gKt = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 2 % 3;
            }
        } else {
            activityAddSymbolBinding = activityAddSymbolBinding3;
        }
        activityAddSymbolBinding.IsEnabledMessage.setEnabled(bool.booleanValue());
        return Unit.INSTANCE;
    }

    private final void ColorUtils() {
        int i = 2 % 2;
        AddSymbolActivity addSymbolActivity = this;
        IsEnabledMessageCompanion().FlutterError().observe(addSymbolActivity, new SafeObserver(new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.add.presentation.AddSymbolActivity$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 45;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unit = (Unit) AddSymbolActivity.FlutterError(Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), new Object[]{this.ColorUtils, (AddSymbolViewModelState) obj}, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), -2092611035, 2092611035, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion());
                int i5 = ColorUtilsCompanion + 15;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    return unit;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }));
        IsEnabledMessageCompanion().IsEnabledMessageCompanion().observe(addSymbolActivity, new SafeObserver(new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.add.presentation.AddSymbolActivity$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 9;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    AddSymbolActivity.ColorUtilsCompanion(this.ColorUtils, (Boolean) obj);
                    throw null;
                }
                Unit unitColorUtilsCompanion = AddSymbolActivity.ColorUtilsCompanion(this.ColorUtils, (Boolean) obj);
                int i4 = ColorUtilsCompanion + 35;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 65 / 0;
                }
                return unitColorUtilsCompanion;
            }
        }));
        IsEnabledMessageCompanion().ColorUtils().observe(addSymbolActivity, new SafeObserver(new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.add.presentation.AddSymbolActivity$$ExternalSyntheticLambda3
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 47;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                AddSymbolActivity addSymbolActivity2 = this.ColorUtilsCompanion;
                AddSymbolButtonState addSymbolButtonState = (AddSymbolButtonState) obj;
                if (i4 == 0) {
                    return AddSymbolActivity.FlutterError(addSymbolActivity2, addSymbolButtonState);
                }
                AddSymbolActivity.FlutterError(addSymbolActivity2, addSymbolButtonState);
                throw null;
            }
        }));
        int i2 = Messages_gKt + 121;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit ColorUtilsCompanion(br.com.xpinc.stock.analysis.watchlist.add.presentation.AddSymbolActivity r5, br.com.xpinc.stock.analysis.watchlist.add.presentation.AddSymbolButtonState r6) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.analysis.watchlist.add.presentation.AddSymbolActivity.ToggleMessageCompanion
            int r1 = r1 + 39
            int r2 = r1 % 128
            br.com.xpinc.stock.analysis.watchlist.add.presentation.AddSymbolActivity.Messages_gKt = r2
            int r1 = r1 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r1)
            boolean r2 = r6 instanceof br.com.xpinc.stock.analysis.watchlist.add.presentation.AddSymbolButtonState.Loading
            if (r2 == 0) goto L50
            int r2 = br.com.xpinc.stock.analysis.watchlist.add.presentation.AddSymbolActivity.Messages_gKt
            int r3 = r2 + 27
            int r4 = r3 % 128
            br.com.xpinc.stock.analysis.watchlist.add.presentation.AddSymbolActivity.ToggleMessageCompanion = r4
            int r3 = r3 % r0
            if (r3 != 0) goto L29
            br.com.xpinc.stock.analysis.databinding.ActivityAddSymbolBinding r5 = r5.IsEnabledMessage
            r3 = 93
            int r3 = r3 / 0
            if (r5 != 0) goto L42
            goto L2d
        L29:
            br.com.xpinc.stock.analysis.databinding.ActivityAddSymbolBinding r5 = r5.IsEnabledMessage
            if (r5 != 0) goto L42
        L2d:
            int r2 = r2 + 89
            int r5 = r2 % 128
            br.com.xpinc.stock.analysis.watchlist.add.presentation.AddSymbolActivity.ToggleMessageCompanion = r5
            int r2 = r2 % r0
            r5 = 0
            if (r2 == 0) goto L3b
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            goto L42
        L3b:
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r5.hashCode()
            throw r5
        L42:
            com.xpinc.soma.buttons.SomaLoadingButton r5 = r5.IsEnabledMessage
            br.com.xpinc.stock.analysis.watchlist.add.presentation.AddSymbolButtonState$Loading r6 = (br.com.xpinc.stock.analysis.watchlist.add.presentation.AddSymbolButtonState.Loading) r6
            boolean r6 = r6.ColorUtilsCompanion()
            r5.setLoading(r6)
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L50:
            kotlin.NoWhenBranchMatchedException r5 = new kotlin.NoWhenBranchMatchedException
            r5.<init>()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.watchlist.add.presentation.AddSymbolActivity.ColorUtilsCompanion(br.com.xpinc.stock.analysis.watchlist.add.presentation.AddSymbolActivity, br.com.xpinc.stock.analysis.watchlist.add.presentation.AddSymbolButtonState):kotlin.Unit");
    }

    private static final Unit WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 11;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = Unit.INSTANCE;
        if (i3 != 0) {
            return unit;
        }
        throw null;
    }

    private final void ColorUtils(String p0) {
        int i = 2 % 2;
        BottomSheetAlertDialog.Builder builder = new BottomSheetAlertDialog.Builder();
        String string = getString(R.string.ICustomTabsCallback);
        Intrinsics.checkNotNullExpressionValue(string, "");
        BottomSheetAlertDialog.Builder builderIsEnabledMessageCompanion = builder.ColorUtilsCompanion(string).ColorUtils(p0).IsEnabledMessageCompanion(true);
        String string2 = getString(R.string.ICustomTabsCallbackDefault);
        Intrinsics.checkNotNullExpressionValue(string2, "");
        BottomSheetAlertDialog.Builder.ColorUtils(builderIsEnabledMessageCompanion, string2, new Function0() { // from class: br.com.xpinc.stock.analysis.watchlist.add.presentation.AddSymbolActivity$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 69;
                IsEnabledMessageCompanion = i3 % 128;
                Object obj = null;
                if (i3 % 2 == 0) {
                    AddSymbolActivity.ColorUtilsCompanion();
                    obj.hashCode();
                    throw null;
                }
                Unit unitColorUtilsCompanion = AddSymbolActivity.ColorUtilsCompanion();
                int i4 = ColorUtils + 95;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    return unitColorUtilsCompanion;
                }
                obj.hashCode();
                throw null;
            }
        }).ColorUtilsCompanion().ColorUtils().show(getSupportFragmentManager(), Reflection.getOrCreateKotlinClass(BottomSheetAlertDialog.class).getSimpleName());
        int i2 = ToggleMessageCompanion + 73;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        final AddSymbolActivity addSymbolActivity = (AddSymbolActivity) objArr[0];
        int i = 2 % 2;
        ActivityAddSymbolBinding activityAddSymbolBinding = addSymbolActivity.IsEnabledMessage;
        if (activityAddSymbolBinding == null) {
            int i2 = ToggleMessageCompanion + 71;
            Messages_gKt = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i3 != 0) {
                int i4 = 34 / 0;
            }
            activityAddSymbolBinding = null;
        }
        activityAddSymbolBinding.IsEnabledMessage.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.analysis.watchlist.add.presentation.AddSymbolActivity$$ExternalSyntheticLambda4
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i5 = 2 % 2;
                int i6 = IsEnabledMessage + 37;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
                AddSymbolActivity.IsEnabledMessageCompanion(this.ColorUtils, view);
                int i8 = IsEnabledMessage + 15;
                FlutterError = i8 % 128;
                int i9 = i8 % 2;
            }
        });
        int i5 = Messages_gKt + 117;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return null;
    }

    private static final void FlutterError(AddSymbolActivity addSymbolActivity) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 47;
        Messages_gKt = i2 % 128;
        ActivityAddSymbolBinding activityAddSymbolBinding = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(addSymbolActivity, "");
            addSymbolActivity.IsEnabledMessageCompanion();
            ActivityAddSymbolBinding activityAddSymbolBinding2 = addSymbolActivity.IsEnabledMessage;
            activityAddSymbolBinding.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(addSymbolActivity, "");
        AddSymbolViewModel addSymbolViewModelIsEnabledMessageCompanion = addSymbolActivity.IsEnabledMessageCompanion();
        ActivityAddSymbolBinding activityAddSymbolBinding3 = addSymbolActivity.IsEnabledMessage;
        if (activityAddSymbolBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i3 = Messages_gKt + 63;
            ToggleMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
        } else {
            activityAddSymbolBinding = activityAddSymbolBinding3;
        }
        addSymbolViewModelIsEnabledMessageCompanion.ColorUtilsCompanion(activityAddSymbolBinding.IsEnabledMessage.getText().toString());
    }

    private static void b(byte b, char[] cArr, int i, Object[] objArr) throws Throwable {
        int i2;
        Object obj;
        int i3 = 2 % 2;
        WakelockPlusApiCompanionExternalSyntheticLambda0 wakelockPlusApiCompanionExternalSyntheticLambda0 = new WakelockPlusApiCompanionExternalSyntheticLambda0();
        char[] cArr2 = FlutterError;
        Object obj2 = null;
        long j = 0;
        if (cArr2 != null) {
            int length = cArr2.length;
            char[] cArr3 = new char[length];
            int i4 = 0;
            while (i4 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr2[i4])};
                    Object objColorUtils = ICustomTabsService.ColorUtils(115803413);
                    if (objColorUtils == null) {
                        char packedPositionChild = (char) (64822 - ExpandableListView.getPackedPositionChild(j));
                        int scrollBarSize = (ViewConfiguration.getScrollBarSize() >> 8) + 1221;
                        int i5 = 27 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1));
                        byte b2 = $$c[0];
                        objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(packedPositionChild, scrollBarSize, i5, -44787503, false, $$e((byte) (b2 - 1), (byte) (-b2), b2), new Class[]{Integer.TYPE});
                    }
                    cArr3[i4] = ((Character) ((Method) objColorUtils).invoke(null, objArr2)).charValue();
                    i4++;
                    j = 0;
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
        Object[] objArr3 = {Integer.valueOf(ColorUtils)};
        Object objColorUtils2 = ICustomTabsService.ColorUtils(115803413);
        if (objColorUtils2 == null) {
            char maximumFlingVelocity = (char) (64823 - (ViewConfiguration.getMaximumFlingVelocity() >> 16));
            int packedPositionChild2 = 1220 - ExpandableListView.getPackedPositionChild(0L);
            int i6 = 27 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1));
            byte b3 = $$c[0];
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(maximumFlingVelocity, packedPositionChild2, i6, -44787503, false, $$e((byte) (b3 - 1), (byte) (-b3), b3), new Class[]{Integer.TYPE});
        }
        char cCharValue = ((Character) ((Method) objColorUtils2).invoke(null, objArr3)).charValue();
        char[] cArr4 = new char[i];
        if (i % 2 != 0) {
            i2 = i - 1;
            cArr4[i2] = (char) (cArr[i2] - b);
            int i7 = $11 + 53;
            $10 = i7 % 128;
            int i8 = i7 % 2;
        } else {
            i2 = i;
        }
        if (i2 > 1) {
            int i9 = $11 + 53;
            $10 = i9 % 128;
            int i10 = i9 % 2;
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
                        objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), (ViewConfiguration.getEdgeSlop() >> 16) + 132, (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1)) + 24, -932437834, false, "v", new Class[]{Object.class, Object.class, Integer.TYPE, Object.class, Object.class, Integer.TYPE, Object.class, Object.class, Integer.TYPE, Object.class, Object.class, Integer.TYPE, Object.class});
                    }
                    if (((Integer) ((Method) objColorUtils3).invoke(null, objArr4)).intValue() == wakelockPlusApiCompanionExternalSyntheticLambda0.WakelockPlusApiCompanion) {
                        int i11 = $10 + 123;
                        $11 = i11 % 128;
                        int i12 = i11 % 2;
                        Object[] objArr5 = {wakelockPlusApiCompanionExternalSyntheticLambda0, wakelockPlusApiCompanionExternalSyntheticLambda0, Integer.valueOf(cCharValue), Integer.valueOf(cCharValue), wakelockPlusApiCompanionExternalSyntheticLambda0, wakelockPlusApiCompanionExternalSyntheticLambda0, Integer.valueOf(cCharValue), Integer.valueOf(cCharValue), wakelockPlusApiCompanionExternalSyntheticLambda0, Integer.valueOf(cCharValue), wakelockPlusApiCompanionExternalSyntheticLambda0};
                        Object objColorUtils4 = ICustomTabsService.ColorUtils(-884257853);
                        if (objColorUtils4 == null) {
                            char c = (char) ((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 19930);
                            int iRed = Color.red(0) + 400;
                            int iRgb = Color.rgb(0, 0, 0) + 16777246;
                            byte b4 = $$c[0];
                            byte b5 = (byte) (b4 - 1);
                            byte b6 = (byte) (-b4);
                            objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion(c, iRed, iRgb, 821614087, false, $$e(b5, b6, (byte) (b6 + 1)), new Class[]{Object.class, Object.class, Integer.TYPE, Integer.TYPE, Object.class, Object.class, Integer.TYPE, Integer.TYPE, Object.class, Integer.TYPE, Object.class});
                        }
                        obj = null;
                        int iIntValue = ((Integer) ((Method) objColorUtils4).invoke(null, objArr5)).intValue();
                        int i13 = (wakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils * cCharValue) + wakelockPlusApiCompanionExternalSyntheticLambda0.WakelockPlusApiCompanion;
                        cArr4[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion] = cArr2[iIntValue];
                        cArr4[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion + 1] = cArr2[i13];
                    } else {
                        obj = null;
                        if (wakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtilsCompanion == wakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils) {
                            wakelockPlusApiCompanionExternalSyntheticLambda0.ToggleMessageCompanion = ((wakelockPlusApiCompanionExternalSyntheticLambda0.ToggleMessageCompanion + cCharValue) - 1) % cCharValue;
                            wakelockPlusApiCompanionExternalSyntheticLambda0.WakelockPlusApiCompanion = ((wakelockPlusApiCompanionExternalSyntheticLambda0.WakelockPlusApiCompanion + cCharValue) - 1) % cCharValue;
                            int i14 = (wakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtilsCompanion * cCharValue) + wakelockPlusApiCompanionExternalSyntheticLambda0.ToggleMessageCompanion;
                            int i15 = (wakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils * cCharValue) + wakelockPlusApiCompanionExternalSyntheticLambda0.WakelockPlusApiCompanion;
                            cArr4[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion] = cArr2[i14];
                            cArr4[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion + 1] = cArr2[i15];
                        } else {
                            int i16 = (wakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtilsCompanion * cCharValue) + wakelockPlusApiCompanionExternalSyntheticLambda0.WakelockPlusApiCompanion;
                            int i17 = (wakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils * cCharValue) + wakelockPlusApiCompanionExternalSyntheticLambda0.ToggleMessageCompanion;
                            cArr4[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion] = cArr2[i16];
                            cArr4[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion + 1] = cArr2[i17];
                        }
                    }
                }
                wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion += 2;
                obj2 = obj;
            }
        }
        for (int i18 = 0; i18 < i; i18++) {
            cArr4[i18] = (char) (cArr4[i18] ^ 13722);
        }
        String str = new String(cArr4);
        int i19 = $10 + 85;
        $11 = i19 % 128;
        if (i19 % 2 != 0) {
            objArr[0] = str;
        } else {
            int i20 = 41 / 0;
            objArr[0] = str;
        }
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        int i = 2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            int i2 = 873 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1));
            int size = 35 - View.MeasureSpec.getSize(0);
            byte[] bArr = $$a;
            byte b = bArr[15];
            Object[] objArr2 = new Object[1];
            a(b, b, (byte) (-bArr[18]), objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) ((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) - 1), i2, size, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b((byte) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 79), new char[]{5, 23, 17, 3, 7, 20, 19, 23, 6, '\b', 20, 14, 17, '\f', 16, 11, 14, 24, '\n', '\t', 1, 4}, 22 - TextUtils.indexOf("", ""), objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b((byte) (2 - View.getDefaultSize(0, 0)), new char[]{'\t', 11, '\r', 18, '\b', 7, 19, 18, 7, '\t', '\n', '\f', 24, 7, 13825}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.abc_action_mode_done).substring(1, 3).length() + 13, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char packedPositionChild = (char) (ExpandableListView.getPackedPositionChild(0L) + 1);
            int pressedStateDuration = 872 - (ViewConfiguration.getPressedStateDuration() >> 16);
            int iIndexOf = TextUtils.indexOf((CharSequence) "", '0') + 36;
            byte b2 = (byte) (-$$a[23]);
            Object[] objArr5 = new Object[1];
            a(b2, (byte) (b2 & 56), r14[15], objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(packedPositionChild, pressedStateDuration, iIndexOf, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            int i3 = Messages_gKt + 67;
            ToggleMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char cResolveSizeAndState = (char) View.resolveSizeAndState(0, 0, 0);
                int touchSlop = 872 - (ViewConfiguration.getTouchSlop() >> 8);
                int scrollBarFadeDuration = (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 35;
                Object[] objArr6 = new Object[1];
                a(r0[24], (byte) (-$$a[34]), r0[8], objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(cResolveSizeAndState, touchSlop, scrollBarFadeDuration, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i5 = ((int[]) objArr7[2])[0];
            int i6 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int iIdentityHashCode = System.identityHashCode(this);
            int i7 = ~iIdentityHashCode;
            int i8 = (((1777056967 + (((~((-268650202) | i7)) | 886940331) * MstManager.ERROR_SPAY_MST_NOT_PREPARED)) + ((((~(iIdentityHashCode | (-268650202))) | 268501641) | (~(887088891 | i7))) * (-301))) + ((~(i7 | 886940331)) * 301)) - 946312194;
            int i9 = (i8 << 13) ^ i8;
            int i10 = i9 ^ (i9 >>> 17);
            ((int[]) objArr[0])[0] = i10 ^ (i10 << 5);
        } else {
            Object[] objArr8 = new Object[1];
            b((byte) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 41), new char[]{3, 6, 18, 5, 4, 19, 5, 23, 24, 20, 11, '\r', 6, '\f', 7, 5}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 19, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b((byte) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() - 16), new char[]{23, 17, 5, 21, '\f', 21, '\f', '\r', 18, 6, '\t', 2, 15, '\t', 16, '\b'}, 16 - (KeyEvent.getMaxKeyCode() >> 16), objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {1472086959};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (TextUtils.indexOf((CharSequence) "", '0') + 1), 1188 - (Process.myPid() >> 22), (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 32, 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, -946312194, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char absoluteGravity = (char) Gravity.getAbsoluteGravity(0, 0);
                    int minimumFlingVelocity = (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 872;
                    int scrollBarFadeDuration2 = (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 35;
                    Object[] objArr12 = new Object[1];
                    a(r2[24], (byte) (-$$a[34]), r2[8], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(absoluteGravity, minimumFlingVelocity, scrollBarFadeDuration2, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), 1089 - MotionEvent.axisFromString(""), 52 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1))), Boolean.TYPE});
                }
                objArr = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char c = (char) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
                    int iIndexOf2 = TextUtils.indexOf("", "", 0) + 872;
                    int iResolveSize = View.resolveSize(0, 0) + 35;
                    Object[] objArr13 = new Object[1];
                    a(r0[24], (byte) (-$$a[34]), r0[8], objArr13);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(c, iIndexOf2, iResolveSize, 1224434860, false, (String) objArr13[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr);
                try {
                    Object[] objArr14 = new Object[1];
                    b((byte) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.hours_text).substring(0, 2).codePointAt(0) + 10), new char[]{5, 23, 17, 3, 7, 20, 19, 23, 6, '\b', 20, 14, 17, '\f', 16, 11, 14, 24, '\n', '\t', 1, 4}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(3) - 77, objArr14);
                    Class<?> cls3 = Class.forName((String) objArr14[0]);
                    Object[] objArr15 = new Object[1];
                    b((byte) ((ViewConfiguration.getMaximumFlingVelocity() >> 16) + 2), new char[]{'\t', 11, '\r', 18, '\b', 7, 19, 18, 7, '\t', '\n', '\f', 24, 7, 13825}, 15 - View.resolveSize(0, 0), objArr15);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr15[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char cRed = (char) Color.red(0);
                        int maxKeyCode = 872 - (KeyEvent.getMaxKeyCode() >> 16);
                        int keyRepeatTimeout = 35 - (ViewConfiguration.getKeyRepeatTimeout() >> 16);
                        byte b3 = (byte) (-$$a[23]);
                        Object[] objArr16 = new Object[1];
                        a(b3, (byte) (b3 & 56), r9[15], objArr16);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(cRed, maxKeyCode, keyRepeatTimeout, -1719256914, false, (String) objArr16[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char touchSlop2 = (char) (ViewConfiguration.getTouchSlop() >> 8);
                        int offsetBefore = TextUtils.getOffsetBefore("", 0) + 872;
                        int scrollDefaultDelay = 35 - (ViewConfiguration.getScrollDefaultDelay() >> 16);
                        byte[] bArr2 = $$a;
                        byte b4 = bArr2[15];
                        Object[] objArr17 = new Object[1];
                        a(b4, b4, (byte) (-bArr2[18]), objArr17);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(touchSlop2, offsetBefore, scrollDefaultDelay, 573025130, false, (String) objArr17[0], null);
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
        int i11 = ((int[]) objArr[3])[0];
        int i12 = ((int[]) objArr[2])[0];
        if (i12 == i11) {
            int i13 = ToggleMessageCompanion + 47;
            Messages_gKt = i13 % 128;
            int i14 = i13 % 2;
            Object[] objArr18 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i15 = ((int[]) objArr[0])[0];
            int i16 = ((int[]) objArr[2])[0];
            int i17 = ((int[]) objArr[3])[0];
            String[] strArr2 = (String[]) objArr[1];
            int i18 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getConfiguration().smallestScreenWidthDp;
            int i19 = ~i18;
            int i20 = i15 + ((((~(i19 | 988798298)) | ((~((-166792235) | i19)) | 17825824)) * (-397)) - 1545187212) + ((i18 | 857657712) * 397);
            int i21 = (i20 << 13) ^ i20;
            int i22 = i21 ^ (i21 >>> 17);
            ((int[]) objArr18[0])[0] = i22 ^ (i22 << 5);
            return;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr3 = (String[]) objArr[1];
        if (strArr3 != null) {
            int i23 = ToggleMessageCompanion + 99;
            Messages_gKt = i23 % 128;
            int i24 = i23 % 2 != 0 ? 1 : 0;
            while (i24 < strArr3.length) {
                arrayList.add(strArr3[i24]);
                i24++;
                int i25 = Messages_gKt + 69;
                ToggleMessageCompanion = i25 % 128;
                int i26 = i25 % 2;
            }
        }
        Toast.makeText((Context) null, i12 / (((i12 - 1) * i12) % 2), 0).show();
        Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i27 = ((int[]) objArr[0])[0];
        int i28 = ((int[]) objArr[2])[0];
        int i29 = ((int[]) objArr[3])[0];
        String[] strArr4 = (String[]) objArr[1];
        int i30 = i27 + ((((~((-277877793) | r1)) | 541901120) * 449) - 353387804) + (((~((~Process.myUid()) | (-277877793))) | 541901120) * 449);
        int i31 = (i30 << 13) ^ i30;
        int i32 = i31 ^ (i31 >>> 17);
        ((int[]) objArr19[0])[0] = i32 ^ (i32 << 5);
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        AddSymbolActivity addSymbolActivity = (AddSymbolActivity) objArr[0];
        View view = (View) objArr[1];
        int i = 2 % 2;
        int i2 = Messages_gKt + 21;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            FlutterError(addSymbolActivity);
            Callback.onClick_exit();
            int i4 = Messages_gKt + 95;
            ToggleMessageCompanion = i4 % 128;
            Object obj = null;
            if (i4 % 2 != 0) {
                return null;
            }
            obj.hashCode();
            throw null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        AddSymbolActivity addSymbolActivity = (AddSymbolActivity) objArr[0];
        AddSymbolViewModelState addSymbolViewModelState = (AddSymbolViewModelState) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 125;
        Messages_gKt = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            IsEnabledMessage(addSymbolActivity, addSymbolViewModelState);
            throw null;
        }
        Unit unitIsEnabledMessage = IsEnabledMessage(addSymbolActivity, addSymbolViewModelState);
        int i3 = ToggleMessageCompanion + 77;
        Messages_gKt = i3 % 128;
        if (i3 % 2 == 0) {
            return unitIsEnabledMessage;
        }
        obj.hashCode();
        throw null;
    }

    static void FlutterError() {
        FlutterError = new char[]{20803, 20810, 20818, 20811, 20808, 20815, 20805, 20819, 20801, 20813, 20851, 20820, 20825, 20816, 20812, 20822, 20840, 20850, 20804, 20835, 20814, 20800, 20809, 20807, 20750};
        ColorUtils = (char) 25791;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 59;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        int i4 = Messages_gKt + 75;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 52 / 0;
        }
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 93;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        if (i3 == 0) {
            throw null;
        }
        int i4 = Messages_gKt + 21;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 41;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        if (i3 == 0) {
            throw null;
        }
        int i4 = Messages_gKt + 3;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle p0) {
        FlutterError(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 1620215301, new Object[]{this, p0}, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), 2131515573, -2131515570, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 977210850);
    }

    private final void IsEnabledMessage() {
        FlutterError(SimpleSubtitleDecoder.IsEnabledMessageCompanion(), new Object[]{this}, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), 1993348281, -1993348280, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_date_picker_switch_to_calendar_mode).substring(6, 7).length() + 1753774799);
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(AddSymbolActivity addSymbolActivity, AddSymbolViewModelState addSymbolViewModelState) {
        return (Unit) FlutterError(Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), new Object[]{addSymbolActivity, addSymbolViewModelState}, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), -2092611035, 2092611035, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ Unit ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 81;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApi = WakelockPlusApi();
        int i4 = Messages_gKt + 81;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return unitWakelockPlusApi;
        }
        throw null;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(AddSymbolActivity addSymbolActivity, Boolean bool) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 13;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(addSymbolActivity, bool);
        int i4 = Messages_gKt + 39;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtils;
    }

    public static /* synthetic */ Unit FlutterError(AddSymbolActivity addSymbolActivity, AddSymbolButtonState addSymbolButtonState) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 111;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(addSymbolActivity, addSymbolButtonState);
        int i4 = ToggleMessageCompanion + 97;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return unitColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(AddSymbolActivity addSymbolActivity, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 27;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError(Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), new Object[]{addSymbolActivity, view}, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), 543287417, -543287415, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion());
        } else {
            FlutterError(Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), new Object[]{addSymbolActivity, view}, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), 543287417, -543287415, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion());
            throw null;
        }
    }
}
