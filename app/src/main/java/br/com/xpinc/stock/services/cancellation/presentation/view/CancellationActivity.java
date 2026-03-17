package br.com.xpinc.stock.services.cancellation.presentation.view;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import androidx.view.LiveData;
import br.com.xpinc.mobile.commons.base.BaseMvvmActivity;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.ViewModelDelegate;
import br.com.xpinc.stock.commons.extensions.ActivityExtensionsKt;
import br.com.xpinc.stock.management.R;
import br.com.xpinc.stock.services.cancellation.domain.model.CancellationFooter;
import br.com.xpinc.stock.services.cancellation.domain.model.CancellationReason;
import br.com.xpinc.stock.services.cancellation.presentation.viewmodel.CancellationRequestState;
import br.com.xpinc.stock.services.cancellation.presentation.viewmodel.CancellationViewModel;
import br.com.xpinc.stock.services.cancellation.presentation.viewmodel.ScreenState;
import br.com.xpinc.stock.services.databinding.CancellationActivityBinding;
import br.com.xpinc.stock.widget.xpviewcomponents.extensions.SomaToolbarExtensionsKt;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.TsExtractor;
import com.dynatrace.android.callback.Callback;
import com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator;
import com.google.android.gms.measurement.internal.zzga;
import com.google.android.gms.wallet.WalletConstants;
import com.google.android.material.internal.NavigationMenuPresenter;
import com.xpinc.soma.alerts.SomaAlert;
import com.xpinc.soma.textfield.SomaEditText;
import com.xpinc.soma.toolbar.SomaToolbar;
import kotlin.Lazy;
import kotlin.LazyKt;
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

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 )2\u00020\u00012\u00020\u0002:\u0001)B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0015\u0010\u0004J\u000f\u0010\u0016\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0016\u0010\u0004J\u0017\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0015\u0010\u0018J\u0017\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u0016\u0010\u001aJ\u001f\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00192\u0006\u0010\u0010\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u0015\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001f\u0010\u0004R\u0016\u0010\u001d\u001a\u00020 8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u0010!R\u001b\u0010\u001f\u001a\u00020\"8GX\u0086\u0084\u0002¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b\u001d\u0010%R\u001b\u0010#\u001a\u00020&8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010'\u001a\u0004\b#\u0010("}, d2 = {"Lbr/com/xpinc/stock/services/cancellation/presentation/view/CancellationActivity;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmActivity;", "Lbr/com/xpinc/stock/services/cancellation/presentation/view/CancellationReasonsListener;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/MenuItem;", "item", "", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "", "p1", "Landroid/content/Intent;", "p2", "onActivityResult", "(IILandroid/content/Intent;)V", "ColorUtilsCompanion", "FlutterError", "Lbr/com/xpinc/stock/services/cancellation/domain/model/CancellationFooter;", "(Lbr/com/xpinc/stock/services/cancellation/domain/model/CancellationFooter;)V", "", "(Ljava/lang/String;)V", "(Ljava/lang/String;Ljava/lang/String;)V", "Lbr/com/xpinc/stock/services/cancellation/domain/model/CancellationReason;", "ColorUtils", "(Lbr/com/xpinc/stock/services/cancellation/domain/model/CancellationReason;)V", "IsEnabledMessageCompanion", "Lbr/com/xpinc/stock/services/databinding/CancellationActivityBinding;", "Lbr/com/xpinc/stock/services/databinding/CancellationActivityBinding;", "Lbr/com/xpinc/stock/services/cancellation/presentation/viewmodel/CancellationViewModel;", "IsEnabledMessage", "Lbr/com/xpinc/mobile/commons/base/ViewModelDelegate;", "()Lbr/com/xpinc/stock/services/cancellation/presentation/viewmodel/CancellationViewModel;", "Lbr/com/xpinc/stock/services/cancellation/presentation/view/CancellationReasonsAdapter;", "Lkotlin/Lazy;", "()Lbr/com/xpinc/stock/services/cancellation/presentation/view/CancellationReasonsAdapter;", "Companion_"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CancellationActivity extends BaseMvvmActivity implements CancellationReasonsListener {
    static final /* synthetic */ KProperty<Object>[] ColorUtils = {Reflection.property1(new PropertyReference1Impl(CancellationActivity.class, "viewModel", "getViewModel()Lbr/com/xpinc/stock/services/cancellation/presentation/viewmodel/CancellationViewModel;", 0))};

    /* JADX INFO: renamed from: Companion_, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 0;
    private static int Messages_gKt = 1;
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Lazy IsEnabledMessage = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.stock.services.cancellation.presentation.view.CancellationActivity$$ExternalSyntheticLambda5
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = FlutterError + 53;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                CancellationActivity.ColorUtilsCompanion(this.IsEnabledMessageCompanion);
                throw null;
            }
            CancellationReasonsAdapter cancellationReasonsAdapterColorUtilsCompanion = CancellationActivity.ColorUtilsCompanion(this.IsEnabledMessageCompanion);
            int i3 = FlutterError + 103;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            return cancellationReasonsAdapterColorUtilsCompanion;
        }
    });

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final ViewModelDelegate IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private CancellationActivityBinding ColorUtils;

    public static /* synthetic */ Object ColorUtils(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~i4;
        int i8 = i7 | i3;
        int i9 = ~(i8 | i);
        int i10 = (~i) | (~((~i3) | i4));
        int i11 = (~(i | i3)) | (~(i7 | i)) | (~i8);
        int i12 = i4 + i3 + i5 + ((-953487067) * i6) + ((-1992133889) * i2);
        int i13 = i12 * i12;
        int i14 = (1737059190 * i4) + 1765277696 + (1051104396 * i3) + (i9 * (-342977397)) + (342977397 * i10) + ((-342977397) * i11) + (1394081792 * i5) + ((-1703411712) * i6) + (1961361408 * i2) + (907935744 * i13);
        int i15 = ((i4 * 272661978) - 2115615402) + (i3 * 272662804) + (i9 * WalletConstants.ERROR_CODE_UNKNOWN) + (i10 * (-413)) + (i11 * WalletConstants.ERROR_CODE_UNKNOWN) + (i5 * 272662391) + (i6 * 2077717299) + (i2 * 1957688713) + (i13 * 166854656);
        int i16 = i14 + (i15 * i15 * (-213778432));
        if (i16 == 1) {
            return IsEnabledMessage(objArr);
        }
        if (i16 == 2) {
            return ColorUtils(objArr);
        }
        if (i16 == 3) {
            return ColorUtilsCompanion(objArr);
        }
        if (i16 == 4) {
            return FlutterError(objArr);
        }
        if (i16 != 5) {
            return IsEnabledMessageCompanion(objArr);
        }
        CancellationActivity cancellationActivity = (CancellationActivity) objArr[0];
        Boolean bool = (Boolean) objArr[1];
        int i17 = 2 % 2;
        int i18 = ToggleMessage + 63;
        FlutterError = i18 % 128;
        int i19 = i18 % 2;
        Unit unitFlutterError = FlutterError(cancellationActivity, bool);
        int i20 = FlutterError + 113;
        ToggleMessage = i20 % 128;
        int i21 = i20 % 2;
        return unitFlutterError;
    }

    public CancellationActivity() {
        final CancellationActivity cancellationActivity = this;
        this.IsEnabledMessageCompanion = new ViewModelDelegate(Reflection.getOrCreateKotlinClass(CancellationViewModel.class), cancellationActivity, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.stock.services.cancellation.presentation.view.CancellationActivity$special$$inlined$appViewModel$1
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            private DaggerViewModelFactory IsEnabledMessageCompanion() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 113;
                ColorUtils = i2 % 128;
                if (i2 % 2 != 0) {
                    cancellationActivity.getVmFactory();
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                DaggerViewModelFactory vmFactory = cancellationActivity.getVmFactory();
                int i3 = IsEnabledMessage + 53;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    int i4 = 80 / 0;
                }
                return vmFactory;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 29;
                ColorUtils = i2 % 128;
                if (i2 % 2 != 0) {
                    IsEnabledMessageCompanion();
                    throw null;
                }
                DaggerViewModelFactory daggerViewModelFactoryIsEnabledMessageCompanion = IsEnabledMessageCompanion();
                int i3 = IsEnabledMessage + 89;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                return daggerViewModelFactoryIsEnabledMessageCompanion;
            }
        });
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = Messages_gKt + 53;
        ToggleMessageCompanion = i % 128;
        if (i % 2 == 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }

    public final CancellationViewModel ColorUtils() {
        int i = 2 % 2;
        int i2 = FlutterError + 113;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        CancellationViewModel cancellationViewModel = (CancellationViewModel) this.IsEnabledMessageCompanion.FlutterError(this, ColorUtils[0]);
        int i4 = ToggleMessage + 5;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return cancellationViewModel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final CancellationReasonsAdapter IsEnabledMessage() {
        CancellationReasonsAdapter cancellationReasonsAdapter;
        int i = 2 % 2;
        int i2 = FlutterError + 97;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            cancellationReasonsAdapter = (CancellationReasonsAdapter) this.IsEnabledMessage.getValue();
            int i3 = 28 / 0;
        } else {
            cancellationReasonsAdapter = (CancellationReasonsAdapter) this.IsEnabledMessage.getValue();
        }
        int i4 = ToggleMessage + 51;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return cancellationReasonsAdapter;
    }

    private static final CancellationReasonsAdapter ColorUtils(CancellationActivity cancellationActivity) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(cancellationActivity, "");
        CancellationReasonsAdapter cancellationReasonsAdapter = new CancellationReasonsAdapter(cancellationActivity);
        int i2 = FlutterError + 113;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        return cancellationReasonsAdapter;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle p0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 79;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate(p0);
        CancellationActivityBinding cancellationActivityBindingColorUtilsCompanion = CancellationActivityBinding.ColorUtilsCompanion(getLayoutInflater());
        this.ColorUtils = cancellationActivityBindingColorUtilsCompanion;
        CancellationActivityBinding cancellationActivityBinding = null;
        if (cancellationActivityBindingColorUtilsCompanion == null) {
            int i4 = ToggleMessage + 81;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i5 = 10 / 0;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("");
            }
            cancellationActivityBindingColorUtilsCompanion = null;
        }
        setContentView(cancellationActivityBindingColorUtilsCompanion.FlutterError());
        getLifecycle().addObserver(ColorUtils());
        CancellationActivityBinding cancellationActivityBinding2 = this.ColorUtils;
        if (cancellationActivityBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            cancellationActivityBinding2 = null;
        }
        cancellationActivityBinding2.ColorUtilsCompanion.ColorUtilsCompanion.setVisibility(8);
        CancellationActivityBinding cancellationActivityBinding3 = this.ColorUtils;
        if (cancellationActivityBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            cancellationActivityBinding = cancellationActivityBinding3;
        }
        cancellationActivityBinding.ColorUtilsCompanion.ToggleMessageCompanion.setAdapter(IsEnabledMessage());
        ColorUtils().IsEnabledMessageCompanion();
        ColorUtils(NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), -1431571373, 1431571377, R.font.IsEnabledMessageCompanion(), new Object[]{this}, R.font.IsEnabledMessageCompanion());
        FlutterError();
        ActivityExtensionsKt.IsEnabledMessageCompanion(BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), -1271219204, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), new Object[]{this}, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), 1271219204);
        int i6 = FlutterError + 57;
        ToggleMessage = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 3 / 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x002a  */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onOptionsItemSelected(android.view.MenuItem r5) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.services.cancellation.presentation.view.CancellationActivity.ToggleMessage
            int r1 = r1 + 89
            int r2 = r1 % 128
            br.com.xpinc.stock.services.cancellation.presentation.view.CancellationActivity.FlutterError = r2
            int r1 = r1 % r0
            r2 = 16908332(0x102002c, float:2.3877352E-38)
            java.lang.String r3 = ""
            if (r1 == 0) goto L21
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r3)
            int r5 = r5.getItemId()
            r1 = 39
            int r1 = r1 / 0
            if (r5 != r2) goto L2d
            goto L2a
        L21:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r3)
            int r5 = r5.getItemId()
            if (r5 != r2) goto L2d
        L2a:
            r4.onBackPressed()
        L2d:
            int r5 = br.com.xpinc.stock.services.cancellation.presentation.view.CancellationActivity.FlutterError
            int r5 = r5 + 21
            int r1 = r5 % 128
            br.com.xpinc.stock.services.cancellation.presentation.view.CancellationActivity.ToggleMessage = r1
            int r5 = r5 % r0
            if (r5 == 0) goto L3a
            r5 = 1
            return r5
        L3a:
            r5 = 0
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.services.cancellation.presentation.view.CancellationActivity.onOptionsItemSelected(android.view.MenuItem):boolean");
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    public final void onActivityResult(int p0, int p1, Intent p2) {
        int i = 2 % 2;
        int i2 = FlutterError + 19;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        super.onActivityResult(p0, p1, p2);
        if (p1 == -1) {
            int i4 = ToggleMessage + 43;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            if (p0 == 101) {
                setResult(-1, new Intent());
                finish();
                int i6 = FlutterError + 15;
                ToggleMessage = i6 % 128;
                int i7 = i6 % 2;
            }
        }
    }

    private static final void ColorUtilsCompanion(CancellationActivity cancellationActivity, boolean z) {
        int i = 2 % 2;
        int i2 = FlutterError + 117;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(cancellationActivity, "");
        cancellationActivity.ColorUtils().ColorUtils(z);
        int i4 = FlutterError + 51;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final void Messages_gKt(CancellationActivity cancellationActivity) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 111;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(cancellationActivity, "");
            cancellationActivity.ColorUtils().Messages_gKt();
        } else {
            Intrinsics.checkNotNullParameter(cancellationActivity, "");
            cancellationActivity.ColorUtils().Messages_gKt();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    private static final Unit IsEnabledMessage(CancellationActivity cancellationActivity, ScreenState screenState) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(cancellationActivity, "");
        cancellationActivity.ColorUtils().WakelockPlusApi();
        CancellationActivityBinding cancellationActivityBinding = cancellationActivity.ColorUtils;
        CancellationActivityBinding cancellationActivityBinding2 = null;
        if (cancellationActivityBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            cancellationActivityBinding = null;
        }
        cancellationActivityBinding.Messages_gKt.setDisplayedChild(screenState.IsEnabledMessageCompanion());
        if (!(!(screenState instanceof ScreenState.Loading))) {
            CancellationActivityBinding cancellationActivityBinding3 = cancellationActivity.ColorUtils;
            if (cancellationActivityBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                cancellationActivityBinding2 = cancellationActivityBinding3;
            }
            cancellationActivityBinding2.ColorUtils.ColorUtils.IsEnabledMessage();
        } else if (screenState instanceof ScreenState.Success) {
            CancellationViewModel.ColorUtilsCompanion(cancellationActivity.ColorUtils());
            CancellationActivityBinding cancellationActivityBinding4 = cancellationActivity.ColorUtils;
            if (cancellationActivityBinding4 == null) {
                int i2 = FlutterError + 19;
                ToggleMessage = i2 % 128;
                if (i2 % 2 == 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    int i3 = 27 / 0;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                }
                cancellationActivityBinding4 = null;
            }
            SomaToolbar somaToolbar = cancellationActivityBinding4.WakelockPlusApiCompanion;
            Intrinsics.checkNotNullExpressionValue(somaToolbar, "");
            ScreenState.Success success = (ScreenState.Success) screenState;
            SomaToolbarExtensionsKt.FlutterError(somaToolbar, cancellationActivity, success.IsEnabledMessage().getToolbarTitle(), false, 4);
            CancellationActivityBinding cancellationActivityBinding5 = cancellationActivity.ColorUtils;
            if (cancellationActivityBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                cancellationActivityBinding5 = null;
            }
            cancellationActivityBinding5.FlutterError.IsEnabledMessageCompanion.setVisibility(0);
            CancellationActivityBinding cancellationActivityBinding6 = cancellationActivity.ColorUtils;
            if (cancellationActivityBinding6 == null) {
                int i4 = FlutterError + 19;
                ToggleMessage = i4 % 128;
                if (i4 % 2 == 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    int i5 = 11 / 0;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                }
                cancellationActivityBinding6 = null;
            }
            cancellationActivityBinding6.FlutterError.IsEnabledMessageCompanion.setEnabled(false);
            CancellationActivityBinding cancellationActivityBinding7 = cancellationActivity.ColorUtils;
            if (cancellationActivityBinding7 == null) {
                int i6 = FlutterError + 57;
                ToggleMessage = i6 % 128;
                int i7 = i6 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
                cancellationActivityBinding7 = null;
            }
            cancellationActivityBinding7.FlutterError.IsEnabledMessageCompanion.setText(success.IsEnabledMessage().getFooter().getButton());
            CancellationActivityBinding cancellationActivityBinding8 = cancellationActivity.ColorUtils;
            if (cancellationActivityBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                cancellationActivityBinding8 = null;
            }
            cancellationActivityBinding8.ColorUtilsCompanion.Messages_gKt.setText(success.IsEnabledMessage().getTitle());
            CancellationActivityBinding cancellationActivityBinding9 = cancellationActivity.ColorUtils;
            if (cancellationActivityBinding9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                cancellationActivityBinding9 = null;
            }
            cancellationActivityBinding9.ColorUtilsCompanion.IsEnabledMessage.setText(success.IsEnabledMessage().getDescription());
            CancellationActivityBinding cancellationActivityBinding10 = cancellationActivity.ColorUtils;
            if (cancellationActivityBinding10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                cancellationActivityBinding2 = cancellationActivityBinding10;
            }
            cancellationActivityBinding2.ColorUtilsCompanion.FlutterError.setText(success.IsEnabledMessage().getForm().getQuestion());
            cancellationActivity.IsEnabledMessage().ColorUtilsCompanion(success.IsEnabledMessage().getForm().getReasons());
            cancellationActivity.ColorUtilsCompanion(success.IsEnabledMessage().getFooter());
        } else {
            if (!(screenState instanceof ScreenState.Error)) {
                throw new NoWhenBranchMatchedException();
            }
            int i8 = ToggleMessage + 73;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
            CancellationViewModel.FlutterError(-2068693219, 2068693224, zzga.ColorUtils(), new Object[]{cancellationActivity.ColorUtils()}, zzga.ColorUtils(), zzga.ColorUtils(), zzga.ColorUtils());
            CancellationActivityBinding cancellationActivityBinding11 = cancellationActivity.ColorUtils;
            if (cancellationActivityBinding11 == null) {
                int i10 = ToggleMessage + 19;
                FlutterError = i10 % 128;
                int i11 = i10 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                cancellationActivityBinding2 = cancellationActivityBinding11;
            }
            cancellationActivityBinding2.ColorUtils.ColorUtils.IsEnabledMessageCompanion();
            ScreenState.Error error = (ScreenState.Error) screenState;
            cancellationActivity.ColorUtilsCompanion(error.FlutterError(), error.ColorUtilsCompanion());
            int i12 = FlutterError + 17;
            ToggleMessage = i12 % 128;
            int i13 = i12 % 2;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit ColorUtilsCompanion(br.com.xpinc.stock.services.cancellation.presentation.view.CancellationActivity r5, br.com.xpinc.stock.services.cancellation.presentation.viewmodel.CancellationRequestState r6) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.services.cancellation.presentation.view.CancellationActivity.ToggleMessage
            int r1 = r1 + 99
            int r2 = r1 % 128
            br.com.xpinc.stock.services.cancellation.presentation.view.CancellationActivity.FlutterError = r2
            int r1 = r1 % r0
            r2 = 0
            java.lang.String r3 = ""
            if (r1 == 0) goto L24
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r3)
            br.com.xpinc.stock.services.cancellation.presentation.viewmodel.CancellationViewModel r1 = r5.ColorUtils()
            r1.WakelockPlusApi()
            br.com.xpinc.stock.services.databinding.CancellationActivityBinding r1 = r5.ColorUtils
            r4 = 20
            int r4 = r4 / 0
            if (r1 != 0) goto L36
            goto L32
        L24:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r3)
            br.com.xpinc.stock.services.cancellation.presentation.viewmodel.CancellationViewModel r1 = r5.ColorUtils()
            r1.WakelockPlusApi()
            br.com.xpinc.stock.services.databinding.CancellationActivityBinding r1 = r5.ColorUtils
            if (r1 != 0) goto L36
        L32:
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            r1 = r2
        L36:
            br.com.xpinc.stock.services.databinding.CancellationCheckboxIncludeBinding r1 = r1.FlutterError
            com.xpinc.soma.buttons.SomaLoadingButton r1 = r1.IsEnabledMessageCompanion
            boolean r4 = r6 instanceof br.com.xpinc.stock.services.cancellation.presentation.viewmodel.CancellationRequestState.Loading
            r1.setLoading(r4)
            if (r4 != 0) goto Lb0
            boolean r1 = r6 instanceof br.com.xpinc.stock.services.cancellation.presentation.viewmodel.CancellationRequestState.Success
            if (r1 == 0) goto L73
            int r1 = br.com.xpinc.stock.services.cancellation.presentation.view.CancellationActivity.ToggleMessage
            int r1 = r1 + 103
            int r3 = r1 % 128
            br.com.xpinc.stock.services.cancellation.presentation.view.CancellationActivity.FlutterError = r3
            int r1 = r1 % r0
            br.com.xpinc.stock.services.cancellation.presentation.viewmodel.CancellationViewModel r1 = r5.ColorUtils()
            r1.WakelockPlusApiCompanion()
            br.com.xpinc.stock.services.feedback.presentation.view.ServicesFeedbackActivity$Companion r1 = br.com.xpinc.stock.services.feedback.presentation.view.ServicesFeedbackActivity.IsEnabledMessage
            r1 = r5
            android.content.Context r1 = (android.content.Context) r1
            br.com.xpinc.stock.services.cancellation.presentation.viewmodel.CancellationRequestState$Success r6 = (br.com.xpinc.stock.services.cancellation.presentation.viewmodel.CancellationRequestState.Success) r6
            br.com.xpinc.stock.services.feedback.domain.model.Feedback r6 = r6.IsEnabledMessageCompanion()
            android.content.Intent r6 = br.com.xpinc.stock.services.feedback.presentation.view.ServicesFeedbackActivity.Companion.ColorUtils(r1, r6, r2)
            r1 = 101(0x65, float:1.42E-43)
            r5.startActivityForResult(r6, r1)
            int r5 = br.com.xpinc.stock.services.cancellation.presentation.view.CancellationActivity.FlutterError
            int r5 = r5 + 25
            int r6 = r5 % 128
            br.com.xpinc.stock.services.cancellation.presentation.view.CancellationActivity.ToggleMessage = r6
            int r5 = r5 % r0
            goto Lb0
        L73:
            boolean r6 = r6 instanceof br.com.xpinc.stock.services.cancellation.presentation.viewmodel.CancellationRequestState.Error
            if (r6 == 0) goto Laa
            int r6 = br.com.xpinc.stock.services.cancellation.presentation.view.CancellationActivity.ToggleMessage
            int r6 = r6 + 61
            int r1 = r6 % 128
            br.com.xpinc.stock.services.cancellation.presentation.view.CancellationActivity.FlutterError = r1
            int r6 = r6 % r0
            if (r6 != 0) goto L96
            br.com.xpinc.stock.services.cancellation.presentation.viewmodel.CancellationViewModel r6 = r5.ColorUtils()
            r6.ToggleMessageCompanion()
            int r6 = br.com.xpinc.stock.services.R.string.IsEnabledMessageCompanion
            java.lang.String r6 = r5.getString(r6)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r3)
            r5.FlutterError(r6)
            goto Lb0
        L96:
            br.com.xpinc.stock.services.cancellation.presentation.viewmodel.CancellationViewModel r6 = r5.ColorUtils()
            r6.ToggleMessageCompanion()
            int r6 = br.com.xpinc.stock.services.R.string.IsEnabledMessageCompanion
            java.lang.String r6 = r5.getString(r6)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r3)
            r5.FlutterError(r6)
            throw r2
        Laa:
            kotlin.NoWhenBranchMatchedException r5 = new kotlin.NoWhenBranchMatchedException
            r5.<init>()
            throw r5
        Lb0:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.services.cancellation.presentation.view.CancellationActivity.ColorUtilsCompanion(br.com.xpinc.stock.services.cancellation.presentation.view.CancellationActivity, br.com.xpinc.stock.services.cancellation.presentation.viewmodel.CancellationRequestState):kotlin.Unit");
    }

    private static final Unit FlutterError(CancellationActivity cancellationActivity, Boolean bool) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 125;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(cancellationActivity, "");
        CancellationActivityBinding cancellationActivityBinding = cancellationActivity.ColorUtils;
        if (cancellationActivityBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = ToggleMessage + 111;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            cancellationActivityBinding = null;
        }
        cancellationActivityBinding.FlutterError.IsEnabledMessageCompanion.setEnabled(bool.booleanValue());
        return Unit.INSTANCE;
    }

    private final void FlutterError() {
        int i = 2 % 2;
        CancellationActivity cancellationActivity = this;
        ((LiveData) CancellationViewModel.FlutterError(1575180195, -1575180191, zzga.ColorUtils(), new Object[]{ColorUtils()}, zzga.ColorUtils(), zzga.ColorUtils(), zzga.ColorUtils())).observe(cancellationActivity, new CancellationActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.stock.services.cancellation.presentation.view.CancellationActivity$$ExternalSyntheticLambda6
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 95;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unit = (Unit) CancellationActivity.ColorUtils(NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), 1695412055, -1695412054, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), new Object[]{this.IsEnabledMessage, (ScreenState) obj}, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils());
                int i5 = FlutterError + 73;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return unit;
            }
        }));
        ColorUtils().IsEnabledMessage().observe(cancellationActivity, new CancellationActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.stock.services.cancellation.presentation.view.CancellationActivity$$ExternalSyntheticLambda7
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 89;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessage = CancellationActivity.IsEnabledMessage(this.IsEnabledMessageCompanion, (CancellationRequestState) obj);
                int i5 = ColorUtilsCompanion + 27;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessage;
            }
        }));
        ColorUtils().ColorUtilsCompanion().observe(cancellationActivity, new CancellationActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.stock.services.cancellation.presentation.view.CancellationActivity$$ExternalSyntheticLambda8
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 59;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unit = (Unit) CancellationActivity.ColorUtils(NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), -360945434, 360945439, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), new Object[]{this.IsEnabledMessage, (Boolean) obj}, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils());
                int i5 = IsEnabledMessageCompanion + 49;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return unit;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }));
        ColorUtils().FlutterError().observe(cancellationActivity, new CancellationActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.stock.services.cancellation.presentation.view.CancellationActivity$$ExternalSyntheticLambda9
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 107;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtilsCompanion = CancellationActivity.ColorUtilsCompanion(this.IsEnabledMessageCompanion, (CancellationReason) obj);
                int i5 = FlutterError + 27;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 4 / 0;
                }
                return unitColorUtilsCompanion;
            }
        }));
        int i2 = ToggleMessage + 5;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit ColorUtils(br.com.xpinc.stock.services.cancellation.presentation.view.CancellationActivity r8, br.com.xpinc.stock.services.cancellation.domain.model.CancellationReason r9) {
        /*
            Method dump skipped, instruction units count: 367
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.services.cancellation.presentation.view.CancellationActivity.ColorUtils(br.com.xpinc.stock.services.cancellation.presentation.view.CancellationActivity, br.com.xpinc.stock.services.cancellation.domain.model.CancellationReason):kotlin.Unit");
    }

    private final void ColorUtilsCompanion(CancellationFooter p0) {
        int i = 2 % 2;
        CancellationActivityBinding cancellationActivityBinding = this.ColorUtils;
        CancellationActivityBinding cancellationActivityBinding2 = null;
        if (cancellationActivityBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i2 = FlutterError + 7;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
            cancellationActivityBinding = null;
        }
        cancellationActivityBinding.FlutterError.IsEnabledMessage.setVisibility(0);
        CancellationActivityBinding cancellationActivityBinding3 = this.ColorUtils;
        if (cancellationActivityBinding3 == null) {
            int i4 = ToggleMessage + 111;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            cancellationActivityBinding3 = null;
        }
        cancellationActivityBinding3.FlutterError.ColorUtils.setVisibility(0);
        CancellationActivityBinding cancellationActivityBinding4 = this.ColorUtils;
        if (cancellationActivityBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            cancellationActivityBinding4 = null;
        }
        cancellationActivityBinding4.FlutterError.IsEnabledMessageCompanion.setVisibility(0);
        if (p0.getCheckbox() == null) {
            CancellationActivityBinding cancellationActivityBinding5 = this.ColorUtils;
            if (cancellationActivityBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i6 = FlutterError + 103;
                ToggleMessage = i6 % 128;
                int i7 = i6 % 2;
                cancellationActivityBinding5 = null;
            }
            cancellationActivityBinding5.FlutterError.ColorUtilsCompanion.setVisibility(8);
            CancellationActivityBinding cancellationActivityBinding6 = this.ColorUtils;
            if (cancellationActivityBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                cancellationActivityBinding2 = cancellationActivityBinding6;
            }
            cancellationActivityBinding2.WakelockPlusApi.setVisibility(8);
            ColorUtils().WakelockPlusApi();
            return;
        }
        int i8 = FlutterError;
        int i9 = i8 + 61;
        ToggleMessage = i9 % 128;
        int i10 = i9 % 2;
        CancellationActivityBinding cancellationActivityBinding7 = this.ColorUtils;
        if (cancellationActivityBinding7 == null) {
            int i11 = i8 + 17;
            ToggleMessage = i11 % 128;
            int i12 = i11 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            cancellationActivityBinding7 = null;
        }
        cancellationActivityBinding7.FlutterError.ColorUtilsCompanion.setVisibility(0);
        CancellationActivityBinding cancellationActivityBinding8 = this.ColorUtils;
        if (cancellationActivityBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i13 = FlutterError + 123;
            ToggleMessage = i13 % 128;
            int i14 = i13 % 2;
            cancellationActivityBinding8 = null;
        }
        cancellationActivityBinding8.WakelockPlusApi.setVisibility(0);
        CancellationActivityBinding cancellationActivityBinding9 = this.ColorUtils;
        if (cancellationActivityBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            cancellationActivityBinding2 = cancellationActivityBinding9;
        }
        cancellationActivityBinding2.FlutterError.IsEnabledMessage.setText(p0.getCheckbox().getText());
    }

    private final void FlutterError(String p0) {
        SomaAlert.Gravity.Type type;
        SomaAlert.Mode.Type type2;
        CancellationActivity cancellationActivity;
        FrameLayout frameLayout;
        long j;
        boolean z;
        int i;
        int i2 = 2 % 2;
        int i3 = FlutterError + 53;
        ToggleMessage = i3 % 128;
        if (i3 % 2 == 0) {
            SomaAlert.Companion companion = SomaAlert.INSTANCE;
            type = SomaAlert.Gravity.Type.ColorUtils;
            type2 = SomaAlert.Mode.Type.ColorUtils;
            cancellationActivity = this;
            frameLayout = null;
            j = 4000;
            z = true;
            i = 67;
        } else {
            SomaAlert.Companion companion2 = SomaAlert.INSTANCE;
            type = SomaAlert.Gravity.Type.ColorUtils;
            type2 = SomaAlert.Mode.Type.ColorUtils;
            cancellationActivity = this;
            frameLayout = null;
            j = 4000;
            z = false;
            i = 66;
        }
        SomaAlert.Companion.IsEnabledMessage(cancellationActivity, frameLayout, p0, type2, type, j, z, i).show();
    }

    private static final Unit ToggleMessageCompanion(CancellationActivity cancellationActivity) {
        int i = 2 % 2;
        int i2 = FlutterError + 83;
        ToggleMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(cancellationActivity, "");
            cancellationActivity.ColorUtils().IsEnabledMessageCompanion();
            Unit unit = Unit.INSTANCE;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(cancellationActivity, "");
        cancellationActivity.ColorUtils().IsEnabledMessageCompanion();
        Unit unit2 = Unit.INSTANCE;
        int i3 = ToggleMessage + 99;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            return unit2;
        }
        obj.hashCode();
        throw null;
    }

    private final void ColorUtilsCompanion(String p0, String p1) {
        int i = 2 % 2;
        CancellationActivityBinding cancellationActivityBinding = this.ColorUtils;
        CancellationActivityBinding cancellationActivityBinding2 = null;
        if (cancellationActivityBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i2 = FlutterError + 45;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
            cancellationActivityBinding = null;
        }
        cancellationActivityBinding.IsEnabledMessageCompanion.ColorUtils.setFeedbackMessageTitle(p1);
        CancellationActivityBinding cancellationActivityBinding3 = this.ColorUtils;
        if (cancellationActivityBinding3 == null) {
            int i4 = FlutterError + 123;
            ToggleMessage = i4 % 128;
            if (i4 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                cancellationActivityBinding2.hashCode();
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i5 = ToggleMessage + 49;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 2 / 5;
            }
            cancellationActivityBinding3 = null;
        }
        cancellationActivityBinding3.IsEnabledMessageCompanion.ColorUtils.setFeedbackMessageSubtitle(p0);
        CancellationActivityBinding cancellationActivityBinding4 = this.ColorUtils;
        if (cancellationActivityBinding4 == null) {
            int i7 = FlutterError + 41;
            ToggleMessage = i7 % 128;
            if (i7 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            cancellationActivityBinding4 = null;
        }
        cancellationActivityBinding4.IsEnabledMessageCompanion.ColorUtils.setFeedbackMessageIconAction(new Function0() { // from class: br.com.xpinc.stock.services.cancellation.presentation.view.CancellationActivity$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i8 = 2 % 2;
                int i9 = ColorUtils + 77;
                IsEnabledMessageCompanion = i9 % 128;
                if (i9 % 2 == 0) {
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                Unit unit = (Unit) CancellationActivity.ColorUtils(NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), -580809849, 580809849, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), new Object[]{this.ColorUtilsCompanion}, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils());
                int i10 = IsEnabledMessageCompanion + 113;
                ColorUtils = i10 % 128;
                int i11 = i10 % 2;
                return unit;
            }
        });
        CancellationActivityBinding cancellationActivityBinding5 = this.ColorUtils;
        if (cancellationActivityBinding5 == null) {
            int i8 = ToggleMessage + 27;
            FlutterError = i8 % 128;
            if (i8 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i9 = 28 / 0;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("");
            }
        } else {
            cancellationActivityBinding2 = cancellationActivityBinding5;
        }
        cancellationActivityBinding2.IsEnabledMessageCompanion.ColorUtilsCompanion.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.services.cancellation.presentation.view.CancellationActivity$$ExternalSyntheticLambda1
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i10 = 2 % 2;
                int i11 = IsEnabledMessage + 87;
                FlutterError = i11 % 128;
                int i12 = i11 % 2;
                CancellationActivity.IsEnabledMessage(this.ColorUtilsCompanion, view);
                if (i12 != 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
    }

    private static final void FlutterError(CancellationActivity cancellationActivity) {
        int i = 2 % 2;
        int i2 = FlutterError + 99;
        ToggleMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(cancellationActivity, "");
            cancellationActivity.ColorUtils().IsEnabledMessageCompanion();
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(cancellationActivity, "");
        cancellationActivity.ColorUtils().IsEnabledMessageCompanion();
        int i3 = FlutterError + 39;
        ToggleMessage = i3 % 128;
        if (i3 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.services.cancellation.presentation.view.CancellationReasonsListener
    public final void ColorUtils(CancellationReason p0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 25;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            ColorUtils().ColorUtils(p0);
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        ColorUtils().ColorUtils(p0);
        int i3 = ToggleMessage + 65;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
    }

    private final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        CancellationActivityBinding cancellationActivityBinding = this.ColorUtils;
        Object obj = null;
        if (cancellationActivityBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i2 = ToggleMessage + 39;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            cancellationActivityBinding = null;
        }
        cancellationActivityBinding.ColorUtilsCompanion.WakelockPlusApi.post(new Runnable() { // from class: br.com.xpinc.stock.services.cancellation.presentation.view.CancellationActivity$$ExternalSyntheticLambda4
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // java.lang.Runnable
            public final void run() {
                int i4 = 2 % 2;
                int i5 = FlutterError + 57;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    CancellationActivity.ColorUtils(NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), 1835520975, -1835520972, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), new Object[]{this.IsEnabledMessageCompanion}, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils());
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                CancellationActivity.ColorUtils(NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), 1835520975, -1835520972, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), new Object[]{this.IsEnabledMessageCompanion}, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils());
                int i6 = FlutterError + 101;
                IsEnabledMessage = i6 % 128;
                int i7 = i6 % 2;
            }
        });
        int i4 = ToggleMessage + 27;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        CancellationActivity cancellationActivity = (CancellationActivity) objArr[0];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(cancellationActivity, "");
        CancellationActivityBinding cancellationActivityBinding = cancellationActivity.ColorUtils;
        if (cancellationActivityBinding == null) {
            int i2 = FlutterError + 9;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = ToggleMessage + 59;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            cancellationActivityBinding = null;
        }
        cancellationActivityBinding.ColorUtilsCompanion.WakelockPlusApi.IsEnabledMessageCompanion(TsExtractor.TS_STREAM_TYPE_HDMV_DTS);
        return null;
    }

    /* JADX INFO: renamed from: br.com.xpinc.stock.services.cancellation.presentation.view.CancellationActivity$Companion_, reason: from kotlin metadata */
    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/stock/services/cancellation/presentation/view/CancellationActivity$Companion_;", "", "<init>", "()V", "Landroid/content/Context;", "p0", "", "p1", "", "p2", "Landroid/content/Intent;", "FlutterError", "(Landroid/content/Context;ILjava/lang/String;)Landroid/content/Intent;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        public static Intent FlutterError(Context p0, int p1, String p2) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intent intentPutExtra = new Intent(p0, (Class<?>) CancellationActivity.class).putExtra("service_id_tag", p1).putExtra("analytics_service_name", p2);
            Intrinsics.checkNotNullExpressionValue(intentPutExtra, "");
            int i2 = IsEnabledMessageCompanion + 67;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                return intentPutExtra;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        final CancellationActivity cancellationActivity = (CancellationActivity) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessage + 31;
        FlutterError = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            CancellationActivityBinding cancellationActivityBinding = cancellationActivity.ColorUtils;
            obj.hashCode();
            throw null;
        }
        CancellationActivityBinding cancellationActivityBinding2 = cancellationActivity.ColorUtils;
        if (cancellationActivityBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            cancellationActivityBinding2 = null;
        }
        cancellationActivityBinding2.FlutterError.ColorUtils.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: br.com.xpinc.stock.services.cancellation.presentation.view.CancellationActivity$$ExternalSyntheticLambda2
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                int i3 = 2 % 2;
                int i4 = ColorUtilsCompanion + 19;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                CancellationActivity.FlutterError(this.FlutterError, z);
                int i6 = ColorUtils + 75;
                ColorUtilsCompanion = i6 % 128;
                if (i6 % 2 != 0) {
                    throw null;
                }
            }
        });
        CancellationActivityBinding cancellationActivityBinding3 = cancellationActivity.ColorUtils;
        if (cancellationActivityBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            cancellationActivityBinding3 = null;
        }
        cancellationActivityBinding3.FlutterError.IsEnabledMessageCompanion.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.services.cancellation.presentation.view.CancellationActivity$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i3 = 2 % 2;
                int i4 = IsEnabledMessageCompanion + 121;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                CancellationActivity.IsEnabledMessageCompanion(this.FlutterError, view);
                if (i5 != 0) {
                    int i6 = 89 / 0;
                }
            }
        });
        CancellationActivityBinding cancellationActivityBinding4 = cancellationActivity.ColorUtils;
        if (cancellationActivityBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            cancellationActivityBinding4 = null;
        }
        SomaEditText somaEditText = cancellationActivityBinding4.ColorUtilsCompanion.IsEnabledMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(somaEditText, "");
        somaEditText.addTextChangedListener(new TextWatcher() { // from class: br.com.xpinc.stock.services.cancellation.presentation.view.CancellationActivity$setupListeners$$inlined$doAfterTextChanged$1
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable p0) {
                String string;
                int i3 = 2 % 2;
                if (p0 != null && (string = p0.toString()) != null) {
                    int i4 = FlutterError + 115;
                    IsEnabledMessage = i4 % 128;
                    if (i4 % 2 == 0) {
                        this.ColorUtils.ColorUtils().ColorUtilsCompanion(string);
                        Object obj2 = null;
                        obj2.hashCode();
                        throw null;
                    }
                    this.ColorUtils.ColorUtils().ColorUtilsCompanion(string);
                }
                int i5 = FlutterError + 97;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence p0, int p1, int p2, int p3) {
                int i3 = 2 % 2;
                int i4 = FlutterError + 91;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
            }

            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence p0, int p1, int p2, int p3) {
                int i3 = 2 % 2;
                int i4 = FlutterError + 39;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
            }
        });
        int i3 = FlutterError + 89;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        return null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        CancellationActivity cancellationActivity = (CancellationActivity) objArr[0];
        int i = 2 % 2;
        int i2 = FlutterError + 55;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), 2029283624, -2029283622, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), new Object[]{cancellationActivity}, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils());
        int i4 = ToggleMessage + 119;
        FlutterError = i4 % 128;
        Object obj = null;
        if (i4 % 2 == 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        CancellationActivity cancellationActivity = (CancellationActivity) objArr[0];
        ScreenState screenState = (ScreenState) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessage + 3;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessage(cancellationActivity, screenState);
            throw null;
        }
        Unit unitIsEnabledMessage = IsEnabledMessage(cancellationActivity, screenState);
        int i3 = FlutterError + 39;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        return unitIsEnabledMessage;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        CancellationActivity cancellationActivity = (CancellationActivity) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessage + 53;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Unit unitToggleMessageCompanion = ToggleMessageCompanion(cancellationActivity);
        if (i3 != 0) {
            int i4 = 36 / 0;
        }
        return unitToggleMessageCompanion;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        super.onStart();
    }

    private final void ColorUtilsCompanion() {
        ColorUtils(NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), -1431571373, 1431571377, R.font.IsEnabledMessageCompanion(), new Object[]{this}, R.font.IsEnabledMessageCompanion());
    }

    private static final void WakelockPlusApiCompanion(CancellationActivity cancellationActivity) {
        ColorUtils(NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), 2029283624, -2029283622, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), new Object[]{cancellationActivity}, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils());
    }

    private static /* synthetic */ void ColorUtilsCompanion(CancellationActivity cancellationActivity, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 37;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                Messages_gKt(cancellationActivity);
                Callback.onClick_exit();
            } else {
                Messages_gKt(cancellationActivity);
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

    private static /* synthetic */ void FlutterError(CancellationActivity cancellationActivity, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 69;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                FlutterError(cancellationActivity);
                Callback.onClick_exit();
            } else {
                FlutterError(cancellationActivity);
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

    public static /* synthetic */ void FlutterError(CancellationActivity cancellationActivity, boolean z) {
        int i = 2 % 2;
        int i2 = FlutterError + 99;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(cancellationActivity, z);
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(CancellationActivity cancellationActivity) {
        return (Unit) ColorUtils(NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), -580809849, 580809849, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), new Object[]{cancellationActivity}, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils());
    }

    public static /* synthetic */ CancellationReasonsAdapter ColorUtilsCompanion(CancellationActivity cancellationActivity) {
        int i = 2 % 2;
        int i2 = FlutterError + 87;
        ToggleMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            ColorUtils(cancellationActivity);
            obj.hashCode();
            throw null;
        }
        CancellationReasonsAdapter cancellationReasonsAdapterColorUtils = ColorUtils(cancellationActivity);
        int i3 = FlutterError + 65;
        ToggleMessage = i3 % 128;
        if (i3 % 2 != 0) {
            return cancellationReasonsAdapterColorUtils;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void IsEnabledMessage(CancellationActivity cancellationActivity, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 35;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(cancellationActivity, view);
        if (i3 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = FlutterError + 57;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 24 / 0;
        }
    }

    public static /* synthetic */ Unit ColorUtils(CancellationActivity cancellationActivity, Boolean bool) {
        return (Unit) ColorUtils(NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), -360945434, 360945439, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), new Object[]{cancellationActivity, bool}, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils());
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(CancellationActivity cancellationActivity, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 87;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(cancellationActivity, view);
        int i4 = FlutterError + 13;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(CancellationActivity cancellationActivity, CancellationReason cancellationReason) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 65;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(cancellationActivity, cancellationReason);
        if (i3 != 0) {
            int i4 = 47 / 0;
        }
        return unitColorUtils;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(CancellationActivity cancellationActivity, ScreenState screenState) {
        return (Unit) ColorUtils(NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), 1695412055, -1695412054, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), new Object[]{cancellationActivity, screenState}, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils());
    }

    public static /* synthetic */ Unit IsEnabledMessage(CancellationActivity cancellationActivity, CancellationRequestState cancellationRequestState) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 29;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(cancellationActivity, cancellationRequestState);
        int i4 = ToggleMessage + 1;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtilsCompanion;
    }
}
