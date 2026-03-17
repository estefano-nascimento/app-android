package br.com.xp.dynamic.presentation.adapter.renderers;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.dynamic.component.XPDynamicDownloadItemView;
import br.com.xp.dynamic.data.model.SimpleVO;
import br.com.xp.dynamic.domain.DynamicComponent;
import com.dynatrace.android.callback.Callback;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b&\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ/\u0010\u0013\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0004\u001a\u00020\u00038\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/BaseDownloadItemLigthRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/ViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/DownloadItemViewHolder;", "Landroid/content/Context;", "context", "Lbr/com/xp/dynamic/domain/DynamicComponent;", "dynamicComponent", "Lbr/com/xp/dynamic/presentation/adapter/renderers/DynamicDownloadItemClickListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "<init>", "(Landroid/content/Context;Lbr/com/xp/dynamic/domain/DynamicComponent;Lbr/com/xp/dynamic/presentation/adapter/renderers/DynamicDownloadItemClickListener;)V", "Lbr/com/xp/dynamic/data/model/SimpleVO;", "model", "holder", "", "isHidden", "", "position", "", "bindView", "(Lbr/com/xp/dynamic/data/model/SimpleVO;Lbr/com/xp/dynamic/presentation/adapter/renderers/DownloadItemViewHolder;ZI)V", "Landroid/view/ViewGroup;", "parent", "createViewHolder", "(Landroid/view/ViewGroup;)Lbr/com/xp/dynamic/presentation/adapter/renderers/DownloadItemViewHolder;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/DynamicDownloadItemClickListener;", "getListener", "()Lbr/com/xp/dynamic/presentation/adapter/renderers/DynamicDownloadItemClickListener;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class BaseDownloadItemLigthRenderer extends ViewRenderer<DownloadItemViewHolder> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final Context context;
    private final DynamicDownloadItemClickListener listener;

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public /* bridge */ /* synthetic */ void bindView(SimpleVO simpleVO, RecyclerView.ViewHolder viewHolder, boolean z, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 33;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        bindView(simpleVO, (DownloadItemViewHolder) viewHolder, z, i);
        if (i4 != 0) {
            throw null;
        }
        int i5 = ColorUtilsCompanion + 59;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 37 / 0;
        }
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public /* bridge */ /* synthetic */ RecyclerView.ViewHolder createViewHolder(ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ColorUtils + 35;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        DownloadItemViewHolder downloadItemViewHolderCreateViewHolder = createViewHolder(viewGroup);
        if (i3 != 0) {
            int i4 = 83 / 0;
        }
        return downloadItemViewHolderCreateViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseDownloadItemLigthRenderer(Context context, DynamicComponent dynamicComponent, DynamicDownloadItemClickListener dynamicDownloadItemClickListener) {
        super(dynamicComponent.getType());
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(dynamicComponent, "");
        Intrinsics.checkNotNullParameter(dynamicDownloadItemClickListener, "");
        this.context = context;
        this.listener = dynamicDownloadItemClickListener;
    }

    private static final void bindView$lambda$0(BaseDownloadItemLigthRenderer baseDownloadItemLigthRenderer, SimpleVO simpleVO, View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 9;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(baseDownloadItemLigthRenderer, "");
            Intrinsics.checkNotNullParameter(simpleVO, "");
            baseDownloadItemLigthRenderer.listener.onDynamicDownloadItemClick(simpleVO);
            throw null;
        }
        Intrinsics.checkNotNullParameter(baseDownloadItemLigthRenderer, "");
        Intrinsics.checkNotNullParameter(simpleVO, "");
        baseDownloadItemLigthRenderer.listener.onDynamicDownloadItemClick(simpleVO);
        int i3 = ColorUtilsCompanion + 77;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public DownloadItemViewHolder createViewHolder(ViewGroup parent) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(parent, "");
        DownloadItemViewHolder downloadItemViewHolder = new DownloadItemViewHolder(new XPDynamicDownloadItemView(this.context, null));
        int i2 = ColorUtilsCompanion + 111;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 63 / 0;
        }
        return downloadItemViewHolder;
    }

    public void bindView(final SimpleVO model, DownloadItemViewHolder holder, boolean isHidden, int position) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(model, "");
        Intrinsics.checkNotNullParameter(holder, "");
        holder.getItemDynamic().setSimpleVO(model);
        holder.getItemDynamic().setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.dynamic.presentation.adapter.renderers.BaseDownloadItemLigthRenderer$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 105;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                BaseDownloadItemLigthRenderer.$r8$lambda$pmibF9fNnKGWm7_5IVJB4xphLGg(this.f$0, model, view);
                int i5 = ColorUtilsCompanion + 19;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        BaseDownloadItemLigthRenderer baseDownloadItemLigthRenderer = this;
        if (!isHidden) {
            baseDownloadItemLigthRenderer.show();
            return;
        }
        int i2 = ColorUtilsCompanion + 103;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        baseDownloadItemLigthRenderer.hide();
        int i4 = ColorUtils + 65;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 43 / 0;
        }
    }

    public final DynamicDownloadItemClickListener getListener() {
        int i = 2 % 2;
        int i2 = ColorUtils + 49;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.listener;
        }
        throw null;
    }

    public final Context getContext() {
        int i = 2 % 2;
        int i2 = ColorUtils + 123;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        Context context = this.context;
        int i5 = i3 + 43;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return context;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX INFO: renamed from: instrumented$0$bindView$-Lbr-com-xp-dynamic-data-model-SimpleVO-Lbr-com-xp-dynamic-presentation-adapter-renderers-DownloadItemViewHolder-ZI-V, reason: not valid java name */
    private static /* synthetic */ void m166xed65ad4d(BaseDownloadItemLigthRenderer baseDownloadItemLigthRenderer, SimpleVO simpleVO, View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 9;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            bindView$lambda$0(baseDownloadItemLigthRenderer, simpleVO, view);
            Callback.onClick_exit();
            int i4 = ColorUtils + 111;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                throw null;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public static /* synthetic */ void $r8$lambda$pmibF9fNnKGWm7_5IVJB4xphLGg(BaseDownloadItemLigthRenderer baseDownloadItemLigthRenderer, SimpleVO simpleVO, View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 3;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        m166xed65ad4d(baseDownloadItemLigthRenderer, simpleVO, view);
        if (i3 == 0) {
            int i4 = 31 / 0;
        }
    }
}
