package br.com.xp.dynamic.component;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import br.com.xp.components.CopyableListener;
import br.com.xp.dynamic.data.model.HomeTedVO;
import br.com.xp.dynamic.databinding.ViewHomeTedBinding;
import br.com.xp.shared.extensions.ContextExtensionKt;
import br.com.xp.shared.extensions.KotlinExtensionsKt;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeConstructor;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR$\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0015\u001a\u00020\u00148\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016"}, d2 = {"Lbr/com/xp/dynamic/component/XPDynamicHomeTedView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lbr/com/xp/dynamic/data/model/HomeTedVO;", "model", "", "setHomeTedVO", "(Lbr/com/xp/dynamic/data/model/HomeTedVO;)V", "Lbr/com/xp/dynamic/component/TedItemCopyedListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lbr/com/xp/dynamic/component/TedItemCopyedListener;", "getListener", "()Lbr/com/xp/dynamic/component/TedItemCopyedListener;", "setListener", "(Lbr/com/xp/dynamic/component/TedItemCopyedListener;)V", "Lbr/com/xp/dynamic/databinding/ViewHomeTedBinding;", "binding", "Lbr/com/xp/dynamic/databinding/ViewHomeTedBinding;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPDynamicHomeTedView extends LinearLayout {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private ViewHomeTedBinding binding;
    private TedItemCopyedListener listener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPDynamicHomeTedView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        ViewHomeTedBinding viewHomeTedBindingIsEnabledMessageCompanion = ViewHomeTedBinding.IsEnabledMessageCompanion(ContextExtensionKt.ColorUtils(context));
        this.binding = viewHomeTedBindingIsEnabledMessageCompanion;
        addView(viewHomeTedBindingIsEnabledMessageCompanion.IsEnabledMessageCompanion());
        this.binding.ColorUtilsCompanion.setListener(new CopyableListener() { // from class: br.com.xp.dynamic.component.XPDynamicHomeTedView.1
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // br.com.xp.components.CopyableListener
            public final void onItemCopyed(String title) {
                int i = 2 % 2;
                int i2 = FlutterError + 45;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(title, "");
                TedItemCopyedListener listener = XPDynamicHomeTedView.this.getListener();
                if (listener != null) {
                    int i4 = ColorUtils + 67;
                    FlutterError = i4 % 128;
                    int i5 = i4 % 2;
                    listener.onItemCopied(title);
                }
            }
        });
        this.binding.IsEnabledMessageCompanion.setListener(new CopyableListener() { // from class: br.com.xp.dynamic.component.XPDynamicHomeTedView.2
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // br.com.xp.components.CopyableListener
            public final void onItemCopyed(String title) {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 21;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(title, "");
                TedItemCopyedListener listener = XPDynamicHomeTedView.this.getListener();
                if (listener != null) {
                    int i4 = IsEnabledMessage + 97;
                    IsEnabledMessageCompanion = i4 % 128;
                    int i5 = i4 % 2;
                    listener.onItemCopied(title);
                    if (i5 == 0) {
                        return;
                    }
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
            }
        });
    }

    public final void setHomeTedVO(HomeTedVO model) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 69;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(model, "");
            this.binding.Messages_gKt.setText(model.getName());
            this.binding.ColorUtilsCompanion.setTitleText((String) KotlinExtensionsKt.ColorUtilsCompanion(-1828871310, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), 1828871318, new Object[]{model.getAccount()}));
            return;
        }
        Intrinsics.checkNotNullParameter(model, "");
        this.binding.Messages_gKt.setText(model.getName());
        this.binding.ColorUtilsCompanion.setTitleText((String) KotlinExtensionsKt.ColorUtilsCompanion(-1828871310, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), 1828871318, new Object[]{model.getAccount()}));
        throw null;
    }

    public final void setListener(TedItemCopyedListener tedItemCopyedListener) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 59;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        this.listener = tedItemCopyedListener;
        int i5 = i2 + 89;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 24 / 0;
        }
    }

    public final TedItemCopyedListener getListener() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 13;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        TedItemCopyedListener tedItemCopyedListener = this.listener;
        int i5 = i2 + 117;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return tedItemCopyedListener;
    }
}
