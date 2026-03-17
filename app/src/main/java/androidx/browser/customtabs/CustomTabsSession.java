package androidx.browser.customtabs;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.RemoteException;
import android.support.customtabs.ICustomTabsCallback;
import android.support.customtabs.ICustomTabsService;
import android.support.customtabs.IEngagementSignalsCallback;
import android.widget.RemoteViews;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public final class CustomTabsSession {
    public final ICustomTabsCallback ColorUtils;
    private final ICustomTabsService IsEnabledMessage;
    public final ComponentName IsEnabledMessageCompanion;
    private final Object FlutterError = new Object();
    public final PendingIntent ColorUtilsCompanion = null;

    /* JADX INFO: loaded from: classes6.dex */
    public static class PendingSession {
    }

    CustomTabsSession(ICustomTabsService iCustomTabsService, ICustomTabsCallback iCustomTabsCallback, ComponentName componentName, PendingIntent pendingIntent) {
        this.IsEnabledMessage = iCustomTabsService;
        this.ColorUtils = iCustomTabsCallback;
        this.IsEnabledMessageCompanion = componentName;
    }

    public final boolean FlutterError(Uri uri, Bundle bundle, List<Bundle> list) {
        try {
            return this.IsEnabledMessage.ColorUtilsCompanion(this.ColorUtils, uri, IsEnabledMessage(bundle), list);
        } catch (RemoteException unused) {
            return false;
        }
    }

    public final boolean ColorUtilsCompanion(Bitmap bitmap, String str) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("android.support.customtabs.customaction.ICON", bitmap);
        bundle.putString("android.support.customtabs.customaction.DESCRIPTION", str);
        Bundle bundle2 = new Bundle();
        bundle2.putBundle("android.support.customtabs.extra.ACTION_BUTTON_BUNDLE", bundle);
        PendingIntent pendingIntent = this.ColorUtilsCompanion;
        if (pendingIntent != null) {
            bundle.putParcelable("android.support.customtabs.extra.SESSION_ID", pendingIntent);
        }
        try {
            return this.IsEnabledMessage.ColorUtilsCompanion(this.ColorUtils, bundle2);
        } catch (RemoteException unused) {
            return false;
        }
    }

    public final boolean IsEnabledMessage(RemoteViews remoteViews, int[] iArr, PendingIntent pendingIntent) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("android.support.customtabs.extra.EXTRA_REMOTEVIEWS", remoteViews);
        bundle.putIntArray("android.support.customtabs.extra.EXTRA_REMOTEVIEWS_VIEW_IDS", iArr);
        bundle.putParcelable("android.support.customtabs.extra.EXTRA_REMOTEVIEWS_PENDINGINTENT", pendingIntent);
        PendingIntent pendingIntent2 = this.ColorUtilsCompanion;
        if (pendingIntent2 != null) {
            bundle.putParcelable("android.support.customtabs.extra.SESSION_ID", pendingIntent2);
        }
        try {
            return this.IsEnabledMessage.ColorUtilsCompanion(this.ColorUtils, bundle);
        } catch (RemoteException unused) {
            return false;
        }
    }

    public final int IsEnabledMessageCompanion(String str, Bundle bundle) {
        int iColorUtils;
        Bundle bundleIsEnabledMessage = IsEnabledMessage(bundle);
        synchronized (this.FlutterError) {
            try {
                iColorUtils = this.IsEnabledMessage.ColorUtils(this.ColorUtils, str, bundleIsEnabledMessage);
            } catch (RemoteException unused) {
                return -2;
            }
        }
        return iColorUtils;
    }

    public final boolean FlutterError(int i, Uri uri) {
        if (i <= 0 || i > 2) {
            return false;
        }
        try {
            return this.IsEnabledMessage.IsEnabledMessage(this.ColorUtils, i, uri, IsEnabledMessage(null));
        } catch (RemoteException unused) {
            return false;
        }
    }

    public final boolean IsEnabledMessageCompanion(Bundle bundle) throws RemoteException {
        try {
            return this.IsEnabledMessage.ColorUtils(this.ColorUtils, IsEnabledMessage(bundle));
        } catch (SecurityException e) {
            throw new UnsupportedOperationException("This method isn't supported by the Custom Tabs implementation.", e);
        }
    }

    public final boolean IsEnabledMessage(EngagementSignalsCallback engagementSignalsCallback, Bundle bundle) throws RemoteException {
        try {
            return this.IsEnabledMessage.FlutterError(this.ColorUtils, new AnonymousClass1(engagementSignalsCallback).asBinder(), IsEnabledMessage(bundle));
        } catch (SecurityException e) {
            throw new UnsupportedOperationException("This method isn't supported by the Custom Tabs implementation.", e);
        }
    }

    /* JADX INFO: renamed from: androidx.browser.customtabs.CustomTabsSession$1, reason: invalid class name */
    class AnonymousClass1 extends IEngagementSignalsCallback.Stub {
        final /* synthetic */ EngagementSignalsCallback ColorUtils;
        private final Handler ColorUtilsCompanion = new Handler(Looper.getMainLooper());

        AnonymousClass1(EngagementSignalsCallback engagementSignalsCallback) {
            this.ColorUtils = engagementSignalsCallback;
        }

        @Override // android.support.customtabs.IEngagementSignalsCallback
        public final void ColorUtilsCompanion(final boolean z, final Bundle bundle) {
            Handler handler = this.ColorUtilsCompanion;
            final EngagementSignalsCallback engagementSignalsCallback = this.ColorUtils;
            handler.post(new Runnable() { // from class: androidx.browser.customtabs.CustomTabsSession$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    engagementSignalsCallback.onVerticalScrollEvent(z, bundle);
                }
            });
        }

        @Override // android.support.customtabs.IEngagementSignalsCallback
        public final void ColorUtilsCompanion(final int i, final Bundle bundle) {
            Handler handler = this.ColorUtilsCompanion;
            final EngagementSignalsCallback engagementSignalsCallback = this.ColorUtils;
            handler.post(new Runnable() { // from class: androidx.browser.customtabs.CustomTabsSession$1$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    engagementSignalsCallback.onGreatestScrollPercentageIncreased(i, bundle);
                }
            });
        }

        @Override // android.support.customtabs.IEngagementSignalsCallback
        public final void ColorUtils(final boolean z, final Bundle bundle) {
            Handler handler = this.ColorUtilsCompanion;
            final EngagementSignalsCallback engagementSignalsCallback = this.ColorUtils;
            handler.post(new Runnable() { // from class: androidx.browser.customtabs.CustomTabsSession$1$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    engagementSignalsCallback.onSessionEnded(z, bundle);
                }
            });
        }
    }

    /* JADX INFO: renamed from: androidx.browser.customtabs.CustomTabsSession$2, reason: invalid class name */
    class AnonymousClass2 extends IEngagementSignalsCallback.Stub {
        private final Executor FlutterError;
        final /* synthetic */ EngagementSignalsCallback IsEnabledMessage;

        @Override // android.support.customtabs.IEngagementSignalsCallback
        public final void ColorUtilsCompanion(final boolean z, final Bundle bundle) {
            long jClearCallingIdentity = Binder.clearCallingIdentity();
            try {
                Executor executor = this.FlutterError;
                final EngagementSignalsCallback engagementSignalsCallback = this.IsEnabledMessage;
                executor.execute(new Runnable() { // from class: androidx.browser.customtabs.CustomTabsSession$2$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        engagementSignalsCallback.onVerticalScrollEvent(z, bundle);
                    }
                });
            } finally {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
            }
        }

        @Override // android.support.customtabs.IEngagementSignalsCallback
        public final void ColorUtilsCompanion(final int i, final Bundle bundle) {
            long jClearCallingIdentity = Binder.clearCallingIdentity();
            try {
                Executor executor = this.FlutterError;
                final EngagementSignalsCallback engagementSignalsCallback = this.IsEnabledMessage;
                executor.execute(new Runnable() { // from class: androidx.browser.customtabs.CustomTabsSession$2$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        engagementSignalsCallback.onGreatestScrollPercentageIncreased(i, bundle);
                    }
                });
            } finally {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
            }
        }

        @Override // android.support.customtabs.IEngagementSignalsCallback
        public final void ColorUtils(final boolean z, final Bundle bundle) {
            long jClearCallingIdentity = Binder.clearCallingIdentity();
            try {
                Executor executor = this.FlutterError;
                final EngagementSignalsCallback engagementSignalsCallback = this.IsEnabledMessage;
                executor.execute(new Runnable() { // from class: androidx.browser.customtabs.CustomTabsSession$2$$ExternalSyntheticLambda2
                    @Override // java.lang.Runnable
                    public final void run() {
                        engagementSignalsCallback.onSessionEnded(z, bundle);
                    }
                });
            } finally {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
            }
        }
    }

    private Bundle IsEnabledMessage(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        if (bundle != null) {
            bundle2.putAll(bundle);
        }
        PendingIntent pendingIntent = this.ColorUtilsCompanion;
        if (pendingIntent != null) {
            bundle2.putParcelable("android.support.customtabs.extra.SESSION_ID", pendingIntent);
        }
        return bundle2;
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class MockSession extends ICustomTabsService.Stub {
        @Override // android.support.customtabs.ICustomTabsService
        public final int ColorUtils(ICustomTabsCallback iCustomTabsCallback, String str, Bundle bundle) throws RemoteException {
            return 0;
        }

        @Override // android.support.customtabs.ICustomTabsService
        public final boolean ColorUtils(ICustomTabsCallback iCustomTabsCallback, Bundle bundle) throws RemoteException {
            return false;
        }

        @Override // android.support.customtabs.ICustomTabsService
        public final boolean ColorUtilsCompanion(ICustomTabsCallback iCustomTabsCallback, Uri uri, Bundle bundle, List<Bundle> list) throws RemoteException {
            return false;
        }

        @Override // android.support.customtabs.ICustomTabsService
        public final boolean ColorUtilsCompanion(ICustomTabsCallback iCustomTabsCallback, Bundle bundle) throws RemoteException {
            return false;
        }

        @Override // android.support.customtabs.ICustomTabsService
        public final boolean FlutterError(ICustomTabsCallback iCustomTabsCallback, Uri uri, int i, Bundle bundle) throws RemoteException {
            return false;
        }

        @Override // android.support.customtabs.ICustomTabsService
        public final boolean FlutterError(ICustomTabsCallback iCustomTabsCallback, Bundle bundle) throws RemoteException {
            return false;
        }

        @Override // android.support.customtabs.ICustomTabsService
        public final boolean FlutterError(ICustomTabsCallback iCustomTabsCallback, IBinder iBinder, Bundle bundle) throws RemoteException {
            return false;
        }

        @Override // android.support.customtabs.ICustomTabsService
        public final Bundle IsEnabledMessage(String str, Bundle bundle) throws RemoteException {
            return null;
        }

        @Override // android.support.customtabs.ICustomTabsService
        public final boolean IsEnabledMessage(long j) throws RemoteException {
            return false;
        }

        @Override // android.support.customtabs.ICustomTabsService
        public final boolean IsEnabledMessage(ICustomTabsCallback iCustomTabsCallback, int i, Uri uri, Bundle bundle) throws RemoteException {
            return false;
        }

        @Override // android.support.customtabs.ICustomTabsService
        public final boolean IsEnabledMessage(ICustomTabsCallback iCustomTabsCallback, Uri uri) throws RemoteException {
            return false;
        }

        @Override // android.support.customtabs.ICustomTabsService
        public final boolean IsEnabledMessageCompanion(ICustomTabsCallback iCustomTabsCallback) throws RemoteException {
            return false;
        }

        @Override // android.support.customtabs.ICustomTabsService
        public final boolean IsEnabledMessageCompanion(ICustomTabsCallback iCustomTabsCallback, Uri uri, Bundle bundle) throws RemoteException {
            return false;
        }

        MockSession() {
        }
    }

    public final boolean IsEnabledMessageCompanion(Uri uri, Uri uri2, Bundle bundle) {
        try {
            Bundle bundle2 = new Bundle();
            if (uri2 != null) {
                bundle2.putParcelable("target_origin", uri2);
            }
            PendingIntent pendingIntent = this.ColorUtilsCompanion;
            if (pendingIntent != null && pendingIntent != null) {
                bundle2.putParcelable("android.support.customtabs.extra.SESSION_ID", pendingIntent);
            }
            if (bundle2.isEmpty()) {
                bundle2 = null;
            }
            if (bundle2 != null) {
                bundle.putAll(bundle2);
                return this.IsEnabledMessage.IsEnabledMessageCompanion(this.ColorUtils, uri, bundle);
            }
            return this.IsEnabledMessage.IsEnabledMessage(this.ColorUtils, uri);
        } catch (RemoteException unused) {
            return false;
        }
    }
}
