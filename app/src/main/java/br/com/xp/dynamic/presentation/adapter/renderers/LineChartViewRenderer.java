package br.com.xp.dynamic.presentation.adapter.renderers;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.dynamic.R;
import br.com.xp.dynamic.component.XPDynamicLineChartView;
import br.com.xp.dynamic.data.model.LineChartVO;
import br.com.xp.dynamic.data.model.SimpleVO;
import br.com.xp.dynamic.domain.DynamicComponent;
import com.dynatrace.android.callback.Callback;
import com.fasterxml.jackson.databind.ObjectMapper;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b!\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B<\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u001b\b\u0002\u0010\r\u001a\u0015\u0012\t\u0012\u00070\n¢\u0006\u0002\b\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\t¢\u0006\u0004\b\u000e\u0010\u000fJ/\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\f¢\u0006\u0004\b\u001f\u0010\u001eJ\r\u0010 \u001a\u00020\f¢\u0006\u0004\b \u0010\u001eJ\u0015\u0010\"\u001a\u00020\f2\u0006\u0010!\u001a\u00020\u0015¢\u0006\u0004\b\"\u0010#J\u0015\u0010%\u001a\u00020\f2\u0006\u0010$\u001a\u00020\u0015¢\u0006\u0004\b%\u0010#J\u0015\u0010&\u001a\u00020\f2\u0006\u0010$\u001a\u00020\u0015¢\u0006\u0004\b&\u0010#R\u0017\u0010\u0004\u001a\u00020\u00038\u0007¢\u0006\f\n\u0004\b\u0004\u0010'\u001a\u0004\b(\u0010)R\u001a\u0010\b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010*\u001a\u0004\b+\u0010,R-\u0010\r\u001a\u0015\u0012\t\u0012\u00070\n¢\u0006\u0002\b\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010-\u001a\u0004\b.\u0010/R$\u00100\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\"\u00106\u001a\u00020\u00158\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010#"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/LineChartViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/ViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/LineChartViewHolder;", "Landroid/content/Context;", "context", "Lbr/com/xp/dynamic/domain/DynamicComponent;", "dynamicComponent", "Lbr/com/xp/dynamic/component/XPDynamicLineChartView$ScrubListener;", "scrubListener", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "", "actionListener", "<init>", "(Landroid/content/Context;Lbr/com/xp/dynamic/domain/DynamicComponent;Lbr/com/xp/dynamic/component/XPDynamicLineChartView$ScrubListener;Lkotlin/jvm/functions/Function1;)V", "Lbr/com/xp/dynamic/data/model/SimpleVO;", "model", "holder", "", "isHidden", "", "position", "bindView", "(Lbr/com/xp/dynamic/data/model/SimpleVO;Lbr/com/xp/dynamic/presentation/adapter/renderers/LineChartViewHolder;ZI)V", "Landroid/view/ViewGroup;", "parent", "createViewHolder", "(Landroid/view/ViewGroup;)Lbr/com/xp/dynamic/presentation/adapter/renderers/LineChartViewHolder;", "show", "()V", "setChartVisible", "animateText", "heigth", "setHeigth", "(I)V", "height", "lessHeight", "moreHeight", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lbr/com/xp/dynamic/component/XPDynamicLineChartView$ScrubListener;", "getScrubListener", "()Lbr/com/xp/dynamic/component/XPDynamicLineChartView$ScrubListener;", "Lkotlin/jvm/functions/Function1;", "getActionListener", "()Lkotlin/jvm/functions/Function1;", "actualHolder", "Lbr/com/xp/dynamic/presentation/adapter/renderers/LineChartViewHolder;", "getActualHolder", "()Lbr/com/xp/dynamic/presentation/adapter/renderers/LineChartViewHolder;", "setActualHolder", "(Lbr/com/xp/dynamic/presentation/adapter/renderers/LineChartViewHolder;)V", "actualHeigth", "I", "getActualHeigth", "()I", "setActualHeigth"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LineChartViewRenderer extends ViewRenderer<LineChartViewHolder> {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final Function1<String, Unit> actionListener;
    private int actualHeigth;
    private LineChartViewHolder actualHolder;
    private final Context context;
    private final XPDynamicLineChartView.ScrubListener scrubListener;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ LineChartViewRenderer(Context context, DynamicComponent dynamicComponent, XPDynamicLineChartView.ScrubListener scrubListener, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 8) != 0) {
            int i2 = ColorUtilsCompanion + 11;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 3;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
            function1 = null;
        }
        this(context, dynamicComponent, scrubListener, function1);
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* bridge */ /* synthetic */ void bindView(SimpleVO simpleVO, RecyclerView.ViewHolder viewHolder, boolean z, int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 65;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        bindView(simpleVO, (LineChartViewHolder) viewHolder, z, i);
        int i5 = FlutterError + 5;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* bridge */ /* synthetic */ RecyclerView.ViewHolder createViewHolder(ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = FlutterError + 21;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        LineChartViewHolder lineChartViewHolderCreateViewHolder = createViewHolder(viewGroup);
        int i4 = ColorUtilsCompanion + 101;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return lineChartViewHolderCreateViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public LineChartViewRenderer(Context context, DynamicComponent dynamicComponent, XPDynamicLineChartView.ScrubListener scrubListener, Function1<? super String, Unit> function1) {
        super(dynamicComponent.getType());
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(dynamicComponent, "");
        Intrinsics.checkNotNullParameter(scrubListener, "");
        this.context = context;
        this.scrubListener = scrubListener;
        this.actionListener = function1;
        this.actualHeigth = 400;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final LineChartViewHolder createViewHolder(ViewGroup parent) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(parent, "");
        View viewInflate = LayoutInflater.from(this.context).inflate(R.layout.IEngagementSignalsCallbackDefault, parent, false);
        Intrinsics.checkNotNull(viewInflate, "");
        LineChartViewHolder lineChartViewHolder = new LineChartViewHolder((XPDynamicLineChartView) viewInflate);
        int i2 = ColorUtilsCompanion + 23;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return lineChartViewHolder;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final void show() {
        int i = 2 % 2;
        LineChartViewHolder lineChartViewHolder = this.actualHolder;
        Object obj = null;
        if (lineChartViewHolder != null) {
            int i2 = FlutterError + 123;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                lineChartViewHolder.getItem();
                obj.hashCode();
                throw null;
            }
            XPDynamicLineChartView item = lineChartViewHolder.getItem();
            if (item != null) {
                item.showLinearChart();
            }
        }
        LineChartViewHolder lineChartViewHolder2 = this.actualHolder;
        if (lineChartViewHolder2 != null) {
            int i3 = ColorUtilsCompanion + 45;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                lineChartViewHolder2.getItem();
                obj.hashCode();
                throw null;
            }
            XPDynamicLineChartView item2 = lineChartViewHolder2.getItem();
            if (item2 != null) {
                item2.animateText();
                int i4 = ColorUtilsCompanion + 79;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
            }
        }
    }

    public final void setChartVisible() {
        int i = 2 % 2;
        int i2 = FlutterError + 117;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        LineChartViewHolder lineChartViewHolder = this.actualHolder;
        if (lineChartViewHolder != null) {
            int i4 = i3 + 55;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            XPDynamicLineChartView item = lineChartViewHolder.getItem();
            if (item != null) {
                int i6 = ColorUtilsCompanion + 41;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
                item.setChartVisible();
            }
        }
        int i8 = FlutterError + 73;
        ColorUtilsCompanion = i8 % 128;
        int i9 = i8 % 2;
    }

    public final void animateText() {
        XPDynamicLineChartView item;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 123;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        LineChartViewHolder lineChartViewHolder = this.actualHolder;
        if (lineChartViewHolder != null && (item = lineChartViewHolder.getItem()) != null) {
            item.prepareToAnimate();
        }
        LineChartViewHolder lineChartViewHolder2 = this.actualHolder;
        if (lineChartViewHolder2 != null) {
            int i4 = FlutterError + 5;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            XPDynamicLineChartView item2 = lineChartViewHolder2.getItem();
            if (item2 != null) {
                item2.animateText();
                int i6 = FlutterError + 73;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002c A[PHI: r1
      0x002c: PHI (r1v6 br.com.xp.dynamic.component.XPDynamicLineChartView) = (r1v5 br.com.xp.dynamic.component.XPDynamicLineChartView), (r1v7 br.com.xp.dynamic.component.XPDynamicLineChartView) binds: [B:10:0x002a, B:7:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setHeigth(int r5) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.dynamic.presentation.adapter.renderers.LineChartViewRenderer.FlutterError
            int r2 = r1 + 47
            int r3 = r2 % 128
            br.com.xp.dynamic.presentation.adapter.renderers.LineChartViewRenderer.ColorUtilsCompanion = r3
            int r2 = r2 % r0
            r4.actualHeigth = r5
            br.com.xp.dynamic.presentation.adapter.renderers.LineChartViewHolder r2 = r4.actualHolder
            if (r2 == 0) goto L2f
            int r1 = r1 + 43
            int r3 = r1 % 128
            br.com.xp.dynamic.presentation.adapter.renderers.LineChartViewRenderer.ColorUtilsCompanion = r3
            int r1 = r1 % r0
            if (r1 != 0) goto L26
            br.com.xp.dynamic.component.XPDynamicLineChartView r1 = r2.getItem()
            r2 = 30
            int r2 = r2 / 0
            if (r1 == 0) goto L2f
            goto L2c
        L26:
            br.com.xp.dynamic.component.XPDynamicLineChartView r1 = r2.getItem()
            if (r1 == 0) goto L2f
        L2c:
            r1.setLineChartHeight(r5)
        L2f:
            int r5 = br.com.xp.dynamic.presentation.adapter.renderers.LineChartViewRenderer.FlutterError
            int r5 = r5 + 77
            int r1 = r5 % 128
            br.com.xp.dynamic.presentation.adapter.renderers.LineChartViewRenderer.ColorUtilsCompanion = r1
            int r5 = r5 % r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.dynamic.presentation.adapter.renderers.LineChartViewRenderer.setHeigth(int):void");
    }

    public final void lessHeight(int height) {
        int i = 2 % 2;
        LineChartViewHolder lineChartViewHolder = this.actualHolder;
        if (lineChartViewHolder != null) {
            int i2 = FlutterError + 115;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            XPDynamicLineChartView item = lineChartViewHolder.getItem();
            if (i3 == 0) {
                int i4 = 90 / 0;
                if (item == null) {
                    return;
                }
            } else if (item == null) {
                return;
            }
            int i5 = FlutterError + 45;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            int i7 = this.actualHeigth;
            if (i6 == 0) {
                item.setLineChartHeight(i7 >>> height);
            } else {
                item.setLineChartHeight(i7 - height);
            }
        }
    }

    public final void moreHeight(int height) {
        XPDynamicLineChartView item;
        int i = 2 % 2;
        LineChartViewHolder lineChartViewHolder = this.actualHolder;
        if (lineChartViewHolder != null && (item = lineChartViewHolder.getItem()) != null) {
            int i2 = ColorUtilsCompanion + 25;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            item.setLineChartHeight(this.actualHeigth);
        }
        int i4 = FlutterError + 49;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 11 / 0;
        }
    }

    public final void bindView(final SimpleVO model, LineChartViewHolder holder, boolean isHidden, int position) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(model, "");
        Intrinsics.checkNotNullParameter(holder, "");
        holder.getItem().setLineChartHeight(this.actualHeigth);
        XPDynamicLineChartView item = holder.getItem();
        Object objConvertValue = new ObjectMapper().convertValue(model.getValue(), (Class<Object>) LineChartVO.class);
        if (objConvertValue == null) {
            throw new NullPointerException("null cannot be cast to non-null type br.com.xp.dynamic.data.model.LineChartVO");
        }
        item.setChartData((LineChartVO) objConvertValue);
        holder.getItem().setScrubListener(this.scrubListener);
        this.actualHolder = holder;
        holder.getItem().showOnlyText();
        holder.getItem().setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.dynamic.presentation.adapter.renderers.LineChartViewRenderer$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 115;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    LineChartViewRenderer.$r8$lambda$ScvFO6ovkb3nXWQxyZFueZzYTYM(this.f$0, model, view);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                LineChartViewRenderer.$r8$lambda$ScvFO6ovkb3nXWQxyZFueZzYTYM(this.f$0, model, view);
                int i4 = FlutterError + 111;
                ColorUtils = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 64 / 0;
                }
            }
        });
        int i2 = FlutterError + 63;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void bindView$lambda$0(LineChartViewRenderer lineChartViewRenderer, SimpleVO simpleVO, View view) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(lineChartViewRenderer, "");
        Intrinsics.checkNotNullParameter(simpleVO, "");
        Function1<String, Unit> function1 = lineChartViewRenderer.actionListener;
        if (function1 == null) {
            int i2 = FlutterError + 45;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 64 / 0;
                return;
            }
            return;
        }
        Object objConvertValue = new ObjectMapper().convertValue(simpleVO.getValue(), (Class<Object>) LineChartVO.class);
        if (objConvertValue == null) {
            throw new NullPointerException("null cannot be cast to non-null type br.com.xp.dynamic.data.model.LineChartVO");
        }
        int i4 = FlutterError + 125;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        function1.invoke(((LineChartVO) objConvertValue).getAction());
    }

    public final void setActualHolder(LineChartViewHolder lineChartViewHolder) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 9;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.actualHolder = lineChartViewHolder;
        int i5 = i2 + 93;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setActualHeigth(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 117;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        this.actualHeigth = i;
        if (i4 != 0) {
            int i5 = 26 / 0;
        }
    }

    public final XPDynamicLineChartView.ScrubListener getScrubListener() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 109;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.scrubListener;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Context getContext() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 63;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Context context = this.context;
        if (i3 != 0) {
            int i4 = 44 / 0;
        }
        return context;
    }

    public final LineChartViewHolder getActualHolder() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 93;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        LineChartViewHolder lineChartViewHolder = this.actualHolder;
        int i5 = i2 + 13;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return lineChartViewHolder;
        }
        throw null;
    }

    public final int getActualHeigth() {
        int i = 2 % 2;
        int i2 = FlutterError + 57;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.actualHeigth;
        }
        throw null;
    }

    public final Function1<String, Unit> getActionListener() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 99;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        Function1<String, Unit> function1 = this.actionListener;
        int i5 = i2 + 89;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return function1;
        }
        throw null;
    }

    /* JADX INFO: renamed from: instrumented$0$bindView$-Lbr-com-xp-dynamic-data-model-SimpleVO-Lbr-com-xp-dynamic-presentation-adapter-renderers-LineChartViewHolder-ZI-V, reason: not valid java name */
    private static /* synthetic */ void m177xc40259f6(LineChartViewRenderer lineChartViewRenderer, SimpleVO simpleVO, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 5;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                bindView$lambda$0(lineChartViewRenderer, simpleVO, view);
                Callback.onClick_exit();
                int i4 = 51 / 0;
            } else {
                bindView$lambda$0(lineChartViewRenderer, simpleVO, view);
                Callback.onClick_exit();
            }
            int i5 = FlutterError + 11;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public static /* synthetic */ void $r8$lambda$ScvFO6ovkb3nXWQxyZFueZzYTYM(LineChartViewRenderer lineChartViewRenderer, SimpleVO simpleVO, View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 93;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        m177xc40259f6(lineChartViewRenderer, simpleVO, view);
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
