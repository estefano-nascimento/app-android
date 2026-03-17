package com.squareup.picasso;

import android.app.Notification;
import android.app.NotificationManager;
import android.appwidget.AppWidgetManager;
import android.graphics.Bitmap;
import android.widget.RemoteViews;
import com.squareup.picasso.Picasso;

/* JADX INFO: loaded from: classes10.dex */
abstract class RemoteViewsAction extends Action<RemoteViewsTarget> {
    Callback ArtificialStackFrames;
    final RemoteViews WakelockPlusApiCompanionExternalSyntheticLambda0;
    final int WakelockPlusApiCompanionExternalSyntheticLambda1;
    private RemoteViewsTarget _CREATION;

    abstract void IsEnabledMessage();

    @Override // com.squareup.picasso.Action
    /* synthetic */ RemoteViewsTarget ColorUtils() {
        if (this._CREATION == null) {
            this._CREATION = new RemoteViewsTarget(this.WakelockPlusApiCompanionExternalSyntheticLambda0, this.WakelockPlusApiCompanionExternalSyntheticLambda1);
        }
        return this._CREATION;
    }

    @Override // com.squareup.picasso.Action
    final void IsEnabledMessage(Bitmap bitmap, Picasso.LoadedFrom loadedFrom) {
        this.WakelockPlusApiCompanionExternalSyntheticLambda0.setImageViewBitmap(this.WakelockPlusApiCompanionExternalSyntheticLambda1, bitmap);
        IsEnabledMessage();
        Callback callback = this.ArtificialStackFrames;
        if (callback != null) {
            callback.ColorUtilsCompanion();
        }
    }

    @Override // com.squareup.picasso.Action
    final void FlutterError() {
        super.FlutterError();
        if (this.ArtificialStackFrames != null) {
            this.ArtificialStackFrames = null;
        }
    }

    @Override // com.squareup.picasso.Action
    public final void IsEnabledMessage(Exception exc) {
        if (this.ColorUtils != 0) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda0.setImageViewResource(this.WakelockPlusApiCompanionExternalSyntheticLambda1, this.ColorUtils);
            IsEnabledMessage();
        }
        Callback callback = this.ArtificialStackFrames;
        if (callback != null) {
            callback.IsEnabledMessage(exc);
        }
    }

    final RemoteViewsTarget IsEnabledMessageCompanion() {
        if (this._CREATION == null) {
            this._CREATION = new RemoteViewsTarget(this.WakelockPlusApiCompanionExternalSyntheticLambda0, this.WakelockPlusApiCompanionExternalSyntheticLambda1);
        }
        return this._CREATION;
    }

    static class RemoteViewsTarget {
        final int ColorUtils;
        final RemoteViews IsEnabledMessageCompanion;

        RemoteViewsTarget(RemoteViews remoteViews, int i) {
            this.IsEnabledMessageCompanion = remoteViews;
            this.ColorUtils = i;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            RemoteViewsTarget remoteViewsTarget = (RemoteViewsTarget) obj;
            return this.ColorUtils == remoteViewsTarget.ColorUtils && this.IsEnabledMessageCompanion.equals(remoteViewsTarget.IsEnabledMessageCompanion);
        }

        public int hashCode() {
            return (this.IsEnabledMessageCompanion.hashCode() * 31) + this.ColorUtils;
        }
    }

    static class AppWidgetAction extends RemoteViewsAction {
        private final int[] _CREATION;

        @Override // com.squareup.picasso.RemoteViewsAction, com.squareup.picasso.Action
        final /* synthetic */ RemoteViewsTarget ColorUtils() {
            return super.IsEnabledMessageCompanion();
        }

        @Override // com.squareup.picasso.RemoteViewsAction
        final void IsEnabledMessage() {
            AppWidgetManager.getInstance(this.Messages_gKt.IsEnabledMessageCompanion).updateAppWidget(this._CREATION, this.WakelockPlusApiCompanionExternalSyntheticLambda0);
        }
    }

    static class NotificationAction extends RemoteViewsAction {
        private final int ICustomTabsCallback;
        private final String ICustomTabsCallbackDefault;
        private final Notification _BOUNDARY;

        @Override // com.squareup.picasso.RemoteViewsAction, com.squareup.picasso.Action
        final /* synthetic */ RemoteViewsTarget ColorUtils() {
            return super.IsEnabledMessageCompanion();
        }

        @Override // com.squareup.picasso.RemoteViewsAction
        final void IsEnabledMessage() {
            ((NotificationManager) Utils.FlutterError(this.Messages_gKt.IsEnabledMessageCompanion, "notification")).notify(this.ICustomTabsCallbackDefault, this.ICustomTabsCallback, this._BOUNDARY);
        }
    }
}
