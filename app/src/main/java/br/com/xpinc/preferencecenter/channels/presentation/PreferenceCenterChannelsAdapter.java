package br.com.xpinc.preferencecenter.channels.presentation;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterDataVO;
import br.com.xpinc.preferencecenter.channels.presentation.viewholders.ChannelsViewHolderHelper;
import com.xpinc.soma.progress.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010!\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001fB#\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\f\u001a\u00020\u00072\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0004\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00122\u0006\u0010\b\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0013\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0010\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR \u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001cR\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00060\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001e"}, d2 = {"Lbr/com/xpinc/preferencecenter/channels/presentation/PreferenceCenterChannelsAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lbr/com/xpinc/preferencecenter/channels/presentation/PreferenceCenterChannelsAdapter$ChannelsViewHolder;", "Lbr/com/xpinc/preferencecenter/channels/presentation/viewholders/ChannelsViewHolderHelper;", "p0", "Lkotlin/Function1;", "Lbr/com/xpinc/preferencecenter/channels/domain/model/PreferenceCenterDataVO;", "", "p1", "<init>", "(Lbr/com/xpinc/preferencecenter/channels/presentation/viewholders/ChannelsViewHolderHelper;Lkotlin/jvm/functions/Function1;)V", "", "ColorUtils", "(Ljava/util/List;)V", "", "", "IsEnabledMessageCompanion", "(I)Z", "Landroid/view/ViewGroup;", "FlutterError", "(Landroid/view/ViewGroup;I)Lbr/com/xpinc/preferencecenter/channels/presentation/PreferenceCenterChannelsAdapter$ChannelsViewHolder;", "(Lbr/com/xpinc/preferencecenter/channels/presentation/PreferenceCenterChannelsAdapter$ChannelsViewHolder;I)V", "getItemCount", "()I", "getItemViewType", "(I)I", "ColorUtilsCompanion", "Lbr/com/xpinc/preferencecenter/channels/presentation/viewholders/ChannelsViewHolderHelper;", "Lkotlin/jvm/functions/Function1;", "", "Ljava/util/List;", "ChannelsViewHolder"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PreferenceCenterChannelsAdapter extends RecyclerView.Adapter<ChannelsViewHolder> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final Function1<PreferenceCenterDataVO, Unit> ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final ChannelsViewHolderHelper IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final List<PreferenceCenterDataVO> ColorUtilsCompanion;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 123;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        FlutterError((ChannelsViewHolder) viewHolder, i);
        if (i4 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 101;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        ChannelsViewHolder channelsViewHolderFlutterError = FlutterError(viewGroup, i);
        int i5 = IsEnabledMessage + 91;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return channelsViewHolderFlutterError;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PreferenceCenterChannelsAdapter(ChannelsViewHolderHelper channelsViewHolderHelper, Function1<? super PreferenceCenterDataVO, Unit> function1) {
        Intrinsics.checkNotNullParameter(channelsViewHolderHelper, "");
        Intrinsics.checkNotNullParameter(function1, "");
        this.IsEnabledMessageCompanion = channelsViewHolderHelper;
        this.ColorUtils = function1;
        this.ColorUtilsCompanion = new ArrayList();
    }

    public final void ColorUtils(List<? extends PreferenceCenterDataVO> p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 3;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.ColorUtilsCompanion.clear();
            this.ColorUtilsCompanion.addAll(p0);
            notifyDataSetChanged();
            return;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtilsCompanion.clear();
        this.ColorUtilsCompanion.addAll(p0);
        notifyDataSetChanged();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean IsEnabledMessageCompanion(int p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 119;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Object[] objArr = {Reflection.getOrCreateKotlinClass(this.ColorUtilsCompanion.get(p0).getClass())};
            return ((Boolean) ChannelsViewHolderHelper.ColorUtils(R.ColorUtilsCompanion(), R.ColorUtilsCompanion(), R.ColorUtilsCompanion(), objArr, -1746249244, 1746249244, R.ColorUtilsCompanion())).booleanValue();
        }
        Object[] objArr2 = {Reflection.getOrCreateKotlinClass(this.ColorUtilsCompanion.get(p0).getClass())};
        int i3 = 6 / 0;
        return ((Boolean) ChannelsViewHolderHelper.ColorUtils(R.ColorUtilsCompanion(), R.ColorUtilsCompanion(), R.ColorUtilsCompanion(), objArr2, -1746249244, 1746249244, R.ColorUtilsCompanion())).booleanValue();
    }

    private ChannelsViewHolder FlutterError(ViewGroup p0, int p1) {
        int i = 2 % 2;
        int i2 = FlutterError + 53;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        ChannelsViewHolder channelsViewHolderColorUtils = this.IsEnabledMessageCompanion.ColorUtils(p0, p1, this.ColorUtils);
        int i4 = IsEnabledMessage + 67;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return channelsViewHolderColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private void FlutterError(ChannelsViewHolder p0, int p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 59;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            p0.ColorUtils(this.ColorUtilsCompanion.get(p1));
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            p0.ColorUtils(this.ColorUtilsCompanion.get(p1));
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 37;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int size = this.ColorUtilsCompanion.size();
        int i4 = FlutterError + 73;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return size;
        }
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 43;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iIsEnabledMessage = ChannelsViewHolderHelper.IsEnabledMessage((KClass<? extends PreferenceCenterDataVO>) Reflection.getOrCreateKotlinClass(this.ColorUtilsCompanion.get(p0).getClass()));
        int i4 = IsEnabledMessage + 3;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return iIsEnabledMessage;
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006H&¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/xpinc/preferencecenter/channels/presentation/PreferenceCenterChannelsAdapter$ChannelsViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "p0", "<init>", "(Landroid/view/View;)V", "Lbr/com/xpinc/preferencecenter/channels/domain/model/PreferenceCenterDataVO;", "", "ColorUtils", "(Lbr/com/xpinc/preferencecenter/channels/domain/model/PreferenceCenterDataVO;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static abstract class ChannelsViewHolder extends RecyclerView.ViewHolder {
        public abstract void ColorUtils(PreferenceCenterDataVO p0);

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ChannelsViewHolder(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "");
        }
    }
}
