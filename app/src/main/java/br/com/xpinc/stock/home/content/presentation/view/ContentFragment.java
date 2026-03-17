package br.com.xpinc.stock.home.content.presentation.view;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.LiveData;
import androidx.view.ViewModelProvider;
import br.com.xpinc.mobile.commons.base.ActivityVMFragmentDelegate;
import br.com.xpinc.mobile.commons.base.BaseMvvmFragment;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt;
import br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt;
import br.com.xpinc.stock.home.content.databinding.ContentErrorBinding;
import br.com.xpinc.stock.home.content.databinding.ContentFragmentBinding;
import br.com.xpinc.stock.home.content.databinding.ContentLoadingBinding;
import br.com.xpinc.stock.home.content.presentation.view.adapter.ContentItemAdapter;
import br.com.xpinc.stock.home.content.presentation.view.adapter.ContentItemClickListener;
import br.com.xpinc.stock.home.content.presentation.viewmodel.ContentViewModel;
import br.com.xpinc.stock.home.content.presentation.viewmodel.UiState;
import com.dynatrace.android.callback.Callback;
import com.google.android.gms.internal.measurement.zzee;
import com.xpinc.soma.typography.SomaTextView;
import com.xpinc.soma.view.StateComponent;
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
import org.bouncycastle.crypto.digests.Kangaroo;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 &2\u00020\u00012\u00020\u0002:\u0001&B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J+\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0004J\u000f\u0010\u0012\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0004J\u000f\u0010\u0013\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0004J\u000f\u0010\u0014\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0004J\u000f\u0010\u0015\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0015\u0010\u0004J\u000f\u0010\u0016\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0016\u0010\u0004J\u001d\u0010\u0019\u001a\u00020\u000e2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u001b2\u0006\u0010\b\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u0013\u0010\u001cR\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u001eR\u001b\u0010\u0015\u001a\u00020\u001f8GX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010 \u001a\u0004\b!\u0010\"R\u001b\u0010\u0019\u001a\u00020#8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010$\u001a\u0004\b\u0019\u0010%"}, d2 = {"Lbr/com/xpinc/stock/home/content/presentation/view/ContentFragment;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmFragment;", "Lbr/com/xpinc/stock/home/content/presentation/view/adapter/ContentItemClickListener;", "<init>", "()V", "Landroid/view/LayoutInflater;", "p0", "Landroid/view/ViewGroup;", "p1", "Landroid/os/Bundle;", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "ColorUtils", "ColorUtilsCompanion", "IsEnabledMessageCompanion", "FlutterError", "ToggleMessage", "", "Lbr/com/xpinc/stock/home/content/presentation/model/ContentItemUiModel;", "IsEnabledMessage", "(Ljava/util/List;)V", "", "(Ljava/lang/String;Ljava/lang/String;)V", "Lbr/com/xpinc/stock/home/content/databinding/ContentFragmentBinding;", "Lbr/com/xpinc/stock/home/content/databinding/ContentFragmentBinding;", "Lbr/com/xpinc/stock/home/content/presentation/viewmodel/ContentViewModel;", "Lbr/com/xpinc/mobile/commons/base/ActivityVMFragmentDelegate;", "WakelockPlusApiCompanion", "()Lbr/com/xpinc/stock/home/content/presentation/viewmodel/ContentViewModel;", "Lbr/com/xpinc/stock/home/content/presentation/view/adapter/ContentItemAdapter;", "Lkotlin/Lazy;", "()Lbr/com/xpinc/stock/home/content/presentation/view/adapter/ContentItemAdapter;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ContentFragment extends BaseMvvmFragment implements ContentItemClickListener {
    static final /* synthetic */ KProperty<Object>[] ColorUtils = {Reflection.property1(new PropertyReference1Impl(ContentFragment.class, "viewModel", "getViewModel()Lbr/com/xpinc/stock/home/content/presentation/viewmodel/ContentViewModel;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int IsEnabledMessage = 0;
    private static int Messages_gKt = 0;
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Lazy IsEnabledMessage = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.stock.home.content.presentation.view.ContentFragment$$ExternalSyntheticLambda0
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 59;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            ContentItemAdapter contentItemAdapter = (ContentItemAdapter) ContentFragment.IsEnabledMessage(new Object[]{this.ColorUtils}, -465284524, Kangaroo.FlutterError(), Kangaroo.FlutterError(), 465284525, Kangaroo.FlutterError(), Kangaroo.FlutterError());
            int i4 = ColorUtilsCompanion + 11;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return contentItemAdapter;
        }
    });
    private final ActivityVMFragmentDelegate FlutterError;
    private ContentFragmentBinding IsEnabledMessageCompanion;

    public static /* synthetic */ Object IsEnabledMessage(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i;
        int i8 = ~((~i4) | i7 | i2);
        int i9 = ~i2;
        int i10 = (~(i7 | i4)) | (~(i7 | i9)) | (~(i9 | i4));
        int i11 = (~(i9 | i)) | i4;
        int i12 = i + i4 + i6 + ((-946781377) * i3) + ((-59450693) * i5);
        int i13 = i12 * i12;
        int i14 = (((-143250568) * i) - 346488832) + (357422218 * i4) + (i8 * (-1897147255)) + ((-1897147255) * i10) + (1897147255 * i11) + ((-2040397824) * i6) + ((-1205993472) * i3) + ((-1651113984) * i5) + ((-884408320) * i13);
        int i15 = ((i * 358501064) - 1042343473) + (i4 * 358500518) + (i8 * (-273)) + (i10 * (-273)) + (i11 * 273) + (i6 * 358500791) + (i3 * (-249165559)) + (i5 * 1905372845) + (i13 * 573505536);
        int i16 = i14 + (i15 * i15 * (-553189376));
        return i16 != 1 ? i16 != 2 ? IsEnabledMessage(objArr) : IsEnabledMessageCompanion(objArr) : ColorUtils(objArr);
    }

    public ContentFragment() {
        final ContentFragment contentFragment = this;
        this.FlutterError = new ActivityVMFragmentDelegate(Reflection.getOrCreateKotlinClass(ContentViewModel.class), new Function0<ViewModelProvider.Factory>() { // from class: br.com.xpinc.stock.home.content.presentation.view.ContentFragment$special$$inlined$appActivityViewModel$1
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ ViewModelProvider.Factory invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 67;
                ColorUtilsCompanion = i2 % 128;
                if (i2 % 2 != 0) {
                    IsEnabledMessageCompanion();
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                ViewModelProvider.Factory factoryIsEnabledMessageCompanion = IsEnabledMessageCompanion();
                int i3 = ColorUtilsCompanion + 21;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                return factoryIsEnabledMessageCompanion;
            }

            private ViewModelProvider.Factory IsEnabledMessageCompanion() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 27;
                IsEnabledMessage = i2 % 128;
                if (i2 % 2 == 0) {
                    contentFragment.requireBaseActivity().getVmFactory();
                    throw null;
                }
                DaggerViewModelFactory vmFactory = contentFragment.requireBaseActivity().getVmFactory();
                int i3 = ColorUtilsCompanion + 75;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                return vmFactory;
            }
        });
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = WakelockPlusApi + 111;
        Messages_gKt = i % 128;
        if (i % 2 == 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }

    private ContentViewModel WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 47;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        ContentViewModel contentViewModel = (ContentViewModel) this.FlutterError.IsEnabledMessage(this, ColorUtils[0]);
        int i4 = WakelockPlusApiCompanion + 85;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return contentViewModel;
        }
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        ContentFragment contentFragment = (ContentFragment) objArr[0];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 103;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return (ContentItemAdapter) contentFragment.IsEnabledMessage.getValue();
        }
        throw null;
    }

    private static final ContentItemAdapter FlutterError(ContentFragment contentFragment) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(contentFragment, "");
        ContentItemAdapter contentItemAdapter = new ContentItemAdapter(contentFragment);
        int i2 = IsEnabledMessage + 81;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        return contentItemAdapter;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        ConstraintLayout constraintLayout;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 3;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            ContentFragmentBinding contentFragmentBindingColorUtils = ContentFragmentBinding.ColorUtils(p0, p1);
            this.IsEnabledMessageCompanion = contentFragmentBindingColorUtils;
            ConstraintLayout constraintLayoutIsEnabledMessageCompanion = contentFragmentBindingColorUtils.IsEnabledMessageCompanion();
            Intrinsics.checkNotNullExpressionValue(constraintLayoutIsEnabledMessageCompanion, "");
            constraintLayout = constraintLayoutIsEnabledMessageCompanion;
            int i3 = 90 / 0;
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            ContentFragmentBinding contentFragmentBindingColorUtils2 = ContentFragmentBinding.ColorUtils(p0, p1);
            this.IsEnabledMessageCompanion = contentFragmentBindingColorUtils2;
            ConstraintLayout constraintLayoutIsEnabledMessageCompanion2 = contentFragmentBindingColorUtils2.IsEnabledMessageCompanion();
            Intrinsics.checkNotNullExpressionValue(constraintLayoutIsEnabledMessageCompanion2, "");
            constraintLayout = constraintLayoutIsEnabledMessageCompanion2;
        }
        int i4 = IsEnabledMessage + 83;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return constraintLayout;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View p0, Bundle p1) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 43;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        super.onViewCreated(p0, p1);
        IsEnabledMessageCompanion();
        ColorUtils();
        ColorUtilsCompanion();
        int i4 = WakelockPlusApiCompanion + 5;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 37;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onDestroyView();
        this.IsEnabledMessageCompanion = null;
        if (i3 == 0) {
            throw null;
        }
        int i4 = WakelockPlusApiCompanion + 117;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001f A[PHI: r1
      0x001f: PHI (r1v5 com.xpinc.soma.typography.SomaTextView) = (r1v4 com.xpinc.soma.typography.SomaTextView), (r1v6 com.xpinc.soma.typography.SomaTextView) binds: [B:10:0x001d, B:7:0x0018] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void ColorUtils() {
        /*
            r10 = this;
            r0 = 2
            int r1 = r0 % r0
            br.com.xpinc.stock.home.content.databinding.ContentFragmentBinding r1 = r10.IsEnabledMessageCompanion
            r2 = 0
            if (r1 == 0) goto L2a
            int r3 = br.com.xpinc.stock.home.content.presentation.view.ContentFragment.WakelockPlusApiCompanion
            int r3 = r3 + 45
            int r4 = r3 % 128
            br.com.xpinc.stock.home.content.presentation.view.ContentFragment.IsEnabledMessage = r4
            int r3 = r3 % r0
            if (r3 == 0) goto L1b
            com.xpinc.soma.typography.SomaTextView r1 = r1.IsEnabledMessageCompanion
            r3 = 42
            int r3 = r3 / r2
            if (r1 == 0) goto L2a
            goto L1f
        L1b:
            com.xpinc.soma.typography.SomaTextView r1 = r1.IsEnabledMessageCompanion
            if (r1 == 0) goto L2a
        L1f:
            int r3 = br.com.xpinc.stock.home.content.R.string.IsEnabledMessageCompanion
            java.lang.String r3 = r10.getString(r3)
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            r1.setText(r3)
        L2a:
            br.com.xpinc.stock.home.content.databinding.ContentFragmentBinding r1 = r10.IsEnabledMessageCompanion
            if (r1 == 0) goto L6a
            int r3 = br.com.xpinc.stock.home.content.presentation.view.ContentFragment.WakelockPlusApiCompanion
            int r3 = r3 + 15
            int r4 = r3 % 128
            br.com.xpinc.stock.home.content.presentation.view.ContentFragment.IsEnabledMessage = r4
            int r3 = r3 % r0
            androidx.recyclerview.widget.RecyclerView r1 = r1.ColorUtils
            if (r1 == 0) goto L6a
            int r3 = br.com.xpinc.stock.home.content.presentation.view.ContentFragment.IsEnabledMessage
            int r3 = r3 + 3
            int r4 = r3 % 128
            br.com.xpinc.stock.home.content.presentation.view.ContentFragment.WakelockPlusApiCompanion = r4
            int r3 = r3 % r0
            r0 = 1
            java.lang.Object[] r3 = new java.lang.Object[r0]
            r3[r2] = r10
            int r5 = org.bouncycastle.crypto.digests.Kangaroo.FlutterError()
            int r9 = org.bouncycastle.crypto.digests.Kangaroo.FlutterError()
            int r6 = org.bouncycastle.crypto.digests.Kangaroo.FlutterError()
            int r8 = org.bouncycastle.crypto.digests.Kangaroo.FlutterError()
            r4 = -1145550604(0xffffffffbbb848f4, float:-0.005623931)
            r7 = 1145550606(0x4447b70e, float:798.8602)
            java.lang.Object r0 = IsEnabledMessage(r3, r4, r5, r6, r7, r8, r9)
            br.com.xpinc.stock.home.content.presentation.view.adapter.ContentItemAdapter r0 = (br.com.xpinc.stock.home.content.presentation.view.adapter.ContentItemAdapter) r0
            androidx.recyclerview.widget.RecyclerView$Adapter r0 = (androidx.recyclerview.widget.RecyclerView.Adapter) r0
            r1.setAdapter(r0)
        L6a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.home.content.presentation.view.ContentFragment.ColorUtils():void");
    }

    private static final void ColorUtils(ContentFragment contentFragment) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 59;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(contentFragment, "");
        contentFragment.WakelockPlusApiCompanion().IsEnabledMessage();
        int i4 = WakelockPlusApiCompanion + 117;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 54 / 0;
        }
    }

    private final void ColorUtilsCompanion() {
        ContentErrorBinding contentErrorBinding;
        HorizontalScrollView horizontalScrollView;
        int i = 2 % 2;
        ContentFragmentBinding contentFragmentBinding = this.IsEnabledMessageCompanion;
        if (contentFragmentBinding != null && (contentErrorBinding = contentFragmentBinding.ColorUtilsCompanion) != null && (horizontalScrollView = contentErrorBinding.ColorUtils) != null) {
            horizontalScrollView.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.home.content.presentation.view.ContentFragment$$ExternalSyntheticLambda2
                private static int FlutterError = 1;
                private static int IsEnabledMessageCompanion;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i2 = 2 % 2;
                    int i3 = IsEnabledMessageCompanion + 13;
                    FlutterError = i3 % 128;
                    if (i3 % 2 == 0) {
                        ContentFragment.FlutterError(this.IsEnabledMessage, view);
                        int i4 = 25 / 0;
                    } else {
                        ContentFragment.FlutterError(this.IsEnabledMessage, view);
                    }
                    int i5 = IsEnabledMessageCompanion + 79;
                    FlutterError = i5 % 128;
                    int i6 = i5 % 2;
                }
            });
            int i2 = WakelockPlusApiCompanion + 23;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
        }
        int i4 = IsEnabledMessage + 61;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        ((LiveData) ContentViewModel.FlutterError(zzee.ColorUtils(), zzee.ColorUtils(), zzee.ColorUtils(), new Object[]{WakelockPlusApiCompanion()}, -1805654516, zzee.ColorUtils(), 1805654517)).observe(getViewLifecycleOwner(), new ContentFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.stock.home.content.presentation.view.ContentFragment$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 51;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitFlutterError = ContentFragment.FlutterError(this.ColorUtils, (UiState) obj);
                int i5 = ColorUtilsCompanion + 103;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return unitFlutterError;
            }
        }));
        int i2 = WakelockPlusApiCompanion + 121;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit IsEnabledMessageCompanion(ContentFragment contentFragment, UiState uiState) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(contentFragment, "");
        if (Intrinsics.areEqual(uiState, UiState.Error.INSTANCE)) {
            int i2 = IsEnabledMessage + 101;
            WakelockPlusApiCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                IsEnabledMessage(new Object[]{contentFragment}, 1639463372, Kangaroo.FlutterError(), Kangaroo.FlutterError(), -1639463372, Kangaroo.FlutterError(), Kangaroo.FlutterError());
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            IsEnabledMessage(new Object[]{contentFragment}, 1639463372, Kangaroo.FlutterError(), Kangaroo.FlutterError(), -1639463372, Kangaroo.FlutterError(), Kangaroo.FlutterError());
        } else if (Intrinsics.areEqual(uiState, UiState.Loading.INSTANCE)) {
            contentFragment.ToggleMessage();
        } else {
            if (!(uiState instanceof UiState.Success)) {
                throw new NoWhenBranchMatchedException();
            }
            int i3 = IsEnabledMessage + 13;
            WakelockPlusApiCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                contentFragment.IsEnabledMessage(((UiState.Success) uiState).ColorUtils());
                int i4 = 50 / 0;
            } else {
                contentFragment.IsEnabledMessage(((UiState.Success) uiState).ColorUtils());
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x008c A[PHI: r1
      0x008c: PHI (r1v2 br.com.xpinc.stock.home.content.databinding.ContentLoadingBinding) = 
      (r1v1 br.com.xpinc.stock.home.content.databinding.ContentLoadingBinding)
      (r1v3 br.com.xpinc.stock.home.content.databinding.ContentLoadingBinding)
     binds: [B:28:0x008a, B:25:0x0085] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object IsEnabledMessage(java.lang.Object[] r7) {
        /*
            r0 = 0
            r7 = r7[r0]
            br.com.xpinc.stock.home.content.presentation.view.ContentFragment r7 = (br.com.xpinc.stock.home.content.presentation.view.ContentFragment) r7
            r1 = 2
            int r2 = r1 % r1
            br.com.xpinc.stock.home.content.databinding.ContentFragmentBinding r2 = r7.IsEnabledMessageCompanion
            r3 = 0
            if (r2 == 0) goto La0
            int r4 = br.com.xpinc.stock.home.content.presentation.view.ContentFragment.WakelockPlusApiCompanion
            int r4 = r4 + 39
            int r5 = r4 % 128
            br.com.xpinc.stock.home.content.presentation.view.ContentFragment.IsEnabledMessage = r5
            int r4 = r4 % r1
            if (r4 != 0) goto L9d
            br.com.xpinc.stock.home.content.databinding.ContentErrorBinding r2 = r2.ColorUtilsCompanion
            if (r2 == 0) goto La0
            android.widget.HorizontalScrollView r4 = r2.ColorUtils
            java.lang.String r5 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r5)
            android.view.View r4 = (android.view.View) r4
            br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt.ColorUtilsCompanion(r4)
            com.xpinc.soma.cards.somacardimage.SomaCardImageSM r4 = r2.ColorUtilsCompanion
            com.xpinc.soma.view.StateComponent$State r5 = com.xpinc.soma.view.StateComponent.State.ColorUtils
            r4.setCurrentState(r5)
            com.xpinc.soma.cards.somacardimage.SomaCardImageSM r4 = r2.IsEnabledMessageCompanion
            com.xpinc.soma.view.StateComponent$State r5 = com.xpinc.soma.view.StateComponent.State.ColorUtils
            r4.setCurrentState(r5)
            com.xpinc.soma.cards.somacardimage.SomaCardImageSM r2 = r2.FlutterError
            com.xpinc.soma.view.StateComponent$State r4 = com.xpinc.soma.view.StateComponent.State.ColorUtils
            r2.setCurrentState(r4)
            br.com.xpinc.stock.home.content.databinding.ContentFragmentBinding r2 = r7.IsEnabledMessageCompanion
            if (r2 == 0) goto L53
            com.xpinc.soma.typography.SomaTextView r4 = r2.IsEnabledMessageCompanion
            if (r4 == 0) goto L53
            android.view.View r4 = (android.view.View) r4
            br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt.ColorUtilsCompanion(r4)
            int r4 = br.com.xpinc.stock.home.content.presentation.view.ContentFragment.IsEnabledMessage
            int r4 = r4 + 53
            int r5 = r4 % 128
            br.com.xpinc.stock.home.content.presentation.view.ContentFragment.WakelockPlusApiCompanion = r5
            int r4 = r4 % r1
        L53:
            if (r2 == 0) goto L73
            androidx.recyclerview.widget.RecyclerView r4 = r2.ColorUtils
            if (r4 == 0) goto L73
            int r5 = br.com.xpinc.stock.home.content.presentation.view.ContentFragment.WakelockPlusApiCompanion
            int r5 = r5 + 21
            int r6 = r5 % 128
            br.com.xpinc.stock.home.content.presentation.view.ContentFragment.IsEnabledMessage = r6
            int r5 = r5 % r1
            if (r5 != 0) goto L6a
            android.view.View r4 = (android.view.View) r4
            br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt.IsEnabledMessageCompanion(r4)
            goto L73
        L6a:
            android.view.View r4 = (android.view.View) r4
            br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt.IsEnabledMessageCompanion(r4)
            r3.hashCode()
            throw r3
        L73:
            if (r2 == 0) goto L95
            int r4 = br.com.xpinc.stock.home.content.presentation.view.ContentFragment.WakelockPlusApiCompanion
            int r4 = r4 + 39
            int r5 = r4 % 128
            br.com.xpinc.stock.home.content.presentation.view.ContentFragment.IsEnabledMessage = r5
            int r4 = r4 % r1
            if (r4 == 0) goto L88
            br.com.xpinc.stock.home.content.databinding.ContentLoadingBinding r1 = r2.IsEnabledMessage
            r2 = 26
            int r2 = r2 / r0
            if (r1 == 0) goto L95
            goto L8c
        L88:
            br.com.xpinc.stock.home.content.databinding.ContentLoadingBinding r1 = r2.IsEnabledMessage
            if (r1 == 0) goto L95
        L8c:
            android.widget.LinearLayout r0 = r1.IsEnabledMessage
            if (r0 == 0) goto L95
            android.view.View r0 = (android.view.View) r0
            br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt.IsEnabledMessageCompanion(r0)
        L95:
            br.com.xpinc.stock.home.content.presentation.viewmodel.ContentViewModel r7 = r7.WakelockPlusApiCompanion()
            r7.IsEnabledMessageCompanion()
            goto La0
        L9d:
            br.com.xpinc.stock.home.content.databinding.ContentErrorBinding r7 = r2.ColorUtilsCompanion
            throw r3
        La0:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.home.content.presentation.view.ContentFragment.IsEnabledMessage(java.lang.Object[]):java.lang.Object");
    }

    private final void ToggleMessage() {
        ContentLoadingBinding contentLoadingBinding;
        HorizontalScrollView horizontalScrollView;
        SomaTextView somaTextView;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 25;
        int i3 = i2 % 128;
        WakelockPlusApiCompanion = i3;
        int i4 = i2 % 2;
        ContentFragmentBinding contentFragmentBinding = this.IsEnabledMessageCompanion;
        if (contentFragmentBinding != null) {
            int i5 = i3 + 37;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                contentLoadingBinding = contentFragmentBinding.IsEnabledMessage;
                int i6 = 51 / 0;
                if (contentLoadingBinding == null) {
                    return;
                }
            } else {
                contentLoadingBinding = contentFragmentBinding.IsEnabledMessage;
                if (contentLoadingBinding == null) {
                    return;
                }
            }
            LinearLayout linearLayout = contentLoadingBinding.IsEnabledMessage;
            Intrinsics.checkNotNullExpressionValue(linearLayout, "");
            KotlinExtensionsKt.ColorUtilsCompanion(linearLayout);
            contentLoadingBinding.ColorUtilsCompanion.setCurrentState(StateComponent.State.WakelockPlusApi);
            contentLoadingBinding.FlutterError.setCurrentState(StateComponent.State.WakelockPlusApi);
            contentLoadingBinding.IsEnabledMessageCompanion.setCurrentState(StateComponent.State.WakelockPlusApi);
            ContentFragmentBinding contentFragmentBinding2 = this.IsEnabledMessageCompanion;
            if (contentFragmentBinding2 != null && (somaTextView = contentFragmentBinding2.IsEnabledMessageCompanion) != null) {
                KotlinExtensionsKt.IsEnabledMessageCompanion((View) somaTextView);
            }
            if (contentFragmentBinding2 != null) {
                int i7 = IsEnabledMessage + 101;
                WakelockPlusApiCompanion = i7 % 128;
                int i8 = i7 % 2;
                RecyclerView recyclerView = contentFragmentBinding2.ColorUtils;
                if (recyclerView != null) {
                    KotlinExtensionsKt.IsEnabledMessageCompanion((View) recyclerView);
                }
            }
            if (contentFragmentBinding2 != null) {
                int i9 = IsEnabledMessage + 123;
                WakelockPlusApiCompanion = i9 % 128;
                int i10 = i9 % 2;
                ContentErrorBinding contentErrorBinding = contentFragmentBinding2.ColorUtilsCompanion;
                if (contentErrorBinding != null && (horizontalScrollView = contentErrorBinding.ColorUtils) != null) {
                    KotlinExtensionsKt.IsEnabledMessageCompanion((View) horizontalScrollView);
                }
            }
            WakelockPlusApiCompanion().ColorUtilsCompanion();
            int i11 = IsEnabledMessage + 43;
            WakelockPlusApiCompanion = i11 % 128;
            int i12 = i11 % 2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x005d A[PHI: r3
      0x005d: PHI (r3v7 android.widget.LinearLayout) = (r3v6 android.widget.LinearLayout), (r3v12 android.widget.LinearLayout) binds: [B:25:0x005b, B:22:0x0056] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void IsEnabledMessage(java.util.List<br.com.xpinc.stock.home.content.presentation.model.ContentItemUiModel> r11) {
        /*
            Method dump skipped, instruction units count: 201
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.home.content.presentation.view.ContentFragment.IsEnabledMessage(java.util.List):void");
    }

    @Override // br.com.xpinc.stock.home.content.presentation.view.adapter.ContentItemClickListener
    public final void ColorUtilsCompanion(String p0, String p1) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 75;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        WakelockPlusApiCompanion().FlutterError(p1);
        Intent intentColorUtils = DeeplinkExtensionsKt.ColorUtils(DeeplinkExtensionsKt.IsEnabledMessageCompanion(p0));
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "");
        DeeplinkExtensionsKt.IsEnabledMessage(intentColorUtils, contextRequireContext);
        int i4 = WakelockPlusApiCompanion + 85;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 38 / 0;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/stock/home/content/presentation/view/ContentFragment$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/stock/home/content/presentation/view/ContentFragment;", "FlutterError", "()Lbr/com/xpinc/stock/home/content/presentation/view/ContentFragment;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        public static ContentFragment FlutterError() {
            int i = 2 % 2;
            ContentFragment contentFragment = new ContentFragment();
            int i2 = IsEnabledMessage + 33;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return contentFragment;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        ContentFragment contentFragment = (ContentFragment) objArr[0];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 109;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        ContentItemAdapter contentItemAdapterFlutterError = FlutterError(contentFragment);
        int i4 = WakelockPlusApiCompanion + 107;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return contentItemAdapterFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void FlutterError() {
        IsEnabledMessage(new Object[]{this}, 1639463372, Kangaroo.FlutterError(), Kangaroo.FlutterError(), -1639463372, Kangaroo.FlutterError(), Kangaroo.FlutterError());
    }

    private static /* synthetic */ void IsEnabledMessage(ContentFragment contentFragment, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 61;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            ColorUtils(contentFragment);
            Callback.onClick_exit();
            int i4 = IsEnabledMessage + 59;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private final ContentItemAdapter IsEnabledMessage() {
        return (ContentItemAdapter) IsEnabledMessage(new Object[]{this}, -1145550604, Kangaroo.FlutterError(), Kangaroo.FlutterError(), 1145550606, Kangaroo.FlutterError(), Kangaroo.FlutterError());
    }

    public static /* synthetic */ ContentItemAdapter ColorUtilsCompanion(ContentFragment contentFragment) {
        return (ContentItemAdapter) IsEnabledMessage(new Object[]{contentFragment}, -465284524, Kangaroo.FlutterError(), Kangaroo.FlutterError(), 465284525, Kangaroo.FlutterError(), Kangaroo.FlutterError());
    }

    public static /* synthetic */ Unit FlutterError(ContentFragment contentFragment, UiState uiState) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 107;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(contentFragment, uiState);
        int i4 = WakelockPlusApiCompanion + 43;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return unitIsEnabledMessageCompanion;
        }
        throw null;
    }

    public static /* synthetic */ void FlutterError(ContentFragment contentFragment, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 103;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(contentFragment, view);
        if (i3 != 0) {
            int i4 = 39 / 0;
        }
        int i5 = WakelockPlusApiCompanion + 33;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }
}
