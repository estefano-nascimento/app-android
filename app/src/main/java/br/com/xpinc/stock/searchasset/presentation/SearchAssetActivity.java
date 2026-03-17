package br.com.xpinc.stock.searchasset.presentation;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.media.AudioTrack;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import android.widget.FrameLayout;
import android.widget.Toast;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.commons.shared.viewmodel.SafeObserver;
import br.com.xpinc.mobile.commons.base.BaseMvvmActivity;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.ViewModelDelegate;
import br.com.xpinc.mobile.soma.base.ExtentionsKt;
import br.com.xpinc.mobile.soma.feedbackmessage.SomaXpFeedbackMessageView;
import br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailActivity;
import br.com.xpinc.stock.searchasset.R;
import br.com.xpinc.stock.searchasset.databinding.SearchAssetActivityBinding;
import br.com.xpinc.stock.searchasset.presentation.SearchAssetState;
import br.com.xpinc.stock.searchasset.presentation.adapter.SearchAssetAdapter;
import br.com.xpinc.stock.searchasset.presentation.model.AssetUIModel;
import br.com.xpinc.stock.widget.xpviewcomponents.extensions.SomaToolbarExtensionsKt;
import com.dynatrace.android.callback.Callback;
import com.google.common.base.Ascii;
import com.google.firebase.crashlytics.internal.common.CrashlyticsController;
import com.samsung.android.sdk.samsungpay.v2.AppToAppConstants;
import com.samsung.android.sdk.samsungpay.v2.SpaySdk;
import com.xpinc.soma.toolbar.SomaToolbar;
import io.ktor.client.engine.android.AndroidClientEngineKt;
import io.ktor.util.date.GMTDateParser;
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
import o.WakelockPlusApiCompanionExternalSyntheticLambda1;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\u0003J\r\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0003J\u0019\u0010\u0011\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0003R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u00148CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001a\u001a\u00020\u00198CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR\u0016\u0010\f\u001a\u00020\u001d8\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\f\u0010\u001e"}, d2 = {"Lbr/com/xpinc/stock/searchasset/presentation/SearchAssetActivity;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmActivity;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "onDestroy", "Messages_gKt", "ToggleMessageCompanion", "IsEnabledMessage", "WakelockPlusApiCompanion", "FlutterError", "WakelockPlusApi", "Landroid/content/Intent;", "startActivity", "(Landroid/content/Intent;)V", "finish", "Lbr/com/xpinc/stock/searchasset/databinding/SearchAssetActivityBinding;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/stock/searchasset/databinding/SearchAssetActivityBinding;", "ColorUtilsCompanion", "()Lbr/com/xpinc/stock/searchasset/databinding/SearchAssetActivityBinding;", "Lbr/com/xpinc/stock/searchasset/presentation/SearchAssetViewModel;", "ColorUtils", "Lbr/com/xpinc/mobile/commons/base/ViewModelDelegate;", "()Lbr/com/xpinc/stock/searchasset/presentation/SearchAssetViewModel;", "Lbr/com/xpinc/stock/searchasset/presentation/adapter/SearchAssetAdapter;", "Lbr/com/xpinc/stock/searchasset/presentation/adapter/SearchAssetAdapter;", "Companion_"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SearchAssetActivity extends BaseMvvmActivity {
    private static int ArtificialStackFrames;
    private static char ColorUtilsCompanion;

    /* JADX INFO: renamed from: Companion_, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    static final /* synthetic */ KProperty<Object>[] FlutterError;
    private static char ToggleMessage;
    private static char WakelockPlusApi;
    private static char WakelockPlusApiCompanion;
    private final ViewModelDelegate ColorUtils;
    private SearchAssetAdapter IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private SearchAssetActivityBinding FlutterError;
    private static final byte[] $$c = {118, 116, 82, -64};
    private static final int $$d = 162;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {96, 93, 69, 125, 42, -46, 41, -13, 1, 10, -7, -1, -23, Ascii.CAN, Ascii.SO, 0, -18, 6, -2, -34, 44, -2, 3, -15, Ascii.CR, -5, 6, -1, 44, -3, 3, 3, -29, Ascii.US, -11, 3, 7, 38, 9, -1, 0, -15, Ascii.CR, -45, 45, 0, -3, 3};
    private static final int $$b = 251;
    private static int WakelockPlusApiCodec = 1;
    private static int Messages_gKt = 0;
    private static int ToggleMessageCompanion = 1;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x0028). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(byte r6, int r7, int r8) {
        /*
            int r6 = r6 * 3
            int r6 = 1 - r6
            int r7 = r7 * 2
            int r7 = 3 - r7
            byte[] r0 = br.com.xpinc.stock.searchasset.presentation.SearchAssetActivity.$$c
            int r8 = r8 * 3
            int r8 = 107 - r8
            byte[] r1 = new byte[r6]
            r2 = 0
            if (r0 != 0) goto L16
            r3 = r6
            r4 = r2
            goto L28
        L16:
            r3 = r2
        L17:
            int r4 = r3 + 1
            byte r5 = (byte) r8
            r1[r3] = r5
            int r7 = r7 + 1
            if (r4 != r6) goto L26
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L26:
            r3 = r0[r7]
        L28:
            int r8 = r8 + r3
            r3 = r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.searchasset.presentation.SearchAssetActivity.$$e(byte, int, int):java.lang.String");
    }

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
        int i7 = ~i;
        int i8 = ~((~i2) | i7);
        int i9 = (~i5) | (~(i7 | i2));
        int i10 = i2 | i5 | i7;
        int i11 = i5 + i + i6 + (1635157569 * i4) + ((-1141649966) * i3);
        int i12 = i11 * i11;
        int i13 = (((-1186836012) * i5) - 711983104) + (488484398 * i) + (i8 * 1309823443) + (1309823443 * i9) + ((-1309823443) * i10) + (1798307840 * i6) + (1462763520 * i4) + (1566572544 * i3) + (1631846400 * i12);
        int i14 = (i5 * 1521345644) + 2088555610 + (i * 1521346098) + (i8 * (-227)) + (i9 * (-227)) + (i10 * 227) + (i6 * 1521345871) + (i4 * (-1382509809)) + (i3 * 37969358) + (i12 * (-671350784));
        int i15 = i13 + (i14 * i14 * (-1069809664));
        return i15 != 1 ? i15 != 2 ? i15 != 3 ? i15 != 4 ? ColorUtilsCompanion(objArr) : IsEnabledMessage(objArr) : ColorUtils(objArr) : IsEnabledMessageCompanion(objArr) : FlutterError(objArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x0027). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(int r6, int r7, short r8, java.lang.Object[] r9) {
        /*
            int r8 = r8 * 3
            int r8 = 37 - r8
            int r7 = 25 - r7
            int r6 = r6 * 3
            int r6 = r6 + 67
            byte[] r0 = br.com.xpinc.stock.searchasset.presentation.SearchAssetActivity.$$a
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L15
            r6 = r7
            r3 = r8
            r4 = r2
            goto L27
        L15:
            r3 = r2
        L16:
            int r4 = r3 + 1
            byte r5 = (byte) r6
            r1[r3] = r5
            if (r4 != r7) goto L25
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L25:
            r3 = r0[r8]
        L27:
            int r8 = r8 + 1
            int r6 = r6 + r3
            r3 = r4
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.searchasset.presentation.SearchAssetActivity.a(int, int, short, java.lang.Object[]):void");
    }

    public SearchAssetActivity() {
        final SearchAssetActivity searchAssetActivity = this;
        this.ColorUtils = new ViewModelDelegate(Reflection.getOrCreateKotlinClass(SearchAssetViewModel.class), searchAssetActivity, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.stock.searchasset.presentation.SearchAssetActivity$special$$inlined$appViewModel$1
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            private DaggerViewModelFactory IsEnabledMessageCompanion() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 55;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory vmFactory = searchAssetActivity.getVmFactory();
                int i4 = IsEnabledMessage + 25;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return vmFactory;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 19;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory daggerViewModelFactoryIsEnabledMessageCompanion = IsEnabledMessageCompanion();
                int i4 = IsEnabledMessage + 15;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    return daggerViewModelFactoryIsEnabledMessageCompanion;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
    }

    public static final /* synthetic */ SearchAssetViewModel ColorUtilsCompanion(SearchAssetActivity searchAssetActivity) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 109;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            return searchAssetActivity.ColorUtils();
        }
        searchAssetActivity.ColorUtils();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final SearchAssetActivityBinding ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 125;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            SearchAssetActivityBinding searchAssetActivityBinding = this.FlutterError;
            Intrinsics.checkNotNull(searchAssetActivityBinding);
            return searchAssetActivityBinding;
        }
        Intrinsics.checkNotNull(this.FlutterError);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        ArtificialStackFrames = 0;
        IsEnabledMessageCompanion();
        FlutterError = new KProperty[]{Reflection.property1(new PropertyReference1Impl(SearchAssetActivity.class, "viewModel", "getViewModel()Lbr/com/xpinc/stock/searchasset/presentation/SearchAssetViewModel;", 0))};
        INSTANCE = new Companion(null);
        int i = WakelockPlusApiCodec + 89;
        ArtificialStackFrames = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    private final SearchAssetViewModel ColorUtils() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 107;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SearchAssetViewModel searchAssetViewModel = (SearchAssetViewModel) this.ColorUtils.FlutterError(this, FlutterError[0]);
        int i4 = Messages_gKt + 115;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return searchAssetViewModel;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 27;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate(p0);
        this.FlutterError = SearchAssetActivityBinding.FlutterError(getLayoutInflater());
        setContentView(ColorUtilsCompanion().ColorUtilsCompanion());
        getLifecycle().addObserver(ColorUtils());
        IsEnabledMessage(-401297576, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{this}, AndroidClientEngineKt.AnonymousClass1.ColorUtilsCompanion(), AndroidClientEngineKt.AnonymousClass1.ColorUtilsCompanion(), 401297580, AndroidClientEngineKt.AnonymousClass1.ColorUtilsCompanion());
        WakelockPlusApi();
        int i4 = ToggleMessageCompanion + 39;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 31;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        this.FlutterError = null;
        super.onDestroy();
        int i4 = Messages_gKt + 115;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        SearchAssetActivity searchAssetActivity = (SearchAssetActivity) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 71;
        Messages_gKt = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            searchAssetActivity.ToggleMessageCompanion();
            searchAssetActivity.IsEnabledMessage();
            searchAssetActivity.WakelockPlusApiCompanion();
            searchAssetActivity.FlutterError();
            int i3 = ToggleMessageCompanion + 99;
            Messages_gKt = i3 % 128;
            if (i3 % 2 == 0) {
                return null;
            }
            throw null;
        }
        searchAssetActivity.ToggleMessageCompanion();
        searchAssetActivity.IsEnabledMessage();
        searchAssetActivity.WakelockPlusApiCompanion();
        searchAssetActivity.FlutterError();
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        SearchAssetActivity searchAssetActivity = (SearchAssetActivity) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 97;
        Messages_gKt = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(searchAssetActivity, "");
            searchAssetActivity.onBackPressed();
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(searchAssetActivity, "");
        searchAssetActivity.onBackPressed();
        int i3 = ToggleMessageCompanion + 1;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        return null;
    }

    private final void ToggleMessageCompanion() {
        int i = 2 % 2;
        SomaToolbar somaToolbar = ColorUtilsCompanion()._CREATION;
        Intrinsics.checkNotNull(somaToolbar);
        String string = getString(R.string.ColorUtilsCompanion);
        Intrinsics.checkNotNullExpressionValue(string, "");
        SomaToolbarExtensionsKt.FlutterError(somaToolbar, this, string, false, 4);
        somaToolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.searchasset.presentation.SearchAssetActivity$$ExternalSyntheticLambda2
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 45;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                SearchAssetActivity.ColorUtilsCompanion(this.ColorUtils, view);
                if (i4 == 0) {
                    int i5 = 10 / 0;
                }
            }
        });
        int i2 = ToggleMessageCompanion + 65;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit IsEnabledMessageCompanion(SearchAssetActivity searchAssetActivity, AssetUIModel assetUIModel) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 95;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(searchAssetActivity, "");
        Intrinsics.checkNotNullParameter(assetUIModel, "");
        searchAssetActivity.ColorUtils().FlutterError(assetUIModel);
        Unit unit = Unit.INSTANCE;
        int i4 = ToggleMessageCompanion + 67;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 54 / 0;
        }
        return unit;
    }

    private final void IsEnabledMessage() {
        int i = 2 % 2;
        this.IsEnabledMessage = new SearchAssetAdapter(new Function1() { // from class: br.com.xpinc.stock.searchasset.presentation.SearchAssetActivity$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 45;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Object[] objArr = {this.ColorUtils, (AssetUIModel) obj};
                Unit unit = (Unit) SearchAssetActivity.IsEnabledMessage(1471987408, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), objArr, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), -1471987408, CrashlyticsController.AnonymousClass5.IsEnabledMessage());
                int i5 = IsEnabledMessageCompanion + 97;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unit;
            }
        });
        RecyclerView recyclerView = ColorUtilsCompanion().ToggleMessage;
        recyclerView.setLayoutManager(new LinearLayoutManager(this, 1, false));
        SearchAssetAdapter searchAssetAdapter = this.IsEnabledMessage;
        if (searchAssetAdapter == null) {
            int i2 = Messages_gKt + 111;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            searchAssetAdapter = null;
        }
        recyclerView.setAdapter(searchAssetAdapter);
        int i4 = ToggleMessageCompanion + 11;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void WakelockPlusApiCompanion() {
        int i = 2 % 2;
        ColorUtilsCompanion()._BOUNDARY.IsEnabledMessage.addTextChangedListener(new TextWatcher() { // from class: br.com.xpinc.stock.searchasset.presentation.SearchAssetActivity$setupSearchView$1
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable p0) {
                int i2 = 2 % 2;
                if (p0 != null) {
                    SearchAssetActivity searchAssetActivity = this.IsEnabledMessage;
                    if (p0.length() < 3) {
                        SearchAssetActivity.ColorUtilsCompanion(searchAssetActivity).IsEnabledMessageCompanion();
                        int i3 = FlutterError + 63;
                        ColorUtilsCompanion = i3 % 128;
                        int i4 = i3 % 2;
                        return;
                    }
                    SearchAssetActivity.ColorUtilsCompanion(searchAssetActivity).ColorUtils(p0.toString());
                }
                int i5 = FlutterError + 43;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence p0, int p1, int p2, int p3) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 119;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    int i4 = 6 / 0;
                }
            }

            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence p0, int p1, int p2, int p3) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 33;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
            }
        });
        ColorUtilsCompanion()._BOUNDARY.IsEnabledMessageCompanion.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.searchasset.presentation.SearchAssetActivity$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 39;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                SearchAssetActivity.FlutterError(this.ColorUtilsCompanion, view);
                int i5 = ColorUtils + 43;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    throw null;
                }
            }
        });
        int i2 = Messages_gKt + 75;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    private static final void IsEnabledMessage(SearchAssetActivity searchAssetActivity) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 57;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(searchAssetActivity, "");
        searchAssetActivity.ColorUtilsCompanion()._BOUNDARY.IsEnabledMessage.getText().clear();
        searchAssetActivity.ColorUtils().IsEnabledMessageCompanion();
        int i4 = Messages_gKt + 13;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void FlutterError() {
        int i = 2 % 2;
        SomaXpFeedbackMessageView somaXpFeedbackMessageView = ColorUtilsCompanion().FlutterError;
        somaXpFeedbackMessageView.setFeedbackMessageState(SomaXpFeedbackMessageView.State.WakelockPlusApiCompanion);
        somaXpFeedbackMessageView.setFeedbackMessageTitle(getString(R.string.FlutterError));
        somaXpFeedbackMessageView.setFeedbackMessageSubtitle(getString(R.string.ColorUtils));
        somaXpFeedbackMessageView.setFeedbackMessageIconAction(new Function0() { // from class: br.com.xpinc.stock.searchasset.presentation.SearchAssetActivity$$ExternalSyntheticLambda3
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 71;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitFlutterError = SearchAssetActivity.FlutterError(this.IsEnabledMessage);
                if (i4 == 0) {
                    int i5 = 46 / 0;
                }
                return unitFlutterError;
            }
        });
        int i2 = Messages_gKt + 1;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 92 / 0;
        }
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        SearchAssetActivity searchAssetActivity = (SearchAssetActivity) objArr[0];
        int i = 2 % 2;
        int i2 = Messages_gKt + 3;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(searchAssetActivity, "");
            searchAssetActivity.ColorUtils().IsEnabledMessage(searchAssetActivity.ColorUtilsCompanion()._BOUNDARY.IsEnabledMessage.getText().toString());
            Unit unit = Unit.INSTANCE;
            throw null;
        }
        Intrinsics.checkNotNullParameter(searchAssetActivity, "");
        searchAssetActivity.ColorUtils().IsEnabledMessage(searchAssetActivity.ColorUtilsCompanion()._BOUNDARY.IsEnabledMessage.getText().toString());
        Unit unit2 = Unit.INSTANCE;
        int i3 = Messages_gKt + 45;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return unit2;
    }

    private final void WakelockPlusApi() {
        int i = 2 % 2;
        ColorUtils().ColorUtilsCompanion().observe(this, new SafeObserver(new Function1() { // from class: br.com.xpinc.stock.searchasset.presentation.SearchAssetActivity$$ExternalSyntheticLambda4
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 17;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Object[] objArr = {this.ColorUtilsCompanion, (SearchAssetState) obj};
                Unit unit = (Unit) SearchAssetActivity.IsEnabledMessage(1048967389, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), objArr, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), -1048967387, CrashlyticsController.AnonymousClass5.IsEnabledMessage());
                int i5 = IsEnabledMessageCompanion + 67;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 96 / 0;
                }
                return unit;
            }
        }));
        int i2 = ToggleMessageCompanion + 89;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 3 / 0;
        }
    }

    private static final Unit ColorUtils(SearchAssetActivity searchAssetActivity, SearchAssetState searchAssetState) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(searchAssetActivity, "");
        if (Intrinsics.areEqual(searchAssetState, SearchAssetState.Init.INSTANCE)) {
            ConstraintLayout constraintLayout = searchAssetActivity.ColorUtilsCompanion().ToggleMessageCompanion;
            Intrinsics.checkNotNullExpressionValue(constraintLayout, "");
            ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{constraintLayout}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
        } else if (Intrinsics.areEqual(searchAssetState, SearchAssetState.Loading.INSTANCE)) {
            ConstraintLayout constraintLayout2 = searchAssetActivity.ColorUtilsCompanion().ToggleMessageCompanion;
            Intrinsics.checkNotNullExpressionValue(constraintLayout2, "");
            ExtentionsKt.FlutterError(constraintLayout2);
            FrameLayout frameLayout = searchAssetActivity.ColorUtilsCompanion().WakelockPlusApiCompanionExternalSyntheticLambda1;
            Intrinsics.checkNotNullExpressionValue(frameLayout, "");
            ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{frameLayout}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
            RecyclerView recyclerView = searchAssetActivity.ColorUtilsCompanion().ToggleMessage;
            Intrinsics.checkNotNullExpressionValue(recyclerView, "");
            ExtentionsKt.FlutterError(recyclerView);
            FrameLayout frameLayout2 = searchAssetActivity.ColorUtilsCompanion().WakelockPlusApi;
            Intrinsics.checkNotNullExpressionValue(frameLayout2, "");
            ExtentionsKt.FlutterError(frameLayout2);
            ConstraintLayout constraintLayout3 = searchAssetActivity.ColorUtilsCompanion().IsEnabledMessageCompanion;
            Intrinsics.checkNotNullExpressionValue(constraintLayout3, "");
            ExtentionsKt.FlutterError(constraintLayout3);
        } else if (Intrinsics.areEqual(searchAssetState, SearchAssetState.Empty.INSTANCE)) {
            int i2 = Messages_gKt + 43;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            FrameLayout frameLayout3 = searchAssetActivity.ColorUtilsCompanion().WakelockPlusApiCompanionExternalSyntheticLambda1;
            Intrinsics.checkNotNullExpressionValue(frameLayout3, "");
            ExtentionsKt.FlutterError(frameLayout3);
            RecyclerView recyclerView2 = searchAssetActivity.ColorUtilsCompanion().ToggleMessage;
            Intrinsics.checkNotNullExpressionValue(recyclerView2, "");
            ExtentionsKt.FlutterError(recyclerView2);
            ConstraintLayout constraintLayout4 = searchAssetActivity.ColorUtilsCompanion().IsEnabledMessageCompanion;
            Intrinsics.checkNotNullExpressionValue(constraintLayout4, "");
            ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{constraintLayout4}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
        } else if (Intrinsics.areEqual(searchAssetState, SearchAssetState.Error.INSTANCE)) {
            FrameLayout frameLayout4 = searchAssetActivity.ColorUtilsCompanion().WakelockPlusApiCompanionExternalSyntheticLambda1;
            Intrinsics.checkNotNullExpressionValue(frameLayout4, "");
            ExtentionsKt.FlutterError(frameLayout4);
            FrameLayout frameLayout5 = searchAssetActivity.ColorUtilsCompanion().WakelockPlusApi;
            Intrinsics.checkNotNullExpressionValue(frameLayout5, "");
            ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{frameLayout5}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
        } else {
            SearchAssetAdapter searchAssetAdapter = null;
            if (searchAssetState instanceof SearchAssetState.Success) {
                FrameLayout frameLayout6 = searchAssetActivity.ColorUtilsCompanion().WakelockPlusApiCompanionExternalSyntheticLambda1;
                Intrinsics.checkNotNullExpressionValue(frameLayout6, "");
                ExtentionsKt.FlutterError(frameLayout6);
                RecyclerView recyclerView3 = searchAssetActivity.ColorUtilsCompanion().ToggleMessage;
                Intrinsics.checkNotNullExpressionValue(recyclerView3, "");
                ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{recyclerView3}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
                SearchAssetAdapter searchAssetAdapter2 = searchAssetActivity.IsEnabledMessage;
                if (searchAssetAdapter2 == null) {
                    int i4 = ToggleMessageCompanion + 65;
                    Messages_gKt = i4 % 128;
                    if (i4 % 2 != 0) {
                        Intrinsics.throwUninitializedPropertyAccessException("");
                        throw null;
                    }
                    Intrinsics.throwUninitializedPropertyAccessException("");
                } else {
                    searchAssetAdapter = searchAssetAdapter2;
                }
                searchAssetAdapter.IsEnabledMessage(((SearchAssetState.Success) searchAssetState).IsEnabledMessageCompanion());
                searchAssetActivity.ColorUtilsCompanion().ToggleMessage.scrollToPosition(0);
            } else {
                if (!(searchAssetState instanceof SearchAssetState.AssetPicked)) {
                    throw new NoWhenBranchMatchedException();
                }
                int i5 = Messages_gKt + 107;
                ToggleMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    WatchlistDetailActivity.Companion companion = WatchlistDetailActivity.INSTANCE;
                    searchAssetActivity.startActivity(WatchlistDetailActivity.Companion.ColorUtilsCompanion(searchAssetActivity, ((SearchAssetState.AssetPicked) searchAssetState).ColorUtils().getSymbol()));
                    throw null;
                }
                WatchlistDetailActivity.Companion companion2 = WatchlistDetailActivity.INSTANCE;
                searchAssetActivity.startActivity(WatchlistDetailActivity.Companion.ColorUtilsCompanion(searchAssetActivity, ((SearchAssetState.AssetPicked) searchAssetState).ColorUtils().getSymbol()));
            }
        }
        return Unit.INSTANCE;
    }

    private static void b(int i, char[] cArr, Object[] objArr) throws Throwable {
        int i2 = 2 % 2;
        WakelockPlusApiCompanionExternalSyntheticLambda1 wakelockPlusApiCompanionExternalSyntheticLambda1 = new WakelockPlusApiCompanionExternalSyntheticLambda1();
        char[] cArr2 = new char[cArr.length];
        wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion = 0;
        char[] cArr3 = new char[2];
        int i3 = $10 + 19;
        $11 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 5 % 4;
        }
        while (wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion < cArr.length) {
            int i5 = $10 + 95;
            $11 = i5 % 128;
            int i6 = i5 % 2;
            cArr3[0] = cArr[wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion];
            cArr3[1] = cArr[wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion + 1];
            int i7 = 58224;
            for (int i8 = 0; i8 < 16; i8++) {
                int i9 = $10 + 39;
                $11 = i9 % 128;
                int i10 = i9 % 2;
                char c = cArr3[1];
                char c2 = cArr3[0];
                try {
                    Object[] objArr2 = {Integer.valueOf(c), Integer.valueOf((c2 + i7) ^ ((c2 << 4) + ((char) (((long) ToggleMessage) ^ 4302155562274205189L)))), Integer.valueOf(c2 >>> 5), Integer.valueOf(WakelockPlusApi)};
                    Object objColorUtils = ICustomTabsService.ColorUtils(-482195779);
                    if (objColorUtils == null) {
                        byte b = (byte) 0;
                        byte b2 = b;
                        objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) (TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 1), (ViewConfiguration.getScrollBarSize() >> 8) + 907, 37 - ExpandableListView.getPackedPositionType(0L), 418503545, false, $$e(b, b2, b2), new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE});
                    }
                    char cCharValue = ((Character) ((Method) objColorUtils).invoke(null, objArr2)).charValue();
                    cArr3[1] = cCharValue;
                    Object[] objArr3 = {Integer.valueOf(cArr3[0]), Integer.valueOf((cCharValue + i7) ^ ((cCharValue << 4) + ((char) (((long) ColorUtilsCompanion) ^ 4302155562274205189L)))), Integer.valueOf(cCharValue >>> 5), Integer.valueOf(WakelockPlusApiCompanion)};
                    Object objColorUtils2 = ICustomTabsService.ColorUtils(-482195779);
                    if (objColorUtils2 == null) {
                        byte b3 = (byte) 0;
                        byte b4 = b3;
                        objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) Color.blue(0), (ViewConfiguration.getLongPressTimeout() >> 16) + 907, 37 - (ViewConfiguration.getScrollBarSize() >> 8), 418503545, false, $$e(b3, b4, b4), new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE});
                    }
                    cArr3[0] = ((Character) ((Method) objColorUtils2).invoke(null, objArr3)).charValue();
                    i7 -= 40503;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }
            cArr2[wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion] = cArr3[0];
            cArr2[wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion + 1] = cArr3[1];
            Object[] objArr4 = {wakelockPlusApiCompanionExternalSyntheticLambda1, wakelockPlusApiCompanionExternalSyntheticLambda1};
            Object objColorUtils3 = ICustomTabsService.ColorUtils(2009783849);
            if (objColorUtils3 == null) {
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getFadingEdgeLength() >> 16), 47 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), 27 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), -1938209811, false, "l", new Class[]{Object.class, Object.class});
            }
            ((Method) objColorUtils3).invoke(null, objArr4);
        }
        objArr[0] = new String(cArr2, 0, i);
    }

    @Override // android.app.Activity, android.content.ContextWrapper, android.content.Context
    public final void startActivity(Intent p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 79;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            super.startActivity(p0);
            overridePendingTransition(br.com.xpinc.stock.shared.R.anim.ColorUtilsCompanion, br.com.xpinc.stock.shared.R.anim.IsEnabledMessageCompanion);
            int i3 = 80 / 0;
        } else {
            super.startActivity(p0);
            overridePendingTransition(br.com.xpinc.stock.shared.R.anim.ColorUtilsCompanion, br.com.xpinc.stock.shared.R.anim.IsEnabledMessageCompanion);
        }
    }

    @Override // android.app.Activity
    public final void finish() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 17;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.finish();
        overridePendingTransition(br.com.xpinc.stock.shared.R.anim.IsEnabledMessageCompanion, br.com.xpinc.stock.shared.R.anim.IsEnabledMessage);
        int i4 = Messages_gKt + 39;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX INFO: renamed from: br.com.xpinc.stock.searchasset.presentation.SearchAssetActivity$Companion_, reason: from kotlin metadata */
    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/searchasset/presentation/SearchAssetActivity$Companion_;", "", "<init>", "()V", "Landroid/content/Context;", "p0", "Landroid/content/Intent;", "IsEnabledMessage", "(Landroid/content/Context;)Landroid/content/Intent;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int IsEnabledMessage;

        private Companion() {
        }

        public static Intent IsEnabledMessage(Context p0) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intent intent = new Intent(p0, (Class<?>) SearchAssetActivity.class);
            int i2 = ColorUtils + 57;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return intent;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        char c;
        char c2;
        int i = 2 % 2;
        int i2 = Messages_gKt + 55;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char minimumFlingVelocity = (char) (ViewConfiguration.getMinimumFlingVelocity() >> 16);
            int longPressTimeout = 872 - (ViewConfiguration.getLongPressTimeout() >> 16);
            int capsMode = 35 - TextUtils.getCapsMode("", 0, 0);
            byte[] bArr = $$a;
            Object[] objArr2 = new Object[1];
            a((byte) (-bArr[18]), bArr[15], (byte) (-bArr[34]), objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(minimumFlingVelocity, longPressTimeout, capsMode, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.st_desc_quiz_without_title).substring(2, 3).length() + 21, new char[]{28988, 17116, 36269, 61168, 41175, 35141, 55663, 63875, 26626, 4910, 2870, 17364, 24060, 29942, 40666, 7760, 23485, 10195, 11197, 3719, 42693, 13886}, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b(View.resolveSize(0, 0) + 15, new char[]{45964, 3613, 65403, 9706, 797, 50864, 18675, 33346, 4956, 43184, 65324, 42858, 37498, 28427, 48733, 21361}, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char gidForName = (char) (Process.getGidForName("") + 1);
            int i4 = (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 872;
            int iNormalizeMetaState = 35 - KeyEvent.normalizeMetaState(0);
            Object[] objArr5 = new Object[1];
            a(r16[15], (byte) (-$$a[23]), r16[22], objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(gidForName, i4, iNormalizeMetaState, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char cNormalizeMetaState = (char) KeyEvent.normalizeMetaState(0);
                int scrollBarFadeDuration = 872 - (ViewConfiguration.getScrollBarFadeDuration() >> 16);
                int threadPriority = ((Process.getThreadPriority(0) + 20) >> 6) + 35;
                byte[] bArr2 = $$a;
                Object[] objArr6 = new Object[1];
                a(bArr2[8], bArr2[24], bArr2[15], objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(cNormalizeMetaState, scrollBarFadeDuration, threadPriority, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            Object[] objArr8 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i5 = ((int[]) objArr7[2])[0];
            int i6 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int i7 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 286520129;
            int i8 = (-545097528) + (((~((~i7) | (-178145297))) | (~(1071634683 | i7))) * (-302)) + ((~((-178145297) | i7)) * SpaySdk.ERROR_SPAY_FMM_LOCK) + (((~(i7 | 893489387)) | 809533538) * 302) + 1269084254;
            int i9 = (i8 << 13) ^ i8;
            int i10 = i9 ^ (i9 >>> 17);
            ((int[]) objArr8[0])[0] = i10 ^ (i10 << 5);
            int i11 = Messages_gKt + 61;
            ToggleMessageCompanion = i11 % 128;
            int i12 = i11 % 2;
            objArr = objArr8;
            c2 = 3;
            c = 2;
        } else {
            Object[] objArr9 = new Object[1];
            b(15 - TextUtils.lastIndexOf("", '0', 0), new char[]{62233, 49235, 19566, 43497, GMTDateParser.YEAR, 23847, 28988, 17116, 48932, '(', 21726, 48941, 52074, 33899, 14903, 46881}, objArr9);
            Class<?> cls2 = Class.forName((String) objArr9[0]);
            Object[] objArr10 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() - 2, new char[]{30768, 7812, 53821, 60670, 1416, 15463, 45689, 4692, 30963, 64657, 18985, 56196, 14745, 50567, 33329, 22326}, objArr10);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr10[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr11 = {-1352819368};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (((byte) KeyEvent.getModifierMetaStateMask()) + 1), Color.red(0) + 1188, (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 32, 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr12 = {Integer.valueOf(iIntValue), 0, 1269084254, ((Constructor) objColorUtils4).newInstance(objArr11), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char touchSlop = (char) (ViewConfiguration.getTouchSlop() >> 8);
                    int keyRepeatDelay = 872 - (ViewConfiguration.getKeyRepeatDelay() >> 16);
                    int i13 = 36 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1));
                    byte[] bArr3 = $$a;
                    Object[] objArr13 = new Object[1];
                    a(bArr3[8], bArr3[24], bArr3[15], objArr13);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(touchSlop, keyRepeatDelay, i13, -905420359, false, (String) objArr13[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) View.MeasureSpec.getSize(0), (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 1089, KeyEvent.keyCodeFromString("") + 52), Boolean.TYPE});
                }
                objArr = (Object[]) ((Method) objColorUtils5).invoke(null, objArr12);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char offsetBefore = (char) TextUtils.getOffsetBefore("", 0);
                    int deadChar = KeyEvent.getDeadChar(0, 0) + 872;
                    int defaultSize = View.getDefaultSize(0, 0) + 35;
                    byte[] bArr4 = $$a;
                    Object[] objArr14 = new Object[1];
                    a(bArr4[8], bArr4[24], bArr4[15], objArr14);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(offsetBefore, deadChar, defaultSize, 1224434860, false, (String) objArr14[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr);
                try {
                    Object[] objArr15 = new Object[1];
                    b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 4, new char[]{28988, 17116, 36269, 61168, 41175, 35141, 55663, 63875, 26626, 4910, 2870, 17364, 24060, 29942, 40666, 7760, 23485, 10195, 11197, 3719, 42693, 13886}, objArr15);
                    Class<?> cls3 = Class.forName((String) objArr15[0]);
                    Object[] objArr16 = new Object[1];
                    b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.zxing_msg_camera_framework_bug).substring(18, 19).codePointAt(0) - 17, new char[]{45964, 3613, 65403, 9706, 797, 50864, 18675, 33346, 4956, 43184, 65324, 42858, 37498, 28427, 48733, 21361}, objArr16);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr16[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char cRgb = (char) ((-16777216) - Color.rgb(0, 0, 0));
                        int iLastIndexOf = TextUtils.lastIndexOf("", '0', 0, 0) + 873;
                        int iIndexOf = 34 - TextUtils.indexOf((CharSequence) "", '0', 0, 0);
                        Object[] objArr17 = new Object[1];
                        a(r11[15], (byte) (-$$a[23]), r11[22], objArr17);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(cRgb, iLastIndexOf, iIndexOf, -1719256914, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char scrollBarFadeDuration2 = (char) (ViewConfiguration.getScrollBarFadeDuration() >> 16);
                        int iLastIndexOf2 = 871 - TextUtils.lastIndexOf("", '0', 0);
                        int windowTouchSlop = 35 - (ViewConfiguration.getWindowTouchSlop() >> 8);
                        byte[] bArr5 = $$a;
                        Object[] objArr18 = new Object[1];
                        a((byte) (-bArr5[18]), bArr5[15], (byte) (-bArr5[34]), objArr18);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(scrollBarFadeDuration2, iLastIndexOf2, windowTouchSlop, 573025130, false, (String) objArr18[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
                    int i14 = Messages_gKt + 11;
                    ToggleMessageCompanion = i14 % 128;
                    c = 2;
                    int i15 = i14 % 2;
                    c2 = 3;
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
        int i16 = ((int[]) objArr[c2])[0];
        int i17 = ((int[]) objArr[c])[0];
        if (i17 == i16) {
            Object[] objArr19 = new Object[4];
            objArr19[0] = new int[1];
            objArr19[c] = new int[]{i};
            objArr19[3] = new int[]{i};
            int i18 = ((int[]) objArr[0])[0];
            int i19 = ((int[]) objArr[c])[0];
            int i20 = ((int[]) objArr[3])[0];
            objArr19[1] = (String[]) objArr[1];
            int iIdentityHashCode = System.identityHashCode(this);
            int i21 = i18 + (-1085465046) + (((~((~iIdentityHashCode) | (-529624727))) | 625965806) * (-235)) + (((~((-529624727) | iIdentityHashCode)) | 625965806) * (-470)) + (((~(iIdentityHashCode | (-445645841))) | 541986920) * 235);
            int i22 = (i21 << 13) ^ i21;
            int i23 = i22 ^ (i22 >>> 17);
            ((int[]) objArr19[0])[0] = i23 ^ (i23 << 5);
            return;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr2 = (String[]) objArr[1];
        if (strArr2 != null) {
            int i24 = Messages_gKt;
            int i25 = i24 + 63;
            ToggleMessageCompanion = i25 % 128;
            int i26 = 2;
            int i27 = (i25 % 2 == 0 ? 0 : 1) ^ 1;
            int i28 = i24 + 41;
            ToggleMessageCompanion = i28 % 128;
            int i29 = i28 % 2;
            while (i27 < strArr2.length) {
                int i30 = ToggleMessageCompanion + 51;
                Messages_gKt = i30 % 128;
                int i31 = i30 % i26;
                arrayList.add(strArr2[i27]);
                i27++;
                i26 = 2;
            }
        }
        Toast.makeText((Context) null, i17 / (((i17 - 1) * i17) % 2), 0).show();
        Object[] objArr20 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i32 = ((int[]) objArr[0])[0];
        int i33 = ((int[]) objArr[2])[0];
        int i34 = ((int[]) objArr[3])[0];
        String[] strArr3 = (String[]) objArr[1];
        int iIdentityHashCode2 = System.identityHashCode(this);
        int i35 = ~iIdentityHashCode2;
        int i36 = i32 + (-1595441432) + (((~((-418314376) | i35)) | 737276157) * 519) + (((~(i35 | (-269355011))) | (~(1006631167 | iIdentityHashCode2))) * AppToAppConstants.ERROR_AUTH_CODE_MAX_TRY_REACHED) + (((~(iIdentityHashCode2 | 737276157)) | 418314375) * 519);
        int i37 = (i36 << 13) ^ i36;
        int i38 = i37 ^ (i37 >>> 17);
        ((int[]) objArr20[0])[0] = i38 ^ (i38 << 5);
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        SearchAssetActivity searchAssetActivity = (SearchAssetActivity) objArr[0];
        SearchAssetState searchAssetState = (SearchAssetState) objArr[1];
        int i = 2 % 2;
        int i2 = Messages_gKt + 79;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(searchAssetActivity, searchAssetState);
        int i4 = Messages_gKt + 41;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return unitColorUtils;
        }
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        SearchAssetActivity searchAssetActivity = (SearchAssetActivity) objArr[0];
        AssetUIModel assetUIModel = (AssetUIModel) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 19;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion(searchAssetActivity, assetUIModel);
            throw null;
        }
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(searchAssetActivity, assetUIModel);
        int i3 = ToggleMessageCompanion + 113;
        Messages_gKt = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 63 / 0;
        }
        return unitIsEnabledMessageCompanion;
    }

    static void IsEnabledMessageCompanion() {
        ColorUtilsCompanion = (char) 25163;
        WakelockPlusApiCompanion = (char) 47178;
        ToggleMessage = (char) 2263;
        WakelockPlusApi = (char) 50327;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 29;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 21;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        int i4 = ToggleMessageCompanion + 1;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 9;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        int i4 = Messages_gKt + 45;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private void Messages_gKt() {
        IsEnabledMessage(-401297576, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{this}, AndroidClientEngineKt.AnonymousClass1.ColorUtilsCompanion(), AndroidClientEngineKt.AnonymousClass1.ColorUtilsCompanion(), 401297580, AndroidClientEngineKt.AnonymousClass1.ColorUtilsCompanion());
    }

    private static final void ColorUtils(SearchAssetActivity searchAssetActivity) {
        IsEnabledMessage(355482274, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{searchAssetActivity}, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), -355482273, CrashlyticsController.AnonymousClass5.IsEnabledMessage());
    }

    private static final Unit IsEnabledMessageCompanion(SearchAssetActivity searchAssetActivity) {
        Object[] objArr = {searchAssetActivity};
        return (Unit) IsEnabledMessage(-1599730732, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), objArr, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 1599730735, CrashlyticsController.AnonymousClass5.IsEnabledMessage());
    }

    /* JADX WARN: Finally extract failed */
    private static /* synthetic */ void IsEnabledMessageCompanion(SearchAssetActivity searchAssetActivity, View view) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 23;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                IsEnabledMessage(355482274, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{searchAssetActivity}, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), -355482273, CrashlyticsController.AnonymousClass5.IsEnabledMessage());
                Callback.onClick_exit();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            IsEnabledMessage(355482274, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{searchAssetActivity}, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), -355482273, CrashlyticsController.AnonymousClass5.IsEnabledMessage());
            Callback.onClick_exit();
            int i4 = ToggleMessageCompanion + 27;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ void IsEnabledMessage(SearchAssetActivity searchAssetActivity, View view) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 87;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            IsEnabledMessage(searchAssetActivity);
            Callback.onClick_exit();
            int i4 = ToggleMessageCompanion + 1;
            Messages_gKt = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 40 / 0;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public static /* synthetic */ void FlutterError(SearchAssetActivity searchAssetActivity, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 117;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(searchAssetActivity, view);
        int i4 = Messages_gKt + 45;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(SearchAssetActivity searchAssetActivity, SearchAssetState searchAssetState) {
        Object[] objArr = {searchAssetActivity, searchAssetState};
        return (Unit) IsEnabledMessage(1048967389, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), objArr, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), -1048967387, CrashlyticsController.AnonymousClass5.IsEnabledMessage());
    }

    public static /* synthetic */ Unit FlutterError(SearchAssetActivity searchAssetActivity) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 33;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) IsEnabledMessage(-1599730732, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{searchAssetActivity}, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 1599730735, CrashlyticsController.AnonymousClass5.IsEnabledMessage());
        int i4 = Messages_gKt + 113;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessage(SearchAssetActivity searchAssetActivity, AssetUIModel assetUIModel) {
        Object[] objArr = {searchAssetActivity, assetUIModel};
        return (Unit) IsEnabledMessage(1471987408, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), objArr, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), -1471987408, CrashlyticsController.AnonymousClass5.IsEnabledMessage());
    }

    public static /* synthetic */ void ColorUtilsCompanion(SearchAssetActivity searchAssetActivity, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 125;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(searchAssetActivity, view);
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = ToggleMessageCompanion + 97;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 30 / 0;
        }
    }
}
