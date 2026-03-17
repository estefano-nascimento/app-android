package com.pierfrancescosoffritti.androidyoutubeplayer.core.ui.menu.defaultMenu;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.pierfrancescosoffritti.androidyoutubeplayer.R;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.ui.menu.MenuItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\b\u0000\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u0012B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011"}, d2 = {"Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/ui/menu/defaultMenu/MenuAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/ui/menu/defaultMenu/MenuAdapter$ViewHolder;", "Landroid/content/Context;", "p0", "", "Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/ui/menu/MenuItem;", "p1", "<init>", "(Landroid/content/Context;Ljava/util/List;)V", "", "getItemCount", "()I", "IsEnabledMessageCompanion", "Landroid/content/Context;", "FlutterError", "ColorUtils", "Ljava/util/List;", "ViewHolder"}, k = 1, mv = {2, 2, 0})
public final class MenuAdapter extends RecyclerView.Adapter<ViewHolder> {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final List<MenuItem> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Context FlutterError;

    public MenuAdapter(Context context, List<MenuItem> list) {
        this.FlutterError = context;
        this.IsEnabledMessageCompanion = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        ViewHolder viewHolder2 = (ViewHolder) viewHolder;
        viewHolder2.ColorUtilsCompanion.setOnClickListener(this.IsEnabledMessageCompanion.get(i).ColorUtilsCompanion);
        viewHolder2.IsEnabledMessageCompanion.setText(this.IsEnabledMessageCompanion.get(i).IsEnabledMessage);
        Integer num = this.IsEnabledMessageCompanion.get(i).FlutterError;
        if (num != null) {
            viewHolder2.IsEnabledMessageCompanion.setCompoundDrawablesWithIntrinsicBounds(ContextCompat.getDrawable(this.FlutterError, num.intValue()), (Drawable) null, (Drawable) null, (Drawable) null);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.IsEnabledMessageCompanion.size();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b\u0080\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\b\u001a\u00020\u00028\u0007¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0006\u001a\u00020\t8\u0007¢\u0006\u0006\n\u0004\b\b\u0010\n"}, d2 = {"Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/ui/menu/defaultMenu/MenuAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "p0", "<init>", "(Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/ui/menu/defaultMenu/MenuAdapter;Landroid/view/View;)V", "IsEnabledMessageCompanion", "Landroid/view/View;", "ColorUtilsCompanion", "Landroid/widget/TextView;", "Landroid/widget/TextView;"}, k = 1, mv = {2, 2, 0})
    public final class ViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        final TextView IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        final View ColorUtilsCompanion;

        public ViewHolder(View view) {
            super(view);
            this.ColorUtilsCompanion = view;
            View viewFindViewById = view.findViewById(R.id.WakelockPlusApiCompanionExternalSyntheticLambda0);
            Intrinsics.checkExpressionValueIsNotNull(viewFindViewById, "");
            this.IsEnabledMessageCompanion = (TextView) viewFindViewById;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.ColorUtilsCompanion, viewGroup, false);
        Intrinsics.checkExpressionValueIsNotNull(viewInflate, "");
        return new ViewHolder(viewInflate);
    }
}
