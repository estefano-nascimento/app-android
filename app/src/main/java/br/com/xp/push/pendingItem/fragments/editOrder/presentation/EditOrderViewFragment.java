package br.com.xp.push.pendingItem.fragments.editOrder.presentation;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import br.com.xp.components.keyboard.model.Key;
import br.com.xp.push.R;
import br.com.xp.push.databinding.FragmentEditOrderViewBinding;
import br.com.xp.push.pendingItem.fragments.base.BasePendingItemFragment;
import br.com.xp.push.pendingItem.fragments.editOrder.data.EditOrderAnalytics;
import br.com.xp.push.pendingItem.fragments.editOrder.domain.EditOrderViewContract;
import br.com.xp.push.pendingItem.presentation.view.PendingItemsViewActivity;
import br.com.xp.push.summary.domain.model.PendingEditOrderItem;
import br.com.xp.push.summary.domain.model.PendingItem;
import br.com.xp.push.summary.domain.model.PendingItemContent;
import br.com.xp.shared.extensions.ContextExtensionKt;
import br.com.xp.shared.extensions.StringExtensionsKt;
import br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt;
import br.com.xpinc.mobile.commons.flutter.crossing.FlutterCrossingManager;
import br.com.xpinc.mobile.commons.navigation.internal.Navigator;
import com.dynatrace.android.callback.Callback;
import com.google.firebase.firestore.local.SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0;
import com.xpinc.soma.buttons.SomaButton;
import java.util.ArrayList;
import java.util.Arrays;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 P2\u00020\u00012\u00020\u0002:\u0001PB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J-\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J3\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00112\u001a\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012j\n\u0012\u0004\u0012\u00020\u0013\u0018\u0001`\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0019\u0010\u0004J\u0017\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001d\u0010\u0004J\r\u0010\u001e\u001a\u00020\u000e¢\u0006\u0004\b\u001e\u0010\u0004J\u001f\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u001f2\u0006\u0010\b\u001a\u00020 H\u0016¢\u0006\u0004\b\u0017\u0010!J\u000f\u0010\u0015\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0015\u0010\u0004J\u000f\u0010\"\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\"\u0010\u0004J\u001f\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u001a2\u0006\u0010\b\u001a\u00020\u001fH\u0016¢\u0006\u0004\b\u0017\u0010#J\u001f\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u001a2\u0006\u0010\b\u001a\u00020\u001fH\u0016¢\u0006\u0004\b\u001b\u0010#J\u001f\u0010$\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u001a2\u0006\u0010\b\u001a\u00020\u001fH\u0016¢\u0006\u0004\b$\u0010#J\u001f\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u001a2\u0006\u0010\b\u001a\u00020\u001fH\u0016¢\u0006\u0004\b\u0015\u0010#J\u001f\u0010\"\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u001f2\u0006\u0010\b\u001a\u00020\u001fH\u0016¢\u0006\u0004\b\"\u0010%J\u000f\u0010$\u001a\u00020\u000eH\u0016¢\u0006\u0004\b$\u0010\u0004J)\u0010(\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020&2\u0006\u0010\b\u001a\u00020&2\b\u0010\n\u001a\u0004\u0018\u00010'H\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010\u001b\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001b\u0010\u0004J\u000f\u0010\u0017\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0017\u0010\u0004J\u001f\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020&2\u0006\u0010\b\u001a\u00020&H\u0016¢\u0006\u0004\b\u001b\u0010*J\u001f\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u001f2\u0006\u0010\b\u001a\u00020\u001fH\u0016¢\u0006\u0004\b\u0015\u0010%R\"\u0010,\u001a\u00020+8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\"\u00103\u001a\u0002028\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\"\u0010:\u001a\u0002098\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\"\u0010A\u001a\u00020@8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\"\u0010H\u001a\u00020G8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\u0018\u0010\"\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010O"}, d2 = {"Lbr/com/xp/push/pendingItem/fragments/editOrder/presentation/EditOrderViewFragment;", "Lbr/com/xp/push/pendingItem/fragments/base/BasePendingItemFragment;", "Lbr/com/xp/push/pendingItem/fragments/editOrder/domain/EditOrderViewContract$IView;", "<init>", "()V", "Landroid/view/LayoutInflater;", "p0", "Landroid/view/ViewGroup;", "p1", "Landroid/os/Bundle;", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lbr/com/xp/push/summary/domain/model/PendingItem;", "Ljava/util/ArrayList;", "Lbr/com/xp/components/keyboard/model/Key;", "Lkotlin/collections/ColorUtilsCompanion;", "ColorUtils", "(Lbr/com/xp/push/summary/domain/model/PendingItem;Ljava/util/ArrayList;)V", "FlutterError", "(Lbr/com/xp/push/summary/domain/model/PendingItem;)V", "onDestroyView", "Lbr/com/xp/push/summary/domain/model/PendingEditOrderItem;", "IsEnabledMessage", "(Lbr/com/xp/push/summary/domain/model/PendingEditOrderItem;)V", "ToggleMessage", "ToggleMessageCompanion", "", "", "(Ljava/lang/String;Z)V", "ColorUtilsCompanion", "(Lbr/com/xp/push/summary/domain/model/PendingEditOrderItem;Ljava/lang/String;)V", "IsEnabledMessageCompanion", "(Ljava/lang/String;Ljava/lang/String;)V", "", "Landroid/content/Intent;", "onActivityResult", "(IILandroid/content/Intent;)V", "(II)V", "Lbr/com/xp/push/pendingItem/fragments/editOrder/domain/EditOrderViewContract$IPresenter;", "presenter", "Lbr/com/xp/push/pendingItem/fragments/editOrder/domain/EditOrderViewContract$IPresenter;", "getPresenter", "()Lbr/com/xp/push/pendingItem/fragments/editOrder/domain/EditOrderViewContract$IPresenter;", "setPresenter", "(Lbr/com/xp/push/pendingItem/fragments/editOrder/domain/EditOrderViewContract$IPresenter;)V", "Lbr/com/xpinc/mobile/commons/flutter/crossing/FlutterCrossingManager;", "flutterCrossingManager", "Lbr/com/xpinc/mobile/commons/flutter/crossing/FlutterCrossingManager;", "getFlutterCrossingManager", "()Lbr/com/xpinc/mobile/commons/flutter/crossing/FlutterCrossingManager;", "setFlutterCrossingManager", "(Lbr/com/xpinc/mobile/commons/flutter/crossing/FlutterCrossingManager;)V", "Lbr/com/xp/push/pendingItem/fragments/editOrder/presentation/EditOrderViewNavigation;", "navigator", "Lbr/com/xp/push/pendingItem/fragments/editOrder/presentation/EditOrderViewNavigation;", "getNavigator", "()Lbr/com/xp/push/pendingItem/fragments/editOrder/presentation/EditOrderViewNavigation;", "setNavigator", "(Lbr/com/xp/push/pendingItem/fragments/editOrder/presentation/EditOrderViewNavigation;)V", "Lbr/com/xp/push/pendingItem/fragments/editOrder/data/EditOrderAnalytics;", "analytics", "Lbr/com/xp/push/pendingItem/fragments/editOrder/data/EditOrderAnalytics;", "getAnalytics", "()Lbr/com/xp/push/pendingItem/fragments/editOrder/data/EditOrderAnalytics;", "setAnalytics", "(Lbr/com/xp/push/pendingItem/fragments/editOrder/data/EditOrderAnalytics;)V", "Lbr/com/xpinc/mobile/commons/navigation/internal/Navigator;", "navDirecionNavigator", "Lbr/com/xpinc/mobile/commons/navigation/internal/Navigator;", "getNavDirecionNavigator", "()Lbr/com/xpinc/mobile/commons/navigation/internal/Navigator;", "setNavDirecionNavigator", "(Lbr/com/xpinc/mobile/commons/navigation/internal/Navigator;)V", "Lbr/com/xp/push/databinding/FragmentEditOrderViewBinding;", "Lbr/com/xp/push/databinding/FragmentEditOrderViewBinding;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class EditOrderViewFragment extends BasePendingItemFragment implements EditOrderViewContract.IView {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private FragmentEditOrderViewBinding ColorUtilsCompanion;

    @Inject
    public EditOrderAnalytics analytics;

    @Inject
    public FlutterCrossingManager flutterCrossingManager;

    @Inject
    public Navigator navDirecionNavigator;

    @Inject
    public EditOrderViewNavigation navigator;

    @Inject
    public EditOrderViewContract.IPresenter presenter;

    public static /* synthetic */ Object ColorUtils(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i3;
        int i8 = ~i4;
        int i9 = (~(i7 | i8)) | i2;
        int i10 = i8 | i2;
        int i11 = (~((~i2) | i3)) | (~i10);
        int i12 = (~(i4 | i7 | i2)) | (~(i10 | i3));
        int i13 = i2 + i3 + i5 + (528639218 * i) + ((-532493036) * i6);
        int i14 = i13 * i13;
        int i15 = ((i2 * 873666089) - 1460666368) + (873666089 * i3) + ((-875965520) * i9) + (437982760 * i11) + ((-437982760) * i12) + (435683328 * i5) + (1819279360 * i) + ((-1621098496) * i6) + (586088448 * i14);
        int i16 = (i2 * (-1573143961)) + 2078511484 + (i3 * (-1573143961)) + (i9 * 1872) + (i11 * (-936)) + (i12 * 936) + (i5 * (-1573143025)) + (i * 123045422) + (i6 * (-1548035028)) + (i14 * 1845559296);
        int i17 = i15 + (i16 * i16 * 1848705024);
        return i17 != 1 ? i17 != 2 ? i17 != 3 ? i17 != 4 ? i17 != 5 ? ColorUtils(objArr) : WakelockPlusApi(objArr) : IsEnabledMessage(objArr) : FlutterError(objArr) : ColorUtilsCompanion(objArr) : IsEnabledMessageCompanion(objArr);
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xp/push/pendingItem/fragments/editOrder/presentation/EditOrderViewFragment$Companion;", "", "<init>", "()V", "Lbr/com/xp/push/summary/domain/model/PendingItem;", "p0", "Landroidx/fragment/app/Fragment;", "IsEnabledMessage", "(Lbr/com/xp/push/summary/domain/model/PendingItem;)Landroidx/fragment/app/Fragment;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int FlutterError = 1;
        private static int IsEnabledMessage;

        private Companion() {
        }

        public static Fragment IsEnabledMessage(PendingItem p0) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            EditOrderViewFragment editOrderViewFragment = new EditOrderViewFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable("pending_item", p0);
            editOrderViewFragment.setArguments(bundle);
            EditOrderViewFragment editOrderViewFragment2 = editOrderViewFragment;
            int i2 = IsEnabledMessage + 111;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return editOrderViewFragment2;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0022, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0023, code lost:
    
        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("");
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0029, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0014, code lost:
    
        if (r1 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0019, code lost:
    
        if (r1 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001b, code lost:
    
        r2 = r2 + 119;
        br.com.xp.push.pendingItem.fragments.editOrder.presentation.EditOrderViewFragment.IsEnabledMessage = r2 % 128;
        r2 = r2 % 2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final br.com.xp.push.pendingItem.fragments.editOrder.domain.EditOrderViewContract.IPresenter getPresenter() {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.push.pendingItem.fragments.editOrder.presentation.EditOrderViewFragment.IsEnabledMessage
            int r1 = r1 + 11
            int r2 = r1 % 128
            br.com.xp.push.pendingItem.fragments.editOrder.presentation.EditOrderViewFragment.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L17
            br.com.xp.push.pendingItem.fragments.editOrder.domain.EditOrderViewContract$IPresenter r1 = r4.presenter
            r3 = 74
            int r3 = r3 / 0
            if (r1 == 0) goto L23
            goto L1b
        L17:
            br.com.xp.push.pendingItem.fragments.editOrder.domain.EditOrderViewContract$IPresenter r1 = r4.presenter
            if (r1 == 0) goto L23
        L1b:
            int r2 = r2 + 119
            int r3 = r2 % 128
            br.com.xp.push.pendingItem.fragments.editOrder.presentation.EditOrderViewFragment.IsEnabledMessage = r3
            int r2 = r2 % r0
            return r1
        L23:
            java.lang.String r0 = ""
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.push.pendingItem.fragments.editOrder.presentation.EditOrderViewFragment.getPresenter():br.com.xp.push.pendingItem.fragments.editOrder.domain.EditOrderViewContract$IPresenter");
    }

    public final FlutterCrossingManager getFlutterCrossingManager() {
        int i = 2 % 2;
        FlutterCrossingManager flutterCrossingManager = this.flutterCrossingManager;
        if (flutterCrossingManager != null) {
            int i2 = ColorUtilsCompanion + 27;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 87 / 0;
            }
            return flutterCrossingManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        int i4 = ColorUtilsCompanion + 23;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    public final EditOrderViewNavigation getNavigator() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 51;
        IsEnabledMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        EditOrderViewNavigation editOrderViewNavigation = this.navigator;
        if (editOrderViewNavigation != null) {
            return editOrderViewNavigation;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        int i3 = IsEnabledMessage + 123;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return null;
    }

    public final EditOrderAnalytics getAnalytics() {
        int i = 2 % 2;
        EditOrderAnalytics editOrderAnalytics = this.analytics;
        Object obj = null;
        if (editOrderAnalytics == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i2 = ColorUtilsCompanion + 53;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return null;
        }
        int i4 = IsEnabledMessage + 73;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return editOrderAnalytics;
        }
        obj.hashCode();
        throw null;
    }

    public final Navigator getNavDirecionNavigator() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 91;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        Navigator navigator = this.navDirecionNavigator;
        Object obj = null;
        if (navigator == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i5 = i3 + 119;
        int i6 = i5 % 128;
        ColorUtilsCompanion = i6;
        int i7 = i5 % 2;
        int i8 = i6 + 115;
        IsEnabledMessage = i8 % 128;
        if (i8 % 2 == 0) {
            return navigator;
        }
        obj.hashCode();
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        ConstraintLayout constraintLayoutColorUtilsCompanion;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 63;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        FragmentEditOrderViewBinding fragmentEditOrderViewBindingFlutterError = FragmentEditOrderViewBinding.FlutterError(getLayoutInflater(), p1);
        this.ColorUtilsCompanion = fragmentEditOrderViewBindingFlutterError;
        if (fragmentEditOrderViewBindingFlutterError != null) {
            int i4 = IsEnabledMessage + 47;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            constraintLayoutColorUtilsCompanion = fragmentEditOrderViewBindingFlutterError.ColorUtilsCompanion();
        } else {
            constraintLayoutColorUtilsCompanion = null;
        }
        ConstraintLayout constraintLayout = constraintLayoutColorUtilsCompanion;
        int i6 = IsEnabledMessage + 23;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 13 / 0;
        }
        return constraintLayout;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        EditOrderViewFragment editOrderViewFragment;
        EditOrderViewFragment editOrderViewFragment2 = (EditOrderViewFragment) objArr[0];
        PendingItem pendingItem = (PendingItem) objArr[1];
        int i = 2;
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 117;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            Intrinsics.checkNotNullParameter(editOrderViewFragment2, "");
            editOrderViewFragment = editOrderViewFragment2;
            i = 5;
        } else {
            Intrinsics.checkNotNullParameter(editOrderViewFragment2, "");
            editOrderViewFragment = editOrderViewFragment2;
        }
        BasePendingItemFragment.ColorUtilsCompanion$default(editOrderViewFragment, pendingItem, null, i, null);
        return null;
    }

    private static final void IsEnabledMessageCompanion(EditOrderViewFragment editOrderViewFragment, PendingItem pendingItem) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 35;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(editOrderViewFragment, "");
        editOrderViewFragment.ColorUtilsCompanion(pendingItem);
        int i4 = IsEnabledMessage + 23;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0082 A[PHI: r5
      0x0082: PHI (r5v10 br.com.xp.push.databinding.FragmentEditOrderViewBinding) = 
      (r5v9 br.com.xp.push.databinding.FragmentEditOrderViewBinding)
      (r5v14 br.com.xp.push.databinding.FragmentEditOrderViewBinding)
     binds: [B:18:0x0080, B:15:0x0065] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onViewCreated(android.view.View r5, android.os.Bundle r6) {
        /*
            Method dump skipped, instruction units count: 209
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.push.pendingItem.fragments.editOrder.presentation.EditOrderViewFragment.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        EditOrderViewFragment editOrderViewFragment = (EditOrderViewFragment) objArr[0];
        PendingItem pendingItem = (PendingItem) objArr[1];
        ArrayList<Key> arrayList = (ArrayList) objArr[2];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 13;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(pendingItem, "");
        editOrderViewFragment.ColorUtilsCompanion(pendingItem, arrayList);
        int i4 = ColorUtilsCompanion + 41;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return null;
        }
        throw null;
    }

    @Override // br.com.xp.push.pendingItem.fragments.editOrder.domain.EditOrderViewContract.IView
    public final void FlutterError(PendingItem p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 103;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            ColorUtilsCompanion(p0);
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            ColorUtilsCompanion(p0);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    private static /* synthetic */ Object WakelockPlusApi(Object[] objArr) {
        EditOrderViewFragment editOrderViewFragment = (EditOrderViewFragment) objArr[0];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 73;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onDestroyView();
        editOrderViewFragment.ColorUtilsCompanion = null;
        if (i3 == 0) {
            throw null;
        }
        int i4 = ColorUtilsCompanion + 107;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return null;
        }
        throw null;
    }

    private static final void ColorUtilsCompanion(EditOrderViewFragment editOrderViewFragment, PendingEditOrderItem pendingEditOrderItem) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 125;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(editOrderViewFragment, "");
            Intrinsics.checkNotNullParameter(pendingEditOrderItem, "");
            editOrderViewFragment.getPresenter().IsEnabledMessage(pendingEditOrderItem);
        } else {
            Intrinsics.checkNotNullParameter(editOrderViewFragment, "");
            Intrinsics.checkNotNullParameter(pendingEditOrderItem, "");
            editOrderViewFragment.getPresenter().IsEnabledMessage(pendingEditOrderItem);
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0029 A[PHI: r1
      0x0029: PHI (r1v5 br.com.xp.push.databinding.FragmentEditOrderViewBinding) = 
      (r1v4 br.com.xp.push.databinding.FragmentEditOrderViewBinding)
      (r1v10 br.com.xp.push.databinding.FragmentEditOrderViewBinding)
     binds: [B:8:0x0027, B:5:0x001c] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // br.com.xp.push.pendingItem.fragments.editOrder.domain.EditOrderViewContract.IView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void IsEnabledMessage(final br.com.xp.push.summary.domain.model.PendingEditOrderItem r6) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.push.pendingItem.fragments.editOrder.presentation.EditOrderViewFragment.ColorUtilsCompanion
            int r1 = r1 + 27
            int r2 = r1 % 128
            br.com.xp.push.pendingItem.fragments.editOrder.presentation.EditOrderViewFragment.IsEnabledMessage = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 == 0) goto L1f
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r2)
            r5.ToggleMessageCompanion()
            br.com.xp.push.databinding.FragmentEditOrderViewBinding r1 = r5.ColorUtilsCompanion
            r2 = 69
            int r2 = r2 / 0
            if (r1 == 0) goto L68
            goto L29
        L1f:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r2)
            r5.ToggleMessageCompanion()
            br.com.xp.push.databinding.FragmentEditOrderViewBinding r1 = r5.ColorUtilsCompanion
            if (r1 == 0) goto L68
        L29:
            android.widget.TextView r2 = r1.WakelockPlusApiCompanioncodec2
            java.lang.String r3 = r6.getSummaryTitle()
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            r2.setText(r3)
            java.util.List r2 = r6.getAdditionalData()
            br.com.xp.components.SimpleAdditionalDataAdapter r3 = new br.com.xp.components.SimpleAdditionalDataAdapter
            r4 = 1
            r3.<init>(r2, r4)
            androidx.recyclerview.widget.LinearLayoutManager r2 = new androidx.recyclerview.widget.LinearLayoutManager
            android.content.Context r4 = r5.getContext()
            r2.<init>(r4)
            androidx.recyclerview.widget.RecyclerView r4 = r1.WakelockPlusApiCompanion
            androidx.recyclerview.widget.RecyclerView$LayoutManager r2 = (androidx.recyclerview.widget.RecyclerView.LayoutManager) r2
            r4.setLayoutManager(r2)
            androidx.recyclerview.widget.RecyclerView r2 = r1.WakelockPlusApiCompanion
            androidx.recyclerview.widget.RecyclerView$Adapter r3 = (androidx.recyclerview.widget.RecyclerView.Adapter) r3
            r2.setAdapter(r3)
            com.xpinc.soma.buttons.SomaButton r1 = r1.IsEnabledMessageCompanion
            br.com.xp.push.pendingItem.fragments.editOrder.presentation.EditOrderViewFragment$$ExternalSyntheticLambda1 r2 = new br.com.xp.push.pendingItem.fragments.editOrder.presentation.EditOrderViewFragment$$ExternalSyntheticLambda1
            r2.<init>()
            r1.setOnClickListener(r2)
            int r1 = br.com.xp.push.pendingItem.fragments.editOrder.presentation.EditOrderViewFragment.ColorUtilsCompanion
            int r1 = r1 + 103
            int r2 = r1 % 128
            br.com.xp.push.pendingItem.fragments.editOrder.presentation.EditOrderViewFragment.IsEnabledMessage = r2
            int r1 = r1 % r0
        L68:
            br.com.xp.push.pendingItem.fragments.editOrder.data.EditOrderAnalytics r0 = r5.getAnalytics()
            br.com.xp.push.summary.domain.model.EditPendingOrder r6 = r6.getOrder()
            int r6 = r6.getProductType()
            r0.FlutterError(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.push.pendingItem.fragments.editOrder.presentation.EditOrderViewFragment.IsEnabledMessage(br.com.xp.push.summary.domain.model.PendingEditOrderItem):void");
    }

    @Override // br.com.xp.push.pendingItem.fragments.editOrder.domain.EditOrderViewContract.IView
    public final void ToggleMessage() {
        int i = 2 % 2;
        FragmentEditOrderViewBinding fragmentEditOrderViewBinding = this.ColorUtilsCompanion;
        if (fragmentEditOrderViewBinding != null) {
            int i2 = ColorUtilsCompanion + 53;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                fragmentEditOrderViewBinding.ColorUtilsCompanion.FlutterError().setVisibility(1);
                fragmentEditOrderViewBinding.Messages_gKt.setVisibility(117);
                fragmentEditOrderViewBinding.IsEnabledMessageCompanion.setVisibility(98);
                fragmentEditOrderViewBinding.ColorUtils.setVisibility(33);
            } else {
                fragmentEditOrderViewBinding.ColorUtilsCompanion.FlutterError().setVisibility(0);
                fragmentEditOrderViewBinding.Messages_gKt.setVisibility(8);
                fragmentEditOrderViewBinding.IsEnabledMessageCompanion.setVisibility(8);
                fragmentEditOrderViewBinding.ColorUtils.setVisibility(8);
            }
        }
        int i3 = ColorUtilsCompanion + 29;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
    }

    private void ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 45;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        FragmentEditOrderViewBinding fragmentEditOrderViewBinding = this.ColorUtilsCompanion;
        if (fragmentEditOrderViewBinding != null) {
            int i4 = i3 + 91;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            fragmentEditOrderViewBinding.ColorUtilsCompanion.FlutterError().setVisibility(8);
            fragmentEditOrderViewBinding.Messages_gKt.setVisibility(0);
        }
    }

    @Override // br.com.xp.push.pendingItem.fragments.editOrder.domain.EditOrderViewContract.IView
    public final void FlutterError(String p0, final boolean p1) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 15;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        FragmentEditOrderViewBinding fragmentEditOrderViewBinding = this.ColorUtilsCompanion;
        if (fragmentEditOrderViewBinding != null) {
            fragmentEditOrderViewBinding.IsEnabledMessage.setVisibility(0);
            fragmentEditOrderViewBinding.IsEnabledMessage.setText(p0);
            fragmentEditOrderViewBinding.IsEnabledMessage.setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.push.pendingItem.fragments.editOrder.presentation.EditOrderViewFragment$$ExternalSyntheticLambda2
                private static int FlutterError = 0;
                private static int IsEnabledMessage = 1;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i3 = 2 % 2;
                    int i4 = FlutterError + 61;
                    IsEnabledMessage = i4 % 128;
                    int i5 = i4 % 2;
                    EditOrderViewFragment.m357$r8$lambda$QHLZpV6A2QpSs6FKI7kURmjhaU(this.IsEnabledMessageCompanion, p1, view);
                    int i6 = FlutterError + 89;
                    IsEnabledMessage = i6 % 128;
                    int i7 = i6 % 2;
                }
            });
            int i3 = IsEnabledMessage + 111;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
        }
    }

    private static final void IsEnabledMessageCompanion(EditOrderViewFragment editOrderViewFragment, boolean z) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 113;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(editOrderViewFragment, "");
            editOrderViewFragment.getPresenter().FlutterError(z);
            int i3 = 0 / 0;
        } else {
            Intrinsics.checkNotNullParameter(editOrderViewFragment, "");
            editOrderViewFragment.getPresenter().FlutterError(z);
        }
        int i4 = IsEnabledMessage + 23;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xp.push.pendingItem.fragments.editOrder.domain.EditOrderViewContract.IView
    public final void ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 69;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            int i4 = ColorUtilsCompanion + 115;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            activity.finish();
            if (i5 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }
        int i6 = ColorUtilsCompanion + 25;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 79 / 0;
        }
    }

    @Override // br.com.xp.push.pendingItem.fragments.editOrder.domain.EditOrderViewContract.IView
    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 39;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.onBackPressed();
            int i4 = IsEnabledMessage + 7;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0064 A[PHI: r2
      0x0064: PHI (r2v12 android.content.Context) = (r2v11 android.content.Context), (r2v13 android.content.Context) binds: [B:14:0x0062, B:11:0x005b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    @Override // br.com.xp.push.pendingItem.fragments.editOrder.domain.EditOrderViewContract.IView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void FlutterError(br.com.xp.push.summary.domain.model.PendingEditOrderItem r13, java.lang.String r14) {
        /*
            Method dump skipped, instruction units count: 215
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.push.pendingItem.fragments.editOrder.presentation.EditOrderViewFragment.FlutterError(br.com.xp.push.summary.domain.model.PendingEditOrderItem, java.lang.String):void");
    }

    @Override // br.com.xp.push.pendingItem.fragments.editOrder.domain.EditOrderViewContract.IView
    public final void IsEnabledMessage(PendingEditOrderItem p0, String p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Pair<Boolean, String> pairIsEnabledMessageCompanion = getPresenter().IsEnabledMessageCompanion(p0.getOrder().getProductType(), p0.getOrder().getDeeplink());
        Unit unit = null;
        if (!pairIsEnabledMessageCompanion.getFirst().booleanValue() || pairIsEnabledMessageCompanion.getSecond().length() <= 0) {
            pairIsEnabledMessageCompanion = null;
        }
        if (pairIsEnabledMessageCompanion != null) {
            int i2 = IsEnabledMessage + 89;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Context context = getContext();
            if (context != null) {
                int i4 = IsEnabledMessage + 19;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                DeeplinkExtensionsKt.IsEnabledMessage(DeeplinkExtensionsKt.ColorUtils(StringExtensionsKt.IsEnabledMessage(pairIsEnabledMessageCompanion.getSecond())), context);
                unit = Unit.INSTANCE;
            }
            if (unit != null) {
                return;
            }
        }
        getNavigator().ColorUtils(this, p0.getOrder().getAssetId(), p0.getOrder().getProductType(), p0.getOrder().getAssetName(), p0.getOrder().getAmount(), p1, 1238, p0.getOrder().getSchedule());
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        EditOrderViewFragment editOrderViewFragment = (EditOrderViewFragment) objArr[0];
        PendingEditOrderItem pendingEditOrderItem = (PendingEditOrderItem) objArr[1];
        String str = (String) objArr[2];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 69;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(pendingEditOrderItem, "");
            Intrinsics.checkNotNullParameter(str, "");
            editOrderViewFragment.getContext();
            throw null;
        }
        Intrinsics.checkNotNullParameter(pendingEditOrderItem, "");
        Intrinsics.checkNotNullParameter(str, "");
        Context context = editOrderViewFragment.getContext();
        if (context != null) {
            FlutterCrossingManager flutterCrossingManager = editOrderViewFragment.getFlutterCrossingManager();
            String str2 = String.format("/digital_usa/advised_trading?notificationId=%s&draftOrderId=%s&isInternalDeeplink=true", Arrays.copyOf(new Object[]{str, pendingEditOrderItem.getOrder().getAssetId()}, 2));
            Intrinsics.checkNotNullExpressionValue(str2, "");
            FlutterCrossingManager.DefaultImpls.crossToFlutter$default(flutterCrossingManager, context, str2, false, 4, null);
        }
        int i3 = ColorUtilsCompanion + 19;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 97 / 0;
        }
        return null;
    }

    @Override // br.com.xp.push.pendingItem.fragments.editOrder.domain.EditOrderViewContract.IView
    public final void ColorUtils(PendingEditOrderItem p0, String p1) {
        Context context;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 29;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        ColorUtils();
        if (!Intrinsics.areEqual(p0.getOrder().getOrderType(), PendingItemContent.TYPE_REDEMPTION)) {
            Context context2 = getContext();
            if (context2 != null) {
                int i4 = ColorUtilsCompanion + 57;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                FlutterCrossingManager flutterCrossingManager = getFlutterCrossingManager();
                String str = String.format("/exchange/send?originType=push&productType=investment&accountType=investment&notificationId=%s", Arrays.copyOf(new Object[]{p1}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "");
                FlutterCrossingManager.DefaultImpls.crossToFlutter$default(flutterCrossingManager, context2, str, false, 4, null);
                return;
            }
            return;
        }
        int i6 = ColorUtilsCompanion + 37;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 != 0) {
            context = getContext();
            int i7 = 95 / 0;
            if (context == null) {
                return;
            }
        } else {
            context = getContext();
            if (context == null) {
                return;
            }
        }
        Context context3 = context;
        int i8 = ColorUtilsCompanion + 33;
        IsEnabledMessage = i8 % 128;
        int i9 = i8 % 2;
        FlutterCrossingManager flutterCrossingManager2 = getFlutterCrossingManager();
        String str2 = String.format("/exchange/redeem?originType=push&productType=investment&accountType=investment&notificationId=%s", Arrays.copyOf(new Object[]{p1}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "");
        FlutterCrossingManager.DefaultImpls.crossToFlutter$default(flutterCrossingManager2, context3, str2, false, 4, null);
    }

    @Override // br.com.xp.push.pendingItem.fragments.editOrder.domain.EditOrderViewContract.IView
    public final void ColorUtilsCompanion(String p0, String p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        FragmentActivity activity = getActivity();
        if (activity != null) {
            int i2 = IsEnabledMessage + 103;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                activity.finish();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            activity.finish();
        }
        Context context = getContext();
        if (context != null) {
            int i3 = IsEnabledMessage + 33;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            FlutterCrossingManager flutterCrossingManager = getFlutterCrossingManager();
            String str = String.format("/digital_usa/notifications?notificationId=%s&type=%s", Arrays.copyOf(new Object[]{p1, p0}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "");
            FlutterCrossingManager.DefaultImpls.crossToFlutter$default(flutterCrossingManager, context, str, false, 4, null);
        }
    }

    @Override // br.com.xp.push.pendingItem.fragments.editOrder.domain.EditOrderViewContract.IView
    public final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 15;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
        Intent intentFlutterError = DeeplinkExtensionsKt.FlutterError(StringExtensionsKt.IsEnabledMessage("appxpinvestimentos://home-tabbar"), (Function1<? super Intent, Unit>) new Function1() { // from class: br.com.xp.push.pendingItem.fragments.editOrder.presentation.EditOrderViewFragment$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i4 = 2 % 2;
                int i5 = IsEnabledMessageCompanion + 1;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                Unit unit$r8$lambda$XS78Ir3xeGUPssw44DaZtAozIuM = EditOrderViewFragment.$r8$lambda$XS78Ir3xeGUPssw44DaZtAozIuM((Intent) obj);
                int i7 = IsEnabledMessageCompanion + 121;
                ColorUtils = i7 % 128;
                int i8 = i7 % 2;
                return unit$r8$lambda$XS78Ir3xeGUPssw44DaZtAozIuM;
            }
        });
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "");
        DeeplinkExtensionsKt.IsEnabledMessage(intentFlutterError, contextRequireContext);
        int i4 = IsEnabledMessage + 11;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 60 / 0;
        }
    }

    private static final Unit ColorUtils(Intent intent) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 113;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(intent, "");
            intent.addFlags(67108864);
            Unit unit = Unit.INSTANCE;
            throw null;
        }
        Intrinsics.checkNotNullParameter(intent, "");
        intent.addFlags(67108864);
        Unit unit2 = Unit.INSTANCE;
        int i3 = IsEnabledMessage + 87;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return unit2;
        }
        obj.hashCode();
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int p0, int p1, Intent p2) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 55;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            super.onActivityResult(p0, p1, p2);
            getPresenter().FlutterError(p0, p1, p2);
        } else {
            super.onActivityResult(p0, p1, p2);
            getPresenter().FlutterError(p0, p1, p2);
            throw null;
        }
    }

    @Override // br.com.xp.push.pendingItem.fragments.editOrder.domain.EditOrderViewContract.IView
    public final void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 5;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        FragmentEditOrderViewBinding fragmentEditOrderViewBinding = this.ColorUtilsCompanion;
        if (fragmentEditOrderViewBinding != null) {
            int i5 = i2 + 37;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            SomaButton somaButton = fragmentEditOrderViewBinding.ColorUtils;
            if (somaButton != null) {
                int i7 = IsEnabledMessage + 29;
                ColorUtilsCompanion = i7 % 128;
                somaButton.setVisibility(i7 % 2 == 0 ? 110 : 8);
            }
        }
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        SomaButton somaButton;
        EditOrderViewFragment editOrderViewFragment = (EditOrderViewFragment) objArr[0];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 97;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            FragmentEditOrderViewBinding fragmentEditOrderViewBinding = editOrderViewFragment.ColorUtilsCompanion;
            throw null;
        }
        FragmentEditOrderViewBinding fragmentEditOrderViewBinding2 = editOrderViewFragment.ColorUtilsCompanion;
        if (fragmentEditOrderViewBinding2 != null && (somaButton = fragmentEditOrderViewBinding2.IsEnabledMessageCompanion) != null) {
            int i3 = IsEnabledMessage + 39;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            somaButton.setVisibility(8);
        }
        int i5 = ColorUtilsCompanion + 45;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return null;
    }

    @Override // br.com.xp.push.pendingItem.fragments.editOrder.domain.EditOrderViewContract.IView
    public final void IsEnabledMessage(int p0, int p1) {
        PendingItemsViewActivity pendingItemsViewActivity;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 15;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Context context = getContext();
        if (context instanceof PendingItemsViewActivity) {
            pendingItemsViewActivity = (PendingItemsViewActivity) context;
        } else {
            int i4 = IsEnabledMessage + 125;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            pendingItemsViewActivity = null;
        }
        if (pendingItemsViewActivity != null) {
            int i6 = IsEnabledMessage + 43;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            pendingItemsViewActivity.setToolbarColor(R.color.IsEnabledMessage);
        }
        FragmentEditOrderViewBinding fragmentEditOrderViewBinding = this.ColorUtilsCompanion;
        if (fragmentEditOrderViewBinding != null) {
            fragmentEditOrderViewBinding.ToggleMessageCompanion.ColorUtilsCompanion().setVisibility(0);
            fragmentEditOrderViewBinding.ToggleMessageCompanion.IsEnabledMessageCompanion.setText(getString(p1));
            fragmentEditOrderViewBinding.ToggleMessageCompanion.ColorUtils.setText(getString(p0));
            fragmentEditOrderViewBinding.IsEnabledMessageCompanion.setVisibility(8);
            fragmentEditOrderViewBinding.ColorUtils.setVisibility(8);
            int i8 = IsEnabledMessage + 97;
            ColorUtilsCompanion = i8 % 128;
            int i9 = i8 % 2;
        }
    }

    @Override // br.com.xp.push.pendingItem.fragments.editOrder.domain.EditOrderViewContract.IView
    public final void ColorUtils(String p0, String p1) {
        Drawable drawableIsEnabledMessageCompanion;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        FragmentEditOrderViewBinding fragmentEditOrderViewBinding = this.ColorUtilsCompanion;
        if (fragmentEditOrderViewBinding != null) {
            int i2 = IsEnabledMessage + 125;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            fragmentEditOrderViewBinding.IsEnabledMessageCompanion.setText(p1);
            fragmentEditOrderViewBinding.ColorUtils.setText(p0);
            SomaButton somaButton = fragmentEditOrderViewBinding.ColorUtils;
            Context context = getContext();
            if (context != null) {
                int i4 = IsEnabledMessage + 31;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                drawableIsEnabledMessageCompanion = ContextExtensionKt.IsEnabledMessageCompanion(context, R.drawable.ColorUtils);
            } else {
                drawableIsEnabledMessageCompanion = null;
            }
            somaButton.setBackground(drawableIsEnabledMessageCompanion);
            int i6 = IsEnabledMessage + 87;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
        }
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        EditOrderViewFragment editOrderViewFragment = (EditOrderViewFragment) objArr[0];
        PendingEditOrderItem pendingEditOrderItem = (PendingEditOrderItem) objArr[1];
        View view = (View) objArr[2];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 111;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                ColorUtilsCompanion(editOrderViewFragment, pendingEditOrderItem);
                Callback.onClick_exit();
                return null;
            }
            ColorUtilsCompanion(editOrderViewFragment, pendingEditOrderItem);
            Callback.onClick_exit();
            obj.hashCode();
            throw null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public final void setPresenter(EditOrderViewContract.IPresenter iPresenter) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 61;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(iPresenter, "");
        this.presenter = iPresenter;
        if (i3 == 0) {
            throw null;
        }
        int i4 = IsEnabledMessage + 119;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setNavigator(EditOrderViewNavigation editOrderViewNavigation) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 45;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        Intrinsics.checkNotNullParameter(editOrderViewNavigation, "");
        this.navigator = editOrderViewNavigation;
        if (i3 == 0) {
            throw null;
        }
        int i4 = ColorUtilsCompanion + 79;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public final void setNavDirecionNavigator(Navigator navigator) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(navigator, "");
        this.navDirecionNavigator = navigator;
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setFlutterCrossingManager(FlutterCrossingManager flutterCrossingManager) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 51;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(flutterCrossingManager, "");
        this.flutterCrossingManager = flutterCrossingManager;
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setAnalytics(EditOrderAnalytics editOrderAnalytics) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 105;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(editOrderAnalytics, "");
        this.analytics = editOrderAnalytics;
        if (i3 == 0) {
            throw null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        ColorUtils(SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), new Object[]{this}, 599408534, -599408529, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage());
    }

    @Override // br.com.xp.push.pendingItem.fragments.editOrder.domain.EditOrderViewContract.IView
    public final void ColorUtils(PendingItem p0, ArrayList<Key> p1) {
        ColorUtils(SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), new Object[]{this, p0, p1}, 249786510, -249786506, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage());
    }

    @Override // br.com.xp.push.pendingItem.fragments.editOrder.domain.EditOrderViewContract.IView
    public final void FlutterError() {
        ColorUtils(SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), new Object[]{this}, -1427546625, 1427546628, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage());
    }

    @Override // br.com.xp.push.pendingItem.fragments.editOrder.domain.EditOrderViewContract.IView
    public final void IsEnabledMessageCompanion(PendingEditOrderItem p0, String p1) {
        ColorUtils(SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), new Object[]{this, p0, p1}, 12060894, -12060893, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage());
    }

    private static final void ColorUtilsCompanion(EditOrderViewFragment editOrderViewFragment, PendingItem pendingItem) {
        ColorUtils(SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), new Object[]{editOrderViewFragment, pendingItem}, -881588937, 881588937, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage());
    }

    private static /* synthetic */ void IsEnabledMessage(EditOrderViewFragment editOrderViewFragment, PendingItem pendingItem, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 71;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                IsEnabledMessageCompanion(editOrderViewFragment, pendingItem);
                Callback.onClick_exit();
            } else {
                IsEnabledMessageCompanion(editOrderViewFragment, pendingItem);
                Callback.onClick_exit();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    /* JADX WARN: Finally extract failed */
    private static /* synthetic */ void ColorUtils(EditOrderViewFragment editOrderViewFragment, boolean z, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 71;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                IsEnabledMessageCompanion(editOrderViewFragment, z);
                Callback.onClick_exit();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            IsEnabledMessageCompanion(editOrderViewFragment, z);
            Callback.onClick_exit();
            int i4 = ColorUtilsCompanion + 117;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    /* JADX WARN: Finally extract failed */
    private static /* synthetic */ void ColorUtilsCompanion(EditOrderViewFragment editOrderViewFragment, PendingItem pendingItem, View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                ColorUtils(SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), new Object[]{editOrderViewFragment, pendingItem}, -881588937, 881588937, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage());
                Callback.onClick_exit();
                throw null;
            }
            ColorUtils(SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), new Object[]{editOrderViewFragment, pendingItem}, -881588937, 881588937, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage());
            Callback.onClick_exit();
            int i4 = IsEnabledMessage + 9;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 82 / 0;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    static {
        int i = IsEnabledMessageCompanion + 19;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ void $r8$lambda$v47mAeJHNJ8NF2CSDVjSRDZ3QbU(EditOrderViewFragment editOrderViewFragment, PendingItem pendingItem, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 9;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(editOrderViewFragment, pendingItem, view);
        int i4 = IsEnabledMessage + 113;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void $r8$lambda$tx8shUty2mr5lWqckRdTvYgKNQM(EditOrderViewFragment editOrderViewFragment, PendingEditOrderItem pendingEditOrderItem, View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 59;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtils(SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), new Object[]{editOrderViewFragment, pendingEditOrderItem, view}, -1662361893, 1662361895, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage());
            throw null;
        }
        ColorUtils(SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), new Object[]{editOrderViewFragment, pendingEditOrderItem, view}, -1662361893, 1662361895, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage());
        int i3 = ColorUtilsCompanion + 29;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ Unit $r8$lambda$XS78Ir3xeGUPssw44DaZtAozIuM(Intent intent) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 67;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(intent);
        int i4 = IsEnabledMessage + 123;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtils;
    }

    /* JADX INFO: renamed from: $r8$lambda$QHLZpV6A2QpSs6FKI7k-URmjhaU, reason: not valid java name */
    public static /* synthetic */ void m357$r8$lambda$QHLZpV6A2QpSs6FKI7kURmjhaU(EditOrderViewFragment editOrderViewFragment, boolean z, View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 123;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(editOrderViewFragment, z, view);
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = ColorUtilsCompanion + 89;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX INFO: renamed from: $r8$lambda$8-pmZzl6OkuDpS04qEggATmTFLI, reason: not valid java name */
    public static /* synthetic */ void m356$r8$lambda$8pmZzl6OkuDpS04qEggATmTFLI(EditOrderViewFragment editOrderViewFragment, PendingItem pendingItem, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 103;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(editOrderViewFragment, pendingItem, view);
        if (i3 == 0) {
            throw null;
        }
        int i4 = IsEnabledMessage + 95;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }
}
