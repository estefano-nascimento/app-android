package br.com.xp.dynamic.presentation.adapter.renderers;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.dynamic.component.XPDynamicOptionsFilterView;
import br.com.xp.dynamic.data.model.OptionFilterVO;
import br.com.xp.dynamic.data.model.SimpleVO;
import br.com.xp.dynamic.domain.DynamicComponent;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001(B\u0013\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J/\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR*\u0010\u001e\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u001cj\b\u0012\u0004\u0012\u00020\u0002`\u001d8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\"\u0010\"\u001a\u00020\f8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/OptionsFilterRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/ViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/OptionsFilterViewHolder;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/OptionsFilterRenderer$OptionSelectedListener;", "optionSelectedListener", "<init>", "(Lbr/com/xp/dynamic/presentation/adapter/renderers/OptionsFilterRenderer$OptionSelectedListener;)V", "Lbr/com/xp/dynamic/data/model/SimpleVO;", "model", "holder", "", "isHidden", "", "position", "", "bindView", "(Lbr/com/xp/dynamic/data/model/SimpleVO;Lbr/com/xp/dynamic/presentation/adapter/renderers/OptionsFilterViewHolder;ZI)V", "Landroid/view/ViewGroup;", "parent", "createViewHolder", "(Landroid/view/ViewGroup;)Lbr/com/xp/dynamic/presentation/adapter/renderers/OptionsFilterViewHolder;", "Lbr/com/xp/dynamic/data/model/OptionFilterVO;", "optionFilterVO", "unselectItens", "(Lbr/com/xp/dynamic/data/model/OptionFilterVO;)V", "Lbr/com/xp/dynamic/presentation/adapter/renderers/OptionsFilterRenderer$OptionSelectedListener;", "getOptionSelectedListener", "()Lbr/com/xp/dynamic/presentation/adapter/renderers/OptionsFilterRenderer$OptionSelectedListener;", "Ljava/util/ArrayList;", "Lkotlin/collections/ColorUtilsCompanion;", "holders", "Ljava/util/ArrayList;", "getHolders", "()Ljava/util/ArrayList;", "selectedPosition", "I", "getSelectedPosition", "()I", "setSelectedPosition", "(I)V", "OptionSelectedListener"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class OptionsFilterRenderer extends ViewRenderer<OptionsFilterViewHolder> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final ArrayList<OptionsFilterViewHolder> holders;
    private final OptionSelectedListener optionSelectedListener;
    private int selectedPosition;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/OptionsFilterRenderer$OptionSelectedListener;", "", "Lbr/com/xp/dynamic/data/model/OptionFilterVO;", "queryString", "", "position", "", "onOptionSelected", "(Lbr/com/xp/dynamic/data/model/OptionFilterVO;I)V", "onItemChosen", "(Lbr/com/xp/dynamic/data/model/OptionFilterVO;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface OptionSelectedListener {
        void onItemChosen(OptionFilterVO queryString);

        void onOptionSelected(OptionFilterVO queryString, int position);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ OptionsFilterRenderer(OptionSelectedListener optionSelectedListener, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = ColorUtils + 59;
            int i3 = i2 % 128;
            FlutterError = i3;
            if (i2 % 2 == 0) {
                throw null;
            }
            int i4 = i3 + 27;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 2 % 2;
            optionSelectedListener = null;
        }
        this(optionSelectedListener);
    }

    public static final /* synthetic */ void access$unselectItens(OptionsFilterRenderer optionsFilterRenderer, OptionFilterVO optionFilterVO) {
        int i = 2 % 2;
        int i2 = ColorUtils + 15;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        optionsFilterRenderer.unselectItens(optionFilterVO);
        int i4 = FlutterError + 75;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* synthetic */ void bindView(SimpleVO simpleVO, RecyclerView.ViewHolder viewHolder, boolean z, int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 51;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        bindView(simpleVO, (OptionsFilterViewHolder) viewHolder, z, i);
        int i5 = ColorUtils + 117;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* synthetic */ RecyclerView.ViewHolder createViewHolder(ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ColorUtils + 35;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        OptionsFilterViewHolder optionsFilterViewHolderCreateViewHolder = createViewHolder(viewGroup);
        if (i3 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = FlutterError + 63;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return optionsFilterViewHolderCreateViewHolder;
    }

    public OptionsFilterRenderer(OptionSelectedListener optionSelectedListener) {
        super(DynamicComponent.OPTIONFILTER.getType());
        this.optionSelectedListener = optionSelectedListener;
        this.holders = new ArrayList<>();
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final OptionsFilterViewHolder createViewHolder(ViewGroup parent) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(parent, "");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        OptionsFilterViewHolder optionsFilterViewHolder = new OptionsFilterViewHolder(new XPDynamicOptionsFilterView(context, null));
        int i2 = ColorUtils + 49;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 66 / 0;
        }
        return optionsFilterViewHolder;
    }

    private final void unselectItens(OptionFilterVO optionFilterVO) {
        int i = 2 % 2;
        int i2 = FlutterError + 111;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int i4 = 0;
        for (Object obj : this.holders) {
            int i5 = ColorUtils + 115;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            if (i4 < 0) {
                int i7 = FlutterError + 67;
                ColorUtils = i7 % 128;
                int i8 = i7 % 2;
                CollectionsKt.throwIndexOverflow();
            }
            ((OptionsFilterViewHolder) obj).getView().setSelcted(false);
            i4++;
        }
    }

    public final void bindView(SimpleVO model, final OptionsFilterViewHolder holder, boolean isHidden, final int position) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(model, "");
        Intrinsics.checkNotNullParameter(holder, "");
        Object objConvertValue = new ObjectMapper().convertValue(model, (Class<Object>) OptionFilterVO.class);
        if (objConvertValue == null) {
            throw new NullPointerException("null cannot be cast to non-null type br.com.xp.dynamic.data.model.OptionFilterVO");
        }
        final OptionFilterVO optionFilterVO = (OptionFilterVO) objConvertValue;
        holder.getView().setOptionFilterVO(optionFilterVO);
        holder.getView().setOptionSelectedListener(new XPDynamicOptionsFilterView.OptionSelectedListener() { // from class: br.com.xp.dynamic.presentation.adapter.renderers.OptionsFilterRenderer.bindView.1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // br.com.xp.dynamic.component.XPDynamicOptionsFilterView.OptionSelectedListener
            public final void onOptionSelected() {
                int i2 = 2 % 2;
                OptionsFilterRenderer.access$unselectItens(OptionsFilterRenderer.this, optionFilterVO);
                OptionSelectedListener optionSelectedListener = OptionsFilterRenderer.this.getOptionSelectedListener();
                if (optionSelectedListener != null) {
                    int i3 = ColorUtilsCompanion + 75;
                    IsEnabledMessage = i3 % 128;
                    if (i3 % 2 != 0) {
                        optionSelectedListener.onOptionSelected(optionFilterVO, position);
                        throw null;
                    }
                    optionSelectedListener.onOptionSelected(optionFilterVO, position);
                }
                holder.getView().setSelcted(true);
                int i4 = ColorUtilsCompanion + 1;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 31 / 0;
                }
            }

            @Override // br.com.xp.dynamic.component.XPDynamicOptionsFilterView.OptionSelectedListener
            public final void onItemChosen() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 59;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    OptionsFilterRenderer.this.getOptionSelectedListener();
                    throw null;
                }
                OptionSelectedListener optionSelectedListener = OptionsFilterRenderer.this.getOptionSelectedListener();
                if (optionSelectedListener != null) {
                    int i4 = ColorUtilsCompanion + 33;
                    IsEnabledMessage = i4 % 128;
                    if (i4 % 2 != 0) {
                        optionSelectedListener.onItemChosen(optionFilterVO);
                        throw null;
                    }
                    optionSelectedListener.onItemChosen(optionFilterVO);
                }
                int i5 = IsEnabledMessage + 15;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        this.holders.add(holder);
        if (position != this.selectedPosition) {
            holder.getView().setSelcted(false);
            return;
        }
        OptionSelectedListener optionSelectedListener = this.optionSelectedListener;
        if (optionSelectedListener != null) {
            int i2 = ColorUtils + 85;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            optionSelectedListener.onOptionSelected(optionFilterVO, position);
            int i4 = FlutterError + 87;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
        }
        holder.getView().setSelcted(true);
        int i6 = FlutterError + 115;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
    }

    public final void setSelectedPosition(int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 45;
        int i4 = i3 % 128;
        ColorUtils = i4;
        int i5 = i3 % 2;
        this.selectedPosition = i;
        if (i5 != 0) {
            int i6 = 94 / 0;
        }
        int i7 = i4 + 19;
        FlutterError = i7 % 128;
        if (i7 % 2 == 0) {
            throw null;
        }
    }

    public final int getSelectedPosition() {
        int i = 2 % 2;
        int i2 = ColorUtils + 37;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        int i5 = this.selectedPosition;
        int i6 = i3 + 57;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final OptionSelectedListener getOptionSelectedListener() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 55;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        OptionSelectedListener optionSelectedListener = this.optionSelectedListener;
        int i5 = i2 + 95;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return optionSelectedListener;
    }

    public final ArrayList<OptionsFilterViewHolder> getHolders() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 91;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        ArrayList<OptionsFilterViewHolder> arrayList = this.holders;
        int i5 = i2 + 85;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return arrayList;
    }

    public OptionsFilterRenderer() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
