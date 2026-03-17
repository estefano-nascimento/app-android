package androidx.viewpager2.adapter;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.collection.ArraySet;
import androidx.collection.LongSparseArray;
import androidx.core.util.Preconditions;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.BackStackRecord;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentLifecycleCallbacksDispatcher;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.Lifecycle;
import androidx.view.LifecycleEventObserver;
import androidx.view.LifecycleOwner;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.recaptcha.RecaptchaDefinitions;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public abstract class FragmentStateAdapter extends RecyclerView.Adapter<FragmentViewHolder> implements StatefulAdapter {
    private FragmentMaxLifecycleEnforcer ColorUtils;
    final Lifecycle ColorUtilsCompanion;
    boolean FlutterError;
    final LongSparseArray<Fragment> IsEnabledMessage;
    final FragmentManager IsEnabledMessageCompanion;
    private final LongSparseArray<Fragment.SavedState> ToggleMessage;
    private boolean ToggleMessageCompanion;
    private final LongSparseArray<Integer> WakelockPlusApi;

    public abstract Fragment IsEnabledMessage(int i);

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int i) {
        return i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        FragmentViewHolder fragmentViewHolder = (FragmentViewHolder) viewHolder;
        long itemId = fragmentViewHolder.getItemId();
        int id = ((FrameLayout) fragmentViewHolder.itemView).getId();
        Long lIsEnabledMessageCompanion = IsEnabledMessageCompanion(id);
        if (lIsEnabledMessageCompanion != null && lIsEnabledMessageCompanion.longValue() != itemId) {
            IsEnabledMessage(lIsEnabledMessageCompanion.longValue());
            this.WakelockPlusApi.ColorUtils(lIsEnabledMessageCompanion.longValue());
        }
        this.WakelockPlusApi.FlutterError(itemId, Integer.valueOf(id));
        long itemId2 = getItemId(i);
        if (this.IsEnabledMessage.IsEnabledMessageCompanion(itemId2) < 0) {
            Fragment fragmentIsEnabledMessage = IsEnabledMessage(i);
            fragmentIsEnabledMessage.setInitialSavedState(this.ToggleMessage.FlutterError(itemId2));
            this.IsEnabledMessage.FlutterError(itemId2, fragmentIsEnabledMessage);
        }
        FrameLayout frameLayout = (FrameLayout) fragmentViewHolder.itemView;
        if (ViewCompat.IEngagementSignalsCallbackStubProxy(frameLayout)) {
            if (frameLayout.getParent() != null) {
                throw new IllegalStateException("Design assumption violated.");
            }
            frameLayout.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: androidx.viewpager2.adapter.FragmentStateAdapter.1
                final /* synthetic */ FragmentViewHolder FlutterError;
                final /* synthetic */ FrameLayout IsEnabledMessageCompanion;

                AnonymousClass1(FrameLayout frameLayout2, FragmentViewHolder fragmentViewHolder2) {
                    frameLayout = frameLayout2;
                    fragmentViewHolder = fragmentViewHolder2;
                }

                @Override // android.view.View.OnLayoutChangeListener
                public void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                    if (frameLayout.getParent() != null) {
                        frameLayout.removeOnLayoutChangeListener(this);
                        FragmentStateAdapter.this.IsEnabledMessage(fragmentViewHolder);
                    }
                }
            });
        }
        ColorUtilsCompanion();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ boolean onFailedToRecycleView(RecyclerView.ViewHolder viewHolder) {
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* synthetic */ void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        IsEnabledMessage((FragmentViewHolder) viewHolder);
        ColorUtilsCompanion();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* synthetic */ void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        Long lIsEnabledMessageCompanion = IsEnabledMessageCompanion(((FrameLayout) ((FragmentViewHolder) viewHolder).itemView).getId());
        if (lIsEnabledMessageCompanion != null) {
            IsEnabledMessage(lIsEnabledMessageCompanion.longValue());
            this.WakelockPlusApi.ColorUtils(lIsEnabledMessageCompanion.longValue());
        }
    }

    public FragmentStateAdapter(FragmentActivity fragmentActivity) {
        this(fragmentActivity.getSupportFragmentManager(), fragmentActivity.getLifecycle());
    }

    private FragmentStateAdapter(FragmentManager fragmentManager, Lifecycle lifecycle) {
        this.IsEnabledMessage = new LongSparseArray<>();
        this.ToggleMessage = new LongSparseArray<>();
        this.WakelockPlusApi = new LongSparseArray<>();
        this.FlutterError = false;
        this.ToggleMessageCompanion = false;
        this.IsEnabledMessageCompanion = fragmentManager;
        this.ColorUtilsCompanion = lifecycle;
        super.setHasStableIds(true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Preconditions.ColorUtils(this.ColorUtils == null);
        FragmentMaxLifecycleEnforcer fragmentMaxLifecycleEnforcer = new FragmentMaxLifecycleEnforcer();
        this.ColorUtils = fragmentMaxLifecycleEnforcer;
        fragmentMaxLifecycleEnforcer.ColorUtilsCompanion = FragmentMaxLifecycleEnforcer.ColorUtils(recyclerView);
        FragmentMaxLifecycleEnforcer.AnonymousClass1 anonymousClass1 = new ViewPager2.OnPageChangeCallback() { // from class: androidx.viewpager2.adapter.FragmentStateAdapter.FragmentMaxLifecycleEnforcer.1
            AnonymousClass1() {
            }

            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageScrollStateChanged(int i) {
                FragmentMaxLifecycleEnforcer.this.ColorUtils(false);
            }

            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageSelected(int i) {
                FragmentMaxLifecycleEnforcer.this.ColorUtils(false);
            }
        };
        fragmentMaxLifecycleEnforcer.ColorUtils = anonymousClass1;
        fragmentMaxLifecycleEnforcer.ColorUtilsCompanion.FlutterError.FlutterError.add(anonymousClass1);
        FragmentMaxLifecycleEnforcer.AnonymousClass2 anonymousClass2 = new DataSetChangeObserver() { // from class: androidx.viewpager2.adapter.FragmentStateAdapter.FragmentMaxLifecycleEnforcer.2
            AnonymousClass2() {
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public void onChanged() {
                FragmentMaxLifecycleEnforcer.this.ColorUtils(true);
            }
        };
        fragmentMaxLifecycleEnforcer.IsEnabledMessageCompanion = anonymousClass2;
        FragmentStateAdapter.this.registerAdapterDataObserver(anonymousClass2);
        fragmentMaxLifecycleEnforcer.FlutterError = new LifecycleEventObserver() { // from class: androidx.viewpager2.adapter.FragmentStateAdapter.FragmentMaxLifecycleEnforcer.3
            AnonymousClass3() {
            }

            @Override // androidx.view.LifecycleEventObserver
            public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                FragmentMaxLifecycleEnforcer.this.ColorUtils(false);
            }
        };
        FragmentStateAdapter.this.ColorUtilsCompanion.addObserver(fragmentMaxLifecycleEnforcer.FlutterError);
    }

    /* JADX INFO: renamed from: androidx.viewpager2.adapter.FragmentStateAdapter$1 */
    class AnonymousClass1 implements View.OnLayoutChangeListener {
        final /* synthetic */ FragmentViewHolder FlutterError;
        final /* synthetic */ FrameLayout IsEnabledMessageCompanion;

        AnonymousClass1(FrameLayout frameLayout2, FragmentViewHolder fragmentViewHolder2) {
            frameLayout = frameLayout2;
            fragmentViewHolder = fragmentViewHolder2;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
            if (frameLayout.getParent() != null) {
                frameLayout.removeOnLayoutChangeListener(this);
                FragmentStateAdapter.this.IsEnabledMessage(fragmentViewHolder);
            }
        }
    }

    final void ColorUtilsCompanion() {
        Fragment fragmentFlutterError;
        View view;
        if (this.ToggleMessageCompanion) {
            FragmentManager fragmentManager = this.IsEnabledMessageCompanion;
            if (fragmentManager.ICustomTabsCallbackStub || fragmentManager.ICustomTabsCallbackStubProxy) {
                return;
            }
            ArraySet arraySet = new ArraySet();
            for (int i = 0; i < this.IsEnabledMessage.IsEnabledMessage(); i++) {
                long jColorUtils = this.IsEnabledMessage.ColorUtils(i);
                if (!FlutterError(jColorUtils)) {
                    arraySet.add(Long.valueOf(jColorUtils));
                    this.WakelockPlusApi.ColorUtils(jColorUtils);
                }
            }
            if (!this.FlutterError) {
                this.ToggleMessageCompanion = false;
                for (int i2 = 0; i2 < this.IsEnabledMessage.IsEnabledMessage(); i2++) {
                    long jColorUtils2 = this.IsEnabledMessage.ColorUtils(i2);
                    if (!(this.WakelockPlusApi.IsEnabledMessageCompanion(jColorUtils2) >= 0) && ((fragmentFlutterError = this.IsEnabledMessage.FlutterError(jColorUtils2)) == null || (view = fragmentFlutterError.getView()) == null || view.getParent() == null)) {
                        arraySet.add(Long.valueOf(jColorUtils2));
                    }
                }
            }
            Iterator<E> it = arraySet.iterator();
            while (it.hasNext()) {
                IsEnabledMessage(((Long) it.next()).longValue());
            }
        }
    }

    private Long IsEnabledMessageCompanion(int i) {
        Long lValueOf = null;
        for (int i2 = 0; i2 < this.WakelockPlusApi.IsEnabledMessage(); i2++) {
            if (this.WakelockPlusApi.FlutterError(i2).intValue() == i) {
                if (lValueOf != null) {
                    throw new IllegalStateException("Design assumption violated: a ViewHolder can only be bound to one item at a time.");
                }
                lValueOf = Long.valueOf(this.WakelockPlusApi.ColorUtils(i2));
            }
        }
        return lValueOf;
    }

    final void IsEnabledMessage(FragmentViewHolder fragmentViewHolder) {
        Fragment fragmentFlutterError = this.IsEnabledMessage.FlutterError(fragmentViewHolder.getItemId());
        if (fragmentFlutterError == null) {
            throw new IllegalStateException("Design assumption violated.");
        }
        FrameLayout frameLayout = (FrameLayout) fragmentViewHolder.itemView;
        View view = fragmentFlutterError.getView();
        if (!fragmentFlutterError.isAdded() && view != null) {
            throw new IllegalStateException("Design assumption violated.");
        }
        if (fragmentFlutterError.isAdded() && view == null) {
            IsEnabledMessage(fragmentFlutterError, frameLayout);
            return;
        }
        if (fragmentFlutterError.isAdded() && view.getParent() != null) {
            if (view.getParent() != frameLayout) {
                IsEnabledMessage(view, frameLayout);
                return;
            }
            return;
        }
        if (fragmentFlutterError.isAdded()) {
            IsEnabledMessage(view, frameLayout);
            return;
        }
        FragmentManager fragmentManager = this.IsEnabledMessageCompanion;
        if (!fragmentManager.ICustomTabsCallbackStub && !fragmentManager.ICustomTabsCallbackStubProxy) {
            IsEnabledMessage(fragmentFlutterError, frameLayout);
            BackStackRecord backStackRecord = new BackStackRecord(this.IsEnabledMessageCompanion);
            StringBuilder sb = new StringBuilder("f");
            sb.append(fragmentViewHolder.getItemId());
            backStackRecord.ColorUtils(0, fragmentFlutterError, sb.toString(), 1);
            backStackRecord.FlutterError(fragmentFlutterError, Lifecycle.State.STARTED).ColorUtilsCompanion();
            this.ColorUtils.ColorUtils(false);
            return;
        }
        if (this.IsEnabledMessageCompanion.WakelockPlusApiCompanion) {
            return;
        }
        this.ColorUtilsCompanion.addObserver(new LifecycleEventObserver() { // from class: androidx.viewpager2.adapter.FragmentStateAdapter.2
            final /* synthetic */ FragmentViewHolder FlutterError;

            AnonymousClass2(FragmentViewHolder fragmentViewHolder2) {
                fragmentViewHolder = fragmentViewHolder2;
            }

            @Override // androidx.view.LifecycleEventObserver
            public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                FragmentManager fragmentManager2 = FragmentStateAdapter.this.IsEnabledMessageCompanion;
                if (fragmentManager2.ICustomTabsCallbackStub || fragmentManager2.ICustomTabsCallbackStubProxy) {
                    return;
                }
                lifecycleOwner.getLifecycle().removeObserver(this);
                if (ViewCompat.IEngagementSignalsCallbackStubProxy((FrameLayout) fragmentViewHolder.itemView)) {
                    FragmentStateAdapter.this.IsEnabledMessage(fragmentViewHolder);
                }
            }
        });
    }

    /* JADX INFO: renamed from: androidx.viewpager2.adapter.FragmentStateAdapter$2 */
    class AnonymousClass2 implements LifecycleEventObserver {
        final /* synthetic */ FragmentViewHolder FlutterError;

        AnonymousClass2(FragmentViewHolder fragmentViewHolder2) {
            fragmentViewHolder = fragmentViewHolder2;
        }

        @Override // androidx.view.LifecycleEventObserver
        public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            FragmentManager fragmentManager2 = FragmentStateAdapter.this.IsEnabledMessageCompanion;
            if (fragmentManager2.ICustomTabsCallbackStub || fragmentManager2.ICustomTabsCallbackStubProxy) {
                return;
            }
            lifecycleOwner.getLifecycle().removeObserver(this);
            if (ViewCompat.IEngagementSignalsCallbackStubProxy((FrameLayout) fragmentViewHolder.itemView)) {
                FragmentStateAdapter.this.IsEnabledMessage(fragmentViewHolder);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.viewpager2.adapter.FragmentStateAdapter$3 */
    class AnonymousClass3 extends FragmentManager.FragmentLifecycleCallbacks {
        final /* synthetic */ Fragment ColorUtils;
        final /* synthetic */ FrameLayout IsEnabledMessageCompanion;

        AnonymousClass3(Fragment fragment, FrameLayout frameLayout) {
            fragment = fragment;
            frameLayout = frameLayout;
        }

        @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
        public final void ColorUtilsCompanion(FragmentManager fragmentManager, Fragment fragment, View view) {
            if (fragment == fragment) {
                FragmentLifecycleCallbacksDispatcher fragmentLifecycleCallbacksDispatcher = fragmentManager.WakelockPlusApiCompanioncodec2;
                Intrinsics.checkNotNullParameter(this, "");
                synchronized (fragmentLifecycleCallbacksDispatcher.IsEnabledMessage) {
                    int size = fragmentLifecycleCallbacksDispatcher.IsEnabledMessage.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            break;
                        }
                        if (fragmentLifecycleCallbacksDispatcher.IsEnabledMessage.get(i).getColorUtils() == this) {
                            fragmentLifecycleCallbacksDispatcher.IsEnabledMessage.remove(i);
                            break;
                        }
                        i++;
                    }
                    Unit unit = Unit.INSTANCE;
                }
                FragmentStateAdapter.IsEnabledMessage(view, frameLayout);
            }
        }
    }

    private void IsEnabledMessage(Fragment fragment, FrameLayout frameLayout) {
        FragmentManager fragmentManager = this.IsEnabledMessageCompanion;
        AnonymousClass3 anonymousClass3 = new FragmentManager.FragmentLifecycleCallbacks() { // from class: androidx.viewpager2.adapter.FragmentStateAdapter.3
            final /* synthetic */ Fragment ColorUtils;
            final /* synthetic */ FrameLayout IsEnabledMessageCompanion;

            AnonymousClass3(Fragment fragment2, FrameLayout frameLayout2) {
                fragment = fragment2;
                frameLayout = frameLayout2;
            }

            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            public final void ColorUtilsCompanion(FragmentManager fragmentManager2, Fragment fragment2, View view) {
                if (fragment2 == fragment) {
                    FragmentLifecycleCallbacksDispatcher fragmentLifecycleCallbacksDispatcher = fragmentManager2.WakelockPlusApiCompanioncodec2;
                    Intrinsics.checkNotNullParameter(this, "");
                    synchronized (fragmentLifecycleCallbacksDispatcher.IsEnabledMessage) {
                        int size = fragmentLifecycleCallbacksDispatcher.IsEnabledMessage.size();
                        int i = 0;
                        while (true) {
                            if (i >= size) {
                                break;
                            }
                            if (fragmentLifecycleCallbacksDispatcher.IsEnabledMessage.get(i).getColorUtils() == this) {
                                fragmentLifecycleCallbacksDispatcher.IsEnabledMessage.remove(i);
                                break;
                            }
                            i++;
                        }
                        Unit unit = Unit.INSTANCE;
                    }
                    FragmentStateAdapter.IsEnabledMessage(view, frameLayout);
                }
            }
        };
        FragmentLifecycleCallbacksDispatcher fragmentLifecycleCallbacksDispatcher = fragmentManager.WakelockPlusApiCompanioncodec2;
        Intrinsics.checkNotNullParameter(anonymousClass3, "");
        fragmentLifecycleCallbacksDispatcher.IsEnabledMessage.add(new FragmentLifecycleCallbacksDispatcher.FragmentLifecycleCallbacksHolder(anonymousClass3, false));
    }

    static void IsEnabledMessage(View view, FrameLayout frameLayout) {
        if (frameLayout.getChildCount() > 1) {
            throw new IllegalStateException("Design assumption violated.");
        }
        if (view.getParent() == frameLayout) {
            return;
        }
        if (frameLayout.getChildCount() > 0) {
            frameLayout.removeAllViews();
        }
        if (view.getParent() != null) {
            ((ViewGroup) view.getParent()).removeView(view);
        }
        frameLayout.addView(view);
    }

    private void IsEnabledMessage(long j) {
        ViewParent parent;
        Fragment fragmentFlutterError = this.IsEnabledMessage.FlutterError(j);
        if (fragmentFlutterError == null) {
            return;
        }
        if (fragmentFlutterError.getView() != null && (parent = fragmentFlutterError.getView().getParent()) != null) {
            ((FrameLayout) parent).removeAllViews();
        }
        if (!FlutterError(j)) {
            this.ToggleMessage.ColorUtils(j);
        }
        if (!fragmentFlutterError.isAdded()) {
            this.IsEnabledMessage.ColorUtils(j);
            return;
        }
        FragmentManager fragmentManager = this.IsEnabledMessageCompanion;
        if (fragmentManager.ICustomTabsCallbackStub || fragmentManager.ICustomTabsCallbackStubProxy) {
            this.ToggleMessageCompanion = true;
            return;
        }
        if (fragmentFlutterError.isAdded() && FlutterError(j)) {
            this.ToggleMessage.FlutterError(j, this.IsEnabledMessageCompanion.WakelockPlusApiCompanioncodec2(fragmentFlutterError));
        }
        new BackStackRecord(this.IsEnabledMessageCompanion).ColorUtils(fragmentFlutterError).ColorUtilsCompanion();
        this.IsEnabledMessage.ColorUtils(j);
    }

    public boolean FlutterError(long j) {
        return j >= 0 && j < ((long) getItemCount());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void setHasStableIds(boolean z) {
        throw new UnsupportedOperationException("Stable Ids are required for the adapter to function properly, and the adapter takes care of setting the flag.");
    }

    @Override // androidx.viewpager2.adapter.StatefulAdapter
    public final Parcelable IsEnabledMessageCompanion() {
        Bundle bundle = new Bundle(this.IsEnabledMessage.IsEnabledMessage() + this.ToggleMessage.IsEnabledMessage());
        for (int i = 0; i < this.IsEnabledMessage.IsEnabledMessage(); i++) {
            long jColorUtils = this.IsEnabledMessage.ColorUtils(i);
            Fragment fragmentFlutterError = this.IsEnabledMessage.FlutterError(jColorUtils);
            if (fragmentFlutterError != null && fragmentFlutterError.isAdded()) {
                StringBuilder sb = new StringBuilder();
                sb.append("f#");
                sb.append(jColorUtils);
                this.IsEnabledMessageCompanion.ColorUtils(bundle, sb.toString(), fragmentFlutterError);
            }
        }
        for (int i2 = 0; i2 < this.ToggleMessage.IsEnabledMessage(); i2++) {
            long jColorUtils2 = this.ToggleMessage.ColorUtils(i2);
            if (FlutterError(jColorUtils2)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("s#");
                sb2.append(jColorUtils2);
                bundle.putParcelable(sb2.toString(), this.ToggleMessage.FlutterError(jColorUtils2));
            }
        }
        return bundle;
    }

    /* JADX INFO: renamed from: androidx.viewpager2.adapter.FragmentStateAdapter$4 */
    class AnonymousClass4 implements Runnable {
        AnonymousClass4() {
        }

        @Override // java.lang.Runnable
        public void run() {
            FragmentStateAdapter.this.FlutterError = false;
            FragmentStateAdapter.this.ColorUtilsCompanion();
        }
    }

    /* JADX INFO: renamed from: androidx.viewpager2.adapter.FragmentStateAdapter$5 */
    class AnonymousClass5 implements LifecycleEventObserver {
        final /* synthetic */ Handler FlutterError;
        final /* synthetic */ Runnable IsEnabledMessage;

        AnonymousClass5(Handler handler, Runnable runnable) {
            handler = handler;
            runnable = runnable;
        }

        @Override // androidx.view.LifecycleEventObserver
        public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            if (event == Lifecycle.Event.ON_DESTROY) {
                handler.removeCallbacks(runnable);
                lifecycleOwner.getLifecycle().removeObserver(this);
            }
        }
    }

    class FragmentMaxLifecycleEnforcer {
        ViewPager2.OnPageChangeCallback ColorUtils;
        ViewPager2 ColorUtilsCompanion;
        LifecycleEventObserver FlutterError;
        RecyclerView.AdapterDataObserver IsEnabledMessageCompanion;
        private long Messages_gKt = -1;

        FragmentMaxLifecycleEnforcer() {
        }

        /* JADX INFO: renamed from: androidx.viewpager2.adapter.FragmentStateAdapter$FragmentMaxLifecycleEnforcer$1 */
        class AnonymousClass1 extends ViewPager2.OnPageChangeCallback {
            AnonymousClass1() {
            }

            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageScrollStateChanged(int i) {
                FragmentMaxLifecycleEnforcer.this.ColorUtils(false);
            }

            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageSelected(int i) {
                FragmentMaxLifecycleEnforcer.this.ColorUtils(false);
            }
        }

        /* JADX INFO: renamed from: androidx.viewpager2.adapter.FragmentStateAdapter$FragmentMaxLifecycleEnforcer$2 */
        class AnonymousClass2 extends DataSetChangeObserver {
            AnonymousClass2() {
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public void onChanged() {
                FragmentMaxLifecycleEnforcer.this.ColorUtils(true);
            }
        }

        /* JADX INFO: renamed from: androidx.viewpager2.adapter.FragmentStateAdapter$FragmentMaxLifecycleEnforcer$3 */
        class AnonymousClass3 implements LifecycleEventObserver {
            AnonymousClass3() {
            }

            @Override // androidx.view.LifecycleEventObserver
            public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                FragmentMaxLifecycleEnforcer.this.ColorUtils(false);
            }
        }

        final void ColorUtils(boolean z) {
            int i;
            Fragment fragmentFlutterError;
            FragmentManager fragmentManager = FragmentStateAdapter.this.IsEnabledMessageCompanion;
            if (fragmentManager.ICustomTabsCallbackStub || fragmentManager.ICustomTabsCallbackStubProxy || this.ColorUtilsCompanion.ToggleMessageCompanion.IsEnabledMessageCompanion != 0 || FragmentStateAdapter.this.IsEnabledMessage.IsEnabledMessage() == 0 || FragmentStateAdapter.this.getItemCount() == 0 || (i = this.ColorUtilsCompanion.IsEnabledMessage) >= FragmentStateAdapter.this.getItemCount()) {
                return;
            }
            long itemId = FragmentStateAdapter.this.getItemId(i);
            if ((itemId != this.Messages_gKt || z) && (fragmentFlutterError = FragmentStateAdapter.this.IsEnabledMessage.FlutterError(itemId)) != null && fragmentFlutterError.isAdded()) {
                this.Messages_gKt = itemId;
                BackStackRecord backStackRecord = new BackStackRecord(FragmentStateAdapter.this.IsEnabledMessageCompanion);
                Fragment fragment = null;
                for (int i2 = 0; i2 < FragmentStateAdapter.this.IsEnabledMessage.IsEnabledMessage(); i2++) {
                    long jColorUtils = FragmentStateAdapter.this.IsEnabledMessage.ColorUtils(i2);
                    Fragment fragmentFlutterError2 = FragmentStateAdapter.this.IsEnabledMessage.FlutterError(i2);
                    if (fragmentFlutterError2.isAdded()) {
                        if (jColorUtils != this.Messages_gKt) {
                            backStackRecord.FlutterError(fragmentFlutterError2, Lifecycle.State.STARTED);
                        } else {
                            fragment = fragmentFlutterError2;
                        }
                        fragmentFlutterError2.setMenuVisibility(jColorUtils == this.Messages_gKt);
                    }
                }
                if (fragment != null) {
                    backStackRecord.FlutterError(fragment, Lifecycle.State.RESUMED);
                }
                if (backStackRecord.ColorUtils()) {
                    return;
                }
                backStackRecord.ColorUtilsCompanion();
            }
        }

        static ViewPager2 ColorUtils(RecyclerView recyclerView) {
            ViewParent parent = recyclerView.getParent();
            if (parent instanceof ViewPager2) {
                return (ViewPager2) parent;
            }
            StringBuilder sb = new StringBuilder("Expected ViewPager2 instance. Got: ");
            sb.append(parent);
            throw new IllegalStateException(sb.toString());
        }
    }

    static abstract class DataSetChangeObserver extends RecyclerView.AdapterDataObserver {
        private DataSetChangeObserver() {
        }

        /* synthetic */ DataSetChangeObserver(byte b) {
            this();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeChanged(int i, int i2) {
            onChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeChanged(int i, int i2, Object obj) {
            onChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeInserted(int i, int i2) {
            onChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeRemoved(int i, int i2) {
            onChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeMoved(int i, int i2, int i3) {
            onChanged();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return FragmentViewHolder.ColorUtils(viewGroup);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        FragmentMaxLifecycleEnforcer fragmentMaxLifecycleEnforcer = this.ColorUtils;
        ViewPager2 viewPager2ColorUtils = FragmentMaxLifecycleEnforcer.ColorUtils(recyclerView);
        viewPager2ColorUtils.FlutterError.FlutterError.remove(fragmentMaxLifecycleEnforcer.ColorUtils);
        FragmentStateAdapter.this.unregisterAdapterDataObserver(fragmentMaxLifecycleEnforcer.IsEnabledMessageCompanion);
        FragmentStateAdapter.this.ColorUtilsCompanion.removeObserver(fragmentMaxLifecycleEnforcer.FlutterError);
        fragmentMaxLifecycleEnforcer.ColorUtilsCompanion = null;
        this.ColorUtils = null;
    }

    @Override // androidx.viewpager2.adapter.StatefulAdapter
    public final void IsEnabledMessage(Parcelable parcelable) {
        if (this.ToggleMessage.IsEnabledMessage() != 0 || this.IsEnabledMessage.IsEnabledMessage() != 0) {
            throw new IllegalStateException("Expected the adapter to be 'fresh' while restoring state.");
        }
        Bundle bundle = (Bundle) parcelable;
        if (bundle.getClassLoader() == null) {
            bundle.setClassLoader(getClass().getClassLoader());
        }
        for (String str : bundle.keySet()) {
            if (str.startsWith("f#") && str.length() > 2) {
                this.IsEnabledMessage.FlutterError(Long.parseLong(str.substring(2)), this.IsEnabledMessageCompanion.FlutterError(bundle, str));
            } else {
                if (!str.startsWith("s#") || str.length() <= 2) {
                    StringBuilder sb = new StringBuilder("Unexpected key in savedState: ");
                    sb.append(str);
                    throw new IllegalArgumentException(sb.toString());
                }
                long j = Long.parseLong(str.substring(2));
                Fragment.SavedState savedState = (Fragment.SavedState) bundle.getParcelable(str);
                if (FlutterError(j)) {
                    this.ToggleMessage.FlutterError(j, savedState);
                }
            }
        }
        if (this.IsEnabledMessage.IsEnabledMessage() == 0) {
            return;
        }
        this.ToggleMessageCompanion = true;
        this.FlutterError = true;
        ColorUtilsCompanion();
        Handler handler = new Handler(Looper.getMainLooper());
        AnonymousClass4 anonymousClass4 = new Runnable() { // from class: androidx.viewpager2.adapter.FragmentStateAdapter.4
            AnonymousClass4() {
            }

            @Override // java.lang.Runnable
            public void run() {
                FragmentStateAdapter.this.FlutterError = false;
                FragmentStateAdapter.this.ColorUtilsCompanion();
            }
        };
        this.ColorUtilsCompanion.addObserver(new LifecycleEventObserver() { // from class: androidx.viewpager2.adapter.FragmentStateAdapter.5
            final /* synthetic */ Handler FlutterError;
            final /* synthetic */ Runnable IsEnabledMessage;

            AnonymousClass5(Handler handler2, Runnable anonymousClass42) {
                handler = handler2;
                runnable = anonymousClass42;
            }

            @Override // androidx.view.LifecycleEventObserver
            public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    handler.removeCallbacks(runnable);
                    lifecycleOwner.getLifecycle().removeObserver(this);
                }
            }
        });
        handler2.postDelayed(anonymousClass42, RecaptchaDefinitions.DEFAULT_TIMEOUT_INIT);
    }
}
