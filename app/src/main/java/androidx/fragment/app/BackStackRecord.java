package androidx.fragment.app;

import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.view.Lifecycle;
import java.io.PrintWriter;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class BackStackRecord extends FragmentTransaction implements FragmentManager.BackStackEntry, FragmentManager.OpGenerator {
    final FragmentManager ColorUtilsCompanion;
    boolean FlutterError;
    int IsEnabledMessage;
    boolean IsEnabledMessageCompanion;

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.IsEnabledMessage >= 0) {
            sb.append(" #");
            sb.append(this.IsEnabledMessage);
        }
        if (this.ArtificialStackFrames != null) {
            sb.append(" ");
            sb.append(this.ArtificialStackFrames);
        }
        sb.append("}");
        return sb.toString();
    }

    public final void ColorUtilsCompanion(String str, PrintWriter printWriter, boolean z) {
        String string;
        if (z) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.ArtificialStackFrames);
            printWriter.print(" mIndex=");
            printWriter.print(this.IsEnabledMessage);
            printWriter.print(" mCommitted=");
            printWriter.println(this.IsEnabledMessageCompanion);
            if (this.ICustomTabsCallbackStub != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.ICustomTabsCallbackStub));
            }
            if (this.WakelockPlusApiCompanionExternalSyntheticLambda1 != 0 || this.WakelockPlusApiCompanionExternalSyntheticLambda0 != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.WakelockPlusApiCompanionExternalSyntheticLambda1));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.WakelockPlusApiCompanionExternalSyntheticLambda0));
            }
            if (this.ICustomTabsCallback != 0 || this._BOUNDARY != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.ICustomTabsCallback));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this._BOUNDARY));
            }
            if (this.Messages_gKt != 0 || this.WakelockPlusApiCompanion != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.Messages_gKt));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.WakelockPlusApiCompanion);
            }
            if (this.ToggleMessageCompanion != 0 || this.WakelockPlusApi != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.ToggleMessageCompanion));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.WakelockPlusApi);
            }
        }
        if (this.WakelockPlusApiCodec.isEmpty()) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Operations:");
        int size = this.WakelockPlusApiCodec.size();
        for (int i = 0; i < size; i++) {
            FragmentTransaction.Op op = this.WakelockPlusApiCodec.get(i);
            switch (op.ColorUtils) {
                case 0:
                    string = "NULL";
                    break;
                case 1:
                    string = "ADD";
                    break;
                case 2:
                    string = "REPLACE";
                    break;
                case 3:
                    string = "REMOVE";
                    break;
                case 4:
                    string = "HIDE";
                    break;
                case 5:
                    string = "SHOW";
                    break;
                case 6:
                    string = "DETACH";
                    break;
                case 7:
                    string = "ATTACH";
                    break;
                case 8:
                    string = "SET_PRIMARY_NAV";
                    break;
                case 9:
                    string = "UNSET_PRIMARY_NAV";
                    break;
                case 10:
                    string = "OP_SET_MAX_LIFECYCLE";
                    break;
                default:
                    StringBuilder sb = new StringBuilder("cmd=");
                    sb.append(op.ColorUtils);
                    string = sb.toString();
                    break;
            }
            printWriter.print(str);
            printWriter.print("  Op #");
            printWriter.print(i);
            printWriter.print(": ");
            printWriter.print(string);
            printWriter.print(" ");
            printWriter.println(op.IsEnabledMessageCompanion);
            if (z) {
                if (op.FlutterError != 0 || op.ColorUtilsCompanion != 0) {
                    printWriter.print(str);
                    printWriter.print("enterAnim=#");
                    printWriter.print(Integer.toHexString(op.FlutterError));
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(op.ColorUtilsCompanion));
                }
                if (op.WakelockPlusApiCompanion != 0 || op.ToggleMessage != 0) {
                    printWriter.print(str);
                    printWriter.print("popEnterAnim=#");
                    printWriter.print(Integer.toHexString(op.WakelockPlusApiCompanion));
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(op.ToggleMessage));
                }
            }
        }
    }

    public BackStackRecord(FragmentManager fragmentManager) {
        super(fragmentManager._BOUNDARY(), fragmentManager.WakelockPlusApiCodec != null ? fragmentManager.WakelockPlusApiCodec.getIsEnabledMessage().getClassLoader() : null);
        this.IsEnabledMessage = -1;
        this.FlutterError = false;
        this.ColorUtilsCompanion = fragmentManager;
    }

    BackStackRecord(BackStackRecord backStackRecord) {
        super(backStackRecord.ColorUtilsCompanion._BOUNDARY(), backStackRecord.ColorUtilsCompanion.WakelockPlusApiCodec != null ? backStackRecord.ColorUtilsCompanion.WakelockPlusApiCodec.getIsEnabledMessage().getClassLoader() : null, backStackRecord);
        this.IsEnabledMessage = -1;
        this.FlutterError = false;
        this.ColorUtilsCompanion = backStackRecord.ColorUtilsCompanion;
        this.IsEnabledMessageCompanion = backStackRecord.IsEnabledMessageCompanion;
        this.IsEnabledMessage = backStackRecord.IsEnabledMessage;
        this.FlutterError = backStackRecord.FlutterError;
    }

    @Override // androidx.fragment.app.FragmentTransaction
    public final void ColorUtils(int i, Fragment fragment, String str, int i2) {
        super.ColorUtils(i, fragment, str, i2);
        fragment.mFragmentManager = this.ColorUtilsCompanion;
    }

    @Override // androidx.fragment.app.FragmentTransaction
    public final FragmentTransaction ColorUtils(Fragment fragment) {
        if (fragment.mFragmentManager != null && fragment.mFragmentManager != this.ColorUtilsCompanion) {
            StringBuilder sb = new StringBuilder("Cannot remove Fragment attached to a different FragmentManager. Fragment ");
            sb.append(fragment.toString());
            sb.append(" is already attached to a FragmentManager.");
            throw new IllegalStateException(sb.toString());
        }
        return super.ColorUtils(fragment);
    }

    @Override // androidx.fragment.app.FragmentTransaction
    public final FragmentTransaction ColorUtilsCompanion(Fragment fragment) {
        if (fragment.mFragmentManager != null && fragment.mFragmentManager != this.ColorUtilsCompanion) {
            StringBuilder sb = new StringBuilder("Cannot show Fragment attached to a different FragmentManager. Fragment ");
            sb.append(fragment.toString());
            sb.append(" is already attached to a FragmentManager.");
            throw new IllegalStateException(sb.toString());
        }
        return super.ColorUtilsCompanion(fragment);
    }

    @Override // androidx.fragment.app.FragmentTransaction
    public final FragmentTransaction IsEnabledMessage(Fragment fragment) {
        if (fragment.mFragmentManager != null && fragment.mFragmentManager != this.ColorUtilsCompanion) {
            StringBuilder sb = new StringBuilder("Cannot detach Fragment attached to a different FragmentManager. Fragment ");
            sb.append(fragment.toString());
            sb.append(" is already attached to a FragmentManager.");
            throw new IllegalStateException(sb.toString());
        }
        return super.IsEnabledMessage(fragment);
    }

    @Override // androidx.fragment.app.FragmentTransaction
    public final FragmentTransaction IsEnabledMessageCompanion(Fragment fragment) {
        if (fragment != null && fragment.mFragmentManager != null && fragment.mFragmentManager != this.ColorUtilsCompanion) {
            StringBuilder sb = new StringBuilder("Cannot setPrimaryNavigation for Fragment attached to a different FragmentManager. Fragment ");
            sb.append(fragment.toString());
            sb.append(" is already attached to a FragmentManager.");
            throw new IllegalStateException(sb.toString());
        }
        return super.IsEnabledMessageCompanion(fragment);
    }

    @Override // androidx.fragment.app.FragmentTransaction
    public final FragmentTransaction FlutterError(Fragment fragment, Lifecycle.State state) {
        if (fragment.mFragmentManager != this.ColorUtilsCompanion) {
            StringBuilder sb = new StringBuilder("Cannot setMaxLifecycle for Fragment not attached to FragmentManager ");
            sb.append(this.ColorUtilsCompanion);
            throw new IllegalArgumentException(sb.toString());
        }
        if (state == Lifecycle.State.INITIALIZED && fragment.mState >= 0) {
            StringBuilder sb2 = new StringBuilder("Cannot set maximum Lifecycle to ");
            sb2.append(state);
            sb2.append(" after the Fragment has been created");
            throw new IllegalArgumentException(sb2.toString());
        }
        if (state == Lifecycle.State.DESTROYED) {
            StringBuilder sb3 = new StringBuilder("Cannot set maximum Lifecycle to ");
            sb3.append(state);
            sb3.append(". Use remove() to remove the fragment from the FragmentManager and trigger its destruction.");
            throw new IllegalArgumentException(sb3.toString());
        }
        return super.FlutterError(fragment, state);
    }

    final void IsEnabledMessageCompanion(int i) {
        if (this.ColorUtils) {
            FragmentManager.FlutterError(2);
            int size = this.WakelockPlusApiCodec.size();
            for (int i2 = 0; i2 < size; i2++) {
                FragmentTransaction.Op op = this.WakelockPlusApiCodec.get(i2);
                if (op.IsEnabledMessageCompanion != null) {
                    op.IsEnabledMessageCompanion.mBackStackNesting += i;
                    if (FragmentManager.FlutterError(2)) {
                        Fragment fragment = op.IsEnabledMessageCompanion;
                        int i3 = op.IsEnabledMessageCompanion.mBackStackNesting;
                    }
                }
            }
        }
    }

    @Override // androidx.fragment.app.FragmentTransaction
    public final int FlutterError() {
        return IsEnabledMessage(false);
    }

    @Override // androidx.fragment.app.FragmentTransaction
    public final int IsEnabledMessageCompanion() {
        return IsEnabledMessage(true);
    }

    @Override // androidx.fragment.app.FragmentTransaction
    public final void ColorUtilsCompanion() {
        if (!this.ColorUtils) {
            this.ToggleMessage = false;
            this.ColorUtilsCompanion.IsEnabledMessage((FragmentManager.OpGenerator) this, false);
            return;
        }
        throw new IllegalStateException("This transaction is already being added to the back stack");
    }

    @Override // androidx.fragment.app.FragmentTransaction
    public final void IsEnabledMessage() {
        if (!this.ColorUtils) {
            this.ToggleMessage = false;
            this.ColorUtilsCompanion.IsEnabledMessage((FragmentManager.OpGenerator) this, true);
            return;
        }
        throw new IllegalStateException("This transaction is already being added to the back stack");
    }

    final int IsEnabledMessage(boolean z) {
        if (this.IsEnabledMessageCompanion) {
            throw new IllegalStateException("commit already called");
        }
        if (FragmentManager.FlutterError(2)) {
            PrintWriter printWriter = new PrintWriter(new LogWriter("FragmentManager"));
            ColorUtilsCompanion("  ", printWriter, true);
            printWriter.close();
        }
        this.IsEnabledMessageCompanion = true;
        this.IsEnabledMessage = this.ColorUtils ? this.ColorUtilsCompanion.ColorUtils.getAndIncrement() : -1;
        this.ColorUtilsCompanion.IsEnabledMessageCompanion(this, z);
        return this.IsEnabledMessage;
    }

    @Override // androidx.fragment.app.FragmentManager.OpGenerator
    public final boolean IsEnabledMessage(ArrayList<BackStackRecord> arrayList, ArrayList<Boolean> arrayList2) {
        FragmentManager.FlutterError(2);
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.ColorUtils) {
            return true;
        }
        this.ColorUtilsCompanion.IsEnabledMessage.add(this);
        return true;
    }

    @Override // androidx.fragment.app.FragmentTransaction
    public final boolean ColorUtils() {
        return this.WakelockPlusApiCodec.isEmpty();
    }
}
