package androidx.fragment.app;

import androidx.fragment.app.strictmode.FragmentStrictMode;
import androidx.view.Lifecycle;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class FragmentTransaction {
    public String ArtificialStackFrames;
    public boolean ColorUtils;
    public ArrayList<String> CoroutineDebuggingKt;
    public int ICustomTabsCallback;
    public ArrayList<String> ICustomTabsCallbackDefault;
    public int ICustomTabsCallbackStub;
    private final FragmentFactory IsEnabledMessage;
    private final ClassLoader IsEnabledMessageCompanion;
    int Messages_gKt;
    public boolean ToggleMessage;
    int ToggleMessageCompanion;
    CharSequence WakelockPlusApi;
    ArrayList<Op> WakelockPlusApiCodec;
    CharSequence WakelockPlusApiCompanion;
    public int WakelockPlusApiCompanionExternalSyntheticLambda0;
    public int WakelockPlusApiCompanionExternalSyntheticLambda1;
    ArrayList<Runnable> WakelockPlusApiCompanioncodec2;
    public int _BOUNDARY;
    public boolean _CREATION;

    public abstract void ColorUtilsCompanion();

    public abstract int FlutterError();

    public abstract void IsEnabledMessage();

    public abstract int IsEnabledMessageCompanion();

    /* JADX INFO: loaded from: classes2.dex */
    static final class Op {
        int ColorUtils;
        int ColorUtilsCompanion;
        int FlutterError;
        Lifecycle.State IsEnabledMessage;
        Fragment IsEnabledMessageCompanion;
        Lifecycle.State Messages_gKt;
        int ToggleMessage;
        boolean WakelockPlusApi;
        int WakelockPlusApiCompanion;

        Op() {
        }

        Op(int i, Fragment fragment) {
            this.ColorUtils = i;
            this.IsEnabledMessageCompanion = fragment;
            this.WakelockPlusApi = false;
            this.Messages_gKt = Lifecycle.State.RESUMED;
            this.IsEnabledMessage = Lifecycle.State.RESUMED;
        }

        Op(int i, Fragment fragment, byte b) {
            this.ColorUtils = i;
            this.IsEnabledMessageCompanion = fragment;
            this.WakelockPlusApi = true;
            this.Messages_gKt = Lifecycle.State.RESUMED;
            this.IsEnabledMessage = Lifecycle.State.RESUMED;
        }

        Op(Fragment fragment, Lifecycle.State state) {
            this.ColorUtils = 10;
            this.IsEnabledMessageCompanion = fragment;
            this.WakelockPlusApi = false;
            this.Messages_gKt = fragment.mMaxState;
            this.IsEnabledMessage = state;
        }

        Op(Op op) {
            this.ColorUtils = op.ColorUtils;
            this.IsEnabledMessageCompanion = op.IsEnabledMessageCompanion;
            this.WakelockPlusApi = op.WakelockPlusApi;
            this.FlutterError = op.FlutterError;
            this.ColorUtilsCompanion = op.ColorUtilsCompanion;
            this.WakelockPlusApiCompanion = op.WakelockPlusApiCompanion;
            this.ToggleMessage = op.ToggleMessage;
            this.Messages_gKt = op.Messages_gKt;
            this.IsEnabledMessage = op.IsEnabledMessage;
        }
    }

    @Deprecated
    public FragmentTransaction() {
        this.WakelockPlusApiCodec = new ArrayList<>();
        this.ToggleMessage = true;
        this._CREATION = false;
        this.IsEnabledMessage = null;
        this.IsEnabledMessageCompanion = null;
    }

    FragmentTransaction(FragmentFactory fragmentFactory, ClassLoader classLoader) {
        this.WakelockPlusApiCodec = new ArrayList<>();
        this.ToggleMessage = true;
        this._CREATION = false;
        this.IsEnabledMessage = fragmentFactory;
        this.IsEnabledMessageCompanion = classLoader;
    }

    FragmentTransaction(FragmentFactory fragmentFactory, ClassLoader classLoader, FragmentTransaction fragmentTransaction) {
        this(fragmentFactory, classLoader);
        Iterator<Op> it = fragmentTransaction.WakelockPlusApiCodec.iterator();
        while (it.hasNext()) {
            this.WakelockPlusApiCodec.add(new Op(it.next()));
        }
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = fragmentTransaction.WakelockPlusApiCompanionExternalSyntheticLambda1;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = fragmentTransaction.WakelockPlusApiCompanionExternalSyntheticLambda0;
        this.ICustomTabsCallback = fragmentTransaction.ICustomTabsCallback;
        this._BOUNDARY = fragmentTransaction._BOUNDARY;
        this.ICustomTabsCallbackStub = fragmentTransaction.ICustomTabsCallbackStub;
        this.ColorUtils = fragmentTransaction.ColorUtils;
        this.ToggleMessage = fragmentTransaction.ToggleMessage;
        this.ArtificialStackFrames = fragmentTransaction.ArtificialStackFrames;
        this.ToggleMessageCompanion = fragmentTransaction.ToggleMessageCompanion;
        this.WakelockPlusApi = fragmentTransaction.WakelockPlusApi;
        this.Messages_gKt = fragmentTransaction.Messages_gKt;
        this.WakelockPlusApiCompanion = fragmentTransaction.WakelockPlusApiCompanion;
        if (fragmentTransaction.ICustomTabsCallbackDefault != null) {
            ArrayList<String> arrayList = new ArrayList<>();
            this.ICustomTabsCallbackDefault = arrayList;
            arrayList.addAll(fragmentTransaction.ICustomTabsCallbackDefault);
        }
        if (fragmentTransaction.CoroutineDebuggingKt != null) {
            ArrayList<String> arrayList2 = new ArrayList<>();
            this.CoroutineDebuggingKt = arrayList2;
            arrayList2.addAll(fragmentTransaction.CoroutineDebuggingKt);
        }
        this._CREATION = fragmentTransaction._CREATION;
    }

    final void IsEnabledMessage(Op op) {
        this.WakelockPlusApiCodec.add(op);
        op.FlutterError = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        op.ColorUtilsCompanion = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        op.WakelockPlusApiCompanion = this.ICustomTabsCallback;
        op.ToggleMessage = this._BOUNDARY;
    }

    public final FragmentTransaction FlutterError(Fragment fragment, String str) {
        ColorUtils(0, fragment, str, 1);
        return this;
    }

    public final FragmentTransaction IsEnabledMessage(int i, Fragment fragment, String str) {
        ColorUtils(i, fragment, str, 1);
        return this;
    }

    public void ColorUtils(int i, Fragment fragment, String str, int i2) {
        if (fragment.mPreviousWho != null) {
            FragmentStrictMode.IsEnabledMessageCompanion(fragment, fragment.mPreviousWho);
        }
        Class<?> cls = fragment.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            StringBuilder sb = new StringBuilder("Fragment ");
            sb.append(cls.getCanonicalName());
            sb.append(" must be a public static class to be  properly recreated from instance state.");
            throw new IllegalStateException(sb.toString());
        }
        if (str != null) {
            if (fragment.mTag != null && !str.equals(fragment.mTag)) {
                StringBuilder sb2 = new StringBuilder("Can't change tag of fragment ");
                sb2.append(fragment);
                sb2.append(": was ");
                sb2.append(fragment.mTag);
                sb2.append(" now ");
                sb2.append(str);
                throw new IllegalStateException(sb2.toString());
            }
            fragment.mTag = str;
        }
        if (i != 0) {
            if (i == -1) {
                StringBuilder sb3 = new StringBuilder("Can't add fragment ");
                sb3.append(fragment);
                sb3.append(" with tag ");
                sb3.append(str);
                sb3.append(" to container view with no id");
                throw new IllegalArgumentException(sb3.toString());
            }
            if (fragment.mFragmentId != 0 && fragment.mFragmentId != i) {
                StringBuilder sb4 = new StringBuilder("Can't change container ID of fragment ");
                sb4.append(fragment);
                sb4.append(": was ");
                sb4.append(fragment.mFragmentId);
                sb4.append(" now ");
                sb4.append(i);
                throw new IllegalStateException(sb4.toString());
            }
            fragment.mFragmentId = i;
            fragment.mContainerId = i;
        }
        IsEnabledMessage(new Op(i2, fragment));
    }

    public FragmentTransaction ColorUtils(Fragment fragment) {
        IsEnabledMessage(new Op(3, fragment));
        return this;
    }

    public FragmentTransaction ColorUtilsCompanion(Fragment fragment) {
        IsEnabledMessage(new Op(5, fragment));
        return this;
    }

    public FragmentTransaction IsEnabledMessage(Fragment fragment) {
        IsEnabledMessage(new Op(6, fragment));
        return this;
    }

    public FragmentTransaction IsEnabledMessageCompanion(Fragment fragment) {
        IsEnabledMessage(new Op(8, fragment));
        return this;
    }

    public FragmentTransaction FlutterError(Fragment fragment, Lifecycle.State state) {
        IsEnabledMessage(new Op(fragment, state));
        return this;
    }

    public boolean ColorUtils() {
        return this.WakelockPlusApiCodec.isEmpty();
    }

    public final FragmentTransaction IsEnabledMessageCompanion(int i, Fragment fragment) {
        if (i == 0) {
            throw new IllegalArgumentException("Must use non-zero containerViewId");
        }
        ColorUtils(i, fragment, null, 2);
        return this;
    }
}
