package br.com.xpinc.mobile.commons.dynamic.presentation.adapter;

import android.util.SparseArray;
import androidx.recyclerview.widget.AsyncListDiffer;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.MutableLiveData;
import br.com.xpinc.mobile.commons.dynamic.data.model.SimpleVO;
import br.com.xpinc.mobile.commons.dynamic.presentation.adapter.renderes.ViewRenderer;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 *2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001*B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00172\u0006\u0010\u0007\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010 \u001a\u00020\u001f8\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b \u0010!R\"\u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00170\"8\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0018\u0010#R$\u0010\u001c\u001a\u0012\u0012\u0004\u0012\u00020\u001b0%j\b\u0012\u0004\u0012\u00020\u001b`&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010'R\u001e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010(8\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b$\u0010)"}, d2 = {"Lbr/com/xpinc/mobile/commons/dynamic/presentation/adapter/DynamicAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xpinc/mobile/commons/dynamic/presentation/adapter/Dynamic;", "<init>", "()V", "Landroid/view/ViewGroup;", "p0", "", "p1", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "getItemCount", "()I", "", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "getItemViewType", "(I)I", "", "getItemId", "(I)J", "", "Lbr/com/xpinc/mobile/commons/dynamic/presentation/adapter/renderes/ViewRenderer;", "FlutterError", "(Ljava/lang/String;)Lbr/com/xpinc/mobile/commons/dynamic/presentation/adapter/renderes/ViewRenderer;", "Landroidx/recyclerview/widget/AsyncListDiffer;", "Lbr/com/xpinc/mobile/commons/dynamic/data/model/SimpleVO;", "IsEnabledMessage", "Landroidx/recyclerview/widget/AsyncListDiffer;", "ColorUtilsCompanion", "", "ColorUtils", "Z", "Landroid/util/SparseArray;", "Landroid/util/SparseArray;", "IsEnabledMessageCompanion", "Ljava/util/ArrayList;", "Lkotlin/collections/ColorUtilsCompanion;", "Ljava/util/ArrayList;", "Landroidx/lifecycle/MutableLiveData;", "Landroidx/lifecycle/MutableLiveData;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DynamicAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> implements Dynamic {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int Messages_gKt = 1;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCompanion;
    public boolean ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public MutableLiveData<Integer> FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final AsyncListDiffer<SimpleVO> ColorUtilsCompanion = new AsyncListDiffer<>(this, SimpleVOItemCallback.INSTANCE);

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public SparseArray<ViewRenderer<RecyclerView.ViewHolder>> IsEnabledMessageCompanion = new SparseArray<>();

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final ArrayList<SimpleVO> IsEnabledMessage = new ArrayList<>();

    @Inject
    public DynamicAdapter() {
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x002a  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final androidx.recyclerview.widget.RecyclerView.ViewHolder onCreateViewHolder(android.view.ViewGroup r4, int r5) {
        /*
            r3 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.commons.dynamic.presentation.adapter.DynamicAdapter.Messages_gKt
            int r1 = r1 + 95
            int r2 = r1 % 128
            br.com.xpinc.mobile.commons.dynamic.presentation.adapter.DynamicAdapter.WakelockPlusApiCompanion = r2
            int r1 = r1 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r1)
            android.util.SparseArray<br.com.xpinc.mobile.commons.dynamic.presentation.adapter.renderes.ViewRenderer<androidx.recyclerview.widget.RecyclerView$ViewHolder>> r1 = r3.IsEnabledMessageCompanion
            java.lang.Object r5 = r1.get(r5)
            br.com.xpinc.mobile.commons.dynamic.presentation.adapter.renderes.ViewRenderer r5 = (br.com.xpinc.mobile.commons.dynamic.presentation.adapter.renderes.ViewRenderer) r5
            if (r5 == 0) goto L2a
            int r1 = br.com.xpinc.mobile.commons.dynamic.presentation.adapter.DynamicAdapter.Messages_gKt
            int r1 = r1 + 65
            int r2 = r1 % 128
            br.com.xpinc.mobile.commons.dynamic.presentation.adapter.DynamicAdapter.WakelockPlusApiCompanion = r2
            int r1 = r1 % r0
            androidx.recyclerview.widget.RecyclerView$ViewHolder r5 = r5.FlutterError()
            if (r5 != 0) goto L49
        L2a:
            br.com.xpinc.mobile.commons.dynamic.presentation.adapter.renderes.EmptyViewHolder r5 = new br.com.xpinc.mobile.commons.dynamic.presentation.adapter.renderes.EmptyViewHolder
            android.widget.FrameLayout r1 = new android.widget.FrameLayout
            android.content.Context r4 = r4.getContext()
            r1.<init>(r4)
            android.view.View r1 = (android.view.View) r1
            r5.<init>(r1)
            androidx.recyclerview.widget.RecyclerView$ViewHolder r5 = (androidx.recyclerview.widget.RecyclerView.ViewHolder) r5
            int r4 = br.com.xpinc.mobile.commons.dynamic.presentation.adapter.DynamicAdapter.Messages_gKt
            int r4 = r4 + 29
            int r1 = r4 % 128
            br.com.xpinc.mobile.commons.dynamic.presentation.adapter.DynamicAdapter.WakelockPlusApiCompanion = r1
            int r4 = r4 % r0
            if (r4 == 0) goto L49
            r4 = 4
            int r4 = r4 % r0
        L49:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.dynamic.presentation.adapter.DynamicAdapter.onCreateViewHolder(android.view.ViewGroup, int):androidx.recyclerview.widget.RecyclerView$ViewHolder");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 101;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        int size = this.ColorUtilsCompanion.Messages_gKt.size();
        int i4 = WakelockPlusApiCompanion + 7;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return size;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder p0, int p1) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 39;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        MutableLiveData<Integer> mutableLiveData = this.FlutterError;
        if (mutableLiveData != null) {
            mutableLiveData.setValue(Integer.valueOf(p1));
        }
        List<SimpleVO> list = this.ColorUtilsCompanion.Messages_gKt;
        Intrinsics.checkNotNullExpressionValue(list, "");
        SimpleVO simpleVO = (SimpleVO) CollectionsKt.getOrNull(list, p1);
        if (simpleVO != null) {
            int i4 = Messages_gKt + 49;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
            FlutterError(simpleVO.getKey());
        }
        int i6 = Messages_gKt + 113;
        WakelockPlusApiCompanion = i6 % 128;
        int i7 = i6 % 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 11;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        List<SimpleVO> list = this.ColorUtilsCompanion.Messages_gKt;
        Intrinsics.checkNotNullExpressionValue(list, "");
        SimpleVO simpleVO = (SimpleVO) CollectionsKt.getOrNull(list, p0);
        if (simpleVO == null) {
            return -1;
        }
        int i4 = Messages_gKt + 11;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        ViewRenderer<RecyclerView.ViewHolder> viewRendererFlutterError = FlutterError(simpleVO.getKey());
        if (viewRendererFlutterError != null) {
            return viewRendererFlutterError.IsEnabledMessage();
        }
        return -1;
    }

    private final ViewRenderer<RecyclerView.ViewHolder> FlutterError(String p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 7;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        int size = this.IsEnabledMessageCompanion.size();
        for (int i4 = 0; i4 < size; i4++) {
            ViewRenderer<RecyclerView.ViewHolder> viewRenderer = this.IsEnabledMessageCompanion.get(this.IsEnabledMessageCompanion.keyAt(i4));
            Intrinsics.checkNotNullExpressionValue(viewRenderer, "");
            ViewRenderer<RecyclerView.ViewHolder> viewRenderer2 = viewRenderer;
            if (Intrinsics.areEqual(viewRenderer2.ColorUtilsCompanion(), p0)) {
                int i5 = WakelockPlusApiCompanion + 101;
                int i6 = i5 % 128;
                Messages_gKt = i6;
                int i7 = i5 % 2;
                int i8 = i6 + 5;
                WakelockPlusApiCompanion = i8 % 128;
                if (i8 % 2 != 0) {
                    int i9 = 43 / 0;
                }
                return viewRenderer2;
            }
        }
        return null;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/commons/dynamic/presentation/adapter/DynamicAdapter$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final long getItemId(int p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 15;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return p0;
        }
        throw null;
    }

    static {
        int i = WakelockPlusApi + 55;
        ToggleMessageCompanion = i % 128;
        if (i % 2 != 0) {
            int i2 = 11 / 0;
        }
    }
}
