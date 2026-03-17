package br.com.xp.dynamic.presentation.adapter.renderers;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.dynamic.data.model.ProductDetailPreviewVO;
import br.com.xp.dynamic.data.model.SimpleVO;
import br.com.xp.dynamic.databinding.ViewProductDetailPreviewBinding;
import br.com.xp.dynamic.domain.DynamicComponent;
import br.com.xp.shared.extensions.ContextExtensionKt;
import br.com.xp.xpviewcomponents.R;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.android.gms.analytics.ecommerce.Promotion;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001aB\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ/\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00038\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/ProductDetailPreviewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/ViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/ProductDetailPreviewHolder;", "Landroid/content/Context;", "context", "Lbr/com/xp/dynamic/domain/DynamicComponent;", "dynamicComponent", "<init>", "(Landroid/content/Context;Lbr/com/xp/dynamic/domain/DynamicComponent;)V", "Landroid/view/ViewGroup;", "parent", "createViewHolder", "(Landroid/view/ViewGroup;)Lbr/com/xp/dynamic/presentation/adapter/renderers/ProductDetailPreviewHolder;", "Lbr/com/xp/dynamic/data/model/SimpleVO;", "model", "holder", "", "isHidden", "", "position", "", "bindView", "(Lbr/com/xp/dynamic/data/model/SimpleVO;Lbr/com/xp/dynamic/presentation/adapter/renderers/ProductDetailPreviewHolder;ZI)V", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "AdditionalDataAdapter"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ProductDetailPreviewRenderer extends ViewRenderer<ProductDetailPreviewHolder> {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final Context context;

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* bridge */ /* synthetic */ void bindView(SimpleVO simpleVO, RecyclerView.ViewHolder viewHolder, boolean z, int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 17;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        bindView(simpleVO, (ProductDetailPreviewHolder) viewHolder, z, i);
        int i5 = ColorUtilsCompanion + 103;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 41 / 0;
        }
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* bridge */ /* synthetic */ RecyclerView.ViewHolder createViewHolder(ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = FlutterError + 43;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ProductDetailPreviewHolder productDetailPreviewHolderCreateViewHolder = createViewHolder(viewGroup);
        if (i3 == 0) {
            int i4 = 74 / 0;
        }
        return productDetailPreviewHolderCreateViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductDetailPreviewRenderer(Context context, DynamicComponent dynamicComponent) {
        super(dynamicComponent.getType());
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(dynamicComponent, "");
        this.context = context;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final ProductDetailPreviewHolder createViewHolder(ViewGroup parent) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(parent, "");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        ViewProductDetailPreviewBinding viewProductDetailPreviewBindingIsEnabledMessageCompanion = ViewProductDetailPreviewBinding.IsEnabledMessageCompanion(ContextExtensionKt.ColorUtils(context));
        Intrinsics.checkNotNullExpressionValue(viewProductDetailPreviewBindingIsEnabledMessageCompanion, "");
        ProductDetailPreviewHolder productDetailPreviewHolder = new ProductDetailPreviewHolder(viewProductDetailPreviewBindingIsEnabledMessageCompanion);
        int i2 = FlutterError + 51;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return productDetailPreviewHolder;
        }
        throw null;
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\n\b\u0002\u0018\u0000 \u001d2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u001d\u001eB-\u0012\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R#\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00038\u0007¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b\u001b\u0010\u0011R\u001a\u0010\b\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001a\u001a\u0004\b\u001c\u0010\u0011"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/ProductDetailPreviewRenderer$AdditionalDataAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/ProductDetailPreviewRenderer$AdditionalDataAdapter$MyViewHolder;", "", "", "plusData", "", "style", TtmlNode.TAG_LAYOUT, "<init>", "(Ljava/util/List;II)V", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lbr/com/xp/dynamic/presentation/adapter/renderers/ProductDetailPreviewRenderer$AdditionalDataAdapter$MyViewHolder;", "getItemCount", "()I", "holder", "position", "", "onBindViewHolder", "(Lbr/com/xp/dynamic/presentation/adapter/renderers/ProductDetailPreviewRenderer$AdditionalDataAdapter$MyViewHolder;I)V", "Ljava/util/List;", "getPlusData", "()Ljava/util/List;", "I", "getStyle", "getLayout", "Companion", "MyViewHolder"}, k = 1, mv = {2, 0, 0}, xi = 48)
    static final class AdditionalDataAdapter extends RecyclerView.Adapter<MyViewHolder> {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion = 1;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int DARK = 0;
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 0;
        public static final int LIGHT = 1;
        private final int layout;
        private final List<List<String>> plusData;
        private final int style;

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ AdditionalDataAdapter(List list, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            if ((i3 & 2) != 0) {
                int i4 = ColorUtils + 7;
                int i5 = i4 % 128;
                FlutterError = i5;
                int i6 = i4 % 2;
                int i7 = i5 + 71;
                ColorUtils = i7 % 128;
                if (i7 % 2 != 0) {
                    int i8 = 2 % 2;
                }
                i = 1;
            }
            this(list, i, i2);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 53;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            onBindViewHolder((MyViewHolder) viewHolder, i);
            if (i4 == 0) {
                throw null;
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final /* bridge */ /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 59;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            MyViewHolder myViewHolderOnCreateViewHolder = onCreateViewHolder(viewGroup, i);
            int i5 = FlutterError + 77;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return myViewHolderOnCreateViewHolder;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public AdditionalDataAdapter(List<? extends List<String>> list, int i, int i2) {
            Intrinsics.checkNotNullParameter(list, "");
            this.plusData = list;
            this.style = i;
            this.layout = i2;
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/ProductDetailPreviewRenderer$AdditionalDataAdapter$Companion;", "", "<init>", "()V", "", "LIGHT", "I", "DARK"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final MyViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parent, "");
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(this.layout, parent, false);
            Intrinsics.checkNotNull(viewInflate);
            MyViewHolder myViewHolder = new MyViewHolder(viewInflate);
            int i2 = ColorUtils + 35;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                return myViewHolder;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final int getItemCount() {
            int i = 2 % 2;
            int i2 = FlutterError + 47;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            int size = this.plusData.size();
            int i4 = ColorUtils + 27;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                return size;
            }
            throw null;
        }

        public final void onBindViewHolder(MyViewHolder holder, int position) {
            int i = 2 % 2;
            int i2 = ColorUtils + 19;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(holder, "");
            holder.bind(this.plusData.get(position));
            int i4 = ColorUtils + 5;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        }

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\f\u001a\u0004\b\r\u0010\u000e"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/ProductDetailPreviewRenderer$AdditionalDataAdapter$MyViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", Promotion.ACTION_VIEW, "<init>", "(Landroid/view/View;)V", "", "", "item", "", "bind", "(Ljava/util/List;)V", "Landroid/view/View;", "getView", "()Landroid/view/View;"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class MyViewHolder extends RecyclerView.ViewHolder {
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;
            private final View view;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MyViewHolder(View view) {
                super(view);
                Intrinsics.checkNotNullParameter(view, "");
                this.view = view;
            }

            public final void bind(List<String> item) {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 39;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(item, "");
                TextView textView = (TextView) this.view.findViewById(R.id.INotificationSideChannel_Parcel);
                if (textView != null) {
                    textView.setText(item.get(0));
                    int i4 = ColorUtilsCompanion + 53;
                    IsEnabledMessageCompanion = i4 % 128;
                    int i5 = i4 % 2;
                }
                TextView textView2 = (TextView) this.view.findViewById(R.id.INotificationSideChannelStub);
                if (textView2 != null) {
                    int i6 = ColorUtilsCompanion + 107;
                    IsEnabledMessageCompanion = i6 % 128;
                    int i7 = i6 % 2;
                    textView2.setText(item.get(1));
                }
                this.view.setEnabled(false);
                this.view.setOnClickListener(null);
                int i8 = IsEnabledMessageCompanion + 123;
                ColorUtilsCompanion = i8 % 128;
                if (i8 % 2 == 0) {
                    int i9 = 92 / 0;
                }
            }

            public final View getView() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 27;
                int i3 = i2 % 128;
                ColorUtilsCompanion = i3;
                int i4 = i2 % 2;
                View view = this.view;
                int i5 = i3 + 83;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return view;
                }
                throw null;
            }
        }

        public final int getStyle() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 113;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            int i5 = this.style;
            int i6 = i2 + 83;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            return i5;
        }

        public final List<List<String>> getPlusData() {
            int i = 2 % 2;
            int i2 = FlutterError + 91;
            int i3 = i2 % 128;
            ColorUtils = i3;
            Object obj = null;
            if (i2 % 2 == 0) {
                throw null;
            }
            List<List<String>> list = this.plusData;
            int i4 = i3 + 83;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                return list;
            }
            obj.hashCode();
            throw null;
        }

        public final int getLayout() {
            int i;
            int i2 = 2 % 2;
            int i3 = FlutterError + 95;
            int i4 = i3 % 128;
            ColorUtils = i4;
            if (i3 % 2 == 0) {
                i = this.layout;
                int i5 = 61 / 0;
            } else {
                i = this.layout;
            }
            int i6 = i4 + 31;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            return i;
        }

        static {
            int i = IsEnabledMessageCompanion + 81;
            ColorUtilsCompanion = i % 128;
            if (i % 2 == 0) {
                throw null;
            }
        }
    }

    public final void bindView(SimpleVO model, ProductDetailPreviewHolder holder, boolean isHidden, int position) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(model, "");
        Intrinsics.checkNotNullParameter(holder, "");
        Object objConvertValue = new ObjectMapper().convertValue(model.getValue(), (Class<Object>) ProductDetailPreviewVO.class);
        if (objConvertValue == null) {
            throw new NullPointerException("null cannot be cast to non-null type br.com.xp.dynamic.data.model.ProductDetailPreviewVO");
        }
        ProductDetailPreviewVO productDetailPreviewVO = (ProductDetailPreviewVO) objConvertValue;
        holder.getBinding().ColorUtilsCompanion.setText(productDetailPreviewVO.getTitle());
        holder.getBinding().FlutterError.setProgress(productDetailPreviewVO.getPercentage());
        holder.getBinding().FlutterError.setColor(br.com.xp.dynamic.R.color.ToggleMessageCompanion);
        AdditionalDataAdapter additionalDataAdapter = new AdditionalDataAdapter(productDetailPreviewVO.getAdditionalData(), 0, br.com.xp.dynamic.R.layout.IsEnabledMessageCompanion);
        holder.getBinding().IsEnabledMessage.setAdapter(additionalDataAdapter);
        holder.getBinding().IsEnabledMessage.setLayoutManager(new LinearLayoutManager(this.context));
        additionalDataAdapter.notifyDataSetChanged();
        int i2 = FlutterError + 99;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Context getContext() {
        Context context;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 43;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            context = this.context;
            int i4 = 64 / 0;
        } else {
            context = this.context;
        }
        int i5 = i2 + 1;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return context;
    }
}
