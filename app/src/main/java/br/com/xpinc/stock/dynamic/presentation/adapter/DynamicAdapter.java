package br.com.xpinc.stock.dynamic.presentation.adapter;

import android.util.SparseArray;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.databinding.BindingAdapter;
import androidx.recyclerview.widget.AsyncListDiffer;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.MutableLiveData;
import br.com.xpinc.stock.dynamic.data.model.SimpleVO;
import br.com.xpinc.stock.dynamic.domain.DynamicComponent;
import br.com.xpinc.stock.dynamic.presentation.adapter.Dynamic;
import br.com.xpinc.stock.dynamic.presentation.adapter.renderers.EmptyViewHolder;
import br.com.xpinc.stock.dynamic.presentation.adapter.renderers.ViewRenderer;
import io.flutter.plugins.webviewflutter.ResultCompat;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 -2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001-B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\f\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0014\u001a\u00020\u00102\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020\u00132\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J%\u0010\u0016\u001a\u00020\u00102\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010\u000b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u0016\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010\u0016\u001a\u00020\u00102\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0016¢\u0006\u0004\b\u0016\u0010\u001fR\u001c\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010!R\u0016\u0010\u0016\u001a\u00020\u001a8\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b#\u0010$R\"\u0010'\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00130%8\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\"\u0010&R$\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u00190(j\b\u0012\u0004\u0012\u00020\u0019`)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010*R\u001e\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010,"}, d2 = {"Lbr/com/xpinc/stock/dynamic/presentation/adapter/DynamicAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xpinc/stock/dynamic/presentation/adapter/Dynamic;", "<init>", "()V", "", "p0", "getItemViewType", "(I)I", "Landroid/view/ViewGroup;", "p1", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "getItemCount", "()I", "", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "Lbr/com/xpinc/stock/dynamic/presentation/adapter/renderers/ViewRenderer;", "FlutterError", "(Lbr/com/xpinc/stock/dynamic/presentation/adapter/renderers/ViewRenderer;)V", "ColorUtils", "(I)Lbr/com/xpinc/stock/dynamic/presentation/adapter/renderers/ViewRenderer;", "", "Lbr/com/xpinc/stock/dynamic/data/model/SimpleVO;", "", "(Ljava/util/List;Z)V", "", "getItemId", "(I)J", "(Ljava/util/List;)V", "Landroidx/recyclerview/widget/AsyncListDiffer;", "Landroidx/recyclerview/widget/AsyncListDiffer;", "ColorUtilsCompanion", "IsEnabledMessage", "Z", "Landroid/util/SparseArray;", "Landroid/util/SparseArray;", "IsEnabledMessageCompanion", "Ljava/util/ArrayList;", "Lkotlin/collections/ColorUtilsCompanion;", "Ljava/util/ArrayList;", "Landroidx/lifecycle/MutableLiveData;", "Landroidx/lifecycle/MutableLiveData;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DynamicAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> implements Dynamic {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int Messages_gKt = 1;
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion;
    private static int WakelockPlusApi;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public boolean ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private MutableLiveData<Integer> IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final AsyncListDiffer<SimpleVO> ColorUtilsCompanion = new AsyncListDiffer<>(this, SimpleVOItemCallback.INSTANCE);

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public SparseArray<ViewRenderer<RecyclerView.ViewHolder>> IsEnabledMessageCompanion = new SparseArray<>();

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final ArrayList<SimpleVO> FlutterError = new ArrayList<>();

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = ~i5;
        int i8 = ~i2;
        int i9 = ~(i7 | i8);
        int i10 = ~(i | i2);
        int i11 = i9 | i10;
        int i12 = i9 | (~(i5 | i2)) | i10;
        int i13 = (~(i2 | i5 | i)) | (~(i8 | (~i)));
        int i14 = i5 + i + i4 + ((-2005657349) * i6) + (1476006321 * i3);
        int i15 = i14 * i14;
        int i16 = ((583353605 * i5) - 1319501824) + (407026429 * i) + ((-176327176) * i11) + (i12 * (-2059320060)) + ((-2059320060) * i13) + ((-1652293632) * i4) + ((-798228480) * i6) + ((-1404829696) * i3) + ((-1043726336) * i15);
        int i17 = (i5 * 961754349) + 784684277 + (i * 961754277) + (i11 * (-72)) + (i12 * 36) + (i13 * 36) + (i4 * 961754313) + (i6 * (-1264871149)) + (i3 * 72538105) + (i15 * 798621696);
        return i16 + ((i17 * i17) * (-1437204480)) != 1 ? IsEnabledMessage(objArr) : FlutterError(objArr);
    }

    @Inject
    public DynamicAdapter() {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 31;
        Messages_gKt = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            List<SimpleVO> list = this.ColorUtilsCompanion.Messages_gKt;
            Intrinsics.checkNotNullExpressionValue(list, "");
            throw null;
        }
        List<SimpleVO> list2 = this.ColorUtilsCompanion.Messages_gKt;
        Intrinsics.checkNotNullExpressionValue(list2, "");
        SimpleVO simpleVO = (SimpleVO) CollectionsKt.getOrNull(list2, p0);
        if (simpleVO != null) {
            DynamicComponent.Companion companion = DynamicComponent.INSTANCE;
            DynamicComponent dynamicComponentColorUtilsCompanion = DynamicComponent.Companion.ColorUtilsCompanion(simpleVO.getKey());
            if (dynamicComponentColorUtilsCompanion != null) {
                int iIsEnabledMessage = dynamicComponentColorUtilsCompanion.IsEnabledMessage();
                int i3 = Messages_gKt + 109;
                WakelockPlusApi = i3 % 128;
                if (i3 % 2 == 0) {
                    return iIsEnabledMessage;
                }
                obj.hashCode();
                throw null;
            }
        }
        return super.getItemViewType(p0);
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        EmptyViewHolder emptyViewHolder;
        DynamicAdapter dynamicAdapter = (DynamicAdapter) objArr[0];
        ViewGroup viewGroup = (ViewGroup) objArr[1];
        int iIntValue = ((Number) objArr[2]).intValue();
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 93;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        ViewRenderer<RecyclerView.ViewHolder> viewRenderer = dynamicAdapter.IsEnabledMessageCompanion.get(iIntValue);
        if (viewRenderer == null || (emptyViewHolder = viewRenderer.FlutterError(viewGroup)) == null) {
            emptyViewHolder = new EmptyViewHolder(new FrameLayout(viewGroup.getContext()));
        }
        int i4 = WakelockPlusApi + 31;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return emptyViewHolder;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 47;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        int size = this.ColorUtilsCompanion.Messages_gKt.size();
        int i4 = Messages_gKt + 15;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return size;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder p0, int p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        MutableLiveData<Integer> mutableLiveData = this.IsEnabledMessage;
        if (mutableLiveData != null) {
            mutableLiveData.setValue(Integer.valueOf(p1));
            int i2 = Messages_gKt + 17;
            WakelockPlusApi = i2 % 128;
            int i3 = i2 % 2;
        }
        List<SimpleVO> list = this.ColorUtilsCompanion.Messages_gKt;
        Intrinsics.checkNotNullExpressionValue(list, "");
        SimpleVO simpleVO = (SimpleVO) CollectionsKt.getOrNull(list, p1);
        if (simpleVO != null) {
            int i4 = WakelockPlusApi + 87;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
            DynamicComponent.Companion companion = DynamicComponent.INSTANCE;
            DynamicComponent dynamicComponentColorUtilsCompanion = DynamicComponent.Companion.ColorUtilsCompanion(simpleVO.getKey());
            if (dynamicComponentColorUtilsCompanion != null) {
                ViewRenderer<RecyclerView.ViewHolder> viewRenderer = this.IsEnabledMessageCompanion.get(dynamicComponentColorUtilsCompanion.IsEnabledMessage());
                if (viewRenderer != null) {
                    viewRenderer.IsEnabledMessageCompanion(simpleVO, p0, p1);
                    int i6 = Messages_gKt + 89;
                    WakelockPlusApi = i6 % 128;
                    int i7 = i6 % 2;
                }
            }
        }
    }

    @Override // br.com.xpinc.stock.dynamic.presentation.adapter.Dynamic
    public final void FlutterError(ViewRenderer<?> p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (this.IsEnabledMessageCompanion.get(p0.IsEnabledMessageCompanion()) == null) {
            int i2 = Messages_gKt + 33;
            WakelockPlusApi = i2 % 128;
            int i3 = i2 % 2;
            this.IsEnabledMessageCompanion.put(p0.IsEnabledMessageCompanion(), p0);
        }
        int i4 = Messages_gKt + 65;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 32 / 0;
        }
    }

    public final ViewRenderer<RecyclerView.ViewHolder> ColorUtils(int p0) {
        ViewRenderer<RecyclerView.ViewHolder> viewRenderer;
        int i = 2 % 2;
        int i2 = Messages_gKt + 45;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            ViewRenderer<RecyclerView.ViewHolder> viewRenderer2 = this.IsEnabledMessageCompanion.get(p0);
            Intrinsics.checkNotNullExpressionValue(viewRenderer2, "");
            viewRenderer = viewRenderer2;
            int i3 = 78 / 0;
        } else {
            ViewRenderer<RecyclerView.ViewHolder> viewRenderer3 = this.IsEnabledMessageCompanion.get(p0);
            Intrinsics.checkNotNullExpressionValue(viewRenderer3, "");
            viewRenderer = viewRenderer3;
        }
        int i4 = WakelockPlusApi + 57;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return viewRenderer;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.dynamic.presentation.adapter.Dynamic
    public final void ColorUtils(List<? extends SimpleVO> p0, boolean p1) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 95;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.ColorUtils = true;
            this.ColorUtilsCompanion.IsEnabledMessage(CollectionsKt.emptyList());
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            this.ColorUtils = false;
            this.ColorUtilsCompanion.IsEnabledMessage(CollectionsKt.emptyList());
        }
        this.ColorUtilsCompanion.IsEnabledMessage(p0);
        int i3 = Messages_gKt + 39;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
    }

    @Override // br.com.xpinc.stock.dynamic.presentation.adapter.Dynamic
    public final void ColorUtils(List<? extends SimpleVO> p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 1;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtilsCompanion.IsEnabledMessage(p0);
        int i4 = WakelockPlusApi + 117;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\r\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\fH\u0001¢\u0006\u0004\b\r\u0010\u000e"}, d2 = {"Lbr/com/xpinc/stock/dynamic/presentation/adapter/DynamicAdapter$Companion;", "", "<init>", "()V", "Landroidx/recyclerview/widget/RecyclerView;", "p0", "", "Lbr/com/xpinc/stock/dynamic/data/model/SimpleVO;", "p1", "", "IsEnabledMessageCompanion", "(Landroidx/recyclerview/widget/RecyclerView;Ljava/util/List;)V", "Lbr/com/xpinc/stock/dynamic/presentation/adapter/Dynamic;", "FlutterError", "(Landroidx/recyclerview/widget/RecyclerView;Lbr/com/xpinc/stock/dynamic/presentation/adapter/Dynamic;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        @BindingAdapter({"vos"})
        @JvmStatic
        public static void IsEnabledMessageCompanion(RecyclerView p0, List<? extends SimpleVO> p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            if (p1 != null) {
                int i2 = IsEnabledMessageCompanion + 77;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                if (p0.getAdapter() instanceof Dynamic) {
                    int i4 = IsEnabledMessage + 31;
                    IsEnabledMessageCompanion = i4 % 128;
                    int i5 = i4 % 2;
                    Object adapter = p0.getAdapter();
                    Intrinsics.checkNotNull(adapter, "");
                    Dynamic.DefaultImpls.IsEnabledMessageCompanion((Dynamic) adapter, p1);
                    if (i5 == 0) {
                        int i6 = 61 / 0;
                    }
                }
            }
            int i7 = IsEnabledMessage + 113;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
        }

        @BindingAdapter({"dynamicAdapter"})
        @JvmStatic
        public static void FlutterError(RecyclerView p0, Dynamic p1) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 109;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                Intrinsics.checkNotNullParameter(p1, "");
                p0.setAdapter((DynamicAdapter) p1);
                throw null;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            p0.setAdapter((DynamicAdapter) p1);
            int i3 = IsEnabledMessage + 89;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        RecyclerView recyclerView = (RecyclerView) objArr[0];
        Dynamic dynamic = (Dynamic) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 37;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Companion.FlutterError(recyclerView, dynamic);
        int i4 = Messages_gKt + 81;
        WakelockPlusApi = i4 % 128;
        Object obj = null;
        if (i4 % 2 == 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup p0, int p1) {
        return (RecyclerView.ViewHolder) ColorUtilsCompanion(-756090272, ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), new Object[]{this, p0, Integer.valueOf(p1)}, ResultCompat.Companion.IsEnabledMessage(), 756090273, ResultCompat.Companion.IsEnabledMessage());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final long getItemId(int p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 17;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        long j = p0;
        if (i2 % 2 == 0) {
            int i4 = 78 / 0;
        }
        int i5 = i3 + 113;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
        return j;
    }

    @BindingAdapter({"vos"})
    @JvmStatic
    public static final void ColorUtils(RecyclerView recyclerView, List<? extends SimpleVO> list) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 21;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Companion.IsEnabledMessageCompanion(recyclerView, list);
        if (i3 == 0) {
            int i4 = 46 / 0;
        }
    }

    @BindingAdapter({"dynamicAdapter"})
    @JvmStatic
    public static final void IsEnabledMessage(RecyclerView recyclerView, Dynamic dynamic) {
        ColorUtilsCompanion(112531702, ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), new Object[]{recyclerView, dynamic}, ResultCompat.Companion.IsEnabledMessage(), -112531702, ResultCompat.Companion.IsEnabledMessage());
    }

    static {
        int i = ToggleMessage + 15;
        ToggleMessageCompanion = i % 128;
        int i2 = i % 2;
    }
}
