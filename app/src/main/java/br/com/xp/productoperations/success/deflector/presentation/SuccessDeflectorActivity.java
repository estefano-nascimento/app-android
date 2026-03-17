package br.com.xp.productoperations.success.deflector.presentation;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import android.widget.Toast;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.MutableLiveData;
import br.com.xp.components.XPValueSelectorView;
import br.com.xp.productoperations.R;
import br.com.xp.productoperations.databinding.ActivityRedemptionDeflectorSuccessBinding;
import br.com.xp.productoperations.databinding.DeflectorInfoSuccessBinding;
import br.com.xp.productoperations.success.deflector.data.model.AssetRecommendationCard;
import br.com.xp.productoperations.success.deflector.data.model.AssetRecommendationSection;
import br.com.xp.productoperations.success.deflector.domain.model.SuccessDeflectorVO;
import br.com.xp.productoperations.success.domain.model.SuccessViewInfo;
import br.com.xp.shared.extensions.StringExtensionsKt;
import br.com.xpinc.mobile.commons.base.BaseMvvmActivity;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.ViewModelDelegate;
import br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt;
import br.com.xpinc.mobile.commons.livedata.SafeObserver;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.TsExtractor;
import com.dynatrace.android.callback.Callback;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.google.android.gms.common.api.Api;
import com.google.common.base.Ascii;
import com.samsung.android.sdk.samsungpay.v2.payment.MstManager;
import com.xpinc.soma.bottomnavigation.SomaBottomSheetDialog;
import com.xpinc.soma.toolbar.SomaToolbar;
import com.xpinc.soma.utils.ContextExtensionKt;
import com.xpinc.soma.utils.ViewExtentionKt;
import com.xpinc.soma.view.StateComponent;
import io.reactivex.internal.operators.flowable.FlowableSamplePublisher;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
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
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 )2\u00020\u0001:\u0001)B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u0003J\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0013\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\u0003J\u000f\u0010\u0016\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0003J\u0019\u0010\u0010\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u0010\u0010\u0018J\u0017\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u0016\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001b\u0010\u0003J\u0015\u0010\u0013\u001a\u00020\u001d*\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b\u0013\u0010\u001eR\u0016\u0010\u0013\u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0010\u0010 R\u001b\u0010\t\u001a\u00020!8CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\"\u001a\u0004\b\u0010\u0010#R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020%0$8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010&R\u001c\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020%0'8\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u001b\u0010("}, d2 = {"Lbr/com/xp/productoperations/success/deflector/presentation/SuccessDeflectorActivity;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmActivity;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "IsEnabledMessage", "ToggleMessage", "WakelockPlusApi", "WakelockPlusApiCompanion", "Messages_gKt", "ToggleMessageCompanion", "", "FlutterError", "(Ljava/lang/String;)V", "Lcom/xpinc/soma/view/StateComponent$State;", "IsEnabledMessageCompanion", "(Lcom/xpinc/soma/view/StateComponent$State;)V", "ArtificialStackFrames", "ColorUtilsCompanion", "Lbr/com/xp/productoperations/success/deflector/data/model/AssetRecommendationSection;", "(Lbr/com/xp/productoperations/success/deflector/data/model/AssetRecommendationSection;)V", "Lbr/com/xp/productoperations/success/deflector/domain/model/SuccessDeflectorVO;", "(Lbr/com/xp/productoperations/success/deflector/domain/model/SuccessDeflectorVO;)V", "ColorUtils", "Landroidx/recyclerview/widget/RecyclerView;", "", "(Landroidx/recyclerview/widget/RecyclerView;)I", "Lbr/com/xp/productoperations/databinding/ActivityRedemptionDeflectorSuccessBinding;", "Lbr/com/xp/productoperations/databinding/ActivityRedemptionDeflectorSuccessBinding;", "Lbr/com/xp/productoperations/success/deflector/presentation/SuccessDeflectorViewModel;", "Lbr/com/xpinc/mobile/commons/base/ViewModelDelegate;", "()Lbr/com/xp/productoperations/success/deflector/presentation/SuccessDeflectorViewModel;", "Lcom/xpinc/soma/bottomnavigation/SomaBottomSheetDialog$Builder;", "Lbr/com/xp/productoperations/success/deflector/presentation/RedemptionRulesBottomSheet;", "Lcom/xpinc/soma/bottomnavigation/SomaBottomSheetDialog$Builder;", "Lcom/xpinc/soma/bottomnavigation/SomaBottomSheetDialog;", "Lcom/xpinc/soma/bottomnavigation/SomaBottomSheetDialog;", "Companion_"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SuccessDeflectorActivity extends BaseMvvmActivity {

    /* JADX INFO: renamed from: Companion_, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    static final /* synthetic */ KProperty<Object>[] IsEnabledMessage;
    private static int WakelockPlusApi;
    private static int[] WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private SomaBottomSheetDialog<RedemptionRulesBottomSheet> ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final SomaBottomSheetDialog.Builder<RedemptionRulesBottomSheet> ColorUtils = new SomaBottomSheetDialog.Builder<>();

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private ActivityRedemptionDeflectorSuccessBinding IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final ViewModelDelegate IsEnabledMessage;
    private static final byte[] $$c = {Ascii.US, 10, 97, -60};
    private static final int $$d = 243;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {Ascii.FF, -121, 59, -20, -42, 46, -41, Ascii.CR, -1, -10, 7, 1, Ascii.ETB, -24, -14, 0, Ascii.DC2, -6, 2, 34, -44, 2, -3, Ascii.SI, -13, 5, -6, 1, -44, 3, -3, -3, Ascii.GS, -31, Ascii.VT, -3, -7, -38, -9, 1, 0, Ascii.SI, -13, 45, -45, 0, 3, -3};
    private static final int $$b = TsExtractor.TS_STREAM_TYPE_AC3;
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 0;
    private static int Messages_gKt = 1;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0028 -> B:11:0x002d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(int r6, short r7, short r8) {
        /*
            int r7 = r7 * 2
            int r7 = 4 - r7
            byte[] r0 = br.com.xp.productoperations.success.deflector.presentation.SuccessDeflectorActivity.$$c
            int r6 = r6 * 3
            int r6 = 1 - r6
            int r8 = r8 * 8
            int r8 = r8 + 103
            byte[] r1 = new byte[r6]
            r2 = 0
            if (r0 != 0) goto L17
            r4 = r6
            r8 = r7
            r3 = r2
            goto L2d
        L17:
            r3 = r2
        L18:
            r5 = r8
            r8 = r7
            r7 = r5
            byte r4 = (byte) r7
            r1[r3] = r4
            int r3 = r3 + 1
            if (r3 != r6) goto L28
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L28:
            r4 = r0[r8]
            r5 = r8
            r8 = r7
            r7 = r5
        L2d:
            int r7 = r7 + 1
            int r4 = -r4
            int r8 = r8 + r4
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.success.deflector.presentation.SuccessDeflectorActivity.$$e(int, short, short):java.lang.String");
    }

    public static /* synthetic */ Object ColorUtils(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i6;
        int i8 = ~i;
        int i9 = (~(i7 | i8)) | (~(i8 | i2));
        int i10 = ~i2;
        int i11 = i9 | (~(i10 | i6 | i));
        int i12 = i6 | i;
        int i13 = i10 | i12;
        int i14 = (~(i2 | i6)) | (~i12);
        int i15 = i6 + i + i4 + (1068639271 * i3) + ((-1919980423) * i5);
        int i16 = i15 * i15;
        int i17 = ((i6 * 1648758371) - 594280448) + (1648758371 * i) + (i11 * (-226102882)) + ((-226102882) * i13) + (226102882 * i14) + (1422655488 * i4) + ((-1693188096) * i3) + (611057664 * i5) + ((-810221568) * i16);
        int i18 = (i6 * 982247175) + 1844138806 + (i * 982247175) + (i11 * (-762)) + (i13 * (-762)) + (i14 * 762) + (i4 * 982246413) + (i3 * 1533776379) + (i5 * 1016546853) + (i16 * (-1070530560));
        int i19 = i17 + (i18 * i18 * 1708326912);
        return i19 != 1 ? i19 != 2 ? i19 != 3 ? i19 != 4 ? FlutterError(objArr) : ColorUtils(objArr) : IsEnabledMessageCompanion(objArr) : IsEnabledMessage(objArr) : ColorUtilsCompanion(objArr);
    }

    private static void a(byte b, byte b2, int i, Object[] objArr) {
        byte[] bArr = $$a;
        int i2 = (b2 * 3) + 67;
        int i3 = 36 - (b * 3);
        byte[] bArr2 = new byte[25 - i];
        int i4 = 24 - i;
        int i5 = -1;
        if (bArr == null) {
            i5 = -1;
            i2 = (-i3) + i4;
            i3 = i3;
        }
        while (true) {
            int i6 = i5 + 1;
            bArr2[i6] = (byte) i2;
            int i7 = i3 + 1;
            if (i6 == i4) {
                objArr[0] = new String(bArr2, 0);
                return;
            }
            i5 = i6;
            i2 = (-bArr[i7]) + i2;
            i3 = i7;
        }
    }

    public SuccessDeflectorActivity() {
        final SuccessDeflectorActivity successDeflectorActivity = this;
        this.IsEnabledMessage = new ViewModelDelegate(Reflection.getOrCreateKotlinClass(SuccessDeflectorViewModel.class), successDeflectorActivity, new Function0<DaggerViewModelFactory>() { // from class: br.com.xp.productoperations.success.deflector.presentation.SuccessDeflectorActivity$special$$inlined$appViewModel$1
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            private DaggerViewModelFactory IsEnabledMessage() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 13;
                ColorUtils = i2 % 128;
                Object obj = null;
                if (i2 % 2 != 0) {
                    successDeflectorActivity.getVmFactory();
                    obj.hashCode();
                    throw null;
                }
                DaggerViewModelFactory vmFactory = successDeflectorActivity.getVmFactory();
                int i3 = ColorUtils + 113;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    return vmFactory;
                }
                obj.hashCode();
                throw null;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 93;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory daggerViewModelFactoryIsEnabledMessage = IsEnabledMessage();
                int i4 = IsEnabledMessageCompanion + 69;
                ColorUtils = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 70 / 0;
                }
                return daggerViewModelFactoryIsEnabledMessage;
            }
        });
    }

    public static final /* synthetic */ int access$getCurrentPosition(SuccessDeflectorActivity successDeflectorActivity, RecyclerView recyclerView) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 17;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        int iIsEnabledMessageCompanion = IsEnabledMessageCompanion(recyclerView);
        int i4 = Messages_gKt + 123;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iIsEnabledMessageCompanion;
    }

    public static final /* synthetic */ void access$handleAction(SuccessDeflectorActivity successDeflectorActivity, String str) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 87;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(-1782892903, new Object[]{successDeflectorActivity, str}, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), Api.AnyClientKey.IsEnabledMessageCompanion(), FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(11) - 378735874, 1782892905);
        int i4 = ToggleMessageCompanion + 87;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public static final /* synthetic */ void access$handleSuccessContent(SuccessDeflectorActivity successDeflectorActivity, SuccessDeflectorVO successDeflectorVO) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 5;
        ToggleMessageCompanion = i2 % 128;
        Object obj = null;
        Object[] objArr = new Object[2];
        if (i2 % 2 != 0) {
            objArr[0] = successDeflectorActivity;
            objArr[1] = successDeflectorVO;
            ColorUtils(2041529628, objArr, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), Api.AnyClientKey.IsEnabledMessageCompanion(), -2041529627);
            throw null;
        }
        objArr[0] = successDeflectorActivity;
        objArr[1] = successDeflectorVO;
        ColorUtils(2041529628, objArr, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), Api.AnyClientKey.IsEnabledMessageCompanion(), -2041529627);
        int i3 = ToggleMessageCompanion + 43;
        Messages_gKt = i3 % 128;
        if (i3 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public static final /* synthetic */ void access$handleViewState(SuccessDeflectorActivity successDeflectorActivity, StateComponent.State state) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 11;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        successDeflectorActivity.IsEnabledMessageCompanion(state);
        if (i3 != 0) {
            throw null;
        }
    }

    static {
        WakelockPlusApi = 1;
        IsEnabledMessageCompanion();
        IsEnabledMessage = new KProperty[]{Reflection.property1(new PropertyReference1Impl(SuccessDeflectorActivity.class, "viewModel", "getViewModel()Lbr/com/xp/productoperations/success/deflector/presentation/SuccessDeflectorViewModel;", 0))};
        INSTANCE = new Companion(null);
        int i = ToggleMessage + 53;
        WakelockPlusApi = i % 128;
        if (i % 2 == 0) {
            int i2 = 57 / 0;
        }
    }

    private final SuccessDeflectorViewModel FlutterError() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 115;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        SuccessDeflectorViewModel successDeflectorViewModel = (SuccessDeflectorViewModel) this.IsEnabledMessage.FlutterError(this, IsEnabledMessage[0]);
        int i4 = Messages_gKt + 17;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return successDeflectorViewModel;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 107;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate(p0);
        ActivityRedemptionDeflectorSuccessBinding activityRedemptionDeflectorSuccessBinding = (ActivityRedemptionDeflectorSuccessBinding) DataBindingUtil.setContentView(this, R.layout.IsEnabledMessage);
        this.IsEnabledMessageCompanion = activityRedemptionDeflectorSuccessBinding;
        ActivityRedemptionDeflectorSuccessBinding activityRedemptionDeflectorSuccessBinding2 = null;
        if (activityRedemptionDeflectorSuccessBinding == null) {
            int i4 = Messages_gKt + 113;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityRedemptionDeflectorSuccessBinding = null;
        }
        activityRedemptionDeflectorSuccessBinding.ColorUtils(FlutterError());
        ActivityRedemptionDeflectorSuccessBinding activityRedemptionDeflectorSuccessBinding3 = this.IsEnabledMessageCompanion;
        if (activityRedemptionDeflectorSuccessBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            activityRedemptionDeflectorSuccessBinding2 = activityRedemptionDeflectorSuccessBinding3;
        }
        activityRedemptionDeflectorSuccessBinding2.setLifecycleOwner(this);
        IsEnabledMessage();
        WakelockPlusApiCompanion();
        ToggleMessageCompanion();
    }

    private final void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 7;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            ToggleMessage();
            WakelockPlusApi();
            int i3 = Messages_gKt + 65;
            ToggleMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            return;
        }
        ToggleMessage();
        WakelockPlusApi();
        throw null;
    }

    private static final void ColorUtils(SuccessDeflectorActivity successDeflectorActivity) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 1;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(successDeflectorActivity, "");
        successDeflectorActivity.onBackPressed();
        int i4 = Messages_gKt + 13;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void ToggleMessage() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 1;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ActivityRedemptionDeflectorSuccessBinding activityRedemptionDeflectorSuccessBinding = this.IsEnabledMessageCompanion;
        if (activityRedemptionDeflectorSuccessBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = Messages_gKt + 39;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            activityRedemptionDeflectorSuccessBinding = null;
        }
        SomaToolbar somaToolbar = activityRedemptionDeflectorSuccessBinding._BOUNDARY;
        setSupportActionBar(somaToolbar);
        somaToolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: br.com.xp.productoperations.success.deflector.presentation.SuccessDeflectorActivity$$ExternalSyntheticLambda5
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i6 = 2 % 2;
                int i7 = IsEnabledMessage + 115;
                IsEnabledMessageCompanion = i7 % 128;
                int i8 = i7 % 2;
                SuccessDeflectorActivity.$r8$lambda$WkHCX4vptTj8iBu7PdU4GYd8FJE(this.ColorUtils, view);
                int i9 = IsEnabledMessageCompanion + 47;
                IsEnabledMessage = i9 % 128;
                int i10 = i9 % 2;
            }
        });
        SuccessDeflectorActivity successDeflectorActivity = this;
        somaToolbar.setBackEnabled(this, true, ContextCompat.getDrawable(successDeflectorActivity, R.drawable.IsEnabledMessageCompanion));
        setTitle(ContextExtensionKt.IsEnabledMessage(successDeflectorActivity));
    }

    private final void WakelockPlusApi() {
        int i = 2 % 2;
        PagerSnapHelper pagerSnapHelper = new PagerSnapHelper();
        ActivityRedemptionDeflectorSuccessBinding activityRedemptionDeflectorSuccessBinding = this.IsEnabledMessageCompanion;
        Object obj = null;
        if (activityRedemptionDeflectorSuccessBinding == null) {
            int i2 = Messages_gKt + 81;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i3 != 0) {
                obj.hashCode();
                throw null;
            }
            int i4 = ToggleMessageCompanion + 73;
            Messages_gKt = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 2 % 3;
            }
            activityRedemptionDeflectorSuccessBinding = null;
        }
        pagerSnapHelper.IsEnabledMessage(activityRedemptionDeflectorSuccessBinding.WakelockPlusApiCompanionExternalSyntheticLambda0);
        int i6 = Messages_gKt + 3;
        ToggleMessageCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            throw null;
        }
    }

    private static final void FlutterError(SuccessDeflectorActivity successDeflectorActivity) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 1;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(successDeflectorActivity, "");
        ColorUtils(740488330, new Object[]{successDeflectorActivity}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.call_notification_decline_action).substring(1, 3).length() + 1107752330, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), Api.AnyClientKey.IsEnabledMessageCompanion(), FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), -740488330);
        int i4 = ToggleMessageCompanion + 43;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private final void WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 43;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        ActivityRedemptionDeflectorSuccessBinding activityRedemptionDeflectorSuccessBinding = this.IsEnabledMessageCompanion;
        ActivityRedemptionDeflectorSuccessBinding activityRedemptionDeflectorSuccessBinding2 = null;
        if (activityRedemptionDeflectorSuccessBinding == null) {
            int i5 = i2 + 55;
            ToggleMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i6 = 15 / 0;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("");
            }
            activityRedemptionDeflectorSuccessBinding = null;
        }
        activityRedemptionDeflectorSuccessBinding.FlutterError.setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.productoperations.success.deflector.presentation.SuccessDeflectorActivity$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i7 = 2 % 2;
                int i8 = ColorUtilsCompanion + 17;
                IsEnabledMessageCompanion = i8 % 128;
                int i9 = i8 % 2;
                SuccessDeflectorActivity.m330$r8$lambda$bXXM27LNx1PC4hHZOxksusoVIY(this.FlutterError, view);
                int i10 = ColorUtilsCompanion + 97;
                IsEnabledMessageCompanion = i10 % 128;
                int i11 = i10 % 2;
            }
        });
        ActivityRedemptionDeflectorSuccessBinding activityRedemptionDeflectorSuccessBinding3 = this.IsEnabledMessageCompanion;
        if (activityRedemptionDeflectorSuccessBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i7 = Messages_gKt + 91;
            ToggleMessageCompanion = i7 % 128;
            if (i7 % 2 != 0) {
                int i8 = 3 % 3;
            }
        } else {
            activityRedemptionDeflectorSuccessBinding2 = activityRedemptionDeflectorSuccessBinding3;
        }
        activityRedemptionDeflectorSuccessBinding2.ColorUtils.setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.productoperations.success.deflector.presentation.SuccessDeflectorActivity$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i9 = 2 % 2;
                int i10 = ColorUtils + 17;
                IsEnabledMessageCompanion = i10 % 128;
                int i11 = i10 % 2;
                SuccessDeflectorActivity.$r8$lambda$RplnrB8pghlzAGQm2ZRlAPJLqgk(this.FlutterError, view);
                int i12 = IsEnabledMessageCompanion + 1;
                ColorUtils = i12 % 128;
                int i13 = i12 % 2;
            }
        });
    }

    private static final void IsEnabledMessage(SuccessDeflectorActivity successDeflectorActivity) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 121;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(successDeflectorActivity, "");
        successDeflectorActivity.finish();
        int i4 = Messages_gKt + 13;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit ColorUtilsCompanion(SuccessDeflectorActivity successDeflectorActivity) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 125;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(successDeflectorActivity, "");
        successDeflectorActivity.ColorUtils();
        Unit unit = Unit.INSTANCE;
        int i4 = Messages_gKt + 45;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final Unit ColorUtils(SomaBottomSheetDialog somaBottomSheetDialog) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 125;
        ToggleMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(somaBottomSheetDialog, "");
            somaBottomSheetDialog.hide();
            Unit unit = Unit.INSTANCE;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(somaBottomSheetDialog, "");
        somaBottomSheetDialog.hide();
        Unit unit2 = Unit.INSTANCE;
        int i3 = ToggleMessageCompanion + 9;
        Messages_gKt = i3 % 128;
        if (i3 % 2 != 0) {
            return unit2;
        }
        throw null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        final SuccessDeflectorActivity successDeflectorActivity = (SuccessDeflectorActivity) objArr[0];
        int i = 2 % 2;
        SomaBottomSheetDialog.Builder<RedemptionRulesBottomSheet> builder = successDeflectorActivity.ColorUtils;
        SuccessDeflectorActivity successDeflectorActivity2 = successDeflectorActivity;
        RedemptionRulesBottomSheet redemptionRulesBottomSheet = new RedemptionRulesBottomSheet(successDeflectorActivity2, null, 2, null);
        Intrinsics.checkNotNullParameter(redemptionRulesBottomSheet, "");
        builder.FlutterError = redemptionRulesBottomSheet;
        RedemptionRulesBottomSheet redemptionRulesBottomSheet2 = (RedemptionRulesBottomSheet) builder.FlutterError;
        if (redemptionRulesBottomSheet2 != null) {
            redemptionRulesBottomSheet2.setOnClose(new Function0() { // from class: br.com.xp.productoperations.success.deflector.presentation.SuccessDeflectorActivity$$ExternalSyntheticLambda3
                private static int ColorUtils = 1;
                private static int FlutterError;

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i2 = 2 % 2;
                    int i3 = ColorUtils + 9;
                    FlutterError = i3 % 128;
                    int i4 = i3 % 2;
                    Unit unit$r8$lambda$6C9VgpVCHhrf5OHjp91AuG9Q5Y0 = SuccessDeflectorActivity.$r8$lambda$6C9VgpVCHhrf5OHjp91AuG9Q5Y0(this.IsEnabledMessageCompanion);
                    int i5 = ColorUtils + 13;
                    FlutterError = i5 % 128;
                    if (i5 % 2 != 0) {
                        int i6 = 86 / 0;
                    }
                    return unit$r8$lambda$6C9VgpVCHhrf5OHjp91AuG9Q5Y0;
                }
            });
        }
        String string = successDeflectorActivity.getString(R.string.Messages_gKt);
        Intrinsics.checkNotNullExpressionValue(string, "");
        Intrinsics.checkNotNullParameter(string, "");
        builder.IsEnabledMessage = string;
        final SomaBottomSheetDialog somaBottomSheetDialogColorUtils = builder.ColorUtils(successDeflectorActivity2);
        somaBottomSheetDialogColorUtils.FlutterError(0.0f);
        somaBottomSheetDialogColorUtils.ColorUtilsCompanion(new Function0() { // from class: br.com.xp.productoperations.success.deflector.presentation.SuccessDeflectorActivity$$ExternalSyntheticLambda4
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit unit$r8$lambda$akJZyK6fzE3zvhvxIdQKF1aB044;
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 91;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    unit$r8$lambda$akJZyK6fzE3zvhvxIdQKF1aB044 = SuccessDeflectorActivity.$r8$lambda$akJZyK6fzE3zvhvxIdQKF1aB044(somaBottomSheetDialogColorUtils);
                    int i4 = 35 / 0;
                } else {
                    unit$r8$lambda$akJZyK6fzE3zvhvxIdQKF1aB044 = SuccessDeflectorActivity.$r8$lambda$akJZyK6fzE3zvhvxIdQKF1aB044(somaBottomSheetDialogColorUtils);
                }
                int i5 = ColorUtils + 3;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unit$r8$lambda$akJZyK6fzE3zvhvxIdQKF1aB044;
            }
        });
        somaBottomSheetDialogColorUtils.getBehavior().setState(3);
        successDeflectorActivity.ColorUtilsCompanion = somaBottomSheetDialogColorUtils;
        somaBottomSheetDialogColorUtils.show();
        int i2 = Messages_gKt + 47;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return null;
    }

    private static final Unit FlutterError(SuccessDeflectorActivity successDeflectorActivity, AssetRecommendationSection assetRecommendationSection) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 59;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(successDeflectorActivity, "");
            successDeflectorActivity.FlutterError(assetRecommendationSection);
            Unit unit = Unit.INSTANCE;
            throw null;
        }
        Intrinsics.checkNotNullParameter(successDeflectorActivity, "");
        successDeflectorActivity.FlutterError(assetRecommendationSection);
        Unit unit2 = Unit.INSTANCE;
        int i3 = Messages_gKt + 25;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return unit2;
        }
        throw null;
    }

    private final void ToggleMessageCompanion() {
        int i = 2 % 2;
        SuccessDeflectorActivity successDeflectorActivity = this;
        FlutterError().ColorUtilsCompanion().observe(successDeflectorActivity, new SuccessDeflectorActivity$sam$androidx_lifecycle_Observer$0(new SuccessDeflectorActivity$setupObservers$1(this)));
        ((MutableLiveData) SuccessDeflectorViewModel.FlutterError(XPValueSelectorView.FlutterError(), 903570785, new Object[]{FlutterError()}, XPValueSelectorView.FlutterError(), -903570783, XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError())).observe(successDeflectorActivity, new SafeObserver(new Function1() { // from class: br.com.xp.productoperations.success.deflector.presentation.SuccessDeflectorActivity$$ExternalSyntheticLambda2
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 7;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unit$r8$lambda$QFSI1pXEiFKeq4aGcM0nrRxzvhY = SuccessDeflectorActivity.$r8$lambda$QFSI1pXEiFKeq4aGcM0nrRxzvhY(this.ColorUtils, (AssetRecommendationSection) obj);
                int i5 = FlutterError + 91;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    return unit$r8$lambda$QFSI1pXEiFKeq4aGcM0nrRxzvhY;
                }
                throw null;
            }
        }));
        FlutterError().IsEnabledMessageCompanion().observe(successDeflectorActivity, new SuccessDeflectorActivity$sam$androidx_lifecycle_Observer$0(new SuccessDeflectorActivity$setupObservers$3(this)));
        FlutterError().ColorUtils().observe(successDeflectorActivity, new SuccessDeflectorActivity$sam$androidx_lifecycle_Observer$0(new SuccessDeflectorActivity$setupObservers$4(this)));
        int i2 = Messages_gKt + 57;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        SuccessDeflectorActivity successDeflectorActivity = (SuccessDeflectorActivity) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 13;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intent intentColorUtils = DeeplinkExtensionsKt.ColorUtils(StringExtensionsKt.IsEnabledMessage(str));
        if (i3 != 0) {
            DeeplinkExtensionsKt.IsEnabledMessage(intentColorUtils, successDeflectorActivity);
            return null;
        }
        DeeplinkExtensionsKt.IsEnabledMessage(intentColorUtils, successDeflectorActivity);
        int i4 = 31 / 0;
        return null;
    }

    private final void IsEnabledMessageCompanion(StateComponent.State p0) {
        int i;
        int i2 = 2 % 2;
        if (p0 == null) {
            int i3 = ToggleMessageCompanion + 103;
            Messages_gKt = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
            i = -1;
        } else {
            i = WhenMappings.$EnumSwitchMapping$0[p0.ordinal()];
            int i4 = ToggleMessageCompanion + 111;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
        }
        if (i == 1) {
            ColorUtilsCompanion();
        } else if (i == 2) {
            ArtificialStackFrames();
        }
    }

    private final void ArtificialStackFrames() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 81;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ActivityRedemptionDeflectorSuccessBinding activityRedemptionDeflectorSuccessBinding = this.IsEnabledMessageCompanion;
        ActivityRedemptionDeflectorSuccessBinding activityRedemptionDeflectorSuccessBinding2 = null;
        if (activityRedemptionDeflectorSuccessBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = Messages_gKt + 93;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            activityRedemptionDeflectorSuccessBinding = null;
        }
        ShimmerFrameLayout shimmerFrameLayout = activityRedemptionDeflectorSuccessBinding.WakelockPlusApiCompanionExternalSyntheticLambda1;
        Intrinsics.checkNotNullExpressionValue(shimmerFrameLayout, "");
        ViewExtentionKt.FlutterError(shimmerFrameLayout);
        ActivityRedemptionDeflectorSuccessBinding activityRedemptionDeflectorSuccessBinding3 = this.IsEnabledMessageCompanion;
        if (activityRedemptionDeflectorSuccessBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            activityRedemptionDeflectorSuccessBinding2 = activityRedemptionDeflectorSuccessBinding3;
        }
        ConstraintLayout constraintLayout = activityRedemptionDeflectorSuccessBinding2.CoroutineDebuggingKt;
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "");
        ViewExtentionKt.IsEnabledMessageCompanion(constraintLayout);
        int i6 = Messages_gKt + 23;
        ToggleMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void ColorUtilsCompanion() {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.productoperations.success.deflector.presentation.SuccessDeflectorActivity.Messages_gKt
            int r1 = r1 + 45
            int r2 = r1 % 128
            br.com.xp.productoperations.success.deflector.presentation.SuccessDeflectorActivity.ToggleMessageCompanion = r2
            int r1 = r1 % r0
            r2 = 0
            java.lang.String r3 = ""
            if (r1 == 0) goto L1a
            br.com.xp.productoperations.databinding.ActivityRedemptionDeflectorSuccessBinding r1 = r5.IsEnabledMessageCompanion
            r4 = 26
            int r4 = r4 / 0
            if (r1 != 0) goto L22
            goto L1e
        L1a:
            br.com.xp.productoperations.databinding.ActivityRedemptionDeflectorSuccessBinding r1 = r5.IsEnabledMessageCompanion
            if (r1 != 0) goto L22
        L1e:
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            r1 = r2
        L22:
            androidx.constraintlayout.widget.ConstraintLayout r1 = r1.CoroutineDebuggingKt
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r3)
            android.view.View r1 = (android.view.View) r1
            com.xpinc.soma.utils.ViewExtentionKt.FlutterError(r1)
            br.com.xp.productoperations.databinding.ActivityRedemptionDeflectorSuccessBinding r1 = r5.IsEnabledMessageCompanion
            if (r1 != 0) goto L3d
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            int r1 = br.com.xp.productoperations.success.deflector.presentation.SuccessDeflectorActivity.ToggleMessageCompanion
            int r1 = r1 + 59
            int r4 = r1 % 128
            br.com.xp.productoperations.success.deflector.presentation.SuccessDeflectorActivity.Messages_gKt = r4
            int r1 = r1 % r0
            goto L3e
        L3d:
            r2 = r1
        L3e:
            com.facebook.shimmer.ShimmerFrameLayout r0 = r2.WakelockPlusApiCompanionExternalSyntheticLambda1
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r3)
            android.view.View r0 = (android.view.View) r0
            com.xpinc.soma.utils.ViewExtentionKt.IsEnabledMessageCompanion(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.success.deflector.presentation.SuccessDeflectorActivity.ColorUtilsCompanion():void");
    }

    private static void b(int i, int[] iArr, Object[] objArr) throws Throwable {
        int length;
        int[] iArr2;
        int i2;
        int i3 = 2 % 2;
        ICustomTabsCallback iCustomTabsCallback = new ICustomTabsCallback();
        char[] cArr = new char[4];
        char[] cArr2 = new char[iArr.length * 2];
        int[] iArr3 = WakelockPlusApiCompanion;
        int i4 = 503835884;
        long j = 0;
        int i5 = 1;
        int i6 = 0;
        if (iArr3 != null) {
            int length2 = iArr3.length;
            int[] iArr4 = new int[length2];
            int i7 = 0;
            while (i7 < length2) {
                int i8 = $10 + 3;
                $11 = i8 % 128;
                int i9 = i8 % 2;
                try {
                    Object[] objArr2 = {Integer.valueOf(iArr3[i7])};
                    Object objColorUtils = ICustomTabsService.ColorUtils(i4);
                    if (objColorUtils == null) {
                        byte b = (byte) 0;
                        byte b2 = b;
                        objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) ((ExpandableListView.getPackedPositionForChild(0, 0) > j ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == j ? 0 : -1)) + 1), (-16774331) - Color.rgb(0, 0, 0), (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 41, -441159384, false, $$e(b, b2, b2), new Class[]{Integer.TYPE});
                    }
                    iArr4[i7] = ((Integer) ((Method) objColorUtils).invoke(null, objArr2)).intValue();
                    i7++;
                    i4 = 503835884;
                    j = 0;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }
            int i10 = $11 + 109;
            $10 = i10 % 128;
            int i11 = i10 % 2;
            iArr3 = iArr4;
        }
        int length3 = iArr3.length;
        int[] iArr5 = new int[length3];
        int[] iArr6 = WakelockPlusApiCompanion;
        long j2 = -1;
        if (iArr6 != null) {
            int i12 = $11 + 21;
            $10 = i12 % 128;
            if (i12 % 2 != 0) {
                length = iArr6.length;
                iArr2 = new int[length];
                i2 = 1;
            } else {
                length = iArr6.length;
                iArr2 = new int[length];
                i2 = 0;
            }
            while (i2 < length) {
                try {
                    Object[] objArr3 = new Object[i5];
                    objArr3[i6] = Integer.valueOf(iArr6[i2]);
                    Object objColorUtils2 = ICustomTabsService.ColorUtils(503835884);
                    if (objColorUtils2 == null) {
                        byte b3 = (byte) i6;
                        byte b4 = b3;
                        objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) ((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) - 1), 2886 - (SystemClock.currentThreadTimeMillis() > j2 ? 1 : (SystemClock.currentThreadTimeMillis() == j2 ? 0 : -1)), ExpandableListView.getPackedPositionType(0L) + 41, -441159384, false, $$e(b3, b4, b4), new Class[]{Integer.TYPE});
                    }
                    iArr2[i2] = ((Integer) ((Method) objColorUtils2).invoke(null, objArr3)).intValue();
                    i2++;
                    j2 = -1;
                    i5 = 1;
                    i6 = 0;
                } catch (Throwable th2) {
                    Throwable cause2 = th2.getCause();
                    if (cause2 == null) {
                        throw th2;
                    }
                    throw cause2;
                }
            }
            iArr6 = iArr2;
        }
        int i13 = i6;
        System.arraycopy(iArr6, i13, iArr5, i13, length3);
        iCustomTabsCallback.ColorUtilsCompanion = i13;
        while (iCustomTabsCallback.ColorUtilsCompanion < iArr.length) {
            int i14 = $11 + 51;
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
                int i18 = $11 + 65;
                $10 = i18 % 128;
                int i19 = i18 % 2;
                iCustomTabsCallback.FlutterError ^= iArr5[i16];
                Object[] objArr4 = {iCustomTabsCallback, Integer.valueOf(ICustomTabsCallback.IsEnabledMessageCompanion(iCustomTabsCallback.FlutterError)), iCustomTabsCallback, iCustomTabsCallback};
                Object objColorUtils3 = ICustomTabsService.ColorUtils(1963206936);
                if (objColorUtils3 == null) {
                    byte b5 = (byte) 0;
                    byte b6 = b5;
                    objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) (1 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1))), 3546 - TextUtils.indexOf((CharSequence) "", '0'), (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 21, -1900563236, false, $$e(b5, b6, (byte) (b6 + 1)), new Class[]{Object.class, Integer.TYPE, Object.class, Object.class});
                }
                int iIntValue = ((Integer) ((Method) objColorUtils3).invoke(null, objArr4)).intValue();
                iCustomTabsCallback.FlutterError = iCustomTabsCallback.IsEnabledMessageCompanion;
                iCustomTabsCallback.IsEnabledMessageCompanion = iIntValue;
                i16++;
                int i20 = $10 + 91;
                $11 = i20 % 128;
                int i21 = i20 % 2;
            }
            int i22 = iCustomTabsCallback.FlutterError;
            iCustomTabsCallback.FlutterError = iCustomTabsCallback.IsEnabledMessageCompanion;
            iCustomTabsCallback.IsEnabledMessageCompanion = i22;
            iCustomTabsCallback.IsEnabledMessageCompanion ^= iArr5[16];
            iCustomTabsCallback.FlutterError ^= iArr5[17];
            int i23 = iCustomTabsCallback.FlutterError;
            int i24 = iCustomTabsCallback.IsEnabledMessageCompanion;
            cArr[0] = (char) (iCustomTabsCallback.FlutterError >>> 16);
            cArr[1] = (char) iCustomTabsCallback.FlutterError;
            cArr[2] = (char) (iCustomTabsCallback.IsEnabledMessageCompanion >>> 16);
            cArr[3] = (char) iCustomTabsCallback.IsEnabledMessageCompanion;
            ICustomTabsCallback.IsEnabledMessageCompanion(iArr5);
            cArr2[iCustomTabsCallback.ColorUtilsCompanion * 2] = cArr[0];
            cArr2[(iCustomTabsCallback.ColorUtilsCompanion * 2) + 1] = cArr[1];
            cArr2[(iCustomTabsCallback.ColorUtilsCompanion * 2) + 2] = cArr[2];
            cArr2[(iCustomTabsCallback.ColorUtilsCompanion * 2) + 3] = cArr[3];
            Object[] objArr5 = {iCustomTabsCallback, iCustomTabsCallback};
            Object objColorUtils4 = ICustomTabsService.ColorUtils(-1478229478);
            if (objColorUtils4 == null) {
                objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getMinimumFlingVelocity() >> 16), AndroidCharacter.getMirror('0') + 'T', (Process.myTid() >> 22) + 24, 1549246430, false, "n", new Class[]{Object.class, Object.class});
            }
            ((Method) objColorUtils4).invoke(null, objArr5);
        }
        objArr[0] = new String(cArr2, 0, i);
    }

    private final void FlutterError(AssetRecommendationSection p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 117;
        ToggleMessageCompanion = i3 % 128;
        final ActivityRedemptionDeflectorSuccessBinding activityRedemptionDeflectorSuccessBinding = null;
        if (i3 % 2 != 0) {
            throw null;
        }
        if (p0 != null) {
            ActivityRedemptionDeflectorSuccessBinding activityRedemptionDeflectorSuccessBinding2 = this.IsEnabledMessageCompanion;
            if (activityRedemptionDeflectorSuccessBinding2 == null) {
                int i4 = i2 + 105;
                ToggleMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                activityRedemptionDeflectorSuccessBinding = activityRedemptionDeflectorSuccessBinding2;
            }
            activityRedemptionDeflectorSuccessBinding.WakelockPlusApi.setText(p0.getTitle());
            activityRedemptionDeflectorSuccessBinding.IsEnabledMessage.setText(p0.getDetail());
            activityRedemptionDeflectorSuccessBinding.WakelockPlusApiCompanionExternalSyntheticLambda0.setLayoutManager(new LinearLayoutManager(this, 0, false));
            List<AssetRecommendationCard> assets = p0.getAssets();
            if (assets == null) {
                int i6 = Messages_gKt + 77;
                ToggleMessageCompanion = i6 % 128;
                int i7 = i6 % 2;
                assets = CollectionsKt.emptyList();
            }
            activityRedemptionDeflectorSuccessBinding.WakelockPlusApiCompanionExternalSyntheticLambda0.setAdapter(new DeflectorAssetRecommendationAdapter(assets, new SuccessDeflectorActivity$setupRecommendation$1$1$1(FlutterError())));
            activityRedemptionDeflectorSuccessBinding.IsEnabledMessageCompanion.setDotsLength(assets.size());
            activityRedemptionDeflectorSuccessBinding.WakelockPlusApiCompanionExternalSyntheticLambda0.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: br.com.xp.productoperations.success.deflector.presentation.SuccessDeflectorActivity$setupRecommendation$1$1$2
                private static int ColorUtilsCompanion = 0;
                private static int IsEnabledMessage = 1;

                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public final void onScrollStateChanged(RecyclerView p02, int p1) {
                    int i8 = 2 % 2;
                    int i9 = IsEnabledMessage + 111;
                    ColorUtilsCompanion = i9 % 128;
                    if (i9 % 2 != 0) {
                        Intrinsics.checkNotNullParameter(p02, "");
                        super.onScrollStateChanged(p02, p1);
                        SuccessDeflectorActivity.access$getCurrentPosition(this.IsEnabledMessageCompanion, activityRedemptionDeflectorSuccessBinding.WakelockPlusApiCompanionExternalSyntheticLambda0);
                        throw null;
                    }
                    Intrinsics.checkNotNullParameter(p02, "");
                    super.onScrollStateChanged(p02, p1);
                    int iAccess$getCurrentPosition = SuccessDeflectorActivity.access$getCurrentPosition(this.IsEnabledMessageCompanion, activityRedemptionDeflectorSuccessBinding.WakelockPlusApiCompanionExternalSyntheticLambda0);
                    if (iAccess$getCurrentPosition >= 0) {
                        activityRedemptionDeflectorSuccessBinding.IsEnabledMessageCompanion.setDotSelectedIndex(iAccess$getCurrentPosition);
                        int i10 = IsEnabledMessage + 9;
                        ColorUtilsCompanion = i10 % 128;
                        int i11 = i10 % 2;
                    }
                }
            });
            int i8 = ToggleMessageCompanion + 95;
            Messages_gKt = i8 % 128;
            int i9 = i8 % 2;
        }
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        SuccessDeflectorActivity successDeflectorActivity = (SuccessDeflectorActivity) objArr[0];
        SuccessDeflectorVO successDeflectorVO = (SuccessDeflectorVO) objArr[1];
        int i = 2 % 2;
        int i2 = Messages_gKt + 31;
        int i3 = i2 % 128;
        ToggleMessageCompanion = i3;
        int i4 = i2 % 2;
        ActivityRedemptionDeflectorSuccessBinding activityRedemptionDeflectorSuccessBinding = successDeflectorActivity.IsEnabledMessageCompanion;
        if (activityRedemptionDeflectorSuccessBinding == null) {
            int i5 = i3 + 117;
            Messages_gKt = i5 % 128;
            int i6 = i5 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i7 = Messages_gKt + 37;
            ToggleMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            activityRedemptionDeflectorSuccessBinding = null;
        }
        activityRedemptionDeflectorSuccessBinding.Messages_gKt.setText(successDeflectorVO.getAssetName());
        ActivityRedemptionDeflectorSuccessBinding activityRedemptionDeflectorSuccessBinding2 = successDeflectorActivity.IsEnabledMessageCompanion;
        if (activityRedemptionDeflectorSuccessBinding2 == null) {
            int i9 = Messages_gKt + 117;
            ToggleMessageCompanion = i9 % 128;
            if (i9 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityRedemptionDeflectorSuccessBinding2 = null;
        }
        activityRedemptionDeflectorSuccessBinding2.ArtificialStackFrames.removeAllViews();
        Iterator<T> it = successDeflectorVO.getMiddleValues().iterator();
        while (it.hasNext()) {
            List list = (List) it.next();
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(successDeflectorActivity);
            ActivityRedemptionDeflectorSuccessBinding activityRedemptionDeflectorSuccessBinding3 = successDeflectorActivity.IsEnabledMessageCompanion;
            if (activityRedemptionDeflectorSuccessBinding3 == null) {
                int i10 = Messages_gKt + 27;
                ToggleMessageCompanion = i10 % 128;
                if (i10 % 2 != 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    throw null;
                }
                Intrinsics.throwUninitializedPropertyAccessException("");
                activityRedemptionDeflectorSuccessBinding3 = null;
            }
            DeflectorInfoSuccessBinding deflectorInfoSuccessBindingIsEnabledMessage = DeflectorInfoSuccessBinding.IsEnabledMessage(layoutInflaterFrom, activityRedemptionDeflectorSuccessBinding3.ArtificialStackFrames);
            Intrinsics.checkNotNullExpressionValue(deflectorInfoSuccessBindingIsEnabledMessage, "");
            deflectorInfoSuccessBindingIsEnabledMessage.ColorUtils.setText((CharSequence) list.get(0));
            deflectorInfoSuccessBindingIsEnabledMessage.IsEnabledMessage.setText((CharSequence) list.get(1));
            ActivityRedemptionDeflectorSuccessBinding activityRedemptionDeflectorSuccessBinding4 = successDeflectorActivity.IsEnabledMessageCompanion;
            if (activityRedemptionDeflectorSuccessBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                activityRedemptionDeflectorSuccessBinding4 = null;
            }
            activityRedemptionDeflectorSuccessBinding4.ArtificialStackFrames.addView(deflectorInfoSuccessBindingIsEnabledMessage.IsEnabledMessage());
        }
        ActivityRedemptionDeflectorSuccessBinding activityRedemptionDeflectorSuccessBinding5 = successDeflectorActivity.IsEnabledMessageCompanion;
        if (activityRedemptionDeflectorSuccessBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityRedemptionDeflectorSuccessBinding5 = null;
        }
        activityRedemptionDeflectorSuccessBinding5.WakelockPlusApi.setText(successDeflectorVO.getAssetName());
        return null;
    }

    private final void ColorUtils() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 117;
        int i3 = i2 % 128;
        ToggleMessageCompanion = i3;
        int i4 = i2 % 2;
        SomaBottomSheetDialog<RedemptionRulesBottomSheet> somaBottomSheetDialog = this.ColorUtilsCompanion;
        if (somaBottomSheetDialog == null) {
            return;
        }
        SomaBottomSheetDialog<RedemptionRulesBottomSheet> somaBottomSheetDialog2 = null;
        if (somaBottomSheetDialog == null) {
            int i5 = i3 + 47;
            Messages_gKt = i5 % 128;
            int i6 = i5 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            somaBottomSheetDialog = null;
        }
        if (somaBottomSheetDialog.isShowing()) {
            SomaBottomSheetDialog<RedemptionRulesBottomSheet> somaBottomSheetDialog3 = this.ColorUtilsCompanion;
            if (somaBottomSheetDialog3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                somaBottomSheetDialog2 = somaBottomSheetDialog3;
            }
            somaBottomSheetDialog2.dismiss();
            int i7 = Messages_gKt + 53;
            ToggleMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
        }
    }

    private static int IsEnabledMessageCompanion(RecyclerView recyclerView) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 61;
        ToggleMessageCompanion = i2 % 128;
        RecyclerView.LayoutManager layoutManager = null;
        if (i2 % 2 != 0) {
            throw null;
        }
        if (recyclerView != null) {
            layoutManager = recyclerView.getLayoutManager();
            int i3 = Messages_gKt + 37;
            ToggleMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
        }
        Intrinsics.checkNotNull(layoutManager, "");
        return ((LinearLayoutManager) layoutManager).findFirstCompletelyVisibleItemPosition();
    }

    /* JADX INFO: renamed from: br.com.xp.productoperations.success.deflector.presentation.SuccessDeflectorActivity$Companion_, reason: from kotlin metadata */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xp/productoperations/success/deflector/presentation/SuccessDeflectorActivity$Companion_;", "", "<init>", "()V", "Landroid/content/Context;", "p0", "Lbr/com/xp/productoperations/success/domain/model/SuccessViewInfo;", "p1", "Landroid/content/Intent;", "ColorUtilsCompanion", "(Landroid/content/Context;Lbr/com/xp/productoperations/success/domain/model/SuccessViewInfo;)Landroid/content/Intent;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int FlutterError = 1;
        private static int IsEnabledMessage;

        private Companion() {
        }

        public static Intent ColorUtilsCompanion(Context p0, SuccessViewInfo p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Intent intentPutExtra = new Intent(p0, (Class<?>) SuccessDeflectorActivity.class).putExtra("success_acquisition_view", p1);
            Intrinsics.checkNotNullExpressionValue(intentPutExtra, "");
            int i2 = FlutterError + 39;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                return intentPutExtra;
            }
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) throws Throwable {
        Object[] objArr2;
        char c;
        SuccessDeflectorActivity successDeflectorActivity = (SuccessDeflectorActivity) objArr[0];
        Context context = (Context) objArr[1];
        int i = 2 % 2;
        int i2 = Messages_gKt + 69;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char cRgb = (char) ((-16777216) - Color.rgb(0, 0, 0));
            int tapTimeout = (ViewConfiguration.getTapTimeout() >> 16) + 872;
            int scrollDefaultDelay = 35 - (ViewConfiguration.getScrollDefaultDelay() >> 16);
            byte[] bArr = $$a;
            Object[] objArr3 = new Object[1];
            a(bArr[34], bArr[18], bArr[15], objArr3);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(cRgb, tapTimeout, scrollDefaultDelay, 573025130, false, (String) objArr3[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr4 = new Object[1];
        b((ViewConfiguration.getFadingEdgeLength() >> 16) + 22, new int[]{891185474, 550285335, 530561904, -56892816, 1091331952, 37777850, 165584244, -795614924, -910206786, -1394491371, 445889739, 492087099}, objArr4);
        Class<?> cls = Class.forName((String) objArr4[0]);
        Object[] objArr5 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.st_desc_story_index).substring(0, 11).codePointAt(4) - 106, new int[]{597352465, 400861942, -1384933212, 295463869, 1617271872, -973381309, -1453974483, -38086441}, objArr5);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr5[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char cLastIndexOf = (char) (TextUtils.lastIndexOf("", '0', 0, 0) + 1);
            int iLastIndexOf = TextUtils.lastIndexOf("", '0', 0) + 873;
            int iLastIndexOf2 = TextUtils.lastIndexOf("", '0') + 36;
            byte[] bArr2 = $$a;
            Object[] objArr6 = new Object[1];
            a(bArr2[29], bArr2[15], bArr2[23], objArr6);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(cLastIndexOf, iLastIndexOf, iLastIndexOf2, -1719256914, false, (String) objArr6[0], null);
        }
        if (j != ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object[] objArr7 = new Object[1];
            b((ViewConfiguration.getTapTimeout() >> 16) + 16, new int[]{1483224653, 485346061, -211412419, 1456579872, 2041187153, -1201222179, 905788209, 897766462}, objArr7);
            Class<?> cls2 = Class.forName((String) objArr7[0]);
            Object[] objArr8 = new Object[1];
            b(ExpandableListView.getPackedPositionGroup(0L) + 16, new int[]{2146877148, 634896660, -1925508868, 594469222, 2021083432, -1860375908, 143198709, -167353219}, objArr8);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr8[0], Object.class).invoke(null, successDeflectorActivity)).intValue();
            try {
                Object[] objArr9 = {-468537730};
                Object objColorUtils3 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils3 == null) {
                    objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) TextUtils.getTrimmedLength(""), (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 1188, ((byte) KeyEvent.getModifierMetaStateMask()) + 34, 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr10 = {Integer.valueOf(iIntValue), 0, 1501599028, ((Constructor) objColorUtils3).newInstance(objArr9), false};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils4 == null) {
                    int offsetBefore = TextUtils.getOffsetBefore("", 0) + 872;
                    int iIndexOf = TextUtils.indexOf((CharSequence) "", '0', 0) + 36;
                    byte[] bArr3 = $$a;
                    Object[] objArr11 = new Object[1];
                    a(bArr3[15], bArr3[11], bArr3[7], objArr11);
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) ((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) - 1), offsetBefore, iIndexOf, -905420359, false, (String) objArr11[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (ViewConfiguration.getTouchSlop() >> 8), 1090 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), MotionEvent.axisFromString("") + 53), Boolean.TYPE});
                }
                Object[] objArr12 = (Object[]) ((Method) objColorUtils4).invoke(null, objArr10);
                Object objColorUtils5 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils5 == null) {
                    int iRed = Color.red(0) + 872;
                    int i4 = 36 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1));
                    byte[] bArr4 = $$a;
                    Object[] objArr13 = new Object[1];
                    a(bArr4[15], bArr4[11], bArr4[7], objArr13);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion((char) ((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) - 1), iRed, i4, 1224434860, false, (String) objArr13[0], null);
                }
                ((Field) objColorUtils5).set(null, objArr12);
                try {
                    Object[] objArr14 = new Object[1];
                    b(Drawable.resolveOpacity(0, 0) + 22, new int[]{891185474, 550285335, 530561904, -56892816, 1091331952, 37777850, 165584244, -795614924, -910206786, -1394491371, 445889739, 492087099}, objArr14);
                    Class<?> cls3 = Class.forName((String) objArr14[0]);
                    Object[] objArr15 = new Object[1];
                    b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(10) - 96, new int[]{597352465, 400861942, -1384933212, 295463869, 1617271872, -973381309, -1453974483, -38086441}, objArr15);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr15[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils6 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils6 == null) {
                        char scrollBarSize = (char) (ViewConfiguration.getScrollBarSize() >> 8);
                        int absoluteGravity = 872 - Gravity.getAbsoluteGravity(0, 0);
                        int i5 = 35 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1));
                        byte[] bArr5 = $$a;
                        Object[] objArr16 = new Object[1];
                        a(bArr5[29], bArr5[15], bArr5[23], objArr16);
                        objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(scrollBarSize, absoluteGravity, i5, -1719256914, false, (String) objArr16[0], null);
                    }
                    ((Field) objColorUtils6).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils7 == null) {
                        char trimmedLength = (char) TextUtils.getTrimmedLength("");
                        int deadChar = 872 - KeyEvent.getDeadChar(0, 0);
                        int keyRepeatTimeout = 35 - (ViewConfiguration.getKeyRepeatTimeout() >> 16);
                        byte[] bArr6 = $$a;
                        Object[] objArr17 = new Object[1];
                        a(bArr6[34], bArr6[18], bArr6[15], objArr17);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(trimmedLength, deadChar, keyRepeatTimeout, 573025130, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf2);
                    objArr2 = objArr12;
                    c = 3;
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
        } else {
            int i6 = ToggleMessageCompanion + 73;
            Messages_gKt = i6 % 128;
            int i7 = i6 % 2;
            Object objColorUtils8 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils8 == null) {
                char threadPriority = (char) ((Process.getThreadPriority(0) + 20) >> 6);
                int edgeSlop = 872 - (ViewConfiguration.getEdgeSlop() >> 16);
                int minimumFlingVelocity = 35 - (ViewConfiguration.getMinimumFlingVelocity() >> 16);
                byte[] bArr7 = $$a;
                Object[] objArr18 = new Object[1];
                a(bArr7[15], bArr7[11], bArr7[7], objArr18);
                objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(threadPriority, edgeSlop, minimumFlingVelocity, 1224434860, false, (String) objArr18[0], null);
            }
            Object[] objArr19 = (Object[]) ((Field) objColorUtils8).get(null);
            objArr2 = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i8 = ((int[]) objArr19[2])[0];
            int i9 = ((int[]) objArr19[3])[0];
            String[] strArr = (String[]) objArr19[1];
            int elapsedCpuTime = (int) Process.getElapsedCpuTime();
            int i10 = (-1405190411) + (((~(elapsedCpuTime | 577139931)) | (-578450602)) * (-465)) + ((577139931 | (~((-578450602) | elapsedCpuTime))) * 930) + ((elapsedCpuTime | (-1572897)) * 465) + 1501599028;
            int i11 = (i10 << 13) ^ i10;
            int i12 = i11 ^ (i11 >>> 17);
            ((int[]) objArr2[0])[0] = i12 ^ (i12 << 5);
            c = 3;
        }
        int i13 = ((int[]) objArr2[c])[0];
        int i14 = ((int[]) objArr2[2])[0];
        if (i14 == i13) {
            Object[] objArr20 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i15 = ((int[]) objArr2[0])[0];
            int i16 = ((int[]) objArr2[2])[0];
            int i17 = ((int[]) objArr2[3])[0];
            String[] strArr2 = (String[]) objArr2[1];
            int iMyUid = Process.myUid();
            int i18 = ~iMyUid;
            int i19 = i15 + (-277380537) + (((~((-874773338) | i18)) | 280817195) * MstManager.ERROR_SPAY_MST_NOT_PREPARED) + (((~(iMyUid | (-874773338))) | 270592521 | (~(884998011 | i18))) * (-301)) + ((~(i18 | 280817195)) * 301);
            int i20 = (i19 << 13) ^ i19;
            int i21 = i20 ^ (i20 >>> 17);
            ((int[]) objArr20[0])[0] = i21 ^ (i21 << 5);
            return null;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr3 = (String[]) objArr2[1];
        if (strArr3 != null) {
            int i22 = 0;
            while (i22 < strArr3.length) {
                int i23 = Messages_gKt + 77;
                ToggleMessageCompanion = i23 % 128;
                if (i23 % 2 != 0) {
                    arrayList.add(strArr3[i22]);
                    i22 += 127;
                } else {
                    arrayList.add(strArr3[i22]);
                    i22++;
                }
            }
        }
        int[] iArr = new int[i14];
        int i24 = i14 - 1;
        iArr[i24] = 1;
        Toast.makeText((Context) null, iArr[((i14 * i24) % 2) - 1], 1).show();
        Object[] objArr21 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i25 = ((int[]) objArr2[0])[0];
        int i26 = ((int[]) objArr2[2])[0];
        int i27 = ((int[]) objArr2[3])[0];
        String[] strArr4 = (String[]) objArr2[1];
        int i28 = (int) Runtime.getRuntime().totalMemory();
        int i29 = (-1296373416) + ((i28 | 37879551) * (-50));
        int i30 = ~((-33614470) | i28);
        int i31 = ~i28;
        int i32 = i25 + i29 + ((i30 | (~((-1084096513) | i31))) * 50) + (((~(i31 | 37879551)) | (~((-1117710982) | i31)) | 1084096512) * 50);
        int i33 = (i32 << 13) ^ i32;
        int i34 = i33 ^ (i33 >>> 17);
        ((int[]) objArr21[0])[0] = i34 ^ (i34 << 5);
        return null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        SuccessDeflectorActivity successDeflectorActivity = (SuccessDeflectorActivity) objArr[0];
        int i = 2 % 2;
        int i2 = Messages_gKt + 75;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        int i4 = ToggleMessageCompanion + 91;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return null;
        }
        throw null;
    }

    static void IsEnabledMessageCompanion() {
        WakelockPlusApiCompanion = new int[]{771307888, 1219355329, -534695841, 837475443, 1073508004, -1523304659, 402253153, 496323085, -1207690370, 1634508061, 604554014, -1256222135, 1497837573, 793521106, 1559328883, 2051317122, 415198447, -616103993};
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        ColorUtils(1415395407, new Object[]{this, context}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() - 2134493507, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.abc_searchview_description_search).substring(1, 2).length() + 1993952446, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), -1415395404);
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 93;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        ColorUtils(-356436840, new Object[]{this}, Api.AnyClientKey.IsEnabledMessageCompanion(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_date_range_input_title).substring(1, 2).codePointAt(0) + 935603817, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), 356436844);
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 105;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        int i4 = ToggleMessageCompanion + 47;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void Messages_gKt() {
        ColorUtils(740488330, new Object[]{this}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.call_notification_decline_action).substring(1, 3).length() + 1107752330, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), Api.AnyClientKey.IsEnabledMessageCompanion(), FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), -740488330);
    }

    private static /* synthetic */ void ColorUtilsCompanion(SuccessDeflectorActivity successDeflectorActivity, View view) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 27;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            IsEnabledMessage(successDeflectorActivity);
            Callback.onClick_exit();
            int i4 = ToggleMessageCompanion + 5;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ void ColorUtils(SuccessDeflectorActivity successDeflectorActivity, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 115;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            ColorUtils(successDeflectorActivity);
            Callback.onClick_exit();
            int i4 = Messages_gKt + 75;
            ToggleMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                throw null;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ void FlutterError(SuccessDeflectorActivity successDeflectorActivity, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 3;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                FlutterError(successDeflectorActivity);
                Callback.onClick_exit();
                int i4 = 22 / 0;
            } else {
                FlutterError(successDeflectorActivity);
                Callback.onClick_exit();
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private final void ColorUtilsCompanion(SuccessDeflectorVO p0) {
        ColorUtils(2041529628, new Object[]{this, p0}, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), Api.AnyClientKey.IsEnabledMessageCompanion(), -2041529627);
    }

    private final void FlutterError(String p0) {
        ColorUtils(-1782892903, new Object[]{this, p0}, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), Api.AnyClientKey.IsEnabledMessageCompanion(), FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(11) - 378735874, 1782892905);
    }

    /* JADX INFO: renamed from: $r8$lambda$bXXM-27LNx1PC4hHZOxksusoVIY, reason: not valid java name */
    public static /* synthetic */ void m330$r8$lambda$bXXM27LNx1PC4hHZOxksusoVIY(SuccessDeflectorActivity successDeflectorActivity, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 97;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(successDeflectorActivity, view);
        int i4 = Messages_gKt + 1;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 50 / 0;
        }
    }

    public static /* synthetic */ Unit $r8$lambda$akJZyK6fzE3zvhvxIdQKF1aB044(SomaBottomSheetDialog somaBottomSheetDialog) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 1;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(somaBottomSheetDialog);
        int i4 = Messages_gKt + 1;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtils;
    }

    public static /* synthetic */ void $r8$lambda$WkHCX4vptTj8iBu7PdU4GYd8FJE(SuccessDeflectorActivity successDeflectorActivity, View view) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 15;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(successDeflectorActivity, view);
        int i4 = ToggleMessageCompanion + 7;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void $r8$lambda$RplnrB8pghlzAGQm2ZRlAPJLqgk(SuccessDeflectorActivity successDeflectorActivity, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 21;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(successDeflectorActivity, view);
        if (i3 == 0) {
            int i4 = 73 / 0;
        }
        int i5 = Messages_gKt + 63;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;

        static {
            int[] iArr = new int[StateComponent.State.values().length];
            try {
                iArr[StateComponent.State.ColorUtilsCompanion.ordinal()] = 1;
                int i = FlutterError + 1;
                ColorUtilsCompanion = i % 128;
                if (i % 2 == 0) {
                    int i2 = 2 % 2;
                }
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[StateComponent.State.WakelockPlusApi.ordinal()] = 2;
                int i3 = 2 % 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i4 = FlutterError + 3;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    public static /* synthetic */ Unit $r8$lambda$QFSI1pXEiFKeq4aGcM0nrRxzvhY(SuccessDeflectorActivity successDeflectorActivity, AssetRecommendationSection assetRecommendationSection) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 49;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(successDeflectorActivity, assetRecommendationSection);
        int i4 = Messages_gKt + 25;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 83 / 0;
        }
        return unitFlutterError;
    }

    public static /* synthetic */ Unit $r8$lambda$6C9VgpVCHhrf5OHjp91AuG9Q5Y0(SuccessDeflectorActivity successDeflectorActivity) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 67;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(successDeflectorActivity);
        int i4 = Messages_gKt + 11;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtilsCompanion;
    }
}
