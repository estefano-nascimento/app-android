package br.com.xp.components.radio;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.components.XPCheckItemView;
import br.com.xp.components.XPCheckboxButton;
import br.com.xp.components.radio.RadioAdapter;
import br.com.xp.components.radio.model.RadioItem;
import br.com.xp.xpviewcomponents.R;
import com.dynatrace.android.callback.Callback;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.android.extensions.LayoutContainer;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u0019B-\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\f\u001a\u00020\b2\n\u0010\u0005\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0011\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0013\u0010\u000fR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0014R%\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u00068\u0007¢\u0006\f\n\u0004\b\u000e\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0011\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u0018"}, d2 = {"Lbr/com/xp/components/radio/RadioAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lbr/com/xp/components/radio/RadioAdapter$ViewHolder;", "", "Lbr/com/xp/components/radio/model/RadioItem;", "p0", "Lkotlin/Function1;", "", "", "p1", "<init>", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", "FlutterError", "(Lbr/com/xp/components/radio/RadioAdapter$ViewHolder;I)V", "IsEnabledMessageCompanion", "()I", "Landroid/view/ViewGroup;", "IsEnabledMessage", "(Landroid/view/ViewGroup;)Lbr/com/xp/components/radio/RadioAdapter$ViewHolder;", "getItemCount", "Ljava/util/List;", "Lkotlin/jvm/functions/Function1;", "ColorUtils", "()Lkotlin/jvm/functions/Function1;", "I", "ViewHolder"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RadioAdapter extends RecyclerView.Adapter<ViewHolder> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private int IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final List<RadioItem> FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Function1<Integer, Unit> ColorUtils;

    /* JADX WARN: Multi-variable type inference failed */
    private RadioAdapter(List<RadioItem> list, Function1<? super Integer, Unit> function1) {
        Object next;
        int id;
        Intrinsics.checkNotNullParameter(list, "");
        this.FlutterError = list;
        this.ColorUtils = function1;
        Iterator<T> it = list.iterator();
        int i = 2 % 2;
        while (true) {
            if (!it.hasNext()) {
                int i2 = ColorUtils + 17;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                next = null;
                break;
            }
            next = it.next();
            if (((RadioItem) next).getSelected()) {
                break;
            }
        }
        RadioItem radioItem = (RadioItem) next;
        if (radioItem != null) {
            id = radioItem.getId();
        } else {
            int i4 = ColorUtils + 3;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            id = -1;
        }
        this.IsEnabledMessage = id;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ RadioAdapter(List list, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            int i2 = ColorUtils + 117;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 51;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
            function1 = null;
        }
        this(list, function1);
    }

    public static final /* synthetic */ int access$getSelectedItem$p(RadioAdapter radioAdapter) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 53;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        int i5 = radioAdapter.IsEnabledMessage;
        int i6 = i2 + 95;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public static final /* synthetic */ void access$setSelectedItem$p(RadioAdapter radioAdapter, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 105;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        radioAdapter.IsEnabledMessage = i;
        if (i4 == 0) {
            int i5 = 5 / 0;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 7;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        FlutterError((ViewHolder) viewHolder, i);
        int i5 = ColorUtils + 73;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 85 / 0;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 103;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        ViewHolder viewHolderIsEnabledMessage = IsEnabledMessage(viewGroup);
        if (i4 != 0) {
            int i5 = 76 / 0;
        }
        int i6 = ColorUtils + 113;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 73 / 0;
        }
        return viewHolderIsEnabledMessage;
    }

    private void FlutterError(ViewHolder p0, int p1) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 101;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            p0.ColorUtilsCompanion(this.FlutterError.get(p1));
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        p0.ColorUtilsCompanion(this.FlutterError.get(p1));
        int i3 = ColorUtilsCompanion + 89;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
    }

    private ViewHolder IsEnabledMessage(ViewGroup viewGroup) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "");
        View viewInflate = layoutInflaterFrom.inflate(R.layout.ArtificialStackFrames, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "");
        ViewHolder viewHolder = new ViewHolder(this, viewInflate);
        int i2 = ColorUtils + 107;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return viewHolder;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 73;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int size = this.FlutterError.size();
        int i4 = ColorUtilsCompanion + 111;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return size;
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\r\u001a\u00020\u00038\u0006¢\u0006\u0006\n\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xp/components/radio/RadioAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lkotlinx/android/extensions/LayoutContainer;", "Landroid/view/View;", "p0", "<init>", "(Lbr/com/xp/components/radio/RadioAdapter;Landroid/view/View;)V", "Lbr/com/xp/components/radio/model/RadioItem;", "", "ColorUtilsCompanion", "(Lbr/com/xp/components/radio/model/RadioItem;)V", "IsEnabledMessage", "Landroid/view/View;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class ViewHolder extends RecyclerView.ViewHolder implements LayoutContainer {
        private static int ColorUtils = 1;
        private static int FlutterError;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final View ColorUtils;
        final /* synthetic */ RadioAdapter IsEnabledMessageCompanion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(RadioAdapter radioAdapter, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "");
            this.IsEnabledMessageCompanion = radioAdapter;
            this.ColorUtils = view;
        }

        private static final void ColorUtilsCompanion(RadioAdapter radioAdapter, RadioItem radioItem) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(radioAdapter, "");
            Intrinsics.checkNotNullParameter(radioItem, "");
            RadioAdapter.access$setSelectedItem$p(radioAdapter, radioItem.getId());
            Function1<Integer, Unit> function1ColorUtils = radioAdapter.ColorUtils();
            if (function1ColorUtils != null) {
                int i2 = ColorUtils + 65;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                function1ColorUtils.invoke(Integer.valueOf(radioItem.getId()));
                int i4 = ColorUtils + 5;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
            }
            radioAdapter.notifyDataSetChanged();
        }

        public final void ColorUtilsCompanion(final RadioItem p0) {
            boolean z;
            int i = 2 % 2;
            int i2 = ColorUtils + 97;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            XPCheckItemView xPCheckItemView = (XPCheckItemView) this.itemView.findViewById(R.id.WakelockPlusApiCompanioncodec2);
            XPCheckboxButton xPCheckboxButton = (XPCheckboxButton) xPCheckItemView.findViewById(R.id.ITrustedWebActivityCallbackDefault);
            xPCheckItemView.setTitle(p0.getTitle());
            if (p0.getId() == RadioAdapter.access$getSelectedItem$p(this.IsEnabledMessageCompanion)) {
                int i4 = FlutterError + 45;
                int i5 = i4 % 128;
                ColorUtils = i5;
                int i6 = i4 % 2;
                int i7 = i5 + 95;
                FlutterError = i7 % 128;
                int i8 = i7 % 2;
                z = true;
            } else {
                z = false;
            }
            xPCheckItemView.setSelectedRadio(z);
            this.itemView.setOnClickListener(null);
            xPCheckboxButton.setOnClickListener(null);
            final RadioAdapter radioAdapter = this.IsEnabledMessageCompanion;
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: br.com.xp.components.radio.RadioAdapter$ViewHolder$$ExternalSyntheticLambda0
                private static int ColorUtilsCompanion = 0;
                private static int IsEnabledMessageCompanion = 1;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i9 = 2 % 2;
                    int i10 = ColorUtilsCompanion + 69;
                    IsEnabledMessageCompanion = i10 % 128;
                    int i11 = i10 % 2;
                    RadioAdapter radioAdapter2 = radioAdapter;
                    if (i11 != 0) {
                        RadioAdapter.ViewHolder.m130$r8$lambda$n8XFAlY09N_CNbnE1CzkPldDsE(radioAdapter2, p0, view);
                        return;
                    }
                    RadioAdapter.ViewHolder.m130$r8$lambda$n8XFAlY09N_CNbnE1CzkPldDsE(radioAdapter2, p0, view);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
            };
            this.itemView.setOnClickListener(onClickListener);
            xPCheckboxButton.setOnClickListener(onClickListener);
            int i9 = FlutterError + 9;
            ColorUtils = i9 % 128;
            int i10 = i9 % 2;
        }

        private static /* synthetic */ void ColorUtils(RadioAdapter radioAdapter, RadioItem radioItem, View view) {
            int i = 2 % 2;
            int i2 = ColorUtils + 71;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Callback.onClick_enter(view);
            try {
                ColorUtilsCompanion(radioAdapter, radioItem);
                Callback.onClick_exit();
                int i4 = FlutterError + 77;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
            } catch (Throwable th) {
                Callback.onClick_exit();
                throw th;
            }
        }

        /* JADX INFO: renamed from: $r8$lambda$n8XFAlY09N_CNbn-E1CzkPldDsE, reason: not valid java name */
        public static /* synthetic */ void m130$r8$lambda$n8XFAlY09N_CNbnE1CzkPldDsE(RadioAdapter radioAdapter, RadioItem radioItem, View view) {
            int i = 2 % 2;
            int i2 = FlutterError + 93;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            ColorUtils(radioAdapter, radioItem, view);
            if (i3 == 0) {
                int i4 = 99 / 0;
            }
            int i5 = FlutterError + 97;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
        }
    }

    public final int IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 15;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.IsEnabledMessage;
        int i6 = i3 + 103;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final Function1<Integer, Unit> ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 117;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        Function1<Integer, Unit> function1 = this.ColorUtils;
        int i5 = i2 + 103;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return function1;
    }
}
