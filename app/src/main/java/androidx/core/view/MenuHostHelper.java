package androidx.core.view;

import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import androidx.view.Lifecycle;
import androidx.view.LifecycleEventObserver;
import androidx.view.LifecycleOwner;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public class MenuHostHelper {
    public final Runnable ColorUtils;
    public final CopyOnWriteArrayList<MenuProvider> IsEnabledMessage = new CopyOnWriteArrayList<>();
    private final Map<MenuProvider, LifecycleContainer> IsEnabledMessageCompanion = new HashMap();

    public MenuHostHelper(Runnable runnable) {
        this.ColorUtils = runnable;
    }

    public final void IsEnabledMessageCompanion(Menu menu) {
        Iterator<MenuProvider> it = this.IsEnabledMessage.iterator();
        while (it.hasNext()) {
            it.next().IsEnabledMessageCompanion(menu);
        }
    }

    public final void IsEnabledMessageCompanion(Menu menu, MenuInflater menuInflater) {
        Iterator<MenuProvider> it = this.IsEnabledMessage.iterator();
        while (it.hasNext()) {
            it.next().ColorUtilsCompanion(menu, menuInflater);
        }
    }

    public final boolean ColorUtils(MenuItem menuItem) {
        Iterator<MenuProvider> it = this.IsEnabledMessage.iterator();
        while (it.hasNext()) {
            if (it.next().IsEnabledMessageCompanion(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public final void IsEnabledMessage(Menu menu) {
        Iterator<MenuProvider> it = this.IsEnabledMessage.iterator();
        while (it.hasNext()) {
            it.next().IsEnabledMessage(menu);
        }
    }

    public final void IsEnabledMessage(MenuProvider menuProvider) {
        this.IsEnabledMessage.add(menuProvider);
        this.ColorUtils.run();
    }

    public final void ColorUtils(final MenuProvider menuProvider, LifecycleOwner lifecycleOwner) {
        this.IsEnabledMessage.add(menuProvider);
        this.ColorUtils.run();
        Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        LifecycleContainer lifecycleContainerRemove = this.IsEnabledMessageCompanion.remove(menuProvider);
        if (lifecycleContainerRemove != null) {
            lifecycleContainerRemove.ColorUtils.removeObserver(lifecycleContainerRemove.IsEnabledMessage);
            lifecycleContainerRemove.IsEnabledMessage = null;
        }
        this.IsEnabledMessageCompanion.put(menuProvider, new LifecycleContainer(lifecycle, new LifecycleEventObserver() { // from class: androidx.core.view.MenuHostHelper$$ExternalSyntheticLambda0
            @Override // androidx.view.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                MenuHostHelper menuHostHelper = this.IsEnabledMessageCompanion;
                MenuProvider menuProvider2 = menuProvider;
                if (event == Lifecycle.Event.ON_DESTROY) {
                    menuHostHelper.IsEnabledMessageCompanion(menuProvider2);
                }
            }
        }));
    }

    public final void ColorUtils(final MenuProvider menuProvider, LifecycleOwner lifecycleOwner, final Lifecycle.State state) {
        Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        LifecycleContainer lifecycleContainerRemove = this.IsEnabledMessageCompanion.remove(menuProvider);
        if (lifecycleContainerRemove != null) {
            lifecycleContainerRemove.ColorUtils.removeObserver(lifecycleContainerRemove.IsEnabledMessage);
            lifecycleContainerRemove.IsEnabledMessage = null;
        }
        this.IsEnabledMessageCompanion.put(menuProvider, new LifecycleContainer(lifecycle, new LifecycleEventObserver() { // from class: androidx.core.view.MenuHostHelper$$ExternalSyntheticLambda1
            @Override // androidx.view.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                MenuHostHelper menuHostHelper = this.ColorUtilsCompanion;
                Lifecycle.State state2 = state;
                MenuProvider menuProvider2 = menuProvider;
                if (event == Lifecycle.Event.upTo(state2)) {
                    menuHostHelper.IsEnabledMessage.add(menuProvider2);
                    menuHostHelper.ColorUtils.run();
                } else if (event == Lifecycle.Event.ON_DESTROY) {
                    menuHostHelper.IsEnabledMessageCompanion(menuProvider2);
                } else if (event == Lifecycle.Event.downFrom(state2)) {
                    menuHostHelper.IsEnabledMessage.remove(menuProvider2);
                    menuHostHelper.ColorUtils.run();
                }
            }
        }));
    }

    public final void IsEnabledMessageCompanion(MenuProvider menuProvider) {
        this.IsEnabledMessage.remove(menuProvider);
        LifecycleContainer lifecycleContainerRemove = this.IsEnabledMessageCompanion.remove(menuProvider);
        if (lifecycleContainerRemove != null) {
            lifecycleContainerRemove.ColorUtils.removeObserver(lifecycleContainerRemove.IsEnabledMessage);
            lifecycleContainerRemove.IsEnabledMessage = null;
        }
        this.ColorUtils.run();
    }

    /* JADX INFO: loaded from: classes2.dex */
    static class LifecycleContainer {
        final Lifecycle ColorUtils;
        LifecycleEventObserver IsEnabledMessage;

        LifecycleContainer(Lifecycle lifecycle, LifecycleEventObserver lifecycleEventObserver) {
            this.ColorUtils = lifecycle;
            this.IsEnabledMessage = lifecycleEventObserver;
            lifecycle.addObserver(lifecycleEventObserver);
        }
    }
}
