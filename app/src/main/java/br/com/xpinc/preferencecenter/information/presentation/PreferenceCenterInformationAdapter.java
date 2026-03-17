package br.com.xpinc.preferencecenter.information.presentation;

import android.content.Context;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.mobile.soma.cell.SomaCellListWithIconTwoLineDefaultView;
import br.com.xpinc.preferencecenter.R;
import br.com.xpinc.preferencecenter.information.domain.model.PreferenceCenterInformationItemVO;
import br.com.xpinc.widgets.shared.extensions.ContextExtensionKt;
import com.xpinc.soma.view.StateComponent;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J#\u0010\t\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ#\u0010\f\u001a\u00020\u000b2\n\u0010\u0006\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\f\u001a\u00020\u000b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\u0004\b\f\u0010\u0012R\u001c\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014"}, d2 = {"Lbr/com/xpinc/preferencecenter/information/presentation/PreferenceCenterInformationAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lbr/com/xpinc/preferencecenter/information/presentation/PreferenceCenterInformationAdapter$PreferenceCenterInformationViewHolder;", "<init>", "()V", "Landroid/view/ViewGroup;", "p0", "", "p1", "FlutterError", "(Landroid/view/ViewGroup;)Lbr/com/xpinc/preferencecenter/information/presentation/PreferenceCenterInformationAdapter$PreferenceCenterInformationViewHolder;", "", "ColorUtilsCompanion", "(Lbr/com/xpinc/preferencecenter/information/presentation/PreferenceCenterInformationAdapter$PreferenceCenterInformationViewHolder;I)V", "getItemCount", "()I", "", "Lbr/com/xpinc/preferencecenter/information/domain/model/PreferenceCenterInformationItemVO;", "(Ljava/util/List;)V", "IsEnabledMessage", "Ljava/util/List;", "PreferenceCenterInformationViewHolder"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PreferenceCenterInformationAdapter extends RecyclerView.Adapter<PreferenceCenterInformationViewHolder> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private List<PreferenceCenterInformationItemVO> ColorUtilsCompanion = CollectionsKt.emptyList();

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 39;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        ColorUtilsCompanion((PreferenceCenterInformationViewHolder) viewHolder, i);
        int i5 = FlutterError + 95;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 31;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        PreferenceCenterInformationViewHolder preferenceCenterInformationViewHolderFlutterError = FlutterError(viewGroup);
        if (i4 == 0) {
            throw null;
        }
        int i5 = FlutterError + 31;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return preferenceCenterInformationViewHolderFlutterError;
    }

    private PreferenceCenterInformationViewHolder FlutterError(ViewGroup viewGroup) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        SomaCellListWithIconTwoLineDefaultView somaCellListWithIconTwoLineDefaultView = new SomaCellListWithIconTwoLineDefaultView(context, null, 0, R.style.IsEnabledMessageCompanion, 6, null);
        somaCellListWithIconTwoLineDefaultView.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        PreferenceCenterInformationViewHolder preferenceCenterInformationViewHolder = new PreferenceCenterInformationViewHolder(this, somaCellListWithIconTwoLineDefaultView);
        int i2 = IsEnabledMessageCompanion + 7;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return preferenceCenterInformationViewHolder;
    }

    private void ColorUtilsCompanion(PreferenceCenterInformationViewHolder p0, int p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 93;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        p0.IsEnabledMessageCompanion(this.ColorUtilsCompanion.get(p1));
        int i4 = IsEnabledMessageCompanion + 77;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 63;
        FlutterError = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            this.ColorUtilsCompanion.size();
            obj.hashCode();
            throw null;
        }
        int size = this.ColorUtilsCompanion.size();
        int i3 = IsEnabledMessageCompanion + 31;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            return size;
        }
        obj.hashCode();
        throw null;
    }

    public final void ColorUtilsCompanion(List<PreferenceCenterInformationItemVO> p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 81;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.ColorUtilsCompanion = p0;
            notifyDataSetChanged();
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            this.ColorUtilsCompanion = p0;
            notifyDataSetChanged();
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\f\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/preferencecenter/information/presentation/PreferenceCenterInformationAdapter$PreferenceCenterInformationViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xpinc/mobile/soma/cell/SomaCellListWithIconTwoLineDefaultView;", "p0", "<init>", "(Lbr/com/xpinc/preferencecenter/information/presentation/PreferenceCenterInformationAdapter;Lbr/com/xpinc/mobile/soma/cell/SomaCellListWithIconTwoLineDefaultView;)V", "Lbr/com/xpinc/preferencecenter/information/domain/model/PreferenceCenterInformationItemVO;", "", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/preferencecenter/information/domain/model/PreferenceCenterInformationItemVO;)V", "ColorUtils", "Lbr/com/xpinc/mobile/soma/cell/SomaCellListWithIconTwoLineDefaultView;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class PreferenceCenterInformationViewHolder extends RecyclerView.ViewHolder {
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final SomaCellListWithIconTwoLineDefaultView ColorUtilsCompanion;
        final /* synthetic */ PreferenceCenterInformationAdapter FlutterError;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PreferenceCenterInformationViewHolder(PreferenceCenterInformationAdapter preferenceCenterInformationAdapter, SomaCellListWithIconTwoLineDefaultView somaCellListWithIconTwoLineDefaultView) {
            super(somaCellListWithIconTwoLineDefaultView);
            Intrinsics.checkNotNullParameter(somaCellListWithIconTwoLineDefaultView, "");
            this.FlutterError = preferenceCenterInformationAdapter;
            this.ColorUtilsCompanion = somaCellListWithIconTwoLineDefaultView;
        }

        public final void IsEnabledMessageCompanion(PreferenceCenterInformationItemVO p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 33;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            try {
                String icon = p0.getIcon();
                if (icon != null) {
                    SomaCellListWithIconTwoLineDefaultView somaCellListWithIconTwoLineDefaultView = this.ColorUtilsCompanion;
                    Context context = somaCellListWithIconTwoLineDefaultView.getContext();
                    Context context2 = this.ColorUtilsCompanion.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "");
                    somaCellListWithIconTwoLineDefaultView.setIcon(ContextCompat.getDrawable(context, ContextExtensionKt.IsEnabledMessageCompanion(context2, icon)));
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
            String title = p0.getTitle();
            Object obj = null;
            if (title != null) {
                int i4 = IsEnabledMessageCompanion + 91;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 == 0) {
                    this.ColorUtilsCompanion.setLabel(title);
                    obj.hashCode();
                    throw null;
                }
                this.ColorUtilsCompanion.setLabel(title);
            }
            String description = p0.getDescription();
            if (description != null) {
                this.ColorUtilsCompanion.setValue(description);
            }
            this.ColorUtilsCompanion.setShowChevron(false);
            this.ColorUtilsCompanion.setCurrentState(StateComponent.State.ColorUtilsCompanion);
            int i5 = IsEnabledMessageCompanion + 61;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                throw null;
            }
        }
    }
}
