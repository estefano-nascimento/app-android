package br.com.xp.dynamic.presentation.adapter.renderers;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.dynamic.data.model.SimpleVO;
import br.com.xp.dynamic.domain.DynamicComponent;
import com.dynatrace.android.callback.Callback;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b&\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ/\u0010\u0013\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00038\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/DownloadBaseUnderlineButtonRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/ViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/DownloadUnderlineButtonViewHolder;", "Landroid/content/Context;", "context", "Lbr/com/xp/dynamic/domain/DynamicComponent;", "dynamicComponent", "Lbr/com/xp/dynamic/presentation/adapter/renderers/UnderlineButtonClickListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "<init>", "(Landroid/content/Context;Lbr/com/xp/dynamic/domain/DynamicComponent;Lbr/com/xp/dynamic/presentation/adapter/renderers/UnderlineButtonClickListener;)V", "Lbr/com/xp/dynamic/data/model/SimpleVO;", "model", "holder", "", "isHidden", "", "position", "", "bindView", "(Lbr/com/xp/dynamic/data/model/SimpleVO;Lbr/com/xp/dynamic/presentation/adapter/renderers/DownloadUnderlineButtonViewHolder;ZI)V", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/UnderlineButtonClickListener;", "getListener", "()Lbr/com/xp/dynamic/presentation/adapter/renderers/UnderlineButtonClickListener;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class DownloadBaseUnderlineButtonRenderer extends ViewRenderer<DownloadUnderlineButtonViewHolder> {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final Context context;
    private final UnderlineButtonClickListener listener;

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public /* synthetic */ void bindView(SimpleVO simpleVO, RecyclerView.ViewHolder viewHolder, boolean z, int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 103;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        Object obj = null;
        bindView(simpleVO, (DownloadUnderlineButtonViewHolder) viewHolder, z, i);
        if (i4 != 0) {
            obj.hashCode();
            throw null;
        }
        int i5 = ColorUtilsCompanion + 15;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DownloadBaseUnderlineButtonRenderer(Context context, DynamicComponent dynamicComponent, UnderlineButtonClickListener underlineButtonClickListener) {
        super(dynamicComponent.getType());
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(dynamicComponent, "");
        Intrinsics.checkNotNullParameter(underlineButtonClickListener, "");
        this.context = context;
        this.listener = underlineButtonClickListener;
    }

    private static final void bindView$lambda$0(DownloadBaseUnderlineButtonRenderer downloadBaseUnderlineButtonRenderer, SimpleVO simpleVO, View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 11;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(downloadBaseUnderlineButtonRenderer, "");
            Intrinsics.checkNotNullParameter(simpleVO, "");
            downloadBaseUnderlineButtonRenderer.listener.onUnderlineButtonClickListener(simpleVO);
            int i3 = 1 / 0;
        } else {
            Intrinsics.checkNotNullParameter(downloadBaseUnderlineButtonRenderer, "");
            Intrinsics.checkNotNullParameter(simpleVO, "");
            downloadBaseUnderlineButtonRenderer.listener.onUnderlineButtonClickListener(simpleVO);
        }
        int i4 = FlutterError + 111;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public void bindView(final SimpleVO model, DownloadUnderlineButtonViewHolder holder, boolean isHidden, int position) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(model, "");
        Intrinsics.checkNotNullParameter(holder, "");
        holder.getDownloadUnderButton().setSimpleVO(model);
        holder.getDownloadUnderButton().setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.dynamic.presentation.adapter.renderers.DownloadBaseUnderlineButtonRenderer$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 7;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                DownloadBaseUnderlineButtonRenderer.$r8$lambda$LBhgWSpQiPBuES4mlukYz5w1rZc(this.f$0, model, view);
                int i5 = IsEnabledMessageCompanion + 25;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        DownloadBaseUnderlineButtonRenderer downloadBaseUnderlineButtonRenderer = this;
        if (!isHidden) {
            downloadBaseUnderlineButtonRenderer.show();
            return;
        }
        int i2 = ColorUtilsCompanion + 35;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            downloadBaseUnderlineButtonRenderer.hide();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        downloadBaseUnderlineButtonRenderer.hide();
        int i3 = FlutterError + 121;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 25 / 0;
        }
    }

    public final UnderlineButtonClickListener getListener() {
        int i = 2 % 2;
        int i2 = FlutterError + 99;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.listener;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Context getContext() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 31;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        Context context = this.context;
        int i5 = i3 + 1;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return context;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX INFO: renamed from: instrumented$0$bindView$-Lbr-com-xp-dynamic-data-model-SimpleVO-Lbr-com-xp-dynamic-presentation-adapter-renderers-DownloadUnderlineButtonViewHolder-ZI-V, reason: not valid java name */
    private static /* synthetic */ void m173x6635784a(DownloadBaseUnderlineButtonRenderer downloadBaseUnderlineButtonRenderer, SimpleVO simpleVO, View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 51;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                bindView$lambda$0(downloadBaseUnderlineButtonRenderer, simpleVO, view);
                Callback.onClick_exit();
                throw null;
            }
            bindView$lambda$0(downloadBaseUnderlineButtonRenderer, simpleVO, view);
            Callback.onClick_exit();
            int i4 = FlutterError + 21;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public static /* synthetic */ void $r8$lambda$LBhgWSpQiPBuES4mlukYz5w1rZc(DownloadBaseUnderlineButtonRenderer downloadBaseUnderlineButtonRenderer, SimpleVO simpleVO, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 57;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        m173x6635784a(downloadBaseUnderlineButtonRenderer, simpleVO, view);
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
