package br.com.xp.dynamic.component;

import android.content.Context;
import android.widget.RelativeLayout;
import br.com.xp.dynamic.data.model.StackItemVO;
import br.com.xp.dynamic.databinding.ViewDynamicStatisticsDetailBinding;
import br.com.xp.shared.extensions.ContextExtensionKt;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\n\u0010\u000bR\u0016\u0010\r\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u000f"}, d2 = {"Lbr/com/xp/dynamic/component/XPDynamicStatisticDetailView;", "Landroid/widget/RelativeLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "Lbr/com/xp/dynamic/data/model/StackItemVO;", "stacks", "", "bind", "(Ljava/util/List;)V", "Lbr/com/xp/dynamic/databinding/ViewDynamicStatisticsDetailBinding;", "binding", "Lbr/com/xp/dynamic/databinding/ViewDynamicStatisticsDetailBinding;", "Ljava/util/List;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPDynamicStatisticDetailView extends RelativeLayout {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private ViewDynamicStatisticsDetailBinding binding;
    private List<StackItemVO> stacks;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPDynamicStatisticDetailView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "");
        this.stacks = CollectionsKt.emptyList();
        ViewDynamicStatisticsDetailBinding viewDynamicStatisticsDetailBindingColorUtilsCompanion = ViewDynamicStatisticsDetailBinding.ColorUtilsCompanion(ContextExtensionKt.ColorUtils(context));
        this.binding = viewDynamicStatisticsDetailBindingColorUtilsCompanion;
        addView(viewDynamicStatisticsDetailBindingColorUtilsCompanion.IsEnabledMessageCompanion());
    }

    public final void bind(List<StackItemVO> stacks) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stacks, "");
        if (Intrinsics.areEqual(stacks, this.stacks)) {
            return;
        }
        this.binding.FlutterError.removeAllViews();
        Iterator<T> it = stacks.iterator();
        int i2 = 0;
        while (!(!it.hasNext())) {
            int i3 = IsEnabledMessageCompanion + 117;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            Object next = it.next();
            Object obj = null;
            if (i2 < 0) {
                int i5 = FlutterError + 15;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    CollectionsKt.throwIndexOverflow();
                    obj.hashCode();
                    throw null;
                }
                CollectionsKt.throwIndexOverflow();
            }
            StackItemVO stackItemVO = (StackItemVO) next;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "");
            XPDynamicStackItemView xPDynamicStackItemView = new XPDynamicStackItemView(context, null);
            xPDynamicStackItemView.getBinding().ColorUtils.setText(stackItemVO.getTitle());
            xPDynamicStackItemView.getBinding().IsEnabledMessage.setText(stackItemVO.getValue());
            if (i2 == CollectionsKt.getLastIndex(stacks)) {
                xPDynamicStackItemView.getBinding().FlutterError.setVisibility(8);
            }
            this.binding.FlutterError.addView(xPDynamicStackItemView);
            i2++;
        }
    }
}
