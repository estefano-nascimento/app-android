package br.com.xp.components;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.xpviewcomponents.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u0000 \u00162\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0016\u0017B%\u0012\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00038\u0006¢\u0006\u0006\n\u0004\b\u0010\u0010\u0012R\u0011\u0010\u0015\u001a\u00020\u00068\u0006¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014"}, d2 = {"Lbr/com/xp/components/SimpleAdditionalDataAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lbr/com/xp/components/SimpleAdditionalDataAdapter$MyViewHolder;", "", "", "p0", "", "p1", "<init>", "(Ljava/util/List;I)V", "Landroid/view/ViewGroup;", "IsEnabledMessageCompanion", "(Landroid/view/ViewGroup;)Lbr/com/xp/components/SimpleAdditionalDataAdapter$MyViewHolder;", "getItemCount", "()I", "", "ColorUtilsCompanion", "(Lbr/com/xp/components/SimpleAdditionalDataAdapter$MyViewHolder;I)V", "Ljava/util/List;", "FlutterError", "I", "IsEnabledMessage", "Companion", "MyViewHolder"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SimpleAdditionalDataAdapter extends RecyclerView.Adapter<MyViewHolder> {
    private static int ColorUtils = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final List<List<String>> FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final int IsEnabledMessage;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SimpleAdditionalDataAdapter(List list, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 2) != 0) {
            int i3 = WakelockPlusApi + 35;
            int i4 = i3 % 128;
            ColorUtils = i4;
            int i5 = i3 % 2;
            int i6 = i4 + 45;
            WakelockPlusApi = i6 % 128;
            if (i6 % 2 != 0) {
                int i7 = 2 % 2;
            }
            i = 1;
        }
        this(list, i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 111;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        ColorUtilsCompanion((MyViewHolder) viewHolder, i);
        if (i4 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i5 = WakelockPlusApi + 109;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApi + 35;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        MyViewHolder myViewHolderIsEnabledMessageCompanion = IsEnabledMessageCompanion(viewGroup);
        int i5 = WakelockPlusApi + 45;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return myViewHolderIsEnabledMessageCompanion;
        }
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SimpleAdditionalDataAdapter(List<? extends List<String>> list, int i) {
        Intrinsics.checkNotNullParameter(list, "");
        this.FlutterError = list;
        this.IsEnabledMessage = i;
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/components/SimpleAdditionalDataAdapter$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private MyViewHolder IsEnabledMessageCompanion(ViewGroup viewGroup) {
        View viewInflate;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        if (this.IsEnabledMessage == 1) {
            int i2 = WakelockPlusApi + 97;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            viewInflate = layoutInflaterFrom.inflate(R.layout._BOUNDARY, viewGroup, false);
        } else {
            viewInflate = layoutInflaterFrom.inflate(R.layout.ICustomTabsCallbackDefault, viewGroup, false);
        }
        MyViewHolder myViewHolder = new MyViewHolder(viewInflate);
        int i4 = ColorUtils + 73;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return myViewHolder;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 71;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            this.FlutterError.size();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int size = this.FlutterError.size();
        int i3 = WakelockPlusApi + 89;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return size;
    }

    private void ColorUtilsCompanion(MyViewHolder p0, int p1) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 121;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            p0.IsEnabledMessage(this.FlutterError.get(p1));
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        p0.IsEnabledMessage(this.FlutterError.get(p1));
        int i3 = ColorUtils + 23;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\t\u001a\u00020\b2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\r\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xp/components/SimpleAdditionalDataAdapter$MyViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "p0", "<init>", "(Landroid/view/View;)V", "", "", "", "IsEnabledMessage", "(Ljava/util/List;)V", "ColorUtils", "Landroid/view/View;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class MyViewHolder extends RecyclerView.ViewHolder {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final View ColorUtilsCompanion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MyViewHolder(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "");
            this.ColorUtilsCompanion = view;
        }

        public final void IsEnabledMessage(List<String> p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 51;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            ((TextView) this.ColorUtilsCompanion.findViewById(R.id.INotificationSideChannel_Parcel)).setText(p0.get(0));
            ((TextView) this.ColorUtilsCompanion.findViewById(R.id.INotificationSideChannelStub)).setText(p0.get(1));
            this.ColorUtilsCompanion.setEnabled(false);
            this.ColorUtilsCompanion.setOnClickListener(null);
            int i4 = ColorUtilsCompanion + 67;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    static {
        int i = IsEnabledMessage + 99;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }
}
