package androidx.fragment.app;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.app.ActivityCompat;
import androidx.core.app.MultiWindowModeChangedInfo;
import androidx.core.app.OnMultiWindowModeChangedProvider;
import androidx.core.app.OnPictureInPictureModeChangedProvider;
import androidx.core.app.PictureInPictureModeChangedInfo;
import androidx.core.content.OnConfigurationChangedProvider;
import androidx.core.content.OnTrimMemoryProvider;
import androidx.core.util.Consumer;
import androidx.core.view.MenuHost;
import androidx.core.view.MenuProvider;
import androidx.fragment.R;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.SpecialEffectsController;
import androidx.fragment.app.strictmode.FragmentStrictMode;
import androidx.view.BackEventCompat;
import androidx.view.Lifecycle;
import androidx.view.LifecycleEventObserver;
import androidx.view.LifecycleOwner;
import androidx.view.OnBackPressedCallback;
import androidx.view.OnBackPressedDispatcher;
import androidx.view.OnBackPressedDispatcherOwner;
import androidx.view.SavedStateRegistry;
import androidx.view.SavedStateRegistryOwner;
import androidx.view.ViewModelStore;
import androidx.view.ViewModelStoreOwner;
import androidx.view.result.ActivityResult;
import androidx.view.result.ActivityResultCallback;
import androidx.view.result.ActivityResultLauncher;
import androidx.view.result.ActivityResultRegistry;
import androidx.view.result.ActivityResultRegistryOwner;
import androidx.view.result.IntentSenderRequest;
import androidx.view.result.contract.ActivityResultContract;
import androidx.view.result.contract.ActivityResultContracts;
import com.dynatrace.android.agent.Global;
import com.google.maps.android.BuildConfig;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class FragmentManager implements FragmentResultOwner {
    static boolean FlutterError = true;
    static boolean IsEnabledMessageCompanion = false;
    boolean ArtificialStackFrames;
    OnBackPressedDispatcher CoroutineDebuggingKt;
    Fragment ICustomTabsCallback;
    public boolean ICustomTabsCallbackStub;
    public boolean ICustomTabsCallbackStubProxy;
    public FragmentStrictMode.Policy ICustomTabsCallback_Parcel;
    public Fragment ICustomTabsService;
    private ArrayList<Fragment> ICustomTabsService_Parcel;
    private boolean IEngagementSignalsCallbackStub;
    private boolean IPostMessageServiceDefault;
    private ActivityResultLauncher<IntentSenderRequest> ITrustedWebActivityCallback_Parcel;
    private ActivityResultLauncher<Intent> ITrustedWebActivityService;
    private ActivityResultLauncher<String[]> ITrustedWebActivityServiceDefault;
    private ArrayList<BackStackRecord> ITrustedWebActivityServiceStub;
    private ArrayList<Fragment> ITrustedWebActivityServiceStubProxy;
    private ArrayList<Boolean> ITrustedWebActivityService_Parcel;
    FragmentContainer Messages_gKt;
    public FragmentHostCallback<?> WakelockPlusApiCodec;
    public boolean WakelockPlusApiCompanion;
    FragmentManagerViewModel _CREATION;
    private final ArrayList<OpGenerator> IPostMessageServiceStubProxy = new ArrayList<>();
    public final FragmentStore ToggleMessage = new FragmentStore();
    public ArrayList<BackStackRecord> IsEnabledMessage = new ArrayList<>();
    final FragmentLayoutInflaterFactory WakelockPlusApiCompanionExternalSyntheticLambda1 = new FragmentLayoutInflaterFactory(this);
    public BackStackRecord IEngagementSignalsCallback = null;
    boolean ToggleMessageCompanion = false;
    final OnBackPressedCallback ICustomTabsCallbackDefault = new OnBackPressedCallback() { // from class: androidx.fragment.app.FragmentManager.1
        AnonymousClass1() {
        }

        @Override // androidx.view.OnBackPressedCallback
        public void handleOnBackStarted(BackEventCompat backEventCompat) {
            if (FragmentManager.FlutterError(3)) {
                boolean z = FragmentManager.FlutterError;
            }
            if (FragmentManager.FlutterError) {
                FragmentManager.this.ICustomTabsServiceStub();
                FragmentManager fragmentManager = FragmentManager.this;
                fragmentManager.IsEnabledMessageCompanion((OpGenerator) fragmentManager.new PrepareBackStackTransitionState(), false);
            }
        }

        @Override // androidx.view.OnBackPressedCallback
        public void handleOnBackProgressed(BackEventCompat backEventCompat) {
            if (FragmentManager.FlutterError(2)) {
                boolean z = FragmentManager.FlutterError;
            }
            if (FragmentManager.this.IEngagementSignalsCallback != null) {
                FragmentManager fragmentManager = FragmentManager.this;
                for (SpecialEffectsController specialEffectsController : fragmentManager.IsEnabledMessage(new ArrayList<>(Collections.singletonList(fragmentManager.IEngagementSignalsCallback)), 0, 1)) {
                    Intrinsics.checkNotNullParameter(backEventCompat, "");
                    if (FragmentManager.FlutterError(2)) {
                        backEventCompat.getIsEnabledMessageCompanion();
                    }
                    List<SpecialEffectsController.Operation> list = specialEffectsController.ColorUtils;
                    ArrayList arrayList = new ArrayList();
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        CollectionsKt.addAll(arrayList, ((SpecialEffectsController.Operation) it.next()).ColorUtilsCompanion());
                    }
                    List list2 = CollectionsKt.toList(CollectionsKt.toSet(arrayList));
                    int size = list2.size();
                    for (int i = 0; i < size; i++) {
                        ((SpecialEffectsController.Effect) list2.get(i)).FlutterError(backEventCompat, specialEffectsController.IsEnabledMessage);
                    }
                }
                Iterator<OnBackStackChangedListener> it2 = FragmentManager.this.ColorUtilsCompanion.iterator();
                while (it2.hasNext()) {
                    it2.next().ColorUtilsCompanion(backEventCompat);
                }
            }
        }

        @Override // androidx.view.OnBackPressedCallback
        public void handleOnBackPressed() {
            if (FragmentManager.FlutterError(3)) {
                boolean z = FragmentManager.FlutterError;
            }
            FragmentManager fragmentManager = FragmentManager.this;
            fragmentManager.FlutterError(true);
            if (FragmentManager.FlutterError && fragmentManager.IEngagementSignalsCallback != null) {
                if (!fragmentManager.ColorUtilsCompanion.isEmpty()) {
                    LinkedHashSet linkedHashSet = new LinkedHashSet(FragmentManager.ColorUtils(fragmentManager.IEngagementSignalsCallback));
                    for (OnBackStackChangedListener onBackStackChangedListener : fragmentManager.ColorUtilsCompanion) {
                        Iterator it = linkedHashSet.iterator();
                        while (it.hasNext()) {
                            onBackStackChangedListener.ColorUtils((Fragment) it.next(), true);
                        }
                    }
                }
                for (FragmentTransaction.Op op : fragmentManager.IEngagementSignalsCallback.WakelockPlusApiCodec) {
                    if (op.IsEnabledMessageCompanion != null) {
                        op.IsEnabledMessageCompanion.mTransitioning = false;
                    }
                }
                for (SpecialEffectsController specialEffectsController : fragmentManager.IsEnabledMessage(new ArrayList<>(Collections.singletonList(fragmentManager.IEngagementSignalsCallback)), 0, 1)) {
                    specialEffectsController.ColorUtilsCompanion(specialEffectsController.ColorUtils);
                    specialEffectsController.IsEnabledMessage(specialEffectsController.ColorUtils);
                }
                fragmentManager.IEngagementSignalsCallback = null;
                fragmentManager.IsEnabledMessageCompanion();
                if (FragmentManager.IsEnabledMessageCompanion || Log.isLoggable("FragmentManager", 3)) {
                    fragmentManager.ICustomTabsCallbackDefault.getIsEnabled();
                    return;
                }
                return;
            }
            if (!fragmentManager.ICustomTabsCallbackDefault.getIsEnabled()) {
                fragmentManager.CoroutineDebuggingKt.FlutterError();
            } else {
                fragmentManager.IsEnabledMessageCompanion(-1, 0);
            }
        }

        @Override // androidx.view.OnBackPressedCallback
        public void handleOnBackCancelled() {
            if (FragmentManager.FlutterError(3)) {
                boolean z = FragmentManager.FlutterError;
            }
            if (FragmentManager.FlutterError) {
                FragmentManager fragmentManager = FragmentManager.this;
                BackStackRecord backStackRecord = fragmentManager.IEngagementSignalsCallback;
                if (backStackRecord != null) {
                    backStackRecord.IsEnabledMessageCompanion = false;
                    fragmentManager.IEngagementSignalsCallback.IsEnabledMessage(false);
                    fragmentManager._CREATION();
                    Iterator<OnBackStackChangedListener> it = fragmentManager.ColorUtilsCompanion.iterator();
                    while (it.hasNext()) {
                        it.next().ColorUtilsCompanion();
                    }
                }
                FragmentManager.this.IEngagementSignalsCallback = null;
            }
        }
    };
    final AtomicInteger ColorUtils = new AtomicInteger();
    private final Map<String, BackStackState> ICustomTabsServiceStubProxy = Collections.synchronizedMap(new HashMap());
    final Map<String, Bundle> ICustomTabsServiceDefault = Collections.synchronizedMap(new HashMap());
    private final Map<String, LifecycleAwareResultListener> ITrustedWebActivityCallbackStubProxy = Collections.synchronizedMap(new HashMap());
    public ArrayList<OnBackStackChangedListener> ColorUtilsCompanion = new ArrayList<>();
    public final FragmentLifecycleCallbacksDispatcher WakelockPlusApiCompanioncodec2 = new FragmentLifecycleCallbacksDispatcher(this);
    public final CopyOnWriteArrayList<FragmentOnAttachListener> _BOUNDARY = new CopyOnWriteArrayList<>();
    private final Consumer<Configuration> IPostMessageServiceStub = new Consumer() { // from class: androidx.fragment.app.FragmentManager$$ExternalSyntheticLambda0
        @Override // androidx.core.util.Consumer
        public final void accept(Object obj) {
            FragmentManager fragmentManager = this.ColorUtils;
            Configuration configuration = (Configuration) obj;
            if (fragmentManager.ColorUtils()) {
                fragmentManager.IsEnabledMessage(configuration, false);
            }
        }
    };
    private final Consumer<Integer> IPostMessageService_Parcel = new Consumer() { // from class: androidx.fragment.app.FragmentManager$$ExternalSyntheticLambda1
        @Override // androidx.core.util.Consumer
        public final void accept(Object obj) {
            FragmentManager fragmentManager = this.FlutterError;
            Integer num = (Integer) obj;
            if (fragmentManager.ColorUtils() && num.intValue() == 80) {
                fragmentManager.ColorUtilsCompanion(false);
            }
        }
    };
    private final Consumer<MultiWindowModeChangedInfo> ITrustedWebActivityCallback = new Consumer() { // from class: androidx.fragment.app.FragmentManager$$ExternalSyntheticLambda2
        @Override // androidx.core.util.Consumer
        public final void accept(Object obj) {
            FragmentManager fragmentManager = this.FlutterError;
            MultiWindowModeChangedInfo multiWindowModeChangedInfo = (MultiWindowModeChangedInfo) obj;
            if (fragmentManager.ColorUtils()) {
                fragmentManager.ColorUtilsCompanion(multiWindowModeChangedInfo.getColorUtils(), false);
            }
        }
    };
    private final Consumer<PictureInPictureModeChangedInfo> ITrustedWebActivityCallbackDefault = new Consumer() { // from class: androidx.fragment.app.FragmentManager$$ExternalSyntheticLambda3
        @Override // androidx.core.util.Consumer
        public final void accept(Object obj) {
            FragmentManager fragmentManager = this.FlutterError;
            PictureInPictureModeChangedInfo pictureInPictureModeChangedInfo = (PictureInPictureModeChangedInfo) obj;
            if (fragmentManager.ColorUtils()) {
                fragmentManager.IsEnabledMessageCompanion(pictureInPictureModeChangedInfo.getColorUtils(), false);
            }
        }
    };
    private final MenuProvider IEngagementSignalsCallbackStubProxy = new MenuProvider() { // from class: androidx.fragment.app.FragmentManager.2
        AnonymousClass2() {
        }

        @Override // androidx.core.view.MenuProvider
        public final void IsEnabledMessageCompanion(Menu menu) {
            FragmentManager.this.IsEnabledMessage(menu);
        }

        @Override // androidx.core.view.MenuProvider
        public final void ColorUtilsCompanion(Menu menu, MenuInflater menuInflater) {
            FragmentManager.this.ColorUtilsCompanion(menu, menuInflater);
        }

        @Override // androidx.core.view.MenuProvider
        public final boolean IsEnabledMessageCompanion(MenuItem menuItem) {
            return FragmentManager.this.ColorUtilsCompanion(menuItem);
        }

        @Override // androidx.core.view.MenuProvider
        public final void IsEnabledMessage(Menu menu) {
            FragmentManager.this.ColorUtils(menu);
        }
    };
    int WakelockPlusApi = -1;
    private FragmentFactory IPostMessageService = null;
    private FragmentFactory IEngagementSignalsCallback_Parcel = new FragmentFactory() { // from class: androidx.fragment.app.FragmentManager.3
        AnonymousClass3() {
        }

        @Override // androidx.fragment.app.FragmentFactory
        public final Fragment FlutterError(ClassLoader classLoader, String str) {
            FragmentHostCallback<?> fragmentHostCallback = FragmentManager.this.WakelockPlusApiCodec;
            return FragmentHostCallback.ColorUtils(FragmentManager.this.WakelockPlusApiCodec.getIsEnabledMessage(), str);
        }
    };
    private SpecialEffectsControllerFactory ITrustedWebActivityCallbackStub = null;
    private SpecialEffectsControllerFactory IEngagementSignalsCallbackDefault = new SpecialEffectsControllerFactory() { // from class: androidx.fragment.app.FragmentManager.4
        AnonymousClass4() {
        }

        @Override // androidx.fragment.app.SpecialEffectsControllerFactory
        public final SpecialEffectsController FlutterError(ViewGroup viewGroup) {
            return new DefaultSpecialEffectsController(viewGroup);
        }
    };
    ArrayDeque<LaunchedFragmentInfo> WakelockPlusApiCompanionExternalSyntheticLambda0 = new ArrayDeque<>();
    private Runnable ICustomTabsServiceStub = new Runnable() { // from class: androidx.fragment.app.FragmentManager.5
        AnonymousClass5() {
        }

        @Override // java.lang.Runnable
        public void run() {
            FragmentManager.this.FlutterError(true);
        }
    };

    /* JADX INFO: loaded from: classes2.dex */
    public interface BackStackEntry {
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static abstract class FragmentLifecycleCallbacks {
        public void ColorUtilsCompanion(FragmentManager fragmentManager, Fragment fragment, View view) {
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public interface OnBackStackChangedListener {

        /* JADX INFO: renamed from: androidx.fragment.app.FragmentManager$OnBackStackChangedListener$-CC */
        public final /* synthetic */ class CC {
            public static void ColorUtilsCompanion() {
            }

            public static void FlutterError() {
            }

            public static void IsEnabledMessage() {
            }

            public static void IsEnabledMessageCompanion() {
            }
        }

        void ColorUtils();

        void ColorUtils(Fragment fragment, boolean z);

        void ColorUtilsCompanion();

        void ColorUtilsCompanion(BackEventCompat backEventCompat);

        void IsEnabledMessage(Fragment fragment, boolean z);
    }

    /* JADX INFO: loaded from: classes2.dex */
    public interface OpGenerator {
        boolean IsEnabledMessage(ArrayList<BackStackRecord> arrayList, ArrayList<Boolean> arrayList2);
    }

    public static boolean FlutterError(int i) {
        return IsEnabledMessageCompanion || Log.isLoggable("FragmentManager", i);
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class LifecycleAwareResultListener implements FragmentResultListener {
        private final FragmentResultListener FlutterError;

        @Override // androidx.fragment.app.FragmentResultListener
        public final void IsEnabledMessage(String str, Bundle bundle) {
            this.FlutterError.IsEnabledMessage(str, bundle);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentManager$1 */
    class AnonymousClass1 extends OnBackPressedCallback {
        AnonymousClass1() {
        }

        @Override // androidx.view.OnBackPressedCallback
        public void handleOnBackStarted(BackEventCompat backEventCompat) {
            if (FragmentManager.FlutterError(3)) {
                boolean z = FragmentManager.FlutterError;
            }
            if (FragmentManager.FlutterError) {
                FragmentManager.this.ICustomTabsServiceStub();
                FragmentManager fragmentManager = FragmentManager.this;
                fragmentManager.IsEnabledMessageCompanion((OpGenerator) fragmentManager.new PrepareBackStackTransitionState(), false);
            }
        }

        @Override // androidx.view.OnBackPressedCallback
        public void handleOnBackProgressed(BackEventCompat backEventCompat) {
            if (FragmentManager.FlutterError(2)) {
                boolean z = FragmentManager.FlutterError;
            }
            if (FragmentManager.this.IEngagementSignalsCallback != null) {
                FragmentManager fragmentManager = FragmentManager.this;
                for (SpecialEffectsController specialEffectsController : fragmentManager.IsEnabledMessage(new ArrayList<>(Collections.singletonList(fragmentManager.IEngagementSignalsCallback)), 0, 1)) {
                    Intrinsics.checkNotNullParameter(backEventCompat, "");
                    if (FragmentManager.FlutterError(2)) {
                        backEventCompat.getIsEnabledMessageCompanion();
                    }
                    List<SpecialEffectsController.Operation> list = specialEffectsController.ColorUtils;
                    ArrayList arrayList = new ArrayList();
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        CollectionsKt.addAll(arrayList, ((SpecialEffectsController.Operation) it.next()).ColorUtilsCompanion());
                    }
                    List list2 = CollectionsKt.toList(CollectionsKt.toSet(arrayList));
                    int size = list2.size();
                    for (int i = 0; i < size; i++) {
                        ((SpecialEffectsController.Effect) list2.get(i)).FlutterError(backEventCompat, specialEffectsController.IsEnabledMessage);
                    }
                }
                Iterator<OnBackStackChangedListener> it2 = FragmentManager.this.ColorUtilsCompanion.iterator();
                while (it2.hasNext()) {
                    it2.next().ColorUtilsCompanion(backEventCompat);
                }
            }
        }

        @Override // androidx.view.OnBackPressedCallback
        public void handleOnBackPressed() {
            if (FragmentManager.FlutterError(3)) {
                boolean z = FragmentManager.FlutterError;
            }
            FragmentManager fragmentManager = FragmentManager.this;
            fragmentManager.FlutterError(true);
            if (FragmentManager.FlutterError && fragmentManager.IEngagementSignalsCallback != null) {
                if (!fragmentManager.ColorUtilsCompanion.isEmpty()) {
                    LinkedHashSet linkedHashSet = new LinkedHashSet(FragmentManager.ColorUtils(fragmentManager.IEngagementSignalsCallback));
                    for (OnBackStackChangedListener onBackStackChangedListener : fragmentManager.ColorUtilsCompanion) {
                        Iterator it = linkedHashSet.iterator();
                        while (it.hasNext()) {
                            onBackStackChangedListener.ColorUtils((Fragment) it.next(), true);
                        }
                    }
                }
                for (FragmentTransaction.Op op : fragmentManager.IEngagementSignalsCallback.WakelockPlusApiCodec) {
                    if (op.IsEnabledMessageCompanion != null) {
                        op.IsEnabledMessageCompanion.mTransitioning = false;
                    }
                }
                for (SpecialEffectsController specialEffectsController : fragmentManager.IsEnabledMessage(new ArrayList<>(Collections.singletonList(fragmentManager.IEngagementSignalsCallback)), 0, 1)) {
                    specialEffectsController.ColorUtilsCompanion(specialEffectsController.ColorUtils);
                    specialEffectsController.IsEnabledMessage(specialEffectsController.ColorUtils);
                }
                fragmentManager.IEngagementSignalsCallback = null;
                fragmentManager.IsEnabledMessageCompanion();
                if (FragmentManager.IsEnabledMessageCompanion || Log.isLoggable("FragmentManager", 3)) {
                    fragmentManager.ICustomTabsCallbackDefault.getIsEnabled();
                    return;
                }
                return;
            }
            if (!fragmentManager.ICustomTabsCallbackDefault.getIsEnabled()) {
                fragmentManager.CoroutineDebuggingKt.FlutterError();
            } else {
                fragmentManager.IsEnabledMessageCompanion(-1, 0);
            }
        }

        @Override // androidx.view.OnBackPressedCallback
        public void handleOnBackCancelled() {
            if (FragmentManager.FlutterError(3)) {
                boolean z = FragmentManager.FlutterError;
            }
            if (FragmentManager.FlutterError) {
                FragmentManager fragmentManager = FragmentManager.this;
                BackStackRecord backStackRecord = fragmentManager.IEngagementSignalsCallback;
                if (backStackRecord != null) {
                    backStackRecord.IsEnabledMessageCompanion = false;
                    fragmentManager.IEngagementSignalsCallback.IsEnabledMessage(false);
                    fragmentManager._CREATION();
                    Iterator<OnBackStackChangedListener> it = fragmentManager.ColorUtilsCompanion.iterator();
                    while (it.hasNext()) {
                        it.next().ColorUtilsCompanion();
                    }
                }
                FragmentManager.this.IEngagementSignalsCallback = null;
            }
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentManager$2 */
    class AnonymousClass2 implements MenuProvider {
        AnonymousClass2() {
        }

        @Override // androidx.core.view.MenuProvider
        public final void IsEnabledMessageCompanion(Menu menu) {
            FragmentManager.this.IsEnabledMessage(menu);
        }

        @Override // androidx.core.view.MenuProvider
        public final void ColorUtilsCompanion(Menu menu, MenuInflater menuInflater) {
            FragmentManager.this.ColorUtilsCompanion(menu, menuInflater);
        }

        @Override // androidx.core.view.MenuProvider
        public final boolean IsEnabledMessageCompanion(MenuItem menuItem) {
            return FragmentManager.this.ColorUtilsCompanion(menuItem);
        }

        @Override // androidx.core.view.MenuProvider
        public final void IsEnabledMessage(Menu menu) {
            FragmentManager.this.ColorUtils(menu);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentManager$3 */
    class AnonymousClass3 extends FragmentFactory {
        AnonymousClass3() {
        }

        @Override // androidx.fragment.app.FragmentFactory
        public final Fragment FlutterError(ClassLoader classLoader, String str) {
            FragmentHostCallback<?> fragmentHostCallback = FragmentManager.this.WakelockPlusApiCodec;
            return FragmentHostCallback.ColorUtils(FragmentManager.this.WakelockPlusApiCodec.getIsEnabledMessage(), str);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentManager$4 */
    class AnonymousClass4 implements SpecialEffectsControllerFactory {
        AnonymousClass4() {
        }

        @Override // androidx.fragment.app.SpecialEffectsControllerFactory
        public final SpecialEffectsController FlutterError(ViewGroup viewGroup) {
            return new DefaultSpecialEffectsController(viewGroup);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentManager$5 */
    class AnonymousClass5 implements Runnable {
        AnonymousClass5() {
        }

        @Override // java.lang.Runnable
        public void run() {
            FragmentManager.this.FlutterError(true);
        }
    }

    private void FlutterError(RuntimeException runtimeException) {
        runtimeException.getMessage();
        PrintWriter printWriter = new PrintWriter(new LogWriter("FragmentManager"));
        FragmentHostCallback<?> fragmentHostCallback = this.WakelockPlusApiCodec;
        try {
            if (fragmentHostCallback != null) {
                fragmentHostCallback.IsEnabledMessage("  ", printWriter, new String[0]);
            } else {
                ColorUtils("  ", (FileDescriptor) null, printWriter, new String[0]);
            }
            throw runtimeException;
        } catch (Exception unused) {
            throw runtimeException;
        }
    }

    public final FragmentTransaction FlutterError() {
        return new BackStackRecord(this);
    }

    public final boolean _CREATION() {
        boolean zFlutterError = FlutterError(true);
        IsEnabledMessage();
        return zFlutterError;
    }

    void IsEnabledMessageCompanion() {
        synchronized (this.IPostMessageServiceStubProxy) {
            if (!this.IPostMessageServiceStubProxy.isEmpty()) {
                this.ICustomTabsCallbackDefault.setEnabled(true);
            } else {
                this.ICustomTabsCallbackDefault.setEnabled(this.IsEnabledMessage.size() + (this.IEngagementSignalsCallback != null ? 1 : 0) > 0 && ToggleMessage(this.ICustomTabsCallback));
            }
        }
    }

    final boolean ToggleMessage(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        FragmentManager fragmentManager = fragment.mFragmentManager;
        return fragment.equals(fragmentManager.ICustomTabsService) && ToggleMessage(fragmentManager.ICustomTabsCallback);
    }

    final boolean ToggleMessageCompanion(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        return fragment.isMenuVisible();
    }

    final boolean WakelockPlusApiCompanion(Fragment fragment) {
        if (fragment == null) {
            return false;
        }
        return fragment.isHidden();
    }

    final boolean IsEnabledMessageCompanion(int i, int i2) {
        FlutterError(false);
        ColorUtils(true);
        Fragment fragment = this.ICustomTabsService;
        if (fragment != null && i < 0 && fragment.getChildFragmentManager().IsEnabledMessageCompanion(-1, 0)) {
            return true;
        }
        boolean zColorUtilsCompanion = ColorUtilsCompanion(this.ITrustedWebActivityServiceStub, this.ITrustedWebActivityService_Parcel, null, i, i2);
        if (zColorUtilsCompanion) {
            this.IPostMessageServiceDefault = true;
            try {
                IsEnabledMessage(this.ITrustedWebActivityServiceStub, this.ITrustedWebActivityService_Parcel);
            } finally {
                this.IPostMessageServiceDefault = false;
                this.ITrustedWebActivityService_Parcel.clear();
                this.ITrustedWebActivityServiceStub.clear();
            }
        }
        IsEnabledMessageCompanion();
        if (this.IEngagementSignalsCallbackStub) {
            this.IEngagementSignalsCallbackStub = false;
            IEngagementSignalsCallbackStub();
        }
        this.ToggleMessage.IsEnabledMessage.values().removeAll(Collections.singleton(null));
        return zColorUtilsCompanion;
    }

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentManager$6 */
    class AnonymousClass6 implements LifecycleEventObserver {
        final /* synthetic */ Lifecycle ColorUtils;
        final /* synthetic */ FragmentResultListener ColorUtilsCompanion;
        final /* synthetic */ String FlutterError;
        final /* synthetic */ FragmentManager IsEnabledMessageCompanion;

        @Override // androidx.view.LifecycleEventObserver
        public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            Bundle bundle;
            if (event == Lifecycle.Event.ON_START && (bundle = (Bundle) this.IsEnabledMessageCompanion.ICustomTabsServiceDefault.get(this.FlutterError)) != null) {
                this.ColorUtilsCompanion.IsEnabledMessage(this.FlutterError, bundle);
                this.IsEnabledMessageCompanion.ICustomTabsServiceDefault.remove(this.FlutterError);
                FragmentManager.FlutterError(2);
            }
            if (event == Lifecycle.Event.ON_DESTROY) {
                this.ColorUtils.removeObserver(this);
                this.IsEnabledMessageCompanion.ITrustedWebActivityCallbackStubProxy.remove(this.FlutterError);
            }
        }
    }

    public final void ColorUtils(Bundle bundle, String str, Fragment fragment) {
        if (fragment.mFragmentManager != this) {
            StringBuilder sb = new StringBuilder("Fragment ");
            sb.append(fragment);
            sb.append(" is not currently in the FragmentManager");
            FlutterError(new IllegalStateException(sb.toString()));
        }
        bundle.putString(str, fragment.mWho);
    }

    public final Fragment FlutterError(Bundle bundle, String str) {
        String string = bundle.getString(str);
        if (string == null) {
            return null;
        }
        FragmentStateManager fragmentStateManager = this.ToggleMessage.IsEnabledMessage.get(string);
        Fragment fragment = fragmentStateManager != null ? fragmentStateManager.ColorUtils : null;
        if (fragment == null) {
            StringBuilder sb = new StringBuilder("Fragment no longer exists for key ");
            sb.append(str);
            sb.append(": unique id ");
            sb.append(string);
            FlutterError(new IllegalStateException(sb.toString()));
        }
        return fragment;
    }

    static Fragment IsEnabledMessageCompanion(View view) {
        Object tag = view.getTag(R.id.IsEnabledMessageCompanion);
        if (tag instanceof Fragment) {
            return (Fragment) tag;
        }
        return null;
    }

    public final List<Fragment> CoroutineDebuggingKt() {
        return this.ToggleMessage.ColorUtilsCompanion();
    }

    final ViewModelStore Messages_gKt(Fragment fragment) {
        FragmentManagerViewModel fragmentManagerViewModel = this._CREATION;
        ViewModelStore viewModelStore = fragmentManagerViewModel.ToggleMessage.get(fragment.mWho);
        if (viewModelStore != null) {
            return viewModelStore;
        }
        ViewModelStore viewModelStore2 = new ViewModelStore();
        fragmentManagerViewModel.ToggleMessage.put(fragment.mWho, viewModelStore2);
        return viewModelStore2;
    }

    private FragmentManagerViewModel WakelockPlusApiCompanionExternalSyntheticLambda0(Fragment fragment) {
        FragmentManagerViewModel fragmentManagerViewModel = this._CREATION;
        FragmentManagerViewModel fragmentManagerViewModel2 = fragmentManagerViewModel.ColorUtilsCompanion.get(fragment.mWho);
        if (fragmentManagerViewModel2 != null) {
            return fragmentManagerViewModel2;
        }
        FragmentManagerViewModel fragmentManagerViewModel3 = new FragmentManagerViewModel(fragmentManagerViewModel.FlutterError);
        fragmentManagerViewModel.ColorUtilsCompanion.put(fragment.mWho, fragmentManagerViewModel3);
        return fragmentManagerViewModel3;
    }

    final void IsEnabledMessageCompanion(Fragment fragment) {
        this._CREATION.FlutterError(fragment);
    }

    final void WakelockPlusApi(Fragment fragment) {
        this._CREATION.IsEnabledMessageCompanion(fragment);
    }

    public final Fragment.SavedState WakelockPlusApiCompanioncodec2(Fragment fragment) {
        FragmentStore fragmentStore = this.ToggleMessage;
        FragmentStateManager fragmentStateManager = fragmentStore.IsEnabledMessage.get(fragment.mWho);
        if (fragmentStateManager == null || !fragmentStateManager.ColorUtils.equals(fragment)) {
            StringBuilder sb = new StringBuilder("Fragment ");
            sb.append(fragment);
            sb.append(" is not currently in the FragmentManager");
            FlutterError(new IllegalStateException(sb.toString()));
        }
        if (fragmentStateManager.ColorUtils.mState >= 0) {
            return new Fragment.SavedState(fragmentStateManager.FlutterError());
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void ICustomTabsService_Parcel() {
        /*
            r5 = this;
            androidx.fragment.app.FragmentHostCallback<?> r0 = r5.WakelockPlusApiCodec
            boolean r1 = r0 instanceof androidx.view.ViewModelStoreOwner
            if (r1 == 0) goto Ld
            androidx.fragment.app.FragmentStore r0 = r5.ToggleMessage
            androidx.fragment.app.FragmentManagerViewModel r0 = r0.IsEnabledMessageCompanion
            boolean r0 = r0.ColorUtils
            goto L23
        Ld:
            android.content.Context r0 = r0.getIsEnabledMessage()
            boolean r0 = r0 instanceof android.app.Activity
            if (r0 == 0) goto L25
            androidx.fragment.app.FragmentHostCallback<?> r0 = r5.WakelockPlusApiCodec
            android.content.Context r0 = r0.getIsEnabledMessage()
            android.app.Activity r0 = (android.app.Activity) r0
            boolean r0 = r0.isChangingConfigurations()
            r0 = r0 ^ 1
        L23:
            if (r0 == 0) goto L56
        L25:
            java.util.Map<java.lang.String, androidx.fragment.app.BackStackState> r0 = r5.ICustomTabsServiceStubProxy
            java.util.Collection r0 = r0.values()
            java.util.Iterator r0 = r0.iterator()
        L2f:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L56
            java.lang.Object r1 = r0.next()
            androidx.fragment.app.BackStackState r1 = (androidx.fragment.app.BackStackState) r1
            java.util.List<java.lang.String> r1 = r1.mFragments
            java.util.Iterator r1 = r1.iterator()
        L41:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L2f
            java.lang.Object r2 = r1.next()
            java.lang.String r2 = (java.lang.String) r2
            androidx.fragment.app.FragmentStore r3 = r5.ToggleMessage
            androidx.fragment.app.FragmentManagerViewModel r3 = r3.IsEnabledMessageCompanion
            r4 = 0
            r3.ColorUtils(r2, r4)
            goto L41
        L56:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.FragmentManager.ICustomTabsService_Parcel():void");
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        Fragment fragment = this.ICustomTabsCallback;
        if (fragment != null) {
            sb.append(fragment.getClass().getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(this.ICustomTabsCallback)));
            sb.append("}");
        } else {
            FragmentHostCallback<?> fragmentHostCallback = this.WakelockPlusApiCodec;
            if (fragmentHostCallback != null) {
                sb.append(fragmentHostCallback.getClass().getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(this.WakelockPlusApiCodec)));
                sb.append("}");
            } else {
                sb.append(BuildConfig.TRAVIS);
            }
        }
        sb.append("}}");
        return sb.toString();
    }

    public final void ColorUtils(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("    ");
        String string = sb.toString();
        FragmentStore fragmentStore = this.ToggleMessage;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append("    ");
        String string2 = sb2.toString();
        if (!fragmentStore.IsEnabledMessage.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (FragmentStateManager fragmentStateManager : fragmentStore.IsEnabledMessage.values()) {
                printWriter.print(str);
                if (fragmentStateManager != null) {
                    Fragment fragment = fragmentStateManager.ColorUtils;
                    printWriter.println(fragment);
                    fragment.dump(string2, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println(BuildConfig.TRAVIS);
                }
            }
        }
        int size2 = fragmentStore.ColorUtils.size();
        if (size2 > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i = 0; i < size2; i++) {
                Fragment fragment2 = fragmentStore.ColorUtils.get(i);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i);
                printWriter.print(": ");
                printWriter.println(fragment2.toString());
            }
        }
        ArrayList<Fragment> arrayList = this.ICustomTabsService_Parcel;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i2 = 0; i2 < size; i2++) {
                Fragment fragment3 = this.ICustomTabsService_Parcel.get(i2);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i2);
                printWriter.print(": ");
                printWriter.println(fragment3.toString());
            }
        }
        int size3 = this.IsEnabledMessage.size();
        if (size3 > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i3 = 0; i3 < size3; i3++) {
                BackStackRecord backStackRecord = this.IsEnabledMessage.get(i3);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i3);
                printWriter.print(": ");
                printWriter.println(backStackRecord.toString());
                backStackRecord.ColorUtilsCompanion(string, printWriter, true);
            }
        }
        printWriter.print(str);
        StringBuilder sb3 = new StringBuilder("Back Stack Index: ");
        sb3.append(this.ColorUtils.get());
        printWriter.println(sb3.toString());
        synchronized (this.IPostMessageServiceStubProxy) {
            int size4 = this.IPostMessageServiceStubProxy.size();
            if (size4 > 0) {
                printWriter.print(str);
                printWriter.println("Pending Actions:");
                for (int i4 = 0; i4 < size4; i4++) {
                    Object obj = (OpGenerator) this.IPostMessageServiceStubProxy.get(i4);
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(i4);
                    printWriter.print(": ");
                    printWriter.println(obj);
                }
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.WakelockPlusApiCodec);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.Messages_gKt);
        if (this.ICustomTabsCallback != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.ICustomTabsCallback);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.WakelockPlusApi);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.ICustomTabsCallbackStub);
        printWriter.print(" mStopped=");
        printWriter.print(this.ICustomTabsCallbackStubProxy);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.WakelockPlusApiCompanion);
        if (this.ArtificialStackFrames) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.ArtificialStackFrames);
        }
    }

    private void FlutterError(int i, boolean z) {
        FragmentHostCallback<?> fragmentHostCallback;
        if (this.WakelockPlusApiCodec == null && i != -1) {
            throw new IllegalStateException("No activity");
        }
        if (z || i != this.WakelockPlusApi) {
            this.WakelockPlusApi = i;
            this.ToggleMessage.IsEnabledMessageCompanion();
            IEngagementSignalsCallbackStub();
            if (this.ArtificialStackFrames && (fragmentHostCallback = this.WakelockPlusApiCodec) != null && this.WakelockPlusApi == 7) {
                fragmentHostCallback.IsEnabledMessageCompanion();
                this.ArtificialStackFrames = false;
            }
        }
    }

    private void IEngagementSignalsCallbackStub() {
        Iterator<FragmentStateManager> it = this.ToggleMessage.ColorUtils().iterator();
        while (it.hasNext()) {
            IsEnabledMessageCompanion(it.next());
        }
    }

    final FragmentStateManager ColorUtilsCompanion(Fragment fragment) {
        FragmentStore fragmentStore = this.ToggleMessage;
        FragmentStateManager fragmentStateManager = fragmentStore.IsEnabledMessage.get(fragment.mWho);
        if (fragmentStateManager != null) {
            return fragmentStateManager;
        }
        FragmentStateManager fragmentStateManager2 = new FragmentStateManager(this.WakelockPlusApiCompanioncodec2, this.ToggleMessage, fragment);
        fragmentStateManager2.ColorUtils(this.WakelockPlusApiCodec.getIsEnabledMessage().getClassLoader());
        fragmentStateManager2.ColorUtilsCompanion = this.WakelockPlusApi;
        return fragmentStateManager2;
    }

    final FragmentStateManager ColorUtils(Fragment fragment) {
        if (fragment.mPreviousWho != null) {
            FragmentStrictMode.IsEnabledMessageCompanion(fragment, fragment.mPreviousWho);
        }
        FragmentStateManager fragmentStateManagerColorUtilsCompanion = ColorUtilsCompanion(fragment);
        fragment.mFragmentManager = this;
        this.ToggleMessage.IsEnabledMessage(fragmentStateManagerColorUtilsCompanion);
        if (!fragment.mDetached) {
            this.ToggleMessage.IsEnabledMessage(fragment);
            fragment.mRemoving = false;
            if (fragment.mView == null) {
                fragment.mHiddenChanged = false;
            }
            if (IsEnabledMessage(fragment)) {
                this.ArtificialStackFrames = true;
            }
        }
        return fragmentStateManagerColorUtilsCompanion;
    }

    private void _BOUNDARY(Fragment fragment) {
        if (IsEnabledMessageCompanion || Log.isLoggable("FragmentManager", 2)) {
            int i = fragment.mBackStackNesting;
        }
        boolean zIsInBackStack = fragment.isInBackStack();
        if (!fragment.mDetached || (!zIsInBackStack)) {
            FragmentStore fragmentStore = this.ToggleMessage;
            synchronized (fragmentStore.ColorUtils) {
                fragmentStore.ColorUtils.remove(fragment);
            }
            fragment.mAdded = false;
            if (IsEnabledMessage(fragment)) {
                this.ArtificialStackFrames = true;
            }
            fragment.mRemoving = true;
            WakelockPlusApiCompanionExternalSyntheticLambda1(fragment);
        }
    }

    private void _CREATION(Fragment fragment) {
        if (fragment.mDetached) {
            return;
        }
        fragment.mDetached = true;
        if (fragment.mAdded) {
            FragmentStore fragmentStore = this.ToggleMessage;
            synchronized (fragmentStore.ColorUtils) {
                fragmentStore.ColorUtils.remove(fragment);
            }
            fragment.mAdded = false;
            if (IsEnabledMessage(fragment)) {
                this.ArtificialStackFrames = true;
            }
            WakelockPlusApiCompanionExternalSyntheticLambda1(fragment);
        }
    }

    private void ICustomTabsCallback(Fragment fragment) {
        if (fragment.mDetached) {
            fragment.mDetached = false;
            if (fragment.mAdded) {
                return;
            }
            this.ToggleMessage.IsEnabledMessage(fragment);
            if (IsEnabledMessage(fragment)) {
                this.ArtificialStackFrames = true;
            }
        }
    }

    public Fragment findFragmentById(int i) {
        FragmentStore fragmentStore = this.ToggleMessage;
        for (int size = fragmentStore.ColorUtils.size() - 1; size >= 0; size--) {
            Fragment fragment = fragmentStore.ColorUtils.get(size);
            if (fragment != null && fragment.mFragmentId == i) {
                return fragment;
            }
        }
        for (FragmentStateManager fragmentStateManager : fragmentStore.IsEnabledMessage.values()) {
            if (fragmentStateManager != null) {
                Fragment fragment2 = fragmentStateManager.ColorUtils;
                if (fragment2.mFragmentId == i) {
                    return fragment2;
                }
            }
        }
        return null;
    }

    public Fragment findFragmentByTag(String str) {
        FragmentStore fragmentStore = this.ToggleMessage;
        if (str != null) {
            for (int size = fragmentStore.ColorUtils.size() - 1; size >= 0; size--) {
                Fragment fragment = fragmentStore.ColorUtils.get(size);
                if (fragment != null && str.equals(fragment.mTag)) {
                    return fragment;
                }
            }
        }
        if (str == null) {
            return null;
        }
        for (FragmentStateManager fragmentStateManager : fragmentStore.IsEnabledMessage.values()) {
            if (fragmentStateManager != null) {
                Fragment fragment2 = fragmentStateManager.ColorUtils;
                if (str.equals(fragment2.mTag)) {
                    return fragment2;
                }
            }
        }
        return null;
    }

    final Fragment IsEnabledMessage(String str) {
        return this.ToggleMessage.FlutterError(str);
    }

    final Fragment FlutterError(String str) {
        FragmentStateManager fragmentStateManager = this.ToggleMessage.IsEnabledMessage.get(str);
        if (fragmentStateManager != null) {
            return fragmentStateManager.ColorUtils;
        }
        return null;
    }

    public final void IsEnabledMessageCompanion(OpGenerator opGenerator, boolean z) {
        if (!z) {
            if (this.WakelockPlusApiCodec == null) {
                if (this.WakelockPlusApiCompanion) {
                    throw new IllegalStateException("FragmentManager has been destroyed");
                }
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            }
            IEngagementSignalsCallbackDefault();
        }
        synchronized (this.IPostMessageServiceStubProxy) {
            if (this.WakelockPlusApiCodec == null) {
                if (!z) {
                    throw new IllegalStateException("Activity has been destroyed");
                }
            } else {
                this.IPostMessageServiceStubProxy.add(opGenerator);
                IEngagementSignalsCallback_Parcel();
            }
        }
    }

    private void IEngagementSignalsCallback_Parcel() {
        synchronized (this.IPostMessageServiceStubProxy) {
            if (this.IPostMessageServiceStubProxy.size() == 1) {
                this.WakelockPlusApiCodec.getColorUtilsCompanion().removeCallbacks(this.ICustomTabsServiceStub);
                this.WakelockPlusApiCodec.getColorUtilsCompanion().post(this.ICustomTabsServiceStub);
                IsEnabledMessageCompanion();
            }
        }
    }

    private void ColorUtils(boolean z) {
        if (this.IPostMessageServiceDefault) {
            throw new IllegalStateException("FragmentManager is already executing transactions");
        }
        if (this.WakelockPlusApiCodec == null) {
            if (this.WakelockPlusApiCompanion) {
                throw new IllegalStateException("FragmentManager has been destroyed");
            }
            throw new IllegalStateException("FragmentManager has not been attached to a host.");
        }
        if (Looper.myLooper() != this.WakelockPlusApiCodec.getColorUtilsCompanion().getLooper()) {
            throw new IllegalStateException("Must be called from main thread of fragment host");
        }
        if (!z) {
            IEngagementSignalsCallbackDefault();
        }
        if (this.ITrustedWebActivityServiceStub == null) {
            this.ITrustedWebActivityServiceStub = new ArrayList<>();
            this.ITrustedWebActivityService_Parcel = new ArrayList<>();
        }
    }

    final void IsEnabledMessage(OpGenerator opGenerator, boolean z) {
        if (z && (this.WakelockPlusApiCodec == null || this.WakelockPlusApiCompanion)) {
            return;
        }
        ColorUtils(z);
        if (opGenerator.IsEnabledMessage(this.ITrustedWebActivityServiceStub, this.ITrustedWebActivityService_Parcel)) {
            this.IPostMessageServiceDefault = true;
            try {
                IsEnabledMessage(this.ITrustedWebActivityServiceStub, this.ITrustedWebActivityService_Parcel);
            } finally {
                this.IPostMessageServiceDefault = false;
                this.ITrustedWebActivityService_Parcel.clear();
                this.ITrustedWebActivityServiceStub.clear();
            }
        }
        IsEnabledMessageCompanion();
        if (this.IEngagementSignalsCallbackStub) {
            this.IEngagementSignalsCallbackStub = false;
            IEngagementSignalsCallbackStub();
        }
        this.ToggleMessage.IsEnabledMessage.values().removeAll(Collections.singleton(null));
    }

    public final boolean FlutterError(boolean z) {
        ColorUtils(z);
        boolean z2 = false;
        while (ColorUtils(this.ITrustedWebActivityServiceStub, this.ITrustedWebActivityService_Parcel)) {
            z2 = true;
            this.IPostMessageServiceDefault = true;
            try {
                IsEnabledMessage(this.ITrustedWebActivityServiceStub, this.ITrustedWebActivityService_Parcel);
            } finally {
                this.IPostMessageServiceDefault = false;
                this.ITrustedWebActivityService_Parcel.clear();
                this.ITrustedWebActivityServiceStub.clear();
            }
        }
        IsEnabledMessageCompanion();
        if (this.IEngagementSignalsCallbackStub) {
            this.IEngagementSignalsCallbackStub = false;
            IEngagementSignalsCallbackStub();
        }
        this.ToggleMessage.IsEnabledMessage.values().removeAll(Collections.singleton(null));
        return z2;
    }

    private void IsEnabledMessage(ArrayList<BackStackRecord> arrayList, ArrayList<Boolean> arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            throw new IllegalStateException("Internal error with the back stack records");
        }
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i < size) {
            if (!arrayList.get(i)._CREATION) {
                if (i2 != i) {
                    IsEnabledMessage(arrayList, arrayList2, i2, i);
                }
                i2 = i + 1;
                if (arrayList2.get(i).booleanValue()) {
                    while (i2 < size && arrayList2.get(i2).booleanValue() && !arrayList.get(i2)._CREATION) {
                        i2++;
                    }
                }
                IsEnabledMessage(arrayList, arrayList2, i, i2);
                i = i2 - 1;
            }
            i++;
        }
        if (i2 != size) {
            IsEnabledMessage(arrayList, arrayList2, i2, size);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:697:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:741:0x0214 A[PHI: r12
      0x0214: PHI (r12v22 int) = (r12v20 int), (r12v23 int) binds: [B:733:0x0202, B:738:0x020e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void IsEnabledMessage(java.util.ArrayList<androidx.fragment.app.BackStackRecord> r20, java.util.ArrayList<java.lang.Boolean> r21, int r22, int r23) {
        /*
            Method dump skipped, instruction units count: 1456
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.FragmentManager.IsEnabledMessage(java.util.ArrayList, java.util.ArrayList, int, int):void");
    }

    final Set<SpecialEffectsController> IsEnabledMessage(ArrayList<BackStackRecord> arrayList, int i, int i2) {
        ViewGroup viewGroup;
        HashSet hashSet = new HashSet();
        while (i < i2) {
            Iterator<FragmentTransaction.Op> it = arrayList.get(i).WakelockPlusApiCodec.iterator();
            while (it.hasNext()) {
                Fragment fragment = it.next().IsEnabledMessageCompanion;
                if (fragment != null && (viewGroup = fragment.mContainer) != null) {
                    hashSet.add(SpecialEffectsController.IsEnabledMessage(viewGroup, this));
                }
            }
            i++;
        }
        return hashSet;
    }

    private void WakelockPlusApiCompanionExternalSyntheticLambda1(Fragment fragment) {
        ViewGroup viewGroupWakelockPlusApiCodec = WakelockPlusApiCodec(fragment);
        if (viewGroupWakelockPlusApiCodec == null || fragment.getEnterAnim() + fragment.getExitAnim() + fragment.getPopEnterAnim() + fragment.getPopExitAnim() <= 0) {
            return;
        }
        if (viewGroupWakelockPlusApiCodec.getTag(R.id.FlutterError) == null) {
            viewGroupWakelockPlusApiCodec.setTag(R.id.FlutterError, fragment);
        }
        ((Fragment) viewGroupWakelockPlusApiCodec.getTag(R.id.FlutterError)).setPopDirection(fragment.getPopDirection());
    }

    private ViewGroup WakelockPlusApiCodec(Fragment fragment) {
        if (fragment.mContainer != null) {
            return fragment.mContainer;
        }
        if (fragment.mContainerId > 0 && this.Messages_gKt.ColorUtilsCompanion()) {
            View viewColorUtilsCompanion = this.Messages_gKt.ColorUtilsCompanion(fragment.mContainerId);
            if (viewColorUtilsCompanion instanceof ViewGroup) {
                return (ViewGroup) viewColorUtilsCompanion;
            }
        }
        return null;
    }

    public final void IsEnabledMessage() {
        for (SpecialEffectsController specialEffectsController : IEngagementSignalsCallback()) {
            if (specialEffectsController.IsEnabledMessageCompanion) {
                specialEffectsController.IsEnabledMessageCompanion = false;
                specialEffectsController.IsEnabledMessageCompanion();
            }
        }
    }

    public void ICustomTabsServiceStub() {
        Iterator<SpecialEffectsController> it = IEngagementSignalsCallback().iterator();
        while (it.hasNext()) {
            it.next().FlutterError();
        }
    }

    private Set<SpecialEffectsController> IEngagementSignalsCallback() {
        HashSet hashSet = new HashSet();
        Iterator<FragmentStateManager> it = this.ToggleMessage.ColorUtils().iterator();
        while (it.hasNext()) {
            ViewGroup viewGroup = it.next().ColorUtils.mContainer;
            if (viewGroup != null) {
                hashSet.add(SpecialEffectsController.ColorUtilsCompanion(viewGroup, ICustomTabsCallbackStub()));
            }
        }
        return hashSet;
    }

    private boolean ColorUtils(ArrayList<BackStackRecord> arrayList, ArrayList<Boolean> arrayList2) {
        synchronized (this.IPostMessageServiceStubProxy) {
            if (this.IPostMessageServiceStubProxy.isEmpty()) {
                return false;
            }
            try {
                int size = this.IPostMessageServiceStubProxy.size();
                boolean zIsEnabledMessage = false;
                for (int i = 0; i < size; i++) {
                    zIsEnabledMessage |= this.IPostMessageServiceStubProxy.get(i).IsEnabledMessage(arrayList, arrayList2);
                }
                return zIsEnabledMessage;
            } finally {
                this.IPostMessageServiceStubProxy.clear();
                this.WakelockPlusApiCodec.getColorUtilsCompanion().removeCallbacks(this.ICustomTabsServiceStub);
            }
        }
    }

    static Set<Fragment> ColorUtils(BackStackRecord backStackRecord) {
        HashSet hashSet = new HashSet();
        for (int i = 0; i < backStackRecord.WakelockPlusApiCodec.size(); i++) {
            Fragment fragment = backStackRecord.WakelockPlusApiCodec.get(i).IsEnabledMessageCompanion;
            if (fragment != null && backStackRecord.ColorUtils) {
                hashSet.add(fragment);
            }
        }
        return hashSet;
    }

    final boolean IsEnabledMessageCompanion(ArrayList<BackStackRecord> arrayList, ArrayList<Boolean> arrayList2, String str) {
        boolean z;
        BackStackState backStackStateRemove = this.ICustomTabsServiceStubProxy.remove(str);
        if (backStackStateRemove == null) {
            return false;
        }
        HashMap map = new HashMap();
        for (BackStackRecord backStackRecord : arrayList) {
            if (backStackRecord.FlutterError) {
                for (FragmentTransaction.Op op : backStackRecord.WakelockPlusApiCodec) {
                    if (op.IsEnabledMessageCompanion != null) {
                        map.put(op.IsEnabledMessageCompanion.mWho, op.IsEnabledMessageCompanion);
                    }
                }
            }
        }
        HashMap map2 = new HashMap(backStackStateRemove.mFragments.size());
        for (String str2 : backStackStateRemove.mFragments) {
            Fragment fragment = (Fragment) map.get(str2);
            if (fragment != null) {
                map2.put(fragment.mWho, fragment);
            } else {
                Bundle bundleRemove = this.ToggleMessage.ColorUtilsCompanion.remove(str2);
                if (bundleRemove != null) {
                    ClassLoader classLoader = this.WakelockPlusApiCodec.getIsEnabledMessage().getClassLoader();
                    Fragment fragmentColorUtilsCompanion = ((FragmentState) bundleRemove.getParcelable("state")).ColorUtilsCompanion(_BOUNDARY(), classLoader);
                    fragmentColorUtilsCompanion.mSavedFragmentState = bundleRemove;
                    if (fragmentColorUtilsCompanion.mSavedFragmentState.getBundle("savedInstanceState") == null) {
                        fragmentColorUtilsCompanion.mSavedFragmentState.putBundle("savedInstanceState", new Bundle());
                    }
                    Bundle bundle = bundleRemove.getBundle("arguments");
                    if (bundle != null) {
                        bundle.setClassLoader(classLoader);
                    }
                    fragmentColorUtilsCompanion.setArguments(bundle);
                    map2.put(fragmentColorUtilsCompanion.mWho, fragmentColorUtilsCompanion);
                }
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (BackStackRecordState backStackRecordState : backStackStateRemove.mTransactions) {
            BackStackRecord backStackRecord2 = new BackStackRecord(this);
            backStackRecordState.IsEnabledMessage(backStackRecord2);
            for (int i = 0; i < backStackRecordState.mFragmentWhos.size(); i++) {
                String str3 = backStackRecordState.mFragmentWhos.get(i);
                if (str3 != null) {
                    Fragment fragment2 = (Fragment) map2.get(str3);
                    if (fragment2 != null) {
                        backStackRecord2.WakelockPlusApiCodec.get(i).IsEnabledMessageCompanion = fragment2;
                    } else {
                        StringBuilder sb = new StringBuilder("Restoring FragmentTransaction ");
                        sb.append(backStackRecordState.mName);
                        sb.append(" failed due to missing saved state for Fragment (");
                        sb.append(str3);
                        sb.append(")");
                        throw new IllegalStateException(sb.toString());
                    }
                }
            }
            arrayList3.add(backStackRecord2);
        }
        Iterator it = arrayList3.iterator();
        while (true) {
            while (it.hasNext()) {
                z = ((BackStackRecord) it.next()).IsEnabledMessage(arrayList, arrayList2) || z;
            }
            return z;
        }
    }

    final boolean IsEnabledMessage(ArrayList<BackStackRecord> arrayList, ArrayList<Boolean> arrayList2, String str) {
        int i;
        String string;
        int iColorUtilsCompanion = ColorUtilsCompanion(str, -1, true);
        if (iColorUtilsCompanion < 0) {
            return false;
        }
        for (int i2 = iColorUtilsCompanion; i2 < this.IsEnabledMessage.size(); i2++) {
            BackStackRecord backStackRecord = this.IsEnabledMessage.get(i2);
            if (!backStackRecord._CREATION) {
                StringBuilder sb = new StringBuilder("saveBackStack(\"");
                sb.append(str);
                sb.append("\") included FragmentTransactions must use setReorderingAllowed(true) to ensure that the back stack can be restored as an atomic operation. Found ");
                sb.append(backStackRecord);
                sb.append(" that did not use setReorderingAllowed(true).");
                FlutterError(new IllegalArgumentException(sb.toString()));
            }
        }
        HashSet hashSet = new HashSet();
        int i3 = iColorUtilsCompanion;
        while (true) {
            i = 8;
            if (i3 >= this.IsEnabledMessage.size()) {
                break;
            }
            BackStackRecord backStackRecord2 = this.IsEnabledMessage.get(i3);
            HashSet hashSet2 = new HashSet();
            HashSet hashSet3 = new HashSet();
            for (FragmentTransaction.Op op : backStackRecord2.WakelockPlusApiCodec) {
                Fragment fragment = op.IsEnabledMessageCompanion;
                if (fragment != null) {
                    if (!op.WakelockPlusApi || op.ColorUtils == 1 || op.ColorUtils == 2 || op.ColorUtils == 8) {
                        hashSet.add(fragment);
                        hashSet2.add(fragment);
                    }
                    if (op.ColorUtils == 1 || op.ColorUtils == 2) {
                        hashSet3.add(fragment);
                    }
                }
            }
            hashSet2.removeAll(hashSet3);
            if (!hashSet2.isEmpty()) {
                StringBuilder sb2 = new StringBuilder("saveBackStack(\"");
                sb2.append(str);
                sb2.append("\") must be self contained and not reference fragments from non-saved FragmentTransactions. Found reference to fragment");
                if (hashSet2.size() == 1) {
                    StringBuilder sb3 = new StringBuilder(" ");
                    sb3.append(hashSet2.iterator().next());
                    string = sb3.toString();
                } else {
                    StringBuilder sb4 = new StringBuilder("s ");
                    sb4.append(hashSet2);
                    string = sb4.toString();
                }
                sb2.append(string);
                sb2.append(" in ");
                sb2.append(backStackRecord2);
                sb2.append(" that were previously added to the FragmentManager through a separate FragmentTransaction.");
                FlutterError(new IllegalArgumentException(sb2.toString()));
            }
            i3++;
        }
        ArrayDeque arrayDeque = new ArrayDeque(hashSet);
        while (!arrayDeque.isEmpty()) {
            Fragment fragment2 = (Fragment) arrayDeque.removeFirst();
            if (fragment2.mRetainInstance) {
                StringBuilder sb5 = new StringBuilder("saveBackStack(\"");
                sb5.append(str);
                sb5.append("\") must not contain retained fragments. Found ");
                sb5.append(hashSet.contains(fragment2) ? "direct reference to retained " : "retained child ");
                sb5.append("fragment ");
                sb5.append(fragment2);
                FlutterError(new IllegalArgumentException(sb5.toString()));
            }
            for (Fragment fragment3 : fragment2.mChildFragmentManager.ToggleMessage.FlutterError()) {
                if (fragment3 != null) {
                    arrayDeque.addLast(fragment3);
                }
            }
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            arrayList3.add(((Fragment) it.next()).mWho);
        }
        ArrayList arrayList4 = new ArrayList(this.IsEnabledMessage.size() - iColorUtilsCompanion);
        for (int i4 = iColorUtilsCompanion; i4 < this.IsEnabledMessage.size(); i4++) {
            arrayList4.add(null);
        }
        BackStackState backStackState = new BackStackState(arrayList3, arrayList4);
        int size = this.IsEnabledMessage.size() - 1;
        while (size >= iColorUtilsCompanion) {
            BackStackRecord backStackRecordRemove = this.IsEnabledMessage.remove(size);
            BackStackRecord backStackRecord3 = new BackStackRecord(backStackRecordRemove);
            int size2 = backStackRecord3.WakelockPlusApiCodec.size() - 1;
            while (size2 >= 0) {
                FragmentTransaction.Op op2 = backStackRecord3.WakelockPlusApiCodec.get(size2);
                if (op2.WakelockPlusApi) {
                    if (op2.ColorUtils == i) {
                        op2.WakelockPlusApi = false;
                        size2--;
                        backStackRecord3.WakelockPlusApiCodec.remove(size2);
                    } else {
                        int i5 = op2.IsEnabledMessageCompanion.mContainerId;
                        op2.ColorUtils = 2;
                        op2.WakelockPlusApi = false;
                        for (int i6 = size2 - 1; i6 >= 0; i6--) {
                            FragmentTransaction.Op op3 = backStackRecord3.WakelockPlusApiCodec.get(i6);
                            if (op3.WakelockPlusApi && op3.IsEnabledMessageCompanion.mContainerId == i5) {
                                backStackRecord3.WakelockPlusApiCodec.remove(i6);
                                size2--;
                            }
                        }
                    }
                }
                size2--;
                i = 8;
            }
            arrayList4.set(size - iColorUtilsCompanion, new BackStackRecordState(backStackRecord3));
            backStackRecordRemove.FlutterError = true;
            arrayList.add(backStackRecordRemove);
            arrayList2.add(Boolean.TRUE);
            size--;
            i = 8;
        }
        this.ICustomTabsServiceStubProxy.put(str, backStackState);
        return true;
    }

    final boolean ColorUtilsCompanion(ArrayList<BackStackRecord> arrayList, ArrayList<Boolean> arrayList2, String str, int i, int i2) {
        int iColorUtilsCompanion = ColorUtilsCompanion(str, i, (i2 & 1) != 0);
        if (iColorUtilsCompanion < 0) {
            return false;
        }
        for (int size = this.IsEnabledMessage.size() - 1; size >= iColorUtilsCompanion; size--) {
            arrayList.add(this.IsEnabledMessage.remove(size));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    private int ColorUtilsCompanion(String str, int i, boolean z) {
        if (this.IsEnabledMessage.isEmpty()) {
            return -1;
        }
        if (str == null && i < 0) {
            if (z) {
                return 0;
            }
            return this.IsEnabledMessage.size() - 1;
        }
        int size = this.IsEnabledMessage.size() - 1;
        while (size >= 0) {
            BackStackRecord backStackRecord = this.IsEnabledMessage.get(size);
            if ((str != null && str.equals(backStackRecord.ArtificialStackFrames)) || (i >= 0 && i == backStackRecord.IsEnabledMessage)) {
                break;
            }
            size--;
        }
        if (size < 0) {
            return size;
        }
        if (!z) {
            if (size == this.IsEnabledMessage.size() - 1) {
                return -1;
            }
            return size + 1;
        }
        while (size > 0) {
            BackStackRecord backStackRecord2 = this.IsEnabledMessage.get(size - 1);
            if ((str == null || !str.equals(backStackRecord2.ArtificialStackFrames)) && (i < 0 || i != backStackRecord2.IsEnabledMessage)) {
                return size;
            }
            size--;
        }
        return size;
    }

    final Bundle ICustomTabsServiceStubProxy() {
        BackStackRecordState[] backStackRecordStateArr;
        Bundle bundle = new Bundle();
        IsEnabledMessage();
        ICustomTabsServiceStub();
        FlutterError(true);
        this.ICustomTabsCallbackStub = true;
        this._CREATION.IsEnabledMessageCompanion = true;
        FragmentStore fragmentStore = this.ToggleMessage;
        ArrayList<String> arrayList = new ArrayList<>(fragmentStore.IsEnabledMessage.size());
        for (FragmentStateManager fragmentStateManager : fragmentStore.IsEnabledMessage.values()) {
            if (fragmentStateManager != null) {
                Fragment fragment = fragmentStateManager.ColorUtils;
                String str = fragment.mWho;
                Bundle bundleFlutterError = fragmentStateManager.FlutterError();
                if (bundleFlutterError != null) {
                    fragmentStore.ColorUtilsCompanion.put(str, bundleFlutterError);
                } else {
                    fragmentStore.ColorUtilsCompanion.remove(str);
                }
                arrayList.add(fragment.mWho);
                if (IsEnabledMessageCompanion || Log.isLoggable("FragmentManager", 2)) {
                    Bundle bundle2 = fragment.mSavedFragmentState;
                }
            }
        }
        HashMap<String, Bundle> map = this.ToggleMessage.ColorUtilsCompanion;
        if (map.isEmpty()) {
            if (!IsEnabledMessageCompanion) {
                Log.isLoggable("FragmentManager", 2);
            }
        } else {
            ArrayList<String> arrayListIsEnabledMessage = this.ToggleMessage.IsEnabledMessage();
            int size = this.IsEnabledMessage.size();
            if (size > 0) {
                backStackRecordStateArr = new BackStackRecordState[size];
                for (int i = 0; i < size; i++) {
                    backStackRecordStateArr[i] = new BackStackRecordState(this.IsEnabledMessage.get(i));
                    if (IsEnabledMessageCompanion || Log.isLoggable("FragmentManager", 2)) {
                        this.IsEnabledMessage.get(i);
                    }
                }
            } else {
                backStackRecordStateArr = null;
            }
            FragmentManagerState fragmentManagerState = new FragmentManagerState();
            fragmentManagerState.mActive = arrayList;
            fragmentManagerState.mAdded = arrayListIsEnabledMessage;
            fragmentManagerState.mBackStack = backStackRecordStateArr;
            fragmentManagerState.mBackStackIndex = this.ColorUtils.get();
            Fragment fragment2 = this.ICustomTabsService;
            if (fragment2 != null) {
                fragmentManagerState.mPrimaryNavActiveWho = fragment2.mWho;
            }
            fragmentManagerState.mBackStackStateKeys.addAll(this.ICustomTabsServiceStubProxy.keySet());
            fragmentManagerState.mBackStackStates.addAll(this.ICustomTabsServiceStubProxy.values());
            fragmentManagerState.mLaunchedFragments = new ArrayList<>(this.WakelockPlusApiCompanionExternalSyntheticLambda0);
            bundle.putParcelable("state", fragmentManagerState);
            for (String str2 : this.ICustomTabsServiceDefault.keySet()) {
                StringBuilder sb = new StringBuilder("result_");
                sb.append(str2);
                bundle.putBundle(sb.toString(), this.ICustomTabsServiceDefault.get(str2));
            }
            for (String str3 : map.keySet()) {
                StringBuilder sb2 = new StringBuilder("fragment_");
                sb2.append(str3);
                bundle.putBundle(sb2.toString(), map.get(str3));
            }
        }
        return bundle;
    }

    final void IsEnabledMessageCompanion(Parcelable parcelable) {
        FragmentStateManager fragmentStateManager;
        Bundle bundle;
        Bundle bundle2;
        if (parcelable == null) {
            return;
        }
        Bundle bundle3 = (Bundle) parcelable;
        for (String str : bundle3.keySet()) {
            if (str.startsWith("result_") && (bundle2 = bundle3.getBundle(str)) != null) {
                bundle2.setClassLoader(this.WakelockPlusApiCodec.getIsEnabledMessage().getClassLoader());
                this.ICustomTabsServiceDefault.put(str.substring(7), bundle2);
            }
        }
        HashMap map = new HashMap();
        for (String str2 : bundle3.keySet()) {
            if (str2.startsWith("fragment_") && (bundle = bundle3.getBundle(str2)) != null) {
                bundle.setClassLoader(this.WakelockPlusApiCodec.getIsEnabledMessage().getClassLoader());
                map.put(str2.substring(9), bundle);
            }
        }
        FragmentStore fragmentStore = this.ToggleMessage;
        fragmentStore.ColorUtilsCompanion.clear();
        fragmentStore.ColorUtilsCompanion.putAll(map);
        FragmentManagerState fragmentManagerState = (FragmentManagerState) bundle3.getParcelable("state");
        if (fragmentManagerState == null) {
            return;
        }
        this.ToggleMessage.IsEnabledMessage.clear();
        Iterator<String> it = fragmentManagerState.mActive.iterator();
        while (it.hasNext()) {
            Bundle bundleRemove = this.ToggleMessage.ColorUtilsCompanion.remove(it.next());
            if (bundleRemove != null) {
                Fragment fragment = this._CREATION.IsEnabledMessage.get(((FragmentState) bundleRemove.getParcelable("state")).mWho);
                if (fragment != null) {
                    fragmentStateManager = new FragmentStateManager(this.WakelockPlusApiCompanioncodec2, this.ToggleMessage, fragment, bundleRemove);
                } else {
                    fragmentStateManager = new FragmentStateManager(this.WakelockPlusApiCompanioncodec2, this.ToggleMessage, this.WakelockPlusApiCodec.getIsEnabledMessage().getClassLoader(), _BOUNDARY(), bundleRemove);
                }
                Fragment fragment2 = fragmentStateManager.ColorUtils;
                fragment2.mSavedFragmentState = bundleRemove;
                fragment2.mFragmentManager = this;
                if (IsEnabledMessageCompanion || Log.isLoggable("FragmentManager", 2)) {
                    String str3 = fragment2.mWho;
                }
                fragmentStateManager.ColorUtils(this.WakelockPlusApiCodec.getIsEnabledMessage().getClassLoader());
                this.ToggleMessage.IsEnabledMessage(fragmentStateManager);
                fragmentStateManager.ColorUtilsCompanion = this.WakelockPlusApi;
            }
        }
        for (Fragment fragment3 : new ArrayList(this._CREATION.IsEnabledMessage.values())) {
            if (this.ToggleMessage.IsEnabledMessage.get(fragment3.mWho) == null) {
                if (IsEnabledMessageCompanion || Log.isLoggable("FragmentManager", 2)) {
                    ArrayList<String> arrayList = fragmentManagerState.mActive;
                }
                this._CREATION.IsEnabledMessageCompanion(fragment3);
                fragment3.mFragmentManager = this;
                FragmentStateManager fragmentStateManager2 = new FragmentStateManager(this.WakelockPlusApiCompanioncodec2, this.ToggleMessage, fragment3);
                fragmentStateManager2.ColorUtilsCompanion = 1;
                fragmentStateManager2.ColorUtils();
                fragment3.mRemoving = true;
                fragmentStateManager2.ColorUtils();
            }
        }
        this.ToggleMessage.IsEnabledMessageCompanion(fragmentManagerState.mAdded);
        if (fragmentManagerState.mBackStack != null) {
            this.IsEnabledMessage = new ArrayList<>(fragmentManagerState.mBackStack.length);
            for (int i = 0; i < fragmentManagerState.mBackStack.length; i++) {
                BackStackRecord backStackRecordColorUtils = fragmentManagerState.mBackStack[i].ColorUtils(this);
                if (IsEnabledMessageCompanion || Log.isLoggable("FragmentManager", 2)) {
                    int i2 = backStackRecordColorUtils.IsEnabledMessage;
                    PrintWriter printWriter = new PrintWriter(new LogWriter("FragmentManager"));
                    backStackRecordColorUtils.ColorUtilsCompanion("  ", printWriter, false);
                    printWriter.close();
                }
                this.IsEnabledMessage.add(backStackRecordColorUtils);
            }
        } else {
            this.IsEnabledMessage = new ArrayList<>();
        }
        this.ColorUtils.set(fragmentManagerState.mBackStackIndex);
        if (fragmentManagerState.mPrimaryNavActiveWho != null) {
            FragmentStateManager fragmentStateManager3 = this.ToggleMessage.IsEnabledMessage.get(fragmentManagerState.mPrimaryNavActiveWho);
            Fragment fragment4 = fragmentStateManager3 != null ? fragmentStateManager3.ColorUtils : null;
            this.ICustomTabsService = fragment4;
            ArtificialStackFrames(fragment4);
        }
        ArrayList<String> arrayList2 = fragmentManagerState.mBackStackStateKeys;
        if (arrayList2 != null) {
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                this.ICustomTabsServiceStubProxy.put(arrayList2.get(i3), fragmentManagerState.mBackStackStates.get(i3));
            }
        }
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = new ArrayDeque<>(fragmentManagerState.mLaunchedFragments);
    }

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentManager$7 */
    class AnonymousClass7 implements FragmentOnAttachListener {
        final /* synthetic */ Fragment FlutterError;

        AnonymousClass7(Fragment fragment) {
            fragment = fragment;
        }

        @Override // androidx.fragment.app.FragmentOnAttachListener
        public void onAttachFragment(FragmentManager fragmentManager, Fragment fragment) {
            fragment.onAttachFragment(fragment);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    final void IsEnabledMessage(FragmentHostCallback<?> fragmentHostCallback, FragmentContainer fragmentContainer, Fragment fragment) {
        String string;
        if (this.WakelockPlusApiCodec != null) {
            throw new IllegalStateException("Already attached");
        }
        this.WakelockPlusApiCodec = fragmentHostCallback;
        this.Messages_gKt = fragmentContainer;
        this.ICustomTabsCallback = fragment;
        if (fragment == null) {
            if (fragmentHostCallback instanceof FragmentOnAttachListener) {
                this._BOUNDARY.add((FragmentOnAttachListener) fragmentHostCallback);
            }
        } else {
            this._BOUNDARY.add(new FragmentOnAttachListener() { // from class: androidx.fragment.app.FragmentManager.7
                final /* synthetic */ Fragment FlutterError;

                AnonymousClass7(Fragment fragment2) {
                    fragment = fragment2;
                }

                @Override // androidx.fragment.app.FragmentOnAttachListener
                public void onAttachFragment(FragmentManager fragmentManager, Fragment fragment2) {
                    fragment.onAttachFragment(fragment2);
                }
            });
        }
        if (this.ICustomTabsCallback != null) {
            IsEnabledMessageCompanion();
        }
        if (fragmentHostCallback instanceof OnBackPressedDispatcherOwner) {
            OnBackPressedDispatcherOwner onBackPressedDispatcherOwner = (OnBackPressedDispatcherOwner) fragmentHostCallback;
            OnBackPressedDispatcher onBackPressedDispatcher = onBackPressedDispatcherOwner.getDispatcher();
            this.CoroutineDebuggingKt = onBackPressedDispatcher;
            LifecycleOwner lifecycleOwner = onBackPressedDispatcherOwner;
            if (fragment2 != null) {
                lifecycleOwner = fragment2;
            }
            onBackPressedDispatcher.IsEnabledMessageCompanion(lifecycleOwner, this.ICustomTabsCallbackDefault);
        }
        if (fragment2 != null) {
            this._CREATION = fragment2.mFragmentManager.WakelockPlusApiCompanionExternalSyntheticLambda0(fragment2);
        } else if (fragmentHostCallback instanceof ViewModelStoreOwner) {
            this._CREATION = FragmentManagerViewModel.IsEnabledMessage(((ViewModelStoreOwner) fragmentHostCallback).getStore());
        } else {
            this._CREATION = new FragmentManagerViewModel(false);
        }
        this._CREATION.IsEnabledMessageCompanion = this.ICustomTabsCallbackStub || this.ICustomTabsCallbackStubProxy;
        this.ToggleMessage.IsEnabledMessageCompanion = this._CREATION;
        Object obj = this.WakelockPlusApiCodec;
        if ((obj instanceof SavedStateRegistryOwner) && fragment2 == null) {
            SavedStateRegistry savedStateRegistry = ((SavedStateRegistryOwner) obj).getSavedStateRegistry();
            savedStateRegistry.IsEnabledMessageCompanion("android:support:fragments", new SavedStateRegistry.SavedStateProvider() { // from class: androidx.fragment.app.FragmentManager$$ExternalSyntheticLambda4
                @Override // androidx.savedstate.SavedStateRegistry.SavedStateProvider
                public final Bundle saveState() {
                    return this.IsEnabledMessage.ICustomTabsServiceStubProxy();
                }
            });
            Bundle bundleColorUtilsCompanion = savedStateRegistry.ColorUtilsCompanion("android:support:fragments");
            if (bundleColorUtilsCompanion != null) {
                IsEnabledMessageCompanion(bundleColorUtilsCompanion);
            }
        }
        Object obj2 = this.WakelockPlusApiCodec;
        if (obj2 instanceof ActivityResultRegistryOwner) {
            ActivityResultRegistry activityResultRegistry = ((ActivityResultRegistryOwner) obj2).getActivityResultRegistry();
            if (fragment2 != null) {
                StringBuilder sb = new StringBuilder();
                sb.append(fragment2.mWho);
                sb.append(Global.COLON);
                string = sb.toString();
            } else {
                string = "";
            }
            StringBuilder sb2 = new StringBuilder("FragmentManager:");
            sb2.append(string);
            String string2 = sb2.toString();
            StringBuilder sb3 = new StringBuilder();
            sb3.append(string2);
            sb3.append("StartActivityForResult");
            this.ITrustedWebActivityService = activityResultRegistry.IsEnabledMessageCompanion(sb3.toString(), new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback<ActivityResult>() { // from class: androidx.fragment.app.FragmentManager.8
                AnonymousClass8() {
                }

                @Override // androidx.view.result.ActivityResultCallback
                public /* synthetic */ void onActivityResult(ActivityResult activityResult) {
                    ActivityResult activityResult2 = activityResult;
                    LaunchedFragmentInfo launchedFragmentInfoPollLast = FragmentManager.this.WakelockPlusApiCompanionExternalSyntheticLambda0.pollLast();
                    if (launchedFragmentInfoPollLast != null) {
                        String str = launchedFragmentInfoPollLast.mWho;
                        int i = launchedFragmentInfoPollLast.mRequestCode;
                        Fragment fragmentFlutterError = FragmentManager.this.ToggleMessage.FlutterError(str);
                        if (fragmentFlutterError != null) {
                            fragmentFlutterError.onActivityResult(i, activityResult2.getResultCode(), activityResult2.getData());
                        }
                    }
                }
            });
            StringBuilder sb4 = new StringBuilder();
            sb4.append(string2);
            sb4.append("StartIntentSenderForResult");
            this.ITrustedWebActivityCallback_Parcel = activityResultRegistry.IsEnabledMessageCompanion(sb4.toString(), new FragmentIntentSenderContract(), new ActivityResultCallback<ActivityResult>() { // from class: androidx.fragment.app.FragmentManager.9
                AnonymousClass9() {
                }

                @Override // androidx.view.result.ActivityResultCallback
                public /* synthetic */ void onActivityResult(ActivityResult activityResult) {
                    ActivityResult activityResult2 = activityResult;
                    LaunchedFragmentInfo launchedFragmentInfoPollFirst = FragmentManager.this.WakelockPlusApiCompanionExternalSyntheticLambda0.pollFirst();
                    if (launchedFragmentInfoPollFirst != null) {
                        String str = launchedFragmentInfoPollFirst.mWho;
                        int i = launchedFragmentInfoPollFirst.mRequestCode;
                        Fragment fragmentFlutterError = FragmentManager.this.ToggleMessage.FlutterError(str);
                        if (fragmentFlutterError != null) {
                            fragmentFlutterError.onActivityResult(i, activityResult2.getResultCode(), activityResult2.getData());
                        }
                    }
                }
            });
            StringBuilder sb5 = new StringBuilder();
            sb5.append(string2);
            sb5.append("RequestPermissions");
            this.ITrustedWebActivityServiceDefault = activityResultRegistry.IsEnabledMessageCompanion(sb5.toString(), new ActivityResultContracts.RequestMultiplePermissions(), new ActivityResultCallback<Map<String, Boolean>>() { // from class: androidx.fragment.app.FragmentManager.10
                AnonymousClass10() {
                }

                @Override // androidx.view.result.ActivityResultCallback
                public /* synthetic */ void onActivityResult(Map<String, Boolean> map) {
                    Map<String, Boolean> map2 = map;
                    String[] strArr = (String[]) map2.keySet().toArray(new String[0]);
                    ArrayList arrayList = new ArrayList(map2.values());
                    int[] iArr = new int[arrayList.size()];
                    for (int i = 0; i < arrayList.size(); i++) {
                        iArr[i] = ((Boolean) arrayList.get(i)).booleanValue() ? 0 : -1;
                    }
                    LaunchedFragmentInfo launchedFragmentInfoPollFirst = FragmentManager.this.WakelockPlusApiCompanionExternalSyntheticLambda0.pollFirst();
                    if (launchedFragmentInfoPollFirst != null) {
                        String str = launchedFragmentInfoPollFirst.mWho;
                        int i2 = launchedFragmentInfoPollFirst.mRequestCode;
                        Fragment fragmentFlutterError = FragmentManager.this.ToggleMessage.FlutterError(str);
                        if (fragmentFlutterError != null) {
                            fragmentFlutterError.onRequestPermissionsResult(i2, strArr, iArr);
                        }
                    }
                }
            });
        }
        Object obj3 = this.WakelockPlusApiCodec;
        if (obj3 instanceof OnConfigurationChangedProvider) {
            ((OnConfigurationChangedProvider) obj3).addOnConfigurationChangedListener(this.IPostMessageServiceStub);
        }
        Object obj4 = this.WakelockPlusApiCodec;
        if (obj4 instanceof OnTrimMemoryProvider) {
            ((OnTrimMemoryProvider) obj4).addOnTrimMemoryListener(this.IPostMessageService_Parcel);
        }
        Object obj5 = this.WakelockPlusApiCodec;
        if (obj5 instanceof OnMultiWindowModeChangedProvider) {
            ((OnMultiWindowModeChangedProvider) obj5).addOnMultiWindowModeChangedListener(this.ITrustedWebActivityCallback);
        }
        Object obj6 = this.WakelockPlusApiCodec;
        if (obj6 instanceof OnPictureInPictureModeChangedProvider) {
            ((OnPictureInPictureModeChangedProvider) obj6).addOnPictureInPictureModeChangedListener(this.ITrustedWebActivityCallbackDefault);
        }
        Object obj7 = this.WakelockPlusApiCodec;
        if ((obj7 instanceof MenuHost) && fragment2 == null) {
            ((MenuHost) obj7).addMenuProvider(this.IEngagementSignalsCallbackStubProxy);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentManager$8 */
    class AnonymousClass8 implements ActivityResultCallback<ActivityResult> {
        AnonymousClass8() {
        }

        @Override // androidx.view.result.ActivityResultCallback
        public /* synthetic */ void onActivityResult(ActivityResult activityResult) {
            ActivityResult activityResult2 = activityResult;
            LaunchedFragmentInfo launchedFragmentInfoPollLast = FragmentManager.this.WakelockPlusApiCompanionExternalSyntheticLambda0.pollLast();
            if (launchedFragmentInfoPollLast != null) {
                String str = launchedFragmentInfoPollLast.mWho;
                int i = launchedFragmentInfoPollLast.mRequestCode;
                Fragment fragmentFlutterError = FragmentManager.this.ToggleMessage.FlutterError(str);
                if (fragmentFlutterError != null) {
                    fragmentFlutterError.onActivityResult(i, activityResult2.getResultCode(), activityResult2.getData());
                }
            }
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentManager$9 */
    class AnonymousClass9 implements ActivityResultCallback<ActivityResult> {
        AnonymousClass9() {
        }

        @Override // androidx.view.result.ActivityResultCallback
        public /* synthetic */ void onActivityResult(ActivityResult activityResult) {
            ActivityResult activityResult2 = activityResult;
            LaunchedFragmentInfo launchedFragmentInfoPollFirst = FragmentManager.this.WakelockPlusApiCompanionExternalSyntheticLambda0.pollFirst();
            if (launchedFragmentInfoPollFirst != null) {
                String str = launchedFragmentInfoPollFirst.mWho;
                int i = launchedFragmentInfoPollFirst.mRequestCode;
                Fragment fragmentFlutterError = FragmentManager.this.ToggleMessage.FlutterError(str);
                if (fragmentFlutterError != null) {
                    fragmentFlutterError.onActivityResult(i, activityResult2.getResultCode(), activityResult2.getData());
                }
            }
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentManager$10 */
    class AnonymousClass10 implements ActivityResultCallback<Map<String, Boolean>> {
        AnonymousClass10() {
        }

        @Override // androidx.view.result.ActivityResultCallback
        public /* synthetic */ void onActivityResult(Map<String, Boolean> map) {
            Map<String, Boolean> map2 = map;
            String[] strArr = (String[]) map2.keySet().toArray(new String[0]);
            ArrayList arrayList = new ArrayList(map2.values());
            int[] iArr = new int[arrayList.size()];
            for (int i = 0; i < arrayList.size(); i++) {
                iArr[i] = ((Boolean) arrayList.get(i)).booleanValue() ? 0 : -1;
            }
            LaunchedFragmentInfo launchedFragmentInfoPollFirst = FragmentManager.this.WakelockPlusApiCompanionExternalSyntheticLambda0.pollFirst();
            if (launchedFragmentInfoPollFirst != null) {
                String str = launchedFragmentInfoPollFirst.mWho;
                int i2 = launchedFragmentInfoPollFirst.mRequestCode;
                Fragment fragmentFlutterError = FragmentManager.this.ToggleMessage.FlutterError(str);
                if (fragmentFlutterError != null) {
                    fragmentFlutterError.onRequestPermissionsResult(i2, strArr, iArr);
                }
            }
        }
    }

    final void ColorUtils(Fragment fragment, Intent intent, int i, Bundle bundle) {
        if (this.ITrustedWebActivityService != null) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda0.addLast(new LaunchedFragmentInfo(fragment.mWho, i));
            if (bundle != null) {
                intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
            }
            this.ITrustedWebActivityService.ColorUtils(intent, null);
            return;
        }
        this.WakelockPlusApiCodec.ColorUtils(fragment, intent, i, bundle);
    }

    final void ColorUtils(Fragment fragment, IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) throws IntentSender.SendIntentException {
        Intent intent2;
        if (this.ITrustedWebActivityCallback_Parcel != null) {
            if (bundle != null) {
                if (intent == null) {
                    intent2 = new Intent();
                    intent2.putExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", true);
                } else {
                    intent2 = intent;
                }
                intent2.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
            } else {
                intent2 = intent;
            }
            IntentSenderRequest.Builder builder = new IntentSenderRequest.Builder(intentSender);
            builder.IsEnabledMessage = intent2;
            builder.ColorUtilsCompanion = i3;
            builder.FlutterError = i2;
            IntentSenderRequest intentSenderRequest = new IntentSenderRequest(builder.ColorUtils, builder.IsEnabledMessage, builder.FlutterError, builder.ColorUtilsCompanion);
            this.WakelockPlusApiCompanionExternalSyntheticLambda0.addLast(new LaunchedFragmentInfo(fragment.mWho, i));
            this.ITrustedWebActivityCallback_Parcel.ColorUtils(intentSenderRequest, null);
            return;
        }
        FragmentHostCallback<?> fragmentHostCallback = this.WakelockPlusApiCodec;
        Intrinsics.checkNotNullParameter(fragment, "");
        Intrinsics.checkNotNullParameter(intentSender, "");
        if (i != -1) {
            throw new IllegalStateException("Starting intent sender with a requestCode requires a FragmentActivity host".toString());
        }
        Activity activity = fragmentHostCallback.ColorUtils;
        if (activity == null) {
            throw new IllegalStateException("Starting intent sender with a requestCode requires a FragmentActivity host".toString());
        }
        ActivityCompat.ColorUtilsCompanion(activity, intentSender, i, intent, i2, i3, i4, bundle);
    }

    final void FlutterError(Fragment fragment, String[] strArr, int i) {
        if (this.ITrustedWebActivityServiceDefault != null) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda0.addLast(new LaunchedFragmentInfo(fragment.mWho, i));
            this.ITrustedWebActivityServiceDefault.ColorUtils(strArr, null);
            return;
        }
        FragmentHostCallback.ColorUtilsCompanion(fragment, strArr);
    }

    final void ICustomTabsCallback() {
        ColorUtils(2);
    }

    final void WakelockPlusApiCompanioncodec2() {
        ColorUtils(5);
    }

    final void Messages_gKt() {
        ColorUtils(1);
    }

    final void WakelockPlusApiCompanion() {
        this.WakelockPlusApiCompanion = true;
        FlutterError(true);
        ICustomTabsServiceStub();
        ICustomTabsService_Parcel();
        ColorUtils(-1);
        Object obj = this.WakelockPlusApiCodec;
        if (obj instanceof OnTrimMemoryProvider) {
            ((OnTrimMemoryProvider) obj).removeOnTrimMemoryListener(this.IPostMessageService_Parcel);
        }
        Object obj2 = this.WakelockPlusApiCodec;
        if (obj2 instanceof OnConfigurationChangedProvider) {
            ((OnConfigurationChangedProvider) obj2).removeOnConfigurationChangedListener(this.IPostMessageServiceStub);
        }
        Object obj3 = this.WakelockPlusApiCodec;
        if (obj3 instanceof OnMultiWindowModeChangedProvider) {
            ((OnMultiWindowModeChangedProvider) obj3).removeOnMultiWindowModeChangedListener(this.ITrustedWebActivityCallback);
        }
        Object obj4 = this.WakelockPlusApiCodec;
        if (obj4 instanceof OnPictureInPictureModeChangedProvider) {
            ((OnPictureInPictureModeChangedProvider) obj4).removeOnPictureInPictureModeChangedListener(this.ITrustedWebActivityCallbackDefault);
        }
        Object obj5 = this.WakelockPlusApiCodec;
        if ((obj5 instanceof MenuHost) && this.ICustomTabsCallback == null) {
            ((MenuHost) obj5).removeMenuProvider(this.IEngagementSignalsCallbackStubProxy);
        }
        this.WakelockPlusApiCodec = null;
        this.Messages_gKt = null;
        this.ICustomTabsCallback = null;
        if (this.CoroutineDebuggingKt != null) {
            this.ICustomTabsCallbackDefault.remove();
            this.CoroutineDebuggingKt = null;
        }
        ActivityResultLauncher<Intent> activityResultLauncher = this.ITrustedWebActivityService;
        if (activityResultLauncher != null) {
            activityResultLauncher.ColorUtils();
            this.ITrustedWebActivityCallback_Parcel.ColorUtils();
            this.ITrustedWebActivityServiceDefault.ColorUtils();
        }
    }

    final void ColorUtils(int i) {
        try {
            this.IPostMessageServiceDefault = true;
            for (FragmentStateManager fragmentStateManager : this.ToggleMessage.IsEnabledMessage.values()) {
                if (fragmentStateManager != null) {
                    fragmentStateManager.ColorUtilsCompanion = i;
                }
            }
            FlutterError(i, false);
            Iterator<SpecialEffectsController> it = IEngagementSignalsCallback().iterator();
            while (it.hasNext()) {
                it.next().FlutterError();
            }
            this.IPostMessageServiceDefault = false;
            FlutterError(true);
        } catch (Throwable th) {
            this.IPostMessageServiceDefault = false;
            throw th;
        }
    }

    final void ColorUtilsCompanion(boolean z, boolean z2) {
        if (z2 && (this.WakelockPlusApiCodec instanceof OnMultiWindowModeChangedProvider)) {
            FlutterError(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
        }
        for (Fragment fragment : this.ToggleMessage.ColorUtilsCompanion()) {
            if (fragment != null) {
                fragment.performMultiWindowModeChanged(z);
                if (z2) {
                    fragment.mChildFragmentManager.ColorUtilsCompanion(z, true);
                }
            }
        }
    }

    final void IsEnabledMessageCompanion(boolean z, boolean z2) {
        if (z2 && (this.WakelockPlusApiCodec instanceof OnPictureInPictureModeChangedProvider)) {
            FlutterError(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
        }
        for (Fragment fragment : this.ToggleMessage.ColorUtilsCompanion()) {
            if (fragment != null) {
                fragment.performPictureInPictureModeChanged(z);
                if (z2) {
                    fragment.mChildFragmentManager.IsEnabledMessageCompanion(z, true);
                }
            }
        }
    }

    final void IsEnabledMessage(Configuration configuration, boolean z) {
        if (z && (this.WakelockPlusApiCodec instanceof OnConfigurationChangedProvider)) {
            FlutterError(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
        }
        for (Fragment fragment : this.ToggleMessage.ColorUtilsCompanion()) {
            if (fragment != null) {
                fragment.performConfigurationChanged(configuration);
                if (z) {
                    fragment.mChildFragmentManager.IsEnabledMessage(configuration, true);
                }
            }
        }
    }

    final void ColorUtilsCompanion(boolean z) {
        if (z && (this.WakelockPlusApiCodec instanceof OnTrimMemoryProvider)) {
            FlutterError(new IllegalStateException("Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."));
        }
        for (Fragment fragment : this.ToggleMessage.ColorUtilsCompanion()) {
            if (fragment != null) {
                fragment.performLowMemory();
                if (z) {
                    fragment.mChildFragmentManager.ColorUtilsCompanion(true);
                }
            }
        }
    }

    final boolean ColorUtilsCompanion(Menu menu, MenuInflater menuInflater) {
        if (this.WakelockPlusApi <= 0) {
            return false;
        }
        ArrayList<Fragment> arrayList = null;
        boolean z = false;
        for (Fragment fragment : this.ToggleMessage.ColorUtilsCompanion()) {
            if (fragment != null && (fragment == null || fragment.isMenuVisible())) {
                if (fragment.performCreateOptionsMenu(menu, menuInflater)) {
                    if (arrayList == null) {
                        arrayList = new ArrayList<>();
                    }
                    arrayList.add(fragment);
                    z = true;
                }
            }
        }
        if (this.ICustomTabsService_Parcel != null) {
            for (int i = 0; i < this.ICustomTabsService_Parcel.size(); i++) {
                Fragment fragment2 = this.ICustomTabsService_Parcel.get(i);
                if (arrayList == null || !arrayList.contains(fragment2)) {
                    fragment2.onDestroyOptionsMenu();
                }
            }
        }
        this.ICustomTabsService_Parcel = arrayList;
        return z;
    }

    final boolean IsEnabledMessage(Menu menu) {
        boolean z = false;
        if (this.WakelockPlusApi <= 0) {
            return false;
        }
        for (Fragment fragment : this.ToggleMessage.ColorUtilsCompanion()) {
            if (fragment != null && (fragment == null || fragment.isMenuVisible())) {
                if (fragment.performPrepareOptionsMenu(menu)) {
                    z = true;
                }
            }
        }
        return z;
    }

    final boolean ColorUtilsCompanion(MenuItem menuItem) {
        if (this.WakelockPlusApi <= 0) {
            return false;
        }
        for (Fragment fragment : this.ToggleMessage.ColorUtilsCompanion()) {
            if (fragment != null && fragment.performOptionsItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    final boolean ColorUtils(MenuItem menuItem) {
        if (this.WakelockPlusApi <= 0) {
            return false;
        }
        for (Fragment fragment : this.ToggleMessage.ColorUtilsCompanion()) {
            if (fragment != null && fragment.performContextItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    final void ColorUtils(Menu menu) {
        if (this.WakelockPlusApi <= 0) {
            return;
        }
        for (Fragment fragment : this.ToggleMessage.ColorUtilsCompanion()) {
            if (fragment != null) {
                fragment.performOptionsMenuClosed(menu);
            }
        }
    }

    private void CoroutineDebuggingKt(Fragment fragment) {
        if (fragment != null) {
            FragmentStateManager fragmentStateManager = this.ToggleMessage.IsEnabledMessage.get(fragment.mWho);
            if (!fragment.equals(fragmentStateManager != null ? fragmentStateManager.ColorUtils : null) || (fragment.mHost != null && fragment.mFragmentManager != this)) {
                StringBuilder sb = new StringBuilder("Fragment ");
                sb.append(fragment);
                sb.append(" is not an active fragment of FragmentManager ");
                sb.append(this);
                throw new IllegalArgumentException(sb.toString());
            }
        }
        Fragment fragment2 = this.ICustomTabsService;
        this.ICustomTabsService = fragment;
        ArtificialStackFrames(fragment2);
        ArtificialStackFrames(this.ICustomTabsService);
    }

    private void ArtificialStackFrames(Fragment fragment) {
        if (fragment != null) {
            FragmentStateManager fragmentStateManager = this.ToggleMessage.IsEnabledMessage.get(fragment.mWho);
            if (fragment.equals(fragmentStateManager != null ? fragmentStateManager.ColorUtils : null)) {
                fragment.performPrimaryNavigationFragmentChanged();
            }
        }
    }

    final void ArtificialStackFrames() {
        IsEnabledMessageCompanion();
        ArtificialStackFrames(this.ICustomTabsService);
    }

    private void IsEnabledMessageCompanion(Fragment fragment, Lifecycle.State state) {
        FragmentStateManager fragmentStateManager = this.ToggleMessage.IsEnabledMessage.get(fragment.mWho);
        if (!fragment.equals(fragmentStateManager != null ? fragmentStateManager.ColorUtils : null) || (fragment.mHost != null && fragment.mFragmentManager != this)) {
            StringBuilder sb = new StringBuilder("Fragment ");
            sb.append(fragment);
            sb.append(" is not an active fragment of FragmentManager ");
            sb.append(this);
            throw new IllegalArgumentException(sb.toString());
        }
        fragment.mMaxState = state;
    }

    public final FragmentFactory _BOUNDARY() {
        FragmentManager fragmentManager = this;
        while (true) {
            FragmentFactory fragmentFactory = fragmentManager.IPostMessageService;
            if (fragmentFactory != null) {
                return fragmentFactory;
            }
            Fragment fragment = fragmentManager.ICustomTabsCallback;
            if (fragment == null) {
                return fragmentManager.IEngagementSignalsCallback_Parcel;
            }
            fragmentManager = fragment.mFragmentManager;
        }
    }

    final SpecialEffectsControllerFactory ICustomTabsCallbackStub() {
        FragmentManager fragmentManager = this;
        while (true) {
            SpecialEffectsControllerFactory specialEffectsControllerFactory = fragmentManager.ITrustedWebActivityCallbackStub;
            if (specialEffectsControllerFactory != null) {
                return specialEffectsControllerFactory;
            }
            Fragment fragment = fragmentManager.ICustomTabsCallback;
            if (fragment == null) {
                return fragmentManager.IEngagementSignalsCallbackDefault;
            }
            fragmentManager = fragment.mFragmentManager;
        }
    }

    final void FlutterError(Fragment fragment) {
        Iterator<FragmentOnAttachListener> it = this._BOUNDARY.iterator();
        while (it.hasNext()) {
            it.next().onAttachFragment(this, fragment);
        }
    }

    final void ToggleMessageCompanion() {
        for (Fragment fragment : this.ToggleMessage.FlutterError()) {
            if (fragment != null) {
                fragment.onHiddenChanged(fragment.isHidden());
                fragment.mChildFragmentManager.ToggleMessageCompanion();
            }
        }
    }

    static boolean IsEnabledMessage(Fragment fragment) {
        if (!fragment.mHasMenu || !fragment.mMenuVisible) {
            boolean zIsEnabledMessage = false;
            for (Fragment fragment2 : fragment.mChildFragmentManager.ToggleMessage.FlutterError()) {
                if (fragment2 != null) {
                    zIsEnabledMessage = IsEnabledMessage(fragment2);
                }
                if (zIsEnabledMessage) {
                }
            }
            return false;
        }
        return true;
    }

    final boolean ColorUtils() {
        Fragment fragment = this.ICustomTabsCallback;
        if (fragment == null) {
            return true;
        }
        return fragment.isAdded() && this.ICustomTabsCallback.getParentFragmentManager().ColorUtils();
    }

    /* JADX INFO: loaded from: classes2.dex */
    public class PopBackStackState implements OpGenerator {
        final int FlutterError;
        final int IsEnabledMessage;
        final String IsEnabledMessageCompanion;

        public PopBackStackState(String str, int i, int i2) {
            this.IsEnabledMessageCompanion = str;
            this.FlutterError = i;
            this.IsEnabledMessage = i2;
        }

        @Override // androidx.fragment.app.FragmentManager.OpGenerator
        public final boolean IsEnabledMessage(ArrayList<BackStackRecord> arrayList, ArrayList<Boolean> arrayList2) {
            if (FragmentManager.this.ICustomTabsService == null || this.FlutterError >= 0 || this.IsEnabledMessageCompanion != null || !FragmentManager.this.ICustomTabsService.getChildFragmentManager().IsEnabledMessageCompanion(-1, 0)) {
                return FragmentManager.this.ColorUtilsCompanion(arrayList, arrayList2, this.IsEnabledMessageCompanion, this.FlutterError, this.IsEnabledMessage);
            }
            return false;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public class RestoreBackStackState implements OpGenerator {
        private final String IsEnabledMessageCompanion;

        public RestoreBackStackState(String str) {
            this.IsEnabledMessageCompanion = str;
        }

        @Override // androidx.fragment.app.FragmentManager.OpGenerator
        public final boolean IsEnabledMessage(ArrayList<BackStackRecord> arrayList, ArrayList<Boolean> arrayList2) {
            return FragmentManager.this.IsEnabledMessageCompanion(arrayList, arrayList2, this.IsEnabledMessageCompanion);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public class SaveBackStackState implements OpGenerator {
        private final String IsEnabledMessage;

        public SaveBackStackState(String str) {
            this.IsEnabledMessage = str;
        }

        @Override // androidx.fragment.app.FragmentManager.OpGenerator
        public final boolean IsEnabledMessage(ArrayList<BackStackRecord> arrayList, ArrayList<Boolean> arrayList2) {
            return FragmentManager.this.IsEnabledMessage(arrayList, arrayList2, this.IsEnabledMessage);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    class PrepareBackStackTransitionState implements OpGenerator {
        PrepareBackStackTransitionState() {
        }

        @Override // androidx.fragment.app.FragmentManager.OpGenerator
        public final boolean IsEnabledMessage(ArrayList<BackStackRecord> arrayList, ArrayList<Boolean> arrayList2) {
            FragmentManager fragmentManager = FragmentManager.this;
            ArrayList<BackStackRecord> arrayList3 = fragmentManager.IsEnabledMessage;
            BackStackRecord backStackRecord = arrayList3.get(arrayList3.size() - 1);
            fragmentManager.IEngagementSignalsCallback = backStackRecord;
            for (FragmentTransaction.Op op : backStackRecord.WakelockPlusApiCodec) {
                if (op.IsEnabledMessageCompanion != null) {
                    op.IsEnabledMessageCompanion.mTransitioning = true;
                }
            }
            boolean zColorUtilsCompanion = fragmentManager.ColorUtilsCompanion(arrayList, arrayList2, null, -1, 0);
            FragmentManager.this.ToggleMessageCompanion = true;
            if (!FragmentManager.this.ColorUtilsCompanion.isEmpty() && arrayList.size() > 0) {
                boolean zBooleanValue = arrayList2.get(arrayList.size() - 1).booleanValue();
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                Iterator<BackStackRecord> it = arrayList.iterator();
                while (it.hasNext()) {
                    linkedHashSet.addAll(FragmentManager.ColorUtils(it.next()));
                }
                for (OnBackStackChangedListener onBackStackChangedListener : FragmentManager.this.ColorUtilsCompanion) {
                    Iterator it2 = linkedHashSet.iterator();
                    while (it2.hasNext()) {
                        onBackStackChangedListener.IsEnabledMessage((Fragment) it2.next(), zBooleanValue);
                    }
                }
            }
            return zColorUtilsCompanion;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static class LaunchedFragmentInfo implements Parcelable {
        public static final Parcelable.Creator<LaunchedFragmentInfo> CREATOR = new Parcelable.Creator<LaunchedFragmentInfo>() { // from class: androidx.fragment.app.FragmentManager.LaunchedFragmentInfo.1
            AnonymousClass1() {
            }

            @Override // android.os.Parcelable.Creator
            public /* synthetic */ LaunchedFragmentInfo createFromParcel(Parcel parcel) {
                return new LaunchedFragmentInfo(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public /* bridge */ /* synthetic */ LaunchedFragmentInfo[] newArray(int i) {
                return new LaunchedFragmentInfo[i];
            }
        };
        int mRequestCode;
        String mWho;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        LaunchedFragmentInfo(String str, int i) {
            this.mWho = str;
            this.mRequestCode = i;
        }

        LaunchedFragmentInfo(Parcel parcel) {
            this.mWho = parcel.readString();
            this.mRequestCode = parcel.readInt();
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.mWho);
            parcel.writeInt(this.mRequestCode);
        }

        /* JADX INFO: renamed from: androidx.fragment.app.FragmentManager$LaunchedFragmentInfo$1 */
        class AnonymousClass1 implements Parcelable.Creator<LaunchedFragmentInfo> {
            AnonymousClass1() {
            }

            @Override // android.os.Parcelable.Creator
            public /* synthetic */ LaunchedFragmentInfo createFromParcel(Parcel parcel) {
                return new LaunchedFragmentInfo(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public /* bridge */ /* synthetic */ LaunchedFragmentInfo[] newArray(int i) {
                return new LaunchedFragmentInfo[i];
            }
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static class FragmentIntentSenderContract extends ActivityResultContract<IntentSenderRequest, ActivityResult> {
        FragmentIntentSenderContract() {
        }

        @Override // androidx.view.result.contract.ActivityResultContract
        public final /* synthetic */ Intent ColorUtilsCompanion(Context context, IntentSenderRequest intentSenderRequest) {
            Bundle bundleExtra;
            IntentSenderRequest intentSenderRequest2 = intentSenderRequest;
            Intent intent = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST");
            Intent fillInIntent = intentSenderRequest2.getFillInIntent();
            if (fillInIntent != null && (bundleExtra = fillInIntent.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) != null) {
                intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundleExtra);
                fillInIntent.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                if (fillInIntent.getBooleanExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", false)) {
                    IntentSenderRequest.Builder builder = new IntentSenderRequest.Builder(intentSenderRequest2.getIntentSender());
                    builder.IsEnabledMessage = null;
                    int flagsValues = intentSenderRequest2.getFlagsValues();
                    int flagsMask = intentSenderRequest2.getFlagsMask();
                    builder.ColorUtilsCompanion = flagsValues;
                    builder.FlutterError = flagsMask;
                    intentSenderRequest2 = new IntentSenderRequest(builder.ColorUtils, builder.IsEnabledMessage, builder.FlutterError, builder.ColorUtilsCompanion);
                }
            }
            intent.putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", intentSenderRequest2);
            FragmentManager.FlutterError(2);
            return intent;
        }

        @Override // androidx.view.result.contract.ActivityResultContract
        public final /* synthetic */ ActivityResult ColorUtils(int i, Intent intent) {
            return new ActivityResult(i, intent);
        }
    }

    private void IEngagementSignalsCallbackDefault() {
        if (this.ICustomTabsCallbackStub || this.ICustomTabsCallbackStubProxy) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    class ClearBackStackState implements OpGenerator {
        private final String IsEnabledMessage;
        final /* synthetic */ FragmentManager IsEnabledMessageCompanion;

        @Override // androidx.fragment.app.FragmentManager.OpGenerator
        public final boolean IsEnabledMessage(ArrayList<BackStackRecord> arrayList, ArrayList<Boolean> arrayList2) {
            FragmentManager fragmentManager = this.IsEnabledMessageCompanion;
            String str = this.IsEnabledMessage;
            if (fragmentManager.IsEnabledMessageCompanion(arrayList, arrayList2, str)) {
                return fragmentManager.ColorUtilsCompanion(arrayList, arrayList2, str, -1, 1);
            }
            return false;
        }
    }

    static Fragment IsEnabledMessage(View view) {
        while (view != null) {
            Object tag = view.getTag(R.id.IsEnabledMessageCompanion);
            Fragment fragment = tag instanceof Fragment ? (Fragment) tag : null;
            if (fragment != null) {
                return fragment;
            }
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        return null;
    }

    final void ColorUtilsCompanion() {
        this.ICustomTabsCallbackStub = false;
        this.ICustomTabsCallbackStubProxy = false;
        this._CREATION.IsEnabledMessageCompanion = false;
        ColorUtils(4);
    }

    final void ToggleMessage() {
        this.ICustomTabsCallbackStub = false;
        this.ICustomTabsCallbackStubProxy = false;
        this._CREATION.IsEnabledMessageCompanion = false;
        ColorUtils(0);
    }

    final void WakelockPlusApi() {
        this.ICustomTabsCallbackStub = false;
        this.ICustomTabsCallbackStubProxy = false;
        this._CREATION.IsEnabledMessageCompanion = false;
        ColorUtils(1);
    }

    final void WakelockPlusApiCompanionExternalSyntheticLambda1() {
        this.ICustomTabsCallbackStub = false;
        this.ICustomTabsCallbackStubProxy = false;
        this._CREATION.IsEnabledMessageCompanion = false;
        ColorUtils(7);
    }

    final void WakelockPlusApiCodec() {
        this.ICustomTabsCallbackStub = false;
        this.ICustomTabsCallbackStubProxy = false;
        this._CREATION.IsEnabledMessageCompanion = false;
        ColorUtils(5);
    }

    final void WakelockPlusApiCompanionExternalSyntheticLambda0() {
        this.ICustomTabsCallbackStubProxy = true;
        this._CREATION.IsEnabledMessageCompanion = true;
        ColorUtils(4);
    }

    final void ICustomTabsServiceDefault() {
        if (this.WakelockPlusApiCodec == null) {
            return;
        }
        this.ICustomTabsCallbackStub = false;
        this.ICustomTabsCallbackStubProxy = false;
        this._CREATION.IsEnabledMessageCompanion = false;
        for (Fragment fragment : this.ToggleMessage.ColorUtilsCompanion()) {
            if (fragment != null) {
                fragment.noteStateNotSaved();
            }
        }
    }

    final void IsEnabledMessageCompanion(FragmentStateManager fragmentStateManager) {
        Fragment fragment = fragmentStateManager.ColorUtils;
        if (fragment.mDeferStart) {
            if (this.IPostMessageServiceDefault) {
                this.IEngagementSignalsCallbackStub = true;
            } else {
                fragment.mDeferStart = false;
                fragmentStateManager.ColorUtils();
            }
        }
    }

    public final boolean ICustomTabsCallbackStubProxy() {
        return this.ICustomTabsCallbackStub || this.ICustomTabsCallbackStubProxy;
    }

    final boolean IsEnabledMessageCompanion(int i) {
        return this.WakelockPlusApi > 0;
    }

    public final boolean ICustomTabsService() {
        return this.WakelockPlusApiCompanion;
    }

    final LayoutInflater.Factory2 ICustomTabsCallback_Parcel() {
        return this.WakelockPlusApiCompanionExternalSyntheticLambda1;
    }

    public final FragmentHostCallback<?> ICustomTabsCallbackDefault() {
        return this.WakelockPlusApiCodec;
    }
}
