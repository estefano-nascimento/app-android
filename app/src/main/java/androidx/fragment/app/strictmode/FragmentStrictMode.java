package androidx.fragment.app.strictmode;

import android.os.Handler;
import android.os.Looper;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u0003 !\"B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\f\u0010\u000fJ!\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\u0010H\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\f\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0015\u0010\u0014J\u0017\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0011\u0010\u0014J'\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\f\u0010\u0018J\u001f\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0019H\u0007¢\u0006\u0004\b\u0015\u0010\u001aJ\u001f\u0010\u0007\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0007\u0010\u0012J'\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u0011\u0010\u0018J\u001f\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u0013\u0010\u001cJ7\u0010\u0013\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u00062\u000e\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u001d2\u000e\u0010\u0017\u001a\n\u0012\u0006\b\u0001\u0012\u00020\t0\u001dH\u0002¢\u0006\u0004\b\u0013\u0010\u001eR\u0016\u0010\f\u001a\u00020\u00068\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0011\u0010\u001f"}, d2 = {"Landroidx/fragment/app/strictmode/FragmentStrictMode;", "", "<init>", "()V", "Landroidx/fragment/app/Fragment;", "p0", "Landroidx/fragment/app/strictmode/FragmentStrictMode$Policy;", "ColorUtilsCompanion", "(Landroidx/fragment/app/Fragment;)Landroidx/fragment/app/strictmode/FragmentStrictMode$Policy;", "Landroidx/fragment/app/strictmode/Violation;", "p1", "", "IsEnabledMessageCompanion", "(Landroidx/fragment/app/strictmode/FragmentStrictMode$Policy;Landroidx/fragment/app/strictmode/Violation;)V", "", "(Landroidx/fragment/app/Fragment;Ljava/lang/String;)V", "Landroid/view/ViewGroup;", "IsEnabledMessage", "(Landroidx/fragment/app/Fragment;Landroid/view/ViewGroup;)V", "ColorUtils", "(Landroidx/fragment/app/Fragment;)V", "FlutterError", "", "p2", "(Landroidx/fragment/app/Fragment;Landroidx/fragment/app/Fragment;I)V", "", "(Landroidx/fragment/app/Fragment;Z)V", "Ljava/lang/Runnable;", "(Landroidx/fragment/app/Fragment;Ljava/lang/Runnable;)V", "Ljava/lang/Class;", "(Landroidx/fragment/app/strictmode/FragmentStrictMode$Policy;Ljava/lang/Class;Ljava/lang/Class;)Z", "Landroidx/fragment/app/strictmode/FragmentStrictMode$Policy;", "Flag", "OnViolationListener", "Policy"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class FragmentStrictMode {
    public static final FragmentStrictMode INSTANCE = new FragmentStrictMode();

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public static Policy IsEnabledMessageCompanion = Policy.FlutterError;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f"}, d2 = {"Landroidx/fragment/app/strictmode/FragmentStrictMode$Flag;", "", "<init>", "(Ljava/lang/String;I)V", "ToggleMessage", "ToggleMessageCompanion", "ColorUtilsCompanion", "IsEnabledMessageCompanion", "Messages_gKt", "ColorUtils", "IsEnabledMessage", "FlutterError", "WakelockPlusApiCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public enum Flag {
        PENALTY_LOG,
        PENALTY_DEATH,
        DETECT_FRAGMENT_REUSE,
        DETECT_FRAGMENT_TAG_USAGE,
        DETECT_WRONG_NESTED_HIERARCHY,
        DETECT_RETAIN_INSTANCE_USAGE,
        DETECT_SET_USER_VISIBLE_HINT,
        DETECT_TARGET_FRAGMENT_USAGE,
        DETECT_WRONG_FRAGMENT_CONTAINER
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001À\u0006\u0001"}, d2 = {"Landroidx/fragment/app/strictmode/FragmentStrictMode$OnViolationListener;", ""}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface OnViolationListener {
    }

    private FragmentStrictMode() {
    }

    private static Policy ColorUtilsCompanion(Fragment p0) {
        while (p0 != null) {
            if (p0.isAdded()) {
                FragmentManager parentFragmentManager = p0.getParentFragmentManager();
                Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "");
                if (parentFragmentManager.ICustomTabsCallback_Parcel != null) {
                    Policy policy = parentFragmentManager.ICustomTabsCallback_Parcel;
                    Intrinsics.checkNotNull(policy);
                    return policy;
                }
            }
            p0 = p0.getParentFragment();
        }
        return IsEnabledMessageCompanion;
    }

    @JvmStatic
    public static final void IsEnabledMessageCompanion(Fragment p0, String p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        FragmentReuseViolation fragmentReuseViolation = new FragmentReuseViolation(p0, p1);
        if (FragmentManager.FlutterError(3)) {
            fragmentReuseViolation.getColorUtilsCompanion();
        }
        Policy policyColorUtilsCompanion = ColorUtilsCompanion(p0);
        if (policyColorUtilsCompanion.FlutterError().contains(Flag.DETECT_FRAGMENT_REUSE) && ColorUtils(policyColorUtilsCompanion, p0.getClass(), fragmentReuseViolation.getClass())) {
            IsEnabledMessageCompanion(policyColorUtilsCompanion, fragmentReuseViolation);
        }
    }

    @JvmStatic
    public static final void IsEnabledMessage(Fragment p0, ViewGroup p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        FragmentTagUsageViolation fragmentTagUsageViolation = new FragmentTagUsageViolation(p0, p1);
        if (FragmentManager.FlutterError(3)) {
            fragmentTagUsageViolation.getColorUtilsCompanion();
        }
        Policy policyColorUtilsCompanion = ColorUtilsCompanion(p0);
        if (policyColorUtilsCompanion.FlutterError().contains(Flag.DETECT_FRAGMENT_TAG_USAGE) && ColorUtils(policyColorUtilsCompanion, p0.getClass(), fragmentTagUsageViolation.getClass())) {
            IsEnabledMessageCompanion(policyColorUtilsCompanion, fragmentTagUsageViolation);
        }
    }

    @JvmStatic
    public static final void IsEnabledMessage(Fragment p0, Fragment p1, int p2) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        WrongNestedHierarchyViolation wrongNestedHierarchyViolation = new WrongNestedHierarchyViolation(p0, p1, p2);
        if (FragmentManager.FlutterError(3)) {
            wrongNestedHierarchyViolation.getColorUtilsCompanion();
        }
        Policy policyColorUtilsCompanion = ColorUtilsCompanion(p0);
        if (policyColorUtilsCompanion.FlutterError().contains(Flag.DETECT_WRONG_NESTED_HIERARCHY) && ColorUtils(policyColorUtilsCompanion, p0.getClass(), wrongNestedHierarchyViolation.getClass())) {
            IsEnabledMessageCompanion(policyColorUtilsCompanion, wrongNestedHierarchyViolation);
        }
    }

    @JvmStatic
    public static final void IsEnabledMessage(Fragment p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        SetRetainInstanceUsageViolation setRetainInstanceUsageViolation = new SetRetainInstanceUsageViolation(p0);
        if (FragmentManager.FlutterError(3)) {
            setRetainInstanceUsageViolation.getColorUtilsCompanion();
        }
        Policy policyColorUtilsCompanion = ColorUtilsCompanion(p0);
        if (policyColorUtilsCompanion.FlutterError().contains(Flag.DETECT_RETAIN_INSTANCE_USAGE) && ColorUtils(policyColorUtilsCompanion, p0.getClass(), setRetainInstanceUsageViolation.getClass())) {
            IsEnabledMessageCompanion(policyColorUtilsCompanion, setRetainInstanceUsageViolation);
        }
    }

    @JvmStatic
    public static final void ColorUtils(Fragment p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        GetRetainInstanceUsageViolation getRetainInstanceUsageViolation = new GetRetainInstanceUsageViolation(p0);
        if (FragmentManager.FlutterError(3)) {
            getRetainInstanceUsageViolation.getColorUtilsCompanion();
        }
        Policy policyColorUtilsCompanion = ColorUtilsCompanion(p0);
        if (policyColorUtilsCompanion.FlutterError().contains(Flag.DETECT_RETAIN_INSTANCE_USAGE) && ColorUtils(policyColorUtilsCompanion, p0.getClass(), getRetainInstanceUsageViolation.getClass())) {
            IsEnabledMessageCompanion(policyColorUtilsCompanion, getRetainInstanceUsageViolation);
        }
    }

    @JvmStatic
    public static final void FlutterError(Fragment p0, boolean p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        SetUserVisibleHintViolation setUserVisibleHintViolation = new SetUserVisibleHintViolation(p0, p1);
        if (FragmentManager.FlutterError(3)) {
            setUserVisibleHintViolation.getColorUtilsCompanion();
        }
        Policy policyColorUtilsCompanion = ColorUtilsCompanion(p0);
        if (policyColorUtilsCompanion.FlutterError().contains(Flag.DETECT_SET_USER_VISIBLE_HINT) && ColorUtils(policyColorUtilsCompanion, p0.getClass(), setUserVisibleHintViolation.getClass())) {
            IsEnabledMessageCompanion(policyColorUtilsCompanion, setUserVisibleHintViolation);
        }
    }

    @JvmStatic
    public static final void IsEnabledMessageCompanion(Fragment p0, Fragment p1, int p2) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        SetTargetFragmentUsageViolation setTargetFragmentUsageViolation = new SetTargetFragmentUsageViolation(p0, p1, p2);
        if (FragmentManager.FlutterError(3)) {
            setTargetFragmentUsageViolation.getColorUtilsCompanion();
        }
        Policy policyColorUtilsCompanion = ColorUtilsCompanion(p0);
        if (policyColorUtilsCompanion.FlutterError().contains(Flag.DETECT_TARGET_FRAGMENT_USAGE) && ColorUtils(policyColorUtilsCompanion, p0.getClass(), setTargetFragmentUsageViolation.getClass())) {
            IsEnabledMessageCompanion(policyColorUtilsCompanion, setTargetFragmentUsageViolation);
        }
    }

    @JvmStatic
    public static final void FlutterError(Fragment p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        GetTargetFragmentUsageViolation getTargetFragmentUsageViolation = new GetTargetFragmentUsageViolation(p0);
        if (FragmentManager.FlutterError(3)) {
            getTargetFragmentUsageViolation.getColorUtilsCompanion();
        }
        Policy policyColorUtilsCompanion = ColorUtilsCompanion(p0);
        if (policyColorUtilsCompanion.FlutterError().contains(Flag.DETECT_TARGET_FRAGMENT_USAGE) && ColorUtils(policyColorUtilsCompanion, p0.getClass(), getTargetFragmentUsageViolation.getClass())) {
            IsEnabledMessageCompanion(policyColorUtilsCompanion, getTargetFragmentUsageViolation);
        }
    }

    @JvmStatic
    public static final void IsEnabledMessageCompanion(Fragment p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        GetTargetFragmentRequestCodeUsageViolation getTargetFragmentRequestCodeUsageViolation = new GetTargetFragmentRequestCodeUsageViolation(p0);
        if (FragmentManager.FlutterError(3)) {
            getTargetFragmentRequestCodeUsageViolation.getColorUtilsCompanion();
        }
        Policy policyColorUtilsCompanion = ColorUtilsCompanion(p0);
        if (policyColorUtilsCompanion.FlutterError().contains(Flag.DETECT_TARGET_FRAGMENT_USAGE) && ColorUtils(policyColorUtilsCompanion, p0.getClass(), getTargetFragmentRequestCodeUsageViolation.getClass())) {
            IsEnabledMessageCompanion(policyColorUtilsCompanion, getTargetFragmentRequestCodeUsageViolation);
        }
    }

    @JvmStatic
    public static final void ColorUtilsCompanion(Fragment p0, ViewGroup p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        WrongFragmentContainerViolation wrongFragmentContainerViolation = new WrongFragmentContainerViolation(p0, p1);
        if (FragmentManager.FlutterError(3)) {
            wrongFragmentContainerViolation.getColorUtilsCompanion();
        }
        Policy policyColorUtilsCompanion = ColorUtilsCompanion(p0);
        if (policyColorUtilsCompanion.FlutterError().contains(Flag.DETECT_WRONG_FRAGMENT_CONTAINER) && ColorUtils(policyColorUtilsCompanion, p0.getClass(), wrongFragmentContainerViolation.getClass())) {
            IsEnabledMessageCompanion(policyColorUtilsCompanion, wrongFragmentContainerViolation);
        }
    }

    private static boolean ColorUtils(Policy p0, Class<? extends Fragment> p1, Class<? extends Violation> p2) {
        Set<Class<? extends Violation>> set = p0.IsEnabledMessageCompanion().get(p1.getName());
        if (set == null) {
            return true;
        }
        if (Intrinsics.areEqual(p2.getSuperclass(), Violation.class) || !CollectionsKt.contains(set, p2.getSuperclass())) {
            return !set.contains(p2);
        }
        return false;
    }

    private static void IsEnabledMessageCompanion(final Policy p0, final Violation p1) {
        Fragment colorUtilsCompanion = p1.getColorUtilsCompanion();
        final String name = colorUtilsCompanion.getClass().getName();
        if (p0.FlutterError().contains(Flag.PENALTY_LOG)) {
        }
        if (p0.getFlutterError() != null) {
            ColorUtils(colorUtilsCompanion, new Runnable() { // from class: androidx.fragment.app.strictmode.FragmentStrictMode$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    FragmentStrictMode.ColorUtils(p0, p1);
                }
            });
        }
        if (p0.FlutterError().contains(Flag.PENALTY_DEATH)) {
            ColorUtils(colorUtilsCompanion, new Runnable() { // from class: androidx.fragment.app.strictmode.FragmentStrictMode$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    FragmentStrictMode.FlutterError(name, p1);
                }
            });
        }
    }

    private static void ColorUtils(Fragment p0, Runnable p1) {
        if (p0.isAdded()) {
            Handler colorUtilsCompanion = p0.getParentFragmentManager().WakelockPlusApiCodec.getColorUtilsCompanion();
            if (!Intrinsics.areEqual(colorUtilsCompanion.getLooper(), Looper.myLooper())) {
                colorUtilsCompanion.post(p1);
                return;
            }
        }
        p1.run();
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u0000 \u001a2\u00020\u0001:\u0002\u001b\u001aBC\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012 \u0010\f\u001a\u001c\u0012\u0004\u0012\u00020\b\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\n0\t0\u0007¢\u0006\u0004\b\r\u0010\u000eR \u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00058\u0001X\u0081\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u000f\u0010\u0015R4\u0010\u000f\u001a\u001c\u0012\u0004\u0012\u00020\b\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\n0\u00020\u00078\u0001X\u0081\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019"}, d2 = {"Landroidx/fragment/app/strictmode/FragmentStrictMode$Policy;", "", "", "Landroidx/fragment/app/strictmode/FragmentStrictMode$Flag;", "p0", "Landroidx/fragment/app/strictmode/FragmentStrictMode$OnViolationListener;", "p1", "", "", "", "Ljava/lang/Class;", "Landroidx/fragment/app/strictmode/Violation;", "p2", "<init>", "(Ljava/util/Set;Ljava/util/Map;)V", "ColorUtilsCompanion", "Ljava/util/Set;", "FlutterError", "()Ljava/util/Set;", "ColorUtils", "Landroidx/fragment/app/strictmode/FragmentStrictMode$OnViolationListener;", "()Landroidx/fragment/app/strictmode/FragmentStrictMode$OnViolationListener;", "IsEnabledMessage", "Ljava/util/Map;", "IsEnabledMessageCompanion", "()Ljava/util/Map;", "Companion", "Builder"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Policy {
        public static final Policy FlutterError = new Policy(SetsKt.emptySet(), MapsKt.emptyMap());

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final OnViolationListener FlutterError;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final Set<Flag> ColorUtils;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final Map<String, Set<Class<? extends Violation>>> ColorUtilsCompanion;

        /* JADX INFO: loaded from: classes6.dex */
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R.\u0010\u000f\u001a\u001c\u0012\u0004\u0012\u00020\n\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\f0\u000b0\u00040\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e"}, d2 = {"Landroidx/fragment/app/strictmode/FragmentStrictMode$Policy$Builder;", "", "<init>", "()V", "", "Landroidx/fragment/app/strictmode/FragmentStrictMode$Flag;", "ColorUtilsCompanion", "Ljava/util/Set;", "IsEnabledMessage", "", "", "Ljava/lang/Class;", "Landroidx/fragment/app/strictmode/Violation;", "IsEnabledMessageCompanion", "Ljava/util/Map;", "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class Builder {

            /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
            private final Set<Flag> IsEnabledMessage = new LinkedHashSet();

            /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
            private final Map<String, Set<Class<? extends Violation>>> ColorUtils = new LinkedHashMap();
        }

        /* JADX WARN: Multi-variable type inference failed */
        private Policy(Set<? extends Flag> set, Map<String, ? extends Set<Class<? extends Violation>>> map) {
            Intrinsics.checkNotNullParameter(set, "");
            Intrinsics.checkNotNullParameter(map, "");
            this.ColorUtils = set;
            this.FlutterError = null;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, ? extends Set<Class<? extends Violation>>> entry : map.entrySet()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
            this.ColorUtilsCompanion = linkedHashMap;
        }

        public final Map<String, Set<Class<? extends Violation>>> IsEnabledMessageCompanion() {
            return this.ColorUtilsCompanion;
        }

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
        public final OnViolationListener getFlutterError() {
            return this.FlutterError;
        }

        public final Set<Flag> FlutterError() {
            return this.ColorUtils;
        }
    }

    public static /* synthetic */ void FlutterError(String str, Violation violation) {
        Intrinsics.checkNotNullParameter(violation, "");
        throw violation;
    }

    public static /* synthetic */ void ColorUtils(Policy policy, Violation violation) {
        Intrinsics.checkNotNullParameter(policy, "");
        Intrinsics.checkNotNullParameter(violation, "");
        policy.getFlutterError();
    }
}
