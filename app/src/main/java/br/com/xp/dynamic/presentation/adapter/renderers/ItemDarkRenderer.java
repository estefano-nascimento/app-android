package br.com.xp.dynamic.presentation.adapter.renderers;

import android.content.Context;
import br.com.xp.dynamic.domain.DynamicComponent;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/ItemDarkRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/BaseItemRenderer;", "Landroid/content/Context;", "context", "Lbr/com/xp/dynamic/domain/DynamicComponent;", "dynamicComponent", "Lbr/com/xp/dynamic/presentation/adapter/renderers/DynamicItemClickListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "<init>", "(Landroid/content/Context;Lbr/com/xp/dynamic/domain/DynamicComponent;Lbr/com/xp/dynamic/presentation/adapter/renderers/DynamicItemClickListener;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ItemDarkRenderer extends BaseItemRenderer {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ItemDarkRenderer(Context context, DynamicComponent dynamicComponent, DynamicItemClickListener dynamicItemClickListener) {
        super(context, dynamicComponent, dynamicItemClickListener);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(dynamicComponent, "");
        Intrinsics.checkNotNullParameter(dynamicItemClickListener, "");
    }
}
