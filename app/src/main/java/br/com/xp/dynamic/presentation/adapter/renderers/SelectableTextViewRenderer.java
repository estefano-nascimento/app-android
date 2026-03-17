package br.com.xp.dynamic.presentation.adapter.renderers;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.dynamic.component.XPDynamicSelectableTextView;
import br.com.xp.dynamic.data.model.OptionFilterVO;
import br.com.xp.dynamic.data.model.SimpleVO;
import br.com.xp.dynamic.domain.DynamicComponent;
import com.dynatrace.android.callback.Callback;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001&B#\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ/\u0010\u0013\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0004\u001a\u00020\u00038\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00020#8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b$\u0010%"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/SelectableTextViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/ViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/SelectableViewHolder;", "Landroid/content/Context;", "context", "Lbr/com/xp/dynamic/domain/DynamicComponent;", "dynamicComponent", "Lbr/com/xp/dynamic/presentation/adapter/renderers/SelectableTextViewRenderer$TextSelectedListener;", "textSelectedListener", "<init>", "(Landroid/content/Context;Lbr/com/xp/dynamic/domain/DynamicComponent;Lbr/com/xp/dynamic/presentation/adapter/renderers/SelectableTextViewRenderer$TextSelectedListener;)V", "Lbr/com/xp/dynamic/data/model/SimpleVO;", "model", "holder", "", "isHidden", "", "position", "", "bindView", "(Lbr/com/xp/dynamic/data/model/SimpleVO;Lbr/com/xp/dynamic/presentation/adapter/renderers/SelectableViewHolder;ZI)V", "dismissProgress", "(Lbr/com/xp/dynamic/presentation/adapter/renderers/SelectableViewHolder;)V", "Landroid/view/ViewGroup;", "parent", "createViewHolder", "(Landroid/view/ViewGroup;)Lbr/com/xp/dynamic/presentation/adapter/renderers/SelectableViewHolder;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/SelectableTextViewRenderer$TextSelectedListener;", "getTextSelectedListener", "()Lbr/com/xp/dynamic/presentation/adapter/renderers/SelectableTextViewRenderer$TextSelectedListener;", "setTextSelectedListener", "(Lbr/com/xp/dynamic/presentation/adapter/renderers/SelectableTextViewRenderer$TextSelectedListener;)V", "Ljava/util/ArrayList;", "holders", "Ljava/util/ArrayList;", "TextSelectedListener"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SelectableTextViewRenderer extends ViewRenderer<SelectableViewHolder> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final Context context;
    private final ArrayList<SelectableViewHolder> holders;
    private TextSelectedListener textSelectedListener;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/SelectableTextViewRenderer$TextSelectedListener;", "", "Lbr/com/xp/dynamic/data/model/OptionFilterVO;", "optionsFilterVO", "", "onTextSelected", "(Lbr/com/xp/dynamic/data/model/OptionFilterVO;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface TextSelectedListener {
        void onTextSelected(OptionFilterVO optionsFilterVO);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SelectableTextViewRenderer(Context context, DynamicComponent dynamicComponent, TextSelectedListener textSelectedListener, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 4) != 0) {
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 33;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 125;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
            textSelectedListener = null;
        }
        this(context, dynamicComponent, textSelectedListener);
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* bridge */ /* synthetic */ void bindView(SimpleVO simpleVO, RecyclerView.ViewHolder viewHolder, boolean z, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 71;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        bindView(simpleVO, (SelectableViewHolder) viewHolder, z, i);
        int i5 = IsEnabledMessageCompanion + 91;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* bridge */ /* synthetic */ RecyclerView.ViewHolder createViewHolder(ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 115;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        SelectableViewHolder selectableViewHolderCreateViewHolder = createViewHolder(viewGroup);
        int i4 = ColorUtils + 11;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 31 / 0;
        }
        return selectableViewHolderCreateViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelectableTextViewRenderer(Context context, DynamicComponent dynamicComponent, TextSelectedListener textSelectedListener) {
        super(dynamicComponent.getType());
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(dynamicComponent, "");
        this.context = context;
        this.textSelectedListener = textSelectedListener;
        this.holders = new ArrayList<>();
    }

    private static final void bindView$lambda$0(SelectableTextViewRenderer selectableTextViewRenderer, OptionFilterVO optionFilterVO, SelectableViewHolder selectableViewHolder, View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 41;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(selectableTextViewRenderer, "");
        Intrinsics.checkNotNullParameter(optionFilterVO, "");
        Intrinsics.checkNotNullParameter(selectableViewHolder, "");
        TextSelectedListener textSelectedListener = selectableTextViewRenderer.textSelectedListener;
        if (textSelectedListener != null) {
            textSelectedListener.onTextSelected(optionFilterVO);
            int i4 = IsEnabledMessageCompanion + 27;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
        }
        selectableViewHolder.getItem().setLoading(true);
        selectableViewHolder.getItem().showProgress();
    }

    private final void dismissProgress(SelectableViewHolder holder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 101;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        if (!(!holder.getItem().isSelected())) {
            int i4 = ColorUtils + 97;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            holder.getItem().dismissProgress();
        }
        int i6 = IsEnabledMessageCompanion + 61;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final SelectableViewHolder createViewHolder(ViewGroup parent) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(parent, "");
        SelectableViewHolder selectableViewHolder = new SelectableViewHolder(new XPDynamicSelectableTextView(this.context, null));
        int i2 = IsEnabledMessageCompanion + 1;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return selectableViewHolder;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void bindView(br.com.xp.dynamic.data.model.SimpleVO r4, final br.com.xp.dynamic.presentation.adapter.renderers.SelectableViewHolder r5, boolean r6, int r7) {
        /*
            r3 = this;
            r6 = 2
            int r7 = r6 % r6
            java.lang.String r7 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r7)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r7)
            com.fasterxml.jackson.databind.ObjectMapper r0 = new com.fasterxml.jackson.databind.ObjectMapper
            r0.<init>()
            java.lang.Class<br.com.xp.dynamic.data.model.OptionFilterVO> r1 = br.com.xp.dynamic.data.model.OptionFilterVO.class
            java.lang.Object r4 = r0.convertValue(r4, r1)
            if (r4 == 0) goto L92
            int r0 = br.com.xp.dynamic.presentation.adapter.renderers.SelectableTextViewRenderer.ColorUtils
            int r0 = r0 + 83
            int r1 = r0 % 128
            br.com.xp.dynamic.presentation.adapter.renderers.SelectableTextViewRenderer.IsEnabledMessageCompanion = r1
            int r0 = r0 % r6
            r1 = 0
            br.com.xp.dynamic.data.model.OptionFilterVO r4 = (br.com.xp.dynamic.data.model.OptionFilterVO) r4
            if (r0 != 0) goto L88
            br.com.xp.dynamic.component.XPDynamicSelectableTextView r0 = r5.getItem()
            java.lang.String r2 = r4.getTitle()
            if (r2 != 0) goto L31
            goto L32
        L31:
            r7 = r2
        L32:
            r0.setText(r7)
            br.com.xp.dynamic.component.XPDynamicSelectableTextView r7 = r5.getItem()
            br.com.xp.dynamic.presentation.adapter.renderers.SelectableTextViewRenderer$$ExternalSyntheticLambda0 r0 = new br.com.xp.dynamic.presentation.adapter.renderers.SelectableTextViewRenderer$$ExternalSyntheticLambda0
            r0.<init>()
            r7.setOnClickListener(r0)
            br.com.xp.dynamic.component.XPDynamicSelectableTextView r7 = r5.getItem()
            java.lang.Boolean r0 = r4.getSelected()
            if (r0 == 0) goto L63
            int r0 = br.com.xp.dynamic.presentation.adapter.renderers.SelectableTextViewRenderer.IsEnabledMessageCompanion
            int r0 = r0 + 107
            int r2 = r0 % 128
            br.com.xp.dynamic.presentation.adapter.renderers.SelectableTextViewRenderer.ColorUtils = r2
            int r0 = r0 % r6
            java.lang.Boolean r4 = r4.getSelected()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            boolean r4 = r4.booleanValue()
            if (r4 == 0) goto L63
            r4 = 1
            goto L6d
        L63:
            int r4 = br.com.xp.dynamic.presentation.adapter.renderers.SelectableTextViewRenderer.ColorUtils
            int r4 = r4 + 79
            int r0 = r4 % 128
            br.com.xp.dynamic.presentation.adapter.renderers.SelectableTextViewRenderer.IsEnabledMessageCompanion = r0
            int r4 = r4 % r6
            r4 = 0
        L6d:
            r7.setSelected(r4)
            java.util.ArrayList<br.com.xp.dynamic.presentation.adapter.renderers.SelectableViewHolder> r4 = r3.holders
            r4.add(r5)
            r3.dismissProgress(r5)
            int r4 = br.com.xp.dynamic.presentation.adapter.renderers.SelectableTextViewRenderer.IsEnabledMessageCompanion
            int r4 = r4 + 87
            int r5 = r4 % 128
            br.com.xp.dynamic.presentation.adapter.renderers.SelectableTextViewRenderer.ColorUtils = r5
            int r4 = r4 % r6
            if (r4 == 0) goto L84
            return
        L84:
            r1.hashCode()
            throw r1
        L88:
            r5.getItem()
            r4.getTitle()
            r1.hashCode()
            throw r1
        L92:
            java.lang.NullPointerException r4 = new java.lang.NullPointerException
            java.lang.String r5 = "null cannot be cast to non-null type br.com.xp.dynamic.data.model.OptionFilterVO"
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.dynamic.presentation.adapter.renderers.SelectableTextViewRenderer.bindView(br.com.xp.dynamic.data.model.SimpleVO, br.com.xp.dynamic.presentation.adapter.renderers.SelectableViewHolder, boolean, int):void");
    }

    public final void setTextSelectedListener(TextSelectedListener textSelectedListener) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 9;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        this.textSelectedListener = textSelectedListener;
        if (i3 == 0) {
            throw null;
        }
    }

    public final TextSelectedListener getTextSelectedListener() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 7;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        TextSelectedListener textSelectedListener = this.textSelectedListener;
        int i4 = i3 + 91;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return textSelectedListener;
        }
        throw null;
    }

    public final Context getContext() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 37;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Context context = this.context;
        int i5 = i2 + 67;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 38 / 0;
        }
        return context;
    }

    /* JADX INFO: renamed from: instrumented$0$bindView$-Lbr-com-xp-dynamic-data-model-SimpleVO-Lbr-com-xp-dynamic-presentation-adapter-renderers-SelectableViewHolder-ZI-V, reason: not valid java name */
    private static /* synthetic */ void m191x597d2852(SelectableTextViewRenderer selectableTextViewRenderer, OptionFilterVO optionFilterVO, SelectableViewHolder selectableViewHolder, View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 81;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            bindView$lambda$0(selectableTextViewRenderer, optionFilterVO, selectableViewHolder, view);
            Callback.onClick_exit();
            int i4 = IsEnabledMessageCompanion + 41;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public static /* synthetic */ void $r8$lambda$W2aqSSJQJF12DWCB4RIvnVFvffo(SelectableTextViewRenderer selectableTextViewRenderer, OptionFilterVO optionFilterVO, SelectableViewHolder selectableViewHolder, View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 123;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        m191x597d2852(selectableTextViewRenderer, optionFilterVO, selectableViewHolder, view);
        if (i3 != 0) {
            throw null;
        }
        int i4 = IsEnabledMessageCompanion + 113;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }
}
