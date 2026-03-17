package br.com.xp.dynamic.presentation.adapter.renderers;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.dynamic.component.XPDynamicUnderButtonDark;
import br.com.xp.dynamic.domain.DynamicComponent;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/UnderlineButtonDarkRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/BaseUnderlineButtonRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/UnderlineButtonClickListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "<init>", "(Lbr/com/xp/dynamic/presentation/adapter/renderers/UnderlineButtonClickListener;)V", "Landroid/view/ViewGroup;", "parent", "Lbr/com/xp/dynamic/presentation/adapter/renderers/UnderlineButtonDarkViewHolder;", "createViewHolder", "(Landroid/view/ViewGroup;)Lbr/com/xp/dynamic/presentation/adapter/renderers/UnderlineButtonDarkViewHolder;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class UnderlineButtonDarkRenderer extends BaseUnderlineButtonRenderer {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* bridge */ /* synthetic */ RecyclerView.ViewHolder createViewHolder(ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 103;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        UnderlineButtonDarkViewHolder underlineButtonDarkViewHolderCreateViewHolder = createViewHolder(viewGroup);
        int i4 = IsEnabledMessageCompanion + 115;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 0 / 0;
        }
        return underlineButtonDarkViewHolderCreateViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnderlineButtonDarkRenderer(UnderlineButtonClickListener underlineButtonClickListener) {
        super(DynamicComponent.UNDERLINEBUTTON, underlineButtonClickListener);
        Intrinsics.checkNotNullParameter(underlineButtonClickListener, "");
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final UnderlineButtonDarkViewHolder createViewHolder(ViewGroup parent) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(parent, "");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        UnderlineButtonDarkViewHolder underlineButtonDarkViewHolder = new UnderlineButtonDarkViewHolder(new XPDynamicUnderButtonDark(context, null));
        int i2 = IsEnabledMessageCompanion + 77;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return underlineButtonDarkViewHolder;
    }
}
