package io.flutter.embedding.android;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ExpandableListView;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import br.com.rico.mobile.R;
import br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterActivity;
import com.google.common.base.Ascii;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import io.flutter.Log;
import io.flutter.embedding.android.FlutterActivityLaunchConfigs;
import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.embedding.engine.FlutterShellArgs;
import io.flutter.embedding.engine.plugins.util.GeneratedPluginRegister;
import io.flutter.plugin.platform.PlatformPlugin;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import o.ICustomTabsService;
import org.bouncycastle.math.Primes;

/* JADX INFO: loaded from: classes.dex */
public class FlutterFragmentActivity extends FragmentActivity implements FlutterEngineProvider, FlutterEngineConfigurator {
    private static int ColorUtils = 0;
    public static final int FRAGMENT_CONTAINER_ID;
    private static final String TAG = "FlutterFragmentActivity";
    private static final String TAG_FLUTTER_FRAGMENT = "flutter_fragment";
    private FlutterFragment flutterFragment;
    private static final byte[] $$j = {93, -70, -47, -67};
    private static final int $$k = 137;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$d = {38, 68, 73, 54, 42, -46, 41, -13, 1, 10, -7, -1, -23, Ascii.CAN, Ascii.SO, 0, -18, 6, -2, -34, 44, -2, 3, -15, Ascii.CR, -5, 6, -1, 44, -3, 3, 3, -29, Ascii.US, -11, 3, 7, 38, 9, -1, 0, -15, Ascii.CR, -45, 45, 0, -3, 3};
    private static final int $$e = 188;
    private static int IsEnabledMessageCompanion = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x0029). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$l(byte r5, byte r6, byte r7) {
        /*
            int r7 = r7 * 2
            int r0 = 1 - r7
            byte[] r1 = io.flutter.embedding.android.FlutterFragmentActivity.$$j
            int r5 = r5 + 4
            int r6 = r6 * 3
            int r6 = 70 - r6
            byte[] r0 = new byte[r0]
            r2 = 0
            int r7 = 0 - r7
            if (r1 != 0) goto L17
            r4 = r6
            r6 = r7
            r3 = r2
            goto L29
        L17:
            r3 = r2
        L18:
            int r5 = r5 + 1
            byte r4 = (byte) r6
            r0[r3] = r4
            if (r3 != r7) goto L25
            java.lang.String r5 = new java.lang.String
            r5.<init>(r0, r2)
            return r5
        L25:
            r4 = r1[r5]
            int r3 = r3 + 1
        L29:
            int r6 = r6 + r4
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: io.flutter.embedding.android.FlutterFragmentActivity.$$l(byte, byte, byte):java.lang.String");
    }

    private static void d(byte b, byte b2, int i, Object[] objArr) {
        byte[] bArr = $$d;
        int i2 = 73 - (i * 3);
        int i3 = 37 - (b * 3);
        byte[] bArr2 = new byte[b2 + 10];
        int i4 = b2 + 9;
        int i5 = -1;
        if (bArr == null) {
            i5 = -1;
            i2 = i3 + i2;
            i3++;
        }
        while (true) {
            int i6 = i5 + 1;
            bArr2[i6] = (byte) i2;
            if (i6 == i4) {
                objArr[0] = new String(bArr2, 0);
                return;
            }
            int i7 = i2;
            i5 = i6;
            i2 = bArr[i3] + i7;
            i3++;
        }
    }

    @Override // io.flutter.embedding.android.FlutterEngineConfigurator
    public void cleanUpFlutterEngine(FlutterEngine flutterEngine) {
    }

    @Override // io.flutter.embedding.android.FlutterEngineProvider
    public FlutterEngine provideFlutterEngine(Context context) {
        return null;
    }

    protected boolean shouldAttachEngineToActivity() {
        return true;
    }

    static {
        FlutterError();
        FRAGMENT_CONTAINER_ID = View.generateViewId();
    }

    public static Intent createDefaultIntent(Context context) {
        return withNewEngine().build(context);
    }

    public static NewEngineIntentBuilder withNewEngine() {
        return new NewEngineIntentBuilder(FlutterFragmentActivity.class);
    }

    /* JADX INFO: loaded from: classes10.dex */
    public static class NewEngineIntentBuilder {
        private final Class<? extends FlutterFragmentActivity> activityClass;
        private List<String> dartEntrypointArgs;
        private String initialRoute = "/";
        private String backgroundMode = FlutterActivityLaunchConfigs.DEFAULT_BACKGROUND_MODE;

        public NewEngineIntentBuilder dartEntrypointArgs(List<String> list) {
            this.dartEntrypointArgs = list;
            return this;
        }

        public NewEngineIntentBuilder initialRoute(String str) {
            this.initialRoute = str;
            return this;
        }

        public NewEngineIntentBuilder(Class<? extends FlutterFragmentActivity> cls) {
            this.activityClass = cls;
        }

        public NewEngineIntentBuilder backgroundMode(FlutterActivityLaunchConfigs.BackgroundMode backgroundMode) {
            this.backgroundMode = backgroundMode.name();
            return this;
        }

        public Intent build(Context context) {
            Intent intentPutExtra = new Intent(context, this.activityClass).putExtra("route", this.initialRoute).putExtra("background_mode", this.backgroundMode).putExtra("destroy_engine_with_activity", true);
            if (this.dartEntrypointArgs != null) {
                intentPutExtra.putExtra("dart_entrypoint_args", new ArrayList(this.dartEntrypointArgs));
            }
            return intentPutExtra;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x015f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void e(boolean r21, int r22, int r23, char[] r24, int r25, java.lang.Object[] r26) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 361
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.flutter.embedding.android.FlutterFragmentActivity.e(boolean, int, int, char[], int, java.lang.Object[]):void");
    }

    public static CachedEngineIntentBuilder withCachedEngine(String str) {
        return new CachedEngineIntentBuilder(FlutterFragmentActivity.class, str);
    }

    /* JADX INFO: loaded from: classes10.dex */
    public static class CachedEngineIntentBuilder {
        private final Class<? extends FlutterFragmentActivity> activityClass;
        private final String cachedEngineId;
        private boolean destroyEngineWithActivity = false;
        private String backgroundMode = FlutterActivityLaunchConfigs.DEFAULT_BACKGROUND_MODE;

        public CachedEngineIntentBuilder destroyEngineWithActivity(boolean z) {
            this.destroyEngineWithActivity = z;
            return this;
        }

        public CachedEngineIntentBuilder(Class<? extends FlutterFragmentActivity> cls, String str) {
            this.activityClass = cls;
            this.cachedEngineId = str;
        }

        public CachedEngineIntentBuilder backgroundMode(FlutterActivityLaunchConfigs.BackgroundMode backgroundMode) {
            this.backgroundMode = backgroundMode.name();
            return this;
        }

        public Intent build(Context context) {
            return new Intent(context, this.activityClass).putExtra(CommonsFlutterActivity.ENGINE_ID_EXTRA, this.cachedEngineId).putExtra("destroy_engine_with_activity", this.destroyEngineWithActivity).putExtra("background_mode", this.backgroundMode);
        }
    }

    public static NewEngineInGroupIntentBuilder withNewEngineInGroup(String str) {
        return new NewEngineInGroupIntentBuilder(FlutterFragmentActivity.class, str);
    }

    /* JADX INFO: loaded from: classes10.dex */
    public static class NewEngineInGroupIntentBuilder {
        private final Class<? extends FlutterFragmentActivity> activityClass;
        private final String cachedEngineGroupId;
        private String dartEntrypoint = "main";
        private String initialRoute = "/";
        private String backgroundMode = FlutterActivityLaunchConfigs.DEFAULT_BACKGROUND_MODE;

        public NewEngineInGroupIntentBuilder dartEntrypoint(String str) {
            this.dartEntrypoint = str;
            return this;
        }

        public NewEngineInGroupIntentBuilder initialRoute(String str) {
            this.initialRoute = str;
            return this;
        }

        public NewEngineInGroupIntentBuilder(Class<? extends FlutterFragmentActivity> cls, String str) {
            this.activityClass = cls;
            this.cachedEngineGroupId = str;
        }

        public NewEngineInGroupIntentBuilder backgroundMode(FlutterActivityLaunchConfigs.BackgroundMode backgroundMode) {
            this.backgroundMode = backgroundMode.name();
            return this;
        }

        public Intent build(Context context) {
            return new Intent(context, this.activityClass).putExtra("dart_entrypoint", this.dartEntrypoint).putExtra("route", this.initialRoute).putExtra("cached_engine_group_id", this.cachedEngineGroupId).putExtra("background_mode", this.backgroundMode).putExtra("destroy_engine_with_activity", true);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        switchLaunchThemeForNormalTheme();
        this.flutterFragment = retrieveExistingFlutterFragmentIfPossible();
        super.onCreate(bundle);
        configureWindowForTransparency();
        setContentView(createFragmentContainer());
        configureStatusBarForFullscreenFlutterExperience();
        ensureFlutterFragmentCreated();
    }

    private void switchLaunchThemeForNormalTheme() {
        try {
            Bundle metaData = getMetaData();
            if (metaData == null) {
                Log.v(TAG, "Using the launch theme as normal theme.");
            } else {
                int i = metaData.getInt("io.flutter.embedding.android.NormalTheme", -1);
                if (i != -1) {
                    setTheme(i);
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
            Log.e(TAG, "Could not read meta-data for FlutterFragmentActivity. Using the launch theme as normal theme.");
        }
    }

    private void configureWindowForTransparency() {
        if (getBackgroundMode() == FlutterActivityLaunchConfigs.BackgroundMode.transparent) {
            getWindow().setBackgroundDrawable(new ColorDrawable(0));
        }
    }

    private View createFragmentContainer() {
        FrameLayout frameLayoutProvideRootLayout = provideRootLayout(this);
        frameLayoutProvideRootLayout.setId(FRAGMENT_CONTAINER_ID);
        frameLayoutProvideRootLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        return frameLayoutProvideRootLayout;
    }

    FlutterFragment retrieveExistingFlutterFragmentIfPossible() {
        return (FlutterFragment) getSupportFragmentManager().findFragmentByTag(TAG_FLUTTER_FRAGMENT);
    }

    private void ensureFlutterFragmentCreated() {
        if (this.flutterFragment == null) {
            this.flutterFragment = retrieveExistingFlutterFragmentIfPossible();
        }
        if (this.flutterFragment == null) {
            this.flutterFragment = createFlutterFragment();
            getSupportFragmentManager().FlutterError().IsEnabledMessage(FRAGMENT_CONTAINER_ID, this.flutterFragment, TAG_FLUTTER_FRAGMENT).FlutterError();
        }
    }

    protected FlutterFragment createFlutterFragment() {
        TransparencyMode transparencyMode;
        FlutterActivityLaunchConfigs.BackgroundMode backgroundMode = getBackgroundMode();
        RenderMode renderMode = getRenderMode();
        if (backgroundMode == FlutterActivityLaunchConfigs.BackgroundMode.opaque) {
            transparencyMode = TransparencyMode.opaque;
        } else {
            transparencyMode = TransparencyMode.transparent;
        }
        boolean z = renderMode == RenderMode.surface;
        if (getCachedEngineId() != null) {
            Log.v(TAG, "Creating FlutterFragment with cached engine:\nCached engine ID: " + getCachedEngineId() + "\nWill destroy engine when Activity is destroyed: " + shouldDestroyEngineWithHost() + "\nBackground transparency mode: " + backgroundMode + "\nWill attach FlutterEngine to Activity: " + shouldAttachEngineToActivity());
            return FlutterFragment.withCachedEngine(getCachedEngineId()).renderMode(renderMode).transparencyMode(transparencyMode).handleDeeplinking(Boolean.valueOf(shouldHandleDeeplinking())).shouldAttachEngineToActivity(shouldAttachEngineToActivity()).destroyEngineWithFragment(shouldDestroyEngineWithHost()).shouldDelayFirstAndroidViewDraw(z).shouldAutomaticallyHandleOnBackPressed(true).build();
        }
        StringBuilder sb = new StringBuilder("Creating FlutterFragment with new engine:\nCached engine group ID: ");
        sb.append(getCachedEngineGroupId());
        sb.append("\nBackground transparency mode: ");
        sb.append(backgroundMode);
        sb.append("\nDart entrypoint: ");
        sb.append(getDartEntrypointFunctionName());
        sb.append("\nDart entrypoint library uri: ");
        sb.append(getDartEntrypointLibraryUri() != null ? getDartEntrypointLibraryUri() : "\"\"");
        sb.append("\nInitial route: ");
        sb.append(getInitialRoute());
        sb.append("\nApp bundle path: ");
        sb.append(getAppBundlePath());
        sb.append("\nWill attach FlutterEngine to Activity: ");
        sb.append(shouldAttachEngineToActivity());
        Log.v(TAG, sb.toString());
        if (getCachedEngineGroupId() != null) {
            return FlutterFragment.withNewEngineInGroup(getCachedEngineGroupId()).dartEntrypoint(getDartEntrypointFunctionName()).initialRoute(getInitialRoute()).handleDeeplinking(shouldHandleDeeplinking()).renderMode(renderMode).transparencyMode(transparencyMode).shouldAttachEngineToActivity(shouldAttachEngineToActivity()).shouldDelayFirstAndroidViewDraw(z).shouldAutomaticallyHandleOnBackPressed(true).build();
        }
        return FlutterFragment.withNewEngine().dartEntrypoint(getDartEntrypointFunctionName()).dartLibraryUri(getDartEntrypointLibraryUri()).dartEntrypointArgs(getDartEntrypointArgs()).initialRoute(getInitialRoute()).appBundlePath(getAppBundlePath()).flutterShellArgs(FlutterShellArgs.fromIntent(getIntent())).handleDeeplinking(Boolean.valueOf(shouldHandleDeeplinking())).renderMode(renderMode).transparencyMode(transparencyMode).shouldAttachEngineToActivity(shouldAttachEngineToActivity()).shouldDelayFirstAndroidViewDraw(z).shouldAutomaticallyHandleOnBackPressed(true).build();
    }

    private void configureStatusBarForFullscreenFlutterExperience() {
        Window window = getWindow();
        window.addFlags(Integer.MIN_VALUE);
        window.setStatusBarColor(1073741824);
        window.getDecorView().setSystemUiVisibility(PlatformPlugin.DEFAULT_SYSTEM_UI);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        this.flutterFragment.onPostResume();
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        this.flutterFragment.onNewIntent(intent);
        super.onNewIntent(intent);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        this.flutterFragment.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onUserLeaveHint() {
        this.flutterFragment.onUserLeaveHint();
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        super.onTrimMemory(i);
        this.flutterFragment.onTrimMemory(i);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        this.flutterFragment.onActivityResult(i, i2, intent);
    }

    protected FlutterEngine getFlutterEngine() {
        return this.flutterFragment.getFlutterEngine();
    }

    public boolean shouldDestroyEngineWithHost() {
        return getIntent().getBooleanExtra("destroy_engine_with_activity", false);
    }

    protected boolean shouldHandleDeeplinking() {
        try {
            Bundle metaData = getMetaData();
            if (metaData != null) {
                return metaData.getBoolean("flutter_deeplinking_enabled");
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return false;
    }

    @Override // io.flutter.embedding.android.FlutterEngineConfigurator
    public void configureFlutterEngine(FlutterEngine flutterEngine) {
        FlutterFragment flutterFragment = this.flutterFragment;
        if (flutterFragment == null || !flutterFragment.isFlutterEngineInjected()) {
            GeneratedPluginRegister.registerGeneratedPlugins(flutterEngine);
        }
    }

    protected String getAppBundlePath() {
        String dataString;
        if (isDebuggable() && "android.intent.action.RUN".equals(getIntent().getAction()) && (dataString = getIntent().getDataString()) != null) {
            return dataString;
        }
        return null;
    }

    protected Bundle getMetaData() throws PackageManager.NameNotFoundException {
        return getPackageManager().getActivityInfo(getComponentName(), 128).metaData;
    }

    public String getDartEntrypointFunctionName() {
        String string;
        try {
            Bundle metaData = getMetaData();
            string = metaData != null ? metaData.getString("io.flutter.Entrypoint") : null;
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return string != null ? string : "main";
    }

    public List<String> getDartEntrypointArgs() {
        return (List) getIntent().getSerializableExtra("dart_entrypoint_args");
    }

    public String getDartEntrypointLibraryUri() {
        try {
            Bundle metaData = getMetaData();
            if (metaData != null) {
                return metaData.getString("io.flutter.EntrypointUri");
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return null;
    }

    protected String getInitialRoute() {
        if (getIntent().hasExtra("route")) {
            return getIntent().getStringExtra("route");
        }
        try {
            Bundle metaData = getMetaData();
            if (metaData != null) {
                return metaData.getString("io.flutter.InitialRoute");
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return null;
    }

    protected String getCachedEngineId() {
        return getIntent().getStringExtra(CommonsFlutterActivity.ENGINE_ID_EXTRA);
    }

    protected String getCachedEngineGroupId() {
        return getIntent().getStringExtra("cached_engine_group_id");
    }

    protected FlutterActivityLaunchConfigs.BackgroundMode getBackgroundMode() {
        if (getIntent().hasExtra("background_mode")) {
            return FlutterActivityLaunchConfigs.BackgroundMode.valueOf(getIntent().getStringExtra("background_mode"));
        }
        return FlutterActivityLaunchConfigs.BackgroundMode.opaque;
    }

    protected RenderMode getRenderMode() {
        return getBackgroundMode() == FlutterActivityLaunchConfigs.BackgroundMode.opaque ? RenderMode.surface : RenderMode.texture;
    }

    private boolean isDebuggable() {
        return (getApplicationInfo().flags & 2) != 0;
    }

    protected FrameLayout provideRootLayout(Context context) {
        return new FrameLayout(context);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStart() {
        Object[] objArr;
        char c;
        int i = 2 % 2;
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char cIndexOf = (char) (TextUtils.indexOf((CharSequence) "", '0') + 1);
            int i2 = (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1)) + 872;
            int size = View.MeasureSpec.getSize(0) + 35;
            byte[] bArr = $$d;
            Object[] objArr2 = new Object[1];
            d((byte) (-bArr[34]), (byte) (-bArr[23]), bArr[15], objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf, i2, size, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        e(true, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_date_picker_headline_description).substring(7, 8).codePointAt(0) + 174, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_suggestions_available).substring(0, 3).length() - 2, new char[]{65534, '\b', 0, '\f', '\t', 65504, '\n', 2, 17, 16, 22, 65520, 65483, 16, '\f', 65483, 1, 6, '\f', 15, 1, 11}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 13, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        e(false, TextUtils.lastIndexOf("", '0') + Primes.SMALL_FACTOR_LIMIT, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 23, new char[]{'\t', '\f', 65534, 65533, 65515, 65534, 65530, 5, '\r', 2, 6, 65534, 65534, 5, 65530}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 20, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char doubleTapTimeout = (char) (ViewConfiguration.getDoubleTapTimeout() >> 16);
            int iAxisFromString = MotionEvent.axisFromString("") + 873;
            int i3 = 35 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
            Object[] objArr5 = new Object[1];
            d(r18[22], r18[15], (byte) (-$$d[18]), objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(doubleTapTimeout, iAxisFromString, i3, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            int i4 = IsEnabledMessageCompanion + 9;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char offsetAfter = (char) TextUtils.getOffsetAfter("", 0);
                int iAxisFromString2 = 871 - MotionEvent.axisFromString("");
                int packedPositionGroup = 35 - ExpandableListView.getPackedPositionGroup(0L);
                Object[] objArr6 = new Object[1];
                d(r0[15], (byte) (-$$d[18]), r0[8], objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(offsetAfter, iAxisFromString2, packedPositionGroup, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i6 = ((int[]) objArr7[2])[0];
            int i7 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int i8 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getConfiguration().screenLayout;
            int i9 = ~i8;
            int i10 = (-2082085008) + (((~(i9 | 774629372)) | 380961160) * (-1042)) + ((774629372 | i8) * 521) + (((~(i8 | (-380961161))) | 102826376 | (~(i9 | 1052764156))) * 521) + 1102778726;
            int i11 = (i10 << 13) ^ i10;
            int i12 = i11 ^ (i11 >>> 17);
            ((int[]) objArr[0])[0] = i12 ^ (i12 << 5);
            c = 3;
        } else {
            Object[] objArr8 = new Object[1];
            e(true, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.abc_menu_function_shortcut_label).substring(0, 9).length() + 196, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(17) - 95, new char[]{'\n', 65484, 65535, 20, 65535, '\b', 11, 3, 18, 17, 23, 65521, 65484, 5, '\f', 65535}, 16 - View.resolveSize(0, 0), objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            e(true, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_time_picker_minute_text_field).substring(1, 9).codePointAt(4) + 104, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.days_text).substring(0, 1).length() + 10, new char[]{'\r', 65531, 65506, 19, 14, 3, 14, '\b', 65535, 65534, 3, 65535, 65534, '\t', 65501, 2}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.abc_action_mode_done).substring(1, 3).length() + 14, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {-1526338415};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) ((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) - 1), 1188 - TextUtils.indexOf("", ""), KeyEvent.getDeadChar(0, 0) + 33, 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, 1102778726, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char cAxisFromString = (char) ((-1) - MotionEvent.axisFromString(""));
                    int iMyPid = 872 - (Process.myPid() >> 22);
                    int scrollBarSize = (ViewConfiguration.getScrollBarSize() >> 8) + 35;
                    Object[] objArr12 = new Object[1];
                    d(r11[15], (byte) (-$$d[18]), r11[8], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(cAxisFromString, iMyPid, scrollBarSize, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), 1090 - (ViewConfiguration.getWindowTouchSlop() >> 8), 52 - Color.green(0)), Boolean.TYPE});
                }
                Object[] objArr13 = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char doubleTapTimeout2 = (char) (ViewConfiguration.getDoubleTapTimeout() >> 16);
                    int iMyPid2 = (Process.myPid() >> 22) + 872;
                    int maxKeyCode = (KeyEvent.getMaxKeyCode() >> 16) + 35;
                    Object[] objArr14 = new Object[1];
                    d(r8[15], (byte) (-$$d[18]), r8[8], objArr14);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(doubleTapTimeout2, iMyPid2, maxKeyCode, 1224434860, false, (String) objArr14[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr13);
                try {
                    int length = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 188;
                    Method method = Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]);
                    Object[] objArr15 = new Object[1];
                    e(true, length, ((Context) method.invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_bottom_sheet_pane_title).substring(6, 7).codePointAt(0) - 31, new char[]{65534, '\b', 0, '\f', '\t', 65504, '\n', 2, 17, 16, 22, 65520, 65483, 16, '\f', 65483, 1, 6, '\f', 15, 1, 11}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.use_fingerprint_or_screen_lock_label).substring(0, 2).codePointAt(0) - 63, objArr15);
                    Class<?> cls3 = Class.forName((String) objArr15[0]);
                    Object[] objArr16 = new Object[1];
                    e(false, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.use_biometric_or_screen_lock_label).substring(0, 2).codePointAt(0) + 125, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.abc_menu_delete_shortcut_label).substring(0, 6).codePointAt(3) - 89, new char[]{'\t', '\f', 65534, 65533, 65515, 65534, 65530, 5, '\r', 2, 6, 65534, 65534, 5, 65530}, 14 - TextUtils.indexOf((CharSequence) "", '0', 0, 0), objArr16);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr16[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char touchSlop = (char) (ViewConfiguration.getTouchSlop() >> 8);
                        int i13 = 872 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
                        int iLastIndexOf = TextUtils.lastIndexOf("", '0') + 36;
                        Object[] objArr17 = new Object[1];
                        d(r2[22], r2[15], (byte) (-$$d[18]), objArr17);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(touchSlop, i13, iLastIndexOf, -1719256914, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char minimumFlingVelocity = (char) (ViewConfiguration.getMinimumFlingVelocity() >> 16);
                        int i14 = 873 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1));
                        int jumpTapTimeout = (ViewConfiguration.getJumpTapTimeout() >> 16) + 35;
                        byte[] bArr2 = $$d;
                        Object[] objArr18 = new Object[1];
                        d((byte) (-bArr2[34]), (byte) (-bArr2[23]), bArr2[15], objArr18);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(minimumFlingVelocity, i14, jumpTapTimeout, 573025130, false, (String) objArr18[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
                    objArr = objArr13;
                    c = 3;
                } catch (Exception unused) {
                    throw new RuntimeException();
                }
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
        int i15 = ((int[]) objArr[c])[0];
        int i16 = ((int[]) objArr[2])[0];
        if (i16 != i15) {
            ArrayList arrayList = new ArrayList();
            String[] strArr2 = (String[]) objArr[1];
            if (strArr2 != null) {
                int i17 = IsEnabledMessageCompanion + 103;
                ColorUtilsCompanion = i17 % 128;
                int i18 = i17 % 2;
                for (String str : strArr2) {
                    int i19 = IsEnabledMessageCompanion + 69;
                    ColorUtilsCompanion = i19 % 128;
                    int i20 = i19 % 2;
                    arrayList.add(str);
                }
            }
            throw new RuntimeException(String.valueOf(i16));
        }
        Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i21 = ((int[]) objArr[0])[0];
        int i22 = ((int[]) objArr[2])[0];
        int i23 = ((int[]) objArr[3])[0];
        String[] strArr3 = (String[]) objArr[1];
        int i24 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getDisplayMetrics().heightPixels;
        int i25 = i21 + (-769817418) + (((~((-136377350) | i24)) | (~(1019213183 | i24))) * 69) + (((~(i24 | 405009789)) | (~((-750580744) | i24)) | 614203394) * (-69)) + 1355769176;
        int i26 = (i25 << 13) ^ i25;
        int i27 = i26 ^ (i26 >>> 17);
        ((int[]) objArr19[0])[0] = i27 ^ (i27 << 5);
        int i28 = ColorUtilsCompanion + 99;
        IsEnabledMessageCompanion = i28 % 128;
        int i29 = i28 % 2;
        super.onStart();
        int i30 = ColorUtilsCompanion + 59;
        IsEnabledMessageCompanion = i30 % 128;
        int i31 = i30 % 2;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        char c;
        int i;
        Object[] objArr;
        int i2 = 2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char cAlpha = (char) Color.alpha(0);
            int iResolveSize = View.resolveSize(0, 0) + 872;
            int i3 = (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 34;
            byte[] bArr = $$d;
            Object[] objArr2 = new Object[1];
            d((byte) (-bArr[34]), (byte) (-bArr[23]), bArr[15], objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(cAlpha, iResolveSize, i3, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        e(true, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.selected).substring(0, 5).codePointAt(1) + 105, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() - 17, new char[]{65534, '\b', 0, '\f', '\t', 65504, '\n', 2, 17, 16, 22, 65520, 65483, 16, '\f', 65483, 1, 6, '\f', 15, 1, 11}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.biometric_prompt_message).substring(0, 4).codePointAt(3) - 10, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        e(false, View.resolveSize(0, 0) + 210, 12 - KeyEvent.keyCodeFromString(""), new char[]{'\t', '\f', 65534, 65533, 65515, 65534, 65530, 5, '\r', 2, 6, 65534, 65534, 5, 65530}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.fingerprint_error_hw_not_available).substring(11, 12).length() + 14, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char cResolveSizeAndState = (char) View.resolveSizeAndState(0, 0, 0);
            int windowTouchSlop = 872 - (ViewConfiguration.getWindowTouchSlop() >> 8);
            int keyRepeatTimeout = 35 - (ViewConfiguration.getKeyRepeatTimeout() >> 16);
            Object[] objArr5 = new Object[1];
            d(r17[22], r17[15], (byte) (-$$d[18]), objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(cResolveSizeAndState, windowTouchSlop, keyRepeatTimeout, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            int i4 = ColorUtilsCompanion + 41;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char trimmedLength = (char) TextUtils.getTrimmedLength("");
                int longPressTimeout = (ViewConfiguration.getLongPressTimeout() >> 16) + 872;
                int touchSlop = 35 - (ViewConfiguration.getTouchSlop() >> 8);
                Object[] objArr6 = new Object[1];
                d(r0[15], (byte) (-$$d[18]), r0[8], objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(trimmedLength, longPressTimeout, touchSlop, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            c = 3;
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i6 = ((int[]) objArr7[2])[0];
            int i7 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int i8 = ~System.identityHashCode(this);
            int i9 = (-1019669852) + (((~(i8 | (-555532545))) | (~((-33559683) | i8))) * (-184)) + ((283249153 | (~((-316808836) | i8)) | (~((-838781698) | i8))) * 184) + 1879743611;
            int i10 = (i9 << 13) ^ i9;
            int i11 = i10 ^ (i10 >>> 17);
            ((int[]) objArr[0])[0] = i11 ^ (i11 << 5);
            i = 2;
        } else {
            c = 3;
            Object[] objArr8 = new Object[1];
            e(true, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_date_picker_headline_description).substring(7, 8).codePointAt(0) + 173, (ViewConfiguration.getDoubleTapTimeout() >> 16) + 6, new char[]{'\n', 65484, 65535, 20, 65535, '\b', 11, 3, 18, 17, 23, 65521, 65484, 5, '\f', 65535}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.abc_action_bar_up_description).substring(0, 3).length() + 13, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            e(true, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 191, (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 10, new char[]{'\r', 65531, 65506, 19, 14, 3, 14, '\b', 65535, 65534, 3, 65535, 65534, '\t', 65501, 2}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 19, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {-265085387};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (KeyEvent.getMaxKeyCode() >> 16), 1188 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 33, 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, 282719827, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    int scrollDefaultDelay = (ViewConfiguration.getScrollDefaultDelay() >> 16) + 872;
                    int longPressTimeout2 = 35 - (ViewConfiguration.getLongPressTimeout() >> 16);
                    Object[] objArr12 = new Object[1];
                    d(r5[15], (byte) (-$$d[18]), r5[8], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion((char) ((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) - 1), scrollDefaultDelay, longPressTimeout2, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (TextUtils.lastIndexOf("", '0', 0) + 1), 1090 - TextUtils.getCapsMode("", 0, 0), View.resolveSizeAndState(0, 0, 0) + 52), Boolean.TYPE});
                }
                Object[] objArr13 = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char mode = (char) View.MeasureSpec.getMode(0);
                    int i12 = 872 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
                    int fadingEdgeLength = 35 - (ViewConfiguration.getFadingEdgeLength() >> 16);
                    Object[] objArr14 = new Object[1];
                    d(r6[15], (byte) (-$$d[18]), r6[8], objArr14);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(mode, i12, fadingEdgeLength, 1224434860, false, (String) objArr14[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr13);
                try {
                    Object[] objArr15 = new Object[1];
                    e(true, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(2) + 160, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_time_picker_hour_selection).substring(0, 5).codePointAt(1) - 100, new char[]{65534, '\b', 0, '\f', '\t', 65504, '\n', 2, 17, 16, 22, 65520, 65483, 16, '\f', 65483, 1, 6, '\f', 15, 1, 11}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.abc_menu_function_shortcut_label).substring(0, 9).length() + 13, objArr15);
                    Class<?> cls3 = Class.forName((String) objArr15[0]);
                    Object[] objArr16 = new Object[1];
                    e(false, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.close_drawer).substring(15, 16).length() + 209, 11 - MotionEvent.axisFromString(""), new char[]{'\t', '\f', 65534, 65533, 65515, 65534, 65530, 5, '\r', 2, 6, 65534, 65534, 5, 65530}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() - 3, objArr16);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr16[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char defaultSize = (char) View.getDefaultSize(0, 0);
                        int doubleTapTimeout = (ViewConfiguration.getDoubleTapTimeout() >> 16) + 872;
                        int iLastIndexOf = TextUtils.lastIndexOf("", '0') + 36;
                        Object[] objArr17 = new Object[1];
                        d(r9[22], r9[15], (byte) (-$$d[18]), objArr17);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(defaultSize, doubleTapTimeout, iLastIndexOf, -1719256914, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char cResolveOpacity = (char) Drawable.resolveOpacity(0, 0);
                        int iResolveOpacity = Drawable.resolveOpacity(0, 0) + 872;
                        int iGreen = 35 - Color.green(0);
                        byte[] bArr2 = $$d;
                        Object[] objArr18 = new Object[1];
                        d((byte) (-bArr2[34]), (byte) (-bArr2[23]), bArr2[15], objArr18);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(cResolveOpacity, iResolveOpacity, iGreen, 573025130, false, (String) objArr18[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
                    int i13 = IsEnabledMessageCompanion + 23;
                    ColorUtilsCompanion = i13 % 128;
                    i = 2;
                    int i14 = i13 % 2;
                    objArr = objArr13;
                } catch (Exception unused) {
                    throw new RuntimeException();
                }
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
        int i15 = ((int[]) objArr[c])[0];
        int i16 = ((int[]) objArr[i])[0];
        if (i16 != i15) {
            ArrayList arrayList = new ArrayList();
            String[] strArr2 = (String[]) objArr[1];
            if (strArr2 != null) {
                int i17 = ColorUtilsCompanion;
                int i18 = i17 + 117;
                IsEnabledMessageCompanion = i18 % 128;
                int i19 = i18 % 2;
                int i20 = i17 + 105;
                IsEnabledMessageCompanion = i20 % 128;
                if (i20 % 2 != 0) {
                    int i21 = 5 % 3;
                }
                for (String str : strArr2) {
                    arrayList.add(str);
                }
            }
            throw new RuntimeException(String.valueOf(i16));
        }
        int i22 = IsEnabledMessageCompanion + 33;
        ColorUtilsCompanion = i22 % 128;
        int i23 = i22 % i;
        Object[] objArr19 = new Object[4];
        objArr19[0] = new int[1];
        objArr19[i] = new int[]{i};
        objArr19[c] = new int[]{i};
        int i24 = ((int[]) objArr[0])[0];
        int i25 = ((int[]) objArr[i])[0];
        int i26 = ((int[]) objArr[c])[0];
        objArr19[1] = (String[]) objArr[1];
        int i27 = ~((int) SystemClock.uptimeMillis());
        int i28 = i24 + ((((-772642228) + (((~((-228919273) | i27)) | (~((-926671261) | r1))) * (-370))) + ((((~(r1 | (-228919273))) | (~(i27 | (-926671261)))) | (-1069541373)) * (-370))) - 593316778);
        int i29 = (i28 << 13) ^ i28;
        int i30 = i29 ^ (i29 >>> 17);
        ((int[]) objArr19[0])[0] = i30 ^ (i30 << 5);
    }

    static void FlutterError() {
        ColorUtils = -1358414553;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onPause() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 29;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        int i4 = IsEnabledMessageCompanion + 85;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onResume() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 69;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        int i4 = ColorUtilsCompanion + 35;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }
}
