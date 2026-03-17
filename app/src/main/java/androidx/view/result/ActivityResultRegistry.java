package androidx.view.result;

import android.content.Intent;
import android.os.Bundle;
import androidx.core.app.ActivityOptionsCompat;
import androidx.core.os.BundleCompat;
import androidx.view.Lifecycle;
import androidx.view.LifecycleEventObserver;
import androidx.view.LifecycleOwner;
import androidx.view.result.contract.ActivityResultContract;
import com.appsamurai.storyly.exoplayer2.common.C;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.random.Random;
import kotlin.sequences.SequencesKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\b\b&\u0018\u0000 +2\u00020\u0001:\u0003,+-B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00028\u0000¢\u0006\u0004\b\t\u0010\nJ'\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\t\u0010\rJI\u0010\u0013\u001a\u00020\u0012\"\u0004\b\u0000\u0010\u000e\"\u0004\b\u0001\u0010\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000f2\u0006\u0010\f\u001a\u00028\u00002\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H&¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0013\u001a\u00020\u00122\b\u0010\u0006\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0013\u0010\u0016J\u0015\u0010\t\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u0015¢\u0006\u0004\b\t\u0010\u0016JI\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u0019\"\u0004\b\u0000\u0010\u000e\"\u0004\b\u0001\u0010\u00042\u0006\u0010\u0006\u001a\u00020\u00172\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000f2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00010\u0018¢\u0006\u0004\b\u001a\u0010\u001bJQ\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0019\"\u0004\b\u0000\u0010\u000e\"\u0004\b\u0001\u0010\u00042\u0006\u0010\u0006\u001a\u00020\u00172\u0006\u0010\u0007\u001a\u00020\u001c2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00010\u0018¢\u0006\u0004\b\u0013\u0010\u001dJ\u0017\u0010\t\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\t\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u0017H\u0000¢\u0006\u0004\b\u001f\u0010\u001eR$\u0010\u001f\u001a\u0012\u0012\u0004\u0012\u00020\u0017\u0012\b\u0012\u0006\u0012\u0002\b\u00030!0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\"R \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020#0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\"R \u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00050 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010\"R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00170%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010&R\"\u0010$\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u00010 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\"R\u0014\u0010)\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R \u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00170 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010\""}, d2 = {"Landroidx/activity/result/ActivityResultRegistry;", "", "<init>", "()V", "O", "", "p0", "p1", "", "IsEnabledMessage", "(ILjava/lang/Object;)Z", "Landroid/content/Intent;", "p2", "(IILandroid/content/Intent;)Z", "I", "Landroidx/activity/result/contract/ActivityResultContract;", "Landroidx/core/app/ActivityOptionsCompat;", "p3", "", "ColorUtils", "(ILandroidx/activity/result/contract/ActivityResultContract;Ljava/lang/Object;Landroidx/core/app/ActivityOptionsCompat;)V", "Landroid/os/Bundle;", "(Landroid/os/Bundle;)V", "", "Landroidx/activity/result/ActivityResultCallback;", "Landroidx/activity/result/ActivityResultLauncher;", "IsEnabledMessageCompanion", "(Ljava/lang/String;Landroidx/activity/result/contract/ActivityResultContract;Landroidx/activity/result/ActivityResultCallback;)Landroidx/activity/result/ActivityResultLauncher;", "Landroidx/lifecycle/LifecycleOwner;", "(Ljava/lang/String;Landroidx/lifecycle/LifecycleOwner;Landroidx/activity/result/contract/ActivityResultContract;Landroidx/activity/result/ActivityResultCallback;)Landroidx/activity/result/ActivityResultLauncher;", "(Ljava/lang/String;)V", "ColorUtilsCompanion", "", "Landroidx/activity/result/ActivityResultRegistry$CallbackAndContract;", "Ljava/util/Map;", "Landroidx/activity/result/ActivityResultRegistry$LifecycleContainer;", "FlutterError", "", "Ljava/util/List;", "Messages_gKt", "Landroid/os/Bundle;", "ToggleMessage", "WakelockPlusApi", "Companion", "CallbackAndContract", "LifecycleContainer"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class ActivityResultRegistry {
    private static final Companion Companion = new Companion(null);

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final Map<Integer, String> WakelockPlusApi = new LinkedHashMap();

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Map<String, Integer> ColorUtils = new LinkedHashMap();

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Map<String, LifecycleContainer> IsEnabledMessage = new LinkedHashMap();
    private final List<String> IsEnabledMessageCompanion = new ArrayList();
    private final transient Map<String, CallbackAndContract<?>> ColorUtilsCompanion = new LinkedHashMap();

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Map<String, Object> FlutterError = new LinkedHashMap();

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final Bundle ToggleMessage = new Bundle();

    public abstract <I, O> void ColorUtils(int p0, ActivityResultContract<I, O> p1, I p2, ActivityOptionsCompat p3);

    public final <I, O> ActivityResultLauncher<I> ColorUtils(final String p0, LifecycleOwner p1, final ActivityResultContract<I, O> p2, final ActivityResultCallback<O> p3) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        Intrinsics.checkNotNullParameter(p3, "");
        Lifecycle lifecycle = p1.getLifecycle();
        if (!(!lifecycle.getState().isAtLeast(Lifecycle.State.STARTED))) {
            StringBuilder sb = new StringBuilder("LifecycleOwner ");
            sb.append(p1);
            sb.append(" is attempting to register while current state is ");
            sb.append(lifecycle.getState());
            sb.append(". LifecycleOwners must call register before they are STARTED.");
            throw new IllegalStateException(sb.toString().toString());
        }
        IsEnabledMessage(p0);
        LifecycleContainer lifecycleContainer = this.IsEnabledMessage.get(p0);
        if (lifecycleContainer == null) {
            lifecycleContainer = new LifecycleContainer(lifecycle);
        }
        LifecycleEventObserver lifecycleEventObserver = new LifecycleEventObserver() { // from class: androidx.activity.result.ActivityResultRegistry$$ExternalSyntheticLambda0
            @Override // androidx.view.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                ActivityResultRegistry.ColorUtils(this.FlutterError, p0, p3, p2, lifecycleOwner, event);
            }
        };
        Intrinsics.checkNotNullParameter(lifecycleEventObserver, "");
        lifecycleContainer.IsEnabledMessage.addObserver(lifecycleEventObserver);
        lifecycleContainer.FlutterError.add(lifecycleEventObserver);
        this.IsEnabledMessage.put(p0, lifecycleContainer);
        return new ActivityResultLauncher<I>() { // from class: androidx.activity.result.ActivityResultRegistry$register$2
            @Override // androidx.view.result.ActivityResultLauncher
            public final void ColorUtils(I p02, ActivityOptionsCompat p12) throws Exception {
                Object obj = this.ColorUtilsCompanion.ColorUtils.get(p0);
                Object obj2 = p2;
                if (obj != null) {
                    int iIntValue = ((Number) obj).intValue();
                    this.ColorUtilsCompanion.IsEnabledMessageCompanion.add(p0);
                    try {
                        this.ColorUtilsCompanion.ColorUtils(iIntValue, (ActivityResultContract) p2, (Object) p02, p12);
                        return;
                    } catch (Exception e) {
                        this.ColorUtilsCompanion.IsEnabledMessageCompanion.remove(p0);
                        throw e;
                    }
                }
                StringBuilder sb2 = new StringBuilder("Attempting to launch an unregistered ActivityResultLauncher with contract ");
                sb2.append(obj2);
                sb2.append(" and input ");
                sb2.append(p02);
                sb2.append(". You must ensure the ActivityResultLauncher is registered before calling launch().");
                throw new IllegalStateException(sb2.toString().toString());
            }

            @Override // androidx.view.result.ActivityResultLauncher
            public final void ColorUtils() {
                this.ColorUtilsCompanion.ColorUtilsCompanion(p0);
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <I, O> ActivityResultLauncher<I> IsEnabledMessageCompanion(final String p0, final ActivityResultContract<I, O> p1, ActivityResultCallback<O> p2) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        IsEnabledMessage(p0);
        this.ColorUtilsCompanion.put(p0, new CallbackAndContract<>(p2, p1));
        if (this.FlutterError.containsKey(p0)) {
            Object obj = this.FlutterError.get(p0);
            this.FlutterError.remove(p0);
            p2.onActivityResult(obj);
        }
        ActivityResult activityResult = (ActivityResult) BundleCompat.IsEnabledMessageCompanion(this.ToggleMessage, p0, ActivityResult.class);
        if (activityResult != null) {
            this.ToggleMessage.remove(p0);
            p2.onActivityResult(p1.ColorUtils(activityResult.getResultCode(), activityResult.getData()));
        }
        return new ActivityResultLauncher<I>() { // from class: androidx.activity.result.ActivityResultRegistry$register$3
            @Override // androidx.view.result.ActivityResultLauncher
            public final void ColorUtils(I p02, ActivityOptionsCompat p12) throws Exception {
                Object obj2 = this.ColorUtils.ColorUtils.get(p0);
                Object obj3 = p1;
                if (obj2 != null) {
                    int iIntValue = ((Number) obj2).intValue();
                    this.ColorUtils.IsEnabledMessageCompanion.add(p0);
                    try {
                        this.ColorUtils.ColorUtils(iIntValue, (ActivityResultContract) p1, (Object) p02, p12);
                        return;
                    } catch (Exception e) {
                        this.ColorUtils.IsEnabledMessageCompanion.remove(p0);
                        throw e;
                    }
                }
                StringBuilder sb = new StringBuilder("Attempting to launch an unregistered ActivityResultLauncher with contract ");
                sb.append(obj3);
                sb.append(" and input ");
                sb.append(p02);
                sb.append(". You must ensure the ActivityResultLauncher is registered before calling launch().");
                throw new IllegalStateException(sb.toString().toString());
            }

            @Override // androidx.view.result.ActivityResultLauncher
            public final void ColorUtils() {
                this.ColorUtils.ColorUtilsCompanion(p0);
            }
        };
    }

    public final void ColorUtilsCompanion(String p0) {
        Integer numRemove;
        Intrinsics.checkNotNullParameter(p0, "");
        if (!this.IsEnabledMessageCompanion.contains(p0) && (numRemove = this.ColorUtils.remove(p0)) != null) {
            this.WakelockPlusApi.remove(numRemove);
        }
        this.ColorUtilsCompanion.remove(p0);
        if (this.FlutterError.containsKey(p0)) {
            this.FlutterError.get(p0);
            this.FlutterError.remove(p0);
        }
        if (this.ToggleMessage.containsKey(p0)) {
            this.ToggleMessage.remove(p0);
        }
        LifecycleContainer lifecycleContainer = this.IsEnabledMessage.get(p0);
        if (lifecycleContainer != null) {
            lifecycleContainer.ColorUtils();
            this.IsEnabledMessage.remove(p0);
        }
    }

    public final void IsEnabledMessage(Bundle p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        p0.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(this.ColorUtils.values()));
        p0.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(this.ColorUtils.keySet()));
        p0.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(this.IsEnabledMessageCompanion));
        p0.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", new Bundle(this.ToggleMessage));
    }

    public final void ColorUtils(Bundle p0) {
        if (p0 == null) {
            return;
        }
        ArrayList<Integer> integerArrayList = p0.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
        ArrayList<String> stringArrayList = p0.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
        if (stringArrayList == null || integerArrayList == null) {
            return;
        }
        ArrayList<String> stringArrayList2 = p0.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
        if (stringArrayList2 != null) {
            this.IsEnabledMessageCompanion.addAll(stringArrayList2);
        }
        Bundle bundle = p0.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT");
        if (bundle != null) {
            this.ToggleMessage.putAll(bundle);
        }
        int size = stringArrayList.size();
        for (int i = 0; i < size; i++) {
            String str = stringArrayList.get(i);
            if (this.ColorUtils.containsKey(str)) {
                Integer numRemove = this.ColorUtils.remove(str);
                if (!this.ToggleMessage.containsKey(str)) {
                    TypeIntrinsics.asMutableMap(this.WakelockPlusApi).remove(numRemove);
                }
            }
            Integer num = integerArrayList.get(i);
            Intrinsics.checkNotNullExpressionValue(num, "");
            int iIntValue = num.intValue();
            String str2 = stringArrayList.get(i);
            Intrinsics.checkNotNullExpressionValue(str2, "");
            String str3 = str2;
            this.WakelockPlusApi.put(Integer.valueOf(iIntValue), str3);
            this.ColorUtils.put(str3, Integer.valueOf(iIntValue));
        }
    }

    public final boolean IsEnabledMessage(int p0, int p1, Intent p2) {
        String str = this.WakelockPlusApi.get(Integer.valueOf(p0));
        if (str == null) {
            return false;
        }
        CallbackAndContract<?> callbackAndContract = this.ColorUtilsCompanion.get(str);
        if ((callbackAndContract != null ? callbackAndContract.IsEnabledMessageCompanion() : null) != null && this.IsEnabledMessageCompanion.contains(str)) {
            callbackAndContract.IsEnabledMessageCompanion().onActivityResult(callbackAndContract.ColorUtilsCompanion().ColorUtils(p1, p2));
            this.IsEnabledMessageCompanion.remove(str);
            return true;
        }
        this.FlutterError.remove(str);
        this.ToggleMessage.putParcelable(str, new ActivityResult(p1, p2));
        return true;
    }

    public final <O> boolean IsEnabledMessage(int p0, O p1) {
        String str = this.WakelockPlusApi.get(Integer.valueOf(p0));
        if (str == null) {
            return false;
        }
        CallbackAndContract<?> callbackAndContract = this.ColorUtilsCompanion.get(str);
        if ((callbackAndContract != null ? callbackAndContract.IsEnabledMessageCompanion() : null) == null) {
            this.ToggleMessage.remove(str);
            this.FlutterError.put(str, p1);
            return true;
        }
        ActivityResultCallback<?> activityResultCallbackIsEnabledMessageCompanion = callbackAndContract.IsEnabledMessageCompanion();
        Intrinsics.checkNotNull(activityResultCallbackIsEnabledMessageCompanion, "");
        if (!this.IsEnabledMessageCompanion.remove(str)) {
            return true;
        }
        activityResultCallbackIsEnabledMessageCompanion.onActivityResult(p1);
        return true;
    }

    private final void IsEnabledMessage(String p0) {
        if (this.ColorUtils.get(p0) != null) {
            return;
        }
        for (Number number : SequencesKt.generateSequence(new Function0<Integer>() { // from class: androidx.activity.result.ActivityResultRegistry$generateRandomNumber$1
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
            public final Integer invoke() {
                return Integer.valueOf(Random.INSTANCE.nextInt(2147418112) + C.DEFAULT_BUFFER_SEGMENT_SIZE);
            }
        })) {
            if (!this.WakelockPlusApi.containsKey(Integer.valueOf(number.intValue()))) {
                int iIntValue = number.intValue();
                this.WakelockPlusApi.put(Integer.valueOf(iIntValue), p0);
                this.ColorUtils.put(p0, Integer.valueOf(iIntValue));
                return;
            }
        }
        throw new NoSuchElementException("Sequence contains no element matching the predicate.");
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B'\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0010\u0010\u0006\u001a\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0007¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR$\u0010\t\u001a\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00028\u00000\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\t\u0010\u0010"}, d2 = {"Landroidx/activity/result/ActivityResultRegistry$CallbackAndContract;", "O", "", "Landroidx/activity/result/ActivityResultCallback;", "p0", "Landroidx/activity/result/contract/ActivityResultContract;", "p1", "<init>", "(Landroidx/activity/result/ActivityResultCallback;Landroidx/activity/result/contract/ActivityResultContract;)V", "ColorUtilsCompanion", "Landroidx/activity/result/ActivityResultCallback;", "IsEnabledMessageCompanion", "()Landroidx/activity/result/ActivityResultCallback;", "FlutterError", "IsEnabledMessage", "Landroidx/activity/result/contract/ActivityResultContract;", "()Landroidx/activity/result/contract/ActivityResultContract;"}, k = 1, mv = {1, 8, 0}, xi = 48)
    static final class CallbackAndContract<O> {

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final ActivityResultCallback<O> FlutterError;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final ActivityResultContract<?, O> ColorUtilsCompanion;

        public CallbackAndContract(ActivityResultCallback<O> activityResultCallback, ActivityResultContract<?, O> activityResultContract) {
            Intrinsics.checkNotNullParameter(activityResultCallback, "");
            Intrinsics.checkNotNullParameter(activityResultContract, "");
            this.FlutterError = activityResultCallback;
            this.ColorUtilsCompanion = activityResultContract;
        }

        public final ActivityResultContract<?, O> ColorUtilsCompanion() {
            return this.ColorUtilsCompanion;
        }

        public final ActivityResultCallback<O> IsEnabledMessageCompanion() {
            return this.FlutterError;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\n\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u0007\u0010\tR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e"}, d2 = {"Landroidx/activity/result/ActivityResultRegistry$LifecycleContainer;", "", "Landroidx/lifecycle/Lifecycle;", "p0", "<init>", "(Landroidx/lifecycle/Lifecycle;)V", "", "ColorUtils", "()V", "Landroidx/lifecycle/Lifecycle;", "IsEnabledMessage", "", "Landroidx/lifecycle/LifecycleEventObserver;", "ColorUtilsCompanion", "Ljava/util/List;", "FlutterError"}, k = 1, mv = {1, 8, 0}, xi = 48)
    static final class LifecycleContainer {

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        final Lifecycle IsEnabledMessage;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        final List<LifecycleEventObserver> FlutterError;

        public LifecycleContainer(Lifecycle lifecycle) {
            Intrinsics.checkNotNullParameter(lifecycle, "");
            this.IsEnabledMessage = lifecycle;
            this.FlutterError = new ArrayList();
        }

        public final void ColorUtils() {
            Iterator<T> it = this.FlutterError.iterator();
            while (it.hasNext()) {
                this.IsEnabledMessage.removeObserver((LifecycleEventObserver) it.next());
            }
            this.FlutterError.clear();
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/activity/result/ActivityResultRegistry$Companion;", "", "<init>", "()V"}, k = 1, mv = {1, 8, 0}, xi = 48)
    static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static /* synthetic */ void ColorUtils(ActivityResultRegistry activityResultRegistry, String str, ActivityResultCallback activityResultCallback, ActivityResultContract activityResultContract, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(activityResultRegistry, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(activityResultCallback, "");
        Intrinsics.checkNotNullParameter(activityResultContract, "");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "");
        Intrinsics.checkNotNullParameter(event, "");
        if (Lifecycle.Event.ON_START != event) {
            if (Lifecycle.Event.ON_STOP == event) {
                activityResultRegistry.ColorUtilsCompanion.remove(str);
                return;
            } else {
                if (Lifecycle.Event.ON_DESTROY == event) {
                    activityResultRegistry.ColorUtilsCompanion(str);
                    return;
                }
                return;
            }
        }
        activityResultRegistry.ColorUtilsCompanion.put(str, new CallbackAndContract<>(activityResultCallback, activityResultContract));
        if (activityResultRegistry.FlutterError.containsKey(str)) {
            Object obj = activityResultRegistry.FlutterError.get(str);
            activityResultRegistry.FlutterError.remove(str);
            activityResultCallback.onActivityResult(obj);
        }
        ActivityResult activityResult = (ActivityResult) BundleCompat.IsEnabledMessageCompanion(activityResultRegistry.ToggleMessage, str, ActivityResult.class);
        if (activityResult != null) {
            activityResultRegistry.ToggleMessage.remove(str);
            activityResultCallback.onActivityResult(activityResultContract.ColorUtils(activityResult.getResultCode(), activityResult.getData()));
        }
    }
}
