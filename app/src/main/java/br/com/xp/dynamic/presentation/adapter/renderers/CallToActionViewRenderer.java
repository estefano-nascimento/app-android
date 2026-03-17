package br.com.xp.dynamic.presentation.adapter.renderers;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.dynamic.data.model.CallToActionVO;
import br.com.xp.dynamic.data.model.SimpleVO;
import br.com.xp.dynamic.databinding.ViewDynamicCallToActionBinding;
import br.com.xp.dynamic.domain.DynamicComponent;
import br.com.xp.shared.extensions.ContextExtensionKt;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.xpinc.soma.cards.SomaCardButtonShortcut;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\u0012\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ/\u0010\u0010\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\"\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0016"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/CallToActionViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/ViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/CallToActionViewHolder;", "Lkotlin/Function1;", "", "", "onClickAction", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "Lbr/com/xp/dynamic/data/model/SimpleVO;", "model", "holder", "", "isHidden", "", "position", "bindView", "(Lbr/com/xp/dynamic/data/model/SimpleVO;Lbr/com/xp/dynamic/presentation/adapter/renderers/CallToActionViewHolder;ZI)V", "Landroid/view/ViewGroup;", "parent", "createViewHolder", "(Landroid/view/ViewGroup;)Lbr/com/xp/dynamic/presentation/adapter/renderers/CallToActionViewHolder;", "Lkotlin/jvm/functions/Function1;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CallToActionViewRenderer extends ViewRenderer<CallToActionViewHolder> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final Function1<String, Unit> onClickAction;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ CallToActionViewRenderer(Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = IsEnabledMessage;
            int i3 = i2 + 93;
            FlutterError = i3 % 128;
            Object obj = null;
            if (i3 % 2 != 0) {
                obj.hashCode();
                throw null;
            }
            int i4 = i2 + 43;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 2 % 2;
            }
            function1 = null;
        }
        this(function1);
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* bridge */ /* synthetic */ void bindView(SimpleVO simpleVO, RecyclerView.ViewHolder viewHolder, boolean z, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 61;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        bindView(simpleVO, (CallToActionViewHolder) viewHolder, z, i);
        int i5 = IsEnabledMessage + 17;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* bridge */ /* synthetic */ RecyclerView.ViewHolder createViewHolder(ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = FlutterError + 15;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        CallToActionViewHolder callToActionViewHolderCreateViewHolder = createViewHolder(viewGroup);
        if (i3 == 0) {
            int i4 = 49 / 0;
        }
        return callToActionViewHolderCreateViewHolder;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CallToActionViewRenderer(Function1<? super String, Unit> function1) {
        super(DynamicComponent.CALLTOACTION.getType());
        this.onClickAction = function1;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x002f A[PHI: r3
      0x002f: PHI (r3v2 kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit>) = 
      (r3v1 kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit>)
      (r3v4 kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit>)
     binds: [B:8:0x002d, B:5:0x001f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit bindView$lambda$2$lambda$1$lambda$0(br.com.xp.dynamic.presentation.adapter.renderers.CallToActionViewRenderer r3, br.com.xp.dynamic.data.model.CallToActionVO r4, android.view.View r5) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.dynamic.presentation.adapter.renderers.CallToActionViewRenderer.IsEnabledMessage
            int r1 = r1 + 47
            int r2 = r1 % 128
            br.com.xp.dynamic.presentation.adapter.renderers.CallToActionViewRenderer.FlutterError = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 == 0) goto L22
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
            kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> r3 = r3.onClickAction
            r5 = 9
            int r5 = r5 / 0
            if (r3 == 0) goto L36
            goto L2f
        L22:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
            kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> r3 = r3.onClickAction
            if (r3 == 0) goto L36
        L2f:
            java.lang.String r4 = r4.getButtonAction()
            r3.invoke(r4)
        L36:
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            int r4 = br.com.xp.dynamic.presentation.adapter.renderers.CallToActionViewRenderer.IsEnabledMessage
            int r4 = r4 + 29
            int r5 = r4 % 128
            br.com.xp.dynamic.presentation.adapter.renderers.CallToActionViewRenderer.FlutterError = r5
            int r4 = r4 % r0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.dynamic.presentation.adapter.renderers.CallToActionViewRenderer.bindView$lambda$2$lambda$1$lambda$0(br.com.xp.dynamic.presentation.adapter.renderers.CallToActionViewRenderer, br.com.xp.dynamic.data.model.CallToActionVO, android.view.View):kotlin.Unit");
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final CallToActionViewHolder createViewHolder(ViewGroup parent) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(parent, "");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        ViewDynamicCallToActionBinding viewDynamicCallToActionBindingIsEnabledMessage = ViewDynamicCallToActionBinding.IsEnabledMessage(ContextExtensionKt.ColorUtils(context));
        viewDynamicCallToActionBindingIsEnabledMessage.getRoot().setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        Intrinsics.checkNotNullExpressionValue(viewDynamicCallToActionBindingIsEnabledMessage, "");
        CallToActionViewHolder callToActionViewHolder = new CallToActionViewHolder(viewDynamicCallToActionBindingIsEnabledMessage);
        int i2 = FlutterError + 29;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return callToActionViewHolder;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void bindView(SimpleVO model, CallToActionViewHolder holder, boolean isHidden, int position) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(model, "");
        Intrinsics.checkNotNullParameter(holder, "");
        Object objConvertValue = new ObjectMapper().convertValue(model.getValue(), (Class<Object>) CallToActionVO.class);
        if (objConvertValue == null) {
            throw new NullPointerException("null cannot be cast to non-null type br.com.xp.dynamic.data.model.CallToActionVO");
        }
        final CallToActionVO callToActionVO = (CallToActionVO) objConvertValue;
        SomaCardButtonShortcut somaCardButtonShortcut = holder.getBinding().FlutterError;
        somaCardButtonShortcut.setTitle(callToActionVO.getTitle());
        somaCardButtonShortcut.setSubtitle(callToActionVO.getDetail());
        somaCardButtonShortcut.setButtonText(callToActionVO.getButtonLabel());
        somaCardButtonShortcut.setButtonClickListener(new Function1() { // from class: br.com.xp.dynamic.presentation.adapter.renderers.CallToActionViewRenderer$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 3;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitM169$r8$lambda$isPBIxV_nF4DSOvg_BGJ45tYfM = CallToActionViewRenderer.m169$r8$lambda$isPBIxV_nF4DSOvg_BGJ45tYfM(this.f$0, callToActionVO, (View) obj);
                int i5 = IsEnabledMessageCompanion + 113;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 99 / 0;
                }
                return unitM169$r8$lambda$isPBIxV_nF4DSOvg_BGJ45tYfM;
            }
        });
        int i2 = FlutterError + 25;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    public CallToActionViewRenderer() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX INFO: renamed from: $r8$lambda$i-sPBIxV_nF4DSOvg_BGJ45tYfM, reason: not valid java name */
    public static /* synthetic */ Unit m169$r8$lambda$isPBIxV_nF4DSOvg_BGJ45tYfM(CallToActionViewRenderer callToActionViewRenderer, CallToActionVO callToActionVO, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 5;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return bindView$lambda$2$lambda$1$lambda$0(callToActionViewRenderer, callToActionVO, view);
        }
        bindView$lambda$2$lambda$1$lambda$0(callToActionViewRenderer, callToActionVO, view);
        throw null;
    }
}
