package br.com.xp.dynamic.presentation.adapter.renderers;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.dynamic.component.XPDynamicCurrencyFormattedInputView;
import br.com.xp.dynamic.data.model.SimpleVO;
import br.com.xp.dynamic.data.model.TextInputVO;
import br.com.xp.dynamic.domain.DynamicComponent;
import br.com.xp.dynamic.presentation.adapter.renderers.QuestionsContract;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010!\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003BA\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012(\b\u0002\u0010\r\u001a\"\u0012\t\u0012\u00070\t¢\u0006\u0002\b\n\u0012\u000b\u0012\t\u0018\u00010\u000b¢\u0006\u0002\b\n\u0012\u0004\u0012\u00020\f\u0018\u00010\b¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J/\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0005\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b \u0010!R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\"R4\u0010\r\u001a\"\u0012\t\u0012\u00070\t¢\u0006\u0002\b\n\u0012\u000b\u0012\t\u0018\u00010\u000b¢\u0006\u0002\b\n\u0012\u0004\u0012\u00020\f\u0018\u00010\b8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\r\u0010#R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00020$8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b%\u0010&"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/CurrencyTextInputViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/ViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/CurrencyTextInputViewHolder;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/QuestionsContract$IViewRenderer;", "Landroid/content/Context;", "context", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "reporter", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "", "", "valueListener", "<init>", "(Landroid/content/Context;Lbr/com/xpinc/mobile/commons/reporter/IReporter;Lkotlin/jvm/functions/Function2;)V", "", "isAnswered", "()Z", "Lbr/com/xp/dynamic/data/model/SimpleVO;", "model", "holder", "isHidden", "", "position", "bindView", "(Lbr/com/xp/dynamic/data/model/SimpleVO;Lbr/com/xp/dynamic/presentation/adapter/renderers/CurrencyTextInputViewHolder;ZI)V", "Landroid/view/ViewGroup;", "parent", "createViewHolder", "(Landroid/view/ViewGroup;)Lbr/com/xp/dynamic/presentation/adapter/renderers/CurrencyTextInputViewHolder;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "Lkotlin/jvm/functions/Function2;", "", "holders", "Ljava/util/List;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CurrencyTextInputViewRenderer extends ViewRenderer<CurrencyTextInputViewHolder> implements QuestionsContract.IViewRenderer {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final Context context;
    private final List<CurrencyTextInputViewHolder> holders;
    private final IReporter reporter;
    private final Function2<Double, String, Unit> valueListener;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ CurrencyTextInputViewRenderer(Context context, IReporter iReporter, Function2 function2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 4) != 0) {
            int i2 = FlutterError + 87;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                throw null;
            }
            int i3 = 2 % 2;
            function2 = null;
        }
        this(context, iReporter, function2);
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* bridge */ /* synthetic */ void bindView(SimpleVO simpleVO, RecyclerView.ViewHolder viewHolder, boolean z, int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 103;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        bindView(simpleVO, (CurrencyTextInputViewHolder) viewHolder, z, i);
        int i5 = IsEnabledMessageCompanion + 97;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* bridge */ /* synthetic */ RecyclerView.ViewHolder createViewHolder(ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = FlutterError + 49;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        CurrencyTextInputViewHolder currencyTextInputViewHolderCreateViewHolder = createViewHolder(viewGroup);
        if (i3 != 0) {
            int i4 = 6 / 0;
        }
        return currencyTextInputViewHolderCreateViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CurrencyTextInputViewRenderer(Context context, IReporter iReporter, Function2<? super Double, ? super String, Unit> function2) {
        super(DynamicComponent.CURRENCYTEXTINPUT.getType());
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        this.context = context;
        this.reporter = iReporter;
        this.valueListener = function2;
        this.holders = new ArrayList();
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.QuestionsContract.IViewRenderer
    public final boolean isAnswered() {
        int i = 2 % 2;
        List<CurrencyTextInputViewHolder> list = this.holders;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (true) {
            boolean z = false;
            if (!it.hasNext()) {
                break;
            }
            int i2 = FlutterError + 125;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            if (((CurrencyTextInputViewHolder) it.next()).getItem().getValue().length() <= 0) {
                int i4 = FlutterError + 101;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
            } else {
                z = true;
            }
            arrayList.add(Boolean.valueOf(z));
            int i6 = FlutterError + 107;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
        }
        boolean z2 = !arrayList.contains(Boolean.FALSE);
        int i8 = IsEnabledMessageCompanion + 27;
        FlutterError = i8 % 128;
        if (i8 % 2 == 0) {
            int i9 = 18 / 0;
        }
        return z2;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final CurrencyTextInputViewHolder createViewHolder(ViewGroup parent) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(parent, "");
        CurrencyTextInputViewHolder currencyTextInputViewHolder = new CurrencyTextInputViewHolder(new XPDynamicCurrencyFormattedInputView(this.reporter, this.context));
        int i2 = FlutterError + 89;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return currencyTextInputViewHolder;
        }
        throw null;
    }

    public final void bindView(SimpleVO model, CurrencyTextInputViewHolder holder, boolean isHidden, int position) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(model, "");
        Intrinsics.checkNotNullParameter(holder, "");
        XPDynamicCurrencyFormattedInputView item = holder.getItem();
        Object objConvertValue = new ObjectMapper().convertValue(model.getValue(), (Class<Object>) TextInputVO.class);
        if (objConvertValue == null) {
            throw new NullPointerException("null cannot be cast to non-null type br.com.xp.dynamic.data.model.TextInputVO");
        }
        int i2 = FlutterError + 7;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        item.setTextInputVO((TextInputVO) objConvertValue);
        holder.getItem().setValueListener(this.valueListener);
        this.holders.add(holder);
        int i4 = IsEnabledMessageCompanion + 33;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public final Context getContext() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 29;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.context;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
