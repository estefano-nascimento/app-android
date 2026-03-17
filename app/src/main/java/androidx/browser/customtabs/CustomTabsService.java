package androidx.browser.customtabs;

import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.support.customtabs.ICustomTabsCallback;
import android.support.customtabs.ICustomTabsService;
import androidx.collection.SimpleArrayMap;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes6.dex */
public abstract class CustomTabsService extends Service {
    final SimpleArrayMap<IBinder, IBinder.DeathRecipient> FlutterError = new SimpleArrayMap<>();
    private ICustomTabsService.Stub IsEnabledMessage = new AnonymousClass1();

    /* JADX INFO: loaded from: classes2.dex */
    @Retention(RetentionPolicy.SOURCE)
    public @interface FilePurpose {
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Retention(RetentionPolicy.SOURCE)
    public @interface Relation {
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Retention(RetentionPolicy.SOURCE)
    public @interface Result {
    }

    protected static boolean FlutterError() {
        return false;
    }

    protected static boolean Messages_gKt() {
        return false;
    }

    protected abstract boolean ArtificialStackFrames();

    protected abstract Bundle ColorUtils();

    protected abstract boolean ColorUtilsCompanion();

    protected abstract int IsEnabledMessage();

    protected abstract boolean IsEnabledMessageCompanion();

    protected abstract boolean ToggleMessageCompanion();

    protected abstract boolean WakelockPlusApi();

    protected abstract boolean WakelockPlusApiCompanion();

    protected abstract boolean WakelockPlusApiCompanionExternalSyntheticLambda1();

    /* JADX INFO: renamed from: androidx.browser.customtabs.CustomTabsService$1, reason: invalid class name */
    class AnonymousClass1 extends ICustomTabsService.Stub {
        AnonymousClass1() {
        }

        @Override // android.support.customtabs.ICustomTabsService
        public final boolean IsEnabledMessage(long j) {
            return CustomTabsService.this.ArtificialStackFrames();
        }

        @Override // android.support.customtabs.ICustomTabsService
        public final boolean IsEnabledMessageCompanion(ICustomTabsCallback iCustomTabsCallback) {
            return FlutterError(iCustomTabsCallback, (PendingIntent) null);
        }

        private boolean FlutterError(ICustomTabsCallback iCustomTabsCallback, PendingIntent pendingIntent) {
            final CustomTabsSessionToken customTabsSessionToken = new CustomTabsSessionToken(iCustomTabsCallback, pendingIntent);
            try {
                IBinder.DeathRecipient deathRecipient = new IBinder.DeathRecipient() { // from class: androidx.browser.customtabs.CustomTabsService$1$$ExternalSyntheticLambda0
                    @Override // android.os.IBinder.DeathRecipient
                    public final void binderDied() {
                        this.FlutterError.IsEnabledMessageCompanion(customTabsSessionToken);
                    }
                };
                synchronized (CustomTabsService.this.FlutterError) {
                    iCustomTabsCallback.asBinder().linkToDeath(deathRecipient, 0);
                    CustomTabsService.this.FlutterError.put(iCustomTabsCallback.asBinder(), deathRecipient);
                }
                return CustomTabsService.this.ColorUtilsCompanion();
            } catch (RemoteException unused) {
                return false;
            }
        }

        final /* synthetic */ void IsEnabledMessageCompanion(CustomTabsSessionToken customTabsSessionToken) {
            CustomTabsService.this.IsEnabledMessageCompanion(customTabsSessionToken);
        }

        @Override // android.support.customtabs.ICustomTabsService
        public final boolean ColorUtilsCompanion(ICustomTabsCallback iCustomTabsCallback, Uri uri, Bundle bundle, List<Bundle> list) {
            PendingIntent pendingIntent;
            CustomTabsService customTabsService = CustomTabsService.this;
            if (bundle == null) {
                pendingIntent = null;
            } else {
                PendingIntent pendingIntent2 = (PendingIntent) bundle.getParcelable("android.support.customtabs.extra.SESSION_ID");
                bundle.remove("android.support.customtabs.extra.SESSION_ID");
                pendingIntent = pendingIntent2;
            }
            new CustomTabsSessionToken(iCustomTabsCallback, pendingIntent);
            return customTabsService.IsEnabledMessageCompanion();
        }

        @Override // android.support.customtabs.ICustomTabsService
        public final Bundle IsEnabledMessage(String str, Bundle bundle) {
            return CustomTabsService.this.ColorUtils();
        }

        @Override // android.support.customtabs.ICustomTabsService
        public final boolean ColorUtilsCompanion(ICustomTabsCallback iCustomTabsCallback, Bundle bundle) {
            PendingIntent pendingIntent;
            CustomTabsService customTabsService = CustomTabsService.this;
            if (bundle == null) {
                pendingIntent = null;
            } else {
                PendingIntent pendingIntent2 = (PendingIntent) bundle.getParcelable("android.support.customtabs.extra.SESSION_ID");
                bundle.remove("android.support.customtabs.extra.SESSION_ID");
                pendingIntent = pendingIntent2;
            }
            new CustomTabsSessionToken(iCustomTabsCallback, pendingIntent);
            return customTabsService.ToggleMessageCompanion();
        }

        @Override // android.support.customtabs.ICustomTabsService
        public final boolean IsEnabledMessage(ICustomTabsCallback iCustomTabsCallback, Uri uri) {
            CustomTabsService customTabsService = CustomTabsService.this;
            new CustomTabsSessionToken(iCustomTabsCallback, null);
            new Bundle();
            return customTabsService.ToggleMessage();
        }

        @Override // android.support.customtabs.ICustomTabsService
        public final boolean IsEnabledMessageCompanion(ICustomTabsCallback iCustomTabsCallback, Uri uri, Bundle bundle) {
            PendingIntent pendingIntent;
            CustomTabsService customTabsService = CustomTabsService.this;
            if (bundle == null) {
                pendingIntent = null;
            } else {
                PendingIntent pendingIntent2 = (PendingIntent) bundle.getParcelable("android.support.customtabs.extra.SESSION_ID");
                bundle.remove("android.support.customtabs.extra.SESSION_ID");
                pendingIntent = pendingIntent2;
            }
            new CustomTabsSessionToken(iCustomTabsCallback, pendingIntent);
            if (bundle != null) {
                if (Build.VERSION.SDK_INT >= 33) {
                }
            }
            return customTabsService.ToggleMessage();
        }

        @Override // android.support.customtabs.ICustomTabsService
        public final int ColorUtils(ICustomTabsCallback iCustomTabsCallback, String str, Bundle bundle) {
            PendingIntent pendingIntent;
            CustomTabsService customTabsService = CustomTabsService.this;
            if (bundle == null) {
                pendingIntent = null;
            } else {
                PendingIntent pendingIntent2 = (PendingIntent) bundle.getParcelable("android.support.customtabs.extra.SESSION_ID");
                bundle.remove("android.support.customtabs.extra.SESSION_ID");
                pendingIntent = pendingIntent2;
            }
            new CustomTabsSessionToken(iCustomTabsCallback, pendingIntent);
            return customTabsService.IsEnabledMessage();
        }

        @Override // android.support.customtabs.ICustomTabsService
        public final boolean IsEnabledMessage(ICustomTabsCallback iCustomTabsCallback, int i, Uri uri, Bundle bundle) {
            PendingIntent pendingIntent;
            CustomTabsService customTabsService = CustomTabsService.this;
            if (bundle == null) {
                pendingIntent = null;
            } else {
                PendingIntent pendingIntent2 = (PendingIntent) bundle.getParcelable("android.support.customtabs.extra.SESSION_ID");
                bundle.remove("android.support.customtabs.extra.SESSION_ID");
                pendingIntent = pendingIntent2;
            }
            new CustomTabsSessionToken(iCustomTabsCallback, pendingIntent);
            return customTabsService.WakelockPlusApiCompanionExternalSyntheticLambda1();
        }

        @Override // android.support.customtabs.ICustomTabsService
        public final boolean FlutterError(ICustomTabsCallback iCustomTabsCallback, Uri uri, int i, Bundle bundle) {
            PendingIntent pendingIntent;
            CustomTabsService customTabsService = CustomTabsService.this;
            if (bundle == null) {
                pendingIntent = null;
            } else {
                PendingIntent pendingIntent2 = (PendingIntent) bundle.getParcelable("android.support.customtabs.extra.SESSION_ID");
                bundle.remove("android.support.customtabs.extra.SESSION_ID");
                pendingIntent = pendingIntent2;
            }
            new CustomTabsSessionToken(iCustomTabsCallback, pendingIntent);
            return customTabsService.WakelockPlusApi();
        }

        @Override // android.support.customtabs.ICustomTabsService
        public final boolean ColorUtils(ICustomTabsCallback iCustomTabsCallback, Bundle bundle) {
            PendingIntent pendingIntent;
            if (bundle == null) {
                pendingIntent = null;
            } else {
                PendingIntent pendingIntent2 = (PendingIntent) bundle.getParcelable("android.support.customtabs.extra.SESSION_ID");
                bundle.remove("android.support.customtabs.extra.SESSION_ID");
                pendingIntent = pendingIntent2;
            }
            new CustomTabsSessionToken(iCustomTabsCallback, pendingIntent);
            return CustomTabsService.FlutterError();
        }

        @Override // android.support.customtabs.ICustomTabsService
        public final boolean FlutterError(ICustomTabsCallback iCustomTabsCallback, IBinder iBinder, Bundle bundle) {
            PendingIntent pendingIntent;
            EngagementSignalsCallbackRemote.IsEnabledMessage(iBinder);
            if (bundle == null) {
                pendingIntent = null;
            } else {
                PendingIntent pendingIntent2 = (PendingIntent) bundle.getParcelable("android.support.customtabs.extra.SESSION_ID");
                bundle.remove("android.support.customtabs.extra.SESSION_ID");
                pendingIntent = pendingIntent2;
            }
            new CustomTabsSessionToken(iCustomTabsCallback, pendingIntent);
            return CustomTabsService.Messages_gKt();
        }

        @Override // android.support.customtabs.ICustomTabsService
        public final boolean FlutterError(ICustomTabsCallback iCustomTabsCallback, Bundle bundle) {
            PendingIntent pendingIntent;
            if (bundle == null) {
                pendingIntent = null;
            } else {
                PendingIntent pendingIntent2 = (PendingIntent) bundle.getParcelable("android.support.customtabs.extra.SESSION_ID");
                bundle.remove("android.support.customtabs.extra.SESSION_ID");
                pendingIntent = pendingIntent2;
            }
            return FlutterError(iCustomTabsCallback, pendingIntent);
        }
    }

    protected final boolean IsEnabledMessageCompanion(CustomTabsSessionToken customTabsSessionToken) {
        try {
        } catch (NoSuchElementException unused) {
            return false;
        }
        synchronized (this.FlutterError) {
            ICustomTabsCallback iCustomTabsCallback = customTabsSessionToken.ColorUtils;
            IBinder iBinderAsBinder = iCustomTabsCallback == null ? null : iCustomTabsCallback.asBinder();
            if (iBinderAsBinder == null) {
                return false;
            }
            iBinderAsBinder.unlinkToDeath(this.FlutterError.get(iBinderAsBinder), 0);
            this.FlutterError.remove(iBinderAsBinder);
            return true;
            return false;
        }
    }

    protected final boolean ToggleMessage() {
        return WakelockPlusApiCompanion();
    }

    @Override // android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }
}
