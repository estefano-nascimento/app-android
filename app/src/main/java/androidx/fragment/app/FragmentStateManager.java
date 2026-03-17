package androidx.fragment.app;

import android.app.Activity;
import android.content.res.Resources;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.view.ViewCompat;
import androidx.fragment.R;
import androidx.fragment.app.SpecialEffectsController;
import androidx.fragment.app.strictmode.FragmentStrictMode;
import androidx.view.Lifecycle;
import androidx.view.SavedStateRegistryController;
import androidx.view.ViewModelStoreOwner;
import com.dynatrace.android.agent.Global;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
class FragmentStateManager {
    final Fragment ColorUtils;
    private final FragmentLifecycleCallbacksDispatcher FlutterError;
    private final FragmentStore IsEnabledMessageCompanion;
    private boolean IsEnabledMessage = false;
    int ColorUtilsCompanion = -1;

    FragmentStateManager(FragmentLifecycleCallbacksDispatcher fragmentLifecycleCallbacksDispatcher, FragmentStore fragmentStore, Fragment fragment) {
        this.FlutterError = fragmentLifecycleCallbacksDispatcher;
        this.IsEnabledMessageCompanion = fragmentStore;
        this.ColorUtils = fragment;
    }

    FragmentStateManager(FragmentLifecycleCallbacksDispatcher fragmentLifecycleCallbacksDispatcher, FragmentStore fragmentStore, ClassLoader classLoader, FragmentFactory fragmentFactory, Bundle bundle) {
        this.FlutterError = fragmentLifecycleCallbacksDispatcher;
        this.IsEnabledMessageCompanion = fragmentStore;
        Fragment fragmentColorUtilsCompanion = ((FragmentState) bundle.getParcelable("state")).ColorUtilsCompanion(fragmentFactory, classLoader);
        this.ColorUtils = fragmentColorUtilsCompanion;
        fragmentColorUtilsCompanion.mSavedFragmentState = bundle;
        Bundle bundle2 = bundle.getBundle("arguments");
        if (bundle2 != null) {
            bundle2.setClassLoader(classLoader);
        }
        fragmentColorUtilsCompanion.setArguments(bundle2);
        FragmentManager.FlutterError(2);
    }

    FragmentStateManager(FragmentLifecycleCallbacksDispatcher fragmentLifecycleCallbacksDispatcher, FragmentStore fragmentStore, Fragment fragment, Bundle bundle) {
        this.FlutterError = fragmentLifecycleCallbacksDispatcher;
        this.IsEnabledMessageCompanion = fragmentStore;
        this.ColorUtils = fragment;
        fragment.mSavedViewState = null;
        fragment.mSavedViewRegistryState = null;
        fragment.mBackStackNesting = 0;
        fragment.mInLayout = false;
        fragment.mAdded = false;
        fragment.mTargetWho = fragment.mTarget != null ? fragment.mTarget.mWho : null;
        fragment.mTarget = null;
        fragment.mSavedFragmentState = bundle;
        fragment.mArguments = bundle.getBundle("arguments");
    }

    private int Messages_gKt() {
        if (this.ColorUtils.mFragmentManager == null) {
            return this.ColorUtils.mState;
        }
        int iMin = this.ColorUtilsCompanion;
        int i = AnonymousClass2.IsEnabledMessage[this.ColorUtils.mMaxState.ordinal()];
        if (i != 1) {
            if (i == 2) {
                iMin = Math.min(iMin, 5);
            } else if (i == 3) {
                iMin = Math.min(iMin, 1);
            } else if (i == 4) {
                iMin = Math.min(iMin, 0);
            } else {
                iMin = Math.min(iMin, -1);
            }
        }
        if (this.ColorUtils.mFromLayout) {
            if (this.ColorUtils.mInLayout) {
                iMin = Math.max(this.ColorUtilsCompanion, 2);
                if (this.ColorUtils.mView != null && this.ColorUtils.mView.getParent() == null) {
                    iMin = Math.min(iMin, 2);
                }
            } else {
                iMin = this.ColorUtilsCompanion < 4 ? Math.min(iMin, this.ColorUtils.mState) : Math.min(iMin, 1);
            }
        }
        if (!this.ColorUtils.mAdded) {
            iMin = Math.min(iMin, 1);
        }
        if (this.ColorUtils.mContainer != null) {
            SpecialEffectsController specialEffectsControllerIsEnabledMessage = SpecialEffectsController.IsEnabledMessage(this.ColorUtils.mContainer, this.ColorUtils.getParentFragmentManager());
            Intrinsics.checkNotNullParameter(this, "");
            Fragment fragment = this.ColorUtils;
            Intrinsics.checkNotNullExpressionValue(fragment, "");
            SpecialEffectsController.Operation operationIsEnabledMessage = specialEffectsControllerIsEnabledMessage.IsEnabledMessage(fragment);
            SpecialEffectsController.Operation.LifecycleImpact lifecycleImpact = operationIsEnabledMessage != null ? operationIsEnabledMessage.WakelockPlusApiCompanionExternalSyntheticLambda1 : null;
            SpecialEffectsController.Operation operationColorUtilsCompanion = specialEffectsControllerIsEnabledMessage.ColorUtilsCompanion(fragment);
            lifecycleImpact = operationColorUtilsCompanion != null ? operationColorUtilsCompanion.WakelockPlusApiCompanionExternalSyntheticLambda1 : null;
            int i2 = lifecycleImpact == null ? -1 : SpecialEffectsController.WhenMappings.$EnumSwitchMapping$0[lifecycleImpact.ordinal()];
            if (i2 != -1 && i2 != 1) {
                lifecycleImpact = lifecycleImpact;
            }
        }
        if (lifecycleImpact == SpecialEffectsController.Operation.LifecycleImpact.ADDING) {
            iMin = Math.min(iMin, 6);
        } else if (lifecycleImpact == SpecialEffectsController.Operation.LifecycleImpact.REMOVING) {
            iMin = Math.max(iMin, 3);
        } else if (this.ColorUtils.mRemoving) {
            if (this.ColorUtils.isInBackStack()) {
                iMin = Math.min(iMin, 1);
            } else {
                iMin = Math.min(iMin, -1);
            }
        }
        if (this.ColorUtils.mDeferStart && this.ColorUtils.mState < 5) {
            iMin = Math.min(iMin, 4);
        }
        if (this.ColorUtils.mTransitioning && this.ColorUtils.mContainer != null) {
            iMin = Math.max(iMin, 3);
        }
        FragmentManager.FlutterError(2);
        return iMin;
    }

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentStateManager$2 */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] IsEnabledMessage;

        static {
            int[] iArr = new int[Lifecycle.State.values().length];
            IsEnabledMessage = iArr;
            try {
                iArr[Lifecycle.State.RESUMED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                IsEnabledMessage[Lifecycle.State.STARTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                IsEnabledMessage[Lifecycle.State.CREATED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                IsEnabledMessage[Lifecycle.State.INITIALIZED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    final void ColorUtils() {
        if (this.IsEnabledMessage) {
            FragmentManager.FlutterError(2);
            return;
        }
        try {
            this.IsEnabledMessage = true;
            boolean z = false;
            while (true) {
                int iMessages_gKt = Messages_gKt();
                if (iMessages_gKt != this.ColorUtils.mState) {
                    if (iMessages_gKt > this.ColorUtils.mState) {
                        switch (this.ColorUtils.mState + 1) {
                            case 0:
                                ToggleMessageCompanion();
                                break;
                            case 1:
                                ToggleMessage();
                                break;
                            case 2:
                                IsEnabledMessage();
                                WakelockPlusApiCompanion();
                                break;
                            case 3:
                                IsEnabledMessageCompanion();
                                break;
                            case 4:
                                if (this.ColorUtils.mView != null && this.ColorUtils.mContainer != null) {
                                    SpecialEffectsController.IsEnabledMessage(this.ColorUtils.mContainer, this.ColorUtils.getParentFragmentManager()).ColorUtilsCompanion(SpecialEffectsController.Operation.State.FlutterError(this.ColorUtils.mView.getVisibility()), this);
                                }
                                this.ColorUtils.mState = 4;
                                break;
                            case 5:
                                ICustomTabsCallbackDefault();
                                break;
                            case 6:
                                this.ColorUtils.mState = 6;
                                break;
                            case 7:
                                WakelockPlusApiCompanionExternalSyntheticLambda0();
                                break;
                        }
                    } else {
                        switch (this.ColorUtils.mState - 1) {
                            case -1:
                                WakelockPlusApiCompanionExternalSyntheticLambda1();
                                break;
                            case 0:
                                if (this.ColorUtils.mBeingSaved) {
                                    if (this.IsEnabledMessageCompanion.ColorUtilsCompanion.get(this.ColorUtils.mWho) == null) {
                                        FragmentStore fragmentStore = this.IsEnabledMessageCompanion;
                                        String str = this.ColorUtils.mWho;
                                        Bundle bundleFlutterError = FlutterError();
                                        if (bundleFlutterError != null) {
                                            fragmentStore.ColorUtilsCompanion.put(str, bundleFlutterError);
                                        } else {
                                            fragmentStore.ColorUtilsCompanion.remove(str);
                                        }
                                    }
                                }
                                WakelockPlusApi();
                                break;
                            case 1:
                                WakelockPlusApiCompanioncodec2();
                                this.ColorUtils.mState = 1;
                                break;
                            case 2:
                                this.ColorUtils.mInLayout = false;
                                this.ColorUtils.mState = 2;
                                break;
                            case 3:
                                FragmentManager.FlutterError(3);
                                if (this.ColorUtils.mBeingSaved) {
                                    FragmentStore fragmentStore2 = this.IsEnabledMessageCompanion;
                                    String str2 = this.ColorUtils.mWho;
                                    Bundle bundleFlutterError2 = FlutterError();
                                    if (bundleFlutterError2 != null) {
                                        fragmentStore2.ColorUtilsCompanion.put(str2, bundleFlutterError2);
                                    } else {
                                        fragmentStore2.ColorUtilsCompanion.remove(str2);
                                    }
                                } else if (this.ColorUtils.mView != null && this.ColorUtils.mSavedViewState == null) {
                                    ArtificialStackFrames();
                                }
                                if (this.ColorUtils.mView != null && this.ColorUtils.mContainer != null) {
                                    SpecialEffectsController specialEffectsControllerIsEnabledMessage = SpecialEffectsController.IsEnabledMessage(this.ColorUtils.mContainer, this.ColorUtils.getParentFragmentManager());
                                    Intrinsics.checkNotNullParameter(this, "");
                                    FragmentManager.FlutterError(2);
                                    specialEffectsControllerIsEnabledMessage.IsEnabledMessageCompanion(SpecialEffectsController.Operation.State.REMOVED, SpecialEffectsController.Operation.LifecycleImpact.REMOVING, this);
                                }
                                this.ColorUtils.mState = 3;
                                break;
                            case 4:
                                _BOUNDARY();
                                break;
                            case 5:
                                this.ColorUtils.mState = 5;
                                break;
                            case 6:
                                WakelockPlusApiCodec();
                                break;
                        }
                    }
                    z = true;
                } else {
                    if (!z && this.ColorUtils.mState == -1 && this.ColorUtils.mRemoving && !this.ColorUtils.isInBackStack() && !this.ColorUtils.mBeingSaved) {
                        FragmentManager.FlutterError(3);
                        FragmentManagerViewModel fragmentManagerViewModel = this.IsEnabledMessageCompanion.IsEnabledMessageCompanion;
                        Fragment fragment = this.ColorUtils;
                        FragmentManager.FlutterError(3);
                        fragmentManagerViewModel.ColorUtils(fragment.mWho, true);
                        this.IsEnabledMessageCompanion.ColorUtilsCompanion(this);
                        FragmentManager.FlutterError(3);
                        this.ColorUtils.initState();
                    }
                    if (this.ColorUtils.mHiddenChanged) {
                        if (this.ColorUtils.mView != null && this.ColorUtils.mContainer != null) {
                            SpecialEffectsController specialEffectsControllerIsEnabledMessage2 = SpecialEffectsController.IsEnabledMessage(this.ColorUtils.mContainer, this.ColorUtils.getParentFragmentManager());
                            if (this.ColorUtils.mHidden) {
                                Intrinsics.checkNotNullParameter(this, "");
                                FragmentManager.FlutterError(2);
                                specialEffectsControllerIsEnabledMessage2.IsEnabledMessageCompanion(SpecialEffectsController.Operation.State.GONE, SpecialEffectsController.Operation.LifecycleImpact.NONE, this);
                            } else {
                                Intrinsics.checkNotNullParameter(this, "");
                                FragmentManager.FlutterError(2);
                                specialEffectsControllerIsEnabledMessage2.IsEnabledMessageCompanion(SpecialEffectsController.Operation.State.VISIBLE, SpecialEffectsController.Operation.LifecycleImpact.NONE, this);
                            }
                        }
                        if (this.ColorUtils.mFragmentManager != null) {
                            FragmentManager fragmentManager = this.ColorUtils.mFragmentManager;
                            Fragment fragment2 = this.ColorUtils;
                            if (fragment2.mAdded && FragmentManager.IsEnabledMessage(fragment2)) {
                                fragmentManager.ArtificialStackFrames = true;
                            }
                        }
                        this.ColorUtils.mHiddenChanged = false;
                        Fragment fragment3 = this.ColorUtils;
                        fragment3.onHiddenChanged(fragment3.mHidden);
                        this.ColorUtils.mChildFragmentManager.ToggleMessageCompanion();
                    }
                    return;
                }
            }
        } finally {
            this.IsEnabledMessage = false;
        }
    }

    final void IsEnabledMessage() {
        if (this.ColorUtils.mFromLayout && this.ColorUtils.mInLayout && !this.ColorUtils.mPerformedCreateView) {
            FragmentManager.FlutterError(3);
            Bundle bundle = this.ColorUtils.mSavedFragmentState != null ? this.ColorUtils.mSavedFragmentState.getBundle("savedInstanceState") : null;
            Fragment fragment = this.ColorUtils;
            fragment.performCreateView(fragment.performGetLayoutInflater(bundle), null, bundle);
            if (this.ColorUtils.mView != null) {
                this.ColorUtils.mView.setSaveFromParentEnabled(false);
                this.ColorUtils.mView.setTag(R.id.IsEnabledMessageCompanion, this.ColorUtils);
                if (this.ColorUtils.mHidden) {
                    this.ColorUtils.mView.setVisibility(8);
                }
                this.ColorUtils.performViewCreated();
                FragmentLifecycleCallbacksDispatcher fragmentLifecycleCallbacksDispatcher = this.FlutterError;
                Fragment fragment2 = this.ColorUtils;
                fragmentLifecycleCallbacksDispatcher.IsEnabledMessageCompanion(fragment2, fragment2.mView, bundle, false);
                this.ColorUtils.mState = 2;
            }
        }
    }

    final void ColorUtils(ClassLoader classLoader) {
        if (this.ColorUtils.mSavedFragmentState == null) {
            return;
        }
        this.ColorUtils.mSavedFragmentState.setClassLoader(classLoader);
        if (this.ColorUtils.mSavedFragmentState.getBundle("savedInstanceState") == null) {
            this.ColorUtils.mSavedFragmentState.putBundle("savedInstanceState", new Bundle());
        }
        try {
            Fragment fragment = this.ColorUtils;
            fragment.mSavedViewState = fragment.mSavedFragmentState.getSparseParcelableArray("viewState");
            Fragment fragment2 = this.ColorUtils;
            fragment2.mSavedViewRegistryState = fragment2.mSavedFragmentState.getBundle("viewRegistryState");
            FragmentState fragmentState = (FragmentState) this.ColorUtils.mSavedFragmentState.getParcelable("state");
            if (fragmentState != null) {
                this.ColorUtils.mTargetWho = fragmentState.mTargetWho;
                this.ColorUtils.mTargetRequestCode = fragmentState.mTargetRequestCode;
                if (this.ColorUtils.mSavedUserVisibleHint != null) {
                    Fragment fragment3 = this.ColorUtils;
                    fragment3.mUserVisibleHint = fragment3.mSavedUserVisibleHint.booleanValue();
                    this.ColorUtils.mSavedUserVisibleHint = null;
                } else {
                    this.ColorUtils.mUserVisibleHint = fragmentState.mUserVisibleHint;
                }
            }
            if (this.ColorUtils.mUserVisibleHint) {
                return;
            }
            this.ColorUtils.mDeferStart = true;
        } catch (BadParcelableException e) {
            StringBuilder sb = new StringBuilder("Failed to restore view hierarchy state for fragment ");
            sb.append(this.ColorUtils);
            throw new IllegalStateException(sb.toString(), e);
        }
    }

    private void ToggleMessageCompanion() {
        FragmentManager.FlutterError(3);
        FragmentStateManager fragmentStateManager = null;
        if (this.ColorUtils.mTarget != null) {
            FragmentStore fragmentStore = this.IsEnabledMessageCompanion;
            FragmentStateManager fragmentStateManager2 = fragmentStore.IsEnabledMessage.get(this.ColorUtils.mTarget.mWho);
            if (fragmentStateManager2 != null) {
                Fragment fragment = this.ColorUtils;
                fragment.mTargetWho = fragment.mTarget.mWho;
                this.ColorUtils.mTarget = null;
                fragmentStateManager = fragmentStateManager2;
            } else {
                StringBuilder sb = new StringBuilder("Fragment ");
                sb.append(this.ColorUtils);
                sb.append(" declared target fragment ");
                sb.append(this.ColorUtils.mTarget);
                sb.append(" that does not belong to this FragmentManager!");
                throw new IllegalStateException(sb.toString());
            }
        } else if (this.ColorUtils.mTargetWho != null) {
            FragmentStore fragmentStore2 = this.IsEnabledMessageCompanion;
            fragmentStateManager = fragmentStore2.IsEnabledMessage.get(this.ColorUtils.mTargetWho);
            if (fragmentStateManager == null) {
                StringBuilder sb2 = new StringBuilder("Fragment ");
                sb2.append(this.ColorUtils);
                sb2.append(" declared target fragment ");
                sb2.append(this.ColorUtils.mTargetWho);
                sb2.append(" that does not belong to this FragmentManager!");
                throw new IllegalStateException(sb2.toString());
            }
        }
        if (fragmentStateManager != null) {
            fragmentStateManager.ColorUtils();
        }
        Fragment fragment2 = this.ColorUtils;
        fragment2.mHost = fragment2.mFragmentManager.WakelockPlusApiCodec;
        Fragment fragment3 = this.ColorUtils;
        fragment3.mParentFragment = fragment3.mFragmentManager.ICustomTabsCallback;
        this.FlutterError.ColorUtilsCompanion(this.ColorUtils, false);
        this.ColorUtils.performAttach();
        this.FlutterError.ColorUtils(this.ColorUtils, false);
    }

    private void ToggleMessage() {
        FragmentManager.FlutterError(3);
        Bundle bundle = this.ColorUtils.mSavedFragmentState != null ? this.ColorUtils.mSavedFragmentState.getBundle("savedInstanceState") : null;
        if (!this.ColorUtils.mIsCreated) {
            this.FlutterError.FlutterError(this.ColorUtils, bundle, false);
            this.ColorUtils.performCreate(bundle);
            this.FlutterError.ColorUtils(this.ColorUtils, bundle, false);
        } else {
            this.ColorUtils.mState = 1;
            this.ColorUtils.restoreChildFragmentState();
        }
    }

    private void WakelockPlusApiCompanion() {
        String resourceName;
        if (this.ColorUtils.mFromLayout) {
            return;
        }
        FragmentManager.FlutterError(3);
        ViewGroup viewGroup = null;
        Bundle bundle = this.ColorUtils.mSavedFragmentState != null ? this.ColorUtils.mSavedFragmentState.getBundle("savedInstanceState") : null;
        LayoutInflater layoutInflaterPerformGetLayoutInflater = this.ColorUtils.performGetLayoutInflater(bundle);
        if (this.ColorUtils.mContainer != null) {
            viewGroup = this.ColorUtils.mContainer;
        } else if (this.ColorUtils.mContainerId != 0) {
            if (this.ColorUtils.mContainerId == -1) {
                StringBuilder sb = new StringBuilder("Cannot create fragment ");
                sb.append(this.ColorUtils);
                sb.append(" for a container view with no id");
                throw new IllegalArgumentException(sb.toString());
            }
            viewGroup = (ViewGroup) this.ColorUtils.mFragmentManager.Messages_gKt.ColorUtilsCompanion(this.ColorUtils.mContainerId);
            if (viewGroup == null) {
                if (!this.ColorUtils.mRestored) {
                    try {
                        resourceName = this.ColorUtils.getResources().getResourceName(this.ColorUtils.mContainerId);
                    } catch (Resources.NotFoundException unused) {
                        resourceName = Global.UNKNOWN;
                    }
                    StringBuilder sb2 = new StringBuilder("No view found for id 0x");
                    sb2.append(Integer.toHexString(this.ColorUtils.mContainerId));
                    sb2.append(" (");
                    sb2.append(resourceName);
                    sb2.append(") for fragment ");
                    sb2.append(this.ColorUtils);
                    throw new IllegalArgumentException(sb2.toString());
                }
            } else if (!(viewGroup instanceof FragmentContainerView)) {
                FragmentStrictMode.ColorUtilsCompanion(this.ColorUtils, viewGroup);
            }
        }
        this.ColorUtils.mContainer = viewGroup;
        this.ColorUtils.performCreateView(layoutInflaterPerformGetLayoutInflater, viewGroup, bundle);
        if (this.ColorUtils.mView != null) {
            FragmentManager.FlutterError(3);
            this.ColorUtils.mView.setSaveFromParentEnabled(false);
            this.ColorUtils.mView.setTag(R.id.IsEnabledMessageCompanion, this.ColorUtils);
            if (viewGroup != null) {
                ColorUtilsCompanion();
            }
            if (this.ColorUtils.mHidden) {
                this.ColorUtils.mView.setVisibility(8);
            }
            if (this.ColorUtils.mView.isAttachedToWindow()) {
                ViewCompat.ITrustedWebActivityCallbackDefault(this.ColorUtils.mView);
            } else {
                View view = this.ColorUtils.mView;
                view.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: androidx.fragment.app.FragmentStateManager.1
                    final /* synthetic */ View ColorUtilsCompanion;

                    @Override // android.view.View.OnAttachStateChangeListener
                    public void onViewDetachedFromWindow(View view2) {
                    }

                    AnonymousClass1(View view2) {
                        view = view2;
                    }

                    @Override // android.view.View.OnAttachStateChangeListener
                    public void onViewAttachedToWindow(View view2) {
                        view.removeOnAttachStateChangeListener(this);
                        ViewCompat.ITrustedWebActivityCallbackDefault(view);
                    }
                });
            }
            this.ColorUtils.performViewCreated();
            FragmentLifecycleCallbacksDispatcher fragmentLifecycleCallbacksDispatcher = this.FlutterError;
            Fragment fragment = this.ColorUtils;
            fragmentLifecycleCallbacksDispatcher.IsEnabledMessageCompanion(fragment, fragment.mView, bundle, false);
            int visibility = this.ColorUtils.mView.getVisibility();
            this.ColorUtils.setPostOnViewCreatedAlpha(this.ColorUtils.mView.getAlpha());
            if (this.ColorUtils.mContainer != null && visibility == 0) {
                View viewFindFocus = this.ColorUtils.mView.findFocus();
                if (viewFindFocus != null) {
                    this.ColorUtils.setFocusedView(viewFindFocus);
                    FragmentManager.FlutterError(2);
                }
                this.ColorUtils.mView.setAlpha(0.0f);
            }
        }
        this.ColorUtils.mState = 2;
    }

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentStateManager$1 */
    class AnonymousClass1 implements View.OnAttachStateChangeListener {
        final /* synthetic */ View ColorUtilsCompanion;

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view2) {
        }

        AnonymousClass1(View view2) {
            view = view2;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view2) {
            view.removeOnAttachStateChangeListener(this);
            ViewCompat.ITrustedWebActivityCallbackDefault(view);
        }
    }

    private void IsEnabledMessageCompanion() {
        FragmentManager.FlutterError(3);
        Bundle bundle = this.ColorUtils.mSavedFragmentState != null ? this.ColorUtils.mSavedFragmentState.getBundle("savedInstanceState") : null;
        this.ColorUtils.performActivityCreated(bundle);
        this.FlutterError.IsEnabledMessage(this.ColorUtils, bundle, false);
    }

    private void ICustomTabsCallbackDefault() {
        FragmentManager.FlutterError(3);
        this.ColorUtils.performStart();
        this.FlutterError.WakelockPlusApi(this.ColorUtils, false);
    }

    private void WakelockPlusApiCompanionExternalSyntheticLambda0() {
        FragmentManager.FlutterError(3);
        View focusedView = this.ColorUtils.getFocusedView();
        if (focusedView != null && IsEnabledMessage(focusedView)) {
            focusedView.requestFocus();
            if (FragmentManager.FlutterError(2)) {
                this.ColorUtils.mView.findFocus();
            }
        }
        this.ColorUtils.setFocusedView(null);
        this.ColorUtils.performResume();
        this.FlutterError.WakelockPlusApiCompanion(this.ColorUtils, false);
        FragmentStore fragmentStore = this.IsEnabledMessageCompanion;
        fragmentStore.ColorUtilsCompanion.remove(this.ColorUtils.mWho);
        this.ColorUtils.mSavedFragmentState = null;
        this.ColorUtils.mSavedViewState = null;
        this.ColorUtils.mSavedViewRegistryState = null;
    }

    private boolean IsEnabledMessage(View view) {
        if (view == this.ColorUtils.mView) {
            return true;
        }
        for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            if (parent == this.ColorUtils.mView) {
                return true;
            }
        }
        return false;
    }

    private void WakelockPlusApiCodec() {
        FragmentManager.FlutterError(3);
        this.ColorUtils.performPause();
        this.FlutterError.IsEnabledMessage(this.ColorUtils, false);
    }

    private void _BOUNDARY() {
        FragmentManager.FlutterError(3);
        this.ColorUtils.performStop();
        this.FlutterError.ToggleMessage(this.ColorUtils, false);
    }

    final Bundle FlutterError() {
        Bundle bundle = new Bundle();
        if (this.ColorUtils.mState == -1 && this.ColorUtils.mSavedFragmentState != null) {
            bundle.putAll(this.ColorUtils.mSavedFragmentState);
        }
        bundle.putParcelable("state", new FragmentState(this.ColorUtils));
        if (this.ColorUtils.mState >= 0) {
            Bundle bundle2 = new Bundle();
            this.ColorUtils.performSaveInstanceState(bundle2);
            if (!bundle2.isEmpty()) {
                bundle.putBundle("savedInstanceState", bundle2);
            }
            this.FlutterError.IsEnabledMessageCompanion(this.ColorUtils, bundle2, false);
            Bundle bundle3 = new Bundle();
            SavedStateRegistryController savedStateRegistryController = this.ColorUtils.mSavedStateRegistryController;
            Intrinsics.checkNotNullParameter(bundle3, "");
            savedStateRegistryController.IsEnabledMessageCompanion.IsEnabledMessageCompanion(bundle3);
            if (!bundle3.isEmpty()) {
                bundle.putBundle("registryState", bundle3);
            }
            Bundle bundleICustomTabsServiceStubProxy = this.ColorUtils.mChildFragmentManager.ICustomTabsServiceStubProxy();
            if (!bundleICustomTabsServiceStubProxy.isEmpty()) {
                bundle.putBundle("childFragmentManager", bundleICustomTabsServiceStubProxy);
            }
            if (this.ColorUtils.mView != null) {
                ArtificialStackFrames();
            }
            if (this.ColorUtils.mSavedViewState != null) {
                bundle.putSparseParcelableArray("viewState", this.ColorUtils.mSavedViewState);
            }
            if (this.ColorUtils.mSavedViewRegistryState != null) {
                bundle.putBundle("viewRegistryState", this.ColorUtils.mSavedViewRegistryState);
            }
        }
        if (this.ColorUtils.mArguments != null) {
            bundle.putBundle("arguments", this.ColorUtils.mArguments);
        }
        return bundle;
    }

    private void ArtificialStackFrames() {
        if (this.ColorUtils.mView == null) {
            return;
        }
        if (FragmentManager.FlutterError(2)) {
            View view = this.ColorUtils.mView;
        }
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        this.ColorUtils.mView.saveHierarchyState(sparseArray);
        if (sparseArray.size() > 0) {
            this.ColorUtils.mSavedViewState = sparseArray;
        }
        Bundle bundle = new Bundle();
        SavedStateRegistryController savedStateRegistryController = this.ColorUtils.mViewLifecycleOwner.IsEnabledMessageCompanion;
        Intrinsics.checkNotNullParameter(bundle, "");
        savedStateRegistryController.IsEnabledMessageCompanion.IsEnabledMessageCompanion(bundle);
        if (bundle.isEmpty()) {
            return;
        }
        this.ColorUtils.mSavedViewRegistryState = bundle;
    }

    private void WakelockPlusApiCompanioncodec2() {
        FragmentManager.FlutterError(3);
        if (this.ColorUtils.mContainer != null && this.ColorUtils.mView != null) {
            this.ColorUtils.mContainer.removeView(this.ColorUtils.mView);
        }
        this.ColorUtils.performDestroyView();
        this.FlutterError.ToggleMessageCompanion(this.ColorUtils, false);
        this.ColorUtils.mContainer = null;
        this.ColorUtils.mView = null;
        this.ColorUtils.mViewLifecycleOwner = null;
        this.ColorUtils.mViewLifecycleOwnerLiveData.setValue(null);
        this.ColorUtils.mInLayout = false;
    }

    private void WakelockPlusApi() {
        FragmentManager.FlutterError(3);
        boolean zIsChangingConfigurations = true;
        boolean z = this.ColorUtils.mRemoving && !this.ColorUtils.isInBackStack();
        if (z && !this.ColorUtils.mBeingSaved) {
            this.IsEnabledMessageCompanion.ColorUtilsCompanion.remove(this.ColorUtils.mWho);
        }
        if (z || this.IsEnabledMessageCompanion.IsEnabledMessageCompanion.ColorUtils(this.ColorUtils)) {
            FragmentHostCallback<?> fragmentHostCallback = this.ColorUtils.mHost;
            if (!(fragmentHostCallback instanceof ViewModelStoreOwner)) {
                if (fragmentHostCallback.getIsEnabledMessage() instanceof Activity) {
                    zIsChangingConfigurations = true ^ ((Activity) fragmentHostCallback.getIsEnabledMessage()).isChangingConfigurations();
                }
            } else {
                zIsChangingConfigurations = this.IsEnabledMessageCompanion.IsEnabledMessageCompanion.ColorUtils;
            }
            if ((z && !this.ColorUtils.mBeingSaved) || zIsChangingConfigurations) {
                FragmentManagerViewModel fragmentManagerViewModel = this.IsEnabledMessageCompanion.IsEnabledMessageCompanion;
                Fragment fragment = this.ColorUtils;
                FragmentManager.FlutterError(3);
                fragmentManagerViewModel.ColorUtils(fragment.mWho, false);
            }
            this.ColorUtils.performDestroy();
            this.FlutterError.IsEnabledMessageCompanion(this.ColorUtils, false);
            for (FragmentStateManager fragmentStateManager : this.IsEnabledMessageCompanion.ColorUtils()) {
                if (fragmentStateManager != null) {
                    Fragment fragment2 = fragmentStateManager.ColorUtils;
                    if (this.ColorUtils.mWho.equals(fragment2.mTargetWho)) {
                        fragment2.mTarget = this.ColorUtils;
                        fragment2.mTargetWho = null;
                    }
                }
            }
            if (this.ColorUtils.mTargetWho != null) {
                Fragment fragment3 = this.ColorUtils;
                FragmentStateManager fragmentStateManager2 = this.IsEnabledMessageCompanion.IsEnabledMessage.get(fragment3.mTargetWho);
                fragment3.mTarget = fragmentStateManager2 != null ? fragmentStateManager2.ColorUtils : null;
            }
            this.IsEnabledMessageCompanion.ColorUtilsCompanion(this);
            return;
        }
        if (this.ColorUtils.mTargetWho != null) {
            FragmentStateManager fragmentStateManager3 = this.IsEnabledMessageCompanion.IsEnabledMessage.get(this.ColorUtils.mTargetWho);
            Fragment fragment4 = fragmentStateManager3 != null ? fragmentStateManager3.ColorUtils : null;
            if (fragment4 != null && fragment4.mRetainInstance) {
                this.ColorUtils.mTarget = fragment4;
            }
        }
        this.ColorUtils.mState = 0;
    }

    private void WakelockPlusApiCompanionExternalSyntheticLambda1() {
        FragmentManager.FlutterError(3);
        this.ColorUtils.performDetach();
        this.FlutterError.FlutterError(this.ColorUtils, false);
        this.ColorUtils.mState = -1;
        this.ColorUtils.mHost = null;
        this.ColorUtils.mParentFragment = null;
        this.ColorUtils.mFragmentManager = null;
        if ((!this.ColorUtils.mRemoving || this.ColorUtils.isInBackStack()) && !this.IsEnabledMessageCompanion.IsEnabledMessageCompanion.ColorUtils(this.ColorUtils)) {
            return;
        }
        FragmentManager.FlutterError(3);
        this.ColorUtils.initState();
    }

    final void ColorUtilsCompanion() {
        Fragment fragmentIsEnabledMessage = FragmentManager.IsEnabledMessage(this.ColorUtils.mContainer);
        Fragment parentFragment = this.ColorUtils.getParentFragment();
        if (fragmentIsEnabledMessage != null && !fragmentIsEnabledMessage.equals(parentFragment)) {
            Fragment fragment = this.ColorUtils;
            FragmentStrictMode.IsEnabledMessage(fragment, fragmentIsEnabledMessage, fragment.mContainerId);
        }
        this.ColorUtils.mContainer.addView(this.ColorUtils.mView, this.IsEnabledMessageCompanion.FlutterError(this.ColorUtils));
    }
}
