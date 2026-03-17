package com.pierfrancescosoffritti.androidyoutubeplayer.core.ui.menu.defaultMenu;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.pierfrancescosoffritti.androidyoutubeplayer.R;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.ui.menu.MenuItem;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.ui.menu.YouTubePlayerMenu;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u000fR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u0011"}, d2 = {"Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/ui/menu/defaultMenu/DefaultYouTubePlayerMenu;", "Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/ui/menu/YouTubePlayerMenu;", "Landroid/content/Context;", "p0", "<init>", "(Landroid/content/Context;)V", "Landroid/view/View;", "", "FlutterError", "(Landroid/view/View;)V", "IsEnabledMessage", "Landroid/content/Context;", "ColorUtilsCompanion", "Ljava/util/ArrayList;", "Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/ui/menu/MenuItem;", "Ljava/util/ArrayList;", "Landroid/widget/PopupWindow;", "Landroid/widget/PopupWindow;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 2, 0})
public final class DefaultYouTubePlayerMenu implements YouTubePlayerMenu {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private PopupWindow IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final ArrayList<MenuItem> IsEnabledMessage = new ArrayList<>();

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Context ColorUtilsCompanion;

    public DefaultYouTubePlayerMenu(Context context) {
        this.ColorUtilsCompanion = context;
    }

    @Override // com.pierfrancescosoffritti.androidyoutubeplayer.core.ui.menu.YouTubePlayerMenu
    public final void FlutterError(View p0) {
        Object systemService = this.ColorUtilsCompanion.getSystemService("layout_inflater");
        if (systemService == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.view.LayoutInflater");
        }
        View viewInflate = ((LayoutInflater) systemService).inflate(R.layout.FlutterError, (ViewGroup) null);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(R.id.WakelockPlusApiCompanioncodec2);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "");
        recyclerView.setLayoutManager(new LinearLayoutManager(this.ColorUtilsCompanion));
        recyclerView.setAdapter(new MenuAdapter(this.ColorUtilsCompanion, this.IsEnabledMessage));
        recyclerView.setHasFixedSize(true);
        PopupWindow popupWindow = new PopupWindow(viewInflate, -2, -2);
        popupWindow.setContentView(viewInflate);
        popupWindow.setFocusable(true);
        popupWindow.setWidth(-2);
        popupWindow.setHeight(-2);
        this.IsEnabledMessageCompanion = popupWindow;
        popupWindow.showAsDropDown(p0, (-this.ColorUtilsCompanion.getResources().getDimensionPixelSize(R.dimen.IsEnabledMessage)) * 12, (-this.ColorUtilsCompanion.getResources().getDimensionPixelSize(R.dimen.IsEnabledMessage)) * 12);
        this.IsEnabledMessage.size();
    }
}
