package com.pierfrancescosoffritti.androidyoutubeplayer.core.player.utils;

import android.view.View;
import android.view.ViewGroup;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.YouTubePlayerFullScreenListener;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\bR\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u001e\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u000e8\u0007@BX\u0086\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012"}, d2 = {"Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/player/utils/FullScreenHelper;", "", "Landroid/view/View;", "p0", "<init>", "(Landroid/view/View;)V", "", "IsEnabledMessageCompanion", "()V", "ColorUtils", "", "Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/player/listeners/YouTubePlayerFullScreenListener;", "FlutterError", "Ljava/util/Set;", "", "IsEnabledMessage", "Z", "ColorUtilsCompanion", "Landroid/view/View;"}, k = 1, mv = {2, 2, 0})
public final class FullScreenHelper {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final View ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public final Set<YouTubePlayerFullScreenListener> IsEnabledMessageCompanion = new HashSet();

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public boolean ColorUtilsCompanion;

    public FullScreenHelper(View view) {
        this.ColorUtils = view;
    }

    public final void IsEnabledMessageCompanion() {
        if (this.ColorUtilsCompanion) {
            return;
        }
        this.ColorUtilsCompanion = true;
        ViewGroup.LayoutParams layoutParams = this.ColorUtils.getLayoutParams();
        layoutParams.height = -1;
        layoutParams.width = -1;
        this.ColorUtils.setLayoutParams(layoutParams);
        Iterator<YouTubePlayerFullScreenListener> it = this.IsEnabledMessageCompanion.iterator();
        while (it.hasNext()) {
            it.next().FlutterError();
        }
    }

    public final void ColorUtils() {
        if (this.ColorUtilsCompanion) {
            this.ColorUtilsCompanion = false;
            ViewGroup.LayoutParams layoutParams = this.ColorUtils.getLayoutParams();
            layoutParams.height = -2;
            layoutParams.width = -1;
            this.ColorUtils.setLayoutParams(layoutParams);
            Iterator<YouTubePlayerFullScreenListener> it = this.IsEnabledMessageCompanion.iterator();
            while (it.hasNext()) {
                it.next().IsEnabledMessageCompanion();
            }
        }
    }
}
