package br.com.xpinc.financecomponenents.recycler.home;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.financecomponenents.patterns.IActionClickListener;
import br.com.xpinc.financecomponenents.recycler.home.model.Service;
import br.com.xpinc.financecomponenents.shortcut.SomaServiceShortcutView;
import com.dynatrace.android.callback.Callback;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u001aB\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ#\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0004\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\rJ#\u0010\u000f\u001a\u00020\u000e2\n\u0010\u0004\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\u0004\b\u000f\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0014R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00120\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018"}, d2 = {"Lbr/com/xpinc/financecomponenents/recycler/home/ServiceAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lbr/com/xpinc/financecomponenents/recycler/home/ServiceAdapter$ServiceViewHolder;", "Lbr/com/xpinc/financecomponenents/patterns/IActionClickListener;", "p0", "<init>", "(Lbr/com/xpinc/financecomponenents/patterns/IActionClickListener;)V", "", "getItemCount", "()I", "Landroid/view/ViewGroup;", "p1", "ColorUtils", "(Landroid/view/ViewGroup;)Lbr/com/xpinc/financecomponenents/recycler/home/ServiceAdapter$ServiceViewHolder;", "", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/financecomponenents/recycler/home/ServiceAdapter$ServiceViewHolder;I)V", "", "Lbr/com/xpinc/financecomponenents/recycler/home/model/Service;", "(Ljava/util/List;)V", "Lbr/com/xpinc/financecomponenents/patterns/IActionClickListener;", "ColorUtilsCompanion", "", "IsEnabledMessage", "Ljava/util/List;", "FlutterError", "ServiceViewHolder"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ServiceAdapter extends RecyclerView.Adapter<ServiceViewHolder> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final IActionClickListener ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final List<Service> FlutterError;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 71;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        IsEnabledMessageCompanion((ServiceViewHolder) viewHolder, i);
        int i5 = ColorUtilsCompanion + 45;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 87;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        ServiceViewHolder serviceViewHolderColorUtils = ColorUtils(viewGroup);
        int i5 = ColorUtilsCompanion + 75;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return serviceViewHolderColorUtils;
        }
        throw null;
    }

    public ServiceAdapter(IActionClickListener iActionClickListener) {
        Intrinsics.checkNotNullParameter(iActionClickListener, "");
        this.ColorUtilsCompanion = iActionClickListener;
        this.FlutterError = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 109;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            this.FlutterError.size();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int size = this.FlutterError.size();
        int i3 = IsEnabledMessageCompanion + 51;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return size;
    }

    private ServiceViewHolder ColorUtils(ViewGroup viewGroup) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        ServiceViewHolder serviceViewHolder = new ServiceViewHolder(this, new SomaServiceShortcutView(context, null, 0, 6, null));
        int i2 = IsEnabledMessageCompanion + 101;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return serviceViewHolder;
    }

    private void IsEnabledMessageCompanion(ServiceViewHolder p0, final int p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        p0.ColorUtils(this.FlutterError.get(p1));
        p0.itemView.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.financecomponenents.recycler.home.ServiceAdapter$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 87;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 == 0) {
                    ServiceAdapter.ColorUtilsCompanion(this.ColorUtils, p1, view);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                ServiceAdapter.ColorUtilsCompanion(this.ColorUtils, p1, view);
                int i4 = ColorUtilsCompanion + 39;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
            }
        });
        int i2 = IsEnabledMessageCompanion + 85;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    private static final void IsEnabledMessage(ServiceAdapter serviceAdapter, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 63;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Intrinsics.checkNotNullParameter(serviceAdapter, "");
        serviceAdapter.ColorUtilsCompanion.ColorUtilsCompanion(serviceAdapter.FlutterError.get(i).getAction());
        int i5 = IsEnabledMessageCompanion + 97;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void IsEnabledMessageCompanion(List<Service> p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 27;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        List<Service> list = this.FlutterError;
        list.clear();
        list.addAll(p0);
        notifyDataSetChanged();
        int i4 = ColorUtilsCompanion + 125;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/financecomponenents/recycler/home/ServiceAdapter$ServiceViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xpinc/financecomponenents/shortcut/SomaServiceShortcutView;", "p0", "<init>", "(Lbr/com/xpinc/financecomponenents/recycler/home/ServiceAdapter;Lbr/com/xpinc/financecomponenents/shortcut/SomaServiceShortcutView;)V", "Lbr/com/xpinc/financecomponenents/recycler/home/model/Service;", "", "ColorUtils", "(Lbr/com/xpinc/financecomponenents/recycler/home/model/Service;)V", "IsEnabledMessageCompanion", "Lbr/com/xpinc/financecomponenents/shortcut/SomaServiceShortcutView;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class ServiceViewHolder extends RecyclerView.ViewHolder {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;
        final /* synthetic */ ServiceAdapter FlutterError;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final SomaServiceShortcutView FlutterError;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ServiceViewHolder(ServiceAdapter serviceAdapter, SomaServiceShortcutView somaServiceShortcutView) {
            super(somaServiceShortcutView);
            Intrinsics.checkNotNullParameter(somaServiceShortcutView, "");
            this.FlutterError = serviceAdapter;
            this.FlutterError = somaServiceShortcutView;
        }

        public final void ColorUtils(Service p0) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 53;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                SomaServiceShortcutView somaServiceShortcutView = this.FlutterError;
                somaServiceShortcutView.setTitle(p0.getTitle());
                somaServiceShortcutView.setDescription(p0.getDescription());
                somaServiceShortcutView.setIconRes(Integer.valueOf(p0.getIconRes()));
                somaServiceShortcutView.setHasNewIndicator(p0.getHasNewIndicator());
                return;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            SomaServiceShortcutView somaServiceShortcutView2 = this.FlutterError;
            somaServiceShortcutView2.setTitle(p0.getTitle());
            somaServiceShortcutView2.setDescription(p0.getDescription());
            somaServiceShortcutView2.setIconRes(Integer.valueOf(p0.getIconRes()));
            somaServiceShortcutView2.setHasNewIndicator(p0.getHasNewIndicator());
            int i3 = 46 / 0;
        }
    }

    private static /* synthetic */ void FlutterError(ServiceAdapter serviceAdapter, int i, View view) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 35;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        Callback.onClick_enter(view);
        try {
            IsEnabledMessage(serviceAdapter, i);
            Callback.onClick_exit();
            int i5 = ColorUtilsCompanion + 109;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public static /* synthetic */ void ColorUtilsCompanion(ServiceAdapter serviceAdapter, int i, View view) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 117;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        FlutterError(serviceAdapter, i, view);
        if (i4 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
