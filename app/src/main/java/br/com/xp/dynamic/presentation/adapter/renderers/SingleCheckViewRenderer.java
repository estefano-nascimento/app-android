package br.com.xp.dynamic.presentation.adapter.renderers;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.dynamic.component.XPDynamicSingleCheckItemView;
import br.com.xp.dynamic.data.model.CheckVO;
import br.com.xp.dynamic.data.model.CheckValueVO;
import br.com.xp.dynamic.data.model.SimpleVO;
import br.com.xp.dynamic.data.model.SingleCheckVO;
import br.com.xp.dynamic.databinding.ViewDynamicSingleCheckBinding;
import br.com.xp.dynamic.domain.DynamicComponent;
import br.com.xp.dynamic.presentation.adapter.renderers.QuestionsContract;
import br.com.xp.dynamic.presentation.adapter.renderers.SingleCheckViewRenderer;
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
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B7\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012&\b\u0002\u0010\n\u001a \u0012\t\u0012\u00070\u0007¢\u0006\u0002\b\b\u0012\t\u0012\u00070\u0007¢\u0006\u0002\b\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ/\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR8\u0010\n\u001a \u0012\t\u0012\u00070\u0007¢\u0006\u0002\b\b\u0012\t\u0012\u00070\u0007¢\u0006\u0002\b\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001f\u001a\u0004\b \u0010!R\u0018\u0010#\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00020%8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b&\u0010'"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/SingleCheckViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/ViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/SingleCheckViewHolder;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/QuestionsContract$IViewRenderer;", "Landroid/content/Context;", "context", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "", "singleCheckListener", "<init>", "(Landroid/content/Context;Lkotlin/jvm/functions/Function2;)V", "", "isAnswered", "()Z", "Lbr/com/xp/dynamic/data/model/SimpleVO;", "model", "holder", "isHidden", "", "position", "bindView", "(Lbr/com/xp/dynamic/data/model/SimpleVO;Lbr/com/xp/dynamic/presentation/adapter/renderers/SingleCheckViewHolder;ZI)V", "Landroid/view/ViewGroup;", "parent", "createViewHolder", "(Landroid/view/ViewGroup;)Lbr/com/xp/dynamic/presentation/adapter/renderers/SingleCheckViewHolder;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lkotlin/jvm/functions/Function2;", "getSingleCheckListener", "()Lkotlin/jvm/functions/Function2;", "Lbr/com/xp/dynamic/component/XPDynamicSingleCheckItemView;", "lastChecked", "Lbr/com/xp/dynamic/component/XPDynamicSingleCheckItemView;", "", "holders", "Ljava/util/List;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SingleCheckViewRenderer extends ViewRenderer<SingleCheckViewHolder> implements QuestionsContract.IViewRenderer {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final Context context;
    private final List<SingleCheckViewHolder> holders;
    private XPDynamicSingleCheckItemView lastChecked;
    private final Function2<String, String, Unit> singleCheckListener;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SingleCheckViewRenderer(Context context, Function2 function2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            int i2 = FlutterError;
            int i3 = i2 + 101;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 59;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 2 % 2;
            }
            function2 = null;
        }
        this(context, function2);
    }

    public static final /* synthetic */ XPDynamicSingleCheckItemView access$getLastChecked$p(SingleCheckViewRenderer singleCheckViewRenderer) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 67;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        XPDynamicSingleCheckItemView xPDynamicSingleCheckItemView = singleCheckViewRenderer.lastChecked;
        if (i4 == 0) {
            throw null;
        }
        int i5 = i2 + 25;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return xPDynamicSingleCheckItemView;
    }

    public static final /* synthetic */ void access$setLastChecked$p(SingleCheckViewRenderer singleCheckViewRenderer, XPDynamicSingleCheckItemView xPDynamicSingleCheckItemView) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 21;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        singleCheckViewRenderer.lastChecked = xPDynamicSingleCheckItemView;
        if (i4 != 0) {
            throw null;
        }
        int i5 = i3 + 67;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* synthetic */ void bindView(SimpleVO simpleVO, RecyclerView.ViewHolder viewHolder, boolean z, int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 111;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        bindView(simpleVO, (SingleCheckViewHolder) viewHolder, z, i);
        int i5 = FlutterError + 35;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* bridge */ /* synthetic */ RecyclerView.ViewHolder createViewHolder(ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 7;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        SingleCheckViewHolder singleCheckViewHolderCreateViewHolder = createViewHolder(viewGroup);
        int i4 = FlutterError + 83;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return singleCheckViewHolderCreateViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SingleCheckViewRenderer(Context context, Function2<? super String, ? super String, Unit> function2) {
        super(DynamicComponent.SINGLECHECK.getType());
        Intrinsics.checkNotNullParameter(context, "");
        this.context = context;
        this.singleCheckListener = function2;
        this.holders = new ArrayList();
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.QuestionsContract.IViewRenderer
    public final boolean isAnswered() {
        int i = 2 % 2;
        List<SingleCheckViewHolder> list = this.holders;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        int i2 = FlutterError + 3;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        while (it.hasNext()) {
            int i4 = FlutterError + 3;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            arrayList.add(Boolean.valueOf(((SingleCheckViewHolder) it.next()).isAnswered()));
        }
        return !arrayList.contains(Boolean.FALSE);
    }

    /* JADX INFO: renamed from: br.com.xp.dynamic.presentation.adapter.renderers.SingleCheckViewRenderer$bindView$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/SingleCheckViewRenderer$bindView$1;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/SingleCheckItemViewHolder;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lbr/com/xp/dynamic/presentation/adapter/renderers/SingleCheckItemViewHolder;", "getItemCount", "()I", "chieldHolder", "position", "", "onBindViewHolder", "(Lbr/com/xp/dynamic/presentation/adapter/renderers/SingleCheckItemViewHolder;I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class AnonymousClass1 extends RecyclerView.Adapter<SingleCheckItemViewHolder> {
        private static int FlutterError = 1;
        private static int IsEnabledMessage;
        final /* synthetic */ CheckVO $checkVO;
        final /* synthetic */ SingleCheckViewHolder $holder;
        final /* synthetic */ ArrayList<SingleCheckVO> $singleCheckList;

        AnonymousClass1(ArrayList<SingleCheckVO> arrayList, SingleCheckViewHolder singleCheckViewHolder, CheckVO checkVO) {
            this.$singleCheckList = arrayList;
            this.$holder = singleCheckViewHolder;
            this.$checkVO = checkVO;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 117;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            onBindViewHolder((SingleCheckItemViewHolder) viewHolder, i);
            if (i4 != 0) {
                int i5 = 92 / 0;
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 65;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            SingleCheckItemViewHolder singleCheckItemViewHolderOnCreateViewHolder = onCreateViewHolder(viewGroup, i);
            if (i4 == 0) {
                return singleCheckItemViewHolderOnCreateViewHolder;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final SingleCheckItemViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parent, "");
            SingleCheckItemViewHolder singleCheckItemViewHolder = new SingleCheckItemViewHolder(new XPDynamicSingleCheckItemView(SingleCheckViewRenderer.this.getContext(), false, 2, null));
            int i2 = FlutterError + 119;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return singleCheckItemViewHolder;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final int getItemCount() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 1;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            int size = this.$singleCheckList.size();
            int i4 = IsEnabledMessage + 89;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 1 / 0;
            }
            return size;
        }

        public final void onBindViewHolder(final SingleCheckItemViewHolder chieldHolder, int position) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(chieldHolder, "");
            chieldHolder.getView().setSingleCheckVO(this.$singleCheckList.get(position));
            List<Function1<String, Unit>> onCheckListener = chieldHolder.getView().getOnCheckListener();
            final SingleCheckViewHolder singleCheckViewHolder = this.$holder;
            final SingleCheckViewRenderer singleCheckViewRenderer = SingleCheckViewRenderer.this;
            final CheckVO checkVO = this.$checkVO;
            onCheckListener.add(new Function1() { // from class: br.com.xp.dynamic.presentation.adapter.renderers.SingleCheckViewRenderer$bindView$1$$ExternalSyntheticLambda0
                private static int ColorUtils = 0;
                private static int IsEnabledMessage = 1;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i2 = 2 % 2;
                    int i3 = ColorUtils + 107;
                    IsEnabledMessage = i3 % 128;
                    int i4 = i3 % 2;
                    Unit unit$r8$lambda$GqGtU0JIYu8imEg3tl6yeW4aDIU = SingleCheckViewRenderer.AnonymousClass1.$r8$lambda$GqGtU0JIYu8imEg3tl6yeW4aDIU(singleCheckViewHolder, singleCheckViewRenderer, checkVO, chieldHolder, (String) obj);
                    int i5 = ColorUtils + 35;
                    IsEnabledMessage = i5 % 128;
                    int i6 = i5 % 2;
                    return unit$r8$lambda$GqGtU0JIYu8imEg3tl6yeW4aDIU;
                }
            });
            int i2 = FlutterError + 111;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        /* JADX WARN: Removed duplicated region for block: B:9:0x0042 A[PHI: r4
          0x0042: PHI (r4v2 kotlin.jvm.functions.Function2<java.lang.String, java.lang.String, kotlin.Unit>) = 
          (r4v1 kotlin.jvm.functions.Function2<java.lang.String, java.lang.String, kotlin.Unit>)
          (r4v9 kotlin.jvm.functions.Function2<java.lang.String, java.lang.String, kotlin.Unit>)
         binds: [B:8:0x0040, B:5:0x0027] A[DONT_GENERATE, DONT_INLINE]] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private static final kotlin.Unit onBindViewHolder$lambda$0(br.com.xp.dynamic.presentation.adapter.renderers.SingleCheckViewHolder r4, br.com.xp.dynamic.presentation.adapter.renderers.SingleCheckViewRenderer r5, br.com.xp.dynamic.data.model.CheckVO r6, br.com.xp.dynamic.presentation.adapter.renderers.SingleCheckItemViewHolder r7, java.lang.String r8) {
            /*
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xp.dynamic.presentation.adapter.renderers.SingleCheckViewRenderer.AnonymousClass1.IsEnabledMessage
                int r1 = r1 + 89
                int r2 = r1 % 128
                br.com.xp.dynamic.presentation.adapter.renderers.SingleCheckViewRenderer.AnonymousClass1.FlutterError = r2
                int r1 = r1 % r0
                r2 = 1
                java.lang.String r3 = ""
                if (r1 != 0) goto L2a
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r3)
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r3)
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r3)
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r3)
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r3)
                r4.setAnswered(r2)
                kotlin.jvm.functions.Function2 r4 = r5.getSingleCheckListener()
                if (r4 == 0) goto L52
                goto L42
            L2a:
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r3)
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r3)
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r3)
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r3)
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r3)
                r4.setAnswered(r2)
                kotlin.jvm.functions.Function2 r4 = r5.getSingleCheckListener()
                if (r4 == 0) goto L52
            L42:
                java.lang.String r6 = r6.getQuestionId()
                r4.invoke(r8, r6)
                int r4 = br.com.xp.dynamic.presentation.adapter.renderers.SingleCheckViewRenderer.AnonymousClass1.FlutterError
                int r4 = r4 + 95
                int r6 = r4 % 128
                br.com.xp.dynamic.presentation.adapter.renderers.SingleCheckViewRenderer.AnonymousClass1.IsEnabledMessage = r6
                int r4 = r4 % r0
            L52:
                br.com.xp.dynamic.component.XPDynamicSingleCheckItemView r4 = br.com.xp.dynamic.presentation.adapter.renderers.SingleCheckViewRenderer.access$getLastChecked$p(r5)
                if (r4 == 0) goto L5d
                r6 = 0
                r8 = 0
                br.com.xp.dynamic.component.XPDynamicSingleCheckItemView.setChecked$default(r4, r8, r8, r0, r6)
            L5d:
                br.com.xp.dynamic.component.XPDynamicSingleCheckItemView r4 = r7.getView()
                br.com.xp.dynamic.presentation.adapter.renderers.SingleCheckViewRenderer.access$setLastChecked$p(r5, r4)
                kotlin.Unit r4 = kotlin.Unit.INSTANCE
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xp.dynamic.presentation.adapter.renderers.SingleCheckViewRenderer.AnonymousClass1.onBindViewHolder$lambda$0(br.com.xp.dynamic.presentation.adapter.renderers.SingleCheckViewHolder, br.com.xp.dynamic.presentation.adapter.renderers.SingleCheckViewRenderer, br.com.xp.dynamic.data.model.CheckVO, br.com.xp.dynamic.presentation.adapter.renderers.SingleCheckItemViewHolder, java.lang.String):kotlin.Unit");
        }

        public static /* synthetic */ Unit $r8$lambda$GqGtU0JIYu8imEg3tl6yeW4aDIU(SingleCheckViewHolder singleCheckViewHolder, SingleCheckViewRenderer singleCheckViewRenderer, CheckVO checkVO, SingleCheckItemViewHolder singleCheckItemViewHolder, String str) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 45;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                return onBindViewHolder$lambda$0(singleCheckViewHolder, singleCheckViewRenderer, checkVO, singleCheckItemViewHolder, str);
            }
            onBindViewHolder$lambda$0(singleCheckViewHolder, singleCheckViewRenderer, checkVO, singleCheckItemViewHolder, str);
            throw null;
        }
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final SingleCheckViewHolder createViewHolder(ViewGroup parent) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(parent, "");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        ViewDynamicSingleCheckBinding viewDynamicSingleCheckBindingIsEnabledMessage = ViewDynamicSingleCheckBinding.IsEnabledMessage(ContextExtensionKt.ColorUtils(context));
        Intrinsics.checkNotNullExpressionValue(viewDynamicSingleCheckBindingIsEnabledMessage, "");
        SingleCheckViewHolder singleCheckViewHolder = new SingleCheckViewHolder(viewDynamicSingleCheckBindingIsEnabledMessage, false, 2, null);
        int i2 = FlutterError + 49;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return singleCheckViewHolder;
        }
        throw null;
    }

    public final void bindView(SimpleVO model, SingleCheckViewHolder holder, boolean isHidden, int position) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(model, "");
        Intrinsics.checkNotNullParameter(holder, "");
        Object objConvertValue = new ObjectMapper().convertValue(model, (Class<Object>) CheckValueVO.class);
        if (objConvertValue == null) {
            throw new NullPointerException("null cannot be cast to non-null type br.com.xp.dynamic.data.model.CheckValueVO");
        }
        CheckVO value = ((CheckValueVO) objConvertValue).getValue();
        List<SingleCheckVO> answers = value.getAnswers();
        Intrinsics.checkNotNull(answers, "");
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) answers).iterator();
        while (it.hasNext()) {
            arrayList.add(new ObjectMapper().convertValue(it.next(), SingleCheckVO.class));
            int i2 = IsEnabledMessage + 19;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
        }
        holder.getBinding().IsEnabledMessage.setLayoutManager(new LinearLayoutManager(this.context));
        holder.getBinding().IsEnabledMessage.setAdapter(new AnonymousClass1(arrayList, holder, value));
        this.holders.add(holder);
    }

    public final Function2<String, String, Unit> getSingleCheckListener() {
        int i = 2 % 2;
        int i2 = FlutterError + 115;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        Function2<String, String, Unit> function2 = this.singleCheckListener;
        int i5 = i3 + 107;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return function2;
    }

    public final Context getContext() {
        int i = 2 % 2;
        int i2 = FlutterError + 15;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        Context context = this.context;
        int i5 = i3 + 45;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return context;
    }
}
