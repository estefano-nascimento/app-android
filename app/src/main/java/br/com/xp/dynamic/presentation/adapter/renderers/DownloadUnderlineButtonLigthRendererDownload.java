package br.com.xp.dynamic.presentation.adapter.renderers;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.dynamic.component.XPDynamicDownloadUnderButton;
import br.com.xp.dynamic.domain.DynamicComponent;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000e"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/DownloadUnderlineButtonLigthRendererDownload;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/DownloadBaseUnderlineButtonRenderer;", "Landroid/content/Context;", "context", "Lbr/com/xp/dynamic/domain/DynamicComponent;", "dynamicComponent", "Lbr/com/xp/dynamic/presentation/adapter/renderers/UnderlineButtonClickListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "<init>", "(Landroid/content/Context;Lbr/com/xp/dynamic/domain/DynamicComponent;Lbr/com/xp/dynamic/presentation/adapter/renderers/UnderlineButtonClickListener;)V", "Landroid/view/ViewGroup;", "parent", "Lbr/com/xp/dynamic/presentation/adapter/renderers/DownloadUnderlineButtonViewHolder;", "createViewHolder", "(Landroid/view/ViewGroup;)Lbr/com/xp/dynamic/presentation/adapter/renderers/DownloadUnderlineButtonViewHolder;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DownloadUnderlineButtonLigthRendererDownload extends DownloadBaseUnderlineButtonRenderer {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* synthetic */ RecyclerView.ViewHolder createViewHolder(ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = FlutterError + 27;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        DownloadUnderlineButtonViewHolder downloadUnderlineButtonViewHolderCreateViewHolder = createViewHolder(viewGroup);
        if (i3 != 0) {
            return downloadUnderlineButtonViewHolderCreateViewHolder;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DownloadUnderlineButtonLigthRendererDownload(Context context, DynamicComponent dynamicComponent, UnderlineButtonClickListener underlineButtonClickListener) {
        super(context, dynamicComponent, underlineButtonClickListener);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(dynamicComponent, "");
        Intrinsics.checkNotNullParameter(underlineButtonClickListener, "");
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final DownloadUnderlineButtonViewHolder createViewHolder(ViewGroup parent) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(parent, "");
        DownloadUnderlineButtonViewHolder downloadUnderlineButtonViewHolder = new DownloadUnderlineButtonViewHolder(new XPDynamicDownloadUnderButton(getContext(), null));
        int i2 = FlutterError + 37;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return downloadUnderlineButtonViewHolder;
    }
}
