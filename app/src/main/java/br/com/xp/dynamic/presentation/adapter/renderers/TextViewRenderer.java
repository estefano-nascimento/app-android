package br.com.xp.dynamic.presentation.adapter.renderers;

import android.content.Context;
import android.content.res.Resources;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.dynamic.component.XPDynamicTextView;
import br.com.xp.dynamic.data.model.SimpleVO;
import br.com.xp.dynamic.databinding.ViewDynamicTextBinding;
import br.com.xp.dynamic.domain.DynamicComponent;
import br.com.xp.shared.extensions.ContextExtensionKt;
import br.com.xp.shared.extensions.KotlinExtensionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ/\u0010\u0011\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00038\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/TextViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/ViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/TextViewHolder;", "Landroid/content/Context;", "context", "Lbr/com/xp/dynamic/domain/DynamicComponent;", "dynamicComponent", "<init>", "(Landroid/content/Context;Lbr/com/xp/dynamic/domain/DynamicComponent;)V", "Lbr/com/xp/dynamic/data/model/SimpleVO;", "model", "holder", "", "isHidden", "", "position", "", "bindView", "(Lbr/com/xp/dynamic/data/model/SimpleVO;Lbr/com/xp/dynamic/presentation/adapter/renderers/TextViewHolder;ZI)V", "Landroid/view/ViewGroup;", "parent", "createViewHolder", "(Landroid/view/ViewGroup;)Lbr/com/xp/dynamic/presentation/adapter/renderers/TextViewHolder;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lbr/com/xp/dynamic/domain/DynamicComponent;", "getDynamicComponent", "()Lbr/com/xp/dynamic/domain/DynamicComponent;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TextViewRenderer extends ViewRenderer<TextViewHolder> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final Context context;
    private final DynamicComponent dynamicComponent;

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* synthetic */ void bindView(SimpleVO simpleVO, RecyclerView.ViewHolder viewHolder, boolean z, int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 47;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        bindView(simpleVO, (TextViewHolder) viewHolder, z, i);
        if (i4 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i5 = ColorUtils + 115;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* bridge */ /* synthetic */ RecyclerView.ViewHolder createViewHolder(ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ColorUtils + 71;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        TextViewHolder textViewHolderCreateViewHolder = createViewHolder(viewGroup);
        int i4 = ColorUtils + 123;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 85 / 0;
        }
        return textViewHolderCreateViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextViewRenderer(Context context, DynamicComponent dynamicComponent) {
        super(dynamicComponent.getType());
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(dynamicComponent, "");
        this.context = context;
        this.dynamicComponent = dynamicComponent;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final TextViewHolder createViewHolder(ViewGroup parent) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(parent, "");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        ViewDynamicTextBinding viewDynamicTextBindingColorUtilsCompanion = ViewDynamicTextBinding.ColorUtilsCompanion(ContextExtensionKt.ColorUtils(context));
        Intrinsics.checkNotNullExpressionValue(viewDynamicTextBindingColorUtilsCompanion, "");
        TextViewHolder textViewHolder = new TextViewHolder(viewDynamicTextBindingColorUtilsCompanion);
        int i2 = ColorUtils + 55;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return textViewHolder;
    }

    public final void bindView(SimpleVO model, TextViewHolder holder, boolean isHidden, int position) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(model, "");
        Intrinsics.checkNotNullParameter(holder, "");
        holder.getBinding().IsEnabledMessageCompanion.setSimpleVO(model);
        XPDynamicTextView xPDynamicTextView = holder.getBinding().IsEnabledMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(xPDynamicTextView, "");
        KotlinExtensionsKt.ColorUtilsCompanion(xPDynamicTextView, this.context, this.dynamicComponent.getTextStyle());
        Integer color = this.dynamicComponent.getColor();
        if (color != null) {
            int iIntValue = color.intValue();
            XPDynamicTextView xPDynamicTextView2 = holder.getBinding().IsEnabledMessageCompanion;
            Resources resources = this.context.getResources();
            Intrinsics.checkNotNullExpressionValue(resources, "");
            xPDynamicTextView2.setTextColor(KotlinExtensionsKt.IsEnabledMessageCompanion(resources, iIntValue, null));
            int i2 = FlutterError + 53;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
        }
        TextViewRenderer textViewRenderer = this;
        if (isHidden) {
            textViewRenderer.hide();
            return;
        }
        textViewRenderer.show();
        int i4 = FlutterError + 19;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    public final DynamicComponent getDynamicComponent() {
        int i = 2 % 2;
        int i2 = ColorUtils + 69;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.dynamicComponent;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Context getContext() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 47;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        Context context = this.context;
        int i5 = i2 + 87;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return context;
    }
}
