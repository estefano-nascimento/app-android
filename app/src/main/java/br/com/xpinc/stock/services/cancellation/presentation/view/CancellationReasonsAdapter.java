package br.com.xpinc.stock.services.cancellation.presentation.view;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.topaz.g0.f;
import br.com.xpinc.stock.commons.util.DiffUtilDelegate;
import br.com.xpinc.stock.services.cancellation.domain.model.CancellationReason;
import br.com.xpinc.stock.services.cancellation.presentation.view.CancellationReasonsAdapter;
import br.com.xpinc.stock.services.databinding.CancellationReasonsItemBinding;
import com.dynatrace.android.callback.Callback;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.xpinc.soma.toggles.SomaRadioButton;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.Delegates;
import kotlin.properties.ObservableProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\b\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u00012\b\u0012\u0004\u0012\u00020\u00040\u0003:\u0001\u001eB\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0006\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ#\u0010\u000f\u001a\u00020\u000e2\n\u0010\u0006\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R$\u0010\u0013\u001a\u0004\u0018\u00010\n8\u0001@\u0001X\u0080\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0016\u001a\u0004\b\u000f\u0010\u0017\"\u0004\b\u0015\u0010\u0018R$\u0010\u0019\u001a\u0004\u0018\u00010\n8\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0019\u0010\u0017\"\u0004\b\u000f\u0010\u0018R7\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u001a2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u001a8W@WX\u0097\u008e\u0002¢\u0006\u0012\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u0015\u0010\u001c\"\u0004\b\u0013\u0010\u001d"}, d2 = {"Lbr/com/xpinc/stock/services/cancellation/presentation/view/CancellationReasonsAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lbr/com/xpinc/stock/services/cancellation/presentation/view/CancellationReasonsAdapter$CancellationReasonsViewHolder;", "Lbr/com/xpinc/stock/commons/util/DiffUtilDelegate;", "Lbr/com/xpinc/stock/services/cancellation/domain/model/CancellationReason;", "Lbr/com/xpinc/stock/services/cancellation/presentation/view/CancellationReasonsListener;", "p0", "<init>", "(Lbr/com/xpinc/stock/services/cancellation/presentation/view/CancellationReasonsListener;)V", "Landroid/view/ViewGroup;", "", "p1", "IsEnabledMessage", "(Landroid/view/ViewGroup;)Lbr/com/xpinc/stock/services/cancellation/presentation/view/CancellationReasonsAdapter$CancellationReasonsViewHolder;", "", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/stock/services/cancellation/presentation/view/CancellationReasonsAdapter$CancellationReasonsViewHolder;I)V", "getItemCount", "()I", "ColorUtilsCompanion", "Lbr/com/xpinc/stock/services/cancellation/presentation/view/CancellationReasonsListener;", "ColorUtils", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "(Ljava/lang/Integer;)V", "FlutterError", "", "Lkotlin/properties/ReadWriteProperty;", "()Ljava/util/List;", "(Ljava/util/List;)V", "CancellationReasonsViewHolder"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CancellationReasonsAdapter extends RecyclerView.Adapter<CancellationReasonsViewHolder> implements DiffUtilDelegate<CancellationReason> {
    static final /* synthetic */ KProperty<Object>[] IsEnabledMessage = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(CancellationReasonsAdapter.class, FirebaseAnalytics.Param.ITEMS, "getItems()Ljava/util/List;", 0))};
    private static int Messages_gKt = 0;
    private static int ToggleMessage = 1;
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private Integer FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final CancellationReasonsListener ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final ReadWriteProperty IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private Integer ColorUtilsCompanion;

    public static /* synthetic */ Object ColorUtils(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~(i5 | i4 | i2);
        int i8 = ~i4;
        int i9 = (~(i8 | i2)) | (~((~i2) | i5));
        int i10 = (~(i2 | (~i5))) | i8;
        int i11 = i5 + i4 + i6 + ((-2044576983) * i) + (1743660113 * i3);
        int i12 = i11 * i11;
        int i13 = ((1047202342 * i5) - 713031680) + (164951516 * i4) + (i7 * 441125413) + (441125413 * i9) + ((-441125413) * i10) + (606076928 * i6) + (689963008 * i) + ((-299892736) * i3) + ((-1081737216) * i12);
        int i14 = ((i5 * 2048727874) - 782056376) + (i4 * 2048728756) + (i7 * (-441)) + (i9 * (-441)) + (i10 * 441) + (i6 * 2048728315) + (i * 2142076211) + (i3 * (-1448904853)) + (i12 * 1885470720);
        if (i13 + (i14 * i14 * (-1618345984)) == 1) {
            return FlutterError(objArr);
        }
        CancellationReasonsAdapter cancellationReasonsAdapter = (CancellationReasonsAdapter) objArr[0];
        ViewGroup viewGroup = (ViewGroup) objArr[1];
        int i15 = 2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        CancellationReasonsItemBinding cancellationReasonsItemBindingFlutterError = CancellationReasonsItemBinding.FlutterError(LayoutInflater.from(viewGroup.getContext()), viewGroup);
        Intrinsics.checkNotNullExpressionValue(cancellationReasonsItemBindingFlutterError, "");
        CancellationReasonsViewHolder cancellationReasonsViewHolder = new CancellationReasonsViewHolder(cancellationReasonsAdapter, cancellationReasonsItemBindingFlutterError, cancellationReasonsAdapter.ColorUtils);
        int i16 = ToggleMessage + 43;
        WakelockPlusApi = i16 % 128;
        int i17 = i16 % 2;
        return cancellationReasonsViewHolder;
    }

    @Override // br.com.xpinc.stock.commons.util.DiffUtilDelegate
    public final <T> void FlutterError(RecyclerView.Adapter<?> adapter, List<? extends T> list, List<? extends T> list2, Function2<? super T, ? super T, Boolean> function2) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 123;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        DiffUtilDelegate.DefaultImpls.IsEnabledMessage(adapter, list, list2, function2);
        int i4 = ToggleMessage + 15;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = 2 % 2;
        int i3 = ToggleMessage + 13;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        IsEnabledMessageCompanion((CancellationReasonsViewHolder) viewHolder, i);
        int i5 = ToggleMessage + 25;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApi + 89;
        ToggleMessage = i3 % 128;
        Object obj = null;
        Object[] objArr = new Object[2];
        if (i3 % 2 == 0) {
            objArr[0] = this;
            objArr[1] = viewGroup;
            obj.hashCode();
            throw null;
        }
        objArr[0] = this;
        objArr[1] = viewGroup;
        CancellationReasonsViewHolder cancellationReasonsViewHolder = (CancellationReasonsViewHolder) ColorUtils(objArr, f.ColorUtils(), f.ColorUtils(), f.ColorUtils(), -120200564, 120200564, f.ColorUtils());
        int i4 = WakelockPlusApi + 91;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return cancellationReasonsViewHolder;
        }
        throw null;
    }

    public CancellationReasonsAdapter(CancellationReasonsListener cancellationReasonsListener) {
        Intrinsics.checkNotNullParameter(cancellationReasonsListener, "");
        this.ColorUtils = cancellationReasonsListener;
        Delegates delegates = Delegates.INSTANCE;
        final List listEmptyList = CollectionsKt.emptyList();
        this.IsEnabledMessage = new ObservableProperty<List<? extends CancellationReason>>(listEmptyList) { // from class: br.com.xpinc.stock.services.cancellation.presentation.view.CancellationReasonsAdapter$special$$inlined$observable$1
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> p0, List<? extends CancellationReason> p1, List<? extends CancellationReason> p2) {
                int i = 2 % 2;
                int i2 = ColorUtils + 81;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(p0, "");
                CancellationReasonsAdapter cancellationReasonsAdapter = this;
                CancellationReasonsAdapter cancellationReasonsAdapter2 = cancellationReasonsAdapter;
                cancellationReasonsAdapter.FlutterError(cancellationReasonsAdapter2, p1, p2, new Function2<CancellationReason, CancellationReason, Boolean>() { // from class: br.com.xpinc.stock.services.cancellation.presentation.view.CancellationReasonsAdapter$items$2$1
                    private static int ColorUtils = 1;
                    private static int ColorUtilsCompanion = 0;
                    private static int FlutterError = 1;
                    private static int IsEnabledMessageCompanion;

                    private static Boolean IsEnabledMessageCompanion(CancellationReason cancellationReason, CancellationReason cancellationReason2) {
                        boolean z;
                        int i4 = 2 % 2;
                        int i5 = ColorUtilsCompanion + 83;
                        ColorUtils = i5 % 128;
                        int i6 = i5 % 2;
                        Intrinsics.checkNotNullParameter(cancellationReason, "");
                        Intrinsics.checkNotNullParameter(cancellationReason2, "");
                        if (cancellationReason.getId() == cancellationReason2.getId()) {
                            z = true;
                        } else {
                            int i7 = ColorUtilsCompanion + 79;
                            ColorUtils = i7 % 128;
                            int i8 = i7 % 2;
                            z = false;
                        }
                        Boolean boolValueOf = Boolean.valueOf(z);
                        int i9 = ColorUtilsCompanion + 7;
                        ColorUtils = i9 % 128;
                        int i10 = i9 % 2;
                        return boolValueOf;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final /* synthetic */ Boolean invoke(CancellationReason cancellationReason, CancellationReason cancellationReason2) {
                        int i4 = 2 % 2;
                        int i5 = ColorUtils + 35;
                        ColorUtilsCompanion = i5 % 128;
                        CancellationReason cancellationReason3 = cancellationReason;
                        CancellationReason cancellationReason4 = cancellationReason2;
                        if (i5 % 2 == 0) {
                            return IsEnabledMessageCompanion(cancellationReason3, cancellationReason4);
                        }
                        IsEnabledMessageCompanion(cancellationReason3, cancellationReason4);
                        throw null;
                    }

                    static {
                        int i4 = FlutterError + 99;
                        IsEnabledMessageCompanion = i4 % 128;
                        int i5 = i4 % 2;
                    }
                });
                int i4 = FlutterError + 55;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void IsEnabledMessageCompanion(br.com.xpinc.stock.services.cancellation.presentation.view.CancellationReasonsAdapter.CancellationReasonsViewHolder r5, int r6) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.services.cancellation.presentation.view.CancellationReasonsAdapter.WakelockPlusApi
            int r1 = r1 + 13
            int r2 = r1 % 128
            br.com.xpinc.stock.services.cancellation.presentation.view.CancellationReasonsAdapter.ToggleMessage = r2
            int r1 = r1 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r1)
            java.lang.Integer r1 = r4.ColorUtilsCompanion
            if (r1 == 0) goto L38
            int r2 = br.com.xpinc.stock.services.cancellation.presentation.view.CancellationReasonsAdapter.WakelockPlusApi
            int r2 = r2 + 55
            int r3 = r2 % 128
            br.com.xpinc.stock.services.cancellation.presentation.view.CancellationReasonsAdapter.ToggleMessage = r3
            int r2 = r2 % r0
            int r1 = r1.intValue()
            if (r6 != r1) goto L38
            int r1 = br.com.xpinc.stock.services.cancellation.presentation.view.CancellationReasonsAdapter.ToggleMessage
            int r1 = r1 + 83
            int r2 = r1 % 128
            br.com.xpinc.stock.services.cancellation.presentation.view.CancellationReasonsAdapter.WakelockPlusApi = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L33
            r5.FlutterError()
            goto L44
        L33:
            r5.FlutterError()
            r5 = 0
            throw r5
        L38:
            r5.ColorUtilsCompanion()
            int r1 = br.com.xpinc.stock.services.cancellation.presentation.view.CancellationReasonsAdapter.ToggleMessage
            int r1 = r1 + 45
            int r2 = r1 % 128
            br.com.xpinc.stock.services.cancellation.presentation.view.CancellationReasonsAdapter.WakelockPlusApi = r2
            int r1 = r1 % r0
        L44:
            java.util.List r0 = r4.ColorUtils()
            java.lang.Object r6 = r0.get(r6)
            br.com.xpinc.stock.services.cancellation.domain.model.CancellationReason r6 = (br.com.xpinc.stock.services.cancellation.domain.model.CancellationReason) r6
            r5.IsEnabledMessage(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.services.cancellation.presentation.view.CancellationReasonsAdapter.IsEnabledMessageCompanion(br.com.xpinc.stock.services.cancellation.presentation.view.CancellationReasonsAdapter$CancellationReasonsViewHolder, int):void");
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\rR\u0011\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0011"}, d2 = {"Lbr/com/xpinc/stock/services/cancellation/presentation/view/CancellationReasonsAdapter$CancellationReasonsViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xpinc/stock/services/databinding/CancellationReasonsItemBinding;", "p0", "Lbr/com/xpinc/stock/services/cancellation/presentation/view/CancellationReasonsListener;", "p1", "<init>", "(Lbr/com/xpinc/stock/services/cancellation/presentation/view/CancellationReasonsAdapter;Lbr/com/xpinc/stock/services/databinding/CancellationReasonsItemBinding;Lbr/com/xpinc/stock/services/cancellation/presentation/view/CancellationReasonsListener;)V", "Lbr/com/xpinc/stock/services/cancellation/domain/model/CancellationReason;", "", "IsEnabledMessage", "(Lbr/com/xpinc/stock/services/cancellation/domain/model/CancellationReason;)V", "FlutterError", "()V", "ColorUtilsCompanion", "Lbr/com/xpinc/stock/services/databinding/CancellationReasonsItemBinding;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/stock/services/cancellation/presentation/view/CancellationReasonsListener;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class CancellationReasonsViewHolder extends RecyclerView.ViewHolder {
        private static int ColorUtils = 1;
        private static int FlutterError;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final CancellationReasonsItemBinding IsEnabledMessageCompanion;
        private final CancellationReasonsListener IsEnabledMessage;
        final /* synthetic */ CancellationReasonsAdapter IsEnabledMessageCompanion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CancellationReasonsViewHolder(CancellationReasonsAdapter cancellationReasonsAdapter, CancellationReasonsItemBinding cancellationReasonsItemBinding, CancellationReasonsListener cancellationReasonsListener) {
            super(cancellationReasonsItemBinding.IsEnabledMessage());
            Intrinsics.checkNotNullParameter(cancellationReasonsItemBinding, "");
            Intrinsics.checkNotNullParameter(cancellationReasonsListener, "");
            this.IsEnabledMessageCompanion = cancellationReasonsAdapter;
            this.IsEnabledMessageCompanion = cancellationReasonsItemBinding;
            this.IsEnabledMessage = cancellationReasonsListener;
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x003d  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private static final void ColorUtils(br.com.xpinc.stock.services.cancellation.presentation.view.CancellationReasonsAdapter r20, br.com.xpinc.stock.services.cancellation.presentation.view.CancellationReasonsAdapter.CancellationReasonsViewHolder r21, br.com.xpinc.stock.services.cancellation.domain.model.CancellationReason r22) {
            /*
                r0 = r20
                r1 = r21
                r2 = r22
                r3 = 2
                int r4 = r3 % r3
                java.lang.String r4 = ""
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r4)
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r4)
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r4)
                int r4 = r21.getAdapterPosition()
                java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
                r0.ColorUtils(r4)
                java.lang.Integer r4 = r20.FlutterError()
                if (r4 == 0) goto L3d
                int r5 = br.com.xpinc.stock.services.cancellation.presentation.view.CancellationReasonsAdapter.CancellationReasonsViewHolder.ColorUtils
                int r5 = r5 + 77
                int r6 = r5 % 128
                br.com.xpinc.stock.services.cancellation.presentation.view.CancellationReasonsAdapter.CancellationReasonsViewHolder.FlutterError = r6
                int r5 = r5 % r3
                if (r5 != 0) goto L38
                int r4 = r4.intValue()
                r5 = -1
                if (r4 == r5) goto L4c
                goto L3d
            L38:
                r4.intValue()
                r0 = 0
                throw r0
            L3d:
                java.lang.Integer r4 = r20.FlutterError()
                if (r4 == 0) goto L4c
                java.lang.Number r4 = (java.lang.Number) r4
                int r4 = r4.intValue()
                r0.notifyItemChanged(r4)
            L4c:
                r4 = 1
                java.lang.Object[] r5 = new java.lang.Object[r4]
                r12 = 0
                r5[r12] = r0
                int r7 = br.com.topaz.g0.f.ColorUtils()
                int r11 = br.com.topaz.g0.f.ColorUtils()
                int r6 = br.com.topaz.g0.f.ColorUtils()
                int r8 = br.com.topaz.g0.f.ColorUtils()
                r18 = 744055084(0x2c59612c, float:3.0891496E-12)
                r17 = -744055083(0xffffffffd3a69ed5, float:-1.4312587E12)
                r9 = r17
                r10 = r18
                java.lang.Object r5 = br.com.xpinc.stock.services.cancellation.presentation.view.CancellationReasonsAdapter.ColorUtils(r5, r6, r7, r8, r9, r10, r11)
                java.lang.Integer r5 = (java.lang.Integer) r5
                r0.IsEnabledMessageCompanion(r5)
                java.lang.Object[] r13 = new java.lang.Object[r4]
                r13[r12] = r0
                int r15 = br.com.topaz.g0.f.ColorUtils()
                int r19 = br.com.topaz.g0.f.ColorUtils()
                int r14 = br.com.topaz.g0.f.ColorUtils()
                int r16 = br.com.topaz.g0.f.ColorUtils()
                java.lang.Object r4 = br.com.xpinc.stock.services.cancellation.presentation.view.CancellationReasonsAdapter.ColorUtils(r13, r14, r15, r16, r17, r18, r19)
                java.lang.Integer r4 = (java.lang.Integer) r4
                if (r4 == 0) goto Lac
                int r5 = br.com.xpinc.stock.services.cancellation.presentation.view.CancellationReasonsAdapter.CancellationReasonsViewHolder.FlutterError
                int r5 = r5 + 53
                int r6 = r5 % 128
                br.com.xpinc.stock.services.cancellation.presentation.view.CancellationReasonsAdapter.CancellationReasonsViewHolder.ColorUtils = r6
                int r5 = r5 % r3
                java.lang.Number r4 = (java.lang.Number) r4
                int r4 = r4.intValue()
                r0.notifyItemChanged(r4)
                int r0 = br.com.xpinc.stock.services.cancellation.presentation.view.CancellationReasonsAdapter.CancellationReasonsViewHolder.FlutterError
                int r0 = r0 + 21
                int r4 = r0 % 128
                br.com.xpinc.stock.services.cancellation.presentation.view.CancellationReasonsAdapter.CancellationReasonsViewHolder.ColorUtils = r4
                int r0 = r0 % r3
            Lac:
                br.com.xpinc.stock.services.cancellation.presentation.view.CancellationReasonsListener r0 = r1.IsEnabledMessage
                r0.ColorUtils(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.services.cancellation.presentation.view.CancellationReasonsAdapter.CancellationReasonsViewHolder.ColorUtils(br.com.xpinc.stock.services.cancellation.presentation.view.CancellationReasonsAdapter, br.com.xpinc.stock.services.cancellation.presentation.view.CancellationReasonsAdapter$CancellationReasonsViewHolder, br.com.xpinc.stock.services.cancellation.domain.model.CancellationReason):void");
        }

        public final void IsEnabledMessage(final CancellationReason p0) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            SomaRadioButton somaRadioButton = this.IsEnabledMessageCompanion.ColorUtilsCompanion;
            final CancellationReasonsAdapter cancellationReasonsAdapter = this.IsEnabledMessageCompanion;
            somaRadioButton.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.services.cancellation.presentation.view.CancellationReasonsAdapter$CancellationReasonsViewHolder$$ExternalSyntheticLambda0
                private static int ColorUtils = 1;
                private static int IsEnabledMessage;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i2 = 2 % 2;
                    int i3 = ColorUtils + 77;
                    IsEnabledMessage = i3 % 128;
                    int i4 = i3 % 2;
                    CancellationReasonsAdapter.CancellationReasonsViewHolder.ColorUtils(cancellationReasonsAdapter, this, p0, view);
                    int i5 = IsEnabledMessage + 89;
                    ColorUtils = i5 % 128;
                    if (i5 % 2 == 0) {
                        throw null;
                    }
                }
            });
            this.IsEnabledMessageCompanion.ColorUtilsCompanion.setText(p0.getText());
            int i2 = ColorUtils + 71;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final void FlutterError() {
            int i = 2 % 2;
            int i2 = ColorUtils + 33;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            this.IsEnabledMessageCompanion.ColorUtilsCompanion.setChecked(true);
            int i4 = FlutterError + 9;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
        }

        public final void ColorUtilsCompanion() {
            int i = 2 % 2;
            int i2 = ColorUtils + 101;
            FlutterError = i2 % 128;
            (i2 % 2 != 0 ? this.IsEnabledMessageCompanion : this.IsEnabledMessageCompanion).ColorUtilsCompanion.setChecked(false);
            int i3 = ColorUtils + 61;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
        }

        private static /* synthetic */ void ColorUtilsCompanion(CancellationReasonsAdapter cancellationReasonsAdapter, CancellationReasonsViewHolder cancellationReasonsViewHolder, CancellationReason cancellationReason, View view) {
            int i = 2 % 2;
            int i2 = ColorUtils + 115;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Callback.onClick_enter(view);
            try {
                ColorUtils(cancellationReasonsAdapter, cancellationReasonsViewHolder, cancellationReason);
                Callback.onClick_exit();
                int i4 = FlutterError + 69;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    throw null;
                }
            } catch (Throwable th) {
                Callback.onClick_exit();
                throw th;
            }
        }

        public static /* synthetic */ void ColorUtils(CancellationReasonsAdapter cancellationReasonsAdapter, CancellationReasonsViewHolder cancellationReasonsViewHolder, CancellationReason cancellationReason, View view) {
            int i = 2 % 2;
            int i2 = ColorUtils + 93;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            ColorUtilsCompanion(cancellationReasonsAdapter, cancellationReasonsViewHolder, cancellationReason, view);
            int i4 = ColorUtils + 97;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 83 / 0;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 43;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils().size();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int size = ColorUtils().size();
        int i3 = ToggleMessage + 85;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        return size;
    }

    static {
        int i = Messages_gKt + 73;
        WakelockPlusApiCompanion = i % 128;
        int i2 = i % 2;
    }

    private List<CancellationReason> ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 51;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        List<CancellationReason> list = (List) this.IsEnabledMessage.getValue(this, IsEnabledMessage[0]);
        int i4 = ToggleMessage + 3;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return list;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.commons.util.DiffUtilDelegate
    public final void ColorUtilsCompanion(List<? extends CancellationReason> list) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 95;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        this.IsEnabledMessage.setValue(this, IsEnabledMessage[0], list);
        int i4 = WakelockPlusApi + 99;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 43 / 0;
        }
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        CancellationReasonsAdapter cancellationReasonsAdapter = (CancellationReasonsAdapter) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessage;
        int i3 = i2 + 83;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        Integer num = cancellationReasonsAdapter.ColorUtilsCompanion;
        int i5 = i2 + 85;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
        return num;
    }

    public final void ColorUtils(Integer num) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 99;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        int i4 = i2 % 2;
        this.ColorUtilsCompanion = num;
        if (i4 == 0) {
            throw null;
        }
        int i5 = i3 + 47;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    public final void IsEnabledMessageCompanion(Integer num) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 27;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        this.FlutterError = num;
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private CancellationReasonsViewHolder IsEnabledMessage(ViewGroup viewGroup) {
        return (CancellationReasonsViewHolder) ColorUtils(new Object[]{this, viewGroup}, f.ColorUtils(), f.ColorUtils(), f.ColorUtils(), -120200564, 120200564, f.ColorUtils());
    }

    public final Integer IsEnabledMessageCompanion() {
        return (Integer) ColorUtils(new Object[]{this}, f.ColorUtils(), f.ColorUtils(), f.ColorUtils(), -744055083, 744055084, f.ColorUtils());
    }

    public final Integer FlutterError() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 1;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            return this.FlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
