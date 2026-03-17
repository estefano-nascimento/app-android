package com.appsamurai.storyly.storylypresenter;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.BackStackRecord;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.view.Lifecycle;
import com.appsamurai.storyly.R;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ+\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0003J\u001f\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0006¢\u0006\u0004\b\u001a\u0010\u0003J\r\u0010\u001b\u001a\u00020\u0006¢\u0006\u0004\b\u001b\u0010\u0003J\u0017\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0006H\u0016¢\u0006\u0004\b \u0010\u0003R,\u0010#\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\"\u0018\u00010!8\u0001@\u0001X\u0080\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R,\u0010)\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010!8\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b)\u0010$\u001a\u0004\b*\u0010&\"\u0004\b+\u0010(R*\u0010-\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010,8\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R*\u00103\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010,8\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b3\u0010.\u001a\u0004\b4\u00100\"\u0004\b5\u00102R\u0014\u00108\u001a\u00020\"8CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b6\u00107R\u0014\u0010;\u001a\u00020\u00108CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b9\u0010:R\u0014\u0010=\u001a\u00020<8CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b=\u0010>"}, d2 = {"Lcom/appsamurai/storyly/storylypresenter/StorylyDialogFragment;", "Landroidx/fragment/app/DialogFragment;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", TtmlNode.RUBY_CONTAINER, "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onDestroyView", "Landroidx/fragment/app/Fragment;", "fragment", "", "holder", "showExternalFragment", "(Landroidx/fragment/app/Fragment;Ljava/lang/Integer;)V", "dismissAllFragments", "dismissLatestFragment", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "(Landroid/content/DialogInterface;)V", "onStart", "Ljava/lang/ref/WeakReference;", "Lcom/appsamurai/storyly/core/a;", "internalStorylyDialog", "Ljava/lang/ref/WeakReference;", "getInternalStorylyDialog$storyly_release", "()Ljava/lang/ref/WeakReference;", "setInternalStorylyDialog$storyly_release", "(Ljava/lang/ref/WeakReference;)V", "internalRootView", "getInternalRootView$storyly_release", "setInternalRootView$storyly_release", "Lkotlin/Function0;", "onFragmentDismiss", "Lkotlin/jvm/functions/Function0;", "getOnFragmentDismiss$storyly_release", "()Lkotlin/jvm/functions/Function0;", "setOnFragmentDismiss$storyly_release", "(Lkotlin/jvm/functions/Function0;)V", "onFragmentStart", "getOnFragmentStart$storyly_release", "setOnFragmentStart$storyly_release", "getStorylyDialog", "()Lcom/appsamurai/storyly/core/a;", "storylyDialog", "getRootView", "()Landroid/view/View;", "rootView", "", "isParentActivityRunning", "()Z"}, k = 1, mv = {1, 5, 1})
public final class StorylyDialogFragment extends DialogFragment {
    private WeakReference<View> internalRootView;
    private WeakReference<com.appsamurai.storyly.core.a> internalStorylyDialog;
    private Function0<Unit> onFragmentDismiss;
    private Function0<Unit> onFragmentStart;

    private final View getRootView() {
        WeakReference<View> weakReference = this.internalRootView;
        View view = weakReference == null ? null : weakReference.get();
        Intrinsics.checkNotNull(view);
        Intrinsics.checkNotNullExpressionValue(view, "");
        return view;
    }

    private final com.appsamurai.storyly.core.a getStorylyDialog() {
        WeakReference<com.appsamurai.storyly.core.a> weakReference = this.internalStorylyDialog;
        com.appsamurai.storyly.core.a aVar = weakReference == null ? null : weakReference.get();
        Intrinsics.checkNotNull(aVar);
        Intrinsics.checkNotNullExpressionValue(aVar, "");
        return aVar;
    }

    private final boolean isParentActivityRunning() {
        Lifecycle lifecycle;
        Lifecycle.State state;
        FragmentActivity activity = getActivity();
        if (activity == null || (lifecycle = activity.getLifecycle()) == null || (state = lifecycle.getState()) == null) {
            return false;
        }
        return state.isAtLeast(Lifecycle.State.RESUMED);
    }

    public final void dismissAllFragments() {
        if (isAdded() && isParentActivityRunning() && !getChildFragmentManager().ToggleMessage.ColorUtilsCompanion().isEmpty()) {
            BackStackRecord backStackRecord = new BackStackRecord(getChildFragmentManager());
            List<Fragment> listColorUtilsCompanion = getChildFragmentManager().ToggleMessage.ColorUtilsCompanion();
            Intrinsics.checkNotNullExpressionValue(listColorUtilsCompanion, "");
            Iterator<T> it = listColorUtilsCompanion.iterator();
            while (it.hasNext()) {
                backStackRecord.ColorUtils((Fragment) it.next());
            }
            backStackRecord.FlutterError();
            if (getStorylyDialog().isShowing()) {
                getStorylyDialog().b();
            }
        }
    }

    public final void dismissLatestFragment() {
        if (isAdded() && isParentActivityRunning()) {
            List<Fragment> listColorUtilsCompanion = getChildFragmentManager().ToggleMessage.ColorUtilsCompanion();
            Intrinsics.checkNotNullExpressionValue(listColorUtilsCompanion, "");
            Fragment fragment = (Fragment) CollectionsKt.lastOrNull((List) listColorUtilsCompanion);
            if (fragment == null) {
                return;
            }
            new BackStackRecord(getChildFragmentManager()).ColorUtils(fragment).ColorUtilsCompanion();
            if (getChildFragmentManager().ToggleMessage.ColorUtilsCompanion().size() == 0) {
                getStorylyDialog().b();
            }
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (this.internalStorylyDialog == null) {
            dismiss();
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle savedInstanceState) {
        return getStorylyDialog();
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "");
        getStorylyDialog().setContentView(R.layout.st_empty_dialog);
        return getRootView();
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "");
        Function0<Unit> function0 = this.onFragmentDismiss;
        if (function0 != null) {
            function0.invoke();
        }
        super.onDismiss(dialog);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        Function0<Unit> function0 = this.onFragmentStart;
        if (function0 != null) {
            function0.invoke();
        }
        super.onStart();
    }

    public final void showExternalFragment(Fragment fragment, Integer holder) {
        Intrinsics.checkNotNullParameter(fragment, "");
        if (isAdded() && isParentActivityRunning() && holder != null) {
            getStorylyDialog().a();
            BackStackRecord backStackRecord = new BackStackRecord(getChildFragmentManager());
            if (!backStackRecord.ToggleMessage) {
                throw new IllegalStateException("This FragmentTransaction is not allowed to be added to the back stack.");
            }
            backStackRecord.ColorUtils = true;
            backStackRecord.ArtificialStackFrames = null;
            backStackRecord.ColorUtils(holder.intValue(), fragment, null, 1);
            backStackRecord.FlutterError();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        this.internalStorylyDialog = null;
        this.internalRootView = null;
        super.onDestroyView();
    }

    public final void setOnFragmentStart$storyly_release(Function0<Unit> function0) {
        this.onFragmentStart = function0;
    }

    public final void setOnFragmentDismiss$storyly_release(Function0<Unit> function0) {
        this.onFragmentDismiss = function0;
    }

    public final void setInternalStorylyDialog$storyly_release(WeakReference<com.appsamurai.storyly.core.a> weakReference) {
        this.internalStorylyDialog = weakReference;
    }

    public final void setInternalRootView$storyly_release(WeakReference<View> weakReference) {
        this.internalRootView = weakReference;
    }

    public final Function0<Unit> getOnFragmentStart$storyly_release() {
        return this.onFragmentStart;
    }

    public final Function0<Unit> getOnFragmentDismiss$storyly_release() {
        return this.onFragmentDismiss;
    }

    public final WeakReference<com.appsamurai.storyly.core.a> getInternalStorylyDialog$storyly_release() {
        return this.internalStorylyDialog;
    }

    public final WeakReference<View> getInternalRootView$storyly_release() {
        return this.internalRootView;
    }
}
