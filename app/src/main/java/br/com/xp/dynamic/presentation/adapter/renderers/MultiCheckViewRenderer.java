package br.com.xp.dynamic.presentation.adapter.renderers;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.dynamic.component.XPDynamicMultiCheckItemView;
import br.com.xp.dynamic.data.model.CheckVO;
import br.com.xp.dynamic.data.model.CheckValueVO;
import br.com.xp.dynamic.data.model.SimpleVO;
import br.com.xp.dynamic.data.model.SingleCheckVO;
import br.com.xp.dynamic.databinding.ViewDynamicMultiCheckBinding;
import br.com.xp.dynamic.domain.DynamicComponent;
import br.com.xp.dynamic.presentation.adapter.renderers.MultiCheckViewRenderer;
import br.com.xp.dynamic.presentation.adapter.renderers.QuestionsContract;
import br.com.xp.shared.extensions.ContextExtensionKt;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B=\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012,\b\u0002\u0010\u000b\u001a&\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\b\t\u0012\t\u0012\u00070\b¢\u0006\u0002\b\t\u0012\u0004\u0012\u00020\n\u0018\u00010\u0006¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J/\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0005\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR>\u0010\u000b\u001a&\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\b\t\u0012\t\u0012\u00070\b¢\u0006\u0002\b\t\u0012\u0004\u0012\u00020\n\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010 \u001a\u0004\b!\u0010\"R\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00020\u00078\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b#\u0010$"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/MultiCheckViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/ViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/MultiCheckViewHolder;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/QuestionsContract$IViewRenderer;", "Landroid/content/Context;", "context", "Lkotlin/Function2;", "", "", "Lkotlin/ParameterName;", "", "multiCheckListener", "<init>", "(Landroid/content/Context;Lkotlin/jvm/functions/Function2;)V", "", "isAnswered", "()Z", "Lbr/com/xp/dynamic/data/model/SimpleVO;", "model", "holder", "isHidden", "", "position", "bindView", "(Lbr/com/xp/dynamic/data/model/SimpleVO;Lbr/com/xp/dynamic/presentation/adapter/renderers/MultiCheckViewHolder;ZI)V", "Landroid/view/ViewGroup;", "parent", "createViewHolder", "(Landroid/view/ViewGroup;)Lbr/com/xp/dynamic/presentation/adapter/renderers/MultiCheckViewHolder;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lkotlin/jvm/functions/Function2;", "getMultiCheckListener", "()Lkotlin/jvm/functions/Function2;", "holders", "Ljava/util/List;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MultiCheckViewRenderer extends ViewRenderer<MultiCheckViewHolder> implements QuestionsContract.IViewRenderer {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final Context context;
    private final List<MultiCheckViewHolder> holders;
    private final Function2<List<String>, String, Unit> multiCheckListener;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ MultiCheckViewRenderer(Context context, Function2 function2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            int i2 = FlutterError + 19;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            if (i2 % 2 == 0) {
                int i4 = 59 / 0;
            }
            int i5 = i3 + 123;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 3 % 3;
            } else {
                int i7 = 2 % 2;
            }
            function2 = null;
        }
        this(context, function2);
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* bridge */ /* synthetic */ void bindView(SimpleVO simpleVO, RecyclerView.ViewHolder viewHolder, boolean z, int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 1;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        bindView(simpleVO, (MultiCheckViewHolder) viewHolder, z, i);
        if (i4 == 0) {
            throw null;
        }
        int i5 = ColorUtilsCompanion + 105;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* synthetic */ RecyclerView.ViewHolder createViewHolder(ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 83;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        MultiCheckViewHolder multiCheckViewHolderCreateViewHolder = createViewHolder(viewGroup);
        if (i3 == 0) {
            return multiCheckViewHolderCreateViewHolder;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MultiCheckViewRenderer(Context context, Function2<? super List<String>, ? super String, Unit> function2) {
        super(DynamicComponent.MULTICHECK.getType());
        Intrinsics.checkNotNullParameter(context, "");
        this.context = context;
        this.multiCheckListener = function2;
        this.holders = new ArrayList();
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.QuestionsContract.IViewRenderer
    public final boolean isAnswered() {
        int i = 2 % 2;
        List<MultiCheckViewHolder> list = this.holders;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        int i2 = FlutterError + 29;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        while (it.hasNext()) {
            int i4 = FlutterError + 61;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            arrayList.add(Boolean.valueOf(!((MultiCheckViewHolder) it.next()).getAnswers().isEmpty()));
        }
        return !arrayList.contains(Boolean.FALSE);
    }

    /* JADX INFO: renamed from: br.com.xp.dynamic.presentation.adapter.renderers.MultiCheckViewRenderer$bindView$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/MultiCheckViewRenderer$bindView$1;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/MultiCheckItemViewHolder;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lbr/com/xp/dynamic/presentation/adapter/renderers/MultiCheckItemViewHolder;", "getItemCount", "()I", "chieldHolder", "position", "", "onBindViewHolder", "(Lbr/com/xp/dynamic/presentation/adapter/renderers/MultiCheckItemViewHolder;I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class AnonymousClass1 extends RecyclerView.Adapter<MultiCheckItemViewHolder> {
        private static int FlutterError = 1;
        private static int IsEnabledMessage;
        final /* synthetic */ CheckVO $checkVO;
        final /* synthetic */ MultiCheckViewHolder $holder;
        final /* synthetic */ ArrayList<SingleCheckVO> $singleCheckList;

        AnonymousClass1(ArrayList<SingleCheckVO> arrayList, MultiCheckViewHolder multiCheckViewHolder, CheckVO checkVO) {
            this.$singleCheckList = arrayList;
            this.$holder = multiCheckViewHolder;
            this.$checkVO = checkVO;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 73;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            onBindViewHolder((MultiCheckItemViewHolder) viewHolder, i);
            int i5 = IsEnabledMessage + 43;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final /* bridge */ /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 97;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            MultiCheckItemViewHolder multiCheckItemViewHolderOnCreateViewHolder = onCreateViewHolder(viewGroup, i);
            int i5 = IsEnabledMessage + 77;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 2 / 0;
            }
            return multiCheckItemViewHolderOnCreateViewHolder;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final MultiCheckItemViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parent, "");
            MultiCheckItemViewHolder multiCheckItemViewHolder = new MultiCheckItemViewHolder(new XPDynamicMultiCheckItemView(MultiCheckViewRenderer.this.getContext()));
            int i2 = IsEnabledMessage + 51;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 56 / 0;
            }
            return multiCheckItemViewHolder;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final int getItemCount() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 105;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            int size = this.$singleCheckList.size();
            int i4 = FlutterError + 9;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                return size;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static final Unit onBindViewHolder$lambda$0(MultiCheckViewHolder multiCheckViewHolder, MultiCheckViewRenderer multiCheckViewRenderer, CheckVO checkVO, String str) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(multiCheckViewHolder, "");
            Intrinsics.checkNotNullParameter(multiCheckViewRenderer, "");
            Intrinsics.checkNotNullParameter(checkVO, "");
            Intrinsics.checkNotNullParameter(str, "");
            multiCheckViewHolder.getAnswers().add(str);
            Function2<List<String>, String, Unit> multiCheckListener = multiCheckViewRenderer.getMultiCheckListener();
            if (multiCheckListener != null) {
                int i2 = FlutterError + 5;
                IsEnabledMessage = i2 % 128;
                if (i2 % 2 != 0) {
                    multiCheckListener.invoke(multiCheckViewHolder.getAnswers(), checkVO.getQuestionId());
                    int i3 = 74 / 0;
                } else {
                    multiCheckListener.invoke(multiCheckViewHolder.getAnswers(), checkVO.getQuestionId());
                }
            }
            Unit unit = Unit.INSTANCE;
            int i4 = FlutterError + 63;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return unit;
        }

        public final void onBindViewHolder(MultiCheckItemViewHolder chieldHolder, int position) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(chieldHolder, "");
            chieldHolder.getView().setSingleCheckVO(this.$singleCheckList.get(position));
            List<Function1<String, Unit>> onCheckListener = chieldHolder.getView().getOnCheckListener();
            final MultiCheckViewHolder multiCheckViewHolder = this.$holder;
            final MultiCheckViewRenderer multiCheckViewRenderer = MultiCheckViewRenderer.this;
            final CheckVO checkVO = this.$checkVO;
            onCheckListener.add(new Function1() { // from class: br.com.xp.dynamic.presentation.adapter.renderers.MultiCheckViewRenderer$bindView$1$$ExternalSyntheticLambda0
                private static int FlutterError = 1;
                private static int IsEnabledMessageCompanion;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i2 = 2 % 2;
                    int i3 = FlutterError + 49;
                    IsEnabledMessageCompanion = i3 % 128;
                    int i4 = i3 % 2;
                    Unit unit$r8$lambda$5_0BxBifgZLsOL2lSBikyjfUr6E = MultiCheckViewRenderer.AnonymousClass1.$r8$lambda$5_0BxBifgZLsOL2lSBikyjfUr6E(multiCheckViewHolder, multiCheckViewRenderer, checkVO, (String) obj);
                    int i5 = FlutterError + 123;
                    IsEnabledMessageCompanion = i5 % 128;
                    int i6 = i5 % 2;
                    return unit$r8$lambda$5_0BxBifgZLsOL2lSBikyjfUr6E;
                }
            });
            List<Function1<String, Unit>> onUncheckListener = chieldHolder.getView().getOnUncheckListener();
            final MultiCheckViewHolder multiCheckViewHolder2 = this.$holder;
            final MultiCheckViewRenderer multiCheckViewRenderer2 = MultiCheckViewRenderer.this;
            final CheckVO checkVO2 = this.$checkVO;
            onUncheckListener.add(new Function1() { // from class: br.com.xp.dynamic.presentation.adapter.renderers.MultiCheckViewRenderer$bindView$1$$ExternalSyntheticLambda1
                private static int FlutterError = 0;
                private static int IsEnabledMessage = 1;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i2 = 2 % 2;
                    int i3 = IsEnabledMessage + 109;
                    FlutterError = i3 % 128;
                    int i4 = i3 % 2;
                    Unit unitM178$r8$lambda$wIfRL1pGZqqRvx68QSjszwpLs = MultiCheckViewRenderer.AnonymousClass1.m178$r8$lambda$wIfRL1pGZqqRvx68QSjszwpLs(multiCheckViewHolder2, multiCheckViewRenderer2, checkVO2, (String) obj);
                    int i5 = FlutterError + 119;
                    IsEnabledMessage = i5 % 128;
                    if (i5 % 2 == 0) {
                        int i6 = 49 / 0;
                    }
                    return unitM178$r8$lambda$wIfRL1pGZqqRvx68QSjszwpLs;
                }
            });
            int i2 = FlutterError + 123;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static final Unit onBindViewHolder$lambda$1(MultiCheckViewHolder multiCheckViewHolder, MultiCheckViewRenderer multiCheckViewRenderer, CheckVO checkVO, String str) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 21;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(multiCheckViewHolder, "");
            Intrinsics.checkNotNullParameter(multiCheckViewRenderer, "");
            Intrinsics.checkNotNullParameter(checkVO, "");
            Intrinsics.checkNotNullParameter(str, "");
            multiCheckViewHolder.getAnswers().remove(str);
            Function2<List<String>, String, Unit> multiCheckListener = multiCheckViewRenderer.getMultiCheckListener();
            if (multiCheckListener != null) {
                int i4 = FlutterError + 27;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                multiCheckListener.invoke(multiCheckViewHolder.getAnswers(), checkVO.getQuestionId());
            }
            Unit unit = Unit.INSTANCE;
            int i6 = FlutterError + 33;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            return unit;
        }

        /* JADX INFO: renamed from: $r8$lambda$w-IfRL1pG-ZqqRvx68QSjszwpLs, reason: not valid java name */
        public static /* synthetic */ Unit m178$r8$lambda$wIfRL1pGZqqRvx68QSjszwpLs(MultiCheckViewHolder multiCheckViewHolder, MultiCheckViewRenderer multiCheckViewRenderer, CheckVO checkVO, String str) {
            int i = 2 % 2;
            int i2 = FlutterError + 1;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Unit unitOnBindViewHolder$lambda$1 = onBindViewHolder$lambda$1(multiCheckViewHolder, multiCheckViewRenderer, checkVO, str);
            if (i3 != 0) {
                int i4 = 44 / 0;
            }
            return unitOnBindViewHolder$lambda$1;
        }

        public static /* synthetic */ Unit $r8$lambda$5_0BxBifgZLsOL2lSBikyjfUr6E(MultiCheckViewHolder multiCheckViewHolder, MultiCheckViewRenderer multiCheckViewRenderer, CheckVO checkVO, String str) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 91;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Unit unitOnBindViewHolder$lambda$0 = onBindViewHolder$lambda$0(multiCheckViewHolder, multiCheckViewRenderer, checkVO, str);
            int i4 = IsEnabledMessage + 111;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return unitOnBindViewHolder$lambda$0;
        }
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final MultiCheckViewHolder createViewHolder(ViewGroup parent) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(parent, "");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        ViewDynamicMultiCheckBinding viewDynamicMultiCheckBindingColorUtils = ViewDynamicMultiCheckBinding.ColorUtils(ContextExtensionKt.ColorUtils(context));
        Intrinsics.checkNotNullExpressionValue(viewDynamicMultiCheckBindingColorUtils, "");
        MultiCheckViewHolder multiCheckViewHolder = new MultiCheckViewHolder(viewDynamicMultiCheckBindingColorUtils, null, 2, null);
        int i2 = ColorUtilsCompanion + 105;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return multiCheckViewHolder;
    }

    public final void bindView(SimpleVO model, MultiCheckViewHolder holder, boolean isHidden, int position) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(model, "");
        Intrinsics.checkNotNullParameter(holder, "");
        holder.getAnswers().clear();
        Object objConvertValue = new ObjectMapper().convertValue(model, (Class<Object>) CheckValueVO.class);
        if (objConvertValue == null) {
            throw new NullPointerException("null cannot be cast to non-null type br.com.xp.dynamic.data.model.CheckValueVO");
        }
        CheckVO value = ((CheckValueVO) objConvertValue).getValue();
        List<SingleCheckVO> answers = value.getAnswers();
        Intrinsics.checkNotNull(answers, "");
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) answers).iterator();
        int i2 = ColorUtilsCompanion + 103;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        while (it.hasNext()) {
            arrayList.add(new ObjectMapper().convertValue(it.next(), SingleCheckVO.class));
        }
        holder.getBinding().IsEnabledMessage.setLayoutManager(new LinearLayoutManager(this.context));
        holder.getBinding().IsEnabledMessage.setAdapter(new AnonymousClass1(arrayList, holder, value));
        this.holders.add(holder);
        int i4 = FlutterError + 17;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final Function2<List<String>, String, Unit> getMultiCheckListener() {
        int i = 2 % 2;
        int i2 = FlutterError + 121;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        Function2<List<String>, String, Unit> function2 = this.multiCheckListener;
        int i5 = i3 + 45;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return function2;
        }
        throw null;
    }

    public final Context getContext() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 71;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        Context context = this.context;
        int i4 = i2 + 27;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 92 / 0;
        }
        return context;
    }
}
