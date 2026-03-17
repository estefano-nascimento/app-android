package androidx.paging;

import androidx.paging.LoadState;
import androidx.paging.LoadStates;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0015\u0010\u0003R\u0016\u0010\u0013\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0016R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0018R\u0016\u0010\u0011\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0016R\u0016\u0010\r\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0016R\u0016\u0010\u0015\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0018"}, d2 = {"Landroidx/paging/MutableLoadStateCollection;", "", "<init>", "()V", "Landroidx/paging/LoadState;", "p0", "p1", "p2", "p3", "IsEnabledMessage", "(Landroidx/paging/LoadState;Landroidx/paging/LoadState;Landroidx/paging/LoadState;Landroidx/paging/LoadState;)Landroidx/paging/LoadState;", "Landroidx/paging/LoadType;", "", "ColorUtils", "(Landroidx/paging/LoadType;Z)Landroidx/paging/LoadState;", "Landroidx/paging/CombinedLoadStates;", "", "ColorUtilsCompanion", "(Landroidx/paging/CombinedLoadStates;)V", "FlutterError", "(Landroidx/paging/LoadType;ZLandroidx/paging/LoadState;)Z", "IsEnabledMessageCompanion", "Landroidx/paging/LoadState;", "Landroidx/paging/LoadStates;", "Landroidx/paging/LoadStates;"}, k = 1, mv = {1, 4, 2})
public final class MutableLoadStateCollection {
    LoadState ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    LoadStates IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    LoadState ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    LoadState FlutterError;
    LoadStates IsEnabledMessageCompanion;

    public MutableLoadStateCollection() {
        LoadState.NotLoading.Companion companion = LoadState.NotLoading.INSTANCE;
        this.ColorUtils = LoadState.NotLoading.Companion.IsEnabledMessage();
        LoadState.NotLoading.Companion companion2 = LoadState.NotLoading.INSTANCE;
        this.ColorUtilsCompanion = LoadState.NotLoading.Companion.IsEnabledMessage();
        LoadState.NotLoading.Companion companion3 = LoadState.NotLoading.INSTANCE;
        this.FlutterError = LoadState.NotLoading.Companion.IsEnabledMessage();
        LoadStates.Companion companion4 = LoadStates.INSTANCE;
        this.IsEnabledMessageCompanion = LoadStates.Companion.ColorUtilsCompanion();
    }

    public final void ColorUtilsCompanion(CombinedLoadStates p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtils = p0.getIsEnabledMessage();
        this.ColorUtilsCompanion = p0.getFlutterError();
        this.FlutterError = p0.getIsEnabledMessageCompanion();
        this.IsEnabledMessageCompanion = p0.getColorUtilsCompanion();
        this.IsEnabledMessage = p0.getColorUtils();
    }

    public final boolean FlutterError(LoadType p0, boolean p1, LoadState p2) {
        boolean zAreEqual;
        LoadStates loadStatesColorUtilsCompanion;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p2, "");
        if (p1) {
            LoadStates loadStates = this.IsEnabledMessage;
            if (loadStates != null) {
                loadStatesColorUtilsCompanion = loadStates;
            } else {
                LoadStates.Companion companion = LoadStates.INSTANCE;
                loadStatesColorUtilsCompanion = LoadStates.Companion.ColorUtilsCompanion();
            }
            LoadStates loadStatesIsEnabledMessage = loadStatesColorUtilsCompanion.IsEnabledMessage(p0, p2);
            this.IsEnabledMessage = loadStatesIsEnabledMessage;
            zAreEqual = Intrinsics.areEqual(loadStatesIsEnabledMessage, loadStates);
        } else {
            LoadStates loadStates2 = this.IsEnabledMessageCompanion;
            LoadStates loadStatesIsEnabledMessage2 = loadStates2.IsEnabledMessage(p0, p2);
            this.IsEnabledMessageCompanion = loadStatesIsEnabledMessage2;
            zAreEqual = Intrinsics.areEqual(loadStatesIsEnabledMessage2, loadStates2);
        }
        IsEnabledMessageCompanion();
        return !zAreEqual;
    }

    public final LoadState ColorUtils(LoadType p0, boolean p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        LoadStates loadStates = p1 ? this.IsEnabledMessage : this.IsEnabledMessageCompanion;
        if (loadStates != null) {
            return loadStates.IsEnabledMessage(p0);
        }
        return null;
    }

    final void IsEnabledMessageCompanion() {
        LoadState loadState = this.ColorUtils;
        LoadState flutterError = this.IsEnabledMessageCompanion.getFlutterError();
        LoadState flutterError2 = this.IsEnabledMessageCompanion.getFlutterError();
        LoadStates loadStates = this.IsEnabledMessage;
        this.ColorUtils = IsEnabledMessage(loadState, flutterError, flutterError2, loadStates != null ? loadStates.getFlutterError() : null);
        LoadState loadState2 = this.ColorUtilsCompanion;
        LoadState flutterError3 = this.IsEnabledMessageCompanion.getFlutterError();
        LoadState colorUtils = this.IsEnabledMessageCompanion.getColorUtils();
        LoadStates loadStates2 = this.IsEnabledMessage;
        this.ColorUtilsCompanion = IsEnabledMessage(loadState2, flutterError3, colorUtils, loadStates2 != null ? loadStates2.getColorUtils() : null);
        LoadState loadState3 = this.FlutterError;
        LoadState flutterError4 = this.IsEnabledMessageCompanion.getFlutterError();
        LoadState isEnabledMessageCompanion = this.IsEnabledMessageCompanion.getIsEnabledMessageCompanion();
        LoadStates loadStates3 = this.IsEnabledMessage;
        this.FlutterError = IsEnabledMessage(loadState3, flutterError4, isEnabledMessageCompanion, loadStates3 != null ? loadStates3.getIsEnabledMessageCompanion() : null);
    }

    private static LoadState IsEnabledMessage(LoadState p0, LoadState p1, LoadState p2, LoadState p3) {
        return p3 == null ? p2 : (!(p0 instanceof LoadState.Loading) || ((p1 instanceof LoadState.NotLoading) && (p3 instanceof LoadState.NotLoading)) || (p3 instanceof LoadState.Error)) ? p3 : p0;
    }
}
