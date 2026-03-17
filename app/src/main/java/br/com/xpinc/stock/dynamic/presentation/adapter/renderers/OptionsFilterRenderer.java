package br.com.xpinc.stock.dynamic.presentation.adapter.renderers;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.stock.dynamic.component.XPDynamicOptionsFilterView;
import br.com.xpinc.stock.dynamic.data.model.OptionFilterVO;
import br.com.xpinc.stock.dynamic.data.model.SimpleVO;
import br.com.xpinc.stock.dynamic.domain.DynamicComponent;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001fB\u0013\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J/\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u000e\u0010\u0014R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0007¢\u0006\f\n\u0004\b\u0011\u0010\u0015\u001a\u0004\b\u0011\u0010\u0016R$\u0010\u001b\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0017j\b\u0012\u0004\u0012\u00020\u0002`\u00188\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001c\u001a\u00020\u000b8\u0006@\u0007X\u0087\u000e¢\u0006\f\n\u0004\b\u001c\u0010\u001d\"\u0004\b\u0019\u0010\u001e"}, d2 = {"Lbr/com/xpinc/stock/dynamic/presentation/adapter/renderers/OptionsFilterRenderer;", "Lbr/com/xpinc/stock/dynamic/presentation/adapter/renderers/ViewRenderer;", "Lbr/com/xpinc/stock/dynamic/presentation/adapter/renderers/OptionsFilterViewHolder;", "Lbr/com/xpinc/stock/dynamic/presentation/adapter/renderers/OptionsFilterRenderer$OptionSelectedListener;", "p0", "<init>", "(Lbr/com/xpinc/stock/dynamic/presentation/adapter/renderers/OptionsFilterRenderer$OptionSelectedListener;)V", "Lbr/com/xpinc/stock/dynamic/data/model/SimpleVO;", "p1", "", "p2", "", "p3", "", "IsEnabledMessage", "(Lbr/com/xpinc/stock/dynamic/data/model/SimpleVO;Lbr/com/xpinc/stock/dynamic/presentation/adapter/renderers/OptionsFilterViewHolder;I)V", "Landroid/view/ViewGroup;", "ColorUtilsCompanion", "(Landroid/view/ViewGroup;)Lbr/com/xpinc/stock/dynamic/presentation/adapter/renderers/OptionsFilterViewHolder;", "Lbr/com/xpinc/stock/dynamic/data/model/OptionFilterVO;", "()V", "Lbr/com/xpinc/stock/dynamic/presentation/adapter/renderers/OptionsFilterRenderer$OptionSelectedListener;", "()Lbr/com/xpinc/stock/dynamic/presentation/adapter/renderers/OptionsFilterRenderer$OptionSelectedListener;", "Ljava/util/ArrayList;", "Lkotlin/collections/ColorUtilsCompanion;", "ColorUtils", "Ljava/util/ArrayList;", "FlutterError", "IsEnabledMessageCompanion", "I", "(I)V", "OptionSelectedListener"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class OptionsFilterRenderer extends ViewRenderer<OptionsFilterViewHolder> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final ArrayList<OptionsFilterViewHolder> FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final OptionSelectedListener IsEnabledMessage;
    private int IsEnabledMessageCompanion;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/dynamic/presentation/adapter/renderers/OptionsFilterRenderer$OptionSelectedListener;", "", "Lbr/com/xpinc/stock/dynamic/data/model/OptionFilterVO;", "p0", "", "p1", "", "FlutterError", "(Lbr/com/xpinc/stock/dynamic/data/model/OptionFilterVO;I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface OptionSelectedListener {
        void FlutterError(OptionFilterVO p0, int p1);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ OptionsFilterRenderer(OptionSelectedListener optionSelectedListener, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = FlutterError;
            int i3 = i2 + 23;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 123;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
            optionSelectedListener = null;
        }
        this(optionSelectedListener);
    }

    public static final /* synthetic */ void IsEnabledMessageCompanion(OptionsFilterRenderer optionsFilterRenderer) {
        int i = 2 % 2;
        int i2 = FlutterError + 35;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        optionsFilterRenderer.IsEnabledMessage();
        if (i3 != 0) {
            int i4 = 19 / 0;
        }
    }

    @Override // br.com.xpinc.stock.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* synthetic */ RecyclerView.ViewHolder FlutterError(ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 75;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        OptionsFilterViewHolder optionsFilterViewHolderColorUtilsCompanion = ColorUtilsCompanion(viewGroup);
        if (i3 == 0) {
            int i4 = 88 / 0;
        }
        return optionsFilterViewHolderColorUtilsCompanion;
    }

    @Override // br.com.xpinc.stock.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* synthetic */ void IsEnabledMessageCompanion(SimpleVO simpleVO, RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 97;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        IsEnabledMessage(simpleVO, (OptionsFilterViewHolder) viewHolder, i);
        int i5 = IsEnabledMessage + 53;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public OptionsFilterRenderer(OptionSelectedListener optionSelectedListener) {
        super(DynamicComponent.ToggleMessageCompanion.IsEnabledMessage());
        this.IsEnabledMessage = optionSelectedListener;
        this.FlutterError = new ArrayList<>();
    }

    private static OptionsFilterViewHolder ColorUtilsCompanion(ViewGroup p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Context context = p0.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        OptionsFilterViewHolder optionsFilterViewHolder = new OptionsFilterViewHolder(new XPDynamicOptionsFilterView(context, null));
        int i2 = IsEnabledMessage + 103;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return optionsFilterViewHolder;
    }

    private final void IsEnabledMessage() {
        int i = 2 % 2;
        Iterator<T> it = this.FlutterError.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            int i3 = IsEnabledMessage + 79;
            FlutterError = i3 % 128;
            if (i3 % 2 == 0) {
                it.next();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            Object next = it.next();
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            ((OptionsFilterViewHolder) next).IsEnabledMessage().setSelcted(false);
            i2++;
        }
        int i4 = IsEnabledMessage + 105;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0050 A[PHI: r3
      0x0050: PHI (r3v3 br.com.xpinc.stock.dynamic.presentation.adapter.renderers.OptionsFilterRenderer$OptionSelectedListener) = 
      (r3v2 br.com.xpinc.stock.dynamic.presentation.adapter.renderers.OptionsFilterRenderer$OptionSelectedListener)
      (r3v4 br.com.xpinc.stock.dynamic.presentation.adapter.renderers.OptionsFilterRenderer$OptionSelectedListener)
     binds: [B:12:0x004e, B:9:0x0049] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void IsEnabledMessage(br.com.xpinc.stock.dynamic.data.model.SimpleVO r6, final br.com.xpinc.stock.dynamic.presentation.adapter.renderers.OptionsFilterViewHolder r7, final int r8) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r1)
            com.fasterxml.jackson.databind.ObjectMapper r1 = new com.fasterxml.jackson.databind.ObjectMapper
            r1.<init>()
            java.lang.Class<br.com.xpinc.stock.dynamic.data.model.OptionFilterVO> r2 = br.com.xpinc.stock.dynamic.data.model.OptionFilterVO.class
            java.lang.Object r6 = r1.convertValue(r6, r2)
            if (r6 == 0) goto L79
            br.com.xpinc.stock.dynamic.data.model.OptionFilterVO r6 = (br.com.xpinc.stock.dynamic.data.model.OptionFilterVO) r6
            br.com.xpinc.stock.dynamic.component.XPDynamicOptionsFilterView r1 = r7.IsEnabledMessage()
            r1.setOptionFilterVO(r6)
            br.com.xpinc.stock.dynamic.component.XPDynamicOptionsFilterView r1 = r7.IsEnabledMessage()
            br.com.xpinc.stock.dynamic.presentation.adapter.renderers.OptionsFilterRenderer$bindView$1 r2 = new br.com.xpinc.stock.dynamic.presentation.adapter.renderers.OptionsFilterRenderer$bindView$1
            r2.<init>()
            br.com.xpinc.stock.dynamic.component.XPDynamicOptionsFilterView$OptionSelectedListener r2 = (br.com.xpinc.stock.dynamic.component.XPDynamicOptionsFilterView.OptionSelectedListener) r2
            r1.setOptionSelectedListener(r2)
            java.util.ArrayList<br.com.xpinc.stock.dynamic.presentation.adapter.renderers.OptionsFilterViewHolder> r1 = r5.FlutterError
            r1.add(r7)
            int r1 = r5.IsEnabledMessageCompanion
            r2 = 0
            if (r8 != r1) goto L71
            int r1 = br.com.xpinc.stock.dynamic.presentation.adapter.renderers.OptionsFilterRenderer.IsEnabledMessage
            int r3 = r1 + 23
            int r4 = r3 % 128
            br.com.xpinc.stock.dynamic.presentation.adapter.renderers.OptionsFilterRenderer.FlutterError = r4
            int r3 = r3 % r0
            if (r3 != 0) goto L4c
            br.com.xpinc.stock.dynamic.presentation.adapter.renderers.OptionsFilterRenderer$OptionSelectedListener r3 = r5.IsEnabledMessage
            r4 = 49
            int r4 = r4 / r2
            if (r3 == 0) goto L5a
            goto L50
        L4c:
            br.com.xpinc.stock.dynamic.presentation.adapter.renderers.OptionsFilterRenderer$OptionSelectedListener r3 = r5.IsEnabledMessage
            if (r3 == 0) goto L5a
        L50:
            int r1 = r1 + 37
            int r4 = r1 % 128
            br.com.xpinc.stock.dynamic.presentation.adapter.renderers.OptionsFilterRenderer.FlutterError = r4
            int r1 = r1 % r0
            r3.FlutterError(r6, r8)
        L5a:
            br.com.xpinc.stock.dynamic.component.XPDynamicOptionsFilterView r6 = r7.IsEnabledMessage()
            r7 = 1
            r6.setSelcted(r7)
            int r6 = br.com.xpinc.stock.dynamic.presentation.adapter.renderers.OptionsFilterRenderer.FlutterError
            int r6 = r6 + 51
            int r7 = r6 % 128
            br.com.xpinc.stock.dynamic.presentation.adapter.renderers.OptionsFilterRenderer.IsEnabledMessage = r7
            int r6 = r6 % r0
            if (r6 == 0) goto L70
            r6 = 95
            int r6 = r6 / r2
        L70:
            return
        L71:
            br.com.xpinc.stock.dynamic.component.XPDynamicOptionsFilterView r6 = r7.IsEnabledMessage()
            r6.setSelcted(r2)
            return
        L79:
            java.lang.NullPointerException r6 = new java.lang.NullPointerException
            java.lang.String r7 = "null cannot be cast to non-null type br.com.xpinc.stock.dynamic.data.model.OptionFilterVO"
            r6.<init>(r7)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.dynamic.presentation.adapter.renderers.OptionsFilterRenderer.IsEnabledMessage(br.com.xpinc.stock.dynamic.data.model.SimpleVO, br.com.xpinc.stock.dynamic.presentation.adapter.renderers.OptionsFilterViewHolder, int):void");
    }

    public final void ColorUtils(int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError;
        int i4 = i3 + 1;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        this.IsEnabledMessageCompanion = i;
        if (i5 != 0) {
            throw null;
        }
        int i6 = i3 + 15;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
    }

    public final OptionSelectedListener ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 5;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        OptionSelectedListener optionSelectedListener = this.IsEnabledMessage;
        int i5 = i3 + 97;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return optionSelectedListener;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public OptionsFilterRenderer() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
