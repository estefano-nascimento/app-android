package br.com.xp.dynamic.component;

import android.content.Context;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import br.com.xp.dynamic.data.model.LinkedAccountItemVO;
import br.com.xp.dynamic.databinding.ViewDynamicValueLinkedAccountItemBinding;
import br.com.xp.shared.extensions.ContextExtensionKt;
import com.dynatrace.android.callback.Callback;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u0019B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR$\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0017\u001a\u00020\u00168\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018"}, d2 = {"Lbr/com/xp/dynamic/component/XPDynamicValueLinkedAccountItemView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lbr/com/xp/dynamic/data/model/LinkedAccountItemVO;", "accountItemVO", "", "setLinkedAccountVO", "(Lbr/com/xp/dynamic/data/model/LinkedAccountItemVO;)V", "Lbr/com/xp/dynamic/component/XPDynamicValueLinkedAccountItemView$BalanceItemClickListener;", "listenerValue", "Lbr/com/xp/dynamic/component/XPDynamicValueLinkedAccountItemView$BalanceItemClickListener;", "getListenerValue", "()Lbr/com/xp/dynamic/component/XPDynamicValueLinkedAccountItemView$BalanceItemClickListener;", "setListenerValue", "(Lbr/com/xp/dynamic/component/XPDynamicValueLinkedAccountItemView$BalanceItemClickListener;)V", "vo", "Lbr/com/xp/dynamic/data/model/LinkedAccountItemVO;", "Lbr/com/xp/dynamic/databinding/ViewDynamicValueLinkedAccountItemBinding;", "binding", "Lbr/com/xp/dynamic/databinding/ViewDynamicValueLinkedAccountItemBinding;", "BalanceItemClickListener"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPDynamicValueLinkedAccountItemView extends LinearLayout {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private ViewDynamicValueLinkedAccountItemBinding binding;
    private BalanceItemClickListener listenerValue;
    private LinkedAccountItemVO vo;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xp/dynamic/component/XPDynamicValueLinkedAccountItemView$BalanceItemClickListener;", "", "Landroid/net/Uri;", "action", "", "onBalanceActionClicked", "(Landroid/net/Uri;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface BalanceItemClickListener {
        void onBalanceActionClicked(Uri action);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPDynamicValueLinkedAccountItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        ViewDynamicValueLinkedAccountItemBinding viewDynamicValueLinkedAccountItemBindingColorUtils = ViewDynamicValueLinkedAccountItemBinding.ColorUtils(ContextExtensionKt.ColorUtils(context));
        this.binding = viewDynamicValueLinkedAccountItemBindingColorUtils;
        addView(viewDynamicValueLinkedAccountItemBindingColorUtils.FlutterError);
        this.binding.FlutterError.setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.dynamic.component.XPDynamicValueLinkedAccountItemView$$ExternalSyntheticLambda0
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 9;
                FlutterError = i2 % 128;
                if (i2 % 2 == 0) {
                    XPDynamicValueLinkedAccountItemView.$r8$lambda$WfgsoB9HSbN41GsaDaS8anVJ8N0(this.f$0, view);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                XPDynamicValueLinkedAccountItemView.$r8$lambda$WfgsoB9HSbN41GsaDaS8anVJ8N0(this.f$0, view);
                int i3 = IsEnabledMessageCompanion + 1;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final void _init_$lambda$1(br.com.xp.dynamic.component.XPDynamicValueLinkedAccountItemView r3, android.view.View r4) {
        /*
            r4 = 2
            int r0 = r4 % r4
            int r0 = br.com.xp.dynamic.component.XPDynamicValueLinkedAccountItemView.FlutterError
            int r0 = r0 + 5
            int r1 = r0 % 128
            br.com.xp.dynamic.component.XPDynamicValueLinkedAccountItemView.ColorUtils = r1
            int r0 = r0 % r4
            java.lang.String r0 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            br.com.xp.dynamic.data.model.LinkedAccountItemVO r0 = r3.vo
            if (r0 == 0) goto L38
            java.lang.String r0 = r0.getAction()
            if (r0 == 0) goto L38
            int r1 = br.com.xp.dynamic.component.XPDynamicValueLinkedAccountItemView.FlutterError
            int r1 = r1 + 13
            int r2 = r1 % 128
            br.com.xp.dynamic.component.XPDynamicValueLinkedAccountItemView.ColorUtils = r2
            int r1 = r1 % r4
            br.com.xp.dynamic.component.XPDynamicValueLinkedAccountItemView$BalanceItemClickListener r3 = r3.listenerValue
            if (r1 != 0) goto L2f
            r1 = 85
            int r1 = r1 / 0
            if (r3 == 0) goto L38
            goto L31
        L2f:
            if (r3 == 0) goto L38
        L31:
            android.net.Uri r0 = br.com.xp.shared.extensions.StringExtensionsKt.IsEnabledMessage(r0)
            r3.onBalanceActionClicked(r0)
        L38:
            int r3 = br.com.xp.dynamic.component.XPDynamicValueLinkedAccountItemView.FlutterError
            int r3 = r3 + 23
            int r0 = r3 % 128
            br.com.xp.dynamic.component.XPDynamicValueLinkedAccountItemView.ColorUtils = r0
            int r3 = r3 % r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.dynamic.component.XPDynamicValueLinkedAccountItemView._init_$lambda$1(br.com.xp.dynamic.component.XPDynamicValueLinkedAccountItemView, android.view.View):void");
    }

    public final void setLinkedAccountVO(LinkedAccountItemVO accountItemVO) {
        String title;
        int i = 2 % 2;
        int i2 = FlutterError + 1;
        ColorUtils = i2 % 128;
        String value = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(accountItemVO, "");
            this.vo = accountItemVO;
            TextView textView = this.binding.ColorUtilsCompanion;
            throw null;
        }
        Intrinsics.checkNotNullParameter(accountItemVO, "");
        this.vo = accountItemVO;
        TextView textView2 = this.binding.ColorUtilsCompanion;
        LinkedAccountItemVO linkedAccountItemVO = this.vo;
        if (linkedAccountItemVO != null) {
            title = linkedAccountItemVO.getTitle();
            int i3 = FlutterError + 79;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
        } else {
            title = null;
        }
        textView2.setText(title);
        TextView textView3 = this.binding.IsEnabledMessageCompanion;
        LinkedAccountItemVO linkedAccountItemVO2 = this.vo;
        if (linkedAccountItemVO2 != null) {
            int i5 = FlutterError + 115;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            value = linkedAccountItemVO2.getValue();
        }
        textView3.setText(value);
        int i7 = FlutterError + 29;
        ColorUtils = i7 % 128;
        if (i7 % 2 == 0) {
            int i8 = 95 / 0;
        }
    }

    public final void setListenerValue(BalanceItemClickListener balanceItemClickListener) {
        int i = 2 % 2;
        int i2 = FlutterError + 87;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        this.listenerValue = balanceItemClickListener;
        int i5 = i3 + 5;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
    }

    public final BalanceItemClickListener getListenerValue() {
        int i = 2 % 2;
        int i2 = FlutterError + 117;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        BalanceItemClickListener balanceItemClickListener = this.listenerValue;
        int i5 = i3 + 55;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return balanceItemClickListener;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX INFO: renamed from: instrumented$0$new$-Landroid-content-Context-Landroid-util-AttributeSet--V, reason: not valid java name */
    private static /* synthetic */ void m161xc8b4abaa(XPDynamicValueLinkedAccountItemView xPDynamicValueLinkedAccountItemView, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 117;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                _init_$lambda$1(xPDynamicValueLinkedAccountItemView, view);
                Callback.onClick_exit();
                obj.hashCode();
                throw null;
            }
            _init_$lambda$1(xPDynamicValueLinkedAccountItemView, view);
            Callback.onClick_exit();
            int i4 = FlutterError + 91;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public static /* synthetic */ void $r8$lambda$WfgsoB9HSbN41GsaDaS8anVJ8N0(XPDynamicValueLinkedAccountItemView xPDynamicValueLinkedAccountItemView, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 57;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        m161xc8b4abaa(xPDynamicValueLinkedAccountItemView, view);
        int i4 = FlutterError + 25;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }
}
