package com.adobe.marketing.mobile.services.ui.floatingbutton;

import android.graphics.Bitmap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.AndroidImageBitmap_androidKt;
import androidx.compose.ui.graphics.ImageBitmap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0000\u0018\u0000 $2\u00020\u0001:\u0001$B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\t\u0010\nJ\"\u0010\u0011\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0000ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R \u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00130\u00168\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR%\u0010\u001b\u001a\u00020\u000b8\u0001@\u0001X\u0081\u000eø\u0001\u0001¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R%\u0010!\u001a\u00020\u000b8\u0001@\u0001X\u0081\u000eø\u0001\u0001¢\u0006\u0012\n\u0004\b!\u0010\u001c\u001a\u0004\b\"\u0010\u001e\"\u0004\b#\u0010 \u0082\u0002\b\n\u0002\b\u0019\n\u0002\b!"}, d2 = {"Lcom/adobe/marketing/mobile/services/ui/floatingbutton/FloatingButtonViewModel;", "", "Lcom/adobe/marketing/mobile/services/ui/floatingbutton/FloatingButtonSettings;", "settings", "<init>", "(Lcom/adobe/marketing/mobile/services/ui/floatingbutton/FloatingButtonSettings;)V", "Landroid/graphics/Bitmap;", "graphic", "", "onGraphicUpdate$core_phoneRelease", "(Landroid/graphics/Bitmap;)V", "Landroidx/compose/ui/geometry/Offset;", "offset", "", "orientation", "onPositionUpdate-3MmeM6k$core_phoneRelease", "(JI)V", "onPositionUpdate", "Landroidx/compose/runtime/MutableState;", "Landroidx/compose/ui/graphics/ImageBitmap;", "_currentGraphic", "Landroidx/compose/runtime/MutableState;", "Landroidx/compose/runtime/State;", "currentGraphic", "Landroidx/compose/runtime/State;", "getCurrentGraphic$core_phoneRelease", "()Landroidx/compose/runtime/State;", "landscapeOffSet", "J", "getLandscapeOffSet-F1C5BW0$core_phoneRelease", "()J", "setLandscapeOffSet-k-4lQ0M$core_phoneRelease", "(J)V", "portraitOffSet", "getPortraitOffSet-F1C5BW0$core_phoneRelease", "setPortraitOffSet-k-4lQ0M$core_phoneRelease", "Companion"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class FloatingButtonViewModel {
    private static final String LOG_TAG = "FloatingButtonViewModel";
    private final MutableState<ImageBitmap> _currentGraphic;
    private final State<ImageBitmap> currentGraphic;
    private long landscapeOffSet;
    private long portraitOffSet;

    public FloatingButtonViewModel(FloatingButtonSettings floatingButtonSettings) {
        Intrinsics.checkNotNullParameter(floatingButtonSettings, "");
        MutableState<ImageBitmap> mutableStateIsEnabledMessageCompanion$default = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(AndroidImageBitmap_androidKt.IsEnabledMessageCompanion(floatingButtonSettings.getInitialGraphic()), null, 2, null);
        this._currentGraphic = mutableStateIsEnabledMessageCompanion$default;
        this.currentGraphic = mutableStateIsEnabledMessageCompanion$default;
        Offset.Companion companion = Offset.ColorUtilsCompanion;
        this.landscapeOffSet = Offset.Companion.ColorUtilsCompanion();
        Offset.Companion companion2 = Offset.ColorUtilsCompanion;
        this.portraitOffSet = Offset.Companion.ColorUtilsCompanion();
    }

    public final void onGraphicUpdate$core_phoneRelease(Bitmap graphic) {
        Intrinsics.checkNotNullParameter(graphic, "");
        this._currentGraphic.IsEnabledMessage(AndroidImageBitmap_androidKt.IsEnabledMessageCompanion(graphic));
    }

    /* JADX INFO: renamed from: onPositionUpdate-3MmeM6k$core_phoneRelease, reason: not valid java name */
    public final void m522onPositionUpdate3MmeM6k$core_phoneRelease(long offset, int orientation) {
        if (Offset.ToggleMessage(offset) < 0.0f || Offset.Messages_gKt(offset) < 0.0f) {
            return;
        }
        if (orientation == 2) {
            this.landscapeOffSet = offset;
        } else {
            this.portraitOffSet = offset;
        }
    }

    /* JADX INFO: renamed from: setPortraitOffSet-k-4lQ0M$core_phoneRelease, reason: not valid java name */
    public final void m524setPortraitOffSetk4lQ0M$core_phoneRelease(long j) {
        this.portraitOffSet = j;
    }

    /* JADX INFO: renamed from: setLandscapeOffSet-k-4lQ0M$core_phoneRelease, reason: not valid java name */
    public final void m523setLandscapeOffSetk4lQ0M$core_phoneRelease(long j) {
        this.landscapeOffSet = j;
    }

    /* JADX INFO: renamed from: getPortraitOffSet-F1C5BW0$core_phoneRelease, reason: not valid java name and from getter */
    public final long getPortraitOffSet() {
        return this.portraitOffSet;
    }

    /* JADX INFO: renamed from: getLandscapeOffSet-F1C5BW0$core_phoneRelease, reason: not valid java name and from getter */
    public final long getLandscapeOffSet() {
        return this.landscapeOffSet;
    }

    public final State<ImageBitmap> getCurrentGraphic$core_phoneRelease() {
        return this.currentGraphic;
    }
}
