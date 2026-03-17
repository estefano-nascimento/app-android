package androidx.core.app;

import android.app.Activity;
import android.app.Application;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.ContentProvider;
import android.content.Intent;

/* JADX INFO: loaded from: classes6.dex */
public class CoreComponentFactory extends android.app.AppComponentFactory {

    public interface CompatWrapped {
        Object IsEnabledMessageCompanion();
    }

    public Activity instantiateActivity(ClassLoader classLoader, String str, Intent intent) throws IllegalAccessException, InstantiationException, ClassNotFoundException {
        Object objIsEnabledMessageCompanion;
        Object objInstantiateActivity = super.instantiateActivity(classLoader, str, intent);
        if ((objInstantiateActivity instanceof CompatWrapped) && (objIsEnabledMessageCompanion = ((CompatWrapped) objInstantiateActivity).IsEnabledMessageCompanion()) != null) {
            objInstantiateActivity = objIsEnabledMessageCompanion;
        }
        return (Activity) objInstantiateActivity;
    }

    public Application instantiateApplication(ClassLoader classLoader, String str) throws IllegalAccessException, InstantiationException, ClassNotFoundException {
        Object objIsEnabledMessageCompanion;
        Object objInstantiateApplication = super.instantiateApplication(classLoader, str);
        if ((objInstantiateApplication instanceof CompatWrapped) && (objIsEnabledMessageCompanion = ((CompatWrapped) objInstantiateApplication).IsEnabledMessageCompanion()) != null) {
            objInstantiateApplication = objIsEnabledMessageCompanion;
        }
        return (Application) objInstantiateApplication;
    }

    public BroadcastReceiver instantiateReceiver(ClassLoader classLoader, String str, Intent intent) throws IllegalAccessException, InstantiationException, ClassNotFoundException {
        Object objIsEnabledMessageCompanion;
        Object objInstantiateReceiver = super.instantiateReceiver(classLoader, str, intent);
        if ((objInstantiateReceiver instanceof CompatWrapped) && (objIsEnabledMessageCompanion = ((CompatWrapped) objInstantiateReceiver).IsEnabledMessageCompanion()) != null) {
            objInstantiateReceiver = objIsEnabledMessageCompanion;
        }
        return (BroadcastReceiver) objInstantiateReceiver;
    }

    public ContentProvider instantiateProvider(ClassLoader classLoader, String str) throws IllegalAccessException, InstantiationException, ClassNotFoundException {
        Object objIsEnabledMessageCompanion;
        Object objInstantiateProvider = super.instantiateProvider(classLoader, str);
        if ((objInstantiateProvider instanceof CompatWrapped) && (objIsEnabledMessageCompanion = ((CompatWrapped) objInstantiateProvider).IsEnabledMessageCompanion()) != null) {
            objInstantiateProvider = objIsEnabledMessageCompanion;
        }
        return (ContentProvider) objInstantiateProvider;
    }

    public Service instantiateService(ClassLoader classLoader, String str, Intent intent) throws IllegalAccessException, InstantiationException, ClassNotFoundException {
        Object objIsEnabledMessageCompanion;
        Object objInstantiateService = super.instantiateService(classLoader, str, intent);
        if ((objInstantiateService instanceof CompatWrapped) && (objIsEnabledMessageCompanion = ((CompatWrapped) objInstantiateService).IsEnabledMessageCompanion()) != null) {
            objInstantiateService = objIsEnabledMessageCompanion;
        }
        return (Service) objInstantiateService;
    }

    static <T> T ColorUtils(T t) {
        T t2;
        return (!(t instanceof CompatWrapped) || (t2 = (T) ((CompatWrapped) t).IsEnabledMessageCompanion()) == null) ? t : t2;
    }
}
