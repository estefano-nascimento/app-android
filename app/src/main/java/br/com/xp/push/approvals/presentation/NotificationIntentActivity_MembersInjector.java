package br.com.xp.push.approvals.presentation;

import br.com.xp.notificationdata.data.NotificationCache;
import dagger.MembersInjector;
import dagger.android.DaggerActivity_MembersInjector;
import dagger.android.DispatchingAndroidInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class NotificationIntentActivity_MembersInjector implements MembersInjector<NotificationIntentActivity> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<NotificationCache> ColorUtils;
    private final Provider<DispatchingAndroidInjector<Object>> IsEnabledMessage;

    public final /* synthetic */ void injectMembers(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 83;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion((NotificationIntentActivity) obj);
        int i4 = ColorUtilsCompanion + 55;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private void IsEnabledMessageCompanion(NotificationIntentActivity notificationIntentActivity) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 125;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            DaggerActivity_MembersInjector.ColorUtils(notificationIntentActivity, this.IsEnabledMessage.get());
            ColorUtils(notificationIntentActivity, this.ColorUtils.get());
        } else {
            DaggerActivity_MembersInjector.ColorUtils(notificationIntentActivity, this.IsEnabledMessage.get());
            ColorUtils(notificationIntentActivity, this.ColorUtils.get());
            throw null;
        }
    }

    public static void ColorUtils(NotificationIntentActivity notificationIntentActivity, NotificationCache notificationCache) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 45;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        notificationIntentActivity.notificationCache = notificationCache;
        if (i3 == 0) {
            int i4 = 45 / 0;
        }
    }
}
