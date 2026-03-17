package br.com.xpinc.global.quickaccess.presentation;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ViewFlipper;
import androidx.view.LifecycleOwner;
import androidx.view.ViewModelProvider;
import androidx.viewbinding.ViewBinding;
import br.com.xpinc.global.quickaccess.databinding.FragmentQuickAccessBinding;
import br.com.xpinc.global.quickaccess.domain.model.QuickAccessContent;
import br.com.xpinc.mobile.commons.base.ActivityVMFragmentDelegate;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt;
import br.com.xpinc.mobile.commons.livedata.SafeObserver;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import br.com.xpinc.mobile.commons.widgets.presentation.Widget;
import com.dynatrace.android.callback.Callback;
import com.xpinc.soma.view.StateComponent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.flow.FlowKt__ErrorsKt$catchImpl$1;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0014\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0014\u0010\u0003J\u0017\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0013\u0010\u0016R\"\u0010\u0014\u001a\u00020\u00178\u0015@\u0015X\u0094.¢\u0006\u0012\n\u0004\b\u0011\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u0014\u0010\u001bR\u001b\u0010\u0011\u001a\u00020\u001c8UX\u0095\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u001d\u001a\u0004\b\u0011\u0010\u001e"}, d2 = {"Lbr/com/xpinc/global/quickaccess/presentation/QuickAccessFragment;", "Lbr/com/xpinc/mobile/commons/widgets/presentation/Widget;", "<init>", "()V", "Landroid/view/LayoutInflater;", "p0", "Landroid/view/ViewGroup;", "p1", "Landroid/os/Bundle;", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lbr/com/xpinc/global/quickaccess/domain/model/QuickAccessContent;", "FlutterError", "(Lbr/com/xpinc/global/quickaccess/domain/model/QuickAccessContent;)V", "IsEnabledMessage", "ColorUtilsCompanion", "Lcom/xpinc/soma/view/StateComponent$State;", "(Lcom/xpinc/soma/view/StateComponent$State;)V", "Lbr/com/xpinc/global/quickaccess/databinding/FragmentQuickAccessBinding;", "Lbr/com/xpinc/global/quickaccess/databinding/FragmentQuickAccessBinding;", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/global/quickaccess/databinding/FragmentQuickAccessBinding;", "(Lbr/com/xpinc/global/quickaccess/databinding/FragmentQuickAccessBinding;)V", "Lbr/com/xpinc/global/quickaccess/presentation/QuickAccessViewModel;", "Lbr/com/xpinc/mobile/commons/base/ActivityVMFragmentDelegate;", "()Lbr/com/xpinc/global/quickaccess/presentation/QuickAccessViewModel;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class QuickAccessFragment extends Widget {
    private static int ColorUtils = 1;
    static final /* synthetic */ KProperty<Object>[] ColorUtilsCompanion = {Reflection.property1(new PropertyReference1Impl(QuickAccessFragment.class, "viewModel", "getViewModel()Lbr/com/xpinc/global/quickaccess/presentation/QuickAccessViewModel;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessageCompanion = 0;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    protected FragmentQuickAccessBinding ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final ActivityVMFragmentDelegate FlutterError;

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
        int i7 = ~i4;
        int i8 = ~(i7 | i);
        int i9 = (~(i7 | i3)) | i8;
        int i10 = ~i;
        int i11 = ~(i10 | i4);
        int i12 = i8 | i11 | (~(i10 | i3));
        int i13 = (~((~i3) | i10)) | i8 | i11;
        int i14 = i4 + i + i6 + ((-369695973) * i5) + (1794320298 * i2);
        int i15 = i14 * i14;
        int i16 = ((-1820121865) * i4) + 1478230016 + (776760710 * i) + ((-1698084721) * i9) + ((-1731255050) * i12) + (865627525 * i13) + ((-88866816) * i6) + (217841664 * i5) + ((-410517504) * i2) + ((-175177728) * i15);
        int i17 = ((i4 * 1872133577) - 2052485254) + (i * 1872135674) + (i9 * 2097) + (i12 * (-1398)) + (i13 * 699) + (i6 * 1872134975) + (i5 * (-1328892763)) + (i2 * (-1296121642)) + (i15 * (-1691287552));
        int i18 = i16 + (i17 * i17 * (-1729036288));
        return i18 != 1 ? i18 != 2 ? i18 != 3 ? ColorUtils(objArr) : FlutterError(objArr) : IsEnabledMessage(objArr) : IsEnabledMessageCompanion(objArr);
    }

    public QuickAccessFragment() {
        final QuickAccessFragment quickAccessFragment = this;
        this.FlutterError = new ActivityVMFragmentDelegate(Reflection.getOrCreateKotlinClass(QuickAccessViewModel.class), new Function0<ViewModelProvider.Factory>() { // from class: br.com.xpinc.global.quickaccess.presentation.QuickAccessFragment$special$$inlined$appActivityViewModel$1
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ ViewModelProvider.Factory invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 95;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                ViewModelProvider.Factory factoryColorUtils = ColorUtils();
                int i4 = IsEnabledMessageCompanion + 105;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 5 / 0;
                }
                return factoryColorUtils;
            }

            private ViewModelProvider.Factory ColorUtils() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 113;
                IsEnabledMessage = i2 % 128;
                Object obj = null;
                if (i2 % 2 == 0) {
                    quickAccessFragment.requireBaseActivity().getVmFactory();
                    obj.hashCode();
                    throw null;
                }
                DaggerViewModelFactory vmFactory = quickAccessFragment.requireBaseActivity().getVmFactory();
                int i3 = IsEnabledMessageCompanion + 97;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    return vmFactory;
                }
                throw null;
            }
        });
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        QuickAccessFragment quickAccessFragment = (QuickAccessFragment) objArr[0];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 105;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        FragmentQuickAccessBinding fragmentQuickAccessBindingIsEnabledMessageCompanion = quickAccessFragment.IsEnabledMessageCompanion();
        int i4 = ColorUtils + 65;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return fragmentQuickAccessBindingIsEnabledMessageCompanion;
        }
        throw null;
    }

    private FragmentQuickAccessBinding IsEnabledMessageCompanion() {
        int i = 2 % 2;
        FragmentQuickAccessBinding fragmentQuickAccessBinding = this.ColorUtilsCompanion;
        if (fragmentQuickAccessBinding != null) {
            int i2 = IsEnabledMessageCompanion + 59;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                return fragmentQuickAccessBinding;
            }
            throw null;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        int i3 = ColorUtils + 123;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 72 / 0;
        }
        return null;
    }

    static {
        int i = ToggleMessageCompanion + 9;
        WakelockPlusApi = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    private QuickAccessViewModel FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 25;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        QuickAccessViewModel quickAccessViewModel = (QuickAccessViewModel) this.FlutterError.IsEnabledMessage(this, ColorUtilsCompanion[0]);
        int i4 = IsEnabledMessageCompanion + 49;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return quickAccessViewModel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        QuickAccessFragment quickAccessFragment = (QuickAccessFragment) objArr[0];
        LayoutInflater layoutInflater = (LayoutInflater) objArr[1];
        ViewGroup viewGroup = (ViewGroup) objArr[2];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 39;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(layoutInflater, "");
            quickAccessFragment.ColorUtilsCompanion(FragmentQuickAccessBinding.IsEnabledMessage(quickAccessFragment.getLayoutInflater(), viewGroup));
            Intrinsics.checkNotNullExpressionValue(quickAccessFragment.IsEnabledMessageCompanion().FlutterError(), "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(layoutInflater, "");
        quickAccessFragment.ColorUtilsCompanion(FragmentQuickAccessBinding.IsEnabledMessage(quickAccessFragment.getLayoutInflater(), viewGroup));
        ViewFlipper viewFlipperFlutterError = quickAccessFragment.IsEnabledMessageCompanion().FlutterError();
        Intrinsics.checkNotNullExpressionValue(viewFlipperFlutterError, "");
        ViewFlipper viewFlipper = viewFlipperFlutterError;
        int i3 = IsEnabledMessageCompanion + 121;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            return viewFlipper;
        }
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View p0, Bundle p1) {
        int i = 2 % 2;
        int i2 = ColorUtils + 39;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        super.onViewCreated(p0, p1);
        IsEnabledMessage();
        ColorUtilsCompanion();
        FlutterError().ColorUtilsCompanion();
        int i4 = IsEnabledMessageCompanion + 117;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003e A[PHI: r1
      0x003e: PHI (r1v12 br.com.xpinc.commons.xpuzzle.view.collectionshortcut.CollectionShortcutsView) = 
      (r1v6 br.com.xpinc.commons.xpuzzle.view.collectionshortcut.CollectionShortcutsView)
      (r1v15 br.com.xpinc.commons.xpuzzle.view.collectionshortcut.CollectionShortcutsView)
     binds: [B:8:0x002e, B:5:0x001f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0030 A[PHI: r1 r3
      0x0030: PHI (r1v7 br.com.xpinc.commons.xpuzzle.view.collectionshortcut.CollectionShortcutsView) = 
      (r1v6 br.com.xpinc.commons.xpuzzle.view.collectionshortcut.CollectionShortcutsView)
      (r1v15 br.com.xpinc.commons.xpuzzle.view.collectionshortcut.CollectionShortcutsView)
     binds: [B:8:0x002e, B:5:0x001f] A[DONT_GENERATE, DONT_INLINE]
      0x0030: PHI (r3v1 br.com.xpinc.global.quickaccess.data.service.model.QuickAccessVO) = 
      (r3v0 br.com.xpinc.global.quickaccess.data.service.model.QuickAccessVO)
      (r3v5 br.com.xpinc.global.quickaccess.data.service.model.QuickAccessVO)
     binds: [B:8:0x002e, B:5:0x001f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void FlutterError(br.com.xpinc.global.quickaccess.domain.model.QuickAccessContent r7) {
        /*
            r6 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.global.quickaccess.presentation.QuickAccessFragment.ColorUtils
            int r1 = r1 + 71
            int r2 = r1 % 128
            br.com.xpinc.global.quickaccess.presentation.QuickAccessFragment.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 == 0) goto L22
            br.com.xpinc.global.quickaccess.databinding.FragmentQuickAccessBinding r1 = r6.IsEnabledMessageCompanion()
            br.com.xpinc.global.quickaccess.databinding.LayoutQuickAccessNormalBinding r1 = r1.IsEnabledMessage
            br.com.xpinc.commons.xpuzzle.view.collectionshortcut.CollectionShortcutsView r1 = r1.ColorUtilsCompanion
            br.com.xpinc.global.quickaccess.data.service.model.QuickAccessVO r3 = r7.getShortcuts()
            r4 = 19
            int r4 = r4 / 0
            if (r3 == 0) goto L3e
            goto L30
        L22:
            br.com.xpinc.global.quickaccess.databinding.FragmentQuickAccessBinding r1 = r6.IsEnabledMessageCompanion()
            br.com.xpinc.global.quickaccess.databinding.LayoutQuickAccessNormalBinding r1 = r1.IsEnabledMessage
            br.com.xpinc.commons.xpuzzle.view.collectionshortcut.CollectionShortcutsView r1 = r1.ColorUtilsCompanion
            br.com.xpinc.global.quickaccess.data.service.model.QuickAccessVO r3 = r7.getShortcuts()
            if (r3 == 0) goto L3e
        L30:
            int r4 = br.com.xpinc.global.quickaccess.presentation.QuickAccessFragment.IsEnabledMessageCompanion
            int r4 = r4 + 109
            int r5 = r4 % 128
            br.com.xpinc.global.quickaccess.presentation.QuickAccessFragment.ColorUtils = r5
            int r4 = r4 % r0
            java.lang.String r3 = r3.getLabel()
            goto L3f
        L3e:
            r3 = r2
        L3f:
            r1.setLabel(r3)
            br.com.xpinc.global.quickaccess.databinding.FragmentQuickAccessBinding r1 = r6.IsEnabledMessageCompanion()
            br.com.xpinc.global.quickaccess.databinding.LayoutQuickAccessNormalBinding r1 = r1.IsEnabledMessage
            br.com.xpinc.commons.xpuzzle.view.collectionshortcut.CollectionShortcutsView r1 = r1.ColorUtilsCompanion
            br.com.xpinc.global.quickaccess.data.service.model.QuickAccessVO r7 = r7.getShortcuts()
            if (r7 == 0) goto L5a
            java.util.List r7 = r7.getItems()
            if (r7 == 0) goto L5a
            java.util.List r2 = br.com.xpinc.global.quickaccess.domain.QuickAccessMapperKt.IsEnabledMessage(r7)
        L5a:
            if (r2 != 0) goto L69
            int r7 = br.com.xpinc.global.quickaccess.presentation.QuickAccessFragment.IsEnabledMessageCompanion
            int r7 = r7 + 101
            int r2 = r7 % 128
            br.com.xpinc.global.quickaccess.presentation.QuickAccessFragment.ColorUtils = r2
            int r7 = r7 % r0
            java.util.List r2 = kotlin.collections.CollectionsKt.emptyList()
        L69:
            r1.setItems(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.global.quickaccess.presentation.QuickAccessFragment.FlutterError(br.com.xpinc.global.quickaccess.domain.model.QuickAccessContent):void");
    }

    private static final void IsEnabledMessage(QuickAccessFragment quickAccessFragment) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 65;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(quickAccessFragment, "");
            quickAccessFragment.FlutterError().ColorUtilsCompanion();
            throw null;
        }
        Intrinsics.checkNotNullParameter(quickAccessFragment, "");
        quickAccessFragment.FlutterError().ColorUtilsCompanion();
        int i3 = ColorUtils + 119;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    private static final void ColorUtilsCompanion(QuickAccessFragment quickAccessFragment) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 37;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(quickAccessFragment, "");
        quickAccessFragment.FlutterError().ColorUtilsCompanion();
        int i4 = IsEnabledMessageCompanion + 109;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private final void IsEnabledMessage() {
        int i = 2 % 2;
        IsEnabledMessageCompanion().IsEnabledMessage.ColorUtilsCompanion.setOnItemClicked(new QuickAccessFragment$listeners$1(FlutterError()));
        IsEnabledMessageCompanion().FlutterError.ColorUtils.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.global.quickaccess.presentation.QuickAccessFragment$$ExternalSyntheticLambda3
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 43;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                QuickAccessFragment.ColorUtilsCompanion(this.ColorUtilsCompanion, view);
                int i5 = ColorUtils + 19;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    throw null;
                }
            }
        });
        IsEnabledMessageCompanion().FlutterError.IsEnabledMessageCompanion.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.global.quickaccess.presentation.QuickAccessFragment$$ExternalSyntheticLambda4
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 109;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                QuickAccessFragment.ColorUtils(this.ColorUtilsCompanion, view);
                int i5 = IsEnabledMessage + 109;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 40 / 0;
                }
            }
        });
        int i2 = IsEnabledMessageCompanion + 11;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 17 / 0;
        }
    }

    private static final Unit IsEnabledMessageCompanion(QuickAccessFragment quickAccessFragment, StateComponent.State state) {
        int i = 2 % 2;
        int i2 = ColorUtils + 109;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(quickAccessFragment, "");
        Intrinsics.checkNotNullParameter(state, "");
        IsEnabledMessage(1698280573, FlowKt__ErrorsKt$catchImpl$1.ColorUtils(), new Object[]{quickAccessFragment, state}, FlowKt__ErrorsKt$catchImpl$1.ColorUtils(), -1698280570, FlowKt__ErrorsKt$catchImpl$1.ColorUtils(), FlowKt__ErrorsKt$catchImpl$1.ColorUtils());
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtils + 107;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 32 / 0;
        }
        return unit;
    }

    private static final Unit FlutterError(QuickAccessFragment quickAccessFragment, QuickAccessContent quickAccessContent) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 49;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(quickAccessFragment, "");
        Intrinsics.checkNotNullParameter(quickAccessContent, "");
        quickAccessFragment.FlutterError(quickAccessContent);
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessageCompanion + 23;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void ColorUtilsCompanion() {
        int i = 2 % 2;
        SingleLiveEvent<StateComponent.State> singleLiveEventFlutterError = FlutterError().FlutterError();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "");
        singleLiveEventFlutterError.observe(viewLifecycleOwner, new SafeObserver(new Function1() { // from class: br.com.xpinc.global.quickaccess.presentation.QuickAccessFragment$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 37;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtils = QuickAccessFragment.ColorUtils(this.IsEnabledMessageCompanion, (StateComponent.State) obj);
                int i5 = ColorUtilsCompanion + 53;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    return unitColorUtils;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }));
        SingleLiveEvent<QuickAccessContent> singleLiveEventIsEnabledMessageCompanion = FlutterError().IsEnabledMessageCompanion();
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "");
        singleLiveEventIsEnabledMessageCompanion.observe(viewLifecycleOwner2, new SafeObserver(new Function1() { // from class: br.com.xpinc.global.quickaccess.presentation.QuickAccessFragment$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 13;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                QuickAccessFragment quickAccessFragment = this.FlutterError;
                QuickAccessContent quickAccessContent = (QuickAccessContent) obj;
                if (i4 != 0) {
                    return QuickAccessFragment.ColorUtils(quickAccessFragment, quickAccessContent);
                }
                QuickAccessFragment.ColorUtils(quickAccessFragment, quickAccessContent);
                throw null;
            }
        }));
        SingleLiveEvent<String> singleLiveEventColorUtils = FlutterError().ColorUtils();
        LifecycleOwner viewLifecycleOwner3 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner3, "");
        singleLiveEventColorUtils.observe(viewLifecycleOwner3, new SafeObserver(new Function1() { // from class: br.com.xpinc.global.quickaccess.presentation.QuickAccessFragment$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 3;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unit = (Unit) QuickAccessFragment.IsEnabledMessage(1224709664, FlowKt__ErrorsKt$catchImpl$1.ColorUtils(), new Object[]{this.IsEnabledMessage, (String) obj}, FlowKt__ErrorsKt$catchImpl$1.ColorUtils(), -1224709663, FlowKt__ErrorsKt$catchImpl$1.ColorUtils(), FlowKt__ErrorsKt$catchImpl$1.ColorUtils());
                int i5 = ColorUtilsCompanion + 7;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return unit;
                }
                throw null;
            }
        }));
        int i2 = IsEnabledMessageCompanion + 63;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit FlutterError(QuickAccessFragment quickAccessFragment, String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 59;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(quickAccessFragment, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intent intentColorUtils = DeeplinkExtensionsKt.ColorUtils(DeeplinkExtensionsKt.IsEnabledMessageCompanion(str));
        intentColorUtils.setAction("android.intent.action.VIEW");
        Context contextRequireContext = quickAccessFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "");
        DeeplinkExtensionsKt.IsEnabledMessage(intentColorUtils, contextRequireContext);
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessageCompanion + 125;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        QuickAccessFragment quickAccessFragment = (QuickAccessFragment) objArr[0];
        int i = 2 % 2;
        int i2 = WhenMappings.$EnumSwitchMapping$0[((StateComponent.State) objArr[1]).ordinal()];
        Object obj = null;
        if (i2 != 1) {
            if (i2 == 2) {
                quickAccessFragment.IsEnabledMessageCompanion().ColorUtils.setDisplayedChild(1);
                return null;
            }
            int i3 = ColorUtils + 119;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 == 0 ? i2 == 3 : i2 == 5) {
                quickAccessFragment.IsEnabledMessageCompanion().ColorUtils.setDisplayedChild(0);
                int i4 = IsEnabledMessageCompanion + 85;
                ColorUtils = i4 % 128;
                if (i4 % 2 != 0) {
                    return null;
                }
                obj.hashCode();
                throw null;
            }
        }
        quickAccessFragment.IsEnabledMessageCompanion().ColorUtils.setDisplayedChild(2);
        return null;
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/global/quickaccess/presentation/QuickAccessFragment$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/global/quickaccess/presentation/QuickAccessFragment;", "IsEnabledMessage", "()Lbr/com/xpinc/global/quickaccess/presentation/QuickAccessFragment;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        @JvmStatic
        public static QuickAccessFragment IsEnabledMessage() {
            int i = 2 % 2;
            QuickAccessFragment quickAccessFragment = new QuickAccessFragment();
            int i2 = IsEnabledMessageCompanion + 57;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return quickAccessFragment;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        QuickAccessFragment quickAccessFragment = (QuickAccessFragment) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtils + 113;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(quickAccessFragment, str);
        int i4 = ColorUtils + 41;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unitFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private void ColorUtilsCompanion(FragmentQuickAccessBinding fragmentQuickAccessBinding) {
        int i = 2 % 2;
        int i2 = ColorUtils + 41;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(fragmentQuickAccessBinding, "");
        this.ColorUtilsCompanion = fragmentQuickAccessBinding;
        if (i3 != 0) {
            throw null;
        }
    }

    @Override // br.com.xpinc.mobile.commons.widgets.presentation.Widget, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        return (View) IsEnabledMessage(-1280219512, FlowKt__ErrorsKt$catchImpl$1.ColorUtils(), new Object[]{this, p0, p1, p2}, FlowKt__ErrorsKt$catchImpl$1.ColorUtils(), 1280219512, FlowKt__ErrorsKt$catchImpl$1.ColorUtils(), FlowKt__ErrorsKt$catchImpl$1.ColorUtils());
    }

    @Override // br.com.xpinc.mobile.commons.widgets.presentation.Widget
    public final /* synthetic */ ViewBinding ColorUtils() {
        return (ViewBinding) IsEnabledMessage(-839770516, FlowKt__ErrorsKt$catchImpl$1.ColorUtils(), new Object[]{this}, FlowKt__ErrorsKt$catchImpl$1.ColorUtils(), 839770518, FlowKt__ErrorsKt$catchImpl$1.ColorUtils(), FlowKt__ErrorsKt$catchImpl$1.ColorUtils());
    }

    /* JADX WARN: Finally extract failed */
    private static /* synthetic */ void IsEnabledMessageCompanion(QuickAccessFragment quickAccessFragment, View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 23;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                ColorUtilsCompanion(quickAccessFragment);
                Callback.onClick_exit();
                obj.hashCode();
                throw null;
            }
            ColorUtilsCompanion(quickAccessFragment);
            Callback.onClick_exit();
            int i4 = IsEnabledMessageCompanion + 57;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ void IsEnabledMessage(QuickAccessFragment quickAccessFragment, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 91;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                IsEnabledMessage(quickAccessFragment);
                Callback.onClick_exit();
                int i4 = 29 / 0;
            } else {
                IsEnabledMessage(quickAccessFragment);
                Callback.onClick_exit();
            }
            int i5 = IsEnabledMessageCompanion + 79;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private final void IsEnabledMessage(StateComponent.State p0) {
        IsEnabledMessage(1698280573, FlowKt__ErrorsKt$catchImpl$1.ColorUtils(), new Object[]{this, p0}, FlowKt__ErrorsKt$catchImpl$1.ColorUtils(), -1698280570, FlowKt__ErrorsKt$catchImpl$1.ColorUtils(), FlowKt__ErrorsKt$catchImpl$1.ColorUtils());
    }

    public static /* synthetic */ Unit ColorUtils(QuickAccessFragment quickAccessFragment, QuickAccessContent quickAccessContent) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 65;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError(quickAccessFragment, quickAccessContent);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitFlutterError = FlutterError(quickAccessFragment, quickAccessContent);
        int i3 = IsEnabledMessageCompanion + 103;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return unitFlutterError;
    }

    public static /* synthetic */ void ColorUtils(QuickAccessFragment quickAccessFragment, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 49;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(quickAccessFragment, view);
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ColorUtils(QuickAccessFragment quickAccessFragment, StateComponent.State state) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 103;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(quickAccessFragment, state);
        if (i3 == 0) {
            int i4 = 39 / 0;
        }
        return unitIsEnabledMessageCompanion;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int FlutterError = 1;
        private static int IsEnabledMessage;

        static {
            int[] iArr = new int[StateComponent.State.values().length];
            try {
                iArr[StateComponent.State.ColorUtils.ordinal()] = 1;
                int i = FlutterError + 125;
                IsEnabledMessage = i % 128;
                if (i % 2 == 0) {
                    int i2 = 2 % 2;
                }
            } catch (Exception e) {
                throw e;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[StateComponent.State.ColorUtilsCompanion.ordinal()] = 2;
                int i3 = 2 % 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[StateComponent.State.WakelockPlusApi.ordinal()] = 3;
                int i4 = IsEnabledMessage + 99;
                FlutterError = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 2 % 2;
                }
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(QuickAccessFragment quickAccessFragment, String str) {
        return (Unit) IsEnabledMessage(1224709664, FlowKt__ErrorsKt$catchImpl$1.ColorUtils(), new Object[]{quickAccessFragment, str}, FlowKt__ErrorsKt$catchImpl$1.ColorUtils(), -1224709663, FlowKt__ErrorsKt$catchImpl$1.ColorUtils(), FlowKt__ErrorsKt$catchImpl$1.ColorUtils());
    }

    public static /* synthetic */ void ColorUtilsCompanion(QuickAccessFragment quickAccessFragment, View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 11;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(quickAccessFragment, view);
        int i4 = ColorUtils + 25;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
