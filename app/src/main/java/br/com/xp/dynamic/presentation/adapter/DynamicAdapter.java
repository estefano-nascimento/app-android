package br.com.xp.dynamic.presentation.adapter;

import android.util.SparseArray;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.databinding.BindingAdapter;
import androidx.recyclerview.widget.AsyncListDiffer;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.MutableLiveData;
import br.com.xp.dynamic.data.model.SimpleVO;
import br.com.xp.dynamic.domain.DynamicComponent;
import br.com.xp.dynamic.presentation.adapter.Dynamic;
import br.com.xp.dynamic.presentation.adapter.renderers.EmptyViewHolder;
import br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer;
import com.google.android.gms.actions.SearchIntents;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 T2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001TB\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0017\u001a\u00020\u00122\n\u0010\u0016\u001a\u0006\u0012\u0002\b\u00030\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00020\u00152\u0006\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ%\u0010 \u001a\u00020\u00122\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!J%\u0010#\u001a\u00020\u00122\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\"\u001a\u00020\u001eH\u0016¢\u0006\u0004\b#\u0010!J\u001f\u0010&\u001a\u00020\u00122\u0006\u0010$\u001a\u00020\u001c2\u0006\u0010%\u001a\u00020\u0006H\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0012H\u0016¢\u0006\u0004\b(\u0010\u0005J\u000f\u0010)\u001a\u00020\u0012H\u0016¢\u0006\u0004\b)\u0010\u0005J'\u0010,\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u00062\u000e\u0010+\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010*H\u0016¢\u0006\u0004\b,\u0010-J#\u00102\u001a\u00020\u00122\u0006\u0010/\u001a\u00020.2\n\u00101\u001a\u000200\"\u00020\u0006H\u0016¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u0012H\u0016¢\u0006\u0004\b4\u0010\u0005J\u0017\u00106\u001a\u0002052\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b6\u00107J\u001d\u00108\u001a\u00020\u00122\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH\u0016¢\u0006\u0004\b8\u00109J\u001f\u0010<\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010;\u001a\u00020:H\u0016¢\u0006\u0004\b<\u0010=J\u0017\u0010<\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b<\u0010>R\u001c\u0010@\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\"\u0010\"\u001a\u00020\u001e8\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010B\u001a\u0004\b\"\u0010C\"\u0004\bD\u0010ER.\u0010G\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00150F8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR$\u0010O\u001a\u0012\u0012\u0004\u0012\u00020\u001c0Mj\b\u0012\u0004\u0012\u00020\u001c`N8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u001e\u0010R\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010Q8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bR\u0010S"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/DynamicAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xp/dynamic/presentation/adapter/Dynamic;", "<init>", "()V", "", "position", "getItemViewType", "(I)I", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "getItemCount", "()I", "holder", "", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "Lbr/com/xp/dynamic/presentation/adapter/renderers/ViewRenderer;", "renderer", "registerRenderer", "(Lbr/com/xp/dynamic/presentation/adapter/renderers/ViewRenderer;)V", "getRenderer", "(I)Lbr/com/xp/dynamic/presentation/adapter/renderers/ViewRenderer;", "", "Lbr/com/xp/dynamic/data/model/SimpleVO;", "vos", "", "ishHiden", "setViewObject", "(Ljava/util/List;Z)V", "isHidden", "setViewObjectDiff", "vo", FirebaseAnalytics.Param.INDEX, "updateSingleViewObject", "(Lbr/com/xp/dynamic/data/model/SimpleVO;I)V", "hideRenderers", "showRenderers", "Lkotlin/Function0;", "callback", "notifyPositionRemoved", "(ILkotlin/jvm/functions/Function0;)V", "", SearchIntents.EXTRA_QUERY, "", "type", "filterByQuery", "(Ljava/lang/String;[I)V", "clear", "", "getItemId", "(I)J", "notifyChanges", "(Ljava/util/List;)V", "", "payload", "notifyItemChange", "(ILjava/lang/Object;)V", "(I)V", "Landroidx/recyclerview/widget/AsyncListDiffer;", "asyncDiffer", "Landroidx/recyclerview/widget/AsyncListDiffer;", "Z", "()Z", "setHidden", "(Z)V", "Landroid/util/SparseArray;", "renderers", "Landroid/util/SparseArray;", "getRenderers", "()Landroid/util/SparseArray;", "setRenderers", "(Landroid/util/SparseArray;)V", "Ljava/util/ArrayList;", "Lkotlin/collections/ColorUtilsCompanion;", "originalList", "Ljava/util/ArrayList;", "Landroidx/lifecycle/MutableLiveData;", "bindingLiveData", "Landroidx/lifecycle/MutableLiveData;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DynamicAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> implements Dynamic {
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private MutableLiveData<Integer> bindingLiveData;
    private boolean isHidden;
    private final AsyncListDiffer<SimpleVO> asyncDiffer = new AsyncListDiffer<>(this, SimpleVOItemCallback.INSTANCE);
    private SparseArray<ViewRenderer<RecyclerView.ViewHolder>> renderers = new SparseArray<>();
    private final ArrayList<SimpleVO> originalList = new ArrayList<>();

    @Inject
    public DynamicAdapter() {
    }

    public static final /* synthetic */ void access$setBindingLiveData$p(DynamicAdapter dynamicAdapter, MutableLiveData mutableLiveData) {
        int i = 2 % 2;
        int i2 = FlutterError + 31;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        dynamicAdapter.bindingLiveData = mutableLiveData;
        if (i4 == 0) {
            throw null;
        }
        int i5 = i3 + 17;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int position) {
        DynamicComponent dynamicComponentByName;
        int i = 2 % 2;
        int i2 = FlutterError + 85;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            List<SimpleVO> list = this.asyncDiffer.Messages_gKt;
            Intrinsics.checkNotNullExpressionValue(list, "");
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        List<SimpleVO> list2 = this.asyncDiffer.Messages_gKt;
        Intrinsics.checkNotNullExpressionValue(list2, "");
        SimpleVO simpleVO = (SimpleVO) CollectionsKt.getOrNull(list2, position);
        if (simpleVO == null || (dynamicComponentByName = DynamicComponent.INSTANCE.getDynamicComponentByName(simpleVO.getKey())) == null) {
            return super.getItemViewType(position);
        }
        int i3 = IsEnabledMessageCompanion + 37;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return dynamicComponentByName.getType();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        int i = 2 % 2;
        int i2 = FlutterError + 117;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(parent, "");
        ViewRenderer<RecyclerView.ViewHolder> viewRenderer = this.renderers.get(viewType);
        if (viewRenderer != null) {
            int i4 = FlutterError + 111;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                viewRenderer.createViewHolder(parent);
                throw null;
            }
            RecyclerView.ViewHolder viewHolderCreateViewHolder = viewRenderer.createViewHolder(parent);
            if (viewHolderCreateViewHolder != null) {
                return viewHolderCreateViewHolder;
            }
        }
        return new EmptyViewHolder(new FrameLayout(parent.getContext()));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int size = this.asyncDiffer.Messages_gKt.size();
        int i4 = FlutterError + 83;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return size;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        DynamicComponent dynamicComponentByName;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(holder, "");
        MutableLiveData<Integer> mutableLiveData = this.bindingLiveData;
        if (mutableLiveData != null) {
            int i2 = FlutterError + 9;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                mutableLiveData.setValue(Integer.valueOf(position));
                throw null;
            }
            mutableLiveData.setValue(Integer.valueOf(position));
        }
        List<SimpleVO> list = this.asyncDiffer.Messages_gKt;
        Intrinsics.checkNotNullExpressionValue(list, "");
        SimpleVO simpleVO = (SimpleVO) CollectionsKt.getOrNull(list, position);
        if (simpleVO == null || (dynamicComponentByName = DynamicComponent.INSTANCE.getDynamicComponentByName(simpleVO.getKey())) == null) {
            return;
        }
        int i3 = FlutterError + 13;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        ViewRenderer<RecyclerView.ViewHolder> viewRenderer = this.renderers.get(dynamicComponentByName.getType());
        if (viewRenderer != null) {
            int i5 = IsEnabledMessageCompanion + 79;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            viewRenderer.bindView(simpleVO, holder, this.isHidden, position);
            int i7 = IsEnabledMessageCompanion + 81;
            FlutterError = i7 % 128;
            if (i7 % 2 != 0) {
                int i8 = 4 / 3;
            }
        }
    }

    @Override // br.com.xp.dynamic.presentation.adapter.Dynamic
    public final void registerRenderer(ViewRenderer<?> renderer) {
        int i = 2 % 2;
        int i2 = FlutterError + 59;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(renderer, "");
            this.renderers.get(renderer.getViewType());
            throw null;
        }
        Intrinsics.checkNotNullParameter(renderer, "");
        if (this.renderers.get(renderer.getViewType()) == null) {
            int i3 = FlutterError + 113;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                this.renderers.put(renderer.getViewType(), renderer);
            } else {
                this.renderers.put(renderer.getViewType(), renderer);
                int i4 = 55 / 0;
            }
        }
    }

    @Override // br.com.xp.dynamic.presentation.adapter.Dynamic
    public final ViewRenderer<RecyclerView.ViewHolder> getRenderer(int viewType) {
        ViewRenderer<RecyclerView.ViewHolder> viewRenderer;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 53;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            ViewRenderer<RecyclerView.ViewHolder> viewRenderer2 = this.renderers.get(viewType);
            Intrinsics.checkNotNullExpressionValue(viewRenderer2, "");
            viewRenderer = viewRenderer2;
            int i3 = 31 / 0;
        } else {
            ViewRenderer<RecyclerView.ViewHolder> viewRenderer3 = this.renderers.get(viewType);
            Intrinsics.checkNotNullExpressionValue(viewRenderer3, "");
            viewRenderer = viewRenderer3;
        }
        int i4 = IsEnabledMessageCompanion + 35;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 95 / 0;
        }
        return viewRenderer;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.Dynamic
    public final void setViewObject(List<? extends SimpleVO> vos, boolean ishHiden) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 49;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(vos, "");
            this.isHidden = ishHiden;
            this.asyncDiffer.IsEnabledMessage(vos);
            this.originalList.addAll(vos);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(vos, "");
        this.isHidden = ishHiden;
        this.asyncDiffer.IsEnabledMessage(vos);
        this.originalList.addAll(vos);
        int i3 = IsEnabledMessageCompanion + 23;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.Dynamic
    public final void setViewObjectDiff(List<? extends SimpleVO> vos, boolean isHidden) {
        int i = 2 % 2;
        int i2 = FlutterError + 39;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(vos, "");
            this.isHidden = isHidden;
            this.asyncDiffer.IsEnabledMessage(CollectionsKt.emptyList());
            this.asyncDiffer.IsEnabledMessage(vos);
            return;
        }
        Intrinsics.checkNotNullParameter(vos, "");
        this.isHidden = isHidden;
        this.asyncDiffer.IsEnabledMessage(CollectionsKt.emptyList());
        this.asyncDiffer.IsEnabledMessage(vos);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.Dynamic
    public final void updateSingleViewObject(SimpleVO vo, int index) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 53;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(vo, "");
        List<SimpleVO> list = this.asyncDiffer.Messages_gKt;
        Intrinsics.checkNotNullExpressionValue(list, "");
        List mutableList = CollectionsKt.toMutableList((Collection) list);
        mutableList.set(index, vo);
        List<? extends SimpleVO> list2 = CollectionsKt.toList(CollectionsKt.toList(mutableList));
        Intrinsics.checkNotNull(list2, "");
        setViewObjectDiff(list2, this.isHidden);
        int i4 = IsEnabledMessageCompanion + 57;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.Dynamic
    public final void hideRenderers() {
        int i = 2 % 2;
        this.isHidden = true;
        int size = this.renderers.size();
        int i2 = IsEnabledMessageCompanion + 111;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        for (int i4 = 0; i4 < size; i4++) {
            int i5 = FlutterError + 95;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            this.renderers.get(this.renderers.keyAt(i4)).hide();
        }
        int i7 = FlutterError + 45;
        IsEnabledMessageCompanion = i7 % 128;
        int i8 = i7 % 2;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.Dynamic
    public final void showRenderers() {
        int i = 2 % 2;
        int i2 = FlutterError + 39;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.isHidden = false;
        int size = this.renderers.size();
        for (int i4 = 0; i4 < size; i4++) {
            int i5 = IsEnabledMessageCompanion + 49;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            this.renderers.get(this.renderers.keyAt(i4)).show();
        }
    }

    @Override // br.com.xp.dynamic.presentation.adapter.Dynamic
    public final void notifyPositionRemoved(int position, Function0<Unit> callback) {
        int i = 2 % 2;
        int i2 = FlutterError + 93;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        List<SimpleVO> list = this.asyncDiffer.Messages_gKt;
        Intrinsics.checkNotNullExpressionValue(list, "");
        List mutableList = CollectionsKt.toMutableList((Collection) list);
        mutableList.remove(position);
        List<? extends SimpleVO> list2 = CollectionsKt.toList(mutableList);
        Intrinsics.checkNotNull(list2, "");
        setViewObjectDiff(list2, this.isHidden);
        if (callback != null) {
            callback.invoke();
            int i4 = FlutterError + 35;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    @Override // br.com.xp.dynamic.presentation.adapter.Dynamic
    public final void filterByQuery(String query, int... type) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(query, "");
        Intrinsics.checkNotNullParameter(type, "");
        ArrayList arrayList = new ArrayList();
        for (SimpleVO simpleVO : this.originalList) {
            DynamicComponent dynamicComponentByName = DynamicComponent.INSTANCE.getDynamicComponentByName(simpleVO.getKey());
            if (dynamicComponentByName != null) {
                int i2 = FlutterError + 61;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                int type2 = dynamicComponentByName.getType();
                if (ArraysKt.contains(type, type2)) {
                    int i4 = IsEnabledMessageCompanion + 19;
                    FlutterError = i4 % 128;
                    int i5 = i4 % 2;
                    if (this.renderers.get(type2).filterByQuery(query, simpleVO)) {
                        arrayList.add(simpleVO);
                    }
                } else {
                    arrayList.add(simpleVO);
                    int i6 = IsEnabledMessageCompanion + 5;
                    FlutterError = i6 % 128;
                    int i7 = i6 % 2;
                }
            }
        }
        Dynamic.DefaultImpls.setViewObjectDiff$default(this, arrayList, false, 2, null);
        int i8 = IsEnabledMessageCompanion + 101;
        FlutterError = i8 % 128;
        int i9 = i8 % 2;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.Dynamic
    public final void clear() {
        int i = 2 % 2;
        int i2 = FlutterError + 75;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            this.asyncDiffer.IsEnabledMessage(CollectionsKt.emptyList());
        } else {
            this.asyncDiffer.IsEnabledMessage(CollectionsKt.emptyList());
            throw null;
        }
    }

    @Override // br.com.xp.dynamic.presentation.adapter.Dynamic
    public final void notifyChanges(List<? extends SimpleVO> vos) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 21;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(vos, "");
            this.asyncDiffer.IsEnabledMessage(vos);
            int i3 = 63 / 0;
        } else {
            Intrinsics.checkNotNullParameter(vos, "");
            this.asyncDiffer.IsEnabledMessage(vos);
        }
        int i4 = IsEnabledMessageCompanion + 103;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.Dynamic
    public final void notifyItemChange(int position, Object payload) {
        int i = 2 % 2;
        int i2 = FlutterError + 27;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(payload, "");
            notifyItemChanged(position, payload);
            throw null;
        }
        Intrinsics.checkNotNullParameter(payload, "");
        notifyItemChanged(position, payload);
        int i3 = IsEnabledMessageCompanion + 35;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 18 / 0;
        }
    }

    @Override // br.com.xp.dynamic.presentation.adapter.Dynamic
    public final void notifyItemChange(int position) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 57;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        notifyItemChanged(position);
        if (i3 != 0) {
            int i4 = 13 / 0;
        }
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0001¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0001¢\u0006\u0004\b\f\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0001¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\u0012H\u0001¢\u0006\u0004\b\u0017\u0010\u0018"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/DynamicAdapter$Companion;", "", "<init>", "()V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "", "Lbr/com/xp/dynamic/data/model/SimpleVO;", "vos", "", "setVos$dynamic_ricoRelease", "(Landroidx/recyclerview/widget/RecyclerView;Ljava/util/List;)V", "setVosWithoutDiff$dynamic_ricoRelease", "Lbr/com/xp/dynamic/presentation/adapter/Dynamic;", "dynamic", "setDynamicAdapter$dynamic_ricoRelease", "(Landroidx/recyclerview/widget/RecyclerView;Lbr/com/xp/dynamic/presentation/adapter/Dynamic;)V", "Landroidx/lifecycle/MutableLiveData;", "", "bindingLiveData", "setChildAttacheOnDynamic", "(Landroidx/recyclerview/widget/RecyclerView;Landroidx/lifecycle/MutableLiveData;)V", "removedItemPosition", "setDynamicRemoveDataFromList$dynamic_ricoRelease", "(Landroidx/recyclerview/widget/RecyclerView;Ljava/lang/Integer;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        @BindingAdapter({"vos"})
        @JvmStatic
        public final void setVos$dynamic_ricoRelease(RecyclerView recyclerView, List<? extends SimpleVO> vos) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(recyclerView, "");
            if (vos == null || !(recyclerView.getAdapter() instanceof Dynamic)) {
                return;
            }
            int i2 = ColorUtils + 1;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Object adapter = recyclerView.getAdapter();
            Intrinsics.checkNotNull(adapter, "");
            Dynamic.DefaultImpls.setViewObjectDiff$default((Dynamic) adapter, vos, false, 2, null);
            int i4 = ColorUtils + 51;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }

        @BindingAdapter({"vosWithoutDiff"})
        @JvmStatic
        public final void setVosWithoutDiff$dynamic_ricoRelease(RecyclerView recyclerView, List<? extends SimpleVO> vos) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(recyclerView, "");
            if (vos != null) {
                int i2 = IsEnabledMessageCompanion + 87;
                ColorUtils = i2 % 128;
                if (i2 % 2 == 0) {
                    int i3 = 88 / 0;
                    if (!(recyclerView.getAdapter() instanceof Dynamic)) {
                        return;
                    }
                } else if (!(recyclerView.getAdapter() instanceof Dynamic)) {
                    return;
                }
                Object adapter = recyclerView.getAdapter();
                Intrinsics.checkNotNull(adapter, "");
                ((Dynamic) adapter).notifyChanges(vos);
                int i4 = IsEnabledMessageCompanion + 85;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
            }
        }

        @BindingAdapter({"dynamicAdapter"})
        @JvmStatic
        public final void setDynamicAdapter$dynamic_ricoRelease(RecyclerView recyclerView, Dynamic dynamic) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 111;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(recyclerView, "");
            Intrinsics.checkNotNullParameter(dynamic, "");
            recyclerView.setAdapter((DynamicAdapter) dynamic);
            int i4 = IsEnabledMessageCompanion + 15;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
        }

        @BindingAdapter({"setChildAttachedOnDynamic"})
        @JvmStatic
        public final void setChildAttacheOnDynamic(RecyclerView recyclerView, MutableLiveData<Integer> bindingLiveData) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(recyclerView, "");
            RecyclerView.Adapter adapter = recyclerView.getAdapter();
            Object obj = null;
            if (!(!(adapter instanceof DynamicAdapter))) {
                int i2 = ColorUtils + 55;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                DynamicAdapter.access$setBindingLiveData$p((DynamicAdapter) adapter, bindingLiveData);
                if (i3 != 0) {
                    obj.hashCode();
                    throw null;
                }
            }
            int i4 = ColorUtils + 83;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return;
            }
            obj.hashCode();
            throw null;
        }

        @BindingAdapter({"dynamicRemovableData"})
        @JvmStatic
        public final void setDynamicRemoveDataFromList$dynamic_ricoRelease(RecyclerView recyclerView, Integer removedItemPosition) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 45;
            ColorUtils = i2 % 128;
            Object obj = null;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(recyclerView, "");
                boolean z = recyclerView.getAdapter() instanceof DynamicAdapter;
                obj.hashCode();
                throw null;
            }
            Intrinsics.checkNotNullParameter(recyclerView, "");
            if (recyclerView.getAdapter() instanceof DynamicAdapter) {
                if (removedItemPosition != null) {
                    RecyclerView.Adapter adapter = recyclerView.getAdapter();
                    Intrinsics.checkNotNull(adapter, "");
                    Dynamic.DefaultImpls.notifyPositionRemoved$default((DynamicAdapter) adapter, removedItemPosition.intValue(), null, 2, null);
                }
                int i3 = ColorUtils + 73;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final void setRenderers(SparseArray<ViewRenderer<RecyclerView.ViewHolder>> sparseArray) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 47;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(sparseArray, "");
        this.renderers = sparseArray;
        int i4 = FlutterError + 115;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public final void setHidden(boolean z) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 57;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        this.isHidden = z;
        int i5 = i3 + 121;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean isHidden() {
        int i = 2 % 2;
        int i2 = FlutterError + 67;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.isHidden;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final SparseArray<ViewRenderer<RecyclerView.ViewHolder>> getRenderers() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 55;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        SparseArray<ViewRenderer<RecyclerView.ViewHolder>> sparseArray = this.renderers;
        int i5 = i3 + 87;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return sparseArray;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final long getItemId(int position) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 13;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        long j = position;
        int i4 = i3 + 27;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 93 / 0;
        }
        return j;
    }

    @BindingAdapter({"vosWithoutDiff"})
    @JvmStatic
    public static final void setVosWithoutDiff$dynamic_ricoRelease(RecyclerView recyclerView, List<? extends SimpleVO> list) {
        int i = 2 % 2;
        int i2 = FlutterError + 123;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        INSTANCE.setVosWithoutDiff$dynamic_ricoRelease(recyclerView, list);
        int i4 = IsEnabledMessageCompanion + 21;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    @BindingAdapter({"vos"})
    @JvmStatic
    public static final void setVos$dynamic_ricoRelease(RecyclerView recyclerView, List<? extends SimpleVO> list) {
        int i = 2 % 2;
        int i2 = FlutterError + 7;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        INSTANCE.setVos$dynamic_ricoRelease(recyclerView, list);
        int i4 = IsEnabledMessageCompanion + 121;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    @BindingAdapter({"dynamicRemovableData"})
    @JvmStatic
    public static final void setDynamicRemoveDataFromList$dynamic_ricoRelease(RecyclerView recyclerView, Integer num) {
        int i = 2 % 2;
        int i2 = FlutterError + 73;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        INSTANCE.setDynamicRemoveDataFromList$dynamic_ricoRelease(recyclerView, num);
        int i4 = IsEnabledMessageCompanion + 85;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    @BindingAdapter({"dynamicAdapter"})
    @JvmStatic
    public static final void setDynamicAdapter$dynamic_ricoRelease(RecyclerView recyclerView, Dynamic dynamic) {
        int i = 2 % 2;
        int i2 = FlutterError + 15;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            INSTANCE.setDynamicAdapter$dynamic_ricoRelease(recyclerView, dynamic);
            int i3 = 61 / 0;
        } else {
            INSTANCE.setDynamicAdapter$dynamic_ricoRelease(recyclerView, dynamic);
        }
        int i4 = FlutterError + 107;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    @BindingAdapter({"setChildAttachedOnDynamic"})
    @JvmStatic
    public static final void setChildAttacheOnDynamic(RecyclerView recyclerView, MutableLiveData<Integer> mutableLiveData) {
        int i = 2 % 2;
        int i2 = FlutterError + 97;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            INSTANCE.setChildAttacheOnDynamic(recyclerView, mutableLiveData);
            int i3 = 23 / 0;
        } else {
            INSTANCE.setChildAttacheOnDynamic(recyclerView, mutableLiveData);
        }
        int i4 = IsEnabledMessageCompanion + 91;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = IsEnabledMessage + 13;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }
}
