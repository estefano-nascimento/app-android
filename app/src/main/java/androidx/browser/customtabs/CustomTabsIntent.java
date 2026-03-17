package androidx.browser.customtabs;

import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.LocaleList;
import android.text.TextUtils;
import android.util.SparseArray;
import androidx.browser.customtabs.CustomTabColorSchemeParams;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class CustomTabsIntent {
    public final Bundle ColorUtilsCompanion;
    public final Intent IsEnabledMessage;

    @Retention(RetentionPolicy.SOURCE)
    public @interface ActivityHeightResizeBehavior {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface ActivitySideSheetDecorationType {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface ActivitySideSheetPosition {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface ActivitySideSheetRoundedCornersPosition {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface CloseButtonPosition {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface ColorScheme {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface ShareState {
    }

    public static int IsEnabledMessage() {
        return 5;
    }

    CustomTabsIntent(Intent intent, Bundle bundle) {
        this.IsEnabledMessage = intent;
        this.ColorUtilsCompanion = bundle;
    }

    public static final class Builder {
        public boolean ColorUtils;
        public ActivityOptions ColorUtilsCompanion;
        public final Intent FlutterError;
        public final CustomTabColorSchemeParams.Builder IsEnabledMessage;
        public Bundle IsEnabledMessageCompanion;
        private SparseArray<Bundle> Messages_gKt;
        private int ToggleMessage;
        private boolean ToggleMessageCompanion;
        public ArrayList<Bundle> WakelockPlusApi;
        private ArrayList<Bundle> WakelockPlusApiCompanion;

        public Builder() {
            this.FlutterError = new Intent("android.intent.action.VIEW");
            this.IsEnabledMessage = new CustomTabColorSchemeParams.Builder();
            this.ToggleMessage = 0;
            this.ColorUtils = true;
        }

        public Builder(CustomTabsSession customTabsSession) {
            Intent intent = new Intent("android.intent.action.VIEW");
            this.FlutterError = intent;
            this.IsEnabledMessage = new CustomTabColorSchemeParams.Builder();
            this.ToggleMessage = 0;
            this.ColorUtils = true;
            if (customTabsSession != null) {
                intent.setPackage(customTabsSession.IsEnabledMessageCompanion.getPackageName());
                ColorUtils(customTabsSession.ColorUtils.asBinder(), customTabsSession.ColorUtilsCompanion);
            }
        }

        public void ColorUtils(IBinder iBinder, PendingIntent pendingIntent) {
            Bundle bundle = new Bundle();
            bundle.putBinder("android.support.customtabs.extra.SESSION", iBinder);
            if (pendingIntent != null) {
                bundle.putParcelable("android.support.customtabs.extra.SESSION_ID", pendingIntent);
            }
            this.FlutterError.putExtras(bundle);
        }

        public final Builder ColorUtils(int i) {
            if (i < 0 || i > 2) {
                throw new IllegalArgumentException("Invalid value for the shareState argument");
            }
            this.ToggleMessage = i;
            if (i == 1) {
                this.FlutterError.putExtra("android.support.customtabs.extra.SHARE_MENU_ITEM", true);
            } else if (i == 2) {
                this.FlutterError.putExtra("android.support.customtabs.extra.SHARE_MENU_ITEM", false);
            } else {
                this.FlutterError.removeExtra("android.support.customtabs.extra.SHARE_MENU_ITEM");
            }
            return this;
        }

        public final CustomTabsIntent ColorUtilsCompanion() {
            if (!this.FlutterError.hasExtra("android.support.customtabs.extra.SESSION")) {
                ColorUtils(null, null);
            }
            ArrayList<Bundle> arrayList = this.WakelockPlusApi;
            if (arrayList != null) {
                this.FlutterError.putParcelableArrayListExtra("android.support.customtabs.extra.MENU_ITEMS", arrayList);
            }
            ArrayList<Bundle> arrayList2 = this.WakelockPlusApiCompanion;
            if (arrayList2 != null) {
                this.FlutterError.putParcelableArrayListExtra("android.support.customtabs.extra.TOOLBAR_ITEMS", arrayList2);
            }
            this.FlutterError.putExtra("android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS", this.ColorUtils);
            Intent intent = this.FlutterError;
            CustomTabColorSchemeParams.Builder builder = this.IsEnabledMessage;
            intent.putExtras(new CustomTabColorSchemeParams(builder.IsEnabledMessage, builder.ColorUtils, builder.IsEnabledMessageCompanion, builder.ColorUtilsCompanion).FlutterError());
            Bundle bundle = this.IsEnabledMessageCompanion;
            if (bundle != null) {
                this.FlutterError.putExtras(bundle);
            }
            if (this.Messages_gKt != null) {
                Bundle bundle2 = new Bundle();
                bundle2.putSparseParcelableArray("androidx.browser.customtabs.extra.COLOR_SCHEME_PARAMS", this.Messages_gKt);
                this.FlutterError.putExtras(bundle2);
            }
            this.FlutterError.putExtra("androidx.browser.customtabs.extra.SHARE_STATE", this.ToggleMessage);
            if (Build.VERSION.SDK_INT >= 24) {
                String strIsEnabledMessageCompanion = Api24Impl.IsEnabledMessageCompanion();
                if (!TextUtils.isEmpty(strIsEnabledMessageCompanion)) {
                    Bundle bundleExtra = this.FlutterError.hasExtra("com.android.browser.headers") ? this.FlutterError.getBundleExtra("com.android.browser.headers") : new Bundle();
                    if (!bundleExtra.containsKey("Accept-Language")) {
                        bundleExtra.putString("Accept-Language", strIsEnabledMessageCompanion);
                        this.FlutterError.putExtra("com.android.browser.headers", bundleExtra);
                    }
                }
            }
            if (Build.VERSION.SDK_INT >= 34) {
                if (this.ColorUtilsCompanion == null) {
                    this.ColorUtilsCompanion = Api23Impl.ColorUtils();
                }
                Api34Impl.IsEnabledMessage(this.ColorUtilsCompanion, this.ToggleMessageCompanion);
            }
            ActivityOptions activityOptions = this.ColorUtilsCompanion;
            return new CustomTabsIntent(this.FlutterError, activityOptions != null ? activityOptions.toBundle() : null);
        }
    }

    public static Intent IsEnabledMessage(Intent intent) {
        if (intent == null) {
            intent = new Intent("android.intent.action.VIEW");
        }
        intent.addFlags(268435456);
        intent.putExtra("android.support.customtabs.extra.user_opt_out", true);
        return intent;
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class Api21Impl {
        private Api21Impl() {
        }
    }

    static class Api23Impl {
        private Api23Impl() {
        }

        static ActivityOptions ColorUtils() {
            return ActivityOptions.makeBasic();
        }
    }

    static class Api24Impl {
        private Api24Impl() {
        }

        static String IsEnabledMessageCompanion() {
            LocaleList adjustedDefault = LocaleList.getAdjustedDefault();
            if (adjustedDefault.size() > 0) {
                return adjustedDefault.get(0).toLanguageTag();
            }
            return null;
        }
    }

    static class Api34Impl {
        private Api34Impl() {
        }

        static void IsEnabledMessage(ActivityOptions activityOptions, boolean z) {
            activityOptions.setShareIdentityEnabled(z);
        }
    }
}
