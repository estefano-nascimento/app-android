package br.com.xpinc.commons.xpuzzle.dynamic.adapter;

import android.util.SparseArray;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.AsyncListDiffer;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.MutableLiveData;
import br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleVO;
import br.com.xpinc.commons.xpuzzle.dynamic.renderer.ViewRenderer;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import br.com.xpinc.mobile.commons.dynamic.presentation.adapter.renderes.EmptyViewHolder;
import com.qualtrics.digital.u;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 82\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u00018B\u0011\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0018\u001a\u00020\u000f2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J%\u0010\u001d\u001a\u00020\u000f2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\n\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00172\u0006\u0010\u0005\u001a\u00020\u001fH\u0002¢\u0006\u0004\b \u0010!R\u0014\u0010\u001d\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u001c\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010%R\u0016\u0010&\u001a\u00020\u001c8\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b&\u0010'R\"\u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00170(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R$\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u001b0+j\b\u0012\u0004\u0012\u00020\u001b`,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010-R\u001e\u0010)\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010.8\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b \u0010/RF\u00107\u001a&\u0012\t\u0012\u00070\u001f¢\u0006\u0002\b1\u0012\t\u0012\u00070\u001f¢\u0006\u0002\b1\u0012\u0004\u0012\u00020\u000f\u0018\u000100j\u0004\u0018\u0001`28\u0017@\u0017X\u0096\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b&\u00105\"\u0004\b\u001d\u00106"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/dynamic/adapter/DynamicAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xpinc/commons/xpuzzle/dynamic/adapter/Dynamic;", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "p0", "<init>", "(Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;)V", "Landroid/view/ViewGroup;", "", "p1", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "getItemCount", "()I", "", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "getItemViewType", "(I)I", "", "getItemId", "(I)J", "Lbr/com/xpinc/commons/xpuzzle/dynamic/renderer/ViewRenderer;", "IsEnabledMessage", "(Lbr/com/xpinc/commons/xpuzzle/dynamic/renderer/ViewRenderer;)V", "", "Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleVO;", "", "FlutterError", "(Ljava/util/List;)V", "", "IsEnabledMessageCompanion", "(Ljava/lang/String;)Lbr/com/xpinc/commons/xpuzzle/dynamic/renderer/ViewRenderer;", "ColorUtilsCompanion", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "Landroidx/recyclerview/widget/AsyncListDiffer;", "Landroidx/recyclerview/widget/AsyncListDiffer;", "ColorUtils", "Z", "Landroid/util/SparseArray;", "WakelockPlusApi", "Landroid/util/SparseArray;", "Ljava/util/ArrayList;", "Lkotlin/collections/ColorUtilsCompanion;", "Ljava/util/ArrayList;", "Landroidx/lifecycle/MutableLiveData;", "Landroidx/lifecycle/MutableLiveData;", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "Lbr/com/xpinc/commons/xpuzzle/extracontent/data/RequestContent;", "Messages_gKt", "Lkotlin/jvm/functions/Function2;", "()Lkotlin/jvm/functions/Function2;", "(Lkotlin/jvm/functions/Function2;)V", "ToggleMessageCompanion", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DynamicAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> implements Dynamic {
    private static int ArtificialStackFrames = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;
    public boolean ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final IAnalytics FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final AsyncListDiffer<XPuzzleVO> IsEnabledMessageCompanion;
    private final ArrayList<XPuzzleVO> IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public MutableLiveData<Integer> WakelockPlusApi;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private Function2<? super String, ? super String, Unit> ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private SparseArray<ViewRenderer<RecyclerView.ViewHolder>> ColorUtilsCompanion;

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i4;
        int i8 = ~i5;
        int i9 = (~((~i6) | i8)) | i7;
        int i10 = i4 | i8;
        int i11 = (~(i6 | i7 | i8)) | (~(i5 | i4));
        int i12 = i5 + i4 + i2 + (2049387148 * i) + ((-609071723) * i3);
        int i13 = i12 * i12;
        int i14 = ((1483459036 * i5) - 1284505600) + (2005429323 * i4) + (i9 * 1605645861) + (1083675574 * i10) + (1605645861 * i11) + ((-1205862400) * i2) + ((-243269632) * i) + ((-895483904) * i3) + ((-1334837248) * i13);
        int i15 = ((i5 * 335895516) - 1139737737) + (i4 * 335898315) + (i9 * 933) + (i10 * (-1866)) + (i11 * 933) + (i2 * 335896449) + (i * (-616405876)) + (i3 * 126640917) + (i13 * 2020605952);
        return i14 + ((i15 * i15) * (-544210944)) != 1 ? ColorUtils(objArr) : FlutterError(objArr);
    }

    @Inject
    public DynamicAdapter(IAnalytics iAnalytics) {
        Intrinsics.checkNotNullParameter(iAnalytics, "");
        this.FlutterError = iAnalytics;
        this.IsEnabledMessageCompanion = new AsyncListDiffer<>(this, XPuzzleVOItemCallback.INSTANCE);
        this.ColorUtilsCompanion = new SparseArray<>();
        this.IsEnabledMessage = new ArrayList<>();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup p0, int p1) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 3;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        ViewRenderer<RecyclerView.ViewHolder> viewRenderer = this.ColorUtilsCompanion.get(p1);
        if (viewRenderer != null) {
            int i4 = ArtificialStackFrames + 115;
            ToggleMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                RecyclerView.ViewHolder viewHolderColorUtilsCompanion = viewRenderer.ColorUtilsCompanion(p0, this.FlutterError, ColorUtils());
                int i5 = 64 / 0;
                if (viewHolderColorUtilsCompanion != null) {
                    return viewHolderColorUtilsCompanion;
                }
            } else {
                RecyclerView.ViewHolder viewHolderColorUtilsCompanion2 = viewRenderer.ColorUtilsCompanion(p0, this.FlutterError, ColorUtils());
                if (viewHolderColorUtilsCompanion2 != null) {
                    return viewHolderColorUtilsCompanion2;
                }
            }
        }
        return new EmptyViewHolder(new FrameLayout(p0.getContext()));
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        DynamicAdapter dynamicAdapter = (DynamicAdapter) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 77;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        int size = dynamicAdapter.IsEnabledMessageCompanion.Messages_gKt.size();
        int i4 = ArtificialStackFrames + 9;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return Integer.valueOf(size);
        }
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder p0, int p1) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 15;
        ArtificialStackFrames = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        MutableLiveData<Integer> mutableLiveData = this.WakelockPlusApi;
        if (mutableLiveData != null) {
            mutableLiveData.setValue(Integer.valueOf(p1));
            int i3 = ArtificialStackFrames + 31;
            ToggleMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
        }
        List<XPuzzleVO> list = this.IsEnabledMessageCompanion.Messages_gKt;
        Intrinsics.checkNotNullExpressionValue(list, "");
        XPuzzleVO xPuzzleVO = (XPuzzleVO) CollectionsKt.getOrNull(list, p1);
        if (xPuzzleVO != null) {
            int i5 = ArtificialStackFrames + 37;
            ToggleMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                IsEnabledMessageCompanion(xPuzzleVO.getId());
                obj.hashCode();
                throw null;
            }
            ViewRenderer<RecyclerView.ViewHolder> viewRendererIsEnabledMessageCompanion = IsEnabledMessageCompanion(xPuzzleVO.getId());
            if (viewRendererIsEnabledMessageCompanion != null) {
                viewRendererIsEnabledMessageCompanion.ColorUtilsCompanion(xPuzzleVO, p0);
                int i6 = ToggleMessageCompanion + 105;
                ArtificialStackFrames = i6 % 128;
                int i7 = i6 % 2;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int p0) {
        XPuzzleVO xPuzzleVO;
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 41;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            List<XPuzzleVO> list = this.IsEnabledMessageCompanion.Messages_gKt;
            Intrinsics.checkNotNullExpressionValue(list, "");
            xPuzzleVO = (XPuzzleVO) CollectionsKt.getOrNull(list, p0);
            int i3 = 85 / 0;
            if (xPuzzleVO == null) {
                return -1;
            }
        } else {
            List<XPuzzleVO> list2 = this.IsEnabledMessageCompanion.Messages_gKt;
            Intrinsics.checkNotNullExpressionValue(list2, "");
            xPuzzleVO = (XPuzzleVO) CollectionsKt.getOrNull(list2, p0);
            if (xPuzzleVO == null) {
                return -1;
            }
        }
        ViewRenderer<RecyclerView.ViewHolder> viewRendererIsEnabledMessageCompanion = IsEnabledMessageCompanion(xPuzzleVO.getId());
        if (viewRendererIsEnabledMessageCompanion == null) {
            return -1;
        }
        int i4 = ArtificialStackFrames + 117;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return viewRendererIsEnabledMessageCompanion.ColorUtils();
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        DynamicAdapter dynamicAdapter = (DynamicAdapter) objArr[0];
        ViewRenderer<RecyclerView.ViewHolder> viewRenderer = (ViewRenderer) objArr[1];
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 99;
        ToggleMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(viewRenderer, "");
            dynamicAdapter.ColorUtilsCompanion.get(viewRenderer.ColorUtils());
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(viewRenderer, "");
        if (dynamicAdapter.ColorUtilsCompanion.get(viewRenderer.ColorUtils()) != null) {
            dynamicAdapter.ColorUtilsCompanion.remove(viewRenderer.ColorUtils());
            dynamicAdapter.ColorUtilsCompanion.put(viewRenderer.ColorUtils(), viewRenderer);
            return null;
        }
        dynamicAdapter.ColorUtilsCompanion.put(viewRenderer.ColorUtils(), viewRenderer);
        int i3 = ToggleMessageCompanion + 39;
        ArtificialStackFrames = i3 % 128;
        if (i3 % 2 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.commons.xpuzzle.dynamic.adapter.Dynamic
    public final void FlutterError(List<XPuzzleVO> list) {
        AsyncListDiffer<XPuzzleVO> asyncListDiffer;
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 95;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(list, "");
            this.ColorUtils = false;
            asyncListDiffer = this.IsEnabledMessageCompanion;
        } else {
            Intrinsics.checkNotNullParameter(list, "");
            this.ColorUtils = false;
            asyncListDiffer = this.IsEnabledMessageCompanion;
        }
        asyncListDiffer.IsEnabledMessage(list);
    }

    private final ViewRenderer<RecyclerView.ViewHolder> IsEnabledMessageCompanion(String p0) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 29;
        ToggleMessageCompanion = i2 % 128;
        int size = (i2 % 2 != 0 ? this.ColorUtilsCompanion : this.ColorUtilsCompanion).size();
        int i3 = 0;
        while (i3 < size) {
            ViewRenderer<RecyclerView.ViewHolder> viewRenderer = this.ColorUtilsCompanion.get(this.ColorUtilsCompanion.keyAt(i3));
            Intrinsics.checkNotNullExpressionValue(viewRenderer, "");
            ViewRenderer<RecyclerView.ViewHolder> viewRenderer2 = viewRenderer;
            if (Intrinsics.areEqual(viewRenderer2.ColorUtilsCompanion(), p0)) {
                int i4 = ArtificialStackFrames + 31;
                ToggleMessageCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 12 / 0;
                }
                return viewRenderer2;
            }
            i3++;
            int i6 = ArtificialStackFrames + 51;
            ToggleMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
        }
        return null;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/dynamic/adapter/DynamicAdapter$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.commons.xpuzzle.dynamic.adapter.Dynamic
    public final void FlutterError(Function2<? super String, ? super String, Unit> function2) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 95;
        int i3 = i2 % 128;
        ToggleMessageCompanion = i3;
        int i4 = i2 % 2;
        this.ToggleMessageCompanion = function2;
        if (i4 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i5 = i3 + 57;
        ArtificialStackFrames = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void IsEnabledMessage(ViewRenderer<RecyclerView.ViewHolder> p0) {
        int iColorUtilsCompanion = u.b.ColorUtilsCompanion();
        ColorUtilsCompanion(u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), -253276876, 253276877, iColorUtilsCompanion, new Object[]{this, p0});
    }

    private Function2<String, String, Unit> ColorUtils() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 97;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Function2 function2 = this.ToggleMessageCompanion;
        if (i3 != 0) {
            int i4 = 4 / 0;
        }
        return function2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final long getItemId(int p0) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 25;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return p0;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        Object[] objArr = {this};
        return ((Integer) ColorUtilsCompanion(u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), -727639010, 727639010, u.b.ColorUtilsCompanion(), objArr)).intValue();
    }

    static {
        int i = ToggleMessage + 75;
        WakelockPlusApiCompanion = i % 128;
        int i2 = i % 2;
    }
}
