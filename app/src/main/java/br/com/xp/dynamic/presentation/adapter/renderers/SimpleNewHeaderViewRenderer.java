package br.com.xp.dynamic.presentation.adapter.renderers;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.dynamic.R;
import br.com.xp.dynamic.component.XPDynamicSimpleHeader;
import br.com.xp.dynamic.data.model.SimpleHeaderVO;
import br.com.xp.dynamic.data.model.SimpleVO;
import br.com.xp.dynamic.databinding.ViewDynamicSimpleHeaderBinding;
import br.com.xp.dynamic.domain.DynamicComponent;
import com.dynatrace.android.callback.Callback;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.utils.ContextExtensionKt;
import com.xpinc.soma.utils.ViewExtentionKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ/\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0004¢\u0006\u0004\b\u0017\u0010\tJ\r\u0010\u0018\u001a\u00020\u0004¢\u0006\u0004\b\u0018\u0010\tR\u001c\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0019R\u0016\u0010\u001b\u001a\u00020\u001a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR(\u0010\u001e\u001a\u0004\u0018\u00010\r2\b\u0010\u001d\u001a\u0004\u0018\u00010\r8\u0002@CX\u0082\u000e¢\u0006\f\n\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/SimpleNewHeaderViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/ViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/SimpleNewHeaderViewHolder;", "Lkotlin/Function0;", "", "onClickAction", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "updateStateActionButton", "()V", "Lbr/com/xp/dynamic/data/model/SimpleVO;", "model", "holder", "", "isHidden", "", "position", "bindView", "(Lbr/com/xp/dynamic/data/model/SimpleVO;Lbr/com/xp/dynamic/presentation/adapter/renderers/SimpleNewHeaderViewHolder;ZI)V", "Landroid/view/ViewGroup;", "parent", "createViewHolder", "(Landroid/view/ViewGroup;)Lbr/com/xp/dynamic/presentation/adapter/renderers/SimpleNewHeaderViewHolder;", "disableCleanFilter", "enableCleanFilter", "Lkotlin/jvm/functions/Function0;", "Lbr/com/xp/dynamic/databinding/ViewDynamicSimpleHeaderBinding;", "binding", "Lbr/com/xp/dynamic/databinding/ViewDynamicSimpleHeaderBinding;", "value", "isCleanFilterEnabled", "Ljava/lang/Boolean;", "setCleanFilterEnabled", "(Ljava/lang/Boolean;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SimpleNewHeaderViewRenderer extends ViewRenderer<SimpleNewHeaderViewHolder> {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private ViewDynamicSimpleHeaderBinding binding;
    private Boolean isCleanFilterEnabled;
    private final Function0<Unit> onClickAction;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SimpleNewHeaderViewRenderer(Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = ColorUtils + 99;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 29;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
            function0 = null;
        }
        this(function0);
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* bridge */ /* synthetic */ void bindView(SimpleVO simpleVO, RecyclerView.ViewHolder viewHolder, boolean z, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 51;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        bindView(simpleVO, (SimpleNewHeaderViewHolder) viewHolder, z, i);
        if (i4 != 0) {
            int i5 = 32 / 0;
        }
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* synthetic */ RecyclerView.ViewHolder createViewHolder(ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = FlutterError + 99;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        SimpleNewHeaderViewHolder simpleNewHeaderViewHolderCreateViewHolder = createViewHolder(viewGroup);
        if (i3 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = ColorUtils + 15;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return simpleNewHeaderViewHolderCreateViewHolder;
    }

    public SimpleNewHeaderViewRenderer(Function0<Unit> function0) {
        super(DynamicComponent.SIMPLEHEADER.getType());
        this.onClickAction = function0;
    }

    private final void setCleanFilterEnabled(Boolean bool) {
        int i = 2 % 2;
        int i2 = FlutterError + 81;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        this.isCleanFilterEnabled = bool;
        updateStateActionButton();
        int i4 = ColorUtils + 99;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void updateStateActionButton() {
        int i;
        int i2;
        int i3 = 2 % 2;
        int i4 = FlutterError + 97;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        Boolean bool = this.isCleanFilterEnabled;
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            ViewDynamicSimpleHeaderBinding viewDynamicSimpleHeaderBinding = this.binding;
            ViewDynamicSimpleHeaderBinding viewDynamicSimpleHeaderBinding2 = null;
            if (viewDynamicSimpleHeaderBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                viewDynamicSimpleHeaderBinding = null;
            }
            viewDynamicSimpleHeaderBinding.ColorUtils.setEnabled(zBooleanValue);
            if (zBooleanValue) {
                int i6 = FlutterError + 71;
                ColorUtils = i6 % 128;
                if (i6 % 2 == 0) {
                    int i7 = R.attr.ColorUtilsCompanion;
                    int i8 = R.attr.ToggleMessage;
                    throw null;
                }
                i = R.attr.ColorUtilsCompanion;
                i2 = R.attr.ToggleMessage;
            } else {
                i = R.attr.Messages_gKt;
                i2 = R.attr.FlutterError;
            }
            ViewDynamicSimpleHeaderBinding viewDynamicSimpleHeaderBinding3 = this.binding;
            if (viewDynamicSimpleHeaderBinding3 == null) {
                int i9 = FlutterError + 13;
                ColorUtils = i9 % 128;
                int i10 = i9 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
                viewDynamicSimpleHeaderBinding3 = null;
            }
            Context context = viewDynamicSimpleHeaderBinding3.ColorUtils.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "");
            int iIsEnabledMessageCompanion = ContextExtensionKt.IsEnabledMessageCompanion(context, i);
            ViewDynamicSimpleHeaderBinding viewDynamicSimpleHeaderBinding4 = this.binding;
            if (viewDynamicSimpleHeaderBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                viewDynamicSimpleHeaderBinding4 = null;
            }
            viewDynamicSimpleHeaderBinding4.ColorUtils.setTextColor(iIsEnabledMessageCompanion);
            ViewDynamicSimpleHeaderBinding viewDynamicSimpleHeaderBinding5 = this.binding;
            if (viewDynamicSimpleHeaderBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                viewDynamicSimpleHeaderBinding5 = null;
            }
            Context context2 = viewDynamicSimpleHeaderBinding5.ColorUtils.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "");
            int iIsEnabledMessageCompanion2 = ContextExtensionKt.IsEnabledMessageCompanion(context2, i2);
            ViewDynamicSimpleHeaderBinding viewDynamicSimpleHeaderBinding6 = this.binding;
            if (viewDynamicSimpleHeaderBinding6 == null) {
                int i11 = FlutterError + 13;
                ColorUtils = i11 % 128;
                int i12 = i11 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                viewDynamicSimpleHeaderBinding2 = viewDynamicSimpleHeaderBinding6;
            }
            viewDynamicSimpleHeaderBinding2.ColorUtils.setBackgroundColor(iIsEnabledMessageCompanion2);
        }
    }

    private static final void bindView$lambda$3$lambda$2$lambda$1(SimpleNewHeaderViewRenderer simpleNewHeaderViewRenderer, View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 21;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(simpleNewHeaderViewRenderer, "");
            simpleNewHeaderViewRenderer.onClickAction.invoke();
        } else {
            Intrinsics.checkNotNullParameter(simpleNewHeaderViewRenderer, "");
            simpleNewHeaderViewRenderer.onClickAction.invoke();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final SimpleNewHeaderViewHolder createViewHolder(ViewGroup parent) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(parent, "");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        XPDynamicSimpleHeader xPDynamicSimpleHeader = new XPDynamicSimpleHeader(context, null, 2, null);
        xPDynamicSimpleHeader.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        SimpleNewHeaderViewHolder simpleNewHeaderViewHolder = new SimpleNewHeaderViewHolder(xPDynamicSimpleHeader);
        int i2 = ColorUtils + 11;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 43 / 0;
        }
        return simpleNewHeaderViewHolder;
    }

    public final void disableCleanFilter() {
        int i = 2 % 2;
        int i2 = FlutterError + 89;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        if (this.isCleanFilterEnabled != null) {
            setCleanFilterEnabled(Boolean.FALSE);
            int i4 = ColorUtils + 39;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    public final void enableCleanFilter() {
        int i = 2 % 2;
        int i2 = FlutterError + 25;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        if (this.isCleanFilterEnabled != null) {
            setCleanFilterEnabled(Boolean.TRUE);
        }
        int i4 = FlutterError + 123;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public final void bindView(SimpleVO model, SimpleNewHeaderViewHolder holder, boolean isHidden, int position) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(model, "");
        Intrinsics.checkNotNullParameter(holder, "");
        Object objConvertValue = new ObjectMapper().convertValue(model.getValue(), (Class<Object>) SimpleHeaderVO.class);
        if (objConvertValue == null) {
            throw new NullPointerException("null cannot be cast to non-null type br.com.xp.dynamic.data.model.SimpleHeaderVO");
        }
        int i2 = ColorUtils + 59;
        FlutterError = i2 % 128;
        ViewDynamicSimpleHeaderBinding viewDynamicSimpleHeaderBinding = null;
        SimpleHeaderVO simpleHeaderVO = (SimpleHeaderVO) objConvertValue;
        if (i2 % 2 != 0) {
            holder.getItem().getBinding().ColorUtilsCompanion(simpleHeaderVO);
            this.binding = holder.getItem().getBinding();
            viewDynamicSimpleHeaderBinding.hashCode();
            throw null;
        }
        holder.getItem().getBinding().ColorUtilsCompanion(simpleHeaderVO);
        ViewDynamicSimpleHeaderBinding binding = holder.getItem().getBinding();
        this.binding = binding;
        if (this.onClickAction != null) {
            if (binding == null) {
                int i3 = FlutterError + 25;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                viewDynamicSimpleHeaderBinding = binding;
            }
            SomaButton somaButton = viewDynamicSimpleHeaderBinding.ColorUtils;
            Intrinsics.checkNotNullExpressionValue(somaButton, "");
            ViewExtentionKt.FlutterError(somaButton);
            holder.getItem().getBinding().ColorUtils.setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.dynamic.presentation.adapter.renderers.SimpleNewHeaderViewRenderer$$ExternalSyntheticLambda0
                private static int ColorUtilsCompanion = 0;
                private static int IsEnabledMessage = 1;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i5 = 2 % 2;
                    int i6 = ColorUtilsCompanion + 21;
                    IsEnabledMessage = i6 % 128;
                    if (i6 % 2 == 0) {
                        SimpleNewHeaderViewRenderer.m192$r8$lambda$Io7yVwuSqhDhMA4vSEEzgtIRq0(this.f$0, view);
                        throw null;
                    }
                    SimpleNewHeaderViewRenderer.m192$r8$lambda$Io7yVwuSqhDhMA4vSEEzgtIRq0(this.f$0, view);
                    int i7 = ColorUtilsCompanion + 59;
                    IsEnabledMessage = i7 % 128;
                    int i8 = i7 % 2;
                }
            });
        }
        if (this.isCleanFilterEnabled != null) {
            updateStateActionButton();
            return;
        }
        setCleanFilterEnabled(Boolean.FALSE);
        int i5 = FlutterError + 77;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
    }

    /* JADX INFO: renamed from: instrumented$0$bindView$-Lbr-com-xp-dynamic-data-model-SimpleVO-Lbr-com-xp-dynamic-presentation-adapter-renderers-SimpleNewHeaderViewHolder-ZI-V, reason: not valid java name */
    private static /* synthetic */ void m193x34f6da65(SimpleNewHeaderViewRenderer simpleNewHeaderViewRenderer, View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 59;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            bindView$lambda$3$lambda$2$lambda$1(simpleNewHeaderViewRenderer, view);
            Callback.onClick_exit();
            int i4 = ColorUtils + 119;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public SimpleNewHeaderViewRenderer() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX INFO: renamed from: $r8$lambda$Io7yV-wuSqhDhMA4vSEEzgtIRq0, reason: not valid java name */
    public static /* synthetic */ void m192$r8$lambda$Io7yVwuSqhDhMA4vSEEzgtIRq0(SimpleNewHeaderViewRenderer simpleNewHeaderViewRenderer, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 37;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        m193x34f6da65(simpleNewHeaderViewRenderer, view);
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
