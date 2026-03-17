package com.bumptech.glide.manager;

import android.app.Activity;
import android.app.Application;
import android.app.FragmentManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import androidx.collection.ArrayMap;
import androidx.fragment.app.BackStackRecord;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.util.Util;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class RequestManagerRetriever implements Handler.Callback {
    private static final RequestManagerFactory IsEnabledMessageCompanion = new RequestManagerFactory() { // from class: com.bumptech.glide.manager.RequestManagerRetriever.1
        @Override // com.bumptech.glide.manager.RequestManagerRetriever.RequestManagerFactory
        public final RequestManager IsEnabledMessageCompanion(Glide glide, Lifecycle lifecycle, RequestManagerTreeNode requestManagerTreeNode, Context context) {
            return new RequestManager(glide, lifecycle, requestManagerTreeNode, context);
        }
    };
    private volatile RequestManager Messages_gKt;
    private final RequestManagerFactory ToggleMessageCompanion;
    private final Handler WakelockPlusApiCompanion;
    final Map<FragmentManager, RequestManagerFragment> ColorUtils = new HashMap();
    final Map<androidx.fragment.app.FragmentManager, SupportRequestManagerFragment> FlutterError = new HashMap();
    public final ArrayMap<View, Fragment> IsEnabledMessage = new ArrayMap<>();
    public final ArrayMap<View, android.app.Fragment> ColorUtilsCompanion = new ArrayMap<>();
    private final Bundle WakelockPlusApi = new Bundle();

    public interface RequestManagerFactory {
        RequestManager IsEnabledMessageCompanion(Glide glide, Lifecycle lifecycle, RequestManagerTreeNode requestManagerTreeNode, Context context);
    }

    public RequestManagerRetriever(RequestManagerFactory requestManagerFactory) {
        this.ToggleMessageCompanion = requestManagerFactory == null ? IsEnabledMessageCompanion : requestManagerFactory;
        this.WakelockPlusApiCompanion = new Handler(Looper.getMainLooper(), this);
    }

    private RequestManager ColorUtils(Context context) {
        if (this.Messages_gKt == null) {
            synchronized (this) {
                if (this.Messages_gKt == null) {
                    this.Messages_gKt = this.ToggleMessageCompanion.IsEnabledMessageCompanion(Glide.IsEnabledMessageCompanion(context.getApplicationContext()), new ApplicationLifecycle(), new EmptyRequestManagerTreeNode(), context.getApplicationContext());
                }
            }
        }
        return this.Messages_gKt;
    }

    public final RequestManager IsEnabledMessage(Context context) {
        while (context != null) {
            if (Util.IsEnabledMessage() && !(context instanceof Application)) {
                if (context instanceof FragmentActivity) {
                    return FlutterError((FragmentActivity) context);
                }
                if (context instanceof Activity) {
                    return ColorUtilsCompanion((Activity) context);
                }
                if (context instanceof ContextWrapper) {
                    ContextWrapper contextWrapper = (ContextWrapper) context;
                    if (contextWrapper.getBaseContext().getApplicationContext() != null) {
                        context = contextWrapper.getBaseContext();
                    }
                }
            }
            return ColorUtils(context);
        }
        throw new IllegalArgumentException("You cannot start a load on a null Context");
    }

    public final RequestManager FlutterError(FragmentActivity fragmentActivity) {
        if (Util.ColorUtils()) {
            return IsEnabledMessage(fragmentActivity.getApplicationContext());
        }
        if (!fragmentActivity.isDestroyed()) {
            return IsEnabledMessageCompanion(fragmentActivity, fragmentActivity.getSupportFragmentManager(), null, ColorUtilsCompanion((Context) fragmentActivity));
        }
        throw new IllegalArgumentException("You cannot start a load for a destroyed activity");
    }

    public final RequestManager ColorUtilsCompanion(Activity activity) {
        if (Util.ColorUtils()) {
            return IsEnabledMessage(activity.getApplicationContext());
        }
        if (!activity.isDestroyed()) {
            return ColorUtils(activity, activity.getFragmentManager(), null, ColorUtilsCompanion((Context) activity));
        }
        throw new IllegalArgumentException("You cannot start a load for a destroyed activity");
    }

    public static void ColorUtilsCompanion(Collection<Fragment> collection, Map<View, Fragment> map) {
        if (collection == null) {
            return;
        }
        for (Fragment fragment : collection) {
            if (fragment != null && fragment.getView() != null) {
                map.put(fragment.getView(), fragment);
                ColorUtilsCompanion(fragment.getChildFragmentManager().ToggleMessage.ColorUtilsCompanion(), map);
            }
        }
    }

    @Deprecated
    public final void IsEnabledMessageCompanion(FragmentManager fragmentManager, ArrayMap<View, android.app.Fragment> arrayMap) {
        if (Build.VERSION.SDK_INT >= 26) {
            for (android.app.Fragment fragment : fragmentManager.getFragments()) {
                if (fragment.getView() != null) {
                    arrayMap.put(fragment.getView(), fragment);
                    IsEnabledMessageCompanion(fragment.getChildFragmentManager(), arrayMap);
                }
            }
            return;
        }
        ColorUtils(fragmentManager, arrayMap);
    }

    @Deprecated
    private void ColorUtils(FragmentManager fragmentManager, ArrayMap<View, android.app.Fragment> arrayMap) {
        android.app.Fragment fragment;
        int i = 0;
        while (true) {
            this.WakelockPlusApi.putInt(Constants.KEY, i);
            try {
                fragment = fragmentManager.getFragment(this.WakelockPlusApi, Constants.KEY);
            } catch (Exception unused) {
                fragment = null;
            }
            if (fragment == null) {
                return;
            }
            if (fragment.getView() != null) {
                arrayMap.put(fragment.getView(), fragment);
                IsEnabledMessageCompanion(fragment.getChildFragmentManager(), arrayMap);
            }
            i++;
        }
    }

    public static Activity IsEnabledMessageCompanion(Context context) {
        while (!(context instanceof Activity)) {
            if (!(context instanceof ContextWrapper)) {
                return null;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        return (Activity) context;
    }

    final RequestManagerFragment ColorUtilsCompanion(FragmentManager fragmentManager, android.app.Fragment fragment, boolean z) {
        RequestManagerFragment requestManagerFragment = (RequestManagerFragment) fragmentManager.findFragmentByTag("com.bumptech.glide.manager");
        if (requestManagerFragment == null && (requestManagerFragment = this.ColorUtils.get(fragmentManager)) == null) {
            requestManagerFragment = new RequestManagerFragment();
            requestManagerFragment.FlutterError = fragment;
            if (fragment != null && fragment.getActivity() != null) {
                requestManagerFragment.IsEnabledMessage(fragment.getActivity());
            }
            if (z) {
                requestManagerFragment.ColorUtils.IsEnabledMessageCompanion();
            }
            this.ColorUtils.put(fragmentManager, requestManagerFragment);
            fragmentManager.beginTransaction().add(requestManagerFragment, "com.bumptech.glide.manager").commitAllowingStateLoss();
            this.WakelockPlusApiCompanion.obtainMessage(1, fragmentManager).sendToTarget();
        }
        return requestManagerFragment;
    }

    @Deprecated
    public final RequestManager ColorUtils(Context context, FragmentManager fragmentManager, android.app.Fragment fragment, boolean z) {
        RequestManagerFragment requestManagerFragmentColorUtilsCompanion = ColorUtilsCompanion(fragmentManager, fragment, z);
        RequestManager requestManager = requestManagerFragmentColorUtilsCompanion.ColorUtilsCompanion;
        if (requestManager != null) {
            return requestManager;
        }
        RequestManager requestManagerIsEnabledMessageCompanion = this.ToggleMessageCompanion.IsEnabledMessageCompanion(Glide.IsEnabledMessageCompanion(context), requestManagerFragmentColorUtilsCompanion.ColorUtils, requestManagerFragmentColorUtilsCompanion.IsEnabledMessageCompanion, context);
        requestManagerFragmentColorUtilsCompanion.ColorUtilsCompanion = requestManagerIsEnabledMessageCompanion;
        return requestManagerIsEnabledMessageCompanion;
    }

    SupportRequestManagerFragment ColorUtils(androidx.fragment.app.FragmentManager fragmentManager, Fragment fragment, boolean z) {
        androidx.fragment.app.FragmentManager fragmentManagerColorUtilsCompanion;
        SupportRequestManagerFragment supportRequestManagerFragment = (SupportRequestManagerFragment) fragmentManager.findFragmentByTag("com.bumptech.glide.manager");
        if (supportRequestManagerFragment == null && (supportRequestManagerFragment = this.FlutterError.get(fragmentManager)) == null) {
            supportRequestManagerFragment = new SupportRequestManagerFragment();
            supportRequestManagerFragment.IsEnabledMessageCompanion = fragment;
            if (fragment != null && fragment.getContext() != null && (fragmentManagerColorUtilsCompanion = SupportRequestManagerFragment.ColorUtilsCompanion(fragment)) != null) {
                supportRequestManagerFragment.IsEnabledMessageCompanion(fragment.getContext(), fragmentManagerColorUtilsCompanion);
            }
            if (z) {
                supportRequestManagerFragment.IsEnabledMessage.IsEnabledMessageCompanion();
            }
            this.FlutterError.put(fragmentManager, supportRequestManagerFragment);
            BackStackRecord backStackRecord = new BackStackRecord(fragmentManager);
            backStackRecord.ColorUtils(0, supportRequestManagerFragment, "com.bumptech.glide.manager", 1);
            backStackRecord.IsEnabledMessageCompanion();
            this.WakelockPlusApiCompanion.obtainMessage(2, fragmentManager).sendToTarget();
        }
        return supportRequestManagerFragment;
    }

    public final RequestManager IsEnabledMessageCompanion(Context context, androidx.fragment.app.FragmentManager fragmentManager, Fragment fragment, boolean z) {
        SupportRequestManagerFragment supportRequestManagerFragmentColorUtils = ColorUtils(fragmentManager, fragment, z);
        RequestManager requestManager = supportRequestManagerFragmentColorUtils.FlutterError;
        if (requestManager != null) {
            return requestManager;
        }
        RequestManager requestManagerIsEnabledMessageCompanion = this.ToggleMessageCompanion.IsEnabledMessageCompanion(Glide.IsEnabledMessageCompanion(context), supportRequestManagerFragmentColorUtils.IsEnabledMessage, supportRequestManagerFragmentColorUtils.ColorUtilsCompanion, context);
        supportRequestManagerFragmentColorUtils.FlutterError = requestManagerIsEnabledMessageCompanion;
        return requestManagerIsEnabledMessageCompanion;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        int i = message.what;
        if (i == 1) {
            this.ColorUtils.remove((FragmentManager) message.obj);
            return true;
        }
        if (i != 2) {
            return false;
        }
        this.FlutterError.remove((androidx.fragment.app.FragmentManager) message.obj);
        return true;
    }

    static boolean ColorUtilsCompanion(Context context) {
        Activity activity;
        if (context instanceof Activity) {
            activity = (Activity) context;
        } else {
            if (!(context instanceof ContextWrapper)) {
                activity = null;
                break;
            }
            Context baseContext = ((ContextWrapper) context).getBaseContext();
            while (!(baseContext instanceof Activity)) {
                if (!(baseContext instanceof ContextWrapper)) {
                    activity = null;
                    break;
                }
                baseContext = ((ContextWrapper) baseContext).getBaseContext();
            }
            activity = (Activity) baseContext;
        }
        return activity == null || !activity.isFinishing();
    }
}
